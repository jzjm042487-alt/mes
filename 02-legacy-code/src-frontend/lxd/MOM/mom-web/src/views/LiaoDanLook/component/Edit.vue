<template>
  <el-dialog v-model="visible" title="料单信息" width="96%" :before-close="closeTip" top="3vh" :fullscreen="fullScreen"
    :close-on-click-modal="false" :z-index="initZIndex">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>
    <ul class="fx nav-list">
      <li><b>项目名称：</b>{{ headData.momprojectname }}</li>
      <li><b>工号：</b>{{ headData.momjobnumber }}</li>
      <li><b>部件图号：</b>{{ headData.mompartsdrawingnumber }}</li>
      <li><b>部件名称：</b>{{ headData.mompartsdrawingname }}</li>
      <li class="btn-group">
        <el-button type="primary" @click="gasDetail" size="small" style="color: #fff;" :color="__primary"
          :disabled="editAble">查看气割图</el-button>
        <el-button type="primary" @click="exportVisible=true" size="small">导出</el-button>
      </li>
    </ul>

    <div class="work-box">
      <!-- 操作区 -->
      <div class="action-box">
        <el-form v-model="headData" label-suffix=" ：" @submit.native.prevent>
        <el-input v-model="headData.momsectiondistance" placeholder="节距" clearable @clear="clearSectionDistance"
            @keyup.enter.native="getPartList" >
            <template #append>
              <div @click="getPartList" style="color:#409eff ;padding: 5px ;cursor: pointer;" class="fx-c-c">
                <el-icon>
                  <Search />
                </el-icon>
              </div>
            </template>
          </el-input>
          <el-collapse v-model="collappseVal" >
            <el-collapse-item title="图号列表" name="1">
              <el-tree :data="partOpt" :props="treeProps" accordion @node-click="changeCompNo" :highlight-current="true"
                :render-content="treeNodeRender">
              </el-tree>
            </el-collapse-item>
          </el-collapse>
        </el-form>
      </div>

      <!-- 绘图区 -->
      <div class="draw-bg">
        <div class="draw-box" ref="DRAWBOX" :style="{ width: isExporting ? '905px' : '100%' }">
          <div class="nav-list">
            <h4>管子落料单</h4>
          </div>

          <div class="not-data">{{ loadingTxt }}</div>
          <div class="draw-area" v-if="dataList.length > 0">
            <div class="draw-canvas">
              <ul class="draw-title nav-list fx">
                <b>1.</b>
                <li><b>零件图号：</b><span>{{ headData.compNo.drawing }}</span></li>
                <li><b>基准端：</b><span>{{ drawConfig.momdatumterminal }}基准</span></li>
                <li><b>缩放比例：</b><el-input-number v-model="stageScale" :min="0.1" :max="4" :step="0.1" size="small" ></el-input-number></li>
              </ul>
              <DrawHorizontal ref="DRAWHORIZONTAL" :Data="dataMap" :w-ratio="wRatio" :Width="drawConfig.drawWidth"
                :type-filter="['rect', 'gas', 'kong', 'tipline']" :h-ratio="drawConfig.hRatio"
                :momdatumterminal="drawConfig.momdatumterminal" :scale="stageScale"
                @click-item="clickItem" @calc-params="calcParams" @set-scale="setStageScale"
                @init="initDraw">
              </DrawHorizontal>
              <div class="gas-remark">
                <b>备注：</b>&nbsp;{{ headData.momremark }}
              </div>
            </div>
          </div>

          <div class="draw-area">
            <div class="draw-canvas" v-for="(item, index) in rectData" :key="item.id">
              <ul class="draw-title fx nav-list">
                <b>{{ index + 2 }}.</b>
                <li><b>长度：</b><span>{{ item.momrequiredlength }}mm</span></li>
                <li><b>节距：</b><span>{{ item.momsectiondistance }}</span></li>
                <li><b>斜率：</b><span>{{ item.momslope }}</span></li>
                <li><b>数量：</b><span>{{ item.momrequirednumber }}</span></li>
                <li><b>材质：</b><span>{{ item.mommaterial }}</span></li>
                <li><b>规格：</b><span>{{ item.momspecification }}</span></li>
                <li v-if="item.type !== 'kong'"><b>拼屏形式：</b><span>{{ item.momsplicingscreenform }}</span></li>
                <li><b>接长形式：</b><span>{{ item.momform }}</span></li>
              </ul>
              <DrawItemCanvas :Data="item" @init="initDraw" :Width="drawConfig.canvasWidth" :Height="item.canvasHeight"
                :Margin="item.canvasMargin">
              </DrawItemCanvas>
            </div>
            <div class="draw-canvas" v-for="(item, index) in diffSteelData" :key="index">
              <ul class="draw-title fx nav-list">
                <b>{{ index }}.</b>
                <li><b>长度：</b><span>{{ item.pin.momrequiredlength }}mm({{ item.pin.totalWeldingLength }})</span></li>
                <li><b>节距：</b><span>{{ item.pin.momsectiondistance }}</span></li>
                <li><b>斜率：</b><span>{{ item.pin.momslope }}</span></li>
                <li><b>数量：</b><span>{{ item.pin.momrequirednumber }}</span></li>
                <li><b>材质：</b><span>{{ item.pin.mommaterial }}</span></li>
                <li><b>规格：</b><span>{{ item.pin.momspecification }}</span></li>
                <li><b>拼屏形式：</b><span>{{ item.pin.momsplicingscreenform }}</span></li>
                <li><b>接长形式：</b><span>{{ item.pin.momform }}</span></li>
              </ul>
              <DrawHorizontal :Data="item.list" :w-ratio="wRatio" :Width="drawConfig.drawWidth"
                :type-filter="['rect', 'gas', 'kong', 'tipline']" :h-ratio="drawConfig.hRatio" :init-data="item.pin"
                :momdatumterminal="drawConfig.momdatumterminal" 
                @click-item="clickItem" @calc-params="calcParams"
                @init="initDraw">
              </DrawHorizontal>
            </div>
          </div>

        </div>
      </div>
    </div>
    <GasModal ref="GASMODAL" :Data="gasData"></GasModal>
    <!-- 选择要导出的部分（弹窗） -->
    <el-dialog v-model="exportVisible" title="导出项选择" width="30%" :before-close="closeExport" :fullscreen="false"
    :close-on-click-modal="false">
      <el-form label-width="80px">
        <el-form-item label="选择项">
          <el-checkbox-group v-model="exportConfig.type">
            <el-checkbox label="head">装配图</el-checkbox>
            <el-checkbox label="body">详情图</el-checkbox>
            </el-checkbox-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer" style="margin-top: 20px;">
        <el-button @click="exportVisible=false">取消</el-button>
        <el-button type="primary" @click="exportAll">确认</el-button>
      </div>
      </el-dialog>


  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref, provide, computed, nextTick, watch } from 'vue';
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import { $post } from '@/utils/request';
import { DrawItem , DrawData } from '../types/liaodan'
import { ElLoading, ElMessage, ElIcon, ElNotification } from 'element-plus';
import { WarningFilled, SuccessFilled } from '@element-plus/icons-vue'
import GasModal from './details/gasModal.vue';
import DrawItemCanvas from './edits/DrawItem.vue'
import { createItem } from './utils'
import { Document, Packer, Paragraph, TextRun, ImageRun, Table, TableRow, TableCell, BorderStyle, WidthType, SectionType, PageOrientation } from 'docx';
import saveAs from 'file-saver';
import { KonvaShapeExporter } from './edits/konva-export';
import DrawHorizontal from './edits/Draw.vue';

