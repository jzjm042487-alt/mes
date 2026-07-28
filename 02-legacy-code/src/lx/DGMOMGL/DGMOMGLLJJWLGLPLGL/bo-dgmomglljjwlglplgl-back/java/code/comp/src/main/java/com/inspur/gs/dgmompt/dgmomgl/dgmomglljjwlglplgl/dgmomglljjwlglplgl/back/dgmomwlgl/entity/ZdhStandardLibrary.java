package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 自动焊标准库
 */
@Data
public class ZdhStandardLibrary {
    /**
     * 自动焊id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 所需长度
     */
    private BigDecimal momrequiredlength;
    /**
     * 所需数量
     */
    private BigDecimal momrequirednumber;
    /**
     * 小屏形式
     */
    private String momsmallscreenform;
    /**
     * 拼屏形式
     */
    private String momsplicingscreenform;
    /**
     * 扁钢长度
     */
    private BigDecimal momflatsteellength;
    /**
     * 焊接长度
     */
    private BigDecimal momweldlength;
    /**
     * 节距
     */
    private BigDecimal momsectiondistance;
    /**
     * 气割形式
     */
    private String momgascuttingform;
    /**
     * 简图编号
     */
    private String momsketchno;
    /**
     * 简图id
     */
    private String momsketchid;
    /**
     * 是否成排弯
     */
    private String momisbending;
    /**
     * 合并长度
     */
    private BigDecimal mommergelength;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     *  弯曲方向
     */
    private String mombendingdirection;
    /**
     * 边沿扁钢
     */
    private String momedgeflatsteel;
    /**
     * 转序
     */
    private String momreorder;
    /**
     * 转序数量
     */
    private BigDecimal momreordernumber;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 零件名称
     */
    private String mompartname;
    /**
     * 拼屏组
     */
    private String momsplicingscreengroup;
    /**
     * 拼屏顺序
     */
    private BigDecimal momsplicingscreenorder;
    /**
     * 首扁钢
     */
    private BigDecimal momheadflatsteel;
    /**
     * 尾扁钢
     */
    private BigDecimal momtailflatsteel;
    /**
     * 屏数
     */
    private BigDecimal momscreennumber;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 手工装焊
     */
    private String momhandwelding;
    /**
     * 右节距
     */
    private BigDecimal momrightsectiondistance;
    /**
     * 备注
     */
    private String momremark;
    /**
     * 扁钢方位
     */
    private String momflatsteelbearing;
    /**
     * 扁钢位置1
     */
    private BigDecimal momflatsteelposition1;
    /**
     * 扁钢位置2
     */
    private BigDecimal momflatsteelposition2;
    /**
     * 焊接位置1
     */
    private BigDecimal momweldingposition1;
    /**
     * 焊接位置2
     */
    private BigDecimal momweldingposition2;
    /**
     * 焊接位置3
     */
    private BigDecimal momweldingposition3;
    /**
     * 焊接位置4
     */
    private BigDecimal momweldingposition4;
    /**
     * 斜率
     */
    private BigDecimal momslope;
    /**
     * 装配简图
     */
    private String momassemblysketch;
    /**
     * 基准端
     */
    private String momdatumterminal;
    /**
     * 成排弯端
     */
    private String mombendingend;
    /**
     *合并下料
     */
    private String mommergematerials;
    /**
     *合并数量
     */
    private BigDecimal mommergenumber;

    /**
     *合并前长度
     */
    private String momby3;
    private String momweldingattachmentid;
    private String momassemblyattachmentid;
    /**
     * 装配简图id
     */
    private String momassemblysketchid;
    private String diagramfileup;
    private String zpdiagramfileup;
    /**
     * 行号
     */
    private BigDecimal momlinenumber;
    /**
     * 列号
     */
    private BigDecimal momcolumnnumber;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    /**
     * 左侧倾斜方向
     */
    private String momlefttiltdirection;
    /**
     * 右侧倾斜方向
     */
    private String momrighttiltdirection;
    /**
     * 打孔信息
     */
    private String momholeinfo;
    private List<HoleInfo> holeInfoList;
    /**
     * 挖孔数量
     */
    private BigDecimal momholenumber;
    /**
     * 添加来源（0：画图  1：行添加）
     */
    private String source;
    /**
     * 编制状态
     *
     */
    private String momcompilationstatus;
    /**
     * 气割扁钢1
     */
    private BigDecimal momgascuttingflatsteel1;
    /**
     * 气割扁钢2
     */
    private BigDecimal momgascuttingflatsteel2;
    /**
     * 扁钢宽度
     */
    private BigDecimal momflatsteelwidth;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 左余量
     */
    private BigDecimal momleftmargin;
    /**
     * 右余量
     */
    private BigDecimal momrightmargin;
    /**
     * 上余量
     */
    private BigDecimal momuppermargin;
    /**
     * 下余量
     */
    private BigDecimal momlowermargin;
    /**
     * 设计长度
     */
    private BigDecimal momdesignlength;
    /**
     * 装配管 0或者null:否   1：是
     */
    private String isAssemblyPipe;
    /**
     * 缩进距离
     */
    private  String momindentationdistance;
    /**
     * 是否孔组件 0或者null:否   1：是
     */
    private String isholecomponent;
    private String momrootid;
    /**
     * 孔组件编号
     */
    private String momholeassemblyno;
    /**
     * 旋转
     */
    private BigDecimal rotate;
    /**
     *  图形是否翻转
     */
    private String flip;
    /**
     * 向（左/右）偏移
     */
    private String momoffsetdirection;
    /**
     * 间距值标记侧（左/右）
     */
    private String momspacingside;
    /**
     * 编组编号
     */
    private String momformationnumber;
    /**
     * 编组编码
     */
    private String momformationcode;
    /**
     * 图形数据
     */
    private String momgraphdata;
    /**
     * 管屏装配焊缝记录列表
     */
    private List<AssemblyWeldingRecord> weldingRecordList;
    /**
     * 数据项列表
     */
    private List<DgMomLxBlankingSheetBl> dataItemList;
    /**
     * 关联的自动焊数据
     */
    private List<DgMomLxBlankingSheetZdh> childList;
    /**
     * 对接焊口数
     */
    private BigDecimal buttweldjointcount;
    /**
     * 复制次大屏数据
     */
    private List<ZdhCopy> copydata;
    /**
     * 修改人
     */
    private String momcreateedit_lastchangedby;
    /**
     * 修改时间
     */
    private Date momcreateedit_lastchangedon;
}
