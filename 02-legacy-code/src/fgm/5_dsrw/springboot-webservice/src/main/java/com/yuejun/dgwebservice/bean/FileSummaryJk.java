package com.yuejun.dgwebservice.bean;

/**
 * @author fgm
 * @create 2023-06-09 15:15
 */

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
/**
 * 文件汇总数据
 */
@Data
@TableName(value = "CAPP_TNY_REQUIRE_IF")
public class FileSummaryJk extends Base {



    @TableField(exist = false)
    private String BJ_GUID;
    @TableField(exist = false)
    private String FILE_GUID;
    @TableField(exist = false)
    private String FILE_ID;
    @TableField(exist = false)
    private String CODE;
    @TableField(exist = false)
    private String CAPPRE_VISION;
    @TableField(exist = false)
    private String SSLJ_GUID;
    @TableField(exist = false)
    private String SSBJ_GUID;
    @TableField(exist = false)
    private String UDA1;
    @TableField(exist = false)
    private String UDA2;
    @TableField(exist = false)
    private String UDA3;
    @TableField(exist = false)
    private String UDA4;
    @TableField(exist = false)
    private String UDA5;
    @TableField(exist = false)
    private String UDA6;
    @TableField(exist = false)
    private String UDA7;
    @TableField(exist = false)
    private String UDA8;
    @TableField(exist = false)
    private String UDA9;
    @TableField(exist = false)
    private String UDA10;
    @TableField(exist = false)
    private String UDA1C;
    @TableField(exist = false)
    private String UDA2C;
    @TableField(exist = false)
    private String UDA3C;
    @TableField(exist = false)
    private String UDA4C;
    @TableField(exist = false)
    private String UDA5C;
    @TableField(exist = false)
    private String UDA1N;
    @TableField(exist = false)
    private String UDA2N;
    @TableField(exist = false)
    private String UDA3N;
    @TableField(exist = false)
    private String UDA4N;
    @TableField(exist = false)
    private String UDA5N;
    @TableField(exist = false)
    private String DELETED;
    @TableField(exist = false)
    private String DATA_ROLE;
    @TableField(exist = false)
    private String DATA_ROLE1;
    @TableField(exist = false)
    private String DATA_ROLE2;


    /**
     * 汇总文件名称
     */
    @TableField("SUMMARY_FILE_NAME")
    private String SUMMARY_FILE_NAME;

    /**
     * 部件图号
     */
    @TableField("PART_DRAWING_NUMBER")
    private String PART_DRAWING_NUMBER;

    /**
     * 版本
     */
    @TableField("VERSION")
    private String VERSION;

    /**
     * 修订号
     */
    @TableField("REVISE_NUMBER")
    private String REVISE_NUMBER;

    /**
     * 序号
     */
    @TableField("SERIAL_NUMBER")
    private String SERIAL_NUMBER;

    /**
     * 车间
     */
    @TableField("FARM")
    private String FARM;

    /**
     * 文件名称
     */
    @TableField("FILE_NAME")
    private String FILE_NAME;

    /**
     * 文件类型
     */
    @TableField("FILE_TYPE")
    private String FILE_TYPE;

    /**
     * 页数
     */
    @TableField("PAGE_NUMBER")
    private String PAGE_NUMBER;

    /**
     * 零件图号
     */
    @TableField("SPARE_DRAWING_NUMBER")
    private String SPARE_DRAWING_NUMBER;

    /**
     * 件号
     */
    @TableField("PIECE_NUMBER")
    private String PIECE_NUMBER;

    /**
     * 文件版本号
     */
    @TableField("FILE_VERSION_NUMBER")
    private String FILE_VERSION_NUMBER;

    /**
     * 文件修订号
     */
    @TableField("FILE_REVISE")
    private String FILE_REVISE;



    @TableField("IS_ACTIVE")
    private Integer IS_ACTIVE;


    @TableField("IS_DELETE")
    private Integer IS_DELETE;






}
