package com.nosakiforsoyo.server.model.config.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtAuthenticationFailureHandler implements AuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");

        System.err.println("========== 登录失败调试信息 ==========");
        System.err.println("时间: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.err.println("请求路径: " + request.getRequestURI());
        System.err.println("请求方法: " + request.getMethod());
        System.err.println("用户名: " + request.getParameter("username"));
        System.err.println("密码: " + (request.getParameter("password") != null ? "已提供(长度:" + request.getParameter("password").length() + ")" : "未提供"));
        System.err.println("异常类型: " + exception.getClass().getName());
        System.err.println("异常消息: " + exception.getMessage());

        // 打印异常堆栈（关键！）
        System.err.println("异常堆栈:");
        exception.printStackTrace();
        System.err.println("=====================================");

        HashMap<String, Object> body = new HashMap<String, Object>();
        body.put("code", 401);

        body.put("msg", "登录失败：" + exception.getMessage());


        ObjectMapper mapper = new ObjectMapper();
        PrintWriter out = response.getWriter();
        out.write(mapper.writeValueAsString(body));
        out.flush();
        out.close();
    }
}
