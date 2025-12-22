<script setup lang="ts">
import { MapPinIcon } from 'lucide-vue-next'

const API_URL = import.meta.env.VITE_API_URL
</script>

<template>
  <div class="min-h-screen flex w-full bg-white">
    <div class="hidden lg:flex w-1/2 relative bg-gray-900 overflow-hidden">
      <div class="absolute inset-0">
        <img
          src="/assets/home-hero.jpg"
          alt="Travel Background"
          class="w-full h-full object-cover opacity-80"
        >
        <div class="absolute inset-0 bg-linear-to-t from-black/80 via-black/20 to-transparent" />
      </div>

      <div class="relative z-10 w-full p-12 flex flex-col justify-between text-white">
        <div class="flex items-center gap-2 text-white/90 font-serif">
          <MapPinIcon class="w-6 h-6" />
          <span class="text-lg font-bold tracking-wide">TravelDiary.</span>
        </div>

        <div class="space-y-6 max-w-lg">
          <h2 class="text-5xl font-serif font-bold leading-tight">
            모든 여행의 순간을<br>
            기록하다.
          </h2>
          <p class="text-lg text-gray-300 font-light leading-relaxed">
            스쳐 지나가는 풍경부터 잊지 못할 감정까지.<br>
            당신의 소중한 여정을 지도 위에 남겨보세요.
          </p>
        </div>

        <div class="text-sm text-gray-500">
          © 2025 Travel Diary. All rights reserved.
        </div>
      </div>
    </div>

    <div class="w-full lg:w-1/2 flex items-center justify-center p-8 lg:p-12">
      <div class="w-full max-w-md space-y-10">
        <div class="lg:hidden flex items-center gap-2 font-serif text-gray-900 mb-8">
          <span class="text-primary font-bold text-xl">Travel</span>Diary.
        </div>

        <div class="space-y-3">
          <h1 class="text-3xl font-bold text-gray-900 font-serif">
            반가워요! 👋
          </h1>
          <p class="text-gray-500">
            서비스 이용을 위해 로그인해 주세요.
          </p>
        </div>

        <div class="space-y-4">
          <a
            :href="`${API_URL}/oauth2/authorization/google`"
            class="flex items-center justify-center gap-3 w-full py-3.5 px-4 bg-white border border-gray-200 rounded-xl hover:bg-gray-50 hover:border-gray-300 transition-all duration-200 shadow-sm group"
          >
            <svg class="w-5 h-5" viewBox="0 0 24 24">
              <path
                d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z"
                fill="#4285F4"
              />
              <path
                d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z"
                fill="#34A853"
              />
              <path
                d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z"
                fill="#FBBC05"
              />
              <path
                d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z"
                fill="#EA4335"
              />
            </svg>
            <span class="text-gray-700 font-medium group-hover:text-gray-900">Google로 계속하기</span>
          </a>
        </div>

        <p class="text-xs text-center text-gray-400 leading-relaxed px-6">
          로그인 시
          <a href="#" class="underline hover:text-gray-600">이용약관</a> 및
          <a href="#" class="underline hover:text-gray-600">개인정보처리방침</a>에 동의하게 됩니다.
        </p>
      </div>
    </div>
  </div>
</template>
