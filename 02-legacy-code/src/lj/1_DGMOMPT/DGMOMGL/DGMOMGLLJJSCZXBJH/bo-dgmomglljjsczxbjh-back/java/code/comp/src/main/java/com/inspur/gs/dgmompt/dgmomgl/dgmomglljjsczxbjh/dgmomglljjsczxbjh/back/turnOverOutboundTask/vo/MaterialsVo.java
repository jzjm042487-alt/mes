package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.vo;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity.MaterialsData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.IsUse;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@Data
public class MaterialsVo {
    /**
     * 工号
     */
    @IsUse(value = 1)
    private String MOMJOBNUMBER;
    /**
     * 部件图号
     */
    @IsUse(value = 1)
    private String MOMPARTDRAWNO;
    /**
     * 是否转序
     */
    @IsUse(value = 2)
    private String MOMCONVERSIONSEQ1;
    @IsUse(value = 4)
    private String momlength;
    private List<MaterialsData> materialsData;
    private String status;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量


}
