package com.yuejun.springboot.fgmjk.GxGsPz;

import com.yuejun.springboot.fgmjk.PLGl106.PLGlBean;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 *
 * 工序工时
 * 影响因素配置表
 *
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class GxGsPzController {



    @Resource
    private GxGsPzServiceImpl gxGsPzServiceImpl;




    /**
     * 工序工时配置查看
     */
    @PostMapping("/GxGsPz/queryGxGsPzList/{startpage}/{limitlength}")
    @ResponseBody
    AjaxResult queryGxGsPzList(@RequestBody GxGsPzBean gxGsPzBean,
                             @PathVariable("limitlength") Integer limitlength,
                             @PathVariable("startpage") Integer startpage){
        return gxGsPzServiceImpl.queryGxGsPzList(gxGsPzBean,limitlength,startpage);
    }



    /**
     * 工序工时配置
     * 新增/修改
     */
    @PostMapping("/GxGsPz/updateGxGsPzInfo")
    @ResponseBody
    AjaxResult updateGxGsPzInfo(@RequestBody GxGsPzBean gxGsPzBean){
        return gxGsPzServiceImpl.updateGxGsPzInfo(gxGsPzBean);
    }




    /**
     * 工序工时配置
     * 删除
     */
    @PostMapping("/GxGsPz/deleteGxGsPzInfo")
    @ResponseBody
    AjaxResult deleteGxGsPzInfo(@RequestBody GxGsPzBean gxGsPzBean){
        return gxGsPzServiceImpl.deleteGxGsPzInfo(gxGsPzBean);
    }



    /**
     * 工序工时配置明细查看
     */
    @PostMapping("/GxGsPz/queryGxGsPzMxList")
    @ResponseBody
    AjaxResult queryGxGsPzMxList(@RequestBody GxGsPzBean gxGsPzBean){
        return gxGsPzServiceImpl.queryGxGsPzMxList(gxGsPzBean);
    }



    /**
     * 工序工时配置明细
     * 新增/修改
     */
    @PostMapping("/GxGsPz/updateGxGsPzMxInfo")
    @ResponseBody
    AjaxResult updateGxGsPzMxInfo(@RequestBody GxGsPzMxBean gxGsPzMxBean){
        return gxGsPzServiceImpl.updateGxGsPzMxInfo(gxGsPzMxBean);
    }



    /**
     * 工序工时配置明细
     * 删除
     */
    @PostMapping("/GxGsPz/deleteGxGsPzMxInfo")
    @ResponseBody
    AjaxResult deleteGxGsPzMxInfo(@RequestBody GxGsPzMxBean gxGsPzMxBean){
        return gxGsPzServiceImpl.deleteGxGsPzMxInfo(gxGsPzMxBean);
    }


    /**
     * 根据派工单ID，查询对应的工时信息
     */
    @PostMapping("/GxGsPz/findGsInfoByDispatchorder")
    @ResponseBody
    AjaxResult findGsInfoByDispatchorder(@RequestBody GxGsPzMxBean gxGsPzMxBean){
        return gxGsPzServiceImpl.findGsInfoByDispatchorder(gxGsPzMxBean);
    }





}
