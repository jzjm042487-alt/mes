package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.RequestBody;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/RollingPlan")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface RollingPlanService {


    /**
     * 查询部件计划
     * @param dgMomPartPlan
     * @return
     */
    @POST
    @Path("/findPartPlanList/{limitlength}/{startpage}")
    AjaxResult findPartPlanList(@RequestBody DgMomPartPlan dgMomPartPlan,
                                @PathParam("limitlength") Integer limitlength,
                                @PathParam("startpage") Integer startpage);


    /**
     * 区域管理
     * @param dgMomQygl
     * @return
     */

    @POST
    @Path("/findAreaList")
    AjaxResult findAreaList(@RequestBody DgMomQygl dgMomQygl);



    /**
     * 提交部件计划数据,按照滚动计划的月度处理
     * @param dgMomPartPlanList
     * @return
     */
    @POST
    @Path("/handlePartPlanList")
    AjaxResult handlePartPlanList(@RequestBody List<DgMomPartPlan> dgMomPartPlanList);



    /**
     * 计划选择
     * 查询部件计划
     * @param dgMomPartPlan
     * @return
     */
    @POST
    @Path("/findPartPlanListXZ")
    AjaxResult findPartPlanListXZ(@RequestBody DgMomPartPlan dgMomPartPlan);


    /**
     * 提交部件计划数据,保存操作
     * 提交部件计划数据,按照滚动计划的月度处理
     * @param dgMomPartPlanList
     * @return
     */
    @POST
    @Path("/handleSavePartPlanList")
    AjaxResult handleSavePartPlanList(@RequestBody List<DgMomPartPlan> dgMomPartPlanList);


    /**
     * 查询工号;
     */
    @POST
    @Path("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody DgMomPartPlan dgMomPartPlan);




    /**
     * 查询部件号;
     */
    @POST
    @Path("/queryPartNumber")
    AjaxResult queryPartNumber(@RequestBody DgMomPartPlan dgMomPartPlan);





    /**
     * 校验产能
     * 计算各个任务的产能
     */
    @POST
    @Path("/checkCapacity")
    AjaxResult checkCapacity(@RequestBody List<DgMomPartPlan> dgMomPartPlanList);


    /**
     * 校验产能
     * 查询表头
     */
    @POST
    @Path("/checkCapacityTableHander")
    AjaxResult checkCapacityTableHander(@RequestBody List<DgMomPartPlan> dgMomPartPlanList);


}
