<script setup lang="ts">
import Cta from './cta-section/CtaSection.vue'
import FeaturedAttractions from './featured-attractions/FeaturedAttractions.vue'
import HomeHero from './home-hero/HomeHero.vue'
import LatestDiaries from './latest-diaries/LatestDiaries.vue'

const authStore = useAuthStore()
</script>

<template>
  <div class="min-h-screen bg-white">
    <main>
      <HomeHero :is-logged-in="authStore.isAuthenticated" />

      <FeaturedAttractions />
      <div class="h-12" />

      <LatestDiaries />
      <div class="h-12" />

      <Cta />
    </main>
  </div>
</template>
