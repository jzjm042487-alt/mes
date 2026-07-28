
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
        "resourceId": "productionLineInfo_c2f644a5_g6wz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "productionLineInfo_c2f644a5_g6wz",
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
          "path": "productionLineInfo",
          "fullPath": "productionLineInfo",
          "isExpression": false,
          "value": "productionLineInfo"
        },
        "dataField": "productionLineInfo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "产线信息",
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
        "resourceId": "productionLineName_eae450eb_mdnp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "productionLineName_eae450eb_mdnp",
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
          "path": "productionLineName",
          "fullPath": "productionLineName",
          "isExpression": false,
          "value": "productionLineName"
        },
        "dataField": "productionLineName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "产线名称",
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
        "resourceId": "dispatchNumber_15ede273_kqdt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchNumber_15ede273_kqdt",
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
          "path": "dispatchNumber",
          "fullPath": "dispatchNumber",
          "isExpression": false,
          "value": "dispatchNumber"
        },
        "dataField": "dispatchNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "计划数量",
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
        "resourceId": "reportQty_9621f4f6_fgfv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "reportQty_9621f4f6_fgfv",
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
          "path": "reportQty",
          "fullPath": "reportQty",
          "isExpression": false,
          "value": "reportQty"
        },
        "dataField": "reportQty",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "报工数量",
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
        "resourceId": "reportingEquipment_19a81798_0aj8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "reportingEquipment_19a81798_0aj8",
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
          "path": "reportingEquipment",
          "fullPath": "ReportingEquipment",
          "isExpression": false,
          "value": "reportingEquipment"
        },
        "dataField": "reportingEquipment",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "设备报工数量",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_projectName_bfec28e3_xcaa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_projectName_bfec28e3_xcaa",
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
          "path": "dispatchOrderId_dispatchOrderId_projectName",
          "fullPath": "dispatchOrderId.dispatchOrderId_projectName",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_projectName"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_projectName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "项目名称",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_jobNumber_05f5afad_5dxb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_jobNumber_05f5afad_5dxb",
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
          "path": "dispatchOrderId_dispatchOrderId_jobNumber",
          "fullPath": "dispatchOrderId.dispatchOrderId_jobNumber",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_jobNumber"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_jobNumber",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_partsDrawingNumber_f58ee759_mdmk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_partsDrawingNumber_f58ee759_mdmk",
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
          "path": "dispatchOrderId_dispatchOrderId_partsDrawingNumber",
          "fullPath": "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_partsDrawingNumber"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_partsDrawingName_c758864c_3t0c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_partsDrawingName_c758864c_3t0c",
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
          "path": "dispatchOrderId_dispatchOrderId_partsDrawingName",
          "fullPath": "dispatchOrderId.dispatchOrderId_partsDrawingName",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_partsDrawingName"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_partsDrawingName",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_componentDrawingNumber_101d604c_4sqq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_componentDrawingNumber_101d604c_4sqq",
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
          "path": "dispatchOrderId_dispatchOrderId_componentDrawingNumber",
          "fullPath": "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_componentDrawingNumber"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_componentDrawingName_aea959e6_hi8z",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_componentDrawingName_aea959e6_hi8z",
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
          "path": "dispatchOrderId_dispatchOrderId_componentDrawingName",
          "fullPath": "dispatchOrderId.dispatchOrderId_componentDrawingName",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_componentDrawingName"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_componentDrawingName",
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
        "resourceId": "executeProcess_639775c2_2vgy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "executeProcess_639775c2_2vgy",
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
          "path": "executeProcess",
          "fullPath": "executeProcess",
          "isExpression": false,
          "value": "executeProcess"
        },
        "dataField": "executeProcess",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "执行工序",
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
    "multiSelect": false,
    "showLineNumber": true,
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
            loadCommandFrameId: 'root-component'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}