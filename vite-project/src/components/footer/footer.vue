<template>
  <footer class="footer">
    <div class="footer-content">
      <p>© {{ currentYear }} noSakiforSoyo 的个人博客</p>
      <p class="powered">
        Powered by Spring Boot + Vue 3 + Element Plus
      </p>
      <div class="footer-links">
        <a href="https://github.com/nosakiforsoyo/kumosaki" target="_blank" rel="noopener noreferrer">GitHub</a>
        <span class="separator">·</span>
        <router-link to="/about">关于</router-link>
        <span class="separator">·</span>
        <router-link to="/home">首页</router-link>
      </div>
    </div>
  </footer>
</template>

<script setup>
import { ref } from 'vue'
const currentYear = ref(new Date().getFullYear())
</script>

<style scoped>
.footer {
  position: relative;
  background: var(--bg-secondary);
  padding: 50px 0 40px;
  color: var(--text-secondary);
  text-align: center;
  font-size: 14px;
}

html[data-theme='dark'] .footer {
  background: linear-gradient(180deg, rgba(18, 22, 28, 0.97), var(--bg-secondary));
}

.footer::before {
  content: '';
  position: absolute;
  left: 0;
  right: 0;
  top: 0;
  height: 1px;
  background: linear-gradient(
    90deg,
    transparent,
    rgba(108, 182, 255, 0.35) 25%,
    rgba(163, 113, 247, 0.28) 55%,
    rgba(63, 185, 80, 0.22) 78%,
    transparent
  );
  opacity: 0.9;
}

html[data-theme='light'] .footer::before {
  background: linear-gradient(
    90deg,
    transparent,
    rgba(9, 105, 218, 0.18) 28%,
    rgba(130, 80, 223, 0.12) 52%,
    rgba(26, 127, 55, 0.1) 72%,
    transparent
  );
  opacity: 1;
}

.footer-content p {
  margin: 6px 0;
}

.powered {
  font-size: 13px;
  opacity: 0.7;
}

.footer-links {
  margin-top: 16px;
}

.footer-links :deep(a) {
  color: var(--text-secondary);
  text-decoration: none;
  margin: 0 10px;
  transition: color 0.2s ease;
}

.footer-links :deep(a:hover) {
  color: var(--accent-blue);
}

.separator {
  color: var(--text-secondary);
  opacity: 0.4;
}
</style>