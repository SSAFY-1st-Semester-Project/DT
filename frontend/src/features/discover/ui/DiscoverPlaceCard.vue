<script setup lang="ts">
import type { Place } from '../model/types'
import { Bookmark, NotebookPenIcon } from 'lucide-vue-next'

defineProps<{
  place: Place
}>()
</script>

<template>
  <div class="group cursor-pointer flex flex-col gap-3">
    <div class="relative w-full aspect-16/10 rounded-xl overflow-hidden border border-gray-100 bg-gray-100">
      <img
        :src="place.image"
        class="w-full h-full object-cover transform group-hover:scale-105 transition-transform duration-500 ease-out"
        alt="place"
        loading="lazy"
      >
      <div class="absolute inset-0 bg-linear-to-t from-black/20 via-transparent to-transparent opacity-0 group-hover:opacity-100 transition-opacity" />

      <Button icon class="absolute top-3 right-3 p-2 rounded-full bg-white/75 backdrop-blur-sm hover:bg-white text-primary hover:text-primary transition-colors flex items-center justify-center">
        <Bookmark class="w-4 h-4" />
      </Button>
    </div>

    <div>
      <div class="flex justify-between items-start mb-1">
        <h3 class="text-lg font-bold text-main leading-tight group-hover:text-primary transition-colors">
          {{ place.name }}
        </h3>
      </div>

      <p class="text-sm text-muted mb-2">
        {{ place.category }} · {{ place.address }}
      </p>

      <div class="flex items-center justify-between">
        <div class="flex flex-wrap gap-1.5">
          <span
            v-for="emotion in place.emotions" :key="emotion"
            class="px-2 py-1 rounded bg-gray-50 text-[11px] font-medium text-muted border border-gray-100 group-hover:border-primary/20 group-hover:text-primary/80 transition-colors"
          >
            #{{ emotion }}
          </span>
        </div>

        <div class="flex gap-x-4">
          <div class="text-xs text-muted flex items-center gap-1">
            <Bookmark class="w-3.5 h-3.5 text-primary" />
            <span class="font-medium text-main">{{ place.bookmarkCount }}</span>
          </div>
          <div class="text-xs text-muted flex items-center gap-1">
            <NotebookPenIcon class="w-3.5 h-3.5 text-accent" />
            <span class="font-medium text-main">{{ place.diaryCount }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
