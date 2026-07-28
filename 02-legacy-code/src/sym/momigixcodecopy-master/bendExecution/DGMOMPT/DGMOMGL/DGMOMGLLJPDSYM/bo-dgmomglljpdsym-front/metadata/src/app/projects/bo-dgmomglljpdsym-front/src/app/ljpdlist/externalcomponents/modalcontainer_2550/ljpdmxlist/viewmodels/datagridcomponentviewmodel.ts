
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2550ljpdmxlistDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_2550_ljpdmxlist_dataGrid",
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj",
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
          "path": "momBBId_MomBBId_MomWarehouseId_MomWarehouseName",
          "fullPath": "MomBBId.MomBBId_MomWarehouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momBBId_MomBBId_MomWarehouseId_MomWarehouseName"
        },
        "dataField": "momBBId.momBBId_MomWarehouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_os55",
          "defaultI18nValue": "仓库名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_os55",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_MomWarehouseId_MomWarehouseName",
            "isExpression": false,
            "value": "momBBId_MomBBId_MomWarehouseId_MomWarehouseName"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe",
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
          "path": "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomBBId.MomBBId_MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momBBId.momBBId_MomReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_xz3n",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_xz3n",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName",
            "isExpression": false,
            "value": "momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr",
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
          "path": "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomBBId.MomBBId_MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_wl6m",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_wl6m",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation",
            "isExpression": false,
            "value": "momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg",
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
          "path": "momBBId_MomBBId_MomJobNumber",
          "fullPath": "MomBBId.MomBBId_MomJobNumber",
          "isExpression": false,
          "value": "momBBId_MomBBId_MomJobNumber"
        },
        "dataField": "momBBId.momBBId_MomJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomJobNumber_69cddfd6_8xt2",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_MomJobNumber_69cddfd6_8xt2",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_MomJobNumber",
            "fullPath": "MomBBId.MomBBId_MomJobNumber",
            "isExpression": false,
            "value": "momBBId_MomBBId_MomJobNumber"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x",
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
          "path": "momBBId_MomBBId_MomPartDrawingNo",
          "fullPath": "MomBBId.MomBBId_MomPartDrawingNo",
          "isExpression": false,
          "value": "momBBId_MomBBId_MomPartDrawingNo"
        },
        "dataField": "momBBId.momBBId_MomPartDrawingNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_ub0s",
          "defaultI18nValue": "部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_ub0s",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_MomPartDrawingNo",
            "fullPath": "MomBBId.MomBBId_MomPartDrawingNo",
            "isExpression": false,
            "value": "momBBId_MomBBId_MomPartDrawingNo"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Drawing_7d0fce07_kcdj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartId_MomPartId_Drawing_7d0fce07_kcdj",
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
          "path": "momPartId_MomPartId_Drawing",
          "fullPath": "MomPartId.MomPartId_Drawing",
          "isExpression": false,
          "value": "momPartId_MomPartId_Drawing"
        },
        "dataField": "momPartId.momPartId_Drawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "图号(零件图)",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Drawing_7d0fce07_t2qv",
          "defaultI18nValue": "图号(零件图)",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartId_MomPartId_Drawing_7d0fce07_t2qv",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartId_MomPartId_Drawing",
            "isExpression": false,
            "value": "momPartId_MomPartId_Drawing"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompCode_ad7a64d5_a9ry",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartId_MomPartId_CompCode_ad7a64d5_a9ry",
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
          "path": "momPartId_MomPartId_CompCode",
          "fullPath": "MomPartId.MomPartId_CompCode",
          "isExpression": false,
          "value": "momPartId_MomPartId_CompCode"
        },
        "dataField": "momPartId.momPartId_CompCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompCode_ad7a64d5_7nqw",
          "defaultI18nValue": "零件编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartId_MomPartId_CompCode_ad7a64d5_7nqw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartId_MomPartId_CompCode",
            "isExpression": false,
            "value": "momPartId_MomPartId_CompCode"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompName_67253280_pbsc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartId_MomPartId_CompName_67253280_pbsc",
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
          "path": "momPartId_MomPartId_CompName",
          "fullPath": "MomPartId.MomPartId_CompName",
          "isExpression": false,
          "value": "momPartId_MomPartId_CompName"
        },
        "dataField": "momPartId.momPartId_CompName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompName_67253280_3l2w",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartId_MomPartId_CompName_67253280_3l2w",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartId_MomPartId_CompName",
            "isExpression": false,
            "value": "momPartId_MomPartId_CompName"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Mrl_f10ece2a_z5b2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartId_MomPartId_Mrl_f10ece2a_z5b2",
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
          "path": "momPartId_MomPartId_Mrl",
          "fullPath": "MomPartId.MomPartId_Mrl",
          "isExpression": false,
          "value": "momPartId_MomPartId_Mrl"
        },
        "dataField": "momPartId.momPartId_Mrl",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材料",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Mrl_f10ece2a_wuqc",
          "defaultI18nValue": "材料",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartId_MomPartId_Mrl_f10ece2a_wuqc",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartId_MomPartId_Mrl",
            "isExpression": false,
            "value": "momPartId_MomPartId_Mrl"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh",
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
          "path": "momPartId_MomPartId_SingleWeight",
          "fullPath": "MomPartId.MomPartId_SingleWeight",
          "isExpression": false,
          "value": "momPartId_MomPartId_SingleWeight"
        },
        "dataField": "momPartId.momPartId_SingleWeight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单重",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_SingleWeight_cf6f08c1_id6f",
          "defaultI18nValue": "单重",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartId_MomPartId_SingleWeight_cf6f08c1_id6f",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartId_MomPartId_SingleWeight",
            "isExpression": false,
            "value": "momPartId_MomPartId_SingleWeight"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_CurrentInventory_be890352_jknr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_CurrentInventory_be890352_jknr",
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
          "path": "momBBId_MomBBId_CurrentInventory",
          "fullPath": "MomBBId.MomBBId_CurrentInventory",
          "isExpression": false,
          "value": "momBBId_MomBBId_CurrentInventory"
        },
        "dataField": "momBBId.momBBId_CurrentInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "当前库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_CurrentInventory_be890352_1vz8",
          "defaultI18nValue": "当前库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_CurrentInventory_be890352_1vz8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_CurrentInventory",
            "isExpression": false,
            "value": "momBBId_MomBBId_CurrentInventory"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momNumber_03909eda_kb6i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_03909eda_kb6i",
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
        "caption": "盘点数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momNumber_03909eda_qc68",
          "defaultI18nValue": "盘点数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_03909eda_qc68",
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momYKNumber_ce617d08_y5ta",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momYKNumber_ce617d08_y5ta",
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
          "path": "momYKNumber",
          "fullPath": "MomYKNumber",
          "isExpression": false,
          "value": "momYKNumber"
        },
        "dataField": "momYKNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "盈亏数",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momYKNumber_ce617d08_7jhw",
          "defaultI18nValue": "盈亏数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momYKNumber_ce617d08_7jhw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momYKNumber",
            "fullPath": "MomYKNumber",
            "isExpression": false,
            "value": "momYKNumber"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momEmployee_MomEmployee_Name_5961c0d0_orcj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployee_MomEmployee_Name_5961c0d0_orcj",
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
          "path": "momEmployee_MomEmployee_Name",
          "fullPath": "MomEmployee.MomEmployee_Name",
          "isExpression": false,
          "value": "momEmployee_MomEmployee_Name"
        },
        "dataField": "momEmployee.momEmployee_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "操作人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momEmployee_MomEmployee_Name_5961c0d0_u1gz",
          "defaultI18nValue": "操作人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momEmployee_MomEmployee_Name_5961c0d0_u1gz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momEmployee_MomEmployee_Name",
            "isExpression": false,
            "value": "momEmployee_MomEmployee_Name"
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
        "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2",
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
          "path": "momBBId_MomBBId_MomBoxNo",
          "fullPath": "MomBBId.MomBBId_MomBoxNo",
          "isExpression": false,
          "value": "momBBId_MomBBId_MomBoxNo"
        },
        "dataField": "momBBId.momBBId_MomBoxNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "箱号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomBoxNo_4de2f26b_mss0",
          "defaultI18nValue": "箱号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBBId_MomBBId_MomBoxNo_4de2f26b_mss0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBBId_MomBBId_MomBoxNo",
            "isExpression": false,
            "value": "momBBId_MomBBId_MomBoxNo"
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

}