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
            params: params
        })
    },
    createArticle(params) {
        return request({
            url: `/articles/create`,
            method: 'post',
            data: params
        })
    },
    updateArticle(id,params) {
        return request({
            url: `/articles/update/${id}`,
            method: 'put',
            data: params
        })
    },
    deleteArticle(id) {
        return request({
            url: `/articles/delete/${id}`,
            method: 'delete'
        })
    },
    toBeTop(params) {
        return request({
            url: '/articles/top/to',
            method: 'put',
            data: params
        })
    },
    getArchive() {
        return request({
            url: '/articles/archive',
            method: 'get'
        })
    }
}