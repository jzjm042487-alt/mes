<template>
  <div>
    <!-- 表单 -->
    <div class="header_box">
      <div class="header_view">
        <div class="header_viewtitle">
          <span>点位信息</span>
          <div style="display:flex">
            <div v-if="!['4'].includes(routeQuery.taskStatus)" style="padding-right:10px">
              <el-button type="primary" :disabled="weightList.length == 0" @click="doSlice_click(3)"
                size="small">评片</el-button>
            </div>
            <div><el-button type="primary" :disabled="weightList.length == 0" @click="doSlice_click(4)"
                size="small">查看录入结果</el-button></div>
          </div>
        </div>
      </div>
    </div>
    <div>
      <el-table :data="listData" :border="true" height="94vh" ref="multipleTable"
        @selection-change="handleSelectionChange" @row-click="handleRowClick_mater" header-row-class-name="table-title"
        stripe>
        <el-table-column v-if="!['4'].includes(routeQuery.taskStatus)" type="selection" fixed="left" width="50" label=""
          align="center">
        </el-table-column>
        <el-table-column v-if="['4'].includes(routeQuery.taskStatus)" type="checkbox" fixed="left" width="50" label=""
          align="center">
          <template #default="{ row }">
            <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
          </template>
        </el-table-column>
        <el-table-column prop="index" type="index" align="center" width=60 label="序号">
        </el-table-column>
        <el-table-column prop="sliceBitCode" width="90" align="center" label="点位名称">
        </el-table-column>
        <el-table-column prop="checkInResult" width="120" align="center" label="评片结果">
          <template #default="{ row }">
            <div v-if="!['4'].includes(routeQuery.taskStatus)">
              <el-select v-model="row.checkInResult" placeholder="请选择">
                <el-option label="合格" value="0"></el-option>
                <el-option label="不合格" value="1"></el-option>
              </el-select>
            </div>
            <div v-else>
              <span v-if="row.checkInResult == 0">合格</span>
              <span v-if="row.checkInResult == 1">不合格</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="xRayNo" width="90" align="center" label="照片编号">
          <template #default="{ row }">
            <span>{{ row.xRayNo || '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="quadrant" width="90" align="center" label="所在象限">
          <template #default="{ row }">
            <span>{{ row.quadrant || '-' }}</span>
          </template>
        </el-table-column>

        <el-table-column prop="typeInWorker" width="110" align="center" label="录入人">
          <template #default="{ row }">
            <span>{{ row.typeInWorker || '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="typeInTime" width="110" align="center" label="录入时间">
          <template #default="{ row }">
            <span>{{ row.typeInTime || '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column v-if="!['3', '4'].includes(routeQuery.taskStatus)" prop="action" fixed="right" width="80"
          align="center" label="操作">
          <template #default="scope">
            <el-button type="danger" @click.stop="listData_del(scope)" size="small">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <el-drawer v-model="drawer" direction="btt" size="86vh" :close-on-click-modal="true" title="I am the title"
      :with-header="false">
      <div>
        <el-table :data="resultData" :border="true" height="80vh" header-row-class-name="table-title" stripe>
          <el-table-column prop="qcGroupName" align="center" label="分组名称">
          </el-table-column>
          <el-table-column prop="qcItemName" align="center" label="项次名称">
          </el-table-column>
          <el-table-column prop="qcResult" width="120" align="center" label="结果值">
          </el-table-column>
        </el-table>
      </div>
    </el-drawer>

  </div>
</template>
<script setup lang="ts">
import { onMounted, ref } from "vue";
import { useRouter } from 'vue-router'
import { $post, $del } from "@/utils/request";
import { ElMessage, ElMessageBox } from 'element-plus';
import utils from '@/utils/utils.ts'
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  getdetail();   //查询片位明细
})
const router = useRouter()
const multipleTable = ref()
let drawer = ref(false)   //查看结果弹窗
let routeQuery:any = ref({
  id: '',
  taskStatus: '',
  jobNumber: '',  //工号
  partDrawingNumber: '',  //部件图号
  partDrawingName: '',   //部件名称
  baseMetalDiameter: '',   //外径
  baseMetalThickness: '',   //壁厚
  weldingMethod: '',   //焊接方法
  // weldTotalNum:'',   //焊缝条数
  flawType: '',   //探伤方式
  samplingProportion: '',   //抽检比例
  flawNode: '',    //抽检时机
  glgx: '',   //关联工序
  pDrawingNumber: '',  //母材图号
  sDrawinglNumber: '',   //子材图号
  baseMetal: '',   //母材材质
  sonMetal: ''     //子材材质
}) //上一个页面的传参
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let weightList:any = ref([])
let listData = ref<listType[]>([])
let resultData = ref<listType[]>([])   //结果值
// 行点击选中事件
function handleRowClick_mater(row: any) {
  if (routeQuery.value.taskStatus == '3') {
    multipleTable.value.toggleRowSelection(row);
  } else {
    weightList.value = [row]
    if (!row.isChecked) {
      listData.value.map((item:any) => {
        if (item.id != row.id) {
          item.isChecked = false
        } else {
          item.isChecked = true
        }
      });
    }
  }
}
function handleSelectionChange(e: any) {
  weightList.value = e
}
// 主列表删除事件
function listData_del(e: any) {
  ElMessageBox.confirm('确定要删除当前点位吗', '温馨提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }
  ).then(() => {
    $del('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/sliceBit/' + e.row.id)
    ElMessage({ type: 'success', message: '删除成功!' })
    setTimeout(() => {
      getdetail()
    }, 500);
  }).catch(() => {

  })
}
// 获取片位明细
async function getdetail() {
  let data = {
    datalist: [{
      'name': 'weldQcTaskId',
      'value': routeQuery.value.id,
      'Compare': 0,
    }],
    IsUsePagination: false,
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/weldslicebitpage_frm/extension/filter', axiosdata(data))
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      item.typeInTime = item.typeInTime ? utils.datachange2(item.typeInTime,'') : ''
      item.isChecked = false
    })
    listData.value = res.returnValue.result;
  } else {
    listData.value = []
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
// 确定
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1); return
  }
  let arrids: Array<any> = []
  let show = true
  for (let index = 0; index < listData.value.length; index++) {
    if (listData.value[index].show == true) {
      arrids.push({
        'id': listData.value[index].id,
        'typeIn': listData.value[index].typeIn,
        'routeQuery': routeQuery.value,
        'sliceBitCode': listData.value[index].sliceBitCode
      })
    }
  }
  if (arrids.length == 0) {
    ElMessage.error('请勾选要录入的片位'); return
  }
  for (let index = 0; index < arrids.length; index++) {
    if (arrids[index].typeIn == 1) {
      show = false
    }
  }
  if (show == true) {
    router.push({ name: 'Parameterinput', state: { params: JSON.stringify(arrids) } })
  } else {
    ElMessageBox.confirm('当前选择片位包含已录入的,是否重录,重录会覆盖已录入的结果', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      router.push({ name: 'Parameterinput', state: { params: JSON.stringify(arrids) } })
    }).catch(() => { });
  }

}


