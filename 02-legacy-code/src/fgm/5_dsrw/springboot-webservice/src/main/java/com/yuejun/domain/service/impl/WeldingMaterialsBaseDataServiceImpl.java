package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import com.yuejun.dgwebservice.bean.MomHongbeiRule;
import com.yuejun.domain.mapper.WeldingMaterialsBaseDataMapper;
import com.yuejun.domain.mapper.WeldingMaterialsBaseDataTempMapper;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoService;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoTempService;
import com.yuejun.domain.service.WeldingMaterialsBaseDataService;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author 李江
 * @date 2023-6-16
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class WeldingMaterialsBaseDataServiceImpl extends ServiceImpl<WeldingMaterialsBaseDataMapper, HancaiBaseInfo> implements WeldingMaterialsBaseDataService {
    @Autowired
    private WeldingMaterialsBaseDataMapper weldingMaterialsBaseDataMapper;
    @Autowired
    private WeldingMaterialsBaseDataTempMapper weldingMaterialsBaseDataTempMapper;
    @Autowired
    private DgMomLjHancaiBaseInfoService dgMomLjHancaiBaseInfoService;
    @Autowired
    private DgMomLjHancaiBaseInfoTempService dgMomLjHancaiBaseInfoTempService;
    /**
     * 同步焊材基础数据
     */

    @Override
    public void extractHancaiBaseInfo() {

        int limitCount = 10;
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT count(ROWNUM) " +
                " FROM " +
                " MOM_HANCAI_BASEINFOTEMP ");
        Integer rownum = weldingMaterialsBaseDataTempMapper.findHancaiBaseInfoTempList(sql.toString());
        //计划循环次数
        int cycleNumber = 1;
        for (int i = 1; i <= cycleNumber; i++) {
            int startPage;
            List<HancaiBaseInfo> routeFlowJKList;
            //分页参数
//            if (rownum == null || rownum < limitCount) {
//                startPage = i;
//                PageUtil page = new PageUtil();
//                page.setCurrentPage(startPage);
//                page.setPageSize(limitCount);
                StringBuilder sql1 = new StringBuilder(" SELECT " +
                        " DISTINCT * " +
                        " FROM " +
                        " MOM_HANCAI_BASEINFO ");
//                StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

//                System.out.println("第" + i + "页SQL=======" + pageSqlByOracle.toString());
                routeFlowJKList = weldingMaterialsBaseDataMapper.findHancaiBaseInfoList(sql1.toString());
//            } else {
//                if ((rownum % limitCount) == 0) {
//                    startPage = rownum / limitCount + i;
//                    PageUtil page = new PageUtil();
//                    page.setCurrentPage(startPage);
//                    page.setPageSize(limitCount);
//                    StringBuilder sql1 = new StringBuilder(" SELECT " +
//                            " DISTINCT * " +
//                            " FROM " +
//                            " MOM_HANCAI_BASEINFO ");
//                    StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());
//
//                    System.out.println("第" + i + "页SQL=======" + pageSqlByOracle.toString());
//                    routeFlowJKList = weldingMaterialsBaseDataMapper.findHancaiBaseInfoList(pageSqlByOracle.toString());
//                } else {
//
//                    StringBuilder sql1 = new StringBuilder(" SELECT * FROM (SELECT YJ.*, ROWNUM RN FROM ( SELECT " +
//                            " DISTINCT * " +
//                            " FROM " +
//                            " MOM_HANCAI_BASEINFO ) YJ WHERE ROWNUM <=" + (rownum / limitCount + i) * limitCount +
//                            ") WHERE RN >" + (rownum)
//                    );
//                    routeFlowJKList = weldingMaterialsBaseDataMapper.findHancaiBaseInfoList(sql1.toString());
//                }
//
//            }

            if (routeFlowJKList != null && routeFlowJKList.size() > 0) {
                List<DgMombtEjkglLjhcjcsjwh> dgMomFgmProceFlowCardTempList = new ArrayList<>();
                //字段转化
                ToColumn1(routeFlowJKList, dgMomFgmProceFlowCardTempList);
                List<HancaiBaseTempInfo> hancaiBaseTempInfoArrayList = new ArrayList<>();
                //字段转化
                ToColumn(routeFlowJKList, hancaiBaseTempInfoArrayList);

                //批量插入数据库
                dgMomLjHancaiBaseInfoTempService.saveOrUpdateBatch(hancaiBaseTempInfoArrayList);
                // dgMomLjHancaiBaseInfoService.saveOrUpdateBatch(dgMomFgmProceFlowCardTempList);
            } else {
                  break;
            }

        }
    }
    private void ToColumn1(List<HancaiBaseInfo> hancaiBaseInfoList, List<DgMombtEjkglLjhcjcsjwh> dgMombtEjkglLjhcjcsjwhList) {
        for (HancaiBaseInfo hancaiBaseInfo: hancaiBaseInfoList){
            DgMombtEjkglLjhcjcsjwh dgMombtEjkglLjhcjcsjwh=new DgMombtEjkglLjhcjcsjwh();
            String uuid=UUID.randomUUID().toString();
            dgMombtEjkglLjhcjcsjwh.setID(uuid);
            dgMombtEjkglLjhcjcsjwh.setMOMLTEMNUMBER(hancaiBaseInfo.getWUPIN_CODE());
            dgMombtEjkglLjhcjcsjwh.setMOMWELDNAME(hancaiBaseInfo.getHANCAI_NAME());
            dgMombtEjkglLjhcjcsjwh.setMOMWELDMARK(hancaiBaseInfo.getHANCAI_MATERIAL());
            dgMombtEjkglLjhcjcsjwh.setMOMWELDSPECIFICATIONS(hancaiBaseInfo.getHANCAI_SPEC());
            dgMombtEjkglLjhcjcsjwh.setMOMCOMMONMAXBAKINGTIMES("3");
            dgMombtEjkglLjhcjcsjwh.setMOMNUCLEARPOWERMAXBAKINGTIMES("3");
            dgMombtEjkglLjhcjcsjwhList.add(dgMombtEjkglLjhcjcsjwh);
        }
    }
    private void ToColumn(List<HancaiBaseInfo> hancaiBaseInfoList, List<HancaiBaseTempInfo> hancaiBaseTempInfoList) {
        for (HancaiBaseInfo hancaiBaseInfo: hancaiBaseInfoList){
            HancaiBaseTempInfo hancaiBaseTempInfo=new HancaiBaseTempInfo();
            BeanUtils.copyProperties(hancaiBaseInfo,hancaiBaseTempInfo);
            hancaiBaseTempInfoList.add(hancaiBaseTempInfo);
        }
    }
}
