package com.yuejun.springboot.fgmjk.layoutApprove;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.PfPageReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


/**
 *
 *  排料审批功能
 *
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class LayoutApproveController {
    @Autowired
    private LayoutApproveServiceImpl layoutApproveServiceImpl;

    /**
     * 查询排料记录主表
     */
    @PostMapping("/LayoutApprove/findLayoutRecords/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findLayoutRecords(@RequestBody LayoutApprove layoutApprove, @PathVariable("limitlength") Integer limitlength, @PathVariable("startpage") Integer startpage){
        return layoutApproveServiceImpl.findLayoutRecords(layoutApprove,limitlength,startpage);
    }


    /**
     * 查询切法(表头)
     */
    @PostMapping("/LayoutApprove/findQfTableHeard")
    @ResponseBody
    AjaxResult findQfTableHeard(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.findQfTableHeard(layoutApprove);
    }


    /**
     * 查询切法(数据)
     */
    @PostMapping("/LayoutApprove/findQfTableData/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findQfTableData(@RequestBody LayoutApprove layoutApprove, @PathVariable("limitlength") Integer limitlength,@PathVariable("startpage") Integer startpage){
        return layoutApproveServiceImpl.findQfTableData(layoutApprove,limitlength,startpage);
    }


    /**
     * 查询原材料信息
     */
    @PostMapping("/LayoutApprove/findRawMaterialData")
    @ResponseBody
    AjaxResult findRawMaterialData(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.findRawMaterialData(layoutApprove);
    }


    /**
     * 切法保存；
     * 新增
     */
    @PostMapping("/LayoutApprove/saveQfData")
    @ResponseBody
    AjaxResult saveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb){
        return layoutApproveServiceImpl.saveQfData(dgMomptMomLljwlglpljgqfb);
    }

    /**
     * 修改
     * 查询切法明细
     */
    @PostMapping("/LayoutApprove/findQfDetailData")
    @ResponseBody
    AjaxResult findQfDetailData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb){
        return layoutApproveServiceImpl.findQfDetailData(dgMomptMomLljwlglpljgqfb);
    }


    /**
     * 切法；
     * 修改校验
     */
    @PostMapping("/LayoutApprove/editQfCheckData")
    @ResponseBody
    AjaxResult editQfCheckData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb){
        return layoutApproveServiceImpl.editQfCheckData(dgMomptMomLljwlglpljgqfb);
    }


    /**
     * 切法；
     * 修改保存
     */
    @PostMapping("/LayoutApprove/editSaveQfData")
    @ResponseBody
    AjaxResult editSaveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb){
        return layoutApproveServiceImpl.editSaveQfData(dgMomptMomLljwlglpljgqfb);
    }


    /**
     * 切法；
     * 删除
     */
    @PostMapping("/LayoutApprove/deleteQfData")
    @ResponseBody
    AjaxResult deleteQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb){
        return layoutApproveServiceImpl.deleteQfData(dgMomptMomLljwlglpljgqfb);
    }


    /**
     * 拼法；
     * 查询工号;
     */
    @PostMapping("/LayoutApprove/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.queryJobNumber(layoutApprove);
    }


    /**
     * 拼法；
     * 查询部件号;
     */
    @PostMapping("/LayoutApprove/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.queryPartNumber(layoutApprove);
    }

    /**
     * 拼法；
     * 查询零件号;
     */
    @PostMapping("/LayoutApprove/queryComponentNumber")
    @ResponseBody
    AjaxResult queryComponentNumber(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.queryComponentNumber(layoutApprove);
    }

    /**
     * 拼法；
     * 查询下料长度;
     */
    @PostMapping("/LayoutApprove/queryComponentXlLength")
    @ResponseBody
    AjaxResult queryComponentXlLength(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.queryComponentXlLength(layoutApprove);
    }


    /**
     * 拼法
     * 查询原材料信息
     */
    @PostMapping("/LayoutApprove/findPfRawMaterialData")
    @ResponseBody
    AjaxResult findPfRawMaterialData(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.findPfRawMaterialData(layoutApprove);
    }


    /**
     * 拼法
     * 查询原材料信息(材质/规格)
     */
    @PostMapping("/LayoutApprove/findPfRawMaterialCzGg")
    @ResponseBody
    AjaxResult findPfRawMaterialCzGg(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.findPfRawMaterialCzGg(layoutApprove);
    }


    /**
     * 拼法
     * 新增保存
     */
    @PostMapping("/LayoutApprove/insertSavePfData")
    @ResponseBody
    AjaxResult insertSavePfData(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb){
        return layoutApproveServiceImpl.insertSavePfData(dgMomPtLxwlglljpfb);
    }


    /**
     * 下发生产订单
     */
    @PostMapping("/LayoutApprove/generateProductionOrder")
    @ResponseBody
    AjaxResult generateProductionOrder(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.generateProductionOrder(layoutApprove);
    }

    /**
     * 查询拼法表头
     * @return
     */
    @PostMapping("/LayoutApprove/getHeadFiled")
    @ResponseBody
    AjaxResult getHeadFiled(@RequestBody PfPageReq pageReq){
        return layoutApproveServiceImpl.getHeadFiled(pageReq);
    }

    /**
     * 分页查询拼法数据
     */
    @PostMapping("/LayoutApprove/pageSearchPFDetail")
    @ResponseBody
    AjaxResult pageSearchPFDetail(@RequestBody PfPageReq pageReq){
        return layoutApproveServiceImpl.pageSearchPFDetail(pageReq);
    }


    /**
     * 拼法修改操作；
     * 查询拼法主表和明细表；
     */
    @PostMapping("/LayoutApprove/findPfZbAndMxb")
    @ResponseBody
    AjaxResult findPfZbAndMxb(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb){
        return layoutApproveServiceImpl.findPfZbAndMxb(dgMomPtLxwlglljpfb);
    }



    /**
     * 拼法
     * 修改保存
     */
    @PostMapping("/LayoutApprove/editSavePfData")
    @ResponseBody
    AjaxResult editSavePfData(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb){
        return layoutApproveServiceImpl.editSavePfData(dgMomPtLxwlglljpfb);
    }


    /**
     * 排料审批通过
     */
    @PostMapping("/LayoutApprove/layoutApprovePass")
    @ResponseBody
    AjaxResult layoutApprovePass(@RequestBody LayoutApprove layoutApprove){
        return layoutApproveServiceImpl.layoutApprovePass(layoutApprove);
    }

    /**
     * 拼法批量删除;
     * 注意：
     * 拼法删除后，落料单零件还原
     * 所用零件做库存释放；
     */
    @PostMapping("/LayoutApprove/pfDelete")
    @ResponseBody
    AjaxResult pfDelete(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb){
        return layoutApproveServiceImpl.pfDelete(dgMomPtLxwlglljpfb);
    }



    /**
     * 根据部件id,查询部件计划信息
     */
    @PostMapping("/LayoutApprove/findPartPlanList")
    @ResponseBody
    AjaxResult findPartPlanList(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb){
        return layoutApproveServiceImpl.findPartPlanList(dgMomPtLxwlglljpfb);
    }






}
