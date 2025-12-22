<script setup lang="ts">
import { PlusIcon } from 'lucide-vue-next'
</script>

<template>
  <RouterLink to="/place/contribute">
    <div class="group relative w-full p-8 transition-all duration-300">
      <div
        class="flex gap-x-4 pr-10 pl-6 items-center justify-center py-4 text-center rounded-xl border border-dashed transition-all duration-300
             border-transparent bg-white/50 backdrop-blur-md
             group-hover:border-primary/30 group-hover:bg-white group-hover:shadow-[0_-8px_20px_-10px_rgba(0,0,0,0.1)]"
      >
        <div
          class="w-10 h-10 rounded-full flex items-center justify-center transition-all duration-300
                  bg-white/75 shadow-none
                  group-hover:bg-primary/10 group-hover:scale-110 group-hover:shadow-sm"
        >
          <PlusIcon :size="16" class="text-muted/70 group-hover:text-primary transition-colors" />
        </div>

        <div class="flex flex-col">
          <p class="text-sm font-bold text-main group-hover:text-main transition-colors">
            원하는 장소가 없나요?
          </p>

          <p class="text-xs text-main/75 mt-0.5 group-hover:text-primary transition-colors">
            여기를 눌러 직접 등록하기
          </p>
        </div>
      </div>
    </div>
  </RouterLink>
</template>
