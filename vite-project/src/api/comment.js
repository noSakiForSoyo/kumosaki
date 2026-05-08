import request from '../http/axiosSetup.js';

export default {
    // 获取文章的一级评论（分页）
    getRootComments(articleId, params) {
        return request({
            url: `/comment/article/${articleId}`,
            method: 'get',
            params: params
        });
    },

    // 获取指定父评论的子回复
    getChildComments(parentId) {
        return request({
            url: `/comment/child/${parentId}`,
            method: 'get'
        });
    },


    // 发表评论或回复
    addComment(data) {
        return request({
            url: '/comment/insert',
            method: 'post',
            data: data
        });
    },

    // 删除评论（仅本人可删）
    deleteComment(id) {
        return request({
            url: `/comment/delete/${id}`,
            method: 'delete'
        });
    },
    //获取评论树
    getCommentTree(articleId) {
        return request({
            url: `/comment/tree/${articleId}`,
            method: 'get'
        })
    }
};