package com.shfg.framework.web.interceptor;

import cn.dev33.satoken.stp.StpUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Sa-Token认证拦截器
 * 用于处理OPTIONS请求，避免Token验证失败
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public class SaTokenAuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 放行OPTIONS请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }
        
        // 验证Token
        StpUtil.checkLogin();
        
        return true;
    }
}
