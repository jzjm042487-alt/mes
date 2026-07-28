package com.yuejun.orginfo.controller;

import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.orginfo.bean.TOrgVo;
import com.yuejun.orginfo.service.TOrgService;
import com.yuejun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 组织机构接口（MDM 同步）
 */
@RestController
@RequestMapping("/orginfo/org")
public class TOrgController {

    @Autowired
    private TOrgService tOrgService;

    /**
     * 同步组织机构（调用 MDM 接口并落库）。
     * 请求体即 MDM 请求体，可含 Parameters（如 CREATE_TIME 等）；query 用 pageNum、pageSize。
     */
    @PostMapping("/sync")
    public Result<String> syncOrgInfo(@RequestBody Map<String, Object> params) {
        Map<String, Object> processed = params != null ? params : new java.util.HashMap<>();
        String err = tOrgService.syncOrgInfo(processed);
        if (err != null) {
            return Result.error(err);
        }
        return Result.success("同步成功");
    }

    /**
     * 获取组织机构信息
     */
    @GetMapping("/getOrgInfo")
    public Result<TOrgVo> getOrgInfo(@RequestParam(required = false) String name,
                                     @RequestParam(required = false) String cOrgId,
                                     @RequestParam(defaultValue = "1") Integer pageNum,
                                     @RequestParam(defaultValue = "500") Integer pageSize){
        return Result.success(tOrgService.getOrgInfo(name,cOrgId, pageNum, pageSize), "查询成功");
    }

}
