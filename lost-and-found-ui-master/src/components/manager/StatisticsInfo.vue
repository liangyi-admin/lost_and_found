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
        <div class="showdata" :data="sumData">
          <ul class="uldata">
            <li class="lihead">系统发布寻物启事数</li>
            <li class="lidata">{{sumData.lostSum}}条</li>
          </ul>
          <ul class="uldata">
            <li class="lihead">系统发布失物招领数</li>
            <li class="lidata">{{sumData.foundSum}}条</li>
          </ul>
          <ul class="uldata">
            <li class="lihead">系统当前存在寻物启事数</li>
            <li class="lidata">{{sumData.currentLostNum}}条</li>
          </ul>
          <ul class="uldata">
            <li class="lihead">系统当前存在失物招领数</li>
            <li class="lidata">{{sumData.currentFoundNum}}条</li>
          </ul>
          <ul class="uldata">
            <li class="lihead">当天发布寻物启事数</li>
            <li class="lidata">{{sumData.lostNum}}条</li>
          </ul>
          <ul class="uldata"
              style="border-right: none;">
            <li class="lihead">当天发布失物招领数</li>
            <li class="lidata">{{sumData.foundNum}}条</li>
          </ul>
        </div>
        <div id="chartLineBox" style="width: 90%;height: 70vh;"> </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
  import HeaderIndex from "../HeaderIndex";
  import ManagerIndex from "./ManagerIndex";
  export default {
    name: "StatisticsInfo",
    components: {HeaderIndex,ManagerIndex},
    data(){
      return{
        sumData: {}
      }
    },
    /*mounted(){
      this.chartLine = echarts.init(document.getElementById('chartLineBox'));

      // 指定图表的配置项和数据
      var option = {
        tooltip: {              //设置tip提示
          trigger: 'axis'
        },

        legend: {               //设置区分（哪条线属于什么）
          data:['平均成绩','学生成绩']
        },
        color: ['#8AE09F', '#FA6F53'],       //设置区分（每条线是什么颜色，和 legend 一一对应）
        xAxis: {                //设置x轴
          type: 'category',
          boundaryGap: false,     //坐标轴两边不留白
          data: ['2019-1-1', '2019-2-1', '2019-3-1', '2019-4-1', '2019-5-1', '2019-6-1', '2019-7-1',],
          name: 'DATE',           //X轴 name
          nameTextStyle: {        //坐标轴名称的文字样式
            color: '#FA6F53',
            fontSize: 16,
            padding: [0, 0, 0, 20]
          },
          axisLine: {             //坐标轴轴线相关设置。
            lineStyle: {
              color: '#FA6F53',
            }
          }
        },
        yAxis: {
          name: 'SALES VOLUME',
          nameTextStyle: {
            color: '#FA6F53',
            fontSize: 16,
            padding: [0, 0, 10, 0]
          },
          axisLine: {
            lineStyle: {
              color: '#FA6F53',
            }
          },
          type: 'value'
        },
        series: [
          {
            name: '平均成绩',
            data:  [220, 232, 201, 234, 290, 230, 220],
            type: 'line',               // 类型为折线图
            lineStyle: {                // 线条样式 => 必须使用normal属性
              normal: {
                color: '#8AE09F',
              }
            },
          },
          {
            name: '学生成绩',
            data: [120, 200, 150, 80, 70, 110, 130],
            type: 'line',
            lineStyle: {
              normal: {
                color: '#FA6F53',
              }
            },
          }
        ]
      };

      // 使用刚指定的配置项和数据显示图表。
      this.chartLine.setOption(option);
    },*/
    created() {
      this.getSumData()
    },
    methods: {
      getSumData(){
        let that = this
        this.axios.get('http://localhost:8661/core/statistics/today')
        .then(function (res) {
          if (res.data.code === 200) {
            console.log(res.data)
            that.sumData = res.data.data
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
  .showdata {
    display: flex;
    justify-content: center;

  }
  .uldata {
    list-style: none;
    display: block;
    width: 13%;
    text-align: center;

    margin-right: 1rem;
    border-right-style: solid;
    border-right-width: 0.1rem;
    border-right-color: #d3d3d3;
  }

  .uldata li {
    text-align: center;
    margin-top: 0.5rem;
  }

  .lidata {
    font-size: larger;
  }

  .lihead {
    font-size: small;
    color: gray;
    height: 30px;
  }
</style>
