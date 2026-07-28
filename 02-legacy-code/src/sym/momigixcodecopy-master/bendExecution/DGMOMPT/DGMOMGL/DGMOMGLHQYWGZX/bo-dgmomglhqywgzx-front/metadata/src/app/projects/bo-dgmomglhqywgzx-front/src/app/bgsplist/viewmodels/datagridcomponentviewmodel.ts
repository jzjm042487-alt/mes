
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
        "resourceId": "momJobNumber_ae54ca2e_jctl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobNumber_ae54ca2e_jctl",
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
        "resourceId": "momPartNumber_bd818e52_q3xu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartNumber_bd818e52_q3xu",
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
        "caption": "部件号",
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
        "resourceId": "momComponentNum_284f8835_vsdy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momComponentNum_284f8835_vsdy",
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
          "path": "momComponentNum",
          "fullPath": "MomComponentNum",
          "isExpression": false,
          "value": "momComponentNum"
        },
        "dataField": "momComponentNum",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momProcessNumber_35deaaef_gbvu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessNumber_35deaaef_gbvu",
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
          "path": "momProcessNumber",
          "fullPath": "MomProcessNumber",
          "isExpression": false,
          "value": "momProcessNumber"
        },
        "dataField": "momProcessNumber",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momChecker_95d2af71_y01r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momChecker_95d2af71_y01r",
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
        "caption": "检查人员",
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
        "resourceId": "momCheckTime_a76bf455_9uyi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCheckTime_a76bf455_9uyi",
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
        "resourceId": "momFormName_43437af2_35bi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momFormName_43437af2_35bi",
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
          "path": "momFormName",
          "fullPath": "MomFormName",
          "isExpression": false,
          "value": "momFormName"
        },
        "dataField": "momFormName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "表单名称",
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
        "resourceId": "billStatus_BillState_493ecd1a_ogyl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "billStatus_BillState_493ecd1a_ogyl",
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
        "caption": "审批状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "制单",
            "value": "Billing"
          },
          {
            "disabled": false,
            "name": "提交审批",
            "value": "SubmitApproval"
          },
          {
            "disabled": false,
            "name": "审批通过",
            "value": "Approved"
          },
          {
            "disabled": false,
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
        "resourceId": "momConfirmBy_4cf88a00_6s62",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momConfirmBy_4cf88a00_6s62",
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
          "path": "momConfirmBy",
          "fullPath": "MomConfirmBy",
          "isExpression": false,
          "value": "momConfirmBy"
        },
        "dataField": "momConfirmBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "确认人",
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
        "resourceId": "momConfirmTime_6df6a297_pdqf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momConfirmTime_6df6a297_pdqf",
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
          "path": "momConfirmTime",
          "fullPath": "MomConfirmTime",
          "isExpression": false,
          "value": "momConfirmTime"
        },
        "dataField": "momConfirmTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "确认时间",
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
        name: 'datagridToolBarItemClick1',
        params: {
            fornname: '{DATA~/#{data-grid-component}/momFormName}',
            gh: '{DATA~/#{data-grid-component}/momJobNumber}',
            bjh: '{DATA~/#{data-grid-component}/momPartNumber}',
            ljth: '{DATA~/#{data-grid-component}/momComponentNum}'
        },
        paramDescriptions: {
            fornname: { type: 'any' },
            gh: { type: 'any' },
            bjh: { type: 'any' },
            ljth: { type: 'any' }
        }
    })
    public datagridToolBarItemClick1(commandParam?: any): Observable<any> { return; }

}