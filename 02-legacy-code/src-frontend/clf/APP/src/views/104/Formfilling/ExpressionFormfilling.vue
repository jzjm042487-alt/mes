<template>
  <div class="body-bg fx-col">
    <main style="overflow: auto; background-color: #eff2f5; height: 100%">
      <div class="no-search">
        <div class="el-tab-pane fx-col">
          <!-- 表单 -->
          <div class="header_box">
            <div class="header_view">
              <div style="display: flex; flex-wrap: wrap">
                <div class="header_center">
                  工号：{{ routeQuery.jobnumber || "-" }}
                </div>
                <div class="header_center">
                  部件图号：{{ routeQuery.partsdrawingnumber || "-" }}
                </div>
                <div class="header_center">
                  部件名称：{{ routeQuery.partsdrawingname || "-" }}
                </div>
                <div class="header_center">
                  零件图号：{{ routeQuery.componentdrawingnumber || "-" }}
                </div>
                <div class="header_center" style="width: 100%">
                  零件名称：
                  <div style="width: 80%">
                    {{ routeQuery.componentdrawingname || "-" }}
                  </div>
                </div>
                <div class="header_center">
                  材质：{{ routeQuery.mrl || "-" }}
                </div>
                <div class="header_center">
                  <span>规格：</span>
                  <div v-if="routeQuery.specification">
                    {{
                      routeQuery.specification.length == 1
                        ? "-"
                        : routeQuery.specification
                    }}
                  </div>
                </div>
                <div class="header_center">
                  长度：{{ routeQuery.len || "-" }}
                </div>
                <div class="header_center">
                  WPS号：{{ routeQuery.momzcwjandhc || "-" }}
                </div>
                <div class="header_center" style="width: 100%">
                  派工备注：{{ routeQuery.dispatchRemark || "-" }}
                </div>
                <div class="header_center" style="width: 100%">
                  工序信息：{{ routeQuery.processinfo || "-" }}
                </div>
                <div class="header_center" style="width: 100%">
                  工序内容：{{ routeQuery.processcontent || "-" }}
                </div>
                <div
                  class="header_center"
                  style="width: 100%; align-items: center"
                >
                  质检类型：
                  <el-select
                    :disabled="routeQuery.title == '编辑'"
                    v-model="qcTaskType"
                    style="width: 76%"
                    placeholder="请选择"
                  >
                    <el-option label="专检" value="2"></el-option>
                    <!-- <el-option label="自检" value="3"></el-option> -->
                    <el-option label="首检" value="4"></el-option>
                    <el-option label="抽检" value="5"></el-option>
                    <!-- <el-option label="互检" value="6"></el-option> -->
                  </el-select>
                </div>
                <div
                  class="header_center"
                  style="width: 100%; align-items: center"
                >
                  表单名称：
                  <el-select
                    v-model="qcFormTemplateId"
                    :disabled="routeQuery.title == '编辑'"
                    ref="selectblur"
                    @visible-change="momallocationidVisible"
                    filterable
                    @change="qcFormTemplateId_change"
                    style="width: 76%"
                    placeholder="请选择"
                  >
                    <el-option
                      v-for="item in qcFormTemplateNamelist"
                      :key="item.id"
                      :label="item.name"
                      :value="item.id"
                    >
                    </el-option>
                  </el-select>
                </div>
                <!-- <div class="header_center" style="width: 100%;align-items: center;">
                                    检验标准：
                                    <el-select disabled v-model="qcStandardId"  filterable style="width: 76%;"
                                        placeholder="请选择">
                                        <el-option v-for="item in qcStandardNameData" :key="item.qcStandardId"
                                            :label="item.qcStandardName" :value="item.qcStandardId">
                                        </el-option>
                                    </el-select>
                                </div> -->
                <div
                  class="header_center"
                  style="width: 100%; align-items: center"
                >
                  技术要求：
                  <el-select
                    multiple
                    v-model="actualStandardId"
                    :disabled="routeQuery.title == '编辑'"
                    ref="selectblur2"
                    @visible-change="momallocationidVisible2"
                    filterable
                    style="width: 60%"
                    placeholder="请选择"
                  >
                    <el-option
                      v-for="item in actualStandardNameData"
                      :key="item.id"
                      :label="item.momLLevelCode"
                      :value="item.id"
                    >
                    </el-option>
                  </el-select>
                  <el-button
                    type="primary"
                    style="margin-left: 16px"
                    :disabled="taskid ? true : false"
                    @click.stop="generate_change"
                    >生成</el-button
                  >
                </div>
                <!-- 生成后才显示 -->
                <div
                  class="header_center"
                  v-if="taskid"
                  style="width: 100%; align-items: center"
                >
                  报工时间：
                  <el-date-picker
                    style="width: 76%"
                    v-model="qcReportingDate"
                    clearable
                    type="datetime"
                    placeholder="报工时间"
                  />
                </div>
                <div
                  class="header_center"
                  v-if="taskid"
                  style="width: 100%; align-items: center"
                >
                  报工人员：
                  <el-select
                    style="width: 80%"
                    ref="selectblur2"
                    @visible-change="momallocationidVisible2"
                    multiple
                    filterable
                    v-model="personnelselection"
                    clearable
                    placeholder="人员选择"
                  >
                    <el-option
                      v-for="item in personnelList"
                      :key="item.id"
                      :label="item.label"
                      :value="item.value"
                    >
                    </el-option>
                  </el-select>
                </div>
                <div
                  class="header_center"
                  v-if="taskid"
                  style="width: 100%; align-items: center"
                >
                  数据模版：
                  <el-select
                    v-model="formtemplatesListdata"
                    @change="Template_click"
                    style="width: 76%"
                    placeholder="请选择"
                  >
                    <el-option
                      v-for="item in formtemplatesList"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    >
                    </el-option>
                  </el-select>
                </div>
              </div>
            </div>
          </div>
          <div style="padding-top: 10px"></div>
          <div
            style="height: 50vh; overflow: auto; margin-bottom: 70px"
            v-if="qcItemVoList.length > 0"
          >
            <div
              class="center_view"
              v-for="(item0, index0) in qcItemVoList"
              :key="index0"
            >
              <div
                style="
                  padding-bottom: 10px;
                  display: flex;
                  justify-content: space-between;
                "
                @click="qcItemVoListclick(index0)"
              >
                <div style="padding-left: 0">
                  <span>{{ index0 + 1 }}</span>
                  <span>{{ item0.groupName }}</span>
                </div>
                <div style="padding-right: 10px" v-if="item0.show == true">
                  <el-icon>
                    <ArrowUp />
                  </el-icon>
                </div>
                <div style="padding-right: 10px" v-else>
                  <el-icon>
                    <ArrowDown />
                  </el-icon>
                </div>
              </div>
              <div
                v-for="(item, index) in item0.qcItems"
                v-if="item0.show == true"
                :key="index"
                style="width: 100%"
              >
                <div style="width: 100%; font-weight: 600">
                  <span>{{ Number(index) + 1 }}</span> {{ item.name }}
                </div>
                <div
                  v-if="item.hasConclusion == 1"
                  style="padding-bottom: 10px"
                >
                  结论：
                  <el-radio
                    v-model="item.conformResult"
                    label="合格"
                  ></el-radio>
                  <el-radio
                    v-model="item.conformResult"
                    label="不合格"
                  ></el-radio>
                </div>
                <!-- 动态表单 dynamicValue==1 -->
                <div
                  style="
                    display: flex;
                    align-items: center;
                    padding-bottom: 10px;
                  "
                >
                  <span>技术文件：</span>
                  <div v-if="item.dynamicValue == 1" style="width: 55%">
                    <el-select
                      v-model="item.technicalFile"
                      filterable
                      clearable
                      @visible-change="dynamicValue_change(item)"
                      style="width: 100%"
                      placeholder="请选择"
                    >
                      <el-option
                        v-for="(items, indexs) in item.defaultValue3"
                        :label="items"
                        :key="indexs"
                        :value="items"
                      ></el-option>
                    </el-select>
                  </div>
                  <div v-else style="width: 55%">
                    <el-input
                      size=""
                      type="text"
                      style="width: 100%"
                      v-model="item.technicalFile"
                      placeholder="请输入"
                    ></el-input>
                  </div>
                  <el-button @click.stop="copy_change(index0, index)"
                    >复制</el-button
                  >
                </div>
                <div>
                  <!-- 文本输入框 -->
                  <div
                    class="fx"
                    style="width: 90%"
                    v-if="item.qcType == 3 && item.moduleType == 1"
                    v-for="(items, indexs) in item.resultSetsNum"
                  >
                    <div
                      style="padding: 10px 0"
                      v-if="item.resultSetsNum.length > 1"
                    >
                      第{{ Number(indexs)+ 1 }}组：
                    </div>
                    <div v-else>实测值：</div>
                    <el-input
                      size=""
                      style="width: 80%"
                      type="text"
                      :key="index"
                      v-model="items.value"
                      placeholder="请输入"
                    ></el-input>
                  </div>
                  <div
                    style="width: 90%"
                    v-if="item.qcType == 2 && item.moduleType == 1"
                    v-for="(items, indexs) in item.resultSetsNum"
                  >
                    <div
                      style="padding: 10px 0"
                      v-if="item.resultSetsNum.length > 1"
                    >
                      第{{ Number(indexs)+ 1 }}组：
                    </div>
                    <div v-else>实测值：</div>
                    <el-input
                      size=""
                      style="width: 80%"
                      type="text"
                      :key="index"
                      v-model="items.value"
                      placeholder="请输入"
                    ></el-input>
                  </div>
                  <!-- 数字输入框 没有小数点 -->
                  <div
                    class="fx"
                    style="width: 90%"
                    v-if="item.qcType == 3 && item.moduleType == 2"
                    v-for="(items, indexs) in item.resultSetsNum"
                  >
                    <div
                      style="padding: 10px 0"
                      v-if="item.resultSetsNum.length > 1"
                    >
                      第{{ Number(indexs)+ 1 }}组：
                    </div>
                    <div v-else>实测值：</div>
                    <!-- <el-input size="" type="text" :key="index"
                                        oninput="value=value.replace(/[^0-9]/g,'')" v-model="items.value"
                                        placeholder="请输入"></el-input> -->
                    <el-input-number
                      size="large"
                      style="width: 80%"
                      placeholder="整数"
                      v-model="items.value"
                      :precision="0"
                      :step="1"
                      :min="1"
                      :max="1000"
                    />
                  </div>
                  <!-- 数字输入框 有小数点 -->
                  <div
                    style="width: 90%"
                    v-if="item.qcType == 2 && item.moduleType == 2"
                    v-for="(items, indexs) in item.resultSetsNum"
                  >
                    <div
                      style="padding: 10px 0"
                      v-if="item.resultSetsNum.length > 1"
                    >
                      第{{ Number(indexs)+ 1 }}组：
                    </div>
                    <div v-else>实测值：</div>
                    <!-- :precision="item.precisionNum" -->
                    <el-input-number
                      size="large"
                      style="width: 80%"
                      placeholder="位小数"
                      v-model="items.value"
                      :step="0.5"
                      :min="0"
                      :max="1000"
                    />
                    <!-- <el-input size="" type="text" :key="index" v-model="items.value" 
                                        placeholder="请输入"></el-input> -->
                  </div>
                  <!-- 单选按钮 -->
                  <div
                    style="width: 100%"
                    v-if="item.moduleType == 3 && item.itemValue.length > 0"
                  >
                    <div style="padding: 0 10px">
                      <el-radio
                        v-model="item.defaultValue"
                        size="small"
                        :label="items"
                        v-for="(items, indexs) in item.itemValue"
                        :key="indexs"
                      ></el-radio>
                    </div>
                  </div>
                  <!-- 多选按钮 -->
                  <div
                    style="width: 100%"
                    v-if="item.moduleType == 4 && item.itemValue.length > 0"
                  >
                    <div
                      style="padding: 0 10px"
                      v-if="item.downBoxDisplay == false"
                    >
                      <el-checkbox-group v-model="item.defaultValue">
                        <el-checkbox
                          v-for="(item2, index2) in item.itemValue"
                          :key="index2"
                          :label="item2"
                        ></el-checkbox>
                      </el-checkbox-group>
                    </div>
                    <div style="padding: 0 10px" v-else>
                      <el-select
                        style="width: 92%"
                        multiple
                        filterable
                        v-model="item.defaultValue"
                        clearable
                        placeholder="请选择"
                      >
                        <el-option
                          v-for="(item5, index) in item.itemValue"
                          :key="index"
                          :label="item5"
                          :value="item5"
                        ></el-option>
                      </el-select>
                    </div>
                  </div>
                  <!-- 文件上传 -->
                  <div
                    v-if="item.moduleType == 5"
                    @click="getindex(index, index0)"
                  >
                    <div v-if="item.defaultValue.length < 1">
                      <van-uploader
                        :after-read="afterRead"
                        :before-read="beforeRead"
                        :multiple="false"
                        accept="image/*"
                        :max-count="1"
                      >
                        <van-button icon="plus" size="mini" type="primary"
                          >上传文件</van-button
                        >
                      </van-uploader>
                    </div>
                    <div v-if="item.defaultValue.length > 0">
                      <van-uploader
                        v-model="item.fileList"
                        :max-count="1"
                        :deletable="false"
                        preview-size="5rem"
                      />
                      <!-- <el-button
                        type="primary"
                        @click="del_images(index0, index)"
                        >删除图片</el-button
                      > -->
                      <!-- <el-button type="primary" >预览</el-button>
                                        <el-button type="primary" >删除</el-button> -->
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <!-- 底部按钮 -->
          <el-row justify="space-around" class="btn-group" v-if="taskid">
            <el-button
              type="primary"
              @click="buttom_click(1)"
              size="large"
              style="width: 35%"
              :disabled="btnAble"
              >返回</el-button
            >
            <el-button
              type="primary"
              @click="buttom_click(2)"
              size="large"
              style="width: 35%"
              :disabled="btnAble"
              >保存</el-button
            >
          </el-row>
        </div>
      </div>
    </main>
  </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import axios from "axios";
