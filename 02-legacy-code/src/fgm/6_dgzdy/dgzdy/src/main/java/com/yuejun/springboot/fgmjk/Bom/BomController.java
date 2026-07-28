package com.yuejun.springboot.fgmjk.Bom;

import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomScgl;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * BOM功能操作
 */
@Api(tags = "BOM页面相关接口")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class BomController {


    @Autowired
    private BomServiceImpl bomServiceImpl;


    /**
     * 模糊查询所有车间的部件图号(仅展示匹配的前50条)
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "模糊查询所有车间的部件图号(仅展示匹配的前50条)")
    @PostMapping("/BomController/findPartDraw")
    @ResponseBody
    AjaxResult<List<Bom>> findPartDraw(@RequestBody Bom bom) {
        return bomServiceImpl.findPartDraw(bom);
    }


    /**
     * 根据部件图号查询部件的所有版本
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "根据部件图号查询部件的所有版本")
    @PostMapping("/BomController/findPartBBDraw")
    @ResponseBody
    AjaxResult<List<Bom>> findPartBBDraw(@RequestBody Bom bom) {
        return bomServiceImpl.findPartBBDraw(bom);
    }


    /**
     * BOM信息列表查询(分页)
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "BOM信息列表查询(分页)")
    @PostMapping("/BomController/findBomList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<Bom>> findBomList(@RequestBody Bom bom,
                                      @PathVariable("limitlength") Integer limitlength,
                                      @PathVariable("startpage") Integer startpage) {
        return bomServiceImpl.findBomList(bom, limitlength, startpage);
    }


    /**
     * 查询指定部件版本的工艺路线(分页)
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "查询指定部件版本的工艺路线(分页)")
    @PostMapping("/BomController/findProcessLineList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<ProcessRoute>> findProcessLineList(@RequestBody ProcessRoute processroute,
                                                         @PathVariable("limitlength") Integer limitlength,
                                                         @PathVariable("startpage") Integer startpage) {
        return bomServiceImpl.findProcessLineList(processroute, limitlength, startpage);
    }

    /**
     * 根据工艺路线主表ID查询工艺路线明细
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "根据工艺路线主表ID查询工艺路线明细")
    @PostMapping("/BomController/findProcessLineMxList")
    @ResponseBody
    AjaxResult<List<ProcessRouteMx>> findProcessLineMxList(@RequestBody ProcessRoute processroute) {
        return bomServiceImpl.findProcessLineMxList(processroute);
    }


    /**
     * 更新工艺路线明细上的质检点位
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "更新工艺路线明细上的质检点位")
    @PostMapping("/BomController/updateProcessLineMxInfo")
    @ResponseBody
    AjaxResult updateProcessLineMxInfo(@RequestBody ProcessRoute processroute) {
        return bomServiceImpl.updateProcessLineMxInfo(processroute);
    }


    /**
     * 根据部件信息，查询部件的所属车间，最后按照车间查询不同车间维护的零件类别列表
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "根据部件信息，查询部件的所属车间，最后按照车间查询不同车间维护的零件类别列表")
    @PostMapping("/BomController/findLjLbList")
    @ResponseBody
    AjaxResult<List<Bom>> findLjLbList(@RequestBody Bom bom) {
        return bomServiceImpl.findLjLbList(bom);
    }


    /**
     * 零件类别更新(根据物料ID，更新物料表，零件清单表，零件订单表及分批表；)
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "零件类别更新(根据物料ID，更新物料表，零件清单表，零件订单表及分批表)")
    @PostMapping("/BomController/updateLjLbList")
    @ResponseBody
    AjaxResult updateLjLbList(@RequestBody List<Bom> bomList) {
        return bomServiceImpl.updateLjLbList(bomList);
    }


    /**
     * 工艺路线的工艺文件号更新
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "工艺路线的工艺文件号更新)")
    @PostMapping("/BomController/updateProcessRoutList")
    @ResponseBody
    AjaxResult updateProcessRoutList(@RequestBody List<ProcessRoute> processRouteList) {
        return bomServiceImpl.updateProcessRoutList(processRouteList);
    }



    /**
     * 零件类别更新
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "零件类别更新)")
    @PostMapping("/BomController/updateBomLjLb")
    @ResponseBody
    AjaxResult updateBomLjLb(@RequestBody ProcessRoute processRoute) {
        return bomServiceImpl.updateBomLjLb(processRoute);
    }


    /**
     * 记录排料下发时选用的部件版本
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "记录排料下发时选用的部件版本)")
    @PostMapping("/BomController/updateBjBB")
    @ResponseBody
    AjaxResult updateBjBB(@RequestBody DgMomScgl scgl) {
        return bomServiceImpl.updateBjBB(scgl);
    }


    /**
     * 根据部件号，查询所有版本列表
     * @param
     * @param
     * @return
     */
    @ApiOperation(value = "根据部件号，查询所有版本列表)")
    @PostMapping("/BomController/findBjBBList")
    @ResponseBody
    AjaxResult findBjBBList(@RequestBody DgMomScgl scgl) {
        return bomServiceImpl.findBjBBList(scgl);
    }




    /**
     * 根据部件订单上绑定的ssbjguid获取对应的工艺数据
     */
    @ApiOperation(value = "根据部件订单上绑定的ssbjguid获取对应的工艺数据")
    @PostMapping("/BomController/findprocessRouteList")
    @ResponseBody
    AjaxResult findprocessRouteList(@RequestBody DgMomScgl scgl) {
        return bomServiceImpl.findprocessRouteList(scgl);
    }




    /**
     * 查询106车间，满足文件号维护的的部件计划
     */
    @ApiOperation(value = "查询106车间，满足文件号维护的的部件计划")
    @PostMapping("/BomController/findBjddList")
    @ResponseBody
    AjaxResult findBjddList(@RequestBody DgMomScgl scgl) {
        return bomServiceImpl.findBjddList(scgl);
    }





    /**
     *  文件号维护时根据部件信息生成工艺路线
     */
    @ApiOperation(value = "文件号维护时根据部件信息生成工艺路线")
    @PostMapping("/BomController/createProcessRoute")
    @ResponseBody
    AjaxResult createProcessRoute(@RequestBody List<String> BJINFO) {
        return bomServiceImpl.createProcessRoute(BJINFO);
    }

    /**
     *  文件号维护时二次触发滚动计划
     */
    @ApiOperation(value = "文件号维护时二次触发滚动计划")
    @PostMapping("/BomController/createScrollPlanTwo")
    @ResponseBody
    AjaxResult createScrollPlanTwo(@RequestBody List<String> BJINFO) {
        return bomServiceImpl.createScrollPlanTwo(BJINFO);
    }







    /**
     * 一体化数据：按文件号（CARDNAMEHZ）模糊搜索，最多返回 200 条
     * 请求体：{ "keyword": "63" }，匹配 CARDNAMEHZ LIKE %keyword%
     */
    @ApiOperation(value = "一体化文件号模糊搜索")
    @PostMapping("/BomController/findYthFileNumberFuzzy")
    @ResponseBody
    AjaxResult<List<YthFileNumberFuzzyItem>> findYthFileNumberFuzzy(@RequestBody YthFileNumberFuzzyRequest request) {
        return bomServiceImpl.findYthFileNumberFuzzy(request);
    }




    /**
     * 按文件号（FILENAME）模糊搜索，最多返回 200 条
     * 请求体：{ "keyword": "102FN412" }，匹配 FILENAME LIKE %keyword%
     */
    @ApiOperation(value = "文件汇总文件号模糊搜索")
    @PostMapping("/BomController/findFileNameFuzzy")
    @ResponseBody
    AjaxResult<List<YthFileNumberFuzzyItem>> findFileNameFuzzy(@RequestBody YthFileNumberFuzzyRequest request) {
        return bomServiceImpl.findFileNameFuzzy(request);
    }


}
