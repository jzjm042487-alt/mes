package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.ThirdParty;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.JSONUtils;

import java.sql.Connection;
import java.util.List;
import java.util.UUID;

public class ThirdPartyServiceImp implements ThirdPartyService {

    private static  String SQL = "    insert into dgmomptdgmomfgmscadatomomh (ID,MOMDATASTATE,MOMJKPARAM,MOMBY1," +
                                 "    MOMJKDIRECTION,MOMJKNAME,MOMJKSTAUE,MOMBY2,MOMCREATEEDIT_CREATEDON,MOMJKRETURN,MOMBY3) " +
                                 "    values (?,?,?,?,?,?,?,?,?,?,?)  ";


    /**
     * 产线状态同步
     * @param momLineList
     * @return
     */
    @Override
    public ReturnInfo updateLineStatus(List<MomLine> momLineList) {
        DgMomFgmScadaToMom dgMomFgmScadaToMom = new DgMomFgmScadaToMom();
        Connection conn = null;
        ReturnInfo returninfo = new ReturnInfo();
        returninfo.setCode(500);
        returninfo.setStatus(500);
        try {
            conn = JDBCUtils.getConnection();
            if (momLineList == null || momLineList.size() == 0) {
                returninfo.setError("请求参数不能为空");
                return returninfo;
            }
            for (MomLine momLine : momLineList) {
                if (momLine.getLineid() == null || momLine.getLineid().equals("")) {
                    returninfo.setError("产线ID不能为空");
                    return returninfo;
                }
                if (momLine.getLinestate() == null || momLine.getLinestate().equals("")) {
                    returninfo.setError("产线状态不能为空");
                    return returninfo;
                }
                if (momLine.getLineupdateuser() == null || momLine.getLineupdateuser().equals("")) {
                    momLine.setLineupdateuser("SCADA");
                }
                if (momLine.getLineupdatetime() == null || momLine.getLineupdatetime().equals("")) {
                    returninfo.setError("产线变更操作时间不能为空");
                    return returninfo;
                }
                System.out.println(momLine);
            }
            for (MomLine momLine : momLineList) {
                String momlinestate = "1";
                if(momLine.getLinestate().contains("运行")){
                    momlinestate = "1";
                }
                if(momLine.getLinestate().contains("暂停")){
                    momlinestate = "2";
                }
                String sql = " update dgmomptdgyjylinemanagement set momlinestate = '"+momlinestate+"' where id = '"+momLine.getLineid()+"'    ";
                JDBCUtils.update(conn,sql);
            }
            returninfo.setCode(200);
            returninfo.setStatus(200);
            returninfo.setContent("操作成功");
            //接口日志
            dgMomFgmScadaToMom.setID(UUID.randomUUID().toString());
            dgMomFgmScadaToMom.setMOMDATASTATE(0+"");
            dgMomFgmScadaToMom.setMOMJKPARAM(JSONUtils.list2Json(momLineList));
            dgMomFgmScadaToMom.setMOMBY1("http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/mom/ScadaToMom/updateLineStatus");
            dgMomFgmScadaToMom.setMOMJKDIRECTION("SCADA——>MOM");
            dgMomFgmScadaToMom.setMOMJKNAME("产线状态更新");
            dgMomFgmScadaToMom.setMOMJKSTAUE("200");
            dgMomFgmScadaToMom.setMOMBY2("请求成功");
            dgMomFgmScadaToMom.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new java.util.Date().getTime()));
            dgMomFgmScadaToMom.setMOMJKRETURN(JSONUtils.obj2Json(returninfo));
            dgMomFgmScadaToMom.setMOMBY3(null);
            JDBCUtils.update(conn,SQL,
                    dgMomFgmScadaToMom.getID(),dgMomFgmScadaToMom.getMOMDATASTATE(),
                    dgMomFgmScadaToMom.getMOMJKPARAM(),dgMomFgmScadaToMom.getMOMBY1(),
                    dgMomFgmScadaToMom.getMOMJKDIRECTION(),dgMomFgmScadaToMom.getMOMJKNAME(),
                    dgMomFgmScadaToMom.getMOMJKSTAUE(),dgMomFgmScadaToMom.getMOMBY2(),
                    dgMomFgmScadaToMom.getMOMCREATEEDIT_CREATEDON(),dgMomFgmScadaToMom.getMOMJKRETURN(),dgMomFgmScadaToMom.getMOMBY3());
        } catch (Exception e) {
            e.printStackTrace();
            returninfo.setError(e.getLocalizedMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            dgMomFgmScadaToMom.setMOMJKSTAUE("500");
            dgMomFgmScadaToMom.setMOMBY2("请求失败");
            dgMomFgmScadaToMom.setMOMBY3(e.getLocalizedMessage());
            JDBCUtils.update(conn,SQL,
                    dgMomFgmScadaToMom.getID(),dgMomFgmScadaToMom.getMOMDATASTATE(),
                    dgMomFgmScadaToMom.getMOMJKPARAM(),dgMomFgmScadaToMom.getMOMBY1(),
                    dgMomFgmScadaToMom.getMOMJKDIRECTION(),dgMomFgmScadaToMom.getMOMJKNAME(),
                    dgMomFgmScadaToMom.getMOMJKSTAUE(),dgMomFgmScadaToMom.getMOMBY2(),
                    dgMomFgmScadaToMom.getMOMCREATEEDIT_CREATEDON(),dgMomFgmScadaToMom.getMOMJKRETURN(),dgMomFgmScadaToMom.getMOMBY3());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
            return returninfo;
        }
    }

//    /**
//     * 设备报工同步
//     * @param momDispatchOrderDetailList
//     * @return
//     */
//    @Override
//    public ReturnInfo dispatchOrderReportForWork(List<MomDispatchOrderDetail> momDispatchOrderDetailList) {
//        ReturnInfo returninfo = new ReturnInfo();
//        returninfo.setCode(500);
//        returninfo.setStatus(500);
//        try {
//            if (momDispatchOrderDetailList == null || momDispatchOrderDetailList.size() == 0) {
//                returninfo.setError("请求参数不能为空");
//                return returninfo;
//            }
//            for (MomDispatchOrderDetail momDispatchOrderDetail : momDispatchOrderDetailList) {
//                if (momDispatchOrderDetail.getMomdispatchorderdetail() == null || momDispatchOrderDetail.getMomdispatchorderdetail().size() == 0) {
//                    returninfo.setError("派工单ID不能为空");
//                    return returninfo;
//                }
//                if (momDispatchOrderDetail.getMomcompletedquantno() == null || momDispatchOrderDetail.getMomcompletedquantno().equals("")) {
//                    returninfo.setError("报工数量不能为空");
//                    return returninfo;
//                }
//                if (momDispatchOrderDetail.getMomendtime() == null || momDispatchOrderDetail.getMomendtime().equals("")) {
//                    returninfo.setError("完工时间不能为空");
//                    return returninfo;
//                }
//                if (momDispatchOrderDetail.getPeportingworker() == null || momDispatchOrderDetail.getPeportingworker().equals("")) {
//                    momDispatchOrderDetail.setPeportingworker("SCADA");
//                }
//                System.out.println(momDispatchOrderDetail);
//            }
//            //报工业务
//
//
//            returninfo.setCode(200);
//            returninfo.setStatus(200);
//            returninfo.setContent("操作成功");
//        } catch (Exception e) {
//            returninfo.setError(e.getLocalizedMessage());
//            throw new RuntimeException(e);
//        } finally {
//            return returninfo;
//        }
//    }
}
