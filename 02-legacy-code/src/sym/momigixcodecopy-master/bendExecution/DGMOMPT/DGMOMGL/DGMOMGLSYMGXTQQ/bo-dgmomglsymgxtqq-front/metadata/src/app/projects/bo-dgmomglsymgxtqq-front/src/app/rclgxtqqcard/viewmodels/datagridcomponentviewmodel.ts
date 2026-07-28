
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
        "resourceId": "momMaterialnew_b66ade8c_9fjn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialnew_b66ade8c_9fjn",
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
          "path": "momMaterialnew",
          "fullPath": "MomMaterialnew",
          "isExpression": false,
          "value": "momMaterialnew"
        },
        "dataField": "momMaterialnew",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momMaterialnew_b66ade8c_j8ih",
          "defaultI18nValue": "材质",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialnew_b66ade8c_j8ih",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialnew",
            "fullPath": "MomMaterialnew",
            "isExpression": false,
            "value": "momMaterialnew"
          },
          "disable": false,
          "editable": false,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momMaterialQuality",
          "uri": "DGMOMGLSYMRCLGXTQQ.momMaterialnew",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'momMaterialQuality':'momMaterialnew'}",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momLowerLimitWallThickness_5ac25624_fht4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitWallThickness_5ac25624_fht4",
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
          "path": "momLowerLimitWallThickness",
          "fullPath": "MomLowerLimitWallThickness",
          "isExpression": false,
          "value": "momLowerLimitWallThickness"
        },
        "dataField": "momLowerLimitWallThickness",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "壁厚下限值",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momLowerLimitWallThickness_5ac25624_19x1",
          "defaultI18nValue": "壁厚下限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitWallThickness_5ac25624_19x1",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momLowerLimitWallThickness",
            "isExpression": false,
            "value": "momLowerLimitWallThickness"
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
        "resourceId": "momLowerLimitOperator_93c6b9f7_5v6v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitOperator_93c6b9f7_5v6v",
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
        "caption": "壁厚下限值比较符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momLowerLimitOperator_93c6b9f7_2omv",
          "defaultI18nValue": "壁厚下限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitOperator_93c6b9f7_2omv",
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
        "resourceId": "momUpperLimitWallThickness_450eadd7_jjo5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitWallThickness_450eadd7_jjo5",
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
          "path": "momUpperLimitWallThickness",
          "fullPath": "MomUpperLimitWallThickness",
          "isExpression": false,
          "value": "momUpperLimitWallThickness"
        },
        "dataField": "momUpperLimitWallThickness",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "壁厚上限值",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momUpperLimitWallThickness_450eadd7_l2lt",
          "defaultI18nValue": "壁厚上限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitWallThickness_450eadd7_l2lt",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momUpperLimitWallThickness",
            "isExpression": false,
            "value": "momUpperLimitWallThickness"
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
        "resourceId": "momUpperLimitOperator_72a1bfb7_ka5o",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitOperator_72a1bfb7_ka5o",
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
        "caption": "壁厚上限值比较符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momUpperLimitOperator_72a1bfb7_fljx",
          "defaultI18nValue": "壁厚上限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitOperator_72a1bfb7_fljx",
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
        "resourceId": "momLeadTime_3dfc0d1a_v9j9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLeadTime_3dfc0d1a_v9j9",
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
          "resourceId": "momLeadTime_3dfc0d1a_t6a8",
          "defaultI18nValue": "提前期(h)",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLeadTime_3dfc0d1a_t6a8",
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
          "minValue": 0,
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