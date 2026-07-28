
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_dataGrid",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_joss",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_joss",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_l6sr",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_l6sr",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_0wbx",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_0wbx",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_b4t3",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_b4t3",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_1r8g",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_1r8g",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_zuik",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_zuik",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_607y",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_607y",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_nmzs",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_nmzs",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momPhysicalInventory_94fff282_1b8m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPhysicalInventory_94fff282_1b8m",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momPhysicalInventory_94fff282_syzg",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPhysicalInventory_94fff282_syzg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPhysicalInventory",
            "fullPath": "MomPhysicalInventory",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryNumber_cf342783_c4yc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryNumber_cf342783_c4yc",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momInventoryNumber_cf342783_8lmw",
          "defaultI18nValue": "盘点数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryNumber_cf342783_8lmw",
          "size": {},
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_profitLossFigures_27d6bb9f_5lva",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "profitLossFigures_27d6bb9f_5lva",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_profitLossFigures_27d6bb9f_cfux",
          "defaultI18nValue": "盈亏数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "profitLossFigures_27d6bb9f_cfux",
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedBy_37b2c35d_gnad",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_37b2c35d_gnad",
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
          "path": "momCreateEdit_LastChangedBy",
          "fullPath": "MomCreateEdit_LastChangedBy",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedBy"
        },
        "dataField": "momCreateEdit_LastChangedBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "盘点人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedBy_37b2c35d_1kqy",
          "defaultI18nValue": "盘点人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedBy_37b2c35d_1kqy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_LastChangedBy",
            "fullPath": "MomCreateEdit_LastChangedBy",
            "isExpression": false,
            "value": "momCreateEdit_LastChangedBy"
          },
          "disable": false,
          "maxLength": 256,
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
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedOn_8fdf93cc_wbes",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_8fdf93cc_wbes",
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
          "path": "momCreateEdit_LastChangedOn",
          "fullPath": "MomCreateEdit_LastChangedOn",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedOn"
        },
        "dataField": "momCreateEdit_LastChangedOn",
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
          "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedOn_8fdf93cc_8bwn",
          "defaultI18nValue": "盘点时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedOn_8fdf93cc_8bwn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_LastChangedOn",
            "fullPath": "MomCreateEdit_LastChangedOn",
            "isExpression": false,
            "value": "momCreateEdit_LastChangedOn"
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
            swkc: '{DATA~/#{data-grid-component}/momInventoryDetailsId/momInventoryDetailsId_MomPhysicallnventory}'
        },
        paramDescriptions: {
            pdsl: { type: 'any' },
            swkc: { type: 'any' }
        }
    })
    public momInventoryNumberFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelmomInventoryNumberFieldValueChanged1',
        params: {
            pdsl: '{DATA~/#{data-grid-component}/momInventoryNumber}',
            swkc: '{DATA~/#{data-grid-component}/momInventoryDetailsId/momInventoryDetailsId_MomPhysicallnventory}'
        },
        paramDescriptions: {
            pdsl: { type: 'any' },
            swkc: { type: 'any' }
        }
    })
    public datagridcomponentviewmodelmomInventoryNumberFieldValueChanged1(commandParam?: any): Observable<any> { return; }

}