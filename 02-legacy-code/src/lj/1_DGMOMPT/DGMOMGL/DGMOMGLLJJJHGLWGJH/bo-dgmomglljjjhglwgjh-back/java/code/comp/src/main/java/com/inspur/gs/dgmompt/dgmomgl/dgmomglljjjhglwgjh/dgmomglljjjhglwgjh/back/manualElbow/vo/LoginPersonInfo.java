package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.vo;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.util.BaseException;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.util.BaseRuntimeException;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.util.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.util.StringUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 获取登录用户的信息；
 */
public class LoginPersonInfo {

public static String getLoginPersonInfo() {
    String username = "momAdmin";
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        if (curSession != null) {
//            username = curSession.getUserName();
//        }
    return username;
}

    public static String getLoginPersonOrganizationID() {
        String sysorgid = "G50081832";
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        if (curSession != null) {
//            sysorgid = curSession.getSysOrgId();
//        }
        return sysorgid;
    }

    public static String getLoginPersonOrganizationIDAndFactoryId() {
        List<String> gcIds = new ArrayList<>();
//        gcIds.add("ba78a506-8f9f-49d3-8632-e548746c7b56");  //103水冷壁分厂
//        gcIds.add("14720016-072c-4752-8a16-d37d1ad866af");  //102蛇形管分厂
//        gcIds.add("27c506db-db09-4e6d-a44e-02eaa9eb41e6");  //101联箱轻容分厂
        String dataAuthResultFilter = StringUtils.conversionDataForIn(gcIds.stream().collect(Collectors.joining(",")));

        try {
            DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
        DataPermissionQueryFilter x=new DataPermissionQueryFilter();
//        try {
//            if(IpConfig.getIp().equals("10.81.132.33")||IpConfig.getIp().equals("10.81.132.30"))
                 x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
//                else
//                 x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "通过当前登录用户所属工厂过滤");
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException(e.getLocalizedMessage());
//        }
               dataAuthResultFilter = x.getDataAuthResultFilter();
//            //System.out.println(dataAuthResultFilter);
//            //SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  (  (ID in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6','14720016-072c-4752-8a16-d37d1ad866af','ba78a506-8f9f-49d3-8632-e548746c7b56')) )
//            dataAuthResultFilter = dataAuthResultFilter.replaceAll("SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  \\(  \\(ID in \\(", "").replaceAll("\\)\\) \\)", "");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("获取数据权限异常！！！");
        }

        return dataAuthResultFilter;
    }
    /**
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private static void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }


}
