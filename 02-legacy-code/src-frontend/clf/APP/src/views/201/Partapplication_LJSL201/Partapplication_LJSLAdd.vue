<template>
  <div class="body-bg fx-col">
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <div>
            <div class="header_box">
              <div class="header_view">
                <div style="display: flex;flex-wrap: wrap;">
                  <div class="header_center" style="width:60%">单据编号:{{ routeQuery.momoutcode }}</div>
                  <div class="header_center" style="width:35%">申请人员：{{ routeQuery.name_CHS || '' }}</div>
                  <div class="header_center">单据时间：{{ routeQuery.momdocumenttime }}</div>
                  <div class="header_center">所属班组：{{ routeQuery.momteamname || '-' }} </div>
                  <!-- <div class="header_center" style="width: 100%;align-items: center;">仓库选择：
                    <el-select v-model="routeQuery.momwarehouseid" ref="selectblur1"
                                        @visible-change="momallocationidVisible1" style="width: 80%;" @change="warehousechange"
                      placeholder="请选择">
                      <el-option v-for="item in WareHousesdata" :key="item.id" :label="item.momwarehousename"
                        :value="item.id">
                      </el-option>
                    </el-select>
                  </div> -->
                  <div class="header_center">工号：
                    <el-select v-model="routeQuery.momjobnumber" ref="selectblur2"
                                        @visible-change="momallocationidVisible2" filterable @change="momjobnumber_change" style="width: 75%;"
                      placeholder="请选择">
                      <el-option v-for="item in momjobnumber_List" :key="item.momjobnumber" :label="item.momjobnumber"
                        :value="item.momjobnumber">
                      </el-option>
                    </el-select>
                  </div>
                  <div class="header_center">
                    部件号：
                    <el-select v-model="routeQuery.mompartsdrawingnumber" clearable @change="mompartsdrawingnumber_change"
                      style="width: 70%;" placeholder="请选择">
                      <el-option v-for="item in mompartsdrawingnumber_List" :key="item.mompartsdrawingnumber"
                        :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber">
                      </el-option>
                    </el-select>
                  </div>
                  <div style="display: flex;width: 100%;justify-content: flex-end;">
                    <el-button type="primary" @click="getComponentData" >查询</el-button>
                    <el-button type="primary" @click="buttom_click(3)" >查看申领</el-button>
                  </div>
                </div>
              </div>
            </div>
            <!-- 底部列表 style="height:57vh;overflow:auto;"-->
            <div style="height:70vh;overflow:auto;">
              <div class="center_view" v-for="(item, index) in listData" :key="index">
                <div style="width: 100%;" v-if="item.Status==1" @click="goTask(index)"> <el-checkbox @change="item.isChecked = !item.isChecked" :disabled="item.AvailableQty < 1"
                    v-model="item.isChecked" /> <span style="padding-left:10px">序号:{{
                      index + 1 }}</span> 
                  <span v-if="item.AvailableQty < 1" style="color: red;padding-left: 10px">可申领数量为0，不可操作</span>
                </div>
                <div>零件名称：{{ item.MomPartName }}</div>
                <div >零件图号：{{ item.MomPartDrawingNumber }}</div>
                <div >库区：{{ item.LocationCode }}</div>
                <div >库存状态：
                    <span v-if="item.Status==1">正常库存</span>
                      <span v-if="item.Status==2">转移中的库存</span>
                      <span v-if="item.Status==3">入库在途</span>
                      <span v-if="item.Status==4">出库在途</span>
                      <span v-if="item.Status==5">限制使用的库存</span>
                      <span v-if="item.Status==6">异常库存</span>
                      <span v-if="item.Status==7">预分配库存</span>
                      <span v-if="item.Status==8">冻结库存</span>
                </div>
                <div style="width: 100%">货位：{{ item.LocationName }}</div>
                <div >规格：{{ item.MomSpecifications || '-' }}</div>
                <div >材质：{{ item.MomMaterialQuality || '-' }}</div>
                <div >工艺路线：{{ item.ProcessRoute || '-' }}</div>
                <div >可用库存：{{ item.AvailableQty || '0' }}</div>
                <!-- <div @click="goTask(index)">已申领数：{{ item.momapplynumber || '0' }}</div>
                <div @click="goTask(index)">可申领数：{{ item.nums2 || '0' }}</div> -->
                <div>数量：<span style="color:red">*</span> <el-input @input="holeDiggingclick(item, index)" size="default"
                    v-model="item.nums" :disabled="item.AvailableQty < 1" clearable style="width: 65%;"
                    oninput="value=value.replace(/[^0-9]/g,'')" placeholder="请输入"></el-input></div>
              </div>
              <div v-if="listData.length == 0"> <van-empty description="暂无数据" /></div>
            </div>
            <div style="height:10vh"></div>
            <el-drawer v-model="drawer" direction="btt" size="90vh" :close-on-click-modal="false" :with-header="false">
              <div class="drawer_header_view">
                <div>零件图号:<el-input size="default" @keyup.enter="getComponentData()"
                    v-model="routeQuery.partDrawingNumber" clearable style="width: 60%;" placeholder="请输入"></el-input>
                </div>
                <div>工艺路线:<el-input size="default" @keyup.enter="getComponentData()" v-model="routeQuery.processRoute"
                    clearable style="width: 60%;" placeholder="请输入"></el-input></div>
              </div>
              <div style="padding-top: 50px;height:79vh;overflow:auto;">
                <div v-if="ComponentData.length > 0" style="position:relative;border-bottom:1px solid #aba8a8;"
                  v-for="(item, index) in ComponentData" :key="index" @click="goTask(index)">
                  <div class="center_view" style="width:100%;margin-top:0">
                    <div style="position:absolute;left:0;top:0;width:40px;height:40px;z-index:2"></div>
                    <div style="padding-left:0"> <el-checkbox v-model="item.isChecked" />
                      <span style="padding-left:10px">序号:{{ index + 1 }}</span>
                    </div>
                    <div style="padding-left:0;padding-top:18px">规格：{{ item.plmguige || '-' }}</div>
                    <div style="padding-left:0;width:100%">零件名称：{{ item.compname }}</div>
                    <div style="padding-left:0">零件图号：{{ item.drawing }}</div>
                    <div style="padding-left:0">材质：{{ item.mrl || '-' }}</div>
                    <div style="padding-left:0">工艺路线：{{ item.routeline || '-' }}</div>
                    <div style="padding-left:0">可用库存：{{ item.currentinventory || '0' }}</div>
                  </div>
                </div>
                <div v-else style="padding:100px 0;color:#999;font-size:16px">暂无数据</div>
              </div>
              <div style="margin-top:10px">
                <el-button type="primary" @click="Material_selection(1)" size="small">取消</el-button>
                <el-button type="primary" @click="Material_selection(2)" size="small">确定</el-button>
              </div>
            </el-drawer>

            <!-- 底部按钮 -->
            <el-row justify="space-around" class="btn-group">
              <el-button type="primary" icon="Back" @click="buttom_click(1)"  style="width: 30%;">返回</el-button>
                
              <el-button type="primary" @click="buttom_click(2)"  style="width: 30%;">提交</el-button>
            </el-row>
          </div>
        </div>
      </div>
    </main>
  </div>



