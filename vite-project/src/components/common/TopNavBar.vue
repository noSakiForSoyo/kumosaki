<template>
  <header class="top-navbar">
    <div class="navbar-container">
      <!-- 左侧 Logo -->
      <div class="logo" @click="router.push('/BloggerHome')">
        🌧️ Kumosaki
      </div>

      <!-- 中间导航菜单 -->
      <nav class="nav-menu">
        <router-link :class="{ active: isActive('/') }" class="nav-item" to="/home">首页</router-link>
        <router-link :class="{ active: isActive('/archive') }" class="nav-item" to="/archive">归档</router-link>
        <router-link :class="{ active: isActive('/category') }" class="nav-item" to="/category">分类</router-link>
        <router-link :class="{ active: isActive('/tags') }" class="nav-item" to="/tags">标签</router-link>
        <router-link :class="{ active: isActive('/friends') }" class="nav-item" to="/friends">友链</router-link>
        <router-link :class="{ active: isActive('/about') }" class="nav-item" to="/about">关于</router-link>
      </nav>

      <!-- 右侧功能区 -->
      <div class="navbar-right">

        <el-button text class="icon-btn" @click="triggerSearch">
          <el-icon><Search /></el-icon>
        </el-button>

        <el-button class="icon-btn" text>
          <el-icon>
            <Cpu/>
          </el-icon>
        </el-button>

        <el-button class="icon-btn" text>
          <el-icon>
            <Star/>
          </el-icon>
        </el-button>

        <el-button class="icon-btn" text>
          <el-icon>
            <Notification/>
          </el-icon>
        </el-button>

        <template v-if="!isLoggedIn">
          <el-button type="primary" class="login-btn" @click="goToLogin">
            <el-icon><User /></el-icon> 登录
          </el-button>
        </template>

        <template v-else>
          <el-button text class="icon-btn" @click="goToProfile">
            个人主页
          </el-button>
          <el-button type="danger" class="logout-btn" @click="logout">
            登出
          </el-button>
        </template>
      </div>
    </div>

  </header>
</template>

<script setup>
import {useRoute, useRouter} from 'vue-router'
import {Cpu, Notification, Search, Star, User} from '@element-plus/icons-vue'
import {onMounted, ref} from "vue";
const router = useRouter()
const route = useRoute()

const goToLogin = () => router.push('/login')

const isActive = (path) => route.path === path

const isLoggedIn = ref(false)

const emit = defineEmits(['trigger-search'])

const triggerSearch = () => {
  emit('trigger-search')
}
const checkLoginStatus = () => {
  const token = localStorage.getItem('token')
  isLoggedIn.value = !!token   // token 存在就认为已登录
}
const logout = () => {
  localStorage.removeItem('token')   // 清除 Token
  isLoggedIn.value = false
  router.push('/')
}

onMounted(() => {
  checkLoginStatus()
})
</script>

<style scoped>
.top-navbar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 50px;
  background: rgba(13, 17, 23, 0.95);
  backdrop-filter: blur(10px);
  border-bottom: 1px solid var(--border-color);
  z-index: 1000;
}

.navbar-container {
  max-width: 1400px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
}

.logo {
  font-size: 22px;
  font-weight: 700;
  color: var(--text-primary);
  cursor: pointer;
  transition: all 0.3s;
}

.logo:hover {
  color: var(--accent-blue);
}

.nav-menu {
  display: flex;
  gap: 8px;
}

.nav-item {
  padding: 8px 16px;
  color: var(--text-secondary);
  text-decoration: none;
  border-radius: 6px;
  font-size: 15px;
  transition: all 0.3s;
}

.nav-item:hover,
.nav-item.active {
  color: var(--text-primary);
  background: var(--bg-tertiary);
}

.navbar-right {
  display: flex;
  align-items: center;
  gap: 8px;
}

.icon-btn {
  color: var(--text-secondary);
  padding: 8px;
}

.icon-btn:hover {
  color: var(--text-primary);
  background: var(--bg-tertiary);
}

.login-btn {
  background: var(--accent-green);
  border-color: var(--accent-green);
  color: white;
}

.login-btn:hover {
  background: #2ea043;
  border-color: #2ea043;
}
</style>