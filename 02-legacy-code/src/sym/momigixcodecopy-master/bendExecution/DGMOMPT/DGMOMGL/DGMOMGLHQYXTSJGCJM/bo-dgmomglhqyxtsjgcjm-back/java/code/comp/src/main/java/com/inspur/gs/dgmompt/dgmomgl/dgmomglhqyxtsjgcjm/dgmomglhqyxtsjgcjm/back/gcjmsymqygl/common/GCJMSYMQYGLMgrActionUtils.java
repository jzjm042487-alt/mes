package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmsymqygl.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class GCJMSYMQYGLMgrActionUtils{
    public static void IsDelete(java.lang.String[] id,java.lang.String flag,java.lang.String[] momAreaName){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMQYGL");
        MgrActionUtils.executeCustomAction(lcp,"IsDelete",id,flag,momAreaName);
    }
}