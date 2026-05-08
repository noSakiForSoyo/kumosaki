<template>
  <el-card class="article-card" shadow="hover" :body-style="{ padding: '0' }">
    <div class="article-wrapper">
      <!-- 封面图 -->
      <div class="article-cover">
        <router-link :to="`/articles/${article.id}`">
          <el-image
              :src="article.articleCover"
              fit="cover"
              lazy
              class="cover-img"
          />
        </router-link>
      </div>

      <!-- 文章信息 -->
      <div class="article-content">
        <router-link :to="`/articles/${article.id}`" class="article-title">
          {{ article.articleTitle }}
        </router-link>

        <!-- 文章摘要 -->
        <div class="article-summary">
          {{ getSummary(article) }}
        </div>

        <!-- 文章元信息 -->
        <div class="article-meta">
          <span v-if="article.isTop" class="top-tag">置顶</span>

          <span class="meta-item">
            <el-icon><Calendar /></el-icon>
            {{ formatDate(article.createTime) }}
          </span>

          <span class="meta-item">
            <el-icon><Folder /></el-icon>
            {{ article.categoryName || '未分类' }}
          </span>

          <span class="meta-item">
            <el-icon><View /></el-icon>
            {{ article.views || 0 }} 阅读
          </span>
        </div>
      </div>
    </div>
  </el-card>
</template>

<script setup>
import { Calendar, Folder, View } from '@element-plus/icons-vue'
import { defineProps } from 'vue'

const props = defineProps({
  article: {
    type: Object,
    required: true
  }
})

const formatDate = (date) => {
  if (!date) return ''
  return new Date(date).toLocaleDateString('zh-CN')
}

const getSummary = (article) => {
  if (article.articleSummary) return article.articleSummary;
  if (article.articleContent) {
    const text = article.articleContent.replace(/<[^>]+>/g, '').trim();
    return text.length > 150 ? text.substring(0, 150) + '...' : text;
  }
  return '暂无摘要';
};
</script>

<style scoped>
.article-card {
  position: relative;
  margin-bottom: 20px;
  border-radius: var(--radius-lg, 14px);
  overflow: hidden;
  border: 1px solid transparent;
  background:
    linear-gradient(var(--bg-secondary), var(--bg-secondary)) padding-box,
    linear-gradient(135deg, var(--card-edge-a), var(--card-edge-b), var(--card-edge-c)) border-box;
  transition:
    transform 0.35s cubic-bezier(0.16, 1, 0.3, 1),
    box-shadow 0.35s ease,
    filter 0.35s ease;
}

.article-card::before {
  content: '';
  position: absolute;
  inset: 0;
  border-radius: inherit;
  box-shadow: var(--card-inset-line);
  pointer-events: none;
  z-index: 2;
}

.article-card :deep(.el-card__body) {
  position: relative;
  z-index: 1;
}

.article-card::after {
  content: '';
  position: absolute;
  inset: -40% -60%;
  background: var(--card-shine-stripe);
  transform: translateX(-100%) rotate(8deg);
  transition: transform 0.75s cubic-bezier(0.16, 1, 0.3, 1);
  pointer-events: none;
  z-index: 3;
  mix-blend-mode: var(--card-shine-blend);
}

.article-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--card-hover-shadow);
}

.article-card:hover::after {
  transform: translateX(100%) rotate(8deg);
}

.article-card:hover :deep(.cover-img img),
.article-card:hover :deep(.el-image__inner) {
  transform: scale(1.06);
}

@media (prefers-reduced-motion: reduce) {
  .article-card::after {
    display: none;
  }

  .article-card:hover {
    transform: translateY(-2px);
  }
}

.article-wrapper {
  position: relative;
  z-index: 1;
  display: flex;
  min-height: 200px;
  background: var(--bg-secondary);
}

.article-cover {
  width: 42%;
  min-width: 140px;
  overflow: hidden;
  background: var(--bg-tertiary);
}

.cover-img {
  width: 100%;
  height: 100%;
  min-height: 180px;
}

.cover-img :deep(img),
.cover-img :deep(.el-image__inner) {
  transition: transform 0.55s cubic-bezier(0.16, 1, 0.3, 1);
}


.article-content {
  flex: 1;
  padding: 20px 24px;
  display: flex;
  flex-direction: column;
}

.article-title {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  line-height: 1.4;
  margin-bottom: 12px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  text-decoration: none;
}

.article-title:hover {
  color: var(--accent-blue);
}

.article-summary {
  flex: 1;
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.7;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 16px;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  font-size: 13px;
  color: var(--text-secondary);
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 4px;
}

.top-tag {
  color: var(--accent-warm, #ff9b4a);
  font-weight: 600;
  margin-right: 8px;
}

@media (max-width: 640px) {
  .article-wrapper {
    flex-direction: column;
    min-height: unset;
  }

  .article-cover {
    width: 100%;
    min-width: unset;
    height: 200px;
  }

  .cover-img {
    min-height: 200px;
  }

  .article-content {
    padding: 18px 18px 20px;
  }

  .article-meta {
    flex-wrap: wrap;
    gap: 10px 14px;
  }
}
</style>