//   新增  录入  评片  查看评片结果
async function doSlice_click(e: any) {
  if (e == 1) {
    await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/default/doSlice', {
      weldQcTaskId: routeQuery.value.id
      // weldLength:0,
    })
    ElMessage.success('点位新增成功!');
    setTimeout(() => {
      getdetail()
    }, 500);
    return
  } else if (e == 2) {
    let arrids: Array<any> = []
    let show = true
    for (let index = 0; index < weightList.value.length; index++) {
      arrids.push({
        'id': weightList.value[index].id,
        'typeIn': weightList.value[index].typeIn,
        'routeQuery': routeQuery.value,
        'sliceBitCode': weightList.value[index].sliceBitCode
      })
    }
    if (arrids.length == 0) {
      ElMessage.error('请勾选要录入的片位'); return
    }
    for (let index = 0; index < arrids.length; index++) {
      if (arrids[index].typeIn == 1) {
        show = false
      }
    }
    if (show == true) {
      router.push({ name: 'Parameterinput', state: { params: JSON.stringify(arrids) } })
    } else {
      ElMessageBox.confirm('当前选择片位包含已录入的,是否重录,重录会覆盖已录入的结果', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        router.push({ name: 'Parameterinput', state: { params: JSON.stringify(arrids) } })
      }).catch(() => { });
    }
  } else if (e == 3) {
    let arrlist: Array<any> = []
    weightList.value.forEach((item: any) => {
      arrlist.push({
        id: routeQuery.value.id,
        sliceBitId: item.id,
        qualified: item.checkInResult
      })
    })
    await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/checkIn', arrlist)
    ElMessage.success('评片成功!');
    setTimeout(() => {
      getdetail()
    }, 500);
    return
  } else {
    if (weightList.value.length > 1) {
      ElMessage.error('只能选中一条数据进行查看！'); return
    }
    resultData.value = []
    let data = {
      datalist: [{
        'name': 'qcRelationId',
        'value': weightList.value[0].id,
        'Compare': 0,
      }],
      IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter', axiosdata(data))
    drawer.value = true
    if (res.returnValue.result.length > 0) {
      resultData.value = res.returnValue.result;
    } else {
      resultData.value = []
    }
  }
}

</script>

<style scoped>
.center_view>div>div {
  font-size: 16px;
  padding-left: 2%;
  width: 48%;
  padding-top: 10px;
  text-align: left;
}

.center_view {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-bottom: 10px;
  border-bottom: 1px solid #c6c3c3;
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
  width: 90%;
  font-size: 14px;
  text-align: left;
  padding-bottom: 15px;
  display: flex;
  align-items: center;
}

.header_viewtitle {
  padding: 10px 0;
  border-bottom: 1px solid #d3d0d0;
  width: 99%;
  margin: auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 15px;
}

.header_view {
  width: 94%;
  margin: auto;
}

.header_box {
  width: 100%;
  margin: auto;
  background-color: white;
  /* padding: 20px 0; */
}

.btn-group {
  width: 100%;
  position: absolute;
  bottom: 0;
  left: 0;
  padding-top: 20px;
  padding-bottom: 25px;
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