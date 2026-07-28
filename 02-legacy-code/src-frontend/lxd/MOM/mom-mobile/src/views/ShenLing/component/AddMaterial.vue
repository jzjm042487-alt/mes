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

    <!-- 检验编号选择弹窗 -->
    <van-popup v-model:show="showInspectionPicker" position="bottom" round>
      <van-picker
        :columns="inspectionOptions"
        @confirm="onInspectionConfirm"
        @cancel="showInspectionPicker = false"
      />
    </van-popup>

  </el-drawer>
</template>
<script lang="ts" setup>
import { ref, onMounted, computed, nextTick } from "vue";
import FormCard from "@/components/FormCard.vue";
import { deepClone } from "@/utils/tool";
import { $post, $get } from "@/utils/request";
import { ElMessage } from "element-plus";
import { useUserStore } from "@/stores/user";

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

// 检验编号弹窗相关
let showInspectionPicker = ref(false);
let inspectionOptions = ref<any[]>([]);
let currentRow = ref<any>(null);

const userStore = useUserStore();
const showInspectionCode = computed(() => {
  return userStore.factoryList.some(f => f.momFactoryShortName === '104');
});

// 卡片字段
interface FieldConfItem {
  label: string;
  prop: string;
  span: number;
  type?: string;
  read?: boolean;
}

const fieldConf = computed((): FieldConfItem[] => {
  const baseFields: FieldConfItem[] = [{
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
  }];

  if (showInspectionCode.value) {
    baseFields.splice(6, 0, {
      label: "检验编号:",
      prop: "mominspectioncode",
      type: 'select',
      read: true,
      span: 12,
    });
  }

  return baseFields;
});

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
function initData(init_data:any) {
  const { houseId, momjobnumber, momcomponentdrawing, select/*父组件改变了选中状态*/, weldname, momwarehousename , weldingFillerMetalType} = init_data;
  if (houseid !== houseId || jobno !== momjobnumber || partno !== momcomponentdrawing) {
    jobno = momjobnumber;
    partno = momcomponentdrawing;
    reset();
    $post(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/materialSelect`, {
      houseId,
      query: weldname,
      momJobNumber: jobno,
      momComponentDrawing: partno,
      momWarehouse:momwarehousename,
    }).then((res) => {
      nextTick(() => {
        search.value = weldingFillerMetalType;
        if (weldingFillerMetalType !== "") {
          _searchMaterial(search.value);
        }
      })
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
    select.forEach((element: { check: boolean; id: string | number; }) => {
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
      const checkList = tabsData.value[key].filter(item => item.check);
      if (checkList.length !== 0) {
        data = Array.prototype.concat(data, checkList);
      }
    }
  }
  arr = data.map(item => deepClone(item));
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  emit("submit", arr);
  visible.value = false;
}

// 筛选物料
function _searchMaterial(val: string) {
  if (val === "") {
    listData.value = tabsData.value[activeTab.value];
    return;
  }
  // 先直接把没有牌号和规格的过滤掉
  let list = tabsData.value[activeTab.value].filter(item => item.momweldingmaterialgrade && item.momspecifications);
  // 如果是逗号隔开的，就分割成数组
  let types = val.includes(',') ? val.split(',') : [val];
  // 转换为大写并去除空格
  const searchTerms = types.map(t => t.trim().toUpperCase());
  // 或关系：只需要满足其中一个过滤值就保留
  listData.value = list.filter(item => {
    const grade = item.momweldingmaterialgrade.toUpperCase();
    const specs = item.momspecifications.toUpperCase();
    return searchTerms.some(term => grade.includes(term) || specs.includes(term));
  });
}

// 切换tab
function tabChange(name: string) {
  _searchMaterial(search.value);
}

//点击卡片
function cardClick(row: any, i?: number, prop?: string) {
  console.log(prop);
  if (prop === 'mominspectioncode') {
    openInspectionPicker(row);
  } else if (typeof i === 'number') {
    row.check = true;
  } else {
    row.check = !row.check;
  }
}

// 打开检验编号选择弹窗
async function openInspectionPicker(row: any) {
  currentRow.value = row;
  const grade = row.momweldingmaterialgrade;
  const specification = row.momspecifications;

  if (!grade || !specification) {
    ElMessage.warning('牌号和规格不能为空');
    return;
  }

  try {
    const res: any = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryInspectionCode', {
      grade,
      specification,
    });

    if (res.data && res.data.length > 0) {
      inspectionOptions.value = res.data.map((item: any) => ({
        text: item.momInspectionCode,
        value: item.momInspectionCode,
      }));
      showInspectionPicker.value = true;
    } else {
      ElMessage.warning('暂无检验编号');
    }
  } catch (error) {
    console.error('查询检验编号失败:', error);
    ElMessage.error('查询检验编号失败');
  }
}

// 确认选择检验编号
function onInspectionConfirm({ selectedOptions }: any) {
  if (currentRow.value && selectedOptions && selectedOptions.length > 0) {
    currentRow.value.mominspectioncode = selectedOptions[0].text;
  }
  showInspectionPicker.value = false;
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