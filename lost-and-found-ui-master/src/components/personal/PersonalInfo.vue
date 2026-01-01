<template>
  <el-container>
    <el-header>
      <HeaderIndex/>
    </el-header>
    <el-container>
      <el-aside width="200px">
        <PersonalIndex/>
      </el-aside>
      <el-main>
        <div>
          <el-form :label-position='left' label-width="80px" :model="tableData">
            <el-form-item label="真实姓名:">
              <span v-show="!inputLock.realname" class="content">{{ tableData.userName }}</span>
              <el-input v-model="tableData.userName" v-if="inputLock.realname" ></el-input>
            </el-form-item>
            <el-form-item label="学号:">
              <span v-show="!inputLock.num" class="content">{{ tableData.stuNum }}</span>
              <el-input v-model="tableData.stuNum" v-if="inputLock.num"></el-input>
            </el-form-item>
            <el-form-item label="微信号:">
              <span v-show="!inputLock.wx" class="content">{{ tableData.wechatId }}</span>
              <el-input v-model="tableData.wechatId" v-if="inputLock.wx"></el-input>
              <el-button class="button" type="primary" icon="el-icon-edit" circle @click="openLock('wx')"></el-button>
            </el-form-item>
            <el-form-item label="手机号码:">
              <span v-show="!inputLock.telephone" class="content">{{ tableData.userPhone }}</span>
              <el-input v-model="tableData.userPhone" v-if="inputLock.telephone" ></el-input>
              <el-button class="button" type="primary" icon="el-icon-edit" circle @click="openLock('telephone')"></el-button>
            </el-form-item>
            <el-form-item label="密码:">
              <span v-show="!inputLock.password" class="content">{{ tableData.userPwd }}</span>
              <el-input v-model="tableData.userPwd" v-if="inputLock.password"></el-input>
              <el-button class="button" type="primary" icon="el-icon-edit" circle @click="openLock('password')"></el-button>
            </el-form-item>
            <el-form-item>
              <el-button class="button" type="primary" @click="updateUser">确定修改个人信息</el-button>
            </el-form-item>
          </el-form>
        </div>
      </el-main>
    </el-container>
  </el-container>

</template>

<script>
  import PersonalIndex from "./PersonalIndex";
  import HeaderIndex from "../HeaderIndex";
  export default {
    name: "PersonalInfo",
    components: {PersonalIndex,HeaderIndex},
    data () {
      return {
        tableData: {
          userNick: '',
          userName: '',
          stuNum: '',
          wechatId: '',
          userPhone: '',
          userPwd: '',
        },
        inputLock: {
          name: false,
          realname: false,
          num: false,
          wx: false,
          telephone: false,
          password: false
        }
      }
    },
    created () {
      this.queryUser()
    },
    methods: {
      openLock (key) {
        this.inputLock[key] = !this.inputLock[key]
      },
      queryUser () {
        const content = this
        this.axios.get('http://localhost:8661/core/user/'+sessionStorage.getItem("userId")).then(function (res) {
          console.log(res.data)
          content.tableData = res.data.data
        })
      },
      updateUser(){
        const content = this
        this.axios.put('http://localhost:8661/core/user/',{
          userId: sessionStorage.getItem("userId"),
          userNick: this.tableData.userNick,
          userName: this.tableData.userName,
          stuNum: this.tableData.stuNum,
          wechatId: this.tableData.wechatId,
          userPhone: this.tableData.userPhone,
          userPwd: this.tableData.userPwd,
        }).then(function (res) {
          if(res.data.code == 200){
            content.$message.success(res.data.msg)
            content.queryUser();
          }
        })
      }
    }
  }
</script>

<style scoped>
  .el-header, .el-footer {
    background-color: #ef9265;
    color: #333;
    text-align: center;
    line-height: 60px;
  }

  .el-aside {
    background-color: #ef9265;
    color: #333;
    height: 600px;
    text-align: center;
    line-height: 200px;
  }

  .el-main {
    background-color: #E9EEF3;
    color: #333;
    text-align: center;
    line-height: 160px;
  }
  .el-button{
    margin-left: 10px;
  }
  .content{
    display: inline-block;
    width: 20%;
    text-align: left;
    float:left;
  }
  .button{
    display: inline-block;
    float: left;
  }

</style>
