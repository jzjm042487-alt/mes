package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.entity.CodeFormationQueryEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo.CodeFormationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo.RecallNumber;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 流程号编制
 * @Author sym
 * @Date 2024:01:08 18:13:52
 **/
@Path("/codeFormationService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface CodeFormationService {
    /**
     * 根据查询条件获取主列表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/getMainListData")
    JSONObject getMainListData(@RequestBody CodeFormationQueryEntity queryEntity);

    /**
     * 根据部件订单Id查询子表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/getChildListData")
    JSONObject getChildListData(List<String> partOrderIds);

    /**
     * 流程号保存
     *
     * @param
     * @return
     */
    @POST
    @Path("/saveProcessNumber")
    JSONObject saveProcessNumber(@RequestBody List<CodeFormationVo> mainList);

    /**
     * 流程号确认
     *
     * @param
     * @return
     */
    @POST
    @Path("/processNumberConfirmation")
    JSONObject processNumberConfirmation(@RequestBody List<String> mainIds);

    /**
     * 流程号编制撤回
     *
     * @param
     * @return
     */
    @POST
    @Path("/recallNumber")
    JSONObject recallNumber(@RequestBody List<RecallNumber> list);

    /**
     * 修改流程号编制
     *
     * @param
     * @return
     */
    @POST
    @Path("/updateProcessNumber")
    Result updateProcessNumber(@RequestBody CodeFormationVo mainData);
}
