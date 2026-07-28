package com.yuejun.springboot.lj.service.impl;

import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.lj.entity.ExtensionForm;
import com.yuejun.springboot.lj.entity.SpellScreenForm;
import com.yuejun.springboot.lj.entity.TubePanelsDetailData;
import com.yuejun.springboot.lj.entity.TubePanelsMainData;
import com.yuejun.springboot.lj.service.AutomaticWeldingDispatchingService;
import com.yuejun.springboot.lj.vo.QueryDateVo;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;

/** 自动焊
 * @author LJ
 * @date 2023/10/12$
 * @see
 */
@Service
public class AutomaticWeldingDispatchingServiceImpl implements AutomaticWeldingDispatchingService {
    JDBCUtils jdbcutils=new JDBCUtils();
    @Override
    public JSONObject getTubePanelsMainData(TubePanelsMainData mainData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        BigDecimal totality;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
           StringBuilder mainDataSql=new StringBuilder("SELECT DISTINCT " +
                   " id," +
                   " JOBNUMBER, " +
                   " PARTSDRAWINGNUMBER, " +
                   " PARTSDRAWINGNAME, " +
                   " COMPONENTDRAWINGNUMBER, " +
                   " QTY," +
                   "FINISHQTY COMPLETEQTY," +
                   "PLANENDDATE plandate  " +
                   "FROM " +
                   " DGMOMPTCOMPONENTORDER   " +
                   "WHERE " +
                   " COMPONENTDRAWINGNAME like '%管屏%'");
            //工号
            if (mainData.getJOBNUMBER() != null && !mainData.getJOBNUMBER().equals("")) {
                mainDataSql.append(" and JOBNUMBER like '%" + mainData.getJOBNUMBER() + "%'");
            }
            //部件图号
            if (mainData.getPARTSDRAWINGNUMBER() != null && !mainData.getPARTSDRAWINGNUMBER().equals("")) {
                mainDataSql.append(" and PARTSDRAWINGNUMBER like '%" + mainData.getPARTSDRAWINGNUMBER() + "%'");
            }
            //管屏图号
            if (mainData.getCOMPONENTDRAWINGNUMBER() != null && !mainData.getCOMPONENTDRAWINGNUMBER().equals("")) {
                mainDataSql.append(" and COMPONENTDRAWINGNUMBER like '%" + mainData.getCOMPONENTDRAWINGNUMBER() + "%'");
            }
            //计划时间
            if (mainData.getPLANDATE() != null && !mainData.getPLANDATE().equals("")) {
                mainDataSql .append(" and TO_CHAR(PLANENDDATE,'yyyy-MM-dd hh24:mi:ss') = '" + mainData.getPLANDATE() + "'") ;
            }
            String sql = "select count(*)  from (" + mainDataSql + ")";//总数
            String dataSql = "SELECT DISTINCT " +
                    " dk.id," +
                    " dk.JOBNUMBER, " +
                    " dk.PARTSDRAWINGNUMBER, " +
                    " dk.PARTSDRAWINGNAME, " +
                    " dk.COMPONENTDRAWINGNUMBER, " +
                    " dk.QTY," +
                    "dk.COMPLETEQTY," +
                    "dk.plandate  " +
                    " FROM ( select d.*,ROWNUM r from (" + mainDataSql;
            dataSql = dataSql +
                    "  order by JOBNUMBER,PARTSDRAWINGNUMBER,COMPONENTDRAWINGNUMBER ASC ) d " +
                    "WHERE" +
                    " ROWNUM <=  " + mainData.getPageSize() * mainData.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (mainData.getPageSize() * (mainData.getCurrentPage() - 1) + 1);
            List<TubePanelsMainData> mainDatas=jdbcutils.getForList(conn, TubePanelsMainData.class,dataSql);
            totality= jdbcutils.getValue(conn, sql);
            JS.put("data",mainDatas);
            JS.put("totality",totality);

            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getTubePanelsDetailData(QueryDateVo queryDateVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String componentdrawingname="";
            if (queryDateVo.getStatus().equals("0")){
                componentdrawingname="%次大屏%";
            }else if(queryDateVo.getStatus().equals("1")){
                componentdrawingname="%小屏%";
            }
            StringBuilder detailDataSql=new StringBuilder("SELECT  " +
                    "  id, " +
                    " COMPONENTDRAWINGNUMBER TUBEPANELSDRAWINGNO, " +
                    " TUBELENGTH, " +
                    " TUBENUM, " +
                    " QTY PLANQTY " +
                    "FROM " +
                    " DGMOMPTCOMPONENTORDER   " +
                    "WHERE " +
                    " COMPONENTDRAWINGNAME like '"+componentdrawingname+"' " +
                    " and JOBNUMBER=? " +
                    " and PARTSDRAWINGNUMBER=? " +
                    " and COMPONENTDRAWINGNUMBER=?");

            List<TubePanelsDetailData> detailData=jdbcutils.getForList(conn, TubePanelsDetailData.class,detailDataSql.toString(),
                    queryDateVo.getTubePanelsMainData().getJOBNUMBER(),
                    queryDateVo.getTubePanelsMainData().getPARTSDRAWINGNUMBER(),
                    queryDateVo.getTubePanelsMainData().getCOMPONENTDRAWINGNUMBER()
            );
            for (int i = 0; i < detailData.size(); i++) {
                detailData.get(i).setCOMPLETEQTY(new BigDecimal("0"));
                //接长形式
                StringBuilder getExtensionFormSql=new StringBuilder("SELECT " +
                        "  mx.MOMISSTANDARDEND, " +
                        " mx.MOMLENGTH MOMBLANKINGLENGTH, " +
                        " mx.MOMORIENTATION  " +
                        " FROM " +
                        "  DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
                        "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB fb ON fb.ID = mx.PARENTID  " +
                        " WHERE " +
                        "  fb.MOMJOBNUMBER = ?  " +
                        "  AND fb.MOMPARTDRAWINGNO = ?  " +
                        "  AND fb.MOMCOMPONENTDRAWINGNO = ?  " +
                        "  AND fb.MOMBLANKINGLENGTH = ?  " +
                        " ORDER BY " +
                        " mx.MOMSERIALNUMBER ASC ");
                List<ExtensionForm> extensionForms=jdbcutils.getForList(conn, ExtensionForm.class,getExtensionFormSql.toString(),
                        queryDateVo.getTubePanelsMainData().getJOBNUMBER(),
                        queryDateVo.getTubePanelsMainData().getPARTSDRAWINGNUMBER(),
                        queryDateVo.getTubePanelsMainData().getCOMPONENTDRAWINGNUMBER(),
                        detailData.get(i).getTUBELENGTH()
                );
                String form="";
                for (int j=0;j<extensionForms.size();j++) {
                    if (j<extensionForms.size()-1){
                        if(extensionForms.get(j).getMOMISSTANDARDEND()!=null&&extensionForms.get(j).getMOMISSTANDARDEND().equals("1")){
                            form=form+extensionForms.get(j).getMOMBLANKINGLENGTH()+extensionForms.get(j).getMOMORIENTATION()+"+";
                        }else
                            form=form+extensionForms.get(j).getMOMBLANKINGLENGTH()+"+";
                    }else {
                        if(extensionForms.get(j).getMOMISSTANDARDEND()!=null&&extensionForms.get(j).getMOMISSTANDARDEND().equals("1")){
                            form=form+extensionForms.get(j).getMOMBLANKINGLENGTH()+extensionForms.get(j).getMOMORIENTATION();
                        }else
                            form=form+extensionForms.get(j).getMOMBLANKINGLENGTH();
                    }

                }
                detailData.get(i).setEXTENSIONFORM(form);
                //拼屏形式
                StringBuilder getSpellScreenFormDataSql=new StringBuilder("SELECT " +
                        " il.SMALLSCREENTYPE SpellScreenForm " +
                        "FROM " +
                        " DGMOMPTBSWELDDETAIL il " +
                        " LEFT JOIN DGMOMPTBIGSCREENWELD ld ON ld.id = il.BIGSCREENWELDID " +
                        " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = ld.COMPONENTORDERID  " +
                        "WHERE " +
                        " il.SCREENTYPE = '1'  " +
                        " and er.id='"+detailData.get(i).getID()+"'" +
                        " ORDER BY SERIALNUMBER ASC");
                List<SpellScreenForm> spellScreenForms=jdbcutils.getForList(conn,SpellScreenForm.class,getSpellScreenFormDataSql.toString());
                String form1="";
                for (int j=0;j<spellScreenForms.size();j++) {
                    if (j<spellScreenForms.size()-1){
                       form1=form1+spellScreenForms.get(j).getSPELLSCREENFORM()+"+";
                    }else
                        form1=form1+spellScreenForms.get(j).getSPELLSCREENFORM();
                }
                detailData.get(i).setSPELLSCREENFORM(form1);
                //已完成
                StringBuilder getMaxSpellScreenFormDataSql=new StringBuilder("SELECT SpellScreenForm,MOMNUMBER FROM ( " +
                        "SELECT " +
                        " MOMSCREENSPLICINGFORM  SpellScreenForm," +
                        "MOMNUMBER " +
                        " FROM " +
                        " DGMOMPTDGMOMGLLJEJKGLXBK  " +
                        "WHERE " +
                        " length( MOMSCREENSPLICINGFORM ) <= '"+detailData.get(i).getSPELLSCREENFORM().length()+"' " +
                        "  and  MOMJOBNUMBER = ?  " +
                        "  AND MOMCOMPONENTDRAWINGNO = ?  " +
                        "  AND MOMPARTDRAWINGNUMBER = ?  " +
                        "  AND MOMLENGTH = ? " +
                        "  AND MOMDATASTATE='0'" +
                        "  and MOMPARTNAME like '"+componentdrawingname+"'" +
                        " order by length( MOMSCREENSPLICINGFORM ) DESC) WHERE ROWNUM = 1 " );
                SpellScreenForm maxSpellScreenForms=jdbcutils.getInstance(conn,SpellScreenForm.class,
                        getMaxSpellScreenFormDataSql.toString(),
                        queryDateVo.getTubePanelsMainData().getJOBNUMBER(),
                        queryDateVo.getTubePanelsMainData().getPARTSDRAWINGNUMBER(),
                        queryDateVo.getTubePanelsMainData().getCOMPONENTDRAWINGNUMBER(),
                        detailData.get(i).getTUBELENGTH()
                );
                if (maxSpellScreenForms!=null) {
                    detailData.get(i).setCOMPLETED(maxSpellScreenForms.getSPELLSCREENFORM());
                    if (detailData.get(i).getSPELLSCREENFORM().equals(detailData.get(i).getCOMPLETED())) {
                        if (detailData.get(i).getPLANQTY().compareTo(maxSpellScreenForms.getMOMNUMBER()) == -1) {
                            detailData.get(i).setCOMPLETEQTY(detailData.get(i).getPLANQTY());
                        } else
                            detailData.get(i).setCOMPLETEQTY(maxSpellScreenForms.getMOMNUMBER());
                    } else
                        detailData.get(i).setCOMPLETEQTY(new BigDecimal("0"));
                }
            }

            JS.put("data",detailData);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }
}
