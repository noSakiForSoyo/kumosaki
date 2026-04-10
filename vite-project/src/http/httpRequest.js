// src/api/index.js
import request from './axiosSetup.js'

// 查（GET）
export const doGet = (url, params) => request.get(url, { params })

// 增（POST）
export const doPost = (url, data) => request.post(url, data)

// 改（PUT）
export const doPut = (url, data) => request.put(url, data)

// 删（DELETE）
export const doDelete = (url, params) => request.delete(url, { params })

