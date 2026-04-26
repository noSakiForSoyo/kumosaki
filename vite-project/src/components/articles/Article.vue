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
            #{{ tag }}
          </el-tag>
        </div>
      </div>

      <!-- 文章正文（优化后的 Markdown 渲染） -->
      <div class="article-content" v-html="renderedContent"></div>

      <div class="article-navigation">
        <div class="nav-wrap">
          <div v-if="prevArticle" class="nav-item prev" @click="goToArticle(prevArticle.id)">
            <span class="nav-label">← 上一篇</span>
            <span class="nav-title">{{ prevArticle.articleTitle }}</span>
          </div>
          <div v-if="nextArticle" class="nav-item next" @click="goToArticle(nextArticle.id)">
            <span class="nav-label">下一篇 →</span>
            <span class="nav-title">{{ nextArticle.articleTitle }}</span>
          </div>
          <div v-if="!prevArticle && !nextArticle" class="nav-item disabled">暂无更多文章</div>
        </div>
      </div>

      <!-- 评论区占位 -->
      <div class="comment-section">
        <h3>💬 评论区</h3>
        <p class="placeholder">评论功能开发中...</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import {ref, onMounted, computed, watch} from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Calendar, Folder, View } from '@element-plus/icons-vue'
import TopNavBar from '../common/TopNavBar.vue'
import articleApi from '../../../src/api/article.js'
import markdownIt from 'markdown-it'

const route = useRoute()
const router = useRouter()

const article = ref(null)
const prevArticle = ref(null)
const nextArticle = ref(null)

const md = new markdownIt({
  html: true,
  linkify: true,
  typographer: true,
  breaks: true
})

// 安全渲染 Markdown
const renderedContent = computed(() => {
  if (!article.value?.articleContent) return '<p>暂无内容</p>'
  return md.render(article.value.articleContent)
})

const loadArticle = async () => {
  const id = Number(route.params.id)
  if (!id) return

  try {
    const res = await articleApi.getArticle(id)
    console.log(res)
    article.value = res.data.article
    prevArticle.value = res.data.prevArticle || null
    nextArticle.value = res.data.nextArticle || null
  } catch (err) {
    console.error('获取文章详情失败', err)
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

const goToArticle = (id) => {
  router.push(`/articles/${id}`)
}

watch(() => route.params.id, (newId) => {
  if (newId) loadArticle()
})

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
  gap: 12px;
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

.article-navigation {
  margin-top: 80px;
  display: flex;
  justify-content: center;
}
.nav-wrap {
  display: flex;
  gap: 20px;
  width: 100%;
  max-width: 600px;
}
.nav-item {
  flex: 1;
  padding: 20px 24px;
  background: var(--bg-tertiary, #f5f7fa);
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s;
  border: 1px solid var(--border-color, #e0e0e0);
}
.nav-item:hover {
  background: var(--accent-blue, #409eff);
  color: white;
  border-color: transparent;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.2);
}
.nav-label {
  display: block;
  font-size: 13px;
  opacity: 0.7;
  margin-bottom: 6px;
}
.nav-title {
  display: block;
  font-weight: 600;
  font-size: 15px;
  line-height: 1.4;
}
.disabled {
  text-align: center;
  flex: 2;
  cursor: default;
  opacity: 0.5;
}
</style>