</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import { useRouter } from 'vue-router'
import utils from "@/utils/utils.ts";
import { $get, $post } from "@/utils/request";
import { ElMessage } from 'element-plus';
const router = useRouter();
const selectblur1=ref()
const selectblur2=ref()
onMounted(() => {
  document.title='零件申领'
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  routeQuery.value.momdocumenttime = datachange('')
  getGhBJH();   //获取工号下拉数据
  getuserinfo()
})

let momjobnumbername = ref('')
let mompartsdrawingnumber = ref('')
let drawer = ref(false)   //选择物料弹窗
let routeQuery = ref({
   partDrawingNumber:'', //零件图号
  compName:'',//零件名称
  momjobnumber: '',   //工号
  momoutcode: '',   //单据编号
  momdocumenttime: '',   //单据时间
  momwarehouseid: '',   //仓库ID
  name_CHS: '',  //申请人员
  userId: '',
  momteamname: '',   //作业组
  teamId: '',
  mompartsdrawingnumber: '',
  mompartsdrawingname: '',
  processRoute: '',      //工艺路线
})
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
function momallocationidVisible1(data: any) {
  if (!data) {
    selectblur1.value.blur();
  }
}
function momallocationidVisible2(data: any) {
  if (!data) {
    selectblur2.value.blur();
  }
}
 function uniqueBytext(array) {
          const map = new Map();
          return array.filter(obj => !map.has(obj.mompartsdrawingnumber) && map.set(obj.mompartsdrawingnumber, 1));
 }
