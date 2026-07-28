package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.BfnationaEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * 2024-07-05
 * @author liuyong
 */
public interface BfNationalAndRegionalDictRepository extends DataRepository<BfnationaEntity, String> {
    /**
     * 根据 CODE 查找对应ID
     * @param code
     * @return
     */
    @Query(value = " select ID  from BFNATIONALANDREGIONALDICT where STATE_ISENABLED = '1' and TWOCHARCODE =  ?1 ", nativeQuery = true)
    String queryIdByTwocharcode(String code);



}
