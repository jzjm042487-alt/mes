
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Externalcontainer4890aboutuserslistDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "externalcontainer_4890_aboutuserslist_dataGrid",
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
        "resourceId": "externalcontainer_4890_aboutuserslist_momEmployeeID_MomEmployeeID_Name_4b068195_ean5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeID_MomEmployeeID_Name_4b068195_ean5",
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
          "path": "momEmployeeID_MomEmployeeID_Name",
          "fullPath": "MomEmployeeID.MomEmployeeID_Name",
          "isExpression": false,
          "value": "momEmployeeID_MomEmployeeID_Name"
        },
        "dataField": "momEmployeeID.momEmployeeID_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "用户名称",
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
        "resourceId": "externalcontainer_4890_aboutuserslist_momEmployeeID_MomEmployeeID_Code_5367c6de_q9vs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeID_MomEmployeeID_Code_5367c6de_q9vs",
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
          "path": "momEmployeeID_MomEmployeeID_Code",
          "fullPath": "MomEmployeeID.MomEmployeeID_Code",
          "isExpression": false,
          "value": "momEmployeeID_MomEmployeeID_Code"
        },
        "dataField": "momEmployeeID.momEmployeeID_Code",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "用户编号",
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
        "resourceId": "externalcontainer_4890_aboutuserslist_momIsTeamLeader_1f6a24ae_9yzc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsTeamLeader_1f6a24ae_9yzc",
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
          "path": "momIsTeamLeader",
          "fullPath": "MomIsTeamLeader",
          "isExpression": false,
          "value": "momIsTeamLeader"
        },
        "dataField": "momIsTeamLeader",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否班组长",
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
      },
      {
        "type": "GridField",
        "resourceId": "externalcontainer_4890_aboutuserslist_momIsForman_6699c903_t9gd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsForman_6699c903_t9gd",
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
          "path": "momIsForman",
          "fullPath": "MomIsForman",
          "isExpression": false,
          "value": "momIsForman"
        },
        "dataField": "momIsForman",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否作业长",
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
            loadCommandName: 'Load1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}