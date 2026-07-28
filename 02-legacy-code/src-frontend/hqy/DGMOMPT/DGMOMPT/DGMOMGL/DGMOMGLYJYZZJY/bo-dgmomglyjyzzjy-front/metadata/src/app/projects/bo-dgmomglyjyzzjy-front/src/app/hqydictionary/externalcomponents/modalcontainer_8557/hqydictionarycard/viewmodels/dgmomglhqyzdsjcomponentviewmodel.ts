
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglhqyzdsjs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglhqyzdsjColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglhqyzdsj": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_8557_hqydictionarycard_dataGrid_dgmomglhqyzdsj",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglhqyzdsj",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8557_hqydictionarycard_dictionaryCode_7cc6d833_h99k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dictionaryCode_7cc6d833_h99k",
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
          "path": "dictionaryCode",
          "fullPath": "DictionaryCode",
          "isExpression": false,
          "value": "dictionaryCode"
        },
        "dataField": "dictionaryCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "字典编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8557_hqydictionarycard_dictionaryCode_7cc6d833_u7ca",
          "defaultI18nValue": "字典编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "dictionaryCode_7cc6d833_u7ca",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "dictionaryCode",
            "isExpression": false,
            "value": "dictionaryCode"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_8557_hqydictionarycard_dictionaryTip_df09d429_zxiq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dictionaryTip_df09d429_zxiq",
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
          "path": "dictionaryTip",
          "fullPath": "DictionaryTip",
          "isExpression": false,
          "value": "dictionaryTip"
        },
        "dataField": "dictionaryTip",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "字典标签",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8557_hqydictionarycard_dictionaryTip_df09d429_h3fj",
          "defaultI18nValue": "字典标签",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "dictionaryTip_df09d429_h3fj",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "dictionaryTip",
            "isExpression": false,
            "value": "dictionaryTip"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_8557_hqydictionarycard_dictionaryKey_83a55aae_8f3w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dictionaryKey_83a55aae_8f3w",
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
          "path": "dictionaryKey",
          "fullPath": "DictionaryKey",
          "isExpression": false,
          "value": "dictionaryKey"
        },
        "dataField": "dictionaryKey",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "字典键值",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8557_hqydictionarycard_dictionaryKey_83a55aae_wjde",
          "defaultI18nValue": "字典键值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "dictionaryKey_83a55aae_wjde",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "dictionaryKey",
            "isExpression": false,
            "value": "dictionaryKey"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_8557_hqydictionarycard_dictionarySort_64f10594_yvcj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "dictionarySort_64f10594_yvcj",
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
          "path": "dictionarySort",
          "fullPath": "DictionarySort",
          "isExpression": false,
          "value": "dictionarySort"
        },
        "dataField": "dictionarySort",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "字典排序",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8557_hqydictionarycard_dictionarySort_64f10594_ib9p",
          "defaultI18nValue": "字典排序",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "dictionarySort_64f10594_ib9p",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "dictionarySort",
            "isExpression": false,
            "value": "dictionarySort"
          },
          "disable": false,
          "maxLength": 360,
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
        name: 'dgmomglhqyzdsjAddItem1',
        params: {
        }
    })
    public dgmomglhqyzdsjAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyzdsjRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglhqyzdsj-component}/dgmomglhqyzdsjs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglhqyzdsjRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootBatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglhqyzdsj-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootBatchDelete1(commandParam?: any): Observable<any> { return; }

}