<template>
  <el-container>
    <el-header>
      <HeaderIndex/>
    </el-header>
    <el-container>
      <el-aside width="200px">
        <ManagerIndex/>
      </el-aside>
      <el-main>
        <div class="main-content" style="">
          <el-main>
            <el-table :data="dataTable">
              <el-table-column type="index" label="用户编号" width="50" align="center">
              </el-table-column>
              <el-table-column prop="userNick" label="用户名" width="120" align="center">
              </el-table-column>
              <el-table-column prop="userName" label="真实姓名" width="120" align="center">
              </el-table-column>
              <el-table-column prop="stuNum" label="学号" width="160" align="center">
              </el-table-column>
              <el-table-column prop="userPhone" label="手机号码" width="120" align="center">
              </el-table-column>
              <el-table-column prop="wechatId" label="微信号" width="120" align="center">
              </el-table-column>
              <el-table-column prop="numId" label="身份证号码" width="140" align="center">
              </el-table-column>
              <el-table-column prop="userPwd" label="密码" width="200" align="center">
              </el-table-column>
              <el-table-column prop="createTime" label="添加时间" width="120" align="center">
              </el-table-column>
              <el-table-column label="管理员" width="200" align="center" >
                <template class="handle" #default="scope">
                  <el-switch
                    v-model="scope.row.roleName"
                    active-color="#13ce66"
                    inactive-color="#ff4949"
                    active-value="admin"
                    inactive-value="student"
                    @change="changeRole(scope.row)">
                  </el-switch>
                </template>
              </el-table-column>

            </el-table>
          </el-main>
        </div>

        <div class="page">
          <el-pagination
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :current-page="pagnination.pageNum"
            :page-sizes="[5, 10, 20, 30, 50]"
            :page-size="pagnination.pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="pagnination.total">
          </el-pagination>
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
  import HeaderIndex from "../HeaderIndex";
  import ManagerIndex from "./ManagerIndex";
  import {validateEMail,validatePhone} from "../../util/rule";
  export default {
    name: "UserManage",
    components: {HeaderIndex,ManagerIndex},
    data(){
      return{
        dialogVisible: false,
        userName: '',
        pagnination: { //页码信息
          pageSize: 5, //每页显示数据条数
          pageNum: 1, //当前页
          pages: 0, //总页数
          total: 0 //总记录数
        },
        form: {
          userNick: '',
          userName: '',
          stuNum: '',
          userPhone: '',
          wechatId: '',
          numId: '',
        },
        dataTable: [],
      }
    },
    created() {
      this.queryUser()
    },
    methods:{
      queryUser(){
        let that = this
        this.axios.post('http://localhost:8661/core/users',{
          userName: this.userName,
          pageNum: this.pagnination.pageNum,
          pageSize: this.pagnination.pageSize,
        })
        .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.pagnination.pages = res.data.data.pages
            that.pagnination.total = res.data.data.total
            that.dataTable = res.data.data.list
          } else {
            that.$message.error(res.data.msg)
          }
        })
      },
      handleSizeChange (val) {
        //刷新列表，刷新网页，回到第一页。
        this.pagnination.pageSize = val;
        this.queryUser();
      },
      handleCurrentChange (val) {
        //刷新列表，刷新页面，跳转到该页。
        this.pagnination.pageNum = val;
        this.queryUser();
      },
      changeRole(index){
        let that = this
        this.axios.post('http://localhost:8661/core/user/role',{
          roleName: index.roleName,
          userId: index.userId
        })
        .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.$message.success(res.data.msg)
            that.queryUser()
          } else {
            that.$message.error(res.data.msg)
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
  .top-research{
    display: flex;
    justify-content: space-between;
    white-space: nowrap;
    align-items: center;
    height: 100px;
  }
</style>
