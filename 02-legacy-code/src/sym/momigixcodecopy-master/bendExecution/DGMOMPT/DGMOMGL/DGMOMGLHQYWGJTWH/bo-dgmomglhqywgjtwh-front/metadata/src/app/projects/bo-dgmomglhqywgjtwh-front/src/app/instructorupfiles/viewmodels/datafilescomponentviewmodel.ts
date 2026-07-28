
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DatafilesComponentViewmodel extends ViewModel {
    public bindingPath = '/datafiless';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_datafilesColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_datafiles": {
    "type": "DataGrid",
    "resourceId": "dataGrid_datafiles",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_datafiles",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "filesUP_AttachmentId_745d7292_v3h6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "filesUP_AttachmentId_745d7292_v3h6",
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
          "path": "filesUP_AttachmentId",
          "fullPath": "FilesUP.AttachmentId",
          "isExpression": false,
          "value": "filesUP_AttachmentId"
        },
        "dataField": "filesUP.attachmentId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "附件Id",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "filesUP_AttachmentId_745d7292_q8dm",
          "defaultI18nValue": "附件Id",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "filesUP_AttachmentId_745d7292_q8dm",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "filesUP_AttachmentId",
            "isExpression": false,
            "value": "filesUP_AttachmentId"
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
        "resourceId": "filesUP_FileName_745d7292_lz45",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "filesUP_FileName_745d7292_lz45",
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
          "path": "filesUP_FileName",
          "fullPath": "FilesUP.FileName",
          "isExpression": false,
          "value": "filesUP_FileName"
        },
        "dataField": "filesUP.fileName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "附件名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "filesUP_FileName_745d7292_rseb",
          "defaultI18nValue": "附件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "filesUP_FileName_745d7292_rseb",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "filesUP_FileName",
            "isExpression": false,
            "value": "filesUP_FileName"
          },
          "disable": false,
          "maxLength": 128,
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
        "resourceId": "filesUP_FileSize_745d7292_azj3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "filesUP_FileSize_745d7292_azj3",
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
          "path": "filesUP_FileSize",
          "fullPath": "FilesUP.FileSize",
          "isExpression": false,
          "value": "filesUP_FileSize"
        },
        "dataField": "filesUP.fileSize",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "附件大小",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "filesUP_FileSize_745d7292_c369",
          "defaultI18nValue": "附件大小",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "filesUP_FileSize_745d7292_c369",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "filesUP_FileSize",
            "isExpression": false,
            "value": "filesUP_FileSize"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 8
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
          "type": "number",
          "precision": 8,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "filesUP_FileCreateTime_745d7292_7r8c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "filesUP_FileCreateTime_745d7292_7r8c",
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
          "path": "filesUP_FileCreateTime",
          "fullPath": "FilesUP.FileCreateTime",
          "isExpression": false,
          "value": "filesUP_FileCreateTime"
        },
        "dataField": "filesUP.fileCreateTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "附件上传时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "附件上传时间",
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
          "holdPlace": false,
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "filesUP_FileCreateTime_745d7292_q6aw",
          "defaultI18nValue": "附件上传时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "filesUP_FileCreateTime_745d7292_q6aw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "filesUP_FileCreateTime",
            "isExpression": false,
            "value": "filesUP_FileCreateTime"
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
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'datafilesAddItem1',
        params: {
        }
    })
    public datafilesAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datafilesRemoveItem1',
        params: {
            id: '{DATA~/#{datafiles-component}/datafiless/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public datafilesRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{datafiles-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}