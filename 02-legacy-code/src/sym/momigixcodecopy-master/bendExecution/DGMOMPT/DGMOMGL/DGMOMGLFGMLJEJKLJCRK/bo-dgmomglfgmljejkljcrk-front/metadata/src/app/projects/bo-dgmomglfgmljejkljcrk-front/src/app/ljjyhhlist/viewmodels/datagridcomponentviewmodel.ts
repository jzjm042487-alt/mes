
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
        "resourceId": "momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678",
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
          "path": "momWarehouseId_MomWarehouseId_MomWarehouseName",
          "fullPath": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momWarehouseId_MomWarehouseId_MomWarehouseName"
        },
        "dataField": "momWarehouseId.momWarehouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_c3n0",
          "defaultI18nValue": "仓库名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_c3n0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "isExpression": false,
            "value": "momWarehouseId_MomWarehouseId_MomWarehouseName"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "momJLStatus_a0689aba_foxn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJLStatus_a0689aba_foxn",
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
          "path": "momJLStatus",
          "fullPath": "MomJLStatus",
          "isExpression": false,
          "value": "momJLStatus"
        },
        "dataField": "momJLStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "借出借入状态",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momJLStatus_a0689aba_8wzc",
          "defaultI18nValue": "借出借入状态",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJLStatus_a0689aba_8wzc",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJLStatus",
            "isExpression": false,
            "value": "momJLStatus"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "借用",
              "value": "0"
            },
            {
              "name": "部分还回",
              "value": "1"
            },
            {
              "name": "还回",
              "value": "2"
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
            "name": "借用",
            "value": "0"
          },
          {
            "name": "部分还回",
            "value": "1"
          },
          {
            "name": "还回",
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
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momJCTime_2baf7dd3_k75r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJCTime_2baf7dd3_k75r",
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
          "path": "momJCTime",
          "fullPath": "MomJCTime",
          "isExpression": false,
          "value": "momJCTime"
        },
        "dataField": "momJCTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "借出时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "借出时间",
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
          "resourceId": "momJCTime_2baf7dd3_vqoq",
          "defaultI18nValue": "借出时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJCTime_2baf7dd3_vqoq",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJCTime",
            "isExpression": false,
            "value": "momJCTime"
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
        "updateOn": "blur",
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momHHTime_b0b29d54_ppf9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHHTime_b0b29d54_ppf9",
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
          "path": "momHHTime",
          "fullPath": "MomHHTime",
          "isExpression": false,
          "value": "momHHTime"
        },
        "dataField": "momHHTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "还回时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "还回时间",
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
          "resourceId": "momHHTime_b0b29d54_5ncm",
          "defaultI18nValue": "还回时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momHHTime_b0b29d54_5ncm",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momHHTime",
            "isExpression": false,
            "value": "momHHTime"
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
        "updateOn": "blur",
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momHandledBy_MomHandledBy_Name_baa4752d_0fb3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHandledBy_MomHandledBy_Name_baa4752d_0fb3",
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
          "path": "momHandledBy_MomHandledBy_Name",
          "fullPath": "MomHandledBy.MomHandledBy_Name",
          "isExpression": false,
          "value": "momHandledBy_MomHandledBy_Name"
        },
        "dataField": "momHandledBy.momHandledBy_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "借用人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momHandledBy_MomHandledBy_Name_baa4752d_1jyn",
          "defaultI18nValue": "借用人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momHandledBy_MomHandledBy_Name_baa4752d_1jyn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momHandledBy_MomHandledBy_Name",
            "isExpression": false,
            "value": "momHandledBy_MomHandledBy_Name"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe",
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
          "path": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber",
          "fullPath": "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber",
          "isExpression": false,
          "value": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber"
        },
        "dataField": "momJRProductionPlanID.momJRProductionPlanID_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "借用工号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_xypr",
          "defaultI18nValue": "借用工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_xypr",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber",
            "isExpression": false,
            "value": "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber"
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
        "resourceId": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8",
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
          "path": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber",
          "fullPath": "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber",
          "isExpression": false,
          "value": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber"
        },
        "dataField": "momJCProductionPlanID.momJCProductionPlanID_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "借出工号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_kpzy",
          "defaultI18nValue": "借出工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_kpzy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber",
            "isExpression": false,
            "value": "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber"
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
        "resourceId": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao",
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
          "path": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber",
          "fullPath": "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber"
        },
        "dataField": "momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "借用部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_5l74",
          "defaultI18nValue": "借用部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_5l74",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber",
            "isExpression": false,
            "value": "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber"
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
        "resourceId": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a",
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
          "path": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber",
          "fullPath": "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber"
        },
        "dataField": "momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "借出部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_aax0",
          "defaultI18nValue": "借出部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_aax0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber",
            "isExpression": false,
            "value": "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber"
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
        "resourceId": "momPartList_MomPartList_SeqNo_8b25da9f_hgzx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SeqNo_8b25da9f_hgzx",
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
          "path": "momPartList_MomPartList_SeqNo",
          "fullPath": "MomPartList.MomPartList_SeqNo",
          "isExpression": false,
          "value": "momPartList_MomPartList_SeqNo"
        },
        "dataField": "momPartList.momPartList_SeqNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "序号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momPartList_MomPartList_SeqNo_8b25da9f_n3i6",
          "defaultI18nValue": "序号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_SeqNo_8b25da9f_n3i6",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_SeqNo",
            "fullPath": "MomPartList.MomPartList_SeqNo",
            "isExpression": false,
            "value": "momPartList_MomPartList_SeqNo"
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
        "resourceId": "momPartList_MomPartList_Drawing_8c67a16f_7vvs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_8c67a16f_7vvs",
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
          "path": "momPartList_MomPartList_Drawing",
          "fullPath": "MomPartList.MomPartList_Drawing",
          "isExpression": false,
          "value": "momPartList_MomPartList_Drawing"
        },
        "dataField": "momPartList.momPartList_Drawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momPartList_MomPartList_Drawing_8c67a16f_lta5",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Drawing_8c67a16f_lta5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_Drawing",
            "isExpression": false,
            "value": "momPartList_MomPartList_Drawing"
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
        "resourceId": "momPartList_MomPartList_CompCode_ac8fc1ac_yv0i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompCode_ac8fc1ac_yv0i",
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
          "path": "momPartList_MomPartList_CompCode",
          "fullPath": "MomPartList.MomPartList_CompCode",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompCode"
        },
        "dataField": "momPartList.momPartList_CompCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momPartList_MomPartList_CompCode_ac8fc1ac_lr8s",
          "defaultI18nValue": "零件编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompCode_ac8fc1ac_lr8s",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompCode",
            "isExpression": false,
            "value": "momPartList_MomPartList_CompCode"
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
        "resourceId": "momPartList_MomPartList_CompName_96a3a23e_3ixw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_96a3a23e_3ixw",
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
          "path": "momPartList_MomPartList_CompName",
          "fullPath": "MomPartList.MomPartList_CompName",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompName"
        },
        "dataField": "momPartList.momPartList_CompName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momPartList_MomPartList_CompName_96a3a23e_mfex",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompName_96a3a23e_mfex",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompName",
            "isExpression": false,
            "value": "momPartList_MomPartList_CompName"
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
        "resourceId": "momJCNumber_f713fdbd_zy51",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJCNumber_f713fdbd_zy51",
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
          "path": "momJCNumber",
          "fullPath": "MomJCNumber",
          "isExpression": false,
          "value": "momJCNumber"
        },
        "dataField": "momJCNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "借用数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momJCNumber_f713fdbd_quz4",
          "defaultI18nValue": "借用数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJCNumber_f713fdbd_quz4",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJCNumber",
            "isExpression": false,
            "value": "momJCNumber"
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
        "resourceId": "momJRNumber_0b2f3d07_36ee",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJRNumber_0b2f3d07_36ee",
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
          "path": "momJRNumber",
          "fullPath": "MomJRNumber",
          "isExpression": false,
          "value": "momJRNumber"
        },
        "dataField": "momJRNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "已还回数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momJRNumber_0b2f3d07_jgvu",
          "defaultI18nValue": "已还回数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJRNumber_0b2f3d07_jgvu",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJRNumber",
            "isExpression": false,
            "value": "momJRNumber"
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
        "resourceId": "momNotNumber_ff20bfd7_m31c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotNumber_ff20bfd7_m31c",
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
          "path": "momNotNumber",
          "fullPath": "MomNotNumber",
          "isExpression": false,
          "value": "momNotNumber"
        },
        "dataField": "momNotNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "未还回数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNotNumber_ff20bfd7_wjkk",
          "defaultI18nValue": "未还回数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotNumber_ff20bfd7_wjkk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNotNumber",
            "fullPath": "MomNotNumber",
            "isExpression": false,
            "value": "momNotNumber"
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
        "resourceId": "momReturnNumber_4773a0d5_s37u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReturnNumber_4773a0d5_s37u",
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
          "path": "momReturnNumber",
          "fullPath": "MomReturnNumber",
          "isExpression": false,
          "value": "momReturnNumber"
        },
        "dataField": "momReturnNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "本次还回数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momReturnNumber_4773a0d5_e9u5",
          "defaultI18nValue": "本次还回数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReturnNumber_4773a0d5_e9u5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReturnNumber",
            "fullPath": "MomReturnNumber",
            "isExpression": false,
            "value": "momReturnNumber"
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
        "resourceId": "momNumber_776e189f_ogo2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "id": "momNumber_776e189f_ogo2",
        "size": {
          "width": 150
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
        "caption": "本次还回数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNumber_776e189f_2cuh",
          "defaultI18nValue": "本次还回数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_776e189f_2cuh",
          "size": {},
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
        "resourceId": "momRecipient_MomRecipient_Name_cb59d396_wpnx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRecipient_MomRecipient_Name_cb59d396_wpnx",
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
          "path": "momRecipient_MomRecipient_Name",
          "fullPath": "MomRecipient.MomRecipient_Name",
          "isExpression": false,
          "value": "momRecipient_MomRecipient_Name"
        },
        "dataField": "momRecipient.momRecipient_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "领用人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momRecipient_MomRecipient_Name_cb59d396_z4xy",
          "defaultI18nValue": "领用人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momRecipient_MomRecipient_Name_cb59d396_z4xy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momRecipient_MomRecipient_Name",
            "fullPath": "MomRecipient.MomRecipient_Name",
            "isExpression": false,
            "value": "momRecipient_MomRecipient_Name"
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
        "resourceId": "momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen",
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
          "path": "momTeamId_MomTeamId_MomTeamName",
          "fullPath": "MomTeamId.MomTeamId_MomTeamName",
          "isExpression": false,
          "value": "momTeamId_MomTeamId_MomTeamName"
        },
        "dataField": "momTeamId.momTeamId_MomTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "领用班组",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momTeamId_MomTeamId_MomTeamName_526f9bb8_kskb",
          "defaultI18nValue": "领用班组",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momTeamId_MomTeamId_MomTeamName_526f9bb8_kskb",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momTeamId_MomTeamId_MomTeamName",
            "fullPath": "MomTeamId.MomTeamId_MomTeamName",
            "isExpression": false,
            "value": "momTeamId_MomTeamId_MomTeamName"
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

    @NgCommand({
        name: 'momNumberFieldValueChanged',
        params: {
            bchhsl: '{DATA~/#{data-grid-component}/momNumber}',
            jcsl: '{DATA~/#{data-grid-component}/momJCNumber}',
            yhhsl: '{DATA~/#{data-grid-component}/momJRNumber}'
        }
    })
    public momNumberFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelmomNumberFieldValueChanged1',
        params: {
            bchhsl: '{DATA~/#{data-grid-component}/momNumber}',
            jcsl: '{DATA~/#{data-grid-component}/momJCNumber}',
            yhhsl: '{DATA~/#{data-grid-component}/momJRNumber}'
        }
    })
    public datagridcomponentviewmodelmomNumberFieldValueChanged1(commandParam?: any): Observable<any> { return; }

}