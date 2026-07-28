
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
        "resourceId": "momWorkShopId_MomWorkShopId_MomFactoryName_dff1b308_8c3u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkShopId_MomWorkShopId_MomFactoryName_dff1b308_8c3u",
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
          "path": "momWorkShopId_MomWorkShopId_MomFactoryName",
          "fullPath": "MomWorkShopId.MomWorkShopId_MomFactoryName",
          "isExpression": false,
          "value": "momWorkShopId_MomWorkShopId_MomFactoryName"
        },
        "dataField": "momWorkShopId.momWorkShopId_MomFactoryName",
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
        "resourceId": "momPartType_MomPartType_MomPartType_60f65778_bskc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartType_MomPartType_MomPartType_60f65778_bskc",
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
          "path": "momPartType_MomPartType_MomPartType",
          "fullPath": "MomPartType.MomPartType_MomPartType",
          "isExpression": false,
          "value": "momPartType_MomPartType_MomPartType"
        },
        "dataField": "momPartType.momPartType_MomPartType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件类型",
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
        "resourceId": "momStartProcess_MomStartProcess_MomProcessName_75a08f56_lxa6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momStartProcess_MomStartProcess_MomProcessName_75a08f56_lxa6",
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
          "path": "momStartProcess_MomStartProcess_MomProcessName",
          "fullPath": "MomStartProcess.MomStartProcess_MomProcessName",
          "isExpression": false,
          "value": "momStartProcess_MomStartProcess_MomProcessName"
        },
        "dataField": "momStartProcess.momStartProcess_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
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
        "resourceId": "momEndProcess_MomEndProcess_MomProcessName_70b12c8f_4z61",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEndProcess_MomEndProcess_MomProcessName_70b12c8f_4z61",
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
          "path": "momEndProcess_MomEndProcess_MomProcessName",
          "fullPath": "MomEndProcess.MomEndProcess_MomProcessName",
          "isExpression": false,
          "value": "momEndProcess_MomEndProcess_MomProcessName"
        },
        "dataField": "momEndProcess.momEndProcess_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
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
        "resourceId": "momProcessName_0c6445fc_l5fi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessName_0c6445fc_l5fi",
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
          "path": "momProcessName",
          "fullPath": "MomProcessName",
          "isExpression": false,
          "value": "momProcessName"
        },
        "dataField": "momProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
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
        "resourceId": "momProductTime_fbef5d6d_vyxv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductTime_fbef5d6d_vyxv",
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
          "path": "momProductTime",
          "fullPath": "MomProductTime",
          "isExpression": false,
          "value": "momProductTime"
        },
        "dataField": "momProductTime",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "生产时间",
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
        "resourceId": "momCreateEdit_CreatedBy_62f5b757_trtp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_62f5b757_trtp",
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
        "resourceId": "momCreateEdit_CreatedOn_62f5b757_jlrp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_62f5b757_jlrp",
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
        "resourceId": "momCreateEdit_LastChangedBy_62f5b757_st38",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_62f5b757_st38",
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
        "resourceId": "momCreateEdit_LastChangedOn_62f5b757_2j61",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_62f5b757_2j61",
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