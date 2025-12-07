<script setup lang="ts">
import { cn } from '@/lib/utils'

const props = defineProps<{ class?: string }>()
const style = cn('mx-auto w-full max-w-7xl px-4 md:px-8', props.class)
</script>

<template>
  <div :class="style">
    <slot />
  </div>
</template>
