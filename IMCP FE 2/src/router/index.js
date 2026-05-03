import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/Home.vue';
import Login from '../views/Login.vue';
import Register from '../views/Register.vue';
import FactoryAdmin from '../views/FactoryAdmin.vue';
import Distributor from '../views/Distributor.vue';
import component from 'element-plus/es/components/tree-select/src/tree-select-option.mjs';
import SuperAdmin from '../views/SuperAdmin.vue';
import FactoryManagement from '../views/FactoryManagement.vue';
import UserManagement from '../views/UserManagement.vue';
import AddDevice from '../views/AddDevice.vue';
import DeviceManagement from '../views/DeviceManagement.vue';

const routes = [
  { path: '/', component: Home },
  { path: '/Home', component: Home },
  { path: '/login', component: Login },
  { path: '/register', component: Register },
  { path: '/superadmin', component: SuperAdmin },
  { path: '/factoryAdmin', component: FactoryAdmin },
  { path: '/distributor', component: Distributor },
  { path: '/factorymanagement', component: FactoryManagement, name: 'factories' },
  { path: '/usermanagement', component: UserManagement, name: 'users' },
  { path: '/devicemanagement', component: DeviceManagement, name: 'devices'},
   {
    path: '/add-device/:factoryName',
    name: 'AddDevice',
    component: AddDevice,
    props: true, // 允许路由参数作为组件的 props
  },
]; 




const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
});

export default router;
