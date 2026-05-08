<template>
  <div class="category-admin">
    <el-card>
      <div class="section-header">
        <h3>分类列表</h3>
        <el-button type="primary" @click="openCreateDialog">
          <el-icon><Plus /></el-icon> 新建分类
        </el-button>
      </div>

      <el-table :data="categoryList" v-loading="loading" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="categoryName" label="分类名称" min-width="200" />
        <el-table-column prop="articleCount" label="文章数量" width="120" align="center">
          <template #default="scope">
            <el-tag type="info" size="small">{{ scope.row.articleCount ?? 0 }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="updateTime" label="更新时间" width="180" />
        <el-table-column label="操作" width="160" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="editCategory(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteCategory(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 新建/编辑弹窗 -->
    <el-dialog
      :title="dialogTitle"
      v-model="dialogVisible"
      width="480px"
      :close-on-click-modal="false"
    >
      <el-form :model="formData" label-width="100px">
        <el-form-item label="分类名称" required>
          <el-input v-model="formData.categoryName" placeholder="请输入分类名称" maxlength="50" show-word-limit />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveCategory" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import categoryApi from '../api/category.js'

const categoryList = ref([])
const loading = ref(false)

const dialogVisible = ref(false)
const dialogTitle = ref('新建分类')
const saving = ref(false)
const formData = ref({ id: null, categoryName: '' })

const loadCategories = async () => {
  loading.value = true
  try {
    const res = await categoryApi.getCategoriesWithCount()
    categoryList.value = Array.isArray(res?.data) ? res.data : []
  } catch {
    ElMessage.error('加载分类列表失败')
    categoryList.value = []
  } finally {
    loading.value = false
  }
}

const openCreateDialog = () => {
  dialogTitle.value = '新建分类'
  formData.value = { id: null, categoryName: '' }
  dialogVisible.value = true
}

const editCategory = (row) => {
  dialogTitle.value = '编辑分类'
  formData.value = { id: row.id, categoryName: row.categoryName }
  dialogVisible.value = true
}

const saveCategory = async () => {
  if (!formData.value.categoryName?.trim()) {
    ElMessage.warning('请输入分类名称')
    return
  }
  saving.value = true
  try {
    if (formData.value.id) {
      await categoryApi.updateCategory(formData.value.id, { categoryName: formData.value.categoryName.trim() })
      ElMessage.success('分类更新成功')
    } else {
      await categoryApi.createCategory({ categoryName: formData.value.categoryName.trim() })
      ElMessage.success('分类创建成功')
    }
    dialogVisible.value = false
    await loadCategories()
  } catch {
    ElMessage.error('操作失败，请重试')
  } finally {
    saving.value = false
  }
}

const deleteCategory = (id) => {
  ElMessageBox.confirm('确定删除该分类吗？关联文章的分类将变为空。', '警告', { type: 'warning' })
    .then(async () => {
      await categoryApi.deleteCategory(id)
      ElMessage.success('分类已删除')
      await loadCategories()
    })
    .catch(() => {})
}

onMounted(() => {
  loadCategories()
})
</script>

<style scoped>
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
