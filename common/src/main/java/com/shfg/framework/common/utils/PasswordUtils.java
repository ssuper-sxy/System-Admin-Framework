package com.shfg.framework.common.utils;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.shfg.framework.common.constant.AuthConstant;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 密码工具类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public class PasswordUtils {

    /**
     * 加密密码（注册/修改密码时使用）
     * 前端传入：MD5(明文密码 + 固定盐)
     * 后端直接存储
     * 
     * @param frontendPassword 前端已加密的密码
     * @return 存储到数据库的密码
     */
    public static String hashPassword(String frontendPassword) {
        // 前端已经做了MD5(明文密码 + 固定盐)的处理
        // 后端直接存储，不做任何处理
        return frontendPassword;
    }

    /**
     * 验证密码（登录时使用）
     * 前端计算：MD5(MD5(明文密码 + 固定盐) + 随机盐)
     * 后端计算：MD5(数据库密码 + 随机盐)
     * 比较前端和后端的计算结果
     * 
     * @param frontendPassword 前端加密后的密码（MD5(MD5(明文密码 + 固定盐) + 随机盐)）
     * @param databasePassword 数据库存储的密码（MD5(明文密码 + 固定盐)）
     * @param nonce 随机盐
     * @return 是否匹配
     */
    public static boolean verifyPassword(String frontendPassword, String databasePassword, String nonce) {
        try {
            // 后端计算：MD5(数据库密码 + 随机盐)
            String backendPassword = md5Hash(databasePassword + nonce);
            
            // 比较前端和后端的计算结果
            return frontendPassword.equals(backendPassword);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * MD5加密
     * 
     * @param input 输入字符串
     * @return MD5加密后的字符串（小写）
     */
    public static String md5Hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(input.getBytes());
            return HexUtil.encodeHexStr(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5算法不可用", e);
        }
    }

    /**
     * 生成随机盐（Nonce）
     * 
     * @return 随机盐
     */
    public static String generateNonce() {
        // 生成32位随机字符串
        return DigestUtil.md5Hex(String.valueOf(System.currentTimeMillis()) + Math.random());
    }
}
