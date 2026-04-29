package com.shfg.framework.web.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Controller层日志切面
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Slf4j
@Aspect
@Component
public class ControllerLogAspect {

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * 定义切点：拦截所有Controller方法
     */
    @Pointcut("execution(* com.shfg.framework.web.controller..*.*(..))")
    public void controllerPointcut() {
    }

    /**
     * 环绕通知：打印请求和响应信息
     * 
     * @param joinPoint 连接点
     * @return 方法返回值
     * @throws Throwable 异常
     */
    @Around("controllerPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        
        // 获取请求对象
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return joinPoint.proceed();
        }
        
        HttpServletRequest request = attributes.getRequest();
        
        // 获取请求信息
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String queryString = request.getQueryString();
        String fullUrl = StringUtils.hasText(queryString) ? uri + "?" + queryString : uri;
        String ip = getClientIp(request);
        
        // 获取方法信息
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        
        // 获取请求参数
        Object[] args = joinPoint.getArgs();
        String params = getRequestParams(args);
        
        log.debug("========== 请求开始 ==========");
        log.debug("请求IP: {}", ip);
        log.debug("请求路径: {} {}", method, fullUrl);
        log.debug("类名: {}", className);
        log.debug("方法: {}", methodName);
        log.debug("请求参数: {}", params);
        
        // 执行方法
        Object result;
        try {
            result = joinPoint.proceed();
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            String response = getResponse(result);
            
            log.debug("响应结果: {}", response);
            log.debug("执行耗时: {}ms", duration);
            log.debug("========== 请求结束 ==========");
            
            return result;
        } catch (Throwable throwable) {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            log.error("请求异常，耗时: {}ms", duration, throwable);
            log.debug("========== 请求结束 ==========");
            
            throw throwable;
        }
    }

    /**
     * 获取请求参数
     * 
     * @param args 参数数组
     * @return 参数字符串
     */
    private String getRequestParams(Object[] args) {
        if (args == null || args.length == 0) {
            return "无参数";
        }
        
        try {
            return objectMapper.writeValueAsString(args);
        } catch (Exception e) {
            return "参数序列化失败: " + e.getMessage();
        }
    }

    /**
     * 获取响应结果
     * 
     * @param result 响应结果
     * @return 响应字符串
     */
    private String getResponse(Object result) {
        if (result == null) {
            return "null";
        }
        
        try {
            return objectMapper.writeValueAsString(result);
        } catch (Exception e) {
            return "响应序列化失败: " + e.getMessage();
        }
    }

    /**
     * 获取客户端IP地址
     * 
     * @param request HttpServletRequest
     * @return IP地址
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
