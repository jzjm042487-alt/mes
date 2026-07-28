package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.CraftDocumentList;

import java.util.List;

public interface CraftDocumentListService extends IService<CraftDocumentList> {

    //工艺文件汇总同步
    void syncCraftDocumentList(List<CraftDocumentList> allData);


}
