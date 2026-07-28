package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjbom.dgmomglfgmjcsjbom.front.dgfgmbomglz_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class BomSelectQVOAction extends BeforeQueryAction {

	public BomSelectQVOAction(QueryContext context){
		super(context);
	}

	/**
	 * bom查询前对查询的数据进行处理；
	 */
	@Override
	public void execute() {
		EntityFilter filter = getQueryContext().getFilter();
		int size = filter.getFilterConditions().size();
		if (size > 0) {
			ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
			for (FilterCondition condition : filterConditions) {
				String filterNode = condition.getFilterField();
				String value = condition.getValue();
				condition.setRBracketCount(0);
				condition.setlBracketCount(0);
				condition.setCompare(ExpressCompareType.Like);
				System.out.println(filterNode+"=================================="+value);
			}
		}



//		if (size > 0) {
//			filterCondition = new FilterCondition(0,"MomEncode", ExpressCompareType.Equal,momEncode,0, ExpressRelationType.And, ExpressValueType.Bql);
//		} else {
//			filterCondition = new FilterCondition(0,"MomEncode",ExpressCompareType.Equal,momEncode,0,ExpressRelationType.Empty,ExpressValueType.Bql);
//		}
//		filter.getFilterConditions().add(0,filterCondition);


//		ArrayList<IEntityData> iEntityDataArrayList = getQueryContext().getQueryResult();
//		for (IEntityData iEntityData : iEntityDataArrayList) {
//			System.out.println(iEntityData.getValue("Ssbjdh"));
//			if(iEntityData.getValue("Ssbjdh") != null){
//				String[] ssbjdhs = iEntityData.getValue("Ssbjdh").toString().split("/");
//				iEntityData.setValue("Ssbjdh",ssbjdhs[0]);
//			}
//
//		}



	}
}











/**
	    Gid	          varchar2	 	 	主键
		Bjguid	      varchar2	 	 	 	部件guid
		Fileguid	  varchar2	 	 	 	capp工艺文件guid
		Fileid	      varchar2	 	 	 	capp工艺文件id
		Code	      varchar2	 	 	 	capp工艺文件代号
		CappreVision	varchar2	 	 	 	capp工艺文件版本
		Ssljguid	    varchar2	 	 	 	所属零件guid
		Ssljdh	        varchar2	 	 	 	所属零件代号
		Ssljbb	        varchar2	 	 	 	所属零件版本
		Ssbjguid	    varchar2	 	 	 	所属部件guid
		Ssbjdh	        varchar2	 	 	 	所属部件代号
		Ssbjbb	        varchar2	 	 	 	所属部件版本
		Wjmc	        varchar2	 	 	 	文件名称
		ljqdth	        varchar2	 	 	 	零件清单图号
		Bb	            varchar2	 	 	 	版本
		Xdh	            varchar2	 	 	 	修订号
		Cj	            varchar2	 	 	 	车间
		Xh	            varchar2	 	 	 	序号
		Gxbm	        varchar2	 	 	 	工序编码
		Gxmc	        varchar2	 	 	 	工序名称
		Gzl	            varchar2	 	 	 	工作量
		Dw	            varchar2	 	 	 	单位
		Sb	            varchar2	 	 	 	设备
		Gz	            varchar2	 	 	 	工种
		Kzd	            varchar2	 	 	 	控制点
		Djgs	        varchar2	 	 	 	单件工时
		Hjgs	        varchar2	 	 	 	合计工时
		Zjgs	        varchar2	 	 	 	准结工时
		Gzth	        varchar2	 	 	 	工装图号
		ZcwjhJhc	    varchar2	 	 	 	支撑文件号及焊材
		Create_id	    varchar2	32	0	 	 	创建人
		Create_date	    date	7	0	 	 	创建时间	sysdate
		Modify_id	    varchar2	32	0	 	 	修改人
		Modify_date	    date	7	0	 	 	修改时间
		Is_active	    number	1	0	 	 	激活标识(0激活1冻结)	0
		Is_delete	    number	1	0	 	 	删除标识(0未删除1删除)	0
		Deleted	        varchar2	32	0
		Data_role	varchar2	32	0	 	 	工厂gid	'-1'
		Data_role1	varchar2	32	0	 	 	工作中心 gid	-1
		Data_role2	varchar2	32	0	 	 	工作中心层级权值	0
		Uda1	varchar2	50	0	 	 	预留字段1
		Uda2	varchar2	50	0	 	 	预留字段2
		Uda3	varchar2	50	0	 	 	预留字段3
		Uda4	varchar2	50	0	 	 	预留字段4
		Uda5	varchar2	50	0	 	 	预留字段5
		Uda6	varchar2	50	0	 	 	备用字段6
		Uda7	varchar2	50	0	 	 	备用字段7
		Uda8	varchar2	50	0	 	 	备用字段8
		Uda9	varchar2	50	0	 	 	备用字段9
		Uda10	varchar2	50	0	 	 	备用字段10
		Uda1c	varchar2	100	0	 	 	备用字段1编码
		Uda1n	varchar2	100	0	 	 	备用字段1名称
		Uda2c	varchar2	100	0	 	 	备用字段2编码
		Uda2n	varchar2	100	0	 	 	备用字段2名称
		Uda3c	varchar2	100	0	 	 	备用字段3编码
		Uda3n	varchar2	100	0	 	 	备用字段3名称
		Uda4c	varchar2	100	0	 	 	备用字段4编码
		Uda4n	varchar2	100	0	 	 	备用字段4名称
		Uda5c	varchar2	100	0	 	 	备用字段5编码
		Uda5n	varchar2	100	0	 	 	备用字段5名称
		Jlxh	varchar2	 	 	 	记录序号
		Cpgzh	varchar2	 	 	 	产品工作号
		Cpmc	varchar2	 	 	 	产品名称
		Jh	    varchar2	 	 	 	件号
		Ljmc	varchar2	 	 	 	-零件名称
		Cd	    varchar2	 	 	 	长度
		Clph	varchar2	 	 	 	材料牌号
		Clgg	varchar2	 	 	 	材料规格
		Sl	varchar2	 	 	 	数量
		Hk	varchar2	 	 	 	焊口
		R1	varchar2	 	 	 	r1
		R2	varchar2	 	 	 	r2
		R3	varchar2	 	 	 	r3
		Y1	varchar2	 	 	 	y1
		Y2	varchar2	 	 	 	y2
		Y3	varchar2	 	 	 	y3


*/



















