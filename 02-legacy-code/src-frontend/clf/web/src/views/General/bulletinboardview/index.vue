<template>
  <div class="board-page">
    <!-- 小人 -->
     <img class="userimg" src="@/assets/img/ren.png" alt="">
    <!-- 背景图 -->
    <div class="bg-img" :style="{
      backgroundImage: `url(${bj})`
    }"></div>

    <div class="board-container">
      <!-- 顶部标题 logo -->
      <div class="header-wrapper">
        <img class="logo-img1" src="@/assets/img/logo.png" alt="">
        <div class="board-title">
          <img src="@/assets/img/title.png" alt="">
        </div>
      </div>

      <div class="board-content" >
        <!-- 左1：党委工作主题 -->
        <div class="board-item">
          <div class="item-title"  :style="{backgroundImage: `url(${header1})` ,height:'3.5rem',color:'#ffffff'}">{{form1.momTitle||'-'}}</div>
          <div class="fl" style="justify-content: center;">
              <div class="text-list" style="background-color: #FDECD2;padding: 1.5rem 0;">
                <div class="text-listview"  style="font-size: 1.3rem;" v-for="(item,index) in form1.list" :key="index">{{item.momChildTitle}}</div>
                <div class="text-listview" v-if="form1.list.length == 0" >暂无数据</div>
            </div>
          </div>
        </div>

        <!-- 左2：主题活动 -->
        <div class="board-item">
          <div class="item-title">{{form2.momTitle||'-'}}</div>
          <div class="text-list" >
            <div @click="openPdf(item.momChildTitle,item)" class="textcenter" v-for="(item,index) in form2.list" :key="index">
              <span>·</span>
              {{item.momChildTitle}}
            </div>
            <div style="text-align: center;padding-top: 1.5rem;" v-if="form2.list.length == 0" >暂无数据</div>
          </div>
        </div>

        <!-- 左3：工作计划 -->
        <div class="board-item">
          <div class="item-title">{{form3.momTitle||'-'}}</div>
          <div class="text-list" >
            <div @click="openPdf(item.momChildTitle,item)" class="textcenter" v-for="(item,index) in form3.list" :key="index">
              <span>·</span>
              {{item.momChildTitle}}
            </div>
            <div style="text-align: center;padding-top: 1.5rem;" v-if="form3.list.length == 0" >暂无数据</div>
          </div>
        </div>

        <!-- 左4：公开栏 -->
        <div class="board-item">
          <div class="item-title">{{form4.momTitle||'-'}}</div>
          <div class="text-list" >
            <div @click="openPdf(item.momChildTitle,item)" class="textcenter" v-for="(item,index) in form4.list" :key="index">
              <span>·</span>
              {{item.momChildTitle}}
            </div>
            <div style="text-align: center;padding-top: 1.5rem;" v-if="form4.list.length == 0" >暂无数据</div>
          </div>
        </div>

        <!-- 下左1：经营方针 -->
          <div class="board-item">
          <div class="item-title"  :style="{backgroundImage: `url(${header1})` ,height:'3.5rem',color:'#ffffff'}">{{form5.momTitle||'-'}}</div>
           <div class="fl" style="justify-content: center;">
              <div class="text-list" style="background-color: #FDECD2;padding: 1.5rem 0;" >
                <div class="text-listview"  style="font-size: 1.3rem;" v-for="(item,index) in form5.list" :key="index">{{item.momChildTitle}}</div>
                <div class="text-listview" v-if="form5.list.length == 0" >暂无数据</div>
            </div>
           </div>
        </div>

        <!-- 下左2：廉政动态 -->
        <div class="board-item">
          <div class="item-title">{{form6.momTitle||'-'}}</div>
          <div class="text-list">
            <div @click="openPdf(item.momChildTitle,item)" class="textcenter" v-for="(item,index) in form6.list" :key="index">
              <span>·</span>
              {{item.momChildTitle}}
            </div>
            <div style="text-align: center;padding-top: 1.5rem;" v-if="form6.list.length == 0" >暂无数据</div>
          </div>
        </div>

        <!-- 下左3：员工风采 → 轮播 -->
        <div class="board-item">
          <div class="item-title">{{form7.momTitle||'-'}}</div>
          <div class="carousel-wrapper" v-if="form7.list.length > 0">
            <el-carousel :interval="8000" arrow="hover" v-if="form7.list.length>0" height="100%" loop autoplay indicator-position="none">
              <el-carousel-item v-for="img in form7.list" :key="img.url">
                <el-image  :src="img.url" style="cursor: pointer;" fit="scale-down" :preview-src-list="form7.previewsrclist" class="carousel-img" ></el-image>
              </el-carousel-item>
            </el-carousel>
          </div>
          <div style="text-align: center;padding-top: 1.5rem;font-size: 1.1rem;" v-if="form7.list.length == 0" >暂无数据</div>
        </div>

        <!-- 下右4：公司LOGO 单图 -->
        <div class="board-item">
          <div class="item-title">{{form8.momTitle||'-'}}</div>
          <div class="logo-box" v-if="form8.list.length > 0">
            <el-image v-for="(item,index) in form8.list" :key="index" :src="item.url"  fit="scale-down" :preview-src-list="form8.previewsrclist" class="logo-img" ></el-image>
            <!-- <img v-for="(item,index) in form8.list" :key="index" :src="item.url" @click="handlePreview(item.url)" class="logo-img" /> -->
          </div>
          <div style="text-align: center;padding-top: 1.5rem;font-size: 1.1rem;" v-if="form8.list.length == 0" >暂无数据</div>
        </div>
      </div>
    </div>

    <!-- 图片预览弹窗 -->
    <el-dialog
    :close-on-click-modal="false"
      :visible.sync="previewVisible"
      title="图片预览"
      width="50%"
      top="4vh"
      append-to-body
    >
      <img :src="previewUrl" style="width:100%;display:block;object-fit: contain;height: auto;" />
    </el-dialog>

    <!-- PDF 预览弹窗 ✅ 新增 -->
    <el-dialog
    :close-on-click-modal="false"
      :visible.sync="pdfVisible"
      :title="pdfTitle + ' - PDF预览'"
      width="80%"
      top="20px"
      append-to-body
      class="pdf-dialog"
    >
      <div class="pdf-viewer">
        <!-- 这里后续替换成真实PDF地址 -->
        <div v-if="!pdfUrl" class="pdf-tip">
          请在配置中维护 {{pdfTitle}} 对应的PDF文件地址
        </div>
        <iframe v-else
          :src="pdfUrl"
          width="100%"
          :height="tableHeight2"
          frameborder="0"
        ></iframe>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: "QualityBoardPage",
  data() {
    return {
      URL:'',
      tableHeight:'',
      tableHeight2:'',
      header1: require('@/assets/img/header1.png'),
      bj: require('@/assets/img/bj2.jpg'),
      
      // 图片预览
      previewVisible: false,
      previewUrl: "",
      
      // PDF 预览 ✅ 新增
      pdfVisible: false,
      pdfTitle: "",
      pdfUrl: "",

       // 所有模块独立结构
      form1: { id: "", momModelSort:'1', momTitle: "", list: [],momDataState: false },
      form2: { id: "", momModelSort:'2', momTitle: "", list: [] ,momDataState: false},
      form3: { id: "", momModelSort:'3', momTitle: "", list: [] ,momDataState: false},
      form4: { id: "", momModelSort:'4', momTitle: "", list: [],momDataState: false },
      form5: { id: "", momModelSort:'5', momTitle: "", list: [],momDataState: false },
      form6: { id: "", momModelSort:'6', momTitle: "", list: [],momDataState: false },
      form7: { id: "", momModelSort:'7', momTitle: "", list: [],momDataState: false },
      form8: { id: "", momModelSort:'8', momTitle: "", list: [],momDataState: false },
    };
  },
  mounted() {
    this.URL=`http://${location.host}/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/`
    this.setRem();
    window.addEventListener('resize', this.setRem);
    
    window.onresize = () => {
      this.tableHeight = window.innerHeight - 200 + 'px'
      this.tableHeight2=window.innerHeight - 120 + 'px'
    }
  },
  created() {
    this.tableHeight = window.innerHeight - 200 + 'px'
     this.tableHeight2=window.innerHeight - 120 + 'px'
    this.getdataList()
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.setRem);
    document.documentElement.style.fontSize = '';
  },
  methods: {
    getdataList(){
      let data = {
        datalist: [],
        IsUsePagination: false,
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/zlxcllist_frm/extension/filter", data).then((res) => {
        loadingInstance.close();
        if (res.status == 200) {
         res.data.returnValue.result.forEach(item => {
          const num = item.momModelSort;
          if (num >= 1 && num <= 8) {
            this[`form${num}`].id = item.id;
            this[`form${num}`].momTitle = item.momTitle;
          }
          this.getdetail(item.id)
        });
        }
      }).catch(()=>{
        loadingInstance.close();
      })
    },
      // 查询详情数据
    getdetail(id,momModelSort){
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/zlxcllist_frm/extension/retrieve/"+id,{
      "dataChange": [],
      "variableChange": null
      }).then((res) => {
          if (res.status == 200) {
            let item=res.data.returnValue
            const num = item.momModelSort;
             if (num >= 1 && num <= 8) {
              this[`form${num}`].previewsrclist =[]
              if(item.momModelSort==7||item.momModelSort==8){
                item.dgmomglsymzljybxclmxs.forEach((items)=>{
                  items.name=items.fileName
                  items.url=this.URL+`${items.momPictureId.attachmentId}`
                  this[`form${num}`].previewsrclist.push(items.url)
                })
              }
             
              this[`form${num}`].list = item.dgmomglsymzljybxclmxs;
            }
          }
      })
    },
    setRem() {
      const width = document.documentElement.clientWidth;
      const fontSize = width / 120;
      document.documentElement.style.fontSize = fontSize + 'px';
    },
    // 图片预览
    handlePreview(url) {
      this.previewUrl = url;
      this.previewVisible = true;
    },
    // 打开PDF预览 ✅ 核心方法
    openPdf(title,item) {
      this.pdfTitle = title;
      this.pdfVisible = true;
      this.pdfUrl=item.momPictureId.attachmentId?this.URL+`${item.momPictureId.attachmentId}`:''
    },
  },
};
</script>

