import request from "../http/axiosSetup.js";

export default {
    getProfile() {
        return request({
            url: '/user/profile',
            method: 'get'
        })
    },
    updateProfile(data) {
        return request({
            url: '/user/profile',
            method: 'put',
            data
        })
    }
}