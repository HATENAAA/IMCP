import { createApp } from 'vue';
import App from './App.vue';
import router from './router';
import store from './store';
import axios from 'axios';
import ElementPlus from 'element-plus';
import 'element-plus/dist/index.css'; 

createApp(App).use(store).mount('#app');

const app = createApp(App);
axios.defaults.baseURL = 'http://localhost:8080';
app.use(router);
app.use(store);
app.use(ElementPlus);
app.mount('#app');