// 获取工号下拉数据
async function getGhBJH() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getGhBJH', {},true)
  if (res.status == 200) {
    let datalist=res.data.filter(item=>item.momjobnumber)
    let uniqueArray = uniqueById(datalist);
    momjobnumber_List.value = uniqueArray
  } else {
    momjobnumber_List.value = []
    ElMessage.error(res.info);
  }
}
// 部件图号选择事件
function mompartsdrawingnumber_change(e: any) {
  // mompartsdrawingnumber_List.value.forEach((item: any) => {
  //   if (e == item.id) {
  //     routeQuery.value.mompartsdrawingname = item.mompartsdrawingname
  //     mompartsdrawingnumber.value = item.mompartsdrawingnumber
  //   }
  // })
  getComponentData()
}

// 工号选择事件
async function momjobnumber_change(e: any) {
  listData.value = []
  routeQuery.value.mompartsdrawingnumber = ''
  routeQuery.value.mompartsdrawingname = ''
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getGhBJH', {
    jobNumber: e
  },true)
  if (res.status == 200) {
    let datalist=res.data.filter(item=>item.mompartsdrawingnumber)
    let uniqueArray = uniqueBytext(datalist);
    mompartsdrawingnumber_List.value = uniqueArray
  } else {
    mompartsdrawingnumber_List.value = []
    ElMessage.error(res.info);
  }
}
// 输入处理0开头的方法
function holeDiggingclick(e: any, index: any) {
  if (e.nums > 0) {
    var str = e.nums.toString(); // 将数字转换为字符串
    e.nums = str.replace(/^0+/, ''); // 使用正则表达式替换掉前导零
    if (e.nums > e.AvailableQty) {
      ElMessage.error('当前输入的数量不能大于可用库存' + e.AvailableQty);
      setTimeout(() => {
        e.nums = 1
      }, 500);
    }
  }

}
// 获取当前登录人的仓库
async function getDefaultWarehouse() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getDefaultWarehouse')
  if(res.data&&res.data.length>0){
    var word = "零件库";
    res.data.forEach((item:any) => {
          if (item.warehouseName.includes(word)) {
                routeQuery.value.momwarehouseid=item.ID
          }
    });
    if(routeQuery.value.momwarehouseid){
      warehousechange(routeQuery.value.momwarehouseid)
    }
  }
}
// 查询弹窗零件数据
async function getComponentData() {
  if (!routeQuery.value.momjobnumber) {
    ElMessage.error('请先选择工号'); return
  }
  if (!routeQuery.value.mompartsdrawingnumber) {
    ElMessage.error('请先选择部件号'); return
   }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getWMSCompKC', {
     momJobNumber:  routeQuery.value.momjobnumber,
     momPartsDrawingNumber: routeQuery.value.mompartsdrawingnumber,
     title: '常规',
  })
  // console.log('获取弹窗零件数据',res)
  if (res.code == 200) {
    res.result.forEach((item: any) => {
      item.isChecked = false
      item.nums =item.AvailableQty > 0 ? 1 : 0
    })
    listData.value = res.result || []
    ComponentData.value = res.result || []
  } else {
    ComponentData.value = []
    listData.value = []
    ElMessage.error(res.message);
  }


}
// 点击零件选择按钮
function Part_selection() {
  if (!routeQuery.value.momwarehouseid) {
    ElMessage.error('请先选择仓库'); return
  }
  if (!routeQuery.value.momjobnumber) {
    ElMessage.error('请先选择工号'); return
  }
  if (!routeQuery.value.mompartsdrawingnumber) {
    ElMessage.error('请先选择部件号'); return
  }
  drawer.value = true
  getComponentData()
}
// 工号去重
function uniqueById(array:any) {
  const map = new Map();
  return array.filter((obj:any) => !map.has(obj.momjobnumber) && map.set(obj.momjobnumber, 1));
}
// 仓库选择事件
async function warehousechange(e: any) {
  listData.value = []
  routeQuery.value.momjobnumber = ''
  mompartsdrawingnumber_List.value = []
  momjobnumber_List.value = []
  routeQuery.value.mompartsdrawingname = ''
  routeQuery.value.mompartsdrawingnumber = ''
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getProductionOrder/' + e, {}, {
    headers: { "Content-Type": "application/x-www-form-urlencoded;" }
  })
  if (res.status == 200) {
    let datalist:any[] = []
    res.data.forEach((item: any) => {
      if (item.id) {
        datalist.push(item)
      }
    })
    const uniqueArray = uniqueById(datalist);
    momjobnumber_List.value = uniqueArray
  } else {
    momjobnumber_List.value = []
    ElMessage.error(res.info);
  }
}
// 格式化日期
function datachange(e: any) {
  var dt = e ? new Date() : new Date();
  let year = dt.getFullYear();
  let month = (dt.getMonth() + 1).toString().padStart(2, '0');
  let date = dt.getDate().toString().padStart(2, '0');
  // let hour = dt.getHours().toString().padStart(2,'0');
  // let minute = dt.getMinutes().toString().padStart(2,'0');
  // let second = dt.getSeconds().toString().padStart(2,'0');
  return `${year}-${month}-${date}`;
}
// 获取仓库数据
async function getWareHouses() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getWareHouses', {}, {
    headers: { "Content-Type": "application/x-www-form-urlencoded;" }
  })
  if (res.status == 200) {
    WareHousesdata.value = res.data
    getDefaultWarehouse()
  } else {
    WareHousesdata.value = []
    ElMessage.error(res.info);
  }
}
// 物料选择确定  取消按钮
function Material_selection(e: any) {
  if (e == 1) {
    drawer.value = false
    ComponentData.value = []
  } else {
    let arrlist: Array<{}> = []
    ComponentData.value.forEach((item: any) => {
      if (item.isChecked == true) {
        arrlist.push(item)
      }
    })
    if (arrlist.length == 0) {
      ElMessage.error('请先选择零件'); return
    }
    for (let index = 0; index < listData.value.length; index++) {
      for (let index2 = 0; index2 < ComponentData.value.length; index2++) {
        if (ComponentData.value[index].isChecked == true) {
          if (listData.value[index].id == ComponentData.value[index].id) {
            ElMessage.error('零件图号' + listData.value[index].drawing + '已存在，请重新选择！'); return
          }
        }
      }
    }
    drawer.value = false
    arrlist.forEach((item: any) => {
      if (item.qty > item.currentinventory) {
        item.nums = item.currentinventory
      } else {
        item.nums = item.qty
      }
    })
    listData.value = listData.value.concat(arrlist)
  }
}
// 下拉选择数据
let userList = ref<listType[]>([])
let WareHousesdata = ref<listType[]>([])
let momjobnumber_List = ref<listType[]>([])
let ComponentData = ref<listType[]>([])
let mompartsdrawingnumber_List = ref<listType[]>([])
//   底部列表数据
let listData = ref<listType[]>([])

