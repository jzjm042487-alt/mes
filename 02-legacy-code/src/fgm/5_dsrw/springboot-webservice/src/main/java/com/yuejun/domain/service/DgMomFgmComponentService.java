package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmBom;
import com.yuejun.dgwebservice.bean.DgMomFgmBzComponent;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import com.yuejun.dgwebservice.bean.DgMomLgPartPlan;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-10 17:31
 */
public interface DgMomFgmComponentService extends IService<DgMomFgmComponent> {


    List<DgMomFgmComponent> findComponentList(int datacount, String cj, String drawing);

    void batchUpdateComponentList(String uda10, String ids);

    List<DgMomFgmComponent> findComponentListWZH(int clcount, String cj, String drawing);

    List<DgMomFgmComponent> findComponentListBySsbjguid(String ssbjguid);

    List<DgMomFgmComponent> findComponentListBySsbjguid222(String ssbjguid);

    void batchUpdateComponentList1(String uda9, String ssbjguid);

    DgMomFgmComponent findComponentByLevelcode(String pmomlevelcode);

    List<DgMomFgmComponent> findComponentListByLevelcode(String pmomlevelcode);

    List<DgMomFgmComponent> findComponentListByDrawing(String dc_drawing, String momversionnumber);

    void toComponentListClean();

    DgMomFgmComponent findComponentByDrawing(String dc_drawing);

    List<DgMomFgmComponent> findComponentListBySsbjguidAndCompname(DgMomFgmBom dgMomFgmBom);

    List<DgMomFgmComponent> findGpComponentList(DgMomFgmComponent dgMomFgmComponent);

    void batchUpdateComponentListGP(DgMomFgmBom dgMomFgmBom);

    List<DgMomFgmComponent> findComponentListBySsbjId(String s);

    List<DgMomFgmComponent> findComponentListByGPXJ(String s, String seqno, String gjz);

    void toGyslCl();

    DgMomFgmComponent findComponentSumBySsbjguid(String ssbjid);

    DgMomFgmComponent findComponentSumBySsbjguid1(String ssbjid);

    DgMomFgmComponent findPgdGsList(DgMomLgPartPlan dgMomLgPartPlan);

    DgMomFgmComponent findPgdGsList111(DgMomLgPartPlan dgMomLgPartPlan);

    List<DgMomFgmComponent> findComponentList103(StringBuilder componentListSql);

    List<DgMomFgmComponent> findComponentListA(String ljqdSql);

    void batchUpdateComponentListUda9(String sql);


    void zHComponentListWCG(String cj);

    void findScglDataAndUpdateMaterialParseStatus(String drawing);

    void findScglDataAndUpdateMaterialParseStatus222(String drawing);



    void findScglDataAndUpdateMaterialParseStatus333(String drawing);

    List<DgMomFgmComponent> findComponentListSql(String toString);

    List<DgMomFgmComponent> findNextComponentByLevelcode(String momlevelcode);

    List<DgMomFgmComponent> findComponentListByDrawing222(String dc_drawing, String ssbjbb);

    void batchUpdateComponentListGSBZ(String ssbjid);

    List<DgMomFgmComponent> findComponentListByDrawing111(String drawing111);

    void findAllComponentList();

    List<DgMomFgmComponent> findNextComponentListByCode(String partcode, String bjth, String ssbjbb);


    DgMomFgmComponent finfMaxNewComponentList(StringBuilder sql2);

    /**
     * 按 SSBJGUID + DRAWING + SEQNO 查询零件清单（DrawingNum 格式为 drawing[seqno]，如 212N2251-1-1[1/1]）
     */
    DgMomFgmComponent findComponentBySsbjguidAndDrawingNum(String ssbjguid, String drawing, String seqno);

    /**
     * 更新零件清单 BENDREGION（弯管信息 JSON）
     */
    boolean updateBendregion(String id, String bendRegionJson);
}

 