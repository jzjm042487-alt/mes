package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.Bfemployeesysuser;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.DecWorkConnectionEntity;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface DecWorkConnectionRepository extends DataRepository<DecWorkConnectionEntity, String> {
    @Query(value = "SELECT * FROM decworkconnection where userid = ?1 and STATE = '1'", nativeQuery = true)
    List<DecWorkConnectionEntity> queryByUserId(String data);

    @Query(value = "select * from DECWORKCONNECTION where USERID = ?1 and ORGID = ?2 and JGORGID = ?3 ", nativeQuery = true)
    List<DecWorkConnectionEntity> queryByUserIdOrgIdJgid(String data, String orgid, String jgorgid);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "update DECWORKCONNECTION set TYPE=?1 , STARTTIME = ?5  , ENDTIME = ?6, LASTCHANGETIME = ?7, STATE  = ?8 where  USERID = ?2 and ORGID = ?3 and JGORGID = ?4", nativeQuery = true)
    int updataByUserIdOrgIdJgid(String type, String userid, String orgid, String jgorgid, String starttime, String endtime, String lastchangetime, String state);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "update DECWORKCONNECTION set ORGID =?1 where  USERID =?2", nativeQuery = true)
    int updataByUserIdOrgId(String orgid, String userid);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "update DECWORKCONNECTION set TYPE=?1 ,ORGID = ?3, JGORGID = ?4, STARTTIME = ?5  , ENDTIME = ?6, LASTCHANGETIME = ?7, STATE  = ?8 where  USERID = ?2 ", nativeQuery = true)
    int updataByUserId(String type, String userid, String orgid, String jgorgid, String starttime, String endtime, String lastchangetime, String state);
}
