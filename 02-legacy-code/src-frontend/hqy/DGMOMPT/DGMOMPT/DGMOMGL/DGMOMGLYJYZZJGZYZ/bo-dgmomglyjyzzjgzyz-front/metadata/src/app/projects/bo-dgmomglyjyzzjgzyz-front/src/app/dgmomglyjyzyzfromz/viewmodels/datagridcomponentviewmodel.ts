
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
        "resourceId": "momJobGroupCode_bb9719c3_hk2m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobGroupCode_bb9719c3_hk2m",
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
          "path": "momJobGroupCode",
          "fullPath": "MomJobGroupCode",
          "isExpression": false,
          "value": "momJobGroupCode"
        },
        "dataField": "momJobGroupCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "作业组编码",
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
        "resourceId": "momJobGroupName_c1ac771c_ld9i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobGroupName_c1ac771c_ld9i",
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
          "path": "momJobGroupName",
          "fullPath": "MomJobGroupName",
          "isExpression": false,
          "value": "momJobGroupName"
        },
        "dataField": "momJobGroupName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "作业组名称",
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
        "resourceId": "momFactoryName_MomFactoryName_MomFactoryName_f11f45eb_bk23",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momFactoryName_MomFactoryName_MomFactoryName_f11f45eb_bk23",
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
          "path": "momFactoryName_MomFactoryName_MomFactoryName",
          "fullPath": "MomFactoryName.MomFactoryName_MomFactoryName",
          "isExpression": false,
          "value": "momFactoryName_MomFactoryName_MomFactoryName"
        },
        "dataField": "momFactoryName.momFactoryName_MomFactoryName",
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
        "resourceId": "momCreateEdit_CreatedBy_be4eb777_s430",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_be4eb777_s430",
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
          "path": "momCreateEdit_CreatedBy",
          "fullPath": "MomCreateEdit.CreatedBy",
          "isExpression": false,
          "value": "momCreateEdit_CreatedBy"
        },
        "dataField": "momCreateEdit.createdBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "创建人",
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
        "resourceId": "momCreateEdit_CreatedOn_be4eb777_p061",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_be4eb777_p061",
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
          "path": "momCreateEdit_CreatedOn",
          "fullPath": "MomCreateEdit.CreatedOn",
          "isExpression": false,
          "value": "momCreateEdit_CreatedOn"
        },
        "dataField": "momCreateEdit.createdOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "创建时间",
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
        "resourceId": "momCreateEdit_LastChangedBy_be4eb777_w7zd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_be4eb777_w7zd",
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
          "path": "momCreateEdit_LastChangedBy",
          "fullPath": "MomCreateEdit.LastChangedBy",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedBy"
        },
        "dataField": "momCreateEdit.lastChangedBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "最后修改人",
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
        "resourceId": "momCreateEdit_LastChangedOn_be4eb777_wcrn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_be4eb777_wcrn",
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
          "path": "momCreateEdit_LastChangedOn",
          "fullPath": "MomCreateEdit.LastChangedOn",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedOn"
        },
        "dataField": "momCreateEdit.lastChangedOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "最后修改时间",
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