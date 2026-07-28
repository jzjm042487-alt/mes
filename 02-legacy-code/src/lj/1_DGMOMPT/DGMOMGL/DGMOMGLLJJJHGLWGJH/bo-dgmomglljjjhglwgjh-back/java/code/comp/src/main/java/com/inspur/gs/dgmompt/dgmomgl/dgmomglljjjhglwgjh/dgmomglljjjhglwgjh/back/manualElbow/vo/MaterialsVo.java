package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.vo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.entity.MaterialsData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.util.IsUse;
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
    @IsUse(value = 3)
    private boolean MOMCONVERSIONSEQ1;
    private List<MaterialsData> materialsData;
    private String status;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量


}
