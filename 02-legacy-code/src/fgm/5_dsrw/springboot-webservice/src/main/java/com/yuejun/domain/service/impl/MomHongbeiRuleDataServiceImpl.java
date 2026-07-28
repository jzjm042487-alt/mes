package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.MomHongbeiRuleMapper;
import com.yuejun.domain.mapper.MomHongbeiRuleTempMapper;
import com.yuejun.domain.mapper.WeldingMaterialsBaseDataMapper;
import com.yuejun.domain.mapper.WeldingMaterialsBaseDataTempMapper;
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
 * @date 2023-6-16
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomHongbeiRuleDataServiceImpl extends ServiceImpl<MomHongbeiRuleMapper, MomHongbeiRule> implements MomHongbeiRuleDataService {
    @Autowired
    private MomHongbeiRuleTempMapper momHongbeiRuleTempMapper;
    @Autowired
    private MomHongbeiRuleMapper momHongbeiRuleMapper;
    @Autowired
    private MomHongbeiRuleTempService momHongbeiRuleTempService;
    @Autowired
    private MomHongbeiRuleService momHongbeiRuleService;
    /**
     * 同步烘焙规则数据
     */
    @Override
    public void extractHongbeiRule() {

        int limitCount = 9;
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT count(ROWNUM) " +
                " FROM " +
                " MOM_HONGBEI_RULE_TEMP ");
        Integer rownum = momHongbeiRuleTempMapper.findHongbeiRuleTempList(sql.toString());
        //计划循环次数
        int cycleNumber = 1;
        for (int i = 1; i <= cycleNumber; i++) {
            int startPage;
            List<MomHongbeiRule> routeFlowJKList;
            // 分页参数
            if (rownum == null || rownum<limitCount) {
                startPage=i;
                PageUtil page = new PageUtil();
                page.setCurrentPage(startPage);
                page.setPageSize(limitCount);
                StringBuilder sql1= new StringBuilder(" SELECT " +
                        " DISTINCT * " +
                        " FROM " +
                        " MOM_HONGBEI_RULE ");
                StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

                System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
                routeFlowJKList= momHongbeiRuleMapper.findHongbeiRuleList(pageSqlByOracle.toString());
            }else{
                if((rownum%limitCount)==0){
                    startPage = rownum/limitCount+i;
                    PageUtil page = new PageUtil();
                    page.setCurrentPage(startPage);
                    page.setPageSize(limitCount);
                    StringBuilder sql1= new StringBuilder(" SELECT " +
                            " DISTINCT * " +
                            " FROM " +
                            " MOM_HONGBEI_RULE ");
                    StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql1.toString());

                    System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
                    routeFlowJKList = momHongbeiRuleMapper.findHongbeiRuleList(pageSqlByOracle.toString());
                }else {

                    StringBuilder sql1= new StringBuilder(" SELECT * FROM (SELECT YJ.*, ROWNUM RN FROM ( SELECT " +
                            " DISTINCT * " +
                            " FROM " +
                            " MOM_HONGBEI_RULE ) YJ WHERE ROWNUM <="+ (rownum/limitCount+i)*limitCount +
                            ") WHERE RN >"+(rownum)
                    );
                   routeFlowJKList = momHongbeiRuleMapper.findHongbeiRuleList(sql1.toString());
                }

            }


            // 分页类


            if(routeFlowJKList!=null && routeFlowJKList.size()>0){
                List<DgMomtejkglljhpgzwh> dgMomtejkglljhpgzwhList = new ArrayList<>();
                //字段转化
                ToColumn1(routeFlowJKList,dgMomtejkglljhpgzwhList);
                List<MomHongbeiRuleTemp> momHongbeiRuleTempList = new ArrayList<>();
                //字段转化
                ToColumn(routeFlowJKList,momHongbeiRuleTempList);

                //批量插入数据库
                momHongbeiRuleTempService.saveBatch(momHongbeiRuleTempList);
                momHongbeiRuleService.saveBatch(dgMomtejkglljhpgzwhList);
            }else{
                break;
            }
        }

    }
    private void ToColumn1(List<MomHongbeiRule> hancaiBaseInfoList, List<DgMomtejkglljhpgzwh> dgMombtEjkglLjhcjcsjwhList) {
        for (MomHongbeiRule momHongbeiRule: hancaiBaseInfoList){
            DgMomtejkglljhpgzwh momtejkglljhpgzwh= new DgMomtejkglljhpgzwh();
            momtejkglljhpgzwh.setID(momHongbeiRule.getHONGBEI_ID());
            momtejkglljhpgzwh.setMOMWELDTYPE(momHongbeiRule.getHANCAI_NAME());
            momtejkglljhpgzwh.setMOMWELDMARK(momHongbeiRule.getHANCAI_MATERIAL());
            momtejkglljhpgzwh.setMOMMAINTENANCESTATUS("0");
            dgMombtEjkglLjhcjcsjwhList.add(momtejkglljhpgzwh);
        }
    }
    private void ToColumn(List<MomHongbeiRule> momHongbeiRuleList, List<MomHongbeiRuleTemp> momHongbeiRuleTempList) {
        for (MomHongbeiRule momHongbeiRule: momHongbeiRuleList){
            MomHongbeiRuleTemp momHongbeiRuleTemp=new MomHongbeiRuleTemp();
            momHongbeiRuleTemp.setHONGBEI_ID(momHongbeiRule.getHONGBEI_ID());
            momHongbeiRuleTempList.add(momHongbeiRuleTemp);
        }
    }
}
