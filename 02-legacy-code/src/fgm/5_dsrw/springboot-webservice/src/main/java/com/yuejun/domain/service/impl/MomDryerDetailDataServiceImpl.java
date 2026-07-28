package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomDryerDetailMapper;
import com.yuejun.domain.mapper.DgMomDryerDetailTempMapper;
import com.yuejun.domain.mapper.DgMomDryerMapper;
import com.yuejun.domain.mapper.DgMomDryerTempMapper;
import com.yuejun.domain.service.*;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 李江
 * @date 2023-6-19
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomDryerDetailDataServiceImpl extends ServiceImpl<DgMomDryerDetailMapper, MomDryerDetail> implements MomDryerDetailDataService {
    @Autowired
    private DgMomDryerDetailTempMapper momDryerDetailTempMapper;
    @Autowired
    private DgMomDryerDetailMapper dgMomDryerDetailMapper;
    @Autowired
    private MomDryerDetailTempService momDryerDetailTempService;
    @Autowired
    private MomDryerDetailService momDryerDetailService;
    /**
     * 同步烘机维护数据
     */
    @Override
    public void extractMomDryerDetail() {

        int limitCount = 9;
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT count(ROWNUM) " +
                " FROM " +
                " MOM_DRYER_DETAIL_TEMP ");
        Integer rownum = momDryerDetailTempMapper.findMomdryerDetailTempNum(sql.toString());
        //计划循环次数
        int cycleNumber = 1;
        for (int i = 1; i <= cycleNumber; i++) {
            int startPage;
            List<MomDryerDetail> routeFlowJKList;
            // 分页参数
            if (rownum == null || rownum<limitCount) {
                startPage=i;
                PageUtil page = new PageUtil();
                page.setCurrentPage(startPage);
                page.setPageSize(limitCount);
                StringBuilder sql1= new StringBuilder(" SELECT " +
                        " DISTINCT * " +
                        " FROM " +
                        " MOM_DRYER_DETAIL ");
                StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

                System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
                routeFlowJKList= dgMomDryerDetailMapper.findMomDryerDetailList(pageSqlByOracle.toString());
            }else{
                if((rownum%limitCount)==0){
                    startPage = rownum/limitCount+i;
                    PageUtil page = new PageUtil();
                    page.setCurrentPage(startPage);
                    page.setPageSize(limitCount);
                    StringBuilder sql1= new StringBuilder(" SELECT " +
                            " DISTINCT * " +
                            " FROM " +
                            " MOM_DRYER_DETAIL ");
                    StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

                    System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
                    routeFlowJKList= dgMomDryerDetailMapper.findMomDryerDetailList(pageSqlByOracle.toString());
                }else {

                    StringBuilder sql1= new StringBuilder(" SELECT * FROM (SELECT YJ.*, ROWNUM RN FROM ( SELECT " +
                            " DISTINCT * " +
                            " FROM " +
                            " MOM_DRYER_DETAIL ) YJ WHERE ROWNUM <="+ (rownum/limitCount+i)*limitCount +
                            ") WHERE RN >"+(rownum)
                    );
                   routeFlowJKList = dgMomDryerDetailMapper.findMomDryerDetailList(sql1.toString());
                }

            }


            // 分页类


            if(routeFlowJKList!=null && routeFlowJKList.size()>0){
                List<DgMompthjmx> dgMompthjmxList = new ArrayList<>();
                //字段转化
                ToColumn1(routeFlowJKList,dgMompthjmxList);
                List<MomDryerDetailTemp> momDryerDetailTempList = new ArrayList<>();
                //字段转化
                ToColumn(routeFlowJKList,momDryerDetailTempList);

                //批量插入数据库
                momDryerDetailTempService.saveBatch(momDryerDetailTempList);
                momDryerDetailService.saveBatch(dgMompthjmxList);
            }else{
                break;
            }
        }

    }
    private void ToColumn1(List<MomDryerDetail> momDryerDetailList, List<DgMompthjmx> dgMomptEjkglLjhjwhList) {
        for (MomDryerDetail momDryerDetail: momDryerDetailList){
            DgMompthjmx dgMompthjmx= new DgMompthjmx();
            dgMompthjmx.setID(momDryerDetail.getDRYER_DETAIL_ID());
            dgMompthjmx.setPARENTID(momDryerDetail.getDRYER_ID());
            dgMomptEjkglLjhjwhList.add(dgMompthjmx);
        }
    }
    private void ToColumn(List<MomDryerDetail> momDryerDetailList, List<MomDryerDetailTemp> momDryerDetailTempList) {
        for (MomDryerDetail momDryerDetail: momDryerDetailList){
            MomDryerDetailTemp momDryerDetailTemp=new MomDryerDetailTemp();
            momDryerDetailTemp.setDRYER_ID(momDryerDetail.getDRYER_ID());
            momDryerDetailTempList.add(momDryerDetailTemp);
        }
    }
}
