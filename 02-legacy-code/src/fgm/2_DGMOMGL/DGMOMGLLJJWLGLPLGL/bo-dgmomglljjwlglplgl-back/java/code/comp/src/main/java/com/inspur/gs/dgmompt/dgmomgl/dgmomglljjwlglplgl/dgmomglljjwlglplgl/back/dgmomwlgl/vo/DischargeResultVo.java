package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.BlankingSheetTemp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.CuttingPipeTemp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.SharedSegment;

import java.util.List;

public class DischargeResultVo {
    private List<BlankingSheetTemp> blankingSheetList;
    private List<CuttingPipeTemp> cuttingPipeList;
    private List<SharedSegment> sharedSegmentList;

    public List<BlankingSheetTemp> getBlankingSheetList() {
        return blankingSheetList;
    }

    public void setBlankingSheetList(List<BlankingSheetTemp> blankingSheetList) {
        this.blankingSheetList = blankingSheetList;
    }

    public List<CuttingPipeTemp> getCuttingPipeList() {
        return cuttingPipeList;
    }

    public void setCuttingPipeList(List<CuttingPipeTemp> cuttingPipeList) {
        this.cuttingPipeList = cuttingPipeList;
    }

    public List<SharedSegment> getSharedSegmentList() {
        return sharedSegmentList;
    }

    public void setSharedSegmentList(List<SharedSegment> sharedSegmentList) {
        this.sharedSegmentList = sharedSegmentList;
    }
}
