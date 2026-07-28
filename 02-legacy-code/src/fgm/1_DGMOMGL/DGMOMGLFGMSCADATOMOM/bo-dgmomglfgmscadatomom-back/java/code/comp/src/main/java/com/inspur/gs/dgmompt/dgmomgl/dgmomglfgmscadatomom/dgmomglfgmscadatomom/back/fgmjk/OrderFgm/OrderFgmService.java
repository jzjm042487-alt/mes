package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.OrderFgm;


import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.List;

@Path("/fgmOrder")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface OrderFgmService {

    @POST
    @Path("/")
    String createNewOrder(OrderFgm order);

    @GET
    @Path("/{id}")
    OrderFgm findOrderById(@PathParam("id") String id);

    @GET
    @Path("/")
    List<OrderFgm> findOrderByCreationDate(
            @QueryParam("begin") Date begin,
            @QueryParam("end") Date end,
            @QueryParam("page") Integer page,
            @QueryParam("limit") Integer limit);


    @DELETE
    @Path("/{id}")
    void removeById(@PathParam("id") String id);


//    @PUT
//    @Path("/state")
//    String updateOrderSate(@FormParam("state") OrderState state);


}
