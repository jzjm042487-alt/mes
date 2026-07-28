package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomFgmComponentMapper;
import com.yuejun.domain.service.DgMomFgmBomService;
import com.yuejun.domain.service.DgMomFgmComponentService;
import com.yuejun.domain.service.DgMomGlclfscglService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-10 17:32
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmComponentServiceImpl extends ServiceImpl<DgMomFgmComponentMapper, DgMomFgmComponent> implements DgMomFgmComponentService {

    @Autowired
    private DgMomFgmComponentMapper dgMomFgmComponentMapper;

    @Autowired
    private DgMomGlclfscglService dgMomGlclfscglService;

    @Autowired
    private DgMomFgmBomService dgMomFgmBomService;

    /**
     * 查询一批零件清单数据
     * @param datacount
     * @return
     */
    @Override
    public List<DgMomFgmComponent> findComponentList(int datacount, String cj, String drawing) {
        StringBuilder sql = new StringBuilder(" SELECT * FROM  " +
                "  DGMOMPTDGFGMCOMPONENT   " +
                "  WHERE ISDELETE = '0'  " +
                "  AND UDA10 IS NULL   " +
                "");
        sql.append(" AND SSBJGUID IN (SELECT " +
                "  SSBJGUID " +
                " FROM " +
                "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
                " WHERE " +
                "    SUBSTR( FARM, 1, 3 ) = '" + cj + "' " +
                "     ");
        if (!StringUtilPlus.isEmpty(drawing)) {
            sql.append("  and DRAWING = '" + drawing + "'");
        }
        sql.append(" AND SEQ_NO = '0') ");
        sql.append(" AND ROWNUM <= " + datacount + " ");
        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentMapper.findComponentList(sql.toString());
        return dgMomFgmComponentList;
    }

    @Override
    public void batchUpdateComponentList(String uda10, String ids) {
        dgMomFgmComponentMapper.batchUpdateComponentList(uda10, StringUtilPlus.conversionDataForIn(ids));
    }


    //查询未转化的零件清单;
    @Override
    public List<DgMomFgmComponent> findComponentListWZH(int clcount, String cj, String drawing) {
        StringBuilder sql = new StringBuilder(" SELECT * FROM    " +
                "    ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE " +
                "   UDA9 IS NULL " +
                "   AND ISDELETE = 0 " +
                "   AND SEQNO = '0' " +
                "   AND SUBSTR( FARM, 1, 3 ) = '" + cj + "' " +
                "");
        if (!StringUtilPlus.isEmpty(drawing)) {
            sql.append(" AND SSBJGUID IN (SELECT " +
                    "  SSBJGUID " +
                    " FROM " +
                    "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
                    " WHERE " +
                    "  DRAWING = '" + drawing + "' " +
                    "  AND SEQ_NO = '0')  ");
        }
        sql.append(" GROUP BY SSBJGUID ) aa ");
        sql.append(" WHERE  ROWNUM <= " + clcount + " ");


        return dgMomFgmComponentMapper.findComponentListWZH(sql.toString());


    }

    @Override
    public List<DgMomFgmComponent> findComponentListBySsbjguid(String ssbjguid) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                " *  " +
                " FROM " +
                " DGMOMPTDGFGMCOMPONENT  " +
                "  WHERE " +
                "  (REGEXP_SUBSTR(SSBJDH, '[^/]+', 1, 1) || '-' || SSBJBB) = '" + ssbjguid + "' and ISDELETE = 0   " +
                " AND ( SEQNO IS NOT NULL OR JLXH = '1' )  " +
                "  ORDER BY " +
                "  TO_NUMBER( JLXH, '9999' ), " +
                "  SEQNO ");
        return dgMomFgmComponentMapper.findComponentListBySsbjguid(sql.toString());
    }

    @Override
    public List<DgMomFgmComponent> findComponentListBySsbjguid222(String ssbjguid) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                " *  " +
                " FROM " +
                " DGMOMPTDGFGMCOMPONENT  " +
                "  WHERE " +
