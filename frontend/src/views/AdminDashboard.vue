<template>
  <div class="admin-dashboard">
    <el-form @submit.prevent="addTeacher" class="add-teacher-form">
      <el-input v-model="teacher.username" placeholder="老师用户名" class="input-item"></el-input>
      <el-input v-model="teacher.password" placeholder="老师密码" class="input-item"></el-input>
      <el-button type="primary" @click="addTeacher" class="add-btn">添加老师</el-button>
    </el-form>
  </div>
</template>
<script setup>
import { ref } from 'vue'
import api from '../api'
const teacher = ref({ username: '', password: '' })
const addTeacher = async () => {
  await api.post('/admin/addTeacher', teacher.value)
  teacher.value = { username: '', password: '' }
  alert('添加成功')
}
</script>
<style scoped>
.admin-dashboard {
  max-width: 400px;
  margin: 40px auto;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  padding: 32px 24px 24px 24px;
}
.input-item {
  margin-bottom: 10px;
}
.add-btn {
  width: 100%;
}
</style> 