import Vue from "vue"
import VueRouter from "vue-router";


import Login from "../components/Login";
import LostHistory from "../components/personal/LostHistory";
import PersonalInfo from "../components/personal/PersonalInfo";
import SearchHistory from "../components/personal/SearchHistory";
import LostGoods from "../components/LostGoods";
import SearchGoods from "../components/SearchGoods";
import PersonalIndex from "../components/personal/PersonalIndex";
import AddSearchGoods from "../components/AddSearchGoods";
import AddLostGoods from "../components/AddLostGoods";
import ManagerIndex from "../components/manager/ManagerIndex";
import UserManage from "../components/manager/UserManage";
import KindManage from "../components/manager/KindManage";
import SearchCheck from "../components/manager/SearchCheck";
import LostCheck from "../components/manager/LostCheck";
import StatisticsInfo from "../components/manager/StatisticsInfo";
Vue.use(VueRouter)


export default new VueRouter({
  routes: [
    {
      path: '/',
      name: 'Login',
      component: Login
    },
    {
      path: '/lostHistory',
      name: 'LostHistory',
      component: LostHistory
    },
    {
      path: '/personalInfo',
      name: 'PersonalInfo',
      component: PersonalInfo
    },
    {
      path: '/searchHistory',
      name: 'SearchHistory',
      component: SearchHistory
    },
    {
      path: '/lostGoods',
      name: 'LostGoods',
      component: LostGoods
    },
    {
      path: '/searchGoods',
      name: 'SearchGoods',
      component: SearchGoods
    },
    {
      path: '/personalIndex',
      name: 'PersonalIndex',
      component: PersonalIndex
    },
    {
      path: '/addSearchGoods',
      name: 'AddSearchGoods',
      component: AddSearchGoods
    },
    {
      path: '/userManage',
      name: 'UserManage',
      component: UserManage
    },
    {
      path: '/addLostGoods',
      name: 'AddLostGoods',
      component: AddLostGoods
    },
    {
      path: '/kindManage',
      name: 'KindManage',
      component: KindManage
    },
    {
      path: '/searchCheck',
      name: 'SearchCheck',
      component: SearchCheck
    },
    {
      path: '/lostCheck',
      name: 'LostCheck',
      component: LostCheck
    },
    {
      path: '/statisticsInfo',
      name: 'StatisticsInfo',
      component: StatisticsInfo
    },


  ]
})