import { $get, $post, $put, $del } from "@/utils/request";
import { ElMessage } from "element-plus";
import utils from "@/utils/utils.ts";
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    if (params.datas) {
      (actualStandardId.value = params.actualStandardId
        ? params.actualStandardId.split(",")
        : []), //技术要求id
        (actualStandardName.value = params.actualStandardName
          ? params.actualStandardName.split(",")
          : []), //技术要求名称
        (params.datas.title = params.title);
      qcTaskType.value = params.qcTaskType + ""; // 类型
      qcFormTemplateId.value = params.qcFormTemplateId; //表单名称id
      qcStandardId.value = params.qcStandardId; //检验标准id
      taskid.value = params.id; //任务id
      formtemplatesListdata.value = params.qdtDefaultId;
      Object.assign(routeQuery.value, params.datas);
      get_qcStandardName(params.qcFormTemplateId);
      get_qcreportrecordpage_frm(params.id);
      setTimeout(() => {
        get_formtemplates();
      }, 100);
      setTimeout(() => {
        get_Data_template_detail2(params.id);
      }, 300);
    } else {
      Object.assign(routeQuery.value, params);
    }
  }
  qcReportingDate.value = utils.datachange("", "");
  get_qcFormTemplateName(); //获取表单模版下拉数据
  get_users(); //获取报工人员的数据
  get_actualStandardName(); //获取技术要求下拉数据
  actionUrl.value = location.host;
});
let qcFormTemplateNamelist:any = ref([]); //表单名称下拉数据
let qcReportingDate = ref(""); //报工时间
let qcTaskType = ref("2"); //质检类型
let qcFormTemplateId = ref(""); //表单名称id
let qcStandardId = ref(""); //检验标准id
let taskid = ref(""); //任务id
let qcStandardNameData :any= ref([]); //检验标准下拉数据
let formtemplatesList:any = ref([]); //数据模版下拉数据
let formtemplatesListdata:any = ref([]); //数据模版已选中的数据
let Datatemplate_data = ref([]); //选择数据模版后显示的数据
let personnelList:any = ref([]); //报工人员下拉数据
let personnelselection:any = ref([]); //报工人员已选的数据
let actualStandardNameData:any = ref([]); //技术要求下拉数据
let actualStandardName:any = ref([]); //技术标准名称
let actualStandardId = ref([]); //技术标准id

