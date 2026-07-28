package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRoute;
import com.yuejun.dgwebservice.bean.DgMomYjyFileNameMate;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-21 13:53
 */
public interface DgMomYjyFileNameMateService  extends IService<DgMomYjyFileNameMate> {


    List<DgMomYjyFileNameMate> findAllFileNameMate();
}
