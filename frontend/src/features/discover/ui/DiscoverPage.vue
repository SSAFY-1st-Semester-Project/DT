<script setup lang="ts">
import { storeToRefs } from 'pinia'
import { useSearchMarkersQuery } from '../queries/useSearchMarkersQuery'
import { useSearchPlacesQuery } from '../queries/useSearchPlacesQuery'
import { useDiscoverStore } from '../store'
import MapContainer from './map/MapContainer.vue'
import AddPlaceButton from './sidebar/AddPlaceButton.vue'
import FilterPanel from './sidebar/FilterPanel.vue'
import PlaceList from './sidebar/PlaceList.vue'

const placeListRef = ref<InstanceType<typeof PlaceList> | null>(null)
const store = useDiscoverStore()

const { filter } = storeToRefs(store)
watch(filter, () => placeListRef.value?.scrollToTop(), { deep: true })

const listQuery = useSearchPlacesQuery()
const mapQuery = useSearchMarkersQuery()
</script>

<template>
  <div class="flex w-full h-screen overflow-hidden bg-white font-sans text-main">
    <aside class="flex flex-col w-[450px] h-full border-r border-gray-200 bg-white z-20 shadow-xl relative">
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
        @load-more="listQuery.fetchNextPage"
      />

      <div class="absolute bottom-0 left-0 w-full z-30">
        <div class="absolute bottom-0 left-0 w-full h-[106px] pointer-events-none" />
        <AddPlaceButton class="relative z-10" />
      </div>
    </aside>

    <MapContainer
      :places="mapQuery.data.value ?? []"
      :is-loading="mapQuery.isLoading.value"
    />
  </div>
</template>
