<template>
  <div class="device-management">
    <h2 class="page-title">设备管理</h2>
    <el-table :data="devices" v-if="devices.length">
      <el-table-column prop="deviceName" label="设备名称"></el-table-column>
      <el-table-column prop="deviceDescription" label="设备描述"></el-table-column>
    </el-table>
          <router-link to="/superadmin" class="back-button">返回</router-link>
  </div>
</template>
<script>
import axios from 'axios';

export default {
  data() {
    return {
      devices: []
    };
  },
  created() {
    this.fetchDevices();
  },
  methods: {
    fetchDevices() {
      axios.get('http://localhost:8080/devices/allDevices')
        .then(response => {
          this.devices = response.data;
        })
        .catch(error => {
          console.error('Error fetching devices:', error);
        });
    },
  }
};
</script>

<style scoped>
.device-management {
  padding: 20px;
  background-color: #fff;
  border-radius: 5px;
  box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
}

.page-title {
  font-size: 20px;
  margin-bottom: 10px;
  color: #333;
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
