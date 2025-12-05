<script setup lang="ts">
import HomeHero from './HomeHero.vue'

const authStore = useAuthStore()

</script>

<template>
  <div class="min-h-screen bg-white">
    <main>
      <HomeHero :is-logged-in="authStore.isAuthenticated" />

      <div class="fixed bottom-4 right-4 z-50 flex flex-col items-end gap-2">
        <div class="p-3 bg-black/80 text-white rounded shadow-lg text-xs font-mono max-w-xs overflow-auto max-h-60">
          <div class="mb-1 font-bold text-yellow-300">Auth Store State</div>
          <p>Login: <span :class="authStore.isAuthenticated ? 'text-green-400' : 'text-red-400'">{{ authStore.isAuthenticated }}</span></p>
          
          <div v-if="authStore.user" class="mt-2 border-t border-gray-600 pt-1">
            <p class="text-gray-400">User Info:</p>
            <pre class="whitespace-pre-wrap break-all">{{ authStore.user }}</pre>
          </div>
          <div v-else class="mt-1 text-gray-500">
            No User Data
          </div>
        </div>

        <button
          v-if="authStore.isAuthenticated"
          class="px-4 py-2 bg-red-600 text-white rounded shadow-lg text-sm font-bold hover:bg-red-700 transition"
          @click="authStore.logout"
        >
          Logout
        </button>

        <a
          v-if="!authStore.isAuthenticated"
          href="/login"
          class="px-4 py-2 bg-red-600 text-white rounded shadow-lg text-sm font-bold hover:bg-red-700 transition"
        >
          Login
      </a>
      </div>

      <section class="container mx-auto px-6 py-16">
        <h2 class="text-2xl font-bold mb-6">
          실시간 인기 여행지
        </h2>
        <div class="h-40 bg-gray-100 rounded-lg flex items-center justify-center text-gray-400">
          여행지 리스트 컴포넌트가 들어갈 자리
        </div>
      </section>

      <section class="container mx-auto px-6 py-16 pt-0">
        <h2 class="text-2xl font-bold mb-6">
          최신 공개 일기
        </h2>
        <div class="h-40 bg-gray-100 rounded-lg flex items-center justify-center text-gray-400">
          일기 리스트 컴포넌트가 들어갈 자리
        </div>
      </section>
    </main>
  </div>
</template>