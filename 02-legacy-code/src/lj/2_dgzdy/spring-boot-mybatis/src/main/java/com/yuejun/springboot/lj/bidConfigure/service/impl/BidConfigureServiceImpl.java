package com.yuejun.springboot.lj.bidConfigure.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.github.xiaoymin.knife4j.core.util.CollectionUtils;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.PuMethod;
import com.yuejun.springboot.fgmjk.util.StringUtil;
import com.yuejun.springboot.lj.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.yuejun.springboot.lj.bidConfigure.entity.BidConfigure;
import com.yuejun.springboot.lj.bidConfigure.entity.BidConfigureDetail;
import com.yuejun.springboot.lj.bidConfigure.entity.BidConfigureReceive;
import com.yuejun.springboot.lj.bidConfigure.entity.dto.BidConfigureDto;
import com.yuejun.springboot.lj.bidConfigure.service.BidConfigureService;
import com.yuejun.springboot.lj.bidConfigure.sql.BidConfigureSql;
import com.yuejun.springboot.lj.bidConfigure.vo.BidConfigureVo;
import com.yuejun.springboot.lj.entity.WorkShop;
import com.yuejun.springboot.lj.materialpreparationplan106.sql.MaterialPreparationPlanService106Sql;
import com.yuejun.springboot.lj.weeklyPlanPreparation106.sql.WeeklyPlanPreparation106Sql;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.yuejun.springboot.lj.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class BidConfigureServiceImpl implements BidConfigureService {
    JDBCUtils jdbcUtils = new JDBCUtils();

    @Override
    public JSONObject queryBsData(BidConfigureDto dto) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取标书配置数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取标书配置数据开始, 输入参数: {}", dto);
            List<BidConfigure> data = jdbcUtils.getForList(conn, BidConfigure.class, PublicDataSql.pageDataSql(BidConfigureSql.queryData(BidConfigureSql.queryBSSql,  dto,0), dto.getPageSize(), dto.getCurrentPage()));
            BigDecimal total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(BidConfigureSql.queryData(BidConfigureSql.queryBSSql,  dto,0)));
           if (ObjectUtil.isNotEmpty(data)) {
                for (int i = 0; i < data.size(); i++) {
                    BidConfigureDto bidConfigureDto = new BidConfigureDto();
                    bidConfigureDto.setMomBidNumber(data.get(i).getMomBidNumber());
                    BigDecimal momTotalAmount = jdbcUtils.getValue(conn, BidConfigureSql.queryJSData(BidConfigureSql.queryJSQtySql, bidConfigureDto ));
                    data.get(i).setMomTotalAmount(momTotalAmount);
                }
            }
            JS.put("total", total == null ? new BigDecimal("0") : total);
            JS.put("data", data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取标书配置数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject queryBsMxData(BidConfigureDto dto) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取标书配置明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取标书配置明细数据开始, 输入参数: {}", dto);
            List<BidConfigureDetail> details = jdbcUtils.getForList(conn, BidConfigureDetail.class, BidConfigureSql.queryData(BidConfigureSql.queryBSMXSql,dto,1), dto.getId());
            if (ObjectUtil.isNotEmpty(details)) {
                for (int i = 0; i < details.size(); i++) {
                    BidConfigureDto bidConfigureDto = new BidConfigureDto();
                    bidConfigureDto.setMomBidNumber(dto.getMomBidNumber());
                    bidConfigureDto.setMomManufacturer(details.get(i).getMomManufacturer());
                    BigDecimal momTotalAmount = jdbcUtils.getValue(conn, BidConfigureSql.queryJSData(BidConfigureSql.queryJSQtySql, bidConfigureDto));
                    details.get(i).setMomWinningBidAmount(momTotalAmount);
                }
            }
            JS.put("data", details);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取标书配置明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryBsJsData(BidConfigureDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<BidConfigureReceive> data = jdbcUtils.getForList(conn, BidConfigureReceive.class, BidConfigureSql.queryJSData(BidConfigureSql.queryBSJCSql, dto));

            JS.put("data", CollectionUtils.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "获取标书配置接受数据成功!");
            return JS;
        });

    }

    @Override
    public JSONObject updateBsData(BidConfigure bid) {
        JSONObject JS = new JSONObject();
        JS.put("info", "更新标书配置数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>更新标书配置数据开始, 输入参数: {}", bid);
            Integer res = jdbcUtils.update(conn, BidConfigureSql.updateBSSql,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    bid.getMomBudgetAmount(),
                    bid.getMomFixedAmount(),
                    bid.getMomTotalAmount(),
                    bid.getMomBidNumber(),
                    bid.getId());
            if (res == 0)
                throw new RuntimeException("更新标书配置数据失败!");
            if(bid.getDetails() != null&&  bid.getDetails().size() > 0)
            for (BidConfigureDetail detail : bid.getDetails()) {

                if (StringUtil.isNotEmpty(detail.getId())) {
                    Integer res1 = jdbcUtils.update(conn, BidConfigureSql.updateBSMXSql,
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            detail.getMomIsNewManufacturer(),
                            detail.getMomManufacturer(),
                            detail.getMomProportion(),
                            detail.getMomWinningBidAmount(),
                            detail.getId());
                    if (res1 == 0)
                        throw new RuntimeException("更新标书配置明细数据失败!");
                } else {
                    detail.setId(UUID.randomUUID().toString());
                    detail.setParentId(bid.getId());
                    detail.setWorkShopLd(bid.getWorkShopLd());
                    insertBsMxData(conn, detail);
                }

            }
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>更新标书配置数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deleteBsData(String ids) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除标书配置数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除标书配置数据开始, 输入参数: {}", ids);
            //删除标书配置数据
            Integer res = jdbcUtils.update(conn, BidConfigureSql.deleteData(BidConfigureSql.deleteBSSqlById, ids));
            //删除标书配置明细数据
            jdbcUtils.update(conn, BidConfigureSql.deleteData(BidConfigureSql.deleteBSMXSqlByParentId, ids));
            if (res == 0 )
                throw new RuntimeException("删除标书配置数据失败!");
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除标书配置数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deleteBsMxData(String ids) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除标书配置明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除标书配置数据开始, 输入参数: {}", ids);

            //删除标书配置明细数据
            Integer res = jdbcUtils.update(conn, BidConfigureSql.deleteData(BidConfigureSql.deleteBSMXSqlById, ids));
            if (res == 0)
                throw new RuntimeException("删除标书配置明细数据失败!");
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除标书配置明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject saveBsData(BidConfigure bid) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存标书配置数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存标书配置数据开始, 输入参数: {}", bid);
            PreparedStatement ps = null;
            bid.setId(UUID.randomUUID().toString());
            //获取车间id
            WorkShop workShop = getWokShopIdBySysId(conn, new UserData().getSysIDData());
            bid.setWorkShopLd(workShop.getMOMWORKSHOPLD());
            //新增标书配置数据
            insertBsData(conn, bid);
            if(bid.getDetails()!=null&&bid.getDetails().size()>0) {
                bid.setDetails(bid.getDetails().stream().map(obj -> {
                    obj.setId(UUID.randomUUID().toString());
                    obj.setParentId(bid.getId());
                    obj.setWorkShopLd(workShop.getMOMWORKSHOPLD());
                    return obj;
                }).collect(Collectors.toList()));
                //新增标书配置明细数据
                for (BidConfigureDetail detail : bid.getDetails()) {
                    insertBsMxData(conn, detail);
                }
            }
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存标书配置数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private void insertBsData(Connection conn, BidConfigure bid) throws SQLException {
        Integer res = jdbcUtils.update(conn, BidConfigureSql.insertBSSql,
                bid.getId(),
                bid.getMomBidNumber(),
                bid.getMomBudgetAmount(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                bid.getMomFixedAmount(),
                bid.getMomTotalAmount(),
                new UserData().getNowTime().toString(),
                bid.getWorkShopLd()
        );
        if (res == 0)
            throw new RuntimeException("保存标书配置数据失败!");
    }

    private void insertBsMxData(Connection conn, BidConfigureDetail detail) throws SQLException {
        Integer res = jdbcUtils.update(conn, BidConfigureSql.insertBSMXSql,
                detail.getId(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                detail.getMomIsNewManufacturer(),
                detail.getMomManufacturer(),
                detail.getMomProportion(),
                detail.getParentId(),
                detail.getWorkShopLd(),
                detail.getMomWinningBidAmount()
        );
        if (res == 0)
            throw new RuntimeException("保存标书配置明细数据失败!");
    }

    public static WorkShop getWokShopIdBySysId(Connection conn, String sysId) throws Exception {

        WorkShop workShop = JDBCUtils.getInstance(conn, WorkShop.class, new UserData().getWokShopIdBySysIdSql(), sysId);
        if (StringUtil.isEmpty(workShop)) {
            throw new RuntimeException("根据用户关联的组织未找到车间信息！");
        }

        return workShop;
    }
}
