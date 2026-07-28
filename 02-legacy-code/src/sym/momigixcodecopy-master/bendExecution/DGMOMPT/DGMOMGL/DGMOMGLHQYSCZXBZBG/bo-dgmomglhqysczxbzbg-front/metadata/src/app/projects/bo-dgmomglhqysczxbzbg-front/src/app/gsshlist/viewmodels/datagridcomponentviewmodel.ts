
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_z1du",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_z1du",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
            "isExpression": false,
            "value": "momDispatcherOrderId_MomDispatcherOrderId_jobNumber"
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_j6ig",
          "defaultI18nValue": "部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_j6ig",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
            "isExpression": false,
            "value": "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber"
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw",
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
          "path": "momDispatcherOrderId_MomDispatcherOrderId_processName",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_processName",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_processName"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_processName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_6nef",
          "defaultI18nValue": "工序名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_6nef",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDispatcherOrderId_MomDispatcherOrderId_processName",
            "isExpression": false,
            "value": "momDispatcherOrderId_MomDispatcherOrderId_processName"
          },
          "disable": false,
          "maxLength": 2000,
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0",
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
          "path": "momDispatcherOrderId_MomDispatcherOrderId_processNo",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_processNo"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_processNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_dcdg",
          "defaultI18nValue": "工序编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_dcdg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDispatcherOrderId_MomDispatcherOrderId_processNo",
            "isExpression": false,
            "value": "momDispatcherOrderId_MomDispatcherOrderId_processNo"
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
        "resourceId": "momCodeNumber_8fcf7df8_szyp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCodeNumber_8fcf7df8_szyp",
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
          "path": "momCodeNumber",
          "fullPath": "MomCodeNumber",
          "isExpression": false,
          "value": "momCodeNumber"
        },
        "dataField": "momCodeNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "流程号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCodeNumber_8fcf7df8_pa5r",
          "defaultI18nValue": "流程号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCodeNumber_8fcf7df8_pa5r",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCodeNumber",
            "fullPath": "MomCodeNumber",
            "isExpression": false,
            "value": "momCodeNumber"
          },
          "disable": false,
          "maxLength": 36,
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
        "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz",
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
          "path": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
          "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
          "isExpression": false,
          "value": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber"
        },
        "dataField": "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_x97y",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_x97y",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
            "fullPath": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
            "isExpression": false,
            "value": "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber"
          },
          "disable": false,
          "maxLength": 255,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momOriginalWorkHours_1f768632_02ml",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOriginalWorkHours_1f768632_02ml",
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
          "path": "momOriginalWorkHours",
          "fullPath": "MomOriginalWorkHours",
          "isExpression": false,
          "value": "momOriginalWorkHours"
        },
        "dataField": "momOriginalWorkHours",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "原始工时",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momOriginalWorkHours_1f768632_2yup",
          "defaultI18nValue": "原始工时",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momOriginalWorkHours_1f768632_2yup",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momOriginalWorkHours",
            "fullPath": "MomOriginalWorkHours",
            "isExpression": false,
            "value": "momOriginalWorkHours"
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
        "resourceId": "momActualHour_64228e68_uc47",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momActualHour_64228e68_uc47",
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
          "path": "momActualHour",
          "fullPath": "MomActualHour",
          "isExpression": false,
          "value": "momActualHour"
        },
        "dataField": "momActualHour",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "调整工时",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momActualHour_64228e68_esru",
          "defaultI18nValue": "调整工时",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momActualHour_64228e68_esru",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momActualHour",
            "fullPath": "MomActualHour",
            "isExpression": false,
            "value": "momActualHour"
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
        "resourceId": "momAuditStatus_ada282aa_srkg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAuditStatus_ada282aa_srkg",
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
          "path": "momAuditStatus",
          "fullPath": "MomAuditStatus",
          "isExpression": false,
          "value": "momAuditStatus"
        },
        "dataField": "momAuditStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "审核状态",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momAuditStatus_ada282aa_xcbl",
          "defaultI18nValue": "审核状态",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAuditStatus_ada282aa_xcbl",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAuditStatus",
            "fullPath": "MomAuditStatus",
            "isExpression": false,
            "value": "momAuditStatus"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "未审核",
              "value": "0"
            },
            {
              "name": "审核通过",
              "value": "1"
            },
            {
              "name": "驳回",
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
            "name": "未审核",
            "value": "0"
          },
          {
            "name": "审核通过",
            "value": "1"
          },
          {
            "name": "驳回",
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
        "resourceId": "momAdjuster_MomAdjuster_Name_907624cd_x8il",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAdjuster_MomAdjuster_Name_907624cd_x8il",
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
          "path": "momAdjuster_MomAdjuster_Name",
          "fullPath": "MomAdjuster.MomAdjuster_Name",
          "isExpression": false,
          "value": "momAdjuster_MomAdjuster_Name"
        },
        "dataField": "momAdjuster.momAdjuster_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "调整人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momAdjuster_MomAdjuster_Name_907624cd_jdgn",
          "defaultI18nValue": "调整人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAdjuster_MomAdjuster_Name_907624cd_jdgn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAdjuster_MomAdjuster_Name",
            "fullPath": "MomAdjuster.MomAdjuster_Name",
            "isExpression": false,
            "value": "momAdjuster_MomAdjuster_Name"
          },
          "disable": false,
          "maxLength": 36,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momAdjustTime_61592c71_6x6o",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAdjustTime_61592c71_6x6o",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momAdjustTime",
          "fullPath": "MomAdjustTime",
          "isExpression": false,
          "value": "momAdjustTime"
        },
        "dataField": "momAdjustTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "调整时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "调整时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "format": "'yyyy-MM-dd'",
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
          "resourceId": "momAdjustTime_61592c71_o2ya",
          "defaultI18nValue": "调整时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAdjustTime_61592c71_o2ya",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAdjustTime",
            "fullPath": "MomAdjustTime",
            "isExpression": false,
            "value": "momAdjustTime"
          }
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momAuditUser_MomAuditUser_Name_faea4135_fevw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAuditUser_MomAuditUser_Name_faea4135_fevw",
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
          "path": "momAuditUser_MomAuditUser_Name",
          "fullPath": "MomAuditUser.MomAuditUser_Name",
          "isExpression": false,
          "value": "momAuditUser_MomAuditUser_Name"
        },
        "dataField": "momAuditUser.momAuditUser_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "审核人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momAuditUser_MomAuditUser_Name_faea4135_qsku",
          "defaultI18nValue": "审核人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAuditUser_MomAuditUser_Name_faea4135_qsku",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAuditUser_MomAuditUser_Name",
            "fullPath": "MomAuditUser.MomAuditUser_Name",
            "isExpression": false,
            "value": "momAuditUser_MomAuditUser_Name"
          },
          "disable": false,
          "maxLength": 36,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momAuditTime_0934551c_hzzd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAuditTime_0934551c_hzzd",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momAuditTime",
          "fullPath": "MomAuditTime",
          "isExpression": false,
          "value": "momAuditTime"
        },
        "dataField": "momAuditTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "审核时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "审核时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "format": "'yyyy-MM-dd'",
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
          "resourceId": "momAuditTime_0934551c_j9r7",
          "defaultI18nValue": "审核时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAuditTime_0934551c_j9r7",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAuditTime",
            "fullPath": "MomAuditTime",
            "isExpression": false,
            "value": "momAuditTime"
          }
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
            loadCommandName: 'rootviewmodelFilter1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}