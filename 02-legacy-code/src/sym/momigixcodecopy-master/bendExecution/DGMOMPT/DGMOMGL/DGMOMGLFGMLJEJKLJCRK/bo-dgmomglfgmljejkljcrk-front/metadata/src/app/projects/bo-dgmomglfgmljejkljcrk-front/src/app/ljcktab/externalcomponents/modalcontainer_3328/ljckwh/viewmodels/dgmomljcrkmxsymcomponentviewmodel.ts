
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomljcrkmxsyms';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomljcrkmxsymColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomljcrkmxsym": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_3328_ljckwh_dataGrid_dgmomljcrkmxsym",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_CompName_486c60de_u102",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_486c60de_u102",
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
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_CompName_486c60de_66m8",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompName_486c60de_66m8",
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
          "textField": "momPartList.momPartList_CompName",
          "uri": "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'momPartList.momPartList':'momPartList.momPartList','momPartList.momPartList_Drawing':'momPartList.momPartList_Drawing','momPartList.momPartList_CompCode':'momPartList.momPartList_CompCode','momPartList.momPartList_CompName':'momPartList.momPartList_CompName','momPartList.momPartList_Mrl':'momPartList.momPartList_Mrl','momPartList.momPartList_SingleWeight':'momPartList.momPartList_SingleWeight','momPartList.momPartList_PlmGuige':'momPartList.momPartList_PlmGuige','momPartList.momPartList_RouteLine':'momPartList.momPartList_RouteLine','currentInventory':'momCurrentInventory','momReservoirArea.momReservoirArea':'momReservoirArea.momReservoirArea','momReservoirArea.momReservoirArea_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momGoodsAllocation.momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momBoxNo':'momBoxNo','id':'momCopyId','momPartList.momPartList_Qty':'momNumber'}",
          "expandLevel": -1,
          "beforeShow": "momPartListMomPartListCompName486c60de66m8LookupPicking",
          "cascadeStatus": "enable"
        },
        "draggable": false,
        "frozen": "left",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_Drawing_b97882fa_id9z",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_b97882fa_id9z",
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
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_Drawing_b97882fa_6xou",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Drawing_b97882fa_6xou",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_CompCode_152aa73b_p4vq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompCode_152aa73b_p4vq",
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
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_CompCode_152aa73b_mmlv",
          "defaultI18nValue": "零件编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompCode_152aa73b_mmlv",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompCode",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_Mrl_1b1f8f26_pc29",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Mrl_1b1f8f26_pc29",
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
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_Mrl_1b1f8f26_mw5a",
          "defaultI18nValue": "材料",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Mrl_1b1f8f26_mw5a",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu",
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
        "caption": "PLM零件规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_PlmGuige_13ffe5f4_5juk",
          "defaultI18nValue": "PLM零件规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_PlmGuige_13ffe5f4_5juk",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_SingleWeight_01aa6e84_jg09",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SingleWeight_01aa6e84_jg09",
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
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_SingleWeight_01aa6e84_ore9",
          "defaultI18nValue": "重量/kg",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_SingleWeight_01aa6e84_ore9",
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
        "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_RouteLine_1ac5756d_uje3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_RouteLine_1ac5756d_uje3",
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
          "resourceId": "modalcontainer_3328_ljckwh_momPartList_MomPartList_RouteLine_1ac5756d_aym3",
          "defaultI18nValue": "工艺路线",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_RouteLine_1ac5756d_aym3",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_RouteLine",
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
        "resourceId": "modalcontainer_3328_ljckwh_momCurrentInventory_88224c75_kixy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCurrentInventory_88224c75_kixy",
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
          "path": "momCurrentInventory",
          "fullPath": "MomCurrentInventory",
          "isExpression": false,
          "value": "momCurrentInventory"
        },
        "dataField": "momCurrentInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "可用库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3328_ljckwh_momCurrentInventory_88224c75_jc8n",
          "defaultI18nValue": "可用库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCurrentInventory_88224c75_jc8n",
          "size": {},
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3328_ljckwh_momNumber_19616e9c_lghu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_19616e9c_lghu",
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
        "caption": "出库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3328_ljckwh_momNumber_19616e9c_pr63",
          "defaultI18nValue": "出库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_19616e9c_pr63",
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
        "resourceId": "modalcontainer_3328_ljckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc",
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
        "caption": "出库货位",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_3328_ljckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw",
          "defaultI18nValue": "出库货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw",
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
          "mapFields": "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
          "expandLevel": -1,
          "beforeShow": "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationD3af67afPgtwLookupPicking",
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
        "resourceId": "modalcontainer_3328_ljckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux",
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
        "caption": "出库库区",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_3328_ljckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg",
          "defaultI18nValue": "出库库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg",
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
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momReservoirAreaName",
          "uri": "DGMOMLJCRKMXSYM.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
          "expandLevel": -1,
          "beforeShow": "momReservoirAreaMomReservoirAreaMomReservoirAreaName2287302aMykgLookupPicking",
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
        "resourceId": "modalcontainer_3328_ljckwh_momBoxNo_2e46baba_dhz0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNo_2e46baba_dhz0",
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
          "resourceId": "modalcontainer_3328_ljckwh_momBoxNo_2e46baba_yq3q",
          "defaultI18nValue": "箱号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBoxNo_2e46baba_yq3q",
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
        "resourceId": "modalcontainer_3328_ljckwh_momNotes_25fca408_u1ro",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_25fca408_u1ro",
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
          "resourceId": "modalcontainer_3328_ljckwh_momNotes_25fca408_vxf5",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotes_25fca408_vxf5",
          "size": {},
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
          "disable": false,
          "maxLength": 0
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
        name: 'momPartListMomPartListCompNameBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}',
            momstoreidck: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            val: { type: 'any' },
            momstoreidck: { type: 'any' }
        }
    })
    public momPartListMomPartListCompNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            reservoirareaidck: '{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momReservoirArea/momReservoirArea}'
        },
        paramDescriptions: {
            val: { type: 'any' },
            reservoirareaidck: { type: 'any' }
        }
    })
    public momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            transitionAction: 'Edit'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1',
        params: {
            helpId: 'helpId'
        },
        paramDescriptions: {
            helpId: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            mapFields: '{"id":"momCopyId","momBoxNo":"momBoxNo","currentInventory":"momCurrentInventory,momNumber","momGoodsAllocation.momGoodsAllocation":"momGoodsAllocation.momGoodsAllocation","momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation":"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation","momReservoirArea.momReservoirArea":"momReservoirArea.momReservoirArea","momReservoirArea.momReservoirArea_MomReservoirAreaName":"momReservoirArea.momReservoirArea_MomReservoirAreaName","momPartList.momPartList":"momPartList.momPartList","momPartList.momPartList_Drawing":"momPartList.momPartList_Drawing","momPartList.momPartList_CompName":"momPartList.momPartList_CompName","momPartList.momPartList_CompCode":"momPartList.momPartList_CompCode,momMaterialCode","momPartList.momPartList_Mrl":"momPartList.momPartList_Mrl","momPartList.momPartList_SingleWeight":"momPartList.momPartList_SingleWeight","momPartList.momPartList_PlmGuige":"momPartList.momPartList_PlmGuige","momPartList.momPartList_RouteLine":"momPartList.momPartList_RouteLine","momPartList.momPartList_SsbjGuid":"momBJGUID"}'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            mapFields: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelSave1',
        params: {
            transitionAction: '',
            successMsg: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelSave1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged',
        params: {
        }
    })
    public momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momPartListMomPartListCompNameFieldValueChanged',
        params: {
        }
    })
    public momPartListMomPartListCompNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

}