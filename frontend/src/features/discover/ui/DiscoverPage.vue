<script setup lang="ts">
import { storeToRefs } from 'pinia'
import { useDiscoverStore } from '../store'
import DiscoverPlaceList from './DiscoverPlaceList.vue'

const placeListRef = ref<InstanceType<typeof DiscoverPlaceList> | null>(null)

// 1. Store 초기화
const store = useDiscoverStore()
// filters의 내부 속성이 바뀌어도 반응성을 유지하기 위해 storeToRefs 사용
const { filters } = storeToRefs(store)

watch(filters, () => {
  placeListRef.value?.scrollToTop()
}, { deep: true })

// 2. Data Fetching (Store의 filters가 바뀌면 자동 재요청)
// useDiscoverPlaces 내부에서 filters를 watch하고 있으므로,
// Store 값이 변하면 자동으로 API 재요청이 발생합니다.
const {
  places,
  totalCount,
  fetchNextPage,
  hasNextPage,
  isFetchingNextPage,
  isLoading,
  isFetching, // 백그라운드 갱신 상태 (Soft Loading)
} = useDiscoverPlaces(filters)
</script>

<template>
  <div class="flex w-full h-screen overflow-hidden bg-white font-sans text-main">
    <aside class="flex flex-col w-[450px] h-full border-r border-gray-200 bg-white z-20 shadow-xl relative">
      <DiscoverSidebarHeader />

      <DiscoverPlaceList
        ref="placeListRef"
        class="pb-32"
        :places="places"
        :total-count="totalCount"
        :is-loading="isLoading"
        :has-next-page="hasNextPage"
        :is-fetching-next-page="isFetchingNextPage"
        :is-fetching="isFetching"
        @load-more="fetchNextPage"
      />

      <div class="absolute bottom-0 left-0 w-full z-30">
        <div class="absolute bottom-0 left-0 w-full h-[106px] pointer-events-none" />
        <DiscoverAddPlace class="relative z-10" />
      </div>
    </aside>

    <DiscoverMap :is-loading="isLoading" />
  </div>
</template>
