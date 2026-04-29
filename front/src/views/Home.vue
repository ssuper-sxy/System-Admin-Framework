<template>
  <div class="home-container">
    <el-card>
      <template #header>
        <h2>欢迎使用 SHFG-Framework</h2>
      </template>
      <div class="welcome-content">
        <p>这是一个通用的企业管理基础框架</p>
        <p>提供完整的前后端分离解决方案</p>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
.home-container {
  padding: 20px;
}

.welcome-content {
  padding: 20px;
}

.welcome-content p {
  font-size: 16px;
  line-height: 1.8;
  color: #666;
}
</style>
