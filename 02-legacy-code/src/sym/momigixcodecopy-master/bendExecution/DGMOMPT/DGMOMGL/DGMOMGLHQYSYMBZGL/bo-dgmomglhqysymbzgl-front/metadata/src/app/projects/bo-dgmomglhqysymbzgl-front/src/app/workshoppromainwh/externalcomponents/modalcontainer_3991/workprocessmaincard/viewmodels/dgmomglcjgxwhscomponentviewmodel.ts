
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglcjgxwhss';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglcjgxwhsColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglcjgxwhs": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_3991_workprocessmaincard_dataGrid_dgmomglcjgxwhs",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglcjgxwhs",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "standArdWH_StandArdWH_MomProcessName",
          "fullPath": "StandArdWH.StandArdWH_MomProcessName",
          "isExpression": false,
          "value": "standArdWH_StandArdWH_MomProcessName"
        },
        "dataField": "standArdWH.standArdWH_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me",
          "defaultI18nValue": "工序名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "standArdWH_StandArdWH_MomProcessName",
            "fullPath": "StandArdWH.StandArdWH_MomProcessName",
            "isExpression": false,
            "value": "standArdWH_StandArdWH_MomProcessName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momProcessName",
          "uri": "DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "resourceId": "modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "standArdWH_StandArdWH_MomProcessCode",
          "fullPath": "StandArdWH.StandArdWH_MomProcessCode",
          "isExpression": false,
          "value": "standArdWH_StandArdWH_MomProcessCode"
        },
        "dataField": "standArdWH.standArdWH_MomProcessCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序编码",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h",
          "defaultI18nValue": "工序编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "standArdWH_StandArdWH_MomProcessCode",
            "fullPath": "StandArdWH.StandArdWH_MomProcessCode",
            "isExpression": false,
            "value": "standArdWH_StandArdWH_MomProcessCode"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momProcessCode",
          "uri": "DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessCode",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
      }
    ],
    "multiSelect": true,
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
        name: 'dgmomglcjgxwhsAddItem1',
        params: {
        }
    })
    public dgmomglcjgxwhsAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglcjgxwhsRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglcjgxwhs-component}/dgmomglcjgxwhss/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglcjgxwhsRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglcjgxwhs-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}