
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodel extends ViewModel {
    public bindingPath = '/hqysdgspzmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_hqysdgspzmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_hqysdgspzmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_4102_hqysdgspzcard_dataGrid_hqysdgspzmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_hqysdgspzmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessName_117412b1_vzbq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "process_Process_MomProcessName_117412b1_vzbq",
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
          "path": "process_Process_MomProcessName",
          "fullPath": "Process.Process_MomProcessName",
          "isExpression": false,
          "value": "process_Process_MomProcessName"
        },
        "dataField": "process.process_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessName_117412b1_s7g6",
          "defaultI18nValue": "工序名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "process_Process_MomProcessName_117412b1_s7g6",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "process_Process_MomProcessName",
            "fullPath": "Process.Process_MomProcessName",
            "isExpression": false,
            "value": "process_Process_MomProcessName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momProcessName",
          "uri": "HQYSDGSPZMX.process_Process_MomProcessName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'process.process,process.process_ID','momProcessName':'process.process_MomProcessName','momProcessCode':'process.process_MomProcessCode','momProcessContent':'process.process_MomProcessContent'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessCode_61dac117_go8m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "process_Process_MomProcessCode_61dac117_go8m",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "process_Process_MomProcessCode",
          "fullPath": "Process.Process_MomProcessCode",
          "isExpression": false,
          "value": "process_Process_MomProcessCode"
        },
        "dataField": "process.process_MomProcessCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessCode_61dac117_lvfq",
          "defaultI18nValue": "工序编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "process_Process_MomProcessCode_61dac117_lvfq",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "process_Process_MomProcessCode",
            "isExpression": false,
            "value": "process_Process_MomProcessCode"
          },
          "disable": false,
          "maxLength": 255,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessContent_9447948f_zekv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "process_Process_MomProcessContent_9447948f_zekv",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "process_Process_MomProcessContent",
          "fullPath": "Process.Process_MomProcessContent",
          "isExpression": false,
          "value": "process_Process_MomProcessContent"
        },
        "dataField": "process.process_MomProcessContent",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序内容",
        "editor": {
          "type": "MultiTextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessContent_9447948f_jngh",
          "defaultI18nValue": "工序内容",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "process_Process_MomProcessContent_9447948f_jngh",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "process_Process_MomProcessContent",
            "isExpression": false,
            "value": "process_Process_MomProcessContent"
          },
          "disable": false,
          "maxLength": 0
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_4102_hqysdgspzcard_coefficient1_d7b975fc_aarz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "coefficient1_d7b975fc_aarz",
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
          "path": "coefficient1",
          "fullPath": "Coefficient1",
          "isExpression": false,
          "value": "coefficient1"
        },
        "dataField": "coefficient1",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "系数1",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_4102_hqysdgspzcard_coefficient1_d7b975fc_7wrd",
          "defaultI18nValue": "系数1",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "coefficient1_d7b975fc_7wrd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "coefficient1",
            "isExpression": false,
            "value": "coefficient1"
          },
          "disable": false,
          "maxLength": 36,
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
        "resourceId": "modalcontainer_4102_hqysdgspzcard_coefficient2_a7b26477_0c3t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "coefficient2_a7b26477_0c3t",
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
          "path": "coefficient2",
          "fullPath": "Coefficient2",
          "isExpression": false,
          "value": "coefficient2"
        },
        "dataField": "coefficient2",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "系数2",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_4102_hqysdgspzcard_coefficient2_a7b26477_hf4h",
          "defaultI18nValue": "系数2",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "coefficient2_a7b26477_hf4h",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "coefficient2",
            "isExpression": false,
            "value": "coefficient2"
          },
          "disable": false,
          "maxLength": 36,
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
        name: 'hqysdgspzmxAddItem1',
        params: {
        }
    })
    public hqysdgspzmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'hqysdgspzmxRemoveItem1',
        params: {
            id: '{DATA~/#{hqysdgspzmx-component}/hqysdgspzmxs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public hqysdgspzmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootBatchDelete1',
        params: {
            ids: '{UISTATE~/#{hqysdgspzmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootBatchDelete1(commandParam?: any): Observable<any> { return; }

}