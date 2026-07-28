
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
        "resourceId": "momTaskNumber_76a25e9e_9zxf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTaskNumber_76a25e9e_9zxf",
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
          "path": "momTaskNumber",
          "fullPath": "MomTaskNumber",
          "isExpression": false,
          "value": "momTaskNumber"
        },
        "dataField": "momTaskNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "任务编号",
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
        "resourceId": "momGenerationMethod_83eefe74_0vcb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGenerationMethod_83eefe74_0vcb",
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
          "path": "momGenerationMethod",
          "fullPath": "MomGenerationMethod",
          "isExpression": false,
          "value": "momGenerationMethod"
        },
        "dataField": "momGenerationMethod",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "生成方式",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "手动生成",
            "value": "0"
          },
          {
            "name": "自动生成",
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
      },
      {
        "type": "GridField",
        "resourceId": "momEmployeeld_MomEmployeeld_Name_8dbdb7d3_vu1n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeld_MomEmployeeld_Name_8dbdb7d3_vu1n",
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
          "path": "momEmployeeld_MomEmployeeld_Name",
          "fullPath": "MomEmployeeld.MomEmployeeld_Name",
          "isExpression": false,
          "value": "momEmployeeld_MomEmployeeld_Name"
        },
        "dataField": "momEmployeeld.momEmployeeld_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "操作人员",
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
        "resourceId": "momWarehouseId_MomWarehouseId_MomWarehouseName_d6dc4e65_75nl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouseId_MomWarehouseId_MomWarehouseName_d6dc4e65_75nl",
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
          "path": "momWarehouseId_MomWarehouseId_MomWarehouseName",
          "fullPath": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momWarehouseId_MomWarehouseId_MomWarehouseName"
        },
        "dataField": "momWarehouseId.momWarehouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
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
        "resourceId": "momClassesId_MomClassesId_MomClassesName_b5fbac44_7qvm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momClassesId_MomClassesId_MomClassesName_b5fbac44_7qvm",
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
          "path": "momClassesId_MomClassesId_MomClassesName",
          "fullPath": "MomClassesId.MomClassesId_MomClassesName",
          "isExpression": false,
          "value": "momClassesId_MomClassesId_MomClassesName"
        },
        "dataField": "momClassesId.momClassesId_MomClassesName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班次名称",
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
        "resourceId": "momTaskTime_7f58b938_v7or",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTaskTime_7f58b938_v7or",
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
          "path": "momTaskTime",
          "fullPath": "MomTaskTime",
          "isExpression": false,
          "value": "momTaskTime"
        },
        "dataField": "momTaskTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "任务时间",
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
        "resourceId": "momExecutionStatus_20a35133_p7ej",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momExecutionStatus_20a35133_p7ej",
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
          "path": "momExecutionStatus",
          "fullPath": "MomExecutionStatus",
          "isExpression": false,
          "value": "momExecutionStatus"
        },
        "dataField": "momExecutionStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "执行状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未开始",
            "value": "0"
          },
          {
            "name": "执行中",
            "value": "1"
          },
          {
            "name": "已完成",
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
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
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