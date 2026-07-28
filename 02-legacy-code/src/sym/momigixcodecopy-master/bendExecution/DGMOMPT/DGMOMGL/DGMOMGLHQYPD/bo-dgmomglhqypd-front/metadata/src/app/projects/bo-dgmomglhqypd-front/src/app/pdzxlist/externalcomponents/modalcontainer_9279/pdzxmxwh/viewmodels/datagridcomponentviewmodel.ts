
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer9279pdzxmxwhDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_9279_pdzxmxwh_dataGrid",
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检验编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_7dmt",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_7dmt",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode"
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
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
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "holdPlace": false,
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_ioxl",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_ioxl",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity"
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
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_608d",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_608d",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_b7rc",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_b7rc",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode"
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_brf0",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_brf0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName"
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_doew",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_doew",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications"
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_l0hf",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_l0hf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark"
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momPhysicalInventory_ee706132_e5gh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPhysicalInventory_ee706132_e5gh",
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
          "path": "momPhysicalInventory",
          "fullPath": "MomPhysicalInventory",
          "isExpression": false,
          "value": "momPhysicalInventory"
        },
        "dataField": "momPhysicalInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实物库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momPhysicalInventory_ee706132_bgmq",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPhysicalInventory_ee706132_bgmq",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPhysicalInventory",
            "isExpression": false,
            "value": "momPhysicalInventory"
          },
          "disable": false,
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryNumber_b69367f3_pngc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryNumber_b69367f3_pngc",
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
          "path": "momInventoryNumber",
          "fullPath": "MomInventoryNumber",
          "isExpression": false,
          "value": "momInventoryNumber"
        },
        "dataField": "momInventoryNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "盘点数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryNumber_b69367f3_q347",
          "defaultI18nValue": "盘点数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryNumber_b69367f3_q347",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryNumber",
            "isExpression": false,
            "value": "momInventoryNumber"
          },
          "disable": false,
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_profitLossFigures_3a1dbb30_ubp9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "profitLossFigures_3a1dbb30_ubp9",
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
          "path": "profitLossFigures",
          "fullPath": "ProfitLossFigures",
          "isExpression": false,
          "value": "profitLossFigures"
        },
        "dataField": "profitLossFigures",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "盈亏数",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_profitLossFigures_3a1dbb30_h6p6",
          "defaultI18nValue": "盈亏数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "profitLossFigures_3a1dbb30_h6p6",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "profitLossFigures",
            "isExpression": false,
            "value": "profitLossFigures"
          },
          "disable": false,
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
        "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryTime_3a789b03_sfna",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryTime_3a789b03_sfna",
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
          "path": "momInventoryTime",
          "fullPath": "MomInventoryTime",
          "isExpression": false,
          "value": "momInventoryTime"
        },
        "dataField": "momInventoryTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "盘点时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "盘点时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "format": "'yyyy-MM-dd'",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "holdPlace": false,
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "modalcontainer_9279_pdzxmxwh_momInventoryTime_3a789b03_hnyf",
          "defaultI18nValue": "盘点时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryTime_3a789b03_hnyf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryTime",
            "fullPath": "MomInventoryTime",
            "isExpression": false,
            "value": "momInventoryTime"
          }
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      }
    ],
    "multiSelect": false,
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
        name: 'ChangePage1',
        params: {
            loadCommandName: 'rootInit21',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momInventoryNumberFieldValueChanged',
        params: {
        }
    })
    public momInventoryNumberFieldValueChanged(commandParam?: any): Observable<any> { return; }

}