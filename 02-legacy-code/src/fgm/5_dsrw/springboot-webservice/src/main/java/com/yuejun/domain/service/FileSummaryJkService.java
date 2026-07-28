package com.yuejun.domain.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.FileSummaryJk;

/**
 * @author fgm
 * @create 2023-06-09 15:43
 */
public interface FileSummaryJkService extends IService<FileSummaryJk> {


    void extractFileSummary();


}
