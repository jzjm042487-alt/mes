package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomDryerMapper;
import com.yuejun.domain.mapper.DgMomDryerTempMapper;
import com.yuejun.domain.mapper.MomHongbeiRuleMapper;
import com.yuejun.domain.mapper.MomHongbeiRuleTempMapper;
import com.yuejun.domain.service.*;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import org.springframework.beans.BeanUtils;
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
public class MomDryerDataServiceImpl extends ServiceImpl<DgMomDryerMapper, MomDryer> implements MomDryerDataService {
    @Autowired
    private DgMomDryerTempMapper momDryerTempMapper;
    @Autowired
    private DgMomDryerMapper dgMomDryerMapper;
    @Autowired
    private MomDryerTempService momDryerTempService;
    @Autowired
    private MomDryerService momDryerService;
    /**
     * 同步烘机维护数据
     */
    @Override
    public void extractMomDryer() {

        int limitCount = 9;
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT count(ROWNUM) " +
                " FROM " +
                " MOM_DRYER_TEMP ");
        Integer rownum = momDryerTempMapper.findMomdryerTempNum(sql.toString());
        //计划循环次数
        int cycleNumber = 1;
        for (int i = 1; i <= cycleNumber; i++) {
            int startPage;
            List<MomDryer> routeFlowJKList;
            // 分页参数
            if (rownum == null || rownum<limitCount) {
                startPage=i;
                PageUtil page = new PageUtil();
                page.setCurrentPage(startPage);
                page.setPageSize(limitCount);
                StringBuilder sql1= new StringBuilder(" SELECT " +
                        " DISTINCT * " +
                        " FROM " +
                        " MOM_DRYER ");
                StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

                System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
                routeFlowJKList= dgMomDryerMapper.findMomDryerList(pageSqlByOracle.toString());
            }else{

                    startPage = rownum/limitCount+i;
                    PageUtil page = new PageUtil();
                    page.setCurrentPage(startPage);
                    page.setPageSize(limitCount);
                    StringBuilder sql1= new StringBuilder(" SELECT " +
                            " DISTINCT * " +
                            " FROM " +
                            " MOM_DRYER ");
                    StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

                    System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
                    routeFlowJKList = dgMomDryerMapper.findMomDryerList(pageSqlByOracle.toString());

                }
            // 分页类


            if(routeFlowJKList!=null && routeFlowJKList.size()>0){
                List<DgMomptEjkglLjhjwh> dgMomptEjkglLjhjwhList = new ArrayList<>();
                //字段转化
                ToColumn1(routeFlowJKList,dgMomptEjkglLjhjwhList);
                List<MomDryerTemp> momDryerTempList = new ArrayList<>();
                //字段转化
                ToColumn(routeFlowJKList,momDryerTempList);

                //批量插入数据库
                momDryerTempService.saveOrUpdateBatch(momDryerTempList);
                //momDryerService.saveBatch(dgMomptEjkglLjhjwhList);
            }else{
                break;
            }
        }

    }
    private void ToColumn1(List<MomDryer> momDryerList, List<DgMomptEjkglLjhjwh> dgMomptEjkglLjhjwhList) {
        for (MomDryer momDryer: momDryerList){
            DgMomptEjkglLjhjwh dgMomptEjkglLjhjwh= new DgMomptEjkglLjhjwh();
            dgMomptEjkglLjhjwh.setID(momDryer.getDRYER_ID());
            dgMomptEjkglLjhjwh.setMOMDRYINGMACHINENAME(momDryer.getDRYER_NAME());
            dgMomptEjkglLjhjwh.setMOMDRYINGMACHINENUMBER(momDryer.getDRYER_CODE());
            dgMomptEjkglLjhjwh.setMOMWORKSHOP(momDryer.getWORKGROUP());
            dgMomptEjkglLjhjwhList.add(dgMomptEjkglLjhjwh);
        }
    }
    private void ToColumn(List<MomDryer> momDryerList, List<MomDryerTemp> momDryerTempList) {
        for (MomDryer momDryer: momDryerList){
            MomDryerTemp momDryerTemp=new MomDryerTemp();
            BeanUtils.copyProperties(momDryer,momDryerTemp);
            momDryerTempList.add(momDryerTemp);
        }
    }
}
