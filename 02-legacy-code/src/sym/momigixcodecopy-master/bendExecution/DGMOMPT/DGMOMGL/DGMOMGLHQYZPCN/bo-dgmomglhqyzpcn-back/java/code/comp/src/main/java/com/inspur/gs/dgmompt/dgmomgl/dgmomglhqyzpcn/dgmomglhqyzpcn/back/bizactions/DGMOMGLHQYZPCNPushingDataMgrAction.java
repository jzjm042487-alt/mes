package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back.bizactions;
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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back.AssemblyWeldingData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 装配产能
 */
public class DGMOMGLHQYZPCNPushingDataMgrAction extends AbstractManagerAction<VoidActionResult> {
	public DGMOMGLHQYZPCNPushingDataMgrAction(IBEManagerContext managerContext) {
		super(managerContext);
	}
	@SneakyThrows
	@Override
	public  void execute() {
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//装配产能的beId
		IStandardLcp zpcnLcp = iLcpFactory.createLcpByBEId("10d95a10-1001-42f0-83d0-a5a52db63477");
		EntityFilter filter = new EntityFilter();
		//自动线数据
		FilterCondition condition = new FilterCondition(0, "MomLineType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		filter.addFilterCondition(condition);
		List<IEntityData> query = zpcnLcp.query(filter);
		List<AssemblyWeldingData> res = new ArrayList<>();
		if (query.size()>0){
			for (IEntityData data : query){
				AssemblyWeldingData processDataVo = new AssemblyWeldingData();
				//创建时间
				if (data.getValue("MomCreateEdit")!=null){
					processDataVo.setCreateTime((Date) ((IUdtData)data.getValue("MomCreateEdit")).getValue("CreatedOn"));
				}
				//创建人
				if (data.getValue("MomCreateEdit")!=null){
					processDataVo.setCreateBy(((IUdtData)data.getValue("MomCreateEdit")).getValue("CreatedBy").toString());
				}
				//最低管圈范围
				if (data.getValue("MomLowerLimitTurns")!=null){
					processDataVo.setMinCoilNum(Double.valueOf( data.getValue("MomLowerLimitTurns").toString()));
				}
				//最高管圈范围
				if (data.getValue("MomUpperLimitTurns")!=null){
					processDataVo.setMaxCoilNum(Double.valueOf( data.getValue("MomUpperLimitTurns").toString()));
				}
				//7跨装焊屏数
				if (data.getValue("MomWeldingScreensNumber")!=null){
					processDataVo.setSevenSpanAssemblyWeldingScreenNum(Integer.valueOf( data.getValue("MomWeldingScreensNumber").toString()));
				}
				//单头焊接时间
				if (data.getValue("MomSingleScreenTime")!=null){
					processDataVo.setProcessOneTime(Integer.valueOf( data.getValue("MomSingleScreenTime").toString()));
				}
				//壁厚最小值比较符
				if (data.getValue("MomLowerLimitOperator")!=null){
					processDataVo.setMinCoilNumComparator(Integer.valueOf( data.getValue("MomLowerLimitOperator").toString()));
				}
				//壁厚最大值比较符
				if (data.getValue("MomUpperLimitOperator")!=null){
					processDataVo.setMaxCoilNumComparator(Integer.valueOf( data.getValue("MomUpperLimitOperator").toString()));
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
	public void pushingData(List<AssemblyWeldingData> list ) throws UnsupportedEncodingException {
		String url = "http://10.81.132.32:8104/zyw-aps/apsSynchronous/synchronousAssemblyWeldingData";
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