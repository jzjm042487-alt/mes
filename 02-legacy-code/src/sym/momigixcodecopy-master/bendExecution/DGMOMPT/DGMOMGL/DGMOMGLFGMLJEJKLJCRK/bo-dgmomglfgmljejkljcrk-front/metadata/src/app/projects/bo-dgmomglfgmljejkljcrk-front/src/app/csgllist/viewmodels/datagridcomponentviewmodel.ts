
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
        "resourceId": "momManufacturer_90e25941_5qcn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momManufacturer_90e25941_5qcn",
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
          "path": "momManufacturer",
          "fullPath": "MomManufacturer",
          "isExpression": false,
          "value": "momManufacturer"
        },
        "dataField": "momManufacturer",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "厂商",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momManufacturer_90e25941_xwz1",
          "defaultI18nValue": "厂商",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momManufacturer_90e25941_xwz1",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momManufacturer",
            "isExpression": false,
            "value": "momManufacturer"
          },
          "disable": false,
          "maxLength": 200,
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
        "resourceId": "momWorkShopID_MomWorkShopID_MomFactoryName_6276a4ab_wvo2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkShopID_MomWorkShopID_MomFactoryName_6276a4ab_wvo2",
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
          "path": "momWorkShopID_MomWorkShopID_MomFactoryName",
          "fullPath": "MomWorkShopID.MomWorkShopID_MomFactoryName",
          "isExpression": false,
          "value": "momWorkShopID_MomWorkShopID_MomFactoryName"
        },
        "dataField": "momWorkShopID.momWorkShopID_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工厂名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momWorkShopID_MomWorkShopID_MomFactoryName_6276a4ab_swp8",
          "defaultI18nValue": "工厂名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWorkShopID_MomWorkShopID_MomFactoryName_6276a4ab_swp8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWorkShopID_MomWorkShopID_MomFactoryName",
            "fullPath": "MomWorkShopID.MomWorkShopID_MomFactoryName",
            "isExpression": false,
            "value": "momWorkShopID_MomWorkShopID_MomFactoryName"
          },
          "disable": false,
          "editable": false,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momFactoryName",
          "uri": "DGMOMGLSYMCSGL.momWorkShopID_MomWorkShopID_MomFactoryName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momWorkShopID.momWorkShopID','momFactoryName':'momWorkShopID.momWorkShopID_MomFactoryName'}",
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