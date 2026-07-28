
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
        "resourceId": "momProblemNumber_7a9969ff_ah24",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProblemNumber_7a9969ff_ah24",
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
          "path": "momProblemNumber",
          "fullPath": "MomProblemNumber",
          "isExpression": false,
          "value": "momProblemNumber"
        },
        "dataField": "momProblemNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "问题清单号",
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
        "resourceId": "momPartNumber_ca0d805d_ak6g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartNumber_ca0d805d_ak6g",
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
        "resourceId": "partName_f25e4959_ubdt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partName_f25e4959_ubdt",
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
          "path": "partName",
          "fullPath": "PartName",
          "isExpression": false,
          "value": "partName"
        },
        "dataField": "partName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件名称",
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
        "resourceId": "momQuestion_76eb9b6d_sfda",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momQuestion_76eb9b6d_sfda",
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
          "path": "momQuestion",
          "fullPath": "MomQuestion",
          "isExpression": false,
          "value": "momQuestion"
        },
        "dataField": "momQuestion",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "问题",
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
        "resourceId": "momDescription_b1ff3411_g5vy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDescription_b1ff3411_g5vy",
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
          "path": "momDescription",
          "fullPath": "MomDescription",
          "isExpression": false,
          "value": "momDescription"
        },
        "dataField": "momDescription",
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
        "resourceId": "suggestedHandMethod_130a651f_hu5f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "suggestedHandMethod_130a651f_hu5f",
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
          "path": "suggestedHandMethod",
          "fullPath": "SuggestedHandMethod",
          "isExpression": false,
          "value": "suggestedHandMethod"
        },
        "dataField": "suggestedHandMethod",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "建议处理方式",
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
        "resourceId": "proposeWorkshop_f0a6b19c_3m3t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "proposeWorkshop_f0a6b19c_3m3t",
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
          "path": "proposeWorkshop",
          "fullPath": "ProposeWorkshop",
          "isExpression": false,
          "value": "proposeWorkshop"
        },
        "dataField": "proposeWorkshop",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "提出车间",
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
        "resourceId": "proposer_4558557d_gfg6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "proposer_4558557d_gfg6",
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
          "path": "proposer",
          "fullPath": "Proposer",
          "isExpression": false,
          "value": "proposer"
        },
        "dataField": "proposer",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "提出人",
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
        "resourceId": "proposeTime_5efa5cc6_lf5t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "proposeTime_5efa5cc6_lf5t",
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
          "path": "proposeTime",
          "fullPath": "ProposeTime",
          "isExpression": false,
          "value": "proposeTime"
        },
        "dataField": "proposeTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "提出时间",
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
        "resourceId": "processingStatus_1a7ff187_q2vv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processingStatus_1a7ff187_q2vv",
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
          "path": "processingStatus",
          "fullPath": "ProcessingStatus",
          "isExpression": false,
          "value": "processingStatus"
        },
        "dataField": "processingStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "处理状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未处理",
            "value": "0"
          },
          {
            "name": "处理未解决",
            "value": "1"
          },
          {
            "name": "处理已解决",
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
        "resourceId": "synStatus_54a02a61_hg9a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "synStatus_54a02a61_hg9a",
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
          "path": "synStatus",
          "fullPath": "SynStatus",
          "isExpression": false,
          "value": "synStatus"
        },
        "dataField": "synStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "同步状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未同步",
            "value": "0"
          },
          {
            "name": "已同步",
            "value": "1"
          },
          {
            "name": "已撤回",
            "value": "2"
          },
          {
            "name": "同步失败",
            "value": "3"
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
        "resourceId": "failureReason_be1dba6e_fnal",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "failureReason_be1dba6e_fnal",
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
          "path": "failureReason",
          "fullPath": "FailureReason",
          "isExpression": false,
          "value": "failureReason"
        },
        "dataField": "failureReason",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "同步失败原因",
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
        "resourceId": "designers_5c3a7abb_jckm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "designers_5c3a7abb_jckm",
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
          "path": "designers",
          "fullPath": "Designers",
          "isExpression": false,
          "value": "designers"
        },
        "dataField": "designers",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "设计人员",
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
        "resourceId": "designDate_da539a2d_fkje",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "designDate_da539a2d_fkje",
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
          "path": "designDate",
          "fullPath": "DesignDate",
          "isExpression": false,
          "value": "designDate"
        },
        "dataField": "designDate",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "设计日期",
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
        "resourceId": "processingTime_170fbc77_3tps",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processingTime_170fbc77_3tps",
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
          "path": "processingTime",
          "fullPath": "ProcessingTime",
          "isExpression": false,
          "value": "processingTime"
        },
        "dataField": "processingTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "处理时间",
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
        "resourceId": "handlingSuggestions_d8ebc745_461b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "handlingSuggestions_d8ebc745_461b",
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
          "path": "handlingSuggestions",
          "fullPath": "HandlingSuggestions",
          "isExpression": false,
          "value": "handlingSuggestions"
        },
        "dataField": "handlingSuggestions",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "处理意见",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "处理未解决",
            "value": " 0"
          },
          {
            "name": "处理已解决",
            "value": "1"
          },
          {
            "value": "2",
            "name": " "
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
        "resourceId": "handlingNotes_de7fa815_jl48",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "handlingNotes_de7fa815_jl48",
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
          "path": "handlingNotes",
          "fullPath": "HandlingNotes",
          "isExpression": false,
          "value": "handlingNotes"
        },
        "dataField": "handlingNotes",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "处理备注",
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
        "resourceId": "processingResults_a45e27f0_rtgm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processingResults_a45e27f0_rtgm",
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
          "path": "processingResults",
          "fullPath": "ProcessingResults",
          "isExpression": false,
          "value": "processingResults"
        },
        "dataField": "processingResults",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "处理结果",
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
        "resourceId": "changeOrderNumber_9ebfe09e_9kye",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "changeOrderNumber_9ebfe09e_9kye",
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
          "path": "changeOrderNumber",
          "fullPath": "ChangeOrderNumber",
          "isExpression": false,
          "value": "changeOrderNumber"
        },
        "dataField": "changeOrderNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "更改单号",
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
        "resourceId": "department_665c75cb_cmgw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "department_665c75cb_cmgw",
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
          "path": "department",
          "fullPath": "Department",
          "isExpression": false,
          "value": "department"
        },
        "dataField": "department",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "责任部门",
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
        "resourceId": "personResponsible_4f9d00bd_u668",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "personResponsible_4f9d00bd_u668",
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
          "path": "personResponsible",
          "fullPath": "PersonResponsible",
          "isExpression": false,
          "value": "personResponsible"
        },
        "dataField": "personResponsible",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "责任人",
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
    "showLineNumber": false,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'LoadCard1',
        params: {
            currentId: '{DATA~/#{data-grid-component}/id}'
        },
        paramDescriptions: {
            currentId: { type: 'string' }
        }
    })
    public LoadCard1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangePage1',
        params: {
            loadCommandName: 'LoadList1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}