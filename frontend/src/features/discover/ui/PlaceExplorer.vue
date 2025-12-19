<script setup lang="ts">
import type { Place } from '../types/domain'
import { useSearchMarkersQuery } from '../queries/useSearchMarkersQuery'
import { useSearchPlacesQuery } from '../queries/useSearchPlacesQuery'
import { useDiscoverStore } from '../store'
import MapContainer from './MapContainer.vue'
import AddPlaceButton from './sidebar/AddPlaceButton.vue'
import FilterPanel from './sidebar/FilterPanel.vue'
import PlaceList from './sidebar/PlaceList.vue'

// Props & Emits
defineProps<{
  isSelectionMode?: boolean
}>()

const emit = defineEmits<{
  (e: 'select', place: Place): void
}>()

// 1. Store & Queries
const store = useDiscoverStore()
const { filter } = storeToRefs(store)

const listQuery = useSearchPlacesQuery()
const mapQuery = useSearchMarkersQuery()

// 2. State (선택된 장소)
const selectedPlace = ref<Place | null>(null)
const placeListRef = ref<InstanceType<typeof PlaceList> | null>(null)

// 3. Effects
watch(filter, () => placeListRef.value?.scrollToTop(), { deep: true })

// 4. Handlers
// (1) 지도 영역 변경 -> Store 업데이트
function handleBoundsUpdate(bounds: any, address: string) {
  const sw = bounds.getSouthWest()
  const ne = bounds.getNorthEast()
  store.setMapBounds({
    minLat: sw.getLat(),
    maxLat: ne.getLat(),
    minLng: sw.getLng(),
    maxLng: ne.getLng(),
  }, address)
}

// (2) ✨ 장소 선택 핸들러 (리스트 클릭 OR 지도 마커 클릭)
// 리스트에서 클릭하면 이 함수가 실행되고 -> selectedPlace가 바뀜 -> MapContainer의 watch가 동작 -> 지도 이동
function handleSelectPlace(place: Place | null) {
  selectedPlace.value = place
}

// (3) 최종 확정 (MapContainer 버튼 클릭)
function handleConfirm() {
  if (selectedPlace.value) {
    emit('select', selectedPlace.value)
  }
}
</script>

<template>
  <div class="flex w-full h-full bg-white font-sans text-main overflow-hidden border border-gray-200">
    <aside class="flex flex-col w-[400px] md:w-[450px] h-full border-r border-gray-200 bg-white z-20 shadow-xl relative shrink-0">
      <FilterPanel />

      <PlaceList
        ref="placeListRef"
        class="pb-24"
        :places="listQuery.places.value"
        :total-count="listQuery.totalCount.value"
        :is-loading="listQuery.isLoading.value"
        :has-next-page="listQuery.hasNextPage.value"
        :is-fetching-next-page="listQuery.isFetchingNextPage.value"
        :is-fetching="listQuery.isFetching.value"
        :selected-id="selectedPlace?.id"
        @load-more="listQuery.fetchNextPage"
        @select="handleSelectPlace"
      />

      <div class="absolute bottom-0 left-0 w-full z-30">
        <div class="absolute bottom-0 left-0 w-full h-[106px] pointer-events-none bg-gradient-to-t from-white via-white/80 to-transparent" />
        <AddPlaceButton class="relative z-10" />
      </div>
    </aside>

    <main class="flex-1 relative bg-gray-50">
      <MapContainer
        :places="mapQuery.data.value ?? []"
        :selected-place="selectedPlace"
        :is-loading="mapQuery.isLoading.value"
        :action-label="isSelectionMode ? '이 장소 선택하기' : undefined"
        @update:bounds="handleBoundsUpdate"
        @select="handleSelectPlace"
        @confirm="handleConfirm"
      />
    </main>
  </div>
</template>
