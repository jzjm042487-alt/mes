import { createRouter, createWebHashHistory } from "vue-router";
export const routesMobile = [
  {
    path: "/",
    name: "Index",
    component: () => import("@/views/Home.vue"),
    meta: { title: "MOM系统" },
  },
  // 切割
  {
    path: "/split",
    name: "splitHome",
    component: () => import("@/views/Split/MobileHome.vue"),
    meta: {
      permissions: "split",
      title: "切割任务",
      icon: "icon-qiege",
      bar: "生产执行",
      index: 1,
    },
  },
  {
    path: "/split/task",
    name: "SplitTask",
    component: () => import("@/views/Split/TaskPage.vue"),
    meta: { title: "切割任务报工" },
  },
  {
    path: "/split/detail",
    name: "SplitDetail",
    component: () => import("@/views/Split/TaskDetail.vue"),
    meta: { title: "切割任务详情" },
  },
  // 倒角
  {
    path: "/chamfer",
    name: "chamferHome",
    component: () => import("@/views/DaoJiao/MobileHome.vue"),
    meta: {
      permissions: "chamfer",
      title: "倒角任务",
      icon: "icon-daojiao",
      bar: "生产执行",
    },
  },
  {
    path: "/chamfer/task",
    name: "chamferTask",
    component: () => import("@/views/DaoJiao/TaskPage.vue"),
    meta: { title: "倒角任务报工" },
  },
  // 水压油包
  {
    path: "/shuiya",
    name: "ShuiyaHome",
    component: () => import("@/views/ShuiYa/ShuiyaHome.vue"),
    meta: {
      permissions: "shuiya",
      title: "水压任务",
      icon: "icon-shuiya",
      bar: "生产执行",
    },
  },
  {
    path: "/shuiya/task",
    name: "ShuiyaTask",
    component: () => import("@/views/ShuiYa/ShuiyaTask.vue"),
    meta: { title: "水压任务执行" },
  },
  {
    path: "/shuiya102",
    name: "Shuiya102Home",
    component: () => import("@/views/ShuiYa102/ShuiyaHome.vue"),
    meta: {
      permissions: "shuiya102",
      title: "水压任务",
      icon: "icon-shuiya",
      bar: "生产执行",
      index: 102,
    },
  },
  {
    path: "/shuiya102/task",
    name: "Shuiya102Task",
    component: () => import("@/views/ShuiYa102/ShuiyaTask.vue"),
    meta: { title: "水压任务执行" },
  },
  {
    path: "/shuiya101",
    name: "Shuiya101Home",
    component: () => import("@/views/ShuiYa101/MobileHome.vue"),
    meta: {
      permissions: "shuiya101",
      title: "水压任务",
      icon: "icon-shuiya",
      bar: "生产执行",
      index: 101,
    },
  },
  {
    path: "/shuiya101/task",
    name: "Shuiya101Task",
    component: () => import("@/views/ShuiYa101/TaskPage.vue"),
    meta: { title: "水压任务执行" },
  },
  {
    path: "/shuiya201",
    name: "Shuiya201Home",
    component: () => import("@/views/ShuiYa201/MobileHome.vue"),
    meta: {
      permissions: "shuiya201",
      title: "水压任务",
      icon: "icon-shuiya",
      bar: "生产执行",
      index: 201,
    },
  },
  {
    path: "/shuiya201/task",
    name: "Shuiya201Task",
    component: () => import("@/views/ShuiYa201/TaskPage.vue"),
    meta: { title: "水压任务执行" },
  },
  {
    path: "/shuiya201/add",
    name: "Shuiya201Add",
    component: () => import("@/views/ShuiYa201/AddPage.vue"),
    meta: { title: "水压任务添加" },
  },
  {
    path: "/youbao",
    name: "YoubaoHome",
    component: () => import("@/views/Youbao/YoubaoHome.vue"),
    meta: {
      permissions: "youbao",
      title: "油包任务",
      icon: "icon-youbao",
      bar: "生产执行",
    },
  },
  {
    path: "/youbao/task",
    name: "YoubaoTask",
    component: () => import("@/views/Youbao/YoubaoTask.vue"),
    meta: { title: "油包任务执行" },
  },
  {
    path: "/youbao102",
    name: "Youbao102Home",
    component: () => import("@/views/YouBao102/YoubaoHome.vue"),
    meta: {
      permissions: "youbao102",
      title: "油包任务",
      icon: "icon-youbao",
      bar: "生产执行",
      index: 102,
    },
  },
  {
    path: "/youbao102/task",
    name: "Youbao102Task",
    component: () => import("@/views/YouBao102/YoubaoTask.vue"),
    meta: { title: "油包任务执行" },
  },
  {
    path: "/youbao101",
    name: "Youbao101Home",
    component: () => import("@/views/YouBao101/YoubaoHome.vue"),
    meta: {
      permissions: "youbao101",
      title: "油包任务",
      icon: "icon-youbao",
      bar: "生产执行",
      index: 101,
    },
  },
  {
    path: "/youbao101/task",
    name: "Youbao101Task",
    component: () => import("@/views/YouBao101/YoubaoTask.vue"),
    meta: { title: "油包任务执行" },
  },
  // 自动焊
  {
    path: "/paoping",
    name: "PaoPingHome",
    component: () => import("@/views/PaoPing/PaoPingHome.vue"),
    meta: {
      permissions: "paoping",
      title: "自动焊-跑屏",
      icon: "icon-paoping",
      bar: "生产执行",
    },
  },
  {
    path: "/paopingform",
    name: "PaoPingForm",
    component: () => import("@/views/PaoPing/PaoPingForm.vue"),
    meta: { title: "管材接长" },
  },
  {
    path: "/paopingtask",
    name: "PaoPingTask",
    component: () => import("@/views/PaoPing/PaoPingTask.vue"),
    meta: { title: "跑屏任务" },
  },
  {
    path: "/pinping",
    name: "PinPingHome",
    component: () => import("@/views/PinPing/PinPingHome.vue"),
    meta: {
      permissions: "pinping",
      title: "自动焊-拼屏",
      icon: "icon-pinping",
      bar: "生产执行",
    },
  },
  {
    path: "/pinpingdetail",
    name: "PinPingDetail",
    component: () => import("@/views/PinPing/TaskDetail.vue"),
    meta: { title: "拼屏详情" },
  },
  {
    path: "/pinpinglog",
    name: "PinPingLog",
    component: () => import("@/views/PinPing/PinPingLog.vue"),
    meta: { title: "报工记录" },
  },
  {
    path: "/pinpingtask",
    name: "PinPingTask",
    component: () => import("@/views/PinPing/PinPingTask.vue"),
    meta: { title: "拼屏任务" },
  },
  // 销钉焊
  {
    path: "/xiaoding",
    name: "xiaodingHome",
    component: () => import("@/views/XiaoDing/MobileHome.vue"),
    meta: {
      permissions: "xiaoding",
      title: "销钉焊任务",
      icon: "icon-xiaoding",
      bar: "生产执行",
    },
  },
  {
    path: "/xiaoding/detail",
    name: "xiaodingDetail",
    component: () => import("@/views/XiaoDing/Details.vue"),
    meta: { title: "销钉焊任务" },
  },
  {
    path: "/xiaoding/task",
    name: "xiaodingTask",
    component: () => import("@/views/XiaoDing/TaskPage.vue"),
    meta: { title: "销钉焊任务报工", bar: "生产执行" },
  },
  // 焊材申领
  {
    path: "/shenling",
    name: "ShenLingHome",
    component: () => import("@/views/ShenLing/MobileHome.vue"),
    meta: {
      permissions: "HCSLAPP",
      title: "焊材申领",
      icon: "icon-shenling",
      bar: "物料申领",
    },
  },
  {
    path: "/shenlingtask",
    name: "ShenLingTask",
    component: () => import("@/views/ShenLing/TaskPage.vue"),
    meta: { title: "焊材申领-新增" },
  },
  // 焊材申领审批
  {
    path: "/shenlingapproval",
    name: "ShenLingApprovalHome",
    component: () => import("@/views/ShenLingApproval/MobileHome.vue"),
    meta: {
      permissions: "HCSLSP",
      title: "焊材审批",
      icon: "icon-shenling",
      bar: "物料申领",
    },
  },
    // 焊材申领101
    {
      path: "/shenling101",
      name: "ShenLing101Home",
      component: () => import("@/views/ShenLing101/MobileHome.vue"),
      meta: {
        permissions: "SHENLING101",
        title: "焊材申领",
        icon: "icon-shenling",
        bar: "物料申领",
        index: 101,
      },
    },
    {
      path: "/shenling101task",
      name: "ShenLing101Task",
      component: () => import("@/views/ShenLing101/TaskPage.vue"),
      meta: { title: "焊材申领-新增" },
    },
  {
    path: "/materiallog",
    name: "MaterialLog",
    component: () => import("@/components/MaterialLog.vue"),
    meta: { title: "焊材单据详情" },
  },
  // 焊材申领201
  {
    path: "/shenling201",
    name: "ShenLing201Home",
    component: () => import("@/views/ShenLing201/MobileHome.vue"),
    meta: {
      permissions: "SHENLING201",
      title: "焊材申领",
      icon: "icon-shenling",
      bar: "物料申领",
      index: 201,
    },
  },
  {
    path: "/shenling201task",
    name: "ShenLing201Task",
    component: () => import("@/views/ShenLing201/TaskPage.vue"),
    meta: { title: "焊材申领-新增" },
  },
  // 焊材入库
  {
    path: "/inhouse",
    name: "inHouseHome",
    component: () => import("@/views/InHouse/MobileHome.vue"),
    meta: { permissions: "HCRKAPP", title: "焊材入库", icon: "icon-ruku" },
  },
  {
    path: "/inhousetask",
    name: "inHouseTask",
    component: () => import("@/views/InHouse/TaskPage.vue"),
    meta: { title: "焊材入库-新增" },
  },
  // 出库/发放
  {
    path: "/chuku",
    name: "ChuKuHome",
    component: () => import("@/views/ChuKu/MobileHome.vue"),
    meta: {
      permissions: "chukuapp",
      title: "焊材发放",
      icon: "icon-fafang",
      bar: "物料申领",
    },
  },
  {
    path: "/chukutask",
    name: "ChuKuTask",
    component: () => import("@/views/ChuKu/TaskPage.vue"),
    meta: { title: "焊材发放-表单" },
  },
  {
    path: "/chukulog",
    name: "ChuKuLog",
    component: () => import("@/views/ChuKu/MaterialLog.vue"),
    meta: { title: "焊材发放-记录" },
  },
  // 焊材退库
  {
    path: "/tuiku",
    name: "TuiKuHome",
    component: () => import("@/views/TuiKuApplicat/MobileHome.vue"),
    meta: {
      permissions: "HCTKAPP",
      title: "焊材退库申请",
      icon: "icon-hctuiku",
      bar: "物料申领",
    },
  },
  {
    path: "/tuikutask",
    name: "TuiKuTask",
    component: () => import("@/views/TuiKuApplicat/TaskPage.vue"),
    meta: { title: "焊材退库申请-新增" },
  },
  // 报损出库
  {
    path: "/outhouse",
    name: "baosunHome",
    component: () => import("@/views/BaoSun/MobileHome.vue"),
    meta: { permissions: "baosunAPP", title: "报损出库申请", icon: "icon-baosun" },
  },
  {
    path: "/outhousetask",
    name: "baosunTask",
    component: () => import("@/views/BaoSun/TaskPage.vue"),
    meta: { title: "报损出库申请-新增" },
  },
  // 报损出库审批
  {
    path: "/outhouseapp",
    name: "baosunHomeApproval",
    component: () => import("@/views/BaoSunApproval/MobileHome.vue"),
    meta: { permissions: "baosunMenu", title: "报损出库审核", icon: "icon-baosun" },
  },
  {
    path: "/outhousetaskapp",
    name: "baosunTaskApproval",
    component: () => import("@/views/BaoSunApproval/TaskPage.vue"),
    meta: { title: "报损出库审核-详情" },
  },
  // 焊材转运
  {
    path: "/transfer",
    name: "transferHome",
    component: () => import("@/views/ZhuanYun/MobileHome.vue"),
    meta: { permissions: "transferAPP", title: "焊材转运", icon: "icon-zhuanyun" },
  },
  {
    path: "/transferapplication",
    name: "transferApplication",
    component: () => import("@/views/ZhuanYun/Application.vue"),
    meta: { title: "焊材转运-申请" },
  },
  {
    path: "/transfertask",
    name: "transferTask",
    component: () => import("@/views/ZhuanYun/TaskPage.vue"),
    meta: { title: "焊材转运-收货" },
  },
  // 退库审批
  {
    path: "/tuikuapp",
    name: "TuiKuAppHome",
    component: () => import("@/views/TuiKuApproval/MobileHome.vue"),
    meta: {
      permissions: "tuikuapp",
      title: "焊材退库",
      icon: "icon-tuikuapp",
      bar: "物料申领",
    },
  },
  {
    path: "/tuikuapptask",
    name: "TuiKuAppTask",
    component: () => import("@/views/TuiKuApproval/TaskPage.vue"),
    meta: { title: "焊材退库-表单" },
  },
  // 工具工装借用
  {
    path: "/jieyongTool",
    name: "jieyongTool",
    component: () => import("@/views/jieyongTool/MobileHome.vue"),
    meta: { title: "工具工装借用" },
  },
  {
    path: "/jieyongToolTask",
    name: "jieyongToolTask",
    component: () => import("@/views/jieyongTool/TaskPage.vue"),
    meta: {
      permissions: "jieyongTool",
      title: "工具工装借用-新增",
      icon: "icon-jieyongdan",
      bar: "物料申领",
    },
  },
  {
    path: "/jieyongToolLog",
    name: "jieyongToolLog",
    component: () => import("@/views/jieyongTool/Log.vue"),
    meta: { title: "工具工装借用-详情" },
  },
  {
    path: "/jieyongToolLog106",
    name: "jieyongToolLog106",
    component: () => import("@/views/jieyongTool106/Log.vue"),
    meta: { title: "工具工装借用106-详情" },
  },
  // 工具工装借用101
  {
    path: "/jieyongTool101",
    name: "jieyongTool101",
    component: () => import("@/views/jieyongTool101/MobileHome.vue"),
    meta: { title: "工具工装借用101" },
  },
  {
    path: "/jieyongToolTask101",
    name: "jieyongToolTask101",
    component: () => import("@/views/jieyongTool101/TaskPage.vue"),
    meta: {
      permissions: "jieyongTool101",
      title: "工具工装借用-新增",
      icon: "icon-jieyongdan",
      bar: "物料申领",
      index: 101,
    },
  },
  {
    path: "/jieyongToolLog101",
    name: "jieyongToolLog101",
    component: () => import("@/views/jieyongTool101/Log.vue"),
    meta: { title: "工具工装借用-详情" },
  },
  // 工具工装借用106
  {
    path: "/jieyongTool106",
    name: "jieyongTool106",
    component: () => import("@/views/jieyongTool106/MobileHome.vue"),
    meta: {
      permissions: "jieyongTool106",
      icon: "icon-jieyongdan",
      bar: "物料申领",
      title: "工具工装借用106",
      index: 106
    },

  },

  // 气割
  {
    path: "/qige",
    name: "qigeHome",
    component: () => import("@/views/QiGe/MobileHome.vue"),
    meta: {
      permissions: "QGAPP",
      title: "气割任务",
      icon: "icon-qige",
      bar: "生产执行",
    },
  },
  {
    path: "/qige/task",
    name: "qigeTask",
    component: () => import("@/views/QiGe/TaskPage.vue"),
    meta: { title: "气割任务报工" },
  },
  // 坡口
  {
    path: "/pokou",
    name: "pokouHome",
    component: () => import("@/views/PoKou/MobileHome.vue"),
    meta: {
      permissions: "pokouAPP",
      title: "坡口任务",
      icon: "icon-pokou",
      bar: "生产执行",
    },
  },
  {
    path: "/pokou/task",
    name: "pokouTask",
    component: () => import("@/views/PoKou/TaskPage.vue"),
    meta: { title: "坡口任务报工" },
  },
  // 抛丸
  {
    path: "/paowan",
    name: "paowanHome",
    component: () => import("@/views/PaoWan/MobileHome.vue"),
    meta: {
      permissions: "paowanAPP",
      title: "抛丸任务",
      icon: "icon-paowan",
      bar: "生产执行",
    },
  },
  {
    path: "/paowan/task",
    name: "paowanTask",
    component: () => import("@/views/PaoWan/TaskPage.vue"),
    meta: { title: "抛丸任务报工" },
  },
  // 发运
  {
    path: "/fayun",
    name: "fayunHome",
    component: () => import("@/views/FaYun/MobileHome.vue"),
    meta: {
      permissions: "fayunAPP",
      title: "发运任务",
      icon: "icon-fayun",
      bar: "生产执行",
    },
  },
  {
    path: "/fayun/task",
    name: "fayunTask",
    component: () => import("@/views/FaYun/TaskPage.vue"),
    meta: { title: "发运任务报工" },
  },
  // 备料上料
  {
    path: "/beiliao",
    name: "beiliaoHome",
    component: () => import("@/views/beiliaoFeeding/MobileHome.vue"),
    meta: {
      permissions: "beiliaoFeeding",
      title: "备料上料",
      icon: "icon-beiliaoshangliao",
      bar: "生产执行",
    },
  },
  {
    path: "/beiliao/task",
    name: "beiliaoTask",
    component: () => import("@/views/beiliaoFeeding/TaskPage.vue"),
    meta: { title: "备料上料表单" },
  },
  // 通球执行
  {
    path: "/tongqiu",
    name: "tongqiuHome",
    component: () => import("@/views/TongQiu/MobileHome.vue"),
    meta: {
      permissions: "tongqiuHome",
      title: "通球执行",
      icon: "icon-tongqiu",
      bar: "生产执行",
    },
  },
  {
    path: "/tongqiu/task",
    name: "tongqiuTask",
    component: () => import("@/views/TongQiu/TaskPage.vue"),
    meta: { title: "通球执行表单" },
  },
  // 短管摆放
  {
    path: "/duangaun",
    name: "duanguanHome",
    component: () => import("@/views/DuanGuan/Page.vue"),
    meta: {
      permissions: "duanguanHome",
      title: "短管摆放",
      icon: "icon-jianzhu-guanzi",
      bar: "生产执行",
    },
  },
  // 转码
  {
    path: "/zhuanma",
    name: "ZhuanMa",
    component: () => import("@/views/ZhuanMa/MobileHome.vue"),
    meta: { permissions: "zhuanmaMenu", icon: "icon-zhuanma", title: "转码" },
  },
  {
    path: "/fanxiu",
    name: "FanXiu",
    component: () => import("@/views/FanXiu/MobileHome.vue"),
    meta: {
      permissions: "fanxiuMenu",
      icon: "icon-fanxiutiema",
      title: "返修贴码",
    },
  },
  // 手工弯管
  {
    path: "/handwanguan",
    name: "WanGuanHome",
    component: () => import("@/views/WanGuan/MobileHome.vue"),
    meta: {
      permissions: "wanguanMenu",
      icon: "icon-shougongwanguanbaogong",
      title: "手工弯管",
    },
  },
  {
    path: "/PdfViewer",
    name: "PdfViewer",
    component: () => import("@/components/PdfViewer.vue"),
    meta: {
      title: "PDF预览",
    },
  },
  // 弯管检查
  {
    path: "/wanguantest",
    name: "wanguantestHome",
    component: () => import("@/views/WanGuanTest/MobileHome.vue"),
    meta: {
      permissions: "wanguantest",
      title: "弯管检查",
      icon: "icon-wanguanjiancha",
    },
  },
  {
    path: "/wanguandetail",
    name: "wanguantestDetail",
    component: () => import("@/views/WanGuanTest/TaskDetail.vue"),
    meta: { title: "弯管检查详情" },
  },
  // 弯管检查103
  {
    path: "/wanguantest103",
    name: "wanguantestHome103",
    component: () => import("@/views/WanGuanTest103/MobileHome.vue"),
    meta: {
      permissions: "wanguantest103",
      title: "弯管检查103",
      icon: "icon-wanguanjiancha",
      index: 103,
    },
  },
  {
    path: "/wanguantesttask103",
    name: "wanguantestTask103",
    component: () => import("@/views/WanGuanTest103/TaskForm.vue"),
    meta: {title: "弯管检查任务",},
  },
  {
    path: "/wanguandetail103",
    name: "wanguantestDetail103",
    component: () => import("@/views/WanGuanTest103/TaskDetail.vue"),
    meta: { title: "弯管检查详情" },
  },
  // 弯管检查102
  {
    path: "/wanguantest102",
    name: "wanguantestHome102",
    component: () => import("@/views/WanGuanTest102/MobileHome.vue"),
    meta: {
      permissions: "wanguantest102",
      title: "弯管检查102",
      icon: "icon-wanguanjiancha",
      index: 102,
    },
  },
  {
    path: "/wanguantesttask102",
    name: "wanguantestTask102",
    component: () => import("@/views/WanGuanTest102/TaskForm.vue"),
    meta: {title: "弯管检查任务",},
  },
  {
    path: "/wanguandetail102",
    name: "wanguantestDetail102",
    component: () => import("@/views/WanGuanTest102/TaskDetail.vue"),
    meta: { title: "弯管检查详情" },
  },
  // 壁厚检查
  {
    path: "/bihou",
    name: "BihouHome",
    component: () => import("@/views/BiHouTest/MobileHome.vue"),
    meta: {
      permissions: "bihoutest",
      title: "壁厚检查",
      icon: "icon-guanjingchaxun",
    },
  },
  {
    path: "/bihoutask",
    name: "BihouTask",
    component: () => import("@/views/BiHouTest/TaskPage.vue"),
    meta: { title: "壁厚检查-表单" },
  },
  // 壁厚检查103
  {
    path: "/bihou103",
    name: "BihouHome103",
    component: () => import("@/views/BiHouTest/MobileHome.vue"),
    meta: {
      permissions: "bihoutest_(142440)",
      title: "壁厚检查",
      icon: "icon-guanjingchaxun",
      index: 103,
    },
  },
  // 包装
  {
    path: "/baozhuang",
    name: "BaoZhuangHome",
    component: () => import("@/views/BaoZhuang/MobileHome.vue"),
    meta: { permissions: "packageMenu", title: "包装", icon: "icon-wuliaobaozhuangdan" },
  },
  {
    path: "/baozhuangtask",
    name: "BaoZhuangTask",
    component: () => import("@/views/BaoZhuang/TaskPage.vue"),
    meta: { title: "包装-表单" },
  },
  // 包装
  {
    path: "/baozhuang102",
    name: "BaoZhuang102Home",
    component: () => import("@/views/BaoZhuang102/MobileHome.vue"),
    meta: { permissions: "packageMenu102", title: "包装", icon: "icon-wuliaobaozhuangdan", index: 102, },
  },
  {
    path: "/baozhuangtask102",
    name: "BaoZhuang102Task",
    component: () => import("@/views/BaoZhuang102/TaskPage.vue"),
    meta: { title: "包装-表单" },
  },
    // 探伤
    {
      path: "/tanshang",
      name: "TanShang",
      component: () => import("@/views/TanShang/MobileHome.vue"),
      meta: {
        permissions: "FCGTSAPP",
        title: "非常规探伤",
        icon: "icon-jiancha1",
        bar: "质量管理",
      },
    },
    {
      path: "/tanshangtask",
      name: "TanShangTask",
      component: () => import("@/views/TanShang/TaskPage.vue"),
      meta: { title: "非常规探伤-新增" },
  },
    // 固定焊绩效
    {
      path: "/weldjixiao",
      name: "WeldJiXiao",
      component: () => import("@/views/JiXiaoWeld/MobileHome.vue"),
      meta: { permissions: "jixiaoAPP", icon: "icon-jixiao", title: "绩效" },
  },
  // 完工特殊检查
  {
    path: "/finalinspection",
    name: "FinalInspection",
    component: () => import("@/views/FinalInspection/MobileHome.vue"),
    meta: { permissions: "WGJC101", icon: "icon-wangong", title: "完工特殊检查" },
  },
  {
    path: "/finalinspectiond",
    name: "FinalInspectionD",
    component: () => import("@/views/FinalInspection/Detail.vue"),
    meta: {  title: "完工特殊检查-详情" },
  },
  // 转跨任务
  {
    path: "/transferwork",
    name: "transferWork",
    component: () => import("@/views/TransferHouse/TransferTaks.vue"),
    meta: { permissions: "tansferHouse", icon: "icon-zhuanyuncheguanli", title: "转跨任务" },
  },
  // 卷焊
  {
    path: "/juanhan",
    name: "juanhanHome",
    component: () => import("@/views/JuanHan/MobileHome.vue"),
    meta: {
      permissions: "JUANHANAPP",
      title: "卷焊任务",
      icon: "icon-juanhan",
      bar: "生产执行",
    },
  },
  {
    path: "/juanhan/task",
    name: "juanhanTask",
    component: () => import("@/views/JuanHan/TaskPage.vue"),
    meta: { title: "卷焊任务报工" },
  },
  {
    path: "/juanhan/detail",
    name: "juanhandetail",
    component: () => import("@/views/JuanHan/Juandetail.vue"),
    meta: { title: "卷焊任务报工" },
  },
  // 其他焊材申请
  {
    path: "/othermaterial",
    name: "othermaterial",
    component: () => import("@/views/ShenLingOther/MobileHome.vue"),
    meta: { permissions: "QTHCSLAPP", icon: "icon-shenling", title: "其他焊材申请" },
  },
  {
    path: "/othermaterialtask",
    name: "othermaterialtask",
    component: () => import("@/views/ShenLingOther/TaskPage.vue"),
    meta: { title: "其他焊材申请-新增" },
  },
  {
    path: "/chukuother",
    name: "ChuKuOther",
    component: () => import("@/views/ChuKuOther/MobileHome.vue"),
    meta: { permissions: "QTHCFFAPP", icon: "icon-fafang", title: "其他焊材发放" },
  },
  {
    path: "/chukuothertask",
    name: "ChuKuOtherTask",
    component: () => import("@/views/ChuKuOther/TaskPage.vue"),
    meta: { title: "其他焊材发放" },
  },
  // 外协外委
  {
    path: "/lxd/mobile/wxww/index.html#/OutsourcingApprove",
    redirect: { name: "404Page" },
    meta: {
      permissions: "outsourcingapproval",
      title: "外协外委审批",
      icon: "icon-waixiedingdan",
    },
  },
  /* ✨ 其他类型页面 */
  {
    path: "/user",
    name: "userPage",
    component: () => import("@/views/UserInfo/index.vue"),
    meta: { title: "用户信息" },
  },
  {
    path: "/reportrecords",
    name: "ReportRecords",
    component: () => import("@/views/UserInfo/ReportRecords.vue"),
    meta: { title: "用户报工记录", icon: "icon-jilu", bar: "报工查询" },
  },
  {
    path: "/help",
    name: "Help",
    component: () => import("@/views/UserInfo/Help.vue"),
    meta: { title: "设置" },
  },
  {
    path: "/userApprove",
    name: "userApprove",
    component: () => import("@/views/UserInfo/Approve.vue"),
    meta: { title: "审批任务" },
  },
  {
    path: "/userApproveLog",
    name: "userApproveLog",
    component: () => import("@/views/UserInfo/ApproveLog.vue"),
    meta: { title: "审批记录" },
  },
  {
    path: "/:pathMatch(.*)*",
    name: "404Page",
    component: () => import("@/views/error/404Page.vue"),
    meta: { title: "PageNotFound" },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/homeView",
    redirect: { name: "404Page" },
    meta: {
      permissions: "holecomponent",
      title: "孔组件任务",
      icon: "icon-kong",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/bendHomeView",
    redirect: { name: "404Page" },
    meta: {
      permissions: "bend1",
      title: "弯管任务",
      icon: "icon-wanguan1",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/Hardninspectiontaskmx",
    redirect: { name: "404Page" },
    meta: {
      permissions: "Hardnesstest",
      title: "硬度检查",
      icon: "icon-waikeyingdu",
      index: 102,
    },
  },
  {
    path: "/clf/mobile/index.html#/Pipebending_team_planHome",
    redirect: { name: "404Page" /* origin:"http://10.81.132.32:5200" */ },
    meta: {
      permissions: "WGBG",
      title: "弯管报工",
      icon: "icon-wanguan",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue3/index.html#/",
    redirect: { name: "404Page" },
    meta: {
      permissions: "InspectionTaskMobile",
      title: "巡检任务",
      icon: "icon-xunjian",
      bar: "质量管理",
    },
  },
  {
    path: "/hqy/mobile/vue3/index.html#/Tab104",
    redirect: { name: "404Page" },
    meta: {
      permissions: "xunjiantask104",
      title: "104巡检任务",
      icon: "icon-xunjian",
      bar: "质量管理",
      index: 104,
    },
  },
  {
    path: "/hqy/newmobile/index.html#/tiku",
    redirect: { name: "404Page" },
    meta: {
      permissions: "texthistorylist",
      title: "题库",
      icon: "icon-tiku",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/wallThickness101",
    redirect: { name: "404Page" },
    meta: {
      permissions: "wallThickness101",
      title: "壁厚101",
      icon: "icon-bihou",
      bar: "生产执行",
      index: 101,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/101hardness",
    redirect: { name: "404Page" },
    meta: {
      permissions: "101Hardapp",
      title: "硬度101",
      icon: "icon-waikeyingdu",
      bar: "生产执行",
      index: 101,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/HardnessTestTask103",
    redirect: { name: "404Page" },
    meta: {
      permissions: "Hardness103",
      title: "硬度103",
      icon: "icon-waikeyingdu",
      bar: "生产执行",
      index: 103,
    },
  },
  {
    path: "/clf/mobile/index.html/#/ZaiZhiPin",
    redirect: { name: "404Page", /*origin: "http://10.81.132.32:5200"*/ },
    meta: {
      permissions: "zaizhip",
      title: "在制品入库",
      icon: "icon-rukudan",
      bar: "库存管理",
    },
  },
  {
    path: "/yjy/mobile/index.html#/MobileHome",
    redirect: { name: "404Page" },
    meta: {
      permissions: "ZPJHZX",
      title: "装配计划",
      icon: "icon-zhuangpei",
      bar: "生产执行",
    },
  },
  {
    path: "/clf/mobile/index.html#/flawdetection_TSJC",
    redirect: { name: "404Page" },
    meta: {
      permissions: "tanshangjiancha",
      title: "探伤检查",
      icon: "icon-tanshang",
      bar: "质量管理",
    },
  },
  {
    path: "/clf/mobile/index.html/#/ProblemManagement",
    redirect: { name: "404Page" },
    meta: {
      permissions: "WTGLS",
      title: "问题管理",
      icon: "icon-renwu",
      bar: "质量管理",
    },
  },
  {
    path: "/clf/mobile/index.html#/flawdetection_TSPG",
    redirect: { name: "404Page" },
    meta: {
      permissions: "tanshangpaigong",
      title: "探伤派工",
      icon: "icon-paigong",
      bar: "质量管理",
    },
  },
  {
    path: "/clf/mobile/index.html#/Filmreviewinspection_PPJC",
    redirect: { name: "404Page" },
    meta: {
      permissions: "pingpian",
      title: "评片检查",
      icon: "icon-jiancha",
      bar: "质量管理",
    },
  },
  {
    path: "/clf/mobile/index.html#/Checkdispatch_JCPG",
    redirect: { name: "404Page" },
    meta: {
      permissions: "jianchaReport",
      title: "检查派工",
      icon: "icon-zhiliangjiancha",
      bar: "质量管理",
    },
  },
  {
    path: "/clf/mobile/index.html#/Qualitytesting_ZLJC",
    redirect: { name: "404Page" },
    meta: {
      permissions: "zhiliang",
      title: "质量检查",
      icon: "icon-zhiliangpaigong",
      bar: "质量管理",
    },
  },
  {
    path: "/clf/mobile/index.html/#/Partapplication_LJSLAdd",
    redirect: { name: "404Page" },
    meta: {
      permissions: "LJSLAPP",
      title: "零件申领",
      icon: "icon-lingjianjihua",
      bar: "物料申领",
    },
  },
  {
    path: "/clf/mobile/index.html/#/Partapplication_LJSLAdd201",
    redirect: { name: "404Page" },
    meta: {
      permissions: "LJSLS201",
      title: "零件申领201",
      icon: "icon-lingjianjihua",
      bar: "物料申领",
    },
  },
  {
    path: "/clf/mobile/index.html#/AssemblingHome",
    redirect: { name: "404Page" /* origin:"http://10.81.132.32:5200" */ },
    meta: {
      permissions: "ZPBG",
      title: "装配报工",
      icon: "icon-zhuangpeiBaogong",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/101reportHome",
    redirect: { name: "404Page" },
    meta: {
      permissions: "bigZPBG",
      title: "大工序装配",
      icon: "icon-bigzhuangpei",
      bar: "生产执行",
    },
  },
  {
    path: "/clf/mobile/index.html#/Partapplication_LJTK",
    redirect: { name: "404Page" },
    meta: {
      permissions: "LJTK",
      title: "零件退库",
      icon: "icon-lingjianBaogong",
      bar: "物料申领",
    },
  },
  {
    path: "/yjy/mobile/index.html/#/FixedWelding",
    redirect: { name: "404Page" },
    meta: {
      permissions: "GDHZX",
      title: "固定焊执行",
      icon: "icon-hanjieshebei",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/TeamHourStatistics",
    redirect: { name: "404Page" },
    meta: {
      permissions: "bzgstj",
      title: "班组工时统计",
      icon: "icon-gongshis",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/PersonHourStatisics",
    redirect: { name: "404Page" },
    meta: {
      permissions: "rygstj",
      title: "人员工时统计",
      icon: "icon-gongshi",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/GantryWeld",
    redirect: { name: "404Page" },
    meta: {
      permissions: "GantryWelding",
      title: "龙门焊",
      icon: "icon-longmen",
      bar: "生产执行",
    },
  },
  {
    path: "/clf/mobile/index.html#/BakingExecution",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HBZXmenu",
      icon: "icon-hongbei",
      title: "烘焙执行",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/HotFurnaceBatch103",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HotFurnaceBatchapp",
      icon: "icon-rechuli",
      title: "热处理炉次",
      bar: "生产执行",
      index: 103,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/HotFurnaceBatch102",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HotFurnaceBatchapp102",
      icon: "icon-rechuli",
      title: "热处理炉次",
      bar: "生产执行",
      index: 102,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/wallThickness201",
    redirect: { name: "404Page" },
    meta: {
      permissions: "wallThickness201",
      icon: "icon-bihou",
      title: "壁厚201",
      bar: "质量管理",
      index: 201,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/201hardness",
    redirect: { name: "404Page" },
    meta: {
      permissions: "201Hardapp",
      icon: "icon-waikeyingdu",
      title: "硬度201",
      bar: "质量管理",
      index: 201,
    },
  },
  {
    path: "/hqy/newmobile/index.html#/ManufacturerManage",
    redirect: { name: "404Page" },
    meta: {
      permissions: "wuliuaction1",
      icon: "icon-zhuanyun",
      title: "物流管理",
      bar: "库存管理",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/HotFurnaceBatch101",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HotFurnaceBatchapp101",
      icon: "icon-rechuli",
      title: "热处理炉次",
      bar: "生产执行",
      index: 101,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/MaterialCompensation",
    redirect: { name: "404Page" },
    meta: {
      permissions: "MaterialCompensation",
      icon: "icon-buchangqi",
      title: "材质补偿",
      bar: "生产执行",
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/HotFurnaceBatch201zl",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HotFurnaceBatch201zl",
      icon: "icon-rechuligongyicanshu",
      title: "热处理炉次装炉201",
      index: 201,
    },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/HotFurnaceBatch201zx",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HotFurnaceBatch201zx",
      icon: "icon-rechuligongxu-01",
      title: "热处理炉次执行201",
      index: 201,
    },
  },
  {
    path: "/hqy/newmobile/index.html#/BakingPlan",
    redirect: { name: "404Page" },
    meta: {
      permissions: "HbPlanapp",
      icon: "icon-hongbei",
      title: "烘焙计划",
    },
  },
  {
    path: "/hqy/newmobile/index.html#/IssueReporting",
    redirect: { name: "404Page" },
    meta: {
      permissions: "IssueReportingapp",
      icon: "icon-wentidan",
      title: "问题上报",
    },
  },
  {
    path: "/hqy/newmobile/index.html#/gyjljcTask",
    redirect: { name: "404Page" },
    meta: {
      permissions: "gyjljcTaskmobile",
      icon: "icon-xuandujilv2",
      title: "工艺纪律任务",
    },
  },
  {
    path: "/hqy/newmobile/index.html#/gyjljcTasksafe",
    redirect: { name: "404Page" },
    meta: {
      permissions: "gyjljcTaskSafemobile",
      icon: "icon-anquan-",
      title: "工艺安全任务",
    },
  },
  {
    path: "/hqy/newmobile/index.html#/PartsTransferForm",
    redirect: { name: "404Page" },
    meta: {
      permissions: "PartsTransferFormApp",
      icon: "icon-zhuanyuncheguanli",
      title: "生产执行-零件转送单",
    },
  },
  {
    path: "/hqy/newmobile/index.html#/CompQT",
    redirect: { name: "404Page" },
    meta: {
      permissions: "CompQT",
      icon: "icon-lingjianjihua",
      title: "零件齐套",
    },
  },
  {
    path: "/clf/mobile/index.html#/Dryingmachine",
    redirect: { name: "404Page" },
    meta: { permissions: "HJGL", icon: "icon-hongji", title: "烘机管理" },
  },
  {
    path: "/hqy/mobile/vue2/index.html#/GroupSmallTeam",
    redirect: { name: "404Page" },
    meta: {
      permissions: "teamgroupSmall",
      icon: "icon-xiaozuguanli",
      title: "班组小组",
    },
  },
  {
    path: "/clf/mobile/index.html#/Extension",
    redirect: { name: "404Page" },
    meta: {
      permissions: "JCZXSY",
      icon: "icon-shouya",
      title: "接长执行(手氩)",
    },
  },
  {
    path: "/clf/mobile/index.html#/Locationinventory",
    redirect: { name: "404Page" },
    meta: { permissions: "HWKC", icon: "icon-cangkukucun", title: "货位库存" },
  },  
  {
    path: "/clf/mobile/index.html#/Inventorytasks",
    redirect: { name: "404Page" },
    meta: { permissions: "PDRW", icon: "icon-pandiandan", title: "库存管理" },
  },  
  {
    path: "/clf/mobile/index.html#/Relocation",
    redirect: { name: "404Page" },
    meta: { permissions: "HCYK", icon: "icon-yiku", title: "焊材移库" },
  },
  {
    path: "/clf/mobile/index.html/#/PipecirclerepairHome",
    redirect: { name: "404Page" },
    meta: { permissions: "WGFX", icon: "icon-fanxiuguanli", title: "弯管返修" },
  },
  {
    path: "/clf/mobile/index.html/#/ZPBGdecorate",
    redirect: { name: "404Page" },
    meta: { permissions: "ZPBGZDZX", icon: "icon-zhuangdian", title: "装配报工(装点)" },
  },
  {
    path: "/clf/mobile/index.html/#/ZPBGweld",
    redirect: { name: "404Page" },
    meta: { permissions: "ZPBGHJZX", icon: "icon-hanjie-dianzi", title: "装配报工(焊接)" },
  },
  {
    path: "/clf/mobile/index.html/#/Heat_treatment_approval",
    redirect: { name: "404Page" },
    meta: { permissions: "102RCLSP", icon: "icon-rechuli1", title: "102热处理审批", index: 102, },
  },
  {
    path: "/clf/mobile/index.html/#/Heat_treatment_approval101",
    redirect: { name: "404Page" },
    meta: { permissions: "101RCLSP", icon: "icon-rechuli1", title: "101热处理审批", index: 101, },
  },
  {
    path: "/clf/mobile/index.html/#/Heat_treatment_approval103",
    redirect: { name: "404Page" },
    meta: { permissions: "RCLSP103", icon: "icon-rechuli1", title: "103热处理审批", index: 103, },
  },
  {
    path: "/clf/mobile/index.html/#/Heat_treatment_approval201",
    redirect: { name: "404Page" },
    meta: { permissions: "RCLSP201", icon: "icon-rechuli1", title: "201热处理审批", index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/Water_pressure_approval101",
    redirect: { name: "404Page" },
    meta: { permissions: "101SYSP", icon: "icon-shuiya1", title: "101水压审批", index: 101, },
  },
  {
    path: "/clf/mobile/index.html/#/Water_pressure_approval",
    redirect: { name: "404Page" },
    meta: { permissions: "102SYSP", icon: "icon-shuiya1", title: "102水压审批", index: 102, },
  },
  {
    path: "/clf/mobile/index.html/#/Water_pressure_approval103",
    redirect: { name: "404Page" },
    meta: { permissions: "SYSP103", icon: "icon-shuiya1", title: "102水压审批", index: 103, },
  },
  {
    path: "/clf/mobile/index.html/#/Water_pressure_approval201",
    redirect: { name: "404Page" },
    meta: { permissions: "SYSP201", icon: "icon-shuiya1", title: "201水压审批", index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/line_inspection",
    redirect: { name: "404Page" },
    meta: { permissions: "102HXJC", icon: "icon-huaxianjiancha", title: "划线检查", index: 102, },
  },
  {
    path: "/clf/mobile/index.html/#/Mechanical_Properties",
    redirect: { name: "404Page" },
    meta: { permissions: "102JXXNSY", icon: "icon-jixieshiyan", title: "机械性能试验" },
  },
  {
    path: "/clf/mobile/index.html/#/Ball_Passing_Execution",
    redirect: { name: "404Page" },
    meta: { permissions: "TQZXBG", icon: "icon-tongqiu", title: "通球报工" },
  },
  {
    path: "/clf/mobile/index.html/#/Painting_inspection101",
    redirect: { name: "404Page" },
    meta: { permissions: "tzjc101", icon: "icon-tuzhuang", title: "101涂装检查",  index: 101, },
  },
  {
    path: "/clf/mobile/index.html/#/Painting_inspection",
    redirect: { name: "404Page" },
    meta: { permissions: "tzjc", icon: "icon-tuzhuang", title: "102涂装检查", index: 102, },
  },
  {
    path: "/clf/mobile/index.html/#/Painting_inspection103",
    redirect: { name: "404Page" },
    meta: { permissions: "tzjc103", icon: "icon-tuzhuang", title: "103涂装检查", index: 103, },
  },
  {
    path: "/clf/mobile/index.html/#/Qualitytesting_ZLJC103",
    redirect: { name: "404Page" },
    meta: { permissions: "ZLJC103", icon: "icon-zhiliangpaigong", title: "103质量检查" ,index: 103,},
  },
  {
    path: "/clf/mobile/index.html/#/Qualityinspection_execution",
    redirect: { name: "404Page" },
    meta: { permissions: "ZJZX104s", icon: "icon-zhiliangpaigong", title: "104质检执行", index: 104, },
  },
  {
    path: "/clf/mobile/index.html/#/Task_assignment",
    redirect: { name: "404Page" },
    meta: { permissions: "RWPGS104", icon: "icon-renwupaigong2", title: "104任务派工", index: 104, },
  },
  {
    path: "/clf/mobile/index.html/#/Machine_execution",
    redirect: { name: "404Page" },
    meta: { permissions: "JJZX106", icon: "icon-jixieshiyan", title: "106机加执行", index: 106, },
  },
  {
    path: "/clf/mobile/index.html/#/Inspection_Report",
    redirect: { name: "404Page" },
    meta: { permissions: "RWWGBJ104", icon: "icon-jiancha", title: "104完工报检", index: 104, },
  },
  {
    path: "/clf/mobile/index.html/#/Task_report",
    redirect: { name: "404Page" },
    meta: { permissions: "RWBG104", icon: "icon-renwu", title: "104任务报工", index: 104, },
  },
  {
    path: "/clf/mobile/index.html/#/Material_preparation_execution",
    redirect: { name: "404Page" },
    meta: { permissions: "BLZX106", icon: "icon-beiliaoshangliao", title: "106备料执行", index: 106, },
  },
  {
    path: "/clf/mobile/index.html/#/Assembly_execution",
    redirect: { name: "404Page" },
    meta: { permissions: "ZPZX106", icon: "icon-zhuangpeiBaogong", title: "106装配执行", index: 106, },
  },
  {
    path: "/clf/mobile/index.html/#/LGreportingworkhours",
    redirect: { name: "404Page" },
    meta: { permissions: "LGBG104", icon: "icon-linggong", title: "领工报工", index: 104, },
  },
  {
    path: "/clf/mobile/index.html/#/Welding_material_loading",
    redirect: { name: "404Page" },
    meta: { permissions: "HCSL102", icon: "icon-shangliao", title: "102焊材上料", index: 102, },
  },
  {
    path: "/clf/mobile/index.html/#/CNCcutting_board",
    redirect: { name: "404Page" },
    meta: { permissions: "SCQBBG", icon: "icon-shukongjichuang", title: "数控切板报工", },
  },
  {
    path: "/clf/mobile/index.html/#/material_receiving",
    redirect: { name: "404Page" },
    meta: { permissions: "SL103", icon: "icon-shouliao", title: "103收料", index: 103, },
  },
  {
    path: "/clf/mobile/index.html/#/ZJZX201",
    redirect: { name: "404Page" },
    meta: { permissions: "ZJJC201", icon: "icon-zhiliangpaigong", title: "201质检执行",index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/Task_assignment201",
    redirect: { name: "404Page" },
    meta: { permissions: "RWPGS201", icon: "icon-renwupaigong2", title: "201任务派工",index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/Task_report201",
    redirect: { name: "404Page" },
    meta: { permissions: "RWBGS201", icon: "icon-renwu", title: "201任务报工",index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/Inspection_Report201",
    redirect: { name: "404Page" },
    meta: { permissions: "WGBJS201", icon: "icon-jiancha", title: "201完工报检",index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/LGreportingworkhours201",
    redirect: { name: "404Page" },
    meta: { permissions: "LGBG201", icon: "icon-linggong", title: "201领工报工",index: 201, },
  },
  {
    path: "/clf/mobile/index.html/#/Qualityinspection_execution106",
    redirect: { name: "404Page" },
    meta: { permissions: "ZJZX106", icon: "icon-zhiliangpaigong", title: "106质检执行",index: 106, },
  },
  {
    path: "/clf/mobile/index.html/#/Inspection_Report106",
    redirect: { name: "404Page" },
    meta: { permissions: "mobileWGBJ106", icon: "icon-jiancha", title: "106完工报检",index: 106, },
  },
  {
    path: "/clf/mobile/index.html/#/bevelloading",
    redirect: { name: "404Page" },
    meta: { permissions: "PKSL103", icon: "icon-pokou", title: "坡口上料" },
  },
  {
    path: "/webroot/decision/view/report?viewlet=104%252FSC%252F104%25E5%25B7%25A5%25E8%2589%25BA%25E6%25B5%2581%25E8%25BD%25AC%25E5%258D%25A1%25E6%2590%259C%25E7%25B4%25A2.cpt&ref_t=design&ref_c=d1bfbe1c-fec3-40fd-a829-d898c59023e5",
    redirect: { name: "404Page" , origin:"http://10.81.132.31:8080"  },
    meta: {
      permissions: "104GZLZK",
      title: "104工艺流转卡",
      icon: "icon-gylzk",
      bar: "生产执行",
    },
  },
  {
    path: "/webroot/decision/view/form?viewlet=104%252F%25E4%25BA%258C%25E7%25BA%25A7%25E5%25BA%2593%252F103%25E7%2584%258A%25E6%259D%2590%25E5%25BA%2593%25E7%2583%2598%25E7%25AE%25B1%25E7%259C%258B%25E6%259D%25BF1.frm&ref_t=design&ref_c=66fb5dda-7e9f-4dad-a867-be3793978f63",
    redirect: { name: "404Page" , origin:"http://10.81.132.31:8080"  },
    meta: {
      permissions: "103HBKB",
      title: "103焊材库烘箱看板",
      icon: "icon-hongbei",
      bar: "生产执行",
    },
  },
  // 扫码识物
  {
    path: "/qrinfo",
    name: "QRInfo",
    component: () => import("@/views/QRCodeInfo/MobileHome.vue"),
    meta: { permissions: "qrinfoAPP", icon: "icon-diancishibie", title: "扫码识物" },
  },
  {
    path: "/qrinfo103",
    name: "QRInfo103",
    component: () => import("@/views/QRCodeInfo103/MobileHome.vue"),
    meta: { permissions: "qrinfoAPP103", icon: "icon-diancishibie", title: "扫码识物103" },
  },
  {
    path: "/hancaima",
    name: "HancaiMa",
    component: () => import("@/views/HancaiMa/MobileHome.vue"),
    meta: { permissions: "hancaimaAPP", icon: "icon-diancishibie", title: "焊材扫码" },
  },
];
export const router = createRouter({
  history: createWebHashHistory(),
  routes: routesMobile /* 需要App.vue中的高度设置js */,
});
export default router;
