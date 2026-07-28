package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomLxComponentSpelling;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.LayoutDetails;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.ProcessTemplate;
import lombok.Data;

import java.util.List;

@Data
public class BarrelDischargeVo {
    /**
     * 排料明细表数据
     */
    private LayoutDetails layoutDetail;
    private DgMomLxComponentSpelling spelling;
    /**
     * 标准工序模板主表
     */
    private ProcessTemplate tsprocessTemplate;
    /**
     * 筒节工序模板主表
     */
    private ProcessTemplate tjprocessTemplate;
}
