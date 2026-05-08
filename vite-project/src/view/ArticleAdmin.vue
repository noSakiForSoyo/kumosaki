<template>
  <div class="article-admin">
    <el-card>
      <div class="section-header">
        <h3>文章管理</h3>
        <el-button type="primary" @click="openCreateDialog">
          <el-icon><Plus /></el-icon> 新建文章
        </el-button>
      </div>

      <!-- 搜索栏 -->
      <div class="search-bar">
        <el-input
            v-model="searchKeyword"
            placeholder="搜索文章标题"
            style="width: 300px"
            clearable
            @input="handleSearch"
        />
      </div>

      <!-- 文章表格 -->
      <el-table :data="articleList" v-loading="loading" style="width: 100%" stripe>
        <el-table-column prop="articleTitle" label="标题" min-width="300" show-overflow-tooltip />
        <el-table-column prop="categoryName" label="分类" width="140" />
        <el-table-column prop="createTime" label="发布时间" width="160" />
        <el-table-column prop="views" label="浏览量" width="100" />
        <el-table-column label="置顶" width="90">
          <template #default="scope">
            <el-tag
                :type="scope.row.isTop === 1 ? 'success' : 'info'"
                @click="toggleTop(scope.row)"
                style="cursor: pointer"
            >
              {{ scope.row.isTop === 1 ? '已置顶' : '未置顶' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="editArticle(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteArticle(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
            v-model:current-page="currentPage"
            :page-size="pageSize"
            :total="total"
            layout="total, prev, pager, next, jumper"
            @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 新建/编辑弹窗 -->
    <el-dialog
        :title="dialogTitle"
        v-model="dialogVisible"
        width="75%"
        :close-on-click-modal="false"
    >
      <el-form :model="formData" label-width="100px">
        <el-form-item label="标题" required>
          <el-input v-model="formData.articleTitle" placeholder="请输入文章标题" />
        </el-form-item>

        <el-form-item label="封面图">
          <el-input v-model="formData.articleCover" placeholder="封面图片地址" />
        </el-form-item>

        <el-form-item label="分类">
          <el-select
            v-model="formData.categoryId"
            clearable
            filterable
            placeholder="请选择分类"
            style="width: 100%"
          >
            <el-option
              v-for="cat in categoryList"
              :key="cat.id"
              :label="cat.categoryName"
              :value="cat.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="正文" required>
          <MdEditor
            id="article-admin-md"
            v-model="formData.articleContent"
            :theme="mdEditorTheme"
            language="zh-CN"
            preview-theme="github"
            :style="mdEditorStyle"
            placeholder="使用左侧编辑、右侧实时预览；支持工具栏与快捷键"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveArticle" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { MdEditor } from 'md-editor-v3'
import 'md-editor-v3/lib/style.css'
import { ElMessage, ElMessageBox } from 'element-plus'
import articleApi from '../api/article.js'
import categoryApi from '../api/category.js'

/** 与导航栏 / 全站 `html[data-theme]` 一致，供 md-editor 亮暗主题 */
const mdEditorTheme = ref(
  typeof document !== 'undefined' && document.documentElement.dataset.theme === 'dark' ? 'dark' : 'light'
)
const mdEditorStyle = computed(() => ({
  height: 'min(52vh, 520px)',
  minHeight: '360px'
}))

const articleList = ref([])
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const searchKeyword = ref('')
const categoryList = ref([])

const dialogVisible = ref(false)
const dialogTitle = ref('新建文章')
const saving = ref(false)

const formData = ref({
  id: null,
  articleTitle: '',
  articleContent: '',
  articleCover: '',
  /** 与后端 ArticleDTO.categoryId、t_category.id 一致 */
  categoryId: null,
  isTop: 0
})
const handlePageChange = (page) => {
  currentPage.value = page
  loadArticles()
}
// 加载文章列表
const loadArticles = async () => {
  loading.value = true
  try {
    const res = await articleApi.getAllArticle({
      current: currentPage.value,
      size: pageSize.value,
      keyword: searchKeyword.value || null
    })
    articleList.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (err) {
    console.error('加载文章列表失败', err)
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  loadArticles()
}

// 打开新建弹窗
const openCreateDialog = () => {
  dialogTitle.value = '新建文章'
  formData.value = {
    id: null,
    articleTitle: '',
    articleContent: '',
    articleCover: '',
    categoryId: null,
    isTop: 0
  }
  dialogVisible.value = true
}

const editArticle = async (row) => {
  dialogTitle.value = '编辑文章'
  try {
    const res = await articleApi.getArticle(row.id)
    const article = res?.data?.article
    if (!article) {
      ElMessage.error('文章不存在')
      return
    }
    formData.value = {
      id: row.id,
      articleTitle: article.articleTitle || '',
      articleCover: article.articleCover || '',
      categoryId:
        article.categoryId != null && article.categoryId !== ''
          ? Number(article.categoryId)
          : null,
      isTop: article.isTop ?? row.isTop ?? 0,
      articleContent: article.articleContent || ''
    }
    dialogVisible.value = true
  } catch {
    ElMessage.error('获取文章详情失败')
  }
}

const buildArticlePayload = () => {
  const f = formData.value
  return {
    articleTitle: f.articleTitle,
    articleContent: f.articleContent,
    articleCover: f.articleCover || undefined,
    categoryId: f.categoryId != null && f.categoryId !== '' ? Number(f.categoryId) : null,
    isTop: f.isTop ?? 0
  }
}

// 保存（新建或编辑）
const saveArticle = async () => {
  if (!formData.value.articleTitle?.trim()) {
    ElMessage.warning('请填写标题')
    return
  }
  if (!formData.value.articleContent?.trim()) {
    ElMessage.warning('请填写正文')
    return
  }
  saving.value = true
  try {
    const payload = buildArticlePayload()
    if (formData.value.id) {
      await articleApi.updateArticle(formData.value.id, payload)
    } else {
      await articleApi.createArticle(payload)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await loadArticles()
  } catch {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

// 删除
const deleteArticle = (id) => {
  ElMessageBox.confirm('确定删除这篇文章吗？', '提示', { type: 'warning' })
      .then(async () => {
        await articleApi.deleteArticle(id)
        ElMessage.success('删除成功')
        await loadArticles()
      })
}

// 切换置顶
const toggleTop = async (row) => {
  await articleApi.toBeTop({
    id: row.id,
    isTop: row.isTop === 1 ? 0 : 1
  })
  await loadArticles()
}
const loadCategories = async () => {
  try {
    const res = await categoryApi.getAllCategory()
    categoryList.value = Array.isArray(res?.data) ? res.data : []
  } catch {
    categoryList.value = []
    ElMessage.warning('分类列表加载失败，请检查接口或登录状态')
  }
}

let mdThemeObserver
onMounted(() => {
  const syncMdTheme = () => {
    mdEditorTheme.value = document.documentElement.dataset.theme === 'dark' ? 'dark' : 'light'
  }
  syncMdTheme()
  mdThemeObserver = new MutationObserver(syncMdTheme)
  mdThemeObserver.observe(document.documentElement, { attributes: true, attributeFilter: ['data-theme'] })
  loadArticles()
  loadCategories()
})

onUnmounted(() => {
  mdThemeObserver?.disconnect()
})
</script>

<style scoped>
.article-admin {
  /* content fills admin dashboard area */
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h3 {
  margin: 0;
  font-size: 1.1rem;
  font-weight: 600;
  color: var(--text-primary);
}

.search-bar {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

:deep(.el-card) {
  border-radius: var(--radius-lg, 14px);
  border-color: var(--border-color);
  background: var(--bg-secondary);
}

:deep(.el-card__body) {
  color: var(--text-primary);
}

:deep(.el-table) {
  --el-table-bg-color: var(--bg-secondary);
  --el-table-tr-bg-color: var(--bg-secondary);
  --el-table-header-bg-color: var(--bg-tertiary);
}
</style>