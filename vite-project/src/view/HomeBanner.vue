<template>
  <section class="hero-banner" aria-label="站点标题">
    <div class="hero-gradient" aria-hidden="true" />
    <div class="hero-noise" aria-hidden="true" />
    <div class="hero-mesh" aria-hidden="true" />
    <div class="hero-orbs" aria-hidden="true">
      <span class="orb orb-1" />
      <span class="orb orb-2" />
      <span class="orb orb-3" />
    </div>

    <div class="banner-content">
      <p class="hero-eyebrow">Welcome</p>
      <h1 class="blog-title">nosakiforsoyo 的博客</h1>

      <div class="blog-intro" role="status">
        <span class="intro-text">{{ hitokoto }}</span>
        <span v-if="hitokoto" class="typed-cursor" aria-hidden="true">|</span>
      </div>

      <div class="blog-contact">
        <a
          href="http://wpa.qq.com/msgrd?v=3&uin=2792891268"
          target="_blank"
          rel="noopener noreferrer"
          class="contact-pill"
        >
          QQ
        </a>
        <a
          href="https://github.com/NoSakiForSoyo"
          target="_blank"
          rel="noopener noreferrer"
          class="contact-pill"
        >
          GitHub
        </a>
      </div>
    </div>

    <button type="button" class="scroll-down" @click="emit('scroll-down')">
      <el-icon class="scroll-icon"><ArrowDownBold /></el-icon>
      <span>浏览内容</span>
    </button>
  </section>
</template>

<script setup>
import { ArrowDownBold } from '@element-plus/icons-vue'

defineProps({
  hitokoto: {
    type: String,
    default: '欢迎来到我的个人博客',
  },
})

const emit = defineEmits(['scroll-down'])
</script>

<style scoped>
.hero-banner {
  position: relative;
  min-height: 100vh;
  min-height: 100dvh;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  color: var(--hero-text);
  overflow: hidden;
  padding: 56px 20px 100px;
  background: var(--hero-overlay), url('../assets/background.jpg') center / cover no-repeat;
}

.hero-gradient {
  position: absolute;
  inset: 0;
  background: var(--hero-gradient-mist);
  pointer-events: none;
}

.hero-noise {
  position: absolute;
  inset: 0;
  opacity: 0.028;
  background-image: url("data:image/svg+xml,%3Csvg viewBox='0 0 256 256' xmlns='http://www.w3.org/2000/svg'%3E%3Cfilter id='n'%3E%3CfeTurbulence type='fractalNoise' baseFrequency='0.9' numOctaves='4' stitchTiles='stitch'/%3E%3C/filter%3E%3Crect width='100%25' height='100%25' filter='url(%23n)'/%3E%3C/svg%3E");
  pointer-events: none;
}

.hero-mesh {
  position: absolute;
  inset: 0;
  opacity: var(--hero-mesh-opacity);
  background: radial-gradient(circle at 1px 1px, var(--hero-mesh-dot) 1px, transparent 0);
  background-size: 28px 28px;
  mask-image: radial-gradient(ellipse 70% 55% at 50% 38%, black 20%, transparent 75%);
  pointer-events: none;
}

.hero-orbs {
  position: absolute;
  inset: 0;
  overflow: hidden;
  pointer-events: none;
}

.orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(56px);
  mix-blend-mode: var(--hero-orb-blend);
  opacity: var(--hero-orb-opacity);
  animation: orb-float 14s ease-in-out infinite;
}

.orb-1 {
  width: min(52vw, 420px);
  height: min(52vw, 420px);
  left: -12%;
  top: 18%;
  background: radial-gradient(circle at 35% 35%, rgba(108, 182, 255, 0.55), transparent 62%);
  animation-delay: 0s;
}

.orb-2 {
  width: min(42vw, 360px);
  height: min(42vw, 360px);
  right: -8%;
  top: 32%;
  background: radial-gradient(circle at 50% 50%, rgba(163, 113, 247, 0.42), transparent 65%);
  animation-delay: -4s;
}

.orb-3 {
  width: min(48vw, 380px);
  height: min(48vw, 380px);
  left: 28%;
  bottom: -18%;
  background: radial-gradient(circle at 40% 40%, rgba(63, 185, 80, 0.28), transparent 68%);
  animation-delay: -7s;
}

@keyframes orb-float {
  0%,
  100% {
    transform: translate(0, 0) scale(1);
  }
  40% {
    transform: translate(3%, -2%) scale(1.06);
  }
  70% {
    transform: translate(-2%, 2%) scale(0.96);
  }
}

