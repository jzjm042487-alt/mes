package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.BfnationaEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;


/**
 * @author liuyong
 * @date 2024/3/19
 * @apiNote
 */
public interface BfadmindivisionRepository extends DataRepository<BfnationaEntity, String> {


    /**
     * 根据 CODE 查找对应ID
     * @param code
     * @return
     */
    @Query(value = " select ID  from BFADMINDIVISION where CODE =  ?1 ", nativeQuery = true)
    String queryIdByCode(String code);

    /**
     * 根据 CODE 查找对应中文名
     * @param code
     * @return
     */
    @Query(value = " select NAME_CHS  from BFADMINDIVISION where CODE =  ?1 ", nativeQuery = true)
    String queryNameByCode(String code);



}
