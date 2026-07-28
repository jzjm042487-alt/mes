package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.Bfemployeesysuser;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;

public interface DecBfEmployeeSysUserRepository extends DataRepository<Bfemployeesysuser, String> {

    @Query(value = "select * from bfemployeesysuser where parentid = ?1", nativeQuery = true)
    Bfemployeesysuser queryByBfId(String data);
}
