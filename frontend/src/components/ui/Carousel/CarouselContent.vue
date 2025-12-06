<script setup lang="ts">
import type { CarouselContext } from './interface'

defineProps<{ class?: string }>()
const { carouselRef } = inject('carousel-context') as CarouselContext

function setRef(el: Element | ComponentPublicInstance | null) {
  if (el instanceof HTMLElement) {
    carouselRef.value = el
  }
}
</script>

<template>
  <div :ref="setRef" class="overflow-hidden">
    <div class="flex -ml-4" :class="[$props.class]">
      <slot />
    </div>
  </div>
</template>
