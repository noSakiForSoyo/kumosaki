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
  margin-bottom: 20px;
  border-radius: 12px;
  overflow: hidden;
  transition: all 0.3s;
}

.article-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

.article-wrapper {
  display: flex;
  height: 220px;
}

.article-cover {
  width: 45%;
  overflow: hidden;
}

.cover-img {
  width: 100%;
  height: 100%;
  transition: transform 0.4s;
}

.article-card:hover .cover-img {
  transform: scale(1.08);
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
  color: #ff7242;
  font-weight: 600;
  margin-right: 8px;
}
</style>