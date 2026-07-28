import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/1',
    name: 'Menu',//菜单
    component: () => import('@/views/menu.vue'),
},
  {
    path: '/ToolsFixtures/BasisTools',
    name: 'ToolsFixtures_BasisTools',//工具工装基础数据
    component: () => import('@/views/ToolsFixtures/BasisTools/index.vue'),
    meta:{title:"工具工装基础数据"}
},
  {
    path: '/BendDistribute',
    name: 'BendDistribute',//弯管下发
    component: () => import('@/views/BendDistribute/index.vue'),
    meta:{title:"6跨弯管下发"}
},
 {
    path: '/BendDistribute2',
    name: 'BendDistribute2',//弯管下发
    component: () => import('@/views/BendDistribute2/index.vue'),
    meta:{title:"7跨弯管下发"}
},
  {
    path: '/ToolsFixtures/InoutStorage',
    name: 'ToolsFixtures_InoutStorage',//工具工装出入裤
    component: () => import('@/views/ToolsFixtures/InoutStorage/index.vue'),
    meta:{title:"工具工装出入库"}
},
  {
    path: '/MaterialPreparationTask',
    name: 'MaterialPreparationTask',//备料任务下发
    component: () => import('@/views/MaterialPreparationTask/index.vue'),
    meta:{title:"备料任务下发"}
},
  {
    path: '/test',
    name: 'test',//
    component: () => import('@/views/test/index.vue')
},
  {
    path: '/ProductCatalogue',
    name: 'ProductCatalogue',//产品目录 wj
    component: () => import('@/views/ProductCatalogue/index.vue'),
    meta:{title:"产品目录"}
  },
  {
    path: '/ProductCatalogue102',
    name: 'ProductCatalogue102',//产品目录 wj
    component: () => import('@/views/ProductCatalogue102/index.vue'),
    meta:{title:"102产品目录"}
  },
    {
      path: '/AssemblingPlanning',
      name: 'AssemblingPlanning',//装配计划编制郭
      component: () => import('@/views/AssemblingPlanning/index.vue'),
      meta:{title:"装配计划编制郭"}
  },
  {
    path: '/ZPBGdecorate',
    name: 'ZPBGdecorate',//装配报工-装点
    component: () => import('@/views/ZPBGdecorate/index.vue'),
    meta:{title:"装配报工-装点"}
  },
  {
    path: '/ZPBGweld',
    name: 'ZPBGweld',//装配报工-焊接
    component: () => import('@/views/ZPBGweld/index.vue'),
    meta:{title:"装配报工-焊接"}
  },
  {
    path: '/RollingPlan',
    name: 'RollingPlan',//滚动计划fgm
    component: () => import('@/views/RollingPlan/index.vue'),
    meta:{title:"滚动计划fgm(产能校验)"}
},
  {
    path: '/MateriallayoutApproval',
    name: 'MateriallayoutApproval',//排料审批
    component: () => import('@/views/MateriallayoutApproval/index.vue'),
    meta:{title:"排料审批"}
},
{
  path: '/ExtensionPlan103',//接长计划
  name: 'ExtensionPlan103',
  component: () => import('@/views/ExtensionPlan103/index.vue'),
    meta:{title:"接长计划"}
},
{
  path: '/ExtensionPlan103_2',//接长计划
  name: 'ExtensionPlan103_2',
  component: () => import('@/views/ExtensionPlan103_2/index.vue'),
    meta:{title:"接长计划103机焊"}
},
{
  path: '/ExtensionPlan102',//接长计划102 机焊
  name: 'ExtensionPlan102',
  component: () => import('@/views/ExtensionPlan102/index.vue'),
    meta:{title:"接长计划102机焊"}
},
{
  path: '/ExtensionPlan1022',//接长计划102 手氩
  name: 'ExtensionPlan1022',
  component: () => import('@/views/ExtensionPlan1022/index.vue'),
    meta:{title:"接长计划102手氩"}
},
{
  path: '/ExtensionPlanDistribute',//接长计划
  name: 'ExtensionPlanDistribute',
  component: () => import('@/views/ExtensionPlanDistribute/index.vue'),
    meta:{title:"6跨接长计划下发"}
},
{
  path: '/ExtensionPlanDistribute7',//接长计划
  name: 'ExtensionPlanDistribute7',
  component: () => import('@/views/ExtensionPlanDistribute7/index.vue'),
    meta:{title:"7跨接长计划下发"}
},
  {
    path: '/PartScheduling',//部件提交排产
    name: 'PartScheduling',
    component: () => import('@/views/PartScheduling/index.vue'),
    meta:{title:"部件提交排产"}
  },
  {
    path: '/ProjectModeling',//项目建模
    name: 'ProjectModeling',
    component: () => import('@/views/ProjectModeling/index.vue'),
    meta:{title:"项目建模"}
  },
  // {
  //   path: '/FixedWelding',
  //   name: 'FixedWelding',
  //   component: () => import('@/views/FixedWelding/index.vue'),//固定焊
  //   meta:{title:"固定焊"}
  // },
  {
    path: '/FixedWelding2',
    name: 'FixedWelding2',
    component: () => import('@/views/FixedWelding2/index.vue'),//固定焊,
    meta:{title:"固定焊"}
  },
  {
    path: '/AssemblyTubeScreen',
    name: 'AssemblyTubeScreen',
    component: () => import('@/views/AssemblyTubeScreen/index.vue'),//装配计划管屏分配,
    meta:{title:"装配计划管屏分配"}
  },
  {
    path: '/WeldsRatioCheck',//焊缝抽检比例//探伤委托
    name: 'WeldsRatioCheck',
    component: () => import('@/views/WeldsRatioCheck/index.vue'),
    meta:{title:"焊缝抽检比例"}
  },
  {
    path: '/AutomaticWelding',//自动焊冯光明
    name: 'AutomaticWelding',
    component: () => import('@/views/AutomaticWelding/index.vue'),
    meta:{title:"自动焊冯光明"}
  },
  {
    path: '/AutomaticWeldingbjh',//自动焊班计划冯光明
    name: 'AutomaticWeldingbjh',
    component: () => import('@/views/AutomaticWeldingbjh/index.vue'),
    meta:{title:"自动焊班计划冯光明"}
  },
]

const router = new VueRouter({
  // mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
