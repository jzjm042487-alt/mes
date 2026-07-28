package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums.ProductionStatus;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums.QcTaskType;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.utils.HttpClientUtils;
import com.zaxxer.hikari.HikariDataSource;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.InetAddress;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: AssemblyPlanServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:24
 */
public class ElbowClassPlanServiceImpl extends BaseServiceImpl implements ElbowClassPlanService {
    private Logger logger = LoggerFactory.getLogger(ElbowClassPlanServiceImpl.class);
    private String PROCESS_NO = "S20231101003";
    private String FINISH_STATUS = "YWG";
    private String elbowClassPlanTreeBql = "select distinct scgl.MOMPLANMONTHLY monthly,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.COMPONENTDRAWINGNUMBER componentDrawingNumber from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL scgl,componentOrder.componentOrder co,DgFgmComponent.DgFgmComponent cp,MOMGLLJWLGLPLJLB.MOMGLLJWLGLPLJLB pl,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFB pf,GCJMSYMGCGL.GCJMSYMGCGL gc where scgl.ID = co.PARTORDERPLANID and co.COMPONENTGID = cp.ID and co.MOMWORKSHOPLD = gc.id and co.JOBNUMBER = pl.MOMJOBNUMBER and co.PARTSDRAWINGNUMBER = pl.MOMCOMPONENTDRAWINGNO and pl.id = pf.MOMPLJLBID and pf.MOMJOBNUMBER = co.JOBNUMBER and pf.MOMPARTDRAWINGNO = co.PARTSDRAWINGNUMBER and scgl.id = pf.MOMPARTORDERPLANID and pf.MOMROOTNUMBER != pf.MOMSCHEDULEDPRODUCTION and (co.HASDELETED is not null or co.HASDELETED != 1) and scgl.MOMPLANMONTHLY is not null and co.LJLB = '管屏' and cp.MRL = '装配件' and gc.MOMFACTORYSHORTNAME = '102' and pl.MOMISGENERATEDISPATCHORDER = '1' and pl.MOMISGENERATEORDERBATCH = '1' and pl.MOMISGENERATEORDER = '1'";
    private String pfBql = "select distinct pf.ID id,pf.MOMSCHEDULEDPRODUCTION momScheduledProduction,pf.MOMROOTNUMBER momRootNumber from componentOrder.componentOrder co,MOMGLLJWLGLPLJLB.MOMGLLJWLGLPLJLB pl,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFB pf,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFBMX pfmx where co.JOBNUMBER = pl.MOMJOBNUMBER and pl.id = pf.MOMPLJLBID and pf.MOMJOBNUMBER = co.JOBNUMBER and pf.MOMPARTDRAWINGNO = co.PARTSDRAWINGNUMBER and pf.MOMROOTNUMBER != pf.MOMSCHEDULEDPRODUCTION and co.PARTSDRAWINGNUMBER = pl.MOMCOMPONENTDRAWINGNO and pf.ID = pfmx.PARENTID and (co.HASDELETED is not null or co.HASDELETED != 1) and co.LJLB in ('管屏','管段','管圈') and pfmx.MOMBENDNUMBER is not null and pl.MOMISGENERATEDISPATCHORDER = '1' and pl.MOMISGENERATEORDERBATCH = '1' and pl.MOMISGENERATEORDER = '1' and co.JOBNUMBER = @jobNumber and co.PARTSDRAWINGNUMBER = @partsDrawingNumber and pf.MOMCOMPONENTDRAWINGNO = @componentDrawingNumber";
    private String pfRevokeBql = "select distinct pf.ID id,pf.MOMSCHEDULEDPRODUCTION momScheduledProduction,pf.MOMROOTNUMBER momRootNumber from componentOrder.componentOrder co,MOMGLLJWLGLPLJLB.MOMGLLJWLGLPLJLB pl,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFB pf,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFBMX pfmx where co.JOBNUMBER = pl.MOMJOBNUMBER and pl.id = pf.MOMPLJLBID and pf.MOMJOBNUMBER = co.JOBNUMBER and pf.MOMPARTDRAWINGNO = co.PARTSDRAWINGNUMBER and co.PARTSDRAWINGNUMBER = pl.MOMCOMPONENTDRAWINGNO and pf.ID = pfmx.PARENTID and (co.HASDELETED is not null or co.HASDELETED != 1) and co.LJLB = '管屏' and pfmx.MOMBENDNUMBER is not null and pl.MOMISGENERATEDISPATCHORDER = '1' and pl.MOMISGENERATEORDERBATCH = '1' and pl.MOMISGENERATEORDER = '1' and co.JOBNUMBER = @jobNumber and co.PARTSDRAWINGNUMBER = @partsDrawingNumber and pf.MOMCOMPONENTDRAWINGNO = @componentDrawingNumber and pf.MOMSCHEDULEDPRODUCTION is not null";
    private String dispatchDetailBql = "select do.id dispatchOrderId,do.QTY dispatchNumber,do.MOMWORKSHOPLD MomWorkshopld,do.MATERIALID materialSpecification from componentBatchOrder.componentBatchOrder cbo,dispatchOrder.dispatchOrder do where cbo.id = do.BATCHCOMPONENTORDERID and cbo.MOMDISCHARGEID is not null and cbo.LJLB = '管圈'  and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS = 0 or do.PLANSTATUS = 1)  and do.JOBNUMBER = @jobNumber and do.PARTSDRAWINGNUMBER = @partsDrawingNumber and do.COMPONENTDRAWINGNUMBER = @componentDrawingNumber and do.PROCESSNO = @processNo";

    private String revokeDispatchDetailBql = "select dod.id id,dod.dispatchNumber dispatchNumber,dod.REPORTQTY reportQty from componentBatchOrder.componentBatchOrder cbo,dispatchOrder.dispatchOrder do,dispatchOrderDetail.dispatchOrderDetail dod where cbo.id = do.BATCHCOMPONENTORDERID and do.id = dod.DISPATCHORDERID and cbo.MOMDISCHARGEID is not null and cbo.LJLB = '管圈'  and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and do.JOBNUMBER = @jobNumber and do.PARTSDRAWINGNUMBER = @partsDrawingNumber and do.COMPONENTDRAWINGNUMBER = @componentDrawingNumber and do.PROCESSNO = @processNo";

    private String wgContentBql = "select co.COMPONENTGID cgid from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo where co.id = cbo.COMPONENTORDERID and co.JOBNUMBER = @jobNumber and co.PARTSDRAWINGNUMBER = @partsDrawingNumber and co.COMPONENTDRAWINGNUMBER = @componentDrawingNumber and (co.HASDELETED is not null or co.HASDELETED != 1) and co.LJLB = '管圈' and cbo.MOMDISCHARGEID is not null and co.COMPONENTGID is not null";

    @Override
    public List<ElbowClassPlanTreeMonthlyVo> getMonthlyPlan(ElbowClassPlanTree elbowClassPlanTree) {
        return beginBefSession(new CallBackReturn<List<ElbowClassPlanTreeMonthlyVo>>() {
            @Override
            public List<ElbowClassPlanTreeMonthlyVo> execute() {
                List<ElbowClassPlanTree> elbowClassPlanTrees = bqlQuery(elbowClassPlanTreeBql, Arrays.asList(NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.componentOrder, NameSpaceEnum.DgFgmComponent, NameSpaceEnum.MOMGLLJWLGLPLJLB, NameSpaceEnum.DGMOMGLLXWLGLLJPFB, NameSpaceEnum.GCJMSYMGCGL), new BaseConvertToList<ElbowClassPlanTree>() {
                });
                if (!elbowClassPlanTrees.isEmpty()) {
                    List<ElbowClassPlanTreeMonthlyVo> result = convertToElbowClassPlanTreeMonthlyVo(elbowClassPlanTrees);
                    return result;
                }
                return null;
            }
        });
    }

    @Override
    public String getIp() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String UNKNOWN = "unknown";
        String HEADER_FORWARDED = "x-forwarded-for";
        String HEADER_PROXY = "Proxy-Client-IP";
        String HEADER_WL_PROXY = "WL-Proxy-Client-IP";
        String HEADER_HTTP = "HTTP_CLIENT_IP";
        String HEADER_HTTP_FORWARDED = "HTTP_X_FORWARDED_FOR";
        String LOCAL_IP = "127.0.0.1";
        String LOCAL_HOST = "localhost";

