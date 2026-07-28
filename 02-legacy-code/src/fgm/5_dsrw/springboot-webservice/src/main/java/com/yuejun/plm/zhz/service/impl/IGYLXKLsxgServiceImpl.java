package com.yuejun.plm.zhz.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgy;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgyk;
import com.yuejun.domain.mapper.DgMomFgmPLMgyMapper;
import com.yuejun.domain.service.DgMomFgmPLMgykService;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgykLG;
import com.yuejun.plm.zhz.mapper.GYLXKLsxgMapper;
import com.yuejun.plm.zhz.service.IGYLXKLsxgService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class IGYLXKLsxgServiceImpl extends ServiceImpl<GYLXKLsxgMapper, DgMomFgmPLMgykLG> implements IGYLXKLsxgService {

    @Autowired
    private GYLXKLsxgMapper gylxklsxgMapper;

    @Autowired
    private DgMomFgmPLMgykService dgMomFgmPLMgykService;

    @Autowired
    private DgMomFgmPLMgyMapper dgMomFgmPLMgyMapper;


    @Override
    @Transactional
    public void findljIDreCard() {
        //查询到临改工艺卡的信息
        QueryWrapper<DgMomFgmPLMgykLG> Wrapper = new QueryWrapper();
            Wrapper.eq("MOMDATASTATE","0")
                    .eq("ISHANDLE","0");

        List<DgMomFgmPLMgykLG> LGgyks = gylxklsxgMapper.selectList(Wrapper);


        //循环遍历临改工艺卡
        for (DgMomFgmPLMgykLG lgGyk : LGgyks) {
            Map<String, Object> mapgy = new HashMap<>();
            mapgy.put("CARDFILEID", lgGyk.getSourceProcessCardID());
            mapgy.put("CARDFILEVERSION", lgGyk.getSourceProcessCardVersion());
            mapgy.put("BJTH", lgGyk.getBJTH()+"MX");
            //根据源工艺卡ID,源工艺卡版本和部件图号查询源工艺卡信息
            List<DgMomFgmPLMgyk> ygyks = dgMomFgmPLMgykService.listByMap(mapgy);

            //判空
            if (ygyks.isEmpty()){
                log.warn("源工艺卡不存在------");
            }
            else {
                String partlistid= "";
                //根据源工艺卡的上级主键，查询到源工艺路线信息，找到PARTLISTID（零件清单行ID）
                for (DgMomFgmPLMgyk ygyk : ygyks) {
                    String parentid = ygyk.getPARENTID();   //源工艺卡的上级主键
                    DgMomFgmPLMgy ygy = dgMomFgmPLMgyMapper.selectById(parentid);//查询到源工艺路线信息
                    partlistid = ygy.getPARTLISTID();//获取零件清单行ID
                    log.info("源工艺卡的所属零件清单行ID地方    为：{}",partlistid);
                }
                log.info("源工艺卡的所属零件清单行ID为：{}",partlistid);
                //将获取到的零件清单行ID存入临改表的所属零件ID字段中
                lgGyk.setSSLJID(partlistid);
            }
            lgGyk.setISHandle("1");   //标记为已处理
        }
        //批量更新工艺卡临改表数据
        saveOrUpdateBatch(LGgyks);

    }
}
