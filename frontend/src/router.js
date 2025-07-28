import { createRouter, createWebHistory } from 'vue-router'
import Login from './views/Login.vue'
import TeacherDashboard from './views/TeacherDashboard.vue'
import StudentDashboard from './views/StudentDashboard.vue'
import AdminLogin from './views/AdminLogin.vue'
import AdminDashboard from './views/AdminDashboard.vue'

const routes = [
  { path: '/', component: Login },
  { path: '/teacher', component: TeacherDashboard },
  { path: '/student', component: StudentDashboard },
  { path: '/admin-login', component: AdminLogin },
  { path: '/admin', component: AdminDashboard }
]

export default createRouter({
  history: createWebHistory(),
  routes
}) 