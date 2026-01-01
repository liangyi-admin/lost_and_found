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
            <el-radio v-model="checkList" :label="1">已认领</el-radio>
            <el-radio v-model="checkList" :label="0">待认领</el-radio>
          </div>
          <el-button type="primary" icon="el-icon-search" @click="querySearchHistory">搜索</el-button>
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
                      <span style="float: right" :class=" item.foundStatus ? 'gray' : '' ">{{ item.foundStatus ? '已认领' : '待认领' }}</span>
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
                        <li>
                          <label>审核状态：</label>
                          <span v-if="item.checkStatus==0" class="weight">未审核</span>
                          <span v-if="item.checkStatus==1" class="weight">审核不通过</span>
                          <span v-if="item.checkStatus==2" class="weight">审核通过</span>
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

                  <div v-if="item.foundStatus == 0" style="border: 0px solid #bc0aff;width: 10vh;float:right;height: 19vh;">
                    <div style=" height: 50%;line-height: 9vh">

                        <el-button style="width: 80px" type="primary" size="mini" @click="update(index)" v-on:click="dialogVisible=true">修改</el-button>
                        <el-dialog title="修改失物招领发布信息" :visible.sync="dialogVisible" >
                          <el-form ref="form" :model="form" label-width="120px">
                            <div class="basic-info" style="border: 0px solid red;width: 90%;margin:3vh auto;height: 50vh;text-align: left;">
                              <el-form-item label="拾物名称：">
                                <el-input v-model="form.foundName" style="width: 400px" placeholder="拾物名称"></el-input>
                              </el-form-item>
                              <el-form-item label="拾物分类：">
                                <el-select v-model="form.kindId" placeholder="拾物分类">
                                  <el-option v-for="item in kinds" :key="item.kindId" :label="item.kindName" :value="item.kindName"></el-option>
                                </el-select>
                              </el-form-item>

                              <el-form-item label="拾物地点：">
                                <el-input v-model="form.foundPlace" placeholder="拾物地点" style="width: 400px"></el-input>
                              </el-form-item>
                              <el-form-item label="拾物描述：">
                                <el-input type="textarea" v-model="form.foundDecp" style="width: 50%"></el-input>
                              </el-form-item>
                              <el-form-item label="拾得物品时间：">
                                <el-col :span="11">
                                  <el-date-picker type="date" placeholder="选择日期" v-model="form.foundTime" style="width: 50%"></el-date-picker>
                                </el-col>
                              </el-form-item>
                              <div class="image-info" >
                                <el-form-item label="上传图片：">
                                  <el-upload
                                    class="avatar-uploader"
                                    action="http://localhost:8661/core/image"
                                    :show-file-list="false"
                                    :on-success="handleAvatarSuccess"
                                    :before-upload="beforeAvatarUpload"
                                    style="border: 1px dashed  #938e8e;border-radius: 6px;cursor: pointer;position: relative;overflow: hidden;width: 10vh">
                                    <img v-if="form.foundPhoto" :src="form.foundPhoto" class="avatar">
                                    <i v-else class="el-icon-plus avatar-uploader-icon"></i>
                                  </el-upload>
                                </el-form-item>
                                <el-form-item label="状态">
                                  <el-radio v-model="form.foundStatus" :label="1">已认领</el-radio>
                                  <el-radio v-model="form.foundStatus" :label="0">待认领</el-radio>
                                </el-form-item>
                              </div>
                            </div>

                            <el-form-item>
                              <el-button type="primary" @click="updateSearchGoods">修改</el-button>
                              <el-button @click="dialogVisible = false">取消</el-button>
                            </el-form-item>


                          </el-form>
                        </el-dialog>

                    </div>
                    <div style=" height: 50%;line-height: 8vh">
                      <el-button style="width: 80px" type="danger" size="mini" :disabled=" item.status ">删除</el-button>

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
  import PersonalIndex from "./PersonalIndex";
  import HeaderIndex from "../HeaderIndex";
  export default {
    name: "lostHistory",
    components: {PersonalIndex,HeaderIndex},
    data () {
      return {
        date: [],
        dataTable: [],
        checkList: 1,
        page: {
          pageSize: 5,
          pageNum: 1,
          pages: 4,
          total: 20
        },
        form: {
          foundId: '',
          foundName:'',
          kindId: '',
          foundPlace: '',
          foundDecp: '',
          foundTime: '',
          foundPhoto: '',
          foundStatus: 0,
        },
        dialogVisible: false
      }
    },
    created () {
      this.querySearchHistory()
      this.queryKind()
    },
    methods: {
      querySearchHistory() {
        const that = this
        this.axios.post('http://localhost:8661/core/foundOne', {
          beginTime: this.date[0],
          endTime: this.date[1],
          pageNum: this.page.pageNum,
          pageSize: this.page.pageSize,
          status: this.checkList,
          userId: sessionStorage.getItem("userId")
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
        this.querySearchHistory()
      },
      handleCurrentChange(val) {
        // 刷新列表，刷新页面，跳转到该页。
        this.page.pageNum = val
        this.querySearchHistory()
      },
      handleAvatarSuccess(res, file) {

        this.form.foundPhoto = 'http://localhost:8661/'+res.data

      },
      beforeAvatarUpload(file) {
        const isJPG = file.type === 'image/jpeg';
        const isLt2M = file.size / 1024 / 1024 < 2;

        if (!isJPG) {
          this.$message.error('上传头像图片只能是 JPG 格式!');
        }
        if (!isLt2M) {
          this.$message.error('上传头像图片大小不能超过 2MB!');
        }
        return isJPG && isLt2M;
      },
      update(index){
        this.form=this.dataTable[index]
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
      updateSearchGoods(){
        const that = this
        this.axios.put('http://localhost:8661/core/found', {
          foundId: this.form.foundId,
          kindId: this.form.kindId,
          foundName: this.form.foundName,
          foundPlace: this.form.foundPlace,
          foundTime:this.form.foundTime,
          foundDecp: this.form.foundDecp,
          foundPhoto: this.form.foundPhoto,
          foundStatus: this.form.foundStatus
        }).then(function (res) {
          if (res.data.code === 200) {
            that.$message.success('修改成功')
            that.dialogVisible=false
            that.querySearchHistory()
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
