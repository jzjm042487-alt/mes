
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsymstjlmxbs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglsymstjlmxbColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglsymstjlmxb": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_0740_tkstjlmxwh_dataGrid_dgmomglsymstjlmxb",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglsymstjlmxb",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0740_tkstjlmxwh_tkChildId_9bfda0fb_ybat",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "tkChildId_9bfda0fb_ybat",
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
          "path": "tkChildId",
          "fullPath": "tkChildId.tkChildId",
          "isExpression": false,
          "value": "tkChildId"
        },
        "dataField": "tkChildId.tkChildId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "题库子表Id",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0740_tkstjlmxwh_tkChildId_9bfda0fb_jrt9",
          "defaultI18nValue": "题库子表Id",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "tkChildId_9bfda0fb_jrt9",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "tkChildId",
            "fullPath": "tkChildId.tkChildId",
            "isExpression": false,
            "value": "tkChildId"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0740_tkstjlmxwh_tkMainId_54cea667_xzm8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "tkMainId_54cea667_xzm8",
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
          "path": "tkMainId",
          "fullPath": "tkMainId.tkMainId",
          "isExpression": false,
          "value": "tkMainId"
        },
        "dataField": "tkMainId.tkMainId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "题库主表Id",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0740_tkstjlmxwh_tkMainId_54cea667_ufmw",
          "defaultI18nValue": "题库主表Id",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "tkMainId_54cea667_ufmw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "tkMainId",
            "fullPath": "tkMainId.tkMainId",
            "isExpression": false,
            "value": "tkMainId"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0740_tkstjlmxwh_bcChooseAnswer_0bcc7345_ocl5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "bcChooseAnswer_0bcc7345_ocl5",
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
          "path": "bcChooseAnswer",
          "fullPath": "bcChooseAnswer",
          "isExpression": false,
          "value": "bcChooseAnswer"
        },
        "dataField": "bcChooseAnswer",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "本次答案",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0740_tkstjlmxwh_bcChooseAnswer_0bcc7345_jkld",
          "defaultI18nValue": "本次答案",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "bcChooseAnswer_0bcc7345_jkld",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "bcChooseAnswer",
            "isExpression": false,
            "value": "bcChooseAnswer"
          },
          "disable": false,
          "maxLength": 500,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0740_tkstjlmxwh_stNumber_bec6fda7_yezi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "stNumber_bec6fda7_yezi",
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
          "path": "stNumber",
          "fullPath": "stNumber",
          "isExpression": false,
          "value": "stNumber"
        },
        "dataField": "stNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "刷题次数",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_0740_tkstjlmxwh_stNumber_bec6fda7_xyju",
          "defaultI18nValue": "刷题次数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "stNumber_bec6fda7_xyju",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "stNumber",
            "isExpression": false,
            "value": "stNumber"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 0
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
        "resourceId": "modalcontainer_0740_tkstjlmxwh_isCorrect_5963aed0_wkzc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "isCorrect_5963aed0_wkzc",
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
          "path": "isCorrect",
          "fullPath": "isCorrect",
          "isExpression": false,
          "value": "isCorrect"
        },
        "dataField": "isCorrect",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否正确",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "modalcontainer_0740_tkstjlmxwh_isCorrect_5963aed0_rq23",
          "defaultI18nValue": "是否正确",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "isCorrect_5963aed0_rq23",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "isCorrect",
            "isExpression": false,
            "value": "isCorrect"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "disabled": false,
              "name": " ",
              "value": "0"
            },
            {
              "disabled": false,
              "name": "正确",
              "value": "1"
            },
            {
              "disabled": false,
              "name": "错误",
              "value": "2"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "disabled": false,
            "name": " ",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "正确",
            "value": "1"
          },
          {
            "disabled": false,
            "name": "错误",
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
        name: 'dgmomglsymstjlmxbAddItem1',
        params: {
        }
    })
    public dgmomglsymstjlmxbAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglsymstjlmxbRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglsymstjlmxb-component}/dgmomglsymstjlmxbs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglsymstjlmxbRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootBatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglsymstjlmxb-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootBatchDelete1(commandParam?: any): Observable<any> { return; }

}