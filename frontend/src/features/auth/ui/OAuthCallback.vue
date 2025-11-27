<script setup lang="ts">
import { onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '../model/store'
import { authApi } from '@/features/auth/api'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

onMounted(async () => {
  const { accessToken, error } = route.query

  if (error || !accessToken) {
    alert('Failed to login.')
    router.replace('/login')
    return
  }

  try {
    // Store the token first so the API client interceptor can use it.
    authStore.setAccessToken(accessToken as string)

    const user = await authApi.getMe()
    authStore.setUser(user)

    router.replace('/')
  } catch (err) {
    alert('Failed to process login details.')
    console.log(err)
    
    authStore.logout()
    router.replace('/login')
  }
})
</script>

<template>
  <div class="flex flex-col items-center justify-center min-h-screen bg-gray-50">
    <h2 class="text-xl font-semibold text-gray-800">Processing Login...</h2>
    <p class="mt-2 text-sm text-gray-500">Please wait while we retrieve your information.</p>
  </div>
</template>