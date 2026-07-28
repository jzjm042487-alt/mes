package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;


import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Upsert;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;

/**
 * 工序
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class ProcessCompare {
    /**
     * 当前版本号
     */
    private String curVersion;
    private String momFileNumbers;
    private String upgradeMomFileNumbers;
    private String routeDetailId;
    private String upgradeRouteDetailId;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序内容
     */
    private String processContent;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 升版工序名称
     */
    private String upGradedProcessName;
    /**
     * 升版工序内容
     */
    private String upGradedProcessContent;
    /**
     * 升版工序编码
     */
    private String upGradedProcessNo;
    /**
     * 一体化工序序号
     */
    private String ythgxxh;
    /**
     * 升版一体化工序序号
     */
    private String upGradedYthgxxh;

    /**
     * 工序序号
     */
    @TypeConversion(query = @Query(target = Integer.class, source = BigDecimal.class))
    private Integer processSerialNumber;

    /**
     * 控制点
     */
    private String qcPointType;
    /**
     * 准接工时
     */
    private String quasiManHour;
    /**
     * 单件工单
     */
    private String singleManHour;
    /**
     * 定额工时
     */
    private String baseTotalManHour;
    /**
     * 工种
     */
    private String momGz;
    /**
     * 工装图号
     */
    private String momGzth;
    /**
     * 设备
     */
    private String momSb;
    /**
     * wps号
     */
    private String momZcwjandhc;


    /**
     * 升版工序序号
     */
    private Integer upGradedProcessSerialNumber;
    /**
     * 升版工种
     */
    private String upGradedMomGz;
    /**
     * 升版工装图号
     */
    private String upGradedMomGzth;
    /**
     * 升版设备
     */
    private String upGradedMomSb;
    /**
     * 升版wps号
     */
    private String upGradedMomZcwjandhc;

    /**
     * 升版准节工时
     */
    private String upGradedQuasiManHour;
    /**
     * 升版准节工时
     */
    private String upGradedSingleManHour;
    /**
     * 升版定额工时
     */
    private String upGradedBaseTotalManHour;
    /**
     * 升版版本号
     */
    private String upGradedVersion;
    /**
     * 升版控制点
     */
    private String upGradedQcPointType;
    @TypeConversion(query = @Query(ignore = true),upsert = @Upsert(ignore = true))
    private String shortWorkshopName;
    /**
     * 状态(0:相同,1:不同,2:新增,3:删除)
     */
    private Integer status = 0;


    public String safe(String v) {
        return StringUtils.isBlank(v) ? "" : v;
    }

    public String buildKey() {
        return StringUtils.isNotBlank(this.getYthgxxh()) && "104".equals(this.getShortWorkshopName()) ? String.join("@",
                safe(this.getYthgxxh())/*,
                safe(this.getProcessNo())*/
        ) : String.join("@",
                        safe(this.getProcessNo())/*,
                        safe(this.getProcessName()),
                        safe(String.valueOf(this.getProcessSerialNumber()))*/
                );
    }

    public String[] splitProcessKey(String processKey) {
        return processKey.split("@");
    }


}
