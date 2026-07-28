<template>
  <div class="body-bg fx-col">
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <!-- 内容 -->
          <!-- 表单 -->
          <div class="header_box">
            <div class="header_view">
              <!-- <div class="header_viewtitle">信息确认</div> -->
              <div style="display: flex;flex-wrap: wrap;">
                <!-- <div class="header_center">工号：{{ routeQuery.jobNumber || '-' }}</div>
                <div class="header_center">部件图号：{{ routeQuery.partDrawingNumber || '-' }}</div> -->

                <div class="header_center" style="width: 100%;align-items: center;text-align: center;">
                  <span>管屏批号：</span>
                  <div class="header_center_content">
                    <DialogPicker :list-data="noData" title="批次号选择" v-model="ShowBatno" type="checkbox"
                    @submit="noChange"></DialogPicker>
                  </div>
                </div>
                <div class="header_center" style="width: 100%;align-items: center;">
                  <span class="header_center_label">信息模板：</span>
                  <el-select v-model="Templateid" style="width: 80%;" @change="Template_click" clearable
                    placeholder="请选择">
                    <el-option v-for="item in Templatedata" :key="item.id" :label="item.name" :value="item.id">
                    </el-option>
                  </el-select>
                </div>
                <div class="header_center" style="width: 100%;padding-bottom: 0;align-items: center;">
                  <span class="header_center_label">检验结果：</span>
                  <el-select v-model="resulthg" style="width: 80%;" placeholder="请选择">
                    <el-option label="合格" value="2"></el-option>
                    <el-option label="不合格" value="1"></el-option>
                  </el-select>
                </div>
                <div class="header_center" style="width: 100%;align-items: center;" @click="drawer = true">
                  <span class="header_center_label">执行人员：</span>
                  <div v-if="userdata.length == 0" style="width: 80%;">请选择<el-icon>
                      <ArrowDown />
                    </el-icon></div>
                  <div v-else style="width: 80%;">
                    <span v-for="(item, index) in userdata" :key="index">
                      {{ index + 1 }}.{{ item.label }}
                      <span v-if="index != userdata.length - 1">，</span>
                    </span>
                    <el-icon style="color:#000">
                      <ArrowDown />
                    </el-icon>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div style="padding-top: 10px;"></div>
          <div style="  height: 60vh; overflow: auto;padding-bottom:80px">

            <div class="center_view" v-for="(item0, index0) in qcItemVoList" :key="index0">
              <div style="padding-bottom: 10px;display: flex;justify-content: space-between;"
                @click="qcItemVoListclick(index0)">
                <div style="padding-left: 0;"><span>{{ index0 + 1 }}、</span><span>{{ item0.groupName }}</span> </div>
                <div style="padding-right: 10px;" v-if="qcItemVoListindex == index0"><el-icon>
                    <ArrowUp />
                  </el-icon></div>
                <div style="padding-right: 10px;" v-else><el-icon>
                    <ArrowDown />
                  </el-icon></div>
              </div>
              <div v-for="(item, index) in item0.qcItems" v-if="qcItemVoListindex == index0" :key="index"
                style="width: 100%;">
                <div style="width: 100%;font-weight: 600;"><span>{{ index + 1 }}.</span>{{ item.name }}</div>
                <!-- 文本输入框 -->
                <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                  v-for="(items, indexs) in item.resultSetsNum">
                  <div style="padding: 10px 0;">第{{ indexs + 1 }}组：</div>
                  <el-input size="" type="text" :key="index" v-model="items.value" placeholder="请输入"></el-input>
                </div>
                <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                  v-for="(items, indexs) in item.resultSetsNum">
                  <div style="padding: 10px 0;">第{{ indexs + 1 }}组：</div>
                  <el-input size="" type="text" :key="index" v-model="items.value" placeholder="请输入"></el-input>
                </div>
                <!-- 数字输入框 没有小数点 -->
                <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                  v-for="(items, indexs) in item.resultSetsNum">
                  <div style="padding: 10px 0;">第{{ indexs + 1 }}组：</div>
                  <el-input size="" type="text" :key="index" oninput="value=value.replace(/[^0-9]/g,'')"
                    v-model="items.value" placeholder="请输入"></el-input>
                </div>
                <!-- 数字输入框 有小数点 -->
                <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                  v-for="(items, indexs) in item.resultSetsNum">
                  <div style="padding: 10px 0;">第{{ indexs + 1 }}组：</div>
                  <el-input size="" type="text" :key="index" v-model="items.value" placeholder="请输入"></el-input>
                </div>
                <!-- 单选按钮 -->
                <div style="width: 100%;" v-if="item.moduleType == 3 && item.itemValue.length > 0">
                  <div style="padding: 0 10px;">
                    <el-radio v-model="item.defaultValue" size="small" :label="items"
                      v-for="(items, indexs) in item.itemValue" :key="indexs"></el-radio>
                  </div>
                </div>
                <!-- 多选按钮 -->
                <div style="width: 100%;" v-if="item.moduleType == 4 && item.itemValue.length > 0">
                  <div style="padding: 0 10px;">
                    <el-checkbox-group v-model="item.defaultValue">
                      <el-checkbox v-for="(item2, index2) in item.itemValue" :key="index2" :label="item2"></el-checkbox>
                    </el-checkbox-group>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 选择人员 -->
          <el-drawer v-model="drawer" direction="btt" size="65vh" :close-on-click-modal="true" title="I am the title"
            :with-header="false">
            <div class="drawer_header_view">
              <div @click="drawer = false">取消</div>
              <div @click="user_save">确定</div>
            </div>
            <div style="padding-top: 70px;">
              <div class="userlist_center" v-for="(item, index) in userList" :key="index" @click="name_click(index)">
                <div :class="item.show == true ? 'userlist_name' : ''">
                  <el-icon v-if="item.show == true" color="#1989fa" size="18">
                    <Check />
                  </el-icon>{{ index + 1 }}：{{ item.label }}
                </div>
              </div>
            </div>
          </el-drawer>
          <!-- 预览弹出 -->
          <el-drawer v-model="popup" direction="btt" size="90vh" :close-on-click-modal="true" title="I am the title"
            :with-header="false">
            <div class="drawer_header_view">
              <el-button type="" @click="popup = false" size="small" :disabled="btnAble">取消</el-button>
              <el-button type="primary" @click="submit_save" size="small" :disabled="btnAble">提交</el-button>
            </div>
            <el-divider style="margin: 0;"></el-divider>
            <div style="">
              <div class="header_center" style="width: 100%;align-items: center;">管屏批次号：
                <span>{{batno.join(',')}}</span>
              </div>
              <div class="header_center" style="width: 100%;align-items: center;">信息模板：
                <el-select v-model="Templateid" style="width: 70%;" disabled @change="Template_click" clearable
                  placeholder="请选择">
                  <el-option v-for="item in Templatedata" :key="item.id" :label="item.name" :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div class="header_center" style="width: 100%;align-items: center;">
                <div>执行人员：</div>
                <div v-if="userdata.length == 0" style="width: 70%;">请选择<el-icon>
                    <ArrowDown />
                  </el-icon></div>
                <div v-else style="width: 70%;">
                  <span v-for="(item, index) in userdata" :key="index">{{ item.label }}
                    <span v-if="index != userdata.length - 1">，</span>
                  </span>
                </div>
              </div>
              <div class="header_center" style="width: 100%;padding-bottom: 0;align-items: center;">检验结果：
                <span>{{ resulthg == '2' ? '合格' : '不合格' }}</span>
              </div>
              <div>
                <div class="center_view" v-for="(item0, index0) in qcItemVoList" :key="index0">
                  <div style="padding-bottom: 10px;display: flex;justify-content: space-between;"
                    @click="qcItemVoListclick(index0)">
                    <div style="padding-left: 0;"><span>{{ index0 + 1 }}</span>、<span>{{ item0.groupName }}</span>
                    </div>
                    <div style="padding-right: 10px;" v-if="qcItemVoListindex == index0"><el-icon>
                        <ArrowUp />
                      </el-icon></div>
                    <div style="padding-right: 10px;" v-else><el-icon>
                        <ArrowDown />
                      </el-icon></div>
                  </div>
                  <div v-for="(item, index) in item0.qcItems" v-if="qcItemVoListindex == index0" :key="index"
                    style="width: 100%;">
                    <div style="width: 100%;font-weight: 600;"><span>{{ index + 1 }}.</span> {{ item.name }}</div>
                    <!-- 文本输入框 -->
                    <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                      v-for="(items, indexs) in item.resultSetsNum">
                      <div style="padding: 10px 0;">第{{ indexs + 1 }}组：{{ items.value }}</div>
                      <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                    </div>
                    <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                      v-for="(items, indexs) in item.resultSetsNum">
                      <div style="padding: 10px 0;">第{{ indexs + 1 }}组：{{ items.value }}</div>
                      <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                    </div>
                    <!-- 数字输入框 没有小数点 -->
                    <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                      v-for="(items, indexs) in item.resultSetsNum">
                      <div style="padding: 10px 0;">第{{ indexs + 1 }}组：{{ items.value }}</div>
                      <!-- <el-input size=""  type="text" :key="index" oninput="value=value.replace(/[^0-9]/g,'')" v-model="items.value" placeholder="请输入" ></el-input> -->
                    </div>
                    <!-- 数字输入框 有小数点 -->
                    <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                      v-for="(items, indexs) in item.resultSetsNum">
                      <div style="padding: 10px 0;">第{{ indexs + 1 }}组：{{ items.value }}</div>
                      <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                    </div>
                    <!-- 单选按钮 -->
                    <div style="width: 100%;" v-if="item.moduleType == 3 && item.itemValue.length > 0">
                      <div style="padding: 0 10px;">
                        <el-radio disabled v-model="item.defaultValue" size="small" :label="items"
                          v-for="(items, indexs) in item.itemValue" :key="indexs"></el-radio>
                      </div>
                    </div>
                    <!-- 多选按钮 -->
                    <div style="width: 100%;" v-if="item.moduleType == 4 && item.itemValue.length > 0">
                      <div style="padding: 0 10px;">
                        <el-checkbox-group v-model="item.defaultValue">
                          <el-checkbox disabled v-for="(item2, index2) in item.itemValue" :key="index2"
                            :label="item2"></el-checkbox>
                        </el-checkbox-group>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </el-drawer>
          <!-- 底部按钮 -->
          <el-row justify="space-around" class="btn-group">
            <el-button type="primary" icon="Back" @click="buttom_click(1)" size="large" style="width: 35%;"
              :disabled="btnAble">返回</el-button>
            <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;"
              :disabled="btnAble">预览</el-button>
          </el-row>

        </div>
      </div>
    </main>
  </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import { $get, $post } from "@/utils/request";
