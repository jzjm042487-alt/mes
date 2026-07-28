
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsymydyszmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglsymydyszmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglsymydyszmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_1186_ydyszwh_dataGrid_dgmomglsymydyszmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglsymydyszmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_1186_ydyszwh_momEquipmentName_ea58a912_8mr0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentName_ea58a912_8mr0",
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
          "path": "momEquipmentName",
          "fullPath": "MomEquipmentName",
          "isExpression": false,
          "value": "momEquipmentName"
        },
        "dataField": "momEquipmentName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "设备名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_1186_ydyszwh_momEquipmentName_ea58a912_vkn8",
          "defaultI18nValue": "设备名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momEquipmentName_ea58a912_vkn8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momEquipmentName",
            "isExpression": false,
            "value": "momEquipmentName"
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
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_1186_ydyszwh_momOriginalValue_f8699d4f_h5ij",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOriginalValue_f8699d4f_h5ij",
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
          "path": "momOriginalValue",
          "fullPath": "MomOriginalValue",
          "isExpression": false,
          "value": "momOriginalValue"
        },
        "dataField": "momOriginalValue",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "原始值",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_1186_ydyszwh_momOriginalValue_f8699d4f_3lwd",
          "defaultI18nValue": "原始值",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momOriginalValue_f8699d4f_3lwd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momOriginalValue",
            "isExpression": false,
            "value": "momOriginalValue"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
        name: 'dgmomglsymydyszmxAddItem1',
        params: {
        }
    })
    public dgmomglsymydyszmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglsymydyszmxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglsymydyszmx-component}/dgmomglsymydyszmxs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglsymydyszmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglsymydyszmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}