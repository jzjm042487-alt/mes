<template>
  <el-drawer direction="btt" size="80%" title="物料(点击选择)" :close-on-click-modal="false" v-model="visible"
    :before-close="cancel" modal-class="small-modal tabs-modal">
    <template #header>
      <el-input v-model="search" placeholder="请输入牌号或规格" @input="_searchMaterial">
      </el-input>
    </template>

    <el-tabs v-model="activeTab" style="height: 100%;" tab-position="left" class="fill-tabs" @tab-change="tabChange">
      <el-tab-pane v-for="(val, key) in tabsData" :label="key" :name="key" class="fx-col">
        <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="cardClass"
          @click-card="cardClick" @load-data="() => { console.log('=>', val); }">
          <template #default="{ row, index }">
            <div v-if="row.alternativeList" @click.stop="expendClick(row, index)" class="expend-card">
              展开<el-icon :size="16" style="transition: 0.5s ease;" :class="{ 'rotate-anima': row.expend }">
                <CaretTop />
              </el-icon>
            </div>
          </template>
        </FormCard>
      </el-tab-pane>
    </el-tabs>

    <!-- 底部按钮 -->
    <template #footer>
      <el-row justify="space-around" class="btn-group" style="width: 100%;">
        <el-button type="primary" style="width: 90%;" @click="submit" round>
          确 认
        </el-button>
      </el-row>
    </template>

  </el-drawer>
</template>
<script lang="ts" setup>
import { ref, onMounted } from "vue";
import FormCard from "@/components/FormCard.vue";
import { $post, } from "@/utils/request";
import { ElMessage } from "element-plus";
import { deepClone } from "@/utils/tool";

const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'submit', arr: Array<any>): void,
}>();

/* ✨ 变量 */

let visible = ref(false);
let activeTab = ref('');
let houseid = '';//仓库id
let jobno = '';//工号
let partno = '';//部件号
let search = ref('');//搜索

let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
const tabsData = ref<{ [x: string]: any[] }>({});
// 卡片字段
let fieldConf = [{
  label: "物料名称:",
  prop: "mommaterialname",
  span: 12,
}, {
  label: "牌号:",
  prop: "momweldingmaterialgrade",
  span: 12,
}, {
  label: "规格:",
  prop: "momspecifications",
  span: 12,
}, {
  label: "单位:",
  prop: "momunit",
  span: 12,
}, {
  label: "可用库存:",
  prop: "momavailablestock",
  span: 12,
}, {
  label: "重量:",
  prop: "momquantity",
  type: 'number',
  span: 12,
},]

const cardClass = (row: any) => {
  if (row.check) {
    return 'green not-mg';
  } else if (row.alternativeList === undefined) {
    return 'warning not-mg';
  } else {
    return 'not-mg';
  }
}
/* ✨ 函数 */

// 初始化
function initData(houseId: string, momjobnumber: string, momcomponentdrawing: string, select: any[]/*父组件改变了选中状态*/) {
  if (houseid !== houseId || jobno !== momjobnumber || partno !== momcomponentdrawing) {
    jobno = momjobnumber;
    partno = momcomponentdrawing;
    reset();
    $post(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/materialSelect`, {
      houseId,
      query: null,
      momJobNumber: jobno,
      momComponentDrawing: partno,
    }).then((res) => {
      houseid = houseId;
      if (Object.keys(res.data).length === 0) {
        ElMessage.warning('暂无物料！');
        return;
      } else if (res.status == 200) {
        let str = Object.keys(res.data)[0];
        tabsData.value = res.data;
        activeTab.value = str;
        listData.value = tabsData.value[str];
        visible.value = true;
      } else {
        ElMessage.error('物料信息获取失败！')
      }
    })
  } else {
    let idobj: { [id: string]: boolean } = {};
    select.forEach(element => {
      if (element.check === false) {
        idobj[element.id] = true;//这个id需要改变状态
      }
    });
    // 改变选中状态
    for (const key in tabsData.value) {
      if (Object.prototype.hasOwnProperty.call(tabsData.value, key)) {
        const list = tabsData.value[key];
        list.forEach(item => {
          if (idobj[item.id]) {
            item.check = false;
          }
        });
      }
    }
    visible.value = true;
  }
}

// 取消
function cancel() {
  visible.value = false;
}

// 提交
function submit() {
  let data: any[] = [];
  let arr: any[] = [];
  // let flag = false;//是否同一牌号
  // let onlycode: string = '';// 牌号
  for (const key in tabsData.value) {
    if (Object.prototype.hasOwnProperty.call(tabsData.value, key)) {
      data = Array.prototype.concat(data, tabsData.value[key]);
    }
  }
  data.some(item => { 
    if (item.check) {
      arr.push(deepClone(item))
    }
  });
  // flag = data.some(item => {
  //   if (item.check) {
  //     if (onlycode === '') {
  //       onlycode = item.momweldingmaterialgrade;
  //     } else if (item.momweldingmaterialgrade !== onlycode) {
  //       return true;
  //     }
  //     arr.push(deepClone(item))
  //   }
  // });
  // if (flag) {
  //   ElMessage.warning("只能选择同种牌号的物料");
  //   return;
  // }
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  emit("submit", arr);
  visible.value = false;
}

// 筛选物料
function _searchMaterial(val:string) {
  const str = val.trim().toUpperCase()
  listData.value = tabsData.value[activeTab.value].filter(item =>
    (item.momweldingmaterialgrade!== null && item.momweldingmaterialgrade.toUpperCase().includes(str)) || (item.momspecifications!== null && item.momspecifications.toUpperCase().includes(str))
  );
}

// 切换tab
function tabChange(name: string) {
  const val = search.value.trim().toUpperCase();
  if (val === '') {
    listData.value = tabsData.value[name];
  } else {
    listData.value = tabsData.value[name]?.filter(item => item.momweldingmaterialgrade.includes(val)||item.momspecifications.includes(val));
  }
}

//点击卡片
function cardClick(row: any, i?: number) {
  if (typeof i === 'number') {
    row.check = true;
  } else {
    row.check = !row.check;
  }
}
//点击展开
function expendClick(row: any, index: number) {
  row.expend = !row.expend;
  if (row.expend) {
    let data: any[] = row.alternativeList;
    listData.value.splice(index + 1, 0, ...data);
  } else {
    listData.value.splice(index + 1, row.alternativeList.length);
  }
}

/* ✨ 默认执行 */

//重置
function reset() {
  tabsData.value = {};
  listData.value = [];
}

onMounted(() => {
  tabChange(activeTab.value);
})

defineExpose({
  initData,
})
</script>

<style scoped>
.btn-group {
  padding-top: 20px;
}

.expend-card {
  background-color: #cfcfcf;
}

.rotate-anima {
  transform: rotate(180deg);
  color: #f90;
}
</style>