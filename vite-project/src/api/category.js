import request from "../http/axiosSetup.js"

export default{
    getAllCategory(params){
        return request({
            url: '/category/get',
            method: 'get',
            params: params
        })
    }
}