import { ElMessage } from 'element-plus';
import DialogPicker from "@/components/DialogPicker.vue";

onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  getuserList();   //获取派工人员数据
  getTemplate();   //获取模板数据
  getNO();
})

let btnAble = computed(() => {
  return false
})
// 表单
// const HeaderSearch = ref()/* 声明ref DOM */ 
let routeQuery = ref<any>({
  dispatchOrderId: {
    dispatchOrderId: ''
  }
})//上一个页面的传参
let resulthg = ref('2')
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let drawer = ref(false)   //自定义人员选择弹窗
let popup = ref(false)    //预览弹窗
let Templateid = ref('')    //信息模板选择的id
let qcItemVoListindex = ref(-1)   //项次展开收起下标
let qcItemVoList = ref<listType[]>([])   //信息模板详情
// 下拉选择模板数据
const ShowBatno = ref("");   //显示批号
//批号
let batno = ref<string[]>([]);
let noData = ref<any[]>([]);
let Templatedata = ref<listType[]>([]);
let userList = ref<listType[]>([])   //人员选择数据
let userdata = ref<listType[]>([])   //人员已选后

// 点击分组展开收起
function qcItemVoListclick(e: any) {
  qcItemVoListindex.value = qcItemVoListindex.value == e ? -1 : e
}
// 选择完成人员后确定按钮
function user_save(e: any) {
  let userids: Array<{}> = []
  userList.value.forEach((item: any) => {
    if (item.show == true) {
      userids.push({
        'id': item.userCode,
        'label': item.label
      })
    }
  })
  userdata.value = userids
  if (e == 1) {

  } else {
    drawer.value = false
  }
}
// 选择用户
function name_click(e: any) {
  userList.value.forEach((item: any, index: any) => {
    if (e == index) {
      item.show = !item.show
    }
  })
  user_save(1)
}
// 获取人员数据
async function getuserList() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers', { teamNames: ['质检班组'] })
  if (res.length > 0) {
    res.forEach((item: any) => {
      item.label = item.teamName + '_' + item.userName
      item.show = false
    })
    userList.value = res
    getuser()
  }
}
// 获取当前用户ID
async function getuser() {
  let res = await $get('/api/runtime/sys/v1.0/websession')
  if (res.sessionId) {
    let sessionId = ref<any>({});    //信息模板选择的id
    userList.value.forEach((item: any) => {
      if (res.sessionId == item.userCode) {
        item.show = true
        sessionId = item
      }
    })
    userdata.value = sessionId.value.id ? [sessionId] : []
  }
}

