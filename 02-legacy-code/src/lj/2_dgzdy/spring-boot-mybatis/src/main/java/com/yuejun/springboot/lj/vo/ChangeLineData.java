package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.ExtensionData;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/9/21$
 * @see
 */
@Data
public class ChangeLineData {
    private String id;
    private String eid;
    private String componentdrawingnumber;
    private BigDecimal momchangeoverqty;
    private String momblankinglistid;
    private String momspellingid;
    private String momdispatchlistid;
    private String momdispatchingdetailorderid;
    private ExtensionData extensionData;
}
