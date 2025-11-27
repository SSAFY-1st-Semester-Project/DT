<script setup lang="ts">
import { useAuthStore } from '@/features/auth/model/store'
import { useRouter } from 'vue-router'

const router = useRouter()
const authStore = useAuthStore()

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}
</script>

<template>
  <div class="p-5 font-sans">
    <div class="border border-gray-300 p-5 max-w-96">
      
      <div v-if="authStore.user">
        <h1 class="text-xl font-bold mb-2">
          Hello, {{ authStore.user.name }}
        </h1>
        
        <div class="border border-gray-300 p-2.5 mb-4 bg-gray-50 text-sm">
           <p class="m-1"><strong>ID:</strong> {{ authStore.user.id }}</p>
        </div>
      </div>

      <div v-else class="py-10 text-center">
        <p class="text-gray-400">Loading profile...</p>
      </div>

      <button 
        @click="handleLogout"
        class="w-full p-2.5 bg-red-600 text-white border-none cursor-pointer text-sm"
      >
        Log out
      </button>
    </div>
  </div>
</template>