<script setup lang="ts">
import TheFooter from './TheFooter.vue'
import TheHeader from './TheHeader.vue'

const route = useRoute()

const showLayout = computed(() => !route.meta.hideLayout)
const showFooter = computed(() => showLayout.value && !route.meta.hideFooter)
</script>

<template>
  <div class="min-h-screen flex flex-col bg-white">
    <TheHeader v-if="showLayout" />

    <main class="flex-1 w-full">
      <slot />
    </main>

    <TheFooter v-if="showFooter" />
  </div>
</template>
