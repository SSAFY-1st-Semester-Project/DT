<script setup lang="ts">
import type { Place } from '@/features/discover/types/domain'
import {
  AlertCircleIcon,
  CalendarIcon,
  CameraIcon,
  Loader2Icon,
  LockIcon,
  UnlockIcon,
  UploadCloudIcon,
  XIcon,
} from 'lucide-vue-next'
import { useDiaryCreate } from '../../composables/useDiaryCreate'

const props = defineProps<{
  place: Place
}>()

const emit = defineEmits<{
  (e: 'back'): void
}>()

const {
  form,
  photoPreview,
  fileInputRef,
  contentError,
  isContentValid,
  isFormValid,
  isPending,
  handleFileChange,
  removePhoto,
  handleSubmit,
} = useDiaryCreate(props.place.id)
</script>

<template>
  <div class="animate-in fade-in slide-in-from-bottom-4 duration-500">
    <div class="mb-10 text-center space-y-2">
      <h2 class="text-2xl font-bold text-gray-900 font-serif">
        어떤 추억을 남기셨나요?
      </h2>
      <p class="text-gray-500">
        <span class="font-bold text-indigo-600">{{ place?.name }}</span>에서의 이야기를 들려주세요.
      </p>
    </div>

    <form @submit.prevent="handleSubmit">
      <section class="mb-12">
        <label class="text-lg font-bold mb-4 flex items-center gap-2">
          <CameraIcon class="w-5 h-5 text-gray-400" /> 사진 등록
          <span class="text-xs font-normal text-gray-400 ml-1">(선택)</span>
        </label>

        <div
          v-if="!photoPreview"
          class="w-full aspect-video rounded-xl border-2 border-dashed border-gray-200 hover:border-indigo-500 hover:bg-indigo-50/30 transition-all flex flex-col items-center justify-center cursor-pointer group bg-gray-50/50"
          @click="fileInputRef?.click()"
        >
          <UploadCloudIcon class="w-8 h-8 text-gray-400 mb-2 group-hover:text-indigo-600 transition-colors" />
          <p class="font-medium text-gray-500 group-hover:text-indigo-600 transition-colors">
            클릭하여 사진 업로드
          </p>
        </div>

        <div v-else class="relative w-full aspect-video rounded-xl overflow-hidden shadow-sm group">
          <img :src="photoPreview" class="w-full h-full object-cover" alt="preview">
          <div class="absolute inset-0 bg-black/0 group-hover:bg-black/10 transition-colors" />
          <button
            type="button"
            class="absolute top-4 right-4 p-2 bg-black/50 text-white rounded-full hover:bg-black/70 transition-colors"
            @click="removePhoto"
          >
            <XIcon class="w-5 h-5" />
          </button>
        </div>

        <input ref="fileInputRef" type="file" accept="image/*" class="hidden" @change="handleFileChange">
      </section>

      <section class="mb-12 grid grid-cols-1 md:grid-cols-2 gap-8">
        <div class="group">
          <label class="block text-sm font-bold text-gray-700 mb-2 flex items-center gap-2">
            <CalendarIcon class="w-4 h-4" /> 방문 날짜 <span class="text-red-500">*</span>
          </label>
          <input
            v-model="form.visitDate"
            type="date"
            class="w-full px-4 py-3 bg-gray-50 border border-gray-200 rounded-xl outline-none focus:border-indigo-500 focus:ring-4 focus:ring-indigo-500/10 transition-all text-sm font-medium"
          >
        </div>

        <div>
          <label class="block text-sm font-bold text-gray-700 mb-2">공개 설정</label>
          <div class="flex gap-4 p-1 bg-gray-100 rounded-xl">
            <button
              type="button"
              class="flex-1 flex items-center justify-center gap-2 py-2.5 rounded-lg text-sm font-bold transition-all"
              :class="form.isPublic ? 'bg-white text-indigo-600 shadow-sm' : 'text-gray-500 hover:text-gray-700'"
              @click="form.isPublic = true"
            >
              <UnlockIcon class="w-4 h-4" /> 전체 공개
            </button>
            <button
              type="button"
              class="flex-1 flex items-center justify-center gap-2 py-2.5 rounded-lg text-sm font-bold transition-all"
              :class="!form.isPublic ? 'bg-white text-gray-900 shadow-sm' : 'text-gray-500 hover:text-gray-700'"
              @click="form.isPublic = false"
            >
              <LockIcon class="w-4 h-4" /> 나만 보기
            </button>
          </div>
        </div>
      </section>

      <section class="mb-12">
        <div class="flex justify-between items-end mb-4">
          <label class="text-lg font-bold">일기 내용 <span class="text-red-500">*</span></label>
          <span class="text-xs font-bold" :class="isContentValid ? 'text-indigo-600' : 'text-gray-400'">
            {{ form.content.length }}자 작성
          </span>
        </div>

        <div class="relative">
          <textarea
            v-model="form.content"
            rows="12"
            class="w-full p-6 rounded-2xl bg-gray-50 border-2 border-transparent focus:bg-white focus:border-indigo-500 outline-none resize-none transition-all text-base leading-relaxed placeholder:text-gray-400"
            :class="{ 'border-red-200 bg-red-50': contentError && !isContentValid }"
            placeholder="이 장소에서 어떤 감정을 느꼈나요? 자유롭게 이야기를 기록해보세요."
            @input="contentError = false"
          />
          <div class="absolute bottom-4 right-4 pointer-events-none">
            <p v-if="contentError && !isContentValid" class="text-xs text-red-500 font-bold flex items-center gap-1 bg-white/80 px-2 py-1 rounded-md">
              <AlertCircleIcon class="w-3 h-3" /> 10자 이상 적어주세요
            </p>
          </div>
        </div>
      </section>

      <div class="flex justify-end gap-4 pt-6 border-t border-gray-100">
        <Button
          type="button"
          variant="ghost"
          size="lg"
          @click="emit('back')"
        >
          이전으로
        </Button>
        <Button
          type="submit"
          variant="primary"
          size="lg"
          :disabled="!isFormValid || isPending"
        >
          <Loader2Icon v-if="isPending" class="w-5 h-5 animate-spin mr-2" />
          일기 등록하기
        </Button>
      </div>
    </form>
  </div>
</template>
