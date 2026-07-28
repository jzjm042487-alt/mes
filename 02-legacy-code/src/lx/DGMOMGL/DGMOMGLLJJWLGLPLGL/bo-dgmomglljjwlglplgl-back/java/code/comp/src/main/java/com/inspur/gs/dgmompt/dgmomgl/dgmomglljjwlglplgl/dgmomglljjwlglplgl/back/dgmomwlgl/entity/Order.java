package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/7/6$
 * @see
 */
@Data
public class Order {
    private String jobnumber;//工号
    private String partorderplanid;//部件计划id
    private String cid;
    private String partsdrawingnumber;//部件图号
    private BigDecimal qty;//库存
    private String id;
    private String componentdrawingnumber;//零件图号
    private String componentdrawingname;//零件名称
    private String mommaterial;//材质
    private String momwallthickness;//壁厚
    private String momdiameter;//外径
    private String mommaterialclasses;//物料类别
    private String momcuttingsize;//下料尺寸
    private String momprocessremarks;//工艺备注
    private String partsdrawingname;//部件名称
    private String mombendnumber;//弯管数量
    private String mombendradius;//弯管半径
    private BigDecimal finishednum;//已报数量
    private String productionstatus;//派工单生产状态-0: 未开工,1: 已开工,2: 已完工,11: 已暂停,4: 关闭,12: 结束,
    private String batchComponentorderId;//零件订单分批ID
    private String processserialnumber;//工序序号
    /**
     * 材质
     */
    private String mrl;
    /**
     * 工序信息
     */
    private String processinfo;
    /**
     * 长度
     */
    private String len;
    /**
     * 合计工时
     */
    private BigDecimal basetotalmanhour;
    /**
     * 合计工时
     */
    private String hjgs;
    /**
     * 报工工时
     */
    private String bggs;
    /**
     * 执行班组
     */
    private String executiveteam;
    /**
     * 派工班组id
     */
    private String teamids;
    private String begindate;
    private String enddate;
    /**
     * 剩余数量
     */
    private BigDecimal surplusnumber;
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 工序内容
     */
    private String processcontent;
    /**
     *  报工人员ids
     */
    private String reportuserids;
    /**
     * 协作人员ids
     */
    private String cooperationuserids;
    /**
     * 规格
     */
    private String specification;
    /**
     * 项目名称
     */
    private String projectname;
    /**
     * 流程号
     */
    private String batchno;
    /**
     * 单件工时
     */
    private String djgs;
    /**
     * 准结工时
     */
    private String zjgs;
    private List<OrderReportDetail> reportDetailList;
    /**
     * 检查人
     */
    private String qualityinspectors;
    /**
     * 104质检报工状态(0:未检查,1:检查中,2:检查完成)
     */
    private String qcTaskStatus;
    /**
     * 104质检当前报工人(多个userId逗号隔开)
     */
    private String qcCurrentUsers;
    private String adjustSerialNumber;
    /**
     * 材料规格
     */
    private String clgg;
    /**
     * 材料牌号
     */
    private String clph;
    /**
     * 产品工作号
     */
    private String cpgzh;
    /**
     * 产品名称
     */
    private String cpmc;
    /**
     * 件号
     */
    private String jh;
    /**
     * 工种
     */
    private String momgz;
    /**
     * 工装图号
     */
    private String momgzth;
    /**
     * 设备
     */
    private String momsb;
    /**
     * 支撑文件及焊材
     */
    private String momzcwjandhc;
    /**
     * 修订号
     */
    private String xdh;
    /**
     * 下料尺寸
     */
    private String xlcc;
    /**
     * 控制点
     */
    private String qcpointtype;
    /**
     * 可开工状态  0：否   1：是
     */
    private String canStartStatus;
    /**
     * 焊接方法
     */
    private String weldingMethod;
    /**
     * 主焊工
     */
    private String mainWelder;
    /**
     * 辅助焊工
     */
    private String auxiliaryWelder;
    /**
     * 备注
     */
    private String remark;
    /**
     * 附件id
     */
    private String attachmentId;
    /**
     * 检验编号
     */
    private String inspectionNumber;
    /**
     *文件号
     */
    private String momfilenumbers;
    /**
     * 检查备注
     */
    private String checkRemark;
    /**
     * 报检次数
     */
    private BigDecimal inspectionTime;
    /**
     * 驳回原因
     */
    private String reason;
    /**
     * 已补加工时
     */
    private BigDecimal additionalmanhour;
    /**
     * 总工时
     */
    private BigDecimal totalmanhours;
    /**
     * 总工时
     */
    private String zgs;
    /**
     * 已补加工时
     */
    private String ybjgs;
    private String momworkshopld;
    /**
     * 厂商
     */
    private String mommanufacturer;
    /**
     * 顺序号
     */
    private BigDecimal seqNum;
    /**
     * 仓库id
     */
    private String momwarehouseid;
    /**
     * 焊材牌号
     */
    private String weldname;
    /**
     * 焊缝id
     */
    private String weldSeamID;
    /**
     * 人员关联仓库列表
     */
    List<WareHouse> wareHouseList;
    /**
     * 焊材规格
     */
    private String weldspecifications;
    /**
     * 外协外委计划明细id
     */
    private String outsouringplandetailid;
    /**
     * 报检时间
     */
    private String inspectiondate;
    /**
     * 报工时间
     */
    private String reporttime;
    /**
     * 实物检查人员
     */
    private String physicalcheckuser;
    /**
     * 实物检查时间
     */
    private String physicalchecktime;
    /**
     * 报检人/
     */
    private String momby2;
    /**
     * 报检人电话
     */
    private String mobilephone;
    /**
     * 报工人员
     */
    private String reportingworker;
    /**
     * 准结工时
     */
    private BigDecimal quasimanhour;
    /**
     * 单件工时
     */
    private BigDecimal singlemanhour;
    /**
     * 班次id
     */
    private String teamclasses;
    /**
     * 派工单明细id
     */
    private String detailid;
    /**
     * 班组id
     */
    private String teamid;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 派工单明细报工状态
     */
    private String reportstatus;
    /**
     *
     * 报检备注
     */
    private String inspectionRemark;
    /**
     * 派工备注
     */
    private String dispatchRemark;
    /**
     * 下料尺寸
     */
    private String blankSize;
    /**
     * 执行人员
     */
    private String executor;
    /**
     * 焊缝数量
     */
    private BigDecimal weldsNumber;
    private List<String>  weldNoList;
    private String  weldNos;
    /**
     * 拆分前的工序序号
     */
    private String oldprocessserialnumber;
    /**
     * 焊缝编码
     */
    private String weldNo;
    private String momby4;
    /**
     * 是否跳序  0：否  1：是
     */
    private String momby5;
    /**
     * 补交报检原因
     */
    private String momby6;
    /**
     * 是否已拆分（0：否，1：是）
     */
    private String momby7;
    /**
     * 是否冻结（0：否  1：是）
     */
    private String isFreeze;
    private String momcodenumber;
    /**
     * 是否报检
     */
    private String isInspection;
    /**
     * 资质要求
     */
    private String welderQuality;
    /**
     * 母材图号
     */
    private String parentDrawing1;
    /**
     * 子材图号
     */
    private String parentDrawing2;
    /**
     * 母材材质
     */
    private String baseMetal1Grade;
    /**
     * 子材材质
     */
    private String baseMetal2Grades;
    /**
     * 母材规格
     */
    private String material1spec;
    /**
     * 子材规格
     */
    private String material2spec;
    /**
     * 是否临改
     */
    private String momby12;
    /**
     * 部件类型
     */
    private String momparttype;
    /**
     * 工序编码
     */
    private String processno;
    /**
     * 派工单生产类型(1手动派工（工艺工序）,2:APS，3:外协，4：外委,5:焊接)-1: 手动派工,2: 外协,3: 外委,4: 焊接,5: 固定焊手动生成,6: 工段计划自动生成,7: 外协外委,8: 厂内外协,9: 厂内外委,10: 厂内外协外委,
     */
    private String dispatchType;
    /**
     * 派工备注
     */
    private String dispatchComment;
    /**
     * 排料状态
     */
    private String layoutStatus;
}
