<template>
  <div class="super-admin">
    <h1 class="page-title">超级管理员页面</h1>
    <div class="content">
      <el-menu class="menu" mode="vertical">
        <el-menu-item index="factories" @click="navigateTo('factories')">工厂管理</el-menu-item>
        <el-menu-item index="users" @click="navigateTo('users')">用户管理</el-menu-item>
        <el-menu-item index="devices" @click="navigateTo('devices')">设备管理</el-menu-item> <!-- 添加设备管理选项 -->
      </el-menu>
      <router-view></router-view>
    </div>
  </div>
</template>

<script>
export default {
  methods: {
    navigateTo(route) {
      this.$router.push({ name: route });
    }
  }
};
</script>

<style scoped>
.super-admin {
  padding: 20px;
  background-color: #f0f0f0;
  border: 1px solid #ccc;
  border-radius: 5px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

.page-title {
  font-size: 24px;
  margin-bottom: 20px;
  color: #333;
}

.content {
  display: flex;
  align-items: flex-start; /* Adjust alignment as needed */
}

.menu {
  width: 2000px; /* Adjust menu width as needed */
  margin-right: 20px; /* Optional: Adjust margin between menu and router-view */
}

.menu .el-menu-item {
  font-size: 16px;
  padding: 10px 20px;
  color: #333;
}

.menu .el-menu-item:hover {
  background-color: #e0e0e0;
  color: #409eff;
  cursor: pointer;
}

.router-view {
  flex: 1;
  padding: 20px;
  background-color: #fff;
  border-radius: 5px;
  box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
}
</style>
