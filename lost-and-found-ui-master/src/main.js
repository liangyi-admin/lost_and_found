// The Vue build version to load with the `import` command
// (runtime-only or standalone) has been set in webpack.base.conf with an alias.
import Vue from 'vue'
import App from './App'
import router from './router'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import axios from "./util/request";
import store from './store/index';

Vue.config.productionTip = false

/* eslint-disable no-new */
/*axios.defaults.withCredentials=true;*/
Vue.prototype.axios = axios
Vue.prototype.$bus = new Vue()
/*axios.defaults.baseURL='http://localhost:8662'*/
Vue.use(ElementUI);


new Vue({
  el: '#app',
  //配置路由
  router,
  axios,
  store,
  render: h => h(App),
  components: { App },
  template: '<App/>',

})
