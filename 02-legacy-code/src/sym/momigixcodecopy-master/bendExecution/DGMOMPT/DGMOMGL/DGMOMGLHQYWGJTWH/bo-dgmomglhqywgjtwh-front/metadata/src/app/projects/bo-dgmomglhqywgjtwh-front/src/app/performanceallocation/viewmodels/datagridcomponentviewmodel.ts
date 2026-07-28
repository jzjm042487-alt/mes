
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
        "resourceId": "externalDiameter_fa5a8fb4_7klp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "externalDiameter_fa5a8fb4_7klp",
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
          "path": "externalDiameter",
          "fullPath": "ExternalDiameter",
          "isExpression": false,
          "value": "externalDiameter"
        },
        "dataField": "externalDiameter",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "外径",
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
        "resourceId": "wallThickness_030df97c_8cwt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "wallThickness_030df97c_8cwt",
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
          "path": "wallThickness",
          "fullPath": "WallThickness",
          "isExpression": false,
          "value": "wallThickness"
        },
        "dataField": "wallThickness",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "壁厚",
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
        "resourceId": "specifications_7482e385_cmjd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "specifications_7482e385_cmjd",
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
          "path": "specifications",
          "fullPath": "Specifications",
          "isExpression": false,
          "value": "specifications"
        },
        "dataField": "specifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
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
        "resourceId": "processCorrelation_ProcessCorrelation_MomProcessName_3873f982_ddfp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processCorrelation_ProcessCorrelation_MomProcessName_3873f982_ddfp",
        "size": {
          "width": 160
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "processCorrelation_ProcessCorrelation_MomProcessName",
          "fullPath": "ProcessCorrelation.ProcessCorrelation_MomProcessName",
          "isExpression": false,
          "value": "processCorrelation_ProcessCorrelation_MomProcessName"
        },
        "dataField": "processCorrelation.processCorrelation_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "大工序(工序关联)",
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
        "resourceId": "standardProcess_StandardProcess_MomProcessName_8c79f897_18os",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "standardProcess_StandardProcess_MomProcessName_8c79f897_18os",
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
          "path": "standardProcess_StandardProcess_MomProcessName",
          "fullPath": "StandardProcess.StandardProcess_MomProcessName",
          "isExpression": false,
          "value": "standardProcess_StandardProcess_MomProcessName"
        },
        "dataField": "standardProcess.standardProcess_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "标准工序",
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
        "resourceId": "coefficient1_6fa49272_cal7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "coefficient1_6fa49272_cal7",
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
          "path": "coefficient1",
          "fullPath": "Coefficient1",
          "isExpression": false,
          "value": "coefficient1"
        },
        "dataField": "coefficient1",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "系数1",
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
        "resourceId": "coefficient2_71e7954f_xm7h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "coefficient2_71e7954f_xm7h",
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
          "path": "coefficient2",
          "fullPath": "Coefficient2",
          "isExpression": false,
          "value": "coefficient2"
        },
        "dataField": "coefficient2",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "系数2",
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
        "resourceId": "momLength_1bf828ec_v6jj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLength_1bf828ec_v6jj",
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
          "path": "momLength",
          "fullPath": "MomLength",
          "isExpression": false,
          "value": "momLength"
        },
        "dataField": "momLength",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "长度",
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
        "resourceId": "momWidth_cfe35711_31et",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWidth_cfe35711_31et",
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
          "path": "momWidth",
          "fullPath": "MomWidth",
          "isExpression": false,
          "value": "momWidth"
        },
        "dataField": "momWidth",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "宽度",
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
        "resourceId": "momHeight_fd507a19_z0fe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHeight_fd507a19_z0fe",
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
          "path": "momHeight",
          "fullPath": "MomHeight",
          "isExpression": false,
          "value": "momHeight"
        },
        "dataField": "momHeight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "高度",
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
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}