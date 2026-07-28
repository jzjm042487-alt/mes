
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
        "resourceId": "momWorkshopId_MomWorkshopId_MomFactoryName_80d5d2ce_n193",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkshopId_MomWorkshopId_MomFactoryName_80d5d2ce_n193",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momWorkshopId_MomWorkshopId_MomFactoryName",
          "fullPath": "MomWorkshopId.MomWorkshopId_MomFactoryName",
          "isExpression": false,
          "value": "momWorkshopId_MomWorkshopId_MomFactoryName"
        },
        "dataField": "momWorkshopId.momWorkshopId_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "责任部门",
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
        "resourceId": "momCodeNumber_6a981bc7_vi30",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCodeNumber_6a981bc7_vi30",
        "size": {
          "width": 180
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
        "caption": "质量问题编号",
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
        "resourceId": "momJobNumber_39190e99_3my3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobNumber_39190e99_3my3",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momJobNumber",
          "fullPath": "MomJobNumber",
          "isExpression": false,
          "value": "momJobNumber"
        },
        "dataField": "momJobNumber",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momPartNumber_7036a745_2166",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartNumber_7036a745_2166",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momPartNumber",
          "fullPath": "MomPartNumber",
          "isExpression": false,
          "value": "momPartNumber"
        },
        "dataField": "momPartNumber",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "billStatus_BillState_e88eb2cf_ewhc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "billStatus_BillState_e88eb2cf_ewhc",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "billStatus_BillState",
          "fullPath": "BillStatus.BillState",
          "isExpression": false,
          "value": "billStatus_BillState"
        },
        "dataField": "billStatus.billState",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "待提交",
            "value": "Billing"
          },
          {
            "name": "审批中",
            "value": "SubmitApproval"
          },
          {
            "name": "已完成",
            "value": "Approved"
          },
          {
            "name": "审批不通过",
            "value": "ApprovalNotPassed"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "inspectionProcess_e8c47333_xs6s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "inspectionProcess_e8c47333_xs6s",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "inspectionProcess",
          "fullPath": "InspectionProcess",
          "isExpression": false,
          "value": "inspectionProcess"
        },
        "dataField": "inspectionProcess",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检查工序",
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
        "resourceId": "problemDescription_1e81b520_ojro",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "problemDescription_1e81b520_ojro",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "problemDescription",
          "fullPath": "ProblemDescription",
          "isExpression": false,
          "value": "problemDescription"
        },
        "dataField": "problemDescription",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "问题描述",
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
        "resourceId": "momChecker_30d8b174_xzp7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momChecker_30d8b174_xzp7",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momChecker",
          "fullPath": "MomChecker",
          "isExpression": false,
          "value": "momChecker"
        },
        "dataField": "momChecker",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检查员",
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
        "resourceId": "momCheckTime_084a6342_ayay",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCheckTime_084a6342_ayay",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momCheckTime",
          "fullPath": "MomCheckTime",
          "isExpression": false,
          "value": "momCheckTime"
        },
        "dataField": "momCheckTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "检查时间",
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
        "resourceId": "rectificationMeasures_69b9a914_5h9y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "rectificationMeasures_69b9a914_5h9y",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "rectificationMeasures",
          "fullPath": "RectificationMeasures",
          "isExpression": false,
          "value": "rectificationMeasures"
        },
        "dataField": "rectificationMeasures",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "整改措施",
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
        "resourceId": "handlingSituation_453fbb3a_i183",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "handlingSituation_453fbb3a_i183",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "handlingSituation",
          "fullPath": "HandlingSituation",
          "isExpression": false,
          "value": "handlingSituation"
        },
        "dataField": "handlingSituation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "处理情况",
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

    @NgCommand({
        name: 'datagridViewProcess1',
        params: {
            procInstId: '{DATA~/#{data-grid-component}/processInstance/processInstance}'
        },
        paramDescriptions: {
            procInstId: { type: 'string' }
        }
    })
    public datagridViewProcess1(commandParam?: any): Observable<any> { return; }

}