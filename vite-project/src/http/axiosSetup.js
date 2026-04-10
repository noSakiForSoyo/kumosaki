
import axios from 'axios'
import {ElMessage} from "element-plus";

const request = axios.create({
    baseURL: '/api',
    timeout: 10000
})

// 拦截器（自动加 token、错误处理）
request.interceptors.request.use(config => {
    const token = localStorage.getItem('token')
    if (token) config.headers.Authorization = 'Bearer ' + token
    return config
})

request.interceptors.response.use(
    response => {
        const res = response.data
        if(res.code === 200||res.code===0||res.success) {
            return res
        }else{
            ElMessage.error(res.message||"请求失败")
            return Promise.reject(res.message||"error")
        }
    },
    error => {
        ElMessage.error(error.response?.data?.message || '请求失败')
        return Promise.reject(error)
    }
)

export default request