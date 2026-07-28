
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomhqybzbgdmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomhqybzbgdmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomhqybzbgdmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_6964_hqyreportwindow_dataGrid_dgmomhqybzbgdmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomhqybzbgdmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_6964_hqyreportwindow_momUserName_a8653d76_0gmf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUserName_a8653d76_0gmf",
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
          "path": "momUserName",
          "fullPath": "MomUserName",
          "isExpression": false,
          "value": "momUserName"
        },
        "dataField": "momUserName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "报工人",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_6964_hqyreportwindow_momUserName_a8653d76_4g6t",
          "defaultI18nValue": "报工人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUserName_a8653d76_4g6t",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momUserName",
            "fullPath": "MomUserName",
            "isExpression": false,
            "value": "momUserName"
          },
          "disable": false,
          "dataSource": {
            "uri": "DGMOMHQYBZBGDMX.momUserName",
            "displayName": "关联人员帮助",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momUserName",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "parentID": "momTeamGroup.momTeamGroup_ID",
            "momEmployeeID.momEmployeeID": "momEmployeeId.momEmployeeId_ID"
          },
          "displayType": "List",
          "enableExtendLoadMethod": true,
          "editable": false,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": true,
          "enableCascade": false
        },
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
        "resourceId": "modalcontainer_6964_hqyreportwindow_momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "id": "momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2",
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
          "path": "momTeamGroup_MomTeamGroup_MomTeamName",
          "fullPath": "MomTeamGroup.MomTeamGroup_MomTeamName",
          "isExpression": false,
          "value": "momTeamGroup_MomTeamGroup_MomTeamName"
        },
        "dataField": "momTeamGroup.momTeamGroup_MomTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组名称",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_6964_hqyreportwindow_momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_b11w",
          "defaultI18nValue": "班组名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_b11w",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momTeamGroup_MomTeamGroup_MomTeamName",
            "fullPath": "MomTeamGroup.MomTeamGroup_MomTeamName",
            "isExpression": false,
            "value": "momTeamGroup_MomTeamGroup_MomTeamName"
          },
          "disable": false,
          "dataSource": {
            "uri": "DGMOMHQYBZBGDMX.momTeamGroup_MomTeamGroup_MomTeamName",
            "displayName": "班组帮助hqy",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momTeamName",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "id": "momTeamGroup.momTeamGroup",
            "momTeamName": "momTeamGroup.momTeamGroup_MomTeamName"
          },
          "displayType": "List",
          "enableExtendLoadMethod": true,
          "editable": false,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": true,
          "enableCascade": false
        },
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
        "resourceId": "modalcontainer_6964_hqyreportwindow_momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "id": "momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v",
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
          "path": "momEmployeeId_MomEmployeeId_Name",
          "fullPath": "MomEmployeeId.MomEmployeeId_Name",
          "isExpression": false,
          "value": "momEmployeeId_MomEmployeeId_Name"
        },
        "dataField": "momEmployeeId.momEmployeeId_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "报工人",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_6964_hqyreportwindow_momEmployeeId_MomEmployeeId_Name_7410f95f_o54c",
          "defaultI18nValue": "报工人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momEmployeeId_MomEmployeeId_Name_7410f95f_o54c",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momEmployeeId_MomEmployeeId_Name",
            "fullPath": "MomEmployeeId.MomEmployeeId_Name",
            "isExpression": false,
            "value": "momEmployeeId_MomEmployeeId_Name"
          },
          "disable": false,
          "dataSource": {
            "uri": "DGMOMHQYBZBGDMX.momEmployeeId_MomEmployeeId_Name",
            "displayName": "系统用户帮助",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "name",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "id": "momEmployeeId.momEmployeeId",
            "name": "momEmployeeId.momEmployeeId_Name"
          },
          "displayType": "List",
          "enableExtendLoadMethod": true,
          "editable": false,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": true,
          "enableCascade": false
        },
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
        "resourceId": "modalcontainer_6964_hqyreportwindow_momCompletedQuantNo_d5c0b292_4h9a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCompletedQuantNo_d5c0b292_4h9a",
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
          "path": "momCompletedQuantNo",
          "fullPath": "MomCompletedQuantNo",
          "isExpression": false,
          "value": "momCompletedQuantNo"
        },
        "dataField": "momCompletedQuantNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "完工数量",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6964_hqyreportwindow_momCompletedQuantNo_d5c0b292_lvyi",
          "defaultI18nValue": "完工数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCompletedQuantNo_d5c0b292_lvyi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCompletedQuantNo",
            "isExpression": false,
            "value": "momCompletedQuantNo"
          },
          "disable": false,
          "maxLength": 36,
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
      }
    ],
    "multiSelect": false,
    "editable": "viewModel.stateMachine['editable']",
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'dgmomhqybzbgdmxAddItem1',
        params: {
        }
    })
    public dgmomhqybzbgdmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomhqybzbgdmxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomhqybzbgdmx-component}/dgmomhqybzbgdmxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomhqybzbgdmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1',
        params: {
        }
    })
    public dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1(commandParam?: any): Observable<any> { return; }

}