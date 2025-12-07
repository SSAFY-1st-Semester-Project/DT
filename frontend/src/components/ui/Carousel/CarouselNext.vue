<script setup lang="ts">
import type { CarouselContext } from './interface'
import { ChevronRightIcon } from 'lucide-vue-next'

const { scrollNext, canScrollNext } = inject('carousel-context') as CarouselContext
</script>

<template>
  <Button
    variant="default"
    icon
    rounded="full"
    size="lg"
    :disabled="!canScrollNext"
    @click="scrollNext"
  >
    <ChevronRightIcon />
    <span class="sr-only">Next slide</span>
  </Button>
</template>
