import type { Ref } from 'vue'
import { useIntersectionObserver } from '@vueuse/core'

/**
 * @param refs - Ref objects for DOM elements
 * @param options - State values and callbacks
 */
export function useInfiniteScrollTrigger(
  refs: {
    triggerRef: Ref<HTMLElement | null>
    containerRef: Ref<HTMLElement | null>
  },
  options: {
    hasNextPage: Ref<boolean>
    isFetchingNextPage: Ref<boolean>
    onLoadMore: () => void
  },
) {
  const { triggerRef, containerRef } = refs
  const { hasNextPage, isFetchingNextPage, onLoadMore } = options

  useIntersectionObserver(
    triggerRef,
    (entries) => {
      const entry = entries[0]
      if (entry?.isIntersecting && hasNextPage.value && !isFetchingNextPage.value) {
        onLoadMore()
      }
    },
    { root: containerRef }, // Detect intersection relative to the scroll container
  )

  function scrollToTop() {
    if (containerRef.value) {
      containerRef.value.scrollTop = 0
    }
  }

  return {
    scrollToTop,
  }
}
