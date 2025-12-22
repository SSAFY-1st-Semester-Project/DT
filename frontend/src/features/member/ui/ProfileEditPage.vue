<!-- eslint-disable no-alert -->
<script setup lang="ts">
import { CameraIcon } from 'lucide-vue-next'
import { onUnmounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/shared/model/auth/useAuthStore'
import { useUpdateProfileMutation } from '../queries/useUpdateProfileMutation'

const router = useRouter()
const authStore = useAuthStore()
const user = authStore.user!

// Mutation Hook 사용
const { mutate, isPending } = useUpdateProfileMutation()

// State
const name = ref(user.name)
const previewUrl = ref<string | null>(user.profileImageUrl)
const selectedFile = ref<File | null>(null)
const fileInputRef = ref<HTMLInputElement | null>(null)

// Handlers
function handleFileChange(event: Event) {
  const input = event.target as HTMLInputElement
  if (input.files && input.files[0]) {
    const file = input.files[0]

    if (!file.type.startsWith('image/')) {
      alert('이미지 파일만 업로드 가능합니다.')
      return
    }

    selectedFile.value = file
    previewUrl.value = URL.createObjectURL(file)
  }
}

function handleSubmit() {
  if (!name.value.trim()) {
    alert('이름을 입력해주세요.')
    return
  }

  mutate(
    {
      name: name.value,
      profileImage: selectedFile.value,
    },
    {
      onSuccess: () => {
        alert('프로필이 수정되었습니다.')
        router.push('/me')
      },
      onError: () => {
        alert('수정에 실패했습니다. 잠시 후 다시 시도해주세요.')
      },
    },
  )
}

function triggerFileInput() {
  fileInputRef.value?.click()
}

onUnmounted(() => {
  if (previewUrl.value && previewUrl.value !== user.profileImageUrl) {
    URL.revokeObjectURL(previewUrl.value)
  }
})
</script>

<template>
  <div class="max-w-md mx-auto py-10 px-6">
    <h1 class="text-2xl font-bold mb-8 text-center">
      프로필 수정
    </h1>

    <form class="space-y-8" @submit.prevent="handleSubmit">
      <div class="flex flex-col items-center">
        <div class="relative group cursor-pointer" @click="triggerFileInput">
          <div class="w-32 h-32 rounded-full overflow-hidden border-2 border-gray-100 bg-gray-50 relative">
            <img
              v-if="previewUrl"
              :src="previewUrl"
              class="w-full h-full object-cover"
            >
            <div v-else class="w-full h-full flex items-center justify-center text-gray-400">
              이미지 없음
            </div>

            <div class="absolute inset-0 bg-black/30 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
              <CameraIcon class="text-white w-8 h-8" />
            </div>
          </div>

          <div class="absolute bottom-0 right-0 bg-white p-2 rounded-full shadow-md border border-gray-100 text-gray-500 group-hover:text-primary transition-colors">
            <CameraIcon class="w-5 h-5" />
          </div>
        </div>

        <input
          ref="fileInputRef"
          type="file"
          accept="image/*"
          class="hidden"
          @change="handleFileChange"
        >
      </div>

      <div class="space-y-2">
        <label class="text-sm font-bold text-gray-700">이름</label>
        <input
          v-model="name"
          type="text"
          class="w-full px-4 py-3 rounded-xl border border-gray-200 focus:border-primary focus:ring-2 focus:ring-primary/20 outline-none transition-all"
          maxlength="20"
        >
      </div>

      <div class="pt-4 flex gap-3 justify-end">
        <Button
          variant="ghost"
          size="lg"
          type="button"
          :disabled="isPending"
          @click="router.back()"
        >
          취소
        </Button>
        <Button
          variant="primary"
          size="lg"
          type="submit"
          :disabled="isPending"
        >
          <svg v-if="isPending" class="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
            <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" />
            <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z" />
          </svg>
          {{ isPending ? '저장 중...' : '저장하기' }}
        </Button>
      </div>
    </form>
  </div>
</template>
