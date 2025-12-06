<script setup lang="ts">
import type { CarouselContext } from './interface'
import { ChevronLeftIcon } from 'lucide-vue-next'

const { scrollPrev, canScrollPrev } = inject('carousel-context') as CarouselContext
</script>

<template>
  <Button
    variant="default"
    icon
    rounded="full"
    size="lg"
    :disabled="!canScrollPrev"
    @click="scrollPrev"
  >
    <ChevronLeftIcon />
    <span class="sr-only">Previous slide</span>
  </Button>
</template>
