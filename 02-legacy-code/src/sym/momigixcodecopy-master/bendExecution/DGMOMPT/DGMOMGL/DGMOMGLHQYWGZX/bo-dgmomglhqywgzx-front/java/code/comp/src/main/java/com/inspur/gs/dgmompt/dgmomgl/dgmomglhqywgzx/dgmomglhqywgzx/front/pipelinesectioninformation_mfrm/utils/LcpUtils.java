package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

/**
 * @Author sym
 * @name LcpUtils
 * @title null.java
 * @Date 2025:05:07 17:13:01
 **/
public class LcpUtils {
    /**
     * 获取 ILcpFactory 实例并调用 createLcpByBEId 方法
     *
     * @param metaId 实体 ID
     * @return 返回 IStandardLcp 实例
     */
    public static IStandardLcp getLcp(String metaId) {
        try {
            // 获取 ILcpFactory Bean
            ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            // 调用 createLcpByBEId 方法，返回相应的 IStandardLcp 实例
            return lcpFactory.createLcpByBEId(metaId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;  // 或者返回一个默认的 IStandardLcp 实例
        }
    }
}
