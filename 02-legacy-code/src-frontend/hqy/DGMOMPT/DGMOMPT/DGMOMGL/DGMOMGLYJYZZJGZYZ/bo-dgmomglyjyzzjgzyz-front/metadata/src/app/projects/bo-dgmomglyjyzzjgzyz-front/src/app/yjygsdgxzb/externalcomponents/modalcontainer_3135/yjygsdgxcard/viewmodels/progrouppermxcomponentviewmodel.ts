
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodel extends ViewModel {
    public bindingPath = '/progrouppermxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_progrouppermxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_progrouppermx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_3135_yjygsdgxcard_dataGrid_progrouppermx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_progrouppermx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3135_yjygsdgxcard_teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh",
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
          "path": "teamGroup_TeamGroup_MomTeamName",
          "fullPath": "TeamGroup.TeamGroup_MomTeamName",
          "isExpression": false,
          "value": "teamGroup_TeamGroup_MomTeamName"
        },
        "dataField": "teamGroup.teamGroup_MomTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_3135_yjygsdgxcard_teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip",
          "defaultI18nValue": "班组名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "teamGroup_TeamGroup_MomTeamName",
            "fullPath": "TeamGroup.TeamGroup_MomTeamName",
            "isExpression": false,
            "value": "teamGroup_TeamGroup_MomTeamName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momTeamName",
          "uri": "progrouppermx.teamGroup_TeamGroup_MomTeamName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'teamGroup.teamGroup','momTeamName':'teamGroup.teamGroup_MomTeamName'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3135_yjygsdgxcard_distributionRatio_ce0c1fd1_ulni",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "distributionRatio_ce0c1fd1_ulni",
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
          "path": "distributionRatio",
          "fullPath": "DistributionRatio",
          "isExpression": false,
          "value": "distributionRatio"
        },
        "dataField": "distributionRatio",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "分配比例",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3135_yjygsdgxcard_distributionRatio_ce0c1fd1_irup",
          "defaultI18nValue": "分配比例",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "distributionRatio_ce0c1fd1_irup",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "distributionRatio",
            "fullPath": "DistributionRatio",
            "isExpression": false,
            "value": "distributionRatio"
          },
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      }
    ],
    "multiSelect": false,
    "editable": "viewModel.stateMachine['editable']",
    "showLineNumber": false,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'progrouppermxAddItem1',
        params: {
        }
    })
    public progrouppermxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'progrouppermxRemoveItem1',
        params: {
            id: '{DATA~/#{progrouppermx-component}/progrouppermxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public progrouppermxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'progrouppermxcomponentviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{progrouppermx-component}/progrouppermxs/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public progrouppermxcomponentviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}