<template>
  <el-dialog v-model="visible" title="自动焊-跑屏" :append-to-body="false" width="92%" top="3vh" :before-close="closeTip">
    <div class="edit-table fx-col">
      <el-divider style="margin: 0;"></el-divider>
      <!-- 表头功能栏 -->
      <el-row class="p-form">
        <div class="p-item fx-c-c">
          <div class="p-label">工号：</div>
          <span>{{ formData.momjobnumber }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">部件图号：</div>
          <span>{{ formData.mompartsdrawingnumber }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">管屏图号：</div>
          <span>{{ formData.momcomponentdrawingno }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">长度：</div>
          <span>{{ formData.tubelength }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">接长形式：</div>
          <span>{{ formData.form }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">接长数量：</div>
          <span>{{ formData.momnumber }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">库存数量：</div>
          <span>{{ formData.housenum }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">计划数量：</div>
          <span>{{ formData.qty }}</span>
        </div>
        <div class="p-item fx-c-c">
          <div class="p-label">报工数量：</div>
          <el-input-number v-model="pingOpt.qty" :min="0" :max="formData.qty - formData.compqty"/>
        </div>
      </el-row>
      <div class="table-header fx-b-c" style="padding-left: 0;">
        <el-divider content-position="left" style="margin-right:16px;">
          <div class="fx" style="align-items: baseline;width:100%;">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <h4>跑屏信息</h4>
          </div>
        </el-divider>
        <div class="fx fx-group">
          <el-button type="primary" @click="submit" size="small" style="color: #fff;" :color="__primary">报 工</el-button>
        </div>
      </div>

      <!-- 拼接 人员选择 -->
      <el-row class="out-border form-contain">
        <el-col :span="18" class="fx-col form-containL">
          <div class="fx">
            <!-- 屏 -->
            <el-col :span="4" class="fx ping-contain" :max="1">
              <div class="have-margin" border>
                <div class="ping-item fx fx-col fx-around">
                  <b class="red">{{ pingOpt.tubenum }}</b>
                  <div class="just-label"><span class="txt">斜率</span>：{{ formData.slope }}</div>
                  <div class="just-label"><span class="txt">左节距</span>：{{ formData.momsectiondistance }}</div>
                  <div class="just-label"><span class="txt">右节距</span>：{{ formData.momrightsectiondistance }}</div>
                  <div class="just-label"><span class="txt">完成数</span>：{{ pingOpt.compqty }}</div>
                </div>
              </div>
            </el-col>
            <!-- 接长上料 -->
            <el-col :span="20" class="form-contain-code">
              <el-row class="code-head fx-c-s">
                <div  style="margin-left: auto;">
                  上料数量：<el-input-number v-model="formData.codenum" :min="0" :max="codenumMax" />
                </div>
                <el-input v-model="formData.code" placeholder="接长二维码" @keyup.enter.native="qrAddCode"
                  style="width: 240px;margin-left: 10px;">
                  <template #append>
                    <div style="padding: 0 10px;" class="el-link" ref="buttonRef" v-click-outside="onClickOutside">
                      <el-icon style="color:#409eff ;">
                        <FullScreen />
                      </el-icon>
                    </div>
                  </template>
                </el-input>
                <el-button type="primary" size="small" style="margin:2px 0 0 7px;" @click="addCode" >上 料</el-button>
                <el-button type="danger" size="small" style="margin:2px 0 0 7px;" @click="removeCode" :disabled="!codeSelect.length" >移 除</el-button>
              </el-row>
              <div class="code-body fx">
                <!-- 表格 -->
                <el-table :data="codeData" border :header-cell-style="tableHeaderColor" size="small" height="100%" ref="codeTabelRef"
                @row-click="selectRow" @selection-change="handleSelectionChange">
                  <el-table-column fixed width="50" align="center" type="selection"/>
                  <el-table-column type="index" label="序号" width="64" align="center"></el-table-column>
  
                  <el-table-column label="接长形式" property="extensionform" align="center"
                    show-overflow-tooltip></el-table-column>
                  <el-table-column label="头码" property="momtubecoiltopcode" align="center" show-overflow-tooltip></el-table-column>
                  <el-table-column label="尾码" property="momtubecoiltailcode" align="center" show-overflow-tooltip></el-table-column>
                  <el-table-column label="数量" property="momnumber" align="center" show-overflow-tooltip></el-table-column>
                </el-table>
              </div>
            </el-col>
          </div>

          <!-- 图 -->
          <div class="img-box fx-c-c fx-col">
            <img :src="ImageSrc" alt="焊接简图（暂无）" class="img">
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
        <!-- 人员 -->
        <el-col :span="6" class="form-containR">
          <el-table :data="userData" style="height: 100%;overflow: auto;" border :header-cell-style="tableHeaderColor">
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
            <el-button type="warning" @click="backPlan(row)" size="small">撤回</el-button>
          </template>
        </VTable>
      </div>
    </div>

    <template #footer>
      <div class="fx-e-c ">
      </div>
    </template>
    <el-popover ref="popoverRef" :virtual-ref="buttonRef" trigger="click" virtual-triggering placement="top">
      <QrCode :handle-result="qrAddCode" ref="QR"></QrCode>
    </el-popover>
    <FormCard ref="FORMCARD" @submit="getCodeData"></FormCard>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref, unref } from 'vue';
import VTable from "@/components/table/index.vue";
import FormCard from './FormCard.vue';
import { $get, $post } from '@/utils/request';
import { ElNotification } from 'element-plus';
import QrCode from "./QrCode.vue";
import { Theme, deepClone } from "@/utils/tool";
import { getImage } from "@/api";
const { __primary } = Theme;//主题默认色
import { ClickOutside as vClickOutside } from 'element-plus'

/* ✨ 1.特殊属性 */
const buttonRef = ref()
const popoverRef = ref()
const FORMCARD = ref();
const codeTabelRef = ref();

const emit = defineEmits<{
  (event: 'refresh'): void,
}>()
const props = defineProps({
  userData: { type: Array<any>, required: true },
})

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '14px'
}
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
    label: "报工数量",
    prop: "compqty",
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

// 弹窗
let visible = ref(false);

/* ✨ 2.变量声明 */
// ✨头部
let formData = reactive({
  id: "",
  momjobnumber: "",
  mompartsdrawingnumber: "",
  momcomponentdrawingno: "", //管屏图号
  specifications: "",//材质规格
  tubelength: "",// 长度
  code: "", // 二维码
  codenum: 0, // 上料数量
  momsectiondistance: "",// 左截距
  momrightsectiondistance: "",  // 右截距
  slope: "",// 斜率
  qty: 0,//数量
  form: "",// 接长形式
  formid: "",// 接长形式id
  compqty: 0,// 完成数
  housenum:0,// 库存数量
  momsketchno: "",// 简图编号
  momflatsteelposition1: "",// 扁钢位置1
  momflatsteelposition2: "",// 扁钢位置2
  momflatsteellength: "",// 扁钢长度
  momdatumterminal: "",// 基准端
  momnumber: "",// 接长数量
});

// ✨主体
const ImageSrc = ref("");//简图url
// 简图参数位置
const ImagePositon = computed(() => {
  let opt;
  switch (true) {
    case typeof formData.momsketchno === "string" && formData.momsketchno.includes("XGP"):
      opt = {
        len: { y: "10%", x: "50%" },
        p1: { y: "60%", x: "22%" },
        p2: { y: "60%", x: "74%" },
      }
      break;

    default:
      opt = {
        len: { y: "15%", x: "38%" },
        p1: { y: "34%", x: "17%" },
        p2: { y: "34%", x: "77%" },
      }
      break;
  }
  return opt;
})

// 上料
const onClickOutside = () => {
  unref(popoverRef).popperRef?.delayHide?.();
}
/* id 零件订单id tubenum 管子根数 sequence 顺序号  compqty 完成数量 */
const pingOpt = ref<{ compqty: string, tubenum: number, qty: number, id: string }>({
  compqty: "", tubenum: 0, qty: 0, id: ""
});

const codenumMax = computed(() => {
  if (isNaN(pingOpt.value.tubenum * pingOpt.value.qty)) {
    ElNotification.error("管子号或数量为非法数字！");
    return 0;
  }
  return pingOpt.value.tubenum * pingOpt.value.qty
})
const codeData = ref<any[]>([]); // 接长上料列表
const codeSelect = ref<any[]>([]);

// ✨底部记录表格
let tableData = ref<any[]>([]);



/* ✨ 4.功能按钮函数 */

// 初始化
function init(row: any) {
  $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getSpellingData`, row)
    .then((response) => {
      pingOpt.value.qty = 0;
      pingOpt.value.id = response.smallScreenTypes.id;
      pingOpt.value.tubenum = response.smallScreenTypes.tubenum;
      pingOpt.value.compqty = response.smallScreenTypes.compqty;
      if (pingOpt.value.compqty === row.qty) {
        visible.value = false;
        ElNotification.warning('此部件已报工完毕，无法继续报工');
        reset();
        return '';
      }
      Object.assign(formData, response.diagrams);
      formData["compqty"] = response.smallScreenTypes.compqty;
      formData.momsketchno = response.diagrams.momsketchno;
      Object.assign(formData, row);
      getLog();
      getCodeData();
      geuHousenum();
      visible.value = true;
      if (formData.momsketchno === null || formData.momsketchno === "") {
        return Promise.resolve('');
      } else {
        return getImage(formData.momsketchno);
      }
    })
    .then((res: string) => {
      ImageSrc.value = res;
    })
}

// 保存
function submit() {
  let msg = "";
  if (props.userData.length === 0) {
    msg += "请选择协作人员；";
  }
  if (pingOpt.value.qty <= 0) {
    msg += "请填写报工数量；";
  }
  if (msg) {
    return ElNotification.warning(msg);
  }
  let query = {
    smallScreenTypes: [pingOpt.value],
    userIds: props.userData.map((item) => item.id),
    detail: formData,
    workInProgresses:codeData.value,
  };
  query.detail.momnumber = "";
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/saveData", query).then((res) => {
    ElNotification.success("报工成功");
    init(formData);
  })
}

//扫码上料
function qrAddCode(val?: string) {
  if (typeof val === 'string') { formData.code = val; }
  if (formData.code === "") { return ElNotification.warning("未识别到二维码！"); }
  // 扫码成功回调
  let query: { "automaticWeldings": any[] } = {
    "automaticWeldings": [
      deepClone(formData)
    ]
  };
  delete query.automaticWeldings[0].momnumber;
  $post("/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getFeeding", query).then((res: any) => {
    if (res.status == 200) {

    }
  })
}
// 上料
function addCode() {
  if (!formData.form || !formData.formid) {
    return ElNotification.warning("此管屏无需上料！");
  }
  if (formData.codenum > 0) {
    FORMCARD.value.init({ bid: pingOpt.value.id, formid: formData.formid, qty: formData.codenum, form: formData.form, momnumber: formData.momnumber });
  } else {
    qrAddCode();
  }
}
// 移除上料
function removeCode() {
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/emptyFeeding",{
    ids:codeSelect.value.map((item)=>item.id)
  }).then((res)=>{
    getCodeData();
    geuHousenum();
    ElNotification.success("删除成功")
  })
}
// 获取记录
function getLog() {
  let query = deepClone(formData);
  query.momnumber = "";
  $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getBGData`, query).then((res) => {
    tableData.value = res.data;
  })
}
// 撤回计划
function backPlan(row: any) {
  row.specifications = formData.specifications;
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/Quash", row).then((res) => {
    getLog();
    ElNotification.success("撤回成功");
  })
}
// 查询上料信息
function getCodeData() {
  $get(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/selectFeeding/${pingOpt.value.id}`, {}).then((res) => {
    codeData.value = res.data;
  })
}
//  查询库存
function geuHousenum() {
  if (formData.formid !== null && formData.formid !== "") {
    $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/checkFeeding", {
      ids: formData.formid.split(","),
    }, {}).then((res) => {
      formData.housenum = res.total||0;
    });
  }
}

/* ✨ 3.事件函数 */
/**
 * 行点击
 * @param {object} row 行数据
 */
 function selectRow(row: any , col: any) {
  codeTabelRef.value!.toggleRowSelection(row, undefined as any);
}
// 多选
function handleSelectionChange(selection: any) {
  codeSelect.value = selection;
}
/* ✨ 5.默认执行函数 */

// 关闭提示
function closeTip(done: Function) {
  reset();
}
// 重置清空
function reset() {
  tableData.value = [];
  codeData.value = [];
  formData.codenum = 0;
  formData.housenum = 0;
  formData.qty = 0;
  visible.value = false;
  emit('refresh');
}

defineExpose({
  init,
})
</script>
<style scoped lang="scss">
.edit-table {
  // min-height: 710px;
  min-height: 75vh;
  height: fit-content;

  .form-contain {
    margin: 0 14px 20px 14px;
    border-radius: 10px;
    overflow: hidden;

    .form-containL {
      height: 100%;

      // 屏
      .ping-contain {
        height: 300px;
        padding: 10px;
        padding-bottom: 17px;
        overflow: auto;

        .ping-item {
          height: 110px;
          width: fit-content;
          border-radius: 5px;
          padding: 4px;

          b {
            font-size: 18px;
          }
        }

        .have-margin {
          margin: 0 0 10px 10px;
          padding: 0;
        }

        .have-margin.is-checked {
          background-color: var(--igix-hover);
        }



      }

      // 上料
      .form-contain-code {
        height: 300px;
        border-left: 1px solid #dcdfe6;

        >.code-head {
          width: 100%;
          height: 40px;
          padding: 4px 8px 0 4px;
          border-bottom: 1px solid #dcdfe6;
          background-color: rgb(244, 244, 244);
          flex-wrap: nowrap;
        }

        >.code-body {
          height: calc(100% - 40px);
          position: relative;
          overflow: hidden;
        }
      }

      /* 修改滚动条样式 */
      .ping-contain::-webkit-scrollbar {
        width: 12px;
        height: 4px;
        border-radius: 4px;
      }

      // 简图
      .img-box {
        height: 100%;
        min-height: 100px;
        width: 100%;
        border-top: 1px solid #dcdfe6;
        border-right: 1px solid #dcdfe6;
        overflow: auto;
        position: relative;

        >.img {
          width: 100%;
        }

        .img-mark {
          position: absolute;
          font-weight: bold;
          font-size: 26px;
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


.p-form {
  padding-left: 20px;

  .p-item {
    padding-right: 13px;
    padding-top: 15px;
  }
  .p-label {
    font-weight: bold;
  }
}
</style>