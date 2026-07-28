package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import io.iec.edp.caf.boot.context.CAFContext;
import lombok.Data;
import org.apache.commons.collections.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class ExternalQcReportDto {
    /**
     * 报工人Id或用户名
     */
    private List<String> reportWorkerIds;
    /**
     * 自定义报工时间
     */
    private String qcReportingDate;
    /**
     * 备注
     */
    private String remark;
    /**
     * 报工明细
     */
    private List<ExternalQcReportDetailDto> qcReportDetail;

    public List<String> getReportWorkerIds() {
        if (CollectionUtils.isEmpty(reportWorkerIds)) {
            reportWorkerIds = new ArrayList<>();
            reportWorkerIds.add(CAFContext.current.getUserId());
        }
        return reportWorkerIds;
    }
}
