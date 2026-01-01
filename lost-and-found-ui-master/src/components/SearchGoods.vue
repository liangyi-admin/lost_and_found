<template>
  <el-container>
    <el-header>
      <HeaderIndex/>
    </el-header>
    <el-main>
    <div class="header-search" style="border: 0px solid red;width: 80%;margin: 0 auto">
        <div style="border: 0px solid red;float: right;margin: 1px 1px 10px 100px">
          <router-link :to="{name:'AddSearchGoods'}"
                        style="cursor: pointer;display: inline-block;">
            <!--<i class="iconfont icon-renwu l"></i>-->
            发布寻物启事
          </router-link>
        </div>
      </div>
      <div class="list" style="">
        <ul class="infinite-list" style="overflow:auto">
          <li style="border: 0px solid red;margin: 1vh auto;width: 70%;" v-for="(item,index) in dataTable" :key="item.lostId" :value="item" :label="item" class="infinite-list-item">
            <el-card :body-style="{ padding: '1vh',height: '20vh' }">
              <div style="border: 0px solid green;display: inline-block;width: 70%; float:left;margin-left: 3vh;height: 19vh" class="card_text">
                <div class="card_header" style="border: 0px solid red;height: 5vh;line-height: 5vh">
                  <span class="title" style="float: left;font-weight: bolder;font-size: 30px;color: #f86d0f;">{{ item.lostName }}</span>
                </div>
                <div class="clearfix" style="border: 0px solid #0452d9;height: 14vh;">
                  <ul style="text-align: left">
                    <li>
                      <label>丢失地点：</label>
                      <span class="weight">{{ item.lostPlace }}</span>
                    </li>
                    <li>
                      <label>丢失时间：</label>
                      <span class="weight">{{ item.lostTime }}</span>
                    </li>
                    <li>
                      <label>丢失描述：</label>
                      <span class="weight">{{ item.lostDecp }}</span>
                    </li>

                    <li style="text-align: right">
                      <i>
                        <label>发布时间：</label>
                        <span class="weight">{{ item.lostReleaseTime }}</span>
                      </i>
                    </li>
                  </ul>
                </div>
              </div>

              <div style="border: 0px solid #bc0aff;width: 10vh;float:right;height: 19vh;">
                <div style="">
                  <el-button style="width: 80px" type="primary" size="mini" @click="queryOne(index)" v-on:click="dialogVisible=true">联系方式</el-button>
                  <el-dialog title="物品信息" :visible.sync="dialogVisible">
                    <div class="basic-info" style="border: 0px solid red;width: 90%;margin:0 auto;text-align: left;">
                      <ul style="text-align: left;">
                        <li>
                          <label>失物名称：</label>
                          <span class="weight">{{ form.lostName }}</span>
                        </li>
                        <li>
                          <label>丢失地点：</label>
                          <span class="weight">{{ form.lostPlace }}</span>
                        </li>
                        <li>
                          <label>丢失时间：</label>
                          <span class="weight">{{ form.lostTime }}</span>
                        </li>
                        <li>
                          <label>丢失描述：</label>
                          <span class="weight">{{ form.lostDecp }}</span>
                        </li>
                      </ul>
                    </div>
                    <div style="border: 0px solid red;width: 90%;height: 5vh;margin:0 auto;">
                      <span >请再次确认物品信息，如果确认，请联系管理员，管理员电话13307118899。</span>
                    </div>
                    <el-button @click="dialogVisible = false">关闭</el-button>
                  </el-dialog>
                </div>
              </div>
            </el-card>
          </li>
        </ul>
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="page.pageNum"
          :page-sizes="[5, 10, 20, 50]"
          :page-size="page.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="page.total">
        </el-pagination>
      </div>
    </el-main>
  </el-container>
</template>

<script>
  import HeaderIndex from "./HeaderIndex";
  export default {
    name: "SearchGoods",
    components:{HeaderIndex},
    data () {
      return {

        dataTable: [],
        checkList: 1,
        dialogVisible: false,
        dialogCommentVisible: false,
        page: {
          pageSize: 5,
          pageNum: 1,
          pages: 4,
          total: 20
        },
        dialogData: null,
        date: [],
        searchContent: '',
        kindId: '',
        kinds: {},
        form: {

        },
        userPhone: sessionStorage.getItem("userPhone"),
        code: '',
        comments: [],
        send: {
          content: '',
        },
        searchGood: {},
      }
    },
    created () {
      this.querySearchGoods()
      this.queryKind()
    },
    methods: {
      querySearchGoods() {
        const that = this
        this.axios.post('http://localhost:8661/core/losts', {
          checkStatus: 2,
          keyWord: this.searchContent,
          beginTime: this.date[0],
          endTime: this.date[1],
          pageNum: this.page.pageNum,
          pageSize: this.page.pageSize,
          kindId: this.kindId
        }).then(function (res) {
          if (res.data.code === 200) {
            that.page.pages = res.data.data.pages
            that.page.total = res.data.data.total
            that.dataTable = res.data.data.list

          } else {
            that.$message.error(res.data.msg)
          }
        })
      },
      handleSizeChange(val) {
        // 刷新列表，刷新网页，回到第一页。
        this.page.pageSize = val
        this.querySearchGoods()
      },
      handleCurrentChange(val) {
        // 刷新列表，刷新页面，跳转到该页。
        this.page.pageNum = val
        this.querySearchGoods()
      },
      queryKind(){
        let that = this
        this.axios.get('http://localhost:8661/core/kinds')
          .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.kinds = res.data.data
          } else {
            that.$message.error(res.data.msg)
          }
        })
      },
      queryOne(index){
        console.log(this.dataTable[index])
        this.form=this.dataTable[index]
      },
      sendCode(){
        let that = this
        this.axios.get('http://localhost:8661/core/lost/code/'+this.userPhone)
        .then(function (res) {
          if (res.data.code === 200) {
            let content="验证码为："+res.data.data+","+ res.data.msg;
            that.$message.success(content)
          } else {
            that.$message.error(res.data.msg)
          }
        })
      },
      returnGood(lostId){
        let that = this
        this.axios.put('http://localhost:8661/core/lost/return',{
          userId: sessionStorage.getItem("userId"),
          lostId: lostId,
          userPhone: this.userPhone,
          code: this.code
        })
        .then(function (res) {
          if (res.data.code === 200) {
            that.$message.success("请通过该号码联系"+res.data.data)
            that.dialogVisible=false
            that.querySearchGoods()
          } else {
            that.$message.error(res.data.msg)
          }
        })
      },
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

  .el-main {
    background-color: #E9EEF3;
    color: #333;
    text-align: center;
    line-height: 160px;
  }
  .header-search{
    display: flex;

    white-space: nowrap;
    align-items: center;
    height: 100px;
  }

  .clearfix li{
    height: 2vh;
    line-height: 2vh;
    margin-top: 0.5vh;
  }
  .search-content{
    border: 0px solid purple;height: 100%;line-height: 102px;
    margin-left: 90px;
  }
  .basic-info li{
    height: 5vh;
    line-height: 5vh;
    font-size: 20px;
  }
</style>
