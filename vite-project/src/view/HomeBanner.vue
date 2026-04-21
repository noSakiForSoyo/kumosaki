<template>
  <div class="hero-banner">
    <div class="banner-content">
      <h1 class="blog-title animated">nosakiforsoyo的博客</h1>

      <!-- 一言打字机效果 -->
      <div class="blog-intro">
        {{ hitokoto }}<span v-if="hitokoto" class="typed-cursor">|</span>
      </div>

      <!-- 联系方式 -->
      <div class="blog-contact">
        <a href="http://wpa.qq.com/msgrd?v=3&uin=2792891268" target="_blank" class="contact-icon">QQ</a>
        <a href="https://github.com/NoSakiForSoyo" target="_blank" class="contact-icon">GitHub</a>
      </div>
    </div>

    <!-- 向下滚动提示 -->
    <div class="scroll-down" @click="emit('scroll-down')">
      <el-icon class="scroll-icon"><ArrowDownBold /></el-icon>
      <span>向下滚动探索</span>
    </div>
  </div>
</template>

<script setup>
import { ArrowDownBold } from '@element-plus/icons-vue'
import { defineProps, defineEmits } from 'vue'
const props = defineProps({
  hitokoto: {
    type: String,
    default: '欢迎来到我的个人博客'
  }
})

const emit = defineEmits(['scroll-down'])

</script>

<style scoped>
.hero-banner {
  height: 100vh;
  min-height: 650px;
  background: linear-gradient(rgba(0,0,0,0.4), rgba(0,0,0,0.6)),
  url('../assets/background.jpg') center/cover no-repeat;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  color: white;
  text-align: center;
}

.banner-content {
  z-index: 2;
}

.blog-title {
  font-size: 3rem;
  font-weight: 700;
  margin-bottom: 20px;
  text-shadow: 0 4px 12px rgba(0, 0, 0, 0.6);
}

.blog-intro {
  font-size: 1rem;
  max-width: 600px;
  margin: 0 auto 40px;
  line-height: 1.6;
  opacity: 0.95;
}

.blog-contact {
  display: flex;
  gap: 24px;
  justify-content: center;
  font-size: 1.4rem;
}

.contact-icon {
  color: white;
  transition: all 0.3s;
}

.contact-icon:hover {
  color: var(--accent-blue);
  transform: translateY(-4px);
}

.scroll-down {
  position: absolute;
  bottom: 60px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  flex-direction: column;
  align-items: center;
  cursor: pointer;
  color: rgba(255,255,255,0.8);
  transition: all 0.4s;
}

.scroll-down:hover {
  color: white;
}

.scroll-icon {
  font-size: 2rem;
  animation: bounce 2s infinite;
}

@keyframes bounce {
  0%, 20%, 50%, 80%, 100% { transform: translateY(0); }
  40%, 70% { transform: translateY(-15px); }
}
</style>