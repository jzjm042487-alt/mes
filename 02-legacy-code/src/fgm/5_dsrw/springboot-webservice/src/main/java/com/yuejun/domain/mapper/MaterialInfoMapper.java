package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.yuejun.dgwebservice.bean.MaterialInfo;
import com.yuejun.dgwebservice.bean.PartPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2022-08-25 10:47
 */
@Mapper
public interface MaterialInfoMapper extends BaseMapper<MaterialInfo> {


//    @Select("select " +
//            " mpar.proplanid, " +
//            " mpar.partplanid, " +
//            " mpro.proplannum, " +
//            " mpar.partdrawnum, " +
//            " mpar.partname  " +
//            "from " +
//            " mom_partplan mpar " +
//            " left join mom_proplan mpro on mpar.proplanid = mpro.proplanid  " +
//            "where " +
//            " mpar.status = 0  " +
//            " and mpro.status = 0 " +
//            " and mpar.is_full_parts_produced = 0")


    @Select("SELECT  " +
            "  mpar.ID proplanid,  " +
            "  mpar.ID partplanid,  " +
            "  mpar.MOMJOBNUMBER proplannum,  " +
            "  mpar.MOMPARTSDRAWINGNUMBER partdrawnum,  " +
            "  mpar.MOMPARTSDRAWINGNAME partname   " +
            " FROM  " +
            "  DGMOMPTDGMOMGLCLFSCGL mpar   " +
            " WHERE  " +
            "  mpar.HASDELETED = 0")
    List<PartPlan> findAllPartplan();
}
