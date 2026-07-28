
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
        "resourceId": "momTaskId_5d20bc03_06qa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTaskId_5d20bc03_06qa",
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
          "path": "momTaskId",
          "fullPath": "MomTaskId",
          "isExpression": false,
          "value": "momTaskId"
        },
        "dataField": "momTaskId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "任务编号",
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
        "resourceId": "momWarehouseId_MomWarehouseId_MomWarehouseName_495e6b81_h3cw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouseId_MomWarehouseId_MomWarehouseName_495e6b81_h3cw",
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
        "resourceId": "momProductionPlan_MomProductionPlan_momJobNumber_d19acfa5_73hw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momJobNumber_d19acfa5_73hw",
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
        "resourceId": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_dcb0154a_n04g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_dcb0154a_n04g",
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
        "resourceId": "momProductionPlan_MomProductionPlan_momPartsDrawingName_b0ead1e0_hfk5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momPartsDrawingName_b0ead1e0_hfk5",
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
          "path": "momProductionPlan_MomProductionPlan_momPartsDrawingName",
          "fullPath": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
          "isExpression": false,
          "value": "momProductionPlan_MomProductionPlan_momPartsDrawingName"
        },
        "dataField": "momProductionPlan.momProductionPlan_momPartsDrawingName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件名称",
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
        "resourceId": "momPartList_MomPartList_Drawing_340770d4_6z69",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_340770d4_6z69",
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
        "resourceId": "momPartList_MomPartList_CompName_418565d3_gbvt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_418565d3_gbvt",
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
        "resourceId": "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_544db75f_tkra",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_544db75f_tkra",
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
          "path": "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName",
          "fullPath": "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName"
        },
        "dataField": "momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName",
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
        "resourceId": "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_a8dad8ed_x87i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_a8dad8ed_x87i",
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
          "path": "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName",
          "fullPath": "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName"
        },
        "dataField": "momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName",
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
        "resourceId": "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_09fd900b_l649",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_09fd900b_l649",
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
          "path": "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation",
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
        "resourceId": "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_e2863d81_b3c8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_e2863d81_b3c8",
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
          "path": "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation",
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
        "resourceId": "momBoxNoOut_a6fa816f_mpxx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNoOut_a6fa816f_mpxx",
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
          "path": "momBoxNoOut",
          "fullPath": "MomBoxNoOut",
          "isExpression": false,
          "value": "momBoxNoOut"
        },
        "dataField": "momBoxNoOut",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移出箱号",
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
        "resourceId": "momBoxNoIn_c6ccf413_hzj0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNoIn_c6ccf413_hzj0",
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
          "path": "momBoxNoIn",
          "fullPath": "MomBoxNoIn",
          "isExpression": false,
          "value": "momBoxNoIn"
        },
        "dataField": "momBoxNoIn",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移入箱号",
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
        "resourceId": "momDataTime_cb7be4a9_k265",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDataTime_cb7be4a9_k265",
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
          "path": "momDataTime",
          "fullPath": "MomDataTime",
          "isExpression": false,
          "value": "momDataTime"
        },
        "dataField": "momDataTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "移库时间",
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
        "resourceId": "momHandledBy_MomHandledBy_Name_a8952ba5_apoq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHandledBy_MomHandledBy_Name_a8952ba5_apoq",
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
          "path": "momHandledBy_MomHandledBy_Name",
          "fullPath": "MomHandledBy.MomHandledBy_Name",
          "isExpression": false,
          "value": "momHandledBy_MomHandledBy_Name"
        },
        "dataField": "momHandledBy.momHandledBy_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "操作人员",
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
        "resourceId": "moveNumber_9d5f250b_6t1w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "moveNumber_9d5f250b_6t1w",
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
          "path": "moveNumber",
          "fullPath": "MoveNumber",
          "isExpression": false,
          "value": "moveNumber"
        },
        "dataField": "moveNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "移库数量",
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
      }
    ],
    "multiSelect": false,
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