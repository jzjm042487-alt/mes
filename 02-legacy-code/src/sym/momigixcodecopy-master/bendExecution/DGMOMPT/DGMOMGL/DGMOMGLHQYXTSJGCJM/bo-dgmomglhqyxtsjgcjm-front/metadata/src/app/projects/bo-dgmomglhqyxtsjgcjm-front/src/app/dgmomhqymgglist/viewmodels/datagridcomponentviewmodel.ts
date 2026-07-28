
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
        "resourceId": "momTemplateName_8c0b78a4_6wlm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTemplateName_8c0b78a4_6wlm",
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
          "path": "momTemplateName",
          "fullPath": "MomTemplateName",
          "isExpression": false,
          "value": "momTemplateName"
        },
        "dataField": "momTemplateName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momTemplateName_8c0b78a4_3wsd",
          "defaultI18nValue": "名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momTemplateName_8c0b78a4_3wsd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momTemplateName",
            "isExpression": false,
            "value": "momTemplateName"
          },
          "disable": false,
          "maxLength": 360,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDrawingNumber_7683fc3d_6z1i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDrawingNumber_7683fc3d_6z1i",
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
          "path": "momDrawingNumber",
          "fullPath": "MomDrawingNumber",
          "isExpression": false,
          "value": "momDrawingNumber"
        },
        "dataField": "momDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momDrawingNumber_7683fc3d_tpzn",
          "defaultI18nValue": "图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDrawingNumber_7683fc3d_tpzn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDrawingNumber",
            "isExpression": false,
            "value": "momDrawingNumber"
          },
          "disable": false,
          "maxLength": 360,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momContent_86d17110_z76b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momContent_86d17110_z76b",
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
          "path": "momContent",
          "fullPath": "MomContent",
          "isExpression": false,
          "value": "momContent"
        },
        "dataField": "momContent",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "内容说明",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momContent_86d17110_oyfj",
          "defaultI18nValue": "内容说明",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momContent_86d17110_oyfj",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momContent",
            "isExpression": false,
            "value": "momContent"
          },
          "disable": false,
          "maxLength": 3600,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDateInclusion_faddfbd6_cri3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDateInclusion_faddfbd6_cri3",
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
          "path": "momDateInclusion",
          "fullPath": "MomDateInclusion",
          "isExpression": false,
          "value": "momDateInclusion"
        },
        "dataField": "momDateInclusion",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "收录日期",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "收录日期",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd",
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
          "resourceId": "momDateInclusion_faddfbd6_5lxw",
          "defaultI18nValue": "收录日期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDateInclusion_faddfbd6_5lxw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDateInclusion",
            "isExpression": false,
            "value": "momDateInclusion"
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
        "resourceId": "momCombinedEquipment_250c8845_piq7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCombinedEquipment_250c8845_piq7",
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
          "path": "momCombinedEquipment",
          "fullPath": "MomCombinedEquipment",
          "isExpression": false,
          "value": "momCombinedEquipment"
        },
        "dataField": "momCombinedEquipment",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "联用设备",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momCombinedEquipment_250c8845_l91h",
          "defaultI18nValue": "联用设备",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCombinedEquipment_250c8845_l91h",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCombinedEquipment",
            "isExpression": false,
            "value": "momCombinedEquipment"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "长管一线",
              "value": "0"
            },
            {
              "name": "长管二线",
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
            "name": "长管一线",
            "value": "0"
          },
          {
            "name": "长管二线",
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