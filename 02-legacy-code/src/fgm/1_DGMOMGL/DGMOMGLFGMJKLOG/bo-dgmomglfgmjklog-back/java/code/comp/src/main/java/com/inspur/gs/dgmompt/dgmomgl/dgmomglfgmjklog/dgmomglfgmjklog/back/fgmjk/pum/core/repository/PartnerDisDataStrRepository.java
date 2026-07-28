package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.PartnerCustomFiledEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * @author yugugnglu
 * @date 2022/6/28
 * @apiNote
 */
public interface PartnerDisDataStrRepository extends DataRepository<PartnerCustomFiledEntity, String> {

    /**
     * 根据 合作伙伴代码 查询 往来单位ID
     * @param referId
     * @return
     */
    @Query(value = "select id from bfpartner where STATE_ISENABLED='1' and referid1 = ?1", nativeQuery = true)
    List<String> queryByPartnerId(String referId);

    /**
     * 根据 合作伙伴代码 查询 往来单位ID
     * @param referId
     * @return
     */
    @Query(value = "select id from bfpartner where STATE_ISENABLED='1' and ISVENDER ='1' and referid1 = ?1", nativeQuery = true)
    List<String> queryKByPartnerId(String referId);

    /**
     * 根据 合作伙伴代码 查询 往来单位ID
     * @param referId
     * @return
     */
    @Query(value = "select id from bfpartner where STATE_ISENABLED='1' and ISCUSTOMER = '1' and referid1 = ?1", nativeQuery = true)
    List<String> queryDByPartnerId(String referId);
}
