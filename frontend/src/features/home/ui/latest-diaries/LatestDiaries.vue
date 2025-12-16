<script setup lang="ts">
import DiaryCard from '@/shared/ui/DiaryCard.vue'
import { useLatestDiariesQuery } from '../../queries/useLatestDiariesQuery'

const { data, isLoading } = useLatestDiariesQuery()
</script>

<template>
  <section class="flex flex-col gap-6 py-4">
    <Container class="py-6">
      <div class="flex flex-col gap-1">
        <h2 class="text-3xl font-bold tracking-tight text-main">
          여행자들의 생생한 기록
        </h2>
        <p class="text-muted">
          다른 여행자들은 어디서 어떤 추억을 쌓았을까요?
        </p>
      </div>
    </Container>

    <div class="relative min-h-[280px] group">
      <div v-if="isLoading" class="px-8 flex gap-x-4 overflow-hidden">
        <div
          v-for="i in 10"
          :key="i"
          class="w-[260px] shrink-0 grow-0"
        >
          <div class="flex flex-col gap-3">
            <div class="w-full aspect-4/3 bg-gray-100 rounded-xl animate-pulse" />

            <div class="px-1 space-y-2">
              <div class="h-4 bg-gray-100 rounded w-full animate-pulse" />
              <div class="h-4 bg-gray-100 rounded w-2/3 animate-pulse" />

              <div class="flex gap-2 mt-1">
                <div class="h-3 bg-gray-100 rounded w-12 animate-pulse" />
                <div class="h-3 bg-gray-100 rounded w-16 animate-pulse" />
              </div>
            </div>
          </div>
        </div>
      </div>

      <Carousel
        v-else
        :opts="{ align: 'start' }"
      >
        <CarouselContent class="gap-x-4">
          <CarouselItem
            v-for="(diary, idx) in data"
            :key="diary.diaryId || idx"
            class="basis-[260px] grow-0 shrink-0"
          >
            <DiaryCard :diary="diary" />
          </CarouselItem>
        </CarouselContent>

        <CarouselPrevious class="absolute left-2 top-1/2 -translate-y-1/2 z-10 hidden group-hover:flex" />
        <CarouselNext class="absolute right-2 top-1/2 -translate-y-1/2 z-10 hidden group-hover:flex" />
      </Carousel>
    </div>
  </section>
</template>
