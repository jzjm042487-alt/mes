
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_9fxi",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_9fxi",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_4lmr",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_4lmr",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_t1k5",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_t1k5",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_57ve",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_57ve",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_bduf",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_bduf",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_lpqs",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_lpqs",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_wo42",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_wo42",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_94f9",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_94f9",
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
        "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs",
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
          "resourceId": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_u9r8",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_u9r8",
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
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryNumber_df169cd4_1azr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryNumber_df169cd4_1azr",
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
          "resourceId": "momInventoryNumber_df169cd4_o4x0",
          "defaultI18nValue": "盘点数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryNumber_df169cd4_o4x0",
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
          "minValue": 0,
          "step": 0.01,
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
        "resourceId": "profitLossFigures_6e878594_dtcv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "profitLossFigures_6e878594_dtcv",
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
          "resourceId": "profitLossFigures_6e878594_h37a",
          "defaultI18nValue": "盈亏数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "profitLossFigures_6e878594_h37a",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "profitLossFigures",
            "fullPath": "ProfitLossFigures",
            "isExpression": false,
            "value": "profitLossFigures"
          },
          "disable": false,
          "step": 0.01,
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
        "resourceId": "momEmployeeId_MomEmployeeId_Name_7b392d84_h2md",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_MomEmployeeId_Name_7b392d84_h2md",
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
        "caption": "操作人员",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momEmployeeId_MomEmployeeId_Name_7b392d84_nh5z",
          "defaultI18nValue": "操作人员",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momEmployeeId_MomEmployeeId_Name_7b392d84_nh5z",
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
        "resourceId": "momInventoryTime_379cb292_7lej",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryTime_379cb292_7lej",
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
          "resourceId": "momInventoryTime_379cb292_mw4a",
          "defaultI18nValue": "盘点时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryTime_379cb292_mw4a",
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
        name: 'ChangePage1',
        params: {
            loadCommandName: 'Load1',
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
            pdsl: '{DATA~/#{data-grid-component}/momInventoryNumber}',
            kucun: '{DATA~/#{data-grid-component}/momInventoryDetailsId/momInventoryDetailsId_MomPhysicallnventory}'
        }
    })
    public momInventoryNumberFieldValueChanged(commandParam?: any): Observable<any> { return; }

}