<style scoped>
::v-deep .el-dialog__body {
  padding:0  15px  0.9rem 15px!important;
}
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
html,body{
  overflow: hidden;
  height: 100%;
}

/* 最外层 */
.board-page {
  width: 100vw;
  height: 100vh;
  position: relative;
  overflow: hidden;
}
.userimg{
    position: absolute;
    z-index: 10;
    bottom: 3%;
    left: 3%;
    width: 9rem;
    height: 12rem;
}
.textcenter{
  cursor: pointer;
}
.textcenter:hover{
  color: var(--color);
}
/* 背景优化 */
.bg-img {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-size: cover;
  background-repeat: no-repeat;
  background-position: center;
  transform: translateZ(0);
  will-change: auto;
  z-index: 0;
}

/* 容器 */
.board-container {
  display: flex;
  flex-direction: column;
  width: 94%;
  margin: 0 auto;
  position: relative;
  z-index: 1;
  height: 100vh;
}

/* 头部 */
.header-wrapper {
  display: flex;
  align-items: center;
  justify-content: space-between;
  position: relative;
  padding-top: 25px;

}

/* 内容区 */
.board-content {
  flex: 0.92 1;
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  grid-template-rows: 1fr 1fr;
  gap: 1rem;
  overflow: hidden;
  /* background-color: #FEFDEF; */
  background-color: rgba(254, 253, 239, 0.6);
  padding: 1rem;
  border-radius: 1rem;
}

