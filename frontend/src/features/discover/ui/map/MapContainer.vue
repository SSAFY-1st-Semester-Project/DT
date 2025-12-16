<script setup lang="ts">
import type { Place } from '../../types/domain'
import { ChevronDown, XIcon } from 'lucide-vue-next'
import { useKakaoMap } from '@/shared/composables/useKakaoMap'
import { useMapMarkers } from '../../composables/useMapMarkers'
import { useDiscoverStore } from '../../store'
import PlaceCard from '../common/PlaceCard.vue'

const props = defineProps<{
  isLoading: boolean
  places: Place[]
}>()

// 1. Store
const store = useDiscoverStore()
const { currentAddress } = storeToRefs(store)

// 2. Map Core Hook (지도 로딩, 좌표 변환)
const { mapContainer, mapInstance, initMap, updateBoundsInfo } = useKakaoMap()

// 3. Map Marker Hook (마커 렌더링, 클릭 이벤트)
// props.places를 반응형 Ref로 넘겨줘야 훅 내부에서 watch가 작동함
const { selectedPlace } = useMapMarkers(mapInstance, toRef(props, 'places'))

// 4. Lifecycle & Events
onMounted(() => {
  initMap((map) => {
    // 지도 로드 직후 1회 동기화
    handleMapUpdate()

    // 지도 이동 멈춤(idle) 이벤트 등록
    window.kakao.maps.event.addListener(map, 'idle', handleMapUpdate)
  })
})

/**
 * 현재 지도 경계를 보고 주소와 좌표범위를 Store에 업데이트
 */
function handleMapUpdate() {
  updateBoundsInfo((bounds, address) => {
    const sw = bounds.getSouthWest()
    const ne = bounds.getNorthEast()

    store.setMapBounds({
      minLat: sw.getLat(),
      maxLat: ne.getLat(),
      minLng: sw.getLng(),
      maxLng: ne.getLng(),
    }, address)
  })
}

// 지역 선택 (추후 구현)
function openRegionSelector() {
  // eslint-disable-next-line no-alert
  alert('지역 선택 기능은 추후 개발 예정입니다.')
}
</script>

<template>
  <div class="flex-1 relative bg-gray-50 h-full w-full overflow-hidden">
    <div ref="mapContainer" class="w-full h-full z-0" />

    <div class="absolute top-6 left-1/2 -translate-x-1/2 z-30 flex flex-col items-center gap-3">
      <button
        class="bg-white px-5 py-3 rounded-full shadow-lg border border-gray-100 flex items-center gap-2 hover:bg-gray-50 transition-transform active:scale-95"
        @click="openRegionSelector"
      >
        <span class="font-bold text-main text-sm">{{ currentAddress }}</span>
        <ChevronDown class="w-4 h-4 text-muted" />
      </button>
    </div>

    <Transition name="slide-up">
      <div
        v-if="selectedPlace"
        class="absolute bottom-8 left-1/2 -translate-x-1/2 z-40 w-[90%] max-w-sm pointer-events-none"
      >
        <div class="bg-white rounded-xl shadow-2xl p-4 relative pointer-events-auto">
          <Button
            size="sm"
            icon
            class="absolute -top-3 -right-3 bg-white text-gray-500 rounded-full p-1.5 shadow-md hover:text-gray-900 z-50 border border-gray-100 transition-colors"
            @click="selectedPlace = null"
          >
            <XIcon class="w-4 h-4" />
          </Button>

          <PlaceCard :place="selectedPlace" />
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
/* 카드 슬라이드 애니메이션 */
.slide-up-enter-active,
.slide-up-leave-active {
  transition: all 0.3s cubic-bezier(0.25, 0.8, 0.25, 1);
}

.slide-up-enter-from,
.slide-up-leave-to {
  transform: translate(0, 120%); /* 화면 아래로 숨김 */
  opacity: 0;
}

.slide-up-enter-to,
.slide-up-leave-from {
  transform: translate(0, 0); /* 제자리 */
  opacity: 1;
}
</style>
