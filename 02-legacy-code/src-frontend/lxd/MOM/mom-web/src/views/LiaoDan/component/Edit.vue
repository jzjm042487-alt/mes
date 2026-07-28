<template>
  <el-dialog v-model="visible" title="料单编制" width="96%" :before-close="closeTip" top="3vh" :fullscreen="fullScreen"
    :close-on-click-modal="false" :modal-class="isHover ? 'draw-edit' : ''">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>
    <ul class="fx nav-list">
      <li><b>项目名称：</b>{{ headData.momprojectname }}</li>
      <li><b>工号：</b>{{ headData.momjobnumber }}</li>
      <li><b>部件图号：</b>{{ headData.mompartsdrawingnumber }}</li>
      <li><b>部件名称：</b>{{ headData.mompartsdrawingname }}</li>
      <li class="btn-group">
        <el-button type="primary" @click="gasDetail" size="small" style="color: #fff;" :color="__primary"
          :disabled="editAble">查看气割图</el-button>
        <el-button type="primary" @click="detail" size="small" style="color: #fff;" :color="__primary">查看料单</el-button>
        <el-button type="primary" @click="openBorrowPart" size="small" style="color: #fff;" :color="__primary"
          :disabled="editAble">借 用</el-button>
        <el-button type="primary" @click="openCommonSection" size="small" style="color: #fff;" :color="__primary"
          :disabled="editAble">共用段</el-button>
        <el-button type="primary" @click="editParams" size="small" :disabled="!selections || editAble">编辑参数</el-button>
        <el-button type="success" @click="Save(getPartList)" size="small" :disabled="editAble">保存参数</el-button>
        <el-button type="success" @click="taskOver" size="small" :disabled="editAble">管屏完成</el-button>
      </li>
    </ul>

    <div class="work-box">
      <!-- 操作区 -->
      <div class="action-box">
        <el-form v-model="headData" label-suffix=" ：">

          <el-form-item label="图 号">
            <el-select v-model="headData.compNo" placeholder="选择图号" size="small" filterable @change="changeCompNo"
              value-key="drawing" style="width: 100%;" :loading="partOptLoading" :disabled="groupAble">
              <el-option v-for="item in partOpt" :key="item.id" :label="item.drawing" :value="item">
                <div class="fx-b-c" v-if="item.momcompilationstatus === '1'">
                  <span :style="{ color: '#409eff' }">{{ item.drawing }}</span>
                  <el-icon color="#409eff">
                    <WarningFilled />
                  </el-icon>
                </div>
                <div class="fx-b-c" v-if="item.momcompilationstatus === '2'">
                  <span :style="{ color: '#1EC79D' }">{{ item.drawing }}</span>
                  <el-icon color="#1EC79D">
                    <SuccessFilled />
                  </el-icon>
                </div>
                <div class="fx-b-c" v-else>
                  <span>{{ item.drawing }}</span>
                </div>
              </el-option>
            </el-select>
          </el-form-item>

          <!-- <el-divider>画板参数</el-divider>
          <el-form-item label="方 向">
            <el-radio-group v-model="headData.direction" :disabled="editAble">
              <el-radio :label="true" :value="true">横向</el-radio>
              <el-radio :label="false" :value="false">纵向</el-radio>
            </el-radio-group>
          </el-form-item> -->

          <el-form-item label="图长：实际长 = 1">
            <el-input-number v-model="ratioVal" :min="1" :max="100" :step="0.1" label="长度比例"
              size="small" @change="changeWRatio" style="width: 85px;"></el-input-number>
            &nbsp;
            <el-tooltip content="管子图形长度与管子实际长度比例，建议值：6-10。" raw-content placement="top">
              <el-icon>
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </el-form-item>

          <el-divider>图形参数</el-divider>
          <ParamsForm :MaterialOpt="MaterialOpt" :editParmasAble="editParmasAble" @save-params="saveParams"
            ref="PARAMSFORM"></ParamsForm>

          <div class="btn-box" v-show="!editParmasAble">
            <el-button type="success" @click="saveParamsTemp" size="small">确认</el-button>
            <el-button type="" @click="cancelSave" size="small">取消</el-button>
          </div>
          <div class="btn-box" v-show="editParmasAble">
            <el-button type="primary" @click="editParams" size="small"
              :disabled="!selections || editAble">编辑参数</el-button>
          </div>
        </el-form>
      </div>

      <!-- 绘图区 -->
      <div class="draw-box">
        <ul class="fx nav-list">
          <li><b>当前编制：</b>{{ headData.compNo.drawing }}</li>
          <li><b>设计数量：</b>{{ headData.gysl }}</li>
          <li style="margin-left: auto;">

            <el-tooltip content="按住Alt点击图形进行选中" raw-content placement="top">
              <el-button type="primary" size="small" @click="splicingScreen" :disabled="hasSelection">
                异种钢拼接
              </el-button>
            </el-tooltip>
            <el-button type="primary" size="small" @click="onGroup" :disabled="groupAble || editAble">自动焊编组</el-button>

            <el-button type="primary" size="small" @click="onZhuangPeiGroup" :disabled="groupAble" v-if="false">装配编组</el-button>
            <div class="group-code-box" v-show="groupAble">
              <el-input v-model="groupForm.momsplicingscreengroup" placeholder="编组名称" size="small"></el-input>
              <el-input v-model="groupForm.momsplicingscreenorder" placeholder="编组序号" @change="groupInput" size="small"
                :disabled="groupFormAble"></el-input>
              <el-button type="primary" size="small" @click="groupConfirm">确认编组</el-button>
              <el-button type="info" size="small" @click="groupCancel">取消</el-button>
            </div>

            <div v-show="!groupAble" class="tool-box">
              <el-tooltip content="添加" raw-content placement="top">
                <el-button type="primary" size="small" @click="openAdd">添加图形</el-button>
              </el-tooltip>
              <el-tooltip content="左基准对齐" raw-content placement="top">
                <el-button type="primary" link size="default" @click="alignLeft" :disabled="hasSelection">
                  <span class="icon iconfont">&#xe67b;</span>
                </el-button>
              </el-tooltip>
              <el-tooltip content="右基准对齐" raw-content placement="top">
                <el-button type="primary" link size="default" @click="alignRight" :disabled="hasSelection">
                  <span class="icon iconfont">&#xe600;</span>
                </el-button>
              </el-tooltip>
              <el-tooltip content="撤回" raw-content placement="top">
                <el-button type="primary" link size="default" @click="Back" :disabled="backStep <= 0">
                  <span class="icon iconfont">&#xe85d;</span>
                </el-button>
              </el-tooltip>
              <el-tooltip content="前进" raw-content placement="top">
                <el-button type="primary" link size="default" @click="Forward"
                  :disabled="backStep === backData.length - 1">
                  <span class="icon iconfont">&#xe61e;</span>
                </el-button>
              </el-tooltip>
              <el-tooltip :content="'清空画板'" raw-content placement="top">
                <el-button type="danger" link size="default" @click="clear" icon="delete"
                  :disabled="editAble"></el-button>
              </el-tooltip>
              <el-tooltip content="重新请求数据绘制图纸" raw-content placement="top">
                <el-button type="primary" link size="default" @click="Refresh" icon="refresh"></el-button>
              </el-tooltip>
              <el-tooltip content="切换全屏" raw-content placement="top">
                <el-button type="primary" link size="default" @click="toggleFullScreen" icon="FullScreen"></el-button>
              </el-tooltip>
            </div>
          </li>
        </ul>

        <div class="draw-area">
          <DrawHorizontal ref="DRAWHORIZONTAL" :Data="dataMap" :w-ratio="wRatio"
            :type-filter="['rect', 'gas', 'kong', 'tipline']" :h-ratio="drawConfig.hRatio" @double-click-item="detailHole"
            :momdatumterminal="drawConfig.momdatumterminal" @click-item="clickItem" @delete-item="deleteItem"
            @copy-item="copyItem" @calc-params="calcParams" @open-detail="detail" @set-is-hover="setIsHover">
          </DrawHorizontal>
          <!-- 自动焊编组提示文本 -->
          <span class="group-tip" v-show="groupAble">提示：点击需要编组的图形，可输入编号，点击确认编组，即可完成编组</span>
        </div>

        <div style="margin-top: 10px;">
          <el-input type="textarea" v-model="headData.momremark" placeholder="备注" size="small" autosize
            style="width: 100%;"></el-input>
        </div>

      </div>
    </div>
    <Detail ref="DETAIL" :part-options="partOpt"></Detail>
    <PartBorrow ref="PARTBORROW" @submit="borrowPart"></PartBorrow>
    <CommonSection ref="COMMONSECTION" @submit="commonSection"></CommonSection>
    <SplicingEdit ref="SPLICINGEDIT"></SplicingEdit>
    <ParamsModal ref="PARAMSMODAL" :wRatio="wRatio" :hRatio="drawConfig.hRatio"></ParamsModal>
    <GasModal ref="GASMODAL" :Data="gasData"></GasModal>
    <!-- 引入查看料单的组件来生成图片 -->
    <LiaoDanLook ref="LIAODANLOOK" :init-z-index="-1"></LiaoDanLook>
    <!-- 装配编组弹窗 -->
    <ZhuangPeiGroup ref="ZHUANGPEIGROUP" :Data="ZhuangPeiGroupData" :w-ratio="wRatio" :h-ratio="drawConfig.hRatio"></ZhuangPeiGroup>

    <!-- 编组 -->
    <el-dialog v-model="groupVisible" title="编组信息" width="300px" :show-close="false">
      <el-form-item label="编组名称">
        <el-input v-model="groupForm.momsplicingscreengroup" placeholder="编组名称" size="small"></el-input>
      </el-form-item>
      <el-form-item label="编组序号">
        <el-input v-model="groupForm.momsplicingscreenorder" placeholder="编组序号" @change="groupInput" size="small"
          :disabled="groupFormAble" clearable></el-input>
      </el-form-item>
      <template #footer>
        <el-button type="primary" size="small" @click="groupModalConfirm">确认</el-button>
      </template>
    </el-dialog>

  </el-dialog>
