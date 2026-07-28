package com.yuejun.springboot.hclr;

import com.yuejun.springboot.fgmjk.util.StringUtils;

public class HclrSqlConfig {

    public static StringBuilder findLDSql(IotDistributingData iotdistributingdata, Integer pageSize, Integer pageNumber) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  plb.id,  " +
                "  plb.collect_time,  " +
                "  plb.create_time,  " +
                "  plb.NAME,  " +
                "  plb.deviceSn,  " +
                "  plb.collecttaskname,  " +
                "  plb.schemeNumber,  " +
                "  plb.dispatchingnumber,  " +
                "  plb.productorname1,  " +
                "  binnumber1,  " +
                "  plb.count1,  " +
                "  plb.productorname2,  " +
                "  plb.binnumber2,  " +
                "  plb.count2,  " +
                "  plb.productorname3,  " +
                "  plb.binnumber3,  " +
                "  plb.count3,  " +
                "  plb.productorname4,  " +
                "  plb.binnumber4,  " +
                "  plb.count4,  " +
                "  plb.productorname5,  " +
                "  plb.binnumber5,  " +
                "  plb.count5,  " +
                "  productorname6,  " +
                "  plb.binnumber6,  " +
                "  plb.count6,  " +
                "  plb.productorname7,  " +
                "  plb.binnumber7,  " +
                "  plb.count7,  " +
                "  plb.productorname8,  " +
                "  plb.binnumber8,  " +
                "  plb.count8,  " +
                "  plb.productorname9,  " +
                "  plb.binnumber9,  " +
                "  plb.count9,  " +
                "  plb.productorname10,  " +
                "  plb.binnumber10,  " +
                "  plb.count10,  " +
                "  plb.productorname11,  " +
                "  plb.binnumber11,  " +
                "  plb.count11,  " +
                "  plb.productorname12,  " +
                "  plb.binnumber12,  " +
                "  plb.count12,  " +
                "  plb.productorname13,  " +
                "  plb.binnumber13,  " +
                "  plb.count13,  " +
                "  plb.productorname14,  " +
                "  plb.binnumber14,  " +
                "  plb.count14,  " +
                "  plb.productorname15,  " +
                "  plb.binnumber15,  " +
                "  plb.count15,  " +
                "  plb.mixernumber,  " +
                "  plb.finishstatus,  " +
                "  plb.mixerbatch   " +
                " FROM  " +
                "  iot_distributing_data plb   " +
                " WHERE  " +
                "  plb.mes = '4' " +
                "");

        if(StringUtils.isNotEmpty(iotdistributingdata.getSearchtime1())){
            sql.append("  and create_time  >=  '"+iotdistributingdata.getSearchtime1()+"'  ");
        }
        if(StringUtils.isNotEmpty(iotdistributingdata.getSearchtime2())){
            sql.append("  and create_time  <=  '"+iotdistributingdata.getSearchtime2()+"'  ");
        }
        //分页
        int offset = (pageNumber - 1) * pageSize;

        sql.append(" order by create_time desc ");
        sql.append(" LIMIT "+pageSize+" OFFSET "+offset+"  ");
        return sql;
    }

    public static StringBuilder findWlSql(String binnumber1) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   equipmentmapdetailid,  " +
                "   mapnumber,  " +
                "   mapname,  " +
                "   productordesc,  " +
                "   mapid,  " +
                "   productorid   " +
                " FROM  " +
                "   equipmentmapdetail   " +
                " WHERE  " +
                "   mapnumber = '"+binnumber1+"'  " +
                "   AND status = 0 ");
       return sql;
    }


    public static StringBuilder findWlBatchSql(String productorid, Long id) {
       StringBuilder sql = new StringBuilder(" SELECT DISTINCT    " +
               "    mx.batch    " +
               " FROM    " +
               "    additionaldetail mx    " +
               "    LEFT JOIN additional zb ON zb.additionalid = mx.additionalid     " +
               " WHERE    " +
               "    mx.status = 0     " +
               "    AND zb.status = 0     " +
               "    AND zb.additionalid = '"+id.toString()+"'     " +
               "    AND mx.productorid = '"+productorid+"' ");
        return sql;
    }

    public static StringBuilder findCxbSql(DispatchingOrder dispatchingorder, Integer pageSize, Integer pageNumber) {
        StringBuilder sql = new StringBuilder(" SELECT      " +
                "      id,      " +
                "      collect_time,      " +
                "      create_time,      " +
                "      NAME,      " +
                "      deviceSn,      " +
                "      productionnumber,      " +
                "      dispatchingnumber,      " +
                "      carStatus,      " +
                "      conveyingLineStatus,      " +
                "      southFullChop,      " +
                "      northFullChop,      " +
                "      southCount,      " +
                "      northCount,      " +
                "      southskipcarno,      " +
                "      northskipcarno,      " +
                "      southmachinery,      " +
                "      norththmachinery,      " +
                "      sumLine,      " +
                "      sumColumn,      " +
                "      sumLayer,      " +
                "      brickLength,      " +
                "      brickWidth,      " +
                "      brickHeight,      " +
                "      schemeNumber,      " +
                "      halfStockSignal,      " +
                "      halfStockCount,      " +
                "      orderFinishStatus,      " +
//                "      productorname,      " +
                "      productordesc as productorname       " +
                " FROM      " +
                "      iot_dispatchingordertrack_data       " +
                " WHERE  1=1    " +
//                "      mes = 3 " +
                "");


        if(StringUtils.isNotEmpty(dispatchingorder.getSearchtime1())){
            sql.append("  and create_time  >=  '"+dispatchingorder.getSearchtime1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dispatchingorder.getSearchtime2())){
            sql.append("  and create_time  <=  '"+dispatchingorder.getSearchtime2()+"'  ");
        }

        sql.append(" order by create_time desc ");

        //分页
        int offset = (pageNumber - 1) * pageSize;
        sql.append(" LIMIT "+pageSize+" OFFSET "+offset+"  ");
        return sql;
    }

    public static StringBuilder findPgdInfo(String dispatchingnumber) {
        StringBuilder sql = new StringBuilder(" SELECT       " +
//                "       s.orderkind,       " +
                "       s.serialno,       " +
//                "       dco.groupnumber,       " +
//                "       ppd.serialnumber,       " +
//                "       dco.receiptstatus,       " +
//                "       dco.receiptcount,       " +
//                "       ppd.material,       " +
//                "       dco.comments,       " +
//                "       dco.lineid,       " +
//                "       dco.personcentername,       " +
//                "       dco.personcenterid,       " +
//                "       dco.orderstatus,       " +
//                "       dco.orderid,       " +
//                "       dco.centerid,       " +
//                "       dco.equipmentid,       " +
//                "       dco.productorid,       " +
//                "       dco.ledgerid,       " +
//                "       dco.compid,       " +
//                "       dco.productionorderid,       " +
//                "       dco.unitsid,       " +
//                "       dco.procedureid,       " +
//                "       dco.productionorderline,       " +
//                "       dco.unitsname,       " +
//                "       dco.managerunit,       " +
//                "       dco.COUNT,       " +
//                "       dco.createtime,       " +
//                "       dco.CREATEUSER,       " +
//                "       dco.sort,       " +
//                "       dco.status,       " +
//                "       dco.starttime,       " +
//                "       dco.endtime,       " +
//                "       dco.planruntime,       " +
//                "       dco.adjuststarttime,       " +
//                "       dco.adjustendtime,       " +
//                "       dco.practicalstarttime,       " +
//                "       dco.practicalendtime,       " +
//                "       dco.dispatchingstatus,       " +
                "       dco.dispatchingnumber,       " +
//                "       dco.line,       " +
//                "       dco.surplusnumber,       " +
                "       dco.barcode,       " +
//                "       dco.runtime,       " +
//                "       dco.productionchildsearchno,       " +
//                "       dco.centername,       " +
//                "       dco.equipmentname,       " +
//                "       po.productionnumber,       " +
//                "       po.barcode AS productionorderbarcode,       " +
//                "       ppd.shortname productorshortname,       " +
                "       ppd.productorname,       " +
                "       ppd.productordesc,       " +
                "       ppd.drawcode,       " +
//                "       dco.productionorderid,       " +
//                "       dco.unqualifiedcount,       " +
//                "       dco.sale,       " +
//                "       dco.production,       " +
//                "       dco.purchase,       " +
//                "       dco.procedurename,       " +
//                "       dco.contractnumber,       " +
//                "       dco.unconfirmnumber,       " +
//                "       dco.versionid,       " +
//                "       dco.mouldname,       " +
                "       s.code,       " +
                "       s.serialno,       " +
//                "       pl.batchblanking,       " +
//                "       dco.iscreatebomtrack,       " +
                "         C.compname AS companioname,       " +
//                "       el.serialnumber AS equipmentname,       " +
//                "       po.productionsearchno,       " +
//                "       dco.skipcarid,       " +
//                "       ifnull ( dco.circulationcount, 0 ) AS circulationcount,       " +
//                "       ifnull ( dco.startednumber, 0 ) AS startednumber,       " +
                "       el.equipmentnum,b.pbomcount dz        " +
                "FROM       " +
                "       dispatchingorder dco       " +
                "       INNER JOIN productors ppd ON ppd.productorid = dco.productorid       " +
                "       INNER JOIN productionorder po ON dco.productionorderid = po.productionorderid        " +
                "       AND po.status = 0       " +
                "       LEFT JOIN productorversions ver ON ver.versionid = dco.versionid       " +
                "       LEFT JOIN productortype pt ON ver.productortypeid = pt.productortypeid       " +
                "       LEFT JOIN salesorder s ON s.salesorderid = dco.salesorderid       " +
                "       LEFT JOIN salesorderdetail sd ON sd.salesorderdetailid = dco.salesorderdetailid       " +
                "       LEFT JOIN processrouteline pl ON pl.lineid = dco.lineid       " +
                "       LEFT JOIN company C ON C.compid = s.companionid       " +
                "       LEFT JOIN equipmentledger el ON el.equipmentid = dco.equipmentid       " +
                "       LEFT JOIN employeedispatching ed ON ed.orderid = dco.orderid       " +
                "       LEFT JOIN productortocategory ptoc ON ( ptoc.productorid = dco.productorid AND ptoc.versionid = dco.versionid )       " +
                "       LEFT JOIN productorcategory ptc ON ptc.productorcategoryid = ptoc.productorcategoryid       " +
                "       LEFT JOIN productionprocedure pp ON pp.productionprocedureid = dco.procedureid      " +
                "       LEFT JOIN BOM b ON b.bomid = po.bomid   " +
                "WHERE       " +
                "       dco.dispatchingnumber = '"+dispatchingnumber+"' " +
                "       and dco.status = 0   ");
        return sql;
    }

    public static StringBuilder findGZGD(DispatchingOrder dispatchingorder) {
        StringBuilder sql = new StringBuilder(" select  " +
                "   gz.id,  " +
                "   gz.collect_time,  " +
                "   gz.create_time,  " +
                "   gz.name,  " +
                "   gz.devicesn,  " +
                "   gz.inflag,  " +
                "   gz.outflag,  " +
                "   gz.inskipcarno,  " +
                "   gz.outskipcarno  " +
//                "   gz.mes   " +
                " from  " +
                "   iot_dispatchingordertrack_dry_data gz   " +
                " where  " +
                "   gz.mes  =  '1'  and gz.inskipcarno = '"+dispatchingorder.getGzcbm()+"'  ");
        sql.append(" order by create_time desc ");
        sql.append(" LIMIT 5 ");
        return sql;
    }

    public static StringBuilder findCMD(DispatchingOrder dispatchingorder) {
        StringBuilder sql = new StringBuilder(" select  " +
                "  id,  " +
                "  collect_time,  " +
                "  create_time,  " +
                "  name,  " +
                "  dryersignal11,  " +
                "  dryerskipcarno11,  " +
                "  woodensignal11,  " +
                "  woodenskipcarno11,  " +
                "  dryersignal12,  " +
                "  dryerskipcarno12,  " +
                "  woodensignal12,  " +
                "  woodenskipcarno12,  " +
                "  dryersignal21,  " +
                "  dryerskipcarno21,  " +
                "  woodensignal21,  " +
                "  woodenskipcarno21,  " +
                "  dryersignal22,  " +
                "  dryerskipcarno22,  " +
                "  woodensignal22,  " +
                "  woodenskipcarno22,  " +
                "  bricknumber11,  " +
                "  bricknumber12,  " +
                "  bricknumber21,  " +
                "  bricknumber22   " +
                " FROM  " +
                "  iot_startunstow_data cmd   " +
                " WHERE  " +
                "  cmd.mes = '2'    " +
                "    and  (    " +
                "        cmd.dryerskipcarno11 = '"+dispatchingorder.getGzcbm()+"'     " +
                "        or cmd.dryerskipcarno12 = '"+dispatchingorder.getGzcbm()+"'     " +
                "        or cmd.dryerskipcarno21 = '"+dispatchingorder.getGzcbm()+"'     " +
                "        or cmd.dryerskipcarno22 = '"+dispatchingorder.getGzcbm()+"') ");
        sql.append(" order by create_time desc ");
        sql.append(" LIMIT 5 ");
        return sql;
    }

    public static StringBuilder findLDSqlCount(IotDistributingData iotdistributingdata) {
        StringBuilder sql = new StringBuilder(" SELECT count(1)  " +
                " FROM  " +
                "  iot_distributing_data plb   " +
                " WHERE  " +
                "  plb.mes = '4' " +
                "");

        if(StringUtils.isNotEmpty(iotdistributingdata.getSearchtime1())){
            sql.append("  and create_time  >=  '"+iotdistributingdata.getSearchtime1()+"'  ");
        }
        if(StringUtils.isNotEmpty(iotdistributingdata.getSearchtime2())){
            sql.append("  and create_time  <=  '"+iotdistributingdata.getSearchtime2()+"'  ");
        }
        return sql;
    }

    public static StringBuilder findCxbSqlCount(DispatchingOrder dispatchingorder) {
        StringBuilder sql = new StringBuilder(" SELECT  count(1)    " +
                " FROM      " +
                "      iot_dispatchingordertrack_data       " +
                " WHERE   1=1   " +
//                "      mes = 3 " +
                "");


        if(StringUtils.isNotEmpty(dispatchingorder.getSearchtime1())){
            sql.append("  and create_time  >=  '"+dispatchingorder.getSearchtime1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dispatchingorder.getSearchtime2())){
            sql.append("  and create_time  <=  '"+dispatchingorder.getSearchtime2()+"'  ");
        }
        return sql;
    }
}
