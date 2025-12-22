<script setup lang="ts">
import type { Place } from '@/features/discover/types/domain'
import { ChevronDown, Loader2Icon, XIcon } from 'lucide-vue-next'
import { storeToRefs } from 'pinia'
import { onMounted, ref, toRef, watch } from 'vue'
import { useMapMarkers } from '@/features/discover/composables/useMapMarkers'
import { useDiscoverStore } from '@/features/discover/store'
import PlaceCard from '@/features/discover/ui/common/PlaceCard.vue'
import { useKakaoMap } from '@/shared/composables/useKakaoMap'

const props = defineProps<{
  isLoading: boolean
  places: Place[]
  selectedPlace?: any | null
  actionLabel?: string
}>()

const emit = defineEmits<{
  (e: 'update:bounds', bounds: any, address: string): void
  (e: 'select', place: any | null): void
  (e: 'confirm'): void
}>()

// 1. Store
const store = useDiscoverStore()
const { currentAddress } = storeToRefs(store)

// 2. Map Core
const {
  mapContainer,
  mapInstance,
  initMap,
  updateBoundsInfo,
} = useKakaoMap()

// 3. Map Markers
const { selectedPlace: internalSelectedPlace } = useMapMarkers(
  mapInstance,
  toRef(props, 'places'),
)

const isProgrammaticMove = ref(false)

// ----------------------------------------------------------------------
// 4. 상태 동기화 (External <-> Internal)
// ----------------------------------------------------------------------

// [External -> Internal] 리스트 클릭 시 지도 이동 & 오버레이 표시
watch(() => props.selectedPlace, (newPlace) => {
  if (newPlace) {
    internalSelectedPlace.value = newPlace

    if (mapInstance.value && newPlace.latitude && newPlace.longitude) {
      isProgrammaticMove.value = true

      const moveLatLon = new window.kakao.maps.LatLng(newPlace.latitude, newPlace.longitude)
      mapInstance.value.panTo(moveLatLon)
    }
  }
  else {
    internalSelectedPlace.value = null
  }
})

// [Internal -> External] 마커 클릭 시 부모에게 알림
watch(internalSelectedPlace, (newPlace) => {
  const currentId = props.selectedPlace?.id || props.selectedPlace?.attractionId
  const newId = newPlace?.id

  if (newId !== currentId) {
    emit('select', newPlace)
  }
})

// ----------------------------------------------------------------------
// 5. Lifecycle & Events
// ----------------------------------------------------------------------

onMounted(() => {
  initMap((map) => {
    handleMapIdle()

    window.kakao.maps.event.addListener(map, 'idle', handleMapIdle)

    window.kakao.maps.event.addListener(map, 'dragstart', () => {
      isProgrammaticMove.value = false
    })
    window.kakao.maps.event.addListener(map, 'zoom_start', () => {
      isProgrammaticMove.value = false
    })

    window.kakao.maps.event.addListener(map, 'click', () => {
      internalSelectedPlace.value = null
      emit('select', null)
    })
  })
})

function handleMapIdle() {
  if (!mapInstance.value)
    return

  if (isProgrammaticMove.value) {
    isProgrammaticMove.value = false
    return
  }

  const bounds = mapInstance.value.getBounds()
  updateBoundsInfo((_, address) => {
    emit('update:bounds', bounds, address)
  })
}

function handleCloseOverlay() {
  internalSelectedPlace.value = null
  emit('select', null)
}

function openRegionSelector() {
  // console.log('Maybe open region selector?')
}
</script>

<template>
  <div class="flex-1 relative bg-gray-50 h-full w-full overflow-hidden">
    <div ref="mapContainer" class="w-full h-full z-0 outline-none" tabindex="0" />

    <Transition name="fade">
      <div
        v-if="isLoading"
        class="absolute top-4 right-4 z-30 bg-white/90 backdrop-blur px-3 py-1.5 rounded-full shadow-md border border-gray-100 flex items-center gap-2"
      >
        <Loader2Icon class="w-3.5 h-3.5 animate-spin text-indigo-600" />
        <span class="text-xs font-medium text-gray-600">지도 불러오는 중...</span>
      </div>
    </Transition>

    <div class="absolute top-6 left-1/2 -translate-x-1/2 z-30 flex flex-col items-center gap-3">
      <button
        class="bg-white px-5 py-3 rounded-full shadow-lg border border-gray-100 flex items-center gap-2 hover:bg-gray-50 transition-transform active:scale-95 group"
        @click="openRegionSelector"
      >
        <span class="font-bold text-gray-900 text-sm group-hover:text-indigo-600 transition-colors">
          {{ currentAddress }}
        </span>
        <ChevronDown class="w-4 h-4 text-gray-400 group-hover:text-indigo-600 transition-colors" />
      </button>
    </div>

    <Transition name="slide-up">
      <div
        v-if="internalSelectedPlace"
        class="absolute bottom-8 left-1/2 -translate-x-1/2 z-40 w-[90%] max-w-sm pointer-events-none"
      >
        <div class="bg-white rounded-xl shadow-2xl p-4 relative pointer-events-auto ring-1 ring-black/5 flex flex-col gap-3">
          <button
            class="absolute -top-3 -right-3 bg-white text-gray-500 rounded-full p-1.5 shadow-md hover:text-gray-900 z-50 border border-gray-100 transition-colors"
            @click.stop="handleCloseOverlay"
          >
            <XIcon class="w-4 h-4" />
          </button>

          <PlaceCard :place="internalSelectedPlace" />

          <Button
            v-if="actionLabel"
            size="lg"
            variant="primary"
            @click="emit('confirm')"
          >
            {{ actionLabel }}
          </Button>
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
/* 슬라이드 업 애니메이션 */
.slide-up-enter-active,
.slide-up-leave-active {
  transition: all 0.4s cubic-bezier(0.16, 1, 0.3, 1);
}

.slide-up-enter-from,
.slide-up-leave-to {
  transform: translate(0, 120%);
  opacity: 0;
}

.slide-up-enter-to,
.slide-up-leave-from {
  transform: translate(0, 0);
  opacity: 1;
}

/* 페이드 애니메이션 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