/* ✨ 1.状态属性 */

defineProps({
  initZIndex: {
    type: Number,
    default: () => (999)
  }
})
const editAble = computed(() => { return headData.compNo.id === ""; }); // 是否禁用按钮
// 弹窗
let visible = ref(false);
const fullScreen = ref(false); //是否全屏
const loadingTxt = ref("请选择图号");

// 导出配置(弹窗)
const exportConfig = reactive({
  type: ["head","body"]
});
const exportVisible = ref(false); // 导出弹窗
const closeExport = () => { exportVisible.value = false; } // 关闭导出弹窗

// 导出状态控制
const isExporting = ref(false); // 是否正在导出
const exportBeforeCompNo = ref<any>(null); // 导出前的图号
const EXPORT_DRAW_WIDTH = 900; // 导出时 Draw 组件的宽度
const EXPORT_DRAWITEM_WIDTH = 600; // 导出时 DrawItem 组件的宽度

/* ✨ 2.变量声明 */

const GASMODAL = ref<any>(); // 气割详情弹窗
const DRAWHORIZONTAL = ref<any>();// 整图绘制实例
const DRAWBOX = ref<HTMLElement>(); // draw-box 容器引用

// 绘图实列数组
const drawArr = ref<any[]>([]);
// 缓存这个实例
const initDraw = (draw: any) => {
  drawArr.value.push(draw);
}

// 折叠面板
const collappseVal = ref(['1']);
// 树配置
const treeProps = {
  label: 'drawing',
  class: "out-border",
}
// 树渲染
const treeNodeRender = (h: any, { data }: any) => {
  const renderArr = [];
  switch (data.momcompilationstatus) {
    case "1":
      renderArr.push(h('span', { style: { color: '#409eff' } }, data.drawing));
      renderArr.push(h(ElIcon, { color: '#409eff', "style": { margin: '0 5px' } }, { default: () => h(WarningFilled) }));
      break;
    case "2":
      renderArr.push(h('span', { style: { color: '#1EC79D' } }, data.drawing));
      renderArr.push(h(ElIcon, { color: '#1EC79D', "style": { margin: '0 5px' } }, { default: () => h(SuccessFilled) }));
      break;
    default:
      renderArr.push(h('span', data.drawing));
      break;
  }
  return h('div', { class: "fx-b-c" }, renderArr)
}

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
  padding: 80, // 画布内边距
  canvasWidth: 600, // DrawItem 画布宽度
  drawWidth: 700, // Draw 画布宽度
  canvasHeight: 100, // 画布高度
  action: {
    "gas": ["rotate", "delete", "flip", "top", "bottom"],
    "rect": ["copy", "delete", "top", "bottom"],
    "kong": ["delete", "top", "bottom"],
    "tipline": ["copy", "delete", "top", "bottom"],
    "group": ["disband", "top", "bottom"],
    "gasrect": [],
  }
});
// 计算属性或函数常量
const heightCalc = (num: number) => { return num * drawConfig.hRatio };
const widthCalc = (num: number) => { return num * wRatio.value };
const ratioVal = ref(6.6); // 宽度比例
const wRatio = computed(() => { return 1 / ratioVal.value }); // 宽度比例计算值
const stageScale = ref(1); // 画板缩放比例
const setStageScale = (scale: number) => { stageScale.value = scale; }

// 数据
const dataMap = reactive<{ [id: string]: DrawItem }>({}); // 数据id对应关系
const dataList = computed(() => { return Object.values(dataMap); }) // 数组形式的数据列表
const gasData = computed(() => {
  const obj: { [id: string]: DrawItem } = {};
  dataList.value.forEach(item => {
    if (item.type === "gasrect") {
      obj[item.id] = item;
    }
  });
  return obj;
}); // 气割数据
const rectData = computed(() => {
  return dataList.value.filter(item => {
    return (item.type === "rect" || item.type === "gasrect") && item.yzg === "";
  });
}); // 次大屏数据

