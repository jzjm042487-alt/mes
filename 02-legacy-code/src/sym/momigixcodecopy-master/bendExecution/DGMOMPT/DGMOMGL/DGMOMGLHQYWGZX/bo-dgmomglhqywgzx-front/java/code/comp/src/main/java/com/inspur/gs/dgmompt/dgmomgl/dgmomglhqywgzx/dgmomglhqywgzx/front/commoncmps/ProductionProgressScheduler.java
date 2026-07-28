package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commoncmps;

import com.inspur.edp.dxc.spi.components.BaseCustomValidateComponent;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commoncmps.vo.ProductionProgressVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.SendHttpUtil;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.List;

public class ProductionProgressScheduler extends BaseCustomValidateComponent {
    public void ProductionProgress() {

    }
    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
            bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        }
        return bqlExecuter;
    }
    public void productionProgress(String parm) {
        try {
            List<ProductionProgressVo> list = getBqlExecuter().executeSelectStatement(parm, new BaseConvertToList<ProductionProgressVo>() {
            });
            String responseStr = SendHttpUtil.sendHttpPost("http://10.81.132.3:9292/com.dec.rnd.nplm.rest.taskboardBatchTaskProgress", list, null, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}