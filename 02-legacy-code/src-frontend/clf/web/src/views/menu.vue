<template>
  <div class="testPage">
    <!-- fx-col -->
    <div class="web-body-bg ">
      <div class="head404">
        <div><img :src="imagesUrl" alt=""></div>
        <el-input class="ip" size="mini" style="width: 77%" v-model="menu_title" clearable maxlength="7"
          placeholder="输入菜单名称搜索"></el-input>
      </div>
      <div class="center_view"> 
        <div v-for="(item, index) in routes" :key="index">
          <router-link :to="item.path">
            <div style="width: 100%;height: 100%;"> {{ item.meta.title }}</div>
          </router-link>
        </div>
      </div>
      <div v-if="routes.length == 0" style="text-align: center;padding: 200px 0">
        暂无{{ menu_title }}菜单
      </div>
    </div>
  </div>
</template>
<script>
import store from '@/store'
import Router from "@/router";
import { addDynamicRoute } from "@/router"
export default {
  components: {},
  /*  ✨数据================ */
  props: {},
  data() {
    return {
      isSigning: false,
      context: null,
      imagesUrl: '//images.weserv.nl/?url=https://www.dongfang.com/images/logo.png',
      collapse: false,
      itemList: [],
      menu_title: '',
    }
  },
  /*  ✨函数================ */
  methods: {
    startSignature(event) {
      this.isSigning = true;
      const canvas = this.$refs.signatureCanvas;
      this.context = canvas.getContext("2d");
      this.context.strokeStyle = "#000000";
      this.context.lineWidth = 2;
      this.draw(event.clientX - canvas.offsetLeft, event.clientY - canvas.offsetTop, false);
    },
    drawSignature(event) {
      if (this.isSigning) {
        this.draw(event.clientX - this.$refs.signatureCanvas.offsetLeft, event.clientY - this.$refs.signatureCanvas.offsetTop, true);
      }
    },
    endSignature() {
      this.isSigning = false;
    },
    draw(x, y, isDown) {
      if (isDown) {
        this.context.beginPath();
        this.context.moveTo(this.lastX, this.lastY);
        this.context.lineTo(x, y);
        this.context.stroke();
      }
      this.lastX = x;
      this.lastY = y;
    },
    clearSignature() {
      this.context.clearRect(0, 0, this.$refs.signatureCanvas.width, this.$refs.signatureCanvas.height);
    },
    saveSignature() {
      const dataURL = this.$refs.signatureCanvas.toDataURL("image/png");
      // 可以将dataURL发送到服务器或进行其他操作
    }
  },
  computed: {
    routes() {
      return this.itemList.filter(item =>
        item.meta.title.toLowerCase().includes(this.menu_title.toLowerCase())
      );
    }
  },
  /*  ✨周期================ */
  created() { 
  },
  mounted() {
    // const routerdata=[ {
    //                 path: '/wallthickness',
    //                 name: 'wallthickness', 
    //                 component: () => import('@/views/wallthickness/Home.vue'),
    //                 meta:{title:"壁厚检测配置"}
    //               },]
    //               routerdata.forEach(item=>{
    //                 Router.matcher.addRoute(item)
    //               })
                  
              //     Router.beforeEach((to, from, next) => {
              //       console.log(111)
              //       Router.addRoutes(routerdata)
              //           next({ ...to, replace: true })
              // }).matcher
              // console.log(Router)
                 
    this.itemList = (Router.options.routes || []).filter((item) => item.meta && item.meta.title);
    // this.itemList=exampleRouter
    // const canvas = this.$refs.signatureCanvas;
    // canvas.width = '500';
    // canvas.height = '500';
    // // canvas.width = canvas.offsetWidth;
    // // canvas.height = canvas.offsetHeight;
    // this.lastX = 0;
    // this.lastY = 0;
  },
  destroy() { }
}
</script>
<style scoped lang="scss">
.center_view>div {
  background-color: #e9eff5;
  border: 1px solid #e9eff5;
  color: #000;
  padding: 10px 14px;
  font-size: 16px;
  font-weight: 600;
  width: 18.4%;
  margin: 20px 0px 0 20px;
  cursor: pointer;
  border-radius: 4px;
}

.center_view {
  width: 100%;
  margin: auto;
  display: flex;
  flex-wrap: wrap;
}

.menu_title {
  width: 20%;
  color: #000;
}

.ip ::v-deep .el-input__inner {
  font-size: 20px;
  font-weight: 600;
  height: 50px;
  line-height: 50px;
  margin-left: 20px;
}

.web-body-bg {
  width: 100%;
  min-width: 768px;
  height: 100vh;
  background-color: #fff;
}

.testPage {
  font-size: 20px;
  height: 100vh;
  background-color: #f2f6fc;
  color: #999;
  display: flex;
  flex-direction: column;
  justify-content: center;

  .head404 {
    padding: 10px 0;
    display: flex;
    align-items: center;
    justify-content: flex-start;

    >div {
      width: 20%;
    }

    >div>img {
      height: 30px;
    }

  }

  .el-menu-item {
    border-bottom: 1px solid #e4e7ed;
    display: flex;
    align-items: center;
  }

  .contain {
    width: 100%;
    height: 100%;
    overflow: hidden;
    margin: 0 auto;
    border: 1px solid #999;
    border-radius: 2px;
    display: flex;
    justify-content: left;
  }

  .el-menu-vertical-demo {
    width: 20%;
    overflow: auto
  }
}
</style>