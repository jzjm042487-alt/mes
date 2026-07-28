
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3191qthcviewLjslcrkmxComponentViewmodel extends ViewModel {
    public bindingPath = '/ljslcrkmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_ljslcrkmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_ljslcrkmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_3191_qthcview_dataGrid_ljslcrkmx",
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
        "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3",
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
          "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_hkb1",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_hkb1",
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
        "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4",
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
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_3n90",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_3n90",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialName",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMaterialName"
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
        "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8",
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
          "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMark_f50cd9aa_okrm",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMark_f50cd9aa_okrm",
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
        "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw",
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
          "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_3j1x",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_3j1x",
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
        "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomUnit_f7893555_ayew",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomUnit_f7893555_ayew",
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
          "resourceId": "modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomUnit_f7893555_2tfd",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomUnit_f7893555_2tfd",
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
        "resourceId": "modalcontainer_3191_qthcview_momIsSpecialUse_e3985f38_abdf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsSpecialUse_e3985f38_abdf",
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
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "modalcontainer_3191_qthcview_momIsSpecialUse_e3985f38_vem7",
          "defaultI18nValue": "是否专用",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momIsSpecialUse_e3985f38_vem7",
          "size": {},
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
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3191_qthcview_momQuantity_6900b555_5h0y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momQuantity_6900b555_5h0y",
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
          "path": "momQuantity",
          "fullPath": "MomQuantity",
          "isExpression": false,
          "value": "momQuantity"
        },
        "dataField": "momQuantity",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "出入库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3191_qthcview_momQuantity_6900b555_lewo",
          "defaultI18nValue": "出入库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momQuantity_6900b555_lewo",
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
        "resourceId": "modalcontainer_3191_qthcview_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j",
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
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_3191_qthcview_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_dl69",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_dl69",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "isExpression": false,
            "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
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
        "resourceId": "modalcontainer_3191_qthcview_momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313",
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
          "resourceId": "modalcontainer_3191_qthcview_momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_hfo1",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_hfo1",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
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
        "resourceId": "modalcontainer_3191_qthcview_momInspectionCode_7f8eefd1_902g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_7f8eefd1_902g",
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
          "resourceId": "modalcontainer_3191_qthcview_momInspectionCode_7f8eefd1_m9yp",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionCode_7f8eefd1_m9yp",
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
        "resourceId": "modalcontainer_3191_qthcview_momPeriodValidity_bb2f8aa1_qxe7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_bb2f8aa1_qxe7",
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
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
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
          "resourceId": "modalcontainer_3191_qthcview_momPeriodValidity_bb2f8aa1_vei6",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPeriodValidity_bb2f8aa1_vei6",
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
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3191_qthcview_momBakingCount_c19fcca5_el2z",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingCount_c19fcca5_el2z",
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
          "resourceId": "modalcontainer_3191_qthcview_momBakingCount_c19fcca5_8zru",
          "defaultI18nValue": "烘焙次数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBakingCount_c19fcca5_8zru",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBakingCount",
            "isExpression": false,
            "value": "momBakingCount"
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

}