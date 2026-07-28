
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Externalcontainer2055spaceinventoryDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "externalcontainer_2055_spaceinventory_dataGrid",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momWarehouseId_MomWarehouseId_MomWarehouseName_229861ac_vn0e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouseId_MomWarehouseId_MomWarehouseName_229861ac_vn0e",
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
          "path": "momWarehouseId_MomWarehouseId_MomWarehouseName",
          "fullPath": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momWarehouseId_MomWarehouseId_MomWarehouseName"
        },
        "dataField": "momWarehouseId.momWarehouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_90ed12d0_aczy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_90ed12d0_aczy",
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
          "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_07f156ba_xo5t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_07f156ba_xo5t",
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
        "caption": "货位",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momProductionPlan_MomProductionPlan_momJobNumber_92ab420d_5ia1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momJobNumber_92ab420d_5ia1",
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
          "path": "momProductionPlan_MomProductionPlan_momJobNumber",
          "fullPath": "MomProductionPlan.MomProductionPlan_momJobNumber",
          "isExpression": false,
          "value": "momProductionPlan_MomProductionPlan_momJobNumber"
        },
        "dataField": "momProductionPlan.momProductionPlan_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_25be7e0f_fgrm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_25be7e0f_fgrm",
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
          "path": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
          "fullPath": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber"
        },
        "dataField": "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Drawing_65bb48d7_nrii",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_65bb48d7_nrii",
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
          "path": "momPartList_MomPartList_Drawing",
          "fullPath": "MomPartList.MomPartList_Drawing",
          "isExpression": false,
          "value": "momPartList_MomPartList_Drawing"
        },
        "dataField": "momPartList.momPartList_Drawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_CompCode_4d91eedb_ps1p",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompCode_4d91eedb_ps1p",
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
          "path": "momPartList_MomPartList_CompCode",
          "fullPath": "MomPartList.MomPartList_CompCode",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompCode"
        },
        "dataField": "momPartList.momPartList_CompCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件编码",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_CompName_12dae13d_a9b8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_12dae13d_a9b8",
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
          "path": "momPartList_MomPartList_CompName",
          "fullPath": "MomPartList.MomPartList_CompName",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompName"
        },
        "dataField": "momPartList.momPartList_CompName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Mrl_75239981_61vn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Mrl_75239981_61vn",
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
          "path": "momPartList_MomPartList_Mrl",
          "fullPath": "MomPartList.MomPartList_Mrl",
          "isExpression": false,
          "value": "momPartList_MomPartList_Mrl"
        },
        "dataField": "momPartList.momPartList_Mrl",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材料",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_SingleWeight_693e3a60_e1qj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SingleWeight_693e3a60_e1qj",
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
        "caption": "单重",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Diameter_521528ff_etak",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Diameter_521528ff_etak",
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
          "path": "momPartList_MomPartList_Diameter",
          "fullPath": "MomPartList.MomPartList_Diameter",
          "isExpression": false,
          "value": "momPartList_MomPartList_Diameter"
        },
        "dataField": "momPartList.momPartList_Diameter",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "直径",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_WallThick_b2c8bb36_k3xn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_WallThick_b2c8bb36_k3xn",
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
          "path": "momPartList_MomPartList_WallThick",
          "fullPath": "MomPartList.MomPartList_WallThick",
          "isExpression": false,
          "value": "momPartList_MomPartList_WallThick"
        },
        "dataField": "momPartList.momPartList_WallThick",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "壁厚",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Len_b398cfc7_w72p",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Len_b398cfc7_w72p",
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
          "path": "momPartList_MomPartList_Len",
          "fullPath": "MomPartList.MomPartList_Len",
          "isExpression": false,
          "value": "momPartList_MomPartList_Len"
        },
        "dataField": "momPartList.momPartList_Len",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "长度",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Width_deb17f70_sl90",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Width_deb17f70_sl90",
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
          "path": "momPartList_MomPartList_Width",
          "fullPath": "MomPartList.MomPartList_Width",
          "isExpression": false,
          "value": "momPartList_MomPartList_Width"
        },
        "dataField": "momPartList.momPartList_Width",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "宽度",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Height_9d02e229_z55q",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Height_9d02e229_z55q",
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
          "path": "momPartList_MomPartList_Height",
          "fullPath": "MomPartList.MomPartList_Height",
          "isExpression": false,
          "value": "momPartList_MomPartList_Height"
        },
        "dataField": "momPartList.momPartList_Height",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "高度",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momPartList_MomPartList_Thick_4b0eb134_b8tq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Thick_4b0eb134_b8tq",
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
          "path": "momPartList_MomPartList_Thick",
          "fullPath": "MomPartList.MomPartList_Thick",
          "isExpression": false,
          "value": "momPartList_MomPartList_Thick"
        },
        "dataField": "momPartList.momPartList_Thick",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "厚度",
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
        "resourceId": "externalcontainer_2055_spaceinventory_currentInventory_5ae4918d_f5nb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "currentInventory_5ae4918d_f5nb",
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
          "path": "currentInventory",
          "fullPath": "CurrentInventory",
          "isExpression": false,
          "value": "currentInventory"
        },
        "dataField": "currentInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "当前·库存",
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
        "resourceId": "externalcontainer_2055_spaceinventory_momBoxNo_b5eb28da_ykxf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNo_b5eb28da_ykxf",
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
            loadCommandName: 'Filter1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}