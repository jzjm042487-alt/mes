package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.BfnationaEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.BfpartneraddressEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface BfpartneraddressRepository extends DataRepository<BfpartneraddressEntity, String> {
    /**
     * 根据 partnerid 更新Addrstruct字段
     * @param Addrstruct
     * @param partnerid
     * @return
     */
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = " update BFPARTNERADDRESS set ADDRSTRUCT =  ?1  where  partnerid = ?2 ", nativeQuery = true)
    int updateAddrstructByPartnerid(String Addrstruct , String partnerid);



}
