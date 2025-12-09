<script setup lang="ts">
import type { SortOption } from '../../types/domain'
import { useFeaturedAttractionsQuery } from '../../queries/useFeatureAttractionsQuery'
import AttractionCard from './AttractionCard.vue'
import SortToggle from './SortToggle.vue'

const sortOption = ref<SortOption>('popular')
const { data, isLoading } = useFeaturedAttractionsQuery(sortOption)
</script>

<template>
  <section class="flex flex-col py-4">
    <Container class="py-6">
      <div class="space-y-4 md:flex md:justify-between md:items-center">
        <div class="flex flex-col gap-1">
          <h2 class="text-3xl font-bold tracking-tight text-main">
            주목할 여행지들
          </h2>
          <p class="text-muted">
            어디로 떠날지 고민된다면 주목하세요.
          </p>
        </div>
        <SortToggle v-model="sortOption" class="ml-auto" />
      </div>
    </Container>

    <div class="relative min-h-[280px] group">
      <div v-if="isLoading" class="px-8 flex gap-x-4 overflow-hidden">
        <div
          v-for="i in 10"
          :key="i"
          class="w-[200px] shrink-0 grow-0"
        >
          <div class="flex flex-col gap-2">
            <div class="w-full aspect-3/4 bg-gray-100 rounded-xl animate-pulse" />

            <div class="px-1 space-y-2">
              <div class="h-5 bg-gray-100 rounded w-3/4 animate-pulse" />
              <div class="h-4 bg-gray-100 rounded w-1/2 animate-pulse" />
            </div>
          </div>
        </div>
      </div>

      <Carousel
        v-else
        class="w-full"
        :opts="{ align: 'start' }"
      >
        <CarouselContent class="gap-x-4">
          <CarouselItem
            v-for="attraction in data"
            :key="attraction.attractionId"
            class="basis-[200px] grow-0 shrink-0"
          >
            <AttractionCard :attraction="attraction" />
          </CarouselItem>
        </CarouselContent>

        <CarouselPrevious class="absolute left-4 top-1/2 -translate-y-1/2 z-10 hidden group-hover:flex" />
        <CarouselNext class="absolute right-4 top-1/2 -translate-y-1/2 z-10 hidden group-hover:flex" />
      </Carousel>
    </div>
  </section>
</template>
