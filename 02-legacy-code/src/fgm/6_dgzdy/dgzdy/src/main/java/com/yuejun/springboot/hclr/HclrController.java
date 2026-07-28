package com.yuejun.springboot.hclr;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class HclrController {

    @Autowired

    private HclrServiceImp hclrserviceimp;


    /**
     * 查询配料表数据
     *  int pageSize = 10;   // 每页显示的记录数
     *  int pageNumber = 2; // 要查询的页码
     */
    @PostMapping("/HclrController/findLD/{pageSize}/{pageNumber}")
    @ResponseBody
    AjaxResult findLD(@RequestBody IotDistributingData iotdistributingdata,
                      @PathVariable("pageSize") Integer pageSize,
                      @PathVariable("pageNumber") Integer pageNumber){
        return hclrserviceimp.findLD(iotdistributingdata,pageSize,pageNumber);
    }




    /**
     * 查询成型表数据
     */
    @PostMapping("/HclrController/findCXB/{pageSize}/{pageNumber}")
    @ResponseBody
    AjaxResult findCXB(@RequestBody DispatchingOrder dispatchingorder,
                       @PathVariable("pageSize") Integer pageSize,
                       @PathVariable("pageNumber") Integer pageNumber){
        return hclrserviceimp.findCXB(dispatchingorder,pageSize,pageNumber);
    }


    /**
     * 干燥工段列表
     */
    @PostMapping("/HclrController/findGZGD")
    @ResponseBody
    AjaxResult findGZGD(@RequestBody DispatchingOrder dispatchingorder){
        return hclrserviceimp.findGZGD(dispatchingorder);
    }



    /**
     * 拆码垛工段列表
     */
    @PostMapping("/HclrController/findCMD")
    @ResponseBody
    AjaxResult findCMD(@RequestBody DispatchingOrder dispatchingorder){
        return hclrserviceimp.findCMD(dispatchingorder);
    }










}
