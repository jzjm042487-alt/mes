<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">

      <van-tabs v-model:active="activeName" class="fill-tabs" @change="tabChange">

        <van-tab v-for="item in tabList" :title="item.title" :name="item.name" class="fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="22">
              <div style="position: relative;" class="filter-item">
                <div class="select-mask" @click="drawerOpen(1)"></div>
                <el-input size="default" v-model="timeRange" placeholder="日期区间" prefix-icon="Calendar"
                  style="padding-bottom: 5px;">
                  <template #append><el-icon @click="loadData" style="color:#409eff ;">
                      <Search />
                    </el-icon></template>
                </el-input>
              </div>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="item.fieldConf" @click-card="cardClick" :column="2"></ListCard>

        </van-tab>
      </van-tabs>

    </main>
    <van-tabbar v-model="active" route>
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
    <!-- 弹窗等 -->
    <el-drawer v-model="drawerShow" direction="btt" class="drawer-header" size="45%">

      <van-picker-group v-if="drawerType === 1" title="日期区间" :tabs="['开始日期', '结束日期']" @confirm="drawerConfirm"
        @cancel="drawerClose" :loading="selectLoading" cancel-button-text="清空">
        <van-date-picker v-model="formData.startTime" :min-date="minDate" :formatter="formatter" @change="setEndMin" />
        <van-date-picker v-model="formData.endTime" :min-date="minDateEnd" :formatter="formatter" />
      </van-picker-group>

    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { parseTime } from "@/utils/tool";

/*✨ 1.特殊属性 */

/* *✨ 2.变量声明 */
let activeName = ref("0");
let timeRange = ref("");
// 表单
let formData = reactive<{ [x: string]: any }>({
  startTime: [],
  endTime: [],
})

let active = ref('search')
/* ✨ 弹窗 */
let drawerShow = ref(false);
let drawerType = ref(0);
let selectLoading = ref(false);
const minDate = new Date(2023, 0, 1);
const minDateEnd = ref(new Date(2023, 0, 1));
//打开弹窗选择
function drawerOpen(type: number) {
  drawerType.value = type;
  drawerShow.value = true;
}
//弹窗清空
function drawerClose() {
  switch (drawerType.value) {
    case 1:
      formData.startTime.fill('');
      formData.endTime.fill('');
      timeRange.value = "";
      loadData();
      break;
    default:
      break;
  }
  drawerShow.value = false;
}
// 弹窗确认
function drawerConfirm(e: { selectedValues: any }) {
  drawerShow.value = false;
  loadData();
}
// tab列表
let tabList = ref<any[]>([
  {
    name: "0",
    title: "切割倒角",
    fieldConf: [{
      label: '工序名称:',
      prop: 'processname',
    }, {
      label: '头数:',
      prop: 'compqty'
    }, {
      label: '部件图号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件类别:',
      prop: 'ljlb',
    },]
  }, {
    name: "1",
    title: "弯管",
    fieldConf: [{
      label: '工序名称:',
      prop: 'processname',
    }, {
      label: '弯头数:',
      prop: 'compqty'
    }, {
      label: '部件图号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件类别:',
      prop: 'ljlb',
    },]
  }, {
    name: "2",
    title: "自动焊",
    fieldConf: [{
      label: '工序名称:',
      prop: 'processname',
    }, {
      label: '屏米数:',
      prop: 'compqty'
    }, {
      label: '部件图号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件类别:',
      prop: 'ljlb',
    },]
  }, {
    name: "3",
    title: "接长",
    fieldConf: [{
      label: '工序名称:',
      prop: 'processname',
    }, {
      label: '焊口数:',
      prop: 'compqty'
    }, {
      label: '部件图号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件类别:',
      prop: 'ljlb',
    },]
  }, {
    name: "4",
    title: "水压",
    fieldConf: [{
      label: '工号:',
      prop: 'jobnumber',
    }, {
      label: '部件号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件号:',
      prop: 'componentdrawingnumber',
    }, {
      label: '数量:',
      prop: 'momcompletedquantno'
    }, {
      label: '时间:',
      prop: 'reporttime'
    },]
  }, {
    name: "5",
    title: "气割",
    fieldConf:  [{
      label: '工号:',
      prop: 'jobnumber',
    }, {
      label: '部件号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件号:',
      prop: 'componentdrawingnumber',
    }, {
      label: '数量:',
      prop: 'momcompletedquantno'
    }, {
      label: '时间:',
      prop: 'reporttime'
    },]
  }, {
    name: "6",
    title: "加工坡口",
    fieldConf:  [{
      label: '工号:',
      prop: 'jobnumber',
    }, {
      label: '部件号:',
      prop: 'partsdrawingnumber',
    }, {
      label: '零件号:',
      prop: 'componentdrawingnumber',
    }, {
      label: '数量:',
      prop: 'momcompletedquantno'
    }, {
      label: '时间:',
      prop: 'reporttime'
    },]
  },
]);
// 日期选择器格式化
const formatter = (type: string, option: any) => {
  if (type === 'year') {
    option.text += '年';
  }
  if (type === 'month') {
    option.text += '月';
  }
  if (type === 'day') {
    option.text += '日';
  }
  return option;
};

// 卡片列表
let listData = ref<any[]>([]);

/* ✨3.事件函数 */

// 查询、加载
async function loadData() {
  function toTime(date: any) {
    return parseTime(parseTime(date, '{y}-{m}-{d}'))
  }
  function addDay(date: any) {
    return parseTime(new Date(parseTime(date) as string).getTime() + 24 * 3600 * 1000 - 1000)
  }
  //将日期改为一个时间区间
  let reg = RegExp(/\d{1,}/)
  let startTime = formData.startTime.join('-');
  let endTime = formData.endTime.join('-');
  let nowDate: any = toTime(new Date());
  let nowDateEnd = addDay(nowDate);
  let query = {
    status: activeName.value,//类别
    startTime: reg.test(startTime) ? toTime(startTime) : nowDate,
    endTime: reg.test(endTime) ? addDay(endTime) : nowDateEnd,
  };
  timeRange.value = query.startTime?.substring(0, 10) + ' 到 ' + query.endTime?.substring(0, 10)
  // 使用/mock开头的是模拟接口
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/workReportRecords/getWorkReportRecords', query,)
  if (res.status === 200) {
    if (res.data === null || res.data.length === 0) {
      listData.value = [];
      return;
    }
    listData.value = res.data;
  }
}

function setEndMin() {
  minDateEnd.value = new Date(formData.startTime.join('-'))
}

/* ✨4.功能按钮函数 */

// 点击tab切换
const tabChange = (tabName: string) => {
  loadData();
}
// 点击卡片
function cardClick(obj: object, index: any) {
  console.log(`点击的数据是=>${index}：`, obj);
}
/* ✨5.默认执行函数 */
onMounted(() => {
  loadData();
})
</script>

<style scoped>
.select-mask {
  width: 85%;
}
.menu-item-title {
  height: 16px;
  line-height: 16px;
  font-size: 14px;
}

.menu-item {
  width: 100%;
  align-items: center;
  justify-content: space-around;
}
</style>