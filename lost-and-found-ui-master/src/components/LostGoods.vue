<template>
  <el-container>
    <el-header>
      <HeaderIndex/>
    </el-header>
    <el-main>
      <div class="header-search" style="border: 0px solid red;width: 80%;margin: 0 auto">
        <div class="search-content">
          <label>关键词：</label>
          <el-input placeholder="关键词" v-model="searchContent"></el-input>
        </div>
        <div class="search-content">
          <label>分类：</label>
          <el-select v-model="kindId" placeholder="分类">
            <el-option v-for="item in kinds" :key="item.kindId" :label="item.kindName" :value="item.kindId"></el-option>
          </el-select>
        </div>
        <div class="search-content">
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
        <div class="search-content" style="">
          <el-button type="primary" icon="el-icon-search" @click="queryLostGoods">搜索</el-button>
        </div>
        <div style="border: 0px solid red;float: right;margin: 1px 1px 10px 100px">
          <router-link :to="{name:'AddLostGoods'}"
                       style="cursor: pointer;display: inline-block;">
            <!--<i class="iconfont icon-renwu l"></i>-->
            发布失物招领
          </router-link>
        </div>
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
                <div style="">
                  <el-button style="width: 80px" type="primary" size="mini" @click="queryOne(index)" v-on:click="dialogVisible=true">认领</el-button>
                  <el-dialog title="认领物品" :visible.sync="dialogVisible">
                    <div class="basic-info" style="border: 0px solid red;width: 90%;margin:0 auto;text-align: left;">
                      <ul style="text-align: left;">
                        <li>
                          <label>拾物名称：</label>
                          <span class="weight">{{ form.foundName }}</span>
                        </li>
                        <li>
                          <label>拾物地点：</label>
                          <span class="weight">{{ form.foundPlace }}</span>
                        </li>
                        <li>
                          <label>拾物时间：</label>
                          <span class="weight">{{ form.foundTime }}</span>
                        </li>
                        <li>
                          <label>拾物描述：</label>
                          <span class="weight">{{ form.foundDecp }}</span>
                        </li>

                        <li style="height: 10vh;border: 0px solid red;line-height: 10vh">
                          <label>物品图片：</label>
                          <img v-if="form.foundPhoto" :src="form.foundPhoto" class="avatar" style="width: 10vh;height: 10vh">
                          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
                        </li>
                      </ul>
                    </div>

                    <div style="border: 0px solid red;width: 90%;height: 5vh;margin:0 auto;">
                      <span >请再次确认认领物品信息，如果确认，请向此手机号码({{userPhone}})发送验证码</span>
                      <label>验证码：</label>
                      <el-input placeholder="验证码" v-model="code" style="width: 100px"></el-input>
                      <el-button type="primary" @click="sendCode">发送验证码</el-button>
                    </div>
                    <el-button type="primary" @click="getGood(item.foundId)">确认认领</el-button>
                    <el-button @click="dialogVisible = false">取消</el-button>
                  </el-dialog>
                </div>
              </div>
              <span>
                <el-button type="primary" icon="el-icon-chat-dot-square" circle size="mini" @click="goComments(index)" v-on:click="dialogCommentVisible=true"></el-button>{{item.commentNum}}
                <el-dialog title="评论列表" :visible.sync="dialogCommentVisible" width="40%">
                  <div style="border: 0px solid black;" v-for="comment in comments">
                    <div style="border: 0px solid red;height: 40px;line-height: 40px">
                      <span class="other-name" style="float:left;font-size: 18px;font-weight: 500;color: black;">{{comment.userName}}</span>
                      <span style="float: right;padding-right: 1vh;color: #8b8888">{{comment.createTime}}</span>
                    </div>
                    <div style="border: 0px solid purple;text-align: left;height: 50px;line-height: 50px;font-size: 18px">
                      {{comment.content}}
                    </div>
                    <el-divider></el-divider>
                  </div>

                  <div class="send-comment" style="border: 0px solid red;margin: 10px auto">
                    <el-form ref="form" :model="send">
                      <el-form-item>
                        <el-input type="textarea" v-model="send.content" placeholder="发表评论" style="width: 80%"></el-input>
                        <el-button type="primary" @click="sendComment()" style="margin-left: 5px">发送</el-button>
                      </el-form-item>
                    </el-form>
                  </div>
                </el-dialog>
              </span>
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
    name: "foundGoods",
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
        lostGood: {},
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
        this.queryLostGoods()
      },
      handleCurrentChange(val) {
        // 刷新列表，刷新页面，跳转到该页。
        this.page.pageNum = val
        this.queryLostGoods()
      },
      queryKind(){
        let that = this
        this.axios.get('http://localhost:8661/core/kinds')
          .then(function (res) {
            if (res.data.code === 200) {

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
      getGood(foundId){
        let that = this
        this.axios.put('http://localhost:8661/core/found/get',{
          userId: sessionStorage.getItem("userId"),
          foundId: foundId,
          userPhone: this.userPhone,
          code: this.code
        })
          .then(function (res) {
            if (res.data.code === 200) {
              that.$message.success("请通过该号码联系"+res.data.data)
              that.dialogVisible=false
              that.queryLostGoods()
            } else {
              that.$message.error(res.data.msg)
            }
          })
      },
      goComments(index){
        this.lostGood=this.dataTable[index]
        this.queryComments()
      },
      queryComments(){
        let that = this
        this.axios.get('http://localhost:8661/core/comments/'+this.lostGood.foundId)
        .then(function (res) {
          if (res.data.code === 200) {
            that.comments = res.data.data
          } else {
            that.$message.error("该信息暂无评论")
          }
        })
      },
      sendComment(){
        let that = this
        this.axios.post('http://localhost:8661/core/comment',{
          content: this.send.content,
          userId: sessionStorage.getItem("userId"),
          goodId: this.lostGood.foundId,
          flag:1,
          userName: sessionStorage.getItem("userNick")
        }).then(function (res) {
            if (res.data.code === 200) {
              that.queryComments()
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
