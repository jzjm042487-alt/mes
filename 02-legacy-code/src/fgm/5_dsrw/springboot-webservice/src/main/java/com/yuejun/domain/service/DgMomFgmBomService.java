package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmBom;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-14 16:57
 */
public interface DgMomFgmBomService extends IService<DgMomFgmBom> {
    void componentListToBom(String cj,String drawing);

    List<DgMomFgmBom> findBomList(int bomcount,String cj,String drawing);

    void updateBomState(String momby10, String bomids);

    void toUpdateBomType(String cj,String drawing);

    void toFindMomFileNumbers(String drawing);

    void PpFindMomFileNumbers_JY(String drawing);

    List<DgMomFgmBom> findBomInfo(String ssbjguid);

    void bomToBom();

    void toFindMomFileNumbers103();


    void toMomFindMomFileNumbers103(String cj);

    void componentListToBomCj();

    List<DgMomFgmBom> findBomInfoList(String sql);

    void toMomFindMomFileNumbersGP(String cj,String drawing);
}
