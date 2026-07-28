
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodel extends ViewModel {
    public bindingPath = '/ljslcrkmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_ljslcrkmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_ljslcrkmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_2114_qthcrkwh_dataGrid_ljslcrkmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_ljslcrkmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt",
        "size": {
          "width": 300
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialId_MomMaterialId_MomMaterialName",
          "fullPath": "MomMaterialId.MomMaterialId_MomMaterialName",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMaterialName"
        },
        "dataField": "momMaterialId.momMaterialId_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialName",
            "fullPath": "MomMaterialId.MomMaterialId_MomMaterialName",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMaterialName"
          },
          "disable": false,
          "dataSource": {
            "uri": "LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName",
            "displayName": "其他申领基础数据帮助",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momMaterialName",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "id": "momMaterialId.momMaterialId",
            "momMaterialCode": "momMaterialId.momMaterialId_MomMaterialCode",
            "momMaterialName": "momMaterialId.momMaterialId_MomMaterialName",
            "momMark": "momMaterialId.momMaterialId_MomMark",
            "momSpecifications": "momMaterialId.momMaterialId_MomSpecifications",
            "momUnit": "momMaterialId.momMaterialId_MomUnit",
            "momPeriodValidity": "momPeriodValidity",
            "momInspectionCode": "momInspectionCode"
          },
          "displayType": "List",
          "lookupPicked": "momMaterialIdMomMaterialIdMomMaterialName510cd790Gr60LookupPicked",
          "enableExtendLoadMethod": true,
          "editable": true,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": false,
          "enableCascade": false
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          },
          "styler": null
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi",
        "size": {
          "width": 300
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialId_MomMaterialId_MomMaterialCode",
          "fullPath": "MomMaterialId.MomMaterialId_MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMaterialCode"
        },
        "dataField": "momMaterialId.momMaterialId_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_5op8",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_5op8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialCode",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMaterialCode"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialId_MomMaterialId_MomMark",
          "fullPath": "MomMaterialId.MomMaterialId_MomMark",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMark"
        },
        "dataField": "momMaterialId.momMaterialId_MomMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMark_a9deeb5f_s5fs",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMark_a9deeb5f_s5fs",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMark",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMark"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momInspectionCode_a3fa103a_i4la",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_a3fa103a_i4la",
        "size": {
          "width": 300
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
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momInspectionCode_a3fa103a_b49w",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionCode_a3fa103a_b49w",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInspectionCode",
            "isExpression": false,
            "value": "momInspectionCode"
          },
          "disable": false,
          "maxLength": 255,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "resourceId": "modalcontainer_2114_qthcrkwh_momPeriodValidity_335754bd_ensv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_335754bd_ensv",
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
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "有效期",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momPeriodValidity_335754bd_l97m",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPeriodValidity_335754bd_l97m",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPeriodValidity",
            "isExpression": false,
            "value": "momPeriodValidity"
          }
        },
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
        "resourceId": "modalcontainer_2114_qthcrkwh_momBakingCount_2ee298ac_qhrp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingCount_2ee298ac_qhrp",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": "(rowData) => { \r\n\r\n    if (rowData['momMaterialId']['momMaterialId_MomMaterialName'] == '焊丝') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}"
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
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momBakingCount_2ee298ac_0gih",
          "defaultI18nValue": "烘焙次数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBakingCount_2ee298ac_0gih",
          "size": {},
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
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 0
        },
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
        "resourceId": "modalcontainer_2114_qthcrkwh_momQuantity_77d9f688_rmcq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momQuantity_77d9f688_rmcq",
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
          "path": "momQuantity",
          "fullPath": "MomQuantity",
          "isExpression": false,
          "value": "momQuantity"
        },
        "dataField": "momQuantity",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "入库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momQuantity_77d9f688_3d4w",
          "defaultI18nValue": "入库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momQuantity_77d9f688_3d4w",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momQuantity",
            "isExpression": false,
            "value": "momQuantity"
          },
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
        },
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
        "resourceId": "modalcontainer_2114_qthcrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um",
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
          "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "isExpression": false,
            "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
          },
          "disable": false,
          "dataSource": {
            "uri": "LJSLCRKMX.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "displayName": "货位帮助其它焊材用",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momGoodsAllocation",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "id": "momGoodsAllocation.momGoodsAllocation",
            "momGoodsAllocation": "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
            "momReservoirAreaMessage.momReservoirAreaMessage": "momReservoirArea.momReservoirArea",
            "momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName": "momReservoirArea.momReservoirArea_MomReservoirAreaName"
          },
          "displayType": "List",
          "lookupPicking": "momGoodsAllocationMomGoodsAllocationMomGoodsAllocation77f232f3Uz29LookupPicking",
          "enableExtendLoadMethod": true,
          "editable": true,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": true,
          "enableCascade": false
        },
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialId_MomMaterialId_MomSpecifications",
          "fullPath": "MomMaterialId.MomMaterialId_MomSpecifications",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomSpecifications"
        },
        "dataField": "momMaterialId.momMaterialId_MomSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomSpecifications_cd59270c_pqu2",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomSpecifications_cd59270c_pqu2",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomSpecifications",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomSpecifications"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialId_MomMaterialId_MomUnit",
          "fullPath": "MomMaterialId.MomMaterialId_MomUnit",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomUnit"
        },
        "dataField": "momMaterialId.momMaterialId_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomUnit_5fc14fd2_7r73",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomUnit_5fc14fd2_7r73",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomUnit",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomUnit"
          },
          "disable": false,
          "maxLength": 255,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_5q4t",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_5q4t",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "isExpression": false,
            "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momIsSpecialUse_5b223a25_xcox",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsSpecialUse_5b223a25_xcox",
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
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momIsSpecialUse_5b223a25_smqg",
          "defaultI18nValue": "是否专用",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momIsSpecialUse_5b223a25_smqg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momIsSpecialUse",
            "isExpression": false,
            "value": "momIsSpecialUse"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "valueChanged": "this.viewModel.momIsSpecialUseValueChanged($event)",
          "data": [
            {
              "name": "否",
              "value": "0"
            },
            {
              "name": "是",
              "value": "1"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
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
        "updateOn": "change",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momJobNumber_a4ae188b_xni0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobNumber_a4ae188b_xni0",
        "size": {
          "width": 400
        },
        "readonly": {
          "useQuote": true,
          "type": "Expression",
          "isExpression": true,
          "value": "this.viewModel.expressionResult['a4ae188b-964a-438c-b814-4a0a1451a984_readonly']"
        },
        "binding": {
          "type": "Form",
          "path": "momJobNumber",
          "fullPath": "MomJobNumber",
          "isExpression": false,
          "value": "momJobNumber"
        },
        "dataField": "momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
        "editor": {
          "type": "MultiTextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momJobNumber_a4ae188b_p8yp",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJobNumber_a4ae188b_p8yp",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJobNumber",
            "fullPath": "MomJobNumber",
            "isExpression": false,
            "value": "momJobNumber"
          },
          "disable": false,
          "maxLength": 255
        },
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
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momComponentDrawing_4a4c2665_njur",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momComponentDrawing_4a4c2665_njur",
        "size": {
          "width": 300
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momComponentDrawing",
          "fullPath": "MomComponentDrawing",
          "isExpression": false,
          "value": "momComponentDrawing"
        },
        "dataField": "momComponentDrawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momComponentDrawing_4a4c2665_9yoo",
          "defaultI18nValue": "部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momComponentDrawing_4a4c2665_9yoo",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momComponentDrawing",
            "fullPath": "MomComponentDrawing",
            "isExpression": false,
            "value": "momComponentDrawing"
          },
          "disable": false,
          "maxLength": 36,
          "isPassword": false,
          "enableViewPassword": false
        },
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
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2114_qthcrkwh_momWorkOrderRemarks_22eb2b85_11wa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkOrderRemarks_22eb2b85_11wa",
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
          "path": "momWorkOrderRemarks",
          "fullPath": "MomWorkOrderRemarks",
          "isExpression": false,
          "value": "momWorkOrderRemarks"
        },
        "dataField": "momWorkOrderRemarks",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "备注",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2114_qthcrkwh_momWorkOrderRemarks_22eb2b85_3lfy",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWorkOrderRemarks_22eb2b85_3lfy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWorkOrderRemarks",
            "isExpression": false,
            "value": "momWorkOrderRemarks"
          },
          "disable": false,
          "maxLength": 4000,
          "isPassword": false,
          "enableViewPassword": false
        },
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
      }
    ],
    "multiSelect": true,
    "editable": "viewModel.stateMachine['editable']",
    "showLineNumber": false,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'ljslcrkmxAddItem1',
        params: {
        }
    })
    public ljslcrkmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ljslcrkmxRemoveItem1',
        params: {
            id: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public ljslcrkmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{ljslcrkmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momIsSpecialUseValueChanged',
        params: {
            sfzy: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}'
        },
        paramDescriptions: {
            sfzy: { type: 'any' }
        }
    })
    public momIsSpecialUseValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momIsSpecialUseFieldValueChanged',
        params: {
            sfzy: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}'
        },
        paramDescriptions: {
            sfzy: { type: 'any' }
        }
    })
    public momIsSpecialUseFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking',
        params: {
            momstoreid: '{DATA~/#{root-component}/momWarehouse/momWarehouse}',
            reservoirareaid: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momReservoirArea/momReservoirArea}'
        },
        paramDescriptions: {
            momstoreid: { type: 'any' },
            reservoirareaid: { type: 'any' }
        }
    })
    public momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged',
        params: {
            wlname: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momMaterialId/momMaterialId_MomMaterialName}'
        },
        paramDescriptions: {
            wlname: { type: 'any' }
        }
    })
    public momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

}