package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomPartType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

//@Service
//@Transactional
public interface DgMomptPartTypeService  extends IService<DgMomPartType> {
    DgMomPartType selectByIds(String id);
}
