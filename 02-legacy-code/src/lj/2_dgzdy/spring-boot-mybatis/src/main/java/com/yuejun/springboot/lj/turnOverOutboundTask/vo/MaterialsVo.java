package com.yuejun.springboot.lj.turnOverOutboundTask.vo;

import com.yuejun.springboot.lj.turnOverOutboundTask.entity.MaterialsData;
import com.yuejun.springboot.lj.util.IsUse;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@ApiModel("料单vo")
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
