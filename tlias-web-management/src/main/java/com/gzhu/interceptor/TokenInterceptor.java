package com.gzhu.interceptor;

import com.gzhu.utils.JwtUtil;
import com.gzhu.utils.ThreadLocal;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1.检查请求是否包含/login，包含则直接放行
        // config 类中排除了 /login ，不需要单独排除了
//        String URI = request.getRequestURI();
//        if (URI.contains("/login")) {
//            log.info("登录请求，放行");
//            return true;
//        }

        // 2.获取令牌，若不存在返回401
        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.info("无令牌，返回401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // 3.检查令牌，若失效则返回401
        try {
            Claims claims = JwtUtil.parseToken(token);
            ThreadLocal.setCurrentId(Integer.valueOf(claims.get("id").toString()));
        } catch (Exception e) {
            log.info("无效的令牌");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // 5.放行，继续执行后续内容
        log.info("校验通过，登陆成功");
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        ThreadLocal.remove();
    }
}
