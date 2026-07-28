package com.yuejun.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomSymxtsjsbtz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomSymxtsjsbtzMapper  extends BaseMapper<DgMomSymxtsjsbtz> {

    @Select(" SELECT  " +
            "  ID,  " +
            "  MOMPRODUCTIONINE,  " +
            "  MOMEQUIPMENTNAME,  " +
            "  MOMEQUIPMENTNUMBER,  " +
            "  MOMSPECIFICATIONMODEL,  " +
            "  MOMSUPPLIER   " +
            " FROM  " +
            "  DGMOMPTDGMOMGLSYMXTSJSBTZ   " +
            " WHERE  " +
            "  MOMDATASTATE = 0  " +
            "  AND MOMBY2 = ${i}  " +
            "  AND ROWNUM <= ${count} ")
    List<DgMomSymxtsjsbtz> findSbtzList(Integer count, int i);



    @Update(" update DGMOMPTDGMOMGLSYMXTSJSBTZ set MOMBY2 = null where ID = #{id}  ")
    void updateSbtz(String id);





}