// 异种钢数据
const diffSteelData = computed<{ [code: string]: { pin: any, list: DrawData } }>(() => {
  const yzgzdhData: { [code: string]: { pin: any, list: DrawData } } = {};
  dataList.value.forEach(item => {
    if (item.yzg) {
      if (!yzgzdhData[item.yzg]) {
        yzgzdhData[item.yzg] = {
          pin: {
            id: item._id,
            mommaterial: "",
            momdiameter: "",
            momwallthickness: "",
            momsectiondistance: "",
            momslope: "",
            momrequirednumber: "",
            momspecification: "",
            mombendingend: "", // 成排弯端
            momisbending: "", // R
            momgraphdata: [],
            momrequiredlength: 0,
            momdesignlength: 0,
            totalWeldingLength: "", // 拼接长度
          }, list: {}
        };
      }
      const obj = yzgzdhData[item.yzg].pin;
      // 长度累加、材质拼接
      obj.momrequiredlength += item.momrequiredlength;
      // 长度拼接过程
      obj.totalWeldingLength += obj.momrequiredlength === "" ? item.momrequiredlength : "+" + item.momrequiredlength; 
      obj.momdesignlength += item.momdesignlength;
      obj.mommaterial += obj.mommaterial === "" ? item.material.mommaterial : "," + item.material.mommaterial;
      obj.momdiameter += obj.momdiameter === "" ? item.material.momdiameter : "," + item.material.momdiameter; // 外径
      obj.momwallthickness += obj.momwallthickness === "" ? item.material.momwallthickness : "," + item.material.momwallthickness; //壁厚
      obj.momsectiondistance += obj.momsectiondistance === "" ? item.momsectiondistance : "," + item.momsectiondistance; // 节距
      obj.momslope += obj.momslope === "" ? item.momslope : "," + item.momslope; // 斜率
      obj.momrequirednumber += obj.momrequirednumber === "" ? item.momrequirednumber : "," + item.momrequirednumber; // 数量
      obj.momspecification += obj.momspecification === "" ? "φ" + item.material.momdiameter + "×" + item.material.momwallthickness : "," + "φ" + item.material.momdiameter + "×" + item.material.momwallthickness; // 规格
      // 成排弯
      obj.mombendingend += obj.mombendingend === "" ? item.mombendingend : "," + item.mombendingend; // 成排弯端
      //R
      obj.momisbending += obj.momisbending === "" ? item.momisbending : "," + item.momisbending; // 是否成排弯
      // 拼屏形式
      if (item.momsplicingscreenform) {
        obj.momsplicingscreenform = item.momsplicingscreenform;
      }
      // 接长形式
      if (item.momform) {
        obj.momform = item.momform;
      }
      yzgzdhData[item.yzg].list[item.id] = item;
    }
  });
  return yzgzdhData;
});


const partOpt = ref<any[]>([]); //图号下拉选项
const partOptLoading = ref(false); //图号下拉选项加载状态
const MaterialOpt = ref<any[]>([]); // 材料下拉选项
// 标识气割的半透明颜色组
let gasColors = ['#67c23a'/*绿*/, '#409eff'/*蓝*/, '#ab22ca'/*紫*/, '#ee3f4d'/*粉*/, '#07BAD6'/*青蓝*/, '#753fed'/*蓝紫*/, '#3fede7'/*蓝*/]

// 对象中的字符串数字转换
const StrToNum = (obj: any) => {
  for (const key in obj) {
    if (Object.prototype.hasOwnProperty.call(obj, key) && typeof obj[key] === 'string' && obj[key] !== "") {
      const numVal = Number(obj[key]);
      obj[key] = isNaN(numVal) ? obj[key] : numVal;
    }
  }
}


//  word文档数据缓存
const wordDataCache: any[] = [];
const exportedParts: string[] = [];
let currentLoadingInstance: any = null;

/* ✨ 3.功能按钮函数 */

// 更新画布宽度（根据容器实际宽度）
function updateCanvasWidth() {
  nextTick(() => {
    if (DRAWBOX.value) {
      const boxWidth = DRAWBOX.value.clientWidth - 20; // 减去padding
      drawConfig.drawWidth = boxWidth > 0 ? boxWidth : 700; // Draw 组件宽度
      drawConfig.canvasWidth = boxWidth > 0 ? boxWidth : 600; // DrawItem 组件宽度
    }
  });
}

// 监听弹窗显示状态，打开时更新画布宽度
watch(visible, (val) => {
  if (val) {
    nextTick(() => {
      updateCanvasWidth();
    });
  }
});

