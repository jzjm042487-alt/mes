package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import com.yuejun.dgwebservice.bean.DgMomFgmComponentTemp;
import com.yuejun.domain.mapper.DgMomFgmComponentMapper;
import com.yuejun.domain.mapper.DgMomFgmComponentTempMapper;
import com.yuejun.domain.service.DgMomFgmComponentService;
import com.yuejun.domain.service.DgMomFgmComponentTempService;
import com.yuejun.util.MathUtil;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import static com.yuejun.domain.service.impl.DgMomFgmComponentServiceImpl.isCxDc;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmComponentTempServiceImpl extends ServiceImpl<DgMomFgmComponentTempMapper, DgMomFgmComponentTemp> implements DgMomFgmComponentTempService {

    @Autowired
    private DgMomFgmComponentTempMapper dgMomFgmComponentTempMapper;

    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;

    @Autowired
    private DgMomFgmComponentMapper dgMomFgmComponentMapper;




    /**
     * 零件清单临时表转正式表；
     */
    @Override
    public void tempComponentListToComponentList() {
        //查询未转化的零件清单数据;
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  *   " +
                " FROM  " +
                "  ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND ISZL = 1 " +
                "  AND SSBJGUID IN ( " +
//                "'{0A48721B-8CCE-4E32-88A1-107365F5391B}' " +
                        " SELECT   " +
                        "   SSBJGUID    " +
                        " FROM   " +
                        "   CAPP_COMPONENTS_LIST_IF_TEMP com    " +
                        " WHERE   " +
                        "   com.SEQ_NO = '0'    " +
                        "   AND com.DRAWING IN ( '197N2421MX' " +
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
                " ) "+
//                "  AND INSTR(NVL(LJLB,'空'),'长管含油包管:' ) = 0  " +
//                "  AND INSTR(NVL(LJLB,'空'),'短管含油包管:' ) = 0  " +
                "  GROUP BY SSBJGUID ) aa   " +
                " WHERE  " +
                "  ROWNUM <= 600 ");
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql.toString());
        if(!dgMomFgmComponentTempList.isEmpty()){
            String ssbjguids = dgMomFgmComponentTempList.stream().map(DgMomFgmComponentTemp::getSSBJGUID).collect(Collectors.joining(","));
            System.out.println("本次要处理的零件清单=========="+ssbjguids);
            StringBuilder sql11 = new StringBuilder(" SELECT *   " +
                    " FROM  DGMOMPTDGFGMCOMPONENTTEMP   " +
                    " WHERE  " +
                    "  ISDELETE = 0   " +
                    "  AND ISZL = 1   " +
                    "  AND DRAWING IS NOT NULL AND SEQNO IS NOT NULL    " +
                    "  AND SSBJGUID IN ("+ StringUtilPlus.conversionDataForIn(ssbjguids) +")  " +
                    " ORDER BY  " +
                    "  SSBJGUID ");
            System.out.println("执行sql打印=========="+sql11);
            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList11 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql11.toString());
            //0代表已整理数据
            int iszl = 0;
            //更新数据整理状态；
            dgMomFgmComponentTempMapper.batchUpdateZlStatue(iszl,StringUtilPlus.conversionDataForIn(ssbjguids));
            if(!dgMomFgmComponentTempList11.isEmpty()){
                List<DgMomFgmComponent> dgMomFgmComponentList = new ArrayList<>();
                for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList11) {
                    DgMomFgmComponent dgMomFgmComponent = new DgMomFgmComponent();
                    BeanUtils.copyProperties(dgMomFgmComponentTemp,dgMomFgmComponent);
                    if(dgMomFgmComponent.getJLXH() != null && !dgMomFgmComponent.getJLXH().equals("")){
                        dgMomFgmComponent.setZJLXH(Integer.parseInt(dgMomFgmComponent.getJLXH()));
                    }
                    dgMomFgmComponentList.add(dgMomFgmComponent);
                }
                //保存到正式表中;
                if(!dgMomFgmComponentList.isEmpty()){
                    dgMomFgmComponentService.saveBatch(dgMomFgmComponentList);
                    //103车间业务，处理无图问题
                    String[] split = ssbjguids.split(",");
                    for (String s : split) {
                         //判断该部件是否是103车间产品；
                         List<DgMomFgmComponent>  dgMomFgmComponentList1 =  dgMomFgmComponentService.findComponentListBySsbjId(s);
                         if(dgMomFgmComponentList1 != null && dgMomFgmComponentList1.size() > 0){
                             //判断是否存在管屏，并且管屏的工艺路线在103;
                             boolean iszcj = false;
                             for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList1) {
                                 String compname = dgMomFgmComponent.getCOMPNAME();
                                 String routeline = dgMomFgmComponent.getROUTELINE();
                                 if(compname!=null && !compname.equals("")
                                         && routeline!=null && !routeline.equals("")
                                         && compname.contains("管屏")
                                         && routeline.equals("103") ){
                                     iszcj = true;
                                     break;
                                 }
                             }
                             if(iszcj){
                                 //103车间产品
                                 for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList1) {
                                     String compname = dgMomFgmComponent.getCOMPNAME();
                                     String routeline = dgMomFgmComponent.getROUTELINE();
                                     String drawing = dgMomFgmComponent.getDRAWING();
                                     String seqno = dgMomFgmComponent.getSEQNO();
                                     if(compname!=null && !compname.equals("")
                                             && routeline!=null && !routeline.equals("")
                                             && compname.contains("管屏")
                                             && routeline.equals("103") ){
                                         //查询下及无图的“内螺纹管"，"管子"，"钢管"
                                         String gjz = "内螺纹管,管子,钢管";
                                         List<DgMomFgmComponent>  dgMomFgmComponentList2 =  dgMomFgmComponentService.findComponentListByGPXJ(s,seqno,gjz);
                                         if(dgMomFgmComponentList2!=null && dgMomFgmComponentList2.size() > 0){
                                             for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList2) {
                                                 momFgmComponent.setDRAWING(drawing);
                                             }
                                             //批量更新
                                             dgMomFgmComponentService.saveOrUpdateBatch(dgMomFgmComponentList2);
                                         }
                                     }
                                 }
                             }
                         }
                    }
                }
            }
        }
    }



    /**
     * 零件清单临时表处理油包管；
     * 重构零件清单；
     * 长管含油包管:
     */
    public void tempComponentListToComponentList111(String drawing) {
        //查询未转化的零件清单数据;
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  *   " +
                " FROM  " +
                "  ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND ISZL = 1 AND instr(LJLB,'长管含油包管:') > 0 " +
                "  and jlxh is not null  ");
                if(!StringUtilPlus.isEmpty(drawing)){
                    sql.append(" and ssbjdh = '"+drawing+"/厂内生产' ");
                }
                sql.append(
                "  GROUP BY SSBJGUID ) aa   " +
                " WHERE  " +
                "  ROWNUM <= 10 ");
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql.toString());
        if(!dgMomFgmComponentTempList.isEmpty()){
            for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList) {
                String ssbjguids = dgMomFgmComponentTemp.getSSBJGUID();
                try {
                    System.out.println("本次要处理的零件清单=========="+ssbjguids);
                    StringBuilder sql11 = new StringBuilder(" SELECT * FROM  DGMOMPTDGFGMCOMPONENTTEMP  WHERE  " +
                            "  ISDELETE = 0  AND ISZL = 1 AND DRAWING IS NOT NULL  AND seqNO IS NOT NULL   " +
                            "  AND SSBJGUID = '"+ssbjguids+"'  " +
                            " ORDER BY  " +
                            "  SEQNO ");
                    System.out.println("执行sql打印=========="+sql11);
                    for (int i = 0; i <= 100; i++) {
                        //判断是否还有未处理的数据；
                        StringBuilder sqlpp = new StringBuilder(" SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENTTEMP " +
                                " WHERE ISDELETE = 0 AND ISZL = 1 AND instr(LJLB,'长管含油包管:') > 0 " +
                                " and jlxh is not null and ssbjguid = '"+ssbjguids+"'  ");
                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempListpp = dgMomFgmComponentTempMapper.findTempComponentListWZL(sqlpp.toString());
                        if(dgMomFgmComponentTempListpp == null || dgMomFgmComponentTempListpp.size() == 0){
                            break;
                        }

                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList11 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql11.toString());
                        //处理零件清单；
                        //考虑2中情况；
                        //第一种 2/1-2 无子集情况，但是要处理同级命名问题和记录序号问题；
                        for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList11) {
                            if( momFgmComponentTemp.getLJLB() != null
                                    && !momFgmComponentTemp.getLJLB().equals("")
                                    && momFgmComponentTemp.getLJLB().contains("长管含油包管:")
                                    && momFgmComponentTemp.getSEQNO().split("-").length == 2){
                                //记录序号
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList22 = toHandleJlxh(momFgmComponentTemp,sql11.toString());
                                //处理SEQNO;
                                //根据父级，获取子集数据；
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList33 = new ArrayList<>();
                                String s = momFgmComponentTemp.getSEQNO().split("-")[0];
                                for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList22) {
                                    if(fgmComponentTemp.getSEQNO().contains(s+"-")){
                                        String s1 = momFgmComponentTemp.getSEQNO().split("-")[1];
                                        if(momFgmComponentTemp.getUDA2C() != null){
                                            s1 = momFgmComponentTemp.getUDA2C().split("-")[1];
                                        }
                                        String s2 = fgmComponentTemp.getSEQNO().split("-")[1];
                                        if(fgmComponentTemp.getUDA2C() != null){
                                            s2 = fgmComponentTemp.getUDA2C().split("-")[1];
                                        }
                                        if(Integer.parseInt(s2) > Integer.parseInt(s1)){
                                            //需要 +1;
                                            fgmComponentTemp.setUDA2C(s+"-"+(Integer.parseInt(s2)+1));
                                            dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        } else if (Integer.parseInt(s2) == Integer.parseInt(s1)){
                                            if(fgmComponentTemp.getGYBZ().contains("按图加工坡口")){
                                                fgmComponentTemp.setUDA2C(s+"-"+(Integer.parseInt(s2)+1));
                                                dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                            }else{
//                                         fgmComponentTemp.setUDA2(fgmComponentTemp.getSEQNO());
//                                         dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                            }
                                        } else if (Integer.parseInt(s2) < Integer.parseInt(s1)){
//                                     fgmComponentTemp.setUDA2(fgmComponentTemp.getSEQNO());
//                                     dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        }
                                    }
                                }
                                //层级序号处理完毕;
                                saveOrUpdateBatch(dgMomFgmComponentTempList33);
                                break;
                            }else if(momFgmComponentTemp.getLJLB() != null
                                    && !momFgmComponentTemp.getLJLB().equals("")
                                    && momFgmComponentTemp.getLJLB().contains("长管含油包管:")
                                    && !momFgmComponentTemp.getSEQNO().contains("-")){
                                //记录序号
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList22 = toHandleJlxh(momFgmComponentTemp,sql11.toString());
                                //处理SEQNO;
                                //根据父级，获取兄弟节点数据；
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList33 = new ArrayList<>();
                                String s = momFgmComponentTemp.getSEQNO().split("/")[0];
                                for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList22) {
                                    if( !s.equals(fgmComponentTemp.getSEQNO().split("/")[0])  ||  !fgmComponentTemp.getSEQNO().contains("/") || fgmComponentTemp.getSEQNO().contains("-") || fgmComponentTemp.getSEQNO().contains("G")){
                                        continue;
                                    }
                                    if(Integer.parseInt(s) > Integer.parseInt(fgmComponentTemp.getSEQNO().split("/")[0])){
                                        continue;
                                    }


                                    String s1 = momFgmComponentTemp.getSEQNO().split("/")[1];
                                    String s2 = fgmComponentTemp.getSEQNO().split("/")[1];


                                    if(momFgmComponentTemp.getUDA2C() != null){
                                        s1 = momFgmComponentTemp.getUDA2C().split("/")[1];
                                    }
                                    if(fgmComponentTemp.getUDA2C() != null){
                                        s2 = fgmComponentTemp.getUDA2C().split("/")[1];
                                    }



                                    if(Integer.parseInt(s2) > Integer.parseInt(s1)){
                                        //需要 +1;
                                        fgmComponentTemp.setUDA2C(s+"/"+(Integer.parseInt(s2)+1));
                                        dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        //判断是否存在下级，如果没有下级，不处理；
                                        String seqno = fgmComponentTemp.getSEQNO()+"-";
                                        for (DgMomFgmComponentTemp fgmComponentTemp22 : dgMomFgmComponentTempList22) {
                                            if(fgmComponentTemp22.getSEQNO().contains(seqno)){
                                                String seqno1 = fgmComponentTemp22.getSEQNO();
                                                seqno1 = seqno1.replace(fgmComponentTemp.getSEQNO(),"");
                                                seqno1 = fgmComponentTemp.getUDA2C()+seqno1;
                                                fgmComponentTemp22.setUDA2C(seqno1);
                                                dgMomFgmComponentTempList33.add(fgmComponentTemp22);
                                            }
                                        }
                                    } else if (Integer.parseInt(s2) == Integer.parseInt(s1)){
                                        if(fgmComponentTemp.getGYBZ() != null){
                                            if(fgmComponentTemp.getGYBZ().contains("按图加工坡口")){
                                                fgmComponentTemp.setUDA2C(s+"/"+(Integer.parseInt(s2)+1));
                                                dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                            }
                                        }

                                    } else if (Integer.parseInt(s2) < Integer.parseInt(s1)){
                                        //fgmComponentTemp.setUDA2(fgmComponentTemp.getSEQNO());
                                        //dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                    }
                                }
                                //层级序号处理完毕;
                                saveOrUpdateBatch(dgMomFgmComponentTempList33);
                                break;
                            }
                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                    StringBuilder sql_yl = new StringBuilder(" UPDATE DGMOMPTDGFGMCOMPONENTTEMP    " +
                            " SET ISZL = 0,   " +
                            " UDA9 = '解析异常，请排查错误原因'    " +
                            " WHERE   " +
                            "   SSBJGUID = '"+ssbjguids+"'  ");
                    dgMomFgmComponentTempMapper.updateComponentTempSQL(sql_yl.toString());
                }
            }
        }
    }


    /**
     * 零件清单临时表处理油包管；
     * 重构零件清单；
     * 短管含油包管:
     */
    public void tempComponentListToComponentList222(String drawing) {
        //查询未转化的零件清单数据;
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  *   " +
                " FROM  " +
                "  ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND ISZL = 1 AND instr(LJLB,'短管含油包管:') > 0 " +
                "  and jlxh is not null  ");
        if(!StringUtilPlus.isEmpty(drawing)){
            sql.append(" and ssbjdh = '"+drawing+"/厂内生产' ");
        }
        sql.append(
                "  GROUP BY SSBJGUID ) aa   " +
                        " WHERE  " +
                        "  ROWNUM <= 10 ");
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql.toString());
        if(!dgMomFgmComponentTempList.isEmpty()){
            for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList) {
                String ssbjguids = dgMomFgmComponentTemp.getSSBJGUID();
                try {

                    System.out.println("本次要处理的零件清单=========="+ssbjguids);
                    StringBuilder sql11 = new StringBuilder(" SELECT * FROM  DGMOMPTDGFGMCOMPONENTTEMP  WHERE  " +
                            "  ISDELETE = 0  AND ISZL = 1 AND DRAWING IS NOT NULL  AND seqNO IS NOT NULL   " +
                            "  AND SSBJGUID = '"+ssbjguids+"'  " +
                            " ORDER BY  " +
                            "  SEQNO ");
                    System.out.println("执行sql打印=========="+sql11);
                    for (int i = 0; i <= 100; i++) {
                        //判断是否还有未处理的数据；
                        StringBuilder sqlpp = new StringBuilder(" SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENTTEMP " +
                                " WHERE ISDELETE = 0 AND ISZL = 1 AND instr(LJLB,'短管含油包管:') > 0 " +
                                " and jlxh is not null and ssbjguid = '"+ssbjguids+"'  ");
                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempListpp = dgMomFgmComponentTempMapper.findTempComponentListWZL(sqlpp.toString());
                        if(dgMomFgmComponentTempListpp == null || dgMomFgmComponentTempListpp.size() == 0){
                            break;
                        }

                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList11 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql11.toString());
                        //处理零件清单；
                        //考虑2中情况；
                        //第一种 2/1-2 无子集情况，但是要处理同级命名问题和记录序号问题；
                        for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList11) {
                            if( momFgmComponentTemp.getLJLB() != null
                                    && !momFgmComponentTemp.getLJLB().equals("")
                                    && momFgmComponentTemp.getLJLB().contains("短管含油包管:")
                                    && momFgmComponentTemp.getSEQNO().split("-").length == 2){
                                //记录序号
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList22 = toHandleJlxh222(momFgmComponentTemp,sql11.toString());
                                //处理SEQNO;
                                //根据父级，获取子集数据；
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList33 = new ArrayList<>();
                                String s = momFgmComponentTemp.getSEQNO().split("-")[0];
                                for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList22) {
                                    if(fgmComponentTemp.getSEQNO().contains(s+"-")){
                                        String s1 = momFgmComponentTemp.getSEQNO().split("-")[1];
                                        if(momFgmComponentTemp.getUDA2C() != null){
                                            s1 = momFgmComponentTemp.getUDA2C().split("-")[1];
                                        }
                                        String s2 = fgmComponentTemp.getSEQNO().split("-")[1];
                                        if(fgmComponentTemp.getUDA2C() != null){
                                            s2 = fgmComponentTemp.getUDA2C().split("-")[1];
                                        }
                                        if(Integer.parseInt(s2) > Integer.parseInt(s1)){
                                            //需要 +1;
                                            fgmComponentTemp.setUDA2C(s+"-"+(Integer.parseInt(s2)+1));
                                            dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        } else if (Integer.parseInt(s2) == Integer.parseInt(s1)){

                                            if(fgmComponentTemp.getGYBZ() != null){
                                                if(fgmComponentTemp.getGYBZ().contains("按图加工坡口")){
                                                    fgmComponentTemp.setUDA2C(s+"/"+(Integer.parseInt(s2)+1));
                                                    dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                                }
                                            }

                                        } else if (Integer.parseInt(s2) < Integer.parseInt(s1)){
//                                     fgmComponentTemp.setUDA2(fgmComponentTemp.getSEQNO());
//                                     dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        }
                                    }
                                }
                                //层级序号处理完毕;
                                saveOrUpdateBatch(dgMomFgmComponentTempList33);
                                break;
                            }else if(momFgmComponentTemp.getLJLB() != null
                                    && !momFgmComponentTemp.getLJLB().equals("")
                                    && momFgmComponentTemp.getLJLB().contains("短管含油包管:")
                                    && !momFgmComponentTemp.getSEQNO().contains("-")){
                                //记录序号
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList22 = toHandleJlxh222(momFgmComponentTemp,sql11.toString());
                                //处理SEQNO;
                                //根据父级，获取兄弟节点数据；
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList33 = new ArrayList<>();
                                String s = momFgmComponentTemp.getSEQNO().split("/")[0];
                                for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList22) {
                                    if( !s.equals(fgmComponentTemp.getSEQNO().split("/")[0])  ||  !fgmComponentTemp.getSEQNO().contains("/") || fgmComponentTemp.getSEQNO().contains("-") || fgmComponentTemp.getSEQNO().contains("G")){
                                        continue;
                                    }
                                    if(Integer.parseInt(s) > Integer.parseInt(fgmComponentTemp.getSEQNO().split("/")[0])){
                                        continue;
                                    }


                                    String s1 = momFgmComponentTemp.getSEQNO().split("/")[1];
                                    String s2 = fgmComponentTemp.getSEQNO().split("/")[1];


                                    if(momFgmComponentTemp.getUDA2C() != null){
                                        s1 = momFgmComponentTemp.getUDA2C().split("/")[1];
                                    }
                                    if(fgmComponentTemp.getUDA2C() != null){
                                        s2 = fgmComponentTemp.getUDA2C().split("/")[1];
                                    }



                                    if(Integer.parseInt(s2) > Integer.parseInt(s1)){
                                        //需要 +1;
                                        fgmComponentTemp.setUDA2C(s+"/"+(Integer.parseInt(s2)+1));
                                        dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        //判断是否存在下级，如果没有下级，不处理；
                                        String seqno = fgmComponentTemp.getSEQNO()+"-";
                                        for (DgMomFgmComponentTemp fgmComponentTemp22 : dgMomFgmComponentTempList22) {
                                            if(fgmComponentTemp22.getSEQNO().contains(seqno)){
                                                String seqno1 = fgmComponentTemp22.getSEQNO();
                                                seqno1 = seqno1.replace(fgmComponentTemp.getSEQNO(),"");
                                                seqno1 = fgmComponentTemp.getUDA2C()+seqno1;
                                                fgmComponentTemp22.setUDA2C(seqno1);
                                                dgMomFgmComponentTempList33.add(fgmComponentTemp22);
                                            }
                                        }
                                    } else if (Integer.parseInt(s2) == Integer.parseInt(s1)){
                                        if(fgmComponentTemp.getGYBZ().contains("按图加工坡口")){
                                            fgmComponentTemp.setUDA2C(s+"/"+(Integer.parseInt(s2)+1));
                                            dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        }else{
                                            //fgmComponentTemp.setUDA2(fgmComponentTemp.getSEQNO());
                                            //dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                        }
                                    } else if (Integer.parseInt(s2) < Integer.parseInt(s1)){
                                        //fgmComponentTemp.setUDA2(fgmComponentTemp.getSEQNO());
                                        //dgMomFgmComponentTempList33.add(fgmComponentTemp);
                                    }
                                }
                                //层级序号处理完毕;
                                saveOrUpdateBatch(dgMomFgmComponentTempList33);
                                break;
                            }
                        }
                    }
                }catch (Exception e){

                    e.printStackTrace();
                    StringBuilder sql_yl = new StringBuilder(" UPDATE DGMOMPTDGFGMCOMPONENTTEMP    " +
                            " SET ISZL = 0,   " +
                            " UDA9 = '解析异常，请排查错误原因'    " +
                            " WHERE   " +
                            "   SSBJGUID = '"+ssbjguids+"'  ");
                    dgMomFgmComponentTempMapper.updateComponentTempSQL(sql_yl.toString());

                }

            }
        }
    }

    /**
     * 重构零件清单；
     * 无管段层级 管屏--》管圈--》管段
     * 管段缺失
     */
    @Override
    public void tempComponentListToComponentList333(String ssbjguid) {
        //查询有缺失管段的部件; {02AD7A2B-C8FB-4842-8B37-2D52D34B0773}
        String UDA1C = "管段缺失已处理！！！";
        String ljlb = "管圈";
        StringBuilder sql111 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                                " SSBJGUID = '"+ssbjguid+"' " +
                                                " AND LJLB = '"+ljlb+"' ");
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList111 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql111.toString());
        if(dgMomFgmComponentTempList111 != null && dgMomFgmComponentTempList111.size() > 0){
            //管圈存在；判断是否缺失管段；
            for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList111) {
                //查询最新SEQ_NO;
                momFgmComponentTemp = dgMomFgmComponentTempMapper.selectById(momFgmComponentTemp.getID());
                String seqno = momFgmComponentTemp.getSEQNO()+"-%";
                StringBuilder sql222 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                        " SSBJGUID = '"+ssbjguid+"' " +
                        " AND SEQNO like '"+seqno+"' ");
                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList222 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql222.toString());
                if(dgMomFgmComponentTempList222 != null && dgMomFgmComponentTempList222.size() > 0){
                    System.out.println("==========================该管圈下存在管段=====================");
                }else{
                    System.out.println("==========================该管圈下不存在管段，自动补充；=====================");
                    //JLXH * 10
                    StringBuilder sql333 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '"+ssbjguid+"' ");
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList333 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql333.toString());
                    for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList333) {
                        if(fgmComponentTemp.getUDA2C() == null){  //记录原始的层级;
                            fgmComponentTemp.setUDA2C(fgmComponentTemp.getSEQNO());
                        }
                        Integer jlxh = Integer.parseInt(fgmComponentTemp.getJLXH());
                        fgmComponentTemp.setJLXH((jlxh*10)+"");
                    }
                    //批量更新；
                    saveOrUpdateBatch(dgMomFgmComponentTempList333);

                    //复制自己本身；作为其子集；其中，LJLB+1,SEQ_NO:1/1-->1/1-1；
                    momFgmComponentTemp.setID(UUID.randomUUID().toString());
                    Integer jlxh = Integer.parseInt(momFgmComponentTemp.getJLXH());
                    momFgmComponentTemp.setJLXH((jlxh*10+1)+"");
                    momFgmComponentTemp.setUDA2C(momFgmComponentTemp.getSEQNO());
                    momFgmComponentTemp.setSEQNO(momFgmComponentTemp.getSEQNO()+"-1");
                    momFgmComponentTemp.setLJLB("管段");
                    //插入数据
                    save(momFgmComponentTemp);
                    //重排记录序号
                    StringBuilder sql444 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '"+ssbjguid+"' " +
                            " ORDER BY " +
                            " TO_NUMBER( JLXH, '99999999.99999999' ) ");
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList444 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql444.toString());
                    int jlxh_temp = 0;
                    for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList444) {
                        jlxh_temp++;
                        fgmComponentTemp.setJLXH(jlxh_temp+"");
                    }
                    saveOrUpdateBatch(dgMomFgmComponentTempList444);
                }
            }
            //批量更新状态；
            dgMomFgmComponentTempMapper.batchUpdateGDStatue(UDA1C,StringUtilPlus.conversionDataForIn(ssbjguid));
        }else{
            System.out.println("==========================管圈不存在，无法处理管段问题=====================");
        }
    }


    /**
     * 重构零件清单；
     * 管屏借用,借用同部件下的零件
     */
    @Override
    public void tempComponentListToComponentList444(String ssbjguid) {

        String UDA3C = "管屏借用,借用同部件下的零件已处理完毕！！！";


        String ljlb = "管屏";
        StringBuilder sql111 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                " SSBJGUID = '" + ssbjguid + "' " +
                " AND LJLB = '" + ljlb + "' ");

        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList111 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql111.toString());
        if (dgMomFgmComponentTempList111 != null && dgMomFgmComponentTempList111.size() > 0) {
            for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList111) {
                momFgmComponentTemp = dgMomFgmComponentTempMapper.selectById(momFgmComponentTemp.getID());
                //判断该管屏的上级是否是部件
                String seqno = momFgmComponentTemp.getSEQNO();
                String qty_gp1 = momFgmComponentTemp.getQTY();
                //判断当前层级；
                if (seqno.contains("/") && !seqno.contains("-")) {
                    //当前层级是第三级满足条件;
                    //判断该管屏是否有下级零件
                    String seqno_temp = momFgmComponentTemp.getSEQNO() + "-%";
                    StringBuilder sql222 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '" + ssbjguid + "' " +
                            " AND SEQNO like '" + seqno_temp + "' ");
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList222 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql222.toString());
                    if (dgMomFgmComponentTempList222 != null && dgMomFgmComponentTempList222.size() > 0) {
                        //存在下级不做处理；
                        System.out.println("==================管屏的下级零件存在不做处理");
                    } else {
                        //满足条件;
                        //根据图号,查询借用件的下级零件;
                        String drawing = momFgmComponentTemp.getDRAWING();
                        StringBuilder sql333 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                " SSBJGUID = '" + ssbjguid + "' " +
                                " AND DRAWING = '" + drawing + "' and JLXH != '"+momFgmComponentTemp.getJLXH()+"' ");
                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList3333 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql333.toString());
                        if (dgMomFgmComponentTempList3333 != null && dgMomFgmComponentTempList3333.size() > 0) {
                            for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList3333) {
                                //找到了借用件的零件信息；
                                String seqno1 = dgMomFgmComponentTemp.getSEQNO();
                                //借用件的管屏，数量；
                                String qty_gp2 = dgMomFgmComponentTemp.getQTY();
                                //查找其下级零件
                                if (!seqno1.contains("/")) {
                                    //借用的是当前管屏；
                                    //查询其下级；
                                    String seqno_temp1 = seqno1 + "/%";
                                    StringBuilder sql444 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                            " SSBJGUID = '" + ssbjguid + "' " +
                                            " AND SEQNO like '" + seqno_temp1 + "' ORDER BY TO_NUMBER(JLXH, '9999.999') ");
                                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList444 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql444.toString());
                                    if (dgMomFgmComponentTempList444 != null && dgMomFgmComponentTempList444.size() > 0) {
                                       //该管屏下有子集
                                        List<Integer> seq_nos = new ArrayList<>();
                                        //判断当前第三层级排的最大值；
                                        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList444) {
                                            String seqno2 = fgmComponentTemp.getSEQNO();
                                            if (seqno2.contains("/") && !seqno2.contains("-")) {
                                                seq_nos.add(Integer.parseInt(seqno2.split("/")[1]));
                                            }
                                        }
                                        //把这部分零件添加到管屏下面；
                                        String s = seqno.split("/")[0];
                                        String jlxh = momFgmComponentTemp.getJLXH();
                                        Double jsq = 0.000;
                                        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList444) {
                                            fgmComponentTemp.setID(UUID.randomUUID().toString());
                                            String s1 = fgmComponentTemp.getSEQNO().split("/")[0];
                                            if(fgmComponentTemp.getUDA2C() == null){
                                                fgmComponentTemp.setUDA2C(fgmComponentTemp.getSEQNO());
                                            }
                                            fgmComponentTemp.setSEQNO(fgmComponentTemp.getSEQNO().replace(s1 + "/", s+"/"));
                                            jsq+=0.001;
                                            fgmComponentTemp.setJLXH(MathUtil.addPlus(jlxh,jsq,3)+"");
                                            //数量问题;
                                            int i = MathUtil.divide(fgmComponentTemp.getQTY(), qty_gp2, 2).intValue();
                                            fgmComponentTemp.setQTY(MathUtil.multiply_2(i,qty_gp1,2).intValue()+"");
                                        }

                                        //==========================================================================
                                        //处理兄弟节点的SEQ_NO问题;
                                        String seqno2 = momFgmComponentTemp.getSEQNO();
                                        String s2 = seqno2.split("/")[0];
                                        //获取下级节点;
                                        String seqno_temp2 = s2 + "/%";
                                        StringBuilder sql555 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                                " SSBJGUID = '" + ssbjguid + "' " +
                                                " AND SEQNO like '" + seqno_temp2 + "' and  instr(SEQNO,'-') = 0 and SEQNO != '"+seqno2+"'    ORDER BY TO_NUMBER(JLXH, '9999.999') ");
                                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList555 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql555.toString());
                                        int jsq_temp = 0;
                                        if(dgMomFgmComponentTempList555 != null && dgMomFgmComponentTempList555.size() > 0){
                                            for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList555) {
                                                Integer max = seq_nos.stream().reduce(seq_nos.get(0), Integer::max);
                                                String seqno3 = fgmComponentTemp.getSEQNO();
                                                if(fgmComponentTemp.getUDA2C()==null){
                                                    fgmComponentTemp.setUDA2C(seqno3);
                                                }
                                                jsq_temp++;
                                                max+=jsq_temp;
                                                fgmComponentTemp.setSEQNO(s2 + "/" + max);
                                                saveOrUpdate(fgmComponentTemp);
                                                //查询是否存在下级；
                                                //如果存在;更新SEQ_NO;
                                                String seqno_temp3 = seqno3 + "-%";
                                                StringBuilder sql666 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                                        " SSBJGUID = '" + ssbjguid + "' " +
                                                        " AND SEQNO like '" + seqno_temp3 + "' ");
                                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList666 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql666.toString());
                                                if (dgMomFgmComponentTempList666 != null && dgMomFgmComponentTempList666.size() > 0) {
                                                    for (DgMomFgmComponentTemp componentTemp : dgMomFgmComponentTempList666) {
                                                        if(componentTemp.getUDA2C()==null){
                                                            componentTemp.setUDA2C(componentTemp.getSEQNO());
                                                        }
                                                        componentTemp.setSEQNO(componentTemp.getSEQNO().replace(seqno3,fgmComponentTemp.getSEQNO()));
                                                    }
                                                    saveOrUpdateBatch(dgMomFgmComponentTempList666);
                                                }
                                            }
                                        }
                                        //==========================================================================
                                        //批量插入数据
                                        saveOrUpdateBatch(dgMomFgmComponentTempList444);
                                        //删除当前产品;
                                        momFgmComponentTemp.setISDELETE("1");
                                        saveOrUpdate(momFgmComponentTemp);

                                        //重新构建记录序号;
                                        //重排记录序号
                                        StringBuilder sql777 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                                " SSBJGUID = '"+ssbjguid+"' " +
                                                " ORDER BY " +
                                                " TO_NUMBER( JLXH, '9999.999' ) ");
                                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList777 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql777.toString());
                                        int jlxh_temp = 0;
                                        for (DgMomFgmComponentTemp fgmComponentTemp777 : dgMomFgmComponentTempList777) {
                                            jlxh_temp++;
                                            fgmComponentTemp777.setJLXH(jlxh_temp+"");
                                            if(fgmComponentTemp777.getUDA2C() == null){
                                                fgmComponentTemp777.setUDA2C(fgmComponentTemp777.getSEQNO());
                                            }
                                        }
                                        saveOrUpdateBatch(dgMomFgmComponentTempList777);
                                        dgMomFgmComponentTempMapper.batchUpdateGPJYStatue(UDA3C,StringUtilPlus.conversionDataForIn(ssbjguid));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }else{
            System.out.println(ssbjguid + ":该部件没有管屏=====================");
        }
    }


    /**
     * 重构零件清单；
     * 管屏借用,借用同部件下的零件
     */
    @Override
    public void tempComponentListToComponentList444444(String ssbjguid) {
        String UDA3C = "管屏借用,借用同部件下的零件已处理完毕！！！";
        String ljlb = "管屏";
        StringBuilder sql111 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                " SSBJGUID = '" + ssbjguid + "' " +
                " AND LJLB = '" + ljlb + "' ");

        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList111 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql111.toString());
        if (dgMomFgmComponentTempList111 != null && dgMomFgmComponentTempList111.size() > 0) {
            for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList111) {
                momFgmComponentTemp = dgMomFgmComponentTempMapper.selectById(momFgmComponentTemp.getID());
                //判断该管屏的上级是否是部件
                String seqno = momFgmComponentTemp.getSEQNO();
                String qty_gp1 = momFgmComponentTemp.getQTY();
                //判断当前层级；
                if (seqno.contains("/") && !seqno.contains("-")) {
                    //当前层级是第三级满足条件;
                    //判断该管屏是否有下级零件
                    String seqno_temp = momFgmComponentTemp.getSEQNO() + "-%";
                    StringBuilder sql222 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '" + ssbjguid + "' " +
                            " AND SEQNO like '" + seqno_temp + "' ");
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList222 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql222.toString());
                    if (dgMomFgmComponentTempList222 != null && dgMomFgmComponentTempList222.size() > 0) {
                        //存在下级不做处理；
                        System.out.println("==================管屏的下级零件存在");
                        for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList222) {
                            dgMomFgmComponentTemp.setISDELETE("1");
                        }
                        saveOrUpdateBatch(dgMomFgmComponentTempList222);
                    }

                    //else {
