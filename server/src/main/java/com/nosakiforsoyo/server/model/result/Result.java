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
public class Result<T> implements Serializable {
    // 1. 状态码 (200=成功, 500=失败, 其他=业务异常)
    private Integer code;

    // 2. 提示信息
    private String message;

    // 3. 数据载体 (泛型)
    private T data;

    /**
     * 成功返回（带数据）
     */
    public static <T> Result<T> ok(T data) {
        return Result.<T>builder()
                .code(200)
                .message("操作成功")
                .data(data)
                .build();
    }

    /**
     * 成功返回（无数据）
     */
    public static <T> Result<T> ok() {
        return Result.<T>builder()
                .code(200)
                .message("操作成功")
                .build();
    }

    /**
     * 失败返回
     */
    public static <T> Result<T> fail(String message) {
        return Result.<T>builder()
                .code(500)
                .message(message)
                .build();
    }

    /**
     * 自定义失败返回（带状态码）
     */
    public static <T> Result<T> fail(Integer code, String message) {
        return Result.<T>builder()
                .code(code)
                .message(message)
                .build();
    }
}