</template>
<script lang='ts' setup>
import { nextTick, reactive, ref, provide, computed, onUnmounted } from 'vue';
import { deepClone, getTheme, parseTime } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import { $post } from '@/utils/request';
import { DrawItem } from '../types/liaodan'
import { ElLoading, ElMessage, ElMessageBox, ElNotification } from 'element-plus';
import ParamsForm from './edits/ParamsForm.vue';
import DrawHorizontal from './edits/Draw.vue';
import Detail from './details/DrawDetail.vue';
import PartBorrow from "./details/PartBorrow.vue"
import CommonSection from "./details/CommonSection.vue"
import ParamsModal from './edits/ParamsModal.vue';
import SplicingEdit from './edits/SplicingEdit.vue';
import GasModal from './details/gasModal.vue';
import { createItem } from './utils'
import { isArray } from 'element-plus/es/utils/types.mjs';
import SpliceCalc from './edits/splice-calc';
import LiaoDanLook from '@/views/LiaoDanLook/component/Edit.vue';
import ZhuangPeiGroup from './edits/ZhuangPeiGroup.vue';

/* ✨ 1.状态属性 */

const editParmasAble = ref(true); //是否禁用编辑参数
const isSave = ref(true);// 是否尚未保存
const isHover = ref(false);// 是否悬浮在画板上，悬浮时禁用弹窗的滚动
const setIsHover = (val: boolean) => { isHover.value = val; };
const editAble = computed(() => { return headData.compNo.id === ""; }); // 是否禁用编辑按钮
// 是否有选中项
const hasSelection = computed(() => { return selectedList.value.length < 1 });
// 弹窗
let visible = ref(false);
const fullScreen = ref(true); //是否全屏
let selections = ref<any>(null); //选中项

/* ✨ 2.变量声明 */

const ZHUANGPEIGROUP = ref(); // 装配编组组件
const DETAIL = ref(); //详情组件
const PARTBORROW = ref(); // 借用组件
const COMMONSECTION = ref(); // 共用段组件
const SPLICINGEDIT = ref(); // 拼屏编辑组件
const PARAMSMODAL = ref<any>(); // 参数设置弹窗
const DRAWHORIZONTAL = ref<any>();
const GASMODAL = ref<any>(); // 气割详情弹窗
const LIAODANLOOK = ref<any>(); // 料单查看组件
const PARAMSFORM = ref<any>();
let WIN: any = null;
const focusDraw = ref(false); // 聚焦状态

const DRAW = computed(() => {
  return DRAWHORIZONTAL.value;
});


// 表单信息
let headData = reactive<any>({
  id: "", // 部件计划id
  ssbjid: "",
  momprojectname: '',
  momjobnumber: '',
  mompartsdrawingnumber: '',
  mompartsdrawingname: '',
  direction: true,// 绘制方向 true 横向 false 纵向
  gysl: 0,// 设计数量
  compNo: { id: "", drawing: "" }, //图号
  momremark: "", //人工备注
  gasRemark: [], //气割备注
})

// 配置信息
const drawConfig = reactive({
  wRatio: 0.15, // 宽度比例计算值
  momdatumterminal: '左',// 基准端
  hRatio: 6,// 高度比例
  padding: 20, // 画布内边距
  action: {
    "gas": ["rotate", "delete", "flip", "top", "bottom","copy", "edit"],
    "rect": ["copy", "delete", "top", "bottom", "edit"],
    "kong": ["delete", "top", "bottom", "edit"],
    "tipline": ["copy", "delete", "top", "bottom"],
    "group": ["disband", "top", "bottom", "edit"],
    "gasrect": [],
  }
});

const ratioVal = ref(6.6); // 宽度比例
const wRatio = computed(() => { return 1/ratioVal.value }); // 宽度比例计算值

// 数据
const dataMap = reactive<{ [id: string]: DrawItem }>({}); // 数据id对应关系
const dataList = computed(() => { return Object.values(dataMap); }) // 数组形式的数据列表
const selectedList = computed(() => { return dataList.value.filter(item => item.active); }); // 选中项数组
const gasData = computed(() => {
  const obj: { [id: string]: DrawItem } = {};
  dataList.value.forEach(item => {
    if (item.type === "gasrect") {
      obj[item.id] = item;
    }
  });
  return obj;
}); // 气割数据
const ZhuangPeiGroupData = ref<any>({}); // 装配编组数据

const partOpt = ref<any[]>([]); //图号下拉选项
const partOptLoading = ref(false); //图号下拉选项加载状态
const MaterialOpt = ref<any[]>([]); // 材料下拉选项
// 撤回操作的数据缓存
let backData: any[] = [];
let backStep = ref(-1);
// 标识气割的半透明颜色组
let gasColors = ['#67c23a'/*绿*/, '#409eff'/*蓝*/, '#ab22ca'/*紫*/, '#ee3f4d'/*粉*/, '#07BAD6'/*青蓝*/, '#753fed'/*蓝紫*/, '#3fede7'/*蓝*/]
let asciiCode = 65; // 字母编码

// 计算属性或函数常量
const heightCalc = (num: number) => { return num * drawConfig.hRatio };
const widthCalc = (num: number) => { return num * wRatio.value };

// 对象中的字符串数字转换
const StrToNum = (obj: any) => {
  for (const key in obj) {
    if (Object.prototype.hasOwnProperty.call(obj, key) && typeof obj[key] === 'string' && obj[key] !== "") {
      const numVal = Number(obj[key]);
      obj[key] = isNaN(numVal) ? obj[key] : numVal;
    }
  }
}

// 键盘方向键监听，实现元素移动 。 alt多选
const handleKeyDown = function (event: KeyboardEvent) {
  // 如果是alt键
  const keyCode = event.keyCode;
  if (37 <= keyCode && keyCode <= 40) {
    const selected = dataList.value.filter((item) => { return item.active; });
    if (selected.length) {
      let moveX = 0, moveY = 0;
      if (keyCode === 37 || keyCode === 39) { // 左右方向键
        moveX = (keyCode === 37) ? -1 : 1; // 左右
      }
      if (keyCode === 38 || keyCode === 40) {
        moveY = (keyCode === 38) ? -1 : 1; // 上下
      }
      if (moveX || moveY) { // 有做移动
        selected.forEach((item) => {
          if (item.momsplicingscreengroup) {
            // 如果是编组的，移动组内所有元素
            const group = dataList.value.filter((v) => { return item.momsplicingscreengroup === v.momsplicingscreengroup && v.type !== "gasrect"; });
            group.forEach((v) => {
              v.momcolumnnumber = Number(v.momcolumnnumber) + moveX;
              v.momlinenumber = Number(v.momlinenumber) + moveY;
            });
          } else if (item.yzg) { 
            // 如果是异种钢, 移动组内所有元素
            const group = dataList.value.filter((v) => { return item.yzg === v.yzg && v.type !== "gasrect"; });
            group.forEach((v) => {
              v.momcolumnnumber = Number(v.momcolumnnumber) + moveX;
              v.momlinenumber = Number(v.momlinenumber) + moveY;
            });
          } else {
            item.momcolumnnumber = Number(item.momcolumnnumber) + moveX;
            item.momlinenumber = Number(item.momlinenumber) + moveY;
          }
        });
        calcParams();
        DRAW.value.parseData();
        event.preventDefault();
      }
    }
  }
}

/* ✨ 3.功能按钮函数 */

// 编辑参数按钮
function editParams() {
  if (selections.value) {
    editParmasAble.value = false;
  } else {
    ElMessage.warning("请先选中图形");
  }
}

