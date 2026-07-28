<template>
  <el-dialog v-model="visible" title="自动焊-拼屏" :append-to-body="false" width="92%" top="3vh" :before-close="closeTip"
    :close-on-click-modal="false">
    <div class="edit-table fx-col">
      <el-divider style="margin: 0;"></el-divider>
      <!-- 表头功能栏 -->
      <el-form :model="formData" inline style="text-align: left;">
        <el-form-item label="工作号：">
          <span>{{ formData.momjobnumber }}</span>
        </el-form-item>
        <el-form-item label="部件图号：">
          <span>{{ formData.mompartsdrawingnumber }}</span>
        </el-form-item>
        <el-form-item label="管屏图号：">
          <span>{{ formData.momcomponentdrawingno }}</span>
        </el-form-item>
        <el-form-item label="批次号：">
          <span>{{ formData.batchno }}</span>
        </el-form-item>
        <el-form-item label="拼法：">
          <span>{{ formData.momsplicingscreenform }}</span>
        </el-form-item>
        <el-form-item label="拼屏组：">
          <span>{{ formData.momsplicingscreengroup }}</span>
        </el-form-item>
      </el-form>
      <div class="table-header fx-b-c" style="padding-left: 0;">
        <el-divider content-position="left" style="margin-right:16px;">
          <div class="fx" style="align-items: baseline;width:100%;">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <h4>拼屏信息</h4>
          </div>
        </el-divider>
        <div class="fx fx-group">
          <el-button type="success" @click="overPlan" size="small">完 工</el-button>
          <el-button type="primary" @click="submit" size="small" style="color: #fff;" :color="__primary">报 工</el-button>
        </div>
      </div>

      <!-- 拼接 人员选择 -->
      <el-row class="out-border form-contain fx-fill">
        <el-col :span="18" class="fx-col form-containL">
          <!-- 屏 -->
          <el-checkbox-group v-model="pingData" class="fx ping-contain" ref="DRAGDOM" @change="pingChange">
            <el-checkbox v-for="item in pingOpt" :label="item" :class="{ 'not-margin': pingIds.includes(item.id) }"
              class="have-margin" v-show="item.show">
              <div class="fx ping-box">
                <div class="ping-item fx fx-col fx-around" v-if="item.children" :class="{ 'ping-bin': item.children }">
                  <div><b class="ping-bold" v-for="copy in item.children">{{ copy.tubenum }}</b></div>
                  <div>长度:{{ item.children[0].tubelength }}</div>
                  <div>序号:{{ item.children[0].sequence }}</div>
                </div>
                <div v-else class="ping-item fx fx-col fx-around">
                  <b class="ping-bold">{{ item.tubenum }}</b>
                  <div>长度:{{ item.tubelength }}</div>
                  <div>序号:{{ item.sequence }}</div>
                </div>
              </div>
            </el-checkbox>
          </el-checkbox-group>
          <!-- 图 -->
          <div class=" img-box fx-c-c fx-col">
            <img :src="ImageSrc" alt="焊接简图（暂无）" decoding="async" loading="lazy" class="img">
            <span :style="{ 'top': ImagePositon.len.y, 'left': ImagePositon.len.x }" class="img-mark">{{
              formData.momflatsteellength
            }}</span>
            <span :style="{ 'top': ImagePositon.p1.y, 'left': ImagePositon.p1.x }" class="img-mark">{{
              formData.momflatsteelposition1
            }}</span>
            <span :style="{ 'top': ImagePositon.p2.y, 'left': ImagePositon.p2.x }" class="img-mark">{{
              formData.momflatsteelposition2
            }}</span>
          </div>
        </el-col>
        <el-col :span="6" class="form-containR">
          <el-table :data="userData" style="height: 100%;overflow: auto;" border :header-cell-style="{
            'backgroundColor': '#F4F4F4',
            'color': 'rgba(0, 0, 0, .75)',
            'font-weight': '600',
            'font-size': '14px',
            'text-align': 'center'
          }">
            <el-table-column label="班组" prop="sysOrgName" align="center"></el-table-column>
            <el-table-column label="姓名" prop="name" align="center"></el-table-column>
          </el-table>
        </el-col>
      </el-row>

      <!-- 表格主体 -->
      <el-divider content-position="left" style="margin-right: 16px;">
        <div class="fx" style="align-items: baseline;width:100%;">
          <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
          <h4>报工记录</h4>
        </div>
      </el-divider>
      <div class="table-box">
        <VTable :columns="(Columns as any)" :table-data="tableData">
          <template #action="{ row }">
            <el-button type="warning" plain @click="backPlan(row)" size="small">撤回</el-button>
          </template>
        </VTable>
      </div>
    </div>

    <template #footer>
      <div class="fx-e-c ">
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { $get, $post } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
import { Theme, deepClone } from "@/utils/tool";
import { getImage } from '@/api';
const { __primary } = Theme;//主题默认色

