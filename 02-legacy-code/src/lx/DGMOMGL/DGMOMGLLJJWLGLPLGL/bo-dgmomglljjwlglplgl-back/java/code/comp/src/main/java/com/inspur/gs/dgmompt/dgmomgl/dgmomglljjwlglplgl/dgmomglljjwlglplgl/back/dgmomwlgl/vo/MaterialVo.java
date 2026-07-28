package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.LayoutDetails;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.MaterialDischargeRecord;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.MaterialsDischarge;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/14$
 * @see
 */
public class MaterialVo {
    private MaterialDischargeRecord materialDischargeRecord;
    private List<LayoutDetails> layoutDetailses;
    private List<MaterialsDischarge> materialsDischarger;
    /**
     * o或null:覆盖  1：追加
     */
    private String type;

    public MaterialDischargeRecord getMaterialDischargeRecord() {
        return materialDischargeRecord;
    }

    public void setMaterialDischargeRecord(MaterialDischargeRecord materialDischargeRecord) {
        this.materialDischargeRecord = materialDischargeRecord;
    }

    public List<LayoutDetails> getLayoutDetailses() {
        return layoutDetailses;
    }

    public void setLayoutDetailses(List<LayoutDetails> layoutDetailses) {
        this.layoutDetailses = layoutDetailses;
    }

    public List<MaterialsDischarge> getMaterialsDischarger() {
        return materialsDischarger;
    }

    public void setMaterialsDischarger(List<MaterialsDischarge> materialsDischarger) {
        this.materialsDischarger = materialsDischarger;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