        String ip = request.getHeader(HEADER_FORWARDED);

        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader(HEADER_PROXY);
        }

        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader(HEADER_WL_PROXY);
        }

        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader(HEADER_HTTP);
        }

        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader(HEADER_HTTP_FORWARDED);
        }

        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }

        // 本机访问
        if (LOCAL_IP.equalsIgnoreCase(ip) || LOCAL_HOST.equalsIgnoreCase(ip) || "0:0:0:0:0:0:0:1".equalsIgnoreCase(ip)) {
            // 根据网卡取本机配置的 IP
            try {
                InetAddress localHost = InetAddress.getLocalHost();
                ip = localHost.getHostAddress();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 对于通过多个代理的情况，第一个 IP 为客户端真实 IP,多个 IP 按照','分割
        if (ip != null && ip.length() > 15) {
            if (ip.indexOf(",") > 15) {
                ip = ip.substring(0, ip.indexOf(","));
            }
        }

        return ip;
    }

    @Override
    public void saveReportError(ReportError reportError) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (StringUtils.isAnyBlank(reportError.getJobNumber(), reportError.getPartsDrawingNumber())) {
                    throw new RuntimeException("请输入工号、部件图号.");
                }
                save(reportError, NameSpaceEnum.ReportErrorRecord);
            }
        });
    }

    @Override
    public List<TeamVo> getUserTeam() {
        return beginBefSession(new CallBackReturn<List<TeamVo>>() {
            @Override
            public List<TeamVo> execute() {
                String userId = CAFContext.current.getUserId();
                String bql = "SELECT distinct x.MOMTEAMGROUPID teamClassesId,x.MOMGROUPNAME teamName,x.id teamId,x.MOMISDEFAULTTEAM FROM DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGL x,DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGLRY y,GspUser.GspUser z where x.id = y.PARENTID and y.MOMEMPLOYEEID = z.ID and z.id = @userId and (x.MOMDATASTATE is null or x.MOMDATASTATE = 0 ) and (y.MOMDATASTATE is null or y.MOMDATASTATE = 0) order by x.MOMISDEFAULTTEAM";
                List<TeamVo> teamVos = bqlQuery(bql, Arrays.asList(NameSpaceEnum.DGMOMGLHQYXZBZGL, NameSpaceEnum.GspUser), new BaseConvertToList<TeamVo>() {
                }, Arrays.asList("userId"), Arrays.asList(userId));
                return teamVos;
            }
        });
    }

    @Override
    public List<ElbowComponentVo> getElbowComponent(ElbowClassPlanTree elbowClassPlanTree) {
        return beginBefSession(new CallBackReturn<List<ElbowComponentVo>>() {
            @Override
            public List<ElbowComponentVo> execute() {
                String jobNumber = elbowClassPlanTree.getJobNumber();
                String partsDrawingNumber = elbowClassPlanTree.getPartsDrawingNumber();
                if (StringUtils.isEmpty(jobNumber) || StringUtils.isEmpty(partsDrawingNumber)) {
                    throw new RuntimeException("工号和部件号为空!");
                }
                String bql = "SELECT componentDrawingNumber,SUM(rootsNum) rootsNum,SUM(planedRootsNum) planedRootsNum,SUM(MOMBENDNUMBER)  elbowTotal FROM (SELECT pf.MOMCOMPONENTDRAWINGNO componentDrawingNumber, SUM(pf.MOMROOTNUMBER) / COUNT(*) rootsNum, SUM(pf.MomScheduledProduction) / case when (COUNT(case when pf.MomScheduledProduction = 0 then null else pf.MomScheduledProduction end)) = 0 then 1 else COUNT(case when pf.MomScheduledProduction = 0 then null else pf.MomScheduledProduction end) end planedRootsNum, SUM(pf.MOMBENDNUMBER) MOMBENDNUMBER FROM DGMOMPTMOMGLLJWLGLPLJLB pl LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pl.ID = pf.MOMPLJLBID LEFT JOIN DGMOMPTDGMOMGLCLFSCGL mpp ON INSTR(pl.MOMPRODUCTIONORDERID, mpp.ID) >= 1 LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON mcob.MOMDISCHARGEID = pl.ID LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON mcob.MOMWORKSHOPLD = gc.ID WHERE gc.MOMFACTORYSHORTNAME = '102' AND pl.MOMISGENERATEDISPATCHORDER = '1' AND pl.MOMISGENERATEORDERBATCH = '1' AND pl.MOMISGENERATEORDER = '1' AND (mcob.HASDELETED IS NOT NULL OR mcob.HASDELETED != 1) AND mcob.LJLB = '管圈' AND mpp.MOMJOBNUMBER = '" + jobNumber + "' AND mpp.MOMPARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' GROUP BY pf.MOMCOMPONENTDRAWINGNO,pf.MOMNONUMBER) GROUP BY componentDrawingNumber ";
                List<ElbowComponentVo> elbowComponentVos = sqlQuery(bql, new BaseConvertToList<ElbowComponentVo>() {
                });
                elbowComponentVos.forEach(elbowComponentVo -> {
                    elbowComponentVo.setJobNumber(jobNumber);
                    elbowComponentVo.setPartsDrawingNumber(partsDrawingNumber);
                });
                return elbowComponentVos.stream().sorted(Comparator.comparing(ElbowComponentVo::getComponentDrawingNumber)).collect(Collectors.toList());
            }
        });
    }

    @Override
    public List<ElbowComponentReplenishVo> getReplenishElbowComponent(ElbowClassPlanTree elbowClassPlanTree) {
        return beginBefSession(new CallBackReturn<List<ElbowComponentReplenishVo>>() {
            @Override
            public List<ElbowComponentReplenishVo> execute() {
                String sql = "SELECT a.id id,a.MOMCOMPLETEQUANTITY     qty,a.MOMCREATEEDIT_CREATEDBY jhReporter,a.MOMBENDREPORTQUANTITY   finishNum,a.MOMNOS                  lxdh,b.MOMJOBNUMBER            jobNumber,b.MOMPARTDRAWINGNO        partsDrawingNumber,b.MOMCOMPONENTDRAWINGNO   componentDrawingNumber,b.MOMBENDRADIUS           bj,a.MOMCREATEEDIT_CREATEDON jhReportTime,b.MOMBLANKINGLENGTH       blankingLength FROM DGMOMPTDGMOMGLLJSCZXJCBJH a LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB b ON a.MOMSPELLINGID = b.ID WHERE a.MOMREPAIRWELD = '1' and nvl(a.MOMCOMPLETEQUANTITY,0) > nvl(a.MOMBENDREPORTQUANTITY,0) and a.MOMDATASTATE = '0' and b.MOMDATASTATE = '0'";
                String jobNumber = elbowClassPlanTree.getJobNumber();
                String partsDrawingNumber = elbowClassPlanTree.getPartsDrawingNumber();
                String componentDrawingNumber = elbowClassPlanTree.getComponentDrawingNumber();
                if (StringUtils.isNotBlank(jobNumber)) {
                    sql += " and b.MOMJOBNUMBER like '%"+ jobNumber +"%' ";
                }
                if (StringUtils.isNotBlank(partsDrawingNumber)) {
                    sql += " and b.MOMPARTDRAWINGNO like '%"+ partsDrawingNumber +"%' ";
                }
                if (StringUtils.isNotBlank(componentDrawingNumber)) {
                    sql += " and b.MOMCOMPONENTDRAWINGNO like '%"+ componentDrawingNumber +"%' ";
                }
                List<ElbowComponentReplenishVo> elbowComponentReplenishVos = sqlQuery(sql, new BaseConvertToList<ElbowComponentReplenishVo>() {
                });
                return elbowComponentReplenishVos;
            }
        });
    }

    @Override
    public void replenishElbowComponent(ElbowComponentReplenishDto elbowComponentReplenishDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<ElbowComponentReplenishVo> elbowComponentReplenish = elbowComponentReplenishDto.getElbowComponentReplenish();
                List<ReportWorker> reportWorkers = new ArrayList<>();
                if (CollectionUtils.isEmpty(elbowComponentReplenish)) {
                    throw new RuntimeException("参数异常!");
                }
                for (ElbowComponentReplenishVo elbowComponentReplenishVo : elbowComponentReplenish) {
                    handleJhbjh(elbowComponentReplenishVo);
                    List<String> libIds = getLibIds(elbowComponentReplenishVo);
                    preToNonePlanReport(reportWorkers, libIds,elbowComponentReplenishVo.getReportNum());
                }
            }
        });
    }

    public void preToNonePlanReport(List<ReportWorker> reportWorkers, List<String> libIds,int reportNum) {
        ElbowReportDto elbowReportDto = new ElbowReportDto();
        elbowReportDto.setXbkIds(libIds);
        ReportWorker reportWorker = new ReportWorker();
        reportWorker.setReportWorkerId(CAFContext.current.getUserId());
        reportWorker.setReportNum(new BigDecimal(String.valueOf(reportNum)));
        reportWorkers.add(reportWorker);
        elbowReportDto.setReportWorkers(reportWorkers);
        doNonePlanReport(elbowReportDto);
    }

    public void handleJhbjh(ElbowComponentReplenishVo elbowComponentReplenishVo) {
        String id = elbowComponentReplenishVo.getId();
        Integer reportNum = elbowComponentReplenishVo.getReportNum();
        checkExistById(id,NameSpaceEnum.DGMOMGLLJSCZXJCBJH);
        ElbowJcbjh elbowJcbjh = getById(id, NameSpaceEnum.DGMOMGLLJSCZXJCBJH, new BaseConverter<ElbowJcbjh>() {
        });
        Integer momBendReportQuantity = elbowJcbjh.getMomBendReportQuantity();
        Integer momCompleteQuantity = elbowJcbjh.getMomCompleteQuantity();
        if (Objects.isNull(reportNum) || reportNum.intValue() < 1) {
            throw new RuntimeException("报工数量异常!");
        }
        if (reportNum.intValue() + momBendReportQuantity > momCompleteQuantity) {
            throw new RuntimeException("报工数量["+reportNum+"] + 已完工数量["+ momBendReportQuantity +"],大于计划数量["+ momCompleteQuantity +"].");
        }
        elbowJcbjh.setMomBendReportQuantity(reportNum + momBendReportQuantity);
        save(elbowJcbjh, NameSpaceEnum.DGMOMGLLJSCZXJCBJH);
    }

    public List<String> getLibIds(ElbowComponentReplenishVo elbowComponentReplenishVo) {
        List<String> libIds = new ArrayList<>();
        String id = elbowComponentReplenishVo.getId();
        int reportNum = elbowComponentReplenishVo.getReportNum();
        List<LineEdgeLibrary> lineEdgeLibraries = getManyByEntityFilter(NameSpaceEnum.DGMOMGLLJEJKGLXBK, getEntityFilter(Arrays.asList("MomBy1", "MomDataState"), Arrays.asList(id, "0")), new BaseConverter<LineEdgeLibrary>() {
        });
        int libSize = lineEdgeLibraries.size();
        if (reportNum > libSize) {
            throw new RuntimeException("报工量["+ reportNum +"],线边库数量["+ libSize +"].");
        }
        for (Integer i = 0; i < reportNum; i++) {
            libIds.add(lineEdgeLibraries.get(i).getId());
        }
        if (libIds.isEmpty()) {
            throw new RuntimeException("查无线边库.");
        }
        return libIds;
    }

    @Override
    public List<String> saveElbowClassPlan(List<ElbowClassPlanDto> elbowClassPlanDtos) {
        return beginBefSession(new CallBackReturn<List<String>>() {
            @Override
            public List<String> execute() {
                List<String> ids = new ArrayList<>();
                for (ElbowClassPlanDto elbowClassPlanDto : elbowClassPlanDtos) {
                    String saveId = handleSaveElbowClassPlanDto(elbowClassPlanDto);
                    ids.add(saveId);
                }
                return ids;
            }
        });
    }

    public String handleSaveElbowClassPlanDto(ElbowClassPlanDto elbowClassPlanDto) {
        //生成弯管计划
        String lineId = elbowClassPlanDto.getLineId();
        Line line = null;
        if (StringUtils.isNotEmpty(lineId)) {
            line = getById(lineId, NameSpaceEnum.DgYjylineManagement, new BaseConverter<Line>() {
            });
        }
        checkParam(elbowClassPlanDto, line);
        ElbowClassPlan elbowClassPlan = new ElbowClassPlan();
        saveElbowClassPlan(elbowClassPlan, elbowClassPlanDto, line);
        String planMode = elbowClassPlanDto.getPlanMode();
        if (StringUtils.isNotBlank(planMode) && "1".equals(planMode)) {
            updatePf(elbowClassPlanDto);
            saveDispatchDetail(elbowClassPlanDto, elbowClassPlan);
        } else {
            DispatchDetail dispatchDetail = getWgDispatchDetail(elbowClassPlanDto.getJobNumber(), elbowClassPlanDto.getPartsDrawingNumber(), elbowClassPlanDto.getComponentDrawingNumber(), elbowClassPlanDto.getQty());
            buildWgDispatchOrderDetail(lineId, elbowClassPlanDto.getPlanBeginDate(), elbowClassPlanDto.getPlanEndDate(), elbowClassPlanDto.getQty(), "", dispatchDetail);
            String dispatchOrderDetailId = save(dispatchDetail, NameSpaceEnum.dispatchOrderDetail);
            elbowClassPlan.setDispatchOrderDetailId(dispatchOrderDetailId);
            elbowClassPlan.setDispatchOrderId(dispatchDetail.getDispatchOrderId());
        }
        String saveId = save(elbowClassPlan, NameSpaceEnum.ElbowClassPlan);
        return saveId;
    }

    @Override
    public void elbowClassPlanAndReport(ElbowClassPlanDtoWg elbowClassPlanDtoWg) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                ElbowClassPlanDto elbowClassPlanDto = copyTo(elbowClassPlanDtoWg);
                //生成弯管计划
                String newElbowClassPlanId = handleSaveElbowClassPlanDto(elbowClassPlanDto);
                ElbowReportDto elbowReportDto = new ElbowReportDto();
                copyTo(newElbowClassPlanId, elbowReportDto, elbowClassPlanDtoWg);
                checkScadaElbowReportDto(elbowReportDto);
                //1.更新报工记录表、报工记录明细表
                //2.更新派工单明细表、派工单表、生产订单分批、生产订单
                handleElbowClassPlan(elbowReportDto, true);
            }
        });
    }

    private void copyTo(String newElbowClassPlanId, ElbowReportDto elbowReportDto, ElbowClassPlanDtoWg elbowClassPlanDtoWg) {
        elbowReportDto.setElbowClassPlanId(newElbowClassPlanId);
        elbowReportDto.setMomNos(elbowClassPlanDtoWg.getMomNos());
        elbowReportDto.setMomSpellingId(elbowClassPlanDtoWg.getMomSpellingId());
        Integer qty = elbowClassPlanDtoWg.getQty();
        elbowReportDto.setReportNum(qty);
        Integer num = qty * 100;
        List<ReportWorker> reportWorkers = new ArrayList<>();
        List<String> peportingworkerid = elbowClassPlanDtoWg.getPeportingworkerid().stream().distinct().collect(Collectors.toList());
        int size = peportingworkerid.size();
        int c = num / size;
        int d = num % size;
        for (int i = 0; i < peportingworkerid.size(); i++) {
            ReportWorker reportWorker = new ReportWorker();
            reportWorker.setReportWorkerId(peportingworkerid.get(i));
            reportWorker.setReportNum(new BigDecimal(String.valueOf(d > 0 && i == 0 ? c + d : c)).divide(new BigDecimal("100")).setScale(2, RoundingMode.HALF_DOWN));
            reportWorkers.add(reportWorker);
        }
        elbowReportDto.setReportWorkers(reportWorkers);
    }

    private ElbowClassPlanDto copyTo(ElbowClassPlanDtoWg elbowClassPlanDtoWg) {
        ElbowClassPlanDto elbowClassPlanDto = new ElbowClassPlanDto();
        BeanUtils.copyProperties(elbowClassPlanDtoWg, elbowClassPlanDto);
        return elbowClassPlanDto;
    }

    @Override
    public void revokeElbowClassPlan(String elbowClassPlanId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                ElbowClassPlan elbowClassPlan = getById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan, new BaseConverter<ElbowClassPlan>() {
                });
                if (Objects.isNull(elbowClassPlan)) {
                    throw new RuntimeException("通过id[" + elbowClassPlanId + "],查无弯管计划数据!");
                }

                String productionStatus = elbowClassPlan.getProductionStatus();
                if (ProductionStatus.YWG.status.equals(productionStatus)) {
                    throw new RuntimeException("当前弯管计划已完工!");
                }
                revokePf(elbowClassPlan);
                revokeDispatchDetail(elbowClassPlan);
                if (ProductionStatus.YBG.status.equals(productionStatus)) {
                    elbowClassPlan.setFinishQty(elbowClassPlan.getQty());
                    elbowClassPlan.setProductionStatus(ProductionStatus.YWG.status);
                    save(elbowClassPlan, NameSpaceEnum.ElbowClassPlan);
                } else {
                    deleteById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan);
                }
            }
        });

    }

    @Override
    public void lineEdgeLibraryOutbound(LineEdgeLibrary reqlineEdgeLibrary) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = reqlineEdgeLibrary.getId();
                Integer momNumber = reqlineEdgeLibrary.getMomNumber();
                LineEdgeLibrary library = getById(id, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
                });

                if (Objects.isNull(library)) {
                    throw new RuntimeException("通过id[" + id + "],查询不到线边库数据.");
                }
                if (momNumber == null || momNumber.intValue() < 1) {
                    throw new RuntimeException("参数momNumber[" + momNumber + "]异常.");
                }
                int dbMomNumber = library.getMomNumber() == null ? 0 : library.getMomNumber();
                if (momNumber.intValue() > dbMomNumber) {
                    throw new RuntimeException("打捆出库数量[" + momNumber + "]大于库存数量[" + dbMomNumber + "].");
                }
                library.setMomNumber(dbMomNumber - momNumber);
                save(library, NameSpaceEnum.DGMOMGLLJEJKGLXBK);

                InOutBoundEvent inOutBoundEvent = new InOutBoundEvent();
                inOutBoundEvent.setBoundType("1");
                inOutBoundEvent.setBoundTypeDetail("1");
                String inOutBoundEventId = save(inOutBoundEvent, NameSpaceEnum.InOutBoundEvent);

                InOutBoundOrder inOutBoundOrder = new InOutBoundOrder();
                inOutBoundOrder.setInOutBoundEventId(inOutBoundEventId);
                inOutBoundOrder.setJobNumber(library.getMomJobNumber());
                inOutBoundOrder.setPartsDrawingNumber(library.getMomPartDrawingNumber());
                inOutBoundOrder.setComponentDrawingNumber(library.getMomComponentDrawingNo());
                inOutBoundOrder.setBatchNo(library.getMomBatchNo());
                inOutBoundOrder.setQuantity(momNumber);
                inOutBoundOrder.setXbkId(id);
                inOutBoundOrder.setBatchComponentOrderId(library.getMomBatchProductionOrderId());
                String momReservoirId = library.getMomReservoirId();
                IEntityData entityData = getById(momReservoirId, NameSpaceEnum.DGMOMGLLJJCKGLKQXX);
                if (entityData != null) {
                    String rn = (String) entityData.getValue("MOMRESERVOIRAREANAME");
                    inOutBoundOrder.setReservoirName(rn);
                }
                save(inOutBoundOrder, NameSpaceEnum.InOutBoundOrder);
            }
        });
    }

    @Override
    public void revokeOutbound(String outboundId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkExistById(outboundId, NameSpaceEnum.InOutBoundOrder);
                InOutBoundOrder inOutBoundOrder = getById(outboundId, NameSpaceEnum.InOutBoundOrder, new BaseConverter<InOutBoundOrder>() {
                });
                String inOutBoundEventId = inOutBoundOrder.getInOutBoundEventId();
                String xbkId = inOutBoundOrder.getXbkId();
                LineEdgeLibrary library = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
                });
                library.setMomNumber((library.getMomNumber() == null ? 0 : library.getMomNumber()) + inOutBoundOrder.getQuantity());
                save(library, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
                deleteById(inOutBoundEventId, NameSpaceEnum.InOutBoundEvent);
                deleteById(outboundId, NameSpaceEnum.InOutBoundOrder);
            }
        });
    }

    @Override
    public List<ElbowComponentStock> elbowComponentStock(String elbowClassPlanId) {
        return beginBefSession(new CallBackReturn<List<ElbowComponentStock>>() {
            @Override
            public List<ElbowComponentStock> execute() {
                String bql = "SELECT wgjh.COMPONENTDRAWINGNUMBER componentDrawingNumber,wgjh.QTY qty,SUM( xbk.MOMNUMBER ) stockNum FROM ElbowClassPlan.ElbowClassPlan wgjh LEFT JOIN dispatchOrder.dispatchOrder mdo ON wgjh.DISPATCHORDERID = mdo.ID LEFT JOIN DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK xbk ON mdo.BATCHCOMPONENTORDERID = xbk.MOMBATCHPRODUCTIONORDERID WHERE xbk.MOMMATERIALFORM = '0' AND xbk.MOMMATERIALSTATE = '0' AND wgjh.ID = @elbowClassPlanId GROUP BY wgjh.COMPONENTDRAWINGNUMBER,wgjh.QTY";
                List<ElbowComponentStock> ecs = bqlQuery(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLJEJKGLXBK, NameSpaceEnum.dispatchOrder, NameSpaceEnum.ElbowClassPlan), new BaseConvertToList<ElbowComponentStock>() {
                }, Arrays.asList("elbowClassPlanId"), Arrays.asList(elbowClassPlanId));
                return ecs;
            }
        });
    }

    @Override
    public LineEdgeLibrary scanCode(String elbowClassPlanId, String qrCode) {
        return beginBefSession(new CallBackReturn<LineEdgeLibrary>() {
            @Override
            public LineEdgeLibrary execute() {
                LineEdgeLibrary library = getLineEdgeLibrary(qrCode, Arrays.asList("0"));
                checkExistById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan);
                ElbowClassPlan elbowClassPlan = getById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan, new BaseConverter<ElbowClassPlan>() {
                });
                String jobNumber = StringUtils.isEmpty(elbowClassPlan.getJobNumber()) ? "" : elbowClassPlan.getJobNumber();
                String partsDrawingNumber = StringUtils.isEmpty(elbowClassPlan.getPartsDrawingNumber()) ? "" : elbowClassPlan.getPartsDrawingNumber();
                String componentDrawingNumber = StringUtils.isEmpty(elbowClassPlan.getComponentDrawingNumber()) ? "" : elbowClassPlan.getComponentDrawingNumber();
                if (!jobNumber.equals(library.getMomJobNumber()) || !partsDrawingNumber.equals(library.getMomComponentDrawingNo()) || !componentDrawingNumber.equals(library.getMomPartDrawingNumber())) {
                    throw new RuntimeException("通过二维码[" + qrCode + "],查出该库存的工号[" + library.getMomJobNumber() + "]、部件图号[" + library.getMomComponentDrawingNo() + "]、零件图号[" + library.getMomPartDrawingNumber() + "],与当前报工单的工号、部件图号、零件图号不匹配.");
                }
                return library;
            }
        });
    }

    public LineEdgeLibrary getLineEdgeLibrary(String qrCode, List<String> momMaterialForm) {
        List<LineEdgeLibrary> librarys = getManyByEntityFilter(NameSpaceEnum.DGMOMGLLJEJKGLXBK, getEntityFilter(Arrays.asList("momBy3", "momNumber", "momDataState"), Arrays.asList(qrCode, "0", "0"), Arrays.asList(ExpressCompareType.Like, ExpressCompareType.Greater, ExpressCompareType.Equal)), new BaseConverter<LineEdgeLibrary>() {
        });

        if (librarys.isEmpty()) {
            throw new RuntimeException("通过二维码[" + qrCode + "],查无库存.");
        }
        List<LineEdgeLibrary> wgLibrary = librarys.stream().filter(l -> "0".equals(l.getMomMaterialState()) && momMaterialForm.contains(l.getMomMaterialForm())).collect(Collectors.toList());
        String m = momMaterialForm.contains("0") ? "机焊" : momMaterialForm.contains("1") ? "弯管" : "其他";
        if (wgLibrary.isEmpty()) {
            throw new RuntimeException("通过二维码[" + qrCode + "],未查出还未使用的" + m + "库存.");
        }
        if (wgLibrary.size() != 1) {
            throw new RuntimeException("通过二维码[" + qrCode + "],查出多个未使用的" + m + "库存.");
        }
        LineEdgeLibrary library = wgLibrary.get(0);
        setLineEdgeLibraryInfo(library);
        return library;
    }

    public void setLineEdgeLibraryInfo(LineEdgeLibrary library) {
        String momSpellingId = library.getMomSpellingid();
        String momNos = library.getMomNos();

        if (StringUtils.isAnyBlank(momSpellingId, momNos)) {
            return;
        }
        List<String> serialNumbers = Arrays.asList(momNos.split("\\+"));
        String bql = "select pfmx.MOMBENDNUMBER numberOfBends,pfmx.MOMMATERIAL material,pfmx.MOMLENGTH cuttingLength,pfmx.MOMSPECIFICATION spec from DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFB pf,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFBMX pfmx where pf.id = pfmx.PARENTID AND pfmx.MOMSERIALNUMBER IN (@serialNumbers) and pf.id = @momSpellingId order by pfmx.MOMSERIALNUMBER";
        List<LineEdgeLibraryMore> lineEdgeLibraryMores = bqlQuery(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLXWLGLLJPFB), new BaseConvertToList<LineEdgeLibraryMore>() {
        }, Arrays.asList("serialNumbers", "momSpellingId"), Arrays.asList(serialNumbers, momSpellingId));
        LineEdgeLibraryMore lineEdgeLibraryInfo = new LineEdgeLibraryMore();
        if (!CollectionUtils.isEmpty(lineEdgeLibraryMores)) {
            lineEdgeLibraryInfo.setMaterial(lineEdgeLibraryMores.stream().filter(x -> StringUtils.isNotEmpty(x.getMaterial())).map(LineEdgeLibraryMore::getMaterial).distinct().collect((Collectors.joining(","))));
            lineEdgeLibraryInfo.setCuttingLength(lineEdgeLibraryMores.stream().filter(x -> StringUtils.isNotEmpty(x.getCuttingLength())).map(LineEdgeLibraryMore::getCuttingLength).collect((Collectors.joining("+"))));
            lineEdgeLibraryInfo.setSpec(lineEdgeLibraryMores.stream().filter(x -> StringUtils.isNotEmpty(x.getSpec())).map(LineEdgeLibraryMore::getSpec).distinct().collect((Collectors.joining(","))));
            lineEdgeLibraryInfo.setNumberOfBends(new BigDecimal(String.valueOf(lineEdgeLibraryMores.stream().filter(x -> x.getNumberOfBends() != null).mapToInt(x -> x.getNumberOfBends().intValue()).sum())));
        }
        library.setLineEdgeLibraryInfo(lineEdgeLibraryInfo);
    }

    @Override
    public LineEdgeLibrary nonePlanScanCode(String qrCode) {
        return beginBefSession(new CallBackReturn<LineEdgeLibrary>() {
            @Override
            public LineEdgeLibrary execute() {
                LineEdgeLibrary library = getLineEdgeLibrary(qrCode, Arrays.asList("0", "7"));

                String momJobNumber = library.getMomJobNumber();
                String momPartDrawingNumber = library.getMomPartDrawingNumber();
                String momComponentDrawingNo = library.getMomComponentDrawingNo();
                String bendRegionJson = getBendRegionJson(momJobNumber, momComponentDrawingNo, momPartDrawingNumber);
                library.setBendRegionJson(bendRegionJson);
                return library;
            }
        });
    }

    @Override
    public LineEdgeLibraryPage getScanCodes(LineEdgeLibrary lineEdgeLibrary) {
        return beginBefSession(new CallBackReturn<LineEdgeLibraryPage>() {
            @Override
            public LineEdgeLibraryPage execute() {
                LineEdgeLibraryPage lineEdgeLibraryPage = getLineEdgeLibraries(lineEdgeLibrary.getNonePlan(), lineEdgeLibrary);
                return lineEdgeLibraryPage;
            }
        });
    }

    public LineEdgeLibraryPage getLineEdgeLibraries(boolean nonePlan, LineEdgeLibrary lineEdgeLibrary) {

        Pagination pagination = lineEdgeLibrary.getPagination();
        if (pagination == null) {
            pagination = new Pagination(10, 1);
        }
        RowCount rowCount = new RowCount();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();

        String bql = "select id ID,MOMTUBECOILTOPCODE MomTubeCoilTopCode,MOMTUBECOILTAILCODE MomTubeCoilTailCode from DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK where 1=1 and momMaterialState = '0' ";
        if (nonePlan) {
            bql += " and (momMaterialForm = '0' or momMaterialForm = '7')  ";
        } else {
            bql += " and momMaterialForm = '0' ";
        }
        String momJobNumber = lineEdgeLibrary.getMomJobNumber();
        String momPartDrawingNumber = lineEdgeLibrary.getMomPartDrawingNumber();
        String momComponentDrawingNo = lineEdgeLibrary.getMomComponentDrawingNo();
        String momTubeCoilTopCode = lineEdgeLibrary.getMomTubeCoilTopCode();
        if (StringUtils.isNotEmpty(momJobNumber)) {
            bql += " and MomJobNumber = '" + momJobNumber + "' ";
        }
        if (StringUtils.isNotEmpty(momPartDrawingNumber)) {
            bql += " and MomComponentDrawingNo = '" + momPartDrawingNumber + "' ";
        }
        if (StringUtils.isNotEmpty(momComponentDrawingNo)) {
            bql += " and MomPartDrawingNumber = '" + momComponentDrawingNo + "' ";
        }
        if (StringUtils.isNotEmpty(momTubeCoilTopCode)) {
            bql += " and ( MomTubeCoilTopCode like '" + momTubeCoilTopCode + "%'  or MomTubeCoilTailCode like '" + momTubeCoilTopCode + "%' ) ";
        }

        List<LineEdgeLibrary> lineEdgeLibraries = bqlQueryByPagination(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLJEJKGLXBK), new BaseConvertToList<LineEdgeLibrary>() {
        }, pagination, rowCount, revisedPageNumber);
        pagination.setTotalCount(rowCount.number);
        pagination.setPageCount(revisedPageNumber.number);

        LineEdgeLibraryPage lineEdgeLibraryPage = new LineEdgeLibraryPage();
        lineEdgeLibraryPage.setPagination(pagination);
        lineEdgeLibraryPage.setLineEdgeLibraries(lineEdgeLibraries);

        return lineEdgeLibraryPage;
    }

    private void setCondition(boolean nonePlan, List<String> fields, List<Object> values, List<ExpressCompareType> compareTypes, LineEdgeLibrary lineEdgeLibrary) {
        //"momMaterialForm", "momMaterialState"
        fields.add("momMaterialForm");
        fields.add("momMaterialState");
        if (nonePlan) {
            values.add(Arrays.asList("0", "7"));
        } else {
            values.add(Arrays.asList("0"));
        }
        compareTypes.add(ExpressCompareType.In);
        values.add("0");
        compareTypes.add(ExpressCompareType.Equal);
        String momJobNumber = lineEdgeLibrary.getMomJobNumber();
        String momPartDrawingNumber = lineEdgeLibrary.getMomPartDrawingNumber();
        String momComponentDrawingNo = lineEdgeLibrary.getMomComponentDrawingNo();
        if (StringUtils.isNotEmpty(momJobNumber)) {
            fields.add("MomJobNumber");
            values.add(momJobNumber);
            compareTypes.add(ExpressCompareType.Equal);
        }
        if (StringUtils.isNotEmpty(momPartDrawingNumber)) {
            fields.add("MomComponentDrawingNo");
            values.add(momPartDrawingNumber);
            compareTypes.add(ExpressCompareType.Equal);
        }
        if (StringUtils.isNotEmpty(momComponentDrawingNo)) {
            fields.add("MomPartDrawingNumber");
            values.add(momComponentDrawingNo);
            compareTypes.add(ExpressCompareType.Equal);
        }
    }

    @Override
    public void report(ElbowReportDto elbowReportDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (StringUtils.isEmpty(elbowReportDto.getElbowClassPlanId())) {
                    throw new RuntimeException("elbowClassPlanId参数错误!");
                }
                checkElbowReportDto(elbowReportDto);
                //1.更新报工记录表、报工记录明细表
                //2.更新派工单明细表、派工单表、生产订单分批、生产订单
                handleElbowClassPlan(elbowReportDto, false);
                //3.工序物料消耗表
                //4.更新在制品表
                handleXbk(elbowReportDto, false);
            }
        });
    }

    @Override
    public JSONObject scadaReport(ElbowReportScada elbowReportScada) {
        JSONObject jo = new JSONObject();
        jo.put("code", 200);
        jo.put("message", "弯管计划报工成功");
        try {
            syncTransaction(new CallBack() {
                @Override
                public void execute() {
                    checkParam(elbowReportScada);
                    ElbowReportDto elbowReportDto = new ElbowReportDto();
                    extractedToElbowReportDto(elbowReportDto, elbowReportScada);
                    if (StringUtils.isEmpty(elbowReportDto.getElbowClassPlanId())) {
                        throw new RuntimeException("elbowClassPlanId参数错误!");
                    }
                    checkScadaElbowReportDto(elbowReportDto);
                    //1.更新报工记录表、报工记录明细表
                    //2.更新派工单明细表、派工单表、生产订单分批、生产订单
                    handleElbowClassPlan(elbowReportDto, true);
                }
            });
        } catch (Exception e) {
            jo.put("code", 500);
            jo.put("message", e.getMessage());
        }
        jo.put("data", null);
        return jo;
    }

    private void extractedToElbowReportDto(ElbowReportDto elbowReportDto, ElbowReportScada elbowReportScada) {
        String plan_id = elbowReportScada.getPlan_id();
        elbowReportDto.setElbowClassPlanId(plan_id);
        elbowReportDto.setMomNos(elbowReportScada.getMomNos());
        elbowReportDto.setMomSpellingId(elbowReportScada.getMomSpellingId());
        elbowReportDto.setReportNum(elbowReportScada.getNum());
        Integer num = elbowReportScada.getNum() * 100;
        List<ReportWorker> reportWorkers = new ArrayList<>();
        List<String> peportingworkerid = elbowReportScada.getPeportingworkerid().stream().distinct().collect(Collectors.toList());
        int size = peportingworkerid.size();
        int c = num / size;
        int d = num % size;
        for (int i = 0; i < peportingworkerid.size(); i++) {
            ReportWorker reportWorker = new ReportWorker();
            reportWorker.setReportWorkerId(peportingworkerid.get(i));
            reportWorker.setReportNum(new BigDecimal(String.valueOf(d > 0 && i == 0 ? c + d : c)).divide(new BigDecimal("100")).setScale(2, RoundingMode.HALF_DOWN));
            reportWorkers.add(reportWorker);
        }
        elbowReportDto.setReportWorkers(reportWorkers);
    }

    private void checkParam(ElbowReportScada elbowReportScada) {
        String plan_id = elbowReportScada.getPlan_id();
        Integer num = elbowReportScada.getNum();
        List<String> peportingworkerid = elbowReportScada.getPeportingworkerid();
        if (StringUtils.isEmpty(plan_id)) {
            throw new RuntimeException("参数plan_id为空.");
        }

        if (Objects.isNull(num) || num.intValue() < 1) {
            throw new RuntimeException("参数num[" + num + "]异常.");
        }
        if (CollectionUtils.isEmpty(peportingworkerid)) {
            throw new RuntimeException("参数peportingworkerid异常.");
        }
    }

    @Override
    public void nonePlanReport(ElbowReportDto elbowReportDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                doNonePlanReport(elbowReportDto);
            }
        });
    }

    public void doNonePlanReport(ElbowReportDto elbowReportDto) {
        Set<String> doIds = new HashSet<>();
        String elbowClassPlanId = elbowReportDto.getElbowClassPlanId();
        if (StringUtils.isNotEmpty(elbowClassPlanId)) {
            throw new RuntimeException("当前为无计划报工,请勿传弯管计划ID");
        }
        checkElbowReportDto(elbowReportDto);
        List<String> xbkIds = elbowReportDto.getXbkIds();
        String classesId = "";
        String lineId = "";
        String teamId = "";
        LineEdgeLibrary library = null;

        List<ElbowSamplingDto> elbowSamplingDtos = new ArrayList<>();
        List<ElbowSamplingDto> reqElbowSamplingDtos = new ArrayList<>();
        Map<String, Integer> lineEdgeLibraryIntegerMap = new HashMap<>();
        for (String xbkId : xbkIds) {
            Integer qty = 1;
            library = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
            });
            String momJobNumber = library.getMomJobNumber();
            String momPartDrawingNumber = library.getMomPartDrawingNumber();
            String momComponentDrawingNo = library.getMomComponentDrawingNo();
            DispatchDetail wgDispatchDetail = getWgDispatchDetail(momJobNumber, momComponentDrawingNo, momPartDrawingNumber, qty);
            //共用段
            String componentOrderId = "";
            String dispatchOrderDetailId = "";
            String dispatchOrderId = wgDispatchDetail.getDispatchOrderId();
            if ("0".equals(library.getMomMaterialForm())) {
                String key = momJobNumber + ";" + momComponentDrawingNo + ";" + momPartDrawingNumber;
                if (lineEdgeLibraryIntegerMap.containsKey(key)) {
                    lineEdgeLibraryIntegerMap.put(key, lineEdgeLibraryIntegerMap.get(key) + 1);
                } else {
                    lineEdgeLibraryIntegerMap.put(key, 1);
                }
                updateDispatchOrderForTeamPlan(qty, wgDispatchDetail);
                buildWgDispatchOrderDetail(lineId, new Date(), new Date(), 1, teamId, wgDispatchDetail);
                dispatchOrderDetailId = save(wgDispatchDetail, NameSpaceEnum.dispatchOrderDetail);
                DispatchOrder dispatchOrder = updateDispatchOrderForReport(qty, dispatchOrderId);
                String batchComponentOrderId = dispatchOrder.getBatchComponentOrderId();
                ComponentBatchOrder componentBatchOrder = updateComponentBatchOrderForReport(qty, batchComponentOrderId);
                componentOrderId = componentBatchOrder.getComponentOrderId();
                updateComponentOrderForReport(qty, componentOrderId);
                updateDispatchOrderDetailForReport(qty, dispatchOrderDetailId);
                doIds.add(dispatchOrderId);
            } else {
                DispatchOrder dispatchOrder = getDispatchOrder(dispatchOrderId);
                ComponentBatchOrder componentBatchOrder = getComponentBatchOrder(dispatchOrder.getBatchComponentOrderId());
                componentOrderId = componentBatchOrder.getComponentOrderId();
            }
            String reportRecordId = reportRecord(qty, classesId, lineId, dispatchOrderDetailId, dispatchOrderId, componentOrderId, xbkId);
            List<ReportWorker> reportWorkers = elbowReportDto.getReportWorkers();
            reportRecordDetail(reportRecordId, reportWorkers);
            elbowSamplingDtos.add(new ElbowSamplingDto(1, dispatchOrderId, Arrays.asList(xbkId), "", ""));
        }
        if (!lineEdgeLibraryIntegerMap.isEmpty()) {
            lineEdgeLibraryIntegerMap.forEach((k, v) -> {
                String[] jnAndPdnAndCdn = k.split(";");
                ElbowClassPlanDto elbowClassPlanDto = new ElbowClassPlanDto();
                elbowClassPlanDto.setJobNumber(jnAndPdnAndCdn[0]);
                elbowClassPlanDto.setPartsDrawingNumber(jnAndPdnAndCdn[1]);
                elbowClassPlanDto.setComponentDrawingNumber(jnAndPdnAndCdn[2]);
                elbowClassPlanDto.setQty(v);
                updatePf(elbowClassPlanDto);
            });
        }

        qcTaskUpdate(doIds, Arrays.asList(QcTaskType.SELF.status, QcTaskType.FIRST.status, QcTaskType.NORMAL.status, QcTaskType.MUTUAL.status));
        handleXbk(elbowReportDto, true);

        Map<String, List<ElbowSamplingDto>> dispatchOrderIdGroup = elbowSamplingDtos.stream().collect(Collectors.groupingBy(ElbowSamplingDto::getDispatchOrderId));
        for (String s : dispatchOrderIdGroup.keySet()) {
            List<ElbowSamplingDto> esds = dispatchOrderIdGroup.get(s);
            reqElbowSamplingDtos.add(new ElbowSamplingDto(1, s, esds.stream().flatMap(x -> x.getXbkId().stream()).distinct().collect(Collectors.toList()), "", ""));
        }
        requestElbowSampling(reqElbowSamplingDtos);
    }

    public void qcTaskUpdate(Set<String> qcTaskDispatchId, List<String> qcTaskTypes) {
        if (!qcTaskDispatchId.isEmpty()) {
            String userId = CAFContext.current.getUserId();
            String userName = getUserNamesByIds(Arrays.asList(userId));
            String updateQcTaskStatusBql = "update WeldQcTask.WeldQcTask set declaranter = '" + userName + "', declaranterId  = '" + userId + "', declarantTime = sysdate, dispatchWorker = '" + userName + "', dispatchWorkerId = '" + userId + "', dispatchTime = sysdate, TASKSTATUS = '2' where DISPATCHORDERID in (@doIds) and QCTASKTYPE in (@qcTaskTypes) and TASKSTATUS = '11'";
            int updateQcTaskStatusCount = bqlExecute(updateQcTaskStatusBql, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("doIds", "qcTaskTypes"), Arrays.asList(qcTaskDispatchId, qcTaskTypes));
            logger.error("更新质检任务数量：" + updateQcTaskStatusCount);
        }
    }

    public String getUserNamesByIds(List<String> userIds) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.GspUser.getNameSpace());
        List<IEntityData> iEntityDataList = lcp.query(getEntityFilterIn("ID", userIds));
        BaseConverter<User> userBaseConverter = new BaseConverter<User>() {
        };
        List<User> users = userBaseConverter.convertList(iEntityDataList);
        return users.isEmpty() ? "" : users.stream().map(User::getName).distinct().collect(Collectors.joining(","));
    }

    private ElbowClassPlanDto buildElbowClassPlanDto(LineEdgeLibrary library, int reportNum) {
        ElbowClassPlanDto elbowClassPlanDto = new ElbowClassPlanDto();
        elbowClassPlanDto.setJobNumber(library.getMomJobNumber());
        elbowClassPlanDto.setPartsDrawingNumber(library.getMomComponentDrawingNo());
        elbowClassPlanDto.setComponentDrawingNumber(library.getMomPartDrawingNumber());
        elbowClassPlanDto.setQty(reportNum);
        return elbowClassPlanDto;
    }

    @Override
    public List<ReportRecordVo2> reportRecord(String elbowClassPlanId) {
        return beginBefSession(new CallBackReturn<List<ReportRecordVo2>>() {
            @Override
            public List<ReportRecordVo2> execute() {
                List<ReportRecordVo2> result = new ArrayList<>();
                checkExistById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan);
                ElbowClassPlan elbowClassPlan = getById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan, new BaseConverter<ElbowClassPlan>() {
                });
                String dispatchOrderId = elbowClassPlan.getDispatchOrderId();
                String dispatchOrderDetailId = elbowClassPlan.getDispatchOrderDetailId();
                String sql = "select do.BATCHNO batchNo,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,rr.MOMENDTIME reportDate,rrd.MOMCOMPLETEDQUANTNO reportQty,u.NAME_CHS userName from DGMOMPTDISPATCHORDER do, DGMOMPTDISPATCHORDERDETAIL dod,DGMOMPTDGMOMGLSCZXBZBG rr,DGMOMPTDGMOMHQYBZBGDMX rrd,GSPUSER u where do.id = dod.DISPATCHORDERID and dod.ID = rr.MOMDISPATCHORDERDETAIL and do.id = rr.MOMDISPATCHORDER and rr.id = rrd.PARENTID and rrd.MOMEMPLOYEEID = u.ID";
                sql += " and do.id = '" + dispatchOrderId + "'";
                sql += " and dod.id = '" + dispatchOrderDetailId + "'";
                List<ReportRecordVo> reportRecordVos = sqlQuery(sql, new BaseConvertToList<ReportRecordVo>() {
                });

                Map<String, List<ReportRecordVo>> batchNoMap = reportRecordVos.stream().collect(Collectors.groupingBy(r -> r.getBatchNo() + "," + DateFormatUtils.format(r.getReportDate(), "yyyy-MM-dd HH:mm:ss")));
                batchNoMap.forEach((k, v) -> {
                    String[] split = k.split(",");
                    ReportRecordVo2 build = new ReportRecordVo2();
                    build.setBatchNo(split[0]);
                    build.setReportDate(split[1]);
                    build.setReportQty((int) v.stream().mapToDouble(r -> new BigDecimal(r.getReportQty()).doubleValue()).sum());
                    Map<String, List<ReportRecordVo>> collect = v.stream().collect(Collectors.groupingBy(x -> StringUtils.isEmpty(x.getUserName()) ? "" : x.getUserName()));
                    Map<String, String> map = toUserReportNumMap(collect);
                    build.setDetail(getDetail(map));
                    result.add(build);
                });
                return result;
            }
        });
    }

    private Map<String, String> toUserReportNumMap(Map<String, List<ReportRecordVo>> collect) {
        Map<String, String> m = new HashMap<>();
        collect.forEach((k, v) -> {
            m.put(k, v.get(0).getReportQty());
        });
        return m;
    }

    private String getDetail(Map<String, String> map) {
        List<String> r = new ArrayList<>();
        map.forEach((k, v) -> {
            r.add(k + ":" + v);
        });
        return r.stream().collect(Collectors.joining(" ; "));
    }

    public void handleXbk(ElbowReportDto elbowReportDto, boolean nonePlan) {
        List<String> xbkIds = elbowReportDto.getXbkIds();
        List<String> sourceMaterialForms = nonePlan ? Arrays.asList("0", "7") : Arrays.asList("0");
        updateAndSaveXbk(xbkIds, sourceMaterialForms, elbowReportDto.getReportWorkers());
    }

    public void updateAndSaveXbk(List<String> xbkIds, List<String> sourceMaterialForms, List<ReportWorker> reportWorkers) {
        for (String xbkId : xbkIds) {
            checkExistById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
            LineEdgeLibrary lineEdgeLibrary = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
            });
            if (!"0".equals(lineEdgeLibrary.getMomMaterialState())) {
                throw new RuntimeException("通过id[" + xbkId + "],查询出该库存已使用!");
            }
            Integer momNumber = lineEdgeLibrary.getMomNumber();
            if (momNumber == null || momNumber.intValue() != 1) {
                throw new RuntimeException("通过id[" + xbkId + "],查询出该库存数量[" + momNumber + "]异常!");
            }
            String momMaterialForm = lineEdgeLibrary.getMomMaterialForm();
            if (!sourceMaterialForms.contains(momMaterialForm)) {
                throw new RuntimeException("通过id[" + xbkId + "],查询出该库存类别不匹配!");
            }
            /*lineEdgeLibrary.setMomMaterialState("2");
            lineEdgeLibrary.setMomNumber(0);
            lineEdgeLibrary.setMomMaterialType(lineEdgeLibrary.getMomMaterialType());
            save(lineEdgeLibrary, NameSpaceEnum.DGMOMGLLJEJKGLXBK);*/

           /* LineEdgeLibrary lineEdgeLibraryWg = new LineEdgeLibrary();
            BeanUtils.copyProperties(lineEdgeLibrary, lineEdgeLibraryWg);*/
