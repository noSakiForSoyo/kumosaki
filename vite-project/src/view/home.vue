<template>
  <div class="home">
    <!-- 1. 头部导航 -->
    <TopNavBar @trigger-search="showSearchDialog = true" />

    <!-- 搜索弹窗 -->
    <el-dialog
        v-model="showSearchDialog"
        title="搜索文章"
        width="520px"
        :close-on-click-modal="true"
    >
      <el-input
          v-model="searchKeyword"
          placeholder="请输入文章标题关键词..."
          clearable
          autofocus
          @keyup.enter="executeSearch"
          size="large"
      />
      <template #footer>
        <el-button @click="showSearchDialog = false">取消</el-button>
        <el-button type="primary" @click="executeSearch" :loading="searching">
          搜索
        </el-button>
      </template>
    </el-dialog>

    <HeroBanner
        :hitokoto="hitokoto"
        @scroll-down="scrollToMain"
    />

    <!-- 主内容区域 -->
    <div class="main-content">
      <el-row :gutter="20" class="main-row">
        <!-- 左侧个人中心 -->
        <el-col :lg="4" :md="5" :xs="24">
          <BlogSidebar
              :blog-info="blogInfo"
              :notices="notices"
          />
        </el-col>

        <!-- 右侧文章列表区 -->
        <el-col :lg="20" :md="19" :xs="24">
          <!-- 置顶文章 -->
          <TopArticles :articles="topArticles" />

          <header class="feed-header">
            <h2 class="feed-title">最新文章</h2>
            <p class="feed-sub">根据分类筛选，或点击顶部搜索。</p>
          </header>

          <!-- 分类筛选栏 -->
          <div class="category-filter-bar" v-if="categories.length">
            <span class="filter-label">分类：</span>
            <el-tag
                v-for="cat in categories"
                :key="cat.id"
                :type="activeCategoryId === cat.id ? 'primary' : 'info'"
                :effect="activeCategoryId === cat.id ? 'dark' : 'plain'"
                class="category-tag"
                @click="toggleCategory(cat.id)"
            >
              {{ cat.categoryName }} {{ cat.articleCount ? `(${cat.articleCount})` : '' }}
            </el-tag>
            <el-tag
                :type="activeCategoryId === null ? 'primary' : 'info'"
                :effect="activeCategoryId === null ? 'dark' : 'plain'"
                class="category-tag"
                @click="toggleCategory(null)"
            >
              全部
            </el-tag>
          </div>

          <!-- 文章列表 -->
          <ArticleList
              :articles="articleList"
              :loading="loading"
          />
        </el-col>
      </el-row>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import { ElRow, ElCol } from 'element-plus'
import { nextTick } from 'vue'
// 组件引入
import TopNavBar from '../components/common/TopNavBar.vue'
import HeroBanner from './HomeBanner.vue'
import BlogSidebar from './BlogSidebar.vue'
import TopArticles from '../components/articles/TopArticles.vue'
import ArticleList from '../components/articles/ArticleList.vue'
import Footer from '../components/footer/footer.vue'

// API
import blogApi from '../api/blog'
import articleApi from '../api/article.js'
import categoryApi from '../api/category.js'


const route = useRoute()

// ---- 基础数据 ----
const hitokoto = ref('')
const blogInfo = ref({})
const notices = ref([])
const topArticles = ref([])
const articleList = ref([])
const loading = ref(false)

// ---- 分页 ----
const currentPage = ref(1)
const pageSize = 10
const total = ref(0)

// ---- 搜索 ----
const showSearchDialog = ref(false)
const searchKeyword = ref('')
const searching = ref(false)

// ---- 分类筛选 ----
const categories = ref([])
const activeCategoryId = ref(null)   // 当前选中的分类 ID，null 表示“全部”

// 滚动到主内容
const scrollToMain = () => {
  document.querySelector('.main-content')?.scrollIntoView({ behavior: 'smooth' })
}

// 加载博客信息
const loadBlogInfo = async () => {
  try {
    const res = await blogApi.getBlogInfo()
    blogInfo.value = res.data || {}
    notices.value = res.data?.noticeDTOList || []
  } catch (err) {
    console.error('获取博客信息失败', err)
  }
}

// 加载置顶文章
const loadTopArticles = async () => {
  try {
    const res = await articleApi.getTopArticles()
    topArticles.value = res.data || []
  } catch (err) {
    console.error('获取置顶文章失败', err)
  }
}

