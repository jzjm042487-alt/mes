package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Association;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.PropertyType;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BalanceBatchOrderVo {
    /**
     * 分批订单ID
     */
    private String batchOrderId;
    private String componentOrderId;
    private String outSourcingIssued = "0";
    private String gybz;
    private String partsOrderIdOther;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 工艺路线
     */
    private String routeLine;
    private String cylinderSection;
    /**
     * 工艺序号
     */
    private String seqNo;
    private String mrl;
    private String spec;
    /**
     * 需求数量
     */
    @TypeConversion(query = @Query(target = Integer.class,source = BigDecimal.class))
    private Integer qty;

    @TypeConversion(query = @Query(association = @Association(propertyType = PropertyType.COLLECTION)))
    private List<BalanceOutSourcingDataVo> balanceOutSourcingDatas;
    /**
     * 派工单
     */
    @TypeConversion(query = @Query(association = @Association(propertyType = PropertyType.COLLECTION)))
    private List<BalanceDispatchOrderVo> balanceDispatchOrders;

    public List<BalanceDispatchOrderVo> buildDefaultDos() {
        String DP = "全工序外委";
        List<BalanceDispatchOrderVo> bos = new ArrayList<>();
        BalanceDispatchOrderVo bo = new BalanceDispatchOrderVo();
        bo.setProcessSerialNumber("0");
        bo.setWorkingHours(BigDecimal.ZERO);
        bo.setProcessContent(DP);
        bo.setProcessCode(DP);
        bo.setProcessName(DP);
        bos.add(bo);
        return bos;
    }
}
