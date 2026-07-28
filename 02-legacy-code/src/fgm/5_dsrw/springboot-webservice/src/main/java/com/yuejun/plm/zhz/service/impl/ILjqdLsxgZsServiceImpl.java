package com.yuejun.plm.zhz.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import com.yuejun.domain.mapper.DgMomFgmPLMljqdMapper;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMljqdLsxg;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMljqdXgZs;
import com.yuejun.plm.zhz.mapper.CLqdLsxgZsMapper;
import com.yuejun.plm.zhz.mapper.ClqdLsxgMapper;
import com.yuejun.plm.zhz.service.ILjqdLsxgService;
import com.yuejun.plm.zhz.service.ILjqdLsxgZsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ILjqdLsxgZsServiceImpl extends ServiceImpl<CLqdLsxgZsMapper, DgMomFgmPLMljqdXgZs> implements ILjqdLsxgZsService {

    @Autowired
    private DgMomFgmPLMljqdMapper dgMomFgmPLMljqdMapper;

    @Autowired
    private CLqdLsxgZsMapper clqdLsxgZsMapper;

    @Autowired
    private ClqdLsxgMapper clqdLsxgMapper;

    @Autowired
    private ILjqdLsxgService ljqdLsxgService;

    /**
     * 补全并同步数据
     */
    @Override
    public void syncLjqdLsxgData() {

        //从临时表中查询未补全的数据
        QueryWrapper<DgMomFgmPLMljqdLsxg> wrapper = new QueryWrapper<>();
        wrapper.select("DISTINCT SSBJGUID")
                .eq("MOMDATASTATE", "0")
                .orderByDesc("SSBJGUID")
                .last("AND ROWNUM <= 20");
        List<Object> SSBJGUIDLIST = clqdLsxgMapper.selectObjs(wrapper); //获取到20个SSBJGUID

        List<DgMomFgmPLMljqdLsxg> ljqdLsxgList = null; //定义需要补全的临改表数据列表
        for (int i = 0; i < SSBJGUIDLIST.size(); i++) {
            log.info("开始处理SSBJGUID为{}的临改数据", SSBJGUIDLIST.get(i));
            //根据SSBJGUID查询所属部件数据，未补全的
            ljqdLsxgList = clqdLsxgMapper.selByBjGUID(SSBJGUIDLIST.get(i).toString());
        }
        //判断是否为空
        if (ljqdLsxgList == null || ljqdLsxgList.isEmpty()) {
            log.warn("传入的临改数据列表为空");
            return;
        }
        String LSMATERIELMARK = ""; //临改表的材料字段
        String LSPROCESSROUTE = ""; //临改表的工艺路线字段
        String LSEXPENDQUOTAONE = ""; //临改表的消耗定额1


        for (DgMomFgmPLMljqdLsxg LSData : ljqdLsxgList) {
            //获取临改表的材料字段，进行判断
            LSMATERIELMARK = LSData.getMATERIELMARK();
            if ("装配件".equals(LSMATERIELMARK)) {
                //材料为装配件，看工艺路线字段，进行判断
                LSPROCESSROUTE = LSData.getPROCESSROUTE();
                if (LSPROCESSROUTE == null || LSPROCESSROUTE.isEmpty()) {//工艺路线字段无值，查询最新版本的这个零件的其他数据
                    //查询最新版本的这个零件的其他数据,进行数据补全
                    findLatestVersionData(LSData);
                }//有值，不做调整
                log.info("材料为装配件，工艺路线字段有值，不做调整");
            } else {//材料不是装配件，看消耗定额1，进行判断
                LSEXPENDQUOTAONE = LSData.getEXPENDQUOTAONE();
                if (LSEXPENDQUOTAONE == null || LSEXPENDQUOTAONE.isEmpty()) {//消耗定额1无值，查询最新版本的这个零件的其他数据
                    //查询最新版本的这个零件的其他数据，进行数据补全
                    findLatestVersionData(LSData);
                }//不为空，不做调整
                log.info("材料是零件，消耗定额1有值，不做调整");
            }
            LSData.setIsBuQuan("1");//标记为已处理
            //数据补全后，将临改表的isBuQuan字段也设置为1(标记为已处理)
            UpdateWrapper<DgMomFgmPLMljqdLsxg> Wrapper1 = new UpdateWrapper<>();
            Wrapper1.set("ISBUQUAN", "1")
                    .eq("ID", LSData.getID());
            ljqdLsxgService.update(Wrapper1);
        }


        //将临改表数据转换成正式表数据
        List<DgMomFgmPLMljqdXgZs> targetList = ljqdLsxgList.stream()
                .map(source -> {
                    DgMomFgmPLMljqdXgZs target = new DgMomFgmPLMljqdXgZs();
                    BeanUtils.copyProperties(source, target);
                    return target;
                })
                .collect(Collectors.toList());
        //批量存入临改正式表中
        saveBatch(targetList);
    }

    /**
     * 查询最新版本的这个零件的其他数据,并进行补空
     *
     * @param lsData
     */
    private void findLatestVersionData(DgMomFgmPLMljqdLsxg lsData) {
        if (lsData.getCADCODE() == null || lsData.getCADCODE().isEmpty()) {
            log.warn("CADCODE为空");
            return;
        }
        String[] cadCodeParts = lsData.getCADCODE().split("-");
        String LSCADCODE = cadCodeParts[0]; //临改表的cadcode字段
        //拼接版本BOM，查询最新版本
        LSCADCODE = LSCADCODE + "MX";
        //调用源数据表方法，查询版本列表
        List<String> ssbjguidList = getSsbjguidList(LSCADCODE);
        if (ssbjguidList == null || ssbjguidList.isEmpty()) {
            log.warn("没有找到对应的BOM");
            return;
        }
        //获取到最新的版本guid
        String lastSSBJGUID = ssbjguidList.get(0);
        //根据设计序号字段是否有值进行判断
        String LSDESIGNNUMBER = lsData.getDESIGNNUMBER(); //临改表的设计序号
        int xuhao = 0;  //标记是什么序号(0.为设计序号；1.为工艺序号)
        if (LSDESIGNNUMBER != null && !LSDESIGNNUMBER.isEmpty()) {
            //设计序号字段有值，根据设计序号+最新版本BOM（SSBJGUID）查询到唯一的一条数据
            DgMomFgmPLMljqd partData = getPartData(LSDESIGNNUMBER, xuhao, lastSSBJGUID);
            if (partData == null) {
                log.warn("没有找到对应的零件数据");
                return;
            }
            //数据补全
            fillData(partData, lsData);
        } else {
            //设计序号字段无值，根据工艺序号（PROCESSNUMBER）+最新版本BOM（SSBJGUID）,找到唯一的零件
            String LSPROCESSNUMBER = lsData.getPROCESSNUMBER(); //临改表的工艺序号
            xuhao = 1;
            DgMomFgmPLMljqd partData = getPartData(LSPROCESSNUMBER, xuhao, lastSSBJGUID);
            if (partData == null) {
                log.warn("没有找到对应的零件数据");
                return;
            }
            //数据补全
            fillData(partData, lsData);
        }
    }

    /**
     * 查询所有包含cadcode的版本列表
     *
     * @param lscadcode
     * @return
     */
    public List<String> getSsbjguidList(String lscadcode) {
        QueryWrapper<DgMomFgmPLMljqd> wrapper = new QueryWrapper<>();
        wrapper.select("DISTINCT SSBJGUID")
                .like("SSBJGUID", lscadcode)
                .eq("MOMDATASTATE", "0")
                .orderByDesc("SSBJGUID");

        List<Object> result = dgMomFgmPLMljqdMapper.selectObjs(wrapper);

        return result.stream()//将MyBatis-Plus查询返回的Object列表安全地转换为String列表
                .map(obj -> (String) obj)
                .collect(Collectors.toList());
    }

    /**
     * 根据工艺序号/设计序号+最新版本BOM（SSBJGUID）,找到唯一的零件
     *
     * @param
     * @return
     */
    public DgMomFgmPLMljqd getPartData(String SerialNumber, int xuhao, String ssbjguid) {
        QueryWrapper<DgMomFgmPLMljqd> wrapper = new QueryWrapper<>();
        if (xuhao == 0) {//SerialNumber为设计序号
            wrapper.eq("DESIGNNUMBER", SerialNumber);
        } else {//SerialNumber为工艺序号
            wrapper.eq("PROCESSNUMBER", SerialNumber);
        }
        wrapper.eq("SSBJGUID", ssbjguid)
                .eq("MOMDATASTATE", "0");
        return dgMomFgmPLMljqdMapper.selectOne(wrapper);
    }

    /**
     * 数据补全
     *
     * @param partData 源数据
     * @param lsData   临改数据
     */
    public void fillData(DgMomFgmPLMljqd partData, DgMomFgmPLMljqdLsxg lsData) {
        if (partData == null || lsData == null) {
            log.warn("数据为空");
            return;
        }

        //需要检查补全的字段
        String[] fieldsToComplete = {
                "PROCESSROUTE", "PROCESSREMARK", "PROCESSMARGIN", "PROCESSNUMBER",
                "DESIGNREMARK", "DESIGNSIZE", "DESIGNNUMBER",
                "MATERIALREMARK", "MATERIELSIZE", "MATERIELMARK", "MATERIELNAME", "MATERIELCODE",
                "EXPENDQUOTAONE", "EXPENDQUOTATWO", "BOMEXPENDQUOTAONE", "BOMEXPENDQUOTATWO",
                "USEMATERIALDIAMETER", "USEMATERIALLENGTH", "USEMATERIALSIZE",
                "USEMATERIALTHICKNESS", "USEMATERIALWIDTH", "USEMATERIALMERGE", "USEMATERIALNUM",
                "WORKSHOP", "OUTWORKSHOP", "WORKSHOPLD",
                "MEASUREUNITONE", "MEASUREUNITTWO",
                "WEIGHT", "TOTALWEIGHT", "COLLECTWEIGHT",
                "USERATE", "HOTDEAL", "SOURCE", "PARTCODE", "BOMPARTTYPE",
                "DESIGNPRESSURE", "WORKPRESSURE", "WATERPRESSURE",
                "NAME", "NUM", "IFVIRTUAL", "BJVERSION",
                "SSBJBB", "BJTH",
                "PROCESSPARTOID", "PROCESSPARTDETAILOID", "BJID", "BEPART"
        };

        int buquanCount = 0;

        for (String fieldName : fieldsToComplete) {

            try {
                //获取源数据字段值
                Field Partfield = partData.getClass().getDeclaredField(fieldName);
                Partfield.setAccessible(true);
                Object PartfieldValue = Partfield.get(partData);

                //获取临改数据字段值
                Field LSfield = lsData.getClass().getDeclaredField(fieldName);
                LSfield.setAccessible(true);
                Object LSfieldValue = LSfield.get(lsData);

                //补全条件，源数据有值，但临改数据无值
                if ((LSfieldValue == null || LSfieldValue.equals("")) && PartfieldValue != null) {
                    LSfield.set(lsData, PartfieldValue);
                    log.info("补全字段{}:{} 成功", fieldName, PartfieldValue);
                    buquanCount++;
                }
            } catch (NoSuchFieldException e) {
                log.debug("{}字段不存在", fieldName);
            } catch (Exception e) {
                log.warn("补全字段 {} 失败: {}", fieldName, e.getMessage());
            }
        }
        if (buquanCount > 0) {
            log.info("补全{}个字段成功", buquanCount);
        }
    }
}
