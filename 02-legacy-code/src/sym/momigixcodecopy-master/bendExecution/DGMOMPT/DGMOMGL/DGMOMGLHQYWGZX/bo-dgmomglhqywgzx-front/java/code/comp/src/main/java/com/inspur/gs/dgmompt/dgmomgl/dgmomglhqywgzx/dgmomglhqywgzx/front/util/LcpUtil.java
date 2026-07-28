package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

public class LcpUtil {

    public static IStandardLcp getLcpByMetaId(String metaId) {
        ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        return lcpFactory.createLcpByBEId(metaId);
    }
}
