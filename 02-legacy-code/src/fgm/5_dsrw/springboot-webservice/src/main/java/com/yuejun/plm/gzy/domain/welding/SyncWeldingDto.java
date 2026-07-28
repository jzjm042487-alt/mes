package com.yuejun.plm.gzy.domain.welding;

import com.yuejun.plm.gzy.domain.Common;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author guozy
 * @title: SyncWeldingDto
 * @projectName springboot-webservice
 * @Description
 *  {
 *   "ssbjguid": "05b3db08-193a-4e3a-82c4-36f319457fd8",
 *   "ssbjbb": "A",
 *   "bjth": "193N223MX",
 *   "data": [
 *     {
 *       "idoftheprimarytable": "主表id",
 *       "objecttype": "单焊缝明细表",
 *       "ljqdth": "185N2417MX",
 *       "partname": "屏式过热器集箱",
 *       "bepart": "185N2417",
 *       "hfmxb": [
 *         {
 *           "idoftheprimarytable": "主表id",
 *           "theidofthesubtable": "子表id",
 *           "objecttype": "单焊缝明细表子表",
 *           "bepart": "185N2417",
 *           "hflx": "大管角焊缝",
 *           "hfbm": "k",
 *           "basemetal1code": "5700000088",
 *           "parentdrawing1": "185N2417-7-0",
 *           "basemetal1name": "筒身",
 *           "basemetal1grade": "sa-335p91",
 *           "basemetal1designspecifications": "φ508×80;l=11642",
 *           "basemetal1materialspecifications": "φ508×80",
 *           "basematerial2coding": "5700000099",
 *           "parentdrawing2": "143n2417-6-2",
 *           "basemetal2name": "管接头",
 *           "basemetal2grades": "sa-335p91",
 *           "basemetal2designspecifications": "φ298.5×65",
 *           "basemetal2materialspecifications": "φ298.5×65",
 *           "weldingnumber": "7",
 *           "weldingrecordnumber": "28-ns",
 *           "wpsnumber": "smaw-fe5b2.fe5b2-111-12019",
 *           "winumber": "185N2417wic02",
 *           "weldinfo": [
 *             {
 *               "theidofthesubtable": "子表id",
 *               "consumablesquorumchartid": "焊材定额表id",
 *               "objecttype": "焊材定额表",
 *               "weldingsteps": "焊条电弧焊,e9015-b91,φ3.2,装点、打底；",
 *               "hjff": "焊条电弧焊",
 *               "hclx": "焊条",
 *               "weldname": "e9015-b91",
 *               "weldspecifications": "φ3.2",
 *               "singleweldquota": "0.212",
 *               "sdgs": "10:00",
 *               "degs": "12:00",
 *               "welderquality": "焊工资质"
 *             }
 *           ]
 *         }
 *       ]
 *     }
 *   ]
 * }
 */
@Data
public class SyncWeldingDto extends Common {
    @NotEmpty
    @Valid
    private List<SyncWelding> data;
    public List<SyncWelding> buildSyncWeldings() {
        data.forEach(x->{
            x.setSsbjbb(super.getSsbjbb());
            x.setSsbjguid(super.getBjth() + "-" + x.getSsbjbb());
        });
        return data;
    }
}
