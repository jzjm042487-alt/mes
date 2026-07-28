package com.yuejun.dgwebservice.service;

import javax.jws.WebService;

/**
 *
 *
 * @author fgm
 * @create 2022-06-22 10:11
 *
 *
 */

//@WebService
public interface DgWebService {



    /**
     * 同步焊材信息
     * @param requestParam
     * @return
     */
    public String syncWeldingMaterial(String requestParam);
    /**
     * 同步工艺流转卡
     * @param requestParam
     * @return
     */
    String syncCraftFlowCart(String requestParam);
    /**
     * 同步工艺文件汇总
     * @param requestParam
     * @return
     */
    String syncCraftDocumentList(String requestParam);
    /**
     * 同步零件清单
     * @param requestParam
     * @return
     */
    String syncComponentList(String requestParam);


    /**
     * 同步领料出库信息
     * @param requestParam
     * @return
     */
    String syncAcquisitionOfWarehouse(String requestParam);




}
