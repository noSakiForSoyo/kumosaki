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
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: 600;
  color: var(--accent-blue);
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 2px solid var(--accent-blue);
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
  padding: 12px;
  border-radius: 10px;
  transition: all 0.3s;
  background: var(--bg-secondary);
}

.top-item:hover {
  background: var(--bg-tertiary);
  transform: translateY(-2px);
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