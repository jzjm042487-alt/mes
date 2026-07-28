package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomGlclfscgl;

import java.util.List;

/**
 * 部件计划Service层
 *
 */
public interface DgMomGlclfscglService extends IService<DgMomGlclfscgl> {

    /**
     * 补充部件计划表中的生产和质量的部件类型
     *
     */
    void momSupplementalPartType();


    List<DgMomGlclfscgl> findScglData(String materialparsestatus,String drawing);


    List<DgMomGlclfscgl> findScglData111(String materialparsestatus,String drawing);

    List<DgMomGlclfscgl> findScglData222();
    List<DgMomGlclfscgl> findScglData333();
    void updateScglMaterialparseStatus(String toString);


    void cdpJy();
}
