<script setup lang="ts">
import {
  BookOpenIcon,
  CameraIcon,
  ChevronRightIcon,
  LogOutIcon,
  MapPinIcon,
  SettingsIcon,
  UserIcon,
} from 'lucide-vue-next'
import { useProfilePage } from '../composables/useProfilePage'

// ✨ 로직 주입 (한 줄로 끝)
const { user, handleEditProfile, handleAppSetting, handleLogout } = useProfilePage()
</script>

<template>
  <div class="min-h-screen bg-white py-12 px-6">
    <div v-if="user" class="max-w-xl mx-auto space-y-12">
      <section class="flex flex-col items-center text-center">
        <div class="relative mb-6 group cursor-pointer" @click="handleEditProfile">
          <div class="w-28 h-28 rounded-full bg-gray-50 flex items-center justify-center overflow-hidden relative ring-1 ring-gray-100">
            <img
              v-if="user.profileImageUrl"
              :src="user.profileImageUrl"
              alt="Profile"
              class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
            >
            <UserIcon v-else class="w-12 h-12 text-gray-300" />
            <div class="absolute inset-0 bg-black/20 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity duration-300">
              <CameraIcon class="w-8 h-8 text-white" />
            </div>
          </div>
        </div>

        <div class="space-y-3">
          <h1 class="text-3xl font-bold text-gray-900 font-serif">
            {{ user.name }}<span class="text-lg"> 님</span>
          </h1>

          <button

            class="text-sm font-medium text-gray-400 hover:text-primary transition-colors flex items-center justify-center gap-1 mx-auto"

            @click="handleEditProfile"
          >
            <SettingsIcon class="w-3.5 h-3.5" />
            프로필 변경
          </button>
        </div>
      </section>

      <section class="grid grid-cols-2 gap-4">
        <router-link to="/me/diary" class="group flex flex-col items-start p-6 rounded-3xl bg-gray-50 hover:bg-primary/5 transition-colors duration-300">
          <div class="mb-4 p-3 bg-white rounded-2xl group-hover:bg-primary group-hover:text-white transition-colors duration-300 text-primary shadow-sm">
            <BookOpenIcon class="w-6 h-6" />
          </div>

          <div>
            <h3 class="font-bold text-gray-900 text-lg group-hover:text-primary transition-colors">
              나의 일기
            </h3>

            <p class="text-xs text-gray-500 mt-1">
              기록한 추억 모아보기
            </p>
          </div>
        </router-link>

        <router-link to="/me/bookmark" class="group flex flex-col items-start p-6 rounded-3xl bg-gray-50 hover:bg-emerald-50 transition-colors duration-300">
          <div class="mb-4 p-3 bg-white rounded-2xl group-hover:bg-emerald-500 group-hover:text-white transition-colors duration-300 text-emerald-600 shadow-sm">
            <MapPinIcon class="w-6 h-6" />
          </div>

          <div>
            <h3 class="font-bold text-gray-900 text-lg group-hover:text-emerald-600 transition-colors">
              저장한 장소
            </h3>

            <p class="text-xs text-gray-500 mt-1">
              찜해둔 여행지 목록
            </p>
          </div>
        </router-link>
      </section>

      <section class="pt-4 border-t border-gray-100">
        <ul class="space-y-2">
          <li>
            <button class="cursor-pointer w-full flex items-center justify-between p-4 hover:bg-gray-50 rounded-xl transition-colors group text-left" @click="handleAppSetting">
              <span class="text-base font-medium text-gray-600 group-hover:text-gray-900">앱 설정</span>

              <ChevronRightIcon class="w-4 h-4 text-gray-300 group-hover:text-gray-500" />
            </button>
          </li>

          <li>
            <button class="cursor-pointer w-full flex items-center justify-between p-4 hover:bg-red-50 rounded-xl transition-colors group text-left" @click="handleLogout">
              <span class="text-base font-medium text-gray-600 group-hover:text-red-500">로그아웃</span>

              <LogOutIcon class="w-4 h-4 text-gray-300 group-hover:text-red-400" />
            </button>
          </li>
        </ul>
      </section>
    </div>
  </div>
</template>
