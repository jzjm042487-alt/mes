<template>
  <el-dialog v-model="visible" :title="title" width="340px" :before-close="reset">
    <div class="type-box" v-show="modalType === 0">
      <el-radio-group v-model="drawType">
        <el-radio v-for="item in TypeArr" :label="item.type">{{ item.label }}</el-radio>
      </el-radio-group>
    </div>
    <div v-show="modalType === 1">
      <ParamsForm ref="PARAMSFORM"></ParamsForm>
    </div>
    <template #footer>
      <el-button type="primary" @click="addSave" v-show="modalType === 0">确认</el-button>
      <el-button type="primary" @click="editSave" v-show="modalType === 1">确认</el-button>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { deepClone } from '@/utils/tool';
import { nextTick, ref, inject, computed } from 'vue';
import ParamsForm from './ParamsForm.vue';
import { createItem } from '../utils'
/* ✨ 1.特殊属性 */

const props = defineProps({
  wRatio: { type: Number, default: 1 },
  hRatio: { type: Number, default: 6 },
});

const saveParams = inject('saveParams', (val: any) => { });
const title = computed(() => {
  if (modalType.value === 0) {
    return "选择类型"
  } else if (modalType.value === 1) {
    return "编辑参数"
  }
});


/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);

const PARAMSFORM = ref<any>();
const modalType = ref(0);
const drawType = ref<'rect' | 'gasrect' | 'kong' | 'tipline'>("rect");
const TypeArr = [
  {
    type: "rect",
    label: "次大屏"
  },
  {
    type: "gasrect",
    label: "气割屏"
  },
  {
    type: "kong",
    label: "孔组件"
  },
  {
    type: "tipline",
    label: "标 线"
  },
]


/* ✨ 3.事件函数 */


/* ✨ 4.功能按钮函数 */
function addSave() {
  const data = createItem();
  data.type = drawType.value;
  if (data.type === "kong") {
    if (!data.momrequiredlength) {
      data.momrequiredlength = Number((data.kongWidth / props.wRatio).toFixed(2));
      data.momrequirednumber = Number((data.kongHeight / props.hRatio).toFixed(2));
    } else {
      data.kongWidth = Number((data.momrequiredlength * props.wRatio).toFixed(2));
      data.kongHeight = Number((data.momrequirednumber * props.hRatio).toFixed(2));
    }
  } else if (data.type === "gasrect") {
    // 设置copydata
    data.copydata = [
      {
        "momrequiredlength": 1,
        "momlinenumber": 0,
        "momcolumnnumber": 0,
        "rotate": 0,
        "comments": null,
        "momoffsetdirection": null,
        "momspacingside": null,
        "momformationnumber": "",
        "momformationcode": "",
        "flip": 0,
        "create_date": data.create_date,
        "momgraphdata": "{}",
        "type": "gas"
      },
      {
        "momrequiredlength": 2,
        "momlinenumber": 0,
        "momcolumnnumber": 0,
        "rotate": 0,
        "comments": null,
        "momoffsetdirection": null,
        "momspacingside": null,
        "momformationnumber": "",
        "momformationcode": "",
        "flip": 0,
        "create_date": data.create_date,
        "momgraphdata": "{}",
        "type": "gas"
      }
    ];
  } else if (data.type === "tipline") { 
    data.momrequirednumber = 10;
    data.momrequiredlength = 1000;
    saveParams(data);
    visible.value = false;
    return;
  }
  modalType.value = 1;
  nextTick(() => {
    PARAMSFORM.value && PARAMSFORM.value.setDefaultData(data);
  });
}
// 保存
function editSave() {
  const data = PARAMSFORM.value.getFormData();
  if (data) {
    visible.value = false;
    saveParams(data);
  }
}

/* ✨ 5.默认执行函数 */

/**
 * 初始化  如果传入了数据就做回显，否则就显示类型选择进行新增
 * @param row 要编辑的数据
 */
function init(row?: any) {
  modalType.value = row ? 1 : 0;
  PARAMSFORM.value && PARAMSFORM.value.resetFormData();

  if (modalType.value) {
    const data = deepClone(row);
    nextTick(() => {
      PARAMSFORM.value && PARAMSFORM.value.setDefaultData(data);
    });
  }
  visible.value = true;
}

// 关闭
function reset() {
  PARAMSFORM.value && PARAMSFORM.value.resetFormData();
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped lang="scss">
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
}

.action-box {
  border-right: 1px solid #dcd5d5;
  width: 20%;
  min-width: 270px;
  padding: 10px 10px;
}


.el-form-item {
  margin-bottom: 2px;
}

.btn-box {
  padding: 10px 0;
}

.el-checkbox {
  margin-right: 13px;
}

.min-input {
  width: 62px;
}

.right-angle-l,
.left-angle-l,
.left-angle-r,
.right-angle-r {
  margin: 0 4px;
  width: 0;
  height: 0;
  border: 28px solid transparent;
}

.right-angle-l {
  border-left: 12px solid #b6b6b6;
  border-bottom: none;
  border-right: none;

  &.active {
    border-left: 12px solid red;
  }
}

.right-angle-r {
  margin-top: 3px;
  border-left: 12px solid #b6b6b6;
  border-top: none;
  border-right: none;

  &.active {
    border-left: 12px solid red;
  }
}

.left-angle-l {
  margin-top: 3px;
  border-right: 12px solid #b6b6b6;
  border-top: none;
  border-left: none;

  &.active {
    border-right: 12px solid red;
  }
}

.left-angle-r {
  border-right: 12px solid #b6b6b6;
  border-bottom: none;
  border-left: none;

  &.active {
    border-right: 12px solid red;
  }
}

.right-angle-l:hover,
.left-angle-l:hover,
.left-angle-r:hover,
.right-angle-r:hover {
  cursor: pointer;
}
</style>