// 保存参数
function saveParams(form: DrawItem) {
  if (typeof form === "string") {
    form = dataMap[form];
  }

  if (form.isborrow === 1) {
    ElMessage.warning("借用的图形不能编辑参数");
    return;
  }
  isSave.value = false;
  let data: any = null; //tableData中找到和form对应的项
  //统一基准端
  drawConfig.momdatumterminal = form.momdatumterminal;
  dataList.value.forEach(item => {
    item.momdatumterminal = form.momdatumterminal;
  });
  data = dataMap[form.id];
  if (!data) { // 新增
    data = transformData(form, []);
    if (data.type === "kong") {
      detail(1, data);
    }
  } else if (form.type === "gasrect") {
    // 如果是气割
    const id = form.id;
    dataList.value.forEach(item => {
      if (item.parent === id) {
        const obj = {
          ...form,
          "action": deepClone(drawConfig.action["gas"]),
          "type": item.type,
          "gasCode": item.gasCode,
          "momlinenumber": item.momlinenumber,
          "momcolumnnumber": item.momcolumnnumber,
          "rotate": item.rotate,
          "flip": item.flip,
          "momformationnumber": item.momformationnumber,
          "momformationcode": item.momformationcode,
          "copydata": item.copydata,
          "parent": id,
          "id": item.id,
          "hide": data.isborrow == 1 ? form.iscommonsection != item.gasCode : form.iscommonsection == item.gasCode,
        }
        if (obj.type === "gas" && obj.flip === 1) {
          // 上下颠倒矩形
          // 将左、右倾斜角翻转；气割上、下边长翻转；
          if (obj.momlefttiltdirection === 1) {
            obj.momlefttiltdirection = 2;
          } else if (obj.momlefttiltdirection === 2) {
            obj.momlefttiltdirection = 1;
          }
          if (obj.momrighttiltdirection === 1) {
            obj.momrighttiltdirection = 2;
          } else if (obj.momrighttiltdirection === 2) {
            obj.momrighttiltdirection = 1;
          }
          obj.momgascuttingform = obj.momgascuttingform?.split('+').reverse().join('+');
          obj.gasTop = Number(obj.momgascuttingform?.split('+')[0]);
          obj.gasTopLen = obj.gasTop;
          obj.gasBottom = Number(obj.momgascuttingform?.split('+')[1]);
          obj.gasBottomLen = obj.gasBottom;
        }
        dataMap[item.id] = obj;
      }
    });
    Object.assign(dataMap[form.id], form);

  } else {
    Object.assign(dataMap[form.id], form);
  }

  if (form.type === "kong") { 
    // 转换长度
    if (!data.momrequiredlength) {
      data.momrequiredlength = Number((data.kongWidth / wRatio.value).toFixed(2));
      data.momrequirednumber = Number((data.kongHeight / drawConfig.hRatio).toFixed(2));
    } else {
      data.kongWidth = Number((data.momrequiredlength * wRatio.value).toFixed(2));
      data.kongHeight = Number((data.momrequirednumber * drawConfig.hRatio).toFixed(2));
    }
  }
  selections.value = form;
  form.create_date = parseTime(new Date()); // 更新创建时间
  calcParams();
  nextTick(() => {
    // 重新绘制
    DRAW.value.parseData();
  })
  editParmasAble.value = true;
}

// 装配编组
function onZhuangPeiGroup() {
  // 添加图形JSON数据
  DRAW.value.setJSONData();
  // 复制一份数据给装配编组
  ZhuangPeiGroupData.value = deepClone(dataMap);
  ZHUANGPEIGROUP.value.init();
}


// 查看料单详情
function detail(tab?: number, item?: DrawItem) {
  const row = headData;
  if (typeof tab !== 'number') {
    tab = 0;
  }
  DETAIL.value.init(row, tab, item ? [item] : null);
}
// 查看料单详情（孔组件）
function detailHole() { 
  const row = headData;
  DETAIL.value.initWg(row);
}

// 打开部件借用弹窗
function openBorrowPart() {
  if (headData.compNo.drawing === "") {
    ElMessage.warning('请选择图号和数量');
    return;
  }
  PARTBORROW.value && PARTBORROW.value.init(headData);
}

// 确认部件借用
function borrowPart(data: any[]) {
  const yzgArr: any[] = [];
  data.forEach(v => {
    // 基准端改为当前画板的基准端 
    v.momdatumterminal = drawConfig.momdatumterminal;
    v._id = v.id;
    v.momgraphdata = v.momgraphdata ? JSON.parse(v.momgraphdata) : {};
    if (isArray(v.momgraphdata)) {
      // 异种钢拼接类数据
      yzgArr.push(...v.momgraphdata);
    } else {
      // v.momcolumnnumber = 20;
      // v.momlinenumber = 20;
      v.active = true;
      v.source = 0; // 来源 0 图纸 1 表格添加
      if (v.isborrow !== 1) {
        v.momjobnumber = headData.momjobnumber;
        v.mompartdrawingno = headData.mompartsdrawingnumber;
      }
      transformData(v);
    }
  });
  yzgArr.forEach(v => { 
    v.source = 0; // 来源 0 图纸 1 表格添加
    if (v.isborrow !== 1) {
      v.momjobnumber = headData.momjobnumber;
      v.mompartdrawingno = headData.mompartsdrawingnumber;
    }
    transformData(v);
  })
  ElNotification.success(`借用成功${data.map(v => "L=" + v.momrequiredlength + "/" + v.momrequirednumber + "根").join(',')}`);
  calcParams();
  editParmasAble.value = true;
  nextTick(() => {
    if (DRAW.value.DRAW.children.length === 0) {
      DRAW.value.initKonva()
    }
    DRAW.value.parseData();
  });
}

// 打开共用段弹窗
function openCommonSection() {
  if (headData.compNo.drawing === "") {
    ElMessage.warning('请选择图号和数量');
    return;
  }
  COMMONSECTION.value && COMMONSECTION.value.init(headData);
}

// 确认共用段
function commonSection(data: any[]) {
  data.forEach(v => {
    v.isborrow = 1;
    v._id = v.id;
  })
  borrowPart(data);
}

// 管屏完成
function taskOver() {
  ElMessageBox.confirm('确认已完成管屏？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    Save(() => {
      $post('/api/dgmompt/dgmomgl/v1.0/Material/finishGpCompilation', {
        mompartorderplanid: headData.id,
        momcomponentdrawingno: headData.compNo.drawing
      })
        .then((res: any) => {
          getPartList();
          ElMessage.success('设置管屏完成成功');
        })
    })
  }).catch(() => { })
}

/* ✨ 4.事件函数 */
// 切换图号
const changeCompNo = (val: any) => {
  gasColors = ['#67c23a'/*绿*/, '#409eff'/*蓝*/, '#ab22ca'/*紫*/, '#ee3f4d'/*粉*/, '#07BAD6'/*青蓝*/, '#753fed'/*蓝紫*/, '#3fede7'/*蓝*/]
  headData.gysl = val.gysl;
  headData.gasRemark = [];
  loadData();
}


// 暂存参数
const saveParamsTemp = () => {
  saveParams(PARAMSFORM.value.getFormData());
}
// 取消保存
const cancelSave = () => {
  PARAMSFORM.value && PARAMSFORM.value.setDefaultData(selections.value);
  editParmasAble.value = true;
}

/* ✨ 5.接口函数 */

function loadData() {
  _reset();
  $post('/api/dgmompt/dgmomgl/v1.0/Material/queryBlankingSheet', {
    mompartorderplanid: headData.id,
    momcomponentdrawingno: headData.compNo.drawing
  }).then((res) => {
    if (res.data && res.data.zdhList) {
      const zdhList = res.data.zdhList || [];
      let data: DrawItem[] = [];
      zdhList.forEach((v: DrawItem) => {
        if (v.source === '0') {
          // 过滤掉 iscommonsection 不为0 且 copydata 只有一项的数据
          if ((v.iscommonsection === "1" || v.iscommonsection === "2") && v.copydata && v.copydata.length === 1) { return; }
          drawConfig.momdatumterminal = v.momdatumterminal;
          if (v.momindentationdistance*1 > 1) {
            ratioVal.value = v.momindentationdistance*1;
          }
          v.momgraphdata = v.momgraphdata ? JSON.parse(v.momgraphdata) : {};
          if (isArray(v.momgraphdata)) {
            // 异种钢拼接类数据
            data.push(...v.momgraphdata);
          } else {
            data.push(v);
          }
        }
      });
      data.forEach((v: DrawItem) => {
        v._id = v.id;
        if (v.childList && Array.isArray(v.childList)) {
          v.childList = v.childList.map((child: DrawItem) => { 
            child.type = "rect";//额外数据项默认rect
            return transformData(child, child.dataItemList, false);
          })
          v.otherData = v.childList;
          v.childList = null;
        }
        transformData(v, v.dataItemList);
      });
    }
    if (dataList.value.length > 0) {
      editParmasAble.value = true;

      // 处理旧数据行号列号(根据创建时间判断)
      const isNewData = dataList.value.some(item => !!item.create_date && new Date(item.create_date).getTime() > new Date('2025-09-15T16:00:00.000Z').getTime());
      if (!isNewData) {
        lineAndCloTransform();
        // const sortData = dataList.value.sort((a, b) => { return a.momlinenumber - b.momlinenumber });
        // baseAlign(sortData, 2);
      }

      calcParams();
    } else {
    }
    if (DRAW.value) {
      nextTick(() => {
        DRAW.value && DRAW.value.initKonva();
        const container = DRAW.value.DRAW;
        const canvasDom = container.querySelector('canvas');
        if (canvasDom) {
          canvasDom.addEventListener('mouseover', function () {
            focusDraw.value = true;
          })
          canvasDom.addEventListener('mouseout', function () {
            focusDraw.value = false;
          })
        }
      })
    }
    if (!WIN) {
      WIN = window;
      addEventListener('keydown', handleKeyDown);
    }
    console.log("回显数据", dataMap);

  })
}

