package com.yuejun.springboot.fgmjk.util;

//import io.iec.edp.caf.boot.context.CAFContext;
//import io.iec.edp.caf.core.session.CafSession;

import java.sql.Connection;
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

    public static String getLoginPersonCode() {
        String code = "momAdmin";
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        if (curSession != null) {
//            username = curSession.getUserName();
//        }
        return code;
    }

    public static String getLoginPersonOrganizationID() {
        String sysorgid = "G50081832";
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        if (curSession != null) {
//            sysorgid = curSession.getSysOrgId();
//        }
        return sysorgid;
    }

    public static String getLoginPersonOrganizationIDAndFactoryId(){
        List<String> gcIds = new ArrayList<>();
        gcIds.add("ba78a506-8f9f-49d3-8632-e548746c7b56");  //103水冷壁分厂
        //gcIds.add("14720016-072c-4752-8a16-d37d1ad866af");  //102蛇形管分厂
//        gcIds.add("27c506db-db09-4e6d-a44e-02eaa9eb41e6");  //101联箱轻容分厂
        String dataAuthResultFilter = StringUtils.conversionDataForIn(gcIds.stream().collect(Collectors.joining(",")));
//        try {
//            DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
//            DataPermissionQueryFilter x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
//            dataAuthResultFilter = x.getDataAuthResultFilter();
//            //System.out.println(dataAuthResultFilter);
//            //SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  (  (ID in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6','14720016-072c-4752-8a16-d37d1ad866af','ba78a506-8f9f-49d3-8632-e548746c7b56')) )
//            dataAuthResultFilter = dataAuthResultFilter.replaceAll("SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  \\(  \\(ID in \\(", "").replaceAll("\\)\\) \\)", "");
//        } catch (Exception e) {
//            e.printStackTrace();
//            throwException("获取数据权限异常！！！", -1);
//        }

        return dataAuthResultFilter;
    }



}



