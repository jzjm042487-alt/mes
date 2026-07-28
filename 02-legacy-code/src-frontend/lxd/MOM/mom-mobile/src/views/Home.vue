<template>
  <el-menu class="el-menu-vertical-demo" v-if="show">
    <div class="menu-category" v-for="(bar, key) in haveMenu" :key="key">
      <p class="menu-row-title">{{ key }}</p>
      <el-divider style="margin: 0;"></el-divider>
      <el-row>
        <el-col :span="6" v-for="item in bar">
          <el-menu-item :index="item.path" style="padding: 0;margin-top: 10px;"
            @click="goOutside(item)">
              <van-badge :content="item.msg as any" style="height: 100%;width: 100%;">
                <div class="fx-col menu-item" style="height: 100%;">
                  <span class="icon iconfont " v-if="item.meta.icon" :class="item.meta.icon" :style="{'color':Theme.__primary}"></span>
                  <span class="icon iconfont icon-renwu" :color="Theme.__primary" v-else></span>
                  <span class="menu-item-title" :class="{'min-title':item.meta.title.length > 7}">{{ item.meta.title }}</span>
                </div>
              </van-badge>
          </el-menu-item>
        </el-col>
      </el-row>
    </div>
    <p v-if="empty" class="empty" style="font-size: 14px;">当前没有任何菜单权限，请联系管理员添加权限。</p>
  </el-menu>
  <van-tabbar v-model="active" v-show="show" route>
    <van-tabbar-item to="/" name="home">
      <div class="fx-col menu-item" style="height: 100%;">
        <el-icon size="0.25rem">
          <HomeFilled />
        </el-icon>
        <span class="menu-item-title">生产管理</span>
      </div>
    </van-tabbar-item>
    <van-tabbar-item to="/reportrecords" name="search">
      <div class="fx-col menu-item" style="height: 100%;">
        <el-icon size="0.25rem">
          <Tickets />
        </el-icon>
        <span class="menu-item-title">报工记录</span>
      </div>
    </van-tabbar-item>
    <van-tabbar-item to="/user" name="user">
      <div class="fx-col menu-item" style="height: 100%;">
        <el-icon size="0.25rem">
          <Avatar />
        </el-icon>
        <span class="menu-item-title">个人中心</span>
      </div>
    </van-tabbar-item>
  </van-tabbar>
</template>
<script lang="ts" setup>
import router, { routesMobile } from "@/router/index";
import cache from "@/utils/cache";
import { Theme } from "@/utils/tool";
import {  getPermis } from "@/api";
import { ElLoading, LoadingParentElement } from "element-plus";
import { onBeforeUnmount } from "vue";
import { ref, onMounted } from "vue";
import { ComponentPublicInstance, ComponentOptionsBase, Ref } from "vue";
import { $get } from "@/utils/request";

interface Menu {
  path: string,
  redirect?: any,
  msg?: number,
  meta: { permissions?: string, title: string, icon?: string, bar?: string, index?: number }
}
interface menuType {
  id: string,
  name: string,
  code: string,
  menuPath: string,
  index?: number
}

let havePermis = ref<{ [x: string]: menuType }>({});//后台拥有的菜单
let haveMenu = ref<{ [x: string]: Menu[] }>({});//拥有的移动菜单路由
let keyArr: {[code:string]:any} = {}; // 菜单code和菜单对象
let active = ref("home");
const empty = ref(true);// 是否显示无权限文本
let RefreshTimer: any = null;
let show = ref(false);// 默认隐藏防止出现缩放
let loadingInstance: { close: any; setText?: (text: string) => void; removeElLoadingChild?: () => void; handleAfterLeave?: () => void; vm?: ComponentPublicInstance<{}, {}, {}, {}, {}, {}, {}, {}, false, ComponentOptionsBase<any, any, any, any, any, any, any, any, any, {}, {}, string, {}>, {}, {}>; $el?: HTMLElement; originalPosition?: Ref<string>; originalOverflow?: Ref<string>; visible?: Ref<boolean>; parent?: Ref<LoadingParentElement>; background?: Ref<string>; svg?: Ref<string>; svgViewBox?: Ref<string>; spinner?: Ref<string | boolean>; text?: Ref<string>; fullscreen?: Ref<boolean>; lock?: Ref<boolean>; customClass?: Ref<string>; target?: Ref<HTMLElement>; beforeClose?: Ref<(() => boolean) | undefined> | undefined; closed?: Ref<(() => void) | undefined> | undefined; } | null = null;

