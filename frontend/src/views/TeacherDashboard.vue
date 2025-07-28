<template>
  <el-tabs>
    <el-tab-pane label="学生管理">
      <el-form @submit.prevent="addStudent">
        <el-input v-model="student.studentNo" placeholder="学号"></el-input>
        <el-input v-model="student.name" placeholder="姓名"></el-input>
        <el-input v-model="student.password" placeholder="密码"></el-input>
        <el-input v-model="student.department" placeholder="系"></el-input>
        <el-input v-model="student.major" placeholder="专业"></el-input>
        <el-button type="primary" @click="addStudent">添加学生</el-button>
      </el-form>
      <el-table :data="students">
        <el-table-column prop="studentNo" label="学号"></el-table-column>
        <el-table-column prop="name" label="姓名"></el-table-column>
        <el-table-column prop="department" label="系"></el-table-column>
        <el-table-column prop="major" label="专业"></el-table-column>
      </el-table>
    </el-tab-pane>
    <el-tab-pane label="成绩管理">
      <el-form @submit.prevent="addScore">
        <el-input v-model="score.studentId" placeholder="学生ID"></el-input>
        <el-input v-model="score.course" placeholder="课程"></el-input>
        <el-input v-model="score.score" placeholder="成绩"></el-input>
        <el-button type="primary" @click="addScore">录入成绩</el-button>
      </el-form>
    </el-tab-pane>
  </el-tabs>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../api'
const student = ref({ studentNo: '', name: '', password: '', department: '', major: '' })
const students = ref([])
const score = ref({ studentId: '', course: '', score: '' })
const addStudent = async () => {
  await api.post('/teacher/addStudent', student.value)
  loadStudents()
}
const addScore = async () => {
  await api.post('/teacher/addScore', score.value)
}
const loadStudents = async () => {
  const res = await api.get('/teacher/students')
  students.value = res.data
}
onMounted(loadStudents)
</script> 