<script setup lang="ts">
import type { Place } from '../types/domain'
import { useRouter } from 'vue-router'
import PlaceExplorer from './PlaceExplorer.vue'

const router = useRouter()

function handleSelect(place: Place) {
  router.push(`/place/${place.id}`)
}
</script>

<template>
  <div class="w-full h-[calc(100vh-4rem-1px)]">
    <PlaceExplorer
      :is-selection-mode="true"
      @select="handleSelect"
    />
  </div>
</template>
