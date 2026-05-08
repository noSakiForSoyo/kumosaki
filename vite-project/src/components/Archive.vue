<template>
  <div class="archive-page">
    <TopNavBar />

    <div class="archive-bg" aria-hidden="true">
      <div class="archive-bg-grid" />
      <div class="archive-bg-glow" />
      <div class="archive-bg-noise" />
    </div>

    <div class="archive-inner">
      <header class="page-head">
        <p class="page-kicker">Timeline</p>
        <h1 class="page-title">文章归档</h1>
        <p class="page-subtitle">按月份浏览全部文章，点击查看正文。</p>
      </header>

      <div v-if="archiveMap && Object.keys(archiveMap).length" class="archive-body">
        <div v-for="(articles, month) in archiveMap" :key="month" class="month-block">
          <h2 class="month-title">
            <span class="month-dot" />
            {{ month }}
            <span class="month-count">{{ articles.length }} 篇</span>
          </h2>

          <el-timeline class="archive-timeline">
            <el-timeline-item
              v-for="article in articles"
              :key="article.id"
              :timestamp="formatDate(article.createTime)"
              placement="top"
              hollow
            >
              <div class="card-glass" role="button" tabindex="0" @click="goToArticle(article.id)" @keydown.enter="goToArticle(article.id)">
                <span class="card-title">{{ article.articleTitle }}</span>
                <span class="card-arrow">→</span>
              </div>
            </el-timeline-item>
          </el-timeline>
        </div>
      </div>

      <el-empty v-else class="archive-empty" description="还没有文章" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import TopNavBar from './common/TopNavBar.vue'
import articleApi from '../api/article'

const router = useRouter()
const archiveMap = ref({})

onMounted(async () => {
  try {
    const res = await articleApi.getArchive()
    archiveMap.value = res.data || {}
  } catch {
    archiveMap.value = {}
  }
})

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleDateString('zh-CN', {
    month: '2-digit',
    day: '2-digit'
  })
}

const goToArticle = (id) => {
  router.push(`/articles/${id}`)
}
</script>

<style scoped>
.archive-page {
  position: relative;
  min-height: 100vh;
  padding: 72px 20px 80px;
  overflow-x: clip;
}

.archive-bg {
  position: fixed;
  inset: 0;
  z-index: 0;
  pointer-events: none;
}

.archive-bg-grid {
  position: absolute;
  inset: 0;
  opacity: 0.45;
  background-image:
    linear-gradient(var(--border-color) 1px, transparent 1px),
    linear-gradient(90deg, var(--border-color) 1px, transparent 1px);
  background-size: 48px 48px;
  mask-image: radial-gradient(ellipse 80% 65% at 50% 40%, black 20%, transparent 72%);
}

.archive-bg-glow {
  position: absolute;
  inset: -20%;
  background:
    radial-gradient(ellipse 50% 40% at 20% 20%, rgba(59, 130, 246, 0.09), transparent 60%),
    radial-gradient(ellipse 45% 35% at 85% 75%, rgba(139, 92, 246, 0.07), transparent 55%);
  opacity: 0.85;
}

html[data-theme='light'] .archive-bg-glow {
  opacity: 0.65;
}

.archive-bg-noise {
  position: absolute;
  inset: 0;
  opacity: 0.04;
  background-image: url("data:image/svg+xml,%3Csvg viewBox='0 0 256 256' xmlns='http://www.w3.org/2000/svg'%3E%3Cfilter id='n'%3E%3CfeTurbulence type='fractalNoise' baseFrequency='0.85' numOctaves='4' stitchTiles='stitch'/%3E%3C/filter%3E%3Crect width='100%25' height='100%25' filter='url(%23n)'/%3E%3C/svg%3E");
}

.archive-inner {
  position: relative;
  z-index: 1;
  max-width: 760px;
  margin: 0 auto;
}

.page-head {
  text-align: center;
  margin-bottom: 48px;
}

.page-kicker {
  font-size: 0.75rem;
  font-weight: 700;
  letter-spacing: 0.35em;
  text-transform: uppercase;
  color: var(--text-secondary);
  margin-bottom: 10px;
}

.page-title {
  font-size: clamp(1.75rem, 4vw, 2.25rem);
  font-weight: 800;
  color: var(--text-primary);
  letter-spacing: -0.03em;
  margin-bottom: 8px;
}

.page-subtitle {
  font-size: 15px;
  color: var(--text-secondary);
  line-height: 1.55;
}

.month-block {
  margin-bottom: 44px;
}

.month-title {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
  font-size: 1.125rem;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--border-color);
}

.month-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: linear-gradient(135deg, var(--accent-blue), var(--accent-purple));
  flex-shrink: 0;
}

.month-count {
  margin-left: auto;
  font-size: 13px;
  font-weight: 500;
  color: var(--text-secondary);
}

.archive-timeline {
  padding-left: 4px;
}

.card-glass {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 14px 18px;
  border-radius: var(--radius-md);
  cursor: pointer;
  border: 1px solid var(--border-color);
  background: rgba(255, 255, 255, 0.55);
  backdrop-filter: blur(14px) saturate(140%);
  -webkit-backdrop-filter: blur(14px) saturate(140%);
  box-shadow: 0 4px 24px rgba(0, 0, 0, 0.06);
  transition:
    transform 0.25s var(--ease-out-expo),
    border-color 0.25s ease,
    background 0.25s ease,
    box-shadow 0.25s ease;
}

html[data-theme='dark'] .card-glass {
  background: rgba(18, 22, 28, 0.55);
  border-color: rgba(48, 54, 61, 0.65);
  box-shadow: 0 8px 28px rgba(0, 0, 0, 0.28);
}

html[data-theme='light'] .card-glass {
  background: rgba(255, 255, 255, 0.58);
  box-shadow: 0 6px 22px rgba(27, 31, 36, 0.06);
}

.card-glass:hover {
  transform: translateX(6px);
  border-color: var(--accent-blue);
  box-shadow: var(--card-hover-shadow, 0 12px 32px rgba(0, 0, 0, 0.12));
}

.card-title {
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
  line-height: 1.45;
}

.card-arrow {
  flex-shrink: 0;
  font-size: 18px;
  color: var(--accent-blue);
  opacity: 0.85;
}

.archive-empty {
  padding: 48px 0;
}

@media (prefers-reduced-motion: reduce) {
  .card-glass:hover {
    transform: none;
  }
}
</style>
