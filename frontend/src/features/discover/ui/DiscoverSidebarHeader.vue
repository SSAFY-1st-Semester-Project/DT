<script setup lang="ts">
import { LibraryIcon, Search, SparklesIcon } from 'lucide-vue-next'
import { usePlaceMetadata } from '@/shared/model/usePlaceMetadata'
import { useDiscoverDialogState } from '../model/useDiscoverDialogState'
import { useDiscoverStore } from '../store'

const store = useDiscoverStore()
const { categoryOptions, emotionOptions } = usePlaceMetadata()
const { filters, activeCategoryCount, activeEmotionCount } = storeToRefs(store)

const {
  isTempCategoryActive,
  isTempEmotionActive,
  openCategoryDialog,
  openEmotionDialog,
  toggleTempCategory,
  toggleTempEmotion,
  handleCategorySubmit,
  handleEmotionSubmit,
} = useDiscoverDialogState()
</script>

<template>
  <div class="p-4 sticky top-0 z-40 bg-white/90 backdrop-blur-md border-b border-gray-100 space-y-4">
    <div class="relative group">
      <Search class="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-muted group-focus-within:text-primary transition-colors" />
      <input
        v-model="filters.keyword"
        type="text"
        placeholder="지역, 공간, 감성을 검색해보세요"
        class="w-full pl-11 pr-4 py-3.5 bg-gray-100/80 rounded-full text-sm font-medium text-main placeholder-muted focus:outline-none focus:ring-2 focus:ring-primary focus:bg-white border border-transparent transition-all"
      >
    </div>

    <div class="flex gap-2">
      <DiscoverFilterDialog
        title="카테고리 선택"
        @open="openCategoryDialog"
        @submit="handleCategorySubmit"
      >
        <template #trigger>
          <DiscoverFilterButton :count="activeCategoryCount" active-color="primary">
            <template #icon>
              <LibraryIcon class="w-4 h-4" />
            </template>
            카테고리
          </DiscoverFilterButton>
        </template>
        <div class="flex flex-wrap gap-2">
          <button
            v-for="opt in categoryOptions" :key="opt.id"
            class="px-4 py-2 rounded-full text-sm font-medium border transition-all duration-200"
            :class="isTempCategoryActive(opt.id)
              ? 'border-primary bg-primary text-white shadow-md shadow-primary/20'
              : 'border-gray-200 bg-white text-muted hover:bg-gray-50 hover:border-gray-300'"
            @click="toggleTempCategory(opt.id)"
          >
            {{ opt.label }}
          </button>
        </div>
      </DiscoverFilterDialog>

      <DiscoverFilterDialog
        title="어떤 분위기를 원하세요?"
        @open="openEmotionDialog"
        @submit="handleEmotionSubmit"
      >
        <template #trigger>
          <DiscoverFilterButton :count="activeEmotionCount" active-color="accent">
            <template #icon>
              <SparklesIcon class="w-4 h-4" />
            </template>
            감성 태그
          </DiscoverFilterButton>
        </template>
        <div class="flex flex-wrap gap-2">
          <button
            v-for="opt in emotionOptions" :key="opt.id"
            class="px-4 py-2 rounded-full text-sm font-medium border transition-all duration-200"
            :class="isTempEmotionActive(opt.id)
              ? 'border-accent bg-accent text-white shadow-md shadow-accent/20'
              : 'border-gray-200 bg-white text-muted hover:bg-gray-50 hover:border-gray-300'"
            @click="toggleTempEmotion(opt.id)"
          >
            {{ opt.label }}
          </button>
        </div>
      </DiscoverFilterDialog>
    </div>

    <div class="flex justify-between items-center">
      <label class="flex items-center cursor-pointer select-none group">
        <div class="relative">
          <input
            type="checkbox"
            class="sr-only peer"
            :checked="filters.onlyMine"
            @change="store.toggleOnlyMine()"
          >
          <div class="w-9 h-5 bg-gray-200 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-4 after:w-4 after:transition-all peer-checked:bg-primary" />
        </div>
        <span class="ml-2 text-sm font-semibold text-muted group-hover:text-primary transition-colors">내가 등록한 곳만</span>
      </label>
    </div>
  </div>
</template>
