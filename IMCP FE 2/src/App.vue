<!-- src/App.vue -->
<template>
  <body id="paper">
  <div id="app">
    <el-container>
      <el-header>
        <h1>智能制造云平台</h1>
        <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" @select="handleSelect">
          <el-menu-item index="1" @click="goHome">Home</el-menu-item>
          <el-menu-item index="2" @click="goLogin">Login</el-menu-item>
          <el-menu-item index="3" @click="goRegister">Register</el-menu-item>
        </el-menu>
      </el-header>
      <el-main>
        <div class="content">
          <router-view />
        </div>
      </el-main>
    </el-container>
  </div>
</body>
</template>

<script>
export default {
  name: 'App',
  data() {
    return {
      activeIndex: '1',
       showHeader: true  // 控制是否显示顶部菜单栏
    };
  },

  
  methods: {
    handleSelect(key, keyPath) {
      console.log(key, keyPath);
    },
    goHome() {
      this.$router.push('/');
      this.activeIndex = '1';
    },
    goLogin() {
      this.$router.push('/login');
      this.activeIndex = '2';
    },
    goRegister() {
      this.$router.push('/register');
      this.activeIndex = '3';
    }
  }
};
</script>

<style>
/* 样式可以根据需求调整 */
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  margin: 0;
}
.el-header {
  background-color: #b3c0d1;
  color: #333;
  line-height: 60px;
  padding: 0 20px;
}
.el-menu-demo {
  border: none;
}
h1 {
  margin: 0;
  padding: 0 20px;
  display: inline-block;
}
.el-main {
  padding-top: 20px; /* 增加主内容区与菜单栏的距离，确保不会遮挡 */
  padding-left: 20px; /* 增加主内容区左边距 */
  padding-right: 20px; /* 增加主内容区右边距 */
  min-height: calc(100vh - 60px); /* 确保主内容区占满屏幕高度减去header高度 */
  box-sizing: border-box; /* 包括内边距和边框在内的元素总宽度 */
}
.content {
  margin-top: 50px; /* 增加顶部外边距，确保内容与菜单栏有足够的距离 */
}
body{
       margin: 0;
       padding:0;
      }
      #paper {
      margin-top: 0;
      background:url("../src/assets/云计算.jpg") no-repeat;
      background-position: center;
      height: 100%;
      width: 100%;
      background-size: cover;
    }
</style>
