package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.task;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.entity.changeset.IChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConverter;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.dto.BidConfiguration;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.sql.TaskSql;
import io.iec.edp.caf.commons.utils.CollectionUtils;

import java.util.Arrays;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/17$
 * @see
 */
public class SynchronousBid extends BaseService {
    private static final String DGMOMGLLJJSCZXBSMX = "DGMOMGLLJJSCZXBSMX";

    public void synchronousBid() {
        SessionUtils.executeMethodWithSW(() -> {
            //标书配置lcp
            IStandardLcp pzLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJJSCZXBSPZ.getNameSpace());

            System.out.print("开始同步标书配置11");
            List<BidConfiguration> mainData = sqlQuery(TaskSql.queryData, new BaseConvertToList<BidConfiguration>() {
            });
            ModifyChangeDetail changeMain = null;
            if (!CollectionUtils.isEmpty(mainData)) {
                for (BidConfiguration bidConfiguration : mainData) {
                    IEntityData defaultMain = pzLcp.retrieveDefault();
                    changeMain = new ModifyChangeDetail(defaultMain.getID());
                    changeMain.setItem("MomBidNumber", bidConfiguration.getMomBidNumber());
                    List<BidConfiguration> detailData = sqlQuery(TaskSql.queryManufacturerSql.replace("%s", bidConfiguration.getMomBidNumber()), new BaseConvertToList<BidConfiguration>() {
                    });
                    if (!CollectionUtils.isEmpty(detailData))
                        for (BidConfiguration detail : detailData) {
                            IEntityData defaultChild = pzLcp.retrieveDefaultChild(Arrays.asList(DGMOMGLLJJSCZXBSMX), Arrays.asList(defaultMain.getID()));
                            ModifyChangeDetail changeDetail = new ModifyChangeDetail(defaultChild.getID());
                            changeDetail.setItem("MomManufacturer", detail.getMomManufacturer());
                            changeMain.addChildChangeSet(DGMOMGLLJJSCZXBSMX, changeDetail);

                        }
                    pzLcp.modify(changeMain);
                }

                pzLcp.save();
            }
            return Result.success("同步成功");
        });
    }
}
