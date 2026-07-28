package com.yuejun.springboot.fgmjk.WeldingTaskWT;

import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskEntrustPushQuery;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskPartOrderQuery;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskWeldTreeQuery;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 焊接探伤任务
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class WeldingTaskWTController {

    @Autowired
    private WeldingTaskWTServiceImpl weldingTaskWTServiceImpl;

    /**
     * 查询工号、部件号、部件订单ID、部件名称、项目名称、项目时间（分页）
     * <p>搜索条件：工号、部件号（均可为空，模糊匹配）；项目计划年 SEARCHYEAR、月 SEARCHMONTH（均可为空，按 MOMPROJECTPLAN 精确匹配）</p>
     * <p>分页：limitlength 每页条数，startpage 页码（从 1 开始）</p>
     * <p>SQL 字段含义：</p>
     * <p>JOBNUMBER：工号</p>
     * <p>PARTDRAWINGNUMBER：部件号（部件图号）</p>
     * <p>PARTORDERID：部件订单ID</p>
     * <p>MOMPARTSDRAWINGNAME：部件名称</p>
     * <p>MOMPROJECTNAME：项目名称</p>
     * <p>MOMBY2：批次号</p>
     * <p>MOMPROJECTPLAN：项目时间</p>
     */
    @PostMapping("/WeldingTaskWT/queryPartOrderInfo/{limitlength}/{startpage}")
    @ResponseBody
    public AjaxResult queryPartOrderInfo(@RequestBody WeldingTaskPartOrderQuery query,
                                         @PathVariable("limitlength") Integer limitlength,
                                         @PathVariable("startpage") Integer startpage) {
        return weldingTaskWTServiceImpl.queryPartOrderInfo(query, limitlength, startpage);
    }



    /**
     * 根据部件ID查询焊缝父子结构（仅固定焊对接焊缝，按零件图号 + 批次号分组）。
     * <p>分组键 = COMPONENTDRAWINGNUMBER + hf.MOMBY2（批次号），同一零件图号不同批次会拆分为多个父节点。</p>
     * <p>SQL 主要条件：</p>
     * <p>PARTORDERID：部件订单ID（必填）</p>
     * <p>PDRAWINGNUMBER：零件图号（可选，模糊匹配，对应 wt.COMPONENTDRAWINGNUMBER）</p>
     * <p>WELDTYPENAME = 固定焊对接焊缝</p>
     * <p>hfm.MOMDATASTATE = 0、hf.MOMDATASTATE = 0（仅有效数据）</p>
     * <p>SQL 字段含义（父节点）：</p>
     * <p>PDRAWINGNUMBER：零件图号（分组键之一，来源 wt.COMPONENTDRAWINGNUMBER）</p>
     * <p>MOMBY2：批次号（分组键之一，来源 hf.MOMBY2）</p>
     * <p>BASEMETAL / BASEMETALDIAMETER / BASEMETALTHICKNESS：母材材质/外径/壁厚</p>
     * <p>SONMETAL / SONMETALDIAMETER / SONMETALTHICKNESS：子材材质/外径/壁厚</p>
     * <p>FLAWNODE：探伤方点</p>
     * <p>FLAWTYPE：探伤方法</p>
     * <p>QCFORMTEMPLATENAME：探伤表单</p>
     * <p>QCSTANDARDNAME：检验标准</p>
     * <p>WELDCOUNT：该分组下焊缝数量</p>
     * <p>SQL 字段含义（子节点）：</p>
     * <p>XH：序号（组内从 1 开始）</p>
     * <p>MOMWELDCODE：焊缝编号</p>
     * <p>MOMBY2：批次号</p>
     * <p>GROOVE：坡口形式</p>
     * <p>QUALIFIED：检验结果（0:合格,1:不合格,2:未检）</p>
     */
    @PostMapping("/WeldingTaskWT/queryWeldTreeByPartId")
    @ResponseBody
    public AjaxResult queryWeldTreeByPartId(@RequestBody WeldingTaskWeldTreeQuery query) {
        return weldingTaskWTServiceImpl.queryWeldTreeByPartId(query);
    }

    /**
     * 根据部件ID查询附件探焊缝据明细（分页）。
     * <p>不返回父子结构，直接返回平铺明细列表。</p>
     * <p>差异点：WELDTYPENAME 不再固定等于”固定焊对接焊缝”，而是从 103 车间探伤配置中获取焊缝类型集合。</p>
     * <p>分页：limitlength 每页条数，startpage 页码（从 1 开始）</p>
     */
    @PostMapping("/WeldingTaskWT/queryAttachmentFlawDetectWeldTreeByPartId/{limitlength}/{startpage}")
    @ResponseBody
    public AjaxResult queryAttachmentFlawDetectWeldTreeByPartId(@RequestBody WeldingTaskWeldTreeQuery query,
                                                                @PathVariable("limitlength") Integer limitlength,
                                                                @PathVariable("startpage") Integer startpage) {
        return weldingTaskWTServiceImpl.queryAttachmentFlawDetectWeldTreeByPartId(query, limitlength, startpage);
    }

    /**
     * 根据部件ID和指定焊缝类型查询探伤数据明细（分页）。
     * <p>前端传 WELDTYPENAME，SQL 按 DGMOMPTWELDQCTASK.WELDTYPENAME 精确匹配。</p>
     * <p>返回平铺明细列表，不再组装父子结构；结果按零件图号、焊缝编号排序，便于前端直接展示。</p>
     * <p>分页：limitlength 每页条数，startpage 页码（从 1 开始）</p>
     */
    @PostMapping("/WeldingTaskWT/queryWeldListByWeldTypeName/{limitlength}/{startpage}")
    @ResponseBody
    public AjaxResult queryWeldListByWeldTypeName(@RequestBody WeldingTaskWeldTreeQuery query,
                                                    @PathVariable("limitlength") Integer limitlength,
                                                    @PathVariable("startpage") Integer startpage) {
        return weldingTaskWTServiceImpl.queryWeldListByWeldTypeName(query, limitlength, startpage);
    }



    /**
     * 第三方系统推送射线委托数据（固定焊）
     * <p>前端仅传 WELDQCTASKID，多个以逗号分隔。</p>
     * <p>返回参数（主表）：</p>
     * <p>jobNo：工号</p>
     * <p>partName：部件名称</p>
     * <p>figureNumber：部件图号</p>
     * <p>entrustingUnit：委托单位（固定值 103）</p>
     * <p>componentFigureNumber：元件图号（默认空）</p>
     * <p>pipeLoopId：管圈ID（生产订单分批ID）</p>
     * <p>grooveType：坡口形式</p>
     * <p>repairStatus：返修状态</p>
     * <p>serialNo：流程号</p>
     * <p>weldingJoint：焊口数（按工号+部件图号+COMPONENTDRAWINGNUMBER 分组统计）</p>
     * <p>推送成功后按上述分组更新 DGMOMPTWELDQCTASK.DELEGATEISSUE=1（焊缝委托已下发）</p>
     * <p>remarkText：备注信息</p>
     * <p>creatorName：创建人</p>
     * <p>detailList：委托明细列表</p>
     * <p>返回参数（detailList 明细）：</p>
     * <p>momId：MOM探伤任务唯一ID</p>
     * <p>partFigureNumber：零件图号</p>
     * <p>weldNo：焊缝编号</p>
     * <p>material：母材材质</p>
     * <p>specification：母材规格</p>
     * <p>subMaterial：子材材质</p>
     * <p>subSpecification：子材规格</p>
     * <p>detectionStandard：探伤标准/级别</p>
     * <p>detectionMethod：探伤方式</p>
     * <p>surfaceDetectionRatio：探伤比例</p>
     * <p>detectionOccasion：探伤节点</p>
     */
    @PostMapping("/WeldingTaskWT/pushRayEntrustmentFixedWeld")
    @ResponseBody
    public AjaxResult pushRayEntrustmentFixedWeld(@RequestBody WeldingTaskEntrustPushQuery query) {
        return weldingTaskWTServiceImpl.pushRayEntrustmentFixedWeld(query);
    }






}
