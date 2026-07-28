
import { createRouter, createWebHashHistory } from 'vue-router'
import { BeforeEachOfRouter } from '@farris/mobile-vue-adapter'

import BendTaskComponent from "../apps/bendtask/index.vue";
import { routerConfig as BendTaskChildRouterConfig } from "../apps/bendtask/router/index";
import DGMOMBendReportComponent from "../apps/dgmombendreport/index.vue";
import { routerConfig as DGMOMBendReportChildRouterConfig } from "../apps/dgmombendreport/router/index";
import HoleComponentTaskComponent from "../apps/holecomponenttask/index.vue";
import { routerConfig as HoleComponentTaskChildRouterConfig } from "../apps/holecomponenttask/router/index";
import PipelineSectionInformationComponent from "../apps/pipelinesectioninformation/index.vue";
import { routerConfig as PipelineSectionInformationChildRouterConfig } from "../apps/pipelinesectioninformation/router/index";

const asyncRoutes = [
    {
        path: '/BendTask',
        name: 'BendTask',
        component: BendTaskComponent,
        meta: { },
        children: BendTaskChildRouterConfig
    },
    {
        path: '/DGMOMBendReport',
        name: 'DGMOMBendReport',
        component: DGMOMBendReportComponent,
        meta: { },
        children: DGMOMBendReportChildRouterConfig
    },
    {
        path: '/HoleComponentTask',
        name: 'HoleComponentTask',
        component: HoleComponentTaskComponent,
        meta: { },
        children: HoleComponentTaskChildRouterConfig
    },
    {
        path: '/PipelineSectionInformation',
        name: 'PipelineSectionInformation',
        component: PipelineSectionInformationComponent,
        meta: { },
        children: PipelineSectionInformationChildRouterConfig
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
