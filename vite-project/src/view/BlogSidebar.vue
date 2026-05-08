<template>
  <div class="blog-sidebar">
    <!-- 博主信息卡片 -->
    <el-card shadow="hover" class="author-card">
      <div class="author-header">
        <el-avatar :size="100" :src="blogInfo.avatar" class="author-avatar" />
        <h3 class="author-name">{{ blogInfo.name }}</h3>
        <p class="author-intro">{{ blogInfo.intro  }}</p>
      </div>

      <!-- 统计信息 -->
      <div class="stats">
        <div class="stat-item">
          <div class="stat-number">{{ blogInfo.contentCount || 0 }}</div>
          <div class="stat-label">文章</div>
        </div>
        <div class="stat-item">
          <div class="stat-number">{{ blogInfo.categoryCount || 0 }}</div>
          <div class="stat-label">分类</div>
        </div>
        <div class="stat-item">
          <div class="stat-number">{{ blogInfo.commentCount || 0 }}</div>
          <div class="stat-label">评论</div>
        </div>
      </div>
    </el-card>

    <!-- 公告板 -->
    <el-card shadow="hover" class="notice-card" v-if="notices && notices.length > 0">
      <div class="notice-header">
        <el-icon><Bell /></el-icon>
        <span>公告板</span>
      </div>
      <div class="notice-list">
        <div v-for="(notice, index) in notices" :key="index" class="notice-item">
          <div class="notice-time">{{ formatDate(notice.createTime) }}</div>
          <div class="notice-content" v-html="notice.content"></div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { Bell } from '@element-plus/icons-vue'
import { defineProps } from 'vue'

const props = defineProps({
  blogInfo: {
    type: Object,
    default: () => ({})
  },
  notices: {
    type: Array,
    default: () => []
  }
})

const formatDate = (date) => {
  if (!date) return ''
  const d = new Date(date)
  return d.toLocaleDateString('zh-CN', { month: 'short', day: 'numeric' })
}
</script>

<style scoped>
.blog-sidebar {
  display: flex;
  flex-direction: column;
  gap: 20px;
  position: sticky;
  top: 88px;
}

.author-card,
.notice-card {
  border-radius: var(--radius-lg, 14px);
  border: 1px solid rgba(48, 54, 61, 0.85);
  background: var(--bg-secondary) !important;
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.25);
}

.author-header {
  text-align: center;
  padding: 20px 0 10px;
}

.author-avatar {
  margin-bottom: 12px;
  border: 3px solid transparent;
  background:
    linear-gradient(var(--bg-secondary), var(--bg-secondary)) padding-box,
    linear-gradient(145deg, var(--accent-blue), var(--accent-purple), rgba(63, 185, 80, 0.65)) border-box;
  box-shadow:
    0 0 0 1px rgba(0, 0, 0, 0.35),
    0 12px 36px rgba(0, 0, 0, 0.35),
    0 0 28px rgba(108, 182, 255, 0.12);
}

.author-name {
  font-size: 20px;
  font-weight: 600;
  margin: 8px 0 6px;
  color: var(--text-primary);
}

.author-intro {
  color: var(--text-secondary);
  font-size: 14px;
  line-height: 1.5;
}

.stats {
  display: flex;
  justify-content: space-around;
  padding: 16px 0;
  border-top: 1px solid var(--border-color);
}

.stat-item {
  text-align: center;
}

.stat-number {
  font-size: 22px;
  font-weight: 700;
  color: var(--accent-blue);
}

.stat-label {
  font-size: 13px;
  color: var(--text-secondary);
  margin-top: 4px;
}

.notice-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--border-color);
}

.notice-item {
  margin-bottom: 16px;
}

.notice-time {
  font-size: 12px;
  color: var(--text-secondary);
  margin-bottom: 6px;
}

.notice-content {
  font-size: 14px;
  line-height: 1.6;
  color: var(--text-primary);
}
</style>