package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class QcUser {
    /**
     * 班组名称
     */
    private String teamName;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户编码
     */
    private String userCode;

    /**
     * 用户ID
     */
    private String userId;

}
