package com.yuejun.dgwebservice;

import com.alibaba.fastjson2.JSONObject;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.domain.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class DataController1234 {

    @Autowired
    private MaterialInfoService materialInfoService;
    @Autowired
    private MaterialInventoryService materialInventoryService;
    @Autowired
    private IssueMaterialDetailService issueMaterialDetailService;
    @Autowired
    private BatchInventoryStatementService batchInventoryStatementServie;
    @Autowired
    private DataSetService datasetservice;
    @Autowired
    private MomOrganizationService momorganizationservice;
    @Autowired
    private MomPersonalInformationService momPersonalInformationService;
    @Autowired
    private MomPersonnelOrganizationalService momPersonnelOrganizationalService;
    @Autowired
    private ComponentListJkService componentListJkService;
    @Autowired
    private FileSummaryJkService fileSummaryJkService;
    @Autowired
    private RouteFlowJKService routeFlowJKService;
    @Autowired
    private DgMomFgmComponentTempService dgMomFgmComponentTempService;
    @Autowired
    private DgMomFgmFileSummaryService dgMomFgmFileSummaryService;
    @Autowired
    private DgMomFgmFileSummaryTempService dgMomFgmFileSummaryTempService;
    @Autowired
    private DgMomFgmProceFlowCardTempService dgMomFgmProceFlowCardTempService;
    @Autowired
    private DgMomFgmBzComponentService dgMomFgmBzComponentService;
    @Autowired
    private DgMomFgmBomService dgMomFgmBomService;
    @Autowired
    private DgMomFgmProcessRouteService dgMomFgmProcessRouteService;
    @Autowired
    private DgMomFgmWeldMaterialService dgMomFgmWeldMaterialService;
    @Autowired
    private DgMomFgmPartWeldInfoService dgMomFgmPartWeldInfoService;
    @Autowired
    private DgMomFgmWeldMainService dgMomFgmWeldMainService;
    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;
    @Autowired
    private DgMomYjyLineManagementService dgMomYjyLineManagementService;
    @Autowired
    private DgMomPipeProcessTempService dgMomPipeProcessTempService;
    @Autowired
    private DgMomPipeProcessCardService dgMomPipeProcessCardService;
    @Autowired
    private DgMomSymxtsjsbtzService dgMomSymxtsjsbtzService;
    @Autowired
    private DgMomYjySchedulingPlanService dgMomYjySchedulingPlanService;
    @Autowired
    private MomMaterialCheckCodingService momMaterialCheckCodingService;
    @Autowired
    private DgMomLgPartPlanService dgMomLgPartPlanService;
    @Autowired
    private DgMomGlclfscglService dgMomGlclfscglService;
    @Autowired
    private ComponentListService componentListServiceTemp;

    @Autowired
    private DgMomFgmProcessFlowCardService dgMomFgmProcessFlowCardService;
    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;




    /**
     * 同步工艺文件汇总
     */
    @PostMapping(value = "/getFileSummary")
    @CrossOrigin
    public synchronized JSONObject getFileSummary() {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【公用】从接口表中抽取文件汇总数据【101,102,103,104】开始======================" + new Date());
            fileSummaryJkService.extractFileSummary();
            System.out.println("==================【公用】从接口表中抽取文件汇总数据【101,102,103,104】结束======================" + new Date());
            System.out.println("==================【公用】文件汇总临时表转正式表【101,102,103,104】开始======================" + new Date());
            dgMomFgmFileSummaryTempService.tempFileSummaryToFileSummary();
            System.out.println("==================【公用】文件汇总临时表转正式表【101,102,103,104】结束======================" + new Date());

        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


    /**
     * 同步工艺流程卡
     */
    @PostMapping(value = "/getRouteFlowCard/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject getRouteFlowCard(@PathVariable("drawing") String drawing,
                                                    @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【公用】抽取工艺流程卡数据【101,102,103,104】开始======================" + new Date());
            routeFlowJKService.extractRouteFlow(drawing);
            System.out.println("==================【公用】抽取工艺流程卡数据【101,102,103,104】结束======================" + new Date());

            System.out.println("==================【公用】工艺流程卡临时表转正式表【101,102,103,104】开始======================" + new Date());
            dgMomFgmProceFlowCardTempService.tempRouteFlowToRouteFlow(drawing);
            System.out.println("==================【公用】工艺流程卡临时表转正式表【101,102,103,104】结束======================" + new Date());

        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


    /**
     * 同步管子工艺流程卡
     */
    @PostMapping(value = "/getPipeRouteFlowCard/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject getPipeRouteFlowCard(@PathVariable("drawing") String drawing,
                                                        @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【公用】管子工艺流程卡转正式表【101,102,103,104】开始======================" + new Date());
            dgMomPipeProcessTempService.toPipeProcessTempToPipeProcess(drawing);
            System.out.println("==================【公用】管子工艺流程卡转正式表【101,102,103,104】结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }






    /**
     * 查询部件图号；
     * @param
     * @return
     */
    @PostMapping(value = "/findPartDrawing/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject findPartDrawing(@PathVariable("drawing") String drawing,
                                      @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        List<ComponentListJk> listJkList = new ArrayList<>();
        try {
            //查询CAPP接口表
            List<ComponentListJk> listJkList1 = componentListJkService.findPartDrawing(cj, drawing);
            //查询一体化平台接口表
            List<ComponentListJk> listJkList2 = dgMomFgmPLMljqdService.findPartDrawing(cj, drawing);
            if(listJkList1 != null && listJkList1.size() > 0){
                listJkList.addAll(listJkList1);
            }
            if(listJkList2 != null && listJkList2.size() > 0){
                listJkList.addAll(listJkList2);
            }
            jsonobject.put("data", listJkList);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


    /**
     * 将接口收到的零件清单，同步到零件清单临时表中；
     * 零件清单接口表转零件清单临时表
     * @param
     * @return
     */
    @PostMapping(value = "/zhComponentListCapp/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject zhComponentListCapp(@PathVariable("drawing") String drawing,
                                          @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【" + cj + "】将接口收到的零件清单，同步到零件清单临时表中开始======================" + new Date());
            componentListJkService.extractComponentListDCJ(cj, drawing);
            System.out.println("==================【" + cj + "】将接口收到的零件清单，同步到零件清单临时表中结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


    /**
     * 零件清单临时表转正式表
     */
    @PostMapping(value = "/zhTempComponentListToComponentList/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject zhTempComponentListToComponentList(@PathVariable("drawing") String drawing,
                                                         @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【" + cj + "】零件清单临时表转正式表[中途1.处理油包管;2.补充零件长，宽，材质等;3.转标准物料]开始======================" + new Date());
            if (cj.contains("101")) {
                System.out.println("==================【" + cj + "】重构零件清单[油包管]开始======================" + new Date());
                //长管含油包管(临时表)
                dgMomFgmComponentTempService.tempComponentListToComponentList111(drawing);
                //短管含油包管(临时表)
                dgMomFgmComponentTempService.tempComponentListToComponentList222(drawing);
                System.out.println("==================【" + cj + "】重构零件清单[油包管]结束======================" + new Date());
                //把UDA2C和SEQNO互换一下;
                //查询长管油包管，短管油包管；更新数据;
                dgMomFgmComponentTempService.updateComponentTempSQ();
            }
            //零件清单临时表转正式表及103车间业务，处理无图问题
            //零件清单正式数据,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
            dgMomFgmComponentTempService.tempComponentListToComponentList103(cj, drawing);
            //零件清单转标准产品（物料表）
            dgMomFgmBzComponentService.componentListToBzComponentList(cj, drawing);
            //获取没有重构的零件清单,把SEQNO字段赋值给UDA2C字段
            dgMomFgmComponentService.zHComponentListWCG(cj);
            //外协外委
            wxww();
            System.out.println("==================【" + cj + "】零件清单临时表转正式表[中途1.处理油包管;2.补充零件长，宽，材质等;3.转标准物料]结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }

    //外协外委
    public void wxww() {
        System.out.println("==================外协外委处理开始======================" + new Date());
        System.out.println("==================外协外委处理开始======================" + new Date());
        dgMomFgmComponentService.findAllComponentList();
        System.out.println("==================外协外委处理结束======================" + new Date());
        System.out.println("==================外协外委处理结束======================" + new Date());
    }


    /**
     * 零件清单转Bom表
     * @param
     * @return
     */
    @PostMapping(value = "/componentListToBom/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject componentListToBom(@PathVariable("drawing") String drawing,
                                         @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【101A】零件清单转BOM表开始======================" + new Date());
            System.out.println("==================【101A】零件清单转BOM表开始======================" + new Date());
            dgMomFgmBomService.componentListToBom(cj, drawing);
            toUpdateBomType(cj, drawing);
            System.out.println("==================【101A】零件清单转BOM表结束======================" + new Date());
            System.out.println("==================【101A】零件清单转BOM表结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }

    /**
     * 更新零件类型；
     * 零件类型
     * 0:自制件
     * 1:借用件
     * 2:标准件
     */
    public void toUpdateBomType(String cj, String drawing) {
        dgMomFgmBomService.toUpdateBomType(cj, drawing);
    }


    /**
     * 根据Bom,生成工艺路线主表
     */
    @PostMapping(value = "/toGenerateProcessRoute/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject toGenerateProcessRoute(@PathVariable("drawing") String drawing,
                                             @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【" + cj + "】根据BOM,生成工艺路线主表开始======================" + new Date());
            dgMomFgmProcessRouteService.toGenerateProcessRoute(cj, drawing);
            System.out.println("==================【" + cj + "】根据BOM,生成工艺路线主表结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


    /**
     * 查找文件号；
     * * 0:自制件
     * * 1:借用件
     * * 2:标准件
     */
    @PostMapping(value = "/toFindMomFileNumbers/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject toFindMomFileNumbers(@PathVariable("drawing") String drawing,
                                           @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("====================【公用】查找文件号 1.普通零件的【自制件，借用件，标准件】 2.特殊零件【管子】开始======================" + new Date());
            dgMomFgmBomService.toFindMomFileNumbers(drawing);
            System.out.println("====================【公用】查找文件号 1.普通零件的【自制件，借用件，标准件】 2.特殊零件【管子】结束======================" + new Date());
            //102管屏文件号获取；
            if (cj.contains("102")) {
                System.out.println("================102管屏文件号获取===================");
                dgMomFgmBomService.toMomFindMomFileNumbersGP(cj, drawing);
                System.out.println("================102管屏文件号获取===================");
            }
            if (cj.contains("102") || cj.contains("103")) {
                dgMomFgmBomService.toMomFindMomFileNumbers103(cj);
            }
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }

    /**
     * 生成工艺路线明细
     */
    @PostMapping(value = "/toGenerateProcessRouteMX/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject toGenerateProcessRouteMX(@PathVariable("drawing") String drawing,
                                               @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【公用】生成工艺路线明细表【" + cj + "】开始======================" + new Date());
            //String ssbjguid = "{92E03D59-D399-4946-A98A-A0303BD08E48}";
            String ssbjguid = null;
            dgMomFgmProcessRouteService.toGenerateProcessRouteMX(ssbjguid, drawing);
            if (cj.contains("103")) {
                dgMomFgmProcessRouteService.toGenerateProcessRouteMX103(ssbjguid, drawing);//103专用
            }
            System.out.println("==================【公用】生成工艺路线明细表【" + cj + "】结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }





//    /**
//     * 一体化平台物料信息同步
//     */
//    @PostMapping(value = "/PLMtoGenerateWl/{drawing}/{cj}")
//    @CrossOrigin
//    public synchronized JSONObject PLMtoGenerateWl(@PathVariable("drawing") String drawing,
//                                                            @PathVariable("cj") String cj) {
//        JSONObject jsonobject = new JSONObject();
//        jsonobject.put("info", "操作成功!");
//        jsonobject.put("code", 200);
//        try {
//            System.out.println("==================【公用】一体化平台物料信息同步【" + cj + "】开始======================" + new Date());
//            dgMomFgmBzComponentService.wlToBzComponentList(cj, drawing);
//            System.out.println("==================【公用】一体化平台物料信息同步【" + cj + "】结束======================" + new Date());
//        } catch (Exception e) {
//            e.printStackTrace();
//            jsonobject.put("info", "操作失败!");
//            jsonobject.put("code", 500);
//        }
//        return jsonobject;
//    }



    /**
     * 一体化平台零件清单信息同步
     */
    @PostMapping(value = "/PLMtoGenerateLjqd/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject PLMtoGenerateLjqd(@PathVariable("drawing") String drawing,
                                                   @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【公用】一体化平台零件清单同步【" + cj + "】开始======================" + new Date());
            componentListServiceTemp.PLMtoGenerateLjqd(cj, drawing);
            System.out.println("==================【公用】一体化平台零件清单同步【" + cj + "】结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }



    /**
     * 一体化平台工艺路线信息同步
     */
    @PostMapping(value = "/PLMtoGenerateGYLX/{drawing}/{cj}")
    @CrossOrigin
    public synchronized JSONObject PLMtoGenerateGYLX(@PathVariable("drawing") String drawing,
                                                     @PathVariable("cj") String cj) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【公用】一体化平台工艺路线同步【" + cj + "】开始======================" + new Date());
            dgMomFgmProcessFlowCardService.PLMtoGenerateGYLX(cj, drawing);
            System.out.println("==================【公用】一体化平台工艺路线同步【" + cj + "】结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }



    /**
     * 工时处理;
     */
    @PostMapping(value = "/gscl/{drawing}")
    @CrossOrigin
    public synchronized JSONObject gscl(@PathVariable("drawing") String drawing) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================101工时特殊处理开始======================" + new Date());
            //capp
            dgMomFgmProcessRouteService.clGs1("101",drawing);
            //plm
            dgMomFgmProcessRouteService.clGs2("101",drawing);
            System.out.println("==================101工时特殊处理结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }






    /**
     *
     *               零件清单
     *               工艺路线
     * --------------齐套--------------
     *
     */
    @PostMapping(value = "/ljqdAndzlqt/{drawing}")
    @CrossOrigin
    public synchronized JSONObject ljqdAndzlqt(@PathVariable("drawing") String drawing) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            System.out.println("==================【零件清单,工艺路线齐套】处理开始======================" + new Date());
            //零件清单已解析
            dgMomFgmComponentService.findScglDataAndUpdateMaterialParseStatus(drawing);
            //工艺路线已解析
            dgMomFgmComponentService.findScglDataAndUpdateMaterialParseStatus222(drawing);
            System.out.println("==================【零件清单,工艺路线齐套】处理结束======================" + new Date());
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }








}
