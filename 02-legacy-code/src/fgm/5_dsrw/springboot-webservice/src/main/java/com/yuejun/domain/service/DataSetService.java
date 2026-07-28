package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DataSet;

/**
 * @author fgm
 * @create 2023-01-11 9:43
 * 资料齐套
 */
public interface DataSetService  extends IService<DataSet> {


    void saveDataSetInfo(DataSet dataSet);
}
