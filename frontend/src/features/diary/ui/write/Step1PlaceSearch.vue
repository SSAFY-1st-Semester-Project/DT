<script setup lang="ts">
import type { Place } from '@/features/discover/types/domain'
import PlaceExplorer from '@/features/discover/ui/PlaceExplorer.vue'

const emit = defineEmits<{
  (e: 'select', place: Place): void
}>()
</script>

<template>
  <PlaceExplorer
    is-selection-mode
    @select="(place) => emit('select', place)"
  />
</template>
