package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk;

public class ConstantAllocation {




//    /**
//     * 102(32)  权限控制
//     */
//    public static final String DATA_AUTH = "通过当前登录用户所属工厂过滤";



    /**
     *
     * 同步任务给，下料软件；
     *
     *
     */
    public static final String  GETNESTPLAN = "com.dec.mfg.xs.api.getNestplan";


    /**
     * 103(33)  权限控制
     */
    public static final String DATA_AUTH = "AuthByWs";




    //接长计划的权限控制
    //接长计划的权限控制

//    /**
//     * IGIX服务地址
//     */
//
    public static final String JKADDRESS = "http://10.81.132.33:5200";

//      public static final String JKADDRESS = "http://10.81.132.32:5200";



    /**
     * 数据库地址
     */
    public static final String ORACLE_JDBC_INFO32 = "jdbc:oracle:thin:@10.81.132.32:1521:ORCL";


    /**
     * 数据库地址
     */
    public static final String ORACLE_JDBC_INFO_NEW_31 = "jdbc:oracle:thin:@192.168.132.31:1521:ORCL";




    /**
     * 工艺路线生成接口
     *   fgm
     */

    public static final String GYLXJKDZ = "http://10.81.132.31:6300";




    /**
     * ESB接口地址；测试环境
     */
//    public static final String ESB = "http://10.81.132.3:9292";




    /**
     * APS接口地址；
     */

    public static final String APS = "http://10.81.132.32:8104";




    /**
     * 自己接口权限参数
     */
    public static final String CAF_WEB_SESSION = "caf_web_session=MmUwODQ1YTQtODIxNy00MDg4LWFiMDktM2Y2NTRmNDMyZjhl";




    /**
     * ESB接口地址；正式环境
     */
    public static final String ESB_ZS = "http://10.81.201.80:9292";




    /**
     * 103  提交管屏任务
     */
    public static final String POSTTUBESCREENORDER = "com.dec.mfg.mdc.dg103.PostTubeScreenOrder";



    /**
     * 103 立库转库任务下发
     */
    public static final String POSTTRANSHIPPEDORDER = "com.dec.mfg.mdc.dg103.PostTranshippedOrder";


    /**
     * 103 数采库存查询
     */
    public static final String BWPUBLICQUERYAPI = "com.dec.mfg.mdc.dg103.bwPublicQueryAPI";



    /**
     * 103接长计划报工，把焊缝编码返回给集控数采接长管焊缝编码
     */

    public static final String POSTSPLICEWELDBASEORDER = "com.dec.mfg.mdc.dg103.PostSpliceWeldBaseOrder";


    /**
     * 102  103 接长计划下发给集控
     * 自动组焊线任务
     */

    public static final String POSTPRODUCTIONPLANDJX = "com.dec.mfg.mdc.dg102.PostProductionPlanDJX";


    /**
     * 102弯管计划下发
     */
    public static final String POSTPRODUCTIONPLANWGPT = "com.dec.mfg.mdc.dg102.PostProductionPlanWGPT";


    /**
     * 102 自动备料线任务下发
     */
    public static final String POSTPRODUCTIONPLANBLX = "com.dec.mfg.mdc.dg102.PostProductionPlanBLX";


    /**
     * 103 自动备料线任务下发
     */
    public static final String POSTPRODUCTIONPLANBLX103 = "com.dec.mfg.mdc.dg103.PostProductionPlanBLX";


    /**
     * 根据零件订单分批ID生成派工单地址
     */
    public static final String PGD_BY_COMPONENT_ID = "http://10.81.132.33:5200";


}
