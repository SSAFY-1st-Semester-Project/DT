<script setup lang="ts">
import type { PlaceDetail } from '../../types/domain'
import { ChevronLeftIcon } from 'lucide-vue-next'
import Container from '@/components/ui/Container.vue'

defineProps<{
  place: PlaceDetail
}>()
</script>

<template>
  <section class="relative w-full h-[65vh] min-h-[500px]">
    <div class="absolute inset-0 overflow-hidden">
      <img
        :src="place.image"
        :alt="place.name"
        class="w-full h-full object-cover"
      >
      <div class="absolute inset-0 bg-linear-to-b from-black/30 via-transparent to-black/80" />
    </div>

    <div class="absolute top-0 left-0 w-full pt-8 z-10">
      <Container>
        <RouterLink
          to="/discover"
          class="inline-flex items-center gap-1.5 px-4 py-2 rounded-full bg-white/10 hover:bg-white/20 backdrop-blur-md text-white/90 hover:text-white transition-all text-sm font-medium border border-white/10 group"
        >
          <ChevronLeftIcon class="w-4 h-4 transition-transform group-hover:-translate-x-1" />
          <span>여행지 목록</span>
        </RouterLink>
      </Container>
    </div>

    <div class="absolute bottom-0 left-0 w-full pb-12">
      <Container>
        <div class="flex gap-2 mb-4">
          <span class="px-3 py-1 rounded-full text-sm font-medium text-white bg-white/20 backdrop-blur-md border border-white/10">
            {{ getCategoryLabel(place.categoryId) }}
          </span>
          <span v-if="place.emotionId !== null" class="px-3 py-1 rounded-full text-sm font-medium text-white bg-indigo-600/80 backdrop-blur-md border border-indigo-500/30">
            {{ getEmotionLabel(place.emotionId) }}
          </span>
        </div>

        <h1 class="text-4xl md:text-6xl font-bold text-white mb-6 leading-tight tracking-tight drop-shadow-sm">
          {{ place.name }}
        </h1>

        <div class="flex items-center gap-4 pt-6 border-t border-white/30 text-white w-full max-w-xl">
          <div class="flex items-center gap-3">
            <img
              :src="place.registrantImage"
              alt="프로필"
              class="w-10 h-10 rounded-full border border-white/50 object-cover"
            >
            <div class="flex flex-col">
              <span class="text-xs opacity-70 uppercase tracking-wider">Curated by</span>
              <span class="text-sm font-semibold">{{ place.registrantName }}</span>
            </div>
          </div>

          <div class="w-px h-8 bg-white/30 mx-2" />

          <div class="flex flex-col">
            <span class="text-xs opacity-70 uppercase tracking-wider">Saved</span>
            <span class="text-sm font-semibold">{{ place.bookmarkCount }} travelers</span>
          </div>
        </div>
      </Container>
    </div>
  </section>
</template>