//                "  (REGEXP_SUBSTR(SSBJDH, '[^/]+', 1, 1) || '-' || SSBJBB) = '" + ssbjguid + "' and ISDELETE = 0   " +
                " ssbjguid = '"+ssbjguid+"'  "+
                " AND ( SEQNO IS NOT NULL OR JLXH = '1' )  " +
                "  ORDER BY " +
                "  TO_NUMBER( JLXH, '9999' ), " +
                "  SEQNO ");
        return dgMomFgmComponentMapper.findComponentListBySsbjguid(sql.toString());
    }

    @Override
    public void batchUpdateComponentList1(String uda9, String ssbjguid) {
        dgMomFgmComponentMapper.batchUpdateComponentList1(uda9, StringUtilPlus.conversionDataForIn(ssbjguid));
    }

    @Override
    public DgMomFgmComponent findComponentByLevelcode(String pmomlevelcode) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    COM.*     " +
                " FROM    " +
                "    DGMOMPTDGFGMBOM BOM     " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT COM ON BOM.MOMCOMPONENTGID = COM.ID     " +
                " WHERE    " +
                "    BOM.MOMDATASTATE = 0     " +
                "    AND COM.ISDELETE = 0     " +
                "    AND BOM.MOMLEVELCODE = '" + pmomlevelcode + "' ");
        return dgMomFgmComponentMapper.findComponentByLevelcode(sql.toString());
    }


    @Override
    public List<DgMomFgmComponent> findComponentListByLevelcode(String pmomlevelcode) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    COM.*     " +
                " FROM    " +
                "    DGMOMPTDGFGMBOM BOM     " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT COM ON BOM.MOMCOMPONENTGID = COM.ID     " +
                " WHERE    " +
                "    BOM.MOMDATASTATE = 0     " +
                "    AND COM.ISDELETE = 0     " +
                "    AND BOM.MOMLEVELCODE = '" + pmomlevelcode + "' ");
        return dgMomFgmComponentMapper.findComponentListByLevelcode(sql.toString());
    }


    /**
     * 查询所有的零件清单，处理材质，规格，长，宽等
     */
    @Override
    public void toComponentListClean() {

        String Uda1n = "材质规格长宽等数据已处理！";
        Integer datacount = 200 * 10 * 2; //大约50个部件
        StringBuilder sql1 = new StringBuilder(" SELECT  " +
                "   SSBJGUID   " +
                " FROM  " +
                "   DGMOMPTDGFGMCOMPONENT   " +
                " WHERE  " +
                "   UDA1N IS NULL   " +
                "   AND ISDELETE = 0   " +
                " AND SSBJGUID IN  (" +
//                "'{0A48721B-8CCE-4E32-88A1-107365F5391B}'  " +
                " SELECT   " +
                "   SSBJGUID    " +
                " FROM   " +
                "   CAPP_COMPONENTS_LIST_IF_TEMP com    " +
                " WHERE   " +
                "   com.SEQ_NO = '0'    " +
                "   AND com.DRAWING IN ('197N2421MX'  " +
//                " '105J1131MX', " +
//                " '105J1132MX', " +
//                " '105J1133MX', " +
//                " '105J1134MX', " +
//                " '47S1121MX', " +
//                " '47S1122MX', " +
//                " '47S1123MX', " +
//                " '47S1124MX', " +
//                " '49S1111MX', " +
//                " '49S1113MX', " +
//                " '49S1114MX', " +
//                " '94K211MX', " +
//                " '94K218MX', " +
//                " '94K22MX'   " +
                "   )" +
                ")" +
//              "   AND ROWNUM <= "+datacount+"  " +
                " GROUP BY  SSBJGUID ");


        List<DgMomFgmComponent> dgMomFgmComponentList1 = dgMomFgmComponentMapper.findComponentList(sql1.toString());
        if (dgMomFgmComponentList1 != null && dgMomFgmComponentList1.size() > 0) {
            //一次处理一个部件；
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList1) {
                String ssbjguid = dgMomFgmComponent.getSSBJGUID();
                //================1.零件类别处理;
                //查询该部件下零件类别;为空的数据;
                StringBuilder sql2 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJGUID = '" + ssbjguid + "' and LJLB IS NULL and COMPCODE IS NOT NULL AND ISDELETE = 0   ");
                List<DgMomFgmComponent> dgMomFgmComponentList2 = dgMomFgmComponentMapper.findComponentList(sql2.toString());
                if (dgMomFgmComponentList2 != null && dgMomFgmComponentList2.size() > 0) {
                    for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList2) {
                        //根据零件编码,查询有零件类别的数据;
                        StringBuilder sql3 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE " +
                                " SSBJGUID = '" + ssbjguid + "' " +
                                " and LJLB IS NOT NULL " +
                                " and COMPCODE = '" + momFgmComponent.getCOMPCODE() + "'  ");
                        List<DgMomFgmComponent> dgMomFgmComponentList3 = dgMomFgmComponentMapper.findComponentList(sql3.toString());
                        if (dgMomFgmComponentList3 != null && dgMomFgmComponentList3.size() > 0) {
                            String ljlb = dgMomFgmComponentList3.get(0).getLJLB();
                            momFgmComponent.setLJLB(ljlb);
                            //更新零件类别；
                            saveOrUpdate(momFgmComponent);
                        }
                    }
                }
                //================2.补充材质规格等处理；
                //1.材料 MRL      2.单重 SINGLEWEIGHT      3.直径 DIAMETER      4.壁厚 WALLTHICK
                //5.长度 LEN      6.宽度 WIDTH             7.高度 HEIGHT        8.厚度 THICK
                //零件编码相同的基础属性以第一个为主
                StringBuilder sql4 = new StringBuilder(" SELECT   " +
                        "   a.ID,b.COMPCODE,b.ZJLXH,a.MRL,a.SINGLEWEIGHT,a.DIAMETER,a.WALLTHICK,a.LEN,a.WIDTH,a.HEIGHT,a.THICK   " +
                        " FROM   " +
                        "   DGMOMPTDGFGMCOMPONENT a LEFT JOIN (   " +
                        " SELECT   " +
                        "   COMPCODE,   " +
                        "   min(ZJLXH) as ZJLXH   " +
                        " FROM   " +
                        "   DGMOMPTDGFGMCOMPONENT    " +
                        " WHERE   " +
                        "   SSBJGUID = '" + ssbjguid + "'    " +
                        "   AND COMPCODE IS NOT NULL    " +
                        "   AND ISDELETE = 0   " +
                        " GROUP BY   " +
                        "   COMPCODE   " +
                        "   ) b ON a.ZJLXH = b.ZJLXH   " +
                        " WHERE   " +
                        "   a.SSBJGUID = '" + ssbjguid + "'    " +
                        "   AND a.COMPCODE IS NOT NULL    " +
                        "   AND a.ISDELETE = 0   " +
                        "   AND b.ZJLXH IS NOT NULL   " +
                        "   ORDER BY b.ZJLXH     ");
                List<DgMomFgmComponent> dgMomFgmComponentList4 = dgMomFgmComponentMapper.findComponentList(sql4.toString());
                if (dgMomFgmComponentList4 != null && dgMomFgmComponentList4.size() > 0) {
                    for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList4) {
                        String compcode = momFgmComponent.getCOMPCODE();
                        Integer zjlxh = momFgmComponent.getZJLXH();
                        //查询相同零件编码，但不是第一个维护的其他零件
                        StringBuilder sql5 = new StringBuilder(" SELECT   " +
                                "   *   " +
                                " FROM   " +
                                "   DGMOMPTDGFGMCOMPONENT    " +
                                " WHERE   " +
                                "   SSBJGUID = '" + ssbjguid + "'    " +
                                "   AND COMPCODE = '" + compcode + "'   " +
                                "   AND ISDELETE = 0   " +
                                "   AND ZJLXH != " + zjlxh + " ");
                        List<DgMomFgmComponent> dgMomFgmComponentList5 = dgMomFgmComponentMapper.findComponentList(sql5.toString());
                        if (dgMomFgmComponentList5 != null && dgMomFgmComponentList5.size() > 0) {
                            for (DgMomFgmComponent fgmComponent : dgMomFgmComponentList5) {
                                //1.材料 MRL      2.单重 SINGLEWEIGHT      3.直径 DIAMETER      4.壁厚 WALLTHICK
                                //5.长度 LEN      6.宽度 WIDTH             7.高度 HEIGHT        8.厚度 THICK
                                fgmComponent.setMRL(momFgmComponent.getMRL());
                                fgmComponent.setSINGLEWEIGHT(momFgmComponent.getSINGLEWEIGHT());
                                fgmComponent.setDIAMETER(momFgmComponent.getDIAMETER());
                                fgmComponent.setWALLTHICK(momFgmComponent.getWALLTHICK());
                                fgmComponent.setLEN(momFgmComponent.getLEN());
                                fgmComponent.setWIDTH(momFgmComponent.getWIDTH());
                                fgmComponent.setHEIGHT(momFgmComponent.getHEIGHT());
                                fgmComponent.setTHICK(momFgmComponent.getTHICK());
                                //更新材质规格等
                                saveOrUpdate(fgmComponent);
                            }
                        }
                    }
                }
                //解析长宽高;
                StringBuilder sql5 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJGUID = '" + ssbjguid + "' AND ISDELETE = 0    ");
                List<DgMomFgmComponent> dgMomFgmComponentList5 = dgMomFgmComponentMapper.findComponentList(sql5.toString());
                if (dgMomFgmComponentList5 != null && dgMomFgmComponentList5.size() > 0) {
                    List<DgMomFgmComponent> dgMomFgmComponentList_temp = new ArrayList<>();
                    for (DgMomFgmComponent dgMomFgmComponent5 : dgMomFgmComponentList5) {
                        String compname = nullvalues(dgMomFgmComponent5.getCOMPNAME());
                        String compcode = nullvalues(dgMomFgmComponent5.getCOMPCODE());
                        String plmname = nullvalues(dgMomFgmComponent5.getPLMNAME());
                        char target = 'φ';
                        if (compcode.equals("空")) {
                            if (compname.contains("δ") && !compname.contains("φ") && !compname.contains("×") && !compname.contains(";")) {
                                compname = compname.split("δ")[1];
                                toComponentListZH(Uda1n, compname, dgMomFgmComponent5, dgMomFgmComponentList_temp);
                            } else if (compname.contains("φ")) {
                                if (isCxDc(compname, target)) {
                                    continue;
                                } else {
                                    compname = compname.split("φ")[1];
                                    toComponentListZH(Uda1n, compname, dgMomFgmComponent5, dgMomFgmComponentList_temp);
                                }
                            }
                        } else {
                            if (!compcode.equals("空")) {
                                compname = compname.replace(compcode, "");
                            }
                            if (!plmname.equals("空")) {
                                compname = compname.replace(plmname, "");
                            }
                            if (isCxDc(compname, target)) {
                                continue;
                            } else {
                                toComponentListZH(Uda1n, compname, dgMomFgmComponent5, dgMomFgmComponentList_temp);
                            }
                        }
                    }
                    //批量更新；
                    if (dgMomFgmComponentList_temp != null && dgMomFgmComponentList_temp.size() > 0) {
                        saveOrUpdateBatch(dgMomFgmComponentList_temp);
                    }
                }
                //更新该部件下的零件的状态
                StringBuilder sql6 = new StringBuilder(" update DGMOMPTDGFGMCOMPONENT set " +
                        "UDA1N = '" + Uda1n + "' where SSBJGUID = '" + ssbjguid + "' ");
                dgMomFgmComponentMapper.batchUpdateComponentListGP(sql6.toString());

