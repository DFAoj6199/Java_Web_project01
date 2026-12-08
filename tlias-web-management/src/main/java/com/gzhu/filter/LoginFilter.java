package com.gzhu.filter;

import com.gzhu.utils.JwtUtil;
import com.gzhu.utils.ThreadLocal;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
//@WebFilter("/*")
public class LoginFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // 1.检查请求是否包含/login，包含则直接放行
        String URI = request.getRequestURI();
        if (URI.contains("/login")) {
            log.info("登录请求，放行");
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        // 2.获取令牌，若不存在返回401
        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.info("无令牌，返回401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // 3.检查令牌，若失效则返回401
        try {
            Claims claims = JwtUtil.parseToken(token);
            ThreadLocal.setCurrentId(Integer.valueOf(claims.get("id").toString()));
        } catch (Exception e) {
            log.info("无效的令牌");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // 5.放行，继续执行后续内容
        log.info("校验通过，登陆成功");
        filterChain.doFilter(servletRequest, servletResponse);

        ThreadLocal.remove();
    }
}
