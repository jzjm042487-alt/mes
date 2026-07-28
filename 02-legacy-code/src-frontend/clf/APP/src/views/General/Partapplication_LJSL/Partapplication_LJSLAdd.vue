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
                  <div class="header_center" style="width: 100%;align-items: center;">仓库选择：
                    <el-select v-model="routeQuery.momwarehouseid" ref="selectblur1"
                                        @visible-change="momallocationidVisible1" style="width: 80%;" @change="warehousechange"
                      placeholder="请选择">
                      <el-option v-for="item in WareHousesdata" :key="item.id" :label="item.momwarehousename"
                        :value="item.id">
                      </el-option>
                    </el-select>
                  </div>
                  <div class="header_center">工号：
                    <el-select v-model="routeQuery.momjobnumber" ref="selectblur2"
                                        @visible-change="momallocationidVisible2" filterable @change="momjobnumber_change" style="width: 75%;"
                      placeholder="请选择">
                      <el-option v-for="item in momjobnumber_List" :key="item.id" :label="item.momjobnumber"
                        :value="item.id">
                      </el-option>
                    </el-select>
                  </div>
                  <div class="header_center">
                    部件号：
                    <el-select v-model="routeQuery.mompartsdrawingnumber" clearable @change="mompartsdrawingnumber_change"
                      style="width: 70%;" placeholder="请选择">
                      <el-option v-for="item in mompartsdrawingnumber_List" :key="item.id"
                        :label="item.mompartsdrawingnumber" :value="item.id">
                      </el-option>
                    </el-select>
                  </div>
                   <div class="header_center">
                    零件号：
                    <el-input size="default" clearable style="width: 68%;" v-model="routeQuery.partDrawingNumber" @keyup.enter="getComponentData" placeholder="零件图号">
                </el-input>
                  </div>
                    <div class="header_center">零件名：
                       <el-input size="default" clearable style="width: 70%;" v-model="routeQuery.compName" @keyup.enter="getComponentData" placeholder="零件名称">
                </el-input>
                  </div>
                 
                  <div class="header_center" style="padding-bottom:0;width:100%">部件名称：{{ routeQuery.mompartsdrawingname
                    || '-' }}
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
                <div style="width: 100%;" @click="goTask(index)"> <el-checkbox :disabled="item.nums < 1"
                    v-model="item.isChecked" /> <span style="padding-left:10px">序号:{{
                      index + 1 }}</span>
                  <span v-if="item.nums < 1" style="color: red;padding-left: 10px">可申领数量为0，不可操作</span>
                </div>
                <div @click="goTask(index)" style="width: 100%">零件名称：{{ item.compname }}</div>
                <div @click="goTask(index)">零件图号：{{ item.drawing }}</div>
                <div @click="goTask(index)">库区：{{ item.momgoodsallocation }}</div>
                <div @click="goTask(index)">货位：{{ item.momreservoirareaname }}</div>
                <div @click="goTask(index)">规格：{{ item.plmguige || '-' }}</div>
                <div @click="goTask(index)">材质：{{ item.mrl || '-' }}</div>
                <div @click="goTask(index)">工艺路线：{{ item.routeline || '-' }}</div>
                <div @click="goTask(index)">可用库存：{{ item.currentinventory || '0' }}</div>
                <div @click="goTask(index)">已申领数：{{ item.momapplynumber || '0' }}</div>
                <div @click="goTask(index)">可申领数：{{ item.nums2 || '0' }}</div>
                <div>数量：<span style="color:red">*</span> <el-input @input="holeDiggingclick(item, index)" size="default"
                    v-model="item.nums" :disabled="item.nums2 < 1" clearable style="width: 65%;"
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
// import ListCard from "@/components/listCard.vue";
import { onMounted, ref, computed } from "vue";
  import { useRouter } from 'vue-router'
