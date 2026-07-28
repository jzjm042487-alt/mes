<template>
    <div class="web-body-bg" style="width: 100%;">
      <div >
        <div class="head404">
          <el-input class="ip" maxlength="10" v-model="menu_title" clearable placeholder="输入菜单名称搜索"></el-input>
        </div>
        <div class="contain">
          
          <el-menu class="el-menu-vertical-demo" :router="true" :collapse="collapse">
            <el-menu-item v-for="(item,index) in routes" :index="item.path" :key="index">
             <div style="display: flex;align-items: center;justify-content: space-between;width: 100%;">
                  <span>{{ item.props.title }}</span>
                  <div> <el-icon> <el-icon-arrow-right /></el-icon></div>
             </div>
            </el-menu-item>
            <div v-if="routes.length==0" style="text-align: center;padding: 200px 0">暂无名称为"{{menu_title}}"的菜单</div>
          </el-menu>
        </div>
      </div>
  
    </div>
  </template>
  <script>
  //import {  } from '@components/';
  import Router from "@/router";
  import * as ElementPlusIconsVue from '@element-plus/icons-vue'

  export default {
    components: {},
    /*  ✨数据================ */
    props: {},
    data () {
      return {
        collapse: false,
        itemList:[],
        menu_title:'',
      }
    },
    /*  ✨函数================ */
    methods: {
     
    },
    computed: {
      routes() {
        return this.itemList.filter(item =>
          item.props.title.toLowerCase().includes(this.menu_title.toLowerCase())
        );
      }
    },
    /*  ✨周期================ */
    created () { },
    mounted () {
        let routeslist=[]
      Router.options.routes.forEach((item) => {
          if(item.show==true){
            routeslist.push(item)
          }
      });
      this.itemList=routeslist
    },
    destroy () { }
  }
  </script>
  <style  scoped>
  body{
    background-color: #f2f6fc;
  }
   .ip /deep/.el-input__inner{
          font-size: 20px;
          font-weight: 600;
          height: 40px;
          line-height: 40px;
      }
  .web-body-bg{
    width: 100%;
    /* min-width: 768px; */
    height: 100vh;
    background-color: #fff;
  }
  .testPage {
    font-size: 20px;
    height: 100vh;
    background-color: #f2f6fc;
    color: #a0cfff;
    display: flex;
    flex-direction: column;
    justify-content: center;
  
    .head404 {
      padding: 10px 0;
      display: flex;
      align-items: center;
      >.ysbt {
        font-size: 50px;
        text-align: center;
        padding-left: 0;
        font-family: 'SourceHanSansCN-Bold';
      }
    }
   
    .el-menu-item {
      border-bottom: 1px solid #e4e7ed;
      display: flex;
      align-items: center;
    }
  
    .contain {
      width: 100%;
      height: 100vh;
      overflow: hidden;
      margin: 0 auto;
      border: 1px solid #999;
      border-radius: 2px;
      display: flex;
      justify-content: left;
    }
  
    .el-menu-vertical-demo {
      width: 300px;
      overflow: auto
    }
  }
  </style>