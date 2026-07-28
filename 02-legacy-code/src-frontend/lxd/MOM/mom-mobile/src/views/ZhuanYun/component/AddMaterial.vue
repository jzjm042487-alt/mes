<template>
  <el-drawer direction="btt" size="80%" title="物料(点击选择)" :close-on-click-modal="false" v-model="visible"
    :before-close="cancel" modal-class="small-modal tabs-modal">
    <template #header>
      <el-input v-model="search" placeholder="牌号、检验编码">
        <template #append>
          <span style="color:#409eff ;" class="search-btn" @click="_searchMaterial">
            <el-icon>
              <Search />
            </el-icon>查询
          </span>
        </template>
      </el-input>
    </template>

    <el-tabs v-model="activeTab" style="height: 100%;" tab-position="left" class="fill-tabs" @tab-change="tabChange">
      <el-tab-pane v-for="(val, key) in tabsData" :label="key" :name="key" class="fx-col">
        <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="cardClass"
          @click-card="cardClick" @load-data="() => { console.log('=>', val); }">
          <template #status_slot="{ row }">
            <el-tag v-if="row.momisspecialuse === '1'" type="success" effect="dark">是</el-tag>
            <el-tag v-else type="info" effect="dark">否</el-tag>
          </template>
          <template #default="{ row }">
            <el-row class="el-descriptions">
              <el-col :span="10" class="card-col">
                <div v-if="row.momisspecialuse === '1'" style="padding: 0 0.04rem 0.09rem 0.1rem;text-align: left;">
                  <span class="van-field__label">工号:</span>
                  <span style="word-break: break-all;">{{ row.momjobnumber }}</span>
                </div>
              </el-col>
              <el-col :span="14" class="card-col">
                <div v-if="row.momisspecialuse === '1'" style="padding: 0 0.04rem 0.09rem 0.1rem;text-align: left;">
                  <span class="van-field__label">部件号:</span>
                  <span style="word-break: break-all;">{{ row.momcomponentdrawing }}</span>
                </div>
              </el-col>
            </el-row>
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
import { deepClone } from "@/utils/tool";
import { $get, } from "@/utils/request";
import { ElMessage } from "element-plus";

const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'submit', arr: Array<any>): void,
}>();

/* ✨ 变量 */

let visible = ref(false);
let activeTab = ref('');
let houseid = ref('');//仓库id
let search = ref('');

let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
const tabsData = ref<{ [x: string]: any[] }>({});
// 卡片字段
let fieldConf = [{
  label: "名称:",
  prop: "mommaterialname",
}, {
  label: "牌号:",
  prop: "momweldingmaterialgrade",
}, {
  label: "规格:",
  prop: "momspecifications",
}, {
  label: "单位:",
  prop: "momunit",
  },
//   {
//   prop: "momreservoirareaname",
//   label: "库区:",
// }, {
//   prop: "momgoodsallocation",
//   label: "货位:",
//   },  {
//   label: "检验编码:",
//   prop: "mominspectioncode",
//   span: 14,
// }, {
//   prop: "mombakingcount",
//   label: "烘焙次数:",
//   span: 10,
// }, {
//   label: "有效期:",
//   prop: "momperiodvalidity",
//   format: (val: string) => val.substring(0, 10)
// }, {
//   prop: "momisspecialuse",
//   label: "是否专用:",
//   slot: "status_slot"
//   },
  {
  label: "实物库存:",
  prop: "momphysicallnventory",
}, {
  prop: "momquantity",
  label: "数量:",
  type: "number",
}, ]

const cardClass = (row: any) => {
  if (row.check) {
    return 'green not-mg';
  } else {
    return 'not-mg';
  }
}
/* ✨ 函数 */

// 初始化
function initData(houseId: string, select: any[]/*父组件改变了选中状态*/) {
  if (houseid.value !== houseId) {
    reset();
    $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getOutBoundDataApp`, { id: houseId }).then((res) => {
      if (Object.keys(res.data).length === 0) {
        ElMessage.warning('此仓库暂无物料！');
        return;
      } else if (res.status == 200) {
        let str = Object.keys(res.data)[0];
        tabsData.value = res.data;
        activeTab.value = str;
        listData.value = tabsData.value[str];
        visible.value = true;
        houseid.value = houseId;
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
  for (const key in tabsData.value) {
    if (Object.prototype.hasOwnProperty.call(tabsData.value, key)) {
      data = Array.prototype.concat(data, tabsData.value[key]);
    }
  }
  data.forEach(item => {
    if (item.check) {
      arr.push(deepClone(item))
    }
  });
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  emit("submit", arr);
  visible.value = false;
}

// 筛选物料
function _searchMaterial() {
  $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getOutBoundDataApp`, { id: houseid.value, query: search.value }).then((res) => {
    if (res.status == 200) {
      let str = Object.keys(res.data)[0];
      tabsData.value = res.data;
      activeTab.value = str;
      listData.value = tabsData.value[str];
      visible.value = true;
    } else {
      ElMessage.error('物料信息获取失败！')
    }
  })
}

// 切换tab
function tabChange(name: string) {
  listData.value = tabsData.value[name];
}

//点击卡片
function cardClick(row: any, i?: number) {
  if (typeof i === 'number') {
    row.check = true;
  } else {
    row.check = !row.check;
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