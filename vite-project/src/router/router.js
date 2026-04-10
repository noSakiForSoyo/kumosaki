import {createRouter, createWebHistory, useRouter} from 'vue-router'




const routes = [
    { path: '/login', component: () => import('../view/loginView.vue') },
    { path: '/register', component: () => import('../view/registerView.vue') },
    {
        path: '/home',
        component: () => import('../view/home.vue')
    },
    { path: '/', redirect: '/login' }
]
const router = createRouter({
    history: createWebHistory(),
    routes,
})

router.beforeEach((to, from, next) => {
    const token = localStorage.getItem('token')

    // 如果要访问需要登录的页面，但没有 token，则跳转到登录页
    if (to.meta.requiresAuth && !token) {
        next('/login')
    }
    // 如果已登录，访问登录/注册页，自动跳转到首页
    else if (token && (to.path === '/login' || to.path === '/register')) {
        next('/home')
    }
    else {
        next()  // 正常放行
    }
})
export default router