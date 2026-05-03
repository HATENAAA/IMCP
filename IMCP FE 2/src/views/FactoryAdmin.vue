<template>
  <div class="factory-info">
    <div class="info-header">
      <h2>Factory Information</h2>
    </div>
    <div class="info-box" v-if="factory">
      <p><strong>Factory Name:</strong> {{ factory.factoryName }}</p>
      <p><strong>Description:</strong> {{ factory.factoryDescription }}</p>
      <p><strong>Contact Email:</strong> {{ factory.contactEmail }}</p>
      <el-button type="primary" @click="goToAddDevicePage">Add Device</el-button>
    </div>
    <el-table :data="devices" v-if="devices.length" class="info-box">
      <el-table-column prop="deviceName" label="Device Name"></el-table-column>
      <el-table-column prop="deviceDescription" label="Device Description"></el-table-column>
    </el-table>
  </div>
</template>

<script>
import { mapGetters } from 'vuex';
import axios from 'axios';

export default {
  computed: {
    ...mapGetters(['user']), // 映射 Vuex 中的 user getter 到 computed 属性中
  },
  data() {
    return {
      factory: null,
      devices: [], // 添加设备数组
    };
  },
  created() {
    // 在组件创建时获取工厂信息
    this.fetchFactoryInfo();
    // 获取设备信息
    this.fetchDevices();
  },
  methods: {
    fetchFactoryInfo() {
      // 检查 Vuex 中是否有用户信息
      if (this.user && this.user.factoryName) {
        // 直接使用 Vuex 中的用户信息来设置工厂信息
        this.factory = {
          factoryName: this.user.factoryName,
          factoryDescription: this.user.factoryDescription,
          contactEmail: this.user.contactEmail,
        };
      } else {
        console.error('Username not found in user store.');
      }
    },
    fetchDevices() {
      // 检查 Vuex 中是否有用户信息
      if (this.user && this.user.factoryName) {
        // 使用 Vuex 中的工厂名称来获取设备信息
        axios.get(`http://localhost:8080/devices/factoryName/${this.user.factoryName}`)
          .then(response => {
            this.devices = response.data;
          })
          .catch(error => {
            console.error('Error fetching devices:', error);
          });
      } else {
        console.error('Factory Name not found.');
      }
    },
    goToAddDevicePage() {
      // 检查工厂信息是否存在
      if (this.factory && this.factory.factoryName) {
        // 跳转到 AddDevice 路由，并传递工厂 factoryName 参数
        this.$router.push({ name: 'AddDevice', params: { factoryName: this.factory.factoryName } });
      } else {
        console.error('Factory Name not found.');
      }
    },
  },
};
</script>

<style scoped>
.factory-info {
  padding: 20px;
}

.info-header {
  background-color: rgba(255, 255, 255, 0.8); /* 半透明的白色背景 */
  padding: 10px;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
  margin-bottom: 20px;
}

.info-box {
  background-color: rgba(255, 255, 255, 0.8); /* 半透明的白色背景 */
  padding: 20px;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
  margin-bottom: 20px;
}

h2 {
  color: #333;
}

p {
  color: #666;
}

.el-button {
  margin-top: 10px;
}
</style>