/* ✨ 1.特殊属性 */
const DRAGDOM = ref();// 拖拽对象
const emit = defineEmits<{
  (event: 'refresh'): void,
}>()
const props = defineProps({
  userData: { type: Array<any>, required: true },
})

// 配置
const Columns = [/* 字段 */
  {
    label: "报工人",
    prop: "reportworker",
  }, {
    label: "班组",
    prop: "reportteam",
  }, {
    label: "报工时间",
    prop: "reporttime",
    width: 100,
  }, {
    label: "拼法",
    prop: "spellings",
  },
  {
    label: "操作",
    prop: "-",
    slot: 'action',
    fixed: "right",
    width: 'auto'
  },
]
/* ✨ 2.变量声明 */
// 弹窗
let visible = ref(false);

// 表单
let formData = reactive({
  id: "",
  momjobnumber: "",
  mompartsdrawingnumber: "",
  momcomponentdrawingno: "",//管屏图号
  momsplicingscreenform: "",//拼法
  batchno: "",//批次号
  momsplicingscreengroup: "",//拼屏组
  specifications: "",//材质
  momsketchno: "",// 简图编号
  momflatsteelposition1: "",// 扁钢位置1
  momflatsteelposition2: "",// 扁钢位置2
  momflatsteellength: "",// 扁钢长度
  momdatumterminal: "",// 基准端
});
// 表格
let tableData = ref<any[]>([]);

const ImageSrc = ref("");//简图url
const ImagePositon = computed(() => {
  let opt;
  switch (true) {
    case formData.momsketchno&&formData.momsketchno.includes("XGP"):
      opt = {
        len: { y: "10%", x: "50%" },
        p1: { y: "60%", x: "22%" },
        p2: { y: "60%", x: "72%" },
      }
      break;

    default:
      opt = {
        len: { y: "28%", x: "38%" },
        p1: { y: "34%", x: "17%" },
        p2: { y: "34%", x: "77%" },
      }
      break;
  }
  return opt;
})


// 屏选择列表
interface pingType {
  id: string, tubenum: string, tubelength: number, sequence: string, index: number,
  compids: string, children: any[], show: boolean
}
const pingData = ref<pingType[]>([]); // 选中得屏
const pingIds = ref<string[]>([]); // 选中的屏id
const pingNum = ref<number>(0); // 选中的屏个数
/* id 零件订单id tubenum 管子根数 sequence 顺序号  isgroupscreen 是否组屏 index 初始顺序号 compids 拼接后得id */
const pingOpt = ref<pingType[]>([]);// 屏数据

/* ✨ 4.功能按钮函数 */

// 初始化
function init(row: any) {
  let ImageCode = null; //简图编号
  $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/getSpellingData`, row)
    .then((response) => {
      pingIds.value = [];
      pingData.value = [];
      pingOpt.value = [];
      pingNum.value = 0;
      let keyObj: { [id: string]: { i: number, data: any[] } } = {};
      let arr: pingType[];
      arr = response.smallScreenTypes.map((item: any, index: number) => {
        item.index = index;
        item.show = true; // false时拼到其他屏，并隐藏当前屏
        if (item.compids) {
          keyObj[item.compids] = keyObj[item.compids] || { i: index, data: [] }; // 取出要拼接的屏
          if (keyObj[item.compids].i !== index) {
            item.show = false; // 拼到其他屏，并隐藏当前屏
          }
          keyObj[item.compids].data.push(item);
        }
        return item
      });

      for (const id in keyObj) {
        if (Object.prototype.hasOwnProperty.call(keyObj, id)) {
          const { i, data } = keyObj[id]
          arr[i]['children'] = deepClone(data);
        }
      }

      arr.map((item) => {
        if (item.children) {
          pingOpt.value.unshift(item);
        } else {
          pingOpt.value.push(item);
        }
      })

      
      Object.assign(formData, row);
      Object.assign(formData, response.diagrams);
      getLog();
      visible.value = true;
      
      // 加载简图
      ImageCode = response.diagrams.momsketchno;
      if (ImageCode === null || ImageSrc.value !== "") {
        return Promise.resolve(ImageSrc.value);
      } else {
        return getImage(ImageCode);
      }
    })
    .then((res: string) => {
      ImageSrc.value = res;
    })
}
// 保存
function submit() {
  let msg = "";
  if (pingNum.value < 2) {
    msg += "请至少选择两个屏；";
  }
  if (props.userData.length === 0) {
    msg += "请选择人员；";
  }
  if (msg) {
    return ElNotification.warning(msg);
  }
  let query = {
    smallScreenTypes: pingOpt.value.filter((item) => pingIds.value.includes(item.id)).sort((a, b) => a.index - b.index),
    userIds: props.userData.map((item) => item.id),
    detail: formData,
  };
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/saveData", query).then((res) => {
    init(formData);
    ElNotification.success("报工成功");
  })
}
// 获取记录
function getLog() {
  $get(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/getBGData/${formData.id}`, {}).then((res) => {
    tableData.value = res.data;
  })
}
// 撤回计划
function backPlan(row: any) {
  row.specifications = formData.specifications;
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/Quash", row).then((res) => {
    init(formData);
    ElNotification.success("撤回成功");
  })
}
// 完工
function overPlan() {
  ElMessageBox.confirm('完工后将无法报工，是否确认？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      $get(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/Completion/${formData.id}`).then((res) => {
        ElNotification.success("修改成功");
        reset();
      })
    }).catch(() => { })
}

