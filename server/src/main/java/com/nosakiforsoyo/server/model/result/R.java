package com.nosakiforsoyo.server.model.result;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/***
 * 封装web层向前端页面展示发送的结果
 */
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class R<T> implements Serializable {
    // 1. 状态码 (200=成功, 500=失败, 其他=业务异常)
    private Integer code;

    // 2. 提示信息
    private String message;

    // 3. 数据载体 (泛型)
    private T data;

    /**
     * 成功响应 (不带数据)
     */
    public static <T> R<T> ok() {
        return new R<>(200, "操作成功", null);
    }

    /**
     * 成功响应 (带数据)
     */
    public static <T> R<T> ok(T data) {
        return new R<>(200, "操作成功", data);
    }

    /**
     * 成功响应 (自定义消息 + 数据)
     */
    public static <T> R<T> ok(String message, T data) {
        return new R<>(200, message, data);
    }

    /**
     * 失败响应 (默认500)
     */
    public static <T> R<T> fail() {
        return new R<>(500, "系统异常", null);
    }

    /**
     * 失败响应 (自定义消息)
     */
    public static <T> R<T> fail(String message) {
        return new R<>(500, message, null);
    }

    /**
     * 失败响应 (自定义状态码 + 消息)
     */
    public static <T> R<T> fail(Integer code, String message) {
        return new R<>(code, message, null);
    }
}
