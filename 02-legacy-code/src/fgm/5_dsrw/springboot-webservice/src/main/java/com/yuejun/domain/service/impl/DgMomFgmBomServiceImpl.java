package com.yuejun.domain.service.impl;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomFgmBomMapper;
import com.yuejun.domain.service.*;
import com.yuejun.util.MathUtil;
import com.yuejun.util.StringUtilPlus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.io.Console;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-14 16:58
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmBomServiceImpl extends ServiceImpl<DgMomFgmBomMapper, DgMomFgmBom> implements DgMomFgmBomService {

    private static final Logger log = LoggerFactory.getLogger(DgMomFgmBomServiceImpl.class);

    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;

    @Autowired
    private DgMomFgmBomMapper dgMomFgmBomMapper;

    @Autowired
    private DgMomFgmBzComponentService dgMomFgmBzComponentService;

    @Autowired
    private DgMomFgmProcessRouteService dgMomFgmProcessRouteService;

    @Autowired
    private DgMomYjyFileNameMateService dgMomYjyFileNameMateService;


    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;

    @Autowired
    private PlatformTransactionManager transactionManager;


    /**
     * 零件清单转BOM表
     * <p>
     * 将未转化的零件清单（UDA9 为空）按部件（SSBJGUID）批量生成标准BOM记录，
     * 并建立各层级之间的父子关联（MOMPBOMID）。
     * <p>
     * 事务策略：方法本身不开启外层事务（NOT_SUPPORTED），
     * 每个部件独立开启 REQUIRES_NEW 事务，成功则提交，失败则回滚，互不影响。
     *
     * @param cj         车间代码（如 "101"、"102"），用于判断特定零件类别的分批数量
     * @param drawing111 部件图号，为空时处理全部未转化的零件清单
     */
    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void componentListToBom(String cj, String drawing111) {
        // 每次最多处理 20 个部件，避免单次处理量过大
        int clcount = 100;
        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListWZH(clcount, cj, drawing111);
        if (!dgMomFgmComponentList.isEmpty()) {
            String uda9 = "已转化标准BOM";
            // 逐个部件处理，每个部件独立事务，失败不影响其他部件
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                String ssbjguid = dgMomFgmComponent.getSSBJGUID();
                TransactionStatus txStatus = null;
                try {
                    // 为当前部件开启独立事务（REQUIRES_NEW），失败时只回滚本次
                    DefaultTransactionDefinition def = new DefaultTransactionDefinition();
                    def.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
                    txStatus = transactionManager.getTransaction(def);
                    // 查询该部件下最大的非分数序号，用于后续跨车间序号偏移计算（ejcjm）
                    StringBuilder ljqdSql2 = new StringBuilder(" SELECT  " +
                            "  SEQNO   " +
                            " FROM  " +
                            "  DGMOMPTDGFGMCOMPONENT   " +
                            " WHERE  " +
                            "  SSBJGUID = '" + ssbjguid + "'   " +
                            "  AND ISDELETE = '0'   " +
                            "  AND SEQNO NOT LIKE '%/%'   " +
                            " ORDER BY  " +
                            "  TO_NUMBER( SEQNO, 9999 ) DESC  ");
                    List<DgMomFgmComponent> dgMomFgmComponentList8888 = dgMomFgmComponentService.findComponentListSql(ljqdSql2.toString());
                    // ejcjm：第二车间序号偏移量，含 G/F/X 标记的子件序号需加上此值以避免与第一车间冲突
                    Integer ejcjm = Integer.parseInt(dgMomFgmComponentList8888.get(0).getSEQNO());
                    String momlevelcode = "";
                    // dcmombomid：顶层部件的 BOM 唯一标识，升版时保持不变
                    String dcmombomid = UUID.randomUUID().toString();
                    List<DgMomFgmBom> dgMomFgmBomList = new ArrayList<>();
                    // 查询该部件下所有零件清单（按 ZJLXH 排序，第一条必须是顶层 SEQNO=0）
                    List<DgMomFgmComponent> dgMomFgmComponentList111 = dgMomFgmComponentService.findComponentListBySsbjguid222(ssbjguid);
                    if (!dgMomFgmComponentList111.isEmpty()) {
                        // ===== 第一步：匹配标准物料表，补全空字段并生成物料唯一键（UDA1） =====
                        // 匹配字段：图号、零件名称、材料、单重、直径、壁厚、长度、宽度、高度、厚度、零件类别
                        for (DgMomFgmComponent momFgmComponent11 : dgMomFgmComponentList111) {

                            //0.零件编码 CODE
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getCOMPCODE())) {
                                momFgmComponent11.setCOMPCODE("空");
                            }

                            //1.图号 DRAWING
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getDRAWING())) {
                                momFgmComponent11.setDRAWING("空");
                            }
                            //零件名称 COMPNAME
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getCOMPNAME())) {
                                momFgmComponent11.setCOMPNAME("空");
                            }
                            //材料 MRL
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getMRL())) {
                                momFgmComponent11.setMRL("空");
                            }
                            //单重 SINGLEWEIGHT
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getSINGLEWEIGHT())) {
                                momFgmComponent11.setSINGLEWEIGHT("0");
                            }
                            //直径 DIAMETER
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getDIAMETER())) {
                                momFgmComponent11.setDIAMETER("0");
                            }
                            //壁厚 WALLTHICK
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getWALLTHICK())) {
                                momFgmComponent11.setWALLTHICK("0");
                            }
                            //长度    LEN
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getLEN())) {
                                momFgmComponent11.setLEN("0");
                            }
                            //宽度 WIDTH
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getWIDTH())) {
                                momFgmComponent11.setWIDTH("0");
                            }
                            //高度 HEIGHT
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getHEIGHT())) {
                                momFgmComponent11.setHEIGHT("0");
                            }
                            //厚度 THICK
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getTHICK())) {
                                momFgmComponent11.setTHICK("0");
                            }
                            //零件类别 lJlb
                            if (StringUtilPlus.isEmpty(momFgmComponent11.getLJLB())) {
                                momFgmComponent11.setLJLB("空");
                            }
                            String componentCodeKey = ssbjguid != null && ssbjguid.contains("MX")
                                    ? momFgmComponent11.getCOMPCODE() + "dg"
                                    : "";
                            momFgmComponent11.setUDA1(
                                    componentCodeKey
                                            + momFgmComponent11.getDRAWING() + "dg"
                                            + momFgmComponent11.getCOMPNAME() + "dg"
                                            + momFgmComponent11.getMRL() + "dg"
                                            + momFgmComponent11.getSINGLEWEIGHT() + "dg"
                                            + momFgmComponent11.getDIAMETER() + "dg"
                                            + momFgmComponent11.getWALLTHICK() + "dg"
                                            + momFgmComponent11.getLEN() + "dg"
                                            + momFgmComponent11.getWIDTH() + "dg"
                                            + momFgmComponent11.getHEIGHT() + "dg"
                                            + momFgmComponent11.getTHICK() + "dg"
                                            + momFgmComponent11.getLJLB() + "dg");


                            Map<String, Object> column_map = new HashMap<>();
                            column_map.put("MOMBY1", momFgmComponent11.getUDA1());
                            DgMomFgmBzComponent dgMomFgmBzComponent = dgMomFgmBzComponentService.findLatestDgMomFgmBzComponentObject(column_map);
                            if (dgMomFgmBzComponent != null && dgMomFgmBzComponent.getID() != null) {
                                momFgmComponent11.setUDA5(dgMomFgmBzComponent.getID());
                            } else {
                                // 找不到物料则抛出异常，回滚当前部件的事务
                                throw new RuntimeException("物料信息不存在：" + momFgmComponent11.getUDA1());
                            }
                        }
                        // ===== 第二步：判断该部件 BOM 是否已存在（升版场景复用 MOMBJGUID） =====
                        String drawing = dgMomFgmComponentList111.get(0).getDRAWING();

                        String dc_compname = dgMomFgmComponentList111.get(0).getCOMPNAME();

                        StringBuilder sql = new StringBuilder(" SELECT    " +
                                "    BOM.MOMBJGUID     " +
                                " FROM    " +
                                "    DGMOMPTDGFGMBOM BOM    " +
                                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON BOM.MOMCOMPONENTGID = com.id     " +
                                " WHERE    " +
                                "    BOM.MOMDATASTATE = 0     " +
                                "    AND BOM.MOMLEVELCODE LIKE '______'     " +
                                "    AND com.DRAWING = '" + drawing + "' ");
                        List<DgMomFgmBom> dgMomFgmBomList1 = dgMomFgmBomMapper.findDgMomFgmBomIsExit(sql.toString());
                        // 已存在则复用原 MOMBJGUID，保持部件标识不变（升版场景）
                        String mombjguid = UUID.randomUUID().toString();
                        if (!dgMomFgmBomList1.isEmpty()) {
                            mombjguid = dgMomFgmBomList1.get(0).getMOMBJGUID();
                        }
                        // ===== 第三步：遍历零件清单，组装 BOM 行并计算层级码 =====
                        int i = 1;
                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList111) {
                            DgMomFgmBom dgMomFgmBom = new DgMomFgmBom();
                            // 按车间设置特定零件类别的分批/批量数
                            String mrl = momFgmComponent.getMRL();
                            String compname = momFgmComponent.getCOMPNAME();
                            String ljlb = momFgmComponent.getLJLB();
                            if (cj != null && !cj.equals("")) {
                                if (cj.contains("101") || cj.contains("201")) {
                                    if (mrl != null && compname != null) {
                                        if (mrl.contains("装配件") && compname.contains("集箱")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                        if (mrl.contains("装配件") && compname.contains("减温器")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                        if (mrl.contains("装配件") && compname.contains("管件")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                        if (mrl.contains("装配件") && compname.contains("安全阀")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                    }
                                    if (ljlb != null && !ljlb.equals("")) {
                                        if (ljlb.contains("筒身")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                    }
                                    if (ljlb != null && !ljlb.equals("")) {
                                        if (ljlb.equals("筒节")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                    }
                                    if (compname != null && !compname.equals("")) {
                                        if (compname.contains("筒身")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                    }
                                }
                            }


                            if (cj != null && !cj.equals("") && cj.contains("102")) {
                                if (ljlb != null && !ljlb.equals("")) {
                                    if (ljlb.contains("管屏") || ljlb.contains("管束") || ljlb.contains("管件")) {
                                        dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                        dgMomFgmBom.setMOMLOTQUANTITY("1");
                                    }
                                }
                            }


                            if (cj != null && !cj.equals("") && cj.contains("201")) {
                                if(dc_compname != null && !dc_compname.equals("") && dc_compname.contains("汽水分离器")){
                                    if (ljlb != null && !ljlb.equals("")) {
                                        if (ljlb.contains("汽水分离器")
                                                || ljlb.contains("筒身")
                                                || ljlb.contains("汽侧封头(装配件)")
                                                || ljlb.contains("汽侧封头")
                                                || ljlb.contains("水侧封头(装配件)")
                                                || ljlb.contains("水侧封头")) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                    }
                                    if (compname != null && !compname.equals("")) {
                                        if (compname.contains("汽水分离器")
                                                || compname.contains("筒身")
                                                || compname.contains("汽侧封头")
                                                || compname.contains("封头")
                                                || compname.contains("水侧封头")
                                        ) {
                                            dgMomFgmBom.setMOMBATCHQUANTITY("1");
                                            dgMomFgmBom.setMOMLOTQUANTITY("1");
                                        }
                                    }
                                }

                            }


                            // 填充 BOM 基本字段
                            dgMomFgmBom.setID(UUID.randomUUID().toString());
                            dgMomFgmBom.setVERSION(new Date());
                            dgMomFgmBom.setMOMCOMPONENTGID(momFgmComponent.getID());
                            dgMomFgmBom.setMOMCONVERSIONQUANTITY(Double.parseDouble(momFgmComponent.getQTY() == null ? "1.0" : momFgmComponent.getQTY()));
                            dgMomFgmBom.setMOMSSBJGUID(momFgmComponent.getSSBJGUID());
                            dgMomFgmBom.setMOMBJGUID(mombjguid); // 升版时不变
                            dgMomFgmBom.setMOMVERSIONNUMBER(momFgmComponent.getSSBJBB()); // BOM版本 = 所属部件版本
                            dgMomFgmBom.setMOMDATASTATE(0 + "");
                            dgMomFgmBom.setMOMCOMPONENTID(momFgmComponent.getUDA5());
                            dgMomFgmBom.setWLID(momFgmComponent.getWLID());
                            dgMomFgmBom.setGYLJQDID(momFgmComponent.getUDA7());

                            // 计算层级码（MOMLEVELCODE）
                            // 第一条（i==1）必须是顶层零件（SEQNO=0），否则数据异常跳出
                            String seqno = momFgmComponent.getSEQNO();
                            if (i == 1) {
                                if (seqno != null && !seqno.equals("0")) {
                                    System.out.println("数据异常，首条零件 SEQNO 不为 0，部件：" + ssbjguid);
                                    break;
                                }
                                if (seqno == null) {
                                    seqno = "0";
                                }
                            }
                            i++;
                            if (seqno.equals("0")) {
                                // 顶层零件：从 BOM 表取当前最大六位层级码 +1，初始值为 100001
                                dgMomFgmBom.setMOMBOMID(dcmombomid);
                                StringBuilder sql1 = new StringBuilder(" SELECT    " +
                                        "    max(TO_NUMBER( BOM.MOMLEVELCODE)) AS MOMLEVELCODE     " +
                                        "FROM    " +
                                        "    DGMOMPTDGFGMBOM BOM     " +
                                        "WHERE    " +
                                        "    BOM.MOMDATASTATE = 0     " +
                                        "    AND BOM.MOMLEVELCODE LIKE '______' ");
                                DgMomFgmBom dgMomFgmBom1 = dgMomFgmBomMapper.selectMaxLevels(sql1.toString());
                                if (dgMomFgmBom1 != null && dgMomFgmBom1.getMOMLEVELCODE() != null && !dgMomFgmBom1.getMOMLEVELCODE().equals("")) {
                                    momlevelcode = (Integer.parseInt(dgMomFgmBom1.getMOMLEVELCODE()) + 1) + "";
                                    dgMomFgmBom.setMOMLEVELCODE(momlevelcode);
                                } else {
                                    momlevelcode = "100001";
                                    dgMomFgmBom.setMOMLEVELCODE(momlevelcode);
                                }
                            } else {
                                // 子级零件：层级码 = 顶层码 + 各级序号（4位补零）
                                // 含 G/F/X 标记的跨车间子件，序号需加偏移量 ejcjm 避免与同部件其他车间冲突
                                dgMomFgmBom.setMOMBOMID(UUID.randomUUID().toString());
                                String levels = momlevelcode;
                                String[] split = momFgmComponent.getSEQNO().replaceAll("/", ",").replaceAll("-", ",").split(",");
                                String temp = "";
                                for (int j = 0; j < split.length; j++) {
                                    if (split[j].contains("G") || split[j].contains("F") || split[j].contains("X")) {
                                        temp = "";
                                        continue;
                                    } else {
                                        if (momFgmComponent.getSEQNO().contains("G")
                                                || momFgmComponent.getSEQNO().contains("F")
                                                || momFgmComponent.getSEQNO().contains("X")) {
                                            temp += String.format("%04d", Integer.parseInt(split[j]) + ejcjm);
                                        } else {
                                            temp += String.format("%04d", Integer.parseInt(split[j]));
                                        }
                                    }
                                }
                                levels += temp;
                                dgMomFgmBom.setMOMLEVELCODE(levels);
                            }
                            dgMomFgmBomList.add(dgMomFgmBom);
                        }
                        // BOM 行为空（如首条 SEQNO 异常导致 break），回滚空事务后跳过当前部件
                        if (dgMomFgmBomList.isEmpty()) {
                            transactionManager.rollback(txStatus);
                            continue;
                        }

                        // ===== 第四步：批量写入 BOM 记录，并建立层级父子关联 =====
                        saveBatch(dgMomFgmBomList);

                        // 将第二层（层级码末尾4位）的 MOMPBOMID 指向顶层 BOM（dcmombomid）
                        StringBuilder sql2 = new StringBuilder(" UPDATE DGMOMPTDGFGMBOM SET MOMPBOMID = '" + dcmombomid + "'    " +
                                " WHERE " +
                                "    MOMDATASTATE = 0     " +
                                "    AND MOMLEVELCODE LIKE '" + momlevelcode + "____'  ");
                        dgMomFgmBomMapper.updateBomInfo(sql2.toString());

                        // 处理三层及更深层级：查找 MOMPBOMID 未赋值的记录，逐条向上追溯父级 BOM
                        StringBuilder sql3 = new StringBuilder(" SELECT * FROM    " +
                                "    DGMOMPTDGFGMBOM BOM    " +
                                " WHERE    " +
                                "    BOM.MOMDATASTATE = 0     " +
                                "    AND BOM.MOMLEVELCODE LIKE '" + momlevelcode + "____%'    " +
                                "    and BOM.MOMPBOMID IS NULL ");
                        List<DgMomFgmBom> dgMomFgmBomList2 = dgMomFgmBomMapper.findDgMomFgmBomList(sql3.toString());
                        for (DgMomFgmBom dgMomFgmBom : dgMomFgmBomList2) {
                            String momlevelcode1 = dgMomFgmBom.getMOMLEVELCODE();
                            // 父级层级码 = 当前层级码去掉末尾 4 位
                            String substring = momlevelcode1.substring(0, momlevelcode1.length() - 4);
                            StringBuilder sql4 = new StringBuilder(" SELECT MOMBOMID FROM    " +
                                    "    DGMOMPTDGFGMBOM BOM " +
                                    " LEFT JOIN DGMOMPTDGFGMCOMPONENT COM ON BOM.MOMCOMPONENTGID = COM.ID    " +
                                    " WHERE    " +
                                    "    BOM.MOMDATASTATE = 0  AND COM.ISDELETE = 0 " +
                                    "    AND (instr( COM.SEQNO, 'G' ) = 0 AND instr( COM.SEQNO, 'F' ) = 0)    " +
                                    "    AND BOM.MOMLEVELCODE = '" + substring + "'");
                            DgMomFgmBom dgmomfgmbom = dgMomFgmBomMapper.findDgMomFgmBomObject(sql4.toString());
                            dgMomFgmBom.setMOMPBOMID(dgmomfgmbom.getMOMBOMID());
                        }
                        // 批量更新深层级的 MOMPBOMID
                        saveOrUpdateBatch(dgMomFgmBomList2);
                    }
                    // 标记该部件已转化完成，提交事务
                    dgMomFgmComponentService.batchUpdateComponentList1(uda9, ssbjguid);
                    transactionManager.commit(txStatus);
                } catch (Exception e) {
                    // 回滚当前部件的所有 DB 操作，不影响其他部件
                    if (txStatus != null && !txStatus.isCompleted()) {
                        transactionManager.rollback(txStatus);
                    }
                    e.printStackTrace();
                    System.out.println("解析异常，部件：" + ssbjguid + "，原因：" + e.getMessage());
                    // 在独立事务中标记该部件为异常状态（由 dgMomFgmComponentService 自身的 @Transactional 保证提交）
                    dgMomFgmComponentService.batchUpdateComponentList1("解析异常，请排查错误原因", ssbjguid);
                }
            }
        }

    }

    @Override
    public List<DgMomFgmBom> findBomList(int bomcount, String cj, String drawing) {

        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   *    " +
                " FROM   " +
                "   DGMOMPTDGFGMBOM    " +
                " WHERE   " +
                "   MOMSSBJGUID IN (   " +
                "   SELECT   " +
                "      *    " +
                "   FROM   " +
                "      ( SELECT MOMSSBJGUID FROM DGMOMPTDGFGMBOM bom WHERE bom.MOMDATASTATE = 0 AND MOMBY10 IS NULL " +
                "");

        sql.append(" AND MOMSSBJGUID IN (SELECT " +
                "  SSBJGUID " +
                " FROM " +
                "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
                " WHERE " +
                "   SUBSTR( FARM, 1, 3 ) = '" + cj + "' " +
                "   ");

        if (!StringUtilPlus.isEmpty(drawing)) {
            sql.append(" and DRAWING = '" + drawing + "' ");
        }
        sql.append(" AND SEQ_NO = '0') ");

        sql.append("GROUP BY MOMSSBJGUID ) ");
        sql.append("   WHERE   " +
                "   ROWNUM <= " + bomcount + "    " +
                "   ) ");
        return dgMomFgmBomMapper.findBomList(sql.toString());
    }

    @Override
    public void updateBomState(String momby10, String bomids) {
        dgMomFgmBomMapper.updateBomState(momby10, bomids);
    }

    @Override
    public void toUpdateBomType(String cj, String drawing) {

        //drawing = "72FS413MX";

        int bomcount = 2000000;
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  bom.*, " +
                "  com.DRAWING, " +
                "  com.SEQNO, " +
                "  com.SSBJDH  " +
                "FROM " +
                "  DGMOMPTDGFGMBOM bom " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.ID  " +
                "WHERE " +
                "  bom.MOMDATASTATE = 0  " +
                "  AND com.ISDELETE = 0  AND com.UDA9 != '解析异常，请排查错误原因'  " +
                //"  AND com.ssbjguid = '111J961MX-B' "+
                "  AND bom.MOMSSBJGUID IN " +
                "( SELECT * FROM ( SELECT MOMSSBJGUID FROM DGMOMPTDGFGMBOM WHERE MOMBY9 IS NULL ");
        sql.append(" AND MOMSSBJGUID IN (SELECT " +
                "  SSBJGUID " +
                " FROM " +
                "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
                " WHERE " +
                "   SUBSTR( FARM, 1, 3 ) = '" + cj + "' ");
        if (!StringUtilPlus.isEmpty(drawing)) {
            sql.append(" and DRAWING = '" + drawing + "'  ");
        }
        sql.append("  AND SEQ_NO = '0')  ");
        sql.append(" GROUP BY MOMSSBJGUID ) aa " +
                " WHERE ROWNUM <= " + bomcount + " )  and  ROWNUM <= 300000 ");
        List<DgMomFgmBom> momBomList = dgMomFgmBomMapper.findBomList(sql.toString());
        if (momBomList != null && momBomList.size() > 0) {

            for (DgMomFgmBom dgMomFgmBom : momBomList) {
                //System.out.println("================================"+dgMomFgmBom);
                String dc_drawing = dgMomFgmBom.getSSBJDH().split("/")[0].replaceAll("MX", "");
                ;
                if (dgMomFgmBom.getDRAWING() == null || dgMomFgmBom.getDRAWING().equals("")) {
                    continue;
                }
                if (dgMomFgmBom.getDRAWING().equals("无图")) {
                    //无图要特殊处理，判断是自制件无图还是借用件无图；
                    if (!dgMomFgmBom.getSEQNO().contains("/") && !dgMomFgmBom.getSEQNO().contains("-")) {
                        //本部件的零件，属于自制件
                        //自制件
                        dgMomFgmBom.setMOMBY9("0");
                    } else {
                        //特殊处理;
                        if (dgMomFgmBom.getSEQNO().contains("-")) {
                            //例如：14/4-5
                            String seq_no_p = dgMomFgmBom.getSEQNO().split("-")[0];
                            String momby9 = findPbomInfo(seq_no_p, dc_drawing, dgMomFgmBom);
                            dgMomFgmBom.setMOMBY9(momby9);
                        } else {
                            //例如：14/4
                            String seq_no_p = dgMomFgmBom.getSEQNO().split("/")[0];
                            String momby9 = findPbomInfo(seq_no_p, dc_drawing, dgMomFgmBom);
                            dgMomFgmBom.setMOMBY9(momby9);
                        }
                    }
                } else {
                    if (dgMomFgmBom.getDRAWING().equals(dgMomFgmBom.getSSBJDH().split("/")[0])) {
                        //自制件
                        dgMomFgmBom.setMOMBY9("0");
                    } else {
                        if (dgMomFgmBom.getDRAWING().contains(dc_drawing) && !dgMomFgmBom.getDRAWING().contains(".")) {
                            //自制件
                            dgMomFgmBom.setMOMBY9("0");
                        } else if (dgMomFgmBom.getDRAWING().contains(dc_drawing)
                                && dgMomFgmBom.getDRAWING().split("-")[0].equals(dc_drawing)) {
                            //自制件
                            dgMomFgmBom.setMOMBY9("0");
                        } else if (dgMomFgmBom.getDRAWING().contains("TG")
                                || dgMomFgmBom.getDRAWING().contains("DG")
                                || dgMomFgmBom.getDRAWING().contains("GB")
                                || dgMomFgmBom.getDRAWING().contains("JX")) {
                            //标准件
                            dgMomFgmBom.setMOMBY9("2");
                        } else {
                            //借用件
                            dgMomFgmBom.setMOMBY9("1");
                        }
                    }

                }
            }

            //根据ID主要更新MOMBY9
            if (momBomList != null && momBomList.size() > 0) {
//                for (DgMomFgmBom dgMomFgmBom : momBomList) {
//                    UpdateWrapper<DgMomFgmBom> updateWrapper = new UpdateWrapper<>();
//                    updateWrapper.eq("ID", dgMomFgmBom.getID());    // 假设根据id进行更新
//                    updateWrapper.set("MOMBY9", dgMomFgmBom.getMOMBY9());   // 设置要更新的字段1
//                    dgMomFgmBomMapper.update(null, updateWrapper);
//                }
                List<DgMomFgmBom> updateEntities = momBomList.stream()
                        .map(item -> {
                            DgMomFgmBom entity = new DgMomFgmBom();
                            entity.setID(item.getID());
                            entity.setMOMBY9(item.getMOMBY9());
                            return entity;
                        })
                        .collect(Collectors.toList());
                updateBatchById(updateEntities);
            }
            //saveOrUpdateBatch(momBomList);
        }

    }

    /**
     * 0:自制件
     * 1:借用件
     * 2:标准件
     */
    @Override
    public void toFindMomFileNumbers(String drawing111) {

//        drawing111 = "204N2423MX";

        if (drawing111 != null && !drawing111.equals("")) {
            //判断该部件是否是一体化部件，如果是，直接跳过；
            DgMomFgmPLMljqd dgMomFgmPLMljqd = dgMomFgmPLMljqdService.findByPartDrawing(drawing111);
            if (dgMomFgmPLMljqd != null) {
                System.out.println("一体化数据（文件号的获取逻辑与）");
                //根据部件图号,查询零件清单,按照物料ID进行分组
                List<DgMomFgmComponent> dgMomFgmComponentList111 = dgMomFgmComponentService.findComponentListByDrawing111(drawing111);
                for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList111) {
                    //处理相同材质等属性一样的零件，如果该零件有文件号，就把属性一样的零件补充上来;
                    List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList5 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers5(dgMomFgmComponent.getSSBJGUID());
                    if (dgMomFgmProcessRouteList5 != null && dgMomFgmProcessRouteList5.size() > 0) {
                        //更新数据;
                        for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList5) {
                            dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(), dgMomFgmProcessRoute.getMOMFILENUMBERS());
                        }
                    }
                }
            } else {
                //capp
                PpFindMomFileNumbers(drawing111);
                PpFindMomFileNumbers_JY(drawing111);
            }
        } else {
            //capp
            PpFindMomFileNumbers(drawing111);
            //PpFindMomFileNumbers_JY(drawing111);
        }
    }

    private void PpFindMomFileNumbers(String drawing111) {


        //capp数据;
        //===============自制件=============查询没有找到文件号的工艺路线明细；
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers(drawing111);
        if (dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0) {
            //根据工艺路线ID分组；
            Map<String, List<DgMomFgmProcessRoute>> collect = dgMomFgmProcessRouteList.stream().collect(Collectors.groupingBy(DgMomFgmProcessRoute::getID));
            for (String s : collect.keySet()) {
                List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList1 = collect.get(s);
                String filenames = dgMomFgmProcessRouteList1.stream().map(DgMomFgmProcessRoute::getFILENAME).collect(Collectors.joining(","));
                dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRouteList1.get(0).getID(), filenames);
            }
        }
        //===============标准件=============查询没有找到文件号的工艺路线明细；
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList1 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers1(drawing111);
        if (dgMomFgmProcessRouteList1 != null && dgMomFgmProcessRouteList1.size() > 0) {
            List<DgMomYjyFileNameMate> dgMomYjyFileNameMateList = dgMomYjyFileNameMateService.findAllFileNameMate();
            if (dgMomYjyFileNameMateList != null && dgMomYjyFileNameMateList.size() > 0) {
                for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList1) {
                    String gybz = dgMomFgmProcessRoute.getGYBZ();
                    String wjh = "";
                    if (gybz != null && !gybz.equals("")) {
                        wjh = gybzToWjh(gybz);
                        if (wjh != null && !wjh.equals("")) {
                            //匹配车间信息；
                            for (DgMomYjyFileNameMate dgMomYjyFileNameMate : dgMomYjyFileNameMateList) {
                                String filenumber1 = nullvalues(dgMomYjyFileNameMate.getFILENUMBER1());
                                String filenumber2 = nullvalues(dgMomYjyFileNameMate.getFILENUMBER2());
                                String filenumber3 = nullvalues(dgMomYjyFileNameMate.getFILENUMBER3());
                                String filenumber4 = nullvalues(dgMomYjyFileNameMate.getFILENUMBER4());
                                if (wjh.contains(filenumber1) ||
                                        wjh.contains(filenumber2) ||
                                        wjh.contains(filenumber3) ||
                                        wjh.contains(filenumber4)) {
                                    dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(), wjh + "@" + dgMomYjyFileNameMate.getWORKSHOP());
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }


//        //===============借用件(无图借用)=============查询没有找到文件号的工艺路线明细；
//        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList2 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers2();
//        if(dgMomFgmProcessRouteList2 != null && dgMomFgmProcessRouteList2.size() > 0){
//            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList2) {
//                String momlevelcode = dgMomFgmProcessRoute.getMOMLEVELCODE();
//                String pmomlevelcode = momlevelcode.substring(0, momlevelcode.length() - 4);
//                List<DgMomFgmComponent> dgMomFgmComponentList_temp = new ArrayList<>();
//                //查询父级产品，获取顶层产品图号；
//                DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.findComponentByLevelcode(pmomlevelcode);
//                if(dgMomFgmComponent!=null && dgMomFgmComponent.getDRAWING()!=null){
//                    String drawing = dgMomFgmComponent.getDRAWING();
//                    String dc_drawing = drawing.split("-")[0]+"MX";
//                    //查询借用件所在BOM的版本号（最新）
//                    DgMomFgmComponent jy_dgMomFgmComponent = dgMomFgmComponentService.findComponentByDrawing(dc_drawing);
//                    if(jy_dgMomFgmComponent==null){
//                        continue;
//                    }
//
//
//                    //根据图号查询零件清单；(借用件所在的BOM)
//                    List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListByDrawing(dc_drawing,jy_dgMomFgmComponent.getSSBJBB());
//                    if(dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0){
//                        //当前产品，匹配借用件所在零件清单信息
//                        //根据图号+名称+规格+单重
//                        String drawing1 = nullvalues(dgMomFgmComponent.getDRAWING());
//                        String compname1 = nullvalues(dgMomFgmComponent.getCOMPNAME());
//                        String mrl1 = nullvalues(dgMomFgmComponent.getMRL());
//                        String singleweight1 = nullvalues(dgMomFgmComponent.getSINGLEWEIGHT());
//                        String sjbz1 = nullvalues(dgMomFgmComponent.getSJBZ());
//
//                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList) {
//                            String drawing2 = nullvalues(momFgmComponent.getDRAWING());
//                            String compname2 = nullvalues(momFgmComponent.getCOMPNAME());
//                            String mrl2 = nullvalues(momFgmComponent.getMRL());
//                            String singleweight2 = nullvalues(momFgmComponent.getSINGLEWEIGHT());
//                            String sjbz2 = nullvalues(momFgmComponent.getSJBZ());
//                            if(drawing1.equals(drawing2)
//                                    && compname1.equals(compname2)
//                                    && mrl1.equals(mrl2)
//                                    && singleweight1.equals(singleweight2)
//                                    && sjbz1.equals(sjbz2)){
//                                momFgmComponent.setFILENAME(momFgmComponent.getFILENAME()+"@"+momFgmComponent.getFFARM());
//                                dgMomFgmComponentList_temp.add(momFgmComponent);
//                            }
//                        }
//                    }
//                }
//                if(dgMomFgmComponentList_temp!=null && dgMomFgmComponentList_temp.size()>0){
//                    String filenames = dgMomFgmComponentList_temp.stream().map(DgMomFgmComponent::getFILENAME).collect(Collectors.joining(","));
//                    dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(),filenames);
//                }
//            }
//        }


//        //104借用件处理;
//        //根据部件图号；查询该部件是否满足104借用件的处理逻辑;
//        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList37 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers37(drawing111);
//        if(dgMomFgmProcessRouteList37 != null && dgMomFgmProcessRouteList37.size() > 0){
//            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList37) {
//                List<DgMomFgmComponent> dgMomFgmComponentList_temp = new ArrayList<>();
//                String momlevelcode = dgMomFgmProcessRoute.getMOMLEVELCODE();
//                String drawing = dgMomFgmProcessRoute.getDRAWING();
//                String dc_drawing = drawing.split("-")[0]+"MX";
//                //根据层级码查询下级零件;
//                List<DgMomFgmComponent> dgMomFgmComponentList11111 = dgMomFgmComponentService.findNextComponentByLevelcode(momlevelcode);
//                if(dgMomFgmComponentList11111 != null &&  dgMomFgmComponentList11111.size() > 0){
//                    Integer i = 1;
//                    for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList11111) {
//                        dgMomFgmComponent.setZJLXH(i);
//                        i++;
//                    }
//                }
//                //查询借用件所在BOM的版本号（最新）
//                DgMomFgmComponent jy_dgMomFgmComponent = dgMomFgmComponentService.findComponentByDrawing(dc_drawing);
//                if(jy_dgMomFgmComponent==null){
//                    continue;
//                }
//                //根据图号查询零件清单；
//                List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListByDrawing(dc_drawing,jy_dgMomFgmComponent.getSSBJBB());
//                if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
//                    //有文件号的零件清单
//                    //全部借用了;
//                    for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList11111) {
//                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList) {
//                            if(dgMomFgmComponent.getZJLXH().intValue() == momFgmComponent.getZJLXH().intValue()){
//                                dgMomFgmComponent.setFILENAME(momFgmComponent.getFILENAME()+"@"+momFgmComponent.getFFARM());
//                                dgMomFgmComponentList_temp.add(dgMomFgmComponent);
//                            }
//                        }
//                        if(dgMomFgmComponentList_temp!=null && dgMomFgmComponentList_temp.size()>0){
//                            String filenames = dgMomFgmComponentList_temp.stream().map(DgMomFgmComponent::getFILENAME).collect(Collectors.joining(","));
//                            dgMomFgmProcessRouteService.addFileNumberToProcessRoute111(dgMomFgmComponentList_temp.get(0).getID(),filenames);
//                            dgMomFgmComponentList_temp.clear();
//                        }
//                    }
//                }
//            }
//        }
//


//        ////===============借用件(非无图借用)=============查询没有找到文件号的工艺路线明细；
//        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList3 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers3(drawing111);
//        if(dgMomFgmProcessRouteList3 != null && dgMomFgmProcessRouteList3.size() > 0){
//            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList3) {
//                List<DgMomFgmComponent> dgMomFgmComponentList_temp = new ArrayList<>();
//                String momlevelcode = dgMomFgmProcessRoute.getMOMLEVELCODE();
//                String drawing = dgMomFgmProcessRoute.getDRAWING();
//                String dc_drawing = drawing.split("-")[0]+"MX";
//                //查询产品信息
//                //DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.findComponentByLevelcode(momlevelcode);
//                DgMomFgmComponent dgMomFgmComponent = new DgMomFgmComponent();
//                List<DgMomFgmComponent> dgMomFgmComponentList888 = dgMomFgmComponentService.findComponentListByLevelcode(momlevelcode);
//                if(dgMomFgmComponentList888 != null && dgMomFgmComponentList888.size() == 1){
//                    dgMomFgmComponent = dgMomFgmComponentList888.get(0);
//                }else{
//                    continue;
//                }
//                //查询借用件所在BOM的版本号（最新）
//                DgMomFgmComponent jy_dgMomFgmComponent = dgMomFgmComponentService.findComponentByDrawing(dc_drawing);
//                if(jy_dgMomFgmComponent==null){
//                    continue;
//                }
//                if(dgMomFgmComponent!=null && dgMomFgmComponent.getDRAWING()!=null) {
//                    //根据图号查询零件清单；
//                    List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListByDrawing(dc_drawing,jy_dgMomFgmComponent.getSSBJBB());
//                    if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
//                        //当前产品，匹配借用件所在零件清单信息
//                        //根据图号+名称+规格+单重+设计备注
//                        String drawing1 = nullvalues(dgMomFgmComponent.getDRAWING());
//                        String compname1 = nullvalues(dgMomFgmComponent.getCOMPNAME());
//                        String mrl1 = nullvalues(dgMomFgmComponent.getMRL());
//                        String singleweight1 = nullvalues(dgMomFgmComponent.getSINGLEWEIGHT());
//                        String sjbz1 = nullvalues(dgMomFgmComponent.getSJBZ());
//
//                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList) {
//                            String drawing2 = nullvalues(momFgmComponent.getDRAWING());
//                            String compname2 = nullvalues(momFgmComponent.getCOMPNAME());
//                            String mrl2 = nullvalues(momFgmComponent.getMRL());
//                            String singleweight2 = nullvalues(momFgmComponent.getSINGLEWEIGHT());
//                            String sjbz2 = nullvalues(momFgmComponent.getSJBZ());
//                            if (drawing1.equals(drawing2)
//                                    && compname1.equals(compname2)
//                                    && mrl1.equals(mrl2)
//                                    && singleweight1.equals(singleweight2)
//                                    && sjbz1.equals(sjbz2)) {
//                                momFgmComponent.setFILENAME(momFgmComponent.getFILENAME()+"@"+momFgmComponent.getFFARM());
//                                dgMomFgmComponentList_temp.add(momFgmComponent);
//                            }
//                        }
//                    }
//                }
//                if(dgMomFgmComponentList_temp!=null && dgMomFgmComponentList_temp.size()>0){
//                    String filenames = dgMomFgmComponentList_temp.stream().map(DgMomFgmComponent::getFILENAME).collect(Collectors.joining(","));
//                    dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(),filenames);
//                }
//            }
//        }


        //手动维护的已取消
//        //===============标件手动维护部分============查询没有找到文件号的工艺路线明细；
//        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList4 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers4();
//        if(dgMomFgmProcessRouteList4 != null && dgMomFgmProcessRouteList4.size() > 0){
//            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList4) {
//                List<String> wjhs = new ArrayList<>();
//                String wjh101 = nullvalues(dgMomFgmProcessRoute.getWJH101());
//                if(!wjh101.equals("空")){
//                    wjhs.add(dgMomFgmProcessRoute.getWJH101()+"@101A");
//                }
//                String wjh102 = nullvalues(dgMomFgmProcessRoute.getWJH102());
//                if(!wjh102.equals("空")){
//                    wjhs.add(dgMomFgmProcessRoute.getWJH102()+"@102");
//                }
//                String wjh103 = nullvalues(dgMomFgmProcessRoute.getWJH103());
//                if(!wjh103.equals("空")){
//                    wjhs.add(dgMomFgmProcessRoute.getWJH103()+"@103");
//                }
//                String wjh104 = nullvalues(dgMomFgmProcessRoute.getWJH104());
//                if(!wjh104.equals("空")){
//                    wjhs.add(dgMomFgmProcessRoute.getWJH104()+"@104");
//                }
//                String wjh106 = nullvalues(dgMomFgmProcessRoute.getWJH106());
//                if(!wjh106.equals("空")){
//                    wjhs.add(dgMomFgmProcessRoute.getWJH106()+"@106");
//                }
//                String wjh201 = nullvalues(dgMomFgmProcessRoute.getWJH201());
//                if(!wjh201.equals("空")){
//                    wjhs.add(dgMomFgmProcessRoute.getWJH201()+"@201");
//                }
//                if(wjhs != null && wjhs.size() > 0){
//                    String filenames = wjhs.stream().collect(Collectors.joining(","));
//                    dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(),filenames);
//                }
//            }
//        }


        //=========================================================================================================
        //处理相同材质等属性一样的零件，如果该零件有文件号，就把属性一样的零件补充上来;
        if (drawing111 != null && !drawing111.equals("")) {
            //根据部件图号,查询零件清单,按照物料ID进行分组
            List<DgMomFgmComponent> dgMomFgmComponentList111 = dgMomFgmComponentService.findComponentListByDrawing111(drawing111);
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList111) {
                //处理相同材质等属性一样的零件，如果该零件有文件号，就把属性一样的零件补充上来;
                List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList5 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers5(dgMomFgmComponent.getSSBJGUID());
                if (dgMomFgmProcessRouteList5 != null && dgMomFgmProcessRouteList5.size() > 0) {
                    //更新数据;
                    for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList5) {
                        dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(), dgMomFgmProcessRoute.getMOMFILENUMBERS());
                    }
                }
            }
        } else {
            //只处理已存在的部件计划;
            List<DgMomFgmComponent> dgMomFgmComponentList111 = dgMomFgmComponentService.findComponentListByDrawing111(drawing111);
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList111) {
                //处理相同材质等属性一样的零件，如果该零件有文件号，就把属性一样的零件补充上来;
                List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList5 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers5(dgMomFgmComponent.getSSBJGUID());
                if (dgMomFgmProcessRouteList5 != null && dgMomFgmProcessRouteList5.size() > 0) {
                    //更新数据;
                    for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList5) {
                        dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(), dgMomFgmProcessRoute.getMOMFILENUMBERS());
                    }
                }
            }
        }


    }


    /**
     * 为借用件工艺路线填充文件号
     * <p>
     * 事务策略：方法本身不开启外层事务（NOT_SUPPORTED）。
     * 每次 addFileNumberToProcessRoute 调用均由 dgMomFgmProcessRouteService
     * 自身的 @Transactional 立即独立提交，避免大量更新堆积在同一事务导致提交时卡死。
     */
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void PpFindMomFileNumbers_JY(String drawing111) {
        log.info("【借用件文件号】开始处理，drawing111={}", drawing111);
        long startTime = System.currentTimeMillis();

        // ===== 第一阶段：借用件（非无图借用）匹配文件号 =====
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList3 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers3(drawing111);
        if (dgMomFgmProcessRouteList3 != null && dgMomFgmProcessRouteList3.size() > 0) {
            log.info("【借用件文件号】第一阶段：查询到 {} 条待处理工艺路线", dgMomFgmProcessRouteList3.size());
            // 缓存 dc_drawing -> 最新版本组件，避免相同 dc_drawing 重复查库
            Map<String, DgMomFgmComponent> jyComponentCache = new HashMap<>();
            // 缓存 dc_drawing@ssbjbb -> 零件清单，避免相同 dc_drawing 重复查库（不修改缓存中的原始对象）
            Map<String, List<DgMomFgmComponent>> componentListCache = new HashMap<>();
            int updatedCount1 = 0;

            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList3) {
                List<DgMomFgmComponent> dgMomFgmComponentList_temp = new ArrayList<>();
                String momlevelcode = dgMomFgmProcessRoute.getMOMLEVELCODE();
                String drawing = dgMomFgmProcessRoute.getDRAWING();
                String dc_drawing = drawing.split("-")[0] + "MX";
                //查询产品信息
                DgMomFgmComponent dgMomFgmComponent = new DgMomFgmComponent();
                List<DgMomFgmComponent> dgMomFgmComponentList888 = dgMomFgmComponentService.findComponentListByLevelcode(momlevelcode);
                if (dgMomFgmComponentList888 != null && dgMomFgmComponentList888.size() == 1) {
                    dgMomFgmComponent = dgMomFgmComponentList888.get(0);
                } else {
                    log.warn("【借用件文件号】层级码 {} 对应的零件信息不唯一或不存在，跳过，routeId={}", momlevelcode, dgMomFgmProcessRoute.getID());
                    continue;
                }
                //查询借用件所在BOM的版本号（最新），使用缓存避免重复查库
                DgMomFgmComponent jy_dgMomFgmComponent;
                if (jyComponentCache.containsKey(dc_drawing)) {
                    jy_dgMomFgmComponent = jyComponentCache.get(dc_drawing);
                } else {
                    jy_dgMomFgmComponent = dgMomFgmComponentService.findComponentByDrawing(dc_drawing);
                    jyComponentCache.put(dc_drawing, jy_dgMomFgmComponent);
                }
                if (jy_dgMomFgmComponent == null) {
                    log.warn("【借用件文件号】借用件图号 {} 未找到对应BOM版本，跳过，routeId={}", dc_drawing, dgMomFgmProcessRoute.getID());
                    continue;
                }
                if (dgMomFgmComponent != null && dgMomFgmComponent.getDRAWING() != null) {
                    //根据图号查询零件清单，使用缓存避免重复查库；
                    String cacheKey = dc_drawing + "@" + jy_dgMomFgmComponent.getSSBJBB();
                    List<DgMomFgmComponent> dgMomFgmComponentList;
                    if (componentListCache.containsKey(cacheKey)) {
                        dgMomFgmComponentList = componentListCache.get(cacheKey);
                    } else {
                        dgMomFgmComponentList = dgMomFgmComponentService.findComponentListByDrawing(dc_drawing, jy_dgMomFgmComponent.getSSBJBB());
                        componentListCache.put(cacheKey, dgMomFgmComponentList);
                    }
                    if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
                        //当前产品，匹配借用件所在零件清单信息
                        //根据图号+名称+规格+单重+设计备注
                        String drawing1 = nullvalues(dgMomFgmComponent.getDRAWING());
                        String compname1 = nullvalues(dgMomFgmComponent.getCOMPNAME());
                        String mrl1 = nullvalues(dgMomFgmComponent.getMRL());
                        String singleweight1 = nullvalues(dgMomFgmComponent.getSINGLEWEIGHT());
                        String sjbz1 = nullvalues(dgMomFgmComponent.getSJBZ());

                        for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentList) {
                            String drawing2 = nullvalues(momFgmComponent.getDRAWING());
                            String compname2 = nullvalues(momFgmComponent.getCOMPNAME());
                            String mrl2 = nullvalues(momFgmComponent.getMRL());
                            String singleweight2 = nullvalues(momFgmComponent.getSINGLEWEIGHT());
                            String sjbz2 = nullvalues(momFgmComponent.getSJBZ());
                            if (drawing1.equals(drawing2)
                                    && compname1.equals(compname2)
                                    && mrl1.equals(mrl2)
                                    && singleweight1.equals(singleweight2)
                                    && sjbz1.equals(sjbz2)) {
                                // 不修改缓存列表中的原始对象，仅拼接 filename 存入临时对象
                                DgMomFgmComponent tempComp = new DgMomFgmComponent();
                                tempComp.setFILENAME(momFgmComponent.getFILENAME() + "@" + momFgmComponent.getFFARM());
                                dgMomFgmComponentList_temp.add(tempComp);
                            }
                        }
                    }
                }
                if (dgMomFgmComponentList_temp != null && dgMomFgmComponentList_temp.size() > 0) {
                    String filenames = dgMomFgmComponentList_temp.stream().map(DgMomFgmComponent::getFILENAME).collect(Collectors.joining(","));
                    dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(), filenames);
                    log.info("【借用件文件号】更新成功，routeId={}，图号={}，文件号={}", dgMomFgmProcessRoute.getID(), drawing, filenames);
                    updatedCount1++;
                }
            }
            log.info("【借用件文件号】第一阶段完成，共更新 {} 条，耗时 {} ms", updatedCount1, System.currentTimeMillis() - startTime);
        } else {
            log.info("【借用件文件号】第一阶段：暂无待处理的借用件工艺路线");
        }

        // ===== 第二阶段：相同材质等属性的零件，补充文件号 =====
        List<DgMomFgmComponent> dgMomFgmComponentList111 = dgMomFgmComponentService.findComponentListByDrawing111(drawing111);
        log.info("【借用件文件号】第二阶段：查询到 {} 个待处理部件", dgMomFgmComponentList111.size());
        int updatedCount2 = 0;
        for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList111) {
            List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList5 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers5(dgMomFgmComponent.getSSBJGUID());
            if (dgMomFgmProcessRouteList5 != null && dgMomFgmProcessRouteList5.size() > 0) {
                for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList5) {
                    dgMomFgmProcessRouteService.addFileNumberToProcessRoute(dgMomFgmProcessRoute.getID(), dgMomFgmProcessRoute.getMOMFILENUMBERS());
                    updatedCount2++;
                }
            }
        }
        log.info("【借用件文件号】第二阶段完成，共更新 {} 条", updatedCount2);
        log.info("【借用件文件号】全部处理完成，总耗时 {} ms", System.currentTimeMillis() - startTime);
    }

    /**
     * 查询Bom信息;
     */
    @Override
    public List<DgMomFgmBom> findBomInfo(String ssbjguid) {
        StringBuffer sql = new StringBuffer(" SELECT   " +
                "   BOM.MOMBJGUID,   " +
                "   BOM.MOMBOMID,   " +
                "   BOM.MOMLEVELCODE,   " +
                "   COM.DRAWING,   " +
                "   COM.MRL,   " +
                "   COM.DIAMETER,   " +
                "   COM.WALLTHICK,COM.SEQNO,COM.SSBJDH     " +
                " FROM   " +
                "   DGMOMPTDGFGMBOM bom   " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.ID    " +
                " WHERE   " +
                "   MOMSSBJGUID = '" + ssbjguid + "'    " +
                "   AND bom.MOMDATASTATE = 0    " +
                "   AND com.ISDELETE = 0 ");
        return dgMomFgmBomMapper.findBomList(sql.toString());
    }

    /**
     * BOM整理；
     * 处理管屏下的部分零件进行合并逻辑；
     * 同一个管屏下，零件类别为‘组件1’的零件进行合并
     * MOMBY8,MOMBY8,MOMBY8,MOMBY8,MOMBY8,MOMBY8,MOMBY8
     */
    @Override
    public void bomToBom() {
        //查询零件类别为‘组件1’的零件所在的部件
        //每次处理数量
        int count = 100;
        StringBuilder sql = new StringBuilder(" SELECT * FROM  " +
                "   (SELECT  " +
                "      com.SSBJGUID AS MOMSSBJGUID  " +
                "   FROM  " +
                "      DGMOMPTDGFGMBOM bom  " +
                "      LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.ID   " +
                "   WHERE  " +
                "      bom.MOMDATASTATE = 0   " +
                "      AND com.ISDELETE = 0   " +
                "      AND com.LJLB = '组件1'   " +
                "      AND bom.MOMBY8 IS NULL   " +
                "   GROUP BY  " +
                "      com.SSBJGUID   " +
                "   )   " +
                " WHERE ROWNUM < " + count + " ");
        List<DgMomFgmBom> bomList = dgMomFgmBomMapper.findBomList(sql.toString());
        if (bomList != null && bomList.size() > 0) {
            for (DgMomFgmBom dgMomFgmBom : bomList) {
                //根据所属部件ID，查询BOM表，找到所有的管屏(二级零件)，处理合并问题;
                List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListBySsbjguidAndCompname(dgMomFgmBom);
                if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
                    //根据管屏，查询组件1；
                    for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                        List<DgMomFgmComponent> dgMomFgmComponentList2 = dgMomFgmComponentService.findGpComponentList(dgMomFgmComponent);
                        if (dgMomFgmComponentList2 != null && dgMomFgmComponentList2.size() > 1) {
                            //处理合并问题；(第一个改变，其他不变)
                            DgMomFgmComponent dgMomFgmComponent1 = dgMomFgmComponentList2.get(0);
                            for (int i = 1; i < dgMomFgmComponentList2.size(); i++) {
                                DgMomFgmComponent dgMomFgmComponent2 = dgMomFgmComponentList2.get(i);
                                dgMomFgmComponent1.setDRAWING(dgMomFgmComponent1.getDRAWING() + "||" + dgMomFgmComponent2.getDRAWING());
                                dgMomFgmComponent1.setCOMPCODE(dgMomFgmComponent1.getCOMPCODE() + "||" + dgMomFgmComponent2.getCOMPCODE());
                                dgMomFgmComponent1.setCOMPNAME(dgMomFgmComponent1.getCOMPNAME() + "||" + dgMomFgmComponent2.getCOMPNAME());
                                if (dgMomFgmComponent1.getSINGLEWEIGHT() == null) {
                                    dgMomFgmComponent1.setSINGLEWEIGHT("0");
                                }
                                String singleweight = dgMomFgmComponent1.getSINGLEWEIGHT();
                                Double singleweightdo = Double.parseDouble(singleweight);
                                if (dgMomFgmComponent2.getSINGLEWEIGHT() != null && !dgMomFgmComponent2.getSINGLEWEIGHT().equals("")) {
                                    String singleweight2 = dgMomFgmComponent2.getSINGLEWEIGHT();
                                    Double singleweightdo2 = Double.parseDouble(singleweight2);
                                    singleweightdo = MathUtil.add(singleweightdo, singleweightdo2);
                                    dgMomFgmComponent1.setSINGLEWEIGHT(singleweightdo + "");
                                }
                                //删除BOM
                                StringBuilder sql2 = new StringBuilder(" UPDATE DGMOMPTDGFGMBOM    " +
                                        " SET MOMDATASTATE = 1    " +
                                        " WHERE    " +
                                        "    MOMSSBJGUID = '" + dgMomFgmComponent2.getSSBJGUID() + "'    " +
                                        "    AND MOMCOMPONENTGID = '" + dgMomFgmComponent2.getID() + "' ");
                                dgMomFgmBomMapper.deleteBom(sql2.toString());
                            }
                            //更新零件清单
                            dgMomFgmComponentService.saveOrUpdate(dgMomFgmComponent1);
                        }
                    }
                }
                //更新
                dgMomFgmComponentService.batchUpdateComponentListGP(dgMomFgmBom);
            }
        }
    }

    /**
     * 查找文件号
     * 103
     */
    @Override
    public void toFindMomFileNumbers103() {
        //查询有工艺流程卡的零件清单
        StringBuilder componentListSql = new StringBuilder(" SELECT  " +
                "  com.SSBJGUID,  " +
                "  com.SSBJBB,  " +
                "  com.FARM   " +
                " FROM  " +
                "   DGMOMPTDGFGMCOMPONENT com  " +
                "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON com.ID = route.MOMCOMPONENTGID   " +
                " WHERE  " +
                "  com.ISDELETE = 0   " +
                "  AND route.MOMDATASTATE = 0   " +
                "  AND com.SEQNO = '0'   " +
                "  AND SUBSTR( com.FARM, 1, 3 ) = '103'  ");   //顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层;

        //componentListSql.append(" and com.SSBJGUID = '{9F9783C3-75C9-49B1-A153-49948099FC4A}' ");

        componentListSql.append("  and com.SSBJGUID in (  SELECT    " +
                "  DISTINCT   " +
                "   card.SSBJGUID    " +
                " FROM   " +
                "   DGMOMPTDGFGMPROCESSCARD card    " +
                " WHERE   " +
                "   SUBSTR( card.cj, 1, 3 ) = '103' ) ");


        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentList103(componentListSql);
        if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                //存在103的工艺路线；
                //根据所属部件ID+BB，查找管屏的文件号，获取管屏的工艺路线；
                StringBuilder gpComponentListSql = new StringBuilder(" SELECT   " +
                        "   com.ID,   " +
                        "   com.DRAWING,   " +
                        "   com.COMPNAME," +
                        "   com.SSBJGUID,com.SSBJBB,   " +
                        "   route.ID AS ROUTEID,   " +
                        "   route.MOMFILENUMBERS    " +
                        " FROM   " +
                        "   DGMOMPTDGFGMCOMPONENT com   " +
                        "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON com.ID = route.MOMCOMPONENTGID    " +
                        " WHERE   " +
                        "   com.SSBJGUID = '" + dgMomFgmComponent.getSSBJGUID() + "'    " +
                        "   AND com.ISDELETE = 0    " +
                        "   AND com.COMPNAME LIKE '%管屏%'  " +
                        "   AND ROUTE.MOMFILENUMBERS IS NULL  " +
                        "   ");
                //103管屏，一屏一卡//
                List<DgMomFgmComponent> dgMomFgmComponentListSql = dgMomFgmComponentService.findComponentList103(gpComponentListSql);
                if (dgMomFgmComponentListSql != null && dgMomFgmComponentListSql.size() > 0) {
                    for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentListSql) {
                        //该零件的工艺路线没有工艺路线明细;
                        //SSBJGUID+SSBJBB+DRAWING
                        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers103(momFgmComponent);
                        //更新工艺路线；
                        if (dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0) {
                            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                                dgMomFgmProcessRoute.setFILENAME(dgMomFgmProcessRoute.getFILENAME() + "@" + dgMomFgmProcessRoute.getFARM());
                            }
                            if (momFgmComponent.getMOMFILENUMBERS() == null || momFgmComponent.getMOMFILENUMBERS().equals("")) {
                                //无文件号；
                                String filenames = dgMomFgmProcessRouteList.stream().map(DgMomFgmProcessRoute::getFILENAME).collect(Collectors.joining(","));
                                System.out.println("=================++++++++++++" + filenames);
                                dgMomFgmProcessRouteService.addFileNumberToProcessRoute(momFgmComponent.getROUTEID(), filenames);
                            }
//                            else{
                            //System.out.println("");
//                                //有文件号，判断文件号是否重复;
//                                for (String wjh : wjhs) {
//                                    if(momFgmComponent.getMOMFILENUMBERS().contains(wjh)){
//                                        continue;
//                                    }else{
//                                        momFgmComponent.setMOMFILENUMBERS(momFgmComponent.getMOMFILENUMBERS()+","+wjh);
//                                    }
//                                }
//                                System.out.println("=================++++++++++++"+momFgmComponent.getMOMFILENUMBERS());
//                                dgMomFgmProcessRouteService.addFileNumberToProcessRoute(momFgmComponent.getROUTEID(),momFgmComponent.getMOMFILENUMBERS());
//                            }
                        }
                    }
                }
            }
        }
    }


    @Override
    public void toMomFindMomFileNumbers103(String cj) {
        //查询已经手动维护了一屏一卡的零件订单
        StringBuilder componentListSql = new StringBuilder(" SELECT  " +
                "  com.SSBJGUID,  " +
                "  com.SSBJBB,  " +
                "  com.FARM   " +
                " FROM  " +
                "   DGMOMPTDGFGMCOMPONENT com  " +
                "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON com.ID = route.MOMCOMPONENTGID   " +
                " WHERE  " +
                "  com.ISDELETE = 0   " +
                "  AND route.MOMDATASTATE = 0   " +
                "  AND com.SEQNO = '0'   " +
                "  AND SUBSTR( com.FARM, 1, 3 ) = '" + cj + "'  ");                    //顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层，顶层;

        componentListSql.append(" and com.SSBJGUID IN ( SELECT " +
                "   SSBJID  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLXGYKBD gzgyk  " +
                " WHERE " +
                "   gzgyk.MOMDATASTATE = 0  " +
                " GROUP BY " +
                "   SSBJID ) ");


        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentList103(componentListSql);
        if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                //存在103的工艺路线；
                //根据所属部件ID+BB，查找管屏的文件号，获取管屏的工艺路线；
                StringBuilder gpComponentListSql = new StringBuilder(" SELECT   " +
                        "   com.ID,   " +
                        "   com.DRAWING,   " +
                        "   com.COMPNAME," +
                        "   com.SSBJGUID,com.SSBJBB,   " +
                        "   route.ID AS ROUTEID,   " +
                        "   route.MOMFILENUMBERS    " +
                        " FROM   " +
                        "   DGMOMPTDGFGMCOMPONENT com   " +
                        "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON com.ID = route.MOMCOMPONENTGID    " +
                        " WHERE   " +
                        "   com.SSBJGUID = '" + dgMomFgmComponent.getSSBJGUID() + "'    " +
                        "   AND com.ISDELETE = 0    " +
                        "   AND ROUTE.MOMFILENUMBERS IS NULL  " +
                        "   ");

                if (cj.contains("103")) {
                    gpComponentListSql.append(" AND com.COMPNAME LIKE '%管屏%'  ");
                }
                if (cj.contains("102")) {
                    gpComponentListSql.append(" AND com.ljlb LIKE '%管屏%'  ");
                }
                //103管屏，一屏一卡//
                List<DgMomFgmComponent> dgMomFgmComponentListSql = dgMomFgmComponentService.findComponentList103(gpComponentListSql);
                if (dgMomFgmComponentListSql != null && dgMomFgmComponentListSql.size() > 0) {
                    for (DgMomFgmComponent momFgmComponent : dgMomFgmComponentListSql) {
                        //判断该部件对应的零件是否维护文件号；
                        //SSBJGUID+DRAWING
                        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteService.findZdyGyLck(momFgmComponent.getSSBJGUID(), momFgmComponent.getDRAWING());
                        //更新工艺路线；
                        if (dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0) {
                            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                                dgMomFgmProcessRoute.setFILENAME(dgMomFgmProcessRoute.getFILENAME() + "@" + cj);
                            }
                            if (momFgmComponent.getMOMFILENUMBERS() == null || momFgmComponent.getMOMFILENUMBERS().equals("")) {
                                //无文件号；
                                String filenames = dgMomFgmProcessRouteList.stream().map(DgMomFgmProcessRoute::getFILENAME).collect(Collectors.joining(","));
                                System.out.println("=================++++++++++++" + filenames);
                                dgMomFgmProcessRouteService.addFileNumberToProcessRoute(momFgmComponent.getROUTEID(), filenames);
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 转bom问题
     * 处理层级异常问题
     */
    @Override
    public void componentListToBomCj() {
        //查询有问题的零件清单；
        StringBuilder ljqdSql = new StringBuilder(" SELECT DISTINCT  " +
                "  com.SSBJGUID   " +
                " FROM  " +
                "  DGMOMPTDGFGMCOMPONENT com   " +
                " WHERE  " +
                "   com.uda9 IS  NULL   " +
                "   AND (com.SEQNO LIKE '%a%' or com.SEQNO LIKE '%A%')   ");
        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListA(ljqdSql.toString());
        if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
            String ssbjguids = dgMomFgmComponentList.stream().map(DgMomFgmComponent::getSSBJGUID).collect(Collectors.joining(","));
            //更新层级异常的零件清单
            StringBuilder updateSql = new StringBuilder(" UPDATE DGMOMPTDGFGMCOMPONENT    " +
                    "  SET uda9 = '层级为a，未转化标准BOM'    " +
                    " WHERE   " +
                    "   SSBJGUID IN (" + StringUtilPlus.conversionDataForIn(ssbjguids) + ") ");
            dgMomFgmComponentService.batchUpdateComponentListUda9(updateSql.toString());
        }
    }

    @Override
    public List<DgMomFgmBom> findBomInfoList(String sql) {
        return dgMomFgmBomMapper.findBomInfoList(sql);
    }

    @Override
    public void toMomFindMomFileNumbersGP(String cj, String drawing) {

        DgMomFgmPLMljqd dgMomFgmPLMljqd = dgMomFgmPLMljqdService.findByPartDrawing(drawing);
        if (dgMomFgmPLMljqd != null) {
            //一体化数据（文件号的获取逻辑与）
        } else {
            //======================================'管屏','管束'======================================
            //查询没有绑定文件号的工艺路线;
            //--------102------------
            StringBuilder sql = new StringBuilder(" SELECT  " +
                    "   rout.ID,  " +
                    "   SUBSTR( com.SSBJDH, 1, INSTR( com.SSBJDH, '/' ) - 3 ) || 'SG1' AS MOMFILENUMBERS   " +
                    " FROM  " +
                    "   DGMOMPTDGFGMPROCESSROUTE rout  " +
                    "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = rout.MOMCOMPONENTGID  " +
                    "   LEFT JOIN DGMOMPTDGMOMGLLXGYKBD kbd ON rout.MOMCOMPONENTGID = kbd.MOMCOMPONENTID   " +
                    " WHERE  " +
                    "   rout.MOMDATASTATE = '0'   " +
                    "   AND kbd.MOMDATASTATE IS NULL   " +
                    "   AND rout.MOMFILENUMBERS IS NULL   " +
                    "   AND SUBSTR( com.FARM, 1, 3 ) = '102'   " +
                    "   AND com.ljlb IN ('管屏','管束')   ");
            if (!StringUtilPlus.isEmpty(drawing)) {
                sql.append("  AND com.SSBJDH = '" + drawing + "/厂内生产' ");
            }
            sql.append(
                    "   AND ROWNUM <= 500 ");
            List<DgMomFgmProcessRoute> processRouteNotFileNumbers = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers222(sql.toString());
            if (processRouteNotFileNumbers != null && processRouteNotFileNumbers.size() > 0) {
                for (DgMomFgmProcessRoute processRouteNotFileNumber : processRouteNotFileNumbers) {
                    System.out.println(">>>>>>>>>>>>>>>>>>>>" + processRouteNotFileNumber.getID() + "-------" + processRouteNotFileNumber.getMOMFILENUMBERS());
                    dgMomFgmProcessRouteService.updateFileNumbers(processRouteNotFileNumber);
                }
            }
            //======================================'管件'======================================
            //查询没有绑定文件号的工艺路线;
            //--------102------------
            StringBuilder sql666 = new StringBuilder(" SELECT  " +
                    "   rout.ID,  " +
                    "   SUBSTR( com.SSBJDH, 1, INSTR( com.SSBJDH, '/' ) - 3 ) || 'SG2' AS MOMFILENUMBERS   " +
                    " FROM  " +
                    "   DGMOMPTDGFGMPROCESSROUTE rout  " +
                    "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = rout.MOMCOMPONENTGID  " +
                    "   LEFT JOIN DGMOMPTDGMOMGLLXGYKBD kbd ON rout.MOMCOMPONENTGID = kbd.MOMCOMPONENTID   " +
                    " WHERE  " +
                    "   rout.MOMDATASTATE = '0'   " +
                    "   AND kbd.MOMDATASTATE IS NULL   " +
                    "   AND rout.MOMFILENUMBERS IS NULL   " +
                    "   AND SUBSTR( com.FARM, 1, 3 ) = '102'   " +
                    "   AND com.DRAWING LIKE '%-0'  " +
                    "   AND com.ljlb IN ('管件')   ");
            if (!StringUtilPlus.isEmpty(drawing)) {
                sql666.append("  AND com.SSBJDH = '" + drawing + "/厂内生产' ");
            }
            sql666.append(
                    "   AND ROWNUM <= 500 ");
            List<DgMomFgmProcessRoute> processRouteNotFileNumbers666 = dgMomFgmProcessRouteService.findProcessRouteNotFileNumbers222(sql666.toString());
            if (processRouteNotFileNumbers666 != null && processRouteNotFileNumbers666.size() > 0) {
                for (DgMomFgmProcessRoute processRouteNotFileNumber : processRouteNotFileNumbers666) {
                    System.out.println(">>>>>>>>>>>>>>>>>>>>" + processRouteNotFileNumber.getID() + "-------" + processRouteNotFileNumber.getMOMFILENUMBERS());
                    dgMomFgmProcessRouteService.updateFileNumbers(processRouteNotFileNumber);
                }
            }
        }

    }


    //工艺备注转文件号
    private String gybzToWjh(String gybz) {
        String wjh = "";
        String temp = gybz;
        String[] split = temp.split(";");
        for (String s : split) {
            if (s != null && !s.equals("")) {
                if (s.contains("MOM")) {
                    s = s.replace("MOM:", "");
                    String[] split1 = s.split("-");
                    List<String> strings = Arrays.asList(split1);
                    List<String> strings1 = new ArrayList<>(strings);
                    strings1.remove(split1.length - 1);
                    wjh = strings1.stream().collect(Collectors.joining("-"));
                    wjh = wjh.split("，")[wjh.split("，").length - 1];
                    System.out.println("工艺备注转文件号:" + wjh);
                    break;
                }
            }
        }
        return wjh;
    }

    public String nullvalues(String values) {
        if (values != null && !values.equals("")) {
            return values;
        }
        return "空";

    }


    private String findPbomInfo(String seq_no_p, String dc_drawing, DgMomFgmBom dgMomFgmBom) {
        //查询当前级的父级零件信息
        StringBuilder sql22 = new StringBuilder(" SELECT  " +
                "   bom.*,  " +
                "   com.DRAWING,  " +
                "   com.SEQNO,  " +
                "   com.SSBJDH   " +
                " FROM  " +
                "   DGMOMPTDGFGMBOM bom  " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.ID   " +
                " WHERE  " +
                "   bom.MOMDATASTATE = 0   " +
                "   AND com.ISDELETE = 0   " +
                "   AND com.SSBJGUID = '" + dgMomFgmBom.getMOMSSBJGUID() + "'  " +
                "   AND com.SEQNO = '" + seq_no_p + "' ");
        DgMomFgmBom dgMomFgmBomP = dgMomFgmBomMapper.findDgMomFgmBomObject(sql22.toString());
        if (dgMomFgmBomP != null && dgMomFgmBomP.getDRAWING() != null) {
            if (dgMomFgmBomP.getDRAWING().contains(dc_drawing)) {
                //自制件
                return "0";
            } else if (dgMomFgmBom.getDRAWING().contains("TG")
                    || dgMomFgmBom.getDRAWING().contains("DG")
                    || dgMomFgmBom.getDRAWING().contains("GB")
                    || dgMomFgmBom.getDRAWING().contains("JX")) {
                //标准件
                return "2";
            } else {
                //借用件
                return "1";
            }
        }
        return "0";
    }
}


