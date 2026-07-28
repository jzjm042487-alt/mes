
import { createRouter, createWebHashHistory } from 'vue-router'
import { BeforeEachOfRouter } from '@farris/mobile-vue-adapter'

import MomReportTaskListComponent from "../apps/momreporttasklist/index.vue";
import { routerConfig as MomReportTaskListChildRouterConfig } from "../apps/momreporttasklist/router/index";
import PlanToDispatchWorkComponent from "../apps/plantodispatchwork/index.vue";
import { routerConfig as PlanToDispatchWorkChildRouterConfig } from "../apps/plantodispatchwork/router/index";
import MomReportingEquappComponent from "../apps/momreportingequapp/index.vue";
import { routerConfig as MomReportingEquappChildRouterConfig } from "../apps/momreportingequapp/router/index";
import FullContainerStorageComponent from "../apps/fullcontainerstorage/index.vue";
import { routerConfig as FullContainerStorageChildRouterConfig } from "../apps/fullcontainerstorage/router/index";
import WarehousingPreviewComponent from "../apps/warehousingpreview/index.vue";
import { routerConfig as WarehousingPreviewChildRouterConfig } from "../apps/warehousingpreview/router/index";
import WorkReportRecordsComponent from "../apps/workreportrecords/index.vue";
import { routerConfig as WorkReportRecordsChildRouterConfig } from "../apps/workreportrecords/router/index";

const asyncRoutes = [
    {
        path: '/MomReportTaskList',
        name: 'MomReportTaskList',
        component: MomReportTaskListComponent,
        meta: { },
        children: MomReportTaskListChildRouterConfig
    },
    {
        path: '/PlanToDispatchWork',
        name: 'PlanToDispatchWork',
        component: PlanToDispatchWorkComponent,
        meta: { },
        children: PlanToDispatchWorkChildRouterConfig
    },
    {
        path: '/MomReportingEquapp',
        name: 'MomReportingEquapp',
        component: MomReportingEquappComponent,
        meta: { },
        children: MomReportingEquappChildRouterConfig
    },
    {
        path: '/FullContainerStorage',
        name: 'FullContainerStorage',
        component: FullContainerStorageComponent,
        meta: { },
        children: FullContainerStorageChildRouterConfig
    },
    {
        path: '/WarehousingPreview',
        name: 'WarehousingPreview',
        component: WarehousingPreviewComponent,
        meta: { },
        children: WarehousingPreviewChildRouterConfig
    },
    {
        path: '/WorkReportRecords',
        name: 'WorkReportRecords',
        component: WorkReportRecordsComponent,
        meta: { },
        children: WorkReportRecordsChildRouterConfig
    }
];
const router = createRouter({
    history: createWebHashHistory(),
    routes:asyncRoutes,
})

BeforeEachOfRouter && router.beforeEach((to, from ,next)=>{
    BeforeEachOfRouter(to, from ,next,{asyncRoutes})
})

export default router
