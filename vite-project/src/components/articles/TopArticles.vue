<template>
  <div v-if="articles && articles.length > 0" class="top-articles">
    <div class="top-header">
      <el-icon><Top /></el-icon>
      <span>置顶文章</span>
    </div>

    <div class="top-list">
      <router-link
          v-for="article in articles"
          :key="article.id"
          :to="`/articles/${article.id}`"
          class="top-item"
      >
        <div class="top-cover">
          <el-image :src="article.articleCover" fit="cover" lazy />
        </div>
        <div class="top-title">{{ article.articleTitle }}</div>
      </router-link>
    </div>
  </div>
</template>

<script setup>
import { Top } from '@element-plus/icons-vue'
import { defineProps } from 'vue'

const props = defineProps({
  articles: {
    type: Array,
    default: () => []
  }
})
</script>

<style scoped>
.top-articles {
  margin-bottom: 32px;
}

.top-header {
  position: relative;
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 18px;
  padding-bottom: 14px;
  background: linear-gradient(92deg, var(--accent-blue), var(--accent-purple), rgba(63, 185, 80, 0.85));
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
}

.top-header::after {
  content: '';
  position: absolute;
  left: 0;
  right: 0;
  bottom: 0;
  height: 2px;
  border-radius: 999px;
  background: linear-gradient(
    90deg,
    rgba(108, 182, 255, 0.15),
    rgba(108, 182, 255, 0.75),
    rgba(163, 113, 247, 0.65),
    rgba(63, 185, 80, 0.45),
    rgba(63, 185, 80, 0.08)
  );
  box-shadow: 0 0 18px rgba(108, 182, 255, 0.25);
}

html[data-theme='light'] .top-header::after {
  background: linear-gradient(
    90deg,
    rgba(9, 105, 218, 0.08),
    rgba(9, 105, 218, 0.35),
    rgba(130, 80, 223, 0.28),
    rgba(26, 127, 55, 0.2),
    rgba(26, 127, 55, 0.06)
  );
  box-shadow: none;
}

.top-list {
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}

.top-item {
  flex: 1;
  min-width: 280px;
  display: flex;
  gap: 12px;
  text-decoration: none;
  padding: 14px 14px 14px 16px;
  border-radius: 12px;
  position: relative;
  isolation: isolate;
  background: var(--surface-glass);
  border: 1px solid var(--surface-glass-border);
  backdrop-filter: blur(10px) saturate(130%);
  box-shadow: var(--surface-glass-shadow);
  transition:
    transform 0.35s cubic-bezier(0.16, 1, 0.3, 1),
    border-color 0.35s ease,
    box-shadow 0.35s ease,
    background 0.35s ease;
  animation: top-card-in 0.65s cubic-bezier(0.16, 1, 0.3, 1) backwards;
}

.top-item:nth-child(1) {
  animation-delay: 0.04s;
}

.top-item:nth-child(2) {
  animation-delay: 0.1s;
}

.top-item:nth-child(3) {
  animation-delay: 0.16s;
}

.top-item:nth-child(n + 4) {
  animation-delay: 0.22s;
}

@keyframes top-card-in {
  from {
    opacity: 0;
    transform: translateY(14px);
    filter: blur(4px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
    filter: blur(0);
  }
}

@media (prefers-reduced-motion: reduce) {
  .top-item {
    animation: none;
  }
}

.top-item::before {
  content: '';
  position: absolute;
  inset: 0;
  border-radius: inherit;
  padding: 1px;
  background: var(--pinned-edge);
  -webkit-mask:
    linear-gradient(#fff 0 0) content-box,
    linear-gradient(#fff 0 0);
  mask:
    linear-gradient(#fff 0 0) content-box,
    linear-gradient(#fff 0 0);
  -webkit-mask-composite: xor;
  mask-composite: exclude;
  opacity: 0.45;
  pointer-events: none;
  transition: opacity 0.35s ease;
}

html[data-theme='light'] .top-item::before {
  opacity: 0.28;
}

.top-item:hover {
  transform: translateY(-3px);
  border-color: var(--accent-blue);
  background: var(--surface-glass-hover);
  box-shadow: var(--surface-hover-shadow);
}

.top-item:hover::before {
  opacity: 0.9;
}

.top-cover {
  width: 90px;
  height: 90px;
  border-radius: 8px;
  overflow: hidden;
  flex-shrink: 0;
}

.top-title {
  font-size: 15px;
  font-weight: 500;
  color: var(--text-primary);
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>