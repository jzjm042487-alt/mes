package com.yuejun.springboot.fgmjk.PLGl106;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Api(tags = "106备料计划页面相关接口【注意：所有字段统一小写】")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class PLGlController {
    @Autowired
    private PLGlService pLGlService;

    /**
     * 备料计划查询，
     * 条件：
     * 1.含有数控工序的备料计划
     * 2.没有做完排产的备料计划
     */
    @ApiOperation(value = "备料计划查询【注意：所有字段统一小写】")
    @PostMapping("/PLGl/queryBlPlanList/{typeBS}/{startpage}/{limitlength}")
    @ResponseBody
    AjaxResult<List<Dgmomptdgmomglljjsczxblb106>> queryBlPlanList(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106,
                                                                  @PathVariable("typeBS") Integer typeBS,
                                                                  @PathVariable("limitlength") Integer limitlength,
                                                                  @PathVariable("startpage") Integer startpage) {
        return pLGlService.queryBlPlanList(dgmomptdgmomglljjsczxblb106,typeBS,limitlength,startpage);
    }

    /**
     * 构建本次排版明细
     * mombcplqty : 原材料数量
     */
    @ApiOperation(value = "构建本次排版明细【注意：所有字段统一小写】")
    @PostMapping("/PLGl/buildPbList/{yclsl}")
    @ResponseBody
    AjaxResult<List<Dgmomptdgmomglljjsczxblb106>> buildPbList(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106, @PathVariable("yclsl") Integer yclsl) {
        return pLGlService.buildPbList(dgmomptdgmomglljjsczxblb106, yclsl);
    }

    /**
     * 保存排料记录
     */
    @ApiOperation(value = "保存排料记录【注意：所有字段统一小写】")
    @PostMapping("/PLGl/savePlJlInfoList")
    @ResponseBody
    AjaxResult savePlJlInfoList(@RequestBody List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106ListL) {
        return pLGlService.savePlJlInfoList(dgmomptdgmomglljjsczxblb106ListL);
    }


    /**
     * 查询采用分体排料方式未排完的数据
     */
    @ApiOperation(value = "查询采用分体排料方式未排完的数据【注意：所有字段统一小写】")
    @PostMapping("/PLGl/findPlJlMx")
    @ResponseBody
    AjaxResult<List<Dgmomptdgmomglfgmpljlmxb>> findPlJlMx(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
        return pLGlService.findPlJlMx(dgmomptdgmomglljjsczxblb106);
    }


    /**
     * 二次排料保存
     * 分体排料未排完的数据继续；
     */

    @ApiOperation(value = "二次排料保存，分体排料未排完的数据继续【注意：所有字段统一小写】")
    @PostMapping("/PLGl/updatePlJlMx")
    @ResponseBody
    AjaxResult updatePlJlMx(@RequestBody List<Dgmomptdgmomglfgmpljlmxb> dgmomptdgmomglfgmpljlmxbList) {
        return pLGlService.updatePlJlMx(dgmomptdgmomglfgmpljlmxbList);
    }


    /**
     * 排料操作日志查询
     */
    @ApiOperation(value = "排料操作日志查询【注意：所有字段统一小写；momby2是否切割(0否1是)；切割时间范围用momby31起始、momby32结束(yyyy-MM-dd)】")
    @PostMapping("/PLGl/queryPlanList/{startpage}/{limitlength}")
    @ResponseBody
    AjaxResult<List<Dgmomptdgmomglfgmpljlb>> queryPlanList(@RequestBody Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb,
                                                           @PathVariable("limitlength") Integer limitlength,
                                                           @PathVariable("startpage") Integer startpage) {
        return pLGlService.queryPlanList(dgmomptdgmomglfgmpljlb, limitlength, startpage);
    }


    /**
     * 查询排料操作的备料计划明细
     */
    @ApiOperation(value = "查询排料操作的备料计划明细【注意：所有字段统一小写】")
    @PostMapping("/PLGl/queryPlCzMxList")
    @ResponseBody
    AjaxResult<List<Dgmomptdgmomglfgmpljlzb>> queryPlCzMxList(@RequestBody Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb) {
        return pLGlService.queryPlCzMxList(dgmomptdgmomglfgmpljlb);
    }


    /**
     * 106备料计划批量撤回
     */

    @ApiOperation(value = "106备料计划批量撤回【注意：所有字段统一小写】")
    @PostMapping("/PLGl/chPlanList")
    @ResponseBody
    AjaxResult chPlanList(@RequestBody Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb) {
        return pLGlService.chPlanList(dgmomptdgmomglfgmpljlb);
    }



    /**
     * 本次排版文件是否重复
     */

    @ApiOperation(value = "本次排版文件是否重复【注意：所有字段统一小写】")
    @PostMapping("/PLGl/wjmcCFJC/{wjmc}")
    @ResponseBody
    AjaxResult wjmcCFJC(@PathVariable("wjmc") String wjmc) {
        return pLGlService.wjmcCFJC(wjmc);
    }





    /**
     *
     * 保存106排料结果（父子孙三层结构）
     *
     *
     */
    @ApiOperation(value = "保存106排料结果-父子孙结构【注意：所有字段统一小写】")
    @PostMapping("/PLGl/savePlJlInfoNew")
    @ResponseBody
    AjaxResult savePlJlInfoNew(@RequestBody SavePlJlRequest request) {
        return pLGlService.savePlJlInfoNew(request);
    }





    /**
     * 同步备料计划数据到下料软件中间表
     * 将DGMOMPTDGMOMGLLJJSCZXBLB106表中未同步的数据（MOMBY8不为'1'）同步到WorkOrder中间表
     */
    @ApiOperation(value = "同步备料计划数据到下料软件中间表【注意：所有字段统一小写】")
    @PostMapping("/PLGl/syncBlPlanToXS")
    @ResponseBody
    AjaxResult syncBlPlanToXS(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
        return pLGlService.syncBlPlanToXS(dgmomptdgmomglljjsczxblb106);
    }












//    /**
//     *
//     * 构建
//     * 本次排版明细
//     *
//     */
//    @PostMapping("/PLGl/buildPbList/{pbcs}")
//    @ResponseBody
//    AjaxResult buildPbList(@RequestBody List<DgMomComponentOrderPlus> dgMomComponentOrderPlusList,
//                           @PathVariable("pbcs") String pbcs){
//        return pLGlService.buildPbList(dgMomComponentOrderPlusList,pbcs);
//    }


//    /**
//     *
//     * 本次排版文件是否重复
//     *
//     */
//    @PostMapping("/PLGl/wjmcCFJC/{wjmc}")
//    @ResponseBody
//    AjaxResult wjmcCFJC(@PathVariable("wjmc") String wjmc){
//        return pLGlService.wjmcCFJC(wjmc);
//    }


//    /**
//     * 部件计划查询
//     * 条件：
//     * 1.做了备料计划的，2.含有数控工序的；
//     *
//     */
//    @PostMapping("/PLGl/queryPartList/{startpage}/{limitlength}")
//    @ResponseBody
//    AjaxResult queryPartList(@RequestBody PLGlBean pLGlBean,
//                             @PathVariable("limitlength") Integer limitlength,
//                             @PathVariable("startpage") Integer startpage){
//        return pLGlService.queryPartList(pLGlBean,limitlength,startpage);
//    }


//    /**
//     * 生产订单查询
//     * 条件：
//     * 1.根据部件计划的ID查询，2.含有数控工序的零件
//     *
//     */
//    @PostMapping("/PLGl/queryScOrderList")
//    @ResponseBody
//    AjaxResult queryScOrderList(@RequestBody DgMomComponentOrderPlus dgMomComponentOrderPlus){
//        return pLGlService.queryScOrderList(dgMomComponentOrderPlus);
//    }


}
