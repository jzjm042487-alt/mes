<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
  <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
      
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row
            :gutter="5"
            align="middle"
            justify="space-around"
            class="aside-search"
          >
            <el-col>
              <div style="display: flex; flex-wrap: wrap; padding-bottom: 10px">
                <div class="headerview" style="width: 49%">
                  <el-input
                    size="default"
                    v-model="search.momJobNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="工作号"
                  >
                  </el-input>
                </div>
                <div class="headerview" style="width: 50%; margin-left: 1%">
                   <el-input
                      size="default"
                      v-model="search.momHeaderCode"
                      @keyup.enter="loadData(1)"
                      placeholder="管圈条码扫描"
                    >
                    <template #append
                        ><el-icon @click="addscanQRCode" style="color: #409eff">
                          <CameraFilled />
                        </el-icon>
                      </template>
                    </el-input>
                </div>
               
                <!-- clearable -->
                <div class="headerview" style="width: 49%">
                   <el-input
                    size="default"
                    v-model="search.momPartDrawingNo"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                  </el-input>
                </div>
                <div class="headerview" style="width: 50%; margin-left: 1%">
                  <el-input
                    size="default"
                    v-model="search.momComponentDrawingNo"
                    @keyup.enter="loadData(1)"
                    placeholder="零件图号"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search />
                      </el-icon>
                    </template>
                  </el-input>
                </div>
              </div>
            </el-col>
             <div style="display: flex; justify-content: space-between">
          <span></span>
          <el-pagination :pager-count="6"
            style="margin: 5px 10px -5px !important"
            small
            background
            layout="total,prev, pager, next"
            :total="totality"
            @current-change="(value: number) => currentnumber(value)"
            v-model:current-page="currentPage"
            class="mt-4"
          >
          </el-pagination>
        </div>
          </el-row>
          <ListCard
            :Data="listData1"
            :field-conf="fieldConf"
            @click-card="cardClick"
            :column="2"
          >
          
          </ListCard>
        </div>
      </div>
    </main>
    <!-- <main >
      <div >
        <el-row :gutter="5" class="serchbox" >
          <el-col :span="12">
            <el-input
              size="default"
              v-model="search.momJobNumber"
              @keyup.enter="loadData(1)"
              placeholder="工作号"
              style="padding-bottom: 5px"
            >
            </el-input>
            <el-input
              size="default"
              v-model="search.momHeaderCode"
              @keyup.enter="loadData(1)"
              placeholder="管圈条码扫描"
              style="padding-bottom: 5px"
            >
            <template #append
                ><el-icon @click="addscanQRCode" style="color: #409eff">
                  <CameraFilled />
                </el-icon>
              </template>
            </el-input>
          </el-col>
          <el-col :span="12">
            <el-input
              size="default"
              v-model="search.momPartDrawingNo"
              @keyup.enter="loadData(1)"
              placeholder="部件图号"
            >
            </el-input>
            <el-input
              size="default"
              style="margin-top: 5px"
              v-model="search.momComponentDrawingNo"
              @keyup.enter="loadData(1)"
              placeholder="零件图号"
            >
              <template #append
                ><el-icon @click="loadData(1)" style="color: #409eff">
                  <Search />
                </el-icon>
              </template>
            </el-input>
          </el-col>
        </el-row>
        <div style="display: flex; justify-content: space-between">
          <span></span>
          <el-pagination
            style="margin: 5px 10px -5px !important"
            small
            background
            layout="total,prev, pager, next"
            :total="totality"
            @current-change="(value: number) => currentnumber(value)"
            v-model:current-page="currentPage"
            class="mt-4"
          >
          </el-pagination>
        </div>
      </div>
      <ListCard
        :Data="listData1"
        :field-conf="fieldConf"
        :card-class-name="cardClass"
        @load-data="setCardData"
        @click-card="cardClick"
        :column="2"
      >
      </ListCard>
    </main> -->
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import { scanQRCode } from "@/utils/tool";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";

