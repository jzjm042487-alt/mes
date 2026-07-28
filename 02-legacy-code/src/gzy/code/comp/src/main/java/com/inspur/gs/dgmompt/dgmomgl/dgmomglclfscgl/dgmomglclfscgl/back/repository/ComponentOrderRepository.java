package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.repository;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.ComponentOrderBe;
import io.iec.edp.caf.data.orm.DataRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * @author guozy
 * @date 2023年06月19日 20:32
 */
public interface ComponentOrderRepository extends DataRepository<ComponentOrderBe,String> {
    @Query("FROM User WHERE lastName = :lastName ")
    List<ComponentOrderBe> findByLastName(@Param("lastName") String lastName);
}
