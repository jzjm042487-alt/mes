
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
        "resourceId": "workshop_workshop_MomFactoryName_0f7d2e32_iyno",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "workshop_workshop_MomFactoryName_0f7d2e32_iyno",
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
          "path": "workshop_workshop_MomFactoryName",
          "fullPath": "workshop.workshop_MomFactoryName",
          "isExpression": false,
          "value": "workshop_workshop_MomFactoryName"
        },
        "dataField": "workshop.workshop_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "车间名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "workshop_workshop_MomFactoryName_0f7d2e32_jpmy",
          "defaultI18nValue": "车间名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "workshop_workshop_MomFactoryName_0f7d2e32_jpmy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "workshop_workshop_MomFactoryName",
            "fullPath": "workshop.workshop_MomFactoryName",
            "isExpression": false,
            "value": "workshop_workshop_MomFactoryName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momFactoryName",
          "uri": "DGMOMGLHQYJCYQPZ.workshop_workshop_MomFactoryName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'workshop.workshop','momFactoryCode':'workshop.workshop_MomFactoryCode','momFactoryName':'workshop.workshop_MomFactoryName'}",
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
        "resourceId": "testingInstrumName_fe4e0908_o5u3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "testingInstrumName_fe4e0908_o5u3",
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
          "path": "testingInstrumName",
          "fullPath": "TestingInstrumName",
          "isExpression": false,
          "value": "testingInstrumName"
        },
        "dataField": "testingInstrumName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仪器名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "testingInstrumName_fe4e0908_8amy",
          "defaultI18nValue": "仪器名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "testingInstrumName_fe4e0908_8amy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "testingInstrumName",
            "fullPath": "TestingInstrumName",
            "isExpression": false,
            "value": "testingInstrumName"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "testingInstrumType_bb181d07_g5ni",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "testingInstrumType_bb181d07_g5ni",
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
          "path": "testingInstrumType",
          "fullPath": "TestingInstrumType",
          "isExpression": false,
          "value": "testingInstrumType"
        },
        "dataField": "testingInstrumType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仪器型号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "testingInstrumType_bb181d07_61lt",
          "defaultI18nValue": "仪器型号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "testingInstrumType_bb181d07_61lt",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "testingInstrumType",
            "fullPath": "TestingInstrumType",
            "isExpression": false,
            "value": "testingInstrumType"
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
        "resourceId": "testingInstrumCode_7544312a_1fuk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "testingInstrumCode_7544312a_1fuk",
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
          "path": "testingInstrumCode",
          "fullPath": "TestingInstrumCode",
          "isExpression": false,
          "value": "testingInstrumCode"
        },
        "dataField": "testingInstrumCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仪器编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "testingInstrumCode_7544312a_01vg",
          "defaultI18nValue": "仪器编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "testingInstrumCode_7544312a_01vg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "testingInstrumCode",
            "fullPath": "TestingInstrumCode",
            "isExpression": false,
            "value": "testingInstrumCode"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "detectionType_6dc6a4ef_hdqf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "detectionType_6dc6a4ef_hdqf",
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
          "path": "detectionType",
          "fullPath": "DetectionType",
          "isExpression": false,
          "value": "detectionType"
        },
        "dataField": "detectionType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "检测类型",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "detectionType_6dc6a4ef_fh7q",
          "defaultI18nValue": "检测类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "detectionType_6dc6a4ef_fh7q",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "detectionType",
            "isExpression": false,
            "value": "detectionType"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "硬度",
              "value": "0"
            },
            {
              "name": "壁厚",
              "value": "1"
            },
            {
              "value": "2",
              "name": "水压"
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
            "name": "硬度",
            "value": "0"
          },
          {
            "name": "壁厚",
            "value": "1"
          },
          {
            "value": "2",
            "name": "水压"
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
        "resourceId": "momHardCompe_9aa298dd_ceu6",
        "visible": {
          "useQuote": true,
          "type": "Expression",
          "isExpression": true,
          "value": "this.viewModel.expressionResult['9aa298dd-a70a-4a97-8cf2-3fb32b5c1834_visible']"
        },
        "id": "momHardCompe_9aa298dd_ceu6",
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
          "path": "momHardCompe",
          "fullPath": "MomHardCompe",
          "isExpression": false,
          "value": "momHardCompe"
        },
        "dataField": "momHardCompe",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否硬度补偿",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momHardCompe_9aa298dd_m3n4",
          "defaultI18nValue": "是否硬度补偿",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momHardCompe_9aa298dd_m3n4",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momHardCompe",
            "fullPath": "MomHardCompe",
            "isExpression": false,
            "value": "momHardCompe"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "否",
              "value": "0"
            },
            {
              "name": "是",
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
            "name": "否",
            "value": "0"
          },
          {
            "name": "是",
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
        "resourceId": "momSerialNumber_b3f659a0_f76k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSerialNumber_b3f659a0_f76k",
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
          "path": "momSerialNumber",
          "fullPath": "MomSerialNumber",
          "isExpression": false,
          "value": "momSerialNumber"
        },
        "dataField": "momSerialNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "顺序号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momSerialNumber_b3f659a0_32jt",
          "defaultI18nValue": "顺序号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSerialNumber_b3f659a0_32jt",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSerialNumber",
            "fullPath": "MomSerialNumber",
            "isExpression": false,
            "value": "momSerialNumber"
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
        "resourceId": "lastDetectionTime_36f981f7_szrr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "lastDetectionTime_36f981f7_szrr",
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
          "path": "lastDetectionTime",
          "fullPath": "LastDetectionTime",
          "isExpression": false,
          "value": "lastDetectionTime"
        },
        "dataField": "lastDetectionTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "上次检定时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "上次检定时间",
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
          "resourceId": "lastDetectionTime_36f981f7_njbi",
          "defaultI18nValue": "上次检定时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "lastDetectionTime_36f981f7_njbi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "lastDetectionTime",
            "isExpression": false,
            "value": "lastDetectionTime"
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
          "dateFormat": "yyyy-MM-dd"
        }
      },
      {
        "type": "GridField",
        "resourceId": "validityPeriod_101e822f_8p6b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "validityPeriod_101e822f_8p6b",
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
          "path": "validityPeriod",
          "fullPath": "ValidityPeriod",
          "isExpression": false,
          "value": "validityPeriod"
        },
        "dataField": "validityPeriod",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "有效期",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "有效期",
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
          "resourceId": "validityPeriod_101e822f_7ihr",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "validityPeriod_101e822f_7ihr",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "validityPeriod",
            "isExpression": false,
            "value": "validityPeriod"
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
          "dateFormat": "yyyy-MM-dd"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_CreatedBy_d0c78e88_962s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_d0c78e88_962s",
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
          "resourceId": "momCreateEdit_CreatedBy_d0c78e88_1335",
          "defaultI18nValue": "创建人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_CreatedBy_d0c78e88_1335",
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
        "resourceId": "momCreateEdit_CreatedOn_d0c78e88_849f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_d0c78e88_849f",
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
          "resourceId": "momCreateEdit_CreatedOn_d0c78e88_ym44",
          "defaultI18nValue": "创建时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_CreatedOn_d0c78e88_ym44",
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
        "resourceId": "momCreateEdit_LastChangedBy_d0c78e88_5mwa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_d0c78e88_5mwa",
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
          "resourceId": "momCreateEdit_LastChangedBy_d0c78e88_u2oo",
          "defaultI18nValue": "最后修改人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedBy_d0c78e88_u2oo",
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
        "resourceId": "momCreateEdit_LastChangedOn_d0c78e88_htgr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_d0c78e88_htgr",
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
          "resourceId": "momCreateEdit_LastChangedOn_d0c78e88_2qep",
          "defaultI18nValue": "最后修改时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedOn_d0c78e88_2qep",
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
      },
      {
        "type": "GridField",
        "resourceId": "momBPZJ_dd22dd8e_d0cv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBPZJ_dd22dd8e_d0cv",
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
          "path": "momBPZJ",
          "fullPath": "MomBPZJ",
          "isExpression": false,
          "value": "momBPZJ"
        },
        "dataField": "momBPZJ",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "表盘直径",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momBPZJ_dd22dd8e_hqgb",
          "defaultI18nValue": "表盘直径",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBPZJ_dd22dd8e_hqgb",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBPZJ",
            "fullPath": "MomBPZJ",
            "isExpression": false,
            "value": "momBPZJ"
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
        "resourceId": "momBPJD_0226634e_hqyk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBPJD_0226634e_hqyk",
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
          "path": "momBPJD",
          "fullPath": "MomBPJD",
          "isExpression": false,
          "value": "momBPJD"
        },
        "dataField": "momBPJD",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "表盘精度",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momBPJD_0226634e_b48x",
          "defaultI18nValue": "表盘精度",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBPJD_0226634e_b48x",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBPJD",
            "fullPath": "MomBPJD",
            "isExpression": false,
            "value": "momBPJD"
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
        "resourceId": "momYBLC_0d212f62_fgix",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momYBLC_0d212f62_fgix",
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
          "path": "momYBLC",
          "fullPath": "MomYBLC",
          "isExpression": false,
          "value": "momYBLC"
        },
        "dataField": "momYBLC",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仪表量程",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momYBLC_0d212f62_ywnv",
          "defaultI18nValue": "仪表量程",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momYBLC_0d212f62_ywnv",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momYBLC",
            "fullPath": "MomYBLC",
            "isExpression": false,
            "value": "momYBLC"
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
        "resourceId": "momYDJLX_d4cbade1_kpcl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momYDJLX_d4cbade1_kpcl",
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
          "path": "momYDJLX",
          "fullPath": "MomYDJLX",
          "isExpression": false,
          "value": "momYDJLX"
        },
        "dataField": "momYDJLX",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "硬度计类型",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momYDJLX_d4cbade1_8jj0",
          "defaultI18nValue": "硬度计类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momYDJLX_d4cbade1_8jj0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momYDJLX",
            "fullPath": "MomYDJLX",
            "isExpression": false,
            "value": "momYDJLX"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "里式",
              "value": "0"
            },
            {
              "name": "布式",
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
            "name": "里式",
            "value": "0"
          },
          {
            "name": "布式",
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