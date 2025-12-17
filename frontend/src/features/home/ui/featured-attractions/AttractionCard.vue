<script setup lang="ts">
import type { Attraction } from '../../types/domain'

defineProps<{
  attraction: Attraction
}>()
</script>

<template>
  <RouterLink :to="`/place/${attraction.attractionId}`">
    <div class="group relative flex flex-col gap-3 cursor-pointer w-[200px]">
      <div class="relative aspect-3/4 overflow-hidden rounded-xl bg-gray-100">
        <img
          :src="attraction.photo || 'https://via.placeholder.com/200x300'"
          :alt="attraction.attractionName"
          class="h-full w-full object-cover transition-transform duration-300 group-hover:scale-105"
        >
        <div class="absolute top-2 right-2 bg-black/20 backdrop-blur-sm px-2 py-1 rounded-full text-[10px] text-white font-medium flex items-center gap-1">
          <span>♥</span> {{ attraction.bookmarkCount }}
        </div>
      </div>

      <div class="flex flex-col gap-1 px-1">
        <h3 class="font-bold text-sm text-main truncate">
          {{ attraction.attractionName }}
        </h3>
        <span class="text-xs text-muted truncate">
          {{ attraction.address }}
        </span>
      </div>
    </div>
  </RouterLink>
</template>
