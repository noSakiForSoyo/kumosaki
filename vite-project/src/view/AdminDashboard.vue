<template>
  <div class="admin-dashboard">
    <!-- 侧边栏 -->
    <aside class="admin-sidebar">
      <div class="sidebar-header" @click="$router.push('/home')" title="回到首页">
        <span class="sidebar-logo">☁</span>
        <span class="sidebar-title">Kumosaki</span>
      </div>

      <nav class="sidebar-nav">
        <router-link
          v-for="item in menuItems"
          :key="item.path"
          :to="item.path"
          class="nav-item"
          :class="{ active: isActive(item.path) }"
        >
          <el-icon><component :is="item.icon" /></el-icon>
          <span>{{ item.label }}</span>
        </router-link>
      </nav>

      <div class="sidebar-footer">
        <el-button text class="back-btn" @click="$router.push('/home')">
          <el-icon><Back /></el-icon>
          <span>返回前台</span>
        </el-button>
      </div>
    </aside>

    <!-- 主内容区 -->
    <main class="admin-main">
      <header class="admin-topbar">
        <div class="topbar-left">
          <h2 class="page-title">{{ currentTitle }}</h2>
        </div>
        <div class="topbar-right">
          <el-button
            text
            class="icon-btn theme-toggle"
            @click="toggleTheme"
            :aria-label="isDark ? '切换浅色' : '切换深色'"
          >
            <el-icon><Moon v-if="!isDark" /><Sunny v-else /></el-icon>
          </el-button>
          <el-button text type="danger" @click="handleLogout">登出</el-button>
        </div>
      </header>

      <div class="admin-content">
        <router-view />
      </div>
    </main>
  </div>
</template>

<script setup>
import { computed, onMounted, onUnmounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Document, Collection, Bell, User, Back, Moon, Sunny } from '@element-plus/icons-vue'
import { applyTheme } from '../theme.js'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()

const menuItems = [
  { path: '/admin/articles', label: '文章管理', icon: 'Document' },
  { path: '/admin/categories', label: '分类管理', icon: 'Collection' },
  { path: '/admin/notices', label: '公告管理', icon: 'Bell' },
  { path: '/admin/profile', label: '个人设置', icon: 'User' }
]

const titleMap = {
  '/admin/articles': '文章管理',
  '/admin/categories': '分类管理',
  '/admin/notices': '公告管理',
  '/admin/profile': '个人设置'
}

const currentTitle = computed(() => titleMap[route.path] || '控制台')

const isActive = (path) => route.path === path || route.path.startsWith(path + '/')

const theme = ref(
  typeof document !== 'undefined' && document.documentElement.dataset.theme === 'dark' ? 'dark' : 'light'
)
const isDark = computed(() => theme.value === 'dark')

const toggleTheme = () => {
  const next = theme.value === 'dark' ? 'light' : 'dark'
  applyTheme(next)
  theme.value = next
}

const handleLogout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('userInfo')
  ElMessage.success('已退出登录')
  router.push('/login')
}

// 同步主题
let mdThemeObserver
onMounted(() => {
  const syncTheme = () => {
    theme.value = document.documentElement.dataset.theme === 'dark' ? 'dark' : 'light'
  }
  syncTheme()
  mdThemeObserver = new MutationObserver(syncTheme)
  mdThemeObserver.observe(document.documentElement, { attributes: true, attributeFilter: ['data-theme'] })
})

onUnmounted(() => {
  mdThemeObserver?.disconnect()
})
</script>

<style scoped>
.admin-dashboard {
  display: flex;
  min-height: 100vh;
  background: var(--bg-primary);
}

/* 侧边栏 */
.admin-sidebar {
  width: 220px;
  min-width: 220px;
  background: var(--bg-secondary);
  border-right: 1px solid var(--border-color);
  display: flex;
  flex-direction: column;
  position: fixed;
  top: 0;
  left: 0;
  height: 100vh;
  z-index: 100;
}

.sidebar-header {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 22px 20px;
  border-bottom: 1px solid var(--border-color);
  cursor: pointer;
  user-select: none;
}

.sidebar-logo {
  font-size: 24px;
}

.sidebar-title {
  font-size: 1.15rem;
  font-weight: 700;
  color: var(--text-primary);
  letter-spacing: -0.02em;
}

.sidebar-nav {
  flex: 1;
  padding: 12px 10px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 14px;
  border-radius: 8px;
  color: var(--text-secondary);
  text-decoration: none;
  font-size: 0.92rem;
  transition: all 0.2s;
}

.nav-item:hover {
  background: var(--bg-tertiary);
  color: var(--text-primary);
}

.nav-item.active {
  background: var(--brand-bg, rgba(64, 158, 255, 0.12));
  color: var(--brand-color, #409EFF);
  font-weight: 600;
}

.sidebar-footer {
  padding: 16px 14px;
  border-top: 1px solid var(--border-color);
}

.back-btn {
  width: 100%;
  justify-content: flex-start;
  color: var(--text-secondary);
}

/* 主内容区 */
.admin-main {
  flex: 1;
  margin-left: 220px;
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

.admin-topbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 14px 28px;
  background: var(--bg-secondary);
  border-bottom: 1px solid var(--border-color);
  position: sticky;
  top: 0;
  z-index: 50;
}

.page-title {
  margin: 0;
  font-size: 1.25rem;
  font-weight: 700;
  color: var(--text-primary);
}

.topbar-right {
  display: flex;
  align-items: center;
  gap: 8px;
}

.admin-content {
  flex: 1;
  padding: 24px 28px;
}

/* 响应式 */
@media (max-width: 768px) {
  .admin-sidebar {
    width: 60px;
    min-width: 60px;
  }
  .admin-sidebar .sidebar-title,
  .admin-sidebar .nav-item span,
  .admin-sidebar .back-btn span {
    display: none;
  }
  .admin-sidebar .nav-item {
    justify-content: center;
    padding: 10px;
  }
  .admin-main {
    margin-left: 60px;
  }
  .admin-content {
    padding: 16px;
  }
}
</style>
