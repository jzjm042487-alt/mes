
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DgmomglsympdmxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsympdmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglsympdmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglsympdmx": {
    "type": "DataGrid",
    "resourceId": "dataGrid_dgmomglsympdmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglsympdmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_cq9v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_cq9v",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_hn2d",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_hn2d",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_oh4v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_oh4v",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_nh5g",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_nh5g",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_jn7k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_jn7k",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_ts77",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_ts77",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_it6a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_it6a",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_p0i9",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_p0i9",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_2ue2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_2ue2",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_g6mo",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_g6mo",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_x0zk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_x0zk",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_9ovc",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_9ovc",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_dwwr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_dwwr",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_8i1s",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_8i1s",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
            "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity"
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_6soo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_6soo",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_ztwf",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_ztwf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_vw0d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_vw0d",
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
          "path": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
          "fullPath": "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
          "isExpression": false,
          "value": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory"
        },
        "dataField": "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实物库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_fc8u",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_fc8u",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
            "isExpression": false,
            "value": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory"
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
        "formatter": {
          "type": "number",
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryNumber_5d822903_o316",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryNumber_5d822903_o316",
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
          "resourceId": "momInventoryNumber_5d822903_6vm0",
          "defaultI18nValue": "盘点数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryNumber_5d822903_6vm0",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momEmployeeId_MomEmployeeId_Name_19aa1a52_rtyt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_MomEmployeeId_Name_19aa1a52_rtyt",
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
          "path": "momEmployeeId_MomEmployeeId_Name",
          "fullPath": "MomEmployeeId.MomEmployeeId_Name",
          "isExpression": false,
          "value": "momEmployeeId_MomEmployeeId_Name"
        },
        "dataField": "momEmployeeId.momEmployeeId_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "盘点人员",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momEmployeeId_MomEmployeeId_Name_19aa1a52_rcwi",
          "defaultI18nValue": "盘点人员",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momEmployeeId_MomEmployeeId_Name_19aa1a52_rcwi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momEmployeeId_MomEmployeeId_Name",
            "isExpression": false,
            "value": "momEmployeeId_MomEmployeeId_Name"
          },
          "disable": false,
          "maxLength": 36,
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
        "resourceId": "momInventoryTime_59293075_z0u1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryTime_59293075_z0u1",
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
          "resourceId": "momInventoryTime_59293075_alfk",
          "defaultI18nValue": "盘点时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryTime_59293075_alfk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryTime",
            "isExpression": false,
            "value": "momInventoryTime"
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
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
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
        name: 'dgmomglsympdmxAddItem1',
        params: {
        }
    })
    public dgmomglsympdmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglsympdmxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglsympdmx-component}/dgmomglsympdmxs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglsympdmxRemoveItem1(commandParam?: any): Observable<any> { return; }

}