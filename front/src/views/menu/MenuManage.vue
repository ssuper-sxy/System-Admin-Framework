<template>
  <div class="menu-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>菜单管理</span>
          <el-button type="primary" @click="handleAdd">新增菜单</el-button>
        </div>
      </template>
      
      <el-table :data="menuList" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="菜单名称" />
        <el-table-column prop="path" label="路径" />
        <el-table-column prop="permission" label="权限标识" />
        <el-table-column prop="sort" label="排序" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 菜单表单对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="菜单名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="路径">
          <el-input v-model="form.path" />
        </el-form-item>
        <el-form-item label="权限标识">
          <el-input v-model="form.permission" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sort" :min="0" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import request from '@/utils/request';

interface Menu {
  id: number;
  name: string;
  path: string;
  permission: string;
  sort: number;
  status: number;
}

const menuList = ref<Menu[]>([]);
const dialogVisible = ref(false);
const isEdit = ref(false);
const dialogTitle = ref('新增菜单');

const form = reactive({
  id: null,
  name: '',
  path: '',
  permission: '',
  sort: 0,
  status: 1
});

const loadData = async () => {
  try {
    const response = await request.get<Menu[]>('/api/menu/list');
    menuList.value = response.data;
  } catch (error: any) {
    ElMessage.error(error.message || '加载菜单列表失败');
  }
};

const handleAdd = () => {
  isEdit.value = false;
  dialogTitle.value = '新增菜单';
  resetForm();
  dialogVisible.value = true;
};

const handleEdit = (row: Menu) => {
  isEdit.value = true;
  dialogTitle.value = '编辑菜单';
  Object.assign(form, row);
  dialogVisible.value = true;
};

const handleDelete = async (row: Menu) => {
  try {
    await ElMessageBox.confirm('确认删除该菜单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    });
    
    await request.delete(`/api/menu/${row.id}`);
    ElMessage.success('删除成功');
    loadData();
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '删除失败');
    }
  }
};

const handleSubmit = async () => {
  try {
    if (isEdit.value) {
      await request.put('/api/menu', form);
      ElMessage.success('更新成功');
    } else {
      await request.post('/api/menu', form);
      ElMessage.success('新增成功');
    }
    dialogVisible.value = false;
    loadData();
  } catch (error: any) {
    ElMessage.error(error.message || '操作失败');
  }
};

const resetForm = () => {
  form.id = null;
  form.name = '';
  form.path = '';
  form.permission = '';
  form.sort = 0;
  form.status = 1;
};

onMounted(() => {
  loadData();
});
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
