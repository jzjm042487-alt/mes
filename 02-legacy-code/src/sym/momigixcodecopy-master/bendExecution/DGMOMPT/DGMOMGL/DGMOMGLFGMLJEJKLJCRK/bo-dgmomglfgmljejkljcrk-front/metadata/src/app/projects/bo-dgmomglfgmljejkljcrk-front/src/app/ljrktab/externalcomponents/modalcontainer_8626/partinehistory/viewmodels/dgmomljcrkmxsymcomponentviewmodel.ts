
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomljcrkmxsyms';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomljcrkmxsymColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomljcrkmxsym": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_8626_partinehistory_dataGrid_dgmomljcrkmxsym",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomljcrkmxsym",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_CompName_206bc2aa_uw8h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_206bc2aa_uw8h",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momPartList_MomPartList_CompName",
          "fullPath": "MomPartList.MomPartList_CompName",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompName"
        },
        "dataField": "momPartList.momPartList_CompName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_CompName_206bc2aa_0w8z",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompName_206bc2aa_0w8z",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompName",
            "isExpression": false,
            "value": "momPartList_MomPartList_CompName"
          },
          "disable": false,
          "maxLength": 255,
          "isPassword": false,
          "enableViewPassword": false
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "sum",
          "formatter": {
            "type": "custom",
            "customFormat": "  (value, rowData) => {\r\n    return '合计';\r\n  }"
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
        "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_Drawing_c393e8cc_dve6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_c393e8cc_dve6",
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
          "path": "momPartList_MomPartList_Drawing",
          "fullPath": "MomPartList.MomPartList_Drawing",
          "isExpression": false,
          "value": "momPartList_MomPartList_Drawing"
        },
        "dataField": "momPartList.momPartList_Drawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_Drawing_c393e8cc_fg4d",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Drawing_c393e8cc_fg4d",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_Drawing",
            "isExpression": false,
            "value": "momPartList_MomPartList_Drawing"
          },
          "disable": false,
          "maxLength": 255,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_Mrl_07ac71fd_i2i4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Mrl_07ac71fd_i2i4",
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
          "path": "momPartList_MomPartList_Mrl",
          "fullPath": "MomPartList.MomPartList_Mrl",
          "isExpression": false,
          "value": "momPartList_MomPartList_Mrl"
        },
        "dataField": "momPartList.momPartList_Mrl",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材料",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_Mrl_07ac71fd_fff5",
          "defaultI18nValue": "材料",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Mrl_07ac71fd_fff5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_Mrl",
            "isExpression": false,
            "value": "momPartList_MomPartList_Mrl"
          },
          "disable": false,
          "maxLength": 255,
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
            "type": "custom",
            "customFormat": " (value, rowData) => {\r\n    return value;\r\n  }"
          },
          "styler": "\r\n(value, rowData, rowIndex) => {\r\n    return {\r\n        style: {\r\n            'color': 'red',\r\n            'font-weight': 800\r\n        }\r\n    };\r\n}"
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
        "resourceId": "modalcontainer_8626_partinehistory_momNumber_42c93308_34qi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_42c93308_34qi",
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
          "path": "momNumber",
          "fullPath": "MomNumber",
          "isExpression": false,
          "value": "momNumber"
        },
        "dataField": "momNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momNumber_42c93308_3in0",
          "defaultI18nValue": "数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_42c93308_3in0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNumber",
            "fullPath": "MomNumber",
            "isExpression": false,
            "value": "momNumber"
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
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "custom",
            "customFormat": " (value, rowData) => {\r\n    return value;\r\n  }"
          },
          "styler": "(value, rowData, rowIndex) => {\r\n    return {\r\n        style: {\r\n            'color': 'red',\r\n            'font-weight': 800\r\n        }\r\n    };\r\n}"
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_SingleWeight_36260fb6_ml84",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SingleWeight_36260fb6_ml84",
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
          "path": "momPartList_MomPartList_SingleWeight",
          "fullPath": "MomPartList.MomPartList_SingleWeight",
          "isExpression": false,
          "value": "momPartList_MomPartList_SingleWeight"
        },
        "dataField": "momPartList.momPartList_SingleWeight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "重量/kg",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momPartList_MomPartList_SingleWeight_36260fb6_0fzw",
          "defaultI18nValue": "重量/kg",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_SingleWeight_36260fb6_0fzw",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_SingleWeight",
            "isExpression": false,
            "value": "momPartList_MomPartList_SingleWeight"
          },
          "disable": false,
          "maxLength": 255,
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
            "type": "custom",
            "customFormat": "  (value, rowData) => {\r\n    return value;\r\n  }"
          },
          "styler": "(value, rowData, rowIndex) => {\r\n    return {\r\n        style: {\r\n            'color': 'red',\r\n            'font-weight': 800\r\n        }\r\n    };\r\n}"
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
        "resourceId": "modalcontainer_8626_partinehistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0",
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
          "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "入库货位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_hc0e",
          "defaultI18nValue": "入库货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_hc0e",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "isExpression": false,
            "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
          },
          "disable": false,
          "maxLength": 99,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8626_partinehistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf",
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
          "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "入库库区",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_znrx",
          "defaultI18nValue": "入库库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_znrx",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "isExpression": false,
            "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
          },
          "disable": false,
          "maxLength": 99,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_8626_partinehistory_momBoxNo_332e73d0_8aze",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNo_332e73d0_8aze",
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
          "path": "momBoxNo",
          "fullPath": "MomBoxNo",
          "isExpression": false,
          "value": "momBoxNo"
        },
        "dataField": "momBoxNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "箱号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momBoxNo_332e73d0_r3le",
          "defaultI18nValue": "箱号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBoxNo_332e73d0_r3le",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBoxNo",
            "isExpression": false,
            "value": "momBoxNo"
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
        "resourceId": "modalcontainer_8626_partinehistory_momNotes_15716e25_u46i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_15716e25_u46i",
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
          "path": "momNotes",
          "fullPath": "MomNotes",
          "isExpression": false,
          "value": "momNotes"
        },
        "dataField": "momNotes",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "备注",
        "editor": {
          "type": "MultiTextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momNotes_15716e25_hjdc",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotes_15716e25_hjdc",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNotes",
            "isExpression": false,
            "value": "momNotes"
          },
          "disable": false,
          "maxLength": 0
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
        "resourceId": "modalcontainer_8626_partinehistory_momFlag_a66c6810_lmo8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "id": "momFlag_a66c6810_lmo8",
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
          "path": "momFlag",
          "fullPath": "MomFlag",
          "isExpression": false,
          "value": "momFlag"
        },
        "dataField": "momFlag",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "红冲后新数据的id",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_8626_partinehistory_momFlag_a66c6810_c32z",
          "defaultI18nValue": "红冲后新数据的id",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momFlag_a66c6810_c32z",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momFlag",
            "fullPath": "MomFlag",
            "isExpression": false,
            "value": "momFlag"
          },
          "disable": false,
          "maxLength": 36,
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
        name: 'dgmomljcrkmxsymAddItem1',
        params: {
        }
    })
    public dgmomljcrkmxsymAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomljcrkmxsymRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelLoad1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelFilter1',
        params: {
            commandName: 'dgmomljcrkmxsymcomponentviewmodelFilter1',
            frameId: '#{dgmomljcrkmxsym-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelFilter1(commandParam?: any): Observable<any> { return; }

}