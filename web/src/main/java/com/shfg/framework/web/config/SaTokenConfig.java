package com.shfg.framework.web.config;

import com.shfg.framework.web.interceptor.RequestLogInterceptor;
import com.shfg.framework.web.interceptor.SaTokenAuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Sa-Token配置类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Configuration
public class SaTokenConfig implements WebMvcConfigurer {

    @Autowired
    private RequestLogInterceptor requestLogInterceptor;

    /**
     * 注册拦截器
     * 
     * @param registry InterceptorRegistry
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册请求日志拦截器
        registry.addInterceptor(requestLogInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/doc.html",
                        "/webjars/**"
                );

        // 注册Sa-Token拦截器，校验Token登录状态
        registry.addInterceptor(new SaTokenAuthInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        // 认证接口
                        "/api/auth/login",
                        "/api/auth/nonce",
                        // Swagger相关
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/doc.html",
                        "/webjars/**"
                );
    }
}
