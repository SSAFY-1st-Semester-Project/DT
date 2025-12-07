<script setup lang="ts">
import type { CarouselContext, CarouselProps } from './interface'
import emblaCarouselVue from 'embla-carousel-vue'

const props = withDefaults(defineProps<CarouselProps>(), {
  orientation: 'horizontal',
})

const [emblaRef, emblaApi] = emblaCarouselVue({
  ...props.opts,
  axis: props.orientation === 'horizontal' ? 'x' : 'y',
}, props.plugins)

const canScrollPrev = ref(false)
const canScrollNext = ref(false)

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

const scrollPrev = () => emblaApi.value?.scrollPrev()
const scrollNext = () => emblaApi.value?.scrollNext()

provide<CarouselContext>('carousel-context', {
  carouselRef: emblaRef,
  api: emblaApi,
  scrollPrev,
  scrollNext,
  canScrollPrev,
  canScrollNext,
})
</script>

<template>
  <div
    class="relative"
    role="region"
    aria-roledescription="carousel"
  >
    <slot />
  </div>
</template>
