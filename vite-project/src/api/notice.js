import request from "../http/axiosSetup.js";

export default {
    getNotices() {
        return request({
            url: '/notice/get',
            method: 'get'
        })
    },
    createNotice(data) {
        return request({
            url: '/notice/insert',
            method: 'post',
            data: data
        })
    },
    updateNotice(id, data) {
        return request({
            url: `/notice/update/${id}`,
            method: 'put',
            data
        })
    },
    deleteNotice(id) {
        return request({
            url: `/notice/delete/${id}`,
            method: 'delete'
        })
    }
}