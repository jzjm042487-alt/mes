package com.yuejun.domain.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.WarehouseAcquisitionMapper;
import com.yuejun.domain.service.WarehouseAcquisitionService;
import com.yuejun.util.XMLUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;


/**
 * @author fgm
 * @create 2022-09-19 11:27
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class WarehouseAcquisitionServiceImpl extends ServiceImpl<WarehouseAcquisitionMapper, WarehouseAcquisition> implements WarehouseAcquisitionService {

    @Autowired
    private WarehouseAcquisitionMapper warehouseAcquisitionMapper;

    @Autowired
    private WarehouseAcquisitionDetailServiceImpl warehouseAcquisitionDetailServiceImpl;


    /**
     * 领料出库
     */
    @Override
    public void syncAcquisitionOfWarehouseInfo(String requestParam) throws DocumentException {

        //获取头部信息;
        WarehouseAcquisition warehouseAcquisition = toConversionWarehouseAcquisitionInfo(requestParam);
        if(warehouseAcquisition != null){
            warehouseAcquisition.setORDER_NO_ID(UUID.randomUUID().toString());
            warehouseAcquisition.setCREATETIME(new Date());
            warehouseAcquisition.setCREATEUSER("admin");
            warehouseAcquisition.setSTATUS(0);
        }else{
            System.out.println("===========无效出库单===========");
            throw new RuntimeException("出库单【头部信息异常】");
        }
        //获取明细信息;
        List<WarehouseAcquisitionDetail> warehouseAcquisitionDetailList = toConversionWarehouseAcquisitionDetailInfo(requestParam);
        if(warehouseAcquisitionDetailList != null && warehouseAcquisitionDetailList.size() > 0){
            for (WarehouseAcquisitionDetail warehouseAcquisitionDetail : warehouseAcquisitionDetailList) {
                warehouseAcquisitionDetail.setORDER_NO_DETAIL_ID(UUID.randomUUID().toString());
                warehouseAcquisitionDetail.setORDER_NO_ID(warehouseAcquisition.getORDER_NO_ID());
                warehouseAcquisitionDetail.setCREATETIME(new Date());
                warehouseAcquisitionDetail.setCREATEUSER("admin");
                warehouseAcquisitionDetail.setSTATUS(0);
            }
        }else{
            System.out.println("===========无效出库单明细===========");
            throw new RuntimeException("出库单【明细信息异常】");
        }
        //保存数据，保存前校验数据是否存在;
        String order_no = warehouseAcquisition.getORDER_NO();
        Map<String,Object> map = new HashMap<>();
        map.put("ORDER_NO",order_no);
        map.put("STATUS",0);
        List<WarehouseAcquisition> warehouseAcquisition_temp = warehouseAcquisitionMapper.selectByMap(map);
        if(warehouseAcquisition_temp != null && warehouseAcquisition_temp.size() > 0){
            System.out.println("===========出库单已存在===========");
            throw new RuntimeException("出库单【已存在】");
        }
        //保存数据
        warehouseAcquisitionMapper.insert(warehouseAcquisition);
        warehouseAcquisitionDetailServiceImpl.saveBatch(warehouseAcquisitionDetailList);


    }

    /**
     * sym
     * @param jsonObject
     * @throws ParseException
     */
    @Override
    public void syncAcquisitionOfWarehouseInfo111(JSONObject jsonObject) throws ParseException {
        JSONArray header = jsonObject.getJSONArray("header");
        if (header.size() == 0){
            throw new RuntimeException("出库单【头部信息异常】");
        }
        for (int i = 0; i < header.size(); i++) {
            JSONObject mainData = header.getJSONObject(i);
            WarehouseManagementDto warehouseManagementDto = JSON.parseObject(String.valueOf(mainData), WarehouseManagementDto.class);
            WarehouseAcquisition warehouseAcquisition = new WarehouseAcquisition();
            List<WarehouseAcquisitionDetail> childList = new ArrayList<>();
            if(warehouseAcquisition != null){
                warehouseAcquisition.setORDER_NO_ID(UUID.randomUUID().toString());
                warehouseAcquisition.setCREATETIME(new Date());
                warehouseAcquisition.setCREATEUSER("admin");
                warehouseAcquisition.setSTATUS(0);
                warehouseAcquisition.setWAREHOUSE_ID(warehouseManagementDto.getWarehouseId());
                warehouseAcquisition.setORDER_NO(warehouseManagementDto.getOrderNo());
                warehouseAcquisition.setCUSTOMER_ID(warehouseManagementDto.getCustomerId());
                warehouseAcquisition.setUDF01(warehouseManagementDto.getUdf01());
                warehouseAcquisition.setUDF02(warehouseManagementDto.getUdf02());
                warehouseAcquisition.setUDF03(warehouseManagementDto.getUdf03());
            }else{
                throw new RuntimeException("出库单【头部信息异常】");
            }
            JSONArray details = mainData.getJSONArray("details");
            if (details.size() > 0){
                for (int n = 0; n < details.size(); n++) {
                    JSONObject childData = details.getJSONObject(n);
                    WarehouseManagementMXDto warehouseManagementMXDto = JSON.parseObject(String.valueOf(childData), WarehouseManagementMXDto.class);
                    WarehouseAcquisitionDetail warehouseAcquisitionDetail = new WarehouseAcquisitionDetail();
                    warehouseAcquisitionDetail.setORDER_NO_DETAIL_ID(UUID.randomUUID().toString());
                    warehouseAcquisitionDetail.setORDER_NO_ID(warehouseAcquisition.getORDER_NO_ID());
                    warehouseAcquisitionDetail.setCREATETIME(new Date());
                    warehouseAcquisitionDetail.setCREATEUSER("admin");
                    warehouseAcquisitionDetail.setSTATUS(0);
                    warehouseAcquisitionDetail.setORDER_NO(warehouseManagementMXDto.getOrderNo());
                    warehouseAcquisitionDetail.setORDER_LINE_NO(warehouseManagementMXDto.getOrderLineNo());
                    warehouseAcquisitionDetail.setSAP_ORDER_NO(warehouseManagementMXDto.getSapOrderNo());
                    warehouseAcquisitionDetail.setSAP_ORDER_LINE_NO(warehouseManagementMXDto.getSapOrderLineNo());
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date parse = format.parse(warehouseManagementMXDto.getShipTime());
                    warehouseAcquisitionDetail.setSHIP_TIME(parse);
                    warehouseAcquisitionDetail.setLGORT(warehouseManagementMXDto.getLgort());
                    warehouseAcquisitionDetail.setSKU(warehouseManagementMXDto.getSku());
                    warehouseAcquisitionDetail.setSKU_DESCR(warehouseManagementMXDto.getSkuDescr());
                    warehouseAcquisitionDetail.setQC_NO(warehouseManagementMXDto.getQcNo());
                    warehouseAcquisitionDetail.setSAP_BATCH(warehouseManagementMXDto.getSapBatch());
                    warehouseAcquisitionDetail.setBATCH_NO(warehouseManagementMXDto.getBatchNo());
                    warehouseAcquisitionDetail.setPIPE_NO(warehouseManagementMXDto.getPipeNo());
                    warehouseAcquisitionDetail.setCONSUME_BRANCH(warehouseManagementMXDto.getConsumeBranch());
                    warehouseAcquisitionDetail.setVEHICLE_NO(warehouseManagementMXDto.getVehicleNo());
                    if (warehouseManagementMXDto.getBranchQty()!=null && !warehouseManagementMXDto.getBranchQty().equals("")){
                        warehouseAcquisitionDetail.setBRANCH_QTY(Double.parseDouble(warehouseManagementMXDto.getBranchQty().toString()));
                    }
                    if (warehouseManagementMXDto.getLength()!=null && !warehouseManagementMXDto.getLength().equals("")){
                        warehouseAcquisitionDetail.setLENGTH(Double.parseDouble(warehouseManagementMXDto.getLength().toString()));
                    }
                    if (warehouseManagementMXDto.getWidth()!=null && !warehouseManagementMXDto.getWidth().equals("")){
                        warehouseAcquisitionDetail.setWIDTH(Double.parseDouble(warehouseManagementMXDto.getWidth().toString()));
                    }
                    if (warehouseManagementMXDto.getThickness()!=null && !warehouseManagementMXDto.getThickness().equals("")){
                        warehouseAcquisitionDetail.setTHICKNESS(Double.parseDouble(warehouseManagementMXDto.getThickness().toString()));
                    }
                    if (warehouseManagementMXDto.getWeight() !=null && !warehouseManagementMXDto.getWeight().equals("")){
                        warehouseAcquisitionDetail.setWEIGHT(Double.parseDouble(warehouseManagementMXDto.getWeight().toString()));
                    }
                    warehouseAcquisitionDetail.setJOB_NO(warehouseManagementMXDto.getJobNo());
                    warehouseAcquisitionDetail.setFIGURE_NO(warehouseManagementMXDto.getFigureNo());
                    warehouseAcquisitionDetail.setCONSUME_WHO(warehouseManagementMXDto.getConsumeWho());
                    warehouseAcquisitionDetail.setKEEP_WHO(warehouseManagementMXDto.getKeepWho());
                    warehouseAcquisitionDetail.setPREPARER_WHO(warehouseManagementMXDto.getPreparerWho());
                    warehouseAcquisitionDetail.setUDF01(warehouseManagementMXDto.getUdf01());
                    warehouseAcquisitionDetail.setUDF02(warehouseManagementMXDto.getUdf02());
                    warehouseAcquisitionDetail.setUDF03(warehouseManagementMXDto.getUdf03());
                    warehouseAcquisitionDetail.setUDF04(warehouseManagementMXDto.getUdf04());
                    warehouseAcquisitionDetail.setUDF05(warehouseManagementMXDto.getUdf05());
                    childList.add(warehouseAcquisitionDetail);
                }
            }else{
                throw new RuntimeException("出库单【明细信息异常】");
            }
            //保存数据，保存前校验数据是否存在;
            String order_no = warehouseAcquisition.getORDER_NO();
            Map<String,Object> map = new HashMap<>();
            map.put("ORDER_NO",order_no);
            map.put("STATUS",0);
            List<WarehouseAcquisition> warehouseAcquisition_temp = warehouseAcquisitionMapper.selectByMap(map);
            if(warehouseAcquisition_temp != null && warehouseAcquisition_temp.size() > 0){
                System.out.println("===========出库单已存在===========");
                throw new RuntimeException("出库单【已存在】");
            }
            //保存数据
            warehouseAcquisitionMapper.insert(warehouseAcquisition);
            warehouseAcquisitionDetailServiceImpl.saveBatch(childList);
        }
    }

    private List<WarehouseAcquisitionDetail> toConversionWarehouseAcquisitionDetailInfo(String strxml) throws DocumentException {
        List<WarehouseAcquisitionDetail> warehouseAcquisitionDetailList = new ArrayList<>();
        Document document = DocumentHelper.parseText(strxml);
        //获取文档根节点
        Element root = document.getRootElement();
        //输出根标签的名字
        System.out.println(root.getName());
        List<Element> elementList = root.elements("details");
        for (Element element : elementList) {
            String s = element.asXML();
            WarehouseAcquisitionDetail warehouseacquisitiondetail_temp = (WarehouseAcquisitionDetail) XMLUtils.xmlToObject(WarehouseAcquisitionDetail.class,s);
            if(warehouseacquisitiondetail_temp != null){
                warehouseAcquisitionDetailList.add(warehouseacquisitiondetail_temp);
            }
        }
        return warehouseAcquisitionDetailList;
    }

    private WarehouseAcquisition toConversionWarehouseAcquisitionInfo(String strxml) throws DocumentException {
        Document document = DocumentHelper.parseText(strxml);
        //获取文档根节点
        Element root = document.getRootElement();
        //输出根标签的名字
        System.out.println(root.getName());
        String header = root.element("header").asXML();
        return (WarehouseAcquisition) XMLUtils.xmlToObject(WarehouseAcquisition.class,header);
    }





}
