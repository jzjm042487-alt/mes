package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Upsert;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * 派工单列表
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class DispatchOrderWeldBe extends BaseDispatchOrderBe {
    /**
     * 工种
     */
    private String momGz;
    private String momby7;
    private String momby11;
    private String momby4;
    private String remark;
    /**
     * 支撑文件及焊材
     */
    private String momZcwjandhc;
    /**
     * 焊缝编号
     */
    private String weldNo;
    /**
     * 104焊缝配置ids
     */
    private String weldModelConfigIds;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    @TypeConversion(query = @Query(ignore = true), upsert = @Upsert(ignore = true))
    private String processSerialNumberView;
    /**
     * 控制点
     */
    private String qcPointType;
    @TypeConversion(query = @Query(ignore = true), upsert = @Upsert(ignore = true))
    private String weldContext;
    /**
     * 是否有焊缝
     */
    @TypeConversion(query = @Query(ignore = true), upsert = @Upsert(ignore = true))
    private Boolean hasWeld = false;
    /**
     * 是否探伤
     */
    @TypeConversion(query = @Query(ignore = true), upsert = @Upsert(ignore = true))
    private Boolean hasTs = false;

    public Boolean getHasTs() {
        return StringUtils.isNotBlank(this.momGz) && this.momGz.contains("探伤") && "0".equals(this.qcPointType);
    }

    public String getProcessSerialNumberView() {
        return StringUtils.isNotBlank(momby4) ? processSerialNumber + "-" + momby4 : processSerialNumber;
    }

    /**
     * 自定义自然排序比较器，支持处理 "1", "1-2", "4-2" 等混合格式
     */
    public static int compareNatural(String s1, String s2) {
        if (s1 == null) return s2 == null ? 0 : -1;
        if (s2 == null) return 1;

        // 将字符串按连字符或空格等拆分成片段
        String[] parts1 = s1.split("[- ]");
        String[] parts2 = s2.split("[- ]");

        int i = 0;
        while (i < parts1.length && i < parts2.length) {
            String p1 = parts1[i];
            String p2 = parts2[i];

            // 如果两部分都是数字，转为数字对比
            if (p1.matches("\\d+") && p2.matches("\\d+")) {
                int num1 = Integer.parseInt(p1);
                int num2 = Integer.parseInt(p2);
                if (num1 != num2) {
                    return Integer.compare(num1, num2);
                }
            } else {
                // 如果是字母或混合，用普通字符串对比
                int comp = p1.compareTo(p2);
                if (comp != 0) return comp;
            }
            i++;
        }

        // 如果前面的段都一样，短的排在前面（例如 "1" 排在 "1-2" 前面）
        return Integer.compare(parts1.length, parts2.length);
    }
}
