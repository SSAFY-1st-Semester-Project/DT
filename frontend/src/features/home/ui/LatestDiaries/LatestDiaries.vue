<script setup lang="ts">
const { data, isLoading } = useLatestDiaries()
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
      <div v-if="isLoading" class="flex gap-4 overflow-hidden px-1">
        <div v-for="i in 4" :key="i" class="w-[260px] h-[300px] bg-gray-100 rounded-xl animate-pulse shrink-0" />
      </div>

      <Carousel
        v-else
        class="w-full"
        :opts="{ align: 'start' }"
      >
        <CarouselContent class="gap-x-4 ml-4">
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