import { $get, $post } from "@/utils/request";
import { ElMessage } from 'element-plus';
const router = useRouter();
const selectblur1=ref()
const selectblur2=ref()
onMounted(() => {
  document.title='201零件申领'
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  routeQuery.value.momdocumenttime = datachange('')
  getWareHouses();   //获取仓库数据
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
// 部件图号选择事件
function mompartsdrawingnumber_change(e: any) {
  mompartsdrawingnumber_List.value.forEach((item: any) => {
    if (e == item.id) {
      routeQuery.value.mompartsdrawingname = item.mompartsdrawingname
      mompartsdrawingnumber.value = item.mompartsdrawingnumber
    }
  })
  getComponentData()
}

// 工号选择事件
async function momjobnumber_change(e: any) {
  let momjobnumber = ''
  listData.value = []
  routeQuery.value.mompartsdrawingnumber = ''
  routeQuery.value.mompartsdrawingname = ''
  momjobnumber_List.value.forEach((item: any) => {
    if (e == item.id) {
      momjobnumber = item.momjobnumber
    }
  })
  momjobnumbername.value = momjobnumber
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getPartsDrawingNumber/' + momjobnumber, {}, {
    headers: { "Content-Type": "application/x-www-form-urlencoded;" }
  })
  if (res.status == 200) {
    mompartsdrawingnumber_List.value = res.data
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
    if (e.nums > e.currentinventory) {
      ElMessage.error('当前输入的数量不能大于' + e.currentinventory);
      setTimeout(() => {
        e.nums = '1'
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
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getComponentData', {
    ckId: routeQuery.value.momwarehouseid,
    productionOrderId: routeQuery.value.mompartsdrawingnumber,
    partDrawingNumber: routeQuery.value.partDrawingNumber || '',
    processRoute: routeQuery.value.processRoute || '',
    compName: routeQuery.value.compName || '',
    // partDrawingNumbe: routeQuery.value.partDrawingNumbe || ''
  })
  // console.log('获取弹窗零件数据',res)
  if (res.status == 200) {
    if (res.data) {
      res.data.forEach((item: any) => {
        item.isChecked = true
        item.nums = 0
        item.nums2 = 0
        if (Number(item.currentinventory) - Number(item.momapplynumber) <= 0) {
          item.isChecked = false
          item.nums = 0
          item.nums2 = 0
        } else {
          item.isChecked = true
          item.nums = Number(item.currentinventory) - Number(item.momapplynumber)
          item.nums2 = Number(item.currentinventory) - Number(item.momapplynumber)
        }
      })
    }
    listData.value = res.data || []
    ComponentData.value = res.data || []
  } else {
    ComponentData.value = []
    listData.value = []
    ElMessage.error(res.info);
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
let ComponentData :any= ref([])
let mompartsdrawingnumber_List = ref<listType[]>([])
//   底部列表数据
let listData = ref<listType[]>([])

// 获取当前用户信息
async function getuserinfo() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultInfo')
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
    if (item.nums < 1) {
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
    if (!routeQuery.value.momwarehouseid) {
      ElMessage.error('请选择仓库'); return
    }
    if (!routeQuery.value.momjobnumber) {
      ElMessage.error('请选择工号'); return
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
        momPartList: item.mompartlist,
        momNumber: item.nums + '',
        bbId: item.id
      })
    })
    let datas = {
      momOutCode: routeQuery.value.momoutcode,  //单据编号
      ckId: routeQuery.value.momwarehouseid,  //仓库id
      momHandledBy: routeQuery.value.userId,  //人员id
      momTeamId: routeQuery.value.teamId,  //班组id
      momProductionPlan: routeQuery.value.mompartsdrawingnumber,   //工号id
      childDataList: childDataList,
      momJobNumber: momjobnumbername.value,
      momPartDrawingNo: mompartsdrawingnumber.value,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/insertData', datas)
    // console.log('提交',res)、
    if (res.status == 200) {
      // window.history.go(-1);
      ElMessage.success(res.info);
      routeQuery.value.momwarehouseid=''
      userList.value=[]
      WareHousesdata.value=[]
      momjobnumber_List.value=[]
      ComponentData.value=[]
      listData.value = []
      routeQuery.value.momjobnumber = ''
      mompartsdrawingnumber_List.value = []
      momjobnumber_List.value = []
      routeQuery.value.mompartsdrawingname = ''
      routeQuery.value.mompartsdrawingnumber = ''
      setTimeout(() => {
        getuserinfo()
        getWareHouses()
      }, 200);
     
    } else {
      ElMessage.error(res.info);
    }

  }else{
    let obj={id:1}
  router.push({name:'Partapplication_LJSL', state:{params:JSON.stringify(obj)}})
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