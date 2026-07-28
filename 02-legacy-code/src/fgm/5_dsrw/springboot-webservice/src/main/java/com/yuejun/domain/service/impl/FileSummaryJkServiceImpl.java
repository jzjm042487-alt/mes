package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.dgwebservice.bean.DgMomFgmComponentTemp;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummaryTemp;
import com.yuejun.dgwebservice.bean.FileSummaryJk;
import com.yuejun.domain.mapper.FileSummaryJkMapper;
import com.yuejun.domain.service.DgMomFgmFileSummaryTempService;
import com.yuejun.domain.service.FileSummaryJkService;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author fgm
 * @create 2023-06-09 15:44
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class FileSummaryJkServiceImpl extends ServiceImpl<FileSummaryJkMapper, FileSummaryJk> implements FileSummaryJkService {

    @Autowired
    private FileSummaryJkMapper fileSummaryJkMapper;

    @Autowired
    private DgMomFgmFileSummaryTempService dgMomFgmFileSummaryTempService;


    /**
     * 抽取文件汇总数据
     */
    @Override
    public void extractFileSummary() {
        //每次抽取1000条数据；总数：10000000
        int limitCount = 500;
        //计划循环次数
        int cycleNumber = 100;
        for (int i = 1; i <= cycleNumber; i++) {
            // 分页参数
            int startPage = 1;
            // 分页类
            PageUtil page = new PageUtil();
            page.setCurrentPage(startPage);
            page.setPageSize(limitCount);
            StringBuilder sql = new StringBuilder(" SELECT " +
                    "  * " +
                    " FROM " +
                    " CAPP_TNY_REQUIRE_IF WHERE IS_ACTIVE = 0 ");
            StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql.toString());
            System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
            List<FileSummaryJk> fileSummaryJkList = fileSummaryJkMapper.findFileSummaryList(pageSqlByOracle.toString());
            if(fileSummaryJkList!=null && fileSummaryJkList.size()>0){
                List<DgMomFgmFileSummaryTemp> dgMomFgmFileSummaryTempList = new ArrayList<>();
                //字段转化
                ToColumn(fileSummaryJkList,dgMomFgmFileSummaryTempList);
                //批量插入数据库
                dgMomFgmFileSummaryTempService.saveBatch(dgMomFgmFileSummaryTempList);
                saveOrUpdateBatch(fileSummaryJkList);
            }else{
                break;
            }
        }
    }

    private void ToColumn(List<FileSummaryJk> fileSummaryJkList, List<DgMomFgmFileSummaryTemp> dgMomFgmFileSummaryTempList) {
        for (FileSummaryJk fileSummaryJk : fileSummaryJkList) {
            DgMomFgmFileSummaryTemp dgMomFgmFileSummaryTemp = new DgMomFgmFileSummaryTemp();
            fileSummaryJk.setIS_ACTIVE(1);
            /////////////////////////////////////////////////////////////////////////////////
            dgMomFgmFileSummaryTemp.setFILEREVISE(fileSummaryJk.getFILE_REVISE());
            dgMomFgmFileSummaryTemp.setVERSION(new Date());
            dgMomFgmFileSummaryTemp.setUDA7(fileSummaryJk.getUDA7());
            dgMomFgmFileSummaryTemp.setREVISENUMBER(fileSummaryJk.getREVISE_NUMBER());
            dgMomFgmFileSummaryTemp.setPIECENUMBER(fileSummaryJk.getPIECE_NUMBER());
            dgMomFgmFileSummaryTemp.setUDA9(fileSummaryJk.getUDA9());
            dgMomFgmFileSummaryTemp.setMOMVERSION(fileSummaryJk.getVERSION());
            dgMomFgmFileSummaryTemp.setUDA3C(fileSummaryJk.getUDA3C());
            dgMomFgmFileSummaryTemp.setUDA5C(fileSummaryJk.getUDA5C());
            dgMomFgmFileSummaryTemp.setUDA2C(fileSummaryJk.getUDA2C());
            dgMomFgmFileSummaryTemp.setCAPPREVISION(fileSummaryJk.getCAPPRE_VISION());
            dgMomFgmFileSummaryTemp.setSSLJBB(fileSummaryJk.getSSLJBB());
            dgMomFgmFileSummaryTemp.setSPAREDRAWINGNUMBER(fileSummaryJk.getSPARE_DRAWING_NUMBER());
            dgMomFgmFileSummaryTemp.setUDA4C(fileSummaryJk.getUDA4C());
            dgMomFgmFileSummaryTemp.setBJGUID(fileSummaryJk.getBJGUID());
            dgMomFgmFileSummaryTemp.setUDA5(fileSummaryJk.getUDA5());
            dgMomFgmFileSummaryTemp.setSSBJDH(fileSummaryJk.getSSBJDH());
            dgMomFgmFileSummaryTemp.setUDA3(fileSummaryJk.getUDA3());
            dgMomFgmFileSummaryTemp.setMODIFYDATE(fileSummaryJk.getMODIFY_DATE());
            dgMomFgmFileSummaryTemp.setSSBJGUID(fileSummaryJk.getSSBJGUID());
            dgMomFgmFileSummaryTemp.setUDA4N(fileSummaryJk.getUDA4N());
            dgMomFgmFileSummaryTemp.setUDA2(fileSummaryJk.getUDA2());
            dgMomFgmFileSummaryTemp.setUDA1C(fileSummaryJk.getUDA1C());
            dgMomFgmFileSummaryTemp.setSSLJGUID(fileSummaryJk.getSSLJGUID());
            dgMomFgmFileSummaryTemp.setCREATEDATE(fileSummaryJk.getCREATE_DATE());
            dgMomFgmFileSummaryTemp.setUDA1(fileSummaryJk.getUDA1());
            dgMomFgmFileSummaryTemp.setSUMMARYFILENAME(fileSummaryJk.getSUMMARY_FILE_NAME());
            dgMomFgmFileSummaryTemp.setUDA4(fileSummaryJk.getUDA4());
            dgMomFgmFileSummaryTemp.setFILEVERSIONNUMBER(fileSummaryJk.getFILE_VERSION_NUMBER());
            dgMomFgmFileSummaryTemp.setCREATEID(fileSummaryJk.getCREATE_ID());
            dgMomFgmFileSummaryTemp.setSERIALNUMBER(fileSummaryJk.getSERIAL_NUMBER());
            dgMomFgmFileSummaryTemp.setFILETYPE(fileSummaryJk.getFILE_TYPE());
            dgMomFgmFileSummaryTemp.setSSBJBB(fileSummaryJk.getSSBJBB());
            dgMomFgmFileSummaryTemp.setFARM(fileSummaryJk.getFARM());
            dgMomFgmFileSummaryTemp.setSSLJDH(fileSummaryJk.getSSLJDH());
            dgMomFgmFileSummaryTemp.setFILENAME(fileSummaryJk.getFILE_NAME());
            dgMomFgmFileSummaryTemp.setCODE(fileSummaryJk.getCODE());
            dgMomFgmFileSummaryTemp.setUDA8(fileSummaryJk.getUDA8());
            dgMomFgmFileSummaryTemp.setID(fileSummaryJk.getGID());
            dgMomFgmFileSummaryTemp.setFILEGUID(fileSummaryJk.getFILE_GUID());
            dgMomFgmFileSummaryTemp.setUDA6(fileSummaryJk.getUDA6());
            dgMomFgmFileSummaryTemp.setFILEID(fileSummaryJk.getFILE_ID());
            dgMomFgmFileSummaryTemp.setUDA5N(fileSummaryJk.getUDA5N());
            dgMomFgmFileSummaryTemp.setPAGENUMBER(fileSummaryJk.getPAGE_NUMBER());
            dgMomFgmFileSummaryTemp.setUDA10(fileSummaryJk.getUDA10());
            dgMomFgmFileSummaryTemp.setPARTDRAWINGNUMBER(fileSummaryJk.getPART_DRAWING_NUMBER());
            dgMomFgmFileSummaryTemp.setUDA1N(fileSummaryJk.getUDA1N());
            dgMomFgmFileSummaryTemp.setUDA2N(fileSummaryJk.getUDA2N());
            dgMomFgmFileSummaryTemp.setMODIFYID(fileSummaryJk.getMODIFY_ID());
            dgMomFgmFileSummaryTemp.setUDA3N(fileSummaryJk.getUDA3N());
            dgMomFgmFileSummaryTemp.setISACTIVE("1");
            dgMomFgmFileSummaryTemp.setISDELETE("0");
            dgMomFgmFileSummaryTemp.setISZL(1);
            ///////////////////////////////////////////////////////////////////
            dgMomFgmFileSummaryTempList.add(dgMomFgmFileSummaryTemp);
        }





    }
}
