//
//                       _oo0oo_
//                      o8888888o
//                      88" . "88
//                      (| -_- |)
//                      0\  =  /0
//                    ___/`---'\___
//                  .' \\|     |// '.
//                 / \\|||  :  |||// \
//                / _||||| -:- |||||- \
//               |   | \\\  -  /// |   |
//               | \_|  ''\---/''  |_/ |
//               \  .-\__  '-'  ___/-. /
//             ___'. .'  /--.--\  `. .'___
//          ."" '<  `.___\_<|>_/___.' >' "".
//         | | :  `- \`.;`\ _ /`;.`/ - ` : | |
//         \  \ `_.   \_ __\ /__ _/   .-` /  /
//     =====`-.____`.___ \_____/___.-`___.-'=====
//                       `=---='
//
//
//     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
//
//               佛祖保佑         永无BUG
//               佛曰：
//               写字楼里写字间，写字间里程序员；
//               程序人员写程序，又拿程序换酒钱。
//               酒醒只在网上坐，酒醉还来网下眠；
//               酒醒酒醉日复日，网上网下年复年。
//               但愿老死电脑间，不愿鞠躬老板前；
//               奔驰宝马贵者趣，公交自行程序员。
//               别人笑我太疯癫，我笑自己命太贱；
//               不见满街漂亮妹，哪个归得程序员？
package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.Map;

/**
 * @author: liuzhengjian
 * @date: 2020/9/19 6:21 下午
 * @description: 数据同步服务 发布Restful接口
 */
@Path("/SyncDataController")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface SyncDataService {

    /**
     * ==========================================fgm=======================================
     * @param disDataStr: 传入的数据参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/9/19 7:46 下午
     * @description: 1.MDM-IGIX-组织机构（行政视图）
     */
    @POST
    @Path("/syncOrgBasicInfo")
    ResultDTO syncOrgBasicInfo(@RequestBody DisDataStrsDTO<OrgDisDataStrDTO> disDataStr);


    /**
     * @param disDataStr: 传入的数据参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/9/29 3:16 下午
     * @description: 3.MDM-IGIX-内部人员（劳动关系）
     */
    @POST
    @Path("syncEmpBasicInfo")
    ResultDTO syncEmpBasicInfo(@RequestBody DisDataStrsDTO<EmpBasicInfoDisDataStrDTO> disDataStr);




    /**
     * @param disDataStr: 传入的数据参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/9/28 3:26 下午
     * @description: 2.MDM-IGIX-组织机构（成本中心）
     */
    @POST
    @Path("syncOrgCostCenterInfo")
    ResultDTO syncOrgCostCenterInfo(@RequestBody DisDataStrsDTO<OrgCostCenterDisDataStrDTO> disDataStr);



    /**
     * @param disDataStr: 传入的数据参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/10/8 9:35 上午
     * @description: 4.MDM-IGIX-内部人员（扩展信息）
     */
    @POST
    @Path("syncEmpLevelInfo")
    ResultDTO syncEmpLevelInfo(@RequestBody DisDataStrsDTO<EmpLevelInfoDisDataStrDTO> disDataStr);

    /**
     * @param disDataStr: 传入的数据参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/10/9 10:13 上午
     * @description: 5.MDM-IGIX-外部人员
     */
    @POST
    @Path("syncEmpOutsideInfo")
    ResultDTO syncEmpOutsideInfo(@RequestBody DisDataStrsDTO<EmpOutsideInfoDisDataStrDTO> disDataStr);

    /**
    * @Description: 6.MDM-IGIX-内部人员（工作关系）
    * @Param: [disDataStr]
    * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
    * @Author: LiuXu
    * @Date: 2022/4/6
    */
    @POST
    @Path("syncEmpWorkInfo")
    ResultDTO syncEmpWorkInfo(@RequestBody DisDataStrsDTO<EmpWorkInfoDisDataStrDTO> disDataStr);

    /**
     * @Description: 6.MDM-IGIX-往来单位扩展信息推送接口
     * @Param: [Parameters]
     * @Author: zhangke
     * @Date: 2022/6/25
     */
    @POST
    @Path("syncPartnerExtendInfo")
    ResultDTO syncPartnerExtendInfo(@RequestBody DisDataStrsDTO<Map<String,Object>> jsonData);

    /**
     * @Description: 6.MDM-IGIX-银行字典推送接口
     * @Param: [Parameters]
     * @Author: zhangke
     * @Date: 2022/6/25
     */
    @POST
    @Path("syncBanksInfo")
    ResultDTO syncBanksInfo(@RequestBody DisDataStrsDTO<Map<String,Object>> jsonData);

    /**
     * @author: YuGuangLu
     * @date: 2021/11/24 20:13 下午
     * @description: 5.MDM-IGIX-基本信息推送接口
     */
    @POST
    @Path("syncPartnerInfo")
    ResultDTO syncPartnerInfo(@RequestBody DisDataStrsDTO<PartnerDisDataStrDTO> disDataStr);


    /**
     * @author: YuGuangLu
     * @date: 2022/06/25 16:07 下午
     * @description: 6.MDM-IGIX-往来单位-银行账号信息推送接口
     */
    @POST
    @Path("syncBankInfo")
    ResultDTO syncBankAccountsInfo(@RequestBody DisDataStrsDTO<Map<String,Object>> mapList);

    /**
     * @author: Park
     * @date: 2023/04/24 20:13 下午
     * @description: 5.MDM-IGIX-客户开票信息
     */
    @POST
    @Path("syncCustomTaxInfo")
    ResultDTO syncCustomTaxInfo(@RequestBody DisDataStrsDTO<CustomTaxInfoStrDTO> disDataStr);

    /**
     * @author: Park
     * @date: 2023/04/24 20:13 下午
     * @description: 5.MDM-IGIX-物料分类信息
     */
    @POST
    @Path("syncMetailInfo")
    ResultDTO syncMetailInfo(@RequestBody DisDataStrsDTO<CustomTaxInfoStrDTO> disDataStr);

    @POST
    @Path("getUserCode")
    ResultDTO getUserCode();
}
