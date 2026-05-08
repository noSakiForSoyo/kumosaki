import { createRouter, createWebHistory } from 'vue-router'


const routes = [
    { path: '/login', component: () => import('../view/loginView.vue') },

    { path: '/register', component: () => import('../view/registerView.vue') },

    {
        path: '/home',
        component: () => import('../view/home.vue')

    },

    {
        path: '/articles/:id',
        component: () => import('../components/articles/Article.vue'),
        props: true,
    },

    { path: '/', redirect: '/login' },

    {
        path: '/admin',
        component: () => import('../view/AdminDashboard.vue'),
        meta: { requiresAuth: true },
        redirect: '/admin/articles',
        children: [
            {
                path: 'articles',
                name: 'ArticleAdmin',
                component: () => import('../view/ArticleAdmin.vue'),
                meta: { requiresAuth: true }
            },
            {
                path: 'categories',
                name: 'CategoryAdmin',
                component: () => import('../view/CategoryAdmin.vue'),
                meta: { requiresAuth: true }
            },
            {
                path: 'notices',
                name: 'NoticeAdmin',
                component: () => import('../view/NoticeAdmin.vue'),
                meta: { requiresAuth: true }
            },
            {
                path: 'profile',
                name: 'ProfileSettings',
                component: () => import('../view/ProfileSettings.vue'),
                meta: { requiresAuth: true }
            }
        ]
    },
    {
        path: '/archive',
        name: 'Archive',
        component: () => import('../components/Archive.vue')
    },
    { path: '/categories', name: 'Categories', component: () => import('../components/Categories.vue') },

    { path: '/tags', name: 'Tags', component: () => import('../components/Tags.vue') },

    { path: '/friends', name: 'friends', component: () => import('../components/Link.vue') },

    { path: '/about', name: 'About', component: () => import('../components/About.vue') },

    {
        path: '/profile',
        name: 'ProfileSettings',
        component: () => import('../view/ProfileSettings.vue'),
        meta: { requiresAuth: true }
    },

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
    else {
        next()  // 正常放行
    }
})
export default router