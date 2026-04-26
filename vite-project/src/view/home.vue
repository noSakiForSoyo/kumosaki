<template>
  <div class="home">
    <!-- 1. Header 导航栏 -->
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
          @keyup.enter="performSearch"
          size="large"
      />

      <template #footer>
        <el-button @click="showSearchDialog = false">取消</el-button>
        <el-button type="primary" @click="doSearch" :loading="searching">
          搜索
        </el-button>
      </template>
    </el-dialog>

    <HeroBanner
        :hitokoto="hitokoto"
        @scroll-down="scrollToMain"
    />

    <!-- 3. 主内容区域 -->
    <div class="main-content">
      <el-row :gutter="20" class="main-row">
        <!-- 左侧个人中心 -->
        <el-col :lg="4" :md="5" :xs="24">
          <BlogSidebar
              :blog-info="blogInfo"
              :notices="notices"
          />
        </el-col>

        <!-- 右侧文章列表 -->
        <el-col :lg="20" :md="19" :xs="24">
          <TopArticles :articles="topArticles" />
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
import { ref, onMounted } from 'vue'
import { ElRow, ElCol } from 'element-plus'

// 组件引入（注意名称要一致）
import TopNavBar from '../components/common/TopNavBar.vue'
import HeroBanner from './HomeBanner.vue'           // 注意：是 HeroBanner
import BlogSidebar from './BlogSidebar.vue'
import TopArticles from '../components/articles/TopArticles.vue'
import ArticleList from '../components/articles/ArticleList.vue'
import Footer from '../components/footer/footer.vue'
// API
import blogApi from '../api/blog'
import articleApi from '../api/article.js'

const hitokoto = ref('')
const blogInfo = ref({})
const notices = ref([])
const topArticles = ref([])
const articleList = ref([])
const loading = ref(false)

// 搜索相关
const showSearchDialog = ref(false)
const searchKeyword = ref('')
const searching = ref(false)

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

// 加载文章列表
const loadArticles = async () => {
  loading.value = true
  try {
    const res = await articleApi.getAllArticle({ current: 1, size: 10 })
    articleList.value = res.data.records || []
  } catch (err) {
    console.error('获取文章列表失败', err)
  } finally {
    loading.value = false
  }
}

// 执行搜索
const performSearch = async () => {
  if (!searchKeyword.value.trim()) {
    showSearchDialog.value = false
    return
  }

  searching.value = true
  try {
    const res = await articleApi.searchArticles({
      keyword: searchKeyword.value.trim(),
      current: 1,
      size: 10
    })
    articleList.value = res.data.records || []
  } catch (err) {
    console.error('搜索失败', err)
  } finally {
    searching.value = false
    showSearchDialog.value = false
    searchKeyword.value = ''
  }
}
// 执行搜索
const doSearch = async () => {
  if (!searchKeyword.value.trim()) {
    showSearchDialog.value = false
    return
  }

  searching.value = true
  try {
    const res = await articleApi.getAllArticle({
      keyword: searchKeyword.value.trim(),
      current: 1,
      size: 10
    })
    articleList.value = res.data.records || []

    setTimeout(() => {
      document.querySelector('.main-content').scrollIntoView({ behavior: 'smooth' })
    }, 300)
  } catch (err) {
    console.error('搜索失败', err)
  } finally {
    searching.value = false
    showSearchDialog.value = false
    searchKeyword.value = ''
  }
}
onMounted(() => {
  loadBlogInfo()
  loadTopArticles()
  loadArticles()
})
</script>

<style scoped>
.main-content {
  padding: 60px 0 80px;
  background: var(--bg-primary);
  min-height: 100vh;
}

.main-row {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 20px;
}
</style>