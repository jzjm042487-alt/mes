package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.MaterialAndSpe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.MaterialSpe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.PiggingData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.PiggingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.dto.PiggingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.service.PiggingDataService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.sql.PiggingDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;


/**
 * @author LJ
 * @date 2025/5/16$
 * @see
 */
@Service
@Slf4j
public class PiggingDataServiceImpl implements PiggingDataService {
    JDBCUtils jdbcUtils = new JDBCUtils();

    @Override
    public JSONObject getPartOrderData(PiggingDto dto) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询通球部件数据开始");
            List<PiggingDto> list = jdbcUtils.getForList(conn, PiggingDto.class, PiggingDataSql.getPartOrderDataSql(dto));
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询通球部件数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询通球部件数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryData(PiggingDto dto) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询通球数据开始");
            List<PiggingData> list = jdbcUtils.getForList(conn, PiggingData.class, PublicDataSql.pageDataSql(PiggingDataSql.getData(PiggingDataSql.queryTQSql, dto), dto.getPageSize(), dto.getCurrentPage()));
            if (list != null && list.size() > 0)
                for (int i = 0; i < list.size(); i++) {
                    List<MaterialSpe> details = jdbcUtils.getForList(conn, MaterialSpe.class, PiggingDataSql.queryMaterialSpeMxSql, list.get(i).getId());
                    list.get(i).setMaterialSpes(details);
                    if (CollectionUtil.isNotEmpty(details))
                        for (int j = 0; j < details.size(); j++) {
                            List<PiggingDetail> piggingDetails = jdbcUtils.getForList(conn, PiggingDetail.class, PiggingDataSql.queryTQMxSql, details.get(j).getMomuuid());
                            details.get(j).setPiggingDetails(piggingDetails);
                        }
                }
            JS.put("total", ObjectUtil.isEmpty(list) ? BigDecimal.ZERO : list.size());
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询通球数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询通球数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getMaterialSpeData(PiggingDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询材质规格数据, 输入参数: {}", dto);
            try {
                if (ObjectUtil.isEmpty(dto) || StringUtils.isEmpty(dto.getMomPartDrawNo()))
                    throw new IllegalArgumentException("请选择部件图号");
                List<MaterialSpe> details = jdbcUtils.getForList(conn, MaterialSpe.class, PiggingDataSql.getQueryTQMxSql,
                        dto.getMomPartDrawNo(), dto.getMomPartDrawNo(), dto.getMomPartDrawNo());
                if (CollectionUtil.isNotEmpty(details))
                    details = details.stream().map(detail -> {
                        detail.setMomuuid(UUID.randomUUID().toString());
                        return detail;
                    }).collect(Collectors.toList());
                JS.put("info", "查询材质规格数据成功!");
                JS.put("data", CollectionUtil.isEmpty(details) ? new ArrayList<>() : details);
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>结束查询材质规格数据");
            }
            return JS;
        });
    }

    @Override
    public JSONObject getWorkPressureData(PiggingDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(dto) || ObjectUtil.isEmpty(dto.getMomPartDrawNo())) {
                    throw new IllegalArgumentException("部件图号不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工作压力以及试验压力数据开始,参数{}", dto);
                PiggingData data = jdbcUtils.getInstance(conn, PiggingData.class, PiggingDataSql.getWorkPressureDataSql, dto.getMomPartDrawNo());
                JS.put("data", data);
                JS.put("info", "查询数据成功!");
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e.getLocalizedMessage());
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工作压力以及试验压力数据结束");
            }

            return JS;
        });
    }

    @Override
    public JSONObject saveData(PiggingData data) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存通球数据开始,参数{}", data);
            data.setId(UUID.randomUUID().toString());

            // 保存通球主表数据
            Integer res = jdbcUtils.update(conn, PiggingDataSql.insertTQSql, data.getId(),
                    new UserData().getUserData(), new UserData().getNowTime().toString(), new UserData().getUserData(), new UserData().getNowTime().toString(),
                    "0", data.getMomJobNumber(), "0", data.getMomPartDrawNo(), data.getMomPartOrderId(), data.getMomHoldingTime(),
                    data.getMomTestPressure(), data.getMomWaterTemperature(), data.getMomProjectPlan(), new UserData().getNowTime().toString(),
                    data.getMomWorkShopId(), data.getMomPartDrawName(), data.getMomWorkPressure());
            if (res == 0)
                throw new Exception("保存通球主表数据失败");
            for (MaterialSpe materialSpe : data.getMaterialSpes()) {
                List<PiggingDetail> piggingDetails = materialSpe.getPiggingDetails();
                // 保存通球明细数据
                for (PiggingDetail piggingDetail : piggingDetails) {
                    piggingDetail.setId(UUID.randomUUID().toString());
                    piggingDetail.setParentId(data.getId());
                    Integer res1 = jdbcUtils.update(conn, PiggingDataSql.insertTQMxSql, piggingDetail.getId(),
                            new UserData().getUserData(), new UserData().getNowTime().toString(), new UserData().getUserData(), new UserData().getNowTime().toString(),
                            "0", piggingDetail.getMomDiameter(), piggingDetail.getMomDiameterBend(), piggingDetail.getMomDiameterDock(), "0", piggingDetail.getMomMimDiameter(), piggingDetail.getMomPipeBend(),
                            piggingDetail.getMomPipeDock(), piggingDetail.getMomResult(), piggingDetail.getParentId(), data.getMomWorkShopId(), materialSpe.getMomPipeNominalDn(),
                            materialSpe.getMomPipeNominalDw(), materialSpe.getMomPipeNominalThick(), materialSpe.getMomBendRadius(), materialSpe.getMomuuid(), materialSpe.getMomThreadHeight(), piggingDetail.getMomSelectBall());
                    if (res1 == 0)
                        throw new Exception("保存通球明细数据失败");
                }
            }


            JS.put("info", "保存通球数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存通球数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject updateData(PiggingData data) {
        JSONObject JS = new JSONObject();
        Connection conn = null;
        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>修改通球数据开始,参数{}", data);

            // 保存通球主表数据
            Integer res = jdbcUtils.update(conn, PiggingDataSql.updateTQSql,
                    data.getMomHoldingTime(),
                    data.getMomTestPressure(),
                    data.getMomWaterTemperature(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    data.getId());
            if (res == 0)
                throw new Exception("修改通球主表数据失败");
            //删除通球明细数据
            jdbcUtils.update(conn, PiggingDataSql.deletedTQMxSql, data.getId());
            for (MaterialSpe materialSpe : data.getMaterialSpes()) {
                List<PiggingDetail> piggingDetails = materialSpe.getPiggingDetails();
                // 保存通球明细数据
                for (PiggingDetail piggingDetail : piggingDetails) {
                    piggingDetail.setId(UUID.randomUUID().toString());
                    piggingDetail.setParentId(data.getId());
                    Integer res1 = jdbcUtils.update(conn, PiggingDataSql.insertTQMxSql, piggingDetail.getId(),
                            new UserData().getUserData(), new UserData().getNowTime().toString(), new UserData().getUserData(), new UserData().getNowTime().toString(),
                            "0", piggingDetail.getMomDiameter(), piggingDetail.getMomDiameterBend(), piggingDetail.getMomDiameterDock(), "0", piggingDetail.getMomMimDiameter(), piggingDetail.getMomPipeBend(),
                            piggingDetail.getMomPipeDock(), piggingDetail.getMomResult(), piggingDetail.getParentId(), data.getMomWorkShopId(), materialSpe.getMomPipeNominalDn(),
                            materialSpe.getMomPipeNominalDw(), materialSpe.getMomPipeNominalThick(), materialSpe.getMomBendRadius(), materialSpe.getMomuuid(), materialSpe.getMomThreadHeight(), piggingDetail.getMomSelectBall());
                    if (res1 == 0)
                        throw new Exception("修改通球明细数据失败");
                }
            }
            JS.put("info", "修改通球数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>修改通球数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deletedData(String ids) {
        JSONObject JS = new JSONObject();
        Connection conn = null;
        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除通球部件数据开始");
            Integer res = jdbcUtils.update(conn, PiggingDataSql.deletedDataSql(ids));
            if (res == 0)
                throw new Exception("删除通球部件数据失败");
            JS.put("info", "删除通球部件数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除通球部件数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getTubeSpecData(MaterialAndSpe materialAndSpe) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取规格数据开始");
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取规格数据参数{}", materialAndSpe);
            checkData(materialAndSpe);
            List<MaterialAndSpe> returnData = JDBCUtils.getForList(conn,MaterialAndSpe.class,
                    PiggingDataSql.getSqlData(PiggingDataSql.getSpeSql, materialAndSpe) );
            JS.put("data", CollectionUtil.isEmpty(returnData) ? new ArrayList<>() : returnData);
            JS.put("info", "获取规格数据成功!!!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取规格数据结束");
            return JS;
        });
    }
    @Override
    public JSONObject getBendRadiusData(MaterialAndSpe materialAndSpe) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取弯管半径数据开始");
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取弯管半径数据参数{}", materialAndSpe);
            checkData(materialAndSpe);
            List<MaterialAndSpe> returnData = JDBCUtils.getForList(conn,MaterialAndSpe.class,
                    PiggingDataSql.getSqlData(PiggingDataSql.getMomBendingRadiusSql, materialAndSpe) );
            JS.put("data", CollectionUtil.isEmpty(returnData) ? new ArrayList<>() : returnData);
            JS.put("info", "获取弯管半径数据成功!!!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取弯管半径数据结束");
            return JS;
        });
    }

    private void checkData(MaterialAndSpe materialAndSpe) throws IllegalArgumentException {
        if (materialAndSpe == null)
            throw new IllegalArgumentException("参数为空");
        if (StringUtils.isEmpty(materialAndSpe.getMomJobNumber()))
            throw new IllegalArgumentException("工号不能为空");
        if (StringUtils.isEmpty(materialAndSpe.getMomPartNumber()))
            throw new IllegalArgumentException("部件图号不能为空");
        if (StringUtils.isEmpty(materialAndSpe.getMomComponentNumber()))
            throw new IllegalArgumentException("零件图号不能为空");
    }
}
