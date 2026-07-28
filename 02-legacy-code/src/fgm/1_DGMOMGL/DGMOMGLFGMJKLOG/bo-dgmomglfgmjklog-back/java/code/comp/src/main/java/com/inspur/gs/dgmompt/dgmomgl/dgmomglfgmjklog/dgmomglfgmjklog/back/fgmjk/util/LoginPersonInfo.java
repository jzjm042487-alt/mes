package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ConstantAllocation;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.core.session.CafSession;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;

import javax.ws.rs.core.HttpHeaders;


/**
 * 获取登录用户的信息；
 */
public class LoginPersonInfo {

    public static String getLoginPersonCode() {
        String code = "momAdmin";
        CafSession curSession = CAFContext.current.getCurrentSession();
        if (curSession != null) {
            code = curSession.getUserCode();
        }
        return code;
    }
    public static String getLoginPersonInfo() {
        String username = "冯光明";
        CafSession curSession = CAFContext.current.getCurrentSession();
        if (curSession != null) {
            username = curSession.getUserName();
        }
        return username;
    }

    public static String getLoginPersonInfoPlus(HttpHeaders headers) {
        String username = "冯光明";
        // 从 headers 中获取 operator
        String operator = headers.getHeaderString("operator");
        if(operator == null || operator.trim().isEmpty()){
            CafSession curSession = CAFContext.current.getCurrentSession();
            if (curSession != null) {
                username = curSession.getUserName();
            }
        }else{
            username = operator;
        }
        return username;
    }

    public static String getLoginPersonOrganizationID() {
        String sysorgid = "G50081832";
        CafSession curSession = CAFContext.current.getCurrentSession();
        if (curSession != null) {
            sysorgid = curSession.getSysOrgId();
        }
        return sysorgid;
    }

    public static String getLoginPersonOrganizationIDAndFactoryId() throws BaseException {
        String dataAuthResultFilter = "可查看的车间ID";
        try {

            DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
            DataPermissionQueryFilter x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), ConstantAllocation.DATA_AUTH);
            dataAuthResultFilter = x.getDataAuthResultFilter();
            //System.out.println(dataAuthResultFilter);
            //SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where
            // (  (ID in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6','14720016-072c-4752-8a16-d37d1ad866af','ba78a506-8f9f-49d3-8632-e548746c7b56')) )
            dataAuthResultFilter = dataAuthResultFilter.replaceAll("SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  \\(  \\(ID in \\(", "").replaceAll("\\)\\) \\)", "");
            //'27c506db-db09-4e6d-a44e-02eaa9eb41e6','14720016-072c-4752-8a16-d37d1ad866af','ba78a506-8f9f-49d3-8632-e548746c7b56'
        } catch (Exception e) {
            e.printStackTrace();
            throwException("获取数据权限异常！！！", -1);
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
