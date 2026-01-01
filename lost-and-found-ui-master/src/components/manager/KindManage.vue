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
        <div class="button-info" style="border: 0px solid red;height: 5vh;line-height: 5vh;">
          <el-button type="primary" @click="dialogVisible = true">新增分类</el-button>
          <el-dialog title="分类信息" :visible.sync="dialogVisible" >
            <el-form ref="form" :model="form" label-width="80px">
              <el-form-item label="分类名" prop="stuName">
                <el-input placeholder="分类名" v-model="form.kindName"></el-input>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="addKind">添加</el-button>
                <el-button @click="dialogVisible = false">取消</el-button>
              </el-form-item>
            </el-form>
          </el-dialog>
        </div>
        <div class="main-content" style="">
          <el-main>
            <el-table :data="dataTable">
              <el-table-column type="index" label="序号" width="50" align="center">
              </el-table-column>
              <el-table-column prop="kindName" label="分类名" width="120" align="center">
              </el-table-column>
              <el-table-column prop="createTime" label="添加时间" width="120" align="center">
              </el-table-column>
              <el-table-column label="操作" width="200" align="center" >
                <template class="handle" #default="scope">
                  <el-button type="danger" @click="deleteKind(scope.row)" disabled>删除</el-button>
                </template>
              </el-table-column>

            </el-table>
          </el-main>
        </div>


      </el-main>
    </el-container>
  </el-container>
</template>

<script>
  import HeaderIndex from "../HeaderIndex";
  import ManagerIndex from "./ManagerIndex";
  export default {
    name: "KindManage",
    components: {HeaderIndex,ManagerIndex},
    data(){
      return{

        userName: '',
        dialogVisible: false,
        dataTable: [],
        form: {
          kindName: '',
        }
      }
    },
    created() {
      this.queryKind()
    },
    methods:{
      queryKind(){
        let that = this
        this.axios.get('http://localhost:8661/core/kinds')
          .then(function (res) {
            if (res.data.code === 200) {
              console.log(res.data)
              that.dataTable = res.data.data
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
      addKind(){
        let that = this
        this.axios.post('http://localhost:8661/core/kind',{
          kindName: this.form.kindName
        })
        .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.$message.success(res.data.msg)
            that.dialogVisible=false
            that.queryKind()
          } else {
            that.$message.error(res.data.msg)
          }
        })
      },
      deleteKind(index){
        let that = this
        this.axios.delete('http://localhost:8661/core/kind/'+index.kindId)
        .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.$message.success(res.data.msg)
            that.queryKind()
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
