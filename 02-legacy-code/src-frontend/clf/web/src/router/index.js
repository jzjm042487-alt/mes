import Vue from 'vue'
import VueRouter from 'vue-router'

import { getMenu } from '@/store/menu'
// 引入vuex仓库
import store from '@/store'
Vue.use(VueRouter)
const routes = [
  {
    path: '/menu',
    name: 'menu',//菜单
    component: () => import('@/views/menu.vue'),
},
{
  path: '/momplanning',
  name: 'momplanning', 
  component: () => import('@/views/101jj/momplanning/Home.vue'),
  meta:{title:"常规MOM计划编制"}
},
{
  path: '/Machining_task_details',
  name: 'Machining_task_details', 
  component: () => import('@/views/101jj/Machining_task_details/Home.vue'),
  meta:{title:"机加任务明细"}
},
{
  path: '/Machining_basic_data',
  name: 'Machining_basic_data', 
  component: () => import('@/views/101jj/Machining_basic_data/Home.vue'),
  meta:{title:"机加程序基础数据"}
},
{
  path: '/Component_production',
  name: 'Component_production', 
  component: () => import('@/views/General/Component_production/Home.vue'),
  meta:{title:"部件生产进度"}
},
{ 
  path: '/ComponentPlan',
  name: 'ComponentPlan', 
  component: () => import('@/views/General/ComponentPlan/Home.vue'),
  meta:{title:"部件计划"}
},
{
  path: '/Flawdetectionsketch',
  name: 'Flawdetectionsketch', 
  component: () => import('@/views/General/Flawdetectionsketch/Home.vue'),
  meta:{title:"探伤简图"}
},
{
  path: '/Production_scheduling_withdrawal',
  name: 'Production_scheduling_withdrawal', 
  component: () => import('@/views/101jj/Production_scheduling_withdrawal/Home.vue'),
  meta:{title:"APS排产撤回"}
},
{
  path: '/Bevel_task',
  name: 'Bevel_task', 
  component: () => import('@/views/103/Bevel_task/Home.vue'),
  meta:{title:"坡口任务"}
},
{
  path: '/DelegationPush',
  name: 'DelegationPush', 
  component: () => import('@/views/103/DelegationPush/Home.vue'),
  meta:{title:"103探伤委托推送"}
},
{
  path: '/Processhourconfiguration',
  name: 'Processhourconfiguration', 
  component: () => import('@/views/General/Processhourconfiguration/Home.vue'),
  meta:{title:"工序工时影响配置"}
},
{
  path: '/CNCcutting_board',
  name: 'CNCcutting_board', 
  component: () => import('@/views/106/CNCcutting_board/Home.vue'),
  meta:{title:"数控切板计划管理"}
},
{
  path: '/Machine_processing_plan',
  name: 'Machine_processing_plan', 
  component: () => import('@/views/106/Machine_processing_plan/Home.vue'),
  meta:{title:"106机加计划"}
},
{
  path: '/Material_Preparation_Plan',
  name: 'Material_Preparation_Plan', 
  component: () => import('@/views/106/Material_Preparation_Plan/Home.vue'),
  meta:{title:"106备料计划"}
},
{
  path: '/dischargeNew',
  name: 'dischargeNew', 
  component: () => import('@/views/106/dischargeNew/Home.vue'),
  meta:{title:"106排料管理(新)"}
},
{
  path: '/Component_mergingrule',
  name: 'Component_mergingrule', 
  component: () => import('@/views/106/Component_mergingrule/Home.vue'),
  meta:{title:"106部件规则合并"}
},
{
  path: '/qualitytesting_ZJZX201',
  name: 'qualitytesting_ZJZX104', 
  component: () => import('@/views/201/qualitytesting_ZJZX201/Home.vue'),
  meta:{title:"201质检执行"}
},
{
  path: '/Formfilling201',
  name: 'Formfilling201', 
  component: () => import('@/views/201/Formfilling/Home.vue'),
  meta:{title:"201表单填写"}
},
{
  path: '/Weld_Seam_Modeling201',
  name: 'Weld_Seam_Modeling201', 
  component: () => import('@/views/201/Weld_Seam_Modeling/Home.vue'),
  meta:{title:"201探伤委托"}
},
{
  path: '/Dispatch_management201',
  name: 'Dispatch_management201', 
  component: () => import('@/views/201/Dispatch_management/Home.vue'),
  meta:{title:"201派工管理"}
},
{
  path: '/Task_assignment201',
  name: 'Task_assignment201', 
  component: () => import('@/views/201/Task_assignment/Home.vue'),
  meta:{title:"201任务派工"}
},
{
  path: '/Task_Configuration201',
  name: 'Task_Configuration201', 
  component: () => import('@/views/201/Task_Configuration/Home.vue'),
  meta:{title:"201任务配置"}
},
{
  path: '/Task_report201',
  name: 'Task_report201', 
  component: () => import('@/views/201/Task_report/Home.vue'),
  meta:{title:"201任务报工"}
},
{
  path: '/Inspection_Report201',
  name: 'Inspection_Report201', 
  component: () => import('@/views/201/Inspection_Report/Home.vue'),
  meta:{title:"201完工报检"}
},
{
  path: '/Workshop_standard_system',
  name: 'Workshop_standard_system', 
  component: () => import('@/views/General/Workshop_standard_system/Home.vue'),
  meta:{title:"车间标准体系"}
},
{
  path: '/Upgradeofassembly_time',
  name: 'Upgradeofassembly_time', 
  component: () => import('@/views/General/Upgradeofassembly_time/Home.vue'),
  meta:{title:"装配工时升版"}
},
{
  path: '/Working_hour_statistics',
  name: 'Working_hour_statistics', 
  component: () => import('@/views/104/Working_hour_statistics/Home.vue'),
  meta:{title:"104工时统计"}
},
{
  path: '/Process_splitting',
  name: 'Process_splitting', 
  component: () => import('@/views/104/Process_splitting/Home.vue'),
  meta:{title:"104工序拆分"}
},
{
  path: '/Manual_scheduling',
  name: 'Manual_scheduling', 
  component: () => import('@/views/104/Manual_scheduling/Home.vue'),
  meta:{title:"104手动排产"}
},
{
  path: '/Monthly_working_hours',
  name: 'Monthly_working_hours', 
  component: () => import('@/views/104/Monthly_working_hours/Home.vue'),
  meta:{title:"104月度工时调整"}
},
{
  path: '/Weld_Seam_Modeling',
  name: 'Weld_Seam_Modeling', 
  component: () => import('@/views/104/Weld_Seam_Modeling/Home.vue'),
  meta:{title:"104焊缝建模比例配置"}
},
{
  path: '/processing_period',
  name: 'processing_period', 
  component: () => import('@/views/104/processing_period/Home.vue'),
  meta:{title:"104加工期量表"}
},
{
  path: '/FlawDetectionCommission',
  name: 'FlawDetectionCommission', 
  component: () => import('@/views/104/FlawDetectionCommission/Home.vue'),
  meta:{title:"104探伤委托"}
},
{
  path: '/Formfilling',
  name: 'Formfilling', 
  component: () => import('@/views/104/Formfilling/Home.vue'),
  meta:{title:"104照片管理"}
},
{
  path: '/Formfilling2',
  name: 'Formfilling2', 
  component: () => import('@/views/104/Formfilling2/Home.vue'),
  meta:{title:"104表单填写"}
},
{
  path: '/Measuringtoolcalibration',
  name: 'Measuringtoolcalibration', 
  component: () => import('@/views/106/Measuringtoolcalibration/Home.vue'),
  meta:{title:"106量具检定管理"}
},
{
  path: '/Formfilling106',
  name: 'Formfilling106', 
  component: () => import('@/views/106/Formfilling106/Home.vue'),
  meta:{title:"106车间质检表单编辑"}
},
{
  path: '/Qualitydocumentation',
  name: 'Qualitydocumentation', 
  component: () => import('@/views/106/Qualitydocumentation/Home.vue'),
  meta:{title:"106质量资料汇总"}
},
{
  path: '/Material_Type',
  name: 'Material_Type', 
  component: () => import('@/views/104/Material_Type/Home.vue'),
  meta:{title:"104物料类型维护"}
},
{
  path: '/Upload_quality_documents',
  name: 'Upload_quality_documents', 
  component: () => import('@/views/104/Upload_quality_documents/Home.vue'),
  meta:{title:"104质量文件上传"}
},
{
  path: '/Dispatch_management',
  name: 'Dispatch_management', 
  component: () => import('@/views/104/Dispatch_management/Home.vue'),
  meta:{title:"104派工管理"}
},
{
  path: '/qualitytesting_ZJZX104',
  name: 'qualitytesting_ZJZX104', 
  component: () => import('@/views/104/qualitytesting_ZJZX104/Home.vue'),
  meta:{title:"104质检执行"}
},
{
  path: '/WeldingProcessInquiry',
  name: 'WeldingProcessInquiry', 
  component: () => import('@/views/106/WeldingProcessInquiry/Home.vue'),
  meta:{title:"焊接工艺查询"}
},
{
  path: '/qualitytesting_ZJZX106',
  name: 'qualitytesting_ZJZX106', 
  component: () => import('@/views/106/qualitytesting_ZJZX106/Home.vue'),
  meta:{title:"106质检执行"}
},
{
  path: '/QualityNavigation104',
  name: 'QualityNavigation104', 
  component: () => import('@/views/104/QualityNavigation104/Home.vue'),
  meta:{title:"104质量导航"}
},
{
  path: '/QualityNavigation',
  name: 'QualityNavigation', 
  component: () => import('@/views/106/QualityNavigation/Home.vue'),
  meta:{title:"106质量导航"}
},
{
  path: '/Inspection_Report106',
  name: 'Inspection_Report106', 
  component: () => import('@/views/106/Inspection_Report106/Home.vue'),
  meta:{title:"106完工报检"}
},
{
  path: '/Inspection_Report',
  name: 'Inspection_Report', 
  component: () => import('@/views/104/Inspection_Report/Home.vue'),
  meta:{title:"104完工报检"}
},
{
  path: '/Componentupgrade',
  name: 'Componentupgrade', 
  component: () => import('@/views/104/Componentupgrade/Home.vue'),
  meta:{title:"部件升版"}
},

{
  path: '/ZTComponentupgrade',
  name: 'ZTComponentupgrade', 
  component: () => import('@/views/104/ZTComponentupgrade/Home.vue'), 
  meta:{title:"中台部件升版"}
},
{
  path: '/Task_Configuration',
  name: 'Task_Configuration', 
  component: () => import('@/views/104/Task_Configuration/Home.vue'),
  meta:{title:"104任务配置"}
},
{
  path: '/Task_assignment',
  name: 'Task_assignment', 
  component: () => import('@/views/104/Task_assignment/Home.vue'),
  meta:{title:"104任务派工"}
},
{
  path: '/latesubmission',
  name: 'latesubmission', 
  component: () => import('@/views/104/latesubmission/Home.vue'),
  meta:{title:"104报检补交"}
},
{
  path: '/Task_report',
  name: 'Task_report', 
  component: () => import('@/views/104/Task_report/Home.vue'),
  meta:{title:"104任务报工"}
},
{
  path: '/Screen_splicing_format',
  name: 'Screen_splicing_format', 
  component: () => import('@/views/General/Screen_splicing_format/Home.vue'),
  meta:{title:"自动焊跑屏形式维护"}
},
{
  path: '/MPMWorkreport_record',
  name: 'MPMWorkreport_record', 
  component: () => import('@/views/General/MPMWorkreport_record/Home.vue'),
  meta:{title:"MPM报工记录"}
},
{
  path: '/InspectionForm',
  name: 'InspectionForm', 
  component: () => import('@/views/103/InspectionForm/Home.vue'),
  meta:{title:"巡检表单(电子签名)"}
},
{
  path: '/Extendthecompleteset',
  name: 'Extendthecompleteset', 
  component: () => import('@/views/103/Extendthecompleteset/Home.vue'),
  meta:{title:"接长齐套查询"}
},
{
  path: '/sopstatistics',
  name: 'sopstatistics', 
  component: () => import('@/views/General/sopstatistics/Home.vue'),
  meta:{title:"SOP管理"}
},
{
  path: '/sopbinding',
  name: 'sopbinding', 
  component: () => import('@/views/General/sopbinding/Home.vue'),
  meta:{title:"SOP绑定"}
},
{
  path: '/sopPreview',
  name: 'sopPreview', 
  component: () => import('@/views/General/sopPreview/Home.vue'),
  meta:{title:"SOP查看"}
},

  {
    path: '/wallthickness',
    name: 'wallthickness', 
    component: () => import('@/views/General/wallthickness/Home.vue'),
    meta:{title:"壁厚检测配置"}
  },
  {
    path: '/GQTS102',
    name: 'GQTS102', 
    component: () => import('@/views/102/GQTS102/Home.vue'),
    meta:{title:"管圈探伤102"}
  },
  {
    path: '/GQTS103',
    name: 'GQTS103', 
    component: () => import('@/views/103/GQTS103/Home.vue'),
    meta:{title:"管圈探伤103"}
  },
  {
    path: '/PiperingGQXHTZ',
    name: 'PiperingGQXHTZ', 
    component: () => import('@/views/General/PiperingGQXHTZ/Home.vue'),
    meta:{title:"管圈序号调整"}
  },
  {
    path: '/Orderimport',
    name: 'Orderimport', 
    component: () => import('@/views/General/Orderimport/Home.vue'),
    meta:{title:"订单导入"}
  },
  {
    path: '/wlglcly101',
    name: 'wlglcly101', 
    component: () => import('@/views/101/wlglcly101/Home.vue'),
    meta:{title:"101物料管理(材料员)"}
  }, 
  {
    path: '/wlgljsy101',
    name: 'wlgljsy101', 
    component: () => import('@/views/101/markermaking101/Home.vue'),
    meta:{title:"101排料管理"}
  }, 
  {
    path: '/wlglcly102',
    name: 'wlglcly102', 
    component: () => import('@/views/102/wlglcly102/Home.vue'),
    meta:{title:"102物料管理(材料员)"}
  }, 
  {
    path: '/AttachmentWeld',
    name: 'AttachmentWeld', 
    component: () => import('@/views/102/AttachmentWeld/Home.vue'),
    meta:{title:"附件焊缝建模"}
  }, 
   {
    path: '/DataConfirmation',
    name: 'DataConfirmation', 
    component: () => import('@/views/General/DataConfirmation/Home.vue'),
    meta:{title:"完工数据确认"}
  }, 
  {
    path: '/LayoutImport',
    name: 'LayoutImport', 
    component: () => import('@/views/103/LayoutImport/Home.vue'),
    meta:{title:"103排料导入"}
  },
  {
    path: '/Automatic_welding_plan',
    name: 'Automatic_welding_plan', 
    component: () => import('@/views/General/Automatic_welding_plan/Home.vue'),
    meta:{title:"自动焊下发集控"}
  },
   {
    path: '/Automatic_welding_planNew',
    name: 'Automatic_welding_planNew', 
    component: () => import('@/views/General/Automatic_welding_planNew/Home.vue'),
    meta:{title:"自动焊下发集控(新)"}
  },
  {
    path: '/BOM',
    name: 'BOM', 
    component: () => import('@/views/General/BOM/Home.vue'),
    meta:{title:"BOM管理"}
  },

 {
    path: '/Partsapplication201',
    name: 'Partsapplication201', 
    component: () => import('@/views/201/Partsapplication201/Home.vue'),
    meta:{title:"201零件申领"}
  },
  {
    path: '/Partsapplication',
    name: 'Partsapplication', 
    component: () => import('@/views/General/Partsapplication/Home.vue'),
    meta:{title:"零件申领"}
  },
  {
    path: '/Pipecirclerepair',
    name: 'Pipecirclerepair', 
    component: () => import('@/views/102/Pipecirclerepair/Home.vue'),
    meta:{title:"管圈返修"}
  },
  {
    path: '/Executesectionplan',
    name: 'Executesectionplan', 
    component: () => import('@/views/General/Executesectionplan/Home.vue'),
    meta:{title:"执行工段计划"}
  },

  {
    path: '/Manufacturingstandards',
    name: 'Manufacturingstandards', 
    component: () => import('@/views/General/Manufacturingstandards/Home.vue'),
    meta:{title:"制造标准关联"}
  },
  {
    path: '/Elbow_WGBJH',
    name: 'Elbow_WGBJH', 
    component: () => import('@/views/General/Elbow_WGBJH/Home.vue'),
    meta:{title:"弯管班计划"}
  },
  {
    path: '/Elbow_WGBJHZX',
    name: 'Elbow_WGBJHZX', 
    component: () => import('@/views/General/Elbow_WGBJHZX/Home.vue'),
    meta:{title:"弯管班计划执行"}
  },
  {
    path: '/qualitytesting_Template',
    name: 'qualitytesting_Template', 
    component: () => import('@/views/General/qualitytesting_Template/Home.vue'),
    meta:{title:"质检表单模版"}
  },
  {
    path: '/qualitytesting_ZJDMB',
    name: 'qualitytesting_ZJDMB', 
    component: () => import('@/views/General/qualitytesting_ZJDMB/Home.vue'),
    meta:{title:"质检点模版"}
  },
  {
    path: '/qualitytesting_ZJZX',
    name: 'qualitytesting_ZJZX', 
    component: () => import('@/views/General/qualitytesting_ZJZX/Home.vue'),
    meta:{title:"质检执行"}
  },
  {
    path: '/qualitytesting_ZJCH',
    name: 'qualitytesting_ZJCH', 
    component: () => import('@/views/General/qualitytesting_ZJCH/Home.vue'),
    meta:{title:"质检撤回"}
  },
    {
    path: '/qualitytesting_TSBJ',
    name: 'qualitytesting_TSBJ', 
    component: () => import('@/views/101/qualitytesting_TSBJ/Home.vue'),
    meta:{title:"101探伤报检"}
  },
  {
    path: '/delegationandissuance',
    name: 'delegationandissuance', 
    component: () => import('@/views/101/delegationandissuance/Home.vue'),
    meta:{title:"101委托下发"}
  },
  {
    path: '/delegationandissuance201',
    name: 'delegationandissuance201', 
    component: () => import('@/views/201/delegationandissuance201/Home.vue'),
    meta:{title:"201委托下发"}
  },
  {
    path: '/delegationandissuance104',
    name: 'delegationandissuance104', 
    component: () => import('@/views/104/delegationandissuance104/Home.vue'),
    meta:{title:"104委托下发"}
  },
  {
    path: '/PipeWeldingRecord',
    name: 'PipeWeldingRecord', 
    component: () => import('@/views/102/PipeWeldingRecord/Home.vue'),
    meta:{title:"102管子焊接记录"}
  },
  {
    path: '/ProblemManagement',
    name: 'ProblemManagement', 
    component: () => import('@/views/General/ProblemManagement/Home.vue'),
    meta:{title:"问题管理"}
  },
  {
    path: '/Componentbalance',
    name: 'Componentbalance', 
    component: () => import('@/views/102/Componentbalance/Home.vue'),
    meta:{title:"项目中心整部件平衡"}
  },
  {
    path: '/delegationandissuance102',
    name: 'delegationandissuance102', 
    component: () => import('@/views/102/delegationandissuance102/Home.vue'),
    meta:{title:"102委托下发"}
  },
  {
    path: '/delegationandissuance103',
    name: 'delegationandissuance103', 
    component: () => import('@/views/102/delegationandissuance102/Home.vue'),
    meta:{title:"103委托下发"}
  },

  {
    path: '/qualitytesting_TSZX',
    name: 'qualitytesting_TSZX', 
    component: () => import('@/views/General/qualitytesting_TSZX/Home.vue'),
    meta:{title:"探伤执行"}
  },
    {
    path: '/bulletinboard',
    name: 'bulletinboard', 
    component: () => import('@/views/General/bulletinboard/index.vue'),
    meta:{title:"质量检验部宣传栏配置"}
  },
  {
    path: '/bulletinboardview',
    name: 'bulletinboardview', 
    component: () => import('@/views/General/bulletinboardview/index.vue'),
    meta:{title:"质量检验部宣传栏"}
  },
  {
    path: '/Migrationtask_detail',
    name: 'Migrationtask_detail', 
    component: () => import('@/views/General/Migrationtask_detail/Home.vue'),
    meta:{title:"移库任务明细"}
  },
   {
    path: '/GJGZCRK103',
    name: 'GJGZCRK103', 
    component: () => import('@/views/103/GJGZCRK103/Home.vue'),
    meta:{title:"103工具工装出入库"}
  }, 
    {
    path: '/Borrowingandreturning103',
    name: 'Borrowingandreturning103', 
    component: () => import('@/views/103/Borrowingandreturning103/Home.vue'),
    meta:{title:"103工具借用还回"}
  }, 
  {
    path: '/GJGZCRK101',
    name: 'GJGZCRK101', 
    component: () => import('@/views/101/GJGZCRK101/Home.vue'),
    meta:{title:"101工具工装出入库"}
  }, 
    {
    path: '/Borrowingandreturning101',
    name: 'Borrowingandreturning101', 
    component: () => import('@/views/101/Borrowingandreturning101/Home.vue'),
    meta:{title:"101工具借用还回"}
  }, 
   {
    path: '/GJGZCRK106',
    name: 'GJGZCRK106', 
    component: () => import('@/views/106/GJGZCRK106/Home.vue'),
    meta:{title:"106工具工装出入库"}
  }, 
    {
    path: '/Borrowingandreturning106',
    name: 'Borrowingandreturning106', 
    component: () => import('@/views/106/Borrowingandreturning106/Home.vue'),
    meta:{title:"106工具借用还回"}
  }, 
{
    path: '/GJGZCRK104',
    name: 'GJGZCRK104', 
    component: () => import('@/views/104/GJGZCRK104/Home.vue'),
    meta:{title:"104工具工装出入库"}
  }, 
    {
    path: '/Borrowingandreturning104',
    name: 'Borrowingandreturning104', 
    component: () => import('@/views/104/Borrowingandreturning104/Home.vue'),
    meta:{title:"104工具借用还回"}
  }, 

   {
    path: '/GJGZCRK',
    name: 'GJGZCRK', 
    component: () => import('@/views/General/GJGZCRK/Home.vue'),
    meta:{title:"工具工装出入库"}
  }, 
  {
    path: '/Borrowingandreturning',
    name: 'Borrowingandreturning', 
    component: () => import('@/views/General/Borrowingandreturning/Home.vue'),
    meta:{title:"工具借用还回"}
  }, 
  {
    path: '/Pending_documents',
    name: 'Pending_documents', 
    component: () => import('@/views/106/Pending_documents/Home.vue'),
    meta:{title:"工具工装待处理单据"}
  },
  {
    path: '/test',
    name: 'test', 
    component: () => import('@/views/test/Home.vue'),
    meta:{title:"测试"}
  }, 
  
]
const router = new VueRouter({
  mode: 'hash',
  base: process.env.BASE_URL,
  routes,
  // 👇 加上这一段 👇
  scrollBehavior() {
    // 永远不自动滚动！
    return false;
  }
})
//重写push方法，跳转相同路由报错问题
const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location, onResolve, onReject) {
  if (onResolve || onReject) return originalPush.call(this, location, onResolve, onReject)

  return originalPush.call(this, location).catch(err => err)
}


 
// export function resetRouter() {
//   const newRouter = createRouter()
//   router.matcher = newRouter.matcher // 重置路由，不同用户菜单权限会有所不同，在切换用户时，会出现菜单错乱的情况
// }

// 定义变量接收api的路由数据
// let mRoutes
// router.beforeEach(async (to, form, next) => {
//     if (!mRoutes) {
//         mRoutes = await getMenu()
//         // 向仓库发送api的路由数据
//           router.addRoute({
//               path: '/',
//               name: 'menu',
//               redirect: 'menu'
//           })
//         mRoutes.forEach(item => {
//           router.addRoute(item)
//         });
         
//           store.commit('setMenuData', mRoutes)
//           // router.addRoute({
//           //     path: '/*',
//           //     redirect: 'menu'
//           // })
//         //   router.addRoute({
//         //     path: '/',
//         //     name: 'menu',
//         //     component: () => import('@/views/menu'),
//         //     children: mRoutes
//         // })
//           console.log( router.getRoutes(), '打印路由1')
//           next({ ...to })

//     } else {
//         // console.log(mRoutes, '打印路由2')
//     }
//     next()
// })


export default router