@media (prefers-reduced-motion: reduce) {
  .orb {
    animation: none;
    opacity: 0.35;
  }
}

.banner-content {
  position: relative;
  z-index: 2;
  max-width: 720px;
}

.hero-eyebrow {
  display: inline-block;
  font-size: 0.8125rem;
  font-weight: 600;
  letter-spacing: 0.32em;
  text-transform: uppercase;
  margin-bottom: 16px;
  padding: 6px 14px;
  border-radius: 999px;
  color: var(--hero-eyebrow-fg);
  background: var(--hero-eyebrow-bg);
  border: 1px solid var(--hero-eyebrow-border);
  box-shadow: 0 0 0 1px rgba(0, 0, 0, 0.06) inset;
  background-size: 200% 200%;
  animation: eyebrow-shimmer 8s ease-in-out infinite;
}

@keyframes eyebrow-shimmer {
  0%,
  100% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
}

@media (prefers-reduced-motion: reduce) {
  .hero-eyebrow {
    animation: none;
  }
}

.blog-title {
  font-size: clamp(2rem, 5vw, 3.25rem);
  font-weight: 800;
  line-height: 1.12;
  margin-bottom: 20px;
  letter-spacing: -0.03em;
  background: var(--hero-title-grad);
  background-size: 160% 160%;
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(var(--hero-title-shadow));
  animation: title-glow 18s ease-in-out infinite alternate;
}

@keyframes title-glow {
  0% {
    background-position: 0% 50%;
  }
  100% {
    background-position: 100% 50%;
  }
}

@media (prefers-reduced-motion: reduce) {
  .blog-title {
    animation: none;
    background: none;
    color: var(--hero-text);
    -webkit-text-fill-color: var(--hero-text);
    filter: none;
  }
}

.blog-intro {
  font-size: 1.05rem;
  max-width: 560px;
  margin: 0 auto 36px;
  line-height: 1.75;
  color: var(--hero-text-muted);
  min-height: 1.75em;
}

.intro-text {
  display: inline;
}

.typed-cursor {
  display: inline;
  margin-left: 2px;
  animation: blink 1s step-end infinite;
  color: var(--accent-blue);
  font-weight: 600;
}

@keyframes blink {
  50% {
    opacity: 0;
  }
}

.blog-contact {
  display: flex;
  gap: 12px;
  justify-content: center;
  flex-wrap: wrap;
}

.contact-pill {
  position: relative;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  padding: 11px 24px;
  border-radius: 999px;
  font-size: 0.9375rem;
  font-weight: 600;
  color: var(--hero-pill-text);
  text-decoration: none;
  isolation: isolate;
  background: var(--hero-pill-face) padding-box, var(--hero-pill-edge) border-box;
  border: 1px solid transparent;
  backdrop-filter: blur(12px) saturate(130%);
  box-shadow: var(--hero-pill-shadow);
  transition:
    transform 0.28s cubic-bezier(0.16, 1, 0.3, 1),
    box-shadow 0.28s ease,
    filter 0.28s ease;
}

.contact-pill::after {
  content: '';
  position: absolute;
  inset: -2px;
  border-radius: inherit;
  z-index: -1;
  background: conic-gradient(
    from 220deg,
    rgba(108, 182, 255, 0.35),
    rgba(163, 113, 247, 0.35),
    rgba(63, 185, 80, 0.25),
    rgba(108, 182, 255, 0.35)
  );
  opacity: 0;
  filter: blur(10px);
  transition: opacity 0.35s ease;
}

.contact-pill:hover {
  transform: translateY(-3px) scale(1.02);
  box-shadow: var(--hero-pill-hover-shadow);
  filter: brightness(1.03);
  color: var(--hero-pill-text-hover);
}

.contact-pill:hover::after {
  opacity: 1;
}

@media (prefers-reduced-motion: reduce) {
  .contact-pill:hover {
    transform: none;
  }
}

.scroll-down {
  position: absolute;
  bottom: 36px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  color: var(--hero-scroll);
  background: none;
  border: none;
  font: inherit;
  font-size: 0.8125rem;
  letter-spacing: 0.06em;
  transition: color 0.25s ease;
}

.scroll-down:hover {
  color: var(--hero-scroll-hover);
  text-shadow: var(--hero-scroll-glow);
}

.scroll-icon {
  font-size: 1.75rem;
  animation: bounce 2.2s ease-in-out infinite;
}

@keyframes bounce {
  0%,
  100% {
    transform: translateY(0);
  }
  45% {
    transform: translateY(-10px);
  }
}
</style>