// 加载分类列表（用于筛选栏）
const loadCategories = async () => {
  try {
    const res = await categoryApi.getCategoriesWithCount()
    // 适配可能的返回格式
    categories.value = res.data || []
  } catch (err) {
    console.error('加载分类失败', err)
  }
}

// 核心：加载文章列表（支持 keyword、categoryId、分页）
const loadArticles = async () => {
  loading.value = true
  try {
    const res = await articleApi.searchArticles({
      keyword: searchKeyword.value || null,
      categoryId: activeCategoryId.value,
      current: currentPage.value,
      size: pageSize
    })
    articleList.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (err) {
    console.error('获取文章列表失败', err)
  } finally {
    loading.value = false
  }
}

// 切换分类
const toggleCategory = (categoryId) => {
  if (activeCategoryId.value === categoryId) return  // 避免重复请求
  activeCategoryId.value = categoryId
  currentPage.value = 1
  loadArticles()
}

// 执行搜索（统一入口）
const executeSearch = () => {
  currentPage.value = 1
  loadArticles()
  showSearchDialog.value = false
}

// 监听路由变化，支持从分类页跳转过来的情况
watch(
    () => route.query.categoryId,
    async (newCategoryId) => {
      if (newCategoryId) {
        activeCategoryId.value = Number(newCategoryId);
        currentPage.value = 1;
        searchKeyword.value = '';
        await loadArticles();
        // 滚动到主内容区
        await nextTick();
        setTimeout(() => {
          scrollToMain();
        }, 300); // 等待渲染
      }
    },
    { immediate: true }
);

// 分页切换时重新加载（如果 ArticleList 内有分页器）
const handlePageChange = (page) => {
  currentPage.value = page
  loadArticles()
  scrollToMain()
}

watch(
  () => route.query.q,
  (q) => {
    if (q === undefined || q === null || q === '') return
    searchKeyword.value = String(q)
    currentPage.value = 1
    loadArticles()
    nextTick(() => {
      setTimeout(() => scrollToMain(), 280)
    })
  }
)

onMounted(() => {
  if (route.query.q) {
    searchKeyword.value = String(route.query.q)
  }
  loadBlogInfo()
  loadTopArticles()
  loadCategories()
  loadArticles()
})
</script>

<style scoped>
.home {
  position: relative;
}

.main-content {
  position: relative;
  padding: 48px 0 88px;
  min-height: 60vh;
  background: transparent;
}

.main-content::before {
  content: '';
  position: absolute;
  inset: 0;
  background: radial-gradient(ellipse 85% 55% at 50% 0%, rgba(59, 130, 246, 0.07), transparent 58%);
  pointer-events: none;
  z-index: 0;
}

.main-row {
  position: relative;
  z-index: 1;
  max-width: 1280px;
  margin: 0 auto;
  padding: 0 20px;
}

.feed-header {
  position: relative;
  margin-bottom: 22px;
  padding-left: 16px;
}

.feed-header::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0.2em;
  bottom: 0.2em;
  width: 3px;
  border-radius: 4px;
  background: linear-gradient(180deg, var(--accent-blue), var(--accent-purple));
  box-shadow: 0 0 16px rgba(108, 182, 255, 0.35);
}

.feed-title {
  font-size: 1.375rem;
  font-weight: 700;
  letter-spacing: -0.03em;
  color: var(--text-primary);
}

.feed-sub {
  margin-top: 8px;
  font-size: 14px;
  color: var(--text-secondary);
}

/* 分类筛选栏样式 */
.category-filter-bar {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 28px;
  padding: 15px 17px;
  border-radius: var(--radius-md, 10px);
  border: 1px solid var(--border-color);
  background: var(--bg-secondary);
  backdrop-filter: blur(12px) saturate(125%);
  box-shadow: 0 6px 22px rgba(27, 31, 36, 0.06);
}

html[data-theme='dark'] .category-filter-bar {
  box-shadow: 0 12px 36px rgba(0, 0, 0, 0.22), inset 0 1px 0 rgba(255, 255, 255, 0.04);
}

.filter-label {
  font-weight: 600;
  font-size: 13px;
  color: var(--text-secondary);
  margin-right: 4px;
  letter-spacing: 0.02em;
}

.category-tag {
  cursor: pointer;
  user-select: none;
  transition: transform 0.15s ease;
  border-radius: 999px !important;
}

.category-tag:hover {
  transform: translateY(-1px);
}
</style>