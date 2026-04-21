<template>
  <div class="article-page">
    <TopNavBar />

    <div class="article-container" v-if="article">
      <!-- 文章头部 -->
      <div class="article-header">
        <h1 class="article-title">{{ article.articleTitle }}</h1>

        <div class="article-meta">
          <span><el-icon><Calendar /></el-icon> {{ formatDate(article.createTime) }}</span>
          <span><el-icon><Folder /></el-icon> {{ article.categoryName || '未分类' }}</span>
          <span><el-icon><View /></el-icon> {{ article.views || 0 }} 阅读</span>
        </div>

        <!-- 标签 -->
        <div class="tags" v-if="article.tagNameList && article.tagNameList.length">
          <el-tag v-for="tag in article.tagNameList" :key="tag" size="small">
            {{ tag }}
          </el-tag>
        </div>
      </div>

      <!-- 文章正文 - 使用 markdown-it 安全渲染 -->
      <div class="article-content" v-html="renderedContent"></div>

      <!-- 上一篇 / 下一篇 -->
      <div class="navigation">
        <div v-if="prevArticle" class="nav-btn prev" @click="goToPrev">
          ← {{ prevArticle.articleTitle }}
        </div>
        <div v-if="nextArticle" class="nav-btn next" @click="goToNext">
          {{ nextArticle.articleTitle }} →
        </div>
      </div>
    </div>

    <div v-else class="loading">加载中...</div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Calendar, Folder, View } from '@element-plus/icons-vue'
import TopNavBar from '../common/TopNavBar.vue'
import articleApi from '../../api/articles.js'
import markdownIt from 'markdown-it'

const route = useRoute()
const router = useRouter()

const article = ref(null)
const prevArticle = ref(null)
const nextArticle = ref(null)

const md = new markdownIt({
  html: true,
  linkify: true,
  typographer: true
})

// 计算属性：安全渲染 Markdown
const renderedContent = computed(() => {
  if (!article.value || !article.value.articleContent) return ''
  return md.render(article.value.articleContent)
})

const loadArticle = async () => {
  const id = Number(route.params.id)
  if (!id) return

  try {
    const res = await articleApi.getArticle(id)
    article.value = res.data
  } catch (err) {
    console.error('获取文章失败', err)
  }
}

const formatDate = (date) => {
  if (!date) return ''
  return new Date(date).toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

const goToPrev = () => {
  if (prevArticle.value) router.push(`/articles/${prevArticle.value.id}`)
}

const goToNext = () => {
  if (nextArticle.value) router.push(`/articles/${nextArticle.value.id}`)
}

onMounted(() => {
  loadArticle()
})
</script>

<style scoped>
.article-page {
  background: var(--bg-primary);
  min-height: 100vh;
}

.article-container {
  max-width: 860px;
  margin: 0 auto;
  padding: 80px 20px 120px;
}

.article-header {
  text-align: center;
  margin-bottom: 60px;
}

.article-title {
  font-size: 2.6rem;
  font-weight: 700;
  line-height: 1.3;
  color: var(--text-primary);
  margin-bottom: 24px;
}

.article-meta {
  display: flex;
  justify-content: center;
  gap: 30px;
  color: var(--text-secondary);
  font-size: 15px;
  margin-bottom: 40px;
}

.tags {
  display: flex;
  justify-content: center;
  gap: 10px;
  flex-wrap: wrap;
}

.article-content {
  font-size: 17px;
  line-height: 1.9;
  color: var(--text-primary);
  background: var(--bg-secondary);
  padding: 50px;
  border-radius: 16px;
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.1);
}

.navigation {
  display: flex;
  justify-content: space-between;
  margin-top: 80px;
  gap: 20px;
}

.nav-btn {
  flex: 1;
  padding: 16px 20px;
  background: var(--bg-tertiary);
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.3s;
  color: var(--text-primary);
}

.nav-btn:hover {
  background: var(--accent-blue);
  color: white;
}
</style>