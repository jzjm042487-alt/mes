package com.yuejun.userinfo.controller;

import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.userinfo.bean.TEmp;
import com.yuejun.userinfo.bean.TEmpVo;
import com.yuejun.userinfo.service.TEmpService;
import com.yuejun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 人员信息接口（MDM 同步、查询）
 */
@RestController
@RequestMapping("/userinfo/emp")
public class TEmpController {

    @Autowired
    private TEmpService tEmpService;



    /**
     * 同步人员信息（调用 MDM 接口并落库）。
     * 请求体即 MDM 请求体，例如：{"Parameters":{"CREATE_TIME":{"value":["946684800000","1766487899330"],"type":"7"}}}
     */
    @PostMapping("/sync")
    public Result<String> syncUserInfo(@RequestBody Map<String, Object> params) {
        Map<String, Object> processed = processRequestParams(params);
        String err = tEmpService.syncUserInfo(processed);
        if (err != null) {
            return Result.error(err);
        }
        return Result.success("同步成功");
    }

    /**
     * 获取人员信息
     */
    @GetMapping("/getTEmpInfo")
    public Result<TEmpVo> getOrgInfo(@RequestParam(required = false) String name,
                                         @RequestParam(required = false) String cOrgId,
                                         @RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "500") Integer pageSize){
        return Result.success(tEmpService.getTEmpInfo(name,cOrgId, pageNum, pageSize), "查询成功");
    }


//    @GetMapping("/getByEmpId")
//    public Result<TEmp> getByEmpId(@RequestParam String cEmpId) {
//        TEmp emp = tEmpService.getByEmpId(cEmpId);
//        return Result.OK(emp);
//    }
//
//    @GetMapping("/getByEmpName")
//    public Result<List<TEmp>> getByEmpName(@RequestParam String cEmpName) {
//        List<TEmp> list = tEmpService.getByEmpName(cEmpName);
//        return Result.OK(list);
//    }
//
//    @PostMapping("/saveOrUpdate")
//    public Result<Boolean> saveOrUpdate(@RequestBody TEmp emp) {
//        boolean ok = tEmpService.saveOrUpdateEmp(emp);
//        return Result.OK(ok);
//    }

    private Map<String, Object> processRequestParams(Map<String, Object> params) {
        return params != null ? params : new java.util.HashMap<>();
    }
}
