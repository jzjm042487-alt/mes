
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
        "resourceId": "diagramName_ded3774b_n7uh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "diagramName_ded3774b_n7uh",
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
          "path": "diagramName",
          "fullPath": "DiagramName",
          "isExpression": false,
          "value": "diagramName"
        },
        "dataField": "diagramName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "简图名称",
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
        "resourceId": "momTemplateValue_ffbabcc0_tyr8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTemplateValue_ffbabcc0_tyr8",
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
          "path": "momTemplateValue",
          "fullPath": "MomTemplateValue",
          "isExpression": false,
          "value": "momTemplateValue"
        },
        "dataField": "momTemplateValue",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "模板取值",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "是",
            "value": "1"
          },
          {
            "name": "否",
            "value": "0"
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
        "resourceId": "diagramCode_ade9ac47_6258",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "diagramCode_ade9ac47_6258",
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
          "path": "diagramCode",
          "fullPath": "DiagramCode",
          "isExpression": false,
          "value": "diagramCode"
        },
        "dataField": "diagramCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "简图编号",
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
        "resourceId": "diagramFileimg_a0c966f8_te7m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "diagramFileimg_a0c966f8_te7m",
        "size": {
          "width": 250
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "diagramFileimg",
          "fullPath": "DiagramFileimg",
          "isExpression": false,
          "value": "diagramFileimg"
        },
        "dataField": "diagramFileimg",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "简图图片",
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
        name: 'ChangePage1',
        params: {
            loadCommandName: 'Filter1',
            loadCommandFrameId: 'root-component'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelUploadAndUpdateRow1',
        params: {
            attachmentInfoFieldPath: '/diagramFileUP',
            rootDirId: 'default-root',
            subDirName: '',
            fileType: '',
            id: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            subDirName: { type: 'string' },
            fileType: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public rootviewmodelUploadAndUpdateRow1(commandParam?: any): Observable<any> { return; }

}