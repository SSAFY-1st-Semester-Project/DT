<script setup lang="ts">
import type { Bookmark } from '../types/domain'
import { HeartIcon, MapPinIcon } from 'lucide-vue-next'

defineProps<{
  bookmark: Bookmark
}>()
</script>

<template>
  <div class="group relative flex flex-col bg-white rounded-2xl overflow-hidden border border-gray-100 hover:shadow-lg transition-all duration-300">
    <div class="aspect-4/3 bg-gray-100 overflow-hidden relative">
      <img
        v-if="bookmark.photo"
        :src="bookmark.photo"
        :alt="bookmark.name"
        class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
        loading="lazy"
      >
      <div v-else class="w-full h-full flex items-center justify-center bg-gray-50 text-gray-300">
        <MapPinIcon class="w-10 h-10" />
      </div>

      <div class="absolute top-3 right-3 bg-white/90 backdrop-blur-sm px-2 py-1 rounded-full text-xs font-bold text-emerald-600 flex items-center gap-1 shadow-sm">
        <HeartIcon class="w-3 h-3 fill-current" />
        {{ bookmark.count }}
      </div>
    </div>

    <div class="p-5 flex flex-col flex-1">
      <h3 class="font-bold text-gray-900 text-lg mb-1 truncate group-hover:text-emerald-600 transition-colors">
        {{ bookmark.name }}
      </h3>
      <p class="text-sm text-gray-500 line-clamp-2 mb-4 flex-1">
        {{ bookmark.address }}
      </p>
    </div>
  </div>
</template>
