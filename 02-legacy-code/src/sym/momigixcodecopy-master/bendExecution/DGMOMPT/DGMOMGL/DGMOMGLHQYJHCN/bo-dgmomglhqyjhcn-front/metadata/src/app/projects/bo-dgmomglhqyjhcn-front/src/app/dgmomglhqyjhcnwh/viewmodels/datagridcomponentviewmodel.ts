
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
        "resourceId": "momLineType_ce4683b5_5zqh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLineType_ce4683b5_5zqh",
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
          "resourceId": "momLineType_ce4683b5_1d0o",
          "defaultI18nValue": "线别",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLineType_ce4683b5_1d0o",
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
        "resourceId": "momProcessingType_02dfcae1_4zu4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessingType_02dfcae1_4zu4",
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
          "resourceId": "momProcessingType_02dfcae1_cyj9",
          "defaultI18nValue": "加工类别",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momProcessingType_02dfcae1_cyj9",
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
              "name": "机焊",
              "value": "0"
            },
            {
              "name": "手氩",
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
            "name": "机焊",
            "value": "0"
          },
          {
            "name": "手氩",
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
        "resourceId": "momLowerLimitWallThickness_1d47f770_8txt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitWallThickness_1d47f770_8txt",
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
          "resourceId": "momLowerLimitWallThickness_1d47f770_lxos",
          "defaultI18nValue": "壁厚下限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitWallThickness_1d47f770_lxos",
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
        "resourceId": "momLowerLimitOperator_00df7da8_494k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimitOperator_00df7da8_494k",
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
          "resourceId": "momLowerLimitOperator_00df7da8_78rh",
          "defaultI18nValue": "下限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLowerLimitOperator_00df7da8_78rh",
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
              "name": "＞",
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
            "name": "＞",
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
        "resourceId": "momUpperLimitWallThickness_53a2ae9e_xu5v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitWallThickness_53a2ae9e_xu5v",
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
          "resourceId": "momUpperLimitWallThickness_53a2ae9e_hpdi",
          "defaultI18nValue": "壁厚上限值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitWallThickness_53a2ae9e_hpdi",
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
        "resourceId": "momUpperLimitOperator_5376893f_2y57",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimitOperator_5376893f_2y57",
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
          "resourceId": "momUpperLimitOperator_5376893f_l6cx",
          "defaultI18nValue": "上限值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUpperLimitOperator_5376893f_l6cx",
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
              "name": "＜",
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
            "name": "＜",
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
        "resourceId": "momRangeLower_bb861a7d_8kou",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRangeLower_bb861a7d_8kou",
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
          "path": "momRangeLower",
          "fullPath": "MomRangeLower",
          "isExpression": false,
          "value": "momRangeLower"
        },
        "dataField": "momRangeLower",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "外径范围下限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momRangeLower_bb861a7d_6lj4",
          "defaultI18nValue": "外径范围下限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momRangeLower_bb861a7d_6lj4",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momRangeLower",
            "fullPath": "MomRangeLower",
            "isExpression": false,
            "value": "momRangeLower"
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
        "resourceId": "momRangeUpperOperator_f501f3d7_qnpo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRangeUpperOperator_f501f3d7_qnpo",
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
          "path": "momRangeUpperOperator",
          "fullPath": "MomRangeUpperOperator",
          "isExpression": false,
          "value": "momRangeUpperOperator"
        },
        "dataField": "momRangeUpperOperator",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "外径范围上限符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momRangeUpperOperator_f501f3d7_thnz",
          "defaultI18nValue": "外径范围上限符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momRangeUpperOperator_f501f3d7_thnz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momRangeUpperOperator",
            "fullPath": "MomRangeUpperOperator",
            "isExpression": false,
            "value": "momRangeUpperOperator"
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momRangeUpper_c0e0cd2a_4y8x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRangeUpper_c0e0cd2a_4y8x",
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
          "path": "momRangeUpper",
          "fullPath": "MomRangeUpper",
          "isExpression": false,
          "value": "momRangeUpper"
        },
        "dataField": "momRangeUpper",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "外径范围上限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momRangeUpper_c0e0cd2a_mgzi",
          "defaultI18nValue": "外径范围上限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momRangeUpper_c0e0cd2a_mgzi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momRangeUpper",
            "fullPath": "MomRangeUpper",
            "isExpression": false,
            "value": "momRangeUpper"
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
        "resourceId": "momRangeLowerOperator_fb1fc7ae_kt19",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRangeLowerOperator_fb1fc7ae_kt19",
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
          "path": "momRangeLowerOperator",
          "fullPath": "MomRangeLowerOperator",
          "isExpression": false,
          "value": "momRangeLowerOperator"
        },
        "dataField": "momRangeLowerOperator",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "外径范围下限符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momRangeLowerOperator_fb1fc7ae_5kbd",
          "defaultI18nValue": "外径范围下限符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momRangeLowerOperator_fb1fc7ae_5kbd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momRangeLowerOperator",
            "fullPath": "MomRangeLowerOperator",
            "isExpression": false,
            "value": "momRangeLowerOperator"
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momHeadNumber_20ddec46_vlmx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHeadNumber_20ddec46_vlmx",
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
          "path": "momHeadNumber",
          "fullPath": "MomHeadNumber",
          "isExpression": false,
          "value": "momHeadNumber"
        },
        "dataField": "momHeadNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "头数",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momHeadNumber_20ddec46_i77y",
          "defaultI18nValue": "头数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momHeadNumber_20ddec46_i77y",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momHeadNumber",
            "isExpression": false,
            "value": "momHeadNumber"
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
      },
      {
        "type": "GridField",
        "resourceId": "momSingleHeadWeldTime_0d0be479_d90r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSingleHeadWeldTime_0d0be479_d90r",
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
          "path": "momSingleHeadWeldTime",
          "fullPath": "MomSingleHeadWeldTime",
          "isExpression": false,
          "value": "momSingleHeadWeldTime"
        },
        "dataField": "momSingleHeadWeldTime",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "单头焊接时间",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momSingleHeadWeldTime_0d0be479_xd9n",
          "defaultI18nValue": "单头焊接时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSingleHeadWeldTime_0d0be479_xd9n",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSingleHeadWeldTime",
            "isExpression": false,
            "value": "momSingleHeadWeldTime"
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

}