import { createRouter, createWebHistory } from 'vue-router';
import { useUserStore } from '@/stores/user';

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/Login.vue'),
      meta: { title: '登录' }
    },
    {
      path: '/',
      component: () => import('@/layouts/MainLayout.vue'),
      redirect: '/home',
      children: [
        {
          path: '/home',
          name: 'Home',
          component: () => import('@/views/Home.vue'),
          meta: { title: '首页' }
        },
        {
          path: '/user',
          name: 'User',
          component: () => import('@/views/user/UserManage.vue'),
          meta: { title: '用户管理' }
        },
        {
          path: '/role',
          name: 'Role',
          component: () => import('@/views/role/RoleManage.vue'),
          meta: { title: '角色管理' }
        },
        {
          path: '/menu',
          name: 'Menu',
          component: () => import('@/views/menu/MenuManage.vue'),
          meta: { title: '菜单管理' }
        }
      ]
    }
  ]
});

// 路由守卫
router.beforeEach((to, from, next) => {
  const userStore = useUserStore();
  
  // 如果是登录页，直接放行
  if (to.path === '/login') {
    next();
    return;
  }
  
  // 检查是否已登录
  if (!userStore.token) {
    next('/login');
  } else {
    next();
  }
});

export default router;
