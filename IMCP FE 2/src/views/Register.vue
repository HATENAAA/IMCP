<template>
  <div>
    <el-form @submit.native.prevent="register">
      <el-form-item label="Username">
        <el-input v-model="user.username"></el-input>
      </el-form-item>
      <el-form-item label="Password">
        <el-input v-model="user.password" type="password"></el-input>
      </el-form-item>
      <el-form-item label="Contact Email">
        <el-input v-model="user.contactEmail"></el-input>
      </el-form-item>
      <el-form-item label="Real Name">
        <el-input v-model="user.realName"></el-input>
      </el-form-item>
      <el-form-item label="Role">
        <el-radio-group v-model="user.role">
          <el-radio label="superAdmin">超级管理员</el-radio>
          <el-radio label="factoryAdmin">云工厂管理员</el-radio>
          <el-radio label="distributor">经销商</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item v-if="user.role === 'factoryAdmin'" label="Factory Name">
        <el-input v-model="user.factoryName"></el-input>
      </el-form-item>
      <el-form-item v-if="user.role === 'factoryAdmin'" label="Factory Description">
        <el-input v-model="user.factoryDescription"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" style="border:1px; border-color:#fbfcfc; width:15%" @click="register">Register</el-button><Router-Link to="Login" type="primary" style="width:15%"><el-button type="primary" style="border:1px; border-color:#fbfcfc; width:15%" @click="login">Back</el-button></Router-Link>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import axios from 'axios';
import Login from './Login.vue';
import { RouterLink } from 'vue-router';

export default {
  data() {
    return {
      user: {
        username: '',
        password: '',
        contactEmail: '',
        realName: '',
        role: 'factoryAdmin', // Default to factoryAdmin
        factoryName: '',
        factoryDescription: ''
      }
    };
  },
  methods: {
    async register() {
      try {
        // Perform additional validation as needed based on role
        if (this.user.role === 'factoryAdmin') {
          // Validate factoryName and factoryDescription
          if (!this.user.factoryName || !this.user.factoryDescription) {
            this.$message.error('Please fill in all fields');
            return;
          }
        }
        
        // Send registration request
        await axios.post('/users/registerUser', this.user);
        this.$message.success('Registered successfully');
      } catch (error) {
        this.$message.error('Registration failed');
        console.error('Error during registration:', error);
      }
    }
  }
};
</script>
<style scoped>
.el-form-item{
  color:grayscale;
}
.el-form{
  border-radius: 15px;
  background-color: #fbfcfc;
      background-clip: padding-box;
      margin: 90px auto;
      width: 1500px;
      padding: 35px 35px 15px 35px;
      border: 1px solid #505458;
      box-shadow: 0 0 25px #cac6c6;
}
</style>