/* ✨ 函数 */

// 菜单跳转
function goOutside( item:any ) {
  const { path: url, redirect } = item;
  if (item.msg&&item.meta.permissions) {
    $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updateMenuQty/${item.meta.permissions}`, {},false)
  }
  if (redirect) {//同源下其它人开发的页面
    if(redirect.origin){
      window.location.href = redirect.origin+url;
    }else
    if (/index\.html/g.test(url)) { //有路由参数的
      window.location.href = url;
    } else {
      window.location.href = `${url}/index.html#/`
    }
    show.value = false;
    loadingInstance = ElLoading.service({ text: '加载中...' });
  } else {//本项目页面
    router.push({ path: url });
  }
}

// 获取菜单
async function getRoute() {
  getPermis().then((res) => {
    res.map((item,i) => {
      havePermis.value[item.code] = item;
    })
    haveMenu.value = {};
    setRoute();
  })
}
// 设置菜单
async function setRoute() {
  routesMobile.forEach((item) => {
    if (item.meta.permissions && Object.prototype.hasOwnProperty.call(havePermis.value, item.meta.permissions)) {
      let { name : key  }= havePermis.value[item.meta.permissions];
      if (key.includes('-')) {
        let arr = key.split('-');
        item.meta.bar = arr[0];
        item.meta.title = arr[1];
      } else {
        item.meta.bar = '其他';
        item.meta.title = key;
      }
      haveMenu.value[item.meta.bar] = haveMenu.value[item.meta.bar] || [];
      haveMenu.value[item.meta.bar].push(item);
      keyArr[item.meta.permissions] = item;
    }
  });
  // 排序
  Object.keys(haveMenu.value).forEach((key) => {
    haveMenu.value[key].sort((a, b) => (a.meta.index||0) - (b.meta.index||0));
  });
  empty.value = Object.keys(haveMenu.value).length === 0;
  if (import.meta.env.MODE === 'production') {
    await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/selectMenuQty').then((res) => {
      res.data.forEach((item:any) => {
        if(keyArr[item.mommenuid]){
          keyArr[item.mommenuid].msg = item.momqty;
        }
      })
    })
  }
  loadingInstance&&loadingInstance.close();
  show.value = true;
}

/* ✨ 默认执行函数 */
onMounted(() => {
  getRoute();
  RefreshTimer = setInterval(() => {
    const size = cache.session.get("baseSize");
    if (size && document.documentElement.style.fontSize !== size) {
      // window.location.reload();

      // 当前页面宽度相对于 750 宽的缩放比例，可根据自己需要修改。
      const scale = document.documentElement.clientWidth / 390;
      // 设置页面根节点字体大小
      document.documentElement.style.fontSize =
        100 * Math.min(scale, 2) + 'px';
      cache.session.set("baseSize", document.documentElement.style.fontSize);
      getRoute();
    }
  }, 400)
})
onBeforeUnmount(() => {
  clearInterval(RefreshTimer);
})
</script>

<style scoped>
.el-menu-vertical-demo {
  height: 100%;
  overflow: scroll;
  padding-bottom: 100px;
}

.menu-row-title {
  font-size: 16px;
  text-align: left;
  padding: 15px 0 5px 20px;
  margin: 0;
  font-weight: bold;
}

.menu-item-title {
  height: 16px;
  line-height: 16px;
  font-size: 14px;
}

.min-title{
  font-size: 12px;
}

.menu-item {
  width: 100%;
  align-items: center;
  justify-content: space-around;
}

.empty {
  display: block;
  color: #969799;
  line-height: 50px;
}
</style>