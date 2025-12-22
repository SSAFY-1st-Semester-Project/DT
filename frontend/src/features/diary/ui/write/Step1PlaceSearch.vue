<script setup lang="ts">
import type { Place } from '@/features/discover/types/domain'
import PlaceExplorer from '@/features/discover/ui/PlaceExplorer.vue'

const emit = defineEmits<{
  (e: 'select', place: Place): void
}>()
</script>

<template>
  <div class="w-full h-full">
    <PlaceExplorer
      is-selection-mode
      @select="(place) => emit('select', place)"
    />
  </div>
</template>
