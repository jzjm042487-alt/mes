<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <!-- 手动 -->
          <div v-show="activeName === 'first'">
            <div class="materialreceiving_box">
              <div class="fx materialreceiving">
                <div>是否外来料:</div>
                <el-switch @change="switch_change" v-model="submitform.isforeign" />
              </div>
              <div class="fx materialreceiving">
                <div>工号:</div>
                <div class="inputs">
                  {{ submitform.momJobNumber }}
                </div>
              </div>
              <div class="fx materialreceiving">
                <div>部件图号:</div>
                <div class="inputs">
                  {{ submitform.momPartDrawNo }}
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>目的地:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.destination"
                    placeholder="目的地"
                  >
                    <el-option label="1号库" value="1"></el-option>
                    <el-option label="当班库" value="2"></el-option>
                    <el-option label="转跨平台" value="6"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>长度:</div>
                <div class="inputs" @click="momLengthpopup = true">
                  <span v-if="!submitform.momLength" style="color: #999"
                    >请选择长度</span
                  >
                  <span v-else>{{ submitform.momLength }}</span>
                  <div><el-icon><ArrowDown /></el-icon></div>
                </div>
               
              </div>
              <div class="fx materialreceiving">
                <div>左坡口:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.broove_1"
                    @change="momMaterial_change"
                    
                    placeholder="左坡口"
                  >
                    <el-option label="否" value="0"></el-option>
                     <el-option label="是" value="1"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div>右坡口:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.broove_2"
                    @change="momMaterial_change"
                    
                    placeholder="右坡口"
                  >
                    <el-option label="否" value="0"></el-option>
                     <el-option label="是" value="1"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div>材质:</div>
                <div class="inputs">
                  {{ submitform.momQuality || "-" }}
                </div>
              </div>
              <div class="fx materialreceiving">
                <div>规格:</div>
                <div class="inputs">
                  {{ submitform.momSpecification || "-" }}
                </div>
              </div>
              
              <div class="fx materialreceiving">
                <div>剩余上料数:</div>
                <div class="inputs">
                  {{ submitform.shengyunum || "0" }}
                </div>
              </div>
              <div class="fx materialreceiving">
                <div>可上料数量:</div>
                <div class="inputs">
                  {{ submitform.momUncompletedQuantity || "0" }}
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>数量:</div>
                <div style="width: 74%">
                  <el-input
                    size="default" @input="(val) => handleNumberInput(val, 'momIssuedQuantity',4)"
                    clearable
                    style="width: 98%"
                    maxlength="4"
                    v-model.number="submitform.momIssuedQuantity"
                    placeholder="数量"
                  >
                  </el-input>
                </div>
              </div>
            </div>
          </div>

          <!-- 记录 -->
          <!-- <ListCard
            v-if="activeName === 'second'"
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
          </ListCard> -->
        </div>
      </div>
    </main>
    <el-row
      justify="space-around"
      v-show="activeName === 'first'"
      class="btn-group"
      style="
        position: fixed;
        bottom: 10px;
        width: 100%;
        background-color: white;
      "
    >
      <el-button
        type="primary"
        @click="submit_click(1)"
        size="large"
        style="width: 30%"
        >返回</el-button
      >
      <el-button
        type="primary"
        @click="submit_click(2)"
        size="large"
        style="width: 30%"
        >提交</el-button
      >
    </el-row>

    <!-- 选择长度 -->
    <el-drawer
      v-model="momLengthpopup"
      title="选择长度"
      :zIndex="2000"
      :with-header="false"
      :close-on-click-modal="true"
      direction="btt"
      size="70%"
    >
      <template #default>
        <div style="padding-bottom: 10px; font-size: 16px; font-weight: 600">
          选择长度
        </div>
        <div style="height: 94%; overflow: auto">
          <div
            :class="
              momLengthid == item.ids ? 'momLengthLists' : 'momLengthList'
            "
            v-for="(item, index) in momLengthList"
            :key="index"
            @click="momMaterial_change(item)"
          >
            {{ item.momLengths }}
          </div>
        </div>
      </template>
    </el-drawer>
  </div>
