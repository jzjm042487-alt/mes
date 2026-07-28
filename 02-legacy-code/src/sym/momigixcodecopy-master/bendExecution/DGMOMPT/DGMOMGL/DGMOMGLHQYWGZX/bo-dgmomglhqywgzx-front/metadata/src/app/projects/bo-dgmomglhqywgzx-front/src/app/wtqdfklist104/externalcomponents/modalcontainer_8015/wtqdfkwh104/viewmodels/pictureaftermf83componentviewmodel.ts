
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel extends ViewModel {
    public bindingPath = '/pictureAfters';
    // farrisDataGrid列集合定义 在对应component中赋值
    public pictureafter_mf83_dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "pictureafter-mf83-dataGrid": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_8015_wtqdfkwh104_pictureafter-mf83-dataGrid",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "pictureafter-mf83-dataGrid",
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8015_wtqdfkwh104_fileInfo_FileName_1e823603_lent",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "fileInfo_FileName_1e823603_lent",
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
          "path": "fileInfo_FileName",
          "fullPath": "FileInfo.FileName",
          "isExpression": false,
          "value": "fileInfo_FileName"
        },
        "dataField": "fileInfo.fileName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "附件名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8015_wtqdfkwh104_fileInfo_FileName_1e823603_sg6m",
          "defaultI18nValue": "附件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "fileInfo_FileName_1e823603_sg6m",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "fileInfo_FileName",
            "fullPath": "FileInfo.FileName",
            "isExpression": false,
            "value": "fileInfo_FileName"
          },
          "disable": false,
          "maxLength": 128,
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
        "resourceId": "modalcontainer_8015_wtqdfkwh104_fileInfo_FileSize_1e823603_wztd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "fileInfo_FileSize_1e823603_wztd",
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
          "path": "fileInfo_FileSize",
          "fullPath": "FileInfo.FileSize",
          "isExpression": false,
          "value": "fileInfo_FileSize"
        },
        "dataField": "fileInfo.fileSize",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "附件大小",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_8015_wtqdfkwh104_fileInfo_FileSize_1e823603_50nv",
          "defaultI18nValue": "附件大小",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "fileInfo_FileSize_1e823603_50nv",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "fileInfo_FileSize",
            "fullPath": "FileInfo.FileSize",
            "isExpression": false,
            "value": "fileInfo_FileSize"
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
        "resourceId": "modalcontainer_8015_wtqdfkwh104_fileInfo_FileCreateTime_1e823603_59bh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "fileInfo_FileCreateTime_1e823603_59bh",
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
          "path": "fileInfo_FileCreateTime",
          "fullPath": "FileInfo.FileCreateTime",
          "isExpression": false,
          "value": "fileInfo_FileCreateTime"
        },
        "dataField": "fileInfo.fileCreateTime",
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
          "resourceId": "modalcontainer_8015_wtqdfkwh104_fileInfo_FileCreateTime_1e823603_s60x",
          "defaultI18nValue": "附件上传时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "fileInfo_FileCreateTime_1e823603_s60x",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "fileInfo_FileCreateTime",
            "fullPath": "FileInfo.FileCreateTime",
            "isExpression": false,
            "value": "fileInfo_FileCreateTime"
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
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      }
    ],
    "multiSelect": true,
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'picturebeforeRemoveItem1',
        params: {
            id: '{DATA~/#{pictureafter-mf83-component}/pictureAfters/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public picturebeforeRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'pictureaftermf83componentviewmodelAddItem1',
        params: {
        }
    })
    public pictureaftermf83componentviewmodelAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootBatchDelete2',
        params: {
            ids: '{UISTATE~/#{pictureafter-mf83-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootBatchDelete2(commandParam?: any): Observable<any> { return; }

}