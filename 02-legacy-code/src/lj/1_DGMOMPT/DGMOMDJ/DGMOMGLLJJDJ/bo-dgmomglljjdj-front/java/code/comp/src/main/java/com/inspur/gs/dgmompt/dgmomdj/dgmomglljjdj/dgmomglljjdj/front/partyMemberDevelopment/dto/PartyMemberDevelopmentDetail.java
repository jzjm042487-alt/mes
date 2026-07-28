package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.dto;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/26$
 * @see
 */
@Data
public class PartyMemberDevelopmentDetail {
    /**
     * 主键
     */
    private String id;
    /**
     * 父级id
     */
    private String parentId;
    /**
     * 对应流程id
     */
    private String momCorrespondProcessId;
    /**
     * 对应流程名称
     */
    private String momCorrespondProcessName;
    /**
     * 创建时间
     */
    private String momAddTime;
    /**
     * 创建人员
     */
    private String momAddPerson;
    /**
     * 附件id
     */
    private String momAttachmentId;
}
