<template>
  <div class="article-list">
    <div v-if="loading" class="loading-state" aria-live="polite">
      <el-icon class="spin"><Loading /></el-icon>
      <span>加载中…</span>
    </div>
    <template v-else>
      <div v-if="!articles.length" class="empty-state">暂无文章，换个分类或稍后再来。</div>
      <div
        v-for="(article, index) in articles"
        :key="article.id"
        class="article-item"
        :style="{ '--stagger': index }"
      >
        <ArticleCard :article="article" />
      </div>
    </template>
  </div>
</template>

<script setup>
import ArticleCard from '../common/ArticleCard.vue'
import { Loading } from '@element-plus/icons-vue'

defineProps({
  articles: { type: Array, default: () => [] },
  loading: { type: Boolean, default: false },
})
</script>

<style scoped>
.article-list {
  width: 100%;
}

.article-item {
  animation: list-rise 0.55s cubic-bezier(0.16, 1, 0.3, 1) backwards;
  animation-delay: calc(0.04s * min(var(--stagger, 0), 12));
}

@keyframes list-rise {
  from {
    opacity: 0;
    transform: translateY(12px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@media (prefers-reduced-motion: reduce) {
  .article-item {
    animation: none;
  }
}

.loading-state,
.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 12px;
  text-align: center;
  padding: 56px 16px;
  color: var(--text-secondary);
  font-size: 15px;
}

.loading-state .spin {
  font-size: 28px;
  animation: spin 0.9s linear infinite;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}
</style>