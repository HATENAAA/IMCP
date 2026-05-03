<template>
  <div>
    <el-form :model="loginForm" class="login-container" @submit.prevent="login">
      <h2 class="login-title">Login</h2>
      <el-form-item label="Username">
        <el-input v-model="loginForm.username"></el-input>
      </el-form-item>
      <el-form-item label="Password">
        <el-input type="password" v-model="loginForm.password"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" style="width: 40%; margin-left:30px" @click="login">Login</el-button>
        <router-link to="register">
          <el-button type="primary" style="min-height:32px; min-width: 140px">Register</el-button>
        </router-link>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        username: '',
        password: ''
      }
    };
  },
  methods: {
    async login() {
      try {
        const response = await axios.post('http://localhost:8080/users/login', this.loginForm);
        const user = response.data;

        // Store user information in Vuex
        this.$store.commit('setUser', user);

        // Redirect based on role
        console.log(response.data);
        if (user.role === 'admin') {
          this.$router.push('/admin');
        } else if (user.role === 'factoryAdmin') {
          this.$router.push('/factoryAdmin');
        } else if (user.role === 'distributor') {
          this.$router.push('/distributor');
        } else if (user.role === 'superAdmin') {
          this.$router.push('/superAdmin');
        } 
      } catch (error) {
        console.error('Error during login:', error);
        this.$message.error('Login failed');
      }
    }
  }
};
</script>

<style scoped>
body {
  margin: 0;
  padding: 0;
}
.login-container {
  border-radius: 15px;
  background-clip: padding-box;
  margin: 90px auto;
  width: 350px;
  padding: 35px 35px 15px 35px;
  background: #fff;
  border: 1px solid #505458;
  box-shadow: 0 0 25px #cac6c6;
}
.login-title {
  margin: 0px auto 40px auto;
  text-align: center;
  color: #505458;
}
</style>
