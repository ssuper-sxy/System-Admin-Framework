package com.shfg.framework.common.utils;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.symmetric.AES;

/**
 * 加密工具类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public class EncryptUtils {

    private static final String DEFAULT_KEY = "shfg-framework-key";

    /**
     * AES加密
     * 
     * @param data 原始数据
     * @param key 密钥
     * @return 加密后的数据
     */
    public static String encryptAES(String data, String key) {
        AES aes = SecureUtil.aes(key.getBytes());
        return aes.encryptBase64(data);
    }

    /**
     * AES解密
     * 
     * @param data 加密数据
     * @param key 密钥
     * @return 解密后的数据
     */
    public static String decryptAES(String data, String key) {
        AES aes = SecureUtil.aes(key.getBytes());
        return aes.decryptStr(data);
    }

    /**
     * 使用默认密钥加密
     */
    public static String encryptAES(String data) {
        return encryptAES(data, DEFAULT_KEY);
    }

    /**
     * 使用默认密钥解密
     */
    public static String decryptAES(String data) {
        return decryptAES(data, DEFAULT_KEY);
    }
}
