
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
        "resourceId": "momMaterialCode_d97eb4f7_8p9x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialCode_d97eb4f7_8p9x",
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
          "path": "momMaterialCode",
          "fullPath": "MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialCode"
        },
        "dataField": "momMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码/图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterialCode_d97eb4f7_asqn",
          "defaultI18nValue": "物料编码/图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialCode_d97eb4f7_asqn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialCode",
            "isExpression": false,
            "value": "momMaterialCode"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "momMaterialName_5fa67ed6_p355",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialName_5fa67ed6_p355",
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
          "path": "momMaterialName",
          "fullPath": "MomMaterialName",
          "isExpression": false,
          "value": "momMaterialName"
        },
        "dataField": "momMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMaterialName_5fa67ed6_ghkd",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialName_5fa67ed6_ghkd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialName",
            "isExpression": false,
            "value": "momMaterialName"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "momMaterialType_a76e6180_6qqk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialType_a76e6180_6qqk",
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
          "path": "momMaterialType",
          "fullPath": "MomMaterialType",
          "isExpression": false,
          "value": "momMaterialType"
        },
        "dataField": "momMaterialType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料类型",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momMaterialType_a76e6180_fxwj",
          "defaultI18nValue": "物料类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialType_a76e6180_fxwj",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialType",
            "fullPath": "MomMaterialType",
            "isExpression": false,
            "value": "momMaterialType"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "value": "工具",
              "name": "工具"
            },
            {
              "value": "工装",
              "name": "工装"
            },
            {
              "value": "劳保",
              "name": "劳保"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "value": "工具",
            "name": "工具"
          },
          {
            "value": "工装",
            "name": "工装"
          },
          {
            "value": "劳保",
            "name": "劳保"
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
        "updateOn": "blur",
        "formatter": {
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momTypeNew_6487e3e4_qmij",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTypeNew_6487e3e4_qmij",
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
          "path": "momTypeNew",
          "fullPath": "MomTypeNew",
          "isExpression": false,
          "value": "momTypeNew"
        },
        "dataField": "momTypeNew",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "类型",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momTypeNew_6487e3e4_3p9h",
          "defaultI18nValue": "类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momTypeNew_6487e3e4_3p9h",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momTypeNew",
            "fullPath": "MomTypeNew",
            "isExpression": false,
            "value": "momTypeNew"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "工具工装",
              "value": "0"
            },
            {
              "name": "劳保",
              "value": "1"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "工具工装",
            "value": "0"
          },
          {
            "name": "劳保",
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
        "resourceId": "momModelNumber_3171d19a_0nhx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momModelNumber_3171d19a_0nhx",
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
          "path": "momModelNumber",
          "fullPath": "MomModelNumber",
          "isExpression": false,
          "value": "momModelNumber"
        },
        "dataField": "momModelNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "型号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momModelNumber_3171d19a_e9ly",
          "defaultI18nValue": "型号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momModelNumber_3171d19a_e9ly",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momModelNumber",
            "isExpression": false,
            "value": "momModelNumber"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "momSpecification_59aaac3d_v2q8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecification_59aaac3d_v2q8",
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
          "path": "momSpecification",
          "fullPath": "MomSpecification",
          "isExpression": false,
          "value": "momSpecification"
        },
        "dataField": "momSpecification",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momSpecification_59aaac3d_vhec",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSpecification_59aaac3d_vhec",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSpecification",
            "isExpression": false,
            "value": "momSpecification"
          },
          "disable": false,
          "maxLength": 100,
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
        "resourceId": "momType_4e8c28a9_v8b8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momType_4e8c28a9_v8b8",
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
          "path": "momType",
          "fullPath": "MomType",
          "isExpression": false,
          "value": "momType"
        },
        "dataField": "momType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "分类",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momType_4e8c28a9_hwts",
          "defaultI18nValue": "分类",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momType_4e8c28a9_hwts",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momType",
            "isExpression": false,
            "value": "momType"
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
        "resourceId": "momUnit_21ca7509_we51",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUnit_21ca7509_we51",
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
          "path": "momUnit",
          "fullPath": "MomUnit",
          "isExpression": false,
          "value": "momUnit"
        },
        "dataField": "momUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momUnit_21ca7509_uqkl",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momUnit_21ca7509_uqkl",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momUnit",
            "isExpression": false,
            "value": "momUnit"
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
            loadCommandName: 'rootviewmodelFilter1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}