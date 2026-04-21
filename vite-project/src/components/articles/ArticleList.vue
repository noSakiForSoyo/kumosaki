<template>
  <div class="article-list">
    <TopArticles :articles="topArticles" />

    <div v-for="article in articles" :key="article.id" class="article-item">
      <ArticleCard :article="article" />
    </div>

  </div>
</template>

<script setup>
import { defineProps } from 'vue'
import ArticleCard from '../common/ArticleCard.vue'
import TopArticles from './TopArticles.vue'
import { Loading } from '@element-plus/icons-vue'

const props = defineProps({
  articles: { type: Array, default: () => [] },
  topArticles: { type: Array, default: () => [] },
  loading: { type: Boolean, default: false },
  hasMore: { type: Boolean, default: true }
})
</script>

<style scoped>
.article-list {
  width: 100%;
}

.loading-state, .empty-state {
  text-align: center;
  padding: 60px 0;
  color: var(--text-secondary);
}
</style>