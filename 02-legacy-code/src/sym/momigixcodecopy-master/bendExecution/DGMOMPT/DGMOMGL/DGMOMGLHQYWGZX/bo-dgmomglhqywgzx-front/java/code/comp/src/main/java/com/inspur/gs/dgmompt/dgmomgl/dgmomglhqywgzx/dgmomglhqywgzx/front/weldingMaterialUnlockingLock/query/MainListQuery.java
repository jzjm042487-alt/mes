package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.query;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * @Author sym
 * @name MainListQuery
 * @title null.java
 * @Date 2025:06:05 14:45:00
 **/
@Data
public class MainListQuery extends QueryParamsParentDTO {
    //物料编码
    private String materialCode;
    //物料名称
    private String materialName;
    //规格
    private String specifications;
    //牌号
    private String momMark;
}
