package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author fgm
 * @create 2023-06-10 11:11
 */

@Data
@TableName(value = "CAPP_ROUTE_FLOW_IF")
public class RouteFlowJK {

    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    private String GID;
    /**
     * 部件GUID
     */
    private String BJGUID;
    /**
     * CAPP工艺文件GUID
     */
    private String FILEGUID;
    /**
     * CAPP工艺文件ID
     */
    private String FILEID;
    /**
     * CAPP工艺文件代号
     */
    private String CODE;
    /**
     * CAPP工艺文件版本
     */
    private String CAPPREVISION;
    /**
     * 所属零件GUID
     */
    private String SSLJGUID;
    /**
     * 所属零件代号
     */
    private String SSLJDH;
    /**
     * 所属零件版本
     */
    private String SSLJBB;
    /**
     * 所属部件GUID
     */
    private String SSBJGUID;
    /**
     * 所属部件代号
     */
    private String SSBJDH;
    /**
     * 所属部件版本
     */
    private String SSBJBB;
    /**
     * 文件名称
     */
    private String WJMC;
    /**
     * 零件图号
     */
    private String LJTH;
    /**
     * 零件编码
     */
    private String LJBM;
    /**
     * 零件名称
     */
    private String LJMC;
    /**
     * 版本
     */
    private String BB;
    /**
     * 修订号
     */
    private String XDH;
    /**
     * 件号
     */
    private String JH;
    /**
     * 序号
     */
    private String XH;
    /**
     * 工序编码
     */
    private String GXBM;
    /**
     * 工序名称
     */
    private String GXMC;
    /**
     * 工序内容
     */
    private String GXNR;
    /**
     * 设备
     */
    private String SB;
    /**
     * 工种
     */
    private String GZ;
    /**
     * 工装图号
     */
    private String GZTH;
    /**
     * 控制点1
     */
    private String KZD1;
    /**
     * 控制点2
     */
    private String KZD2;
    /**
     * 控制点3
     */
    private String KZD3;
    /**
     * 单件工时
     */
    private String DJGS;
    /**
     * 合计工时
     */
    private String HJGS;
    /**
     * 准结工时
     */
    private String ZJGS;
    /**
     * 下料尺寸
     */
    private String XLCC;
    /**
     * 创建人
     */
    private String CREATE_ID;
    /**
     * 创建时间
     */
    private Date CREATE_DATE;
    /**
     * 修改人
     */
    private String MODIFY_ID;
    /**
     * 修改时间
     */
    private Date MODIFY_DATE;
    /**
     * 激活标识(0激活1冻结)
     */
    private Integer IS_ACTIVE;
    /**
     * 删除标识(0未删除1删除)
     */
    private Integer IS_DELETE;

    private String DELETED;
    /**
     * 工厂GID
     */
    private String DATA_ROLE;
    /**
     * 工作中心 GID
     */
    private String DATA_ROLE1;
    /**
     * 工作中心层级权值
     */
    private String DATA_ROLE2;
    /**
     * 预留字段1
     */
    private String UDA1;

    /**
     * 预留字段2
     */
    private String UDA2;

    /**
     * 预留字段3
     */
    private String UDA3;

    /**
     * 预留字段4
     */
    private String UDA4;

    /**
     * 预留字段5
     */
    private String UDA5;

    /**
     * 备用字段6
     */
    private String UDA6;

    /**
     * 备用字段7
     */
    private String UDA7;

    /**
     * 备用字段8
     */
    private String UDA8;

    /**
     * 备用字段9
     */
    private String UDA9;

    /**
     * 备用字段10
     */
    private String UDA10;

    /**
     * 备用字段1编码
     */
    private String UDA1C;

    /**
     * 备用字段1名称
     */
    private String UDA1N;

    /**
     * 备用字段2编码
     */
    private String UDA2C;

    /**
     * 备用字段2名称
     */
    private String UDA2N;

    /**
     * 备用字段3编码
     */
    private String UDA3C;

    /**
     * 备用字段3名称
     */
    private String UDA3N;

    /**
     * 备用字段4编码
     */
    private String UDA4C;

    /**
     * 备用字段4名称
     */
    private String UDA4N;

    /**
     * 备用字段5编码
     */
    private String UDA5C;

    /**
     * 备用字段5名称
     */
    private String UDA5N;

    /**
     * 记录序号
     */
    private String JLXH;

    /**
     * 车间
     */
    private String CJ;

    /**
     * 产品工作号
     */
    private String CPGZH;

    /**
     * 产品名称
     */
    private String CPMC;

    /**
     * 数量
     */
    private String SL;

    /**
     * 材料牌号
     */
    private String CLPH;

    /**
     * 材料规格
     */
    private String CLGG;

    /**
     * 部件名称
     */
    private String BJMC;

    /**
     * 支撑文件及焊材
     */
    private String ZCMJ;


    /**
     * 实动单件
     */
    private String SDDJ;

    /**
     * 实动合计
     */
    private String SDHJ;

    /**
     * 实动准结
     */
    private String SDZJ;




}
