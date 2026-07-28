package com.yuejun.springboot.fgmjk.WallThickness;

import com.yuejun.springboot.fgmjk.ExtensionPlan.DgMomZzmKc;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@Api(tags = "壁厚检测页面相关接口清单【所有字段统一小写】")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class WallThicknessController {


    @Autowired
    private WallThicknessServiceImpl wallThicknessServiceImpl;

    /**
     * 查询车间列表
     */
    @ApiOperation(value = "查询车间列表")
    @PostMapping("/WallThickness/queryCj")
    @ResponseBody
    AjaxResult<List<CjInfo>> queryCj(@RequestBody CjInfo cjinfo) {
        return wallThicknessServiceImpl.queryCj(cjinfo);
    }


    /**
     * 查询部件类型列表(只要质检类型的数据)
     */
    @ApiOperation(value = "查询部件类型列表(只要质检类型的数据)")
    @PostMapping("/WallThickness/queryPartType")
    @ResponseBody
    AjaxResult<List<PartTypeInfo>> queryPartType(@RequestBody PartTypeInfo parttypeinfo) {
        return wallThicknessServiceImpl.queryPartType(parttypeinfo);
    }


    /**
     * 查询标准工序维护列表
     */
    @ApiOperation(value = "查询标准工序维护列表")
    @PostMapping("/WallThickness/queryStandardProcess")
    @ResponseBody

    AjaxResult<List<StandardProcessInfo>> queryStandardProcess(@RequestBody StandardProcessInfo standardprocessinfo) {
        return wallThicknessServiceImpl.queryStandardProcess(standardprocessinfo);
    }


    /**
     * 查询材质列表
     */
    @ApiOperation(value = "查询材质列表")
    @PostMapping("/WallThickness/queryMaterial")
    @ResponseBody
    AjaxResult<List<MaterialInfo>> queryMommaterial(@RequestBody MaterialInfo materialinfo) {
        return wallThicknessServiceImpl.queryMommaterial(materialinfo);
    }


    /**
     * 壁厚检测配置（新增保存）
     */
    @ApiOperation(value = "壁厚检测配置（新增保存）")
    @PostMapping("/WallThickness/insertSaveWallThickness")
    @ResponseBody
    AjaxResult insertSaveWallThickness(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness) {
        return wallThicknessServiceImpl.insertSaveWallThickness(dgmomfgmwallthickness);
    }


    /**
     * 壁厚检测配置（编辑保存）
     */
    @ApiOperation(value = "壁厚检测配置（编辑保存）")
    @PostMapping("/WallThickness/updateSaveWallThickness")
    @ResponseBody
    AjaxResult updateSaveWallThickness(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness) {
        return wallThicknessServiceImpl.updateSaveWallThickness(dgmomfgmwallthickness);
    }


    /**
     * 壁厚检测配置(主表数据数据查询)
     */
    @ApiOperation(value = "壁厚检测配置(主表数据数据查询)")
    @PostMapping("/WallThickness/findWallThicknessDataList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomFgmWallthickness>> findWallThicknessDataList(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness,
                                         @PathVariable("limitlength") Integer limitlength,
                                         @PathVariable("startpage") Integer startpage) {
        return wallThicknessServiceImpl.findWallThicknessDataList(dgmomfgmwallthickness, limitlength, startpage);
    }


    /**
     * 壁厚检测配置(明细表数据数据查询,根据主表ID)
     */
    @ApiOperation(value = "壁厚检测配置(明细表数据数据查询,根据主表ID)")
    @PostMapping("/WallThickness/findWallThicknessMxDataList")
    @ResponseBody
    AjaxResult<List<DgMomFgmWallthicknessMx>> findWallThicknessMxDataList(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness) {
        return wallThicknessServiceImpl.findWallThicknessMxDataList(dgmomfgmwallthickness);
    }


    /**
     * 壁厚检测配置(主表数据删除)
     */
    @ApiOperation(value = "壁厚检测配置(主表数据删除)")
    @PostMapping("/WallThickness/deleteWallThicknessZB")
    @ResponseBody
    AjaxResult deleteWallThicknessZB(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness) {
        return wallThicknessServiceImpl.deleteWallThicknessZB(dgmomfgmwallthickness);
    }


    /**
     * 壁厚检测配置(明细表数据删除)
     */
    @ApiOperation(value = "壁厚检测配置(明细表数据删除)")
    @PostMapping("/WallThickness/deleteWallThicknessMX")
    @ResponseBody
    AjaxResult deleteWallThicknessMX(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness) {
        return wallThicknessServiceImpl.deleteWallThicknessMX(dgmomfgmwallthickness);
    }


    /**
     * 查询壁厚检测任务；检测的是线边库中的在制品(要满足壁厚检测配置规则的在制品）
     */

    @ApiOperation(value = "查询壁厚检测任务；检测的是线边库中的在制品(要满足壁厚检测配置规则的在制品）")
    @PostMapping("/WallThickness/findToDoWallThicknessXBK/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findToDoWallThicknessXBK(@RequestBody DgMomZzmKc dgmomzzmkc,
                                        @PathVariable("limitlength") Integer limitlength,
                                        @PathVariable("startpage") Integer startpage) {
        return wallThicknessServiceImpl.findToDoWallThicknessXBK(dgmomzzmkc, limitlength, startpage);
    }


    /**
     * 查询仪器列表
     */
    @ApiOperation(value = "查询仪器列表")
    @PostMapping("/WallThickness/findYQlist")
    @ResponseBody
    AjaxResult<List<YqPzInfo>> findYQlist(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findYQlist(dgmomzzmkc);
    }


    /**
     * 根据在制屏ID，查询材质规格信息列表
     */
    @ApiOperation(value = "根据在制屏ID，查询材质规格信息列表")
    @PostMapping("/WallThickness/findMaterialAndSpecificationInfo")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findMaterialAndSpecificationInfo(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMaterialAndSpecificationInfo(dgmomzzmkc);
    }


    /**
     * 查询材质规格信息,偏移量【弯管壁厚腐蚀余量配置表】
     */
    @ApiOperation(value = "查询材质规格信息,偏移量【弯管壁厚腐蚀余量配置表】")
    @PostMapping("/WallThickness/findMaterialAndSpecificationInfoFSB")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findMaterialAndSpecificationInfoFSB(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMaterialAndSpecificationInfoFSB(dgmomzzmkc);
    }


    /**
     * 保存壁厚检测执行结果
     */

    @ApiOperation(value = "保存壁厚检测执行结果")
    @PostMapping("/WallThickness/saveWallThicknessResult")
    @ResponseBody
    AjaxResult saveWallThicknessResult(@RequestBody List<DgMomFgmWallthickneRecords> dgMomFgmWallthickneRecordsList) {
        return wallThicknessServiceImpl.saveWallThicknessResult(dgMomFgmWallthickneRecordsList);
    }


    /**
     * 查询壁厚检测执行结果记录
     */

    @ApiOperation(value = "查询壁厚检测执行结果记录")
    @PostMapping("/WallThickness/findWallThicknessResult")
    @ResponseBody
    AjaxResult<List<DgMomFgmWallthickneRecords>> findWallThicknessResult(@RequestBody DgMomFgmWallthickneRecords dgmomfgmwallthicknerecords) {
        return wallThicknessServiceImpl.findWallThicknessResult(dgmomfgmwallthicknerecords);
    }


    /**
     * 查询工号列表
     */

    @ApiOperation(value = "查询工号列表")
    @PostMapping("/WallThickness/findMomJobnumber")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>>  findMomJobnumber(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMomJobnumber(dgmomzzmkc);
    }

    /**
     * 根据工号，查询部件号列表111
     */
    @ApiOperation(value = "根据工号，查询部件号列表111")
    @PostMapping("/WallThickness/findMomPartsdrawingnumber")
    @ResponseBody

    AjaxResult<List<DgMomZzmKc>> findMomPartsdrawingnumber(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMomPartsdrawingnumber(dgmomzzmkc);
    }


    /**
     * 根据当前登录人所在车间查询该车间的工号
     */

    @ApiOperation(value = "根据当前登录人所在车间查询该车间的工号")
    @PostMapping("/WallThickness/findMomJobnumberQX")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findMomJobnumberQX(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMomJobnumberQX(dgmomzzmkc);
    }


    /**
     * 根据工号，查询部件号列表222
     */
    @ApiOperation(value = "根据工号，查询部件号列表222")
    @PostMapping("/WallThickness/findMomPartsdrawingnumberQX")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findMomPartsdrawingnumberQX(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMomPartsdrawingnumberQX(dgmomzzmkc);
    }


    /**
     * 根据工号和部件号,查询管屏零件列表
     */
    @ApiOperation(value = "根据工号和部件号,查询管屏零件列表")
    @PostMapping("/WallThickness/findMomcomponentdrawingno")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findMomcomponentdrawingno(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findMomcomponentdrawingno(dgmomzzmkc);
    }


    /**
     * 根据工号，部件号,查询相同材质，规格的拼法信息和检测信息
     */

    @ApiOperation(value = "根据工号，部件号,查询相同材质，规格的拼法信息和检测信息")
    @PostMapping("/WallThickness/findPfbInfo")
    @ResponseBody
    AjaxResult<List<DgMomZzmKc>> findPfbInfo(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.findPfbInfo(dgmomzzmkc);
    }



    /**
     *  手动触发检测完成后，相同工号，部件号,和相同材质，规格的在制品也检测完成
     */
    @ApiOperation(value = "手动触发检测完成后，相同工号，部件号,和相同材质，规格的在制品也检测完成")
    @PostMapping("/WallThickness/checkWallThicknessWc")
    @ResponseBody
    AjaxResult checkWallThicknessWc(@RequestBody DgMomZzmKc dgmomzzmkc) {
        return wallThicknessServiceImpl.checkWallThicknessWc(dgmomzzmkc);
    }




}