//            lineEdgeLibrary.setMomMaterialState("0");
//            lineEdgeLibrary.setMomNumber(1);
//            lineEdgeLibraryWg.setId(null);
            lineEdgeLibrary.setMomElbowWorker(reportWorkers.stream().map(ReportWorker::getReportWorkerId).collect(Collectors.joining(",")));
            lineEdgeLibrary.setMomElbowWorkTime(new Date());
            // 0-> 1 ; 7-> 8
            lineEdgeLibrary.setMomMaterialForm("0".equals(momMaterialForm) ? "1" : "7".equals(momMaterialForm) ? "8" : "1");
            save(lineEdgeLibrary, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
        }
    }

    private void checkElbowReportDto(ElbowReportDto elbowReportDto) {
        if (CollectionUtils.isEmpty(elbowReportDto.getReportWorkers()) || CollectionUtils.isEmpty(elbowReportDto.getXbkIds())) {
            throw new RuntimeException("参数错误,请先选条码!");
        }
        List<ReportWorker> reportWorkers = elbowReportDto.getReportWorkers();
        if (reportWorkers.stream().anyMatch(reportWorker -> reportWorker.getReportNum() == null || reportWorker.getReportNum().compareTo(BigDecimal.ZERO) <= 0 || StringUtils.isEmpty(reportWorker.getReportWorkerId()))) {
            throw new RuntimeException("参数错误,请选择报工人!");
        }
    }

    private void checkScadaElbowReportDto(ElbowReportDto elbowReportDto) {
        if (CollectionUtils.isEmpty(elbowReportDto.getReportWorkers())) {
            throw new RuntimeException("参数错误,缺少报工人参数!");
        }
        List<ReportWorker> reportWorkers = elbowReportDto.getReportWorkers();
        if (reportWorkers.stream().anyMatch(reportWorker -> reportWorker.getReportNum() == null || reportWorker.getReportNum().compareTo(BigDecimal.ZERO) <= 0 || StringUtils.isEmpty(reportWorker.getReportWorkerId()))) {
            throw new RuntimeException("参数错误,报工人、报工量异常!");
        }
    }

    public void handleElbowClassPlan(ElbowReportDto elbowReportDto, boolean scada) {
        Set<String> doIds = new HashSet<>();
        String elbowClassPlanId = elbowReportDto.getElbowClassPlanId();
        List<String> xbkIds = elbowReportDto.getXbkIds();
        int reportNum = 0;
        if (scada) {
            Integer scadaReportNum = elbowReportDto.getReportNum();
            reportNum = scadaReportNum == null || scadaReportNum < 1 ? 1 : scadaReportNum;
        } else {
            reportNum = xbkIds.size();
        }

        checkExistById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan);
        ElbowClassPlan elbowClassPlan = getById(elbowClassPlanId, NameSpaceEnum.ElbowClassPlan, new BaseConverter<ElbowClassPlan>() {
        });
        if ("2".equals(elbowClassPlan.getProductionStatus())) {
            throw new RuntimeException("通过id[" + elbowClassPlanId + "],查询出该弯管计划已完工.");
        }
        elbowClassPlan.setMomNos(elbowReportDto.getMomNos());
        elbowClassPlan.setMomSpellingId(elbowReportDto.getMomSpellingId());
        elbowClassPlan.setFinishQty((elbowClassPlan.getFinishQty() == null || elbowClassPlan.getFinishQty() == 0) ? reportNum : elbowClassPlan.getFinishQty() + reportNum);
        elbowClassPlan.setProductionStatus(elbowClassPlan.getFinishQty().intValue() == elbowClassPlan.getQty().intValue() ? "2" : "1");
        save(elbowClassPlan, NameSpaceEnum.ElbowClassPlan);
        String classesId = elbowClassPlan.getClassesId();
        String lineId = elbowClassPlan.getLineId();
        String dispatchOrderDetailId = elbowClassPlan.getDispatchOrderDetailId();
        String planMode = elbowClassPlan.getPlanMode();
        boolean wholeCircle = "1".equals(planMode);
        String dispatchOrderId = elbowClassPlan.getDispatchOrderId();
        String componentOrderId = "";
        if (wholeCircle) {
            dispatchOrderId = elbowClassPlan.getDispatchOrderId();
            DispatchOrder dispatchOrder = updateDispatchOrderForReport(reportNum, dispatchOrderId);
            String batchComponentOrderId = dispatchOrder.getBatchComponentOrderId();
            ComponentBatchOrder componentBatchOrder = updateComponentBatchOrderForReport(reportNum, batchComponentOrderId);
            componentOrderId = componentBatchOrder.getComponentOrderId();
            updateComponentOrderForReport(reportNum, componentOrderId);
        }
        updateDispatchOrderDetailForReport(reportNum, dispatchOrderDetailId);
        String reportRecordId = reportRecord(reportNum, classesId, lineId, dispatchOrderDetailId, dispatchOrderId, componentOrderId, scada ? "" : xbkIds.get(0));
        List<ReportWorker> reportWorkers = elbowReportDto.getReportWorkers();
        reportRecordDetail(reportRecordId, reportWorkers);
        if (scada) {
            dispatchOrderId = elbowClassPlan.getDispatchOrderId();
            if (StringUtils.isBlank(dispatchOrderId)) {
                logger.error("scada报工,查询出弯管计划派工单id为空,弯管计划id:{}",elbowClassPlanId);
                String jobNumber = elbowClassPlan.getJobNumber();
                String partsDrawingNumber = elbowClassPlan.getPartsDrawingNumber();
                String sqlOnlyDispatcherOrderId = "select do.id from DGMOMPTDISPATCHORDER do where do.JOBNUMBER = '"+ jobNumber +"' and do.PARTSDRAWINGNUMBER = '"+ partsDrawingNumber +"' and do.PROCESSNO = '"+ PROCESS_NO +"' and ROWNUM = 1";
                Object o = sqlQuery(sqlOnlyDispatcherOrderId);
                if (Objects.isNull(o)) {
                    logger.error("scada报工,通过工号:{},部件图号:{},工序:{},查询出派工单id为空.",jobNumber,partsDrawingNumber,PROCESS_NO);
                } else {
                    dispatchOrderId = (String) o;
                }
            }
        }
        ElbowSamplingDto elbowSamplingDto = new ElbowSamplingDto(scada ? 2 : 1, dispatchOrderId, xbkIds, getSpellingIdIfEmpty(elbowClassPlan), elbowClassPlan.getMomNos());
        if (wholeCircle) {
            doIds.add(dispatchOrderId);
            qcTaskUpdate(doIds, Arrays.asList(QcTaskType.SELF.status, QcTaskType.FIRST.status, QcTaskType.NORMAL.status, QcTaskType.MUTUAL.status));
        }
        requestElbowSampling(Arrays.asList(elbowSamplingDto));
    }

    public String getSpellingIdIfEmpty(ElbowClassPlan elbowClassPlan) {
        String momSpellingId = elbowClassPlan.getMomSpellingId();
        if (StringUtils.isBlank(momSpellingId)) {
            String sql = "select pf.id from DGMOMPTELBOWCLASSPLAN ep,DGMOMPTDGMOMGLLXWLGLLJPFB pf where ep.id = '" + elbowClassPlan.getId() + "' and ep.JOBNUMBER = pf.MOMJOBNUMBER and ep.PARTSDRAWINGNUMBER = pf.MOMPARTDRAWINGNO and ep.COMPONENTDRAWINGNUMBER = pf.MOMCOMPONENTDRAWINGNO and ROWNUM = 1";
            Object o = sqlQuery(sql);
            return o.toString();

        }
        return momSpellingId;
    }

    public void requestElbowSampling(List<ElbowSamplingDto> elbowSamplingDtos) {
        if (!CollectionUtils.isEmpty(elbowSamplingDtos)) {
            ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            String serverRealIp = getServerRealIp();
            CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                try {
                    for (ElbowSamplingDto elbowSamplingDto : elbowSamplingDtos) {
                        if (elbowSamplingDto != null) {
                            doRequestElbowSampling(elbowSamplingDto, requestAttributes, serverRealIp.equals("192.168.132.31") ? "10.81.132.33" : serverRealIp);
                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                return true;
            }).whenComplete((v, e) -> {
                if (e == null) {
                    logger.info(v.toString());
                } else {
                    logger.error("弯管检查-创建异常: " + e.getMessage());
                }
            });
        }
    }

    public String getServerRealIp() {
        HikariDataSource hikariDataSource = SpringBeanUtils.getBean(HikariDataSource.class);
        String jdbcUrl = hikariDataSource.getJdbcUrl();
        String realIp = jdbcUrl.substring(jdbcUrl.indexOf("//") + 2, jdbcUrl.lastIndexOf(":"));
        return realIp;
    }

    public void doRequestElbowSampling(ElbowSamplingDto elbowSamplingDto, ServletRequestAttributes requestAttributes, String serverRealIp) {
        HttpServletRequest request = requestAttributes.getRequest();
        String baseUrl = "http://" + serverRealIp + ":5200/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/create";
        String cookies = request.getHeader("Cookie");
        Map<String, String> headers = new HashMap<>();
        headers.put("Cookie", cookies);
        HttpClientUtils.post(baseUrl, headers, elbowSamplingDto);
    }

    public void reportRecordDetail(String reportRecordId, List<ReportWorker> reportWorkers) {
        for (ReportWorker reportWorker : reportWorkers) {
            BigDecimal workerReportNum = reportWorker.getReportNum();
            String teamId = reportWorker.getTeamId();
            String reportWorkerId = reportWorker.getReportWorkerId();
            String insertReportRecordDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id, momcompletedquantno, momteamgroup, parentid, momemployeeid) values ('" + UUID.randomUUID() + "','" + workerReportNum.toString() + "','" + teamId + "','" + reportRecordId + "','" + reportWorkerId + "')";
            sqlExecute(insertReportRecordDetailSql);
        }
    }

    public String reportRecord(int reportNum, String classesId, String lineId, String dispatchOrderDetailId
            , String dispatchOrderId, String componentOrderId, String xbkId) {
        LineEdgeLibrary lineEdgeLibrary = null;
        if (!StringUtils.isEmpty(xbkId)) {
            checkExistById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
            lineEdgeLibrary = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
            });
        }
        ReportRecord reportRecord = new ReportRecord();
        reportRecord.setMomClassesId(classesId);
        reportRecord.setMomCompletedQuantNo(String.valueOf(reportNum));
        reportRecord.setMomDispatchOrder(dispatchOrderId);
        reportRecord.setMomDispatchOrderDetail(dispatchOrderDetailId);
        reportRecord.setMomComponentOrderId(componentOrderId);
        reportRecord.setMomEndTime(new Date());
        reportRecord.setMomProductionLine(lineId);
        reportRecord.setMomTailCode(lineEdgeLibrary == null ? "" : lineEdgeLibrary.getMomTubeCoilTailCode());
        reportRecord.setMomHeaderCode(lineEdgeLibrary == null ? "" : lineEdgeLibrary.getMomTubeCoilTopCode());
        String reportRecordId = save(reportRecord, NameSpaceEnum.DGMOMGLHQYSYMSCZXBZBG);
        return reportRecordId;
    }

    public void updateDispatchOrderDetailForReport(int reportNum, String dispatchOrderDetailId) {
        checkExistById(dispatchOrderDetailId, NameSpaceEnum.dispatchOrderDetail);
        DispatchDetail dispatchDetail = getById(dispatchOrderDetailId, NameSpaceEnum.dispatchOrderDetail, new BaseConverter<DispatchDetail>() {
        });
        if (FINISH_STATUS.equals(dispatchDetail.getReportStatus())) {
            throw new RuntimeException("通过id[" + dispatchOrderDetailId + "],查询出该派工单详情已完工.");
        }
        dispatchDetail.setReportQty(dispatchDetail.getReportQty() == null ? new BigDecimal(reportNum) : new BigDecimal(dispatchDetail.getReportQty().intValue() + reportNum));
        dispatchDetail.setReportStatus(dispatchDetail.getReportQty().intValue() == dispatchDetail.getDispatchNumber().intValue() ? "2" : "1");
        save(dispatchDetail, NameSpaceEnum.dispatchOrderDetail);
    }

    public void updateComponentOrderForReport(int reportNum, String componentOrderId) {
        checkExistById(componentOrderId, NameSpaceEnum.componentOrder);
        ComponentOrder componentOrder = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
        });
        if (FINISH_STATUS.equals(componentOrder.getOrderStatus())) {
            throw new RuntimeException("通过id[" + componentOrderId + "],查询出该零件订单已完工.");
        }
        componentOrder.setFinishQty(componentOrder.getFinishQty() == null ? reportNum : componentOrder.getFinishQty() + reportNum);
        componentOrder.setOrderStatus(componentOrder.getQty().intValue() == componentOrder.getFinishQty().intValue() ? "2" : "1");
        save(componentOrder, NameSpaceEnum.componentOrder);
    }

    public ComponentBatchOrder updateComponentBatchOrderForReport(int reportNum, String batchComponentOrderId) {
        ComponentBatchOrder componentBatchOrder = getComponentBatchOrder(batchComponentOrderId);
        if (FINISH_STATUS.equals(componentBatchOrder.getOrderStatus())) {
            throw new RuntimeException("通过id[" + batchComponentOrderId + "],查询出该分批订单已完工.");
        }
        componentBatchOrder.setFinishQty(componentBatchOrder.getFinishQty() == 0 ? reportNum : componentBatchOrder.getFinishQty() + reportNum);
        componentBatchOrder.setOrderStatus(componentBatchOrder.getQty().intValue() == componentBatchOrder.getFinishQty().intValue() ? "2" : "1");
        save(componentBatchOrder, NameSpaceEnum.componentBatchOrder);
        return componentBatchOrder;
    }

    public ComponentBatchOrder getComponentBatchOrder(String batchComponentOrderId) {
        checkExistById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder);
        ComponentBatchOrder componentBatchOrder = getById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder, new BaseConverter<ComponentBatchOrder>() {
        });
        return componentBatchOrder;
    }

    public DispatchOrder updateDispatchOrderForReport(int reportNum, String dispatchOrderId) {
        DispatchOrder dispatchOrder = getDispatchOrder(dispatchOrderId);
        if (FINISH_STATUS.equals(dispatchOrder.getPlanStatus())) {
            throw new RuntimeException("通过id[" + dispatchOrderId + "],查询出该派工单已完工.");
        }

        dispatchOrder.setFinishedNum(dispatchOrder.getFinishedNum() == null ? new BigDecimal(reportNum) : dispatchOrder.getFinishedNum().add(new BigDecimal(reportNum)).setScale(2, BigDecimal.ROUND_HALF_DOWN));
        dispatchOrder.setProductionStatus(dispatchOrder.getFinishedNum().intValue() == dispatchOrder.getQty() ? "2" : "1");
        save(dispatchOrder, NameSpaceEnum.dispatchOrder);
        return dispatchOrder;
    }

    public DispatchOrder getDispatchOrder(String dispatchOrderId) {
        checkExistById(dispatchOrderId, NameSpaceEnum.dispatchOrder);
        DispatchOrder dispatchOrder = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>() {
        });
        return dispatchOrder;
    }

    public void revokeDispatchDetail(ElbowClassPlan elbowClassPlan) {
        String jobNumber = elbowClassPlan.getJobNumber();
        String partsDrawingNumber = elbowClassPlan.getPartsDrawingNumber();
        String componentDrawingNumber = elbowClassPlan.getComponentDrawingNumber();
        int qty = elbowClassPlan.getQty();
        int finishQty = elbowClassPlan.getFinishQty() == null ? 0 : elbowClassPlan.getFinishQty();
        int revokeNum = qty - finishQty;

        List<DispatchDetail> dispatchDetails = bqlQuery(revokeDispatchDetailBql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder, NameSpaceEnum.dispatchOrderDetail), new BaseConvertToList<DispatchDetail>() {
        }, Arrays.asList("jobNumber", "partsDrawingNumber", "componentDrawingNumber", "processNo"), Arrays.asList(jobNumber, partsDrawingNumber, componentDrawingNumber, PROCESS_NO));
        if (dispatchDetails.isEmpty()) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],查询不到派工单明细数据.");
        }

        DispatchDetail dispatchDetail = dispatchDetails.get(0);
        int dispatchNumber = dispatchDetail.getDispatchNumber() == null ? 0 : dispatchDetail.getDispatchNumber();
        int reportQty = dispatchDetail.getReportQty() == null ? 0 : dispatchDetail.getReportQty().intValue();
        if (revokeNum > (dispatchNumber - reportQty)) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],查询到派工单明细可撤回量[" + (dispatchNumber - reportQty) + "]小于本次撤回量[" + revokeNum + "],派工单明细ID[" + dispatchDetail.getId() + "].");
        }
        dispatchDetail.setDispatchNumber(dispatchNumber - revokeNum);
        dispatchDetail.setReportStatus(dispatchDetail.getDispatchNumber().intValue() > reportQty ? "1" : "2");
        save(dispatchDetail, NameSpaceEnum.dispatchOrderDetail);
    }

    public void saveDispatchDetail(ElbowClassPlanDto elbowClassPlanDto, ElbowClassPlan elbowClassPlan) {
        // 生成派工单明细 分批->派工单(弯管S20231101003)->派工单明细
        String lineId = elbowClassPlanDto.getLineId();
        Date planBeginDate = elbowClassPlanDto.getPlanBeginDate();
        Date planEndDate = elbowClassPlanDto.getPlanEndDate();
        String jobNumber = elbowClassPlanDto.getJobNumber();
        String partsDrawingNumber = elbowClassPlanDto.getPartsDrawingNumber();
        String componentDrawingNumber = elbowClassPlanDto.getComponentDrawingNumber();
        Integer qty = elbowClassPlanDto.getQty();
        String teamId = elbowClassPlan.getTeamId();

        DispatchDetail dispatchDetail = getWgDispatchDetail(jobNumber, partsDrawingNumber, componentDrawingNumber, qty);
        updateDispatchOrderForTeamPlan(qty, dispatchDetail);

        buildWgDispatchOrderDetail(lineId, planBeginDate, planEndDate, qty, teamId, dispatchDetail);
        String dispatchOrderDetailId = save(dispatchDetail, NameSpaceEnum.dispatchOrderDetail);

        elbowClassPlan.setDispatchOrderId(dispatchDetail.getDispatchOrderId());
        elbowClassPlan.setDispatchOrderDetailId(dispatchOrderDetailId);
    }

    private void buildWgDispatchOrderDetail(String lineId, Date planBeginDate, Date planEndDate, Integer qty, String teamId, DispatchDetail dispatchDetail) {
        String userId = CAFContext.current.getUserId();
        dispatchDetail.setDispatchWorkerId(userId);
        dispatchDetail.setPlanDate(planBeginDate);
        dispatchDetail.setPlanEndDate(planEndDate);
        dispatchDetail.setProductionLineId(lineId);
        dispatchDetail.setTeamId(teamId);
        dispatchDetail.setDispatchNumber(qty);
    }

    public DispatchDetail getWgDispatchDetail(String jobNumber, String partsDrawingNumber, String componentDrawingNumber, Integer qty) {
        List<DispatchDetail> dispatchDetails = bqlQuery(dispatchDetailBql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder), new BaseConvertToList<DispatchDetail>() {
        }, Arrays.asList("jobNumber", "partsDrawingNumber", "componentDrawingNumber", "processNo"), Arrays.asList(jobNumber, partsDrawingNumber, componentDrawingNumber, PROCESS_NO));
        if (dispatchDetails.isEmpty()) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],超出弯管计划量,无法报工.");
        }

        DispatchDetail dispatchDetail = dispatchDetails.get(0);
        int dispatchNumber = dispatchDetail.getDispatchNumber() == null ? 0 : dispatchDetail.getDispatchNumber();
        if (qty.intValue() > dispatchNumber) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],查询到派工单qty[" + dispatchNumber + "]小于当前排产量[" + qty + "],派工单ID[" + dispatchDetail.getDispatchOrderId() + "].");
        }
        return dispatchDetail;
    }

    public void updateDispatchOrderForTeamPlan(Integer qty, DispatchDetail dispatchDetail) {
        String dispatchOrderId = dispatchDetail.getDispatchOrderId();
        DispatchOrder dispatchorder = getById(dispatchDetail.getDispatchOrderId(), NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>() {
        });
        dispatchorder.setTeamPlanFinishQty(qty.intValue() + (dispatchorder.getTeamPlanFinishQty() == null ? 0 : dispatchorder.getTeamPlanFinishQty()));
        if (dispatchorder.getQty().intValue() < dispatchorder.getTeamPlanFinishQty().intValue()) {
            throw new RuntimeException("通过派工单id[" + dispatchOrderId + "],查询出该派工单qty总数量[" + dispatchorder.getQty() + "]小于班计划数量[" + dispatchorder.getTeamPlanFinishQty().intValue() + "].");
        }
        dispatchorder.setPlanStatus(dispatchorder.getQty().intValue() == dispatchorder.getTeamPlanFinishQty().intValue() ? "2" : "1");
        save(dispatchorder, NameSpaceEnum.dispatchOrder);
    }

    public void updatePf(ElbowClassPlanDto elbowClassPlanDto) {
        String jobNumber = elbowClassPlanDto.getJobNumber();
        String partsDrawingNumber = elbowClassPlanDto.getPartsDrawingNumber();
        String componentDrawingNumber = elbowClassPlanDto.getComponentDrawingNumber();
        Integer qty = elbowClassPlanDto.getQty();

        //更新拼法主表 排料数量
        List<Pf> pfs = bqlQuery(pfBql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.MOMGLLJWLGLPLJLB, NameSpaceEnum.DGMOMGLLXWLGLLJPFB), new BaseConvertToList<Pf>() {
        }, Arrays.asList("jobNumber", "partsDrawingNumber", "componentDrawingNumber"), Arrays.asList(jobNumber, partsDrawingNumber, componentDrawingNumber));
        if (pfs.isEmpty()) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],sql[" + pfBql + "],查询不到还未排产的拼法数据.");
        }

        int count = qty.intValue();
        for (Pf pf : pfs) {
            Integer momRootNumber = pf.getMomRootNumber();
            Integer momScheduledProduction = pf.getMomScheduledProduction();
            int residue = momRootNumber - (momScheduledProduction == null ? 0 : momScheduledProduction);
            int sp = count > residue ? residue : count;
            pf.setMomScheduledProduction((momScheduledProduction == null ? 0 : momScheduledProduction) + sp);
            save(pf, NameSpaceEnum.DGMOMGLLXWLGLLJPFB);
            count -= residue;
            if (count <= 0) {
                break;
            }
        }
        if (count > 0) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],提交排产量[" + qty + "]超出查询出的拼法待排出量.");
        }
    }

    public void revokePf(ElbowClassPlan elbowClassPlan) {
        int qty = elbowClassPlan.getQty();
        int finishQty = elbowClassPlan.getFinishQty() == null ? 0 : elbowClassPlan.getFinishQty();
        int revokeNum = qty - finishQty;

        String jobNumber = elbowClassPlan.getJobNumber();
        String partsDrawingNumber = elbowClassPlan.getPartsDrawingNumber();
        String componentDrawingNumber = elbowClassPlan.getComponentDrawingNumber();
        //更新拼法主表 排料数量
        List<Pf> pfs = bqlQuery(pfRevokeBql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.MOMGLLJWLGLPLJLB, NameSpaceEnum.DGMOMGLLXWLGLLJPFB), new BaseConvertToList<Pf>() {
        }, Arrays.asList("jobNumber", "partsDrawingNumber", "componentDrawingNumber"), Arrays.asList(jobNumber, partsDrawingNumber, componentDrawingNumber));
        if (pfs.isEmpty()) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],查询不到还未排产的拼法数据.");
        }
        int count = revokeNum;
        for (Pf pf : pfs) {
            int momScheduledProduction = pf.getMomScheduledProduction() == null ? 0 : pf.getMomScheduledProduction();
            int realRevokeNum = count > momScheduledProduction ? momScheduledProduction : count;
            pf.setMomScheduledProduction(momScheduledProduction - realRevokeNum);
            save(pf, NameSpaceEnum.DGMOMGLLXWLGLLJPFB);
            count -= realRevokeNum;
            if (count > 0) {
                continue;
            }
        }
        if (count > 0) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawingNumber + "],查询出的数据,撤回数量[" + revokeNum + "]超出已排产量.");
        }
    }

    public void saveElbowClassPlan(ElbowClassPlan elbowClassPlan, ElbowClassPlanDto elbowClassPlanDto, Line line) {
        String lineId = elbowClassPlanDto.getLineId();
        String jobNumber = elbowClassPlanDto.getJobNumber();
        String partsDrawingNumber = elbowClassPlanDto.getPartsDrawingNumber();
        BeanUtils.copyProperties(elbowClassPlanDto, elbowClassPlan);
        elbowClassPlan.setLineName(line == null ? "" : line.getLineName());
        if (line != null) {
            IEntityData bz = getOneByEntityFilter(NameSpaceEnum.DGMOMGLHQYBZGL, getEntityFilter(Arrays.asList("MomProductionLine")
                    , Arrays.asList(lineId)));
            if (bz == null || StringUtils.isEmpty(bz.getID())) {
                throw new RuntimeException("通过产线ID[" + lineId + "],查询不到班组数据.");
            }
            elbowClassPlan.setTeamId(bz.getID());
            elbowClassPlan.setTeamName((String) bz.getValue("MomTeamName"));
        }

        IEntityData scgl = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momJobNumber", "momPartsDrawingNumber"), Arrays.asList(jobNumber, partsDrawingNumber)));
        if (!Objects.isNull(scgl)) {
            elbowClassPlan.setProjectName((String) scgl.getValue("momProjectName"));
            elbowClassPlan.setPartsDrawingName((String) scgl.getValue("momPartsDrawingName"));
        }
        elbowClassPlan.setElbowContent(getBendRegionJson(jobNumber, partsDrawingNumber, elbowClassPlanDto.getComponentDrawingNumber()));
    }

    public String getBendRegionJson(String jobNumber, String partsDrawingNumber, String componentDrawingNumber) {
        String bendRegion = "";
        List<DynamicResultRow> resultRows = bqlQuery(wgContentBql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder), Arrays.asList("jobNumber", "partsDrawingNumber", "componentDrawingNumber"), Arrays.asList(jobNumber, partsDrawingNumber, componentDrawingNumber));
        if (!CollectionUtils.isEmpty(resultRows)) {
            for (DynamicResultRow resultRow : resultRows) {
                String componentgid = (String) resultRow.get("cgid");
                if (StringUtils.isNotEmpty(componentgid)) {
                    DgFgmComponent component = getById(componentgid, NameSpaceEnum.DgFgmComponent, new BaseConverter<DgFgmComponent>() {
                    });
                    if (component != null) {
                        String br = component.getBendRegion();
                        if (StringUtils.isNotEmpty(br)) {
                            bendRegion = br;
                            break;
                        }
                    }
                }
            }
            if (StringUtils.isEmpty(bendRegion)) {
                logger.error("查询出弯管信息为空!");
            }
        }
        return bendRegion;
    }

    private void checkParam(ElbowClassPlanDto elbowClassPlanDto, Line line) {
        String lineId = elbowClassPlanDto.getLineId();
        String planMode = elbowClassPlanDto.getPlanMode();
        Date planBeginDate = elbowClassPlanDto.getPlanBeginDate();
        Date planEndDate = elbowClassPlanDto.getPlanEndDate();
        String jobNumber = elbowClassPlanDto.getJobNumber();
        String partsDrawingNumber = elbowClassPlanDto.getPartsDrawingNumber();
        String componentDrawingNumber = elbowClassPlanDto.getComponentDrawingNumber();
        Integer qty = elbowClassPlanDto.getQty();
        /*if (Objects.isNull(line)) {
            throw new RuntimeException("通过产线ID[" + lineId + "],查询不到产线数据.");
        }*/
        if (StringUtils.isEmpty(planMode) || (!"1".equals(planMode) && !"2".equals(planMode))) {
            throw new RuntimeException("参数planMode值[" + planMode + "]有误.");
        }
        if (Objects.isNull(planBeginDate)) {
            throw new RuntimeException("参数planBeginDate值[" + planBeginDate + "]有误.");
        }
        if (Objects.isNull(planEndDate)) {
            throw new RuntimeException("参数planEndDate值[" + planEndDate + "]有误.");
        }
        if (planBeginDate.compareTo(planEndDate) == 1) {
            throw new RuntimeException("参数planBeginDate值[" + planBeginDate + "] 大于 参数planEndDate值[" + planEndDate + "].");
        }
        if (StringUtils.isAnyEmpty(jobNumber, partsDrawingNumber, componentDrawingNumber)) {
            throw new RuntimeException("参数jobNumber值[" + jobNumber + "],partsDrawingNumber值[" + partsDrawingNumber + "],componentDrawingNumber值[" + componentDrawingNumber + "]有误.");
        }
        if (Objects.isNull(qty) || qty < 1) {
            throw new RuntimeException("参数qty值[" + qty + "]有误.");
        }
    }

    private List<ElbowClassPlanTreeMonthlyVo> convertToElbowClassPlanTreeMonthlyVo(List<ElbowClassPlanTree> elbowClassPlanTrees) {
        List<ElbowClassPlanTreeMonthlyVo> voList = new ArrayList<>();
        Map<String, List<ElbowClassPlanTree>> monthlyMap = elbowClassPlanTrees.stream().collect(Collectors.groupingBy(ElbowClassPlanTree::getMonthly));
        monthlyMap.forEach((k, v) -> {
            ElbowClassPlanTreeMonthlyVo monthlyVo = new ElbowClassPlanTreeMonthlyVo();
            monthlyVo.setMonthly(k);
            monthlyVo.setChildren(toParts(v));
            voList.add(monthlyVo);
        });
        return voList;
    }

    private List<ElbowClassPlanTreePartVo> toParts(List<ElbowClassPlanTree> parts) {
        List<ElbowClassPlanTreePartVo> voList = new ArrayList<>();
        Map<String, List<ElbowClassPlanTree>> partsMap = parts.stream().collect(Collectors.groupingBy(t -> t.getJobNumber() + "," + t.getPartsDrawingNumber()));
        partsMap.forEach((k, v) -> {
            ElbowClassPlanTreePartVo partVo = new ElbowClassPlanTreePartVo();
            String[] split = k.split(",");
            partVo.setJobNumber(split[0]);
            partVo.setPartsDrawingNumber(split[1]);
            partVo.setChildren(v.stream().map(t -> new ElbowClassPlanTreeComponentVo(t.getJobNumber(), t.getPartsDrawingNumber(), t.getComponentDrawingNumber())).collect(Collectors.toList()));
            voList.add(partVo);
        });
        return voList;
    }
}
