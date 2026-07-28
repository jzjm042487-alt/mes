package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants;

/**
 * @Title: SqlConstants.java
 * @Description:   常量sql定义
 * @author: sym
 * @date: 2026/4/13 16:15
 */
public class SqlConstants {

    /**
     * 物料编码/编号 IN 查询条件（你提供的全部编码）
     */
    public static final String COMMON_TOOLS = " with base_data as (select ID,\n" +
            "                          MOMMATERIALNAME\n" +
            "                   from DGMOMPTDGMOMGLSYMGJGZJCXXB\n" +
            "                   where MOMDATASTATE = 0 and MOMWORKSHOPID = '3192aa47-9441-44ad-b494-87a3d17d3c9a'\n" +
            "                     and MOMMATERIALCODE in (\n" +
            "                                             '365.003.003.00194',\n" +
            "                                             '365.003.003.00065',\n" +
            "                                             '365.003.001.00037',\n" +
            "                                             '365.005.003.00582',\n" +
            "                                             '365.004.001.00167',\n" +
            "                                             '365.003.006.01401',\n" +
            "                                             '365.003.006.01402',\n" +
            "                                             '365.003.006.03562',\n" +
            "                                             '365.004.002.00064',\n" +
            "                                             '365.003.004.00260',\n" +
            "                                             '365.003.006.01599',\n" +
            "                                             '365.004.999.00193',\n" +
            "                                             '365.003.006.02519',\n" +
            "                                             '365.005.003.00401',\n" +
            "                                             '365.005.003.00002',\n" +
            "                                             '365.005.003.00058',\n" +
            "                                             '365.005.002.00205',\n" +
            "                                             '365.005.002.00009',\n" +
            "                                             '365.005.002.00021',\n" +
            "                                             '365.002.004.00153',\n" +
            "                                             '365.002.005.00009',\n" +
            "                                             '365.002.005.00008',\n" +
            "                                             '365.001.004.00048',\n" +
            "                                             '99510-506',\n" +
            "                                             '22078-506',\n" +
            "                                             '365.005.006.00530',\n" +
            "                                             '365.005.006.00064',\n" +
            "                                             '365.005.006.00246',\n" +
            "                                             '365.005.003.00623',\n" +
            "                                             '365.005.003.00329',\n" +
            "                                             '365.005.003.00339',\n" +
            "                                             '365.005.003.00342'\n" +
            "                       )),\n" +
            "     kc_and_base_data as (select b.MOMMATERIALNAME,\n" +
            "                                 NVL(k.MOMPHYSICALINVENTORY,0) MOMPHYSICALINVENTORY,\n" +
            "                                 NVL(k.MOMINVENTORYALERT,0) MOMINVENTORYALERT\n" +
            "                          from base_data b\n" +
            "                                   left join DGMOMPTDGMOMGLSYMGJGZKCB k on b.ID = k.MOMTOOLINAID\n" +
            "                          where k.MOMDATASTATE = 0)\n" +
            "select MOMMATERIALNAME momMaterialName,\n" +
            "       MOMPHYSICALINVENTORY momPhysicalInventory,\n" +
            "       MOMINVENTORYALERT momInventoryAlert,\n" +
            "       MOMPHYSICALINVENTORY - MOMINVENTORYALERT inventoryBalance\n" +
            "from kc_and_base_data ";

    // 私有化构造，禁止实例化
    private SqlConstants() {
    }
}
