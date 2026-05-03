<template>
    <div>
      <el-table v-if="users.length > 0" :data="users" style="width: 100%">
         <el-table-column prop="username" label="Username" width="180"></el-table-column>
        <el-table-column prop="password" label="Password" width="180"></el-table-column>
        <el-table-column prop="role" label="Role" width="180"></el-table-column>
        <el-table-column prop="contactEmail" label="Contact Email" width="200"></el-table-column>
        <el-table-column prop="realName" label="Real Name" width="180"></el-table-column>
        <el-table-column prop="factoryName" label="Factory Name" width="180"></el-table-column>
        <el-table-column prop="factoryDescription" label="Factory Description" width="200"></el-table-column>
        <el-table-column prop="createdAt" label="Created At" width="200"></el-table-column>
      </el-table>
      <div v-else>
        <p>Loading...</p>
      </div>
              <router-link to="/superadmin" class="back-button">返回</router-link>
    </div>
  </template>
  
  <script>
  import axios from 'axios';
  export default {
    data() {
      return {
        users: []  // 初始化为空数组
      };
    },
    created() {
      axios.get('http://localhost:8080/users/allUsers')
        .then(response => {
          console.log(response.data);
          this.users = response.data;  // 将获取的数据赋值给 users
        })
        .catch(error => {
          console.error('Error fetching users:', error);
        });
    }
  };
  </script>
  
  <style scoped>
  .back-button {
    margin-bottom: 10px;
    display: inline-block;
    padding: 10px 20px;
    background-color: #409EFF;
    color: white;
    border-radius: 5px;
    text-decoration: none;
    cursor: pointer;
  }
  .back-button:hover {
    background-color: #66B1FF;
  }
  </style>