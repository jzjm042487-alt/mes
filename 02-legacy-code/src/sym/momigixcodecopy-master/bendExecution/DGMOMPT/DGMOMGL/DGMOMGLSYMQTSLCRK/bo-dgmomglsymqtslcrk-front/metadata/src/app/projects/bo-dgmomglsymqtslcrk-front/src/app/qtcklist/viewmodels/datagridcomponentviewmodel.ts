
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
        "resourceId": "momDocumentCode_c29d130e_8fbz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentCode_c29d130e_8fbz",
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
        "resourceId": "momDocumentTime_e64eb5cd_zvhl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentTime_e64eb5cd_zvhl",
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
        "resourceId": "momWarehouse_27c2d0e8_jxtf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouse_27c2d0e8_jxtf",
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
        "resourceId": "momDocumentStatus_7ccfd50b_2dgd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentStatus_7ccfd50b_2dgd",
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
        "resourceId": "momDocumentType_455ef979_92od",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentType_455ef979_92od",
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
          "path": "momDocumentType",
          "fullPath": "MomDocumentType",
          "isExpression": false,
          "value": "momDocumentType"
        },
        "dataField": "momDocumentType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "单据类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "申领入库",
            "value": "0"
          },
          {
            "name": "申领出库",
            "value": "1"
          },
          {
            "name": "退库",
            "value": "2"
          },
          {
            "name": "借出",
            "value": "3"
          },
          {
            "name": "借入",
            "value": "4"
          },
          {
            "name": "报损",
            "value": "5"
          },
          {
            "name": "报溢",
            "value": "6"
          },
          {
            "name": "其他入库",
            "value": "7"
          },
          {
            "name": "其他出库",
            "value": "8"
          },
          {
            "name": "其他车间出库",
            "value": "9"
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
        "resourceId": "momMaterialName_9b97ac87_2qb6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialName_9b97ac87_2qb6",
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
        "resourceId": "momMaterialCode_a1a50c36_bync",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialCode_a1a50c36_bync",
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
        "resourceId": "momMark_3a575126_hg82",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMark_3a575126_hg82",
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
        "resourceId": "momSpecifications_a42e5cbc_2iu6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecifications_a42e5cbc_2iu6",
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
        "resourceId": "momUnit_c679e760_ww55",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUnit_c679e760_ww55",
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
        "resourceId": "momInspectionCode_bcd66eae_9tsc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_bcd66eae_9tsc",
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
        "resourceId": "momPeriodValidity_393dee1a_0ukc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_393dee1a_0ukc",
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
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momNumber_f338b9a5_j9vu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_f338b9a5_j9vu",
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
        "resourceId": "momGoodsAllocation_496823db_xui2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_496823db_xui2",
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
        "resourceId": "momReservoirAreaName_711d468f_47l2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaName_711d468f_47l2",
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
        "resourceId": "momIsSpecialUse_f7e1726e_pg7c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsSpecialUse_f7e1726e_pg7c",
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
            "value": "not"
          },
          {
            "name": "是",
            "value": "is"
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
      },
      {
        "type": "GridField",
        "resourceId": "momTeamName_b338b112_t5zl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTeamName_b338b112_t5zl",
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
        "resourceId": "momHandledBy_9c5fb0df_jeb1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHandledBy_9c5fb0df_jeb1",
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
        "resourceId": "momApplicant_7f7bc000_x7sv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momApplicant_7f7bc000_x7sv",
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
          "path": "momApplicant",
          "fullPath": "MomApplicant",
          "isExpression": false,
          "value": "momApplicant"
        },
        "dataField": "momApplicant",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "申请人",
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
          "type": "none"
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
            config: '{"width":"1500","height":"800","title":"其他出库","cancelChanges":true}',
            modalId: 'modalcontainer_3191',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndView1","type":"qtck"}'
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
            modalId: 'modalcontainer_2807',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

}