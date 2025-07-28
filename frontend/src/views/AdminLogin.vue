<template>
  <div class="login-bg">
    <div class="login-box">
      <el-form>
        <el-input v-model="username" placeholder="管理员账号" class="input-item"></el-input>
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
const username = ref('')
const password = ref('')
const router = useRouter()
const login = async () => {
  const res = await api.post('/admin/login', null, { params: { username: username.value, password: password.value } })
  if (res.data) router.push('/admin')
  else alert('登录失败')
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
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  padding: 32px 24px 24px 24px;
  display: flex;
  flex-direction: column;
  gap: 18px;
}
.input-item {
  margin-bottom: 10px;
}
.login-btn {
  width: 100%;
}
</style> 