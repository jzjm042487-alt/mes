package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.PageDto;
import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/28$
 * @see
 */
@Data
public class MeetingMinutesDto extends PageDto {
    /**
     * 会议主题
     */
    private String momMeetingTheme;
    /**
     * 会议时间
     */
    private String momMeetingDate;
}
