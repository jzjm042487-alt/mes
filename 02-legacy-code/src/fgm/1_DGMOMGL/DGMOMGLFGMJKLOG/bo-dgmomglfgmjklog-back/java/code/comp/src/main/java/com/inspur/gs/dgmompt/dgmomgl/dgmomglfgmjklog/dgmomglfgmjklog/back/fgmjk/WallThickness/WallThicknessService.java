package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WallThickness;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.DgMomZzmKc;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.RequestBody;


import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/WallThickness")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface WallThicknessService {




    /**
     * 查询车间
     */
    @POST
    @Path("/queryCj")
    AjaxResult queryCj(@RequestBody CjInfo cjinfo);

    /**
     * 查询部件类型(质检类)
     */
    @POST
    @Path("/queryPartType")
    AjaxResult queryPartType(@RequestBody PartTypeInfo parttypeinfo);

    /**
     * 查询标准工序维护
     */
    @POST
    @Path("/queryStandardProcess")
    AjaxResult queryStandardProcess(@RequestBody StandardProcessInfo standardprocessinfo);


    /**
     * 查询材质
     */
    @POST
    @Path("/queryMaterial")
    AjaxResult queryMommaterial(@RequestBody MaterialInfo materialinfo);

    /**
     * 壁厚检测配置
     * 新增保存
     */
    @POST
    @Path("/insertSaveWallThickness")
    AjaxResult insertSaveWallThickness(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness);

    /**
     * 壁厚检测配置
     * 编辑保存
     */
    @POST
    @Path("/updateSaveWallThickness")
    AjaxResult updateSaveWallThickness(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness);


    /**
     * 壁厚检测配置
     * 数据查询(主数据)
     */
    @POST
    @Path("/findWallThicknessDataList/{limitlength}/{startpage}")
    AjaxResult findWallThicknessDataList(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness,
                                         @PathParam("limitlength") Integer limitlength,
                                         @PathParam("startpage") Integer startpage);

    /**
     * 壁厚检测配置
     * 数据查询(明细数据)
     */
    @POST
    @Path("/findWallThicknessMxDataList")
    AjaxResult findWallThicknessMxDataList(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness);


    /**
     * 壁厚检测配置====主表
     * 数据删除
     */
    @POST
    @Path("/deleteWallThicknessZB")
    AjaxResult deleteWallThicknessZB(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness);


    /**
     * 壁厚检测配置====明细表
     * 数据删除
     */
    @POST
    @Path("/deleteWallThicknessMX")
    AjaxResult deleteWallThicknessMX(@RequestBody DgMomFgmWallthickness dgmomfgmwallthickness);


    //======================================================================================================================

    /**
     * 查询壁厚检测任务；
     * 检测的是线边库中的在制品
     * （要满足壁厚检测配置规则的在制品）
     */
    @POST
    @Path("/findToDoWallThicknessXBK/{limitlength}/{startpage}")
    AjaxResult findToDoWallThicknessXBK(@RequestBody DgMomZzmKc dgmomzzmkc,
                                        @PathParam("limitlength") Integer limitlength,
                                        @PathParam("startpage") Integer startpage);


    /**
     * 仪器查询
     */
    @POST
    @Path("/findYQlist")
    AjaxResult findYQlist(@RequestBody DgMomZzmKc dgmomzzmkc);


    /**
     * 查询材质规格信息
     */
    @POST
    @Path("/findMaterialAndSpecificationInfo")
    AjaxResult findMaterialAndSpecificationInfo(@RequestBody DgMomZzmKc dgmomzzmkc);



    /**
     * 弯管壁厚腐蚀余量配置表
     * 查询材质规格对应的偏移量
     */
    @POST
    @Path("/findMaterialAndSpecificationInfoFSB")
    AjaxResult findMaterialAndSpecificationInfoFSB(@RequestBody DgMomZzmKc dgmomzzmkc);


    /**
     * 保存壁厚检测执行结果
     */
    @POST
    @Path("/saveWallThicknessResult")
    AjaxResult saveWallThicknessResult(@RequestBody List<DgMomFgmWallthickneRecords> dgMomFgmWallthickneRecordsList);


    /**
     * 查询壁厚检测执行结果
     */
    @POST
    @Path("/findWallThicknessResult")
    AjaxResult findWallThicknessResult(@RequestBody DgMomFgmWallthickneRecords dgmomfgmwallthicknerecords);


    /**
     * 查询工号
     */
    @POST
    @Path("/findMomJobnumber")
    AjaxResult findMomJobnumber(@RequestBody DgMomZzmKc dgmomzzmkc);

    /**
     * 根据工号，查询部件号
     */
    @POST
    @Path("/findMomPartsdrawingnumber")
    AjaxResult findMomPartsdrawingnumber(@RequestBody DgMomZzmKc dgmomzzmkc);




    /**
     * 查询工号==================权限
     */
    @POST
    @Path("/findMomJobnumberQX")
    AjaxResult findMomJobnumberQX(@RequestBody DgMomZzmKc dgmomzzmkc);


    /**
     * 根据工号，查询部件号==================权限
     */
    @POST
    @Path("/findMomPartsdrawingnumberQX")
    AjaxResult findMomPartsdrawingnumberQX(@RequestBody DgMomZzmKc dgmomzzmkc);



    /**
     * 根据工号，部件号,查询管屏零件
     */
    @POST
    @Path("/findMomcomponentdrawingno")
    AjaxResult findMomcomponentdrawingno(@RequestBody DgMomZzmKc dgmomzzmkc);


    /**
     * 根据工号，部件号,查询相同材质，规格的拼法信息和检测信息
     */
    @POST
    @Path("/findPfbInfo")
    AjaxResult findPfbInfo(@RequestBody DgMomZzmKc dgmomzzmkc);



    /**
     * 工号，部件号,和相同材质，规格线边库，检测完成
     */
    @POST
    @Path("/checkWallThicknessWc")
    AjaxResult checkWallThicknessWc(@RequestBody DgMomZzmKc dgmomzzmkc);


}
