
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomljcrkmxsyms';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomljcrkmxsymColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomljcrkmxsym": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_6460_ljrkwh_dataGrid_dgmomljcrkmxsym",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomljcrkmxsym",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompName_0941fbf1_k4wz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_0941fbf1_k4wz",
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
          "path": "momPartList_MomPartList_CompName",
          "fullPath": "MomPartList.MomPartList_CompName",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompName"
        },
        "dataField": "momPartList.momPartList_CompName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompName_0941fbf1_upr8",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompName_0941fbf1_upr8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompName",
            "fullPath": "MomPartList.MomPartList_CompName",
            "isExpression": false,
            "value": "momPartList_MomPartList_CompName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "compName",
          "uri": "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber','ssbjGuid':'momPartList.momPartList_SsbjGuid','compCode':'momMaterialCode,momPartList.momPartList_CompCode'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
        },
        "draggable": false,
        "frozen": "left",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "sum",
          "formatter": {
            "type": "custom",
            "customFormat": "(value, rowData) => {\r\n    return '合计:';\r\n  }"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompCode_74e7e231_uuf9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompCode_74e7e231_uuf9",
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
          "path": "momPartList_MomPartList_CompCode",
          "fullPath": "MomPartList.MomPartList_CompCode",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompCode"
        },
        "dataField": "momPartList.momPartList_CompCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompCode_74e7e231_em9f",
          "defaultI18nValue": "零件编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompCode_74e7e231_em9f",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompCode",
            "fullPath": "MomPartList.MomPartList_CompCode",
            "isExpression": false,
            "value": "momPartList_MomPartList_CompCode"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_Drawing_389b0f8b_uyzd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_389b0f8b_uyzd",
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
          "path": "momPartList_MomPartList_Drawing",
          "fullPath": "MomPartList.MomPartList_Drawing",
          "isExpression": false,
          "value": "momPartList_MomPartList_Drawing"
        },
        "dataField": "momPartList.momPartList_Drawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_Drawing_389b0f8b_sh6a",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Drawing_389b0f8b_sh6a",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_Drawing",
            "isExpression": false,
            "value": "momPartList_MomPartList_Drawing"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_Mrl_d150bff6_vq8f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Mrl_d150bff6_vq8f",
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
          "path": "momPartList_MomPartList_Mrl",
          "fullPath": "MomPartList.MomPartList_Mrl",
          "isExpression": false,
          "value": "momPartList_MomPartList_Mrl"
        },
        "dataField": "momPartList.momPartList_Mrl",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材料",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_Mrl_d150bff6_ecox",
          "defaultI18nValue": "材料",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Mrl_d150bff6_ecox",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_Mrl",
            "isExpression": false,
            "value": "momPartList_MomPartList_Mrl"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_PlmGuige_9761f4ec_ln4j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_PlmGuige_9761f4ec_ln4j",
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
          "path": "momPartList_MomPartList_PlmGuige",
          "fullPath": "MomPartList.MomPartList_PlmGuige",
          "isExpression": false,
          "value": "momPartList_MomPartList_PlmGuige"
        },
        "dataField": "momPartList.momPartList_PlmGuige",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_PlmGuige_9761f4ec_22or",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_PlmGuige_9761f4ec_22or",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_PlmGuige",
            "isExpression": false,
            "value": "momPartList_MomPartList_PlmGuige"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_RouteLine_ed2a4645_hy4e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_RouteLine_ed2a4645_hy4e",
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
          "path": "momPartList_MomPartList_RouteLine",
          "fullPath": "MomPartList.MomPartList_RouteLine",
          "isExpression": false,
          "value": "momPartList_MomPartList_RouteLine"
        },
        "dataField": "momPartList.momPartList_RouteLine",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工艺路线",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_RouteLine_ed2a4645_8naw",
          "defaultI18nValue": "工艺路线",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_RouteLine_ed2a4645_8naw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_RouteLine",
            "fullPath": "MomPartList.MomPartList_RouteLine",
            "isExpression": false,
            "value": "momPartList_MomPartList_RouteLine"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_SingleWeight_9f1019f1_rv2j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SingleWeight_9f1019f1_rv2j",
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
          "path": "momPartList_MomPartList_SingleWeight",
          "fullPath": "MomPartList.MomPartList_SingleWeight",
          "isExpression": false,
          "value": "momPartList_MomPartList_SingleWeight"
        },
        "dataField": "momPartList.momPartList_SingleWeight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "重量/kg",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momPartList_MomPartList_SingleWeight_9f1019f1_eg2k",
          "defaultI18nValue": "重量/kg",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_SingleWeight_9f1019f1_eg2k",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_SingleWeight",
            "isExpression": false,
            "value": "momPartList_MomPartList_SingleWeight"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momCurrentInventory_f5b0eae2_3v8g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "id": "momCurrentInventory_f5b0eae2_3v8g",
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
          "path": "momCurrentInventory",
          "fullPath": "MomCurrentInventory",
          "isExpression": false,
          "value": "momCurrentInventory"
        },
        "dataField": "momCurrentInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "当前库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momCurrentInventory_f5b0eae2_r7zz",
          "defaultI18nValue": "当前库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCurrentInventory_f5b0eae2_r7zz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCurrentInventory",
            "isExpression": false,
            "value": "momCurrentInventory"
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
          "decimal": ".",
          "prefix": "",
          "suffix": ""
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_6460_ljrkwh_momNumber_5e7b061b_buek",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_5e7b061b_buek",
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
        "caption": "入库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momNumber_5e7b061b_raq8",
          "defaultI18nValue": "入库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_5e7b061b_raq8",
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
            "customFormat": " (value, rowData) => {\r\n    return value\r\n  }"
          },
          "styler": "\r\n(value, rowData, rowIndex) => {\r\n    return {\r\n        style: {\r\n            'color': 'red',\r\n            'font-weight': 800\r\n        }\r\n    };\r\n}"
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
        "resourceId": "modalcontainer_6460_ljrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci",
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
          "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "入库货位",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_0s3l",
          "defaultI18nValue": "入库货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_0s3l",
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
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momGoodsAllocation",
          "uri": "DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momGoodsAllocation.momGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation'}",
          "expandLevel": -1,
          "beforeShow": "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationEcef61860s3lLookupPicking",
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
        "resourceId": "modalcontainer_6460_ljrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk",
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
        "caption": "入库库区",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum",
          "defaultI18nValue": "入库库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum",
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
        "resourceId": "modalcontainer_6460_ljrkwh_momBoxNo_487447b1_yn40",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNo_487447b1_yn40",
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
          "path": "momBoxNo",
          "fullPath": "MomBoxNo",
          "isExpression": false,
          "value": "momBoxNo"
        },
        "dataField": "momBoxNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "箱号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6460_ljrkwh_momBoxNo_487447b1_9rg4",
          "defaultI18nValue": "箱号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBoxNo_487447b1_9rg4",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBoxNo",
            "fullPath": "MomBoxNo",
            "isExpression": false,
            "value": "momBoxNo"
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_6460_ljrkwh_momNotes_799a8c7c_57ww",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_799a8c7c_57ww",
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
          "resourceId": "modalcontainer_6460_ljrkwh_momNotes_799a8c7c_dd4d",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotes_799a8c7c_dd4d",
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
          "maxLength": 0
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
        name: 'dgmomljcrkmxsymAddItem1',
        params: {
        }
    })
    public dgmomljcrkmxsymAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomljcrkmxsymRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            reservoirareaid: ''
        },
        paramDescriptions: {
            val: { type: 'any' },
            reservoirareaid: { type: 'any' }
        }
    })
    public momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momPartListMomPartListCompNameBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}',
            momstoreid: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            componentdrawing: '{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}'
        },
        paramDescriptions: {
            val: { type: 'any' },
            momstoreid: { type: 'any' },
            componentdrawing: { type: 'any' }
        }
    })
    public momPartListMomPartListCompNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomljcrkmxsym-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            mapFields: '{"id":"momPartList.momPartList","drawing":"momPartList.momPartList_Drawing","compName":"momPartList.momPartList_CompName","compCode":"momPartList.momPartList_CompCode","mrl":"momPartList.momPartList_Mrl","singleWeight":"momPartList.momPartList_SingleWeight","plmGuige":"momPartList.momPartList_PlmGuige,momBJGUID","routeLine":"momPartList.momPartList_RouteLine","qty":"momNumber"}'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            mapFields: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'lookupEditLookupPicking',
        params: {
            componentdrawing: '{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}'
        },
        paramDescriptions: {
            componentdrawing: { type: 'any' }
        }
    })
    public lookupEditLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections2',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            mapFields: '{"id":"momGoodsAllocation.momGoodsAllocation","momGoodsAllocation":"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation","momReservoirAreaMessage.momReservoirAreaMessage":"momReservoirArea.momReservoirArea","momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName":"momReservoirArea.momReservoirArea_MomReservoirAreaName"}'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            mapFields: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenBatchEditDialog1',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            transitAction: 'Edit'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            transitAction: { type: 'string' }
        }
    })
    public rootviewmodelopenBatchEditDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1',
        params: {
            val: '{DATA~/#{root-component}/momWarehouseId/momWarehouseId}',
            reservoirareaid: ''
        },
        paramDescriptions: {
            val: { type: 'any' },
            reservoirareaid: { type: 'any' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1(commandParam?: any): Observable<any> { return; }

}