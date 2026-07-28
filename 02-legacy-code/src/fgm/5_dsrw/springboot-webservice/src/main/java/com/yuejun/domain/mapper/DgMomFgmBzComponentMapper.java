package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmBzComponent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-13 16:50
 */
@Mapper
public interface DgMomFgmBzComponentMapper extends BaseMapper<DgMomFgmBzComponent> {



    @Select(" SELECT ID,MOMCOMPONENTCODE,MOMCOMPONENTNAME,MOMSPECIFICATION,MOMMATERIAL,MOMCOMPONENTLENGTH,MOMSINGLEWEIGHT " +
            " FROM DGMOMPTDGFGMBZCOMPONENT " +
            " WHERE MOMDATASTATE = 0  " +
            " AND MOMBY6 IS NULL " +
            " AND ROWNUM <= #{zcount} ")
    List<DgMomFgmBzComponent> findBzComponentList(@Param("zcount") Integer zcount);


    @Update(" update DGMOMPTDGFGMBZCOMPONENT set MOMBY6='已同步标准产品[MOM——>SCADA]' where ID = #{id} ")
    void updateTbStatus(String id);
}
