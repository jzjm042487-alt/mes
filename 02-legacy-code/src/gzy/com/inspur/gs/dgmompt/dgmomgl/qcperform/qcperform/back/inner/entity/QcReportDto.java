package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import io.iec.edp.caf.boot.context.CAFContext;
import lombok.Data;
import org.apache.commons.collections.CollectionUtils;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class QcReportDto {
    /**
     * 材质
     */
    private String mrl;
    /**
     * 检查项次 1:有 2:无
     */
    private String hasCheckItems;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * id(探伤质检任务ID、普通质检任务ID)
     */
    private String id;
    /**
     * 报工人Id(多个用逗号隔开)
     */
    private List<String> reportWorkerIds;
    /**
     * 数据默认值ID
     */
    private String qdtDefaultId;
    private String actualStandardName;
    private String actualStandardId;
    /**
     * 零件分批ID
     */
    private String batchOrderId;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified = "0";
    /**
     * 自定义报工时间
     */
    private String qcReportingDate;
    /**
     * 片位明细ID(多个用逗号隔开) 探伤质检任务不传值
     */
    private List<String> sliceBitIds;
    /**
     * 录入的质检内容集合
     */
    private List<QcTypeInResult> qcTypeInResults;
    /**开始时间*/
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date beginDate;
    /**结束时间*/
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date endDate;

    public List<String> getReportWorkerIds() {
        if (CollectionUtils.isEmpty(reportWorkerIds)) {
            reportWorkerIds = new ArrayList<>();
            reportWorkerIds.add(CAFContext.current.getUserId());
        }
        return reportWorkerIds;
    }
}
