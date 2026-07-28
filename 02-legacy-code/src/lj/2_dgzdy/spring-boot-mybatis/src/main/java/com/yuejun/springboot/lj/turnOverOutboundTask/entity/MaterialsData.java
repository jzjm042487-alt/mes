package com.yuejun.springboot.lj.turnOverOutboundTask.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuejun.springboot.lj.util.IsUse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@ApiModel("料单数据实体")
@Data
public class MaterialsData {
    /**
     * id
     */
    private String ID;

    /**
     * 材质
     */

    private String MOMMATERIAL;

    /**
     * 部件图号
     */

    private String MOMPARTDRAWNO;

    /**
     * 零件图号
     */

    private String MOMCOMPDRAWNO;

    /**
     * 工序
     */

    private String MOMPROCESS;

    /**
     * 工号
     */

    private String MOMJOBNUMBER;

    /**
     * 规格
     */

    private String MOMSPECIFICATIONS;

    /**
     * 长度
     */

    private BigDecimal MOMLENGTH;

    /**
     * 合并长度
     */
    private BigDecimal MOMMERGEDLENGTH;
    /**
     * 接长形式
     */

    private String MOMFORM;
    /**
     * 左倒角
     */

    private String MOMLEFTCHAMFER;
    /**
     * 右倒角
     */

    private String MOMRIGHTCHAMFER;
    /**
     * 转序
     */

    private String MOMCONVERSIONSEQ1;
    /**
     * 转序数量
     */

    private BigDecimal MOMCONVERQTY;
    /**
     * 已转数
     */

    private BigDecimal MOMHASCONVERQTY;
    /**
     * 待转数
     */

    private BigDecimal MOMUNCONVERQTY;
    /**
     * 库存数
     */

    private BigDecimal MOMSTOCKQTY;
    /**
     * 任务数
     */

    private BigDecimal QTY;
    /**
     * ids
     */
    private String IDS;
    /**
     * 行
     */
    private BigDecimal R;
    /**
     * 合并ids
     */
    private List<String> idArr;
    /**
     * 合并量
     */
    private List<Integer> qtys;
    /**
     * 取料仓
     */
    private String qlc;
    /**
     * 目的仓
     */
    private String mdc;

    /**
     * 下发状态
     */
    private String MOMSTATUS;
    /**
     * 物料名称
     */
    private String materialname;
    /**
     * 管段属性
     */
    private String pipeProperty;
}
