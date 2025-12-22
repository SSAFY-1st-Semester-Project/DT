<script setup lang="ts">
import {
  BookOpenIcon,
  CompassIcon,
  MenuIcon,
  XIcon,
} from 'lucide-vue-next'
import { useAuthStore } from '@/shared/model/auth/useAuthStore'

const route = useRoute()
const authStore = useAuthStore()
// store에 isInitialized가 추가되었다고 가정
const { user, isAuthenticated, isInitialized } = storeToRefs(authStore)

const isMobileMenuOpen = ref(false)

// 초기화 여부를 기준으로 로딩 상태 판단
const isAuthLoading = computed(() => !isInitialized.value)

const navItems = computed(() => {
  if (!isAuthenticated.value)
    return []

  return [
    { name: '홈', path: '/', icon: CompassIcon },
    { name: '둘러보기', path: '/place', icon: CompassIcon },
    { name: '내 기록', path: '/me', icon: BookOpenIcon },
  ]
})

function isActive(path: string) {
  if (path === '/')
    return route.path === '/'
  return route.path.startsWith(path)
}

function toggleMenu() {
  isMobileMenuOpen.value = !isMobileMenuOpen.value
}

function closeMenu() {
  isMobileMenuOpen.value = false
}
</script>

<template>
  <header class="sticky top-0 z-50 w-full bg-white/80 backdrop-blur-md border-b border-gray-100">
    <div class="max-w-7xl mx-auto px-6 h-16 flex items-center justify-between">
      <router-link to="/" class="text-xl font-bold font-serif text-gray-900 flex items-center gap-2" @click="closeMenu">
        <span class="text-primary">Travel</span>Diary.
      </router-link>

      <nav class="hidden md:flex items-center gap-8">
        <template v-if="!isAuthLoading">
          <router-link
            v-for="item in navItems"
            :key="item.path"
            :to="item.path"
            class="text-sm font-medium transition-colors flex items-center gap-1.5"
            :class="isActive(item.path) ? 'text-primary font-bold' : 'text-gray-500 hover:text-primary'"
          >
            {{ item.name }}
          </router-link>
        </template>
      </nav>

      <div class="hidden md:flex items-center gap-4">
        <div v-if="isAuthLoading" class="flex items-center gap-3 animate-pulse">
          <div class="hidden lg:block space-y-1.5 text-right">
            <div class="h-3 w-16 bg-gray-200 rounded ml-auto" />
            <div class="h-3 w-10 bg-gray-200 rounded ml-auto" />
          </div>
          <div class="w-9 h-9 rounded-full bg-gray-200" />
        </div>

        <template v-else-if="isAuthenticated && user">
          <router-link to="/me" class="flex items-center gap-2 group p-1">
            <div class="text-right hidden lg:block">
              <p class="text-xs text-gray-500">
                환영합니다
              </p>
              <p class="text-sm font-bold text-gray-900">
                {{ user.name }}님
              </p>
            </div>
            <div class="w-9 h-9 rounded-full bg-gray-100 ring-2 ring-transparent group-hover:ring-primary/20 transition-all overflow-hidden">
              <img v-if="user.profileImageUrl" :src="user.profileImageUrl" class="w-full h-full object-cover">
              <div v-else class="w-full h-full flex items-center justify-center bg-primary/10 text-primary font-bold">
                {{ user.name.charAt(0) }}
              </div>
            </div>
          </router-link>
        </template>

        <template v-else>
          <router-link
            to="/login"
            class="px-5 py-2.5 bg-primary text-white text-sm font-bold rounded-full hover:bg-primary/90 transition-all shadow-sm shadow-primary/30"
          >
            로그인하기
          </router-link>
        </template>
      </div>

      <div v-if="isAuthLoading" class="md:hidden">
        <div class="w-8 h-8 bg-gray-200 rounded animate-pulse" />
      </div>

      <button
        v-else-if="isAuthenticated"
        class="md:hidden p-2 -mr-2 text-gray-600"
        @click="toggleMenu"
      >
        <XIcon v-if="isMobileMenuOpen" class="w-6 h-6" />
        <MenuIcon v-else class="w-6 h-6" />
      </button>

      <div v-else class="md:hidden">
        <router-link to="/login" class="text-sm font-bold text-primary">
          로그인
        </router-link>
      </div>
    </div>

    <div v-if="isMobileMenuOpen && isAuthenticated && !isAuthLoading" class="md:hidden border-t border-gray-100 bg-white absolute w-full left-0 shadow-lg">
      <div class="px-6 py-4 space-y-4">
        <router-link
          v-for="item in navItems"
          :key="item.path"
          :to="item.path"
          class="flex items-center gap-3 text-base font-medium p-2 rounded-lg transition-colors"
          :class="isActive(item.path) ? 'text-primary bg-primary/5 font-bold' : 'text-gray-600 hover:bg-gray-50'"
          @click="closeMenu"
        >
          <component :is="item.icon" class="w-5 h-5" />
          {{ item.name }}
        </router-link>

        <div class="h-px bg-gray-100 my-2" />

        <div v-if="user" class="flex flex-col gap-2">
          <router-link
            to="/me"
            class="flex items-center gap-3 p-2 rounded-lg hover:bg-gray-50 transition-colors"
            @click="closeMenu"
          >
            <div class="w-8 h-8 rounded-full bg-gray-200 overflow-hidden">
              <img v-if="user.profileImageUrl" :src="user.profileImageUrl" class="w-full h-full object-cover">
            </div>
            <span class="font-bold text-gray-900">마이페이지</span>
          </router-link>
        </div>
      </div>
    </div>
  </header>
</template>
