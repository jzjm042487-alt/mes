package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomGlclfscgl;
import com.yuejun.domain.dto.PartTypeUpdateItem;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DgMomGlclfscglMapper extends BaseMapper<DgMomGlclfscgl> {

    /**
     * 根据部件名字修改生产部件类型
     *
     */
    @Update("UPDATE DGMOMPTDGMOMGLCLFSCGL SET  PARTPRODUCTIONTYPE = #{type} WHERE  MOMPARTSDRAWINGNAME= #{name} ")
    void updateProduceType(@Param("name")String name,@Param("type")String type);

    /**
     * 根据部件名字修改质量部件类型
     *
     */
    @Update("UPDATE DGMOMPTDGMOMGLCLFSCGL SET  PARTQUALITYTYPE = #{type} WHERE  MOMPARTSDRAWINGNAME= #{name} ")
    void updateQualityType(@Param("name")String name,@Param("type")String type);

    /**
     * Oracle 批量更新质量部件类型（CASE WHEN，单条 SQL）
     */
    void batchUpdateQualityType(@Param("list") List<PartTypeUpdateItem> list);

    /**
     * Oracle 批量更新生产部件类型（CASE WHEN，单条 SQL）
     */
    void batchUpdateProduceType(@Param("list") List<PartTypeUpdateItem> list);

    @Select("${sql}")
    List<DgMomGlclfscgl> findScglData(String sql);

    @Update("${sql}")
    void updateScglMaterialparseStatus(String sql);
}
