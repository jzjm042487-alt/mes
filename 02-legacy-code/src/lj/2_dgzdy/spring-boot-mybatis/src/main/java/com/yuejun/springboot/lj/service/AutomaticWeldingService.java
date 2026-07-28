package com.yuejun.springboot.lj.service;


import com.yuejun.springboot.lj.entity.AutomaticWelding;
import com.yuejun.springboot.lj.vo.AutoVo;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/AutomaticWelding")
public interface AutomaticWeldingService {
    @PostMapping("/getAutomaticWeldingHomeFirstPageData")
    @ResponseBody
    JSONObject getAutomaticWeldingHomeFirstPageData(@RequestBody AutomaticWelding welding);
    @PostMapping("/getAutomaticWeldingHomePageData")
    @ResponseBody
    JSONObject getAutomaticWeldingHomePageData(@RequestBody AutomaticWelding welding);
    @PostMapping("/getAutomaticWeldingWeldingTasks")
    @ResponseBody
    JSONObject getAutomaticWeldingWeldingTasks(@RequestBody AutomaticWelding welding);
    @PostMapping("/getAutomaticWeldingFeedingList")
    @ResponseBody
    JSONObject getAutomaticWeldingFeedingList(@RequestBody AutomaticWelding welding);

    @PostMapping("/reportingAutomaticWeldingForWork")
    @ResponseBody
    JSONObject reportingAutomaticWeldingForWork(@RequestBody AutomaticWelding welding);
    @PostMapping("/getSubLargeScreenPageData")
    @ResponseBody
    JSONObject getSubLargeScreenPageData(@RequestBody AutomaticWelding welding);
    @PostMapping("/getSubLargeScreenTaskDetailsData")
    @ResponseBody
    JSONObject getSubLargeScreenTaskDetailsData(@RequestBody AutomaticWelding welding);
    @PostMapping("/reportingSubLargeScreenForWork")
    @ResponseBody
    JSONObject reportingSubLargeScreenForWork(@RequestBody AutoVo weldingList);
    @PostMapping("/ViewWorkInProgress")
    @ResponseBody
    JSONObject ViewWorkInProgress(@RequestBody AutomaticWelding welding);
    @GetMapping("/getUsers/{currentPage}/{pageSize}")
    @ResponseBody
    JSONObject getUsers(@PathVariable(value = "currentPage") Integer currentPage,@PathVariable(value = "pageSize") Integer pageSize);
    @GetMapping("/getBGJLData/{id}")
    @ResponseBody
    JSONObject getBGJLData(@PathVariable(value = "id") String id);
    @PostMapping("/getFeeding")
    @ResponseBody
    JSONObject getFeeding(@RequestBody AutoVo autoVo);
    @PostMapping("/deleteSLJL")
    @ResponseBody
    JSONObject deleteSLJL(@RequestBody String[] ids);

}
