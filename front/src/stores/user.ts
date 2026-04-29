import { defineStore } from 'pinia';
import { ref } from 'vue';
import request from '@/utils/request';

interface UserInfo {
  id: number;
  username: string;
  nickname: string;
  email: string;
  phone: string;
  avatar: string;
  status: number;
  createTime: string;
}

interface LoginResponse {
  token: string;
  userInfo: UserInfo;
}

export const useUserStore = defineStore('user', () => {
  const token = ref<string>(localStorage.getItem('token') || '');
  const userInfo = ref<UserInfo | null>(null);

  // 登录
  async function login(username: string, password: string, nonce: string) {
    const response = await request.post<LoginResponse>('/api/auth/login', {
      username,
      password,
      nonce
    });
    
    token.value = response.data.token;
    userInfo.value = response.data.userInfo;
    
    localStorage.setItem('token', token.value);
    
    return response.data;
  }

  // 登出
  async function logout() {
    try {
      await request.post('/api/auth/logout');
    } catch (error) {
      console.error('Logout error:', error);
    } finally {
      token.value = '';
      userInfo.value = null;
      localStorage.removeItem('token');
    }
  }

  // 获取用户信息
  async function getUserInfo() {
    try {
      const response = await request.get<UserInfo>('/api/auth/user/info');
      userInfo.value = response.data;
      return response.data;
    } catch (error) {
      console.error('Get user info error:', error);
      throw error;
    }
  }

  // 获取Nonce（随机盐）
  async function getNonce(username: string) {
    const response = await request.get<{ nonce: string }>('/api/auth/nonce', {
      params: { username }
    });
    return response.data.nonce;
  }

  return {
    token,
    userInfo,
    login,
    logout,
    getUserInfo,
    getNonce
  };
});
