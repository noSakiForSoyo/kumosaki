<template>
  <div class="article-page">
    <TopNavBar @trigger-search="onSearch" />

    <el-dialog v-model="searchOpen" title="搜索文章" width="520px" :close-on-click-modal="true">
      <el-input
        v-model="searchKeyword"
        placeholder="请输入文章标题关键词…"
        clearable
        size="large"
        @keyup.enter="runSearch"
      />
      <template #footer>
        <el-button @click="searchOpen = false">取消</el-button>
        <el-button type="primary" :loading="searching" @click="runSearch">搜索</el-button>
      </template>
    </el-dialog>

    <div class="article-page-bg" aria-hidden="true">
      <div class="article-page-glow" />
    </div>

    <div v-if="article" class="article-layout">
      <main class="article-main">
        <div v-if="article.articleCover" class="article-cover-wrap">
          <el-image :src="article.articleCover" fit="cover" class="article-cover-img" />
          <div class="article-cover-scrim" />
        </div>

        <header class="article-hero">
          <h1 class="article-h1">{{ article.articleTitle }}</h1>
          <div class="article-meta-row">
            <span class="meta-pill">
              <el-icon><Calendar /></el-icon>
              {{ formatDate(article.createTime) }}
            </span>
            <span class="meta-pill">
              <el-icon><Folder /></el-icon>
              {{ article.categoryName || '未分类' }}
            </span>
            <span class="meta-pill">
              <el-icon><View /></el-icon>
              {{ article.views || 0 }} 阅读
            </span>
          </div>
          <div v-if="article.tagNameList && article.tagNameList.length" class="tag-row">
            <span v-for="tag in article.tagNameList" :key="tag" class="tag-chip">#{{ tag }}</span>
          </div>
        </header>

        <article class="article-body">
          <div class="article-prose" v-html="renderedContent" />
        </article>

        <nav class="article-nav" aria-label="文章前后篇">
          <div class="nav-grid">
            <button
              v-if="prevArticle"
              type="button"
              class="nav-card prev"
              @click="goToArticle(prevArticle.id)"
            >
              <span class="nav-dir">上一篇</span>
              <span class="nav-name">{{ prevArticle.articleTitle }}</span>
            </button>
            <button
              v-if="nextArticle"
              type="button"
              class="nav-card next"
              @click="goToArticle(nextArticle.id)"
            >
              <span class="nav-dir">下一篇</span>
              <span class="nav-name">{{ nextArticle.articleTitle }}</span>
            </button>
          </div>
        </nav>

        <section class="comment-section">
          <h2 class="comment-heading">评论</h2>
          <CommentCard :article-id="article.id" />
        </section>
      </main>

      <aside class="article-sidebar">
        <BlogSidebar :blog-info="blogInfo" :notices="notices" />
      </aside>
    </div>

    <div v-else class="article-loading">
      <el-skeleton :rows="10" animated />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Calendar, Folder, View } from '@element-plus/icons-vue'
import TopNavBar from '../common/TopNavBar.vue'
import BlogSidebar from '../../view/BlogSidebar.vue'
import CommentCard from '../comment/CommentCard.vue'
import articleApi from '../../api/article.js'
import blogApi from '../../api/blog.js'
import markdownIt from 'markdown-it'
import markdownItHighlightjs from 'markdown-it-highlightjs'
import hljs from 'highlight.js'
import 'highlight.js/styles/github.css'

const route = useRoute()
const router = useRouter()

const article = ref(null)
const prevArticle = ref(null)
const nextArticle = ref(null)
const blogInfo = ref({})
const notices = ref([])

const searchOpen = ref(false)
const searchKeyword = ref('')
const searching = ref(false)

const onSearch = () => {
  searchOpen.value = true
}

const runSearch = () => {
  const q = searchKeyword.value?.trim()
  searchOpen.value = false
  if (!q) {
    router.push('/home')
    return
  }
  searching.value = true
  router.push({ path: '/home', query: { q } }).finally(() => {
    searching.value = false
  })
}

