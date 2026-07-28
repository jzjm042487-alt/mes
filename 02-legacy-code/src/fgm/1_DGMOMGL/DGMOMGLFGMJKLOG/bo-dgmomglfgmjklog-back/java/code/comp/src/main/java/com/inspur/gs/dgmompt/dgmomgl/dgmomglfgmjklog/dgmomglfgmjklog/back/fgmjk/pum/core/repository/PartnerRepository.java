package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.PartnerCustomFiledEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

public interface PartnerRepository extends DataRepository<PartnerCustomFiledEntity, String> {

    /**
     * 根据 partnerid 更新主表 TIMESTAMP_LASTCHANGEDON
     * @param ID
     * @param changeDate
     * @return
     */
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = " update bfpartner set TIMESTAMP_LASTCHANGEDON =  ?2  where  ID = ?1 ", nativeQuery = true)
    int updateTIMESTAMP_LASTCHANGEDONById(String ID , Date changeDate);

    /**
     * 根据 partnerid 更新主表 BFPARTNER
     * @param ID
     * @param ENABLEESIGN 电子签章
     * @return
     */
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = " update bfpartner set ENABLEESIGN  =  ?2  where  ID = ?1 ", nativeQuery = true)
    int updateENABLEESIGNById(String ID , String ENABLEESIGN);
}
