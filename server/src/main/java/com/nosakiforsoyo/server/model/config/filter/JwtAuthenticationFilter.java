package com.nosakiforsoyo.server.model.config.filter;

import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.mapper.UserMapper;
import com.nosakiforsoyo.server.model.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private UserMapper userMapper;
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 第 1 步：获取请求路径
        String path = request.getRequestURI();
        System.out.println("请求路径: " + path);  // 调试用，能看到进没进过滤器

        // 第 2 步：白名单 - 登录注册接口直接放行（不要检查Token！）
        if (path.startsWith("/api/login") || path.startsWith("/api/register") || path.startsWith("/api/category/with-count")) {
            System.out.println("白名单放行: " + path);
            filterChain.doFilter(request, response);
            return;
        }
        // 第 3 步：获取 Token
        
        String authHeader = request.getHeader("Authorization");

        // 第 4 步：非白名单接口必须有 Token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("没有Token，拒绝访问: " + path);
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"message\":\"未登录或令牌已过期\"}");
            return;
        }

        // 第 5 步：验证 Token 有效性
        try {
            String jwt = authHeader.substring(7);
            String username = jwtUtil.extractUsername(jwt);

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                if (jwtUtil.validateToken(jwt, userDetails)) {
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails, null, userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    System.out.println("Token验证成功: " + username);
                    User user = userMapper.findByLoginAct(username);
                    request.setAttribute("user", user);
                }
            }
        } catch (Exception e) {
            System.out.println("Token验证失败: " + e.getMessage());
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"message\":\"令牌无效\"}");
            return;
        }

        // 继续执行其他过滤器
        filterChain.doFilter(request, response);
    }
}