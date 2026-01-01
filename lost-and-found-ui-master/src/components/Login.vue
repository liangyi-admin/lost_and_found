<template>

  <div class="login-content">
    <h1 style="text-align: center;margin-top: 7vh;margin-bottom: 4vh;color: white">寻物启事网站</h1>

    <el-form class="form-content" ref="form" :model="form">
      <el-form-item>
        <el-input placeholder="用户名" v-model="form.username"></el-input>
      </el-form-item>

      <el-form-item>
        <el-input type="password" placeholder="密码" v-model="form.password"></el-input>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="login" style="width: 100%">登录</el-button>
      </el-form-item>
    </el-form>
  </div>

</template>

<script>

  export default {
    name: "Login",
    data(){
      return{
        form: {
          username: '',
          password: '',
        },
      }
    },
    methods:{
      login(){
        let flag = false
        if(this.form.username===''){
          this.$message.error("用户名不能为空！")
          flag = true
        }
        else if(this.form.password===''){
          this.$message.error("密码不能为空！")
          flag = true
        }
        if(flag){
          this.$router.push({
            path: '/'
          })
        }else{
          let that = this

            this.axios.post("http://localhost:8661/core/user/login",{
              username: this.form.username,
              password: this.form.password,
            })
            .then(function (res) {
              if(res.data.code === 200){
                console.log(res.data);
                sessionStorage.setItem('userId',res.data.data.userId);
                sessionStorage.setItem('userNick',res.data.data.userNick);
                sessionStorage.setItem("token",res.data.data.token);
                sessionStorage.setItem("userPhone",res.data.data.userPhone);
                sessionStorage.setItem("roleName",res.data.data.roleName);
                if(res.data.data.roleName=='student'){
                  that.$router.push({
                    path: '/searchGoods'
                  });
                }else{
                  that.$router.push({
                    path: '/userManage'
                  });
                }
                that.$message.success(res.data.msg);
              }
              else{
                that.$message.error(res.data.msg);
              }
            }).catch((err)=>{
              that.$message.error("登录失败,信息："+err);
            });

        }
      }
    }
  }
</script>

<style>

  body {
     margin: 0;
     padding: 0;
     background-image: url('/static/image/logingackground.png'); /* 替换为你的背景图路径 */
     background-size: cover; /* 图片覆盖整个页面 */
     background-repeat: no-repeat; /* 不重复显示 */
     background-position: center; /* 图片居中 */
     background-attachment: fixed; /* 滚动时背景固定 */
     min-height: 100vh; /* 确保覆盖整个视口高度 */
   }

   .login-content{
     border: 1px solid #87ceeb;
     background-color: rgba(255, 255, 255, 0.1); /* 登录容器半透明背景，避免完全遮挡页面背景 */
     width: 1000px;
     height: 50vh;
     padding-right: 10px;
     margin: 200px auto;
     border-radius: 48px;
     overflow: hidden;
     backdrop-filter: blur(5px); /* 可选：给登录容器添加模糊效果，增强层次感 */
   }

   .form-content{
     margin: 0 auto;
     padding-top: 20px;
     width: 450px;
     text-align: center;
   }
</style>
