package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo;

import lombok.Data;

/**
 * @author LJ
 * @date 2023/8/19$
 * @see
 */

@Data
public class MaterialQueryVo {
    private String momhouseid;//仓库id
    private String mommaterialname;//物料名称
    private String mommaterialcode;//物料编号
    private String momweldingmaterialgrade;//牌号
    private String momspecifications;//规格
    private String mominspectioncode;//检验编码
    private String[] momdistributiontimes;//发放时间
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量


}
