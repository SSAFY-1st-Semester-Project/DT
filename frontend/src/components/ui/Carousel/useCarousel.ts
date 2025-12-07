import type { CarouselProps } from './interface'
import { createInjectionState } from '@vueuse/core'
import emblaCarouselVue from 'embla-carousel-vue'
import { onMounted, ref } from 'vue'

const [useProvideCarousel, useInjectCarousel] = createInjectionState(
  ({ opts, orientation, plugins }: CarouselProps) => {
    const [emblaRef, emblaApi] = emblaCarouselVue({
      ...opts,
      axis: orientation === 'horizontal' ? 'x' : 'y',
    }, plugins)

    const canScrollPrev = ref(false)
    const canScrollNext = ref(false)

    function scrollPrev() {
      emblaApi.value?.scrollPrev()
    }

    function scrollNext() {
      emblaApi.value?.scrollNext()
    }

    function onSelect(api: any) {
      canScrollPrev.value = api.canScrollPrev()
      canScrollNext.value = api.canScrollNext()
    }

    onMounted(() => {
      if (!emblaApi.value)
        return

      emblaApi.value.on('select', onSelect)
      emblaApi.value.on('reInit', onSelect)

      onSelect(emblaApi.value)
    })

    return {
      carouselRef: emblaRef,
      carouselApi: emblaApi,
      canScrollPrev,
      canScrollNext,
      scrollPrev,
      scrollNext,
      orientation,
    }
  },
)

function useCarousel() {
  const carouselState = useInjectCarousel()

  if (!carouselState)
    throw new Error('useCarousel must be used within a <Carousel />')

  return carouselState
}

export { useCarousel, useProvideCarousel }
