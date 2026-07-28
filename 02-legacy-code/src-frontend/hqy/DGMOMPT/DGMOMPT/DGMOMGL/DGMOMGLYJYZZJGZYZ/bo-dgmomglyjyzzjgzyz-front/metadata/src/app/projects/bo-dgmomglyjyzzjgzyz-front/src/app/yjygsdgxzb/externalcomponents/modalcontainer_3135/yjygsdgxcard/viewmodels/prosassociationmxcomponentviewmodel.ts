
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodel extends ViewModel {
    public bindingPath = '/prosassociationmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_prosassociationmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_prosassociationmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_3135_yjygsdgxcard_dataGrid_prosassociationmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_prosassociationmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3135_yjygsdgxcard_standardProcessName_2e18a58c_ffrl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "standardProcessName_2e18a58c_ffrl",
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
          "path": "standardProcessName",
          "fullPath": "StandardProcessName",
          "isExpression": false,
          "value": "standardProcessName"
        },
        "dataField": "standardProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "标准工序名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_3135_yjygsdgxcard_standardProcessName_2e18a58c_1b3j",
          "defaultI18nValue": "标准工序名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "standardProcessName_2e18a58c_1b3j",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "standardProcessName",
            "fullPath": "StandardProcessName",
            "isExpression": false,
            "value": "standardProcessName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "momProcessName",
          "textField": "momProcessName",
          "uri": "prosassociationmx.standardProcessName",
          "multiSelect": true,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'standardProcess','momProcessName':'standardProcessName','momProcessCode':'standardProcessCode'}",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3135_yjygsdgxcard_standardProcessCode_89488133_1x76",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "standardProcessCode_89488133_1x76",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "standardProcessCode",
          "fullPath": "StandardProcessCode",
          "isExpression": false,
          "value": "standardProcessCode"
        },
        "dataField": "standardProcessCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "标准工序编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_3135_yjygsdgxcard_standardProcessCode_89488133_wmx4",
          "defaultI18nValue": "标准工序编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "standardProcessCode_89488133_wmx4",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "standardProcessCode",
            "fullPath": "StandardProcessCode",
            "isExpression": false,
            "value": "standardProcessCode"
          },
          "disable": false,
          "maxLength": 3600,
          "isPassword": false,
          "enableViewPassword": false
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
        "resourceId": "modalcontainer_3135_yjygsdgxcard_distributionRatio_c539a896_c642",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "distributionRatio_c539a896_c642",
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
          "resourceId": "modalcontainer_3135_yjygsdgxcard_distributionRatio_c539a896_0fmg",
          "defaultI18nValue": "分配比例",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "distributionRatio_c539a896_0fmg",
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
    "multiSelect": true,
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
        name: 'prosassociationmxAddItem1',
        params: {
        }
    })
    public prosassociationmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'prosassociationmxRemoveItem1',
        params: {
            id: '{DATA~/#{prosassociationmx-component}/prosassociationmxs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public prosassociationmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{prosassociationmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}