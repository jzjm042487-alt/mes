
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
        "resourceId": "momLineType_8dec43d1_el9u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLineType_8dec43d1_el9u",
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
          "path": "momLineType",
          "fullPath": "MomLineType",
          "isExpression": false,
          "value": "momLineType"
        },
        "dataField": "momLineType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "线别",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momLineType_8dec43d1_qztk",
          "defaultI18nValue": "线别",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLineType_8dec43d1_qztk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momLineType",
            "isExpression": false,
            "value": "momLineType"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "自动线",
              "value": "0"
            },
            {
              "name": "手工线",
              "value": "1"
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
            "name": "自动线",
            "value": "0"
          },
          {
            "name": "手工线",
            "value": "1"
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
        "resourceId": "momLowerLimitTurns_8466667c_ph22",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitTurns_8466667c_ph22",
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
          "path": "momLowerLimitTurns",
          "fullPath": "MomLowerLimitTurns",
          "isExpression": false,
          "value": "momLowerLimitTurns"
        },
        "dataField": "momLowerLimitTurns",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "圈数下限值",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momLowerLimitTurns_8466667c_gf6a",
          "defaultI18nValue": "圈数下限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitTurns_8466667c_gf6a",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momLowerLimitTurns",
            "isExpression": false,
            "value": "momLowerLimitTurns"
          },
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momLowerLimitOperator_e157731e_40vx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitOperator_e157731e_40vx",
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
          "path": "momLowerLimitOperator",
          "fullPath": "MomLowerLimitOperator",
          "isExpression": false,
          "value": "momLowerLimitOperator"
        },
        "dataField": "momLowerLimitOperator",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "下限值比较符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momLowerLimitOperator_e157731e_luaz",
          "defaultI18nValue": "下限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitOperator_e157731e_luaz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momLowerLimitOperator",
            "isExpression": false,
            "value": "momLowerLimitOperator"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": ">",
              "value": "0"
            },
            {
              "name": "≥",
              "value": "1"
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
            "name": ">",
            "value": "0"
          },
          {
            "name": "≥",
            "value": "1"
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
        "resourceId": "momUpperLimitTurns_6673d437_97lf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitTurns_6673d437_97lf",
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
          "path": "momUpperLimitTurns",
          "fullPath": "MomUpperLimitTurns",
          "isExpression": false,
          "value": "momUpperLimitTurns"
        },
        "dataField": "momUpperLimitTurns",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "圈数上限值",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momUpperLimitTurns_6673d437_2f0x",
          "defaultI18nValue": "圈数上限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitTurns_6673d437_2f0x",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momUpperLimitTurns",
            "isExpression": false,
            "value": "momUpperLimitTurns"
          },
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momUpperLimitOperator_fc7b9953_91b0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitOperator_fc7b9953_91b0",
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
          "path": "momUpperLimitOperator",
          "fullPath": "MomUpperLimitOperator",
          "isExpression": false,
          "value": "momUpperLimitOperator"
        },
        "dataField": "momUpperLimitOperator",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "上限值比较符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momUpperLimitOperator_fc7b9953_xo06",
          "defaultI18nValue": "上限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitOperator_fc7b9953_xo06",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momUpperLimitOperator",
            "isExpression": false,
            "value": "momUpperLimitOperator"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "<",
              "value": "0"
            },
            {
              "name": "≤",
              "value": "1"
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
            "name": "<",
            "value": "0"
          },
          {
            "name": "≤",
            "value": "1"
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
        "resourceId": "momLeadTime_1173d6eb_8qkh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLeadTime_1173d6eb_8qkh",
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
          "path": "momLeadTime",
          "fullPath": "MomLeadTime",
          "isExpression": false,
          "value": "momLeadTime"
        },
        "dataField": "momLeadTime",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "提前期(h)",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momLeadTime_1173d6eb_25xj",
          "defaultI18nValue": "提前期(h)",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLeadTime_1173d6eb_25xj",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momLeadTime",
            "isExpression": false,
            "value": "momLeadTime"
          },
          "disable": false,
          "minValue": 1,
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
        name: 'rootviewmodelopenBatchEditDialog1',
        params: {
            frameId: '#{data-grid-component}',
            transitionAction: 'Edit'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public rootviewmodelopenBatchEditDialog1(commandParam?: any): Observable<any> { return; }

}