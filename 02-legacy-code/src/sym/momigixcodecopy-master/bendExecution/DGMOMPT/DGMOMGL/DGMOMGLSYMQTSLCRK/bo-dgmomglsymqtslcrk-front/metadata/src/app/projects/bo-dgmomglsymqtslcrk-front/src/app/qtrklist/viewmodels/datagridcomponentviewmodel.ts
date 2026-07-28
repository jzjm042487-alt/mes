
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "dataGrid",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momDocumentCode_c29d130e_drqh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentCode_c29d130e_drqh",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momDocumentCode",
          "fullPath": "MomDocumentCode",
          "isExpression": false,
          "value": "momDocumentCode"
        },
        "dataField": "momDocumentCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单据编码",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDocumentTime_e64eb5cd_x9zm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentTime_e64eb5cd_x9zm",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momDocumentTime",
          "fullPath": "MomDocumentTime",
          "isExpression": false,
          "value": "momDocumentTime"
        },
        "dataField": "momDocumentTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "单据时间",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momWarehouse_27c2d0e8_mmb4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouse_27c2d0e8_mmb4",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momWarehouse",
          "fullPath": "MomWarehouse",
          "isExpression": false,
          "value": "momWarehouse"
        },
        "dataField": "momWarehouse",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDocumentStatus_7ccfd50b_skoe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentStatus_7ccfd50b_skoe",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momDocumentStatus",
          "fullPath": "MomDocumentStatus",
          "isExpression": false,
          "value": "momDocumentStatus"
        },
        "dataField": "momDocumentStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "单据状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "存草稿",
            "value": "0"
          },
          {
            "name": "已完成",
            "value": "1"
          },
          {
            "name": "已红冲",
            "value": "2"
          },
          {
            "name": "待出库",
            "value": "3"
          },
          {
            "name": "待入库",
            "value": "4"
          },
          {
            "name": "借出待还回",
            "value": "5"
          },
          {
            "name": "借入待还回",
            "value": "6"
          },
          {
            "name": "已出库待收货",
            "value": "7"
          }
        ],
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "change",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momTeamName_b338b112_u4ia",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTeamName_b338b112_u4ia",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momTeamName",
          "fullPath": "MomTeamName",
          "isExpression": false,
          "value": "momTeamName"
        },
        "dataField": "momTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组名称",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momHandledBy_9c5fb0df_mvr5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHandledBy_9c5fb0df_mvr5",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momHandledBy",
          "fullPath": "MomHandledBy",
          "isExpression": false,
          "value": "momHandledBy"
        },
        "dataField": "momHandledBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "经手人",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMaterialName_9b97ac87_d93u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialName_9b97ac87_d93u",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialName",
          "fullPath": "MomMaterialName",
          "isExpression": false,
          "value": "momMaterialName"
        },
        "dataField": "momMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMaterialCode_a1a50c36_6k6f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialCode_a1a50c36_6k6f",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialCode",
          "fullPath": "MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialCode"
        },
        "dataField": "momMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMark_3a575126_n9nk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMark_3a575126_n9nk",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momMark",
          "fullPath": "MomMark",
          "isExpression": false,
          "value": "momMark"
        },
        "dataField": "momMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momSpecifications_a42e5cbc_zr38",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecifications_a42e5cbc_zr38",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momSpecifications",
          "fullPath": "MomSpecifications",
          "isExpression": false,
          "value": "momSpecifications"
        },
        "dataField": "momSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momUnit_c679e760_why8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUnit_c679e760_why8",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momUnit",
          "fullPath": "MomUnit",
          "isExpression": false,
          "value": "momUnit"
        },
        "dataField": "momUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInspectionCode_bcd66eae_xl6a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_bcd66eae_xl6a",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momInspectionCode",
          "fullPath": "MomInspectionCode",
          "isExpression": false,
          "value": "momInspectionCode"
        },
        "dataField": "momInspectionCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检验编码",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momBakingCount_39e48061_ud5u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingCount_39e48061_ud5u",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momBakingCount",
          "fullPath": "MomBakingCount",
          "isExpression": false,
          "value": "momBakingCount"
        },
        "dataField": "momBakingCount",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "烘焙次数",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "number",
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momPeriodValidity_393dee1a_zvyo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_393dee1a_zvyo",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momPeriodValidity",
          "fullPath": "MomPeriodValidity",
          "isExpression": false,
          "value": "momPeriodValidity"
        },
        "dataField": "momPeriodValidity",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "有效期",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momNumber_f338b9a5_dqg8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_f338b9a5_dqg8",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momNumber",
          "fullPath": "MomNumber",
          "isExpression": false,
          "value": "momNumber"
        },
        "dataField": "momNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "数量",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momGoodsAllocation_496823db_7i06",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_496823db_7i06",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momGoodsAllocation",
          "fullPath": "MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocation"
        },
        "dataField": "momGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momReservoirAreaName_711d468f_ys6t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaName_711d468f_ys6t",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momReservoirAreaName",
          "fullPath": "MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirAreaName"
        },
        "dataField": "momReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momIsSpecialUse_f7e1726e_kt6w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsSpecialUse_f7e1726e_kt6w",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momIsSpecialUse",
          "fullPath": "MomIsSpecialUse",
          "isExpression": false,
          "value": "momIsSpecialUse"
        },
        "dataField": "momIsSpecialUse",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否专用",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "否",
            "value": "0"
          },
          {
            "name": "是",
            "value": "1"
          }
        ],
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "enum"
        }
      }
    ],
    "multiSelect": true,
    "showLineNumber": false,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'ChangePage1',
        params: {
            loadCommandName: 'rootviewmodelsearch1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelopenDialog1',
        params: {
            config: '{"width":"1500","height":"800","title":"其他入库","cancelChanges":true}',
            modalId: 'modalcontainer_2735',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndEdit1","type":"qtrk"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelopenDialog2',
        params: {
            config: '{"width":"1500","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_2114',
            params: '{"id":"{DATA~/#{data-grid-component}/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

}