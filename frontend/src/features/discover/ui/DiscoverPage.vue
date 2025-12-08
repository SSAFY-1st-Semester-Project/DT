<script setup lang="ts">
import { storeToRefs } from 'pinia'
import { useDiscoverStore } from '../store'
import DiscoverPlaceList from './DiscoverPlaceList.vue'

const placeListRef = ref<InstanceType<typeof DiscoverPlaceList> | null>(null)

const store = useDiscoverStore()

const { filters } = storeToRefs(store)
watch(filters, () => placeListRef.value?.scrollToTop(), { deep: true })

const listQuery = useDiscoverPlaces(filters)
const mapQuery = useMapData()
</script>

<template>
  <div class="flex w-full h-screen overflow-hidden bg-white font-sans text-main">
    <aside class="flex flex-col w-[450px] h-full border-r border-gray-200 bg-white z-20 shadow-xl relative">
      <DiscoverSidebarHeader />

      <DiscoverPlaceList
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
        <DiscoverAddPlace class="relative z-10" />
      </div>
    </aside>

    <DiscoverMap
      :places="mapQuery.data.value || []"
      :is-loading="mapQuery.isLoading.value"
    />
  </div>
</template>
