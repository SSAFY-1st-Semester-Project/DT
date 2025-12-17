<script setup lang="ts">
import { ChevronRightIcon } from 'lucide-vue-next'
import { RouterLink } from 'vue-router'
import DiaryCard from '@/shared/ui/DiaryCard.vue'
import { useAttractionDiariesQuery } from '../../queries/useAttractionDiariesQuery'

const props = defineProps<{
  placeId: number
}>()

const { data, isPending } = useAttractionDiariesQuery(props.placeId, 1, 2)
</script>

<template>
  <div class="mt-12 border-t border-gray-100 pt-10">
    <div class="flex items-center justify-between mb-6">
      <h3 class="text-xl font-bold flex items-center gap-2">
        <span class="w-8 h-px bg-gray-900" />
        여행자들의 일기
      </h3>

      <RouterLink
        v-if="data?.totalElements"
        :to="`/place/${placeId}/diary`"
        class="text-sm font-medium text-gray-500 hover:text-primary transition-colors h-fit"
      >
        <Button
          variant="ghost"
          class="group flex items-center gap-1 text-sm text-gray-500 hover:text-gray-900 transition-colors group"
        >
          <span>더보기</span>
          <ChevronRightIcon class="w-4 h-4 transition-transform group-hover:translate-x-1" />
        </Button>
      </RouterLink>
    </div>

    <div v-if="isPending" class="grid grid-cols-1 sm:grid-cols-2 gap-6">
      <div v-for="i in 2" :key="i" class="animate-pulse">
        <div class="bg-gray-200 aspect-4/3 rounded-xl mb-3" />
        <div class="h-4 bg-gray-200 rounded w-3/4 mb-2" />
        <div class="h-4 bg-gray-200 rounded w-1/2" />
      </div>
    </div>

    <div
      v-else-if="!data?.totalElements"
      class="flex flex-col items-center justify-center py-10 px-4 border-2 border-dashed border-gray-200 rounded-xl bg-gray-50/50"
    >
      <p class="text-gray-900 font-medium mb-1">
        아직 작성된 일기가 없어요.
      </p>
      <p class="text-sm text-gray-500 mb-4">
        가장 먼저 추억을 남겨보세요!
      </p>
      <RouterLink
        :to="`/diary/write?attractionId=${placeId}`"
        class="text-sm font-semibold text-indigo-600 hover:underline"
      >
        일기 쓰러가기
      </RouterLink>
    </div>

    <div v-else class="grid grid-cols-1 sm:grid-cols-2 gap-6">
      <RouterLink
        v-for="diary in data.content"
        :key="diary.diaryId"
        :to="`/diary/${diary.diaryId}`"
        class="block"
      >
        <DiaryCard :diary="diary" />
      </RouterLink>
    </div>
  </div>
</template>
