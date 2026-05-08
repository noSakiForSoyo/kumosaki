<template>
  <div class="comment-section">
    <h3 class="section-title">💬 评论区</h3>

    <!-- 发表评论框 -->
    <div class="comment-form" v-if="isLoggedIn">
      <div class="form-header">
        <el-avatar :src="userAvatar" :size="36" />
        <span class="form-username">{{ username }}</span>
      </div>
      <el-input
          v-model="newCommentContent"
          type="textarea"
          :rows="3"
          placeholder="写下你的想法..."
          :maxlength="500"
          show-word-limit
      />
      <div class="form-footer">
        <el-button type="primary" @click="submitComment" :loading="submitting">发表评论</el-button>
      </div>
    </div>
    <div v-else class="not-login-hint">请先登录才能发表评论</div>

    <!-- 评论列表 -->
    <div class="comment-list" v-if="comments.length">
      <div
          v-for="comment in comments"
          :key="comment.id"
          class="comment-item"
          :class="{ 'is-owner': isOwner(comment) }"
      >
        <div class="comment-avatar">
          <el-avatar :src="comment.avatar" :size="40" />
        </div>
        <div class="comment-body">
          <div class="comment-info">
            <span class="username">{{ comment.username }}</span>
            <span class="time">{{ formatDate(comment.createTime) }}</span>
          </div>
          <div class="comment-content">{{ comment.content }}</div>
          <div class="comment-actions">
            <a @click="startReply(comment)">回复</a>
            <a
                v-if="comment.childrenComment && comment.childrenComment.length"
                @click="toggleChildren(comment)"
                class="toggle-children"
            >
              {{ isChildrenVisible(comment.id) ? '收起回复' : `查看回复 (${comment.childrenComment.length})` }}
            </a>
            <a v-if="isOwner(comment)" @click="handleDeleteComment(comment)" class="delete-btn">删除</a>
          </div>

          <!-- 回复输入框 -->
          <div class="reply-box" v-if="replyTarget?.id === comment.id">
            <el-input
                v-model="replyContent"
                type="textarea"
                :rows="2"
                :placeholder="`回复 @${replyTarget.username}`"
                :maxlength="200"
            />
            <div class="reply-buttons">
              <el-button size="small" type="primary" @click="submitReply(comment)">回复</el-button>
              <el-button size="small" @click="cancelReply">取消</el-button>
            </div>
          </div>

          <!-- 子回复区域（只有展开时才显示） -->
          <div class="children" v-if="isChildrenVisible(comment.id)">
            <div
                v-for="child in comment.childrenComment"
                :key="child.id"
                class="child-item"
                :class="{ 'is-owner': isOwner(child) }"
            >
              <span class="child-username">{{ child.username }}</span>
              <span v-if="child.replyToName" class="reply-tag">回复 @{{ child.replyToName }}：</span>
              <span class="child-content">{{ child.content }}</span>
              <span class="child-time">{{ formatDate(child.createTime) }}</span>
              <a v-if="isOwner(child)" @click="handleDeleteChildComment(comment, child)" class="child-delete">
                删除
              </a>
            </div>
          </div>
        </div>
      </div>
    </div>
    <el-empty v-else description="暂无评论，快来抢沙发~" />
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import commentApi from '../../api/comment'
import { useUserStore } from '../../store/user'

const props = defineProps({
  articleId: { type: Number, required: true }
})

const userStore = useUserStore()
const isLoggedIn = computed(() => userStore.isLoggedIn)
const currentUser = computed(() => userStore.user || {})
const username = computed(() => currentUser.value?.username || '')
const userAvatar = computed(() => currentUser.value?.avatar || '')

const comments = ref([])
const newCommentContent = ref('')
const replyContent = ref('')
const replyTarget = ref(null)
const submitting = ref(false)

// 记录每个根评论的子回复展开状态，key=comment.id, value=boolean
const childrenVisible = reactive({})

// 判断子回复是否可见
const isChildrenVisible = (commentId) => {
  return !!childrenVisible[commentId]
}

// 切换子回复展开/收起
const toggleChildren = (comment) => {
  childrenVisible[comment.id] = !childrenVisible[comment.id]
}

// 判断评论是否属于当前用户
const isOwner = (comment) => {
  return currentUser.value?.id === comment.userId
}

// 加载评论树
const loadComments = async () => {
  try {
    const res = await commentApi.getCommentTree(props.articleId)
    const data = res.data?.data || res.data || []
    comments.value = data
    // 初始化所有根评论的子回复为收起状态
    comments.value.forEach(comment => {
      childrenVisible[comment.id] = false
    })
  } catch (error) {
    console.error('加载评论失败', error)
    ElMessage.error('加载评论失败')
  }
}

// 发表一级评论
const submitComment = async () => {
  if (!newCommentContent.value.trim()) return
  submitting.value = true
  try {
    const payload = {
      articleId: props.articleId,
      content: newCommentContent.value,
      parentId: null,
      replyToId: null,
      replyToName: null
    }
    const res = await commentApi.addComment(payload)
    const newComment = res.data?.data || res.data
    newComment.childrenComment = newComment.childrenComment || []
    comments.value.unshift(newComment)
    // 新评论默认收起子回复（当然刚发的一级评论没有子回复，但为了统一可以设置 false）
    childrenVisible[newComment.id] = false
    newCommentContent.value = ''
    ElMessage.success('评论成功')
  } catch (error) {
    ElMessage.error('评论失败')
  } finally {
    submitting.value = false
  }
}