//
//                //===========================================102=======================================
//                // 图号DRAWING，
//                // 零件名称COMPNAME，
//                // 材料MRL，
//                // 直径DIAMETER，
//                // 壁厚WALLTHICK，
//                // 长度LEN
//                List<DgMomFgmComponent>  dgMomFgmComponentList222 =  dgMomFgmComponentMapper.findComponentList(sql2.toString());
//                for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList222) {
//                    String drawing = nullvalues(momFgmComponent.getDRAWING());
//                    String compname = nullvalues(momFgmComponent.getCOMPNAME());
//                    String mrl = nullvalues(momFgmComponent.getMRL());
//                    String diameter = nullvalues(momFgmComponent.getDIAMETER());
//                    String wallthick = nullvalues(momFgmComponent.getWALLTHICK());
//                    String len = nullvalues(momFgmComponent.getLEN());
//                    momFgmComponent.setFZZD(drawing+"dg"+
//                                            compname+"dg"+
//                                            mrl+"dg"+
//                                            diameter+"dg"+
//                                            wallthick+"dg"+
//                                            len);
//                }
//                //按条件分组
//                Map<String, List<DgMomFgmComponent>> collect = dgMomFgmComponentList222.stream().collect(Collectors.groupingBy(DgMomFgmComponent::getUDA5));
//                if(collect != null && collect.size() > 0){
//                    for (String s : collect.keySet()) {
//                        List<DgMomFgmComponent> dgMomFgmComponents = collect.get(s);
//                        int gysl = 0;
//                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponents) {
//                            String gysl1 = momFgmComponent.getGYSL();
//                            if(gysl1 == null && gysl1.equals("")){
//                                gysl1 = "0";
//                            }
//                            gysl += Integer.parseInt(gysl1);
//                            momFgmComponent.setGYSL("0");
//                        }
//                        //批量更新;
//                        saveOrUpdateBatch(dgMomFgmComponents);
//                        DgMomFgmComponent dgMomFgmComponent1 = dgMomFgmComponents.get(0);
//                        dgMomFgmComponent1.setGYSL(gysl+"");
//                        saveOrUpdate(dgMomFgmComponent1);
//                    }
//                }


            }
        } else {
            System.out.println("===========================================零件清单处理完毕--【材质，规格，长，宽,零件类别】" + new Date());
            System.out.println("===========================================零件清单处理完毕--【材质，规格，长，宽,零件类别】" + new Date());
            System.out.println("===========================================零件清单处理完毕--【材质，规格，长，宽,零件类别】" + new Date());
        }
    }

    @Override
    public List<DgMomFgmComponent> findComponentListByDrawing(String dc_drawing, String momversionnumber) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    com.*,    " +
                "    FIL.FILENAME,FIL.FARM as FFARM     " +
                " FROM    " +
                "    ( SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE ISDELETE = 0 AND SSBJGUID = ( SELECT DISTINCT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJBB = '" + momversionnumber + "'  AND DRAWING = '" + dc_drawing + "' AND ISDELETE = 0  and SEQNO = '0'  ) ) com    " +
                "    LEFT JOIN DGMOMPTDGFGMFILESUMMARY fil ON ( fil.SSBJGUID = com.SSBJGUID AND fil.SSBJBB = com.SSBJBB AND com.UDA2C = fil.PIECENUMBER )     " +
                " WHERE    " +
                "    fil.ISDELETE = 0     " +
                "    AND fil.FILETYPE = '工艺流转卡'     " +
                "    AND fil.PIECENUMBER IS NOT NULL     " +
                "    AND fil.FILENAME IS NOT NULL ");
        return dgMomFgmComponentMapper.findComponentListByDrawing(sql.toString());
    }

    /**
     * 查询借用件所在BOM的版本号（最新）
     * @param dc_drawing
     * @return
     */
    @Override
    public DgMomFgmComponent findComponentByDrawing(String dc_drawing) {
        return dgMomFgmComponentMapper.findComponentByDrawing(dc_drawing);
    }

    @Override
    public List<DgMomFgmComponent> findComponentListBySsbjguidAndCompname(DgMomFgmBom dgMomFgmBom) {

        StringBuilder sql2 = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENT com     " +
                " WHERE    " +
                "    com.SSBJGUID = '" + dgMomFgmBom.getMOMSSBJGUID() + "'     " +
                "    AND com.COMPNAME LIKE '%管屏%'     " +
                "    AND com.SEQNO IS NOT NULL    " +
                "    AND instr(com.SEQNO,'/') = 0 ");
        return dgMomFgmComponentMapper.findComponentList(sql2.toString());
    }

    @Override
    public List<DgMomFgmComponent> findGpComponentList(DgMomFgmComponent dgMomFgmComponent) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENT com     " +
                " WHERE    " +
                "    com.SSBJGUID = '" + dgMomFgmComponent.getSSBJGUID() + "'     " +
                "    AND com.SEQNO LIKE '" + dgMomFgmComponent.getSEQNO() + "/%'     " +
                "    AND com.LJLB = '组件1'     " +
                " ORDER BY    " +
                "    ZJLXH ");
        return dgMomFgmComponentMapper.findComponentList(sql.toString());
    }

    @Override
    public void batchUpdateComponentListGP(DgMomFgmBom dgMomFgmBom) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMBOM " +
                " SET MOMBY8 = 'BOM已合并' " +
                " WHERE MOMSSBJGUID = '" + dgMomFgmBom.getMOMSSBJGUID() + "' ");
        dgMomFgmComponentMapper.batchUpdateComponentListGP(sql.toString());
    }

    @Override
    public List<DgMomFgmComponent> findComponentListBySsbjId(String s) {
        return dgMomFgmComponentMapper.findComponentListBySsbjId(s);
    }

    @Override
    public List<DgMomFgmComponent> findComponentListByGPXJ(String s, String seqno, String gjz) {
        //构建SQL
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   *   " +
                " FROM   " +
                "   DGMOMPTDGFGMCOMPONENT    " +
                " WHERE   " +
                "   SSBJGUID = '" + s + "'    " +
                "   AND ISDELETE = 0    " +
                "   AND ( COMPNAME LIKE '%内螺纹管%' OR COMPNAME LIKE '%管子%' OR COMPNAME LIKE '%钢管%' )    " +
                "   AND DRAWING = '无图'    " +
                "   AND SEQNO LIKE '" + seqno + "/%'    " +
                "   AND INSTR( SEQNO, '-' ) = 0 ");
        return dgMomFgmComponentMapper.findComponentList(sql.toString());
    }

    /**
     * //===========================================102GYSL=======================================
     * // 图号DRAWING，
     * // 零件名称COMPNAME，
     * // 材料MRL，
     * // 直径DIAMETER，
     * // 壁厚WALLTHICK，
     * // 长度LEN
     */
    @Override
    public void toGyslCl() {

        StringBuilder sql2 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJGUID = '{C89043A6-A4F5-4F50-89E2-148A98D46803}' " +
//                "  and LJLB IS NULL " +
//                "  AND COMPCODE IS NOT NULL " +
                "  AND ISDELETE = 0 " +
                "  AND LJLB IN ('管段') " +
                "  ORDER BY ZJLXH  ");
        //===========================================102=======================================
        // 图号DRAWING，
        // 零件名称COMPNAME，
        // 材料MRL，
        // 直径DIAMETER，
        // 壁厚WALLTHICK，
        // 长度LEN
        List<DgMomFgmComponent> dgMomFgmComponentList222 = dgMomFgmComponentMapper.findComponentList(sql2.toString());
        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList222) {
            String drawing = nullvalues(momFgmComponent.getDRAWING());
            String ljlb = nullvalues(momFgmComponent.getLJLB());
            String mrl = nullvalues(momFgmComponent.getMRL());
            String diameter = nullvalues(momFgmComponent.getDIAMETER());
            String wallthick = nullvalues(momFgmComponent.getWALLTHICK());
            String len = nullvalues(momFgmComponent.getLEN());
            momFgmComponent.setFZZD(drawing + "dg" +
                    ljlb + "dg" +
                    mrl + "dg" +
                    diameter + "dg" +
                    wallthick + "dg" +
                    len);
        }
        //按条件分组
        Map<String, List<DgMomFgmComponent>> collect = dgMomFgmComponentList222.stream().collect(Collectors.groupingBy(DgMomFgmComponent::getFZZD));
        if (collect != null && collect.size() > 0) {
            for (String s : collect.keySet()) {
                List<DgMomFgmComponent> dgMomFgmComponents = collect.get(s);
                int gysl = 0;
                for (DgMomFgmComponent momFgmComponent : dgMomFgmComponents) {
                    String gysl1 = nullvalues(momFgmComponent.getGYSL());
                    if (gysl1.equals("空")) {
                        gysl1 = "0";
                    }
                    gysl += Integer.parseInt(gysl1);
                    momFgmComponent.setGYSL("0");
                }
                //批量更新;
                saveOrUpdateBatch(dgMomFgmComponents);
                DgMomFgmComponent dgMomFgmComponent1 = dgMomFgmComponents.get(0);
                dgMomFgmComponent1.setGYSL(gysl + "");
                saveOrUpdate(dgMomFgmComponent1);
            }
        }
    }

    /**
     * 查询零件清单;
     * @param ssbjid
     * @return
     */
    @Override
    public DgMomFgmComponent findComponentSumBySsbjguid(String ssbjid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   com.SUMWEIGHT   " +
                " FROM   " +
                "   DGMOMPTDGFGMCOMPONENT com    " +
                " WHERE   " +
                "   com.SSBJGUID = '" + ssbjid + "'    " +
                "   AND com.ISDELETE = 0   " +
                "   AND com.SEQNO = '0' ");
        return dgMomFgmComponentMapper.findComponentSumBySsbjguid(sql.toString());
    }

    /**
     * 查询零件清单
     * 结算重量
     * @param ssbjid
     * @return
     */
    @Override
    public DgMomFgmComponent findComponentSumBySsbjguid1(String ssbjid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    sum(com.SUMWEIGHT) as SUMWEIGHT    " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENT com     " +
                " WHERE    " +
                "    com.SSBJGUID = '" + ssbjid + "'     " +
                "    AND com.ISDELETE = 0    " +
                "    AND com.SEQNO != '0'    " +           //去除顶层部件的数量
                "    AND com.ROUTELINE like '%102%' ");
        return dgMomFgmComponentMapper.findComponentSumBySsbjguid(sql.toString());
    }

    /**
     * //MOMTOTALWORKHOURS	  	总工时
     * @param dgMomLgPartPlan
     * @return
     */
    @Override
    public DgMomFgmComponent findPgdGsList(DgMomLgPartPlan dgMomLgPartPlan) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    SUM( ( dis.SINGLEMANHOUR * dis.QTY + QUASIMANHOUR ) ) AS SUMWEIGHT     " +
                " FROM    " +
                "    DGMOMPTDISPATCHORDER dis     " +
                " WHERE    " +
                "    dis.HASDELETED = 0     " +
                "    AND dis.JOBNUMBER = '" + dgMomLgPartPlan.getMOMJOBNUMBER() + "'     " +
                "    AND dis.PARTSDRAWINGNUMBER = '" + dgMomLgPartPlan.getMOMPARTSDRAWINGNUMBER() + "' ");
        return dgMomFgmComponentMapper.findComponentSumBySsbjguid(sql.toString());
    }

    //MOMWORKSHOPHOURS	  	    车间工时
    @Override
    public DgMomFgmComponent findPgdGsList111(DgMomLgPartPlan dgMomLgPartPlan) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   SUM( ( dis.SINGLEMANHOUR * dis.QTY + QUASIMANHOUR ) ) AS SUMWEIGHT   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDER dis  " +
                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.ID = dis.BATCHCOMPONENTORDERID   " +
                " WHERE  " +
                "   dis.HASDELETED = 0   " +
                "   AND batch.HASDELETED = 0   " +
                "   AND batch.ORDERTYPE = 0   " +   //生产类型(0:厂内,1:外协,2:外委,3:平衡)-0: 厂内,1: 外协,2: 外委,3: 平衡,
                "   AND dis.JOBNUMBER = '" + dgMomLgPartPlan.getMOMJOBNUMBER() + "'   " +
                "   AND dis.PARTSDRAWINGNUMBER = '" + dgMomLgPartPlan.getMOMPARTSDRAWINGNUMBER() + "' ");
        return dgMomFgmComponentMapper.findComponentSumBySsbjguid(sql.toString());
    }

    @Override
    public List<DgMomFgmComponent> findComponentList103(StringBuilder componentListSql) {
        return dgMomFgmComponentMapper.findComponentList(componentListSql.toString());
    }

    @Override
    public List<DgMomFgmComponent> findComponentListA(String ljqdSql) {
        return dgMomFgmComponentMapper.findComponentListA(ljqdSql);
    }

    @Override
    public void batchUpdateComponentListUda9(String sql) {
        dgMomFgmComponentMapper.batchUpdateComponentListUda9(sql);
    }


    @Override
    public void zHComponentListWCG(String cj) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ccom.*    " +
                " FROM   " +
                "   DGMOMPTDGFGMCOMPONENT ccom    " +
                " WHERE   " +
                "   ccom.SSBJGUID IN (   " +
                "   SELECT   " +
                "      com.SSBJGUID    " +
                "   FROM   " +
                "      DGMOMPTDGFGMCOMPONENT com    " +
                "   WHERE   " +
                "      com.UDA2C IS NULL    " +
                "      AND com.SEQNO = '0'    " +
                "      AND SUBSTR( FARM, 1, 3 ) = '" + cj + "'    " +
                "      AND ROWNUM <= 100    " +
                "   ) ");
        List<DgMomFgmComponent> componentList = dgMomFgmComponentMapper.findComponentList(sql.toString());
        if (componentList != null && componentList.size() > 0) {
            //值转换  把SEQNO字段赋值给UDA2C字段
            for (DgMomFgmComponent dgMomFgmComponent : componentList) {
                dgMomFgmComponent.setUDA2C(dgMomFgmComponent.getSEQNO());
            }
            saveOrUpdateBatch(componentList);
        }
    }


    /**
     * 更新资料齐套的状态；
     * materialParseStatus
     * 资料未解析：    0（默认状态）
     * 零件清单已解析  1
     * 工艺路线已解析  2
     * 绑定了零件清单
     */
    @Override
    public void findScglDataAndUpdateMaterialParseStatus(String drawing) {
        String materialparsestatus = "1";
        List<DgMomGlclfscgl> dgMomGlclfscglList = dgMomGlclfscglService.findScglData(materialparsestatus, drawing);
        if (dgMomGlclfscglList != null && dgMomGlclfscglList.size() > 0) {
            for (DgMomGlclfscgl dgMomGlclfscgl : dgMomGlclfscglList) {
                String mompartsdrawingnumber = dgMomGlclfscgl.getMOMPARTSDRAWINGNUMBER();
                //判断是否有BOM，及工艺路线主表；
                StringBuilder sql222 = new StringBuilder(" SELECT   " +
                        "   bom.ID,   " +
                        "   bom.momby10    " +
                        " FROM   " +
                        "   DGMOMPTDGFGMBOM bom    " +
                        " WHERE   " +
                        "   bom.MOMDATASTATE = 0    " +
                        "   AND bom.MOMSSBJGUID = '" + dgMomGlclfscgl.getSSBJID() + "'    " +
                        "   AND ROWNUM = 1 ");
                List<DgMomFgmBom> dgMomFgmBomList = dgMomFgmBomService.findBomInfoList(sql222.toString());
                if (dgMomFgmBomList == null || dgMomFgmBomList.size() == 0) {
                    //最新版的零件清单未齐套；
                    //更新生产管理表;
                    System.out.println("===========该部件没有BOM:" + mompartsdrawingnumber);
                    StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                            " MATERIALPARSESTATUS = 0 " +
                            " where " +
                            " SSBJID = '" + dgMomGlclfscgl.getSSBJID() + "'   ");
                    dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql.toString());
                } else {
                    String momby10 = dgMomFgmBomList.get(0).getMOMBY10();
                    if (momby10 != null && momby10.equals("已转化工艺路线主表")) {

                        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                                " MATERIALPARSESTATUS = 1 " +
                                " where " +
                                " SSBJID = '" + dgMomGlclfscgl.getSSBJID() + "'   ");
                        dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql.toString());

                        //==========================================================================================
                        //查询工艺路线明细；
                        StringBuilder gylxmxSql = new StringBuilder(" SELECT    " +
                                "    BOM.MOMBOMID,    " +
                                "    BOM.MOMSSBJGUID,    " +
                                "    ROUTEMX.ID     " +
                                " FROM    " +
                                "    DGMOMPTDGFGMBOM BOM    " +
                                "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTE ROUTE ON BOM.MOMBOMID = ROUTE.MOMBY10    " +
                                "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX ROUTEMX ON ROUTE.ID = ROUTEMX.PARENTID     " +
                                " WHERE    " +
                                "    BOM.MOMSSBJGUID = '" + dgMomGlclfscgl.getSSBJID() + "'     " +
                                "    AND ROUTEMX.ID IS NOT NULL     " +
                                "    AND BOM.MOMDATASTATE = 0     " +
                                "    AND ROUTE.MOMDATASTATE = 0     " +
                                "    AND ROUTEMX.MOMDATASTATE = 0 ");
                        List<DgMomFgmBom> dgMomFgmBomList333 = dgMomFgmBomService.findBomInfoList(gylxmxSql.toString());
                        if (dgMomFgmBomList333 != null && dgMomFgmBomList333.size() > 0) {
                            //存在工艺路线明细;
                            //更新生产管理表;
                            StringBuilder updateSql111 = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                                    " MATERIALPARSESTATUS = 2 " +
                                    " where " +
                                    " SSBJID = '" + dgMomGlclfscgl.getSSBJID() + "'    ");
                            dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql111.toString());
                        }
                    }
                }
            }
        }
    }

    /**
     * 更新资料齐套的状态；
     * materialParseStatus
     * 资料未解析：    0（默认状态）
     * 零件清单已解析  1
     * 工艺路线已解析  2
     * 没有绑定了零件清单（每次都查询最新版的零件清单）
     */
    @Override
    public void findScglDataAndUpdateMaterialParseStatus222(String drawing) {
        String materialparsestatus = "1";
        List<DgMomGlclfscgl> dgMomGlclfscglList = dgMomGlclfscglService.findScglData111(materialparsestatus, drawing);
        if (dgMomGlclfscglList != null && dgMomGlclfscglList.size() > 0) {
            for (DgMomGlclfscgl dgMomGlclfscgl : dgMomGlclfscglList) {
                String mompartsdrawingnumber = dgMomGlclfscgl.getMOMPARTSDRAWINGNUMBER();
                //查询零件清单，获取版本最大的数据;
                StringBuilder sql = new StringBuilder("  SELECT   " +
                        "   aaa.SSBJBB,   " +
                        "   aaa.SSBJGUID    " +
                        " FROM   " +
                        "   (   " +
                        "   SELECT   " +
                        "      com.SSBJBB,   " +
                        "      com.SSBJGUID    " +
                        "   FROM   " +
                        "      DGMOMPTDGFGMCOMPONENT com    " +
                        "   WHERE   " +
                        "      com.DRAWING = '" + mompartsdrawingnumber + "'    " +
                        "      AND com.SEQNO = '0'    " +
                        "   ORDER BY   " +
                        "      SSBJBB DESC    " +
                        "   ) aaa    " +
                        " WHERE   " +
                        "   ROWNUM = 1  ");
                List<DgMomFgmComponent> componentList = dgMomFgmComponentMapper.findComponentList(sql.toString());
                if (componentList == null || componentList.size() == 0) {
                    System.out.println("=========该部件没有零件清单：" + mompartsdrawingnumber);
                } else {
                    //判断是否有BOM，及工艺路线主表；
                    StringBuilder sql222 = new StringBuilder(" SELECT   " +
                            "   bom.ID,   " +
                            "   bom.momby10    " +
                            " FROM   " +
                            "   DGMOMPTDGFGMBOM bom    " +
                            " WHERE   " +
                            "   bom.MOMDATASTATE = 0    " +
                            "   AND bom.MOMSSBJGUID = '" + componentList.get(0).getSSBJGUID() + "'    " +
                            "   AND ROWNUM = 1 ");
                    List<DgMomFgmBom> dgMomFgmBomList = dgMomFgmBomService.findBomInfoList(sql222.toString());
                    if (dgMomFgmBomList == null || dgMomFgmBomList.size() == 0) {
                        //最新版的零件清单未齐套；
                        //更新生产管理表;
                        System.out.println("===========该部件没有BOM:" + mompartsdrawingnumber);
                        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                                " MATERIALPARSESTATUS = 0 " +
                                " where " +
                                " MOMPARTSDRAWINGNUMBER = '" + mompartsdrawingnumber + "' AND SSBJID IS NULL   ");
                        dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql.toString());

                    } else {
                        String momby10 = dgMomFgmBomList.get(0).getMOMBY10();
                        if (momby10 != null && momby10.equals("已转化工艺路线主表")) {
                            StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                                    " MATERIALPARSESTATUS = 1 " +
                                    " where " +
                                    " MOMPARTSDRAWINGNUMBER = '" + mompartsdrawingnumber + "' AND SSBJID IS NULL   ");
                            dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql.toString());
                            //===================================================
                            //查询工艺路线明细；
                            StringBuilder gylxmxSql = new StringBuilder(" SELECT    " +
                                    "    BOM.MOMBOMID,    " +
                                    "    BOM.MOMSSBJGUID,    " +
                                    "    ROUTEMX.ID     " +
                                    " FROM    " +
                                    "    DGMOMPTDGFGMBOM BOM    " +
                                    "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTE ROUTE ON BOM.MOMBOMID = ROUTE.MOMBY10    " +
                                    "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX ROUTEMX ON ROUTE.ID = ROUTEMX.PARENTID     " +
                                    " WHERE    " +
                                    "    BOM.MOMSSBJGUID = '" + componentList.get(0).getSSBJGUID() + "'     " +
                                    "    AND ROUTEMX.ID IS NOT NULL     " +
                                    "    AND BOM.MOMDATASTATE = 0     " +
                                    "    AND ROUTE.MOMDATASTATE = 0     " +
                                    "    AND ROUTEMX.MOMDATASTATE = 0 ");
                            List<DgMomFgmBom> dgMomFgmBomList333 = dgMomFgmBomService.findBomInfoList(gylxmxSql.toString());
                            if (dgMomFgmBomList333 != null && dgMomFgmBomList333.size() > 0) {
                                //存在工艺路线明细;
                                //更新生产管理表;
                                StringBuilder updateSql111 = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                                        " MATERIALPARSESTATUS = 2 " +
                                        " where " +
                                        " MOMPARTSDRAWINGNUMBER = '" + mompartsdrawingnumber + "' AND SSBJID IS NULL    ");
                                dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql111.toString());
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * momby16 :排料当前使用版本
     * momby15 :初始化版本
     * @param drawing
     */
    @Override
    public void findScglDataAndUpdateMaterialParseStatus333(String drawing) {
//        List<DgMomGlclfscgl> dgMomGlclfscglList = dgMomGlclfscglService.findScglData222();
//        if (dgMomGlclfscglList != null && dgMomGlclfscglList.size() > 0) {
//            for (DgMomGlclfscgl dgMomGlclfscgl : dgMomGlclfscglList) {
//                String mompartsdrawingnumber = dgMomGlclfscgl.getMOMPARTSDRAWINGNUMBER();
//                //查询零件清单，获取版本最大的数据;
//                StringBuilder sql = new StringBuilder("  SELECT   " +
//                        "   aaa.SSBJBB,   " +
//                        "   aaa.SSBJGUID    " +
//                        " FROM   " +
//                        "   (   " +
//                        "   SELECT   " +
//                        "      com.SSBJBB,   " +
//                        "      com.SSBJGUID    " +
//                        "   FROM   " +
//                        "      DGMOMPTDGFGMCOMPONENT com    " +
//                        "   WHERE   " +
//                        "      com.DRAWING = '" + mompartsdrawingnumber + "'    " +
//                        "      AND com.SEQNO = '0'    " +
//                        "   ORDER BY   " +
//                        "      SSBJBB DESC    " +
//                        "   ) aaa    " +
//                        " WHERE   " +
//                        "   ROWNUM = 1  ");
//                List<DgMomFgmComponent> componentList = dgMomFgmComponentMapper.findComponentList(sql.toString());
//                if (componentList == null || componentList.size() == 0) {
//                    System.out.println("=========该部件没有零件清单：" + mompartsdrawingnumber);
//                } else {
//                    //有数据
//                    StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
//                            " MOMBY15 = '"+componentList.get(0).getSSBJBB()+"' " +
//                            " where " +
//                            " MOMPARTSDRAWINGNUMBER = '" + mompartsdrawingnumber + "' ");
//                    dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql.toString());
//                }
//            }
//        }
        //==============================================================================================================
        List<DgMomGlclfscgl> dgMomGlclfscglList222 = dgMomGlclfscglService.findScglData333();
        if (dgMomGlclfscglList222 != null && dgMomGlclfscglList222.size() > 0) {
            for (DgMomGlclfscgl dgMomGlclfscgl : dgMomGlclfscglList222) {
                String ssbjid = dgMomGlclfscgl.getSSBJID();
                //查询零件清单，获取版;
                StringBuilder sql = new StringBuilder(" SELECT com.SSBJBB " +
                        " FROM DGMOMPTDGFGMCOMPONENT com " +
                        " WHERE com.ssbjguid = '"+ssbjid+"'  " +
                        " AND com.SEQNO = '0'  ");

                List<DgMomFgmComponent> componentList = dgMomFgmComponentMapper.findComponentList(sql.toString());
                if (componentList == null || componentList.size() == 0) {
                    System.out.println("=========无效的SSBJID");
                } else {
                    //有数据
                    StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
                            " MOMBY16 = '"+componentList.get(0).getSSBJBB()+"' " +
                            " where " +
                            " id = '" + dgMomGlclfscgl.getId() + "' ");
                    dgMomGlclfscglService.updateScglMaterialparseStatus(updateSql.toString());
                }
            }
        }

    }
    @Override
    public List<DgMomFgmComponent> findComponentListSql(String SqlString) {
        return dgMomFgmComponentMapper.findComponentListSql(SqlString);
    }

    @Override
    public List<DgMomFgmComponent> findNextComponentByLevelcode(String momlevelcode) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    COM.*     " +
                " FROM    " +
                "    DGMOMPTDGFGMBOM BOM     " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT COM ON BOM.MOMCOMPONENTGID = COM.ID     " +
                " WHERE    " +
                "    BOM.MOMDATASTATE = 0     " +
                "    AND COM.ISDELETE = 0     " +
                "    AND BOM.MOMLEVELCODE like '" + momlevelcode + "%' " +
                "    ORDER BY com.ZJLXH   ");
        return dgMomFgmComponentMapper.findNextComponentByLevelcode(sql.toString());
    }

    @Override
    public List<DgMomFgmComponent> findComponentListByDrawing222(String dc_drawing, String ssbjbb) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENT com     " +
                " WHERE    " +
                "    com.ISDELETE = '0'     " +
                "    AND com.SSBJDH = '" + dc_drawing + "/厂内生产'     " +
                "    AND com.SSBJBB = '" + ssbjbb + "'     " +
                " ORDER BY    " +
                "    ZJLXH ");
        return dgMomFgmComponentMapper.findComponentListByDrawing222(sql.toString());
    }

    @Override
    public void batchUpdateComponentListGSBZ(String ssbjid) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMCOMPONENT " +
                " SET UDA3N = '工时已处理' WHERE SSBJGUID IN (" + StringUtilPlus.conversionDataForIn(ssbjid) + ") ");
        dgMomFgmComponentMapper.batchUpdateComponentListUda9(sql.toString());
    }

    @Override
    public List<DgMomFgmComponent> findComponentListByDrawing111(String drawing111) {
        if (drawing111 != null && !drawing111.equals("")) {
            StringBuilder sql = new StringBuilder("SELECT  " +
                    "  com.SSBJGUID   " +
                    " FROM  " +
                    "  DGMOMPTDGFGMCOMPONENT com   " +
                    " WHERE  " +
                    "  DRAWING = '" + drawing111 + "'   " +
                    "  AND SEQNO = 0   " +
                    " ORDER BY  " +
                    "  com.SSBJBB");
            return dgMomFgmComponentMapper.findComponentList(sql.toString());
        } else {
            StringBuilder sql = new StringBuilder(" SELECT    " +
                    "    com.SSBJGUID     " +
                    " FROM    " +
                    "    DGMOMPTDGFGMCOMPONENT com     " +
                    " WHERE    " +
                    "    DRAWING IN ( SELECT DISTINCT MOMPARTSDRAWINGNUMBER FROM DGMOMPTDGMOMGLCLFSCGL WHERE HASDELETED = '0' )     " +
                    "    AND SEQNO = '0'     " +
                    " ORDER BY    " +
                    "    com.VERSION DESC,    " +
                    "    com.SSBJGUID,    " +
                    "    com.SSBJBB FETCH FIRST 10000 ROWS ONLY ");
            return dgMomFgmComponentMapper.findComponentList(sql.toString());
        }
    }


    @Override
    public void findAllComponentList() {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "   *   " +
                " FROM  " +
                "   ( SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE " +
                " UDA2N IS NULL " +
                " AND ( ROUTELINE LIKE '%外协%' OR ROUTELINE LIKE '%外委%' ) ORDER BY VERSION DESC )   " +
                " WHERE  " +
                "   ROWNUM <= 200000  ");
        List<DgMomFgmComponent> componentList = dgMomFgmComponentMapper.findComponentList(sql.toString());
        if (componentList != null && componentList.size() > 0) {
            for (DgMomFgmComponent dgMomFgmComponent : componentList) {
                outsourcingtype_yp(dgMomFgmComponent);
            }
            List<DgMomFgmComponent> updateEntities = componentList.stream()
                    .map(item -> {
                        DgMomFgmComponent entity = new DgMomFgmComponent();
                        entity.setID(item.getID());
                        entity.setUDA2N(item.getUDA2N());
                        return entity;
                    })
                    .collect(Collectors.toList());
//            updateBatchById(updateEntities);
            //saveOrUpdateBatch(componentList);

            // 分批处理，每1000条提交一次
            int batchSize = 100;
            for (int i = 0; i < updateEntities.size(); i += batchSize) {
                int end = Math.min(i + batchSize, updateEntities.size());
                List<DgMomFgmComponent> batchList = updateEntities.subList(i, end);
                updateBatchById(batchList);
            }



        }
    }

    @Override
    public List<DgMomFgmComponent> findNextComponentListByCode(String partcode, String bjth, String ssbjbb) {

        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   com.SSBJGUID,   " +
                "   com.PROCESSNUMBER as SEQNO,   " +
                "   com.MATERIELMARK as CLBZ,   " +
                "   com.USEMATERIALLENGTH as LEN    " +
                " FROM   " +
                "   DGMOMPTMOMDGFGMPLMLJQD com    " +
                " WHERE   " +
                "   com.MOMDATASTATE = '0'    " +
                "   AND com.BJTH = '29G211MX'    " +
                "   AND com.SSBJBB = 'D'    " +
                "   AND com.CADCODE = ( SELECT DISTINCT com.CADCODE FROM DGMOMPTMOMDGFGMPLMLJQD com " +
                " WHERE com.PARTCODE = '"+partcode+"' AND com.BJTH = '"+bjth+"' AND com.SSBJBB = '"+ssbjbb+"' )    " +
                "   AND com.PARTCODE != '"+partcode+"' ");

        return dgMomFgmComponentMapper.findComponentList(sql.toString());
    }

    @Override
    public DgMomFgmComponent finfMaxNewComponentList(StringBuilder sql2) {
        return dgMomFgmComponentMapper.finfMaxNewComponentList(sql2.toString());
    }


    /**
     * 根据工艺路线判断外协还是外委
     * @param "5"：厂内外协厂内 "6"：厂内外委
     *                   "7"：厂内外协外委
     */
    private void outsourcingtype_yp(DgMomFgmComponent dgmomfgmcomponent) {
        String route_line = dgmomfgmcomponent.getROUTELINE();
        if (route_line != null && !route_line.equals("")) {
            //判断外协和外委  (外协一定有外协字段，，外委有可能有外委，也有可能没有;)
            if (route_line.contains("外协") && route_line.contains("外委")  && route_line.contains("0")) {
                dgmomfgmcomponent.setUDA2N("7"); //厂内外协外委
            } else if (route_line.contains("外委") && !route_line.contains("外协")  && route_line.contains("0")) {
                dgmomfgmcomponent.setUDA2N("6"); //厂内外委
            } else if (route_line.contains("外协") && !route_line.contains("外委")  && route_line.contains("0")) {
                dgmomfgmcomponent.setUDA2N("5"); //厂内外协
            } else if (route_line.contains("外协") && route_line.contains("外委")  && !route_line.contains("0")) {
                dgmomfgmcomponent.setUDA2N("4"); //外协外委
            } else if (route_line.contains("外委") && !route_line.contains("外协")  && !route_line.contains("0")) {
                dgmomfgmcomponent.setUDA2N("2"); //外委
            } else if (route_line.contains("外协") && !route_line.contains("外委")  && !route_line.contains("0")) {
                dgmomfgmcomponent.setUDA2N("1"); //外协
            }
        }
    }


    private void toComponentListZH(String Uda1n,String compname, DgMomFgmComponent dgMomFgmComponent, List<DgMomFgmComponent> dgMomFgmComponentList_temp) {
        if (!compname.equals("空")) {
            //dgMomFgmComponent.setUDA1N(Uda1n);
            //处理材质
            compname = compname.replace("[]", "");
            dgMomFgmComponent.setPLMGUIGE(compname);
            compname = compname.replace("（正）", "");
            compname = compname.replace("（反）", "");
            compname = compname.replace("(正)", "");
            compname = compname.replace("（正）", "");
            compname = compname.replace("(反)", "");
            compname = compname.replace("（反）", "");

            compname = compname.replace("(左)", "");
            compname = compname.replace("(右)", "");

            compname = compname.replace("（左）", "");
            compname = compname.replace("（右）", "");




            //处理，长，宽，厚度等；
            //只包含δ
            if (compname.contains("δ") && !compname.contains("φ") && !compname.contains("×") && !compname.contains(";")) {
                compname = compname.replace("δ", "");
                //壁厚
                dgMomFgmComponent.setWALLTHICK(compname);
                //厚度
                dgMomFgmComponent.setTHICK(compname);
                dgMomFgmComponentList_temp.add(dgMomFgmComponent);
            } else if (compname.contains("φ") && compname.contains("×")
                    && !compname.contains("L=")
                    && !compname.contains("/")
                    && !compname.contains(";")) {
                compname = compname.replace("φ", "");
                String diameter = compname.split("×")[0];
                dgMomFgmComponent.setDIAMETER(diameter);

                if(compname.split("×")[1].contains("-")){
                    String wallthick = compname.split("×")[1].split("-")[0];
                    String thick = compname.split("×")[1].split("-")[0];
                    dgMomFgmComponent.setWALLTHICK(wallthick);
                    dgMomFgmComponent.setTHICK(thick);
                    String uda5c = compname.split("×")[1].split("-")[1];
                    dgMomFgmComponent.setUDA5C(uda5c);

                }else{
                    String wallthick = compname.split("×")[1];
                    String thick = compname.split("×")[1];
                    dgMomFgmComponent.setWALLTHICK(wallthick);
                    dgMomFgmComponent.setTHICK(thick);
                }
                dgMomFgmComponentList_temp.add(dgMomFgmComponent);
            } else if (compname.contains("φ") && compname.contains("×")
                    && compname.contains("L=")
                    && compname.contains(";")) {
                compname = compname.replace("φ", "");
                String compname_temp = compname.split(";")[0];
                String diameter = compname_temp.split("×")[0];
                String wallthick = compname_temp.split("×")[1];
                String thick = compname_temp.split("×")[1];
                dgMomFgmComponent.setDIAMETER(diameter);
                dgMomFgmComponent.setWALLTHICK(wallthick);
                dgMomFgmComponent.setTHICK(thick);
                String len = compname.split(";")[1].replace("L=", "");
                dgMomFgmComponent.setLEN(len);
                dgMomFgmComponentList_temp.add(dgMomFgmComponent);
            }
        }
    }

    public String nullvalues(String values){
        if(values != null && !values.equals("")){
            return values;
        }
        return "空";
    }

    //查询指定字符串是否出现多次；
    public static boolean isCxDc(String str, char target){
        int index = str.indexOf(target);
        int count = 0;
        while (index != -1) {
            count++;
            index = str.indexOf(target, index + 1);
        }
        if (count > 1) {
            System.out.println("字符串包含字符" + target + "多次");
            return true;
        }
        return false;
    }

    @Override
    public DgMomFgmComponent findComponentBySsbjguidAndDrawingNum(String ssbjguid, String drawing, String seqno) {
        if (StringUtilPlus.isEmpty(ssbjguid) || StringUtilPlus.isEmpty(drawing) || seqno == null) {
            return null;
        }
        return dgMomFgmComponentMapper.findComponentBySsbjguidAndDrawingAndSeqno(ssbjguid, drawing, seqno);
    }

    @Override
    public boolean updateBendregion(String id, String bendRegionJson) {
        if (StringUtilPlus.isEmpty(id)) {
            return false;
        }
        return dgMomFgmComponentMapper.updateBendregion(id, bendRegionJson) > 0;
    }

}
