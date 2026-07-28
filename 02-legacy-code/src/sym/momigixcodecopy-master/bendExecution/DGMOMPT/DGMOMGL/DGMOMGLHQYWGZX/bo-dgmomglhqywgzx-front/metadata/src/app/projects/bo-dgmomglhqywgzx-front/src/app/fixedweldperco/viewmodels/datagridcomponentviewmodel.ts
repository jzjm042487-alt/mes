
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
        "resourceId": "externalDiameter_1523ac72_1x4d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "externalDiameter_1523ac72_1x4d",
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
          "path": "externalDiameter",
          "fullPath": "ExternalDiameter",
          "isExpression": false,
          "value": "externalDiameter"
        },
        "dataField": "externalDiameter",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "外径",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "externalDiameter_1523ac72_18yr",
          "defaultI18nValue": "外径",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "externalDiameter_1523ac72_18yr",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "externalDiameter",
            "isExpression": false,
            "value": "externalDiameter"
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
        "resourceId": "wallThickness_4d237fe0_ey8p",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "wallThickness_4d237fe0_ey8p",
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
          "path": "wallThickness",
          "fullPath": "WallThickness",
          "isExpression": false,
          "value": "wallThickness"
        },
        "dataField": "wallThickness",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "壁厚",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "wallThickness_4d237fe0_93u0",
          "defaultI18nValue": "壁厚",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "wallThickness_4d237fe0_93u0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "wallThickness",
            "isExpression": false,
            "value": "wallThickness"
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
        "resourceId": "rounding_f53f4496_h7x2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "rounding_f53f4496_h7x2",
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
          "path": "rounding",
          "fullPath": "Rounding",
          "isExpression": false,
          "value": "rounding"
        },
        "dataField": "rounding",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "取整",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "rounding_f53f4496_poii",
          "defaultI18nValue": "取整",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "rounding_f53f4496_poii",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "rounding",
            "isExpression": false,
            "value": "rounding"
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

}