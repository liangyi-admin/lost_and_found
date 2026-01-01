<template>
  <ul class="column">
    <div class="header-logo">
      <i class="iconfont el-icon-user l"></i>
      管理中心
    </div>
    <router-link :to="{name:'UserManage'}"
                 tag="li"
                 style="cursor: pointer;">
      <!--<i class="iconfont icon-renwu l"></i>-->
      <p class="title">用户管理</p>
    </router-link>
    <router-link :to="{name:'KindManage'}"
                 tag="li"
                 style="cursor: pointer;">
      <!--<i class="iconfont icon-yibiaopan l"></i>-->
      <p class="title">分类管理</p>
    </router-link>

    <router-link :to="{name:'SearchCheck'}"
                 tag="li"
                 style="cursor: pointer;">
      <!--<i class="iconfont icon-yibiaopan l"></i>-->
      <p class="title">寻物启事审核</p>
    </router-link>
  </ul>
</template>

<script>
    export default {
        name: "ManagerIndex"
    }
</script>

<style scoped>
  .header-logo{
    height: 100px;line-height:100px;

  }
  .column{
    text-align: center;
    background-color: #ef9265;

  }

  .title{

    height: 60px;
    /*margin-top: 10px;*/

    background-color: #ef9265;
    line-height: 60px;
    list-style: none;
    color: aliceblue;
    font-family: 宋体;
    font-size: large;
    font-weight: bold;
  }
  .column li.router-link-active .title{
    color: white;
    background: #de7c49;
  }
</style>
