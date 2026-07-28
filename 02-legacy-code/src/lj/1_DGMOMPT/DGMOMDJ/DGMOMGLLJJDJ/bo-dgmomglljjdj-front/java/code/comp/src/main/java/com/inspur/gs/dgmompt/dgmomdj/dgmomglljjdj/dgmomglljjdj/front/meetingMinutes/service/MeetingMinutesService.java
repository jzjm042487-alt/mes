package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.service;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto.MeetingMinutes;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto.MeetingMinutesDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Api(tags = "会议纪要")
//@Path("/api/dgmompt/dgmomgl/v1.0/meetingMinutes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MeetingMinutesService {
    /**
     * 修改会议纪要
     *
     * @param minutesList
     * @return
     */
    @POST
    @Path("/addMeetingMinutes")
    public Result<?> updateMeetingMinutes(@RequestBody List<MeetingMinutes> minutesList);
    /**
     * 查询会议纪要
     *
     * @param dto
     * @return
     */
    @POST
    @Path("/queryMeetingMinutes")
    public Result<?> queryMeetingMinutes(@RequestBody MeetingMinutesDto dto);
}
