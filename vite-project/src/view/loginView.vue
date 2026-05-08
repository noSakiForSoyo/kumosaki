<script setup>
import { reactive, ref } from 'vue'
import {ElMessage} from 'element-plus'
import {doPost} from "../http/httpRequest.js";
import {useRouter} from "vue-router"
import {useUserStore} from '../store/user.js'
const {setUser} = useUserStore()
const router=useRouter()
const form = reactive({
  username: '',
  password: ''
})

const formRef = ref(null)

const loading = ref(false)

const login = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  loading.value = true
  try {
    const response = await doPost('/login', {
      username: form.username,
      password: form.password,
    })
    const { code, data, message } = response
    if (code === 200) {
      const token = data?.token || data
      const userInfo = data?.user || data
      localStorage.setItem('token', token)
      setUser(userInfo)
      ElMessage.success(message || '登录成功')
      await router.push('/home')
    } else {
      ElMessage.error(message || '登录失败')
    }
  } catch (err) {
    ElMessage.error(err.message || '登录请求失败')
  } finally {
    loading.value = false
  }
}

const rules = {
  username:[
    {required:true,message:'请输入用户名',trigger:'blur'},
    {min:3,max:8,message: '长度在3到8字符之间',trigger:'blur'}
  ],
  password:[
    {required:true,message:'请输入密码',trigger:'blur'},
    {min:3,max:20,message: '长度在3到20字符之间',trigger:'blur'}
  ]
}
</script>

<template>
  <div class="login-page">

    <div class="bg"></div>

    <div class="avatar-corner">
      <el-avatar
          :size="90"
          src="/myHead.jpg"
          class="chibi-avatar"
      />
    </div>

    <div class="login-card">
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

        <el-button
            type="primary"
            round
            class="login-btn"
            @click="login"
        >
          登录
        </el-button>

        <div class="register-link">
          <span @click="router.push('/register')">还没有账号？去注册</span>
        </div>

      </el-form>
    </div>
  </div>
</template>

<style scoped>
.login-page {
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

.login-card {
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
  gap: 24px;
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

.login-btn {
  height: 50px;
  font-size: 16px;
  font-weight: 600;
  background: linear-gradient(90deg, #3b82f6, #60a5fa);
  border: none;
  margin-top: 12px;
  box-shadow: 0 6px 20px rgba(59, 130, 246, 0.4);
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 10px 30px rgba(59, 130, 246, 0.5);
}

.register-link {
  margin-top: 16px;
  color: rgba(255, 255, 255, 0.8);
  font-size: 14px;
  cursor: pointer;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.5);
}

.register-link span:hover {
  color: white;
  text-decoration: underline;
}
</style>