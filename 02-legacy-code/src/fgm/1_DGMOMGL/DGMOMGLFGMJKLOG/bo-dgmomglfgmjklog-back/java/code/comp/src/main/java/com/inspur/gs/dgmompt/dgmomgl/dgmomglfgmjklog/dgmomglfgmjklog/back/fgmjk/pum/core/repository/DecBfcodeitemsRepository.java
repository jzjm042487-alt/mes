package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.Bfemployeesysuser;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.BfpartnertypeEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.DecBfcodeitemsDTO;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;

public interface DecBfcodeitemsRepository extends DataRepository<DecBfcodeitemsDTO, String> {


    @Query(value = "SELECT ID FROM BFCODEITEMS WHERE SETID = '97abaf52-55b8-33fd-8cfd-8c119b08f95e' AND STATE_ISENABLED = '1' AND CODE = ?1", nativeQuery = true)
    String queryByCode(String code);
}
