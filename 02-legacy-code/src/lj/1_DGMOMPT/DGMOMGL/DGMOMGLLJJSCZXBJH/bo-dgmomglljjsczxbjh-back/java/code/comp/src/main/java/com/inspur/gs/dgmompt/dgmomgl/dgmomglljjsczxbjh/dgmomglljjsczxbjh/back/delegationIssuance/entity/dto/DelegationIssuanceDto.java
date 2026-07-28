package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.dto;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PublicEntity;
import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/18$
 * @see
 */
@Data
public class DelegationIssuanceDto extends PublicEntity {
    //工单号
    private String jobNumber;
    //部件图号
    private String partDrawingNumber;
    //委托下发状态
    private String delegateIssue;
    /**
     * 流程号
     */
    private String assemblyBatchNo;
    /**
     * 焊缝类型
     */
    private String weldTypeName;
    /**
     * 零件图号
     */
    private String pDrawingNumber;

    /**
     * 委托id
     */
    private String entrustId;
}
