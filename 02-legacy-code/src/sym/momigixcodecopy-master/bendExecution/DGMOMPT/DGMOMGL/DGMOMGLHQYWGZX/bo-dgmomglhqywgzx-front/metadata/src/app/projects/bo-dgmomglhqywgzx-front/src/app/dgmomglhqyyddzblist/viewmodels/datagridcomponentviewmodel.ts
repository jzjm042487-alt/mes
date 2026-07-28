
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
        "resourceId": "momMaterial_f81267d5_9t90",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterial_f81267d5_9t90",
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
          "path": "momMaterial",
          "fullPath": "MomMaterial",
          "isExpression": false,
          "value": "momMaterial"
        },
        "dataField": "momMaterial",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterial_f81267d5_vn7n",
          "defaultI18nValue": "材质规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterial_f81267d5_vn7n",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterial",
            "isExpression": false,
            "value": "momMaterial"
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
        "resourceId": "momMcscz1_efff0c9f_httx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMcscz1_efff0c9f_httx",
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
          "path": "momMcscz1",
          "fullPath": "MomMcscz1",
          "isExpression": false,
          "value": "momMcscz1"
        },
        "dataField": "momMcscz1",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材实测值HB",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMcscz1_efff0c9f_0z6b",
          "defaultI18nValue": "母材实测值HB",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMcscz1_efff0c9f_0z6b",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMcscz1",
            "fullPath": "MomMcscz1",
            "isExpression": false,
            "value": "momMcscz1"
          },
          "disable": false,
          "maxLength": 1000,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMcpjz1_d52e4416_8j75",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMcpjz1_d52e4416_8j75",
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
          "path": "momMcpjz1",
          "fullPath": "MomMcpjz1",
          "isExpression": false,
          "value": "momMcpjz1"
        },
        "dataField": "momMcpjz1",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材平均值HB",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMcpjz1_d52e4416_jdy8",
          "defaultI18nValue": "母材平均值HB",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMcpjz1_d52e4416_jdy8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMcpjz1",
            "fullPath": "MomMcpjz1",
            "isExpression": false,
            "value": "momMcpjz1"
          },
          "disable": false,
          "maxLength": 1000,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMcscz2_893c2bfe_xc2t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMcscz2_893c2bfe_xc2t",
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
          "path": "momMcscz2",
          "fullPath": "MomMcscz2",
          "isExpression": false,
          "value": "momMcscz2"
        },
        "dataField": "momMcscz2",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材实测值HBHLD",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMcscz2_893c2bfe_2ihl",
          "defaultI18nValue": "母材实测值HBHLD",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMcscz2_893c2bfe_2ihl",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMcscz2",
            "fullPath": "MomMcscz2",
            "isExpression": false,
            "value": "momMcscz2"
          },
          "disable": false,
          "maxLength": 1000,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMcpjz2_9afe0333_hg30",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMcpjz2_9afe0333_hg30",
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
          "path": "momMcpjz2",
          "fullPath": "MomMcpjz2",
          "isExpression": false,
          "value": "momMcpjz2"
        },
        "dataField": "momMcpjz2",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材平均值HBHLD",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMcpjz2_9afe0333_wuum",
          "defaultI18nValue": "母材平均值HBHLD",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMcpjz2_9afe0333_wuum",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMcpjz2",
            "fullPath": "MomMcpjz2",
            "isExpression": false,
            "value": "momMcpjz2"
          },
          "disable": false,
          "maxLength": 1000,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCorrectedValue_67080233_rjay",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCorrectedValue_67080233_rjay",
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
          "path": "momCorrectedValue",
          "fullPath": "MomCorrectedValue",
          "isExpression": false,
          "value": "momCorrectedValue"
        },
        "dataField": "momCorrectedValue",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "修正值",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCorrectedValue_67080233_15p0",
          "defaultI18nValue": "修正值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCorrectedValue_67080233_15p0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCorrectedValue",
            "isExpression": false,
            "value": "momCorrectedValue"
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
            loadCommandName: 'Load1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMcscz1FieldValueChanged',
        params: {
            hb: '{DATA~/#{data-grid-component}/momMcscz1}',
            hbhcd: '{DATA~/#{data-grid-component}/momMcscz2}'
        },
        paramDescriptions: {
            hb: { type: 'any' },
            hbhcd: { type: 'any' }
        }
    })
    public momMcscz1FieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMcpjz1FieldValueChanged',
        params: {
            pjz1: '{DATA~/#{data-grid-component}/momMcpjz1}',
            pjz2: '{DATA~/#{data-grid-component}/momMcpjz2}'
        },
        paramDescriptions: {
            pjz1: { type: 'any' },
            pjz2: { type: 'any' }
        }
    })
    public momMcpjz1FieldValueChanged(commandParam?: any): Observable<any> { return; }

}