let actionUrl = ref(""); //获取当前浏览器地址
let imguploadindex = ref("");
let btnAble = computed(() => {
  return false;
});
let routeQuery:any = ref({}); //上一个页面的传参
interface listType {
  [x: string]: any;
}
let qcItemVoListindex = ref(-1); //项次展开收起下标
let qcItemVoList = ref<listType[]>([]); //信息模板详情
// 表单名称 检验标准 报工人员搜索
const selectblur = ref();
const selectblur2 = ref();
function momallocationidVisible(data: any) {
  if (!data) {
    selectblur.value.blur();
  }
}
function momallocationidVisible2(data: any) {
  if (!data) {
    selectblur2.value.blur();
  }
}

// 复制技术文件给实测值
function copy_change(index0: any, index: any) {
  if (!qcItemVoList.value[index0].qcItems[index].technicalFile) {
    ElMessage.error("请先维护数据再点击复制");
    return;
  } else {
    qcItemVoList.value[index0].qcItems[index].resultSetsNum[0].value =
      qcItemVoList.value[index0].qcItems[index].technicalFile;
    ElMessage.success("复制成功");
  }
}
// 触发动态表单的时候
function dynamicValue_change(e: any) {
  let defaultValueArr:any = [];
  if (e.name) {
    for (let i = 0; i < e.defaultValues.length; i++) {
      let item = e.defaultValues[i];
      for (const key in item) {
        if (item.hasOwnProperty(key)) {
          // 如果有name

          if (e.name && e.name + "" == key) {
            defaultValueArr.push(item[key]);
          }
        }
      }
    }
  }
  if (e.referenceNames) {
    let arrlist:any = [];
    let referenceNames = e.referenceNames.split(",");
    qcItemVoList.value.forEach((item: any) => {
      item.qcItems.forEach((items: any) => {
        referenceNames.forEach((item3: any) => {
          if (item3 == items.name) {
            for (let i = 0; i < items.defaultValues.length; i++) {
              let item2 = items.defaultValues[i];
              for (const key in item2) {
                if (item2.hasOwnProperty(key)) {
                  if (
                    items.technicalFile &&
                    items.technicalFile == item2[key]
                  ) {
                    arrlist.push(item2);
                  }
                }
              }
            }
          }
        });
      });
    });

    for (let i = 0; i < arrlist.length; i++) {
      let item2 = arrlist[i];
      for (const key in item2) {
        if (item2.hasOwnProperty(key)) {
          if (e.name && e.name == key) {
            defaultValueArr.push(item2[key]);
          }
        }
      }
    }
  }

  if (defaultValueArr.length > 0) {
    e.defaultValue3 = Array.from(new Set(defaultValueArr));
  }
}
// 根据
async function get_Data_template_detail2(id: any) {
  let datas = {
    datalist: [{ name: "qcRelationId", value: id }],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter",
    axiosdata(datas)
  );
  // console.log('查询已保存的数据模版', res); return
  if (res.returnValue.result && res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      item.fileList = [];
      item.show = true;
      item.groupName = item.qcGroupName;
      item.sortNo = item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_sortNo;
      item.name = item.qcItemName;
      item.technicalFile = item.technicalFile;
      item.precisionNum = item.qdtDefaultId.qdtDefaultId_itemId_precisionNum;
      (item.itemValue2 = item.qdtDefaultId.qdtDefaultId_itemId_itemValue),
        (item.itemValue = item.qdtDefaultId.qdtDefaultId_itemId_itemValue
          ? item.qdtDefaultId.qdtDefaultId_itemId_itemValue.split(",")
          : []);
      item.qcResult2 = item.qcResult ? item.qcResult.split(",") : [];
      item.conformResult = item.conformResult;
      item.hasConclusion = item.qdtDefaultId.qdtDefaultId_hasConclusion || 0;
      if (item.qcResult) {
        // 提取{}中的值
        // let extractedMatch = item.qcResult.match(/\{([^}]*)\}/);
        // let extractedValue = extractedMatch ? extractedMatch[1] : "";
        // item.hasConclusionvalue = extractedValue;
        // item.hasConclusion = extractedValue ? "1" : "0";
        // 移除逗号和{合格}
        let modified = "";
        if (item.qcResult2.length > 1) {
          modified = item.qcResult.replace(/, *\{[^}]*\}/, "");
        } else {
          modified = item.qcResult.replace(/\{[^}]*\}/, "");
        }

        item.qcResult = modified;
      }
      item.defaultValue = item.qcResult ? item.qcResult.split(",") : [];
      item.resultSetsNum =
        item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_resultSetsNum;
      item.moduleType = item.qdtDefaultId.qdtDefaultId_itemId_moduleType;
      item.qcType = item.qdtDefaultId.qdtDefaultId_itemId_qcType;
      item.qdtDefaultId = item.qdtDefaultId.qdtDefaultId;
      if (item.moduleType === "5") {
        if (item.defaultValue.length > 0) {
          item.defaultValue.forEach((item2: any) => {
            item.fileList.push({
              id: item2,
              url:
                "http://" +
                actionUrl.value +
                "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
                item2,
              isImage: true,
            });
          });
        }
      }
      if (
        (item.qcType == 3 && item.moduleType == 1) ||
        (item.qcType == 3 && item.moduleType == 2) ||
        (item.qcType == 2 && item.moduleType == 2) ||
        (item.qcType == 1 && item.moduleType == 2) ||
        (item.qcType == 2 && item.moduleType == 1)
      ) {
        let resultSetsNum:any = [];
        for (let index = 0; index < item.resultSetsNum; index++) {
          resultSetsNum.push({ value: "" });
        }
        item.resultSetsNum = resultSetsNum;
      }
    });
    res.returnValue.result.forEach((item: any) => {
      item.fileList = [];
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
      } else if (item.moduleType == 3 && item.itemValue.length == 0) {
        item.defaultValue = "合格";
        item.itemValue = ["合格", "不合格"];
      }
      item.qcItems = [item];
    });
    res.returnValue.result.sort((a: any, b: any) => {
      return a.sortNo - b.sortNo;
    });
    qcItemVoList.value = res.returnValue.result;
  }
}
// 根据id查询报工人员 报工时间
async function get_qcreportrecordpage_frm(id: any) {
  let datas = {
    datalist: [{ name: "reportSourceId", value: id }],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcreportrecordpage_frm/extension/filter",
    axiosdata(datas)
  );
  if (res.returnValue.result && res.returnValue.result.length > 0) {
    let arr: any[] = [];
    qcReportingDate.value = res.returnValue.result[0].reportTime;
    res.returnValue.result.forEach((item: any) => {
      arr.push(item.reportWorkerId);
    });
    personnelselection.value = arr;
  }
}
// 获取表单模版下拉数据
async function get_qcFormTemplateName() {
  let data = {
    datalist: [
      { name: "momWorkshopId", value: routeQuery.value.momworkshopld },
      { name: "performType", value: 3 },
      //   , Compare: 6
    ],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
    axiosdata(data)
  );
  if (res.returnValue.result && res.returnValue.result.length > 0) {
    qcFormTemplateNamelist.value = res.returnValue.result;
  }
}
// 选择表单后查询检验标准
function qcFormTemplateId_change(id: any) {
  formtemplatesList.value = [];
  Datatemplate_data.value = [];
  qcStandardId.value = "";
  taskid.value = "";
  qcStandardNameData.value = [];
  if (id) {
    get_qcStandardName(id);
  }
}
// 技术要求下拉事件
function actualStandardNameData_change() {
  let arrlist: any[] = [];
  actualStandardId.value.forEach((item1: any) => {
    actualStandardNameData.value.forEach((item: any) => {
      if (item1 == item.id) {
        arrlist.push(item.momLLevelCode);
      }
    });
  });
  actualStandardName.value = arrlist;
}
// 获取技术要求下拉数据
async function get_actualStandardName() {
  let datas = {
    datalist: [],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
    axiosdata(datas)
  );
  if (res.returnValue.result && res.returnValue.result.length > 0) {
    actualStandardNameData.value = res.returnValue.result || [];
  }
}
// 获取检验标准数据
async function get_qcStandardName(id: any) {
  let res = await $get(
    "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + id
  );
  if (res.qcStandardMains && res.qcStandardMains.length > 0) {
    let qcStandardNameDataList: any[] = [];
    res.qcStandardMains.forEach((item: any) => {
      if (item.qtQsDetails && item.qtQsDetails.length > 0) {
        qcStandardNameDataList = qcStandardNameDataList.concat(
          item.qtQsDetails
        );
      }
    });
    if (qcStandardNameDataList.length > 0) {
      qcStandardId.value = qcStandardNameDataList[0].qcStandardId;
    }
    qcStandardNameData.value = qcStandardNameDataList;
  }
}
// 根据质检类型，表单名称，检验标准生成
async function generate_change() {
  if (!qcTaskType.value) {
    ElMessage.error("请选择质检类型");
    return;
  }
  if (!qcFormTemplateId.value) {
    ElMessage.error("请选择质检表单名称");
    return;
  }
  if (!qcStandardId.value) {
    ElMessage.error("当前表单模版未绑定检验标准");
    return;
  }
  actualStandardNameData_change();
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/createWeldQcTask",
    {
      dispatchOrderId: routeQuery.value.id,
      actualStandardName: actualStandardName.value.join(","),
      actualStandardId: actualStandardId.value.join(","),
      qcTaskType: qcTaskType.value,
      qcFormTemplateId: qcFormTemplateId.value,
      qcStandardId: qcStandardId.value,
    }
  );
  // console.log('生成', res)
  if (res) {
    ElMessage.success("生成成功");
    taskid.value = res;
    get_formtemplates();
  }
}
// 获取表单模版下拉选择数据
async function get_formtemplates() {
  let datas = {
    qcFormTemplateId: qcFormTemplateId.value,
    qcStandardId: qcStandardId.value,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate",
    JSON.stringify(datas)
  );
  // console.log('获取信息模板数据', res)
  if (res.length > 0) {
    let arr: any[] = [];
    res.forEach((item: any) => {
      arr.push({
        value: item.id,
        label: item.name,
      });
    });
    formtemplatesList.value = arr;
    Datatemplate_data.value = [];
    if (arr.length > 0) {
      formtemplatesListdata.value = arr[0].value;
      Template_click(arr[0].value, 1);
    }
  }
}
// 获取用户数据  /api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers
async function get_users() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfoByDetailid",
    { detailid: routeQuery.value.detailid }
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      res.data.forEach((item: any) => {
        (item.value = item.userid), (item.label = item.name_chs);
      });
    }

    personnelList.value = res.data || [];
  }
}
// 图片上传前
const beforeRead = (file: any) => {
  //   if (file.type !== 'image/jpeg') {
  //     ElMessage.error('请上传 jpg 格式图片');return
  //     return false;
  //   }
  return true;
};
// 删除图片
async function del_images(index: any, index1: any) {
  let res = await $del(
    "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
      qcItemVoList.value[index].qcItems[index1].defaultValue[0]
  );
  if (res) {
    qcItemVoList.value[index].qcItems[index1].defaultValue = [];
    qcItemVoList.value[index].qcItems[index1].fileList = [];
  }
}
// 图片上传中
const afterRead = (file: any) => {
  uploadimg(file);
};
// 获取图片上传的index
function getindex(e: any, index0: any) {
  imguploadindex.value = e;
  qcItemVoListindex.value = index0;
}
// 上传图片
function uploadimg(file: any) {
  const formData = new FormData();
  formData.append("files", file.file);
  axios
    .post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formData, {
      headers: {
        //头部参数
        "Content-Type": "multipart/form-data",
        // header('Access-Control-Allow-Origin:*')
      },
    })
    .then(function (res: any) {
      //请求成功
      if (res.data) {
        ElMessage.success("图片上传成功");
        let datas = [
          {
            id: res.data,
            url:
              "http://" +
              actionUrl.value +
              "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
              res.data,
            isImage: true,
          },
        ];
        let imgarr = [res.data];
        qcItemVoList.value[qcItemVoListindex.value].qcItems[
          imguploadindex.value
        ].defaultValue =
          qcItemVoList.value[qcItemVoListindex.value].qcItems[
            imguploadindex.value
          ].defaultValue.concat(imgarr);
        qcItemVoList.value[qcItemVoListindex.value].qcItems[
          imguploadindex.value
        ].fileList =
          qcItemVoList.value[qcItemVoListindex.value].qcItems[
            imguploadindex.value
          ].fileList.concat(datas);
      }
    });
}
// 点击分组展开收起
function qcItemVoListclick(e: any) {
  qcItemVoList.value[e].show = !qcItemVoList.value[e].show;
}
// 判断解析json
function safeParse(str) {
  try {
    JSON.parse(str);
    return true;
  } catch (e) {
    return false;
  }
}
// 获取信息模板详情数据
async function getTemplate_detail(id: any) {
  let res = await $get(
    "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/app/" + id
  );
  if (res.qcGroups.length > 0) {
    res.qcGroups.forEach((item1: any) => {
      item1.show = true;
      item1.qcItems.forEach((item: any, inde: any) => {
        item.itemValue2 = item.itemValue;
        item.itemValue = item.itemValue ? item.itemValue.split(",") : [];
        if (
          (item.qcType == 3 && item.moduleType == 1) ||
          (item.qcType == 3 && item.moduleType == 2) ||
          (item.qcType == 2 && item.moduleType == 2) ||
          (item.qcType == 1 && item.moduleType == 2) ||
          (item.qcType == 2 && item.moduleType == 1)
        ) {
          let resultSetsNum:any = [];
          for (let index = 0; index < item.resultSetsNum; index++) {
            resultSetsNum.push({ value: "" });
          }
          item.resultSetsNum = resultSetsNum;
        }
      });
      item1.qcItems.forEach((item: any) => {
        item.fileList = [];
        if (item.dynamicValue == 1) {
          if (safeParse(item.defaultValue)) {
            item.defaultValues = item.defaultValue
              ? JSON.parse(item.defaultValue)
              : [];
            if (item.defaultValues.length > 0) {
              item.defaultValue = [];
            } else {
              item.defaultValue = [item.defaultValues];
            }
          } else {
            item.defaultValues = item.defaultValue
              ? item.defaultValue.split(",")
              : [];
            item.defaultValue = item.defaultValues;
          }
          item.defaultValue3 = [];
        } else {
          item.defaultValue = item.defaultValue
            ? item.defaultValue.split(",")
            : [];
          // item.defaultValue = item.defaultValue ? JSON.parse(item.defaultValue) : [];
        }
        if (
          Array.isArray(item.defaultValue) &&
          Array.isArray(item.resultSetsNum)
        ) {
          item.defaultValue.forEach((it: any, in1: any) => {
            item.resultSetsNum.forEach((it2: any, in2: any) => {
              if (in1 == in2) {
                it2.value = it || "";
              }
            });
          });
        }
        if (item.moduleType == 3 && item.itemValue.length > 0) {
          item.defaultValue = item.defaultValue[0];
        }
        // if (item.defaultValue) {
        //   item.fileList = [
        //     {
        //       id: item.defaultValue[0],
        //       url:
        //         "http://" +
        //         actionUrl.value +
        //         "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
        //         item.defaultValue[0],
        //       isImage: true,
        //     },
        //   ];
        // }
      });
    });
    qcItemVoList.value = res.qcGroups;
  } else {
    qcItemVoList.value = [qcItemVoList.value];
  }
}
// 参数封装方法
function axiosdata(e: any) {
  let FilterConditions: Array<{}> = [];
  if (e) {
    e.datalist.forEach((item: any) => {
      FilterConditions.push({
        FilterField: item.name, //字段名
        Compare: item.Compare, //默认0  需要模糊查询就传6
        Value: item.value, //参数值
        Relation: 1,
        Expresstype: 0,
      });
    });
  }
  // relation":0   //如果是最后一个就加上这个
  if (FilterConditions.length > 0) {
    FilterConditions.forEach((item: any, index) => {
      if (FilterConditions.length - 1 == index) {
        item.relation = 0;
      }
    });
    // FilterConditions[FilterConditions.length-1].relation=0
  }
  let datas = {
    entityFilter: {
      FilterConditions: FilterConditions,
      SortConditions: [],
      IsUsePagination: e ? e.IsUsePagination : false, //是否需要分页
      Pagination: {
        PageIndex: e ? e.pageNumber : 0,
        PageSize: e ? e.pageSize : 0,
        PageCount: 0,
        TotalCount: 0,
      },
    },
  };
  return datas;
}
//   选择模板事件
function Template_click(id: any, type: any) {
  if (!id) {
    qcItemVoList.value = [];
    return;
  }
  if (routeQuery.value.title != "编辑") {
    getTemplate_detail(id);
  }
}
// 报工
async function submit_save() {
  // let sliceBitIds: Array<{}> = []
  let datas: any = {
    actualStandardName: actualStandardName.value.join(","),
    actualStandardId: actualStandardId.value.join(","),
    id: taskid.value, //普通质检任务
    reportWorkerIds: personnelselection.value, //报工人Id(多个用逗号隔开)
    qdtDefaultId: formtemplatesListdata.value, //数据模版ID
    qcReportingDate: qcReportingDate.value, //报工时间
    qcTypeInResults: [],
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
        let defaultValue2:any = [];
        for (let index = 0; index < item.resultSetsNum.length; index++) {
          defaultValue2.push(item.resultSetsNum[index].value);
        }
        item.defaultValue2 = defaultValue2;
      }
      if (item.moduleType == 4) {
        let defaultValue2: Array<{}> = [];
        item.defaultValue.forEach((item2: any) => {
          defaultValue2.push(item2);
        });
        item.defaultValue2 = defaultValue2;
      } else if (item.moduleType == 3) {
        item.defaultValue2 = [item.defaultValue];
      } else if (item.moduleType == 5) {
        item.defaultValue2 = [item.defaultValue];
      }
      datas.qcTypeInResults.push({
        conformResult: item.conformResult,
        id: "", //数据ID 不传值可选
        qcRelationId: taskid.value, //普通质检ID,探伤片位ID 不传值可选
        qdtDefaultId: item.qdtDefaultId,
        qcGroupName: item.groupName, //项次分组名称
        qcItemName: item.name, //项次名称
        technicalFile: item.technicalFile, //技术要求
        qcResult: item.defaultValue2
          ? item.defaultValue2.join(",")
          : item.defaultValue2, //默认值(多个用逗号隔开)
      });
    });
  });
  // console.log(datas);return
  await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn",
    datas
  );
  ElMessage.success("报工成功！");
  window.history.go(-1);
}

