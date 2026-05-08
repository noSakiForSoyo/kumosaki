<template>
  <div class="categories-page">
    <TopNavBar />

    <div class="cat-bg" aria-hidden="true">
      <div class="cat-bg-grid" />
      <div class="cat-bg-glow" />
      <div class="cat-bg-noise" />
    </div>

    <div class="cat-inner">
      <header class="page-head">
        <p class="page-kicker">Categories</p>
        <h1 class="page-title">文章分类</h1>
        <p class="page-subtitle">共 {{ categories.length }} 个分类，点击卡片在首页按分类筛选阅读。</p>
      </header>

      <div v-if="categories.length" class="category-grid">
        <button
          v-for="cat in categories"
          :key="cat.id"
          type="button"
          class="category-card"
          @click="goToCategory(cat)"
        >
          <div class="card-accent" :class="'accent-' + (Number(cat.id) % 5)" />
          <div class="card-icon" aria-hidden="true">
            <span>{{ getCategoryEmoji(cat.categoryName) }}</span>
          </div>
          <div class="card-body">
            <h2 class="cat-name">{{ cat.categoryName }}</h2>
            <div class="cat-count">
              <span class="count-number">{{ cat.articleCount ?? 0 }}</span>
              <span class="count-label">篇</span>
            </div>
          </div>
          <div class="card-foot">
            <span>在首页查看</span>
            <span class="card-arrow">→</span>
          </div>
        </button>
      </div>

      <el-empty v-else class="cat-empty" description="暂无分类" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import TopNavBar from './common/TopNavBar.vue'
import categoryApi from '../api/category'

const router = useRouter()
const categories = ref([])

onMounted(async () => {
  try {
    const res = await categoryApi.getCategoriesWithCount()
    categories.value = Array.isArray(res.data) ? res.data : res.data?.data || []
  } catch {
    categories.value = []
  }
})

const getCategoryEmoji = (name) => {
  const map = {
    前端: '🎨',
    后端: '⚙️',
    数据库: '🗄️',
    生活: '🌟',
    笔记: '📝',
    前端开发: '💻',
    生活随笔: '🌈'
  }
  return map[name] || '📂'
}

const goToCategory = (cat) => {
  router.push({
    path: '/home',
    query: { categoryId: String(cat.id) }
  })
}
</script>

<style scoped>
.categories-page {
  position: relative;
  min-height: 100vh;
  padding: 72px 20px 88px;
  overflow-x: clip;
}

.cat-bg {
  position: fixed;
  inset: 0;
  z-index: 0;
  pointer-events: none;
}

.cat-bg-grid {
  position: absolute;
  inset: 0;
  opacity: 0.42;
  background-image:
    linear-gradient(var(--border-color) 1px, transparent 1px),
    linear-gradient(90deg, var(--border-color) 1px, transparent 1px);
  background-size: 52px 52px;
  mask-image: radial-gradient(ellipse 85% 70% at 50% 35%, black 18%, transparent 70%);
}

.cat-bg-glow {
  position: absolute;
  inset: -15%;
  background:
    radial-gradient(ellipse 48% 42% at 18% 22%, rgba(130, 80, 246, 0.07), transparent 58%),
    radial-gradient(ellipse 42% 38% at 82% 78%, rgba(59, 130, 246, 0.08), transparent 55%);
}

html[data-theme='dark'] .cat-bg-glow {
  background:
    radial-gradient(ellipse 48% 42% at 18% 22%, rgba(163, 113, 247, 0.12), transparent 58%),
    radial-gradient(ellipse 42% 38% at 82% 78%, rgba(108, 182, 255, 0.1), transparent 55%);
}

.cat-bg-noise {
  position: absolute;
  inset: 0;
  opacity: 0.035;
  background-image: url("data:image/svg+xml,%3Csvg viewBox='0 0 256 256' xmlns='http://www.w3.org/2000/svg'%3E%3Cfilter id='n'%3E%3CfeTurbulence type='fractalNoise' baseFrequency='0.85' numOctaves='4' stitchTiles='stitch'/%3E%3C/filter%3E%3Crect width='100%25' height='100%25' filter='url(%23n)'/%3E%3C/svg%3E");
}

.cat-inner {
  position: relative;
  z-index: 1;
  max-width: 1100px;
  margin: 0 auto;
}

.page-head {
  text-align: center;
  margin-bottom: 44px;
}

.page-kicker {
  font-size: 0.75rem;
  font-weight: 700;
  letter-spacing: 0.32em;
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
  max-width: 520px;
  margin: 0 auto;
}

.category-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 20px;
}

.category-card {
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  text-align: left;
  padding: 22px 20px 18px;
  border-radius: var(--radius-lg);
  cursor: pointer;
  border: 1px solid var(--border-color);
  background: rgba(255, 255, 255, 0.55);
  backdrop-filter: blur(14px) saturate(135%);
  -webkit-backdrop-filter: blur(14px) saturate(135%);
  box-shadow: 0 6px 22px rgba(27, 31, 36, 0.06);
  transition:
    transform 0.28s var(--ease-out-expo),
    border-color 0.25s ease,
    box-shadow 0.25s ease;
  overflow: hidden;
  font: inherit;
  color: inherit;
  min-height: 168px;
}

html[data-theme='dark'] .category-card {
  background: rgba(18, 22, 28, 0.55);
  box-shadow: 0 10px 32px rgba(0, 0, 0, 0.28);
}

.category-card:hover {
  transform: translateY(-4px);
  border-color: var(--accent-blue);
  box-shadow: var(--card-hover-shadow, 0 14px 36px rgba(0, 0, 0, 0.12));
}

.card-accent {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 3px;
  border-radius: var(--radius-lg) var(--radius-lg) 0 0;
  opacity: 0.9;
}

.accent-0 {
  background: linear-gradient(90deg, var(--accent-blue), var(--accent-purple));
}
.accent-1 {
  background: linear-gradient(90deg, var(--accent-purple), var(--accent-green));
}
.accent-2 {
  background: linear-gradient(90deg, var(--accent-green), var(--accent-blue));
}
.accent-3 {
  background: linear-gradient(90deg, var(--accent-warm), var(--accent-blue));
}
.accent-4 {
  background: linear-gradient(90deg, var(--accent-blue), var(--accent-warm));
}

.card-icon {
  font-size: 2rem;
  line-height: 1;
  margin-bottom: 14px;
  opacity: 0.95;
}

.card-body {
  flex: 1;
  width: 100%;
}

.cat-name {
  font-size: 1.125rem;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 12px;
  line-height: 1.35;
}

.cat-count {
  display: flex;
  align-items: baseline;
  gap: 6px;
}

.count-number {
  font-size: 2rem;
  font-weight: 800;
  line-height: 1;
  color: var(--accent-blue);
}

.count-label {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-secondary);
}

.card-foot {
  margin-top: 16px;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 13px;
  font-weight: 600;
  color: var(--text-secondary);
}

.card-arrow {
  color: var(--accent-blue);
  font-size: 1.1rem;
}

.cat-empty {
  padding: 48px 0;
}

@media (prefers-reduced-motion: reduce) {
  .category-card:hover {
    transform: none;
  }
}

@media (max-width: 600px) {
  .category-grid {
    grid-template-columns: 1fr;
  }
}
</style>
