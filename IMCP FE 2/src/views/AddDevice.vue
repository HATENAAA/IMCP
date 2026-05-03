<template>
  <div class="add-device">
    <div class="add-device-header">
      <h2>Add Device for {{ factoryName }}</h2>
    </div>
    <el-form :model="deviceForm" @submit.prevent="addDevice" class="add-device-form">
      <el-form-item label="Device Name">
        <el-input v-model="deviceForm.deviceName"></el-input>
      </el-form-item>
      <el-form-item label="Device Description">
        <el-input v-model="deviceForm.deviceDescription"></el-input>
      </el-form-item>
      <el-button type="primary" @click="addDevice">Add Device</el-button>
    </el-form>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  props: {
    factoryName: {
      type: String,
      required: true,
    },
  },
  data() {
    return {
      deviceForm: {
        deviceName: '',
        deviceDescription: '', // 添加设备描述字段
        factoryName: this.factoryName,
      },
    };
  },
  methods: {
    async addDevice() {
      try {
        await axios.post('http://localhost:8080/devices', this.deviceForm);
        this.$message.success('Device added successfully');
      } catch (error) {
        console.error('Error adding device:', error);
        this.$message.error('Error adding device');
      }
    },
  },
};
</script>

<style scoped>
.add-device {
  padding: 20px;
}

.add-device-header {
  background-color: rgba(255, 255, 255, 0.8); /* 半透明的白色背景 */
  padding: 10px;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
  margin-bottom: 20px;
}

.add-device-form {
  background-color: rgba(255, 255, 255, 0.8); /* 半透明的白色背景 */
  padding: 20px;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
}

h2 {
  color: #333;
}

label {
  color: #666;
}

.el-button {
  margin-top: 10px;
}
</style>
