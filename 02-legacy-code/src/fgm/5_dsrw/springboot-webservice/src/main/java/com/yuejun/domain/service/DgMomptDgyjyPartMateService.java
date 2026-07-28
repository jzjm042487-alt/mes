package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomPtdgyjyPartMate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface DgMomptDgyjyPartMateService  extends IService<DgMomPtdgyjyPartMate> {

    List<DgMomPtdgyjyPartMate> selectByName(String name);
}
