export function useInfiniteScroll(
  onLoadMore: () => void,
  options: {
    hasNextPage: Ref<boolean>
    isFetchingNextPage: Ref<boolean>
  },
) {
  const triggerRef = ref<HTMLElement | null>(null)
  const containerRef = ref<HTMLElement | null>(null)

  useIntersectionObserver(
    triggerRef,
    (entries) => {
      const entry = entries[0]
      if (entry?.isIntersecting && options.hasNextPage.value && !options.isFetchingNextPage.value) {
        onLoadMore()
      }
    },
  )

  function scrollToTop() {
    if (containerRef.value) {
      containerRef.value.scrollTop = 0
    }
  }

  return {
    triggerRef,
    containerRef,
    scrollToTop,
  }
}
