package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.DgMomScgl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/BomController")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface BomService {



    /**
     * 查询部件图号
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findPartDraw")
    AjaxResult findPartDraw(@RequestBody Bom bom);

    /**
     * 根据部件图号，查询部件版本
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findPartBBDraw")
    AjaxResult findPartBBDraw(@RequestBody Bom bom);


    /**
     * BOM信息查询
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findBomList/{limitlength}/{startpage}")
    AjaxResult findBomList(@RequestBody Bom bom,
                           @PathParam("limitlength") Integer limitlength,
                           @PathParam("startpage") Integer startpage);


    /**
     * 工艺路线查询
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findProcessLineList/{limitlength}/{startpage}")
    AjaxResult findProcessLineList(@RequestBody ProcessRoute processroute, @PathParam("limitlength") Integer limitlength,
                                   @PathParam("startpage") Integer startpage);



    /**
     * 工艺路线明细查询
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findProcessLineMxList")
    AjaxResult findProcessLineMxList(@RequestBody ProcessRoute processroute);



    /**
     * 零件类别查询（按照车间）
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findLjLbList")
    AjaxResult findLjLbList(@RequestBody Bom bom);



    /**
     * 零件类别更新;
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/updateLjLbList")
    AjaxResult updateLjLbList(@RequestBody List<Bom> bomList);



    /**
     * 工艺路线更新;
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/updateProcessRoutList")
    AjaxResult updateProcessRoutList(@RequestBody List<ProcessRoute> processRouteList);


    /**
     * 零件类别更新;
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/updateBomLjLb")
    AjaxResult updateBomLjLb(@RequestBody ProcessRoute processRoute);



    /**
     * 工艺路线明细
     * 更新质检点位
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/updateProcessLineMxInfo")
    AjaxResult updateProcessLineMxInfo(@RequestBody ProcessRoute processroute);






    /**
     * 记录排料下发时选用的部件版本
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/updateBjBB")
    AjaxResult updateBjBB(@RequestBody DgMomScgl scgl);





    /**
     * 根据部件号，查询所有版本列表
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findBjBBList")
    AjaxResult findBjBBList(@RequestBody DgMomScgl scgl);

    /**
     * 根据部件订单上绑定的ssbjguid获取对应的工艺数据
     */
    @POST
    @Path("/findprocessRouteList")
    AjaxResult findprocessRouteList(@RequestBody DgMomScgl scgl);




    /**
     * 查询106车间，满足文件号维护的的部件计划
     */
    @POST
    @Path("/findBjddList")
    AjaxResult findBjddList(@RequestBody DgMomScgl scgl);






    /**
     *  文件号维护时根据部件信息生成工艺路线
     */
    @POST
    @Path("/createProcessRoute")
    AjaxResult createProcessRoute(@RequestBody List<String> BJINFO);




    /**
     *  文件号维护时二次触发滚动计划
     */
    @POST
    @Path("/createScrollPlanTwo")
    AjaxResult createScrollPlanTwo(@RequestBody List<String> BJINFO);





    /**
     * 一体化数据：按文件号（CARDNAMEHZ）模糊搜索，最多返回 200 条
     * 请求体：{ "keyword": "63" }，匹配 CARDNAMEHZ LIKE %keyword%
     */
    @POST
    @Path("/findYthFileNumberFuzzy")
    AjaxResult findYthFileNumberFuzzy(@RequestBody YthFileNumberFuzzyRequest request);



    /**
     * 按文件号（FILENAME）模糊搜索，最多返回 200 条
     * 请求体：{ "keyword": "102FN412" }，匹配 FILENAME LIKE %keyword%
     */
    @POST
    @Path("/findFileNameFuzzy")
    AjaxResult findFileNameFuzzy(@RequestBody YthFileNumberFuzzyRequest request);






















}
