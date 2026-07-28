package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back.bizactions;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.udt.entity.IUdtData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back.ButtWeldingDataVo;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 机焊产能
 */
public class DGMOMGLHQYJHCNPushingDataMgrAction extends AbstractManagerAction<VoidActionResult> {
	public DGMOMGLHQYJHCNPushingDataMgrAction(IBEManagerContext managerContext) {
		super(managerContext);
	}
	@SneakyThrows
	@Override
	public  void execute() {
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//机焊产能的beId
		IStandardLcp blcnLcp = iLcpFactory.createLcpByBEId("e77e9c09-5400-4f69-9f24-1d7d6a225d0e");
		EntityFilter filter = new EntityFilter();
		//自动线数据
		FilterCondition condition = new FilterCondition(0, "MomLineType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		filter.addFilterCondition(condition);
		List<IEntityData> query = blcnLcp.query(filter);
		List<ButtWeldingDataVo> res = new ArrayList<>();
		if (query.size()>0){
			for (IEntityData data : query){
				ButtWeldingDataVo processDataVo = new ButtWeldingDataVo();
				//创建时间
				if (data.getValue("MomCreateEdit")!=null){
					processDataVo.setCreateTime((Date) ((IUdtData)data.getValue("MomCreateEdit")).getValue("CreatedOn"));
				}
				//创建人
				if (data.getValue("MomCreateEdit")!=null){
					processDataVo.setCreateBy(((IUdtData)data.getValue("MomCreateEdit")).getValue("CreatedBy").toString());
				}
				//最低壁厚范围
				if (data.getValue("MomLowerLimitWallThickness")!=null){
					processDataVo.setMinWallThick(Double.valueOf( data.getValue("MomLowerLimitWallThickness").toString()));
				}
				//最高壁厚范围
				if (data.getValue("MomUpperLimitWallThickness")!=null){
					processDataVo.setMaxWallThick(Double.valueOf( data.getValue("MomUpperLimitWallThickness").toString()));
				}
				//7跨装焊屏数
				if (data.getValue("MomHeadNumber")!=null){
					processDataVo.setButtWeldingLineAbility(Integer.valueOf( data.getValue("MomHeadNumber").toString()));
				}
				//单屏组装时间
				if (data.getValue("MomSingleHeadWeldTime")!=null){
					processDataVo.setProcessOneTime(Integer.valueOf( data.getValue("MomSingleHeadWeldTime").toString()));
				}
				//壁厚最小值比较符
				if (data.getValue("MomLowerLimitOperator")!=null){
					processDataVo.setMinWallThickComparator(Integer.valueOf( data.getValue("MomLowerLimitOperator").toString()));
				}
				//壁厚最大值比较符
				if (data.getValue("MomUpperLimitOperator")!=null){
					processDataVo.setMaxWallThickComparator(Integer.valueOf( data.getValue("MomUpperLimitOperator").toString()));
				}
				res.add(processDataVo);
			}
		}
		pushingData(res);
	}

	/**
	 * 推送数据接口
	 *
	 * @param list
	 * @return
	 */
	public void pushingData(List<ButtWeldingDataVo> list ) throws UnsupportedEncodingException {
		String url = "http://10.81.132.32:8104/zyw-aps/apsSynchronous/synchronousButtWeldingData";
		String str = HttpRequest
				.post(url)
				.header("Content-Type", "application/json")
				.body(JSONObject.toJSONString(list))
				.execute()
				.body();
		JSONObject data = JSON.parseObject(str);
		String code = data.getString("success");
		if (!"true".equals(code)) {
			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "推送数据失败！", null,
					ExceptionLevel.Warning, true);
		}
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}