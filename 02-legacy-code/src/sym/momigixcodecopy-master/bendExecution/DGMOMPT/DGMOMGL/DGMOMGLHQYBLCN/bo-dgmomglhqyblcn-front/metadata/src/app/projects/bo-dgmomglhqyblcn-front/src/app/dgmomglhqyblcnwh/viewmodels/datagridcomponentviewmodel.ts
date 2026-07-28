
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
        "resourceId": "momLineType_0b87013c_94to",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLineType_0b87013c_94to",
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
          "resourceId": "momLineType_0b87013c_i9rj",
          "defaultI18nValue": "线别",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLineType_0b87013c_i9rj",
          "size": {},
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momProcessingType_33e13c6a_q8vr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessingType_33e13c6a_q8vr",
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
          "path": "momProcessingType",
          "fullPath": "MomProcessingType",
          "isExpression": false,
          "value": "momProcessingType"
        },
        "dataField": "momProcessingType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "加工类别",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momProcessingType_33e13c6a_210c",
          "defaultI18nValue": "加工类别",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momProcessingType_33e13c6a_210c",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momProcessingType",
            "fullPath": "MomProcessingType",
            "isExpression": false,
            "value": "momProcessingType"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "切管",
              "value": "0"
            },
            {
              "name": "倒角",
              "value": "1"
            },
            {
              "name": "磨光",
              "value": "2"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "切管",
            "value": "0"
          },
          {
            "name": "倒角",
            "value": "1"
          },
          {
            "name": "磨光",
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8",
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
          "path": "momMaterialnew_MomMaterialnew_MomMaterialQuality",
          "fullPath": "MomMaterialnew.MomMaterialnew_MomMaterialQuality",
          "isExpression": false,
          "value": "momMaterialnew_MomMaterialnew_MomMaterialQuality"
        },
        "dataField": "momMaterialnew.momMaterialnew_MomMaterialQuality",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_248r",
          "defaultI18nValue": "材质",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_248r",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialnew_MomMaterialnew_MomMaterialQuality",
            "fullPath": "MomMaterialnew.MomMaterialnew_MomMaterialQuality",
            "isExpression": false,
            "value": "momMaterialnew_MomMaterialnew_MomMaterialQuality"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momMaterialQuality",
          "uri": "DGMOMGLHQYBLCN.momMaterialnew_MomMaterialnew_MomMaterialQuality",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momMaterialnew.momMaterialnew','momMaterialQuality':'momMaterialnew.momMaterialnew_MomMaterialQuality'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "resourceId": "momLowerLimitWallThickness_87be7a7e_4qdt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitWallThickness_87be7a7e_4qdt",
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
          "resourceId": "momLowerLimitWallThickness_87be7a7e_jpsd",
          "defaultI18nValue": "壁厚下限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitWallThickness_87be7a7e_jpsd",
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
        "resourceId": "momLowerLimitOperator_1b6a7cd6_g6u2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitOperator_1b6a7cd6_g6u2",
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
          "resourceId": "momLowerLimitOperator_1b6a7cd6_mdvz",
          "defaultI18nValue": "下限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitOperator_1b6a7cd6_mdvz",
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
        "resourceId": "momUpperLimitWallThickness_1849725d_y49v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitWallThickness_1849725d_y49v",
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
          "resourceId": "momUpperLimitWallThickness_1849725d_7t4e",
          "defaultI18nValue": "壁厚上限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitWallThickness_1849725d_7t4e",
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
        "resourceId": "momUpperLimitOperator_24a3ace4_gse5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitOperator_24a3ace4_gse5",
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
          "resourceId": "momUpperLimitOperator_24a3ace4_tir1",
          "defaultI18nValue": "上限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitOperator_24a3ace4_tir1",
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
        "resourceId": "momCapacity_46250d77_a860",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCapacity_46250d77_a860",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momCapacity",
          "fullPath": "MomCapacity",
          "isExpression": false,
          "value": "momCapacity"
        },
        "dataField": "momCapacity",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "备料线能力（根）",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momCapacity_46250d77_1pj5",
          "defaultI18nValue": "备料线能力（根）",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCapacity_46250d77_1pj5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCapacity",
            "fullPath": "MomCapacity",
            "isExpression": false,
            "value": "momCapacity"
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
        "resourceId": "momSingleProcessingTime_8811226b_8vzk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSingleProcessingTime_8811226b_8vzk",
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
          "path": "momSingleProcessingTime",
          "fullPath": "MomSingleProcessingTime",
          "isExpression": false,
          "value": "momSingleProcessingTime"
        },
        "dataField": "momSingleProcessingTime",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "单根加工时间（s）",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momSingleProcessingTime_8811226b_zf0l",
          "defaultI18nValue": "单根加工时间（s）",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSingleProcessingTime_8811226b_zf0l",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSingleProcessingTime",
            "isExpression": false,
            "value": "momSingleProcessingTime"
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