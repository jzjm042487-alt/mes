
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class LeftDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public left_data_gridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "left-data-grid": {
    "type": "DataGrid",
    "resourceId": "left-data-grid",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "left-data-grid",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "instructorCode_b3c5e512_wwk2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "instructorCode_b3c5e512_wwk2",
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
          "path": "instructorCode",
          "fullPath": "InstructorCode",
          "isExpression": false,
          "value": "instructorCode"
        },
        "dataField": "instructorCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "指导书编号",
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
        "resourceId": "instructorName_335f7481_hsln",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "instructorName_335f7481_hsln",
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
          "path": "instructorName",
          "fullPath": "InstructorName",
          "isExpression": false,
          "value": "instructorName"
        },
        "dataField": "instructorName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "指导书名称",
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
        "resourceId": "instructorType_6bff37d1_afeo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "instructorType_6bff37d1_afeo",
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
          "path": "instructorType",
          "fullPath": "InstructorType",
          "isExpression": false,
          "value": "instructorType"
        },
        "dataField": "instructorType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "指导书类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "指导书",
            "value": "0"
          },
          {
            "name": "示意图",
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
        "resourceId": "flawDetection_FlawDetection_MomTsMethod_4abc8445_aq7s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "flawDetection_FlawDetection_MomTsMethod_4abc8445_aq7s",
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
          "path": "flawDetection_FlawDetection_MomTsMethod",
          "fullPath": "FlawDetection.FlawDetection_MomTsMethod",
          "isExpression": false,
          "value": "flawDetection_FlawDetection_MomTsMethod"
        },
        "dataField": "flawDetection.flawDetection_MomTsMethod",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "探伤方式",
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
        "resourceId": "createInfo_CreatedBy_f539df88_jlpv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "createInfo_CreatedBy_f539df88_jlpv",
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
          "path": "createInfo_CreatedBy",
          "fullPath": "CreateInfo.CreatedBy",
          "isExpression": false,
          "value": "createInfo_CreatedBy"
        },
        "dataField": "createInfo.createdBy",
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
        "resourceId": "createInfo_CreatedOn_f539df88_xnj4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "createInfo_CreatedOn_f539df88_xnj4",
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
          "path": "createInfo_CreatedOn",
          "fullPath": "CreateInfo.CreatedOn",
          "isExpression": false,
          "value": "createInfo_CreatedOn"
        },
        "dataField": "createInfo.createdOn",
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
        "resourceId": "createInfo_LastChangedBy_f539df88_b1ii",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "createInfo_LastChangedBy_f539df88_b1ii",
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
          "path": "createInfo_LastChangedBy",
          "fullPath": "CreateInfo.LastChangedBy",
          "isExpression": false,
          "value": "createInfo_LastChangedBy"
        },
        "dataField": "createInfo.lastChangedBy",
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
        "resourceId": "createInfo_LastChangedOn_f539df88_zejm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "createInfo_LastChangedOn_f539df88_zejm",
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
          "path": "createInfo_LastChangedOn",
          "fullPath": "CreateInfo.LastChangedOn",
          "isExpression": false,
          "value": "createInfo_LastChangedOn"
        },
        "dataField": "createInfo.lastChangedOn",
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
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'LoadNavList1',
        params: {
        }
    })
    public LoadNavList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadSubList1',
        params: {
            fid: '{DATA~/#{left-data-grid-component}/id}',
            frameId: '#{right-data-grid-component}'
        },
        paramDescriptions: {
            fid: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public LoadSubList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangePage1',
        params: {
            loadCommandName: 'LoadNavList1',
            loadCommandFrameId: '#{left-data-grid-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelFilter1',
        params: {
            commandName: 'rootviewmodelFilter1',
            frameId: '#{root-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelFilter1(commandParam?: any): Observable<any> { return; }

}