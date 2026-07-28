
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
        "resourceId": "momLineType_73b999e3_bz4q",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLineType_73b999e3_bz4q",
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
          "resourceId": "momLineType_73b999e3_1ef7",
          "defaultI18nValue": "线别",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momLineType_73b999e3_1ef7",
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
        "resourceId": "momRNumber_1b58e7b9_o7i2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRNumber_1b58e7b9_o7i2",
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
          "path": "momRNumber",
          "fullPath": "MomRNumber",
          "isExpression": false,
          "value": "momRNumber"
        },
        "dataField": "momRNumber",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "R数量",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momRNumber_1b58e7b9_ypi6",
          "defaultI18nValue": "R数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momRNumber_1b58e7b9_ypi6",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momRNumber",
            "fullPath": "MomRNumber",
            "isExpression": false,
            "value": "momRNumber"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "单R",
              "value": "0"
            },
            {
              "name": "双R",
              "value": "1"
            },
            {
              "name": "手弯",
              "value": "2"
            },
            {
              "name": "挤压",
              "value": "3"
            },
            {
              "name": "机弯",
              "value": "4"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "单R",
            "value": "0"
          },
          {
            "name": "双R",
            "value": "1"
          },
          {
            "name": "手弯",
            "value": "2"
          },
          {
            "name": "挤压",
            "value": "3"
          },
          {
            "name": "机弯",
            "value": "4"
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
        "resourceId": "momNumber_f4eaf5d9_jskw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_f4eaf5d9_jskw",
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
          "path": "momNumber",
          "fullPath": "MomNumber",
          "isExpression": false,
          "value": "momNumber"
        },
        "dataField": "momNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "7跨弯管头数(头/班)",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNumber_f4eaf5d9_m61t",
          "defaultI18nValue": "7跨弯管头数(头/班)",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_f4eaf5d9_m61t",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNumber",
            "isExpression": false,
            "value": "momNumber"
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
        "resourceId": "momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1",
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
          "path": "momBJSCtype_MomBJSCtype_MomPartType",
          "fullPath": "MomBJSCtype.MomBJSCtype_MomPartType",
          "isExpression": false,
          "value": "momBJSCtype_MomBJSCtype_MomPartType"
        },
        "dataField": "momBJSCtype.momBJSCtype_MomPartType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件类型",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_9wjs",
          "defaultI18nValue": "部件类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_9wjs",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBJSCtype_MomBJSCtype_MomPartType",
            "fullPath": "MomBJSCtype.MomBJSCtype_MomPartType",
            "isExpression": false,
            "value": "momBJSCtype_MomBJSCtype_MomPartType"
          },
          "disable": false,
          "dataSource": {
            "uri": "DGMOMGLHQYWGCN.momBJSCtype_MomBJSCtype_MomPartType",
            "displayName": "部件类型表单主表帮助",
            "idField": "id",
            "type": "ViewObject",
            "helpCode": "DGMOMPTDgFgmPartTypehelp"
          },
          "valueField": "id",
          "textField": "momPartType",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "id": "momBJSCtype.momBJSCtype",
            "momPartType": "momBJSCtype.momBJSCtype_MomPartType"
          },
          "displayType": "List",
          "enableExtendLoadMethod": true,
          "editable": true,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": true,
          "enableCascade": false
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
        "resourceId": "momSingleProcessingTime_6caa2dd7_q57v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSingleProcessingTime_6caa2dd7_q57v",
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
        "caption": "单头加工时长",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momSingleProcessingTime_6caa2dd7_fjvl",
          "defaultI18nValue": "单头加工时长",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSingleProcessingTime_6caa2dd7_fjvl",
          "size": {},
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
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 1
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
          "precision": 1,
          "thousand": ",",
          "decimal": ".",
          "prefix": "",
          "suffix": ""
        }
      },
      {
        "type": "GridField",
        "resourceId": "workshopCode_6b99f2bf_77bb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "workshopCode_6b99f2bf_77bb",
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
          "path": "workshopCode",
          "fullPath": "WorkshopCode",
          "isExpression": false,
          "value": "workshopCode"
        },
        "dataField": "workshopCode",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "车间编码",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "workshopCode_6b99f2bf_0dd5",
          "defaultI18nValue": "车间编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "workshopCode_6b99f2bf_0dd5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "workshopCode",
            "fullPath": "WorkshopCode",
            "isExpression": false,
            "value": "workshopCode"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "disabled": false,
              "name": "A102",
              "value": "0"
            },
            {
              "disabled": false,
              "name": "A102_2",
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
            "disabled": false,
            "name": "A102",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "A102_2",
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
        "resourceId": "bendMachineEquipment_3ade5dbc_ktzq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "bendMachineEquipment_3ade5dbc_ktzq",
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
          "path": "bendMachineEquipment",
          "fullPath": "BendMachineEquipment",
          "isExpression": false,
          "value": "bendMachineEquipment"
        },
        "dataField": "bendMachineEquipment",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "弯管机设备",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "bendMachineEquipment_3ade5dbc_smnb",
          "defaultI18nValue": "弯管机设备",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "bendMachineEquipment_3ade5dbc_smnb",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "bendMachineEquipment",
            "fullPath": "BendMachineEquipment",
            "isExpression": false,
            "value": "bendMachineEquipment"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "minWallThick_a538c0ac_ddja",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "minWallThick_a538c0ac_ddja",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "minWallThick",
          "fullPath": "MinWallThick",
          "isExpression": false,
          "value": "minWallThick"
        },
        "dataField": "minWallThick",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "最低壁厚范围",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "minWallThick_a538c0ac_336m",
          "defaultI18nValue": "最低壁厚范围",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "minWallThick_a538c0ac_336m",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "minWallThick",
            "fullPath": "MinWallThick",
            "isExpression": false,
            "value": "minWallThick"
          },
          "disable": false,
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
        "resourceId": "minWallThickComparator_ec3fe157_lt4p",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "minWallThickComparator_ec3fe157_lt4p",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "minWallThickComparator",
          "fullPath": "MinWallThickComparator",
          "isExpression": false,
          "value": "minWallThickComparator"
        },
        "dataField": "minWallThickComparator",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "壁厚最小值比较符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "minWallThickComparator_ec3fe157_kdnq",
          "defaultI18nValue": "壁厚最小值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "minWallThickComparator_ec3fe157_kdnq",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "minWallThickComparator",
            "fullPath": "MinWallThickComparator",
            "isExpression": false,
            "value": "minWallThickComparator"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "disabled": false,
              "name": ">",
              "value": "0"
            },
            {
              "disabled": false,
              "name": ">=",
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
            "disabled": false,
            "name": ">",
            "value": "0"
          },
          {
            "disabled": false,
            "name": ">=",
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
        "resourceId": "maxWallThick_78625e8c_vjx8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "maxWallThick_78625e8c_vjx8",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "maxWallThick",
          "fullPath": "MaxWallThick",
          "isExpression": false,
          "value": "maxWallThick"
        },
        "dataField": "maxWallThick",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "最高壁厚范围",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "maxWallThick_78625e8c_m6no",
          "defaultI18nValue": "最高壁厚范围",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "maxWallThick_78625e8c_m6no",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "maxWallThick",
            "fullPath": "MaxWallThick",
            "isExpression": false,
            "value": "maxWallThick"
          },
          "disable": false,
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
        "resourceId": "maxWallThickComparator_ee6d6092_mxbh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "maxWallThickComparator_ee6d6092_mxbh",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "maxWallThickComparator",
          "fullPath": "MaxWallThickComparator",
          "isExpression": false,
          "value": "maxWallThickComparator"
        },
        "dataField": "maxWallThickComparator",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "壁厚最大值比较符",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "maxWallThickComparator_ee6d6092_pb11",
          "defaultI18nValue": "壁厚最大值比较符",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "maxWallThickComparator_ee6d6092_pb11",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "maxWallThickComparator",
            "fullPath": "MaxWallThickComparator",
            "isExpression": false,
            "value": "maxWallThickComparator"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "disabled": false,
              "name": "<",
              "value": "0"
            },
            {
              "disabled": false,
              "name": "<=",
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
            "disabled": false,
            "name": "<",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "<=",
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
        "resourceId": "momCreateEdit_CreatedBy_e986bef9_pyqh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_e986bef9_pyqh",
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
          "path": "momCreateEdit_CreatedBy",
          "fullPath": "MomCreateEdit.CreatedBy",
          "isExpression": false,
          "value": "momCreateEdit_CreatedBy"
        },
        "dataField": "momCreateEdit.createdBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "创建人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCreateEdit_CreatedBy_e986bef9_i37i",
          "defaultI18nValue": "创建人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_CreatedBy_e986bef9_i37i",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_CreatedBy",
            "isExpression": false,
            "value": "momCreateEdit_CreatedBy"
          },
          "disable": false,
          "maxLength": 256,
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
        "resourceId": "momCreateEdit_CreatedOn_e986bef9_3zgi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_e986bef9_3zgi",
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
          "path": "momCreateEdit_CreatedOn",
          "fullPath": "MomCreateEdit.CreatedOn",
          "isExpression": false,
          "value": "momCreateEdit_CreatedOn"
        },
        "dataField": "momCreateEdit.createdOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "创建时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "创建时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "momCreateEdit_CreatedOn_e986bef9_y2v7",
          "defaultI18nValue": "创建时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_CreatedOn_e986bef9_y2v7",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_CreatedOn",
            "isExpression": false,
            "value": "momCreateEdit_CreatedOn"
          }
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_LastChangedBy_e986bef9_g14h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_e986bef9_g14h",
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
          "path": "momCreateEdit_LastChangedBy",
          "fullPath": "MomCreateEdit.LastChangedBy",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedBy"
        },
        "dataField": "momCreateEdit.lastChangedBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "最后修改人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCreateEdit_LastChangedBy_e986bef9_45fu",
          "defaultI18nValue": "最后修改人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedBy_e986bef9_45fu",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_LastChangedBy",
            "isExpression": false,
            "value": "momCreateEdit_LastChangedBy"
          },
          "disable": false,
          "maxLength": 256,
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
        "resourceId": "momCreateEdit_LastChangedOn_e986bef9_sbuu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_e986bef9_sbuu",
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
          "path": "momCreateEdit_LastChangedOn",
          "fullPath": "MomCreateEdit.LastChangedOn",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedOn"
        },
        "dataField": "momCreateEdit.lastChangedOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "最后修改时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "最后修改时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "momCreateEdit_LastChangedOn_e986bef9_9zkg",
          "defaultI18nValue": "最后修改时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedOn_e986bef9_9zkg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_LastChangedOn",
            "isExpression": false,
            "value": "momCreateEdit_LastChangedOn"
          }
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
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

}