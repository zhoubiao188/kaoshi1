<template>
  <div class="login-bg">
    <div class="login-box">
      <div class="login-title">学生管理系统</div>
      <el-form class="login-form">
        <el-radio-group v-model="role" class="role-group">
          <el-radio label="student">学生</el-radio>
          <el-radio label="teacher">老师</el-radio>
        </el-radio-group>
        <el-input v-model="username" placeholder="账号" class="input-item"></el-input>
        <el-input v-model="password" type="password" placeholder="密码" class="input-item"></el-input>
        <el-button type="primary" @click="login" class="login-btn">登录</el-button>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../api'
const role = ref('student')
const username = ref('')
const password = ref('')
const router = useRouter()
const login = async () => {
  if (role.value === 'student') {
    const res = await api.post('/auth/student', null, { params: { studentNo: username.value, password: password.value } })
    if (res.data) router.push({ path: '/student', query: { id: res.data.id } })
    else alert('登录失败')
  } else {
    const res = await api.post('/auth/teacher', null, { params: { username: username.value, password: password.value } })
    if (res.data) router.push('/teacher')
    else alert('登录失败')
  }
}
</script>

<style scoped>
.login-bg {
  min-height: 100vh;
  width: 100vw;
  background: #f5f6fa;
  display: flex;
  justify-content: center;
  align-items: center;
}
.login-box {
  width: 360px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 4px 24px rgba(0,0,0,0.10);
  padding: 40px 32px 32px 32px;
  display: flex;
  flex-direction: column;
  align-items: center;
}
.login-title {
  font-size: 24px;
  font-weight: 600;
  color: #222;
  margin-bottom: 28px;
  letter-spacing: 2px;
  text-align: center;
}
.login-form {
  width: 100%;
  display: flex;
  flex-direction: column;
}
.role-group {
  margin-bottom: 18px;
  width: 100%;
  display: flex;
  justify-content: center;
}
.input-item {
  margin-bottom: 18px;
  width: 100%;
}
.login-btn {
  width: 100%;
  margin-top: 8px;
  font-size: 16px;
  letter-spacing: 2px;
}
@media (max-width: 500px) {
  .login-box {
    width: 95vw;
    min-width: 0;
    padding: 24px 4vw 24px 4vw;
  }
  .login-title {
    font-size: 20px;
  }
}
</style> 