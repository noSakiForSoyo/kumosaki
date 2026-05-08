<template>
  <div class="profile-settings">
    <el-card class="profile-card">
      <div class="section-header">
        <h3>个人资料</h3>
      </div>

      <el-form :model="formData" label-width="100px" v-loading="loading" class="profile-form">
        <!-- 头像 -->
        <el-form-item label="头像">
          <div class="avatar-section">
            <div class="avatar-wrapper" @click="triggerFileInput" title="点击更换头像">
              <el-avatar :size="80" :src="avatarPreview" class="avatar-img">
                <el-icon :size="36"><UserFilled /></el-icon>
              </el-avatar>
              <div class="avatar-overlay">
                <el-icon :size="20"><Camera /></el-icon>
              </div>
            </div>
            <input
              ref="fileInputRef"
              type="file"
              accept="image/*"
              style="display:none"
              @change="handleFileChange"
            />
            <div class="avatar-hint">
              <span v-if="uploading">上传中...</span>
              <span v-else>点击头像更换，支持 JPG/PNG/GIF</span>
            </div>
          </div>
        </el-form-item>

        <el-form-item label="账号">
          <el-input v-model="formData.loginAct" disabled />
        </el-form-item>

        <el-form-item label="昵称" required>
          <el-input v-model="formData.name" placeholder="请输入昵称" maxlength="30" show-word-limit />
        </el-form-item>

        <el-form-item label="角色">
          <el-tag :type="formData.userRole === 'ADMIN' ? 'danger' : 'info'" size="large">
            {{ formData.userRole === 'ADMIN' ? '管理员' : '普通用户' }}
          </el-tag>
        </el-form-item>

        <el-form-item label="手机号">
          <el-input v-model="formData.phone" disabled placeholder="暂不支持修改" />
        </el-form-item>

        <el-form-item label="邮箱">
          <el-input v-model="formData.email" disabled placeholder="暂不支持修改" />
        </el-form-item>

        <el-form-item label="注册时间">
          <el-input :model-value="formatTime(formData.createTime)" disabled />
        </el-form-item>

        <el-form-item label="最后登录">
          <el-input :model-value="formatTime(formData.lastLoginTime)" disabled />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="saveProfile" :loading="saving">
            保存修改
          </el-button>
          <el-button @click="loadProfile">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { UserFilled, Camera } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import userApi from '../api/user.js'
import request from '../http/axiosSetup.js'

const loading = ref(false)
const saving = ref(false)
const uploading = ref(false)
const fileInputRef = ref(null)

const formData = ref({
  id: null,
  loginAct: '',
  name: '',
  userAvatar: '',
  userRole: '',
  phone: '',
  email: '',
  createTime: '',
  lastLoginTime: ''
})

// 头像预览（实时反映上传后的新 URL）
const avatarPreview = computed(() => {
  return formData.value.userAvatar || ''
})

// 缓存原始数据用于重置
let originalData = {}

const formatTime = (time) => {
  if (!time) return '-'
  const d = new Date(time)
  const pad = (n) => String(n).padStart(2, '0')
  return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}`
}

const loadProfile = async () => {
  loading.value = true
  try {
    const res = await userApi.getProfile()
    const user = res?.data
    if (user) {
      originalData = { ...user }
      formData.value = {
        id: user.id,
        loginAct: user.loginAct || '',
        name: user.name || '',
        userAvatar: user.userAvatar || '',
        userRole: user.userRole || '',
        phone: user.phone || '',
        email: user.email || '',
        createTime: user.createTime || '',
        lastLoginTime: user.lastLoginTime || ''
      }
    }
  } catch {
    ElMessage.error('加载用户信息失败')
  } finally {
    loading.value = false
  }
}

// 触发文件选择
const triggerFileInput = () => {
  if (uploading.value) return
  fileInputRef.value?.click()
}

// 选中文件后上传到 imgurl
const handleFileChange = async (e) => {
  const file = e.target.files?.[0]
  if (!file) return

  // 校验文件类型
  if (!file.type.startsWith('image/')) {
    ElMessage.warning('请选择图片文件')
    return
  }

  uploading.value = true
  try {
    const uploadForm = new FormData()
    uploadForm.append('file', file)

    const res = await request.post('/imgurl/upload', uploadForm, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })

    const imgUrl = res?.data
    if (imgUrl) {
      formData.value.userAvatar = imgUrl
      ElMessage.success('头像上传成功，点击「保存修改」生效')
    } else {
      ElMessage.error('上传失败，未获取到图片地址')
    }
  } catch {
    ElMessage.error('头像上传失败，请重试')
  } finally {
    uploading.value = false
    // 清除 input 值，允许重复选择同一文件
    if (fileInputRef.value) {
      fileInputRef.value.value = ''
    }
  }
}

const saveProfile = async () => {
  if (!formData.value.name?.trim()) {
    ElMessage.warning('昵称不能为空')
    return
  }
  saving.value = true
  try {
    await userApi.updateProfile({
      name: formData.value.name.trim(),
      userAvatar: formData.value.userAvatar?.trim() || ''
    })
    ElMessage.success('个人资料更新成功')
    // 同步更新本地缓存
    const stored = localStorage.getItem('userInfo')
    if (stored) {
      try {
        const info = JSON.parse(stored)
        info.name = formData.value.name.trim()
        info.userAvatar = formData.value.userAvatar?.trim() || ''
        localStorage.setItem('userInfo', JSON.stringify(info))
      } catch { /* ignore */ }
    }
    await loadProfile()
  } catch {
    ElMessage.error('更新失败，请重试')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadProfile()
})
</script>

<style scoped>
.profile-card {
  max-width: 640px;
}

.section-header {
  margin-bottom: 24px;
}

.section-header h3 {
  margin: 0;
  font-size: 1.1rem;
  font-weight: 600;
  color: var(--text-primary);
}

.profile-form {
  max-width: 480px;
}

.avatar-section {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.avatar-wrapper {
  position: relative;
  cursor: pointer;
  border-radius: 50%;
  transition: opacity 0.2s;
}

.avatar-wrapper:hover .avatar-overlay {
  opacity: 1;
}

.avatar-img {
  transition: filter 0.2s;
}

.avatar-wrapper:hover .avatar-img {
  filter: brightness(0.7);
}

.avatar-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  background: rgba(0, 0, 0, 0.4);
  color: #fff;
  opacity: 0;
  transition: opacity 0.2s;
  pointer-events: none;
}

.avatar-hint {
  font-size: 0.82rem;
  color: var(--text-disabled, #999);
}

:deep(.el-card) {
  border-radius: var(--radius-lg, 14px);
  border-color: var(--border-color);
  background: var(--bg-secondary);
}

:deep(.el-card__body) {
  color: var(--text-primary);
}

:deep(.el-form-item__label) {
  color: var(--text-secondary);
}

:deep(.el-input.is-disabled .el-input__inner) {
  color: var(--text-disabled, #999);
}
</style>
