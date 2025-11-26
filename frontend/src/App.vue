<script setup lang="ts">
import { useQuery } from '@tanstack/vue-query'
import { api } from './lib/api'

const query = useQuery({
  queryKey: ['users'],
  queryFn: () => api.get('test').json(),
})
</script>

<template>
  <div class="flex flex-col items-center justify-center min-h-dvh">
    <h1 class="text-xl mb-2">
      Project <span class="text-pink-500 font-bold">DT</span>
    </h1>
    <pre class="bg-gray-100 p-4 rounded">{{ query.data }}</pre>
  </div>
</template>
