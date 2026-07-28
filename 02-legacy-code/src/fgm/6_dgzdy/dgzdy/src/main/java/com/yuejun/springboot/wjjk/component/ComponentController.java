package com.yuejun.springboot.wjjk.component;


import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.component.dao.QueryComponent;
import com.yuejun.springboot.wjjk.component.model.DGMOMPTDGFGMCOMPONENT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/Component")
public class ComponentController {


    @Autowired
    private ComponentServiceImpl componentServiceImpl;

    @ResponseBody
    @PostMapping("/queryComponent")
    AjaxResult queryComponent(@RequestBody QueryComponent var1){
        return componentServiceImpl.queryComponent(var1);
    }

    @ResponseBody
    @PostMapping("/updateComponent")
    AjaxResult updateComponent(@RequestBody List<DGMOMPTDGFGMCOMPONENT> var1){
        return componentServiceImpl.updateComponent(var1);
    }





}
