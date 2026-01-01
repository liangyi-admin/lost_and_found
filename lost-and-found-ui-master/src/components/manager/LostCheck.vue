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
        <div class="header-search" style="border: 0px solid red;width: 80%;margin:0 auto">
          <div>
            <label>发布时间：</label>
            <el-date-picker
              v-model="date"
              type="daterange"
              range-separator="至"
              start-placeholder="开始时间"
              end-placeholder="结束时间"
            >
            </el-date-picker>
          </div>
          <div>
            <el-radio v-model="checkStatus" :label="0">未审核</el-radio>
            <el-radio v-model="checkStatus" :label="1">审核不通过</el-radio>
            <el-radio v-model="checkStatus" :label="2">审核通过</el-radio>
          </div>
          <el-button type="primary" icon="el-icon-search" @click="queryLostGoods">搜索</el-button>
        </div>

        <div class="list" style="">
          <ul class="infinite-list" style="overflow:auto">
            <li style="border: 0px solid red;margin: 1vh auto;width: 70%;" v-for="(item,index) in dataTable" :key="item.foundId" :value="item" :label="item" class="infinite-list-item">
              <el-card :body-style="{ padding: '1vh',height: '20vh' }">


                <div style="border: 0px solid black;float: left;display: inline-block;width: 20vh;height: 19vh">
                  <img :src="item.foundPhoto" class="image" width="100%" height="100%">
                </div>

                <div style="border: 0px solid green;display: inline-block;width: 70%; float:left;margin-left: 3vh;height: 19vh" class="card_text">
                  <div class="card_header" style="border: 0px solid red;height: 5vh;line-height: 5vh">
                    <span class="title" style="float: left;font-weight: bolder;font-size: 30px;color: #f86d0f;">{{ item.foundName }}</span>
                    <span style="float: right" :class=" item.foundStatus ? 'gray' : '' ">{{ item.foundStatus ? '已归还' : '待归还' }}</span>
                  </div>
                  <div class="clearfix" style="border: 0px solid #0452d9;height: 14vh;">
                    <ul style="text-align: left">
                      <li>
                        <label>拾物地点：</label>
                        <span class="weight">{{ item.foundPlace }}</span>
                      </li>
                      <li>
                        <label>拾物时间：</label>
                        <span class="weight">{{ item.foundTime }}</span>
                      </li>
                      <li>
                        <label>拾物描述：</label>
                        <span class="weight">{{ item.foundDecp }}</span>
                      </li>

                      <li style="text-align: right">
                        <i>
                          <label>发布时间：</label>
                          <span class="weight">{{ item.foundReleaseTime }}</span>
                        </i>

                      </li>

                    </ul>
                  </div>

                </div>

                <div style="border: 0px solid #bc0aff;width: 10vh;float:right;height: 19vh;">
                  <div style="height: 15vh;border: 0px solid red;">
                    <div style="height: 6vh;line-height: 6vh">
                      <el-button v-if="item.checkStatus==0 || item.checkStatus==2" style="width: 80px;" type="primary" size="mini" @click="updateCheckStatus(index,1)">审核不通过</el-button>

                    </div>
                    <div style="height: 6vh;line-height: 6vh">
                      <el-button v-if="item.checkStatus==0 || item.checkStatus==1"style="width: 80px" type="primary" size="mini" @click="updateCheckStatus(index,2)">审核通过</el-button>

                    </div>
                    <!--<el-tooltip :content="'Switch value: ' + item.checkStatus?'审核通过':'审核不通过'" placement="top">
                      <el-switch
                        v-model="item.checkStatus"
                        active-color="#13ce66"
                        inactive-color="#ff4949"
                        active-value="1"
                        inactive-value="0"
                      @change="updateCheckStatus(index)">
                      </el-switch>
                    </el-tooltip>-->
                  </div>
                  <div style=" height: 5vh;line-height: 5vh;border: 0px solid red">
                    <span v-if="item.checkStatus == 0">未审核</span>
                    <span v-if="item.checkStatus == 1">审核不通过</span>
                    <span v-if="item.checkStatus == 2">审核通过</span>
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
  </el-container>
</template>

<script>
  import HeaderIndex from "../HeaderIndex";
  import ManagerIndex from "./ManagerIndex";
  export default {
    name: "LostCheck",
    components: {HeaderIndex,ManagerIndex},
    data () {
      return {
        date: [],
        dataTable: [],
        checkStatus: 0,
        dialogVisible: false,
        page: {
          pageSize: 5,
          pageNum: 1,
          pages: 4,
          total: 20
        },
        dialogData: null,
        kinds: {}
      }
    },
    created () {
      this.queryLostGoods()
      this.queryKind()
    },
    methods: {
      queryLostGoods() {
        const that = this
        this.axios.post('http://localhost:8661/core/founds', {
          beginTime: this.date[0],
          endTime: this.date[1],
          pageNum: this.page.pageNum,
          pageSize: this.page.pageSize,
          checkStatus: this.checkStatus,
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
        this.queryLostGoods()
      },
      handleCurrentChange(val) {
        // 刷新列表，刷新页面，跳转到该页。
        this.page.pageNum = val
        this.queryLostGoods()
      },

      updateCheckStatus(index,status){

        const that = this
        this.axios.put('http://localhost:8661/core/found/status/'+ this.dataTable[index].foundId+'/'+status)
          .then(function (res) {
            if (res.data.code === 200) {
              that.$message.success(res.data.msg)
              that.queryLostGoods()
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
  .header-search{
    display: flex;
    justify-content: space-between;
    white-space: nowrap;
    align-items: center;
    height: 100px;
  }

  .clearfix li{
    height: 2vh;
    line-height: 2vh;
    margin-top: 0.5vh;
  }
  .avatar-uploader el-upload {
    border: 1px solid #f61010;
    border-radius: 6px;
    cursor: pointer;position: relative;overflow: hidden;
  }
  .avatar-uploader .el-upload:hover {
    border-color: #ff0356;
  }
  .avatar-uploader-icon {
    font-size: 28px;
    color: #0c6de8;
    width: 10vh;
    height: 10vh;
    line-height: 10vh;
    text-align: center;
  }
  .avatar {
    width: 10vh;
    height: 10vh;
    display: block;
  }
</style>