// 获取信息模板数据
async function getTemplate() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate', {
    qcFormTemplateId: routeQuery.value.qcFormTemplateId,
    qcStandardId: routeQuery.value.qcStandardId
  })
  // console.log('获取信息模板数据', res)
  if (res.length > 0) {
    Templatedata.value = res
  }
}

// 获取管屏批号
async function getNO() {
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/flawDetectModel/batchNo/${routeQuery.value.id}`)
  noData.value = res ? res.map((item: any) => { return { value: item.batchNo, label: item.batchNo } }) : [];

}
function noChange(val: any) {
  batno.value = val;
}

// 获取信息模板详情数据
async function getTemplate_detail(id: any) {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/app/' + id)
  // console.log('获取信息模板详情',res);
  if (res.qcGroups.length > 0) {
    res.qcGroups.forEach((item1: any) => {
      item1.qcItems.forEach((item: any) => {
        (item.itemValue2 = item.itemValue),
          (item.itemValue = item.itemValue
            ? item.itemValue.split(",")
            : []),
          (item.defaultValue = item.defaultValue
            ? item.defaultValue.split(",")
            : []);
        item.resultSetsNum = item.resultSetsNum;
        if (
          (item.qcType == 3 && item.moduleType == 1) ||
          (item.qcType == 3 && item.moduleType == 2) ||
          (item.qcType == 2 && item.moduleType == 2) ||
          (item.qcType == 1 && item.moduleType == 2) ||
          (item.qcType == 2 && item.moduleType == 1)
        ) {
          let resultSetsNum = [];
          for (let index = 0; index < item.resultSetsNum; index++) {
            resultSetsNum.push({ value: "" });
          }
          item.resultSetsNum = resultSetsNum;
        }
      });
      item1.qcItems.forEach((item: any) => {
        if (
          Array.isArray(item.defaultValue) &&
          Array.isArray(item.resultSetsNum)
        ) {
          item.defaultValue.forEach((it: any, in1: any) => {
            item.resultSetsNum.forEach((it2: any, in2: any) => {
              if (in1 == in2) {
                it2.value = it;
              }
            });
          });
        }
        if (item.moduleType == 3 && item.itemValue.length > 0) {
          item.defaultValue = item.defaultValue[0];
        }
      });
    })
    qcItemVoList.value = res.qcGroups
  } else {
    qcItemVoList.value = [qcItemVoList.value]
  }

  // console.log('获取信息模板详情数据', res)

}

//   选择模板事件
function Template_click(id: any) {
  getTemplate_detail(id)
}
// 报工
async function submit_save() {
  let reportWorkerIds: Array<{}> = []
  userdata.value.forEach((item: any) => {
    reportWorkerIds.push(item.id)
  })
  // routeQuery.value.forEach((item:any)=>{
  //     sliceBitIds.push(item.id)
  // })
  let datas: any = {
    ids: [routeQuery.value.id], //质检任务id
    reportWorkerIds: reportWorkerIds, //报工人Id(多个用逗号隔开)
    qdtDefaultId: Templateid.value, //数据模版ID
    qcTypeInResults: [],
    batchNo: batno.value, //批号
    qualified: resulthg.value
  };
  qcItemVoList.value.forEach((item1: any) => {
    item1.qcItems.forEach((item: any, index: any) => {
      if (
        (item.qcType == 3 && item.moduleType == 1) ||
        (item.qcType == 3 && item.moduleType == 2) ||
        (item.qcType == 2 && item.moduleType == 2) ||
        (item.qcType == 1 && item.moduleType == 2) ||
        (item.qcType == 2 && item.moduleType == 1)
      ) {
        let defaultValue2 = [];
        for (let index = 0; index < item.resultSetsNum.length; index++) {
          defaultValue2.push(item.resultSetsNum[index].value);
        }
        item.defaultValue2 = defaultValue2;
      }
      if (item.moduleType == 4) {
        let defaultValue2: Array<{}> = []
        item.defaultValue.forEach((item2: any) => {
          defaultValue2.push(item2);
        });
        item.defaultValue2 = defaultValue2;
      } else if (item.moduleType == 3) {
        item.defaultValue2 = [item.defaultValue];
      }
      datas.qcTypeInResults.push({
        id: "", //数据ID 不传值可选
        qcRelationId: "", //普通质检ID,探伤片位ID 不传值可选
        qdtDefaultId: item.qdtDefaultId,
        qcGroupName: item.groupName, //项次分组名称
        qcItemName: item.name, //项次名称
        qcResult: item.defaultValue2
          ? item.defaultValue2.join(",")
          : item.defaultValue2, //默认值(多个用逗号隔开)
      });
    });
  })
  await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/flawDetectModel/typeIn', datas)
  // console.log(res)
  window.history.go(-1);
  ElMessage.success('保存成功！');
}
// 确定
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1); return
  }
  if (!noData.value) {
    ElMessage.warning('请先选择批次号'); return
  }
  if (!Templateid.value) {
    ElMessage.warning('请先选择信息模板'); return
  }
  if (userdata.value.length == 0) {
    ElMessage.warning('请选择执行人员'); return
  }

  popup.value = true; return

}


</script>

<style scoped>
.userlist_name {
  color: #1989fa;
}

.userlist_center {
  font-size: 16px;
  padding-bottom: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.drawer_header_view {
  position: relative;
  top: -7px;
  left: 3%;
  width: 94%;
  height: 30px;
  background-color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 18px;
}

.center_view>div>div {
  padding-left: 10px;
}

.center_view>div:nth-child(1) {
  border-bottom: 1px solid #c3c0c0;
  /* padding-bottom: 10px; */
  padding-top: 0;
  width: 100%;
  padding-left: 6px;
  font-weight: 600;
  font-size: 18px;
}

.center_view>div {
  font-size: 16px;
  text-align: left;
  padding-top: 10px;
}

.center_view {
  padding-top: 10px;
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;

}

.qrcode_view {
  position: relative;
  width: 100%;
  background-color: white;
  padding: 10px 0;
  margin-top: 2px;
}

.header_center {
  font-size: 14px;
  text-align: left;
  padding-top: 10px;
  display: flex;
}

.header_center>.header_center_content {
  width: 80%;
}

.header_viewtitle {
  text-align: left;
  font-size: 17px;
  font-weight: 600;
  width: 100%;
  padding-bottom: 10px;
  margin-bottom: 15px;
  border-bottom: 1px solid #d3d0d0;
}

.header_view {
  width: 94%;
  margin: auto;
}

.header_box {
  width: 100%;
  margin: auto;
  background-color: white;
  padding-bottom: 15px;
}

.btn-group {
  width: 100%;
  position: absolute;
  bottom: 0;
  left: 0;
  z-index: 2;
  padding-top: 10px;
  padding-bottom: 10px;
}

.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.header-search {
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
  content: '';
}
</style>
