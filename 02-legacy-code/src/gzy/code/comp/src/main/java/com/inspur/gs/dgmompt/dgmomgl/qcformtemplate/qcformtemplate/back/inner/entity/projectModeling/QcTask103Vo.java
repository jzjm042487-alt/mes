package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

import java.util.Map;
import java.util.Objects;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTask103Vo {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 1:成排弯曲面探伤   2：绕焊区域探伤  :3：火工弯探伤
     */
    private String type;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 母材材质
     */
    private String baseMetal;
    /**
     * 母材外径
     */
    private String baseMetalDiameter;
    /**
     * 母材壁厚
     */
    private String baseMetalThickness;
    /**
     * 子材材质
     */
    private String sonMetal;
    /**
     * 子材外径
     */
    private String sonMetalDiameter;
    /**
     * 子材壁厚
     */
    private String sonMetalThickness;
    /**
     * 焊缝类型名称
     */
    private String weldTypeName;
    /**
     * 弯曲角度
     */
    private String packageNo;

    public void setTypeByProcessNo(String processNo) {
        if ("M211011314".equals(processNo)) {
            this.type = "2";
        } else if ("M132301311".equals(processNo)) {
            this.type = "3";
        } else if ("M132301310".equals(processNo)) {
            this.type = "1";
        }
    }

    public void setBaseMrlMsg(String momLevelCode, Map<String, QcTask103VoMrl> levelCode2Mrl) {
        QcTask103VoMrl qcTask103VoMrl = levelCode2Mrl.get(momLevelCode);
        if (Objects.nonNull(qcTask103VoMrl)) {
            this.baseMetal = qcTask103VoMrl.getBaseMetal();
            this.baseMetalDiameter = qcTask103VoMrl.getBaseMetalDiameter();
            this.baseMetalThickness = qcTask103VoMrl.getBaseMetalThickness();
        }
    }

    public void setSubMrlMsg(String momLevelCode, Map<String, QcTask103VoMrl> levelCode2SubMrl) {
        QcTask103VoMrl qcTask103VoMrl = levelCode2SubMrl.get(momLevelCode);
        if (Objects.nonNull(qcTask103VoMrl)) {
            this.sonMetal = qcTask103VoMrl.getSonMetal();
            this.sonMetalDiameter = qcTask103VoMrl.getSonMetalDiameter();
            this.sonMetalThickness = qcTask103VoMrl.getSonMetalThickness();
        }
    }
}
