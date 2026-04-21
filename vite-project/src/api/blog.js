import request from '../http/axiosSetup.js'

export default {
    
    getBlogInfo() {
        return request({
            url: '/blog/info',
            method: 'get'
        })
    },

    getHitokoto() {
        return request({
            url: 'https://v1.hitokoto.cn?c=i',
            method: 'get'
        })
    }
}