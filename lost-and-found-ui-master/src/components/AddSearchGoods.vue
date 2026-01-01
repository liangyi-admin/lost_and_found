<template>
  <el-container>
    <el-header>
      <HeaderIndex/>
    </el-header>
    <el-main>
      <div class="center" style="border: 0px solid red;width: 80%;margin: 0 auto">
        <div class="header-info" style="font-size:20px;font-weight:bolder;color:#f86d0f;border:0px solid black;height: 4vh;line-height: 4vh;text-align: left;">
          发布寻物启事
        </div>
        <hr>
        <div class="form-content">
          <el-form ref="form" :model="form" label-width="120px" :rules="rules">
            <div class="basic-info" style="border: 0px solid red;width: 90%;margin:3vh auto;height: 50vh;text-align: left;">
              <el-form-item label="失物名称：" prop="lostName">
                <el-input v-model="form.lostName" style="width: 400px" placeholder="失物名称"></el-input>
              </el-form-item>
              <el-form-item label="失物分类：">
                <el-select v-model="form.kindId" placeholder="失物分类">
                  <el-option v-for="item in kinds" :key="item.kindId" :label="item.kindName" :value="item.kindId"></el-option>
                </el-select>
              </el-form-item>

              <el-form-item label="失物地点：" prop="lostPlace">
                <el-input v-model="form.lostPlace" placeholder="失物地点" style="width: 400px"></el-input>
              </el-form-item>
              <el-form-item label="失物描述：">
                <el-input type="textarea" v-model="form.lostDecp" style="width: 50%"></el-input>
              </el-form-item>
              <el-form-item label="丢失物品时间：">
                <el-col :span="11">
                  <el-date-picker type="date" placeholder="选择日期" v-model="form.lostTime" style="width: 30%"></el-date-picker>
                </el-col>
                <!--<el-col class="line" :span="1">-</el-col>
                <el-col :span="11">
                  <el-time-picker placeholder="选择时间" v-model="form.date2" style="width: 30%;"></el-time-picker>
                </el-col>-->
              </el-form-item>
            </div>

            <el-form-item>
              <el-button type="primary" @click="AddSearchGoods">确定发布</el-button>
              <el-button>清空</el-button>
            </el-form-item>


          </el-form>
        </div>
      </div>
    </el-main>
  </el-container>
</template>

<script>
  import HeaderIndex from "./HeaderIndex";
  export default {
    name: "AddSearchGoods",
    components: {HeaderIndex},
    data() {
      return {
        form: {
          lostName:'',
          kindId: '',
          lostPlace: '',
          lostDecp: '',
          lostTime: '',
          lostPhoto: ''
        },
        kinds: {},
        rules:{
          lostName:[{required: true, message: '请填写物品名称', trigger: 'blur'}],
          lostPlace: [{required: true, message: '请填写丢失地点信息', trigger: 'blur'}],

        }
      }
    },
    created() {
      this.queryKind()
    },
    methods: {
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
      handleAvatarSuccess(res, file) {
        console.log(res.data)
        console.log(res.data)
        this.form.lostPhoto = 'http://localhost:8661/'+res.data
        console.log(this.form.lostPhoto)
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
      AddSearchGoods(){
        let that = this
        this.axios.post('http://localhost:8661/core/lost',{
          kindId: this.form.kindId,
          lostName: this.form.lostName,
          lostPlace: this.form.lostPlace,
          lostTime:this.form.lostTime,
          lostDecp: this.form.lostDecp,
          lostPhoto: this.form.lostPhoto,
          userId: sessionStorage.getItem("userId"),
        })
        .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.$message.success(res.data.msg)
            that.$router.push({
              path: '/searchGoods'
            })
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
