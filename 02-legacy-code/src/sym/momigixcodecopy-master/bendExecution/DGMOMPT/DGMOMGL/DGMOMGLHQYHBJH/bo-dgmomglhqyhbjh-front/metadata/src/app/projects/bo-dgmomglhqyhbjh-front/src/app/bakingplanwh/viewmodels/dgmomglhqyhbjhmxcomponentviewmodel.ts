
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DgmomglhqyhbjhmxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglhqyhbjhmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglhqyhbjhmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglhqyhbjhmx": {
    "type": "DataGrid",
    "resourceId": "dataGrid_dgmomglhqyhbjhmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglhqyhbjhmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh",
        "size": {
          "width": 150
        },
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
        "dataField": "momProductionOrderId.momProductionOrderId_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_d8mu",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_d8mu",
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
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momJobNumber",
          "uri": "DGMOMGLHQYHBJHMX.momProductionOrderId_MomProductionOrderId_momJobNumber",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'}",
          "clear": "this.viewModel.momProductionOrderIdMomProductionOrderIdmomJobNumberClear($event)",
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
        "resourceId": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_k29h",
        "visible": {
          "useQuote": true,
          "type": "Expression",
          "isExpression": true,
          "value": "this.viewModel.expressionResult['b16fe1be-8f9f-410a-8798-ca865a6aed18_visible']"
        },
        "id": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_k29h",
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
          "resourceId": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_6e4t",
          "defaultI18nValue": "部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_6e4t",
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
        "resourceId": "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo",
        "size": {
          "width": 350
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momMaterialID_MomMaterialID_MomMaterialCode",
          "fullPath": "MomMaterialID.MomMaterialID_MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomMaterialCode"
        },
        "dataField": "momMaterialID.momMaterialID_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_95gj",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_95gj",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialID_MomMaterialID_MomMaterialCode",
            "fullPath": "MomMaterialID.MomMaterialID_MomMaterialCode",
            "isExpression": false,
            "value": "momMaterialID_MomMaterialID_MomMaterialCode"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "momMark",
          "textField": "momMaterialCode",
          "uri": "DGMOMGLHQYHBJHMX.momMaterialID_MomMaterialID_MomMaterialCode",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momMaterialID.momMaterialID,momMaterialID.momMaterialID_ID','momMaterialCode':'momMaterialID.momMaterialID_MomMaterialCode','momMaterialName':'momMaterialID.momMaterialID_MomMaterialName','momMark':'momMaterialID.momMaterialID_MomMark','momSpecifications':'momMaterialID.momMaterialID_MomSpecifications','momUnit':'momMaterialID.momMaterialID_MomUnit','momPeriodValidity':'momInventory.momInventory_MomMaterialId_MomPeriodValidity'}",
          "onShown": "this.viewModel.momMaterialIDMomMaterialIDMomMaterialCodeOnShown($event)",
          "clear": "this.viewModel.momProductionOrderIdMomProductionOrderIdmomJobNumberClear($event)",
          "expandLevel": -1,
          "beforeShow": "momMaterialIDMomMaterialIDMomMaterialCode2a7f28c195gjLookupPicking",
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
        "resourceId": "momMaterialID_MomMaterialID_MomMaterialName_064b5b46_qpa5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomMaterialName_064b5b46_qpa5",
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
          "path": "momMaterialID_MomMaterialID_MomMaterialName",
          "fullPath": "MomMaterialID.MomMaterialID_MomMaterialName",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomMaterialName"
        },
        "dataField": "momMaterialID.momMaterialID_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterialID_MomMaterialID_MomMaterialName_064b5b46_6scj",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialID_MomMaterialID_MomMaterialName_064b5b46_6scj",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialID_MomMaterialID_MomMaterialName",
            "fullPath": "MomMaterialID.MomMaterialID_MomMaterialName",
            "isExpression": false,
            "value": "momMaterialID_MomMaterialID_MomMaterialName"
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
        "resourceId": "momMaterialID_MomMaterialID_MomMark_270eebf1_56xd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomMark_270eebf1_56xd",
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
          "path": "momMaterialID_MomMaterialID_MomMark",
          "fullPath": "MomMaterialID.MomMaterialID_MomMark",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomMark"
        },
        "dataField": "momMaterialID.momMaterialID_MomMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterialID_MomMaterialID_MomMark_270eebf1_42ws",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialID_MomMaterialID_MomMark_270eebf1_42ws",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialID_MomMaterialID_MomMark",
            "fullPath": "MomMaterialID.MomMaterialID_MomMark",
            "isExpression": false,
            "value": "momMaterialID_MomMaterialID_MomMark"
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
        "resourceId": "momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_y2lj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_y2lj",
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
          "path": "momMaterialID_MomMaterialID_MomSpecifications",
          "fullPath": "MomMaterialID.MomMaterialID_MomSpecifications",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomSpecifications"
        },
        "dataField": "momMaterialID.momMaterialID_MomSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_5z6g",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_5z6g",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialID_MomMaterialID_MomSpecifications",
            "fullPath": "MomMaterialID.MomMaterialID_MomSpecifications",
            "isExpression": false,
            "value": "momMaterialID_MomMaterialID_MomSpecifications"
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
        "resourceId": "momMaterialID_MomMaterialID_MomUnit_23282024_9v80",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomUnit_23282024_9v80",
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
          "path": "momMaterialID_MomMaterialID_MomUnit",
          "fullPath": "MomMaterialID.MomMaterialID_MomUnit",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomUnit"
        },
        "dataField": "momMaterialID.momMaterialID_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterialID_MomMaterialID_MomUnit_23282024_aigi",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialID_MomMaterialID_MomUnit_23282024_aigi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialID_MomMaterialID_MomUnit",
            "fullPath": "MomMaterialID.MomMaterialID_MomUnit",
            "isExpression": false,
            "value": "momMaterialID_MomMaterialID_MomUnit"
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
        "resourceId": "momAvailableStock_5bfc32f1_st7f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAvailableStock_5bfc32f1_st7f",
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
          "path": "momAvailableStock",
          "fullPath": "MomAvailableStock",
          "isExpression": false,
          "value": "momAvailableStock"
        },
        "dataField": "momAvailableStock",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "通用料数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momAvailableStock_5bfc32f1_k6x3",
          "defaultI18nValue": "通用料数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAvailableStock_5bfc32f1_k6x3",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAvailableStock",
            "fullPath": "MomAvailableStock",
            "isExpression": false,
            "value": "momAvailableStock"
          },
          "disable": false,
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
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "dedicatedQuantity_ff00d37d_3snv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dedicatedQuantity_ff00d37d_3snv",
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
          "path": "dedicatedQuantity",
          "fullPath": "DedicatedQuantity",
          "isExpression": false,
          "value": "dedicatedQuantity"
        },
        "dataField": "dedicatedQuantity",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "专用料数量",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "dedicatedQuantity_ff00d37d_3n3u",
          "defaultI18nValue": "专用料数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "dedicatedQuantity_ff00d37d_3n3u",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "dedicatedQuantity",
            "fullPath": "DedicatedQuantity",
            "isExpression": false,
            "value": "dedicatedQuantity"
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
        "resourceId": "momNumber_bfbff178_ssz6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_bfbff178_ssz6",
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
        "caption": "数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNumber_bfbff178_1s9u",
          "defaultI18nValue": "数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_bfbff178_1s9u",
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
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "aggregate": {
          "type": "sum",
          "formatter": {
            "type": "custom",
            "customFormat": "\r\n  (value, rowData) => {\r\n    return value;\r\n  }"
          },
          "align": "left",
          "styler": null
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
        "resourceId": "momBakedInventory_3e2c8f6d_phis",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakedInventory_3e2c8f6d_phis",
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
          "path": "momBakedInventory",
          "fullPath": "MomBakedInventory",
          "isExpression": false,
          "value": "momBakedInventory"
        },
        "dataField": "momBakedInventory",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "已烘焙库存",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momBakedInventory_3e2c8f6d_tns2",
          "defaultI18nValue": "已烘焙库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBakedInventory_3e2c8f6d_tns2",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBakedInventory",
            "fullPath": "MomBakedInventory",
            "isExpression": false,
            "value": "momBakedInventory"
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
        "resourceId": "momNetRequirement_745cff48_4rlt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNetRequirement_745cff48_4rlt",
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
          "path": "momNetRequirement",
          "fullPath": "MomNetRequirement",
          "isExpression": false,
          "value": "momNetRequirement"
        },
        "dataField": "momNetRequirement",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "净需求量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNetRequirement_745cff48_cpgn",
          "defaultI18nValue": "净需求量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNetRequirement_745cff48_cpgn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNetRequirement",
            "fullPath": "MomNetRequirement",
            "isExpression": false,
            "value": "momNetRequirement"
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
        "resourceId": "momNotes_f74c7a92_9wlg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_f74c7a92_9wlg",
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
          "path": "momNotes",
          "fullPath": "MomNotes",
          "isExpression": false,
          "value": "momNotes"
        },
        "dataField": "momNotes",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "备注",
        "editor": {
          "type": "MultiTextBox",
          "isTextArea": true,
          "resourceId": "momNotes_f74c7a92_5eqo",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotes_f74c7a92_5eqo",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNotes",
            "isExpression": false,
            "value": "momNotes"
          },
          "disable": false,
          "maxLength": 999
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
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'dgmomglhqyhbjhmxAddItem1',
        params: {
        }
    })
    public dgmomglhqyhbjhmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomglhqyhbjhmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglhqyhbjhmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public rootviewmodelRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMaterialIDMomMaterialIDMomMaterialNameOnHidden',
        params: {
            ckid: '{DATA~/#{root-component}/momWareHouse/momWareHouse}',
            wlid: '{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momMaterialID/momMaterialID}',
            childId: '{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/id}'
        },
        paramDescriptions: {
            ckid: { type: 'any' },
            wlid: { type: 'any' },
            childId: { type: 'any' }
        }
    })
    public momMaterialIDMomMaterialIDMomMaterialNameOnHidden(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'componentAfterViewInit',
        params: {
            ckid: ''
        },
        paramDescriptions: {
            ckid: { type: 'any' }
        }
    })
    public componentAfterViewInit(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1',
        params: {
            ckid: '{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}'
        },
        paramDescriptions: {
            ckid: { type: 'any' }
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2',
        params: {
            ckid: '{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}'
        },
        paramDescriptions: {
            ckid: { type: 'any' }
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momNumberFieldValueChanged',
        params: {
            num: '{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momNumber}',
            hbkc: '{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momBakedInventory}'
        },
        paramDescriptions: {
            num: { type: 'any' },
            hbkc: { type: 'any' }
        }
    })
    public momNumberFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1',
        params: {
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelopenDialog2',
        params: {
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_7797',
            params: '{"ckid":"{DATA~/#{root-component}/momWareHouse/momWareHouse}","wlid":"{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momMaterialID/momMaterialID}","action":"View1","gh":"{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momProductionOrderId/momProductionOrderId_momJobNumber}","bjth":"{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momProductionOrderId/momProductionOrderId_momPartsDrawingNumber}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momProductionOrderIdMomProductionOrderIdmomJobNumberClear',
        params: {
        }
    })
    public momProductionOrderIdMomProductionOrderIdmomJobNumberClear(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChanging',
        params: {
            ckId: '{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}'
        }
    })
    public momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChanging(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMaterialIDMomMaterialIDMomMaterialCodeOnShown',
        params: {
            ckId: '{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}'
        },
        paramDescriptions: {
            ckId: { type: 'any' }
        }
    })
    public momMaterialIDMomMaterialIDMomMaterialCodeOnShown(commandParam?: any): Observable<any> { return; }

}