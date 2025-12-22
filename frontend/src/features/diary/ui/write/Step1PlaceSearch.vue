<script setup lang="ts">
import type { Place } from '@/features/discover/types/domain'
import PlaceExplorer from '@/features/discover/ui/PlaceExplorer.vue'

const emit = defineEmits<{
  (e: 'select', place: Place): void
}>()
</script>

<template>
  <div class="w-full h-full max-h-[calc(100vh-9rem-4rem-1px)]">
    <PlaceExplorer
      is-selection-mode
      @select="(place) => emit('select', place)"
    />
  </div>
</template>