/* ✨ 3.事件函数 */
// 选择屏
function pingChange(data: pingType[]) {
  pingNum.value = data.length;
  pingIds.value = [];
  data.forEach((item: pingType) => {
    pingIds.value.push(item.id);
    if (item.children) {
      item.children.forEach((item: any) => {
        pingIds.value.push(item.id);
      })
    }
  });
}
/* ✨ 5.默认执行函数 */

// 关闭提示
function closeTip(done: Function) {
  reset();
}
// 重置清空
function reset() {
  ImageSrc.value = "";
  tableData.value = [];
  pingData.value = [];
  pingIds.value = [];
  visible.value = false;
  emit('refresh');
}

defineExpose({
  init,
})
</script>
<style scoped lang="scss">
.edit-table {
  min-height: 80vh;
  height: fit-content;

  .form-contain {
    margin: 0 14px 20px 14px;
    border-radius: 10px;

    .form-containL {
      height: 100%;
      display: grid;
      grid-template-columns: 1fr;
      grid-template-rows: 1fr 2fr;

      .ping-contain {
        width: 100%;
        padding: 10px;
        padding-bottom: 17px;
        height: 100%;
        overflow: auto;

        .ping-item {
          height: 80px;
          width: fit-content;
          border: 1px solid #dddddd;
          border-radius: 5px;
          padding: 0 5px;

          b {
            font-size: 18px;
          }

          .ping-bold {
            color: #FF6666;
          }

          .ping-bold+.ping-bold::before {
            content: "+";
            color: #999;
          }
        }

        .ping-bin {
          // background-color: var(--igix-checked);
          background-color: #e3e3e3;
        }

        .have-margin {
          margin-right: 0;
          margin-left: 10px;
        }

        .not-margin .ping-box .ping-item {
          border: 1px solid #409eff;
          color: #333;
          background-color: #99CCFFAF;
        }

        .not-margin+.not-margin {
          margin-left: -10px;
        }
      }

      // .ping-contain:hover {
      //   overflow: auto;
      // }

      /* 修改滚动条样式 .title_state为div盒子*/
      .ping-contain::-webkit-scrollbar {
        width: 4px;
        height: 12px;
        border-radius: 4px;
        overflow-x: scroll;
      }

      .img-box {
        height: 100%;
        width: 100%;
        border-top: 1px solid #dcdfe6;
        overflow: auto;
        position: relative;

        >.img {
          width: 100%;
        }

        >.full-icon {
          position: absolute;
          top: 5px;
          right: 5px;
          font-size: 20px;
          z-index: 2;
        }

        >.full-icon:hover {
          cursor: pointer;
        }
      }
    }

    .form-containR {
      height: 100%;
      border-left: 1px solid #dcdfe6;
    }
  }

  .table-box {
    height: 210px;
  }
}

.el-form-item {
  margin-bottom: 0;
}

.el-form {
  margin-top: 20px;
  padding-left: 20px;
}

.el-checkbox {
  height: auto;
  transition: 0.6s ease-out;
}

.img-mark {
  position: absolute;
  font-weight: bold;
  font-size: 26px;
}
</style>