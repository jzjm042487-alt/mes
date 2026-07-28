package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name HoleComponentMainVo
 * @title null.java
 * @Date 2024:03:26 14:27:02
 **/
@Data
public class HoleComponentMainVo {

    private String ID;

    private String MOMJOBNUMBER;

    private String MOMPARTSDRAWINGNUMBER;

    private String MOMPARTSDRAWINGNAME;

    private String MOMPROJECTNAME;

    private String MOMPROJECTPLAN;

    private String MOMPLANNSTARTTIME;

    private String MOMPLANNENDTIME;

    private BigDecimal PLANNUMBER;

    private BigDecimal COMPLETENUMBER;

    private BigDecimal TOTALCOUNT;
}
