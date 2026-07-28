import { createRouter, createWebHashHistory } from "vue-router";
export const routes = [

 
];
export const routesMobile = [
  {
    path: "/",
    name: "menu",
    component: () => import("@/views/menu.vue"),
  },
   {
    path: "/ZJZX201",
    show:true,
    name: "ZJZX201",
    component: () => import("@/views/201/Qualityinspection_execution/Home.vue"),
    props:{title:'201质检执行'} 
  },
    {
    path: "/Form_record201",
    name: "Form_record201",
    component: () => import("@/views/201/Qualityinspection_execution/Form_record.vue"),
    props:{title:'表单记录'} 
  },
  {
    path: "/Qualityinspection_execution201",
    name: "Qualityinspection_execution201",
    component: () => import("@/views/201/Qualityinspection_execution/Qualityinspection_execution201.vue"),
    props:{title:'质检执行'} 
  },
  // 201任务派工
  {
    path: "/Task_assignment201",
    show:true,
    name: "Task_assignment201",
    component: () => import("@/views/201/Task_assignment/Home.vue"),
    props:{title:'201任务派工'} 
  },
  {
    path: "/Workreportrecordpg201",
    name: "Workreportrecordpg201",
    component: () => import("@/views/201/Task_assignment/Workreportrecordpg.vue"),
    props:{title:'报工记录'} 
  },
  // 201领工报工
  {
    path: "/LGreportingworkhours201",
    show:true,
    name: "LGreportingworkhours201",
    component: () => import("@/views/201/LGreportingworkhours/Home.vue"),
    props:{title:'201领工报工'} 
  },
   // 201完工报检 
  {
    path: "/Inspection_Report201",
    show:true,
    name: "Inspection_Report201",
    component: () => import("@/views/201/Inspection_Report/Home.vue"),
    props:{title:'201完工报检'} 
  },
    {
    path: "/Inspection_Report106",
    show:true,
    name: "Inspection_Report106",
    component: () => import("@/views/106/Inspection_Report/Home.vue"),
    props:{title:'106完工报检'} 
  },
  // 201任务报工
  {
    path: "/Task_report201",
    show:true,
    name: "Task_report201",
    component: () => import("@/views/201/Task_report/Home.vue"),
    props:{title:'201任务报工'} 
  },
  {
    path: "/Workreportrecord201",
    name: "Workreportrecord201",
    component: () => import("@/views/201/Task_report/Workreportrecord.vue"),
    props:{title:'201任务报工记录'} 
  },
  {
    path: "/Report_work_execution201",
    name: "Report_work_execution201",
    component: () => import("@/views/201/Task_report/Report_work_execution.vue"),
    props:{title:'104任务报工执行'} 
  },
    {
    path: "/Expressionfilling201",
    name: "Expressionfilling201",
    component: () => import("@/views/201/Task_report/Expressionfilling.vue"),
    props:{title:'表单填写'} 
  },
 {
    path: "/Formfilling104",
    show:true,
    name: "Formfilling104",
    component: () => import("@/views/104/Formfilling/Home.vue"),
    props:{title:'104表单填写'} 
  },
  // 104任务派工
  {
    path: "/Task_assignment",
    show:true,
    name: "Task_assignment",
    component: () => import("@/views/104/Task_assignment/Home.vue"),
    props:{title:'104任务派工'} 
  },
  {
    path: "/Workreportrecordpg",
    name: "Workreportrecordpg",
    component: () => import("@/views/104/Task_assignment/Workreportrecordpg.vue"),
    props:{title:'报工记录'} 
  },
  // 106数控切板报工
  {
    path: "/CNCcutting_board",
    show:true,
    name: "CNCcutting_board",
    component: () => import("@/views/106/CNCcutting_board/Home.vue"),
    props:{title:'106数控切板报工'} 
  },
  {
    path: "/CNCcutting_board_detail",
    name: "CNCcutting_board_detail",
    component: () => import("@/views/106/CNCcutting_board/CNCcutting_board_detail.vue"),
    props:{title:'106数控切板报工'} 
  },
  // 106装配执行
  {
    path: "/Assembly_execution",
    show:true,
    name: "Assembly_execution",
    component: () => import("@/views/106/Assembly_execution/Home.vue"),
    props:{title:'106装配执行'} 
  },
  {
    path: "/Assemblygx",
    name: "Assemblygx",
    component: () => import("@/views/106/Assembly_execution/Assemblygx.vue"),
    props:{title:'工序列表'} 
  },
  {
    path: "/Assembly_detail",
    name: "Assembly_detail",
    component: () => import("@/views/106/Assembly_execution/Assembly_detail.vue"),
    props:{title:'106装配执行'} 
  },
    {
    path: "/zpExpressionFormfilling",
    name: "zpExpressionFormfilling",
    component: () => import("@/views/106/Assembly_execution/ExpressionFormfilling.vue"),
    props:{title:'106装配执行-表单填写'} 
  },
  // 104完工报检 
  {
    path: "/Inspection_Report",
    show:true,
    name: "Inspection_Report",
    component: () => import("@/views/104/Inspection_Report/Home.vue"),
    props:{title:'104完工报检'} 
  },
  // 104质检执行
  {
    path: "/Qualityinspection_execution",
    show:true,
    name: "Qualityinspection_execution",
    component: () => import("@/views/104/Qualityinspection_execution/Home.vue"),
    props:{title:'104质检执行'} 
  },
  // 106质检执行
    {
    path: "/Qualityinspection_execution106",
    show:true,
    name: "Qualityinspection_execution106",
    component: () => import("@/views/106/Qualityinspection_execution106/Home.vue"),
    props:{title:'106质检执行'} 
  },
  {
    path: "/Form_record",
    name: "Form_record",
    component: () => import("@/views/104/Qualityinspection_execution/Form_record.vue"),
    props:{title:'表单记录'} 
  },
  {
    path: "/Qualityinspection_execution104",
    name: "Qualityinspection_execution104",
    component: () => import("@/views/104/Qualityinspection_execution/Qualityinspection_execution104.vue"),
    props:{title:'质检执行'} 
  },
   {
    path: "/Qualityinspection_executiondetail106",
    name: "Qualityinspection_executiondetail106",
    component: () => import("@/views/106/Qualityinspection_execution106/Qualityinspection_execution106.vue"),
    props:{title:'质检执行'} 
  },
// 104任务报工
  {
    path: "/Task_report",
    show:true,
    name: "Task_report",
    component: () => import("@/views/104/Task_report/Home.vue"),
    props:{title:'104任务报工'} 
  },
  {
    path: "/Workreportrecord",
    name: "Workreportrecord",
    component: () => import("@/views/104/Task_report/Workreportrecord.vue"),
    props:{title:'104任务报工记录'} 
  },
  {
    path: "/Report_work_execution",
    name: "Report_work_execution",
    component: () => import("@/views/104/Task_report/Report_work_execution.vue"),
    props:{title:'104任务报工执行'} 
  },
    {
    path: "/Expressionfilling",
    name: "Expressionfilling",
    component: () => import("@/views/104/Task_report/Expressionfilling.vue"),
    props:{title:'表单填写'} 
  },
    // 103坡口上料
  {
    path: "/bevelloading",
    show:true,
    name: "bevelloading",
    component: () => import("@/views/103/bevelloading/Home.vue"),
    props:{title:'103坡口上料'} 
  },
    {
    path: "/loadingfeeding",
    name: "loadingfeeding",
    component: () => import("@/views/103/bevelloading/loadingfeeding.vue"),
    props:{title:'103坡口上料'} 
  },
  // 103收料
  {
    path: "/material_receiving",
    show:true,
    name: "material_receiving",
    component: () => import("@/views/103/material_receiving/Home.vue"),
    props:{title:'103收料'} 
  },
// 104领工报工
  {
    path: "/LGreportingworkhours",
    show:true,
    name: "LGreportingworkhours",
    component: () => import("@/views/104/LGreportingworkhours/Home.vue"),
    props:{title:'104领工报工'} 
  },

     // 106机加执行
     {
      path: "/Machine_execution",
      show:true,
      name: "Machine_execution",
      component: () => import("@/views/106/Machine_execution/Home.vue"),
      props:{title:'106机加执行'} 
    },
    {
      path: "/partListjj",
      name: "partListjj",
      component: () => import("@/views/106/Machine_execution/partListjj.vue"),
      props:{title:'零件列表'} 
    },
    {
      path: "/production_processesjj",
      name: "production_processesjj",
      component: () => import("@/views/106/Machine_execution/production_processesjj.vue"),
      props:{title:'工序列表'} 
    },
    {
      path: "/executejj",
      name: "executejj",
      component: () => import("@/views/106/Machine_execution/executejj.vue"),
      props:{title:'机加执行'} 
    },
   // 106备料执行
   {
    path: "/Material_preparation_execution",
    show:true,
    name: "Material_preparation_execution",
    component: () => import("@/views/106/Material_preparation_execution/Home.vue"),
    props:{title:'106备料执行'} 
  },
  {
    path: "/partList",
    name: "partList",
    component: () => import("@/views/106/Material_preparation_execution/partList.vue"),
    props:{title:'零件列表'} 
  },
  {
    path: "/production_processes",
    name: "production_processes",
    component: () => import("@/views/106/Material_preparation_execution/production_processes.vue"),
    props:{title:'工序列表'} 
  },
  {
    path: "/execute",
    name: "execute",
    component: () => import("@/views/106/Material_preparation_execution/execute.vue"),
    props:{title:'备料执行'} 
  },
  // 101涂装检查
  {
    path: "/Painting_inspection101",
    show:true,
    name: "Painting_inspection101",
    component: () => import("@/views/101/Painting_inspection101/Home.vue"),
    props:{title:'101涂装检查'} 
  },
  {
    path: "/Painting_inspection_detail101",
    name: "Painting_inspection_detail101",
    component: () => import("@/views/101/Painting_inspection101/Painting_inspection_detail101.vue"),
    props:{title:'101涂装检查'} 
  },

  // 102涂装检查
  {
    path: "/Painting_inspection",
    show:true,
    name: "Painting_inspection",
    component: () => import("@/views/102/Painting_inspection/Home.vue"),
    props:{title:'102涂装检查'} 
  },
  {
    path: "/Painting_inspection_detail",
    name: "Painting_inspection_detail",
    component: () => import("@/views/102/Painting_inspection/Painting_inspection_detail.vue"),
    props:{title:'102涂装检查'} 
  },
  // 103涂装检查
  {
    path: "/Painting_inspection103",
    show:true,
    name: "Painting_inspection103",
    component: () => import("@/views/103/Painting_inspection103/Home.vue"),
    props:{title:'103涂装检查'} 
  },
  {
    path: "/Painting_inspection_detail103",
    name: "Painting_inspection_detail103",
    component: () => import("@/views/103/Painting_inspection103/Painting_inspection_detail103.vue"),
    props:{title:'103涂装检查'} 
  },
     // 通球执行
     {
      path: "/Ball_Passing_Execution",
      show:true,
      name: "Ball_Passing_Execution",
      component: () => import("@/views/General/Ball_Passing_Execution/Home.vue"),
      props:{title:'通球执行报工'} 
    },
    {
      path: "/Ball_Passing_Executiondetail",
      name: "Ball_Passing_Executiondetail",
      component: () => import("@/views/General/Ball_Passing_Execution/Ball_Passing_Executiondetail.vue"),
      props:{title:'通球执行报工'} 
    },
     // pdf
  {
    path: "/pdf",
    show:true,
    name: "pdf",
    component: () => import("@/views/pdf/Home.vue"),
    props:{title:'PDF预览'} 
  },
  // 探伤检查
  {
    path: "/flawdetection_TSJC",
    show:true,
    name: "flawdetection_TSJC",
    component: () => import("@/views/General/flawdetection_TSJC/Home.vue"),
    props:{title:'探伤检查'} 
  },
  {
    path: "/TSJClist",
    name: "TSJClist",
    component: () => import("@/views/General/flawdetection_TSJC/list.vue"),
    props:{title:'探伤检查'} 
  },
  {
    path: "/TSPGlistdetail",
    name: "TSPGlistdetail",
    component: () => import("@/views/General/flawdetection_TSJC/detail.vue"),
    props:{title:'探伤检查'} 
  },
    // 探伤派工
    {
      path: "/flawdetection_TSPG",
      show:true,
      name: "flawdetection_TSPG",
      component: () => import("@/views/General/flawdetection_TSPG/Home.vue"),
      props:{title:'探伤派工'} 
    },
    {
      path: "/TSPGlist",
      name: "TSPGlist",
      component: () => import("@/views/General/flawdetection_TSPG/list.vue"),
      props:{title:'探伤派工'} 
    },
    {
      path: "/TSPGlistdetail",
      name: "TSPGlistdetail",
      component: () => import("@/views/General/flawdetection_TSPG/detail.vue"),
      props:{title:'探伤派工'} 
    },
   // 评片检查
   {
    path: "/Filmreviewinspection_PPJC",
    show:true,
    name: "Filmreviewinspection_PPJC",
    component: () => import("@/views/General/Filmreviewinspection_PPJC/PPJC_Home.vue"),
    props:{title:'评片检查'} 
  },
  {
    path: "/PPJC_detail",
    name: "PPJC_detail",
    component: () => import("@/views/General/Filmreviewinspection_PPJC/PPJC_detail.vue"),
    props:{title:'评片检查'} 
  },
    // 检查派工
    {
      path: "/Checkdispatch_JCPG",
      show:true,
      name: "Checkdispatch_JCPG",
      component: () => import("@/views/General/Checkdispatch_JCPG/Checkdispatch_JCPG.vue"),
      props:{title:'检查派工'} 
    },
    {
      path: "/Checkdispatch_JCPGdetail",
      name: "Checkdispatch_JCPGdetail",
      component: () => import("@/views/General/Checkdispatch_JCPG/Checkdispatch_JCPGdetail.vue"),
      props:{title:'检查派工'} 
    },
      // 质量检查103
  {
    path: "/Qualitytesting_ZLJC103",
    show:true,
    name: "Qualitytesting_ZLJC103",
    component: () => import("@/views/103/Qualitytesting_ZLJC103/Home.vue"),
    props:{title:'103质量检查'} 
  },
  {
    path: "/Qualitytesting_ZLJCdetail103",
    name: "Qualitytesting_ZLJCdetail103",
    component: () => import("@/views/103/Qualitytesting_ZLJC103/Qualitytesting_ZLJCdetail103.vue"),
    props:{title:'103质量检查'} 
  },
  // 质量检查
  {
    path: "/Qualitytesting_ZLJC",
    show:true,
    name: "Qualitytesting_ZLJC",
    component: () => import("@/views/General/Qualitytesting_ZLJC/Qualitytesting_ZLJC.vue"),
    props:{title:'质量检查'} 
  },
  {
    path: "/Qualitytesting_ZLJCdetail",
    name: "Qualitytesting_ZLJCdetail",
    component: () => import("@/views/General/Qualitytesting_ZLJC/Qualitytesting_ZLJCdetail.vue"),
    props:{title:'质检执行'} 
  },
{
    path: "/Welding_material_loading",
    name: "Welding_material_loading",//主页菜单
    show:true,
    component: () => import("@/views/General/Welding_material_loading/Home.vue"),
    props:{title:'焊材上料'} 
  },
 // 102划线检查
 {
  path: "/line_inspection",
  show:true,
  name: "line_inspection",
  component: () => import("@/views/102/line_inspection/Home.vue"),
  props:{title:'102划线检查'} 
},
{
  path: "/line_inspectiondetail",
  name: "line_inspectiondetail",
  component: () => import("@/views/102/line_inspection/line_inspectiondetail.vue"),
  props:{title:'102划线检查'} 
},
// 102机械性能试验
{
  path: "/Mechanical_Properties",
  show:true,
  name: "Mechanical_Properties",
  component: () => import("@/views/102/Mechanical_Properties/Home.vue"),
  props:{title:'102机械性能试验'} 
},
{
  path: "/Mechanical_Propertiesdetail",
  name: "Mechanical_Propertiesdetail",
  component: () => import("@/views/102/Mechanical_Properties/Mechanical_Propertiesdetail.vue"),
  props:{title:'102机械性能试验'} 
},

    // 102热处理审批
    {
      path: "/Heat_treatment_approval",
      show:true,
      name: "Heat_treatment_approval",
      component: () => import("@/views/102/Heat_treatment_approval/Home.vue"),
      props:{title:'102热处理审批'} 
    },
    {
      path: "/Heat_treatment_detail",
      name: "Heat_treatment_detail",
      component: () => import("@/views/102/Heat_treatment_approval/Heat_treatment_detail.vue"),
      props:{title:'102热处理审批'} 
    },
    // 103热处理审批
     {
      path: "/Heat_treatment_approval103",
      show:true,
      name: "Heat_treatment_approval103",
      component: () => import("@/views/103/Heat_treatment_approval103/Home.vue"),
      props:{title:'103热处理审批'} 
    },
    {
      path: "/Heat_treatment_detail103",
      name: "Heat_treatment_detail103",
      component: () => import("@/views/103/Heat_treatment_approval103/Heat_treatment_detail103.vue"),
      props:{title:'103热处理审批'} 
    },
     // 101热处理审批
     {
      path: "/Heat_treatment_approval101",
      show:true,
      name: "Heat_treatment_approval101",
      component: () => import("@/views/101/Heat_treatment_approval101/Home.vue"),
      props:{title:'101热处理审批'} 
    },
    {
      path: "/Heat_treatment_detail101",
      name: "Heat_treatment_detail101",
      component: () => import("@/views/101/Heat_treatment_approval101/Heat_treatment_detail101.vue"),
      props:{title:'101热处理审批'} 
    },
     // 201热处理审批
     {
      path: "/Heat_treatment_approval201",
      show:true,
      name: "Heat_treatment_approval201",
      component: () => import("@/views/201/Heat_treatment_approval201/Home.vue"),
      props:{title:'201热处理审批'} 
    },
    {
      path: "/Heat_treatment_detail201",
      name: "Heat_treatment_detail201",
      component: () => import("@/views/201/Heat_treatment_approval201/Heat_treatment_detail201.vue"),
      props:{title:'201热处理审批'} 
    },
    // 103水压审批
            {
              path: "/Water_pressure_approval103",
              show:true,
              name: "Water_pressure_approval103",
              component: () => import("@/views/103/Water_pressure_approval103/Home.vue"),
              props:{title:'103水压审批'} 
            },
            {
              path: "/Water_pressure_detail103",
              name: "Water_pressure_detail103",
              component: () => import("@/views/103/Water_pressure_approval103/Water_pressure_detail103.vue"),
              props:{title:'103水压审批'} 
            },
       // 102水压审批
       {
        path: "/Water_pressure_approval",
        show:true,
        name: "Water_pressure_approval",
        component: () => import("@/views/102/Water_pressure_approval/Home.vue"),
        props:{title:'102水压审批'} 
      },
      {
        path: "/Water_pressure_detail",
        name: "Water_pressure_detail",
        component: () => import("@/views/102/Water_pressure_approval/Water_pressure_detail.vue"),
        props:{title:'102水压审批'} 
      },

            // 101水压审批
            {
              path: "/Water_pressure_approval101",
              show:true,
              name: "Water_pressure_approval101",
              component: () => import("@/views/101/Water_pressure_approval101/Home.vue"),
              props:{title:'101水压审批'} 
            },
            {
              path: "/Water_pressure_detail101",
              name: "Water_pressure_detail101",
              component: () => import("@/views/101/Water_pressure_approval101/Water_pressure_detail101.vue"),
              props:{title:'101水压审批'} 
            },
               // 201水压审批
            {
              path: "/Water_pressure_approval201",
              show:true,
              name: "Water_pressure_approval201",
              component: () => import("@/views/201/Water_pressure_approval201/Home.vue"),
              props:{title:'201水压审批'} 
            },
            {
              path: "/Water_pressure_detail201",
              name: "Water_pressure_detail201",
              component: () => import("@/views/201/Water_pressure_approval201/Water_pressure_detail201.vue"),
              props:{title:'201水压审批'} 
            },
            // 103问题管理
             {
              path: "/ProblemManagement",
              show:true,
              name: "ProblemManagement",
              component: () => import("@/views/103/ProblemManagement/Home.vue"),
              props:{title:'问题管理'} 
            },
             {
              path: "/AddProblemManagement",
              show:false,
              name: "AddProblemManagement",
              component: () => import("@/views/103/ProblemManagement/AddProblemManagement.vue"),
              props:{title:'问题管理'} 
            },
    // 零件退库
    {
      path: "/Partapplication_LJTK",
      show:true,
      name: "Partapplication_LJTK",
      component: () => import("@/views/General/Partapplication_LJTK/Partapplication_LJSLindex.vue"),
      props:{title:'零件退库'} 
    },
    {
      path: "/Partapplication_LJSLdetail",
      name: "Partapplication_LJSLdetail",
      component: () => import("@/views/General/Partapplication_LJTK/Partapplication_LJSLdetail.vue"),
      props:{title:'零件退库详情'} 
    },
  // 零件申领 
    {
      path: "/Partapplication_LJSL201",
      name: "Partapplication_LJSL201",
      
      component: () => import("@/views/201/Partapplication_LJSL201/Partapplication_LJSLlist.vue"),
      props:{title:'201零件申领'} 
    },
    {
      path: "/Partapplication_LJSLdetail201",
    
      name: "Partapplication_LJSLdetail201",
      component: () => import("@/views/201/Partapplication_LJSL201/Partapplication_LJSLdetail.vue"),
      props:{title:'201零件申领'}   
    },
        {
          path: "/Partapplication_LJSLAdd201",
          show:true,
          name: "Partapplication_LJSLAdd201",
          component: () => import("@/views/201/Partapplication_LJSL201/Partapplication_LJSLAdd.vue"),
          props:{title:'201零件申领'} 
        },
  // 零件申领 
    {
      path: "/Partapplication_LJSL",
      name: "Partapplication_LJSL",
      
      component: () => import("@/views/General/Partapplication_LJSL/Partapplication_LJSLlist.vue"),
      props:{title:'零件申领'} 
    },
    {
      path: "/Partapplication_LJSLdetail",
    
      name: "Partapplication_LJSLdetail",
      component: () => import("@/views/General/Partapplication_LJSL/Partapplication_LJSLdetail.vue"),
      props:{title:'零件申领'} 
    },
        {
          path: "/Partapplication_LJSLAdd",
          show:true,
          name: "Partapplication_LJSLAdd",
            component: () => import("@/views/General/Partapplication_LJSL/Partapplication_LJSLAdd.vue"),
          props:{title:'零件申领'} 
        },
  // 弯管报工
  {
    path: "/Pipebending_team_planHome",
    name: "Pipebending_team_planHome",//主页菜单
    show:true,
    component: () => import("@/views/General/Pipebending_team_plan/Home.vue"),
    props:{title:'弯管报工'} 
  },
  {
    path: "/Pipebending_team_planList",
    name: "Pipebending_team_planList", //列表页面
    component: () => import("@/views/General/Pipebending_team_plan/List.vue"),
    props:{title:'弯管报工'} 
  },
    {
    path: "/Pipebending_team_planList",
    name: "Pipebending_team_planList", //列表页面
    component: () => import("@/views/General/Pipebending_team_plan/List.vue"),
    props:{title:'弯管报工'} 
  },
    {
    path: "/Reporting_for_work",
    name: "Reporting_for_work", //列表页面
    component: () => import("@/views/General/Pipebending_team_plan/Reporting_for_work.vue"),
    props:{title:'弯管报工'} 
  },
  {
    path: "/bentpipe_bubao",
    name: "bentpipe_bubao", //列表页面
    component: () => import("@/views/General/Pipebending_team_plan/bentpipe_bubao.vue"),
    props:{title:'弯管补报'} 
  },
  {
    path: "/Workreportrecords",
    name: "Workreportrecords", //列表页面
    component: () => import("@/views/General/Pipebending_team_plan/Workreportrecords.vue"),
    props:{title:'弯管报工记录'} 
  },
  // 装配报工
  {
    path: "/AssemblingHome",
    name: "AssemblingHome",
    show:true,
    component: () => import("@/views/General/Assembling/index.vue"),
    props:{title:'装配报工'} 
  },
  {
    path: "/Assembling_detail",
    name: "Assembling_detail",
    component: () => import("@/views/General/Assembling/Assembling_detail.vue"),
    props:{title:'装配报工执行'} 
  },  {
    path: "/Workreport_records",
    name: "Workreport_records",
    component: () => import("@/views/General/Assembling/Workreport_records.vue"),
    props:{title:'报工记录'} 
  },
   // 在制品入库
   {
    path: "/ZaiZhiPin",
    name: "ZaiZhiPin",
    show:true,
    component: () => import("@/views/General/ZaiZhiPin/Home.vue"),
    props:{title:'在制品入库'} 
  },
  {
    path: "/ZaiZhiPinTack",
    name: "ZaiZhiPinTack",
    component: () => import("@/views/General/ZaiZhiPin/ZaiZhiPinTack.vue"),
    props:{title:'在制品打捆'} 
  },
  {
    path: "/ZaiZhiPinHistory",
    name: "ZaiZhiPinHistory",
    component: () => import("@/views/General/ZaiZhiPin/ZaiZhiPinHistory.vue"),
    meta: { title: "历史标签记录" },
  },
  {
    path: "/ZaiZhiPinHistoryTack",
    name: "ZaiZhiPinHistoryTack",
    component: () => import("@/views/General/ZaiZhiPin/ZaiZhiPinHistoryTack.vue"),
    meta: { title: "补打详情" },
  },
   // 装配报工-装点
   {
    path: "/ZPBGdecorate",
    name: "ZPBGdecorate",
    show:true,
    component: () => import("@/views/General/ZPBGdecorate/index.vue"),
    props:{title:'装配报工-装点'} 
  },
  {
    path: "/ZPBGdecorate_detail",
    name: "ZPBGdecorate_detail",
    component: () => import("@/views/General/ZPBGdecorate/ZPBGdecorate_detail.vue"),
    props:{title:'装配报工-装点'} 
  },  {
    path: "/ZPBGdecorate_records",
    name: "ZPBGdecorate_records",
    component: () => import("@/views/General/ZPBGdecorate/ZPBGdecorate_records.vue"),
    props:{title:'报工记录'} 
  },
  // 装配报工-焊接
  {
    path: "/ZPBGweld",
    name: "ZPBGweld",
    show:true,
    component: () => import("@/views/General/ZPBGweld/index.vue"),
    props:{title:'装配报工-焊接'} 
  },
  {
    path: "/ZPBGweld_detail",
    name: "ZPBGweld_detail",
    component: () => import("@/views/General/ZPBGweld/ZPBGweld_detail.vue"),
    props:{title:'装配报工-焊接执行'} 
  },  {
    path: "/ZPBGweld_records",
    name: "ZPBGweld_records",
    component: () => import("@/views/General/ZPBGweld/ZPBGweld_records.vue"),
    props:{title:'报工记录'} 
  },
    // 烘焙执行
    {
      path: "/BakingExecution",
      show:true,
      name: "BakingExecution",
      component: () => import("@/views/General/BakingExecution/index.vue"),
      props:{title:'烘焙执行'} 
    },
    {
      path: "/BakingExecution_detail",
      name: "BakingExecution_detail",
      component: () => import("@/views/General/BakingExecution/BakingExecution_detail.vue"),
      props:{title:'烘焙明细'} 
    },
    {
      path: "/BakingView",
      name: "BakingView",
      component: () => import("@/views/General/BakingExecution/BakingView.vue"),
      props:{title:'烘焙查看'} 
    },
    {
      path: "/NewBaking",
      name: "NewBaking",
      component: () => import("@/views/General/BakingExecution/NewBaking.vue"),
      props:{title:'新建烘焙'} 
    },
    //烘机管理
    {
      path: "/Dryingmachine",
      name: "Dryingmachine",
      show:true,
      component: () => import("@/views/General/Dryingmachine/Home.vue"),
      props:{title:'烘机管理'} 
    },
    {
      path: "/Dryingmachine",
      name: "Dryingmachinedetail",
      component: () => import("@/views/General/Dryingmachine/detail.vue"),
      props:{title:'烘机管理'} 
    },
    // 接长执行(手氩102)
    {
      path: "/Extension",
      name: "Extension",
      show:true,
      component: () => import("@/views/102/Extension/Home.vue"),
      props:{title:'接长执行(手氩102)'} 
    },
    {
      path: "/Extensiondetail",
      name: "Extensiondetail",
      component: () => import("@/views/102/Extension/detail.vue"),
      props:{title:'接长执行(手氩102)-报工'} 
    },
  // 管圈返修
  {
    path: "/PipecirclerepairHome",
    name: "PipecirclerepairHome",
    show:true,
    component: () => import("@/views/General/Pipecirclerepair/Home.vue"),
    props:{title:'管圈返修'} 
  },
  {
    path: "/Pipecirclerepairdetail",
    name: "Pipecirclerepairdetail",
    component: () => import("@/views/General/Pipecirclerepair/Pipecirclerepair_detail.vue"),
    props:{title:'返修详情'} 
  },
   // 货位库存
   {
    path: "/Locationinventory",
    name: "Locationinventory",
    show:true,
    component: () => import("@/views/General/Locationinventory/Home.vue"),
    props:{title:'货位库存'} 
  },
    // 盘点任务
    {
      path: "/Inventorytasks",
      name: "Inventorytasks",
      show:true,
      component: () => import("@/views/General/Inventorytasks/Home.vue"),
      props:{title:'盘点任务'} 
    },
 // 焊材移库
 {
  path: "/Relocation",
  name: "Relocation",
  show:true,
  component: () => import("@/views/General/Relocation/Home.vue"),
  props:{title:'焊材移库'} 
},
  //查看大工序，卡片点入第一层跳转
  {
    path: "/MajorProcesses",
    name: "MajorProcesses",//主页
    component: () => import("@/views/General/AssemblyTasks/MajorProcesses.vue"),
  },
  //报工任务第二层跳转
  {
    path: "/JobTasks",
    name: "JobTasks",//主页
    component: () => import("@/views/General/AssemblyTasks/JobTasks.vue"),
  },
  //零件明细查看明细
  {
    path: "/PartsDetails",
    name: "PartsDetails",//主页
    component: () => import("@/views/General/AssemblyTasks/PartsDetails.vue"),
  },
  {
    path: "/tab",
    name: "Tab",
    component: () => import("@/views/mobile/Tab.vue"),
  },
  {
    path: "/user",
    name: "userSelect",
    component: () => import("@/views/mobile/User.vue"),
  },
  {
    path: "/qrcode",
    name: "QRcode",
    component: () => import("@/views/mobile/QRcode.vue"),
  },
  {
    path: "/readme",
    name: "Readme",
    component: () => import("@/views/mobile/readme.vue"),
  },
];
export const router = createRouter({
  history: createWebHashHistory(),
  // routes: routes,
  routes: routesMobile /* 需要App.vue中的高度设置js */,
});
export default router;
