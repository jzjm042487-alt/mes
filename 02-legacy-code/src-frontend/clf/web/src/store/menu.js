export const getMenu = () => {
    return new Promise((resolve) => {
        setTimeout(() => {
            /**
             * @type {import('vue-router').RouteConfig}
             */
            const routes = [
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
                    path: '/wlglcly102',
                    name: 'wlglcly102', 
                    component: () => import('@/views/102/wlglcly102/Home.vue'),
                    meta:{title:"102物料管理(材料员)"}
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
                    path: '/BOM',
                    name: 'BOM', 
                    component: () => import('@/views/General/BOM/Home.vue'),
                    meta:{title:"BOM管理"}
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
                    path: '/qualitytesting_TSZX',
                    name: 'qualitytesting_TSZX', 
                    component: () => import('@/views/General/qualitytesting_TSZX/Home.vue'),
                    meta:{title:"探伤执行"}
                  },
                  {
                    path: '/Migrationtask_detail',
                    name: 'Migrationtask_detail', 
                    component: () => import('@/views/General/Migrationtask_detail/Home.vue'),
                    meta:{title:"移库任务明细"}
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
            ]
            resolve(routes)
        })
    })
}