// 开始回复
const startReply = (comment) => {
  replyTarget.value = comment
  replyContent.value = ''
}
const cancelReply = () => {
  replyTarget.value = null
  replyContent.value = ''
}

// 提交回复
const submitReply = async (parentComment) => {
  if (!replyContent.value.trim()) return
  submitting.value = true
  try {
    const payload = {
      articleId: props.articleId,
      content: replyContent.value,
      parentId: parentComment.id,
      replyToId: parentComment.userId,
      replyToName: parentComment.username
    }
    const res = await commentApi.addComment(payload)
    const newReply = res.data?.data || res.data
    // 回填必要字段
    newReply.username = newReply.username || currentUser.value.username
    newReply.avatar = newReply.avatar || currentUser.value.avatar
    newReply.replyToName = parentComment.username
    if (!parentComment.childrenComment) parentComment.childrenComment = []
    parentComment.childrenComment.push(newReply)
    // 更新父评论的 childrenCount 字段（如果要显示数量）
    if (parentComment.childrenCount !== undefined) {
      parentComment.childrenCount = parentComment.childrenComment.length
    }
    // 自动展开父评论的子回复区域，让用户看到刚发的回复
    childrenVisible[parentComment.id] = true
    replyContent.value = ''
    cancelReply()
    ElMessage.success('回复成功')
  } catch (error) {
    ElMessage.error('回复失败')
  } finally {
    submitting.value = false
  }
}

// 删除根评论
const handleDeleteComment = async (comment) => {
  try {
    await ElMessageBox.confirm('确定删除该评论吗？', '提示', { type: 'warning' })
  } catch {
    return
  }
  try {
    await commentApi.deleteComment(comment.id)
    comments.value = comments.value.filter(c => c.id !== comment.id)
    delete childrenVisible[comment.id]  // 清除状态
    ElMessage.success('删除成功')
  } catch (error) {
    ElMessage.error('删除失败')
  }
}

// 删除子回复
const handleDeleteChildComment = async (parentComment, child) => {
  try {
    await ElMessageBox.confirm('确定删除该回复吗？', '提示', { type: 'warning' })
  } catch {
    return
  }
  try {
    await commentApi.deleteComment(child.id)
    parentComment.childrenComment = parentComment.childrenComment.filter(c => c.id !== child.id)
    if (parentComment.childrenCount !== undefined) {
      parentComment.childrenCount = parentComment.childrenComment.length
    }
    ElMessage.success('删除成功')
  } catch (error) {
    ElMessage.error('删除失败')
  }
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  if (isNaN(date.getTime())) return ''
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

onMounted(() => {
  loadComments()
})
</script>

<style scoped>
.comment-section {
  max-width: 860px;
  margin: 60px auto 0;
  padding: 0 20px;
}
.section-title {
  font-size: 22px;
  margin-bottom: 24px;
  color: var(--text-primary);
}
.comment-form {
  background: var(--bg-secondary);
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 32px;
}
.form-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}
.form-username {
  font-weight: 600;
  color: var(--text-primary);
}
.form-footer {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}
.not-login-hint {
  text-align: center;
  color: var(--text-secondary);
  padding: 30px 0;
}
.comment-item {
  display: flex;
  gap: 16px;
  margin-bottom: 24px;
  padding-bottom: 24px;
  border-bottom: 1px solid var(--border-color);
  transition: background 0.2s;
}
.comment-item.is-owner {
  background: var(--bg-tertiary);
  border-radius: 8px;
  padding: 16px;
  margin-left: -16px;
  margin-right: -16px;
}
.comment-avatar {
  flex-shrink: 0;
}
.comment-body {
  flex: 1;
  min-width: 0;
}
.comment-info {
  display: flex;
  align-items: baseline;
  gap: 12px;
  margin-bottom: 8px;
}
.username {
  font-weight: 600;
  font-size: 14px;
  color: var(--text-primary);
}
.is-owner .username {
  color: var(--accent-blue);
}
.time {
  font-size: 12px;
  color: var(--text-secondary);
}
.comment-content {
  font-size: 15px;
  line-height: 1.7;
  word-break: break-word;
  color: var(--text-primary);
}
.comment-actions {
  margin-top: 10px;
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}
.comment-actions a {
  font-size: 13px;
  color: var(--accent-blue);
  cursor: pointer;
  text-decoration: none;
}
.comment-actions a:hover {
  text-decoration: underline;
}
.delete-btn {
  color: #e6a23c !important;
}
.reply-box {
  margin-top: 12px;
}
.reply-buttons {
  display: flex;
  gap: 8px;
  margin-top: 8px;
}
.children {
  margin-top: 16px;
  padding-left: 20px;
  border-left: 2px solid var(--border-color);
}
.child-item {
  padding: 8px 0;
  font-size: 14px;
  line-height: 1.6;
  display: flex;
  flex-wrap: wrap;
  align-items: baseline;
  gap: 6px;
}
.child-item.is-owner {
  background: var(--bg-tertiary);
  margin: 0 -8px;
  padding: 8px;
  border-radius: 6px;
}
.child-username {
  font-weight: 600;
  color: var(--text-primary);
}
.reply-tag {
  color: var(--text-secondary);
}
.child-content {
  color: var(--text-primary);
  word-break: break-word;
}
.child-time {
  font-size: 12px;
  color: var(--text-secondary);
  margin-left: auto;
}
.child-delete {
  font-size: 12px;
  color: #e6a23c;
  cursor: pointer;
}
.no-reply {
  color: var(--text-secondary);
  padding: 8px 0;
  font-size: 13px;
}
</style>