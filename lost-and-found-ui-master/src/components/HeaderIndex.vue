<template>
  <div class="header">

    <div class="content">

      <router-link :to="{name:'SearchGoods'}"
                   style="cursor: pointer;display: inline-block;">
        <!--<i class="iconfont icon-renwu l"></i>-->
        寻物启事
      </router-link>
      <router-link :to="{name:'PersonalInfo'}"
                   style="cursor: pointer;display: inline-block;">
        <!--<i class="iconfont icon-renwu l"></i>-->
        个人中心
      </router-link>
      <router-link v-if="roleName=='admin'" :to="{name:'UserManage'}"
                   style="cursor: pointer;display: inline-block;">
        <!--<i class="iconfont icon-renwu l"></i>-->
        管理中心
      </router-link>
      <div class="user-info">
        <span >{{userNick}}</span><!--<span v-if="manageStatus==1" style="color: #6e747d">&nbsp;(班主任)</span><span v-else="" style="color: #6e747d">&nbsp;(任课教师)</span>-->
        <el-button type="text" @click="loginOut">退出登录</el-button>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
    name: "HeaderIndex",
    data(){
      return{
        userNick: sessionStorage.getItem("userNick"),
        roleName: sessionStorage.getItem("roleName")
      }
    },
    methods:{
      loginOut(){
        this.$confirm('确认退出登录？')
        .then(_ => {
          sessionStorage.removeItem("token")
          this.$router.push({
            path: '/'
          })
        }).catch(_ => {});
      }
    }
  }
</script>

<style scoped>
  .header{
    height: 60px;
    line-height: 60px;
  }
  .header .content{
    text-align: right;
  }
  .header .content a{
    text-decoration: none;
    color: white;
    font-size: large;
    font-weight: bold;
  }
  .header .content a.router-link-active{
    color: #ffffff;
    background: #ea692b;
  }
  .parent-info{
    width: 200px;
    float: right;
    text-align: center;
  }
  .user-info{
    width: 200px;
    float: right;
    text-align: center;
  }
</style>