/* ✨ 4.事件函数 */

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
    partplanid: headData.id,
    momsectiondistance: headData.momsectiondistance || undefined
  }, false).then((res: any) => {
    // data.momcompilationstatus 等于1 或者 2 的数据
    partOpt.value = res.data.filter((v: any) => v.momcompilationstatus === "1" || v.momcompilationstatus === "2");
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

/* ✨ 5.接口函数 */

// 清空节距筛选
function clearSectionDistance() {
  headData.momsectiondistance = '';
  getPartList();
}

async function loadData() {
  return new Promise<void>((resolve) => {
    _reset();
    $post('/api/dgmompt/dgmomgl/v1.0/Material/queryBlankingSheet', {
      mompartorderplanid: headData.id,
      momcomponentdrawingno: headData.compNo.drawing
    }, false).then((res) => {
  
        if (res.data && res.data.zdhList) {
          const zdhList = res.data.zdhList || [];
          let data: DrawItem[] = [];
          zdhList.forEach((v: DrawItem) => {
            if (v.source === '0') {
              drawConfig.momdatumterminal = v.momdatumterminal;
              if (v.momindentationdistance * 1 > 1) {
                ratioVal.value = v.momindentationdistance * 1;
              }
              v.momgraphdata = v.momgraphdata ? JSON.parse(v.momgraphdata) : {};
              if (Array.isArray(v.momgraphdata)) {
                // 继续解析异种钢的momgraphdata
                v.momgraphdata.forEach((item: any) => {
                  item.momgraphdata = item.momgraphdata ? JSON.parse(item.momgraphdata) : {};
                });
                // 异种钢拼接类数据
                data.push(...v.momgraphdata);
              } else {
                data.push(v);
              }
            }
          });
          data.forEach((v: DrawItem) => {
            const blList = v.dataItemList || [];
            if (v.childList && Array.isArray(v.childList)) {
              v.childList = v.childList.map((child: DrawItem) => {
                return transformData(child, blList, false);
              })
              v.otherData = v.childList;
              v.childList = null;
            }
            transformData(v, blList);
          });
        }
        if (dataList.value.length > 0) {

          // 处理旧数据
          const isNewData = dataList.value.some(item => !!item.create_date && new Date(item.create_date).getTime() > new Date('2025-09-15T16:00:00.000Z').getTime());
          if (!isNewData) {
            console.log("旧数据不兼容");
            resolve();
            return;
          }
          calcParams();
        }

        console.log("回显数据", dataMap);
        loadingTxt.value = "";
        if (dataList.value.length === 0) {
          loadingTxt.value = "当前图号暂无数据";
        }
      // 等待300ms确保图形绘制完成
      setTimeout(() => {
        resolve();
      }, 1000);
    }).catch(() => {
      resolve();
    });
  });
}

// 切换图号
const changeCompNo = (val: any) => {
  headData.compNo = val;
  gasColors = ['#67c23a'/*绿*/, '#409eff'/*蓝*/, '#ab22ca'/*紫*/, '#ee3f4d'/*粉*/, '#07BAD6'/*青蓝*/, '#753fed'/*蓝紫*/, '#3fede7'/*蓝*/]
  headData.gysl = val.gysl;
  headData.gasRemark = [];
  loadingTxt.value = "正在加载数据...";
  loadData();
}

// 初始化
function init(row: any) {
  Object.assign(headData, row);
  $post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/findBjBBList", {
    "drawing": row.mompartsdrawingnumber,
  }).then((res: any) => {
    const list = res.data.map((v: any) => v.ssbjbb);
    if (list && list.length > 0) {
      getSelectData();
    } else {
      ElMessage.warning("未查询到零件清单！")
    }
  })
}

// 渲染固定数据并生成总图以及每个次大屏的图片
const renderFixedData = async (zdhList: DrawItem[]) => {
  visible.value = true;
  _reset();
  await nextTick();
  const shapDataMap: { [id: string]: any } = {};
  gasColors = ['#67c23a'/*绿*/, '#409eff'/*蓝*/, '#ab22ca'/*紫*/, '#ee3f4d'/*粉*/, '#07BAD6'/*青蓝*/, '#753fed'/*蓝紫*/, '#3fede7'/*蓝*/]
  headData.gasRemark = [];
  let data: DrawItem[] = [];
  zdhList.forEach((v: DrawItem) => {
    if (v.source === 0) {
      if (v.momindentationdistance * 1 > 1) {
        ratioVal.value = v.momindentationdistance * 1;
      }
      v.momgraphdata = v.momgraphdata ? JSON.parse(v.momgraphdata) : {};
      if (Array.isArray(v.momgraphdata)) {
        // 继续解析异种钢的momgraphdata
        v.momgraphdata.forEach((item: any) => {
          item.momgraphdata = item.momgraphdata ? JSON.parse(item.momgraphdata) : {};
        });
        // 异种钢拼接类数据
        data.push(...v.momgraphdata);
      } else {
        data.push(v);
      }
    }
  });
  data.forEach((v: DrawItem) => {
    const blList = v.dataItemList || [];
    if (v.childList && Array.isArray(v.childList)) {
      v.childList = v.childList.map((child: DrawItem) => {
        return transformData(child, blList, false);
      })
      v.otherData = v.childList;
      v.childList = null;
    }
    transformData(v, blList);
  });
  if (dataList.value.length > 0) {
    calcParams();
    // 等待组件渲染完成并将实例添加到drawArr中
    await new Promise<void>((resolve) => {
      // 设置最大等待时间为5秒
      const maxWaitTime = 3000;
      const checkInterval = 100;
      let waitTime = 0;
      
      const checkDrawArr = () => {
        // 如果drawArr不为空或者超时，则继续执行
        if (waitTime >= maxWaitTime) {
          resolve();
        } else {
          waitTime += checkInterval;
          setTimeout(checkDrawArr, checkInterval);
        }
      };
      
      checkDrawArr();
    });
    
    // 再次调用nextTick确保DOM更新完成
    await nextTick();
    
    // 遍历生成图片
    const exporter = new KonvaShapeExporter();
    drawArr.value.forEach((item: any, index: number) => {
      const stage = item.stage;
      const drawData = exporter.exportStage(stage, {}, item.data);
      shapDataMap[(item.data._id || item.data.id)] = drawData;
    });
  }

  loadingTxt.value = "";
  if (dataList.value.length === 0) {
    loadingTxt.value = "当前图号暂无数据";
  }
  visible.value = false;
  return shapDataMap;
}



/* ✨ 数据处理 */


/**
 * 数据转换（将响应数据转换为可渲染数据，添加到dataMap）
 * @param v 数据项
 * @param blData 备料数据
 */
