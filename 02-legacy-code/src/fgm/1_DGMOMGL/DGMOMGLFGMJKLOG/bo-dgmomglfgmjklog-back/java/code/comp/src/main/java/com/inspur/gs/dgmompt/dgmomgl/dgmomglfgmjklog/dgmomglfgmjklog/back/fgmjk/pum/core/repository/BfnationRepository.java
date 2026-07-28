package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.BfnationaEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;


/**
 * @author yugugnglu
 * @date 2022/7/19
 * @apiNote
 */
public interface BfnationRepository extends DataRepository<BfnationaEntity, String> {


    /**
     * 根据 二字符代码 查找对应ID
     * @param code
     * @return
     */
    @Query(value = "select q.id from BFNATIONALANDREGIONALDICT q where STATE_ISENABLED = '1' and  q.twocharcode = ?1", nativeQuery = true)
    String queryByTwoCharCode(String code);


    /**
     * 根据 二字符代码 查找对应ID
     * @param code
     * @return
     */
    @Query(value = "select q.id from BFDFDOMAIN q where q.code = ?1", nativeQuery = true)
    String queryByBfDfDoMain(String code);

    /**
     * 根据 P码查询对应编码
     * @param pId
     * @return
     */
    @Query(value = "select code from BFPARTNER where STATE_ISENABLED='1' and isvender ='1' and referid1 = ?1", nativeQuery = true)
    String queryByCode(String pId);

    /**
     * 根据 P码查询对应编码
     * @param pId
     * @return
     */
    @Query(value = "select id from BFPARTNER where STATE_ISENABLED='1' and ISCUSTOMER ='1' and referid1 = ?1", nativeQuery = true)
    String queryKhByCode(String pId);
    /**
     * 根据 银行ID查询城市
     * @param bankId
     * @return
     */
    @Query(value = "select CITY from bfbank where  ID = ?1", nativeQuery = true)
    String queryCity(String bankId);

    /**
     * 根据 银行ID查询省份
     * @param bankId
     * @return
     */
    @Query(value = "select PROVINCE from bfbank where  ID = ?1", nativeQuery = true)
    String queryPROVINCE(String bankId);
}
