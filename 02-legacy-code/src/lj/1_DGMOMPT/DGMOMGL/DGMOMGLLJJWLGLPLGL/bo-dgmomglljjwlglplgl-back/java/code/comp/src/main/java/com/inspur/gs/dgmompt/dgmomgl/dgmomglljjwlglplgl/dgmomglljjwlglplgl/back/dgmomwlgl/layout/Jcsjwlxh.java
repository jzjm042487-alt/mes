package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import lombok.Data;

/**
 * @author guozy
 * @title: Jcsjwlxh
 * @projectName code
 * @Description 物料消耗
 * @date 2024年01月09日 16:00
 */
@Data
public class Jcsjwlxh {
    private String id;
    /**
     * 工艺路线明细ID
     */
    private String MomProcessRouteDetailId;
    /**
     * 零件清单ID
     */
    private String MomComponentId;
    /**
     * 总消耗数量
     */
    private String MomTotalNumber;
    /**
     * 单件消耗数量
     */
    private String MomSingleNumber;
    /**
     * 备用字段10
     */
    private String MomBy10;
    /**
     * 数据所属车间
     */
    private String WorkshopId;
    /**
     * 工号
     */
    private String MOMJOBNUMBER;
    /**
     * 部件号
     */
    private String MOMPARTSDRAWINGNUMBER;
    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWINGNO;
    /**
     * 编码
     */
    private String MOMCODE;
}
