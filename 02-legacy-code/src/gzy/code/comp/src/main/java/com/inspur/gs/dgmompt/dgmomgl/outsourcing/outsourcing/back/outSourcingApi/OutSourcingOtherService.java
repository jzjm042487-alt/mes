package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto.LjqtQo;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo.LjqtVo;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo.ZcqtVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2025年04月25日 10:47
 */
@Path("/os")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface OutSourcingOtherService {

    @POST
    @Path("/query/ljqt")
    List<LjqtVo> queryLjqt(@RequestBody LjqtQo ljqtQo);
    @POST
    @Path("/query/zcqt")
    List<ZcqtVo> queryZcqt(@RequestBody LjqtQo ljqtQo);

}
