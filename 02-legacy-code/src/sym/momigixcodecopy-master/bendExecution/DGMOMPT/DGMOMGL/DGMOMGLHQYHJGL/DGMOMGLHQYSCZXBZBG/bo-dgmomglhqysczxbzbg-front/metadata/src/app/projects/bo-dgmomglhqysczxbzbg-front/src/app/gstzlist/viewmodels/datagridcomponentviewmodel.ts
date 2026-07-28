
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_ad0e85d3_ph0r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_ad0e85d3_ph0r",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_63d339cf_1shb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_63d339cf_1shb",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_128c886c_hcg9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_128c886c_hcg9",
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
          "path": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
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
        "resourceId": "momCodeNumber_30939dac_glor",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCodeNumber_30939dac_glor",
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
          "path": "momCodeNumber",
          "fullPath": "MomCodeNumber",
          "isExpression": false,
          "value": "momCodeNumber"
        },
        "dataField": "momCodeNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "流程号",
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_processName_eed4238b_vvov",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_processName_eed4238b_vvov",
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
          "path": "momDispatcherOrderId_MomDispatcherOrderId_processName",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_processName",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_processName"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_processName",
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_processNo_549133d3_82ay",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_processNo_549133d3_82ay",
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
          "path": "momDispatcherOrderId_MomDispatcherOrderId_processNo",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_processNo"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_processNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序编码",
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
        "resourceId": "momOriginalWorkHours_f25fb2fb_1o56",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOriginalWorkHours_f25fb2fb_1o56",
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
          "path": "momOriginalWorkHours",
          "fullPath": "MomOriginalWorkHours",
          "isExpression": false,
          "value": "momOriginalWorkHours"
        },
        "dataField": "momOriginalWorkHours",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "原始工时",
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
        "resourceId": "momActualHour_d64dff96_3qqb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momActualHour_d64dff96_3qqb",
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
          "path": "momActualHour",
          "fullPath": "MomActualHour",
          "isExpression": false,
          "value": "momActualHour"
        },
        "dataField": "momActualHour",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "调整工时",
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
        "resourceId": "momAuditStatus_6e16b968_e7af",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAuditStatus_6e16b968_e7af",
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
          "path": "momAuditStatus",
          "fullPath": "MomAuditStatus",
          "isExpression": false,
          "value": "momAuditStatus"
        },
        "dataField": "momAuditStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "审核状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未审核",
            "value": "0"
          },
          {
            "name": "审核通过",
            "value": "1"
          },
          {
            "name": "驳回",
            "value": "2"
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
        "resourceId": "momAdjuster_MomAdjuster_Name_100b6506_c6mc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAdjuster_MomAdjuster_Name_100b6506_c6mc",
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
          "path": "momAdjuster_MomAdjuster_Name",
          "fullPath": "MomAdjuster.MomAdjuster_Name",
          "isExpression": false,
          "value": "momAdjuster_MomAdjuster_Name"
        },
        "dataField": "momAdjuster.momAdjuster_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "调整人",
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
        "resourceId": "momAdjustTime_7e6d52ae_w8xe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAdjustTime_7e6d52ae_w8xe",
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
          "path": "momAdjustTime",
          "fullPath": "MomAdjustTime",
          "isExpression": false,
          "value": "momAdjustTime"
        },
        "dataField": "momAdjustTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "调整时间",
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
        "resourceId": "momAuditUser_MomAuditUser_Name_d3deeec7_b152",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAuditUser_MomAuditUser_Name_d3deeec7_b152",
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
          "path": "momAuditUser_MomAuditUser_Name",
          "fullPath": "MomAuditUser.MomAuditUser_Name",
          "isExpression": false,
          "value": "momAuditUser_MomAuditUser_Name"
        },
        "dataField": "momAuditUser.momAuditUser_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "审核人",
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
        "resourceId": "momAuditTime_ad5d78e3_civa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAuditTime_ad5d78e3_civa",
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
          "path": "momAuditTime",
          "fullPath": "MomAuditTime",
          "isExpression": false,
          "value": "momAuditTime"
        },
        "dataField": "momAuditTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "审核时间",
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