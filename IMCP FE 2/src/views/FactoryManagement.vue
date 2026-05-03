<!-- Factories.vue -->
<template>
    <div>
      <div class="table-header">
        <h2>Factory Information</h2>
      </div>
      <el-table :data="factories" style="width: 100%">
        <el-table-column prop="id" label="ID" width="180"></el-table-column>
        <el-table-column prop="factoryName" label="Factory Name" width="180"></el-table-column>
        <el-table-column prop="factoryDescription" label="Factory Description" width="200"></el-table-column>
        <el-table-column prop="contactEmail" label="Contact Email" width="200"></el-table-column>
      </el-table>
      <router-link to="/superadmin" class="back-button">返回</router-link>
    </div>
  </template>
  
  <script>
  import axios from 'axios';
  
  export default {
    data() {
      return {
        factories: []
      };
    },
    created() {
      axios.get('http://localhost:8080/users/allFactories')
        .then(response => {
          this.factories = response.data;
        })
        .catch(error => {
          console.error('Error fetching factories:', error);
        });
    }
  };
  </script>
  
  <style scoped>
  .table-header {
    text-align: center;
    margin-bottom: 20px;
  }
  
  .el-table {
    border: 1px solid #ebeef5;
    border-radius: 4px;
    overflow: hidden;
  }
  
  .el-table th {
    text-align: left; /* 取消居中 */
    background-color: #f5f7fa;
    color: #606266;
    font-weight: bold;
  }
  
  .el-table td {
    text-align: left; /* 取消居中 */
    background-color: #fff;
    color: #606266;
  }
  
  .back-button {
    margin-top: 10px;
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
  