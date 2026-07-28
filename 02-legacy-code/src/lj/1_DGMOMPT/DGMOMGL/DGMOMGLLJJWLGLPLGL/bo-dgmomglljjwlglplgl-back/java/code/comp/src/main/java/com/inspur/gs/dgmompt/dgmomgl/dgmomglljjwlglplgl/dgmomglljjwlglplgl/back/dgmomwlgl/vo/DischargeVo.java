package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DischargeResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DischargeSpelling;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/15$
 * @see
 */
public class DischargeVo {
    List<DischargeResult> dischargeResultList;
    List<DischargeSpelling> dischargeSpellingList;

    public List<DischargeResult> getDischargeResultList() {
        return dischargeResultList;
    }

    public void setDischargeResultList(List<DischargeResult> dischargeResultList) {
        this.dischargeResultList = dischargeResultList;
    }

    public List<DischargeSpelling> getDischargeSpellingList() {
        return dischargeSpellingList;
    }

    public void setDischargeSpellingList(List<DischargeSpelling> dischargeSpellingList) {
        this.dischargeSpellingList = dischargeSpellingList;
    }
}