// 确定
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1);
    return;
  } else {
    if (!qcReportingDate.value) {
      ElMessage.error("请选择报工时间");
      return;
    }
    // if (personnelselection.value.length == 0) {
    //     ElMessage.error('请选择报工人员'); return
    // }
    if (!formtemplatesListdata.value) {
      ElMessage.error("请选择数据模版");
      return;
    }
    actualStandardNameData_change();
    submit_save();
  }
}
</script>
d
<style scoped>
.custom-drawer .el-drawer__container {
  z-index: 1000;
  /* 设置一个足够高的值 */
}

.center_views > div {
  width: 48%;
  font-size: 14px;
  text-align: left;
  padding-left: 2%;
  padding-top: 10px;
}

.center_views {
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
}

.center_view > div > div {
  padding-left: 10px;
}

.center_view > div:nth-child(1) {
  border-bottom: 1px solid #c3c0c0;
  /* padding-bottom: 10px; */
  padding-top: 0;
  width: 100%;
  padding-left: 6px;
  font-weight: 600;
  font-size: 18px;
}

.center_view > div {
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

.header_center {
  width: 50%;
  font-size: 14px;
  text-align: left;
  padding-bottom: 10px;
  display: flex;
}

.header_view {
  width: 94%;
  margin: auto;
}

.header_box {
  width: 100%;
  margin: auto;
  background-color: white;
  padding: 20px 0;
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

.header-search {
  padding-bottom: 10px;
}
</style>
