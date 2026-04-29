import CryptoJS from 'crypto-js';

// 固定盐（与后端保持一致）
const FIXED_SALT = 'FRAMEWORK_SERVER_2025';

/**
 * MD5加密
 */
export function md5Hash(input: string): string {
  return CryptoJS.MD5(input).toString();
}

/**
 * 加密密码（前端加密流程）
 * @param plainPassword 明文密码
 * @param nonce 随机盐
 * @returns 加密后的密码
 */
export function encryptPassword(plainPassword: string, nonce: string): string {
  // 第一步：MD5(明文密码 + 固定盐)
  const step1 = md5Hash(plainPassword + FIXED_SALT);
  
  // 第二步：MD5(第一步结果 + 随机盐)
  const finalPassword = md5Hash(step1 + nonce);
  
  return finalPassword;
}