const router = useRouter();
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
/* 1.特殊属性 */
interface listType {
  [x: string]: any;
}
let currentPage = ref(1); //当前页码
let totality = ref(0); //数据总条数
/* 2.变量声明 */
let loading = ref(false);
// 搜索
let search = reactive({
  momJobNumber: "",
  momPartDrawingNo: "",
  momComponentDrawingNo: "",
  momHeaderCode: "",
});
// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "项目名称:",
    prop: "momProjectName",
  },
  {
    label: "工  号:",
    prop: "momJobNumber",
  },
  {
    label: "部件名称:",
    prop: "momPartName",
  },
  {
    label: "部件图号:",
    prop: "momPartDrawingNo",
  },
  {
    label: "零件名称:",
    prop: "momComponentName",
  },
  {
    label: "零件图号:",
    prop: "momComponentDrawingNo",
    format: (val: string) => val || "-",
  },
  {
    label: "探伤时间:",
    span: 2,
    prop: "momDetectionTime",
  },
  
  {
    label: "管圈头码:",
    prop: "momHeaderCode",
    span: 2,
  },
  {
    label: "管圈尾码:",
    prop: "momTailCode",
    span: 2,
  },
];
/* 3.事件函数 */
// 打开平台扫描功能
function addscanQRCode() {
 scanQRCode().subscribe(decodedCode);
}
// 扫码成功回调
function decodedCode(decodedText: any, decodedResult: any) {
  // document.getElementById("myFileInput").value = ""; // 清空已选的文件
  search.momHeaderCode = decodedText;
  loadData(1);
}

// 请求参数封装方法
function axiosdata(e: any) {
  let FilterConditions: Array<{}> = [];
  if (e) {
    e.datalist.forEach((item: any) => {
      if (item.Lbracket) {
        FilterConditions.push({
          FilterField: item.name, //字段名
          Compare: item.Compare, //默认0  需要模糊查询就传6
          Value: item.value, //参数值
          Relation: item.Relation || 1,
          Lbracket: item.Lbracket,
          Expresstype: 0,
        });
      } else if (item.Rbracket) {
        FilterConditions.push({
          FilterField: item.name, //字段名
          Compare: item.Compare, //默认0  需要模糊查询就传6
          Value: item.value, //参数值
          Relation: item.Relation || 1,
          Rbracket: item.Rbracket,
          Expresstype: 0,
        });
      } else {
        FilterConditions.push({
          FilterField: item.name, //字段名
          Compare: item.Compare, //默认0  需要模糊查询就传6
          Value: item.value, //参数值
          Relation: item.Relation || 1,
          Expresstype: 0,
        });
      }
    });
  }
  // relation":0   //如果是最后一个就加上这个
  if (FilterConditions.length > 0) {
    FilterConditions.forEach((item: any, index) => {
      if (FilterConditions.length - 1 == index) {
        item.relation = 0;
      }
    });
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
// 查询、加载
async function loadData(e: any) {
  if (e == 1) {
    currentPage.value = 1;
  }
  let data: any = {
    datalist: [],
    IsUsePagination: true,
    pageNumber: currentPage.value,
    pageSize: 20,
  };
  for (let i in search) {
    if (search[i]) {
      data.datalist.push({
        name: i,
        value: search[i],
        Compare: 6,
      });
    }
  }
  if (search.momHeaderCode) {
    data.datalist.forEach((item: any, index: any) => {
      if (item.name == "momHeaderCode") {
        data.datalist.splice(index, 1)
        // item.Relation=2
        // item.Lbracket='('
      }
    })
    data.datalist.push({
      name: 'momHeaderCode',
      Relation:2,
      value: search.momHeaderCode,
      Compare: 0,
      Lbracket: "("
    })
    data.datalist.push({
      name: 'momTailCode',
      value: search.momHeaderCode,
      Compare: 0,
      Rbracket: ")"
    })
  }
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/dgmomgllxfxrw_frm/extension/filter",
    axiosdata(data)
  );
  // console.log('获取列表数据',res)
  if (res.returnValue.result.length > 0) {
    listData1.value = res.returnValue.result;
    totality.value = res.returnValue.pagination.totalCount;
  } else {
    listData1.value = [];
    totality.value = 0;
  }
}

// 加载更多
function setCardData(cb: Function) {
  cb && cb();
}
/* 4.功能按钮函数 */

//分页切换加载
function currentnumber(e: number) {
  currentPage.value = e;
  loadData("");
}
// 点击卡片
function cardClick(obj: object, index: any) {
  window.sessionStorage.setItem("searchdata", JSON.stringify(search));
  router.push({
    name: "Pipecirclerepairdetail",
    state: { params: JSON.stringify(obj) },
  });
}
/* 5.默认执行函数 */
onMounted(() => {
  document.title = "返修列表";
  let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search, datas);
  loadData(1);
  sessionStorage.removeItem("searchdata");
});
function cardClass(item: any) {
  if (item.productionstatus == 0) {
    return "green";
  }
  return "";
}
</script>

<style scoped>
.headerview {
  width: 50%;
  display: flex;
  align-items: center;
  padding-top: 8px;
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

.serchbox {
  padding: 5px;
}
</style>
