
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
        "resourceId": "momTaskCode_50162d97_8211",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTaskCode_50162d97_8211",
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
          "path": "momTaskCode",
          "fullPath": "MomTaskCode",
          "isExpression": false,
          "value": "momTaskCode"
        },
        "dataField": "momTaskCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "任务编号",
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
        "resourceId": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_d9798571_8wbt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_d9798571_8wbt",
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
          "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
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
        "resourceId": "momWareHouseId_MomWareHouseId_MomWarehouseName_caba66a1_wy6e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWareHouseId_MomWareHouseId_MomWarehouseName_caba66a1_wy6e",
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
          "path": "momWareHouseId_MomWareHouseId_MomWarehouseName",
          "fullPath": "MomWareHouseId.MomWareHouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momWareHouseId_MomWareHouseId_MomWarehouseName"
        },
        "dataField": "momWareHouseId.momWareHouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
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
        "resourceId": "momInventoryState_1dcc5060_a3a9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryState_1dcc5060_a3a9",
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
          "path": "momInventoryState",
          "fullPath": "MomInventoryState",
          "isExpression": false,
          "value": "momInventoryState"
        },
        "dataField": "momInventoryState",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "盘点状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "未盘点",
            "value": "0"
          },
          {
            "name": "盘点中",
            "value": "1"
          },
          {
            "name": "已完成",
            "value": "2"
          },
          {
            "name": "提交待审核",
            "value": "3"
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
        "resourceId": "momWareProcess_8c3f8004_q5u6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWareProcess_8c3f8004_q5u6",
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
          "path": "momWareProcess",
          "fullPath": "MomWareProcess",
          "isExpression": false,
          "value": "momWareProcess"
        },
        "dataField": "momWareProcess",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "盘点进度",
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
        "resourceId": "version_bca1a93a_rju6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "version_bca1a93a_rju6",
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
          "path": "version",
          "fullPath": "Version",
          "isExpression": false,
          "value": "version"
        },
        "dataField": "version",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDesignatedPeopleName_45e5a717_x9th",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDesignatedPeopleName_45e5a717_x9th",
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
          "path": "momDesignatedPeopleName",
          "fullPath": "MomDesignatedPeopleName",
          "isExpression": false,
          "value": "momDesignatedPeopleName"
        },
        "dataField": "momDesignatedPeopleName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "指定人员名称",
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
    "multiSelect": false,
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
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridOpenDialog1',
        params: {
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_9279',
            params: '{"id":"{DATA~/#{data-grid-component}/id}","action":"LoadAndEdit1","mainId":"{DATA~/#{data-grid-component}/id}","pandianstate":"{DATA~/#{data-grid-component}/momInventoryState}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridOpenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridTableopen1',
        params: {
            val: '{DATA~/#{data-grid-component}/momWareProcess}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public datagridTableopen1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridEndinventory1',
        params: {
            mainId: '{DATA~/#{data-grid-component}/id}',
            momInventoryState: '{DATA~/#{data-grid-component}/momInventoryState}'
        },
        paramDescriptions: {
            mainId: { type: 'any' },
            momInventoryState: { type: 'any' }
        }
    })
    public datagridEndinventory1(commandParam?: any): Observable<any> { return; }

}