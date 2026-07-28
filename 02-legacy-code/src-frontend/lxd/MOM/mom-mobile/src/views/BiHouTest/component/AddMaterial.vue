<template>
  <van-popup v-model:show="visible" position="bottom" class="bihou-drawer" @closed="cancel" style="height: 85%;"
    closeable>
    <div class="fx-col popup-header" style="height: 90%;">
      <div class="title">
        结果组数: <el-input-number v-model="copyNum" size="small" style="width:.9rem"></el-input-number>
        材质规格选择（<el-checkbox v-model="CheckAll" @change="checkChange">全选</el-checkbox>）
      </div>
      <el-divider style="margin: 0;"></el-divider>
      <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="cardClass"
        @click-card="cardClick">
      </ListCard>
    </div>
    <!-- 底部按钮 -->
    <el-divider style="margin: 0;"></el-divider>
    <el-row justify="space-around" class="btn-group" style="width: 100%;padding-top: 0.1rem;">
      <el-button type="primary" style="width: 90%;" @click="submit" round>
        确 认
      </el-button>
    </el-row>
  </van-popup>
</template>
<script lang="ts" setup>
import { ref } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post, } from "@/utils/request";
import { ElLoadingService, ElMessage } from "element-plus";

const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'submit', arr: Array<any>, copyNum: number): void,
}>();

/* ✨ 变量 */

let visible = ref(false);
const copyNum = ref(2);
const CheckAll = ref(true);
let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
const tabsData = ref<{ [x: string]: any[] }>({});
// 卡片字段
let fieldConf = [{
  label: "材质:",
  prop: "material",
}, {
  label: "规格:",
  prop: "specification",
},]

const cardClass = (row: any) => {
  if (row.check) {
    return 'green not-mg';
  } else {
    return 'not-mg';
  }
}
/* ✨ 函数 */

// 初始化
function initData(select: any[]/*父组件改变了选中状态*/, form: any/*父组件传递的表单数据*/) {
  if (select.length === 0) {
    reset();
    const Service = ElLoadingService({text: '加载中...'});

    $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMaterialAndSpecificationInfo`, {
      id: form.id
    },false).then((res) => {
      if (res.data.length === 0) {
        return;
      }
      const materialMap = new Map();
      res.data.forEach((item: any) => {
        materialMap.set(item.material + item.specification, {
          material: item.material,
          specification: item.specification,
          momcjgs: 0,
          momcjbl: 0,
          yjnumber: 0,
          yjbl: 0,
          positiveDeviation: 10,
          negativeDeviation: 10,
          check: true,
        })
      })
      // 设置 检测比列 和 偏差量
      Promise.all([
        $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findPfbInfo`, {
          "momjobnumber": form.momjobnumber,
          "mompartsdrawingnumber": form.mompartsdrawingnumber,
        }, false),
        $post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMaterialAndSpecificationInfoFSB", {
          "momjobnumber": form.momjobnumber,
          "mompartsdrawingnumber": form.mompartsdrawingnumber,
        }, false)
      ]).then((paramsData) => {
        const res1 = paramsData[0].data;
        const res2 = paramsData[1].data;
        if (res1 && res1.length > 0) {
          res1.forEach((item: any) => {
            const key = item.mommaterial + item.momspecification;
            if (materialMap.has(key)) {
              materialMap.get(key).momcjgs = item.momcjgs;
              materialMap.get(key).momcjbl = item.momcjbl;
              materialMap.get(key).yjnumber = item.yjnumber;
              materialMap.get(key).yjbl = item.yjbl;
            }
          })
        }

        if (res2 && res2.length > 0) {
          res2.forEach((item: any) => {
            const key = item.material + item.specification;
            if (materialMap.has(key)) {
              materialMap.get(key).positiveDeviation = item.positivedeviation;
              materialMap.get(key).negativeDeviation = item.negativedeviation;
            }
          })
        }

        listData.value = Array.from(materialMap.values());
        Service.close();
        visible.value = true;
      }).catch(() => {
        Service.close();
      });
    }).catch(() => {
      Service.close();
    });

  } else {
    let idobj: { [id: string]: boolean } = {};
    select.forEach(element => {
      if (element.check === false) {
        idobj[element.id] = true;//这个id需要改变状态
      }
    });
    // 改变选中状态
    listData.value.forEach(item => {
      if (idobj[item.id]) {
        item.check = false;
      }
    });
    visible.value = true;
  }
}

// 取消
function cancel() {
  visible.value = false;
}

// 提交
function submit() {
  const arr = listData.value.filter(item => item.check);
  if (arr.length === 0) {
    ElMessage.error('请选择材质规格');
    return;
  }
  emit("submit", arr , copyNum.value);
  visible.value = false;
}


//点击卡片
function cardClick(row: any, i?: number) {
  row.check = !row.check;
}

/* ✨ 默认执行 */

//重置
function reset() {
  tabsData.value = {};
  listData.value = [];
}
function checkChange(val: boolean) {
  listData.value.forEach(item => {
    item.check = val;
  });
}

defineExpose({
  initData,
})
</script>

<style scoped>
.bihou-drawer {
  background-color: #fafafa;
  padding: 20px 20px 0 20px;
  height: 60%;
  overflow: hidden;
}

.popup-header>.title {
  padding-bottom: 10px;
  font-size: 14px;
  color: var(--igix-primary);
}
</style>