</template>
<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { $post, $get } from "@/utils/request";
import { ElMessage } from "element-plus";
// import utils from "@/utils/utils";
let activeName = ref("first"); //first
let momLengthpopup = ref(false); //长度弹窗
let momLengthid = ref(""); //长度id
let momUncompletedQuantity=ref(0);
let materialNumber=ref(0)
let handleClickdata=ref({});
const momLengthList:any = ref([]); //长度列表
onMounted(() => {
  document.title = "坡口上料";
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(submitform, params);
    getQueryGrooveFeedingDetail();
  }
});
const handleNumberInput = (value, field, maxLength ) => {
  const filtered = value.replace(/[^\d]/g, '');
  const limited = filtered.slice(0, maxLength); // 用参数控制长度
  submitform[field] = limited || null;
};
// 切换是外来料
function switch_change(e:any){
   if(!submitform.isforeign){
    getLKMainDataList(handleClickdata.value)
    // if(materialNumber.value>submitform.momUncompletedQuantity){
    //   submitform.momUncompletedQuantity=momUncompletedQuantity.value
    // }else{
    //   submitform.momUncompletedQuantity=materialNumber.value
    // }
  }else{
    submitform.momUncompletedQuantity=momUncompletedQuantity.value
  }
}
// 选择材质事件
function momMaterial_change(e: any) {
  handleClickdata.value=e
  momUncompletedQuantity.value = e.momUncompletedQuantity;
  momLengthid.value = e.ids;
  submitform.momLength = e.momLength;
  submitform.momQuality = e.momQuality;
  submitform.momSpecification = e.momSpecification;
  submitform.shengyunum=e.momUncompletedQuantity||0;
  getLKMainDataList(e);
  momLengthpopup.value = false;
}
// 重置
async function submit_click(e: any) {
  if (e == 1) {
    window.history.go(-1);
  } else {
    if (!submitform.destination) {
      ElMessage.error("请选择目的地");
      return;
    }
    if (!submitform.momLength) {
      ElMessage.error("请选择长度");
      return;
    }
    if (submitform.momIssuedQuantity>submitform.momUncompletedQuantity) {
      ElMessage.error("数量不能大于可上料数量"+submitform.momUncompletedQuantity);
      return;
    }
    if (!submitform.momIssuedQuantity ) {
      ElMessage.error("数量不能为空");
      return;
    }
    // if (submitform.momIssuedQuantity >) {
    //   ElMessage.error("数量不能小于1");
    //   return;
    // }
    let datas = { ...submitform };
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103/IssueControl",
      datas,
      true
    );
    if (res.status == 200) {
      ElMessage.success(res.info);
      setTimeout(() => {
        window.history.go(-1);
      }, 300);
    } else {
      ElMessage.error(res.info || "提交失败" + res.status);
    }
  }
}
// 如果不是外来料  ： 立库查询的库存大于剩余上料数时。可上料数=剩余上料数   立库库存小于剩余上料数  可上料数=立库库存数（包括0）
// 如果是外来料：可上料数 = 剩余上料数
// 获取可用库存
async function getLKMainDataList(item: any) {
      let outside_diameter=item.momSpecification?item.momSpecification.split("φ")[1].split("×")[0]:''
      let wall_thickness=item.momSpecification?item.momSpecification.split("φ")[1].split("×")[1]:''
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList", 
    {
      warehouseID: "1",
      pageSize: 999,
      currentPage: 1,
      pipe_property:'倒角',
      material_quality:item.momQuality, //材质
      outside_diameter:outside_diameter||'', //外径
      wall_thickness:wall_thickness||'', //壁厚
      material_length: item.momLength,
      part_no: submitform.momJobNumber,
      part_drawing_no: submitform.momPartDrawNo,
      broove_1: 0,
      broove_2: 0,
    }
  );
  materialNumber.value=res.materialNumber||0
  if(submitform.isforeign==false){
    // if(materialNumber.value>submitform.momUncompletedQuantity){
    //   submitform.momUncompletedQuantity=submitform.shengyunum
    // }else{
      submitform.momUncompletedQuantity=materialNumber.value
    // }
  }else{
    submitform.momUncompletedQuantity=submitform.shengyunum
  }
}
 
// 查询详情数据
async function getQueryGrooveFeedingDetail() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103/QueryGrooveFeedingDetail",
    {
      ids:submitform.id,
      // momJobNumber: submitform.momJobNumber || "",
      // momPartDrawNo: submitform.momPartDrawNo || "",
      status: submitform.status,
    }
  );
  if (res.status == 200) {
    if (res.data) {
      res.data.forEach((item: any, index: any) => {
        item.ids = index + 1;
        item.momLengths =item.momLength + "/" + item.momQuality + "/" + item.momSpecification;
      });
      res.data.sort((a, b) => {return a.momLength - b.momLength;})
    }
    momLengthList.value = res.data || [];
  } else {
    momLengthList.value = [];
    ElMessage.error(res.info || "查询坡口上料详情数据失败");
  }
}
// =========== 2.主体列表 ===========
let submitform = reactive({
  destination:'',
  broove_1:'0',
  id: "",
  broove_2:'0',
  isforeign:false,  //是否外来料
  shengyunum:0, //剩余上料数量
  momJobNumber: "", //工号
  momPartDrawNo: "", //部件图号
  momQuality: "", //材质
  momSpecification: "", //规格
  momLength: "", //长度
  momIssuedQuantity: 0, //数量
  status: 0,
  momUncompletedQuantity: 0, //未完成数量
});
interface listType {
  [x: string]: any;
}
let loading = ref(false);


</script>

<style scoped>
.momLengthLists {
  padding: 6px 0;
  font-size: 15px;
  color: #409eff;
  cursor: pointer;
  font-weight: 600;
}
.momLengthList {
  padding: 6px 0;
  font-size: 15px;
  cursor: pointer;
}
.inputs {
  width: 73%;
  padding: 7px 10px;
  background-image: none;
  cursor: text;
  transform: translate3d(0, 0, 0);
  box-shadow: 0 0 0 1px #dcdfe6 inset;
  border-radius: 4px;
  margin-right: 2px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.materialreceiving > div:nth-child(1) {
  width: 90px;
  text-align: left;
}
.materialreceiving {
  width: 100%;
  align-items: center;
  justify-content: space-between;
  padding-top: 15px;
}
.materialreceiving_box {
  width: 94%;
  margin: auto;
}

.Testingtype {
  position: absolute;
  right: 0;
  top: 10px;
  z-index: 3;
}

.headerview {
  width: 50%;
  display: flex;
  align-items: center;
  padding-top: 8px;
}

.pd-btm {
  padding-bottom: 10px;
}

.head-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 500;
  max-width: 100%;
  white-space: nowrap;
  text-overflow: ellipsis;
  color: #333;
  font-size: 17px;
}

.head-box::after {
  content: "";
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
