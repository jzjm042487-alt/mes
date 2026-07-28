package com.yuejun.springboot.wjjk.weldsamplingproportion;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.weldsamplingproportion.dao.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion")
public class WeldSamplingProportionController {

    @Autowired
    private WeldSamplingProportionServiceImpl weldSamplingProportionServiceImpl;


    @ResponseBody
    @PostMapping("/queryPartType")
    AjaxResult queryPartType() {
        return weldSamplingProportionServiceImpl.queryPartType();
    }


    @PostMapping("/queryWeldSamplingProportion")
    @ResponseBody
    AjaxResult queryWeldSamplingProportion(@RequestBody TypeInputDto var1) {
        return weldSamplingProportionServiceImpl.queryWeldSamplingProportion(var1);
    }

    @PostMapping("/addWeldSamplingProportion")
    @ResponseBody
    AjaxResult addWeldSamplingProportion(@RequestBody WeldSamplingInputDao var1) {
        return weldSamplingProportionServiceImpl.addWeldSamplingProportion(var1);
    }

    @ResponseBody
    @PostMapping("/updateWeldSamplingProportion")
    AjaxResult updateWeldSamplingProportion(@RequestBody UpdateWeldSamplingDao var1) {
        return weldSamplingProportionServiceImpl.updateWeldSamplingProportion(var1);
    }

    @ResponseBody
    @PostMapping("/updateWeldSamplingProportionStatus")
    AjaxResult updateWeldSamplingProportionStatus(@RequestBody UpdateWeldSamplingStatusDao var1) {
        return weldSamplingProportionServiceImpl.updateWeldSamplingProportionStatus(var1);
    }

    @PostMapping("/queryAllWeldType/{partId}")
    @ResponseBody
    AjaxResult queryAllWeldType(@PathVariable("partId") String var1) {
        return weldSamplingProportionServiceImpl.queryAllWeldType(var1);
    }

    @ResponseBody
    @PostMapping("/queryPercentageSpotChecks/{partAndWeld}")
    AjaxResult queryPercentageSpotChecks(@PathVariable("partAndWeld") String var1) {
        return weldSamplingProportionServiceImpl.queryPercentageSpotChecks(var1);
    }

    @ResponseBody
    @PostMapping("/addPercentageSpotChecks/{partAndWeld}")
    AjaxResult addPercentageSpotChecks(@RequestBody List<AddPercentageSpotChecksDao> var1, @PathVariable("partAndWeld") String var2) {
        return weldSamplingProportionServiceImpl.addPercentageSpotChecks(var1, var2);
    }

    @ResponseBody
    @PostMapping("/querySamplingRule/{tsjdId}")
    AjaxResult querySamplingRule(@PathVariable("tsjdId") String var1) {
        return weldSamplingProportionServiceImpl.querySamplingRule(var1);
    }

    @ResponseBody
    @PostMapping("/addSamplingRule")
    AjaxResult addSamplingRule(@RequestBody List<QuerySamplingRuleDao> var1) {
        return weldSamplingProportionServiceImpl.addSamplingRule(var1);
    }

    @ResponseBody
    @PostMapping("/updateSamplingRule")
    AjaxResult updateSamplingRule(@RequestBody List<QuerySamplingRuleDao> var1) {
        return weldSamplingProportionServiceImpl.updateSamplingRule(var1);
    }

    @ResponseBody
    @PostMapping("/deleteSamplingRule/{samplingRuleId}")
    AjaxResult deleteSamplingRule(@PathVariable("samplingRuleId") String var1) {
        return weldSamplingProportionServiceImpl.deleteSamplingRule(var1);
    }
}
