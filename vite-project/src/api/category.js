import request from "../http/axiosSetup.js"

export default{
    getAllCategory(params){
        return request({
            url: '/category/get',
            method: 'get',
            params: params
        })
    },
    getCategoriesWithCount() {
        return request({
            url: '/category/with-count',
            method: 'get'
        });
    },
    createCategory(data){
        return request({
            url: '/category/insert',
            method: 'post',
            data
        })
    },
    updateCategory(id, data){
        return request({
            url: `/category/update/${id}`,
            method: 'put',
            data
        })
    },
    deleteCategory(id){
        return request({
            url: `/category/delete/${id}`,
            method: 'delete'
        })
    }

}