import request from '../http/axiosSetup.js';

export default {
    getAllArticle(params) {
        return request({
            url: '/articles',
            method: 'get',
            params: params
        })
    },
    getTopArticles(){
        return request({
            url: '/articles/top',
            method: 'get',
        })
    },
    getArticle(id) {
        return request({
            url: `/articles/${id}`,
            method: 'get'
        })
    },
    searchArticles(params) {
        return request({
            url: '/articles/search',
            method: 'get',
            params
        })
    },
}