// 获取当前用户信息
async function getuserinfo() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultInfo',false)
  if (res.status == 200) {
    if (res.data) {
      routeQuery.value.momoutcode = res.data.momOutCode
      routeQuery.value.momteamname = res.data.teamName
      routeQuery.value.teamId = res.data.teamId
      routeQuery.value.name_CHS = res.data.userName
      routeQuery.value.userId = res.data.userId
    }
  } else {
    ElMessage.error(res.info);
  }

}
// 参数封装方法
function axiosdata(e: any) {
  let FilterConditions: Array<{}> = []
  if (e) {
    e.datalist.forEach((item: any) => {
      FilterConditions.push({
        "FilterField": item.name,   //字段名
        "Compare": item.Compare,   //默认0  需要模糊查询就传6
        "Value": item.value,   //参数值
        "Relation": 1,
        "Expresstype": 0,
      })
    })
  }
  // relation":0   //如果是最后一个就加上这个
  if (FilterConditions.length > 0) {
    FilterConditions.forEach((item: any, index) => {
      if (FilterConditions.length - 1 == index) {
        item.relation = 0
      }
    })
    // FilterConditions[FilterConditions.length-1].relation=0 
  }
  let datas = {
    "entityFilter": {
      "FilterConditions": FilterConditions,
      "SortConditions": [],
      "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
      "Pagination": {
        "PageIndex": e ? e.pageNumber : 0,
        "PageSize": e ? e.pageSize : 0,
        "PageCount": 0,
        "TotalCount": 0
      }
    }
  }
  return datas
}
// 点击卡片
async function goTask(e: any) {
  listData.value.forEach((item: any, index: any) => {
    if (item.AvailableQty < 1) {
      return
    }
    if (e == index) {
      item.isChecked = !item.isChecked
    }
  })
}
// 确定
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1); return
  } else if (e == 2) {
    
    if (!routeQuery.value.momjobnumber) {
      ElMessage.error('请选择工号'); return
    }
    if (!routeQuery.value.mompartsdrawingnumber) {
      ElMessage.error('请选择部件图号'); return
    }
    let arrlist:any[] = []
    listData.value.forEach((item:any) => {
      if (item.isChecked) {
        arrlist.push(item)
      }
    })
    if (arrlist.length == 0) {
      ElMessage.error('请选择需要提交的数据'); return
    }
    for (let index = 0; index < arrlist.length; index++) {
      if (arrlist[index].nums < 1) {
        ElMessage.error('申请数量不能为空或者小于1'); return
      }
    }
    let childDataList: Array<{}> = []
    arrlist.forEach((item: any) => {
      childDataList.push({
        momPartList: item.MaterialCodeId,
        momMaterialCode: item.MaterialCode,
        momNumber: item.nums + '',
      })
    })
    let datas = {
      "momManufacturers": "", //厂商
       "momProductionPlan": "", //生产计划ID
       "momTeamId": routeQuery.value.teamId,  //班组id
      "momJobNumber": routeQuery.value.momjobnumber,  //工号
      "momPartDrawingNo": routeQuery.value.mompartsdrawingnumber,  //部件图号
      "momBJGUID": "", 
       "momDocumentTime": utils.js_date_time(new Date()),  //入库时间
       "employeeId": routeQuery.value.userId,  //人员id
       "momNotes": "",
       "childList": childDataList,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/saveSLData201', datas)
    if (res.code == 200) {
      ElMessage.success(res.info);
      ComponentData.value=[]
      listData.value = []
      routeQuery.value.momjobnumber = ''
      momjobnumber_List.value = []
      routeQuery.value.mompartsdrawingname = ''
      routeQuery.value.mompartsdrawingnumber = ''
      setTimeout(() => {
        getuserinfo()
        getGhBJH()
      }, 200);
     
    } else {
      ElMessage.error(res.message);
    }

  }else{
    let obj={id:1}
  router.push({name:'Partapplication_LJSL201', state:{params:JSON.stringify(obj)}})
}
}

</script>

<style scoped>
.drawer_header_view {
  position: absolute;
  z-index: 2;
  top: 0;
  left: 0%;
  width: 100%;
  height: 50px;
  background-color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
}

.center_view>div {
  width: 48%;
  font-size: 14px;
  text-align: left;
  padding-left: 2%;
  padding-top: 10px;
}

.center_view {
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
}

.qrcode_view {
  position: relative;
  width: 100%;
  background-color: white;
  padding: 10px 0;
  margin-top: 2px;
}

.header_center {
  width: 50%;
  font-size: 14px;
  text-align: left;
  padding-bottom: 10px;
  display: flex;
  align-items: center;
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
  padding: 20px 0;
}

.btn-group {
  width: 100%;
  position: absolute;
  bottom: 0;
  left: 0;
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