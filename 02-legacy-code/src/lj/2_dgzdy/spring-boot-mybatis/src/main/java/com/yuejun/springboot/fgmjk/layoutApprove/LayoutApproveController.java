package com.yuejun.springboot.fgmjk.layoutApprove;


import com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

/**
 *
 *  排料审批功能
 *
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mompl")
public class LayoutApproveController {
    @Autowired
    private LayoutApproveServiceImpl layoutApproveServiceImpl;

    /**
     * 查询排料记录主表
     */
    @PostMapping("/LayoutApprove/findLayoutRecords")
    @ResponseBody
    AjaxResult findLayoutRecords(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.findLayoutRecords(layoutApprove,request);
    }


    /**
     * 查询切法(表头)
     */
    @PostMapping("/LayoutApprove/findQfTableHeard")
    @ResponseBody
    AjaxResult findQfTableHeard(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.findQfTableHeard(layoutApprove,request);
    }


    /**
     * 查询切法(数据)
     */
    @PostMapping("/LayoutApprove/findQfTableData")
    @ResponseBody
    AjaxResult findQfTableData(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.findQfTableData(layoutApprove,request);
    }


    /**
     * 查询原材料信息
     */
    @PostMapping("/LayoutApprove/findRawMaterialData")
    @ResponseBody
    AjaxResult findRawMaterialData(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.findRawMaterialData(layoutApprove,request);
    }


    /**
     * 切法保存；
     * 新增
     */
    @PostMapping("/LayoutApprove/saveQfData")
    @ResponseBody
    AjaxResult saveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request){
        return layoutApproveServiceImpl.saveQfData(dgMomptMomLljwlglpljgqfb,request);
    }

    /**
     * 修改
     * 查询切法明细
     */
    @PostMapping("/LayoutApprove/findQfDetailData")
    @ResponseBody
    AjaxResult findQfDetailData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request){
        return layoutApproveServiceImpl.findQfDetailData(dgMomptMomLljwlglpljgqfb,request);
    }


    /**
     * 切法；
     * 修改校验
     */
    @PostMapping("/LayoutApprove/editQfCheckData")
    @ResponseBody
    AjaxResult editQfCheckData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request){
        return layoutApproveServiceImpl.editQfCheckData(dgMomptMomLljwlglpljgqfb,request);
    }


    /**
     * 切法；
     * 修改保存
     */
    @PostMapping("/LayoutApprove/editSaveQfData")
    @ResponseBody
    AjaxResult editSaveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request){
        return layoutApproveServiceImpl.editSaveQfData(dgMomptMomLljwlglpljgqfb,request);
    }


    /**
     * 切法；
     * 删除
     */
    @PostMapping("/LayoutApprove/deleteQfData")
    @ResponseBody
    AjaxResult deleteQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request){
        return layoutApproveServiceImpl.deleteQfData(dgMomptMomLljwlglpljgqfb,request);
    }


    /**
     * 拼法；
     * 查询工号;
     */
    @PostMapping("/LayoutApprove/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.queryJobNumber(layoutApprove,request);
    }


    /**
     * 拼法；
     * 查询部件号;
     */
    @PostMapping("/LayoutApprove/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.queryPartNumber(layoutApprove,request);
    }

    /**
     * 拼法；
     * 查询零件号;
     */
    @PostMapping("/LayoutApprove/queryComponentNumber")
    @ResponseBody
    AjaxResult queryComponentNumber(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.queryComponentNumber(layoutApprove,request);
    }

    /**
     * 拼法；
     * 查询下料长度;
     */
    @PostMapping("/LayoutApprove/queryComponentXlLength")
    @ResponseBody
    AjaxResult queryComponentXlLength(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.queryComponentXlLength(layoutApprove,request);
    }


    /**
     * 拼法
     * 查询原材料信息
     */
    @PostMapping("/LayoutApprove/findPfRawMaterialData")
    @ResponseBody
    AjaxResult findPfRawMaterialData(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request){
        return layoutApproveServiceImpl.findPfRawMaterialData(layoutApprove,request);
    }


    /**
     * 拼法
     * 新增
     */
    @PostMapping("/LayoutApprove/insertSavePfData")
    @ResponseBody
    AjaxResult insertSavePfData(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb, HttpServletRequest request){
        return layoutApproveServiceImpl.insertSavePfData(dgMomPtLxwlglljpfb,request);
    }


    /*
     * test
     */
    @PostMapping("/LayoutApprove/test")
    @ResponseBody
    AjaxResult test(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb, HttpServletRequest request){
        return layoutApproveServiceImpl.test(dgMomPtLxwlglljpfb,request);
    }





}