/* 左侧logo */
.logo-img1 {
  width: 11rem;
  height: 4.6rem;
  object-fit: contain;
}

/* 标题 */
.board-title {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
}
.board-title > img {
  width: 27rem;
  height: 6.2rem;
  object-fit: contain;
  display: block;
}

/* 卡片 */
.board-item {
  height: 100% !important;
  background: #fff;
  border-radius: 0.5rem;
  padding: 1rem;
  box-shadow: 0 0.15rem 0.5rem rgba(0,0,0,0.08);
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

/* 卡片标题 */
.item-title {
  font-size: 1.3rem;
  background-image: url('@/assets/img/header2.png');
  background-size: 100% 100%;
  height: 2.8rem;
  color: #FBE592;
  border-radius: 0.4rem;
  margin-bottom: 1rem;
  font-weight: bold;
  flex-shrink: 0;
  display: flex;
  justify-content: center;
  align-items: center;
}

/* 文本 */
.text-list {
  flex: 1;
  font-size: 1.1rem;
  line-height: 2;
  color: #333;
  overflow: auto;
   /* 隐藏滚动条核心代码 */
  -ms-overflow-style: none;  /* IE 和 Edge */
  scrollbar-width: none;     /* Firefox */
}
.text-listview{
  display: flex;
  justify-content: center;
}
.text-list div {
  padding-left: 0.6rem;
  text-align: left;
  transition: color 0.2s;
}


/* 轮播 */
.carousel-wrapper {
  flex: 1;
  width: 100%;
  position: relative;
}
.carousel-wrapper ::v-deep .el-carousel {
  height: 100% !important;
}
.carousel-wrapper ::v-deep .el-carousel__container {
  height: 100% !important;
}
.carousel-img {
  width: 100%;
  height: 100%;
  object-fit: contain;
  /* object-fit: cover; */
}

/* logo盒子 */
.logo-box {
  flex: 1;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  overflow: hidden;
}
.logo-img {
  width: 100%;
  height: 100%;
  border-radius: .2rem;
  object-fit: contain;
}

/* PDF 预览样式 */
.pdf-viewer {
  width: 100%;
  /* min-height: 500px; */
  display: flex;
  align-items: center;
  justify-content: center;
}
.pdf-tip {
  color: #999;
  font-size: 16px;
  padding: 40px;
  text-align: center;
}
/* 🔥 彻底撑满轮播卡片，去掉底部白边 */
::v-deep .el-carousel__item {
  display: flex;
  align-items: center;
  justify-content: center;
  background: transparent !important; /* 关键：消除白色背景 */
}

/* 🔥 确保图片卡片 100% 填满 */
::v-deep .el-upload--picture-card {
  width: 100% !important;
  height: 100% !important;
  line-height: 0 !important; /* 干掉多余间距 */
  margin: 0 !important;
}

/* 🔥 图片本身撑满 */
::v-deep .el-upload-list__item {
  width: 100% !important;
  height: 100% !important;
  padding: 0 !important;
  border: none !important;
}

/* 🔥 强制图片居中且撑满 */
::v-deep .el-upload-list__item-thumbnail {
  width: 100%;
  height: 100%;
  object-fit: cover; /* 撑满不拉伸 */
  display: block;
}
/* 👇 轮播指示器 未选中样式 */
::v-deep .el-carousel__indicator--horizontal .el-carousel__button {
  width: 10px !important;     /* 宽度 */
  height: 3px !important;     /* 高度（粗细） */
  background: #ccc !important; /* 未选中颜色 */
  border-radius: 3px !important; /* 圆角 */
}

/* 👇 轮播指示器 选中样式 */
::v-deep .el-carousel__indicator.is-active .el-carousel__button {
  width: 10px !important;     /* 选中宽度 */
  height: 3px !important;     /* 选中高度 */
  background: var(--color) !important; /* 选中颜色 */
  border-radius: 3px !important;
}
</style>