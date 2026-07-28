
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
        "resourceId": "processesName_67897410_67kl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processesName_67897410_67kl",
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
          "path": "processesName",
          "fullPath": "ProcessesName",
          "isExpression": false,
          "value": "processesName"
        },
        "dataField": "processesName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "大工序名称",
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
        "resourceId": "workshop_Workshop_MomFactoryName_8078e759_9s9n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "workshop_Workshop_MomFactoryName_8078e759_9s9n",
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
          "path": "workshop_Workshop_MomFactoryName",
          "fullPath": "Workshop.Workshop_MomFactoryName",
          "isExpression": false,
          "value": "workshop_Workshop_MomFactoryName"
        },
        "dataField": "workshop.workshop_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工厂名称",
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
        "resourceId": "momIsProBalance_d4a2ad40_ye8a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsProBalance_d4a2ad40_ye8a",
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
          "path": "momIsProBalance",
          "fullPath": "MomIsProBalance",
          "isExpression": false,
          "value": "momIsProBalance"
        },
        "dataField": "momIsProBalance",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否工序平衡",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "否",
            "value": "0"
          },
          {
            "disabled": false,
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
      }
    ],
    "multiSelect": true,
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
            loadCommandName: 'Filter1',
            loadCommandFrameId: 'root-component'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}