package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.MaterialManagementNewService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.sql.MaterialManagementSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.RawMaterialVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.UUID;

/**
 * @author LJ
 * @DESC
 * @date 2026/6/24$
 * @see
 */
@Service
@Slf4j
public class MaterialManagementNewServiceImpl implements MaterialManagementNewService {

    @Override
    public JSONObject deleteYCLData(String id) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            Integer res = null;
            try {
                res = JDBCUtils.update(conn, MaterialManagementSql.updateYCLStateSql, id);
            } catch (Exception e) {
                throw new RuntimeException("删除数据失败!!!");
            }
            if (res == 0) {
                JS.put("info", "删除数据失败!!!");
            }
            JS.put("info", "删除数据成功!!!!");
            return JS;
        });
    }

    @Override
    public JSONObject addOrUpdateYCLData(RawMaterialVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            Integer res = null;
            try {
                if (StringUtils.isEmpty(vo.getId())) {
                    //新增
                    vo.setId(UUID.randomUUID().toString());
                    Integer result1 = JDBCUtils.update(conn, MaterialManagementSql.insertYCLDataSql,
                            vo.getId(),
                            vo.getMompljlbid(),
                            vo.getMommaterialquality(),
                            vo.getMomspecifications(),
                            vo.getMomlength(),
                            vo.getMomrootnumber(),
                            vo.getMomoutsidediameter(),
                            vo.getMomwallthickness(),
                            vo.getMomisuse(),
                            vo.getMomisextended(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString()
                    );//新增原材料表数据
                    if (result1 == 0)
                        throw new RuntimeException("新增数据失败!!!");
                } else {
                    //修改
                    res = JDBCUtils.update(conn, MaterialManagementSql.updateYCLDataSql,
                            vo.getMomlength(),
                            vo.getMomrootnumber(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            vo.getId());
                    if (res == 0)
                        throw new RuntimeException("修改数据失败!!!");
                }
                JS.put("info", "操作数据成功!!!");
                JS.put("data", vo.getId());
            } catch (Exception e) {
                throw new RuntimeException("操作数据库数据失败!!!");
            }
            return JS;
        });
    }
}
