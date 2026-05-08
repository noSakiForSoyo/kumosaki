<template>
  <header class="top-navbar">
    <div class="navbar-container">
      <div class="logo" @click="router.push('/home')" title="回到首页">
        <span class="logo-mark" aria-hidden="true">☁</span>
        <span class="logo-text">Kumosaki</span>
      </div>

      <nav class="nav-menu" aria-label="主导航">
        <router-link :class="{ active: isActive('/home') }" class="nav-item" to="/home">首页</router-link>
        <router-link :class="{ active: isActive('/archive') }" class="nav-item" to="/archive">归档</router-link>
        <router-link :class="{ active: isActive('/categories') }" class="nav-item" to="/categories">分类</router-link>
        <router-link :class="{ active: isActive('/tags') }" class="nav-item" to="/tags">标签</router-link>
        <router-link :class="{ active: isActive('/friends') }" class="nav-item" to="/friends">友链</router-link>
        <router-link :class="{ active: isActive('/about') }" class="nav-item" to="/about">关于</router-link>
      </nav>

      <div class="navbar-right">
        <el-button text class="icon-btn" aria-label="搜索文章" @click="triggerSearch">
          <el-icon><Search /></el-icon>
        </el-button>

        <el-button
          text
          class="icon-btn theme-toggle"
          :aria-label="isDark ? '切换为浅色模式' : '切换为深色模式'"
          @click="toggleTheme"
        >
          <el-icon><Moon v-if="!isDark" /><Sunny v-else /></el-icon>
        </el-button>

        <template v-if="!isLoggedIn">
          <el-button type="primary" class="login-btn" @click="goToLogin">
            <el-icon><User /></el-icon>
            登录
          </el-button>
        </template>

        <template v-else>
          <el-button
            text
            class="text-action"
            @click="goToProfile"
          >
            <el-icon><User /></el-icon>
            个人设置
          </el-button>
          <el-button
            text
            class="text-action"
            @click="goToConsole"
          >
            控制台
          </el-button>
          <el-button text type="danger" class="logout-btn" @click="logout">登出</el-button>
        </template>
      </div>
    </div>
  </header>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router'
import { Moon, Search, Sunny, User } from '@element-plus/icons-vue'
import { computed, onMounted, ref } from 'vue'
import { getStoredTheme, applyTheme } from '../../theme.js'

const router = useRouter()
const route = useRoute()

const goToLogin = () => router.push('/login')
const goToProfile = () => router.push('/profile')
const goToConsole = () => router.push('/admin')

const isActive = (path) => {
  if (path === '/home') return route.path === '/home'
  return route.path === path || route.path.startsWith(`${path}/`)
}

const isLoggedIn = ref(false)
const theme = ref(
  typeof document !== 'undefined' && document.documentElement.dataset.theme === 'dark' ? 'dark' : 'light'
)

const isDark = computed(() => theme.value === 'dark')

const emit = defineEmits(['trigger-search'])

const toggleTheme = () => {
  const next = theme.value === 'dark' ? 'light' : 'dark'
  applyTheme(next)
  theme.value = next
}

const triggerSearch = () => {
  emit('trigger-search')
}

const checkLoginStatus = () => {
  const token = localStorage.getItem('token')
  isLoggedIn.value = !!token
}

const logout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('userInfo')
  isLoggedIn.value = false
  router.push('/login')
}

onMounted(() => {
  theme.value = getStoredTheme()
  checkLoginStatus()
})
</script>

<style scoped>
.top-navbar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 56px;
  background: var(--nav-bg);
  backdrop-filter: blur(18px) saturate(140%);
  -webkit-backdrop-filter: blur(18px) saturate(140%);
  border-bottom: 1px solid var(--nav-border);
  box-shadow: 0 10px 36px rgba(0, 0, 0, 0.12);
  z-index: 1000;
}

html[data-theme='dark'] .top-navbar {
  box-shadow: 0 10px 36px rgba(0, 0, 0, 0.35);
}

.top-navbar::after {
  content: '';
  position: absolute;
  left: 0;
  right: 0;
  bottom: 0;
  height: 1px;
  background: var(--nav-line);
  opacity: 0.9;
  pointer-events: none;
}

.navbar-container {
  max-width: 1280px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 1.125rem;
  font-weight: 700;
  color: var(--text-primary);
  cursor: pointer;
  transition: color 0.2s ease;
  letter-spacing: -0.03em;
}

.logo:hover {
  background: linear-gradient(120deg, var(--accent-blue), var(--accent-purple));
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
}

.logo-mark {
  font-size: 1.35rem;
  opacity: 0.95;
}

.logo-text {
  font-family: var(--font-display, inherit);
}

.nav-menu {
  display: flex;
  align-items: center;
  gap: 4px;
  flex: 1;
  justify-content: center;
  margin: 0 16px;
}

.nav-item {
  position: relative;
  padding: 8px 14px;
  color: var(--text-secondary);
  text-decoration: none;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  transition:
    background 0.25s cubic-bezier(0.16, 1, 0.3, 1),
    color 0.25s ease,
    box-shadow 0.25s ease;
  white-space: nowrap;
}

.nav-item::after {
  content: '';
  position: absolute;
  left: 12px;
  right: 12px;
  bottom: 4px;
  height: 2px;
  border-radius: 2px;
  background: linear-gradient(90deg, var(--accent-blue), var(--accent-purple));
  transform: scaleX(0);
  transform-origin: center;
  opacity: 0;
  transition:
    transform 0.32s cubic-bezier(0.16, 1, 0.3, 1),
    opacity 0.25s ease;
}

.nav-item:hover,
.nav-item.active {
  color: var(--text-primary);
  background: rgba(33, 38, 45, 0.72);
  box-shadow: inset 0 0 0 1px rgba(108, 182, 255, 0.08);
}

.nav-item:hover::after,
.nav-item.active::after {
  transform: scaleX(1);
  opacity: 1;
}

@media (prefers-reduced-motion: reduce) {
  .nav-item::after {
    transition: none;
  }
}

.navbar-right {
  display: flex;
  align-items: center;
  gap: 6px;
}

.icon-btn {
  color: var(--text-secondary);
  padding: 8px;
  border-radius: 8px;
}

.icon-btn:hover {
  color: var(--text-primary);
  background: var(--bg-tertiary);
}

.login-btn {
  border-radius: 8px;
  font-weight: 600;
  padding: 8px 16px;
}

.text-action {
  color: var(--text-secondary);
  font-size: 14px;
}

.text-action:hover {
  color: var(--accent-blue);
}

.logout-btn {
  font-size: 14px;
}

@media (max-width: 900px) {
  .navbar-container {
    padding: 0 12px;
    gap: 8px;
  }

  .nav-menu {
    justify-content: flex-start;
    overflow-x: auto;
    margin: 0 8px;
    padding-bottom: 2px;
    -webkit-overflow-scrolling: touch;
    scrollbar-width: none;
    mask-image: linear-gradient(to right, transparent, black 12px, black calc(100% - 12px), transparent);
  }

  .nav-menu::-webkit-scrollbar {
    display: none;
  }

  .nav-item {
    padding: 8px 12px;
    font-size: 13px;
  }

  .logo {
    font-size: 1rem;
  }
}
</style>
