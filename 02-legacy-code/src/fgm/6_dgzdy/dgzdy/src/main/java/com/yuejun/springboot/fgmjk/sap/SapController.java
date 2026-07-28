package com.yuejun.springboot.fgmjk.sap;


import net.minidev.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class SapController {

    @Autowired
    private SapServiceImpl sapServiceImpl;


    /**
     * 接收SAP推送过来的部件订单信息
     * @param
     * @return
     */
    @PostMapping("/sapController/receiveBjDdData")
    @ResponseBody
    JSONObject receiveBjDdData(@RequestBody DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb){
        return sapServiceImpl.receiveBjDdData(dgMomptdgmomglfgmbjddzb);
    }


    /**
     * 接收SAP推送过来的部件订单信息状态
     * @param
     * @return
     */
    @PostMapping("/sapController/receiveBjDdDataStat")
    @ResponseBody
    JSONObject receiveBjDdDataStat(@RequestBody DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb){
        return sapServiceImpl.receiveBjDdDataStat(dgMomptdgmomglfgmbjddzb);
    }



    /**
     * 查询报工情况接口
     * @param
     * @return
     */
    @PostMapping("/sapController/findBjDDReportWorkDetails")
    @ResponseBody
    JSONObject findBjDDReportWorkDetails(@RequestBody BjDDReportWorkDetails bjDDReportWorkDetails){
        return sapServiceImpl.findBjDDReportWorkDetails(bjDDReportWorkDetails);
    }


    /**
     * 查询委外、外协报工情况接口
     * @param
     * @return
     */
    @PostMapping("/sapController/findBjDDReportWorkDetailsWXWW")
    @ResponseBody
    JSONObject findBjDDReportWorkDetailsWXWW(@RequestBody BjDDReportWorkDetails bjDDReportWorkDetails){
        return sapServiceImpl.findBjDDReportWorkDetailsWXWW(bjDDReportWorkDetails);
    }




    /**
     * fgm
     * @param
     * @return
     */
    @PostMapping("/sapController/fgm")
    @ResponseBody
    JSONObject fgm(){
        return sapServiceImpl.fgm();
    }











}
