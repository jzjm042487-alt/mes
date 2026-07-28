package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.dgmomglljcsjjzdjdy.determinations;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bef.engine.entity.EngineRootAccessor;

import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.spi.action.determination.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.spi.action.determination.AbstractDetermination;
import com.inspur.edp.bef.api.action.determination.IDeterminationContext;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.bef.api.action.determination.IBeforeRetrieveDtmContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

public class DGMOMGLLJCSJJZDJDYDtmBeforeSave1Determination extends AbstractB4SaveDetermination {
	public DGMOMGLLJCSJJZDJDYDtmBeforeSave1Determination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		String id=getChange().getDataID();
		Integer grade=Integer.MAX_VALUE;
		IEntityData data = this.getData();
		String momtype = (String)data.getValue("MomType");
		String momGrade = (String)data.getValue("MomGrade");
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//价值等级定义的beId
		IStandardLcp priceLcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJCSJJZDJDY");
		ArrayList<FilterCondition> list2 = new ArrayList<>();
		FilterCondition filterCondition3 = new FilterCondition(0, "ID", ExpressCompareType.Equal,getChange().getDataID(), 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition filterCondition4 = new FilterCondition(0, "ID", ExpressCompareType.NotEqual,getChange().getDataID() , 0, ExpressRelationType.And, ExpressValueType.Value);

		list2.add(filterCondition3);

		EntityFilter filter2 = new EntityFilter();
		filter2.setFilterConditions(list2);
//		if(priceLcp.query(filter2).size()==0&&!isNumeric(momGrade)) {
//			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "等级请输入数字！", null,
//					ExceptionLevel.Warning, true);
//		}else if(priceLcp.query(filter2).size()==0&&isNumeric(momGrade)){
//
//		}
//		if (isNumeric(momGrade)){
//			grade = Integer.parseInt(momGrade);
//		}
			EntityFilter filter = new EntityFilter();
			ArrayList<FilterCondition> list = new ArrayList<>();
			FilterCondition filterCondition = new FilterCondition(0, "MomNumber", ExpressCompareType.Equal, (String) data.getValue("MomNumber"), 0, ExpressRelationType.And, ExpressValueType.Value);
		  	list.add(filterCondition);
			list.add(filterCondition4);
			filter.addFilterConditions(list);
			List<IEntityData> return_data = priceLcp.query(filter);
			if ((return_data.size() >= 1&&priceLcp.query(filter2).size()>0)||(return_data.size() > 0&&priceLcp.query(filter2).size()==0)) {
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "存在相同数据！", null,
						ExceptionLevel.Warning, true);
			}
//			if (momtype.equals("0")&&isNumeric(momGrade)) {
//				data.setValue("MomGrade", intToRoman(grade));
//			}
//			if (momtype.equals("1")&&isNumeric(momGrade)) {
//				data.setValue("MomGrade", convertToChineseNumeral(momGrade));
//			}
			EntityFilter filter1 = new EntityFilter();
			ArrayList<FilterCondition> list1 = new ArrayList<>();
			FilterCondition filterCondition2 = new FilterCondition(0, "MomEffectiveWorkshop", ExpressCompareType.Equal,((AssociationInfo)data.getValue("MomEffectiveWorkshop")).getValue("MomEffectiveWorkshop").toString(), 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition filterCondition1 = new FilterCondition(0, "MomGrade", ExpressCompareType.Equal, (String) data.getValue("MomGrade"), 0, ExpressRelationType.And, ExpressValueType.Value);

		    list1.add(filterCondition1);
			list1.add(filterCondition2);
			list1.add(filterCondition4);
			filter1.addFilterConditions(list1);
			List<IEntityData> return_data1 = priceLcp.query(filter1);
			if((return_data1.size() >= 1&&priceLcp.query(filter2).size()>0)||(return_data1.size() > 0&&priceLcp.query(filter2).size()==0)){
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "该类型下已存在该等级！", null,
						ExceptionLevel.Warning, true);
			}


	}
	public static boolean isNumeric(String str){
		Pattern pattern = Pattern.compile("[0-9]*");
		return pattern.matcher(str).matches();
	}
	private String intToRoman(int num) {
		int[] values={1000,900,500,400,100,90,50,40,10,9,5,4,1};
		String[] romans={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<values.length;i++){
			while(num>=values[i]){
				num=num-values[i];
				sb.append(romans[i]);
			}
		}
		return sb.toString();
	}
	private String convertToChineseNumeral(String num) {
		if (num.equals("10")) {
			return "十";
		} else if (num.equals("1")) {
			return "一";
		}
    String[] digits = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
		String[] units = {"", "十", "百", "千", "万"};
		String result = "";

		for (int i = 0; i < num.length(); i++) {
			Integer digit = Integer.parseInt(String.valueOf(num.charAt(i)));
			String unit = units[num.length() - i - 1];
			if (digit == 0) {
				// 当前数字为0时不需要输出汉字，但需要考虑上一个数字是否为0，避免出现连续的零
				if (!String.valueOf(result.charAt(result.length() - 1)).equals("零")) {
					result += '零';
				}
			} else {
				result += digits[digit] + unit;
			}
		}
		// 对于一些特殊的数字，如10、100等，需要在最前面加上“一”
		if (String.valueOf(result.charAt(0)).equals("一") ) {
			result = result.substring(1, result.length());
		} else if (String.valueOf(result.charAt(0)).equals("百")) {
			result = "一" + result;
		} else if (String.valueOf(result.charAt(0)).equals("千")) {
			result = "一" + result;
		}
		return result;
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}