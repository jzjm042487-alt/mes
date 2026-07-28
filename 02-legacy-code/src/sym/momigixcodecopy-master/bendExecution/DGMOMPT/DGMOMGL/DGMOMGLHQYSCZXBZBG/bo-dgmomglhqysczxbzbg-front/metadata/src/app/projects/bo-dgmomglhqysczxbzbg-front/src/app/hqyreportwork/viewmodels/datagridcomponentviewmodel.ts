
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
        "resourceId": "reportStatus_97f6a857_r1hb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "reportStatus_97f6a857_r1hb",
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
          "path": "reportStatus",
          "fullPath": "reportStatus",
          "isExpression": false,
          "value": "reportStatus"
        },
        "dataField": "reportStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "生产状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未报工",
            "value": "WBG"
          },
          {
            "name": "已报工",
            "value": "YBG"
          },
          {
            "name": "已完工",
            "value": "YWG"
          },
          {
            "name": "已暂停",
            "value": "YZT"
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
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "dispatchOrderId_dispatchOrderId_projectName_ac8cf42c_fab3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_projectName_ac8cf42c_fab3",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_jobNumber_b210b48a_3g3d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_jobNumber_b210b48a_3g3d",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_partsDrawingNumber_e53da0be_8m9w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_partsDrawingNumber_e53da0be_8m9w",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_componentDrawingNumber_14440eb6_fl3h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_componentDrawingNumber_14440eb6_fl3h",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_batchNo_3e4f7b56_wi2d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_batchNo_3e4f7b56_wi2d",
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
          "path": "dispatchOrderId_dispatchOrderId_batchNo",
          "fullPath": "dispatchOrderId.dispatchOrderId_batchNo",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_batchNo"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_batchNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "批次号",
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
        "resourceId": "materialSpecification_materialSpecification_MomSpecification_574f1226_8c3u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "materialSpecification_materialSpecification_MomSpecification_574f1226_8c3u",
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
          "path": "materialSpecification_materialSpecification_MomSpecification",
          "fullPath": "materialSpecification.materialSpecification_MomSpecification",
          "isExpression": false,
          "value": "materialSpecification_materialSpecification_MomSpecification"
        },
        "dataField": "materialSpecification.materialSpecification_MomSpecification",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质规格",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_processSerialNumber_ad5042b2_eqhd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_processSerialNumber_ad5042b2_eqhd",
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
          "path": "dispatchOrderId_dispatchOrderId_processSerialNumber",
          "fullPath": "dispatchOrderId.dispatchOrderId_processSerialNumber",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_processSerialNumber"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_processSerialNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序序号",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_processName_25ae6020_fsoa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_processName_25ae6020_fsoa",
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
          "path": "dispatchOrderId_dispatchOrderId_processName",
          "fullPath": "dispatchOrderId.dispatchOrderId_processName",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_processName"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_processName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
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
        "resourceId": "dispatchOrderId_dispatchOrderId_processContent_d51e185c_ki88",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchOrderId_dispatchOrderId_processContent_d51e185c_ki88",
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
          "path": "dispatchOrderId_dispatchOrderId_processContent",
          "fullPath": "dispatchOrderId.dispatchOrderId_processContent",
          "isExpression": false,
          "value": "dispatchOrderId_dispatchOrderId_processContent"
        },
        "dataField": "dispatchOrderId.dispatchOrderId_processContent",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序内容",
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
        "resourceId": "dispatchNumber_7295982e_mck6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dispatchNumber_7295982e_mck6",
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
        "resourceId": "wasteQty_4415e37b_8l9o",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "wasteQty_4415e37b_8l9o",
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
          "path": "wasteQty",
          "fullPath": "wasteQty",
          "isExpression": false,
          "value": "wasteQty"
        },
        "dataField": "wasteQty",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "报废数量",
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
        "resourceId": "repairQuantity_ed66083e_xgii",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "repairQuantity_ed66083e_xgii",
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
          "path": "repairQuantity",
          "fullPath": "RepairQuantity",
          "isExpression": false,
          "value": "repairQuantity"
        },
        "dataField": "repairQuantity",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "返修数量",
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
        "resourceId": "planDate_4fd0d549_u6vq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "planDate_4fd0d549_u6vq",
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
          "path": "planDate",
          "fullPath": "planDate",
          "isExpression": false,
          "value": "planDate"
        },
        "dataField": "planDate",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "计划开始时间",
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
      },
      {
        "type": "GridField",
        "resourceId": "planEndDate_f62853e9_mjed",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "planEndDate_f62853e9_mjed",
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
          "path": "planEndDate",
          "fullPath": "planEndDate",
          "isExpression": false,
          "value": "planEndDate"
        },
        "dataField": "planEndDate",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "计划完成时间",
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
        "resourceId": "teamId_teamId_MomTeamName_6ca7ee15_npm3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "teamId_teamId_MomTeamName_6ca7ee15_npm3",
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
          "path": "teamId_teamId_MomTeamName",
          "fullPath": "teamId.teamId_MomTeamName",
          "isExpression": false,
          "value": "teamId_teamId_MomTeamName"
        },
        "dataField": "teamId.teamId_MomTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组名称",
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
        "resourceId": "reportQty_5b3a62dd_995h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "reportQty_5b3a62dd_995h",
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