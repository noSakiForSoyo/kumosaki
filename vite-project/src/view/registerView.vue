<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { doPost } from "../http/httpRequest.js"
import { useRouter } from "vue-router"

const router = useRouter()

const form = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  phone: ''
})

const formRef = ref(null)
const loading = ref(false)

const register = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  // 二次校验密码一致
  if (form.password !== form.confirmPassword) {
    ElMessage.error('两次输入的密码不一致')
    return
  }

  loading.value = true
  try {
    const response = await doPost("/register", {
      username: form.username,
      password: form.password,
      phone: form.phone
    })

    const { code, message } = response
    if (code === 200) {
      ElMessage.success(message || "注册成功，请登录")
      router.push('/login')
    } else {
      ElMessage.error(message || "注册失败")
    }
  } catch (err) {
    ElMessage.error(err.message || "请求失败")
  } finally {
    loading.value = false
  }
}

// 返回登录页
const goLogin = () => {
  router.push('/login')
}

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 8, message: '长度在3到8字符之间', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '长度在6到20字符之间', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ]
}
</script>

<template>
  <div class="register-page">
    <div class="bg"></div>

    <div class="avatar-corner">
      <el-avatar
          :size="90"
          src="/myHead.jpg"
          class="chibi-avatar"
      />
    </div>

    <div class="register-card">
      <el-form
          :model="form"
          class="form"
          ref="formRef"
          :rules="rules"
      >
        <el-form-item prop="username" class="label-wrapper">
          <span class="form-label">UserName</span>
          <el-input
              v-model="form.username"
              placeholder="请输入用户名"
              clearable
              class="input-field"
          />
        </el-form-item>

        <el-form-item prop="password" class="label-wrapper">
          <span class="form-label">Password</span>
          <el-input
              v-model="form.password"
              type="password"
              placeholder="请输入密码"
              show-password
              class="input-field"
          />
        </el-form-item>

        <el-form-item prop="confirmPassword" class="label-wrapper">
          <span class="form-label">Confirm</span>
          <el-input
              v-model="form.confirmPassword"
              type="password"
              placeholder="请再次输入密码"
              show-password
              class="input-field"
          />
        </el-form-item>

        <el-form-item prop="phone" class="label-wrapper">
          <span class="form-label">Phone</span>
          <el-input
              v-model="form.phone"
              placeholder="请输入手机号"
              clearable
              class="input-field"
          />
        </el-form-item>

        <el-button
            type="primary"
            round
            class="register-btn"
            @click="register"
            :loading="loading"
        >
          注册
        </el-button>

        <div class="login-link">
          <span @click="goLogin">已有账号？去登录</span>
        </div>
      </el-form>
    </div>
  </div>
</template>

<style scoped>
.register-page {
  height: 100vh;
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  font-family: system-ui, -apple-system, sans-serif;
}

.bg {
  position: absolute;
  inset: 0;
  background: url('../assets/muzimi.jpg') center/cover no-repeat;
  filter: brightness(0.85) blur(0.8px);
  z-index: 1;
}

.avatar-corner {
  position: absolute;
  top: 30px;
  left: 30px;
  z-index: 5;
}

.chibi-avatar {
  border: 3px solid rgba(255, 255, 255, 0.7);
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.4);
  background: white;
}

.register-card {
  position: relative;
  z-index: 3;
  width: 380px;
  max-width: 90%;
  padding: 40px 32px;
  border-radius: 24px;
  background: rgba(255, 255, 255, 0.22);
  backdrop-filter: blur(3px);
  -webkit-backdrop-filter: blur(16px);
  border: 1px solid rgba(255, 255, 255, 0.25);
  box-shadow: 0 15px 50px rgba(0, 0, 0, 0.35);
  text-align: center;
}

.form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

:deep(.el-form-item) {
  margin-bottom: 0;
}

.form-label {
  display: block;
  margin-bottom: 8px;
  color: rgba(255, 255, 255, 0.9);
  font-size: 15px;
  font-weight: 500;
  text-shadow: 0 1px 3px rgba(0, 0, 0, 0.6);
}

.input-field :deep(.el-input__wrapper) {
  background: rgba(255, 255, 255, 0.35);
  border: 1px solid rgba(255, 255, 255, 0.4);
  border-radius: 12px;
  height: 48px;
  backdrop-filter: blur(4px);
  box-shadow: inset 0 1px 4px rgba(0, 0, 0, 0.1);
  color: white;
  transition: all 0.2s;
}

.input-field :deep(.el-input__wrapper:hover),
.input-field :deep(.el-input__wrapper.is-focus) {
  background: rgba(255, 255, 255, 0.45);
  border-color: rgba(255, 255, 255, 0.7);
}

.input-field :deep(.el-input__inner) {
  color: white;
}

.input-field :deep(.el-input__inner::placeholder) {
  color: rgba(255, 255, 255, 0.7);
}

.register-btn {
  height: 50px;
  font-size: 16px;
  font-weight: 600;
  background: linear-gradient(90deg, #10b981, #34d399);
  border: none;
  margin-top: 8px;
  box-shadow: 0 6px 20px rgba(16, 185, 129, 0.4);
}

.register-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 10px 30px rgba(16, 185, 129, 0.5);
}

.login-link {
  margin-top: 16px;
  color: rgba(255, 255, 255, 0.8);
  font-size: 14px;
  cursor: pointer;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.5);
}

.login-link span:hover {
  color: white;
  text-decoration: underline;
}
</style>