function transformData(v: any, arrd: any[], add = true) {
  const blList = arrd || v.dataItemList || [];
  StrToNum(v); // 处理字符串数字

  // 如果是今天之前创建的数据
  if (new Date(v.create_date).getTime() < new Date('2025-11-10T03:10:49.945Z').getTime()) {
    console.warn("旧数据，不兼容");
    return;
  }

  const groupjson = v.momgraphdata;
  const shapeType = (groupjson && groupjson.attrs && groupjson.attrs.shapeType) || "rect";
  if (groupjson && groupjson.attrs) {
    Object.assign(v, {
      ...groupjson.attrs,
      canvasWidth: drawConfig.canvasWidth,
      canvasHeight: drawConfig.canvasHeight,
      canvasMargin: 10,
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
  if (v.type !== "gas" && v.type !== "tipline") {
    headData.momremark = v.comments || "";
  }
  v.momkzjsketchid = v.momweldingattachmentid || v.momkzjsketchid;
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
    v.hide = v.isborrow == 1 ? v.iscommonsection != v.gasCode : v.iscommonsection == v.gasCode;
  } else {
    v.rotate = 0;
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
    } else {
      const kw = v.kongWidth;
      const kh = v.kongHeight;
      let ratio = 1;
      // 根据画布宽度进行缩放  drawConfig.canvasWidth / v.canvasWidth
      if (kw > drawConfig.canvasWidth) {
        ratio = drawConfig.canvasWidth / kw;
      }
      v.canvasWidth = kw * ratio;
      v.canvasHeight = kh * ratio;

    }
    if (v.weldingRecordList && v.weldingRecordList.length > 0) {
      v.weldingRecordList = v.weldingRecordList.filter((weldingitem: any) => !weldingitem.momholecount)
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
  }

  const item = createItem(v);

  if (item.type === "gasrect") {
    // 取一个颜色
    item.gasColor = gasColors[0];
    item.type = "gasrect";
    gasColors.shift();
    item.canvasHeight = item.canvasHeight || drawConfig.canvasHeight;
    item.canvasWidth = item.canvasWidth || drawConfig.canvasWidth;
    item.canvasHeight += 40;
    item.canvasMargin = 30;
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
      }
    ];
  }

  // 复制父元素数据生成气割管数据
  data.copydata?.forEach(item => {

    const groupjson = item.momgraphdata ? JSON.parse(item.momgraphdata) : {};
    const shapeType = groupjson && groupjson.attrs && groupjson.attrs.shapeType;
    item.type = item.type ? item.type : shapeType;
    if (item.type === "gas") {
      const _data = createItem(data);
      _data.parent = data.id;
      _data.type = "gas";

      _data.momgraphdata = groupjson;
      _data.gasCode = item.momrequiredlength;
      _data.rotate = item.rotate;
      _data.flip = item.flip;
      _data.momlinenumber = item.momlinenumber;
      _data.momcolumnnumber = item.momcolumnnumber;
      _data.momsplicingscreenorder = item.momformationnumber;
      _data.momsplicingscreengroup = item.momformationcode;

      transformData(_data, []);
    } else if (item.type === "tipline") {
      const _data = createItem(item);
      _data.type = "tipline";
      _data.momgraphdata = groupjson;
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

  dataList.value.forEach((item,index) => {
    // 计算points坐标信息
    // _x , _y 左上角坐标  _width, _height 长宽 _l, _r 左右是否倾斜（0 直线 1 左倾 2 右倾）倾斜时对下顶点进行偏移
    const _width = widthCalc(item.momrequiredlength), _height = heightCalc(item.momrequirednumber);
    const _l = item.momlefttiltdirection, _r = item.momrighttiltdirection;
    const offset = Math.tan(0.3) * _height;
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

    if (item.momgascuttingform && item.gasTop) {
      const gasTop = item.gasTop * wRatio.value * Math.pow(-1, (item.gasCode || 0) + 1);
      item.offsetX = _width - gasTop;
      item.offsetY = _height;
    }
  })

}


/* ✨ 图形操作 */

// 点击图像
function clickItem(id: any, e: any) {
  let data = dataMap[id];
  if (!data) {
    console.log("未找到数据", id);
  }
}

// 气割详情
function gasDetail() {
  GASMODAL.value.init();
}



// 导出单个
const exportOne = async function (part: any, remainingParts: any[]) {
  headData.compNo = part;
  gasColors = ['#67c23a'/*绿*/, '#409eff'/*蓝*/, '#ab22ca'/*紫*/, '#ee3f4d'/*粉*/, '#07BAD6'/*青蓝*/, '#753fed'/*蓝紫*/, '#3fede7'/*蓝*/];
  headData.gysl = part.gysl;
  headData.gasRemark = [];

  // 更新loading文本
  currentLoadingInstance.setText(`正在导出图号: ${part.drawing}`);

  // 加载数据
  await loadData();
  // 没有数据则跳过
  if (dataList.value.length === 0) {
    ElMessage.warning(`图号 ${part.drawing} 暂无数据，跳过导出`);
    // 递归导出下一个图号
    if (remainingParts.length > 0) {
      const nextPart = remainingParts[0];
      remainingParts.shift();
      await exportOne(nextPart, remainingParts);
    } else {
      console.log(wordDataCache);

      // 所有图号导出完成，生成Word文档
      await generateWordFromCache();
    }
    return;
  }

  // 导出当前图号的所有图形
  const exporter = new KonvaShapeExporter();
  const currentShapesData: any[] = [];
  drawArr.value.forEach((item: any, index: number) => {
    const stage = item.stage;
    const drawData = exporter.exportStage(stage, {}, item.data);
    let dataSource = null;
    if (item.yzg) {
      dataSource = diffSteelData.value[item.yzg]?.pin;
    }
    // 保存图形数据以及对应的数据源信息和表头信息
    currentShapesData.push({
      ...drawData,
      id: item.data?.id,
      dataSource: dataSource || dataMap[item.data.id] || item.data, // 保存当前图号的数据源信息
      headerInfo: { // 保存当前图号的表头信息
        momjobnumber: headData.momjobnumber,
        mompartsdrawingname: headData.mompartsdrawingname,
        mompartsdrawingnumber: headData.mompartsdrawingnumber,
        partDrawing: part.drawing,
        momdatumterminal: drawConfig.momdatumterminal
      },
      isFirstInPart: index === 0, // 标记是否是当前图号的第一个图形（总图）
      partDrawing: part.drawing // 保存当前图号
    });
  });

  if (currentShapesData.length > 0) {
    wordDataCache.push(...currentShapesData);
    exportedParts.push(part.drawing);
  }

  // 递归导出下一个图号
  if (remainingParts.length > 0) {
    const nextPart = remainingParts[0];
    remainingParts.shift();
    await exportOne(nextPart, remainingParts);
  } else {
    console.log(wordDataCache);

    // 所有图号导出完成，生成Word文档
    await generateWordFromCache();
  }
};

// 导出所有
const exportAll = function () {
  if (exportConfig.type.length === 0) {
    ElNotification.warning({
      title: '提示',
      message: '请选择需要导出的数据'
    });
    return;
  }
  exportVisible.value = false;
  // 过滤出已编制的图号（momcompilationstatus为'1'或'2'）
  const compiledParts: any[] = [];

  // 递归遍历partOpt树结构，找到所有已编制的图号
  function findCompiledParts(parts: any[]) {
    parts.forEach(part => {
      if (part.momcompilationstatus === '1' || part.momcompilationstatus === '2') {
        compiledParts.push(part);
      }
      if (part.children && part.children.length > 0) {
        findCompiledParts(part.children);
      }
    });
  }

  findCompiledParts(partOpt.value);

  if (compiledParts.length === 0) {
    ElMessage.warning('没有已编制的图号可导出');
    return;
  }

  // 保存导出前的图号
  exportBeforeCompNo.value = headData.compNo.id ? { ...headData.compNo } : null;
  
  // 设置导出状态，触发宽度变为820px
  isExporting.value = true;
  
  // 设置导出时的画布宽度为固定值，确保导出效果一致
  drawConfig.drawWidth = EXPORT_DRAW_WIDTH; // Draw 组件 700px
  drawConfig.canvasWidth = EXPORT_DRAWITEM_WIDTH; // DrawItem 组件 600px

  // 显示loading遮罩
  currentLoadingInstance = ElLoading.service({
    lock: true,
    text: '准备导出...',
    background: 'rgba(0, 0, 0, 0.7)'
  });

  // 重置缓存
  wordDataCache.length = 0;
  exportedParts.length = 0;

  // 开始导出第一个图号
  const firstPart = compiledParts[0];
  compiledParts.shift();

  exportOne(firstPart, compiledParts).catch((error) => {
    console.error('导出失败:', error);
    ElMessage.error('导出失败，请重试');
    if (currentLoadingInstance) {
      currentLoadingInstance.close();
    }
    // 导出失败也要恢复状态
    restoreAfterExport();
  });
};

// 从缓存生成Word文档
async function generateWordFromCache() {
  if (wordDataCache.length === 0) {
    ElMessage.warning('没有可导出的图形元素');
    if (currentLoadingInstance) {
      currentLoadingInstance.close();
    }
    return;
  }

  
  // 创建sections数组，存储所有文档section
  const sections: any[] = [];

  let nowsection: any = null;  // 当前section,如果是首个部件图就使用单独的section，并添加到sections
  let nowchildren: any[] = []; // 当前section的children，如果是普通图就添加到children
  // 预估页面内容转换为一张A4纸需要的高度（单位：px）
  const A4_PAGE_HEIGHT = 860;
  // 当前页面已使用的高度
  let currentPageHeight = 0;

  // 添加标题section
  // sections.push({
  //   properties: {},
  //   children: [
  //     new Paragraph({
  //       children: [
  //         new TextRun({
  //           text: '管子落料单',
  //           bold: true,
  //           size: 32,
  //         })
  //       ],
  //       alignment: AlignmentType.CENTER, // 设置文字居中对齐
  //       spacing: { after: 400 }
  //     })
  //   ]
  // });

  // 表格配置数组 - 定义每个单元格的结构
  const headConfig = [
    { rowIndex: 0, colIndex: 0, label: '工作号', prop: "" },
    { rowIndex: 0, colIndex: 1, label: "", prop: "momjobnumber" , ishead: true},
    { rowIndex: 0, colIndex: 3, label: '部件名称', prop: "" },
    { rowIndex: 0, colIndex: 4, label: "", prop: "mompartsdrawingname" , ishead: true},

    { rowIndex: 1, colIndex: 0, label: '部件图号', prop: "" },
    { rowIndex: 1, colIndex: 1, label: "", prop: "mompartsdrawingnumber" , ishead: true},
    { rowIndex: 1, colIndex: 2, label: '零件图号', prop: "" },
    { rowIndex: 1, colIndex: 3, label: "", prop: "partDrawing", ishead: true },

    { rowIndex: 2, colIndex: 0, label: '基准端', prop: "" },
    { rowIndex: 2, colIndex: 1, label: "", prop: "momdatumterminal", columnSpan: 3 , ishead: true},
  ];

  const tableConfig = [
    // 表头行 长度，节距，斜率，数量，材质，规格，拼屏形式
    { rowIndex: 0, colIndex: 0, label: '长度', prop: "" },
    { rowIndex: 0, colIndex: 1, label: "", prop: "momrequiredlength" },
    { rowIndex: 0, colIndex: 2, label: '节距', prop: "" },
    { rowIndex: 0, colIndex: 3, label: "", prop: "momsectiondistance" },

    { rowIndex: 1, colIndex: 0, label: '斜率', prop: "" },
    { rowIndex: 1, colIndex: 1, label: "", prop: "momslope" },
    { rowIndex: 1, colIndex: 2, label: '数量', prop: "" },
    { rowIndex: 1, colIndex: 3, label: "", prop: "momrequirednumber" },

    { rowIndex: 2, colIndex: 0, label: '规格', prop: "" },
    { rowIndex: 2, colIndex: 1, label: "", prop: "momspecification" },
    { rowIndex: 2, colIndex: 2, label: '材质', prop: "" },
    { rowIndex: 2, colIndex: 3, label: "", prop: "mommaterial" },
  ];

  const createTable = function (shapeData: any, configData: any, hasImage = true, hasTable = true, isFirstPart = false, isLastData = false) {
    // 估算即将添加的内容高度
    let estimatedHeight = 0;
    
    if (hasTable) {
      // 使用保存的数据源信息，而不是从dataMap中获取
      const sourceDataItem = shapeData.dataSource;

      // 根据配置生成表格行
      const tableRows: TableRow[] = [];
      const maxRowIndex = Math.max(...configData.map((item: { rowIndex: any; }) => item.rowIndex));

      // 按行分组配置
      for (let rowIndex = 0; rowIndex <= maxRowIndex; rowIndex++) {
        const rowConfigs = configData.filter((item: { rowIndex: number; }) => item.rowIndex === rowIndex)
          .sort((a: { colIndex: number; }, b: { colIndex: number; }) => a.colIndex - b.colIndex);
        if (rowConfigs.length === 0) {
          continue;
        }
        const rowCells: TableCell[] = [];
        // 按列排序生成单元格
        for (const config of rowConfigs) {
          let cellText = '';
          let isBold = false;

          // 获取单元格文本内容
          if (config.label) {
            // 直接使用标签文本（表头）
            cellText = config.label;
            isBold = true;
          } else if (config.prop && sourceDataItem) {
            // 从数据源中取值
            if (config.ishead) {
              const propValue = shapeData.headerInfo[config.prop];
              cellText = propValue + "";
            } else {
              let propValue = sourceDataItem[config.prop];
              if (config.prop === "momrequiredlength" && sourceDataItem.totalWeldingLength) {
                propValue += "(" + sourceDataItem.totalWeldingLength + ")";
              }
              cellText = propValue + "";
            }
          }

          // 创建表格单元格
          rowCells.push(
            new TableCell({
              columnSpan: config.columnSpan || 1,
              width: {
                size: 1200, // 增加到1200 DXA以确保能容纳4个中文字符
                type: WidthType.DXA,
              },
              children: [
                new Paragraph({
                  children: [
                    new TextRun({
                      text: cellText,
                      bold: isBold,
                      size: 22,
                      // @ts-ignore
                      noBreak: true, // 不允许文本换行
                    })
                  ],
                  spacing: { after: 0 }, // 减少段落间距
                }),
              ],
              ...(isBold ? { shading: { type: 'clear', color: 'auto', fill: 'E7E6E6' } } : {})
            })
          );
        }

        // 添加表格行
        tableRows.push(
          new TableRow({
            children: rowCells
          })
        );
      }

      if (hasImage) {
        if (isFirstPart) {
          // 首个部件图：使用原始尺寸，确保图形清晰
          const imageParagraph = new Paragraph({
            children: [
              new ImageRun({
                data: shapeData.data,
                type: "png",
                transformation: {
                  width: shapeData.size.width,
                  height: shapeData.size.height,
                },
              })
            ],
            spacing: { after: 400 }
          });

          // 创建一个表格单元格，并将图片段落添加到单元格中
          const imageCell = new TableCell({
            children: [imageParagraph],
            columnSpan: 4, // 跨越4列，占满整行
          });
          // 创建一个表格行，并将单元格添加到行中
          const imageRow = new TableRow({
            children: [imageCell]
          });
          // 将图片行添加到表格行数组中
          tableRows.push(imageRow);
        } else {
          // 普通图片处理
          let WORD_MAX_WIDTH = 600;
          if (shapeData.canvasWidth < WORD_MAX_WIDTH) {
            WORD_MAX_WIDTH = shapeData.canvasWidth;
          }
          const imageParagraph = new Paragraph({
            children: [
              new ImageRun({
                data: shapeData.data,
                transformation: {
                  width: WORD_MAX_WIDTH,
                  height: WORD_MAX_WIDTH / (shapeData.size.width / shapeData.size.height),
                },
                type: "png",
              })
            ],
            spacing: { after: 400 }
          });

          // 创建一个表格单元格，并将图片段落添加到单元格中
          const imageCell = new TableCell({
            children: [imageParagraph],
            columnSpan: 4, // 跨越4列，占满整行
          });
          // 创建一个表格行，并将单元格添加到行中
          const imageRow = new TableRow({
            children: [imageCell]
          });
          // 将图片行添加到表格行数组中
          tableRows.push(imageRow);
        }
      }

      // 显示一段备注信息
      if (configData === headConfig) {
        const remark = "备注：" + shapeData.momremark;
        const remarkParagraph = new Paragraph({
          children: [
            new TextRun({
              text: remark,
              size: 22,
              color: "#FF0000"
            })
          ],
          spacing: { after: 400 }
        });
        // 创建一个表格单元格，并将备注段落添加到单元格中
        const remarkCell = new TableCell({
          children: [remarkParagraph],
          columnSpan: 4, // 跨越4列，占满整行
        });
        // 创建一个表格行，并将单元格添加到行中
        const remarkRow = new TableRow({
          children: [remarkCell]
        });
        // 将备注行添加到表格行数组中
        tableRows.push(remarkRow);

      }

      // 创建表格
      const table = new Table({
        rows: tableRows,
        width: {
          size: 100,
          type: WidthType.PERCENTAGE,
        },
        borders: {
          top: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
          bottom: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
          left: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
          right: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
          insideHorizontal: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
          insideVertical: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
        },
      });
      
      // 估算表格高度：200
      estimatedHeight += 200;
      if (isFirstPart) {
        estimatedHeight += 0;
      }
      
      // 检查是否需要分页
      if (currentPageHeight + estimatedHeight > A4_PAGE_HEIGHT) {
        nowchildren.push(new Paragraph({ spacing: { after: 1000 } }));
        currentPageHeight = 0;
      }
      // 如果是首个部件图就使用单独的section
      if (isFirstPart) {
        if (nowsection) {
          nowsection.children = nowchildren;
          sections.push(nowsection);
        }
        sections.push({
          properties: {
            type: SectionType.NEXT_PAGE,
            page: {
              size: {
                orientation: isFirstPart ? PageOrientation.LANDSCAPE : PageOrientation.PORTRAIT
              }
            }
          },
          children: [table]
        });
        nowsection = null;
        nowchildren = [];
      } else {
        nowchildren.push(table)
        nowsection = nowsection || {
          properties: {
            type: SectionType.NEXT_PAGE,
            page: {
              size: {
                orientation: isFirstPart ? PageOrientation.LANDSCAPE : PageOrientation.PORTRAIT
              }
            }
          },
          children: []
        };
      }
      if (isLastData) {
        console.log("最后数据", nowchildren);
        
        nowchildren.push(table)
        nowsection.children = nowchildren;
        sections.push(nowsection);
      }
      currentPageHeight += estimatedHeight;
    }
  };

  const config1 = [
    { rowIndex: 3, colIndex: 0, label: '拼屏形式', prop: "" },
    { rowIndex: 3, colIndex: 1, label: "", prop: "momsplicingscreenform", columnSpan: 1 },
    { rowIndex: 3, colIndex: 2, label: '接长形式', prop: "" },
    { rowIndex: 3, colIndex: 3, label: "", prop: "momform", columnSpan: 1 },
  ]
  const config2 = [
    { rowIndex: 4, colIndex: 0, label: '成排弯', prop: "" },
    { rowIndex: 4, colIndex: 1, label: "", prop: "mombendingend" },
    { rowIndex: 4, colIndex: 2, label: 'R', prop: "" },
    { rowIndex: 4, colIndex: 3, label: "", prop: "momisbending" },
  ]
  const dataLen = wordDataCache.length;
  wordDataCache.forEach((shapeData, index) => {
    if (shapeData.isFirstInPart && shapeData.headerInfo && exportConfig.type.includes('head')) {
      // 在首个部件图号之前添加空段落，增加间距
      // if (index !== 0) {
      //   nowchildren.push(new Paragraph({ spacing: { after: 1000 } }));
      //   currentPageHeight += 1000;
      // }
      createTable(shapeData, headConfig, true, true, true, index === dataLen - 1); // 首个部件图，传递isFirstPart为true
    }
    if (!shapeData.isFirstInPart && exportConfig.type.includes('body')) {
      let config = tableConfig;
      if (shapeData["type"] !== "kong") {
        config = config.concat(config1)
      }
      if (shapeData.mombendingend !== null) {
        config = config.concat(config2)
      }
      createTable(shapeData, config, true, true, false, index === dataLen - 1);
    }
  });

  // 创建文档，直接使用sections数组
  const doc = new Document({
    sections: sections
  });

  const blob = await Packer.toBlob(doc);
  saveAs(blob, `料单导出_${new Date().getTime()}.docx`);
  ElMessage.success(`成功导出 ${exportedParts.length} 个图号`);

  if (currentLoadingInstance) {
    currentLoadingInstance.close();
  }
  
  // 恢复导出前的状态
  restoreAfterExport();
}

// 导出完成后恢复状态
async function restoreAfterExport() {
  // 恢复宽度为100%
  isExporting.value = false;
  
  // 恢复画布宽度为容器宽度
  updateCanvasWidth();
  
  // 恢复导出前的图号
  if (exportBeforeCompNo.value && exportBeforeCompNo.value.id) {
    headData.compNo = exportBeforeCompNo.value;
    gasColors = ['#67c23a', '#409eff', '#ab22ca', '#ee3f4d', '#07BAD6', '#753fed', '#3fede7'];
    headData.gysl = exportBeforeCompNo.value.gysl;
    headData.gasRemark = [];
    loadingTxt.value = "正在加载数据...";
    await loadData();
  }
  exportBeforeCompNo.value = null;
}


/* ✨ 菜单操作栏 */


// 关闭提示
function closeTip(done: Function) {
  _close();
  done();
}


// 初始化数据
function _reset() {
  drawArr.value = [];
  Object.keys(dataMap).forEach(k => {
    delete dataMap[k]
  });
  DRAWHORIZONTAL.value && DRAWHORIZONTAL.value.reset();// 清空画板
  
}
// 关闭、重置数据
function _close() {
  headData.compNo = { id: '', drawing: '' };
  visible.value = false;
  loadingTxt.value = "请选择图号";
  _reset();
}


defineExpose({
  init,
  renderFixedData
})

// 将saveParams 和 MaterialOpt 注入到全局
provide('MaterialOpt', MaterialOpt);
provide('headData', headData);
</script>

<style scoped lang="scss">
.nav-list {
  padding: 0 14px 10px 0;
  width: 100%;
  color: #333;
  flex-wrap: wrap;
}

.nav-list>li {
  padding: 0 14px 0 0;
  white-space: nowrap;
}

.btn-group {
  margin-left: auto;
}

.work-box {
  display: flex;
  border-radius: 5px;
  box-shadow: 1px 0 2px 0 rgba(0, 0, 0, 0.1);
  border: 1px solid #dcd5d5;
  margin-bottom: 10px;

  .action-box {
    border-right: 1px solid #dcd5d5;
    width: 20%;
    min-width: 284px;
    height: 75vh;
    min-height: 500px;
    padding: 10px;
    overflow: auto;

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

  .draw-bg {
    overflow: auto;
    height: 75vh;
    min-height: 500px;
    width: 80%;
    background-color: #FCFCFC;

      .draw-box {
        background-color: #FFF;
        outline: 1px solid #666;
        box-shadow: var(--el-box-shadow-light);
        border-radius: 4px;
        margin: 10px auto;
        padding: 10px;

      .not-data {
        color: #999;
      }

      .draw-area {
        min-height: 80%;
        position: relative;

        .draw-canvas {
          padding-bottom: 20px;
        }

        .draw-title {
          text-align: left;
          padding-top: 10px;

        }

        .gas-remark {
          padding: 8px 0;
          text-align: left;
          color: red;

          .remark-tag {
            display: inline-block;
            width: 12px;
            height: 12px;
            border-radius: 2px;
            margin: 0 5px 3px 0;
            vertical-align: middle;
          }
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

}

.btn-box {
  padding: 10px 0;
}

.el-form-item {
  margin-bottom: 2px;
}
</style>