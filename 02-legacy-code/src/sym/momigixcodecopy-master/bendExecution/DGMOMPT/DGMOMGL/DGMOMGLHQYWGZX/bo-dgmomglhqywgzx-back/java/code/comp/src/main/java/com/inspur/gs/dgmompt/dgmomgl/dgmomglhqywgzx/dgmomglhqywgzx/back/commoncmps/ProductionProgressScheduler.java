package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps.vo.ProductionProgressVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils.LogUtil;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils.SendHttpUtil;

import java.util.List;

/**
 * 生产进度推送到一体化平台 定时任务
 */
public class ProductionProgressScheduler {
    //测试环境
    public static final String BATCH_SYN_CS_URL = "http://10.81.132.3:9292/com.dec.rnd.nplm.rest.taskboardBatchTaskProgress";
    //正式环境
    public static final String BATCH_SYN_ZS_URL = "http://10.81.132.80:9292/com.dec.rnd.nplm.rest.taskboardBatchTaskProgress";

    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
            bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        }
        return bqlExecuter;
    }

    public void ProductionProgressScheduler(String parm) {
        try {
            System.out.println(parm);
            List<ProductionProgressVo> list = getBqlExecuter().executeSelectStatement(parm, new BaseConvertToList<ProductionProgressVo>() {
            });
            LogUtil.error(String.format("=====================同步生产进度到一体化平台开始，同步参数：%s====================", JSON.parseArray(JSON.toJSONString(list), ProductionProgressVo.class)));
            String responseStr = SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BATCH_SYN_ZS_URL : BATCH_SYN_CS_URL, list, null, null);
            LogUtil.error(String.format("=====================同步生产进度结果====================%s", responseStr));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}


