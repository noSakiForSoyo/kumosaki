<template>
  <div class="notice-admin">
    <el-card>
      <div class="section-header">
        <h3>公告列表</h3>
        <el-button type="primary" @click="openCreateDialog">
          <el-icon><Plus /></el-icon> 发布公告
        </el-button>
      </div>

      <el-table :data="noticeList" v-loading="loading" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="content" label="公告内容" min-width="300" show-overflow-tooltip />
        <el-table-column prop="createTime" label="发布时间" width="180" />
        <el-table-column prop="updateTime" label="更新时间" width="180" />
        <el-table-column label="操作" width="160" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="editNotice(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteNotice(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 新建/编辑弹窗 -->
    <el-dialog
      :title="dialogTitle"
      v-model="dialogVisible"
      width="700px"
      :close-on-click-modal="false"
    >
      <el-form :model="formData" label-width="80px">
        <el-form-item label="公告内容" required>
          <el-input
            v-model="formData.content"
            type="textarea"
            :rows="6"
            placeholder="请输入公告内容（支持 Markdown 格式）"
          />
        </el-form-item>
        <el-form-item v-if="formData.content" label="预览">
          <div class="markdown-preview" v-html="renderedPreview"></div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveNotice" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import noticeApi from '../api/notice.js'

const noticeList = ref([])
const loading = ref(false)

const dialogVisible = ref(false)
const dialogTitle = ref('发布公告')
const saving = ref(false)
const formData = ref({ id: null, content: '' })

// 简易 Markdown 渲染（加粗、斜体、链接、换行）
const renderedPreview = computed(() => {
  let html = formData.value.content || ''
  if (!html) return '<span style="color:var(--text-disabled)">暂无内容</span>'
  // 转义 HTML
  html = html.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
  // 粗体 **text**
  html = html.replace(/\*\*(.+?)\*\*/g, '<strong>$1</strong>')
  // 斜体 *text*
  html = html.replace(/\*(.+?)\*/g, '<em>$1</em>')
  // 链接 [text](url)
  html = html.replace(/\[(.+?)\]\((.+?)\)/g, '<a href="$2" target="_blank" rel="noopener">$1</a>')
  // 换行
  html = html.replace(/\n/g, '<br>')
  return html
})

const loadNotices = async () => {
  loading.value = true
  try {
    const res = await noticeApi.getNotices()
    noticeList.value = Array.isArray(res?.data) ? res.data : []
  } catch {
    ElMessage.error('加载公告列表失败')
    noticeList.value = []
  } finally {
    loading.value = false
  }
}

const openCreateDialog = () => {
  dialogTitle.value = '发布公告'
  formData.value = { id: null, content: '' }
  dialogVisible.value = true
}

const editNotice = (row) => {
  dialogTitle.value = '编辑公告'
  formData.value = { id: row.id, content: row.content }
  dialogVisible.value = true
}

const saveNotice = async () => {
  if (!formData.value.content?.trim()) {
    ElMessage.warning('请输入公告内容')
    return
  }
  saving.value = true
  try {
    if (formData.value.id) {
      await noticeApi.updateNotice(formData.value.id, { content: formData.value.content.trim() })
      ElMessage.success('公告更新成功')
    } else {
      await noticeApi.createNotice({ content: formData.value.content.trim() })
      ElMessage.success('公告发布成功')
    }
    dialogVisible.value = false
    await loadNotices()
  } catch {
    ElMessage.error('操作失败，请重试')
  } finally {
    saving.value = false
  }
}

const deleteNotice = (id) => {
  ElMessageBox.confirm('确定删除该公告吗？', '警告', { type: 'warning' })
    .then(async () => {
      await noticeApi.deleteNotice(id)
      ElMessage.success('公告已删除')
      await loadNotices()
    })
    .catch(() => {})
}

onMounted(() => {
  loadNotices()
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

.markdown-preview {
  padding: 12px 16px;
  border: 1px solid var(--border-color);
  border-radius: 8px;
  background: var(--bg-tertiary);
  min-height: 40px;
  line-height: 1.7;
  color: var(--text-primary);
  word-break: break-word;
}

.markdown-preview :deep(a) {
  color: var(--brand-color, #409EFF);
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
