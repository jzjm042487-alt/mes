package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskGroup {

    /**
     * 焊缝ID
     */
    private String weldId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partDrawingNumber;
    private String weldCodes;

}