// 保存
const Save = async (cb: Function) => {
  fixPosition();
  // 计算相邻边
  const shapesInfo = dataList.value.map((item) => { 
    const x = item.momcolumnnumber;
    const y = item.momlinenumber;
    return {
      id: item.id,
      type: item.type,
      momkzjsketchid: item.momkzjsketchid,
      points: item.points.map((p) => { return [p[0] + x, p[1] + y] }),
    }
  }).filter(item => item.type !== "tipline");
  const spliceCalc = new SpliceCalc(shapesInfo,3);
  const result = spliceCalc.findAllAdjacencies();
  console.log("相邻边结果", result);

  // 遍历相邻结果，根据结果中的shapeAId 和 shapeBId 去dataMap中取出对应的两项数据。
  // 然后根据两项数据比较其中momrequirednumber小的一项的值，计算result中所有项次得出的momrequirednumber值累加
  let totalbuttwelds = 0;
  result.forEach((item) => {
    const shapeA = dataMap[item.shapeAId];
    const shapeB = dataMap[item.shapeBId];
    if (shapeA && shapeB) {
      let reqArr = [];
      // 如果item.type === "kong"，则这一个图形不参与对接焊口取值
      if (shapeA.type === "kong" || shapeB.type === "kong") {
        reqArr = [];
      }
      // 如果两个都是异种钢,则不计算
      else if (shapeA.yzg && shapeB.yzg && shapeA.yzg === shapeB.yzg) {
        reqArr = [];
      }
      // 如果两个都是气割，则不计算
      else if (shapeA.type === "gas" && shapeB.type === "gas") {
        reqArr = [];
      } else {
        // 根据画布高度比例和y坐标差值估算焊口数  
        const hRatio = drawConfig.hRatio;
        const yDiff = Math.min(item.edgeA.length,item.edgeB.length);
        const estimatedButtwelds = Math.round(yDiff/hRatio);
        reqArr.push(estimatedButtwelds);
      }
      // 只有当reqArr不为空时才计算最小值并累加
      if (reqArr.length > 0) {
        const minValue = Math.min(...reqArr);
        console.log("最小焊口数", minValue);
        totalbuttwelds += minValue;
      } 
    }
  });
  console.log("对接焊口总数,相邻", totalbuttwelds);
  DRAW.value.setJSONData();
  // 校验通过
  const zdhList: any[] = [];
  const PublicCopyData: any[] = [];
  const yzgblData: any = {}; // 异种钢备料数据
  const yzgzdhData: any = {}; // 异种钢焊接数据

  dataList.value.forEach((item) => {
    // 字段补齐
    if (item.type === "gas") { // 气割管
      if (item.copydata && item.gasCode) {
        const _copydata = {
          "momrequiredlength": item.gasCode,
          "momlinenumber": item.hide ? item._y : (item.momlinenumber || 0),
          "momcolumnnumber": item.hide ? item._x : (item.momcolumnnumber || 0),
          "rotate": item.rotate || 0,
          "flip": item.flip || 0,
          "momformationnumber": item.momsplicingscreenorder || "",
          "momformationcode": item.momsplicingscreengroup || "",
          momgraphdata: item.momgraphdata,
          iscommonsection: item.iscommonsection, // 是否共用段 0 否 1 左 2 右
          isborrow: item.isborrow, // 是否借用 0 否 1 是
          momby5: item.momby5, 
          id: item._id,
          borrowweldid: item.borrowweldid,
        };
        dataMap[item.parent].copydata?.splice(item.gasCode - 1, 1, _copydata);

      }
    } else if (item.type === "tipline") {
      const obj: any = {
        ...item,
        source: 0, // 来源 0 图纸 1 表格添加
        momformationnumber: item.momsplicingscreenorder,
        momformationcode: item.momsplicingscreengroup,
        momspacingside: item.momrequirednumber, // 根数
      };
      // 放置到PublicCopyData中
      PublicCopyData.push(obj);
    } else {
      const blList: any[] = [];
      let parentData:any = null;
      const blDataSource = [item, ...(item.otherData || [])];
      blDataSource.forEach((item, index) => {
        const blobj = {
          ...item,
          dataItemList: [],
          momscreennumber: headData.gysl,
          momjobnumber : item.isborrow === 1 ?  item.momjobnumber : headData.momjobnumber,
          mompartdrawingno : item.isborrow === 1 ?  item.mompartdrawingno : headData.mompartsdrawingnumber,
          momcomponentdrawingno: item.isborrow === 1 ? item.momcomponentdrawingno : headData.compNo.drawing,
          momdesignnumber: item.momrequirednumber,
          mommaterial: item.material.mommaterial, // 材质规格
          momdiameter: item.material.momdiameter,
          momwallthickness: item.material.momwallthickness,
          momblankinglength: Math.round(item.momrequiredlength), // 备料中的momblankinglength就是落料长度（需要四舍五入取整数）
          momconversionseq1: item.isAssemblyPipe ? "装配" : "",
          momconversionseqnumber1: item.isAssemblyPipe ? item.momrequirednumber : "",
        }
        if (item.type !== "kong") {
          blList.push(blobj);
        } else {
          totalbuttwelds += item.buttweldjointcount;
        }

        const zdhobj: any = {
          ...item,
          id: item._id,
          momscreennumber: item.momby6 ? 1 : headData.gysl,
          momjobnumber : item.isborrow === 1 ?  item.momjobnumber : headData.momjobnumber,
          mompartdrawingno : item.isborrow === 1 ?  item.mompartdrawingno : headData.mompartsdrawingnumber,
          momcomponentdrawingno:item.isborrow === 1 ? item.momcomponentdrawingno : headData.compNo.drawing,
          mommaterial: item.material.mommaterial, // 材质规格
          momdiameter: item.material.momdiameter,
          momwallthickness: item.material.momwallthickness,
          momkzjsketchid: item.momkzjsketchid, // 文件id
          momdirection: headData.direction ? 0 : 1, // 图纸方向 0 横向 1 纵向
          momindentationdistance: ratioVal.value, // 渲染比例
          comments: headData.momremark,
          momdatumterminal: drawConfig.momdatumterminal, // 基准端
          points: null,
          material: null,
        };
        // 如果momgraphdata不是字符串就用JSON转为字符串
        if (zdhobj.momgraphdata && typeof zdhobj.momgraphdata !== "string") {
          zdhobj.momgraphdata = JSON.stringify(zdhobj.momgraphdata);
        }
        // 如果有挖孔，计算挖孔数   左= 根数*1  中 = 根数*2  右= 根数*1
        // 其中 挖孔位置 location 0|1|2 ,根数numberr
        if (zdhobj.holeInfoList && zdhobj.holeInfoList.length > 0) {
          zdhobj.weldingRecordList = zdhobj.weldingRecordList || [];
          zdhobj.weldingRecordList.push(
            ...zdhobj.holeInfoList.map((hole: any) => { 
            const momholecount = hole.location == 1 ? hole.number * 2 : hole.number;
            totalbuttwelds += momholecount;
            return {
              momholecount,
              momweldlength: 0,
              momweldcount: 0,
              ...hole
            }
            })
          );
        }
        console.log("对接焊口总数。挖孔", totalbuttwelds);

        if (item.yzg) {
          const yzgblobj = yzgblData[item.yzg] || {};
          // 长度累加、材质拼接
          yzgblobj.momrequiredlength = yzgblobj.momrequiredlength ? yzgblobj.momrequiredlength + item.momrequiredlength : item.momrequiredlength;
          yzgblobj.momdesignlength = yzgblobj.momdesignlength ? yzgblobj.momdesignlength + item.momdesignlength : item.momdesignlength;
          yzgblobj.mommaterial = yzgblobj.mommaterial ? yzgblobj.mommaterial + "," + item.material.mommaterial : item.material.mommaterial;
          yzgblobj.momspecification = yzgblobj.momspecification ? yzgblobj.momspecification + "," + item.momspecification : item.momspecification;
          yzgblData[item.yzg] = { ...blobj, ...yzgblobj };

          const obj = yzgzdhData[item.yzg] || {
            mommaterial: "",
            momspecification: "",
            momgraphdata: [],
            momrequiredlength: 0,
            momdesignlength: 0,
          };
          // 长度累加、材质拼接
          obj.momrequiredlength += item.momrequiredlength;
          obj.momdesignlength += item.momdesignlength;
          obj.mommaterial += "," + item.material.mommaterial;
          obj.momspecification += "," + item.momspecification; //规格
          obj.momgraphdata.push(zdhobj);
          yzgzdhData[item.yzg] = { ...zdhobj, ...obj };
        } else if (index > 0) {
          parentData.childList = parentData.childList || [];
          parentData.childList.push(zdhobj);
          zdhobj.dataItemList = blList;
        } else {
          if (item.type !== "kong") { 
            zdhobj.dataItemList = blList;
          }
          parentData = zdhobj;
          zdhList.push(zdhobj);
          zdhobj.otherData = null;
        }
      });
    }
  })
  // 处理异种钢
  for (const key in yzgblData) {
    yzgzdhData[key].blList = [yzgblData[key]];
    zdhList.push(yzgzdhData[key]);
    // 去掉 mommaterial 、momdiameter、momwallthickness字段的第一个逗号
    yzgzdhData[key].mommaterial = yzgzdhData[key].mommaterial.slice(1);
    yzgzdhData[key].momspecification = yzgzdhData[key].momspecification.slice(1);
    // 异种钢的数据在存的时候将momgraphdata字段用来存拼接项的自动焊图纸数据
    yzgzdhData[key].momgraphdata = JSON.stringify(yzgzdhData[key].momgraphdata);
  }
  // 把PublicCopyData放到zdhList中第一项的copydata中
  if (PublicCopyData.length > 0 && zdhList.length > 0) {
    zdhList[0].copydata = (zdhList[0].copydata || []).concat(PublicCopyData);
  }

  // 为每一项添加图片文件id
  const _elLoading = ElLoading.service({ text: '正在生成图形图片...' });

  // 自动焊长度四舍五入取整
  zdhList.forEach((item: any) => {
    if (item.type === "rect" || item.type === "gasrect") {
      item.momrequiredlength = Math.round(item.momrequiredlength);
    }
  });
  
  // 上传图片函数
  const uploadImage = async (dataURL: string): Promise<string> => {
    return new Promise((resolve, reject) => {
      // 将DataURL转换为Blob
      const arr = dataURL.split(',');
      const mime = arr[0].match(/:(.*?);/)?.[1] || 'image/png';
      const bstr = atob(arr[1]);
      let n = bstr.length;
      const u8arr = new Uint8Array(n);
      while (n--) {
        u8arr[n] = bstr.charCodeAt(n);
      }
      const blob = new Blob([u8arr], { type: mime });
      
      // 创建FormData并上传
      const formData = new FormData();
      formData.append('files', blob, 'shape.png');
      
      $post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData, {}, {
        headers: { 'Content-Type': 'multipart/form-data' }
      })
        .then((res) => {
          resolve(res);
        })
        .catch((error) => {
          reject(error);
        });
    });
  };

  // 绘制图形并上传图片
  try {
    if (zdhList.length > 0) {
      const shapDataMap = await LIAODANLOOK.value.renderFixedData(deepClone(zdhList));
      console.log("shapDataMap", shapDataMap);
      // 创建一个异常终止程序
      const allImage = shapDataMap[''].data;
      const allFileId = await uploadImage(allImage)
      // 为每个需要添加图片的项生成图片
      for (const item of zdhList) {
        // 跳过不需要添加图片的项（如孔组件等）
        if (item.type !== 'rect' && item.type !== 'gasrect') {
          continue;
        }

        if (shapDataMap && shapDataMap[item._id || item.id]) {
          const dataURL = shapDataMap[item._id || item.id].data;
          // 上传图片并获取文件id
          const fileId = await uploadImage(dataURL);
          // 添加zdhImageId字段
          item.zdhImageId = fileId;
          item.generalImageId = allFileId;
        }
      }
    }
  } catch (error) {
    console.error('生成或上传图片失败:', error);
    ElMessage.error('生成或上传图片失败，请重试');
    _elLoading.close();
    return;
  }
  
  _elLoading.close();
  
  const body = {
    ssbjid: headData.ssbjid,
    momjobnumber: headData.momjobnumber,
    mompartdrawingno: headData.mompartsdrawingnumber,
    mompartdrawingname: headData.mompartsdrawingname,
    mompartorderplanid: headData.id,
    momcomponentdrawingno: headData.compNo.drawing,
    source: 0, // 来源 0 图纸 1 表格添加
    zdhList,
    totalbuttwelds: totalbuttwelds * headData.gysl, // 对接焊口数*设计数
  }
  const _loading = ElLoading.service({ text: '正在查询拼屏形式...' })
  const _dataList = zdhList.filter(v => (v.type === "rect" || v.type === "gasrect") && v.isAssemblyPipe !== 1);
  // 获取类型为kong的数据，如果获取到的数据childList不为空数组。则将childList中的数据添加到_dataList中
  zdhList.filter(v => v.type === "kong" && v.childList && v.childList.length > 0).forEach(v => { 
    _dataList.push(...v.childList);
  })
  return Promise.all(_dataList.map((item: any) => {
    return querySplitScreen(item);
  })).then((arr) => {
    _loading.close();
    let str = "";
    arr.forEach((v: any, i: number) => {
      if ((v.data === null || v.data === "") && (_dataList[i].momsplicingscreenform === "" || _dataList[i].momsplicingscreenform === null)) {
        str += `根数（${_dataList[i].momrequirednumber}）节距（${_dataList[i].momsectiondistance}）；`
        _dataList[i].momsplicingscreenform = "";
      } else if(v.data && v.data.momsplicingscreenform){
        _dataList[i].momsplicingscreenform = v.data.momsplicingscreenform;
      }
    })
    if (str) {
      str += "的拼屏形式未找到";
      ElMessageBox.confirm('保存失败！' + str + '是否手动录入？', '系统提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      }).then((res) => {
        SPLICINGEDIT.value.init(body);
      }).catch(() => {
        ElMessage.info('取消提交');
      })
    } else {
      $post("/api/dgmompt/dgmomgl/v1.0/Material/addOnlineBlankingSheet", body).then((res: any) => {
        ElMessage.success('保存成功');
        loadData();
        cb && cb();
        isSave.value = true;
      })
    }
  })
}

