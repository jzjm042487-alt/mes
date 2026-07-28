
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsymtkmxbs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglsymtkmxbColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglsymtkmxb": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_0366_tkwh_dataGrid_dgmomglsymtkmxb",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglsymtkmxb",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0366_tkwh_momOption_c3771d3c_3ysi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOption_c3771d3c_3ysi",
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
          "path": "momOption",
          "fullPath": "MomOption",
          "isExpression": false,
          "value": "momOption"
        },
        "dataField": "momOption",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "选项",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0366_tkwh_momOption_c3771d3c_kp20",
          "defaultI18nValue": "选项",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momOption_c3771d3c_kp20",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momOption",
            "isExpression": false,
            "value": "momOption"
          },
          "disable": false,
          "maxLength": 1000,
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
        "resourceId": "modalcontainer_0366_tkwh_correctAnswer_75dbdc19_kt32",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "correctAnswer_75dbdc19_kt32",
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
          "path": "correctAnswer",
          "fullPath": "correctAnswer",
          "isExpression": false,
          "value": "correctAnswer"
        },
        "dataField": "correctAnswer",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "正确答案",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "modalcontainer_0366_tkwh_correctAnswer_75dbdc19_wj2x",
          "defaultI18nValue": "正确答案",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "correctAnswer_75dbdc19_wj2x",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "correctAnswer",
            "fullPath": "correctAnswer",
            "isExpression": false,
            "value": "correctAnswer"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "disabled": false,
              "value": "0",
              "name": "否"
            },
            {
              "disabled": false,
              "value": "1",
              "name": "是"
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
            "value": "0",
            "name": "否"
          },
          {
            "disabled": false,
            "value": "1",
            "name": "是"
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0366_tkwh_analysis_f584f57a_ngxx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "analysis_f584f57a_ngxx",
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
          "path": "analysis",
          "fullPath": "analysis",
          "isExpression": false,
          "value": "analysis"
        },
        "dataField": "analysis",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "解析",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0366_tkwh_analysis_f584f57a_judu",
          "defaultI18nValue": "解析",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "analysis_f584f57a_judu",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "analysis",
            "fullPath": "analysis",
            "isExpression": false,
            "value": "analysis"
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
        name: 'dgmomglsymtkmxbAddItem1',
        params: {
        }
    })
    public dgmomglsymtkmxbAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglsymtkmxbRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglsymtkmxb-component}/dgmomglsymtkmxbs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglsymtkmxbRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootBatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglsymtkmxb-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootBatchDelete1(commandParam?: any): Observable<any> { return; }

}