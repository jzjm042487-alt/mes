package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.TubeStatisticsPage;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.TubeStatisticsQo;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection.Hk;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection.WorkshopSectionDto;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection.WorkshopSectionEditPVo;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection.WorkshopSectionQo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年11月13日 19:24
 */
@Path("/workshopSection")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface WorkshopSectionService {

    @POST
    @Path("/updateHk")
    void updateHk(@RequestBody List<Hk> hks);

    @POST
    @Path("/updateWorkshopSectionDetail")
    void updateWorkshopSectionDetail(@RequestBody List<WorkshopSectionDto> workshopSectionDtos);

    @POST
    @Path("/queryWorkshopSectionDetail")
    List<WorkshopSectionEditPVo> queryWorkshopSectionDetail(@RequestBody WorkshopSectionQo workshopSectionQo);

    @POST
    @Path("/queryTubeStatistics")
    TubeStatisticsPage queryTubeStatistics(@RequestBody(required = false) TubeStatisticsQo tubeStatisticsQo);
}
