package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.vo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.entity.ShortTubeSorting;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/17$
 * @see
 */
@Data
public class ShortTubeSortingVo {
    //数据
    private List<ShortTubeSorting> list;
    //总数
    private BigDecimal total;
    //当前数
    private BigDecimal current;
    //条数
    private BigDecimal limit;

}
