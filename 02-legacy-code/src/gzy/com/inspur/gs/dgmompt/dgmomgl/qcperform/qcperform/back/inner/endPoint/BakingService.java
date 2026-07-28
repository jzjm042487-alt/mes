package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking.BakingFinish;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking.BakingMainList;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking.Inventory;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking.InventoryPage;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年10月27日 23:39
 */
@Path("/baking")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface BakingService {

    @POST
    @Path("/inventoryDetails")
    InventoryPage inventoryDetails(@RequestBody Inventory inventory);

    @POST
    @Path("/doBaking")
    void doBaking(List<BakingMainList> bakingMainLists);

    @POST
    @Path("/bakingFinish")
    void bakingFinish(List<BakingFinish> bakingFinishes);

}
