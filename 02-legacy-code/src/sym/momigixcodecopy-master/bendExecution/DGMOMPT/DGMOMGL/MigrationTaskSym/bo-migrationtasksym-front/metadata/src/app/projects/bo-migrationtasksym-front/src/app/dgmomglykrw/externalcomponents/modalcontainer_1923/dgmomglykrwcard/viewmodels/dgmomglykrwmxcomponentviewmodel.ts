
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglykrwmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglykrwmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglykrwmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_1923_dgmomglykrwcard_dataGrid_dgmomglykrwmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglykrwmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": "\r\n(rowData) => { \r\n    console.log(\"rowData\", rowData)\r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}"
        },
        "binding": {
          "type": "Form",
          "path": "momProductionOrderId_MomProductionOrderId_momJobNumber",
          "fullPath": "MomProductionOrderId.MomProductionOrderId_momJobNumber",
          "isExpression": false,
          "value": "momProductionOrderId_MomProductionOrderId_momJobNumber"
        },
        "dataField": "momProductionOrderId.momProductionOrderId_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_o5q3",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_o5q3",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momProductionOrderId_MomProductionOrderId_momJobNumber",
            "fullPath": "MomProductionOrderId.MomProductionOrderId_momJobNumber",
            "isExpression": false,
            "value": "momProductionOrderId_MomProductionOrderId_momJobNumber"
          },
          "disable": false,
          "editable": false,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momJobNumber",
          "uri": "DGMOMGLYKRWMX.momProductionOrderId_MomProductionOrderId_momJobNumber",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_ih8z",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_ih8z",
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
          "path": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
          "fullPath": "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber"
        },
        "dataField": "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_0hkg",
          "defaultI18nValue": "部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_0hkg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
            "fullPath": "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber",
            "isExpression": false,
            "value": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber"
          },
          "disable": false,
          "maxLength": 255,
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momInspectionCode_f7a8e763_aw7c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_f7a8e763_aw7c",
        "size": {
          "width": 400
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": "(rowData) => { \r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}"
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
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momInspectionCode_f7a8e763_iznj",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionCode_f7a8e763_iznj",
          "size": {},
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
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momInspectionCode",
          "uri": "DGMOMGLYKRWMX.momInspectionCode",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momlnventory.momlnventory','momInspectionCode':'momInspectionCode','momPeriodValidity':'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity','momMaterialId.momMaterialId':'momBasicData.momBasicData','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit':'momBasicData.momBasicData_MomUnit','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode'}",
          "expandLevel": -1,
          "beforeShow": "momInspectionCodeF7a8e763IznjLookupPicking",
          "cascadeStatus": "enable"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialName_f0076405_ayqf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBasicData_MomBasicData_MomMaterialName_f0076405_ayqf",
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
          "path": "momBasicData_MomBasicData_MomMaterialName",
          "fullPath": "MomBasicData.MomBasicData_MomMaterialName",
          "isExpression": false,
          "value": "momBasicData_MomBasicData_MomMaterialName"
        },
        "dataField": "momBasicData.momBasicData_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialName_f0076405_non9",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBasicData_MomBasicData_MomMaterialName_f0076405_non9",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBasicData_MomBasicData_MomMaterialName",
            "fullPath": "MomBasicData.MomBasicData_MomMaterialName",
            "isExpression": false,
            "value": "momBasicData_MomBasicData_MomMaterialName"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMark_2dcb0e0c_qe57",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBasicData_MomBasicData_MomMark_2dcb0e0c_qe57",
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
          "path": "momBasicData_MomBasicData_MomMark",
          "fullPath": "MomBasicData.MomBasicData_MomMark",
          "isExpression": false,
          "value": "momBasicData_MomBasicData_MomMark"
        },
        "dataField": "momBasicData.momBasicData_MomMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMark_2dcb0e0c_44wx",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBasicData_MomBasicData_MomMark_2dcb0e0c_44wx",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBasicData_MomBasicData_MomMark",
            "fullPath": "MomBasicData.MomBasicData_MomMark",
            "isExpression": false,
            "value": "momBasicData_MomBasicData_MomMark"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomSpecifications_d8f71468_k65h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBasicData_MomBasicData_MomSpecifications_d8f71468_k65h",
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
          "path": "momBasicData_MomBasicData_MomSpecifications",
          "fullPath": "MomBasicData.MomBasicData_MomSpecifications",
          "isExpression": false,
          "value": "momBasicData_MomBasicData_MomSpecifications"
        },
        "dataField": "momBasicData.momBasicData_MomSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomSpecifications_d8f71468_6ejz",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBasicData_MomBasicData_MomSpecifications_d8f71468_6ejz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBasicData_MomBasicData_MomSpecifications",
            "fullPath": "MomBasicData.MomBasicData_MomSpecifications",
            "isExpression": false,
            "value": "momBasicData_MomBasicData_MomSpecifications"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_luq5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_luq5",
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
          "path": "momlnventory_Momlnventory_MomPhysicallnventory",
          "fullPath": "Momlnventory.Momlnventory_MomPhysicallnventory",
          "isExpression": false,
          "value": "momlnventory_Momlnventory_MomPhysicallnventory"
        },
        "dataField": "momlnventory.momlnventory_MomPhysicallnventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实物库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_btus",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_btus",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momlnventory_Momlnventory_MomPhysicallnventory",
            "fullPath": "Momlnventory.Momlnventory_MomPhysicallnventory",
            "isExpression": false,
            "value": "momlnventory_Momlnventory_MomPhysicallnventory"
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momNumber_f15316a3_e0jb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_f15316a3_e0jb",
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
          "path": "momNumber",
          "fullPath": "MomNumber",
          "isExpression": false,
          "value": "momNumber"
        },
        "dataField": "momNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "移库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momNumber_f15316a3_d5xy",
          "defaultI18nValue": "移库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_f15316a3_d5xy",
          "size": {},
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
          "disable": false,
          "minValue": 0.01,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "precision": 2,
          "thousand": ",",
          "decimal": ".",
          "prefix": "",
          "suffix": ""
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_b36b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_b36b",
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
          "path": "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
          "fullPath": "Momlnventory.Momlnventory_MomMaterialId_MomPeriodValidity",
          "isExpression": false,
          "value": "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity"
        },
        "dataField": "momlnventory.momlnventory_MomMaterialId_MomPeriodValidity",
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
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_xcxy",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_xcxy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
            "fullPath": "Momlnventory.Momlnventory_MomMaterialId_MomPeriodValidity",
            "isExpression": false,
            "value": "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity"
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
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": "(rowData) => { \r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}"
        },
        "binding": {
          "type": "Form",
          "path": "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移入货位",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_pn06",
          "defaultI18nValue": "移入货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_pn06",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
            "fullPath": "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomGoodsAllocation",
            "isExpression": false,
            "value": "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momGoodsAllocation",
          "uri": "DGMOMGLYKRWMX.momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn','momGoodsAllocation':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'}",
          "expandLevel": -1,
          "beforeShow": "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationE6ec9102Pn06LookupPicking",
          "cascadeStatus": "enable"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_dja6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_dja6",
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
          "path": "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移出货位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_m520",
          "defaultI18nValue": "移出货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_m520",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation",
            "fullPath": "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomGoodsAllocation",
            "isExpression": false,
            "value": "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx",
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
          "path": "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
          "fullPath": "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName"
        },
        "dataField": "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移入库区",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_2m9c",
          "defaultI18nValue": "移入库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_2m9c",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
            "fullPath": "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaName",
            "isExpression": false,
            "value": "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momReservoirAreaName",
          "uri": "DGMOMGLYKRWMX.momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'}",
          "expandLevel": -1,
          "beforeShow": "momReservoirAreaMoveOnMomReservoirAreaMoveOnMomReservoirAreaName9fff51522m9cLookupPicking",
          "cascadeStatus": "enable"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_91lo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_91lo",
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
          "path": "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName",
          "fullPath": "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName"
        },
        "dataField": "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移出库区",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_jzb9",
          "defaultI18nValue": "移出库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_jzb9",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName",
            "fullPath": "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaName",
            "isExpression": false,
            "value": "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": "(rowData) => { \r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}"
        },
        "binding": {
          "type": "Form",
          "path": "momBasicData_MomBasicData_MomMaterialCode",
          "fullPath": "MomBasicData.MomBasicData_MomMaterialCode",
          "isExpression": false,
          "value": "momBasicData_MomBasicData_MomMaterialCode"
        },
        "dataField": "momBasicData.momBasicData_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialCode_32196e32_khdz",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBasicData_MomBasicData_MomMaterialCode_32196e32_khdz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBasicData_MomBasicData_MomMaterialCode",
            "fullPath": "MomBasicData.MomBasicData_MomMaterialCode",
            "isExpression": false,
            "value": "momBasicData_MomBasicData_MomMaterialCode"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "momMaterialId.momMaterialId",
          "textField": "momMaterialId.momMaterialId_MomMaterialCode",
          "uri": "DGMOMGLYKRWMX.momBasicData_MomBasicData_MomMaterialCode",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomPeriodValidity':'momBasicData.momBasicData_MomPeriodValidity','momMaterialId.momMaterialId_MomInspectionCode':'momInspectionCode','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momMaterialId.momMaterialId_MomQuantity':'momNumber','id':'momlnventory.momlnventory','momMaterialId.momMaterialId':'momBasicData.momBasicData','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomUnit_1f0b4105_eyej",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBasicData_MomBasicData_MomUnit_1f0b4105_eyej",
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
          "path": "momBasicData_MomBasicData_MomUnit",
          "fullPath": "MomBasicData.MomBasicData_MomUnit",
          "isExpression": false,
          "value": "momBasicData_MomBasicData_MomUnit"
        },
        "dataField": "momBasicData.momBasicData_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomUnit_1f0b4105_nred",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBasicData_MomBasicData_MomUnit_1f0b4105_nred",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBasicData_MomBasicData_MomUnit",
            "fullPath": "MomBasicData.MomBasicData_MomUnit",
            "isExpression": false,
            "value": "momBasicData_MomBasicData_MomUnit"
          },
          "disable": false,
          "maxLength": 255,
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
      }
    ],
    "multiSelect": true,
    "editable": "viewModel.stateMachine['editable']",
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'dgmomglykrwmxAddItem1',
        params: {
        }
    })
    public dgmomglykrwmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglykrwmxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomglykrwmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglykrwmxcomponentviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglykrwmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public dgmomglykrwmxcomponentviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1',
        params: {
            materialcode: '{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/momBasicData/momBasicData_MomMaterialCode}'
        },
        paramDescriptions: {
            materialcode: { type: 'any' }
        }
    })
    public dgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenBatchEditDialog1',
        params: {
            frameId: '#{dgmomglykrwmx-component}',
            transitAction: 'Edit'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            transitAction: { type: 'string' }
        }
    })
    public rootviewmodelopenBatchEditDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow',
        params: {
            ckid: '{DATA~/#{root-component}/momWarehouseId/momWarehouseId}',
            status: '{DATA~/#{root-component}/momGenerationMethod}',
            materialId: '{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/momBasicData/momBasicData}'
        },
        paramDescriptions: {
            ckid: { type: 'any' },
            status: { type: 'any' },
            materialId: { type: 'any' }
        }
    })
    public momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow',
        params: {
            ckid: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            ckid: { type: 'any' }
        }
    })
    public momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1',
        params: {
            ckid: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            ckid: { type: 'any' }
        }
    })
    public dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1(commandParam?: any): Observable<any> { return; }

}