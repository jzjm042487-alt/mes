package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.back.dgmomglljjckglhwbd.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJJCKGLHWBDMgrActionUtils{
    public static void Binding(java.lang.String[] ids,java.lang.String cid,java.lang.String kid,java.lang.String hid,java.lang.String addid){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.back.DGMOMGLLJJCKGLHWBD");
        MgrActionUtils.executeCustomAction(lcp,"Binding",ids,cid,kid,hid,addid);
    }
}