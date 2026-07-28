package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.Bfmasterorganization;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * @Description:
 * @Param:
 * @return:
 * @Author: LiuXu
 * @Date: 2022/8/15
 */
public interface DecBfMasterOrganizationRepositoty extends DataRepository<Bfmasterorganization, String> {

    /**
     * @Description: 查询组织
     * @Param: []
     * @return: java.util.List<com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.Bfmasterorganization>
     * @Author: LiuXu
     * @Date: 2022/8/15
     */
    @Query(value = "SELECT ID, CODE, NAME_CHS FROM BFMASTERORGANIZATION WHERE PNTHRINFO_PARENTELEMENT = (SELECT ID FROM (SELECT ID FROM BFMASTERORGANIZATION WHERE PNTHRINFO_PARENTELEMENT = 'G92000020' ORDER BY TREEINFO_PATH DESC ) WHERE ROWNUM = 1)",
            nativeQuery = true)
    List<Bfmasterorganization> checknum();

    @Query(value = "SELECT ID, CODE, NAME_CHS FROM (SELECT * FROM BFMASTERORGANIZATION WHERE PNTHRINFO_PARENTELEMENT = 'G92000020' ORDER BY TREEINFO_PATH DESC ) WHERE ROWNUM = 1",
            nativeQuery = true)
    Bfmasterorganization check1();

    @Query(value = "select ID, CODE, NAME_CHS from BFMASTERORGANIZATION where pnthrinfo_parentelement = (select id from (select id from BFMASTERORGANIZATION where PNTHRINFO_PARENTELEMENT = 'G92000020'  order by TREEINFO_PATH DESC ) where rownum = 1)",
            nativeQuery = true)
    List<Bfmasterorganization> check2();
}