//                        //满足条件;
//                        //根据图号,查询借用件的下级零件;
//                        String drawing = momFgmComponentTemp.getDRAWING();
//                        StringBuilder sql333 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
//                                " SSBJGUID = '" + ssbjguid + "' " +
//                                " AND DRAWING = '" + drawing + "' and JLXH != '"+momFgmComponentTemp.getJLXH()+"' ");
//                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList3333 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql333.toString());
//                        if (dgMomFgmComponentTempList3333 != null && dgMomFgmComponentTempList3333.size() > 0) {
//                            for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList3333) {
//                                //找到了借用件的零件信息；
//                                String seqno1 = dgMomFgmComponentTemp.getSEQNO();
//                                //借用件的管屏，数量；
//                                String qty_gp2 = dgMomFgmComponentTemp.getQTY();
//                                //查找其下级零件
//                                if (!seqno1.contains("/")) {
//                                    //借用的是当前管屏；
//                                    //查询其下级；
//                                    String seqno_temp1 = seqno1 + "/%";
//                                    StringBuilder sql444 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
//                                            " SSBJGUID = '" + ssbjguid + "' " +
//                                            " AND SEQNO like '" + seqno_temp1 + "' ORDER BY TO_NUMBER(JLXH, '9999.999') ");
//                                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList444 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql444.toString());
//                                    if (dgMomFgmComponentTempList444 != null && dgMomFgmComponentTempList444.size() > 0) {
//                                        //该管屏下有子集
//                                        List<Integer> seq_nos = new ArrayList<>();
//                                        //判断当前第三层级排的最大值；
//                                        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList444) {
//                                            String seqno2 = fgmComponentTemp.getSEQNO();
//                                            if (seqno2.contains("/") && !seqno2.contains("-")) {
//                                                seq_nos.add(Integer.parseInt(seqno2.split("/")[1]));
//                                            }
//                                        }
//                                        //把这部分零件添加到管屏下面；
//                                        String s = seqno.split("/")[0];
//                                        String jlxh = momFgmComponentTemp.getJLXH();
//                                        Double jsq = 0.000;
//                                        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList444) {
//                                            fgmComponentTemp.setID(fgmComponentTemp.getID() + "GB");
//                                            String s1 = fgmComponentTemp.getSEQNO().split("/")[0];
//                                            if(fgmComponentTemp.getUDA2C() == null){
//                                                fgmComponentTemp.setUDA2C(fgmComponentTemp.getSEQNO());
//                                            }
//                                            fgmComponentTemp.setSEQNO(fgmComponentTemp.getSEQNO().replace(s1 + "/", s+"/"));
//                                            jsq+=0.001;
//                                            fgmComponentTemp.setJLXH(MathUtil.addPlus(jlxh,jsq,3)+"");
//                                            //数量问题;
//                                            int i = MathUtil.divide(qty_gp1, qty_gp2, 2).intValue();
//                                            fgmComponentTemp.setQTY(MathUtil.multiply_2(i,fgmComponentTemp.getQTY(),2).intValue()+"");
//                                        }
//
//                                        //==========================================================================
//                                        //处理兄弟节点的SEQ_NO问题;
//                                        String seqno2 = momFgmComponentTemp.getSEQNO();
//                                        String s2 = seqno2.split("/")[0];
//                                        //获取下级节点;
//                                        String seqno_temp2 = s2 + "/%";
//                                        StringBuilder sql555 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
//                                                " SSBJGUID = '" + ssbjguid + "' " +
//                                                " AND SEQNO like '" + seqno_temp2 + "' and  instr(SEQNO,'-') = 0 and SEQNO != '"+seqno2+"'    ORDER BY TO_NUMBER(JLXH, '9999.999') ");
//                                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList555 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql555.toString());
//                                        int jsq_temp = 0;
//                                        if(dgMomFgmComponentTempList555 != null && dgMomFgmComponentTempList555.size() > 0){
//                                            for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList555) {
//                                                Integer max = seq_nos.stream().reduce(seq_nos.get(0), Integer::max);
//                                                String seqno3 = fgmComponentTemp.getSEQNO();
//                                                if(fgmComponentTemp.getUDA2C()==null){
//                                                    fgmComponentTemp.setUDA2C(seqno3);
//                                                }
//                                                jsq_temp++;
//                                                max+=jsq_temp;
//                                                fgmComponentTemp.setSEQNO(s2 + "/" + max);
//                                                saveOrUpdate(fgmComponentTemp);
//                                                //查询是否存在下级；
//                                                //如果存在;更新SEQ_NO;
//                                                String seqno_temp3 = seqno3 + "-%";
//                                                StringBuilder sql666 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
//                                                        " SSBJGUID = '" + ssbjguid + "' " +
//                                                        " AND SEQNO like '" + seqno_temp3 + "' ");
//                                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList666 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql666.toString());
//                                                if (dgMomFgmComponentTempList666 != null && dgMomFgmComponentTempList666.size() > 0) {
//                                                    for (DgMomFgmComponentTemp componentTemp : dgMomFgmComponentTempList666) {
//                                                        if(componentTemp.getUDA2C()==null){
//                                                            componentTemp.setUDA2C(componentTemp.getSEQNO());
//                                                        }
//                                                        componentTemp.setSEQNO(componentTemp.getSEQNO().replace(seqno3,fgmComponentTemp.getSEQNO()));
//                                                    }
//                                                    saveOrUpdateBatch(dgMomFgmComponentTempList666);
//                                                }
//                                            }
//                                        }
//                                        //==========================================================================
//                                        //批量插入数据
//                                        saveOrUpdateBatch(dgMomFgmComponentTempList444);
//                                        //删除当前产品;
//                                        momFgmComponentTemp.setISDELETE("1");
//                                        saveOrUpdate(momFgmComponentTemp);
//
//                                        //重新构建记录序号;
//                                        //重排记录序号
//                                        StringBuilder sql777 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
//                                                " SSBJGUID = '"+ssbjguid+"' " +
//                                                " ORDER BY " +
//                                                " TO_NUMBER( JLXH, '9999.999' ) ");
//                                        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList777 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql777.toString());
//                                        int jlxh_temp = 0;
//                                        for (DgMomFgmComponentTemp fgmComponentTemp777 : dgMomFgmComponentTempList777) {
//                                            jlxh_temp++;
//                                            fgmComponentTemp777.setJLXH(jlxh_temp+"");
//                                            if(fgmComponentTemp777.getUDA2C() == null){
//                                                fgmComponentTemp777.setUDA2C(fgmComponentTemp777.getSEQNO());
//                                            }
//                                        }
//                                        saveOrUpdateBatch(dgMomFgmComponentTempList777);
//                                        dgMomFgmComponentTempMapper.batchUpdateGPJYStatue(UDA3C,StringUtilPlus.conversionDataForIn(ssbjguid));
//                                        break;
//                                    }
//                                }
//                            }
//                        }
                    //}
                }
            }
        }else{
            System.out.println(ssbjguid + ":该部件没有管屏=====================");
        }
    }



    /**
     * 重构零件清单；
     * 管屏数量与管屏下管圈数量并非1:1关系
     */
    @Override
    public void tempComponentListToComponentList555(String ssbjguid) {
        for (int ig = 0; ig < 60; ig++) {
            String UDA4C = "管屏数量与管屏下的管圈数量不一致情况已处理完毕！！！";
            String ljlb = "管屏";
            StringBuilder sql111 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                    " SSBJGUID = '" + ssbjguid + "' " +
                    " AND LJLB = '" + ljlb + "' ");
            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList111 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql111.toString());
            if (dgMomFgmComponentTempList111 != null && dgMomFgmComponentTempList111.size() > 0) {
                for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList111) {
                    momFgmComponentTemp = dgMomFgmComponentTempMapper.selectById(momFgmComponentTemp.getID());
                    String seqno = momFgmComponentTemp.getSEQNO();
                    String qty = momFgmComponentTemp.getQTY();
                    //根据管屏查询下级管圈，匹配QTY;
                    String seqno_temp2 = seqno + "/%";
                    StringBuilder sql222 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '" + ssbjguid + "' " +
                            " AND SEQNO like '" + seqno_temp2 + "' and  instr(SEQNO,'-') = 0 and qty != '"+qty+"' AND LJLB = '管圈'  ORDER BY TO_NUMBER(JLXH, '9999.999') ");

                    String seqno_temp21 = seqno + "/%";
                    StringBuilder sql2221 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '" + ssbjguid + "' " +
                            " AND SEQNO like '" + seqno_temp21 + "'   ORDER BY TO_NUMBER(JLXH, '9999.999') ");
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList2221 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql2221.toString());
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList222 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql222.toString());
                    if(dgMomFgmComponentTempList222 != null && dgMomFgmComponentTempList222.size() > 0){
                        //存在符合条件的数据；
                        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList222) {
                            fgmComponentTemp = dgMomFgmComponentTempMapper.selectById(fgmComponentTemp.getID());
                            String qty1 = fgmComponentTemp.getQTY();
                            int i = MathUtil.divide(qty1, qty).intValue();
                            if(i > 1){
                                //更新当前管圈的QTY;
                                fgmComponentTemp.setQTY(MathUtil.multiply_2(qty,(i-1),2).intValue()+"");
                                saveOrUpdate(fgmComponentTemp);
                                //填充i组数据;
                                //先只考虑一组数据;
                                //获取当前管圈及下级零件;
                                //获取下级节点;
                                String seqno_temp3 = fgmComponentTemp.getSEQNO() + "-%";
                                StringBuilder sql333 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                        " SSBJGUID = '" + ssbjguid + "' " +
                                        " AND SEQNO like '" + seqno_temp3 + "'  ORDER BY TO_NUMBER(JLXH, '9999.999') ");
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList333 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql333.toString());
                                if(dgMomFgmComponentTempList333 != null && dgMomFgmComponentTempList333.size() > 0){
                                    //管圈的下级存在零件;
                                    //更新管圈的下级零件；
                                    for (DgMomFgmComponentTemp componentTemp : dgMomFgmComponentTempList333) {
                                        String qty2 = componentTemp.getQTY();
                                        int bs = MathUtil.divide(qty2,i,2).intValue();
                                        componentTemp.setQTY(MathUtil.multiply_2(bs,(i-1),2).intValue()+"");
                                    }
                                    saveOrUpdateBatch(dgMomFgmComponentTempList333);
                                }
                                //查询当前管屏下最大零件的SEQ_NO;
                                String seqno_temp4 = seqno + "/%";
                                StringBuilder sql444 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                        " SSBJGUID = '" + ssbjguid + "' " +
                                        " AND SEQNO like '" + seqno_temp4 + "' and  instr(SEQNO,'-') = 0   ORDER BY TO_NUMBER(JLXH, '9999.999') ");
                                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList444 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql444.toString());
                                List<Integer> seq_nos = new ArrayList<>();
                                for (DgMomFgmComponentTemp componentTemp : dgMomFgmComponentTempList444) {
                                    seq_nos.add(Integer.parseInt(componentTemp.getSEQNO().split("/")[1]));
                                }
                                Integer max = seq_nos.stream().reduce(seq_nos.get(0), Integer::max);
                                fgmComponentTemp.setID(UUID.randomUUID().toString());
                                fgmComponentTemp.setGYSL(null);

                                fgmComponentTemp.setQTY(qty);
                                if(fgmComponentTemp.getUDA2C() == null){
                                    fgmComponentTemp.setUDA2C(fgmComponentTemp.getSEQNO());
                                }
                                fgmComponentTemp.setSEQNO(momFgmComponentTemp.getSEQNO()+"/"+(max+1));
                                if(dgMomFgmComponentTempList333 != null && dgMomFgmComponentTempList333.size() > 0){
                                    String jlxh = dgMomFgmComponentTempList2221.get(dgMomFgmComponentTempList2221.size()-1).getJLXH();
                                    fgmComponentTemp.setJLXH(MathUtil.addPlus(jlxh,"0.001",3).toString());
                                    save(fgmComponentTemp);
                                    Double js = 0.002;
                                    //更新管圈的下级零件;
                                    for (DgMomFgmComponentTemp componentTemp : dgMomFgmComponentTempList333) {

                                        if(componentTemp.getUDA2C() == null){
                                            componentTemp.setUDA2C(componentTemp.getSEQNO());
                                        }
                                        componentTemp.setID(UUID.randomUUID().toString());
                                        componentTemp.setSEQNO(componentTemp.getSEQNO().replace(componentTemp.getSEQNO().split("-")[0],fgmComponentTemp.getSEQNO()));
                                        componentTemp.setJLXH(MathUtil.addPlus(jlxh,js,3).toString());
                                        js+=0.001;
                                        String qty2 = componentTemp.getQTY();
                                        int bs = MathUtil.divide(qty2,(i-1),2).intValue();
                                        componentTemp.setQTY(bs+"");
                                        componentTemp.setGYSL(null);
                                    }
                                    saveOrUpdateBatch(dgMomFgmComponentTempList333);
                                }else{
                                    DgMomFgmComponentTemp dgMomFgmComponentTemp1 = dgMomFgmComponentTempList444.get(dgMomFgmComponentTempList444.size() - 1);
                                    String jlxh = dgMomFgmComponentTemp1.getJLXH();
                                    //管圈下面无子件
                                    fgmComponentTemp.setJLXH(MathUtil.addPlus(jlxh,"0.001",3).toString());
                                    save(fgmComponentTemp);
                                }
                            }
                            //重新构建记录序号;
                            //重排记录序号
                            StringBuilder sql555 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                    " SSBJGUID = '"+ssbjguid+"' " +
                                    " ORDER BY " +
                                    " TO_NUMBER( JLXH, '9999.999' ) ");
                            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList555 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql555.toString());
                            int jlxh_temp = 0;
                            for (DgMomFgmComponentTemp fgmComponentTemp555 : dgMomFgmComponentTempList555) {
                                jlxh_temp++;
                                fgmComponentTemp555.setJLXH(jlxh_temp+"");

                                if(fgmComponentTemp555.getUDA2C() == null){
                                    fgmComponentTemp555.setUDA2C(fgmComponentTemp555.getSEQNO());
                                }
                            }
                            saveOrUpdateBatch(dgMomFgmComponentTempList555);
                            dgMomFgmComponentTempMapper.batchUpdateGPStatue(UDA4C,StringUtilPlus.conversionDataForIn(ssbjguid));
                        }
                    }else{
                        System.out.println("==================该管屏下没有符合条件的管圈!!!==================");
                    }

                }

            }
        }
    }

    /**
     * 重构零件清单；
     * 管圈数量与管段数量并非1:1关系
     */
    @Override
    public void tempComponentListToComponentList666(String ssbjguid) {
        for (int ig = 0; ig < 60; ig++) {
            String UDA5C = "管圈数量与管段数量不一致情况已处理完毕！！！";
            String ljlb = "管圈";
            StringBuilder sql111 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                    " SSBJGUID = '" + ssbjguid + "' " +
                    " AND LJLB = '" + ljlb + "' ");
            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList111 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql111.toString());
            if(dgMomFgmComponentTempList111!=null && dgMomFgmComponentTempList111.size() >0){
                //判断管圈下的管段的设计数量是否一致；
                for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList111) {
                    momFgmComponentTemp = dgMomFgmComponentTempMapper.selectById(momFgmComponentTemp.getID());
                    String seqno = momFgmComponentTemp.getSEQNO()+"-";
                    StringBuilder findNextGdInfoSql = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                            " SSBJGUID = '" + ssbjguid + "' " +
                            " AND SEQNO like '" + seqno + "%' and QTY > "+momFgmComponentTemp.getQTY()+"  ORDER BY TO_NUMBER(JLXH, '9999.999')  ");
                    List<DgMomFgmComponentTemp> dgMomFgmComponentTempList222 = dgMomFgmComponentTempMapper.findTempComponentListWZL(findNextGdInfoSql.toString());
                    if(dgMomFgmComponentTempList222 != null && dgMomFgmComponentTempList222.size() > 0){
                        //管圈与管段的数量不一致；
                        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList222) {
                            fgmComponentTemp = dgMomFgmComponentTempMapper.selectById(fgmComponentTemp.getID());

                            fgmComponentTemp.setQTY(MathUtil.subtract(Integer.parseInt(fgmComponentTemp.getQTY()),Integer.parseInt(momFgmComponentTemp.getQTY())).intValue()+"");
                            //数据更新；
                            saveOrUpdate(fgmComponentTemp);
                            //--------------------------------------------------------------------------------------
                            fgmComponentTemp.setID(UUID.randomUUID().toString());
                            fgmComponentTemp.setGYSL(null);
                            fgmComponentTemp.setQTY(momFgmComponentTemp.getQTY());
                            //查询当前管屏下最大零件的SEQ_NO;
                            String seqno_temp4 = seqno + "_";
                            StringBuilder sql444 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                    " SSBJGUID = '" + ssbjguid + "' " +
                                    " AND SEQNO like '" + seqno_temp4 + "'    ORDER BY TO_NUMBER(JLXH, '9999.999') desc ");
                            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList444 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql444.toString());
                            DgMomFgmComponentTemp dgMomFgmComponentTemp1 = dgMomFgmComponentTempList444.get(0);

                            Integer max = Integer.parseInt(dgMomFgmComponentTemp1.getSEQNO().split("-")[1]);
                            fgmComponentTemp.setSEQNO(seqno+""+(max+1));
                            Double add = MathUtil.addPlus(dgMomFgmComponentTemp1.getJLXH(), "0.001",3);
                            fgmComponentTemp.setJLXH(add.toString());
                            saveOrUpdate(fgmComponentTemp);
                            //重构零件清单;
                            //--------------------------------------------------------------------------------------
                            //重新构建记录序号;
                            //重排记录序号
                            StringBuilder sql555 = new StringBuilder("SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE ISDELETE = 0 AND " +
                                    " SSBJGUID = '"+ssbjguid+"' " +
                                    " ORDER BY " +
                                    " TO_NUMBER( JLXH, '9999.999' ) ");
                            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList555 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql555.toString());
                            int jlxh_temp = 0;
                            for (DgMomFgmComponentTemp fgmComponentTemp555 : dgMomFgmComponentTempList555) {
                                jlxh_temp++;
                                fgmComponentTemp555.setJLXH(jlxh_temp+"");

                                if(fgmComponentTemp555.getUDA2C() == null){
                                    fgmComponentTemp555.setUDA2C(fgmComponentTemp555.getSEQNO());
                                }
                            }
                            saveOrUpdateBatch(dgMomFgmComponentTempList555);
                            dgMomFgmComponentTempMapper.batchUpdateGPStatue(UDA5C,StringUtilPlus.conversionDataForIn(ssbjguid));
                        }
                    }
                }
            }else{
                System.out.println("该部件下没有管圈数据!!!");
            }
        }
    }

    @Override
    public void tempComponentListToComponentList103(String cj,String drawing111) {

        //查询未转化的零件清单数据;
        StringBuilder sql = new StringBuilder(" SELECT SSBJGUID FROM " +
                " DGMOMPTDGFGMCOMPONENTTEMP " +
                " WHERE " +
                " ISDELETE = 0 " +
                " AND ISZL = 1  " +
                " AND SEQNO = '0'  " +
                " AND SUBSTR( FARM, 1, 3 ) = '"+cj+"'" +
                " ");
                if(!StringUtilPlus.isEmpty(drawing111)){
                    sql.append(" AND SSBJGUID IN (SELECT " +
                            "  SSBJGUID " +
                            " FROM " +
                            "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
                            " WHERE " +
                            "  DRAWING = '"+drawing111+"' " +
                            "  AND SEQ_NO = '0')  ");
                }
        sql.append(" AND ROWNUM <= 100 ");
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql.toString());
        if(dgMomFgmComponentTempList != null && dgMomFgmComponentTempList.size() > 0){
            //==============================
            String ssbjguids = dgMomFgmComponentTempList.stream().map(DgMomFgmComponentTemp::getSSBJGUID).collect(Collectors.joining(","));
            //==============================
            System.out.println("本次要处理的零件清单=========="+ssbjguids);
            StringBuilder sql11 = new StringBuilder(" SELECT *   " +
                    " FROM  DGMOMPTDGFGMCOMPONENTTEMP   " +
                    " WHERE  " +
                    "  ISDELETE = 0  " +
                    "  AND ISZL = 1   " +
                    "  AND DRAWING IS NOT NULL AND SEQNO IS NOT NULL    " +
                    "  AND SSBJGUID IN ("+ StringUtilPlus.conversionDataForIn(ssbjguids) +")  " +
                    " ORDER BY  " +
                    "  SSBJGUID ");
            System.out.println("执行sql打印=========="+sql11);
            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList11 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql11.toString());
            //0代表已整理数据
            int iszl = 0;
            //更新数据整理状态
            dgMomFgmComponentTempMapper.batchUpdateZlStatue(iszl,StringUtilPlus.conversionDataForIn(ssbjguids));
            if(!dgMomFgmComponentTempList11.isEmpty()) {
                //========================【记录序号】字符串转整型处理===========================================================
                List<DgMomFgmComponent> dgMomFgmComponentList = new ArrayList<>();
                for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList11) {
                    DgMomFgmComponent dgMomFgmComponent = new DgMomFgmComponent();
                    BeanUtils.copyProperties(dgMomFgmComponentTemp, dgMomFgmComponent);
                    //外协，外委==========================
                    //outsourcingtype_yp(dgMomFgmComponent);
                    if (dgMomFgmComponent.getJLXH() != null && !dgMomFgmComponent.getJLXH().equals("")) {
                        dgMomFgmComponent.setZJLXH(Integer.parseInt(dgMomFgmComponent.getJLXH()));
                    }
                    dgMomFgmComponentList.add(dgMomFgmComponent);
                }
                if (cj.equals("103")) {
                    //========================【103车间业务无图问题】===========================================================
                    //保存到正式表中;
                    if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
                        dgMomFgmComponentService.saveBatch(dgMomFgmComponentList);
                        //103车间业务，处理无图问题
                        String[] split = ssbjguids.split(",");
                        for (String s : split) {
                            //判断该部件是否是103车间产品；
                            List<DgMomFgmComponent> dgMomFgmComponentList1 = dgMomFgmComponentService.findComponentListBySsbjId(s);
                            if (dgMomFgmComponentList1 != null && dgMomFgmComponentList1.size() > 0) {
                                //判断是否存在管屏，并且管屏的工艺路线在103;
                                boolean iszcj = false;
                                for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList1) {
                                    String compname = dgMomFgmComponent.getCOMPNAME();
                                    String routeline = dgMomFgmComponent.getROUTELINE();
                                    if (compname != null && !compname.equals("")
                                            && routeline != null && !routeline.equals("")
                                            && compname.contains("管屏")
                                            && routeline.equals("103")) {
                                        iszcj = true;
                                        break;
                                    }
                                }
                                if (iszcj) {
                                    //103车间产品
                                    for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList1) {
                                        String compname = dgMomFgmComponent.getCOMPNAME();
                                        String routeline = dgMomFgmComponent.getROUTELINE();
                                        String drawing = dgMomFgmComponent.getDRAWING();
                                        String seqno = dgMomFgmComponent.getSEQNO();
                                        if (compname != null && !compname.equals("")
                                                && routeline != null && !routeline.equals("")
                                                && compname.contains("管屏")
                                                && routeline.equals("103")) {
                                            //查询下及无图的“内螺纹管"，"管子"，"钢管"
                                            String gjz = "内螺纹管,管子,钢管";
                                            List<DgMomFgmComponent> dgMomFgmComponentList2 = dgMomFgmComponentService.findComponentListByGPXJ(s, seqno, gjz);
                                            if (dgMomFgmComponentList2 != null && dgMomFgmComponentList2.size() > 0) {
                                                for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList2) {
                                                    momFgmComponent.setDRAWING(drawing);
                                                }
                                                //批量更新
                                                dgMomFgmComponentService.saveOrUpdateBatch(dgMomFgmComponentList2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }else{
                    if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
                        dgMomFgmComponentService.saveBatch(dgMomFgmComponentList);
                    }
                }
            }

            //============================================材质规格长宽等数据===============================================
            String Uda1n = "材质规格长宽等数据已处理！";
            StringBuilder sql1 = new StringBuilder(" SELECT  " +
                    "   SSBJGUID   " +
                    " FROM  " +
                    "   DGMOMPTDGFGMCOMPONENT   " +
                    " WHERE  " +
                    "   UDA1N IS NULL   " +
                    "   AND ISDELETE = 0   " +
                    "   AND SSBJGUID IN  ("+StringUtilPlus.conversionDataForIn(ssbjguids)+") "+
                    " GROUP BY  SSBJGUID ");
            List<DgMomFgmComponent>  dgMomFgmComponentList1 =  dgMomFgmComponentMapper.findComponentList(sql1.toString());
            if(dgMomFgmComponentList1 != null && dgMomFgmComponentList1.size() > 0){
                //一次处理一个部件；
                for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList1) {
                    String ssbjguid = dgMomFgmComponent.getSSBJGUID();
//                    //================完善零件类别处理:该部件下如果存在零件类别为空的数据，那么零件编码相同的数据，零件类别也是相同的========
//                    //查询该部件下零件类别;为空的数据;
//                    StringBuilder sql2 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJGUID = '"+ssbjguid+"' and LJLB IS NULL and COMPCODE IS NOT NULL AND ISDELETE = 0   ");
//                    List<DgMomFgmComponent>  dgMomFgmComponentList2 =  dgMomFgmComponentMapper.findComponentList(sql2.toString());
//                    if(dgMomFgmComponentList2 != null && dgMomFgmComponentList2.size() > 0){
//                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList2) {
//                            //根据零件编码,查询有零件类别的数据;
//                            StringBuilder sql3 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE " +
//                                    " SSBJGUID = '"+ssbjguid+"' " +
//                                    " and (LJLB IS NOT NULL AND LJLB NOT IN ( '长管油包管', '短管油包管' )) " +
//                                    " and COMPCODE = '"+momFgmComponent.getCOMPCODE()+"' ORDER BY ZJLXH  ");
//                            List<DgMomFgmComponent>  dgMomFgmComponentList3 =  dgMomFgmComponentMapper.findComponentList(sql3.toString());
//                            if(dgMomFgmComponentList3 != null && dgMomFgmComponentList3.size() > 0){
//                                String ljlb = dgMomFgmComponentList3.get(0).getLJLB();
//                                momFgmComponent.setLJLB(ljlb);
//                                //更新零件类别；
//                                dgMomFgmComponentService.saveOrUpdate(momFgmComponent);
//                            }
//                        }
//                    }
//                    //================完善零件类别处理:该部件下如果存在零件类别为空的数据，那么零件编码相同的数据，零件类别也是相同的========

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
                            "   SSBJGUID = '"+ssbjguid+"'    " +
                            "   AND COMPCODE IS NOT NULL    " +
                            "   AND ISDELETE = 0   " +
                            " GROUP BY   " +
                            "   COMPCODE   " +
                            "   ) b ON a.ZJLXH = b.ZJLXH   " +
                            " WHERE   " +
                            "   a.SSBJGUID = '"+ssbjguid+"'    " +
                            "   AND a.COMPCODE IS NOT NULL    " +
                            "   AND a.ISDELETE = 0   " +
                            "   AND b.ZJLXH IS NOT NULL   " +
                            "   ORDER BY b.ZJLXH     ");
                    List<DgMomFgmComponent>  dgMomFgmComponentList4 =  dgMomFgmComponentMapper.findComponentList(sql4.toString());
                    if(dgMomFgmComponentList4 != null && dgMomFgmComponentList4.size() > 0){
                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList4) {
                            String compcode = momFgmComponent.getCOMPCODE();
                            Integer zjlxh = momFgmComponent.getZJLXH();
                            //查询相同零件编码，但不是第一个维护的其他零件
                            StringBuilder sql5 = new StringBuilder(" SELECT   " +
                                    "   *   " +
                                    " FROM   " +
                                    "   DGMOMPTDGFGMCOMPONENT    " +
                                    " WHERE   " +
                                    "   SSBJGUID = '"+ssbjguid+"'    " +
                                    "   AND COMPCODE = '"+compcode+"'   " +
                                    "   AND ISDELETE = 0   " +
                                    "   AND ZJLXH != "+zjlxh+" ");
                            List<DgMomFgmComponent>  dgMomFgmComponentList5 =  dgMomFgmComponentMapper.findComponentList(sql5.toString());
                            if(dgMomFgmComponentList5 != null && dgMomFgmComponentList5.size() > 0){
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
                                    dgMomFgmComponentService.saveOrUpdate(fgmComponent);
                                }
                            }
                        }
                    }
                    //解析长宽高;
                    StringBuilder sql5 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJGUID = '"+ssbjguid+"' AND ISDELETE = 0    ");
                    List<DgMomFgmComponent>  dgMomFgmComponentList5 =  dgMomFgmComponentMapper.findComponentList(sql5.toString());
                    if(dgMomFgmComponentList5 != null && dgMomFgmComponentList5.size() > 0){
                        List<DgMomFgmComponent>  dgMomFgmComponentList_temp = new ArrayList<>();
                        for (DgMomFgmComponent dgMomFgmComponent5 : dgMomFgmComponentList5) {
                            String compname = nullvalues(dgMomFgmComponent5.getCOMPNAME());
                            String compcode = nullvalues(dgMomFgmComponent5.getCOMPCODE());
                            String plmname = nullvalues(dgMomFgmComponent5.getPLMNAME());
                            char target = 'φ';
                            if(compcode.equals("空")){
                                if (compname.contains("δ") && !compname.contains("φ") && !compname.contains("×") && !compname.contains(";") &&
                                        !compname.equals("装配用定位孔板δ") ) {
                                    System.out.println("compname:"+compname);
                                    compname = compname.split("δ")[1];
                                    toComponentListZH(Uda1n,compname,dgMomFgmComponent5,dgMomFgmComponentList_temp);
                                }else if(compname.contains("φ")){
                                    if(isCxDc(compname,target)){
                                        continue;
                                    }else{
                                        compname = compname.split("φ")[1];
                                        toComponentListZH(Uda1n,compname,dgMomFgmComponent5,dgMomFgmComponentList_temp);
                                    }
                                }
                            } else {
                                if (!compcode.equals("空")) {
                                    compname = compname.replace(compcode, "");
                                }
                                if (!plmname.equals("空")) {
                                    compname = compname.replace(plmname, "");
                                }
                                if(isCxDc(compname,target)){
                                    continue;
                                }else{
                                    toComponentListZH(Uda1n,compname,dgMomFgmComponent5,dgMomFgmComponentList_temp);
                                }
                            }
                        }
                        //批量更新；
                        if(dgMomFgmComponentList_temp != null && dgMomFgmComponentList_temp.size() > 0){
                            dgMomFgmComponentService.saveOrUpdateBatch(dgMomFgmComponentList_temp);
                        }
                    }
                    //更新该部件下的零件的状态
                    StringBuilder sql6 = new StringBuilder(" update DGMOMPTDGFGMCOMPONENT set " +
                            "UDA1N = '"+Uda1n+"' where SSBJGUID = '"+ssbjguid+"' ");
                    dgMomFgmComponentMapper.batchUpdateComponentListGP(sql6.toString());
                }
            }else{
                System.out.println("===========================================零件清单处理完毕--【材质，规格，长，宽,零件类别】"+new Date());
                System.out.println("===========================================零件清单处理完毕--【材质，规格，长，宽,零件类别】"+new Date());
                System.out.println("===========================================零件清单处理完毕--【材质，规格，长，宽,零件类别】"+new Date());
            }
        }else{
            System.out.println("==========零件清单临时表中【"+cj+"】车间的数据已处理完毕==========="+new Date());
            System.out.println("==========零件清单临时表中【"+cj+"】车间的数据已处理完毕==========="+new Date());
            System.out.println("==========零件清单临时表中【"+cj+"】车间的数据已处理完毕==========="+new Date());
        }
    }

    @Override
    public void updateComponentTempSQ() {
         StringBuilder sql  = new StringBuilder("SELECT DISTINCT " +
                 "  temp.SSBJGUID  " +
                 " FROM " +
                 "  DGMOMPTDGFGMCOMPONENTTEMP temp  " +
                 " WHERE " +
                 "  temp.ISDELETE = 0  " +
                 "  AND temp.LJLB IN ( '长管油包管', '短管油包管', '大管油包管' )  " +
                 "  AND SUBSTR( FARM, 1, 3 ) = '101'  " +
                 "  AND temp.UDA4N IS NULL ");
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql.toString());
        if(dgMomFgmComponentTempList != null && dgMomFgmComponentTempList.size() > 0){
            String ssbjguids = dgMomFgmComponentTempList.stream().map(DgMomFgmComponentTemp::getSSBJGUID).collect(Collectors.joining(","));
            StringBuilder ljSql = new StringBuilder("SELECT   " +
                    "   *    " +
                    " FROM   " +
                    "   DGMOMPTDGFGMCOMPONENTTEMP temp    " +
                    " WHERE   " +
                    "   temp.ISDELETE = 0    " +
                    "   AND temp.SSBJGUID IN ("+StringUtilPlus.conversionDataForIn(ssbjguids)+") ");
            List<DgMomFgmComponentTemp> dgMomFgmComponentTempList111 = dgMomFgmComponentTempMapper.findTempComponentListWZL(ljSql.toString());
            for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList111) {
                String seqno = dgMomFgmComponentTemp.getSEQNO();
                String uda2C = dgMomFgmComponentTemp.getUDA2C();
                dgMomFgmComponentTemp.setSEQNO(uda2C);
                dgMomFgmComponentTemp.setUDA2C(seqno);
                dgMomFgmComponentTemp.setUDA4N("已互换");
            }
            //批量更新
            saveOrUpdateBatch(dgMomFgmComponentTempList111);


            for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentTempList) {
                //该部件存在,长管油包管,短管油包管,大管油包管;
                //补充材质零件类别;
                //查询零件类别为长管含油包管，短管含油包管,大管含油包管的数据;
                StringBuilder sql222 = new StringBuilder(" SELECT  " +
                        "  temp.COMPCODE,  " +
                        "  temp.LJLB   " +
                        " FROM  " +
                        "   DGMOMPTDGFGMCOMPONENTTEMP temp   " +
                        " WHERE  " +
                        "   temp.ISDELETE = 0   " +
                        "   AND temp.LJLB IN ( '长管含油包管', '短管含油包管', '大管含油包管' )   " +
                        "   AND temp.SSBJGUID = '" + dgMomFgmComponentTemp.getSSBJGUID() + "' ");
                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList2222 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql222.toString());
                for (DgMomFgmComponentTemp momFgmComponentTemp : dgMomFgmComponentTempList2222) {
                    String ljlb = "";
                    if (momFgmComponentTemp.getLJLB().contains("长管含油包管")) {
                        ljlb = "长管接头";
                    }
                    if (momFgmComponentTemp.getLJLB().contains("短管含油包管")) {
                        ljlb = "短管接头";
                    }
                    if (momFgmComponentTemp.getLJLB().contains("大管含油包管")) {
                        ljlb = "大管接头";
                    }
                    StringBuilder sql333 = new StringBuilder(" UPDATE DGMOMPTDGFGMCOMPONENTTEMP " +
                            " SET LJLB = '" + ljlb + "' " +
                            " where COMPCODE = '" + momFgmComponentTemp.getCOMPCODE() + "' " +
                            " AND SSBJGUID = '" + momFgmComponentTemp.getSSBJGUID() + "' " +
                            " and LJLB IS NULL ");
                    dgMomFgmComponentTempMapper.batchUpdateLjlb(sql333);
                }
            }
        }
    }

    @Override
    public List<DgMomFgmComponentTemp> findComponentList(String sql) {
        return dgMomFgmComponentTempMapper.findComponentList(sql);
    }

    /**
     * 查询满足条件的零件
     * @param ssbjguid
     * @return
     */
    @Override
    public List<DgMomFgmComponentTemp> findTempComponentList(String ssbjguid) {
        return dgMomFgmComponentTempMapper.findTempComponentList(ssbjguid);
    }

    @Override
    public List<DgMomFgmComponentTemp> findNextTempComponentList(DgMomFgmComponentTemp dgMomFgmComponentTemp) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENTTEMP temp     " +
                " WHERE    " +
                "    temp.ISDELETE = '0'     " +
                "    AND temp.SSBJGUID = '"+dgMomFgmComponentTemp.getSSBJGUID()+"'    " +
                "    AND temp.SEQNO like '"+dgMomFgmComponentTemp.getSEQNO()+"/%' ");
        return dgMomFgmComponentTempMapper.findComponentList(sql.toString());
    }

    @Override
    public List<DgMomFgmComponentTemp> findAllTempComponentList(String ssbjguid) {
        Map<String,Object> selectMap = new HashMap<>();
        selectMap.put("SSBJGUID",ssbjguid);
        selectMap.put("ISDELETE","0");
        return dgMomFgmComponentTempMapper.selectByMap(selectMap);
    }

    @Override
    public void updateComponentTempSQL(String sql) {
        dgMomFgmComponentTempMapper.updateComponentTempSQL(sql);
    }

    private void toComponentListZH(String Uda1n,String compname, DgMomFgmComponent dgMomFgmComponent, List<DgMomFgmComponent> dgMomFgmComponentList_temp) {
        System.out.println("======================="+dgMomFgmComponent.getCOMPNAME());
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
                    && compname.contains(";")
                    && !compname.contains("№")) {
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

    private List<DgMomFgmComponentTemp> toHandleJlxh(DgMomFgmComponentTemp momFgmComponentTemp,String sql11) {
        Integer qty = Integer.parseInt(momFgmComponentTemp.getQTY());
        Integer ybg = 0;
        String[] gybzs =  momFgmComponentTemp.getLJLB().split(";");
        for (String gybz : gybzs) {
            if(gybz.contains("长管含油包管:")){
                momFgmComponentTemp.setLJLB("长管接头");
                ybg = Integer.parseInt(gybz.replace("长管含油包管:",""));
                break;
            }
        }
        momFgmComponentTemp.setQTY((qty-ybg)+"");
        DgMomFgmComponentTemp momFgmComponentTemp_new =  new DgMomFgmComponentTemp();
        BeanUtils.copyProperties(momFgmComponentTemp,momFgmComponentTemp_new);
        momFgmComponentTemp_new.setQTY(ybg+"");
        momFgmComponentTemp_new.setGYBZ("按图加工坡口");
        momFgmComponentTemp_new.setLJLB("长管油包管");
        momFgmComponentTemp_new.setID(momFgmComponentTemp_new.getID()+"dg");
        momFgmComponentTemp_new.setJLXH(momFgmComponentTemp_new.getJLXH()+"fgm");
        //原始数据;
        saveOrUpdate(momFgmComponentTemp);
        //新增数据
        save(momFgmComponentTemp_new);
        //记录序号整体扩大10倍；
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList22 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql11.toString());
        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList22) {
            if(fgmComponentTemp.getJLXH().contains("fgm")){
                fgmComponentTemp.setJLXH(((Integer.parseInt(fgmComponentTemp.getJLXH().replace("fgm","")) * 10) + 1)+"");
                fgmComponentTemp.setTempjhxh(Integer.parseInt(fgmComponentTemp.getJLXH()));
            }else{
                fgmComponentTemp.setJLXH((Integer.parseInt(fgmComponentTemp.getJLXH()) * 10)+"");
                fgmComponentTemp.setTempjhxh(Integer.parseInt(fgmComponentTemp.getJLXH()));
            }
        }
        //排序；
        List<DgMomFgmComponentTemp> collect22 = dgMomFgmComponentTempList22.stream().sorted(Comparator.comparing(DgMomFgmComponentTemp::getTempjhxh)).collect(Collectors.toList());
        Integer z_jlxh = 1;
        for (DgMomFgmComponentTemp fgmComponentTemp : collect22) {
            fgmComponentTemp.setJLXH(z_jlxh+"");
            if(fgmComponentTemp.getUDA2C() == null){
                fgmComponentTemp.setUDA2C(fgmComponentTemp.getSEQNO());
            }
            z_jlxh++;
        }
        //记录序号处理完毕;
        saveOrUpdateBatch(collect22);
        return collect22;
    }



    private List<DgMomFgmComponentTemp> toHandleJlxh222(DgMomFgmComponentTemp momFgmComponentTemp,String sql11) {
        Integer qty = Integer.parseInt(momFgmComponentTemp.getQTY());
        Integer ybg = 0;
        String[] gybzs =  momFgmComponentTemp.getLJLB().split(";");
        for (String gybz : gybzs) {
            if(gybz.contains("短管含油包管:")){
                momFgmComponentTemp.setLJLB("短管接头");
                ybg = Integer.parseInt(gybz.replace("短管含油包管:",""));
                break;
            }
        }
        momFgmComponentTemp.setQTY((qty-ybg)+"");
        DgMomFgmComponentTemp momFgmComponentTemp_new =  new DgMomFgmComponentTemp();
        BeanUtils.copyProperties(momFgmComponentTemp,momFgmComponentTemp_new);
        momFgmComponentTemp_new.setQTY(ybg+"");
        momFgmComponentTemp_new.setGYBZ("按图加工坡口");
        momFgmComponentTemp_new.setLJLB("短管油包管");
        momFgmComponentTemp_new.setID(momFgmComponentTemp_new.getID()+"dg");
        momFgmComponentTemp_new.setJLXH(momFgmComponentTemp_new.getJLXH()+"fgm");
        //原始数据;
        saveOrUpdate(momFgmComponentTemp);
        //新增数据
        save(momFgmComponentTemp_new);
        //记录序号整体扩大10倍；
        List<DgMomFgmComponentTemp> dgMomFgmComponentTempList22 = dgMomFgmComponentTempMapper.findTempComponentListWZL(sql11.toString());
        for (DgMomFgmComponentTemp fgmComponentTemp : dgMomFgmComponentTempList22) {
            if(fgmComponentTemp.getJLXH().contains("fgm")){
                fgmComponentTemp.setJLXH(((Integer.parseInt(fgmComponentTemp.getJLXH().replace("fgm","")) * 10) + 1)+"");
                fgmComponentTemp.setTempjhxh(Integer.parseInt(fgmComponentTemp.getJLXH()));
            }else{
                fgmComponentTemp.setJLXH((Integer.parseInt(fgmComponentTemp.getJLXH()) * 10)+"");
                fgmComponentTemp.setTempjhxh(Integer.parseInt(fgmComponentTemp.getJLXH()));
            }
        }
        //排序；
        List<DgMomFgmComponentTemp> collect22 = dgMomFgmComponentTempList22.stream().sorted(Comparator.comparing(DgMomFgmComponentTemp::getTempjhxh)).collect(Collectors.toList());
        Integer z_jlxh = 1;
        for (DgMomFgmComponentTemp fgmComponentTemp : collect22) {
            fgmComponentTemp.setJLXH(z_jlxh+"");
            if(fgmComponentTemp.getUDA2C() == null){
                fgmComponentTemp.setUDA2C(fgmComponentTemp.getSEQNO());
            }
            z_jlxh++;
        }
        //记录序号处理完毕;
        saveOrUpdateBatch(collect22);
        return collect22;
    }



    /**
     * 根据工艺路线判断外协还是外委
     *
     * @param
     *
     * "5"：厂内外协厂内
     * "6"：厂内外委
     * "7"：厂内外协外委
     *
     *
     */
    private void outsourcingtype_yp(DgMomFgmComponent dgmomfgmcomponent) {
        String route_line = dgmomfgmcomponent.getROUTELINE();
        if (route_line != null && !route_line.equals("")) {
            //判断外协和外委  (外协一定有外协字段，，外委有可能有外委，也有可能没有;)
            if(route_line.contains("外协") && route_line.contains("外委") && route_line.contains("1") && route_line.contains("0")){
                dgmomfgmcomponent.setUDA2N("7"); //厂内外协外委
            }else if(route_line.contains("外委") && !route_line.contains("外协") && route_line.contains("1") && route_line.contains("0") ){
                dgmomfgmcomponent.setUDA2N("6"); //厂内外委
            }else if(route_line.contains("外协") && !route_line.contains("外委") && route_line.contains("1") && route_line.contains("0") ){
                dgmomfgmcomponent.setUDA2N("5"); //厂内外协
            }else if(route_line.contains("外协") && route_line.contains("外委") && !route_line.contains("1") && !route_line.contains("0") ){
                dgmomfgmcomponent.setUDA2N("4"); //外协外委
            }else if(route_line.contains("外委") && !route_line.contains("外协") && !route_line.contains("1") && !route_line.contains("0") ){
                dgmomfgmcomponent.setUDA2N("2"); //外委
            }else if(route_line.contains("外协") && !route_line.contains("外委") && !route_line.contains("1") && !route_line.contains("0") ) {
                dgmomfgmcomponent.setUDA2N("1"); //外协
            }
        }
    }


}
