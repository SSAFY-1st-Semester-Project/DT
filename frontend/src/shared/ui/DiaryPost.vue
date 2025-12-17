<script setup lang="ts">
export interface DiaryDetail {
  diaryId: number
  memberId: number
  memberName: string
  visitDate: Date
  photo: string
  content: string
}

const props = defineProps<{
  diary: DiaryDetail
}>()

const dateObj = computed(() => {
  const d = new Date(props.diary.visitDate)
  return {
    year: d.getFullYear(),
    month: d.toLocaleString('en-US', { month: 'short' }).toUpperCase(), // DEC
    day: String(d.getDate()).padStart(2, '0'), // 05
    full: `${d.getFullYear()}.${d.getMonth() + 1}.${d.getDate()}`,
  }
})
</script>

<template>
  <article class="flex flex-col md:flex-row gap-6 md:gap-10 py-8 border-b border-gray-100 last:border-0">
    <div class="shrink-0 flex md:flex-col items-center md:items-start gap-2 md:gap-0 text-gray-400 font-serif select-none">
      <span class="text-3xl md:text-5xl font-bold text-gray-800">{{ dateObj.day }}</span>
      <div class="flex items-center md:flex-col gap-2 md:gap-0">
        <span class="text-sm md:text-xl font-medium tracking-widest">{{ dateObj.month }}</span>
        <span class="text-xs md:text-sm text-gray-300">{{ dateObj.year }}</span>
      </div>
    </div>

    <div class="flex-1 min-w-0">
      <div class="flex items-center gap-2 mb-6">
        <div class="w-8 h-8 rounded-full bg-indigo-100 flex items-center justify-center text-xs font-bold text-indigo-600">
          {{ props.diary.memberName.charAt(0) }}
        </div>
        <span class="text-sm font-semibold text-gray-700">{{ props.diary.memberName }}</span>
        <span class="text-xs text-gray-400">의 기록</span>
      </div>

      <div
        v-if="props.diary.photo"
        class="mb-8 rounded-lg overflow-hidden bg-gray-50 border border-gray-100 shadow-sm max-w-lg aspect-square relative group"
      >
        <img
          :src="props.diary.photo"
          :alt="`${diary.memberName}의 사진`"
          class="w-full h-full object-cover transition-transform duration-500 group-hover:scale-105"
          loading="lazy"
        >

        <div class="absolute inset-0 bg-black/0 transition-colors pointer-events-none" />
      </div>

      <p class="text-gray-800 leading-8 text-lg whitespace-pre-wrap font-serif">
        {{ props.diary.content }}
      </p>
    </div>
  </article>
</template>
