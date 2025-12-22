<script setup lang="ts">
import type { Place } from '../../types/domain'
import { useInfiniteScrollTrigger } from '../../composables/useInfiniteScrollTrigger'
import { useDiscoverStore } from '../../store'
import PlaceCard from '../common/PlaceCard.vue'
import SortSelect from './SortSelect.vue'

const props = defineProps<{
  places: Place[]
  totalCount: number
  isLoading: boolean
  hasNextPage: boolean
  isFetchingNextPage: boolean
  selectedId?: number | null
}>()

const emit = defineEmits<{
  (e: 'loadMore'): void
  (e: 'select', place: Place): void
}>()

const store = useDiscoverStore()
const { filter } = storeToRefs(store)

const containerRef = ref<HTMLElement | null>(null)
const triggerRef = ref<HTMLElement | null>(null)

const { scrollToTop } = useInfiniteScrollTrigger(
  { containerRef, triggerRef },
  {
    hasNextPage: toRef(props, 'hasNextPage'),
    isFetchingNextPage: toRef(props, 'isFetchingNextPage'),
    onLoadMore: () => emit('loadMore'),
  },
)

defineExpose({ scrollToTop })
</script>

<template>
  <div
    ref="containerRef"
    class="h-full w-full flex-1 overflow-y-auto space-y-8 custom-scrollbar relative"
  >
    <div class="flex items-center justify-between">
      <div class="flex items-center space-x-2">
        <h2 class="text-lg font-bold text-main">
          검색 결과
        </h2>
        <span class="px-2 py-0.5 rounded-md bg-gray-100 text-xs font-bold text-muted">{{ totalCount }}</span>
      </div>

      <SortSelect
        v-model="filter.sortBy"
        @update:model-value="store.setSortBy"
      />
    </div>

    <div v-if="isLoading && places.length === 0" class="py-20 text-center space-y-4">
      <div class="animate-spin w-8 h-8 border-4 border-primary border-t-transparent rounded-full mx-auto" />
      <p class="text-muted text-sm">
        여행지를 불러오고 있어요...
      </p>
    </div>

    <TransitionGroup
      name="list"
      tag="div"
      class="flex flex-col gap-4"
      appear
    >
      <div
        v-for="place in places"
        :key="place.id"
        class="rounded-xl transition-all duration-200 cursor-pointer border border-transparent relative"
        :class="selectedId === place.id
          ? 'before:content-[\'\'] before:absolute before:inset-0 before:bg-primary/10 before:rounded-xl before:scale-105 before:-z-10'
          : ''"
        @click="emit('select', place)"
      >
        <PlaceCard :place="place" />
      </div>
    </TransitionGroup>

    <div ref="triggerRef" class="py-6 flex justify-center min-h-10">
      <div
        v-if="hasNextPage && isFetchingNextPage"
        class="animate-spin w-6 h-6 border-2 border-primary border-t-transparent rounded-full"
      />
    </div>

    <div v-if="!isLoading && places.length === 0" class="py-20 text-center text-muted">
      <p class="text-lg font-bold mb-2">
        검색 결과가 없어요 🥲
      </p>
      <p class="text-sm">
        지도를 움직이거나 다른 검색어를 입력해보세요.
      </p>
    </div>
  </div>
</template>

<style scoped>
.list-enter-active {
  transition: all 0.5s cubic-bezier(0.55, 0, 0.1, 1);
}
.list-enter-from {
  opacity: 0;
  transform: translateY(20px);
}

/* 기존 gap-6이 너무 넓을 수 있어 gap-4로 조정했습니다. 취향에 따라 gap-6 유지 가능 */
</style>
