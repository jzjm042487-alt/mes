package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.caching.api.Cache;
import io.iec.edp.caf.caching.api.CacheManager;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.core.session.CafSession;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import io.iec.edp.caf.runtime.function.api.data.FunctionObject;
import io.iec.edp.caf.runtime.function.spi.manager.FuncFilterHolder;


import java.util.ArrayList;
import java.util.List;
public class YourFilterHolder implements FuncFilterHolder {

    private IBqlExecuter bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);


    @Override
    public String holderName() {
        System.out.println("=============系统初始化中===============");
        System.out.println("=============系统初始化中===============");
        System.out.println("=============系统初始化中===============");
        System.out.println("=============系统初始化中===============");
        System.out.println("=============系统初始化中===============");
        return "your-holder-name";
    }

    @Override
    public List<FunctionObject> doFilter(List<FunctionObject> entities) {
//        //获取CacheManager的Bean并注入
//        CacheManager cacheManager = SpringBeanUtils.getBean(CacheManager.class);
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        System.out.println("=============点击打开菜单===============");
//        System.out.println("=============点击打开菜单===============");
//        System.out.println("=============点击打开菜单===============");
//        System.out.println("=============点击打开菜单===============");
//        System.out.println("=============点击打开菜单===============");
//        Cache cache = cacheManager.getCache("FgmCache");
//        if(curSession!=null){
//            String userId = curSession.getUserId();
//            if(userId != null){
//                //查询用户所在公司或车间的数据库信息；
//                List<String> entityIds = new ArrayList<String>();
//                entityIds.add("e84f01ae-7c09-43a2-b87b-286278a601f7");
//                String bql = "";
//                List<DynamicResultRow> resultRows = bqlExecuter.executeSelectStatement(bql,entityIds);
//                for(DynamicResultRow resultRow:resultRows){
//                    System.out.println(resultRow.getValues().get(0).toString());
//                }
////                cache.put(userId+"URL","jdbc:oracle:thin:@10.81.132.32:1521:ORCL");
////                cache.put(userId+"USERNAME","bfdev0");
////                cache.put(userId+"PASSWORD","aaaaaa");
////                cache.put(userId+"DRIVER_CLASSNAME","oracle.jdbc.driver.OracleDriver");
//            }
//        }
        //过滤菜单数据，入参是已经权限过滤后的菜单数据
        return entities;
    }



}