const md = new markdownIt({
  html: true,
  linkify: true,
  typographer: true,
  breaks: true
}).use(markdownItHighlightjs, { hljs })

const renderedContent = computed(() => {
  if (!article.value?.articleContent) return '<p class="prose-empty">暂无正文</p>'
  return md.render(article.value.articleContent)
})

const loadBlogSidebar = async () => {
  try {
    const res = await blogApi.getBlogInfo()
    blogInfo.value = res.data || {}
    notices.value = res.data?.noticeDTOList || []
  } catch {
    blogInfo.value = {}
    notices.value = []
  }
}

const loadArticle = async () => {
  const id = Number(route.params.id)
  if (!id) return

  try {
    const res = await articleApi.getArticle(id)
    article.value = res.data.article
    prevArticle.value = res.data.prevArticle || null
    nextArticle.value = res.data.nextArticle || null
  } catch {
    article.value = null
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

watch(
  () => route.params.id,
  () => {
    article.value = null
    loadArticle()
  }
)

onMounted(() => {
  loadBlogSidebar()
  loadArticle()
})
</script>

<style scoped>
.article-page {
  position: relative;
  min-height: 100vh;
  background: var(--bg-primary);
}

.article-page-bg {
  position: fixed;
  inset: 0;
  z-index: 0;
  pointer-events: none;
}

.article-page-glow {
  position: absolute;
  inset: 0;
  background: radial-gradient(ellipse 70% 45% at 50% -10%, rgba(59, 130, 246, 0.06), transparent 55%);
  opacity: 0.9;
}

html[data-theme='dark'] .article-page-glow {
  background: radial-gradient(ellipse 65% 42% at 50% 0%, rgba(108, 182, 255, 0.09), transparent 58%);
}

.article-layout {
  position: relative;
  z-index: 1;
  display: grid;
  grid-template-columns: 1fr;
  gap: 28px;
  max-width: 1180px;
  margin: 0 auto;
  padding: 72px 20px 100px;
  align-items: start;
}

@media (min-width: 1060px) {
  .article-layout {
    grid-template-columns: minmax(0, 1fr) 300px;
    gap: 32px;
  }
}

.article-main {
  min-width: 0;
}

.article-cover-wrap {
  position: relative;
  border-radius: var(--radius-lg);
  overflow: hidden;
  margin-bottom: 28px;
  aspect-ratio: 21 / 9;
  max-height: 380px;
  background: var(--bg-tertiary);
}

.article-cover-img {
  width: 100%;
  height: 100%;
}

.article-cover-scrim {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, transparent 40%, rgba(0, 0, 0, 0.35) 100%);
  pointer-events: none;
}

.article-hero {
  margin-bottom: 28px;
}

.article-h1 {
  font-size: clamp(1.65rem, 4vw, 2.35rem);
  font-weight: 800;
  line-height: 1.25;
  letter-spacing: -0.03em;
  color: var(--text-primary);
  margin-bottom: 18px;
}

.article-meta-row {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 14px;
}

.meta-pill {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 6px 12px;
  font-size: 13px;
  color: var(--text-secondary);
  background: var(--bg-secondary);
  border: 1px solid var(--border-color);
  border-radius: 999px;
}

.tag-row {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-chip {
  font-size: 13px;
  padding: 4px 10px;
  border-radius: 8px;
  background: var(--bg-tertiary);
  color: var(--accent-blue);
  font-weight: 500;
  border: 1px solid var(--border-color);
}

.article-body {
  border-radius: var(--radius-lg);
  border: 1px solid var(--border-color);
  background: var(--bg-secondary);
  padding: 36px 32px 44px;
  box-shadow: var(--shadow);
}

@media (max-width: 640px) {
  .article-body {
    padding: 22px 18px 28px;
  }
}

.article-prose {
  font-size: 17px;
  line-height: 1.85;
  color: var(--text-primary);
}

.article-prose :deep(h1),
.article-prose :deep(h2),
.article-prose :deep(h3) {
  margin: 1.4em 0 0.65em;
  font-weight: 700;
  letter-spacing: -0.02em;
  color: var(--text-primary);
}

.article-prose :deep(h1) {
  font-size: 1.65rem;
}
.article-prose :deep(h2) {
  font-size: 1.35rem;
  padding-bottom: 0.35em;
  border-bottom: 1px solid var(--border-color);
}
.article-prose :deep(h3) {
  font-size: 1.15rem;
}

.article-prose :deep(p) {
  margin: 0.85em 0;
}

.article-prose :deep(a) {
  color: var(--accent-blue);
  text-decoration: underline;
  text-underline-offset: 3px;
  text-decoration-color: rgba(59, 130, 246, 0.45);
}

html[data-theme='dark'] .article-prose :deep(a) {
  text-decoration-color: rgba(108, 182, 255, 0.45);
}

.article-prose :deep(a:hover) {
  text-decoration-color: var(--accent-blue);
}

.article-prose :deep(ul),
.article-prose :deep(ol) {
  padding-left: 1.35em;
  margin: 0.85em 0;
}

.article-prose :deep(blockquote) {
  margin: 1.1em 0;
  padding: 12px 18px;
  border-left: 4px solid var(--accent-blue);
  background: var(--bg-tertiary);
  border-radius: 0 8px 8px 0;
  color: var(--text-secondary);
}

.article-prose :deep(pre) {
  margin: 1.1em 0;
  padding: 16px 18px;
  overflow-x: auto;
  border-radius: 10px;
  background: var(--bg-tertiary);
  border: 1px solid var(--border-color);
  font-size: 14px;
}

/* fenced blocks: highlight.js styles the inner code; avoid double padding/border on pre */
.article-prose :deep(pre:has(code.hljs)) {
  padding: 0;
  background: transparent;
  border: none;
}

.article-prose :deep(pre code.hljs) {
  border-radius: 10px;
  border: 1px solid var(--border-color);
  font-size: 14px;
}

.article-prose :deep(code) {
  font-family: ui-monospace, SFMono-Regular, Menlo, Monaco, Consolas, monospace;
  font-size: 0.92em;
}

.article-prose :deep(p code),
.article-prose :deep(li code) {
  padding: 2px 6px;
  border-radius: 6px;
  background: var(--bg-tertiary);
}

.article-prose :deep(img) {
  max-width: 100%;
  height: auto;
  border-radius: 10px;
  margin: 1em 0;
}

.article-prose :deep(table) {
  width: 100%;
  border-collapse: collapse;
  margin: 1em 0;
  font-size: 15px;
}

.article-prose :deep(th),
.article-prose :deep(td) {
  border: 1px solid var(--border-color);
  padding: 8px 12px;
}

.article-nav {
  margin-top: 36px;
}

.nav-grid {
  display: flex;
  flex-wrap: wrap;
  gap: 14px;
}

.nav-grid .nav-card {
  flex: 1;
  min-width: min(100%, 260px);
}

.nav-card {
  text-align: left;
  padding: 18px 20px;
  border-radius: var(--radius-md);
  border: 1px solid var(--border-color);
  background: var(--bg-tertiary);
  cursor: pointer;
  transition:
    transform 0.2s ease,
    border-color 0.2s ease,
    box-shadow 0.2s ease;
}

.nav-card:hover {
  transform: translateY(-2px);
  border-color: var(--accent-blue);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.08);
}

html[data-theme='dark'] .nav-card:hover {
  box-shadow: 0 10px 28px rgba(0, 0, 0, 0.35);
}

.nav-card.next {
  text-align: right;
}

.nav-dir {
  display: block;
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.06em;
  color: var(--text-secondary);
  margin-bottom: 8px;
}

.nav-name {
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
  line-height: 1.45;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.comment-section {
  margin-top: 48px;
}

.comment-heading {
  font-size: 1.125rem;
  font-weight: 700;
  margin-bottom: 16px;
  color: var(--text-primary);
}

.article-sidebar {
  position: relative;
}

@media (min-width: 1060px) {
  .article-sidebar {
    position: sticky;
    top: 72px;
    align-self: start;
  }
}

.article-sidebar :deep(.blog-sidebar) {
  position: static;
  top: auto;
}

.article-loading {
  position: relative;
  z-index: 1;
  max-width: 720px;
  margin: 0 auto;
  padding: 100px 20px;
}
</style>

<!-- GitHub Dark tokens for highlight.js (scoped to article prose + site theme) -->
<style>
html[data-theme='dark'] .article-prose .hljs {
  color: #c9d1d9;
  background: #0d1117;
}
html[data-theme='dark'] .article-prose .hljs-doctag,
html[data-theme='dark'] .article-prose .hljs-keyword,
html[data-theme='dark'] .article-prose .hljs-meta .hljs-keyword,
html[data-theme='dark'] .article-prose .hljs-template-tag,
html[data-theme='dark'] .article-prose .hljs-template-variable,
html[data-theme='dark'] .article-prose .hljs-type,
html[data-theme='dark'] .article-prose .hljs-variable.language_ {
  color: #ff7b72;
}
html[data-theme='dark'] .article-prose .hljs-title,
html[data-theme='dark'] .article-prose .hljs-title.class_,
html[data-theme='dark'] .article-prose .hljs-title.class_.inherited__,
html[data-theme='dark'] .article-prose .hljs-title.function_ {
  color: #d2a8ff;
}
html[data-theme='dark'] .article-prose .hljs-attr,
html[data-theme='dark'] .article-prose .hljs-attribute,
html[data-theme='dark'] .article-prose .hljs-literal,
html[data-theme='dark'] .article-prose .hljs-meta,
html[data-theme='dark'] .article-prose .hljs-number,
html[data-theme='dark'] .article-prose .hljs-operator,
html[data-theme='dark'] .article-prose .hljs-variable,
html[data-theme='dark'] .article-prose .hljs-selector-attr,
html[data-theme='dark'] .article-prose .hljs-selector-class,
html[data-theme='dark'] .article-prose .hljs-selector-id {
  color: #79c0ff;
}
html[data-theme='dark'] .article-prose .hljs-regexp,
html[data-theme='dark'] .article-prose .hljs-string,
html[data-theme='dark'] .article-prose .hljs-meta .hljs-string {
  color: #a5d6ff;
}
html[data-theme='dark'] .article-prose .hljs-built_in,
html[data-theme='dark'] .article-prose .hljs-symbol {
  color: #ffa657;
}
html[data-theme='dark'] .article-prose .hljs-comment,
html[data-theme='dark'] .article-prose .hljs-code,
html[data-theme='dark'] .article-prose .hljs-formula {
  color: #8b949e;
}
html[data-theme='dark'] .article-prose .hljs-name,
html[data-theme='dark'] .article-prose .hljs-quote,
html[data-theme='dark'] .article-prose .hljs-selector-tag,
html[data-theme='dark'] .article-prose .hljs-selector-pseudo {
  color: #7ee787;
}
html[data-theme='dark'] .article-prose .hljs-subst {
  color: #c9d1d9;
}
html[data-theme='dark'] .article-prose .hljs-section {
  color: #1f6feb;
  font-weight: bold;
}
html[data-theme='dark'] .article-prose .hljs-bullet {
  color: #f2cc60;
}
html[data-theme='dark'] .article-prose .hljs-emphasis {
  color: #c9d1d9;
  font-style: italic;
}
html[data-theme='dark'] .article-prose .hljs-strong {
  color: #c9d1d9;
  font-weight: bold;
}
html[data-theme='dark'] .article-prose .hljs-addition {
  color: #aff5b4;
  background-color: #033a16;
}
html[data-theme='dark'] .article-prose .hljs-deletion {
  color: #ffdcd7;
  background-color: #67060c;
}
</style>
