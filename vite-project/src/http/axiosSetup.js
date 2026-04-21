import axios from 'axios'
import { ElMessage } from "element-plus";

const request = axios.create({
    baseURL: '/api',
    timeout: 10000
})

// 请求拦截器
request.interceptors.request.use(
    config => {
        const token = localStorage.getItem('token')
        if (token) config.headers.Authorization = 'Bearer ' + token
        return config
    },
    //请求错误处理
    error => {
        ElMessage.error('请求配置错误')
        return Promise.reject(error)
    }
)

// 响应拦截器（处理后端返回的错误）
request.interceptors.response.use(
    response => {
        // 如果后端统一返回格式如 { code: 200, data: ..., message: ... }
        // 这里可以统一处理业务错误
        if (response.data?.code !== 200) {
            ElMessage.error(response.data?.message || '请求失败')
            return Promise.reject(response.data)
        }
        return response.data
    },
    error => {
        const { response } = error
        if (response?.status === 401) {
            ElMessage.error('登录已过期')
            localStorage.removeItem('token')
            window.location.href = '/login'
        } else {
            ElMessage.error(response?.data?.message || '网络错误')
        }
        return Promise.reject(error)
    }
)

export default request