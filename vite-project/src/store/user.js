import { reactive, computed } from 'vue'

const userState = reactive({
    user: null   // { id, username, avatar }
})

export function useUserStore() {
    // 初始化时从 localStorage 恢复
    if (!userState.user) {
        const stored = localStorage.getItem('userInfo')
        if (stored) {
            try {
                userState.user = JSON.parse(stored)
            } catch (e) {
                localStorage.removeItem('userInfo')
            }
        }
    }

    const isLoggedIn = computed(() => !!userState.user)

    const setUser = (user1) => {
        userState.user = user1
        localStorage.setItem('userInfo', JSON.stringify(user1))
    }

    const logout = () => {
        userState.user = null
        localStorage.removeItem('userInfo')
    }

    return { userState, isLoggedIn, setUser, logout }
}