// 初始化
function init(row: any) {
  Object.assign(headData, row);
  // 获取版本号判断是否需要更新
  $post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/findBjBBList", {
    "drawing": row.mompartsdrawingnumber,
  }).then((res: any) => {
    const list = res.data.map((v: any) => v.ssbjbb);
    if (list && list.length > 0) {
      const lastVersion = row.momby16 || list[list.length - 1];
      if (row.isupgrade) {
        let str = "";
        if (row.momby6 === "") {
          str = `当前未绑定编制版本，将更新为版本${lastVersion}`
        } else {
          str = `当前编制版本为${row.momby6}，是否更新到${lastVersion}版本？`
        }
        ElMessageBox.confirm(str, '系统提示', {
          confirmButtonText: '更新',
          cancelButtonText: '继续编制',
          type: 'warning',
        }).then(() => {
          $post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateBjBB", {
            "momjobnumber": row.momjobnumber,
            "ssbjbb": lastVersion,
            "mompartsdrawingnumber": row.mompartsdrawingnumber,
          }).then(() => {
            ElMessage.success('已更新版本');
            row.momby6 = lastVersion;
            getSelectData();
          });
        }).catch(() => {
          getSelectData();
        });
      } else {
        getSelectData();
      }
    } else {
      ElMessage.warning("未查询到零件清单！")
    }
  })
}
// 获取下拉列表数据
const getSelectData = () => {
  ElLoading.service({ text: "加载中..." });
  Promise.all([
    getPartList(),
    getMaterial(),
  ]).then(() => {
    ElLoading.service().close();
    visible.value = true;

  }).catch(() => { ElLoading.service().close() });
}
// 获取零件列表
const getPartList = () => {
  partOptLoading.value = true;
  partOpt.value = [];
  return $post('/api/dgmompt/dgmomgl/v1.0/Material/queryGpComponentList', {
    ssbjguid: headData.ssbjid,
    partplanid: headData.id
  }, false).then((res: any) => {
    partOpt.value = res.data;
    partOptLoading.value = false;
  })
}
// 获取材质规格
const getMaterial = () => {
  return $post('/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialByConditions', {
    partdrawingno: headData.mompartsdrawingnumber,
  }, false).then((res: any) => {
    res.data.forEach((v: any) => {
      v.label = v.mommaterial + ' / φ' + v.momdiameter + "×" + v.momwallthickness;
    })
    MaterialOpt.value = res.data;
  })
}

// 查询分屏形式
const querySplitScreen = (data: DrawItem) => {
  return $post('/api/dgmompt/dgmomgl/v1.0/Material/querySplitScreenByCondition', {
    momsectiondistance: data.momsectiondistance, // 节距
    momrootnumber: data.momrequirednumber, // 根数
  }, {}, { headers: { Repeat: false } }, false)
}

/* ✨ 数据处理 */


/**
 * 数据转换（将响应数据转换为可渲染数据，添加到dataMap）
 * @param v 数据项
 * @param blData 备料数据
 */
function transformData(v: any, arrd?: any[], add = true) {
  const blList = arrd || v.dataItemList || [];
  StrToNum(v); // 处理字符串数字

  // 如果是今天之前创建的数据
  if (new Date(v.create_date).getTime() < new Date('2025-11-10T03:10:49.945Z').getTime()) {
    // 兼容旧的copydata数据
    console.log("兼容旧据", v.create_date);

    v.create_date = new Date().toISOString();
    if (!Array.isArray(v.copydata)) {
      v.copydata = v.copydata ? [v.copydata] : [];
      v.copydata.forEach((item: any) => {
        item.type = "gas";
        item.momspacingside = "gas";
        item.momgraphdata = {};
      })
    }
    if (v.momholeassemblyno) {
      v.type = "kong";
    } else if (v.copydata && v.copydata.length > 0) {
      v.type = "gasrect";
      v.copydata.forEach((item: any) => {
        item.type = "gas";
        item.momspacingside = "gas";
        item.momgraphdata = {};
        item.create_date = new Date().toISOString();
      })
    } else {
      v.type = "rect"
    }
  }

  const groupjson = v.momgraphdata;
  const shapeType = (groupjson && groupjson.attrs && groupjson.attrs.shapeType) || "";
  if (groupjson && groupjson.attrs) {
    Object.assign(v, {
      ...groupjson.attrs,
      type: v.type,
      id: v.id,
      parent: v.parent,
    });
  }
  v.type = v.type ? v.type : shapeType;
  // gasrect 没有生成json数据
  if (!v.type && v.copydata && v.copydata.length > 0) {
    v.type = "gasrect";
    v.momgraphdata = `{"attrs": {"shapeType": "${v.type}", "zindex": 0, "id": "${v.id}","x": ${v.momcolumnnumber},"y":${v.momlinenumber}}}`
  }

  headData.direction = v.momdirection === 1 ? false : true; // 如果用v-if会导致修改图纸方向后会丢失Draw实例
  v.momkzjsketchid = v.momweldingattachmentid || v.momkzjsketchid;
  v.momdatumterminal = drawConfig.momdatumterminal;
  if (v.rotate === 1) {
    v.rotate = 180;
  }
  if (v.type === "gas" && v.flip === 1) {
    // 上下颠倒矩形
    // 将左、右倾斜角翻转；气割上、下边长翻转；
    if (v.momlefttiltdirection === 1) {
      v.momlefttiltdirection = 2;
    } else if (v.momlefttiltdirection === 2) {
      v.momlefttiltdirection = 1;
    }
    if (v.momrighttiltdirection === 1) {
      v.momrighttiltdirection = 2;
    } else if (v.momrighttiltdirection === 2) {
      v.momrighttiltdirection = 1;
    }
    v.momgascuttingform = v.momgascuttingform?.split('+').reverse().join('+');
    v.gasTop = Number(v.momgascuttingform?.split('+')[0]);
    v.gasTopLen = v.gasTop;
    v.gasBottom = Number(v.momgascuttingform?.split('+')[1]);
    v.gasBottomLen = v.gasBottom;
  }
  if (v.type === "gas") {
    v.action = deepClone(drawConfig.action["gas"]);
  } else if (v.type === "kong") {
    v.action = deepClone(drawConfig.action["kong"]);
  } else {
    v.action = deepClone(drawConfig.action["rect"]);
    v.rotate = 0;
  }
  if (v.type !== "gas" && v.type !== "tipline") {
    headData.momremark = v.comments || "";
  }
  if (v.momsplicingscreengroup) {
    v.action.includes("disband") ? "" : v.action.push("disband");
  }
  if (v.yzg) {
    v.action.includes("unsplice") ? "" : v.action.push("unsplice");
  }
  // 孔组件
  if (v.type === "kong") {
    // 孔组件没有做备料，直接令设计长度等于实际长度
    v.momdesignlength = v.momrequiredlength;
    v.dataItemList = [];
    blList.length = 0;
    v.kongType = v.momkzjsketchid ? 1 : 0;
    if (v.kongType === 0) {
      v.kongLeftDistance = v.kongLeftDistance || v.momrequiredlength / 2;
      v.kongRightDistance = v.kongRightDistance || v.momrequiredlength / 2;
    }
    if (v.weldingRecordList && v.weldingRecordList.length > 0) {
      v.weldingRecordList = v.weldingRecordList.filter((weldingitem: any) => !weldingitem.momholecount )
      v.weldingNumber = v.weldingRecordList.length;
      v.totalWeldingLength = 0;
    }
  }

  if (v.momgascuttingform) {
    v.gasTop = Number(v.momgascuttingform.split('+')[0]);
    v.gasTopLen = v.gasTop;
    v.gasBottom = Number(v.momgascuttingform.split('+')[1]);
    v.gasBottomLen = v.gasBottom;
    if (v.momweldingposition3) {
      v.momweldingLeftLen = v.gasTopLen - v.momweldingposition3 - v.momweldingposition1;
    }
    if (v.momweldingposition4) {
      v.momweldingRightLen = v.momrequiredlength - v.gasTopLen - v.momweldingposition4 - v.momweldingposition2;
    }
  }

  // 材质规格还原
  if (v.momspecification && v.type !== "kong") {
    const spec = v.momspecification.replace('φ', '').split('×');
    v.material = {
      mommaterial: v.mommaterial,
      momdiameter: spec[0],
      momwallthickness: spec[1],
      label: v.mommaterial + ' / ' + v.momspecification,
    }
  }

  // 补全备料中携带的信息
  const ele = blList[0];
  if (ele) {
    v.momleftmargin = ele.momleftmargin;
    v.momrightmargin = ele.momrightmargin;
    v.momuppermargin = ele.momuppermargin;
    v.momlowermargin = ele.momlowermargin;
    v.momdesignlength = ele.momdesignlength;
    if (v.momlowermargin || v.momuppermargin) {
      v.marginType = 0;
    } else {
      v.marginType = 1;
    }
  } else {
    // console.log("没有携带备料信息",v);
  }
  

  const item = createItem(v);

  if (item.type === "gasrect") {
    // 取一个颜色
    item.gasColor = gasColors[0];
    gasColors.shift();
    // 创建气割数据
    generateGasData(item);
  } else if (item.copydata && item.copydata.length > 0 && item.type !== "gas") {
    generateGasData(item);
  }
  if (add) {
    dataMap[item.id] = item; // 添加到map
  }
  return item;
}

// 生成气割数据 data：父元素数据。 父元素有个copydata数组，气割数据的copydata会指向父元素中的copydata，由于只能修改父元素参数，所以每次渲染会根据父元素的copydata重新生成气割数据。
function generateGasData(data: DrawItem) {
  if (!data.copydata || data.copydata.length === 0 && data.type === "gasrect") {
    // 创建copydata
    data.copydata = [
      {
        "type": "gas",
        "momrequiredlength": 1,
        "momlinenumber": data.momlinenumber || 0,
        "momcolumnnumber": data.momcolumnnumber || 0,
        "rotate": 0,
        "flip": 0,
        "gasCode": 1,
        "momformationnumber": "",
        "momformationcode": "",
        "iscommonsection": data.iscommonsection,
        "isborrow": data.isborrow,
        // 借用的，共用段是1，则显示第一段，共用段是2，则显示第二段
        "hide": data.isborrow === null ? false : (data.isborrow === 1 ? data.iscommonsection === 2 : data.iscommonsection === 1),
      },
      {
        "type": "gas",
        "momrequiredlength": 2,
        "momlinenumber": data.momlinenumber || 0,
        "momcolumnnumber": data.momcolumnnumber || 0,
        "rotate": 0,
        "flip": 0,
        "gasCode": 2,
        "momformationnumber": "",
        "momformationcode": "",
        "iscommonsection": data.iscommonsection,
        "isborrow": data.isborrow,
        "hide": data.isborrow === null ? false : (data.isborrow === 1 ? data.iscommonsection === 1 : data.iscommonsection === 2),
      }
    ];
  }

  // 复制父元素数据生成气割管数据
  data.copydata?.forEach(item => {
    item.iscommonsection = data.iscommonsection;
    item.momgraphdata = typeof item.momgraphdata === "string" ? JSON.parse(item.momgraphdata) : {};
    const groupjson = item.momgraphdata;
    const shapeType = groupjson && groupjson.attrs && groupjson.attrs.shapeType;
    item.type = item.type ? item.type : shapeType;
    if (item.type === "gas") {
      const _data = createItem(data);
      _data.parent = data.id;
      _data.active = false;
      _data.type = "gas";

      _data.gasCode = item.momrequiredlength;
      _data.rotate = item.rotate;
      _data.flip = item.flip;
      _data.momlinenumber = item.momlinenumber;
      _data.momcolumnnumber = item.momcolumnnumber;
      _data.momsplicingscreenorder = item.momformationnumber;
      _data.momsplicingscreengroup = item.momformationcode;
      _data.momby5 = item.momby5;
      _data.borrowweldid = item.borrowweldid;
      _data._id = item.id;
      _data._x = _data._x || item.momcolumnnumber; // 原始位置，隐藏的那段管子原始位置不能变，避免影响到共用的地方
      _data._y = _data._y || item.momlinenumber;
      _data.hide = data.isborrow === null ? false : (data.isborrow === 1 ? item.iscommonsection !== _data.gasCode : item.iscommonsection === _data.gasCode);
      transformData(_data, []);
    } else if (item.type === "tipline") {
      const _data = createItem(item);
      _data.type = "tipline";
      _data.momgraphdata = item.momgraphdata;
      _data.active = false;
      _data.momsplicingscreenorder = item.momformationnumber;
      _data.momsplicingscreengroup = item.momformationcode;
      _data.momrequirednumber = item.momspacingside || 10;
      transformData(_data, []);
    }
  })
  data.copydata = data.copydata.filter(item => item.type === "gas");
}

/**
 * 清空画板,计算图形坐标参数缩放比例
 */
function calcParams() {
  DRAW.value.reset();// 清空画板
  //记录x坐标的最大最小值和y坐标的最大最小值，最后根据x、y的最值算出整个图的宽度、高度
  let maxX = 0, minX = 0, maxY = 0, minY = 0;
  const gasremark: any[] = [];
  dataList.value.forEach(item => {
    // 计算points坐标信息
    const _x = item.momcolumnnumber, _y = item.momlinenumber, _width = widthCalc(item.momrequiredlength), _height = heightCalc(item.momrequirednumber);
    const _l = item.momlefttiltdirection, _r = item.momrighttiltdirection;
    const offset = Math.tan(0.3) * _height;
    // _x , _y 左上角坐标  _width, _height 长宽 _l, _r 左右是否倾斜（0 直线 1 左倾 2 右倾）倾斜时对下顶点进行偏移
    const points = [
      [0, 0],
      [_width, 0],
      [_width, _height],
      [0, _height],
    ];
    if (_l === 1) { // 左侧左倾斜
      points[3][0] += offset;
    } else if (_l === 2) { // 左侧右倾斜
      points[3][0] -= offset;
    }
    if (_r === 1) { // 右侧左倾斜
      points[2][0] += offset;
    } else if (_r === 2) { // 右侧右倾斜
      points[2][0] -= offset;
    }
    item.points = points;
    item.points.forEach(p => {
      if (p[0] + _x > maxX) {
        maxX = p[0] + _x;
      }
      if (p[0] + _x < minX) {
        minX = p[0] + _x;
      }
      if (p[1] + _y > maxY) {
        maxY = p[1] + _y;
      }
      if (p[1] + _y < minY) {
        minY = p[1] + _y;
      }
    });
    if (item.momgascuttingform && item.gasTop) {
      const gasTop = item.gasTop * wRatio.value * Math.pow(-1, (item.gasCode || 0) + 1);
      item.offsetX = _width - gasTop;
      item.offsetY = _height;
    }

    // 生成气割备注
    if (item.type === "gasrect" && item.momgascuttingform) {
      const [_gasTop, _gasBottom] = item.momgascuttingform.split('+').map(v => Number(v));
      gasremark.push({
        text: `L=${item.momrequiredlength}(${item.momrequirednumber}根)，气割上边长：${_gasTop}，气割下边长：${_gasBottom}；`,
        color: item.gasColor + "AF",
      });
    }
  })
  // 计算图的宽度、高度
  // const width = maxX - minX;
  // const height = maxY - minY;
  // console.log("绘制前", "宽度：", width, "高度：", height);
  // 记录数据，用于撤回操作

  // 截取当前的步数之前的数据
  backData = backData.filter((v, i) => i <= backStep.value);
  backStep.value = backData.length - 1;

  // 存储
  backStep.value = backStep.value + 1;
  backData.push(deepClone(dataMap));
  // 限制存储数量
  if (backData.length > 8) {
    backData.shift();
    backStep.value = backStep.value - 1;
  }

  headData.gasRemark = gasremark;

}
/**
 * 坐标修正，获取画板的坐标，如果画板的x、y坐标不等于0，则修正坐标
 */
function fixPosition() { 
  const Stage = DRAW.value.Stage;
  const offsetX = Stage.x();
  const flagX = offsetX !== 0;
  const offsetY = Stage.y();
  const flagY = offsetY !== 0;
  // 修正坐标
  dataList.value.forEach(item => {
    if (flagX) {
      item.momcolumnnumber = item.momcolumnnumber + offsetX ;
    }
    if (flagY) {
      item.momlinenumber = item.momlinenumber + offsetY ;
    }
  });
}

/**
 * 旧数据行号列号转化坐标位置，计算出wRatio
 */
function lineAndCloTransform() {
  const data = dataList.value;
  const map: { h: number[][], w: number[][] } = { h: [], w: [] };
  data.forEach(item => {
    if (item.momlinenumber !== null && item.momcolumnnumber !== null) {
      const col = item.momcolumnnumber, line = item.momlinenumber;
      map.h[line] = map.h[line] || [];
      map.h[line][col] = heightCalc(item.momrequirednumber); // 管子根数和高度可以相互转换
      map.w[line] = map.w[line] || [];
      map.w[line][col] = item.momrequiredlength; // 管子长度和宽度可以相互转换
    }
  });
  data.forEach(item => {
    const col = map.w[item.momlinenumber].slice(0, item.momcolumnnumber).reduce((acc, cur) => (acc + (cur || 0)), 0);
    const line = map.h.slice(0, item.momlinenumber).reduce((acc, cur) => (acc + (Math.max(...cur) || 0)), 0);
    item.momcolumnnumber = col;
    item.momlinenumber = line;
    item.create_date = new Date().toISOString(); // 更新创建时间
  })
  // const lenArr = map.w.map((line: number[]) => line.reduce((acc, cur) => acc + cur * 1, 0)).filter(v => v);
  // const maxLen = Math.max(...lenArr)
  // const container = DRAW.value.DRAW;
  // drawConfig.wRatio = (0.9 * container.offsetWidth - 6 * drawConfig.padding) / maxLen;
  data.forEach(item => {
    item.momcolumnnumber = widthCalc(item.momcolumnnumber);
  });

  // console.log("画板宽度", container.offsetWidth, "最大管子长度", maxLen);
}

/* ✨ 图形操作 */


// 点击图像
function clickItem(id: any, e: any) {
  selectedId.value = id;
  let data = dataMap[id];
  if (!data) {
    console.log("未找到数据");
    console.log(id, dataMap);
  } else {
    data.active = !data.active;
  }

  // 编组时的点击
  groupFormAble.value = true;
  if (groupAble.value) {
    if (data.momsplicingscreengroup) {
      ElMessage.warning("此图已经编组！");
      data.active = false;
    } else if (data.type !== "rect") { 
      ElMessage.warning("只能选择次大屏进行编组！");
      data.active = false;
    } else {
      groupForm.momsplicingscreenorder = groupMap.get(id) || "";
      groupFormAble.value = false;
      groupVisible.value = true;
    }
  } else {
    // 如果不是多选模式
    if (!e.evt.altKey) {
      dataList.value.forEach(v => {
        v.active = v.id === id;
      })
    }
  }

  if (data?.type === "gas") {
    data = dataMap[data.parent];
  }
  if (editParmasAble.value) {
    selections.value = data;
    PARAMSFORM.value && PARAMSFORM.value.setDefaultData(data);
  } else {
    ElMessage.warning("请先保存编辑的参数！");
  }

}

/**
 * 基准端对齐
 */
function baseAlign(data: DrawItem[], _of = 0) {
  let maxOffset = 0; // 最大偏移值
  const _baseMpa: any = {
    "左": '1',
    "右": '2',
  }
  const base = _baseMpa[drawConfig.momdatumterminal];
  let _offset = 0; // 实际偏移量
  const _offsets: number[] = [0];
  if (data.length > 0) {
    let preItem = data[0];
    data.forEach((v, index: number) => {
      const _preHeight = heightCalc(preItem.momrequirednumber);
      const preRealOffset = _preHeight * Math.tan(0.3) - _of; // 上一行的实际偏移量
      if (base === '1') {
        const preslope = preItem.momlefttiltdirection * 1;
        // 左基准
        switch (preslope) {
          case 0:

            break;
          case 1:
            _offset += preRealOffset; // 右移
            break;
          case 2:
            _offset -= preRealOffset; // 左移
            break;

          default:
            break;
        }
      } else if (base === '2') {
        const preslope = preItem.momrighttiltdirection * 1;
        // 右基准
        switch (preslope) {
          case 0:

            break;
          case 1:
            _offset += preRealOffset; // 右移
            break;
          case 2:
            _offset -= preRealOffset; // 左移
            break;

          default:
            break;
        }
      }
      if (Math.abs(_offset) > maxOffset) {
        maxOffset = _offset;
      }
      v.momcolumnnumber += _offset;
      preItem = v;
      _offsets.push(_offset);
    });
  }
}
// 宽度比例计算
function changeWRatio(val: number) { 
  calcParams();
  nextTick(() => { 
    DRAW.value.createGrid();
    DRAW.value.parseData();
  })
}
// 添加数据
function openAdd() {
  if (!headData.compNo.id) {
    ElMessage.warning("请先选择图号！");
    return;
  }
  PARAMSMODAL.value.init();
}
// 删除数据
function deleteItem(id: string) {
  const item = dataMap[id];
  if (item.momsplicingscreengroup) {
    ElMessage.warning("请先解除编组再删除！");
    return;
  }
  if (item.type === "gasrect") {
    const ids = dataList.value.map(item => item.parent === id ? item.id : null);
    ids.forEach(id => {
      if (id) {
        delete dataMap[id];
      }
    });
  } else if (item.type === "gas") {
    const parent = item.parent;
    
    const parentItem = dataMap[parent];
    if (parentItem.copydata) {
      const data = parentItem.copydata;
      parentItem.copydata = data.filter(hole => hole.momrequiredlength !== item.gasCode);
      if (parentItem.copydata?.length === 0 || parentItem.iscommonsection === 1 || parentItem.iscommonsection === 2) {
        console.log("移除父级气割管");
        delete dataMap[parent];
        // 移除parent相同的项次
        dataList.value.forEach(v => {
          if (v.parent === parent) {
            delete dataMap[v.id];
          }
        })
      }
    }
  }
  delete dataMap[id];
  // calcParams();
}
// 复制行
function copyItem(id: string) {
  const orgin = dataMap[id];
  if (orgin.type === "gas") {
    // 如果是gas就复制父级
    id = orgin.parent;
  }
  const item = createItem(dataMap[id]);
  item.copydata = [];
  generateGasData(item);
  
  item.momcolumnnumber += 4;
  item.momlinenumber += 4;
  item.active = false;
  dataMap[item.id] = item;
  calcParams();
}
// 气割详情
function gasDetail() {
  GASMODAL.value.init();
}

// 异种钢拼接
function splicingScreen() {
  if (selectedList.value.length < 2) {
    ElMessage.warning("请选择两个或两个以上图！");
    return;
  }
  // 材质map，如果同材质，不允许做异种钢拼接
  const materialMap = new Map<string, DrawItem>();
  let flag = "", num = 0;
  selectedList.value.some((item) => {
    const label = item.material?.label || "";
    num = num || item.momrequirednumber;
    if (item.yzg) {
      flag = "存在已拼接的异种钢！请先拆解";
    }
    if (item.type !== "rect") {
      flag = "异种钢拼接只能拼接次大屏！";
    }
    if (item.momrequirednumber !== num) {
      flag = "只能拼接相同管子根数的次大屏！";
    }
    if (item.momsplicingscreengroup) {
      flag = "不能拼接已编组的次大屏！";
    }
    if (label === "") {
      flag = "没有材质信息！";
    } else if (materialMap.has(label)) {
      // flag = `材质规格【${label}】重复，不允许拼接！`;
    } else {
      materialMap.set(label, item);
    }
    return !!flag;
  });
  if (flag) {
    ElMessage.warning(flag);
    return;
  }
  // 选中项按 momcolumnnumber 大小值排序，然后根据坐标组points中的x坐标进行拼接
  selectedList.value.sort((a, b) => a.momcolumnnumber - b.momcolumnnumber);
  let x = 0, y = 0;
  selectedList.value.forEach((item, index) => {
    if (index > 0) {
      item.momcolumnnumber = x;
      item.momlinenumber = y;
    }
    x = item.points[1][0] + item.momcolumnnumber;
    y = item.momlinenumber;
  });
  const code = String.fromCharCode(asciiCode);
  asciiCode++;
  // 给每一项设置一个编组名称、编组号
  selectedList.value.some((item, index) => {
    item.yzg = `异种钢${code}`;
    item.action.includes("unsplice") ? "" : item.action.push("unsplice");
  });
  // 重新渲染
  DRAW.value.parseData();
}

