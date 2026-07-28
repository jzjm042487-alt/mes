package com.yuejun.plm.lj.service.impl;

import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGBXX;
import com.yuejun.plm.lj.entity.ProcessRoute;
import com.yuejun.plm.lj.mapper.GbXxMapper;
import com.yuejun.plm.lj.service.GbXxService;
import com.yuejun.plm.lj.vo.WorkingStepsVo;
import com.yuejun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class GbXxServiceImpl extends ServiceImpl<GbXxMapper, DGMOMPTDGMOMGLLJNPLMGBXX> implements GbXxService {
    @Autowired
    private GbXxMapper gbXxMapper;

    @Override
    public Result getProcessRoute(Map<String, String> map) {
        if (map == null)
            throw new RuntimeException("参数不能为空");
        if (StringUtils.isEmpty(map.get("WorkOrder")))
            throw new RuntimeException("参数工号[WorkOrder]不能为空");
        if (StringUtils.isEmpty(map.get("BJNumber")))
            throw new RuntimeException("参数部件图号[BJNumber]不能为空");
        List<ProcessRoute> processRouteList = null;
        try {
            String sql = getProcessRouteSql(map);
            processRouteList = gbXxMapper.getProcessRoute(sql);
        } catch (Exception e) {
            return Result.error("同步失败");
        }

        return Result.OK("同步成功", processRouteList);
    }

    private String getProcessRouteSql(Map<String, String> map) throws RuntimeException {
        String sql = processRouteSql;
        sql = sql.replace("#{MOMJOBNUMBER}", "'" + map.get("WorkOrder") + "'").replace("#{MOMPARTSDRAWINGNUMBER}", "'" + map.get("BJNumber") + "'");
        if (!StringUtils.isEmpty(map.get("PartNumber")))
            sql += " and ljqd.CADCODE = '" + map.get("PartNumber") + "'";
        return sql;
    }

    private static final String processRouteSql = "WITH SSBJIDData AS ( " +
            " SELECT " +
            " scgl.SSBJID  " +
            " FROM " +
            " DGMOMPTDGMOMGLCLFSCGL scgl  " +
            " WHERE " +
            " scgl.MOMJOBNUMBER = #{MOMJOBNUMBER}  " +
            " AND scgl.MOMPARTSDRAWINGNUMBER = #{MOMPARTSDRAWINGNUMBER}  " +
            " AND scgl.HASDELETED = '0'  " +
            " AND scgl.SSBJID IS NOT NULL  " +
            " ) SELECT DISTINCT " +
            " GYK.cardfileid, " +
            " GYK.cardfileversion  " +
            "FROM " +
            " DGMOMPTMOMDGFGMPLMGY GY " +
            " LEFT JOIN DGMOMPTMOMDGFGMPLMGYK GYK ON GY.ID = GYK.PARENTID " +
            " LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gx ON gx.PARENTID = GYK.id " +
            " LEFT JOIN DGMOMPTMOMDGFGMPLMLJQD ljqd ON ljqd.PROCESSPARTOID = GY.PARTLISTID  " +
            "WHERE " +
            " GY.MOMDATASTATE = '0'  " +
            " AND GYK.MOMDATASTATE = '0'  " +
            " AND GY.SSBJGUID IN ( SELECT SSBJID FROM SSBJIDData )  " +
            " AND ljqd.SSBJGUID IN ( SELECT SSBJID FROM SSBJIDData )  ";
}
