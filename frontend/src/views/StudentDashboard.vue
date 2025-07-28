<template>
  <el-table :data="scores">
    <el-table-column prop="course" label="课程"></el-table-column>
    <el-table-column prop="score" label="成绩"></el-table-column>
    <el-table-column label="操作">
      <template #default="scope">
        <el-button @click="openAppeal(scope.row)">成绩复议</el-button>
      </template>
    </el-table-column>
  </el-table>
  <el-dialog v-model="appealDialog" title="成绩复议">
    <el-input v-model="appealReason" placeholder="请输入复议理由"></el-input>
    <el-button type="primary" @click="submitAppeal">提交</el-button>
  </el-dialog>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../api'
import { useRoute } from 'vue-router'
const route = useRoute()
const scores = ref([])
const appealDialog = ref(false)
const appealReason = ref('')
const selectedCourse = ref('')
const studentId = route.query.id
const loadScores = async () => {
  const res = await api.get(`/student/scores/${studentId}`)
  scores.value = res.data
}
const openAppeal = (row) => {
  selectedCourse.value = row.course
  appealDialog.value = true
}
const submitAppeal = async () => {
  await api.post('/student/appeal', {
    studentId,
    course: selectedCourse.value,
    reason: appealReason.value
  })
  appealDialog.value = false
  appealReason.value = ''
}
onMounted(loadScores)
</script> 