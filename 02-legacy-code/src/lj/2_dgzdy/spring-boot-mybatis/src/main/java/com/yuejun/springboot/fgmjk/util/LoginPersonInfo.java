package com.yuejun.springboot.fgmjk.util;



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
        gcIds.add("27c506db-db09-4e6d-a44e-02eaa9eb41e6");  //101联箱轻容分厂
//        gcIds.add("a25ba54e-3a09-479b-aaff-d6b4181bce86");  //104
//        gcIds.add("3192aa47-9441-44ad-b494-87a3d17d3c9a");  //106
//          gcIds.add("afcd26b9-4103-485f-8c31-12ea8964feed");  //201
        String dataAuthResultFilter = StringUtils.conversionDataForIn(gcIds.stream().collect(Collectors.joining(",")));
//        String dataAuthResultFilter = "SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  (  (ID in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6','14720016-072c-4752-8a16-d37d1ad866af','ba78a506-8f9f-49d3-8632-e548746c7b56')) )";
        try {
//            DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
//            DataPermissionQueryFilter x=null;
//            if(IpConfig.getIp().equals("10.81.132.33")||IpConfig.getIp().equals("10.81.132.30"))
//                x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
//            else
//                x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "通过当前登录用户所属工厂过滤");
//            dataAuthResultFilter = x.getDataAuthResultFilter();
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
