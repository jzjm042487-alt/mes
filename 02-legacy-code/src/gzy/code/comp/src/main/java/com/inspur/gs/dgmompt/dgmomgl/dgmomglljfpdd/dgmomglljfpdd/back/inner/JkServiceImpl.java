package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.ComponentFinish;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.LayoutReportStatisticsServiceImpl;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;

public class JkServiceImpl extends BaseServiceImpl implements JkService {
    private Logger logger = LoggerFactory.getLogger(JkServiceImpl.class);

    @Override
    public Result ProductionSchedule(BatchOrder batchOrder) {
        logger.error("集控零件完成请求参数: " + JSON.toJSONString(batchOrder));
        Result r = new Result();
        if (isValidParam(batchOrder)) {
            r.setMessage("参数异常,部分参数为空!");
            r.setCode(500);
            return r;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String batchComponentOrderId = batchOrder.getBatchComponentOrderId();
            checkExistById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder);
            BatchOrderJk boFromDb = getById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder, new BaseConverter<BatchOrderJk>() {
            });
            boFromDb.setDcsProductionSchedule(boFromDb.getDcsProductionSchedule() == null ? 1 : boFromDb.getDcsProductionSchedule() + 1);
            save(boFromDb, NameSpaceEnum.componentBatchOrder);

            List<ComponentFinish> componentLayoutReportData = buildComponentFinish(batchOrder);
            LayoutReportStatisticsServiceImpl.getInstance().postPartStatistics(componentLayoutReportData);
            return new Result(200, "success");
        } catch (Throwable e) {
            tran.rollback();
            r = new Result(500, e.getMessage());
            logger.error(r.toString());
            return r;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private List<ComponentFinish> buildComponentFinish(BatchOrder batchOrder) {
        List<ComponentFinish> componentFinishes = new ArrayList<>();
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        String yearMonth = LocalDate.parse(batchOrder.getDate(),DateTimeFormatter.ofPattern("yyyy-MM-dd")).format(fmt);
        ComponentFinish componentFinish = new ComponentFinish();
        componentFinish.setYearmonth(yearMonth);
        componentFinish.setPlan(0);
        componentFinish.setReal(1);
        String line_name = batchOrder.getLine_name();
        componentFinish.setLine_id(line_name);
        componentFinish.setType(line_name.contains("长管") ? "长管" : line_name.contains("短管") ? "短管" : line_name.contains("大管") ? "大管" : line_name);
        componentFinishes.add(componentFinish);
        return componentFinishes;
    }

    private boolean isValidParam(BatchOrder batchOrder) {
        return StringUtils.isAnyEmpty(batchOrder.getBatchComponentOrderId(),batchOrder.getDate(),batchOrder.getLine_name());
    }
}