/* ✨ 菜单操作栏 */

const groupVisible = ref(false); // 是否显示编组
const groupAble = ref(false); // 是否正在编组
const groupMap = new Map<string, string>(); // 编组数据 id:编号
const selectedId = ref(""); // 选中项id
const groupForm = reactive({
  momsplicingscreengroup: "", // 编组名称
  momsplicingscreenorder: "", // 编组顺序
}); // 编组表单
const groupFormAble = ref(false); // 编组表单是否可见
// 点击编组按钮
function onGroup() {
  //编组后放到一个新的group中，这个group可以点击拖动，但是其内的子级group不能拖动，
  groupAble.value = true;
  // 取消选中项
  selectedList.value.forEach(item => {
    item.active = false;
  });
  selections.value = null;
  selectedId.value = "";
  groupForm.momsplicingscreengroup = String.fromCharCode(asciiCode);
  DRAW.value.parseData();
}
// 编组号输入
function groupInput(val: string) {
  if (selectedId.value) {
    const data = dataMap[selectedId.value];
    data._no = "#" + val; // 临时显示用的编号
    if (val === "") {
      groupMap.delete(selectedId.value);
    } else {
      groupMap.set(selectedId.value, val);
    }
  }
}
// 编组确认
function groupConfirm() {
  if (groupForm.momsplicingscreengroup === "") {
    ElMessage.warning("编组名称不能为空！");
    return;
  }
  groupMap.forEach((v, k) => {
    if (dataMap[k]) {
      dataMap[k].momsplicingscreengroup = groupForm.momsplicingscreengroup;
      dataMap[k].momsplicingscreenorder = groupMap.get(k) || "";
      dataMap[k].action.includes("disband") ? "" : dataMap[k].action.push("disband");
      dataMap[k]._no = null;
    }
  });
  // 清空编组数据
  groupMap.clear();
  groupForm.momsplicingscreengroup = "";
  groupForm.momsplicingscreenorder = "";


  groupAble.value = false;
  DRAW.value.parseData();
}
// 编组取消
function groupCancel() {
  groupAble.value = false;
  groupForm.momsplicingscreengroup = "";
  groupForm.momsplicingscreenorder = "";
  dataList.value.forEach(item => {
    item._no = null;
  });
  DRAW.value.parseData();
}
// 编组弹窗确认
function groupModalConfirm() {
  const _no = String(groupForm.momsplicingscreenorder).trim();
  if (groupForm.momsplicingscreengroup === "") {
    ElMessage.warning("编组名称不能为空！");
    return;
  }
  
  if (selectedId.value) {
    const data = dataMap[selectedId.value];
    if (_no) {
      data.momsplicingscreenorder = _no;
    } else {
      data.momsplicingscreenorder = "";
      data.momsplicingscreengroup = "";
    }
    data.active = !!_no;
  }
  groupVisible.value = false;
  DRAW.value.parseData();
}

// 刷新
const Refresh = () => {
  if (headData.compNo.id) {

    changeCompNo(headData.compNo)
  }
}
// 切换全屏
const toggleFullScreen = () => {
  fullScreen.value = !fullScreen.value;
  nextTick(() => {
    calcParams();
    DRAW.value.parseData()
  })
}
// 清空图像
function clear() {
  ElMessageBox.confirm('是否清空已有绘制内容？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    _reset();
  }).catch(() => { });
}

// 左对齐
function alignLeft() {
  drawConfig.momdatumterminal = "左";
  // 遍历选中项(active===true 且 未编组)的momcolumnnumber，取最小值
  const arr = dataList.value.filter(item => item.active && !item.momsplicingscreengroup && item.type !== "gas").sort((a, b) => a.momlinenumber - b.momlinenumber);
  if (arr.length > 0) {
    let preY = arr[0].momlinenumber, preH = heightCalc(arr[0].momrequirednumber);
    const min = Math.min(...arr.map(item => item.momcolumnnumber));
    // 遍历选中项，设置momcolumnnumber为最小值
    arr.forEach((item: DrawItem, index: number) => {
      const _height = heightCalc(item.momrequirednumber);
      item.momcolumnnumber = min;
      if (index > 0) {
        item.momlinenumber = preY + preH;
        preY = item.momlinenumber;
        preH = _height;
      }
    });
    baseAlign(arr);
    calcParams();
    // 重新绘制
    DRAW.value.parseData();
  }
}
// 右对齐
function alignRight() {
  drawConfig.momdatumterminal = "右";
  // 遍历选中项(active===true)的momcolumnnumber，取最大值
  const arr = dataList.value.filter(item => item.active && !item.momsplicingscreengroup && item.type !== "gas").sort((a, b) => a.momlinenumber - b.momlinenumber);
  if (arr.length > 0) {
    let preY = arr[0].momlinenumber, preH = heightCalc(arr[0].momrequirednumber);
    const max = Math.max(...arr.map(item => item.momcolumnnumber + item.points[1][0]));
    // 遍历选中项，设置momcolumnnumber为最大值
    arr.forEach((item: DrawItem, index: number) => {
      const _height = heightCalc(item.momrequirednumber);
      item.momcolumnnumber = max - item.points[1][0];
      if (index > 0) {
        item.momlinenumber = preY + preH;
        preY = item.momlinenumber;
        preH = _height;
      }
    });
    baseAlign(arr);
    calcParams();
    // 重新绘制
    DRAW.value.parseData();
  }
}

// 撤回
function Back() {
  backStep.value = backStep.value - 1;
  Object.keys(dataMap).forEach(k => {
    delete dataMap[k]
  });

  Object.assign(dataMap, deepClone(backData[backStep.value]));
  DRAW.value.reset();// 清空画板
  nextTick(() => {
    DRAW.value.parseData();
  })
  console.log("回退指针", backStep.value);
}
// 前进
function Forward() {
  backStep.value = backStep.value + 1;
  Object.assign(dataMap, deepClone(backData[backStep.value]));
  DRAW.value.reset();// 清空画板
  nextTick(() => {
    DRAW.value.parseData();
  })
  console.log("前进指针", backStep.value);
}

// 关闭提示
function closeTip(done: Function) {
  if (!isSave.value) {
    ElMessageBox.confirm('关闭后画板数据将清空，确认关闭？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      _close();
      done();
    }).catch(() => { })
  } else {
    _close();
    done();
  }
}


// 初始化数据
function _reset() {
  backData = [];
  backStep.value = -1;
  Object.keys(dataMap).forEach(k => {
    delete dataMap[k]
  });
  selections.value = null;
  isSave.value = true;
  DRAW.value.reset();// 清空画板
  PARAMSFORM.value && PARAMSFORM.value.resetFormData(); //重置表单
}
// 关闭、重置数据
function _close() {
  groupAble.value = false;
  headData.compNo = { id: '', drawing: '' };
  visible.value = false;
  focusDraw.value = false;

  removeEventListener('keydown', handleKeyDown);

  WIN = null;
  _reset();
}

onUnmounted(() => {
  // 移除鼠标滚轮监听
  removeEventListener('keydown', handleKeyDown);
});

defineExpose({
  init,
})

// 将saveParams 和 MaterialOpt 注入到全局
provide('saveParams', saveParams);
provide('MaterialOpt', MaterialOpt);
provide('headData', headData);
</script>

<style scoped lang="scss">
.nav-list>li {
  padding: 0 14px 10px 0;
}

.btn-group {
  margin-left: auto;
}

.work-box {
  margin-top: 15px;
  display: flex;
  border-radius: 5px;
  box-shadow: 1px 0 2px 0 rgba(0, 0, 0, 0.1);
  border: 1px solid #dcd5d5;
  margin-bottom: 10px;

  .action-box {
    border-right: 1px solid #dcd5d5;
    width: 20%;
    min-width: 300px;
    height: 780px;
    overflow: auto;
    padding: 10px;

    .zoom-box {
      display: flex;
      justify-content: flex-end;
      width: 100%;
      align-items: center;

      .zoom-txt {
        display: inline-block;
        margin-right: auto;
      }
    }
  }

  .draw-box {
    overflow: hidden;
    width: 100%;
    height: 100%;
    padding: 10px 5px;

    .draw-area {
      position: relative;
      overflow: hidden;
      outline: 2px rgb(24, 181, 254) dashed;
      .group-tip {
        position: absolute;
        top: 16px;
        right: 5px;
        color: rgba(245, 28, 28, 0.7);
        font-size: 12px;
        text-align: center;
      }
    }

    .group-code-box {
      padding: 0 10px;
      display: inline-block;

      .el-input {
        width: 100px;
        margin-right: 10px;
      }
    }

    .tool-box {
      display: inline-block;
      margin-left: 12px;
    }

  }

}

.btn-box {
  padding: 10px 0;
}

.el-form-item {
  margin-bottom: 2px;
}
</style>