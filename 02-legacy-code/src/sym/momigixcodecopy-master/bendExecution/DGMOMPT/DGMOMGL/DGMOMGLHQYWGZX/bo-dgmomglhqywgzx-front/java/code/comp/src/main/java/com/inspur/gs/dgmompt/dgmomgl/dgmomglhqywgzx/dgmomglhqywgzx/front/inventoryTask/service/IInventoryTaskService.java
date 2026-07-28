package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.vo.InventoryTaskVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 盘点
 * @Author sym
 * @name IInventoryTaskService
 * @Date 2024:09:30 13:36:38
 **/
@Path("/IInventoryTaskService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IInventoryTaskService {

    /**
     * 新增盘点任务明细数据
     *
     * @param inventoryTaskVos
     * @return
     */
    @POST
    @Path("/addPdDetailData")
    Result addPdDetailData(@RequestBody List<InventoryTaskVo> inventoryTaskVos);
}
