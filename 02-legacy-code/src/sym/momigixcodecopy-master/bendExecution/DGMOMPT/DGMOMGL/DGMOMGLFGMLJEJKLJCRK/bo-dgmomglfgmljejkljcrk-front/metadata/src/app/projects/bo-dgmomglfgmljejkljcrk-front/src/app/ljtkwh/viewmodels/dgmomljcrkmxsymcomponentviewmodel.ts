
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DgmomljcrkmxsymComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomljcrkmxsyms';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomljcrkmxsymColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomljcrkmxsym": {
    "type": "DataGrid",
    "resourceId": "dataGrid_dgmomljcrkmxsym",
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
        "resourceId": "momPartList_MomPartList_CompName_4b96e95b_1j3x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_4b96e95b_1j3x",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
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
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momPartList_MomPartList_CompName_4b96e95b_q2pi",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_CompName_4b96e95b_q2pi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartList_MomPartList_CompName",
            "fullPath": "MomPartList.MomPartList_CompName",
            "isExpression": false,
            "value": "momPartList_MomPartList_CompName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "compName",
          "uri": "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compCode':'momPartList.momPartList_CompCode','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber'}",
          "expandLevel": -1,
          "beforeShow": "momPartListMomPartListCompName4b96e95bQ2piLookupPicking",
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
        "resourceId": "momPartList_MomPartList_Drawing_70827b69_sjjq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_70827b69_sjjq",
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
          "resourceId": "momPartList_MomPartList_Drawing_70827b69_ceao",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Drawing_70827b69_ceao",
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
        "resourceId": "momPartList_MomPartList_Mrl_d6dc37e2_3f92",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Mrl_d6dc37e2_3f92",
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
          "resourceId": "momPartList_MomPartList_Mrl_d6dc37e2_jitf",
          "defaultI18nValue": "材料",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_Mrl_d6dc37e2_jitf",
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
        "resourceId": "momNumber_a6da2f1e_3wmt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_a6da2f1e_3wmt",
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
          "path": "momNumber",
          "fullPath": "MomNumber",
          "isExpression": false,
          "value": "momNumber"
        },
        "dataField": "momNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "退库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNumber_a6da2f1e_x72n",
          "defaultI18nValue": "退库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_a6da2f1e_x72n",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNumber",
            "isExpression": false,
            "value": "momNumber"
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
          "decimal": ".",
          "prefix": "",
          "suffix": ""
        }
      },
      {
        "type": "GridField",
        "resourceId": "momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k",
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
          "resourceId": "momPartList_MomPartList_SingleWeight_c4c94e9e_iee9",
          "defaultI18nValue": "重量/kg",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartList_MomPartList_SingleWeight_c4c94e9e_iee9",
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
        "resourceId": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9",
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
        "caption": "退库货位",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba",
          "defaultI18nValue": "退库货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba",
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
          "editable": false,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momGoodsAllocation",
          "uri": "DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea'}",
          "expandLevel": -1,
          "beforeShow": "momGoodsAllocationMomGoodsAllocationMomGoodsAllocation8ee427348gbaLookupPicking",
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
        "resourceId": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu",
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
          "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "退库库区",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w",
          "defaultI18nValue": "退库库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w",
          "size": {},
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
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momReservoirAreaName",
          "uri": "DGMOMLJCRKMXSYM.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
          "expandLevel": -1,
          "beforeShow": "momReservoirAreaMomReservoirAreaMomReservoirAreaNameC1b3a9ef7w0wLookupPicking",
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
        "resourceId": "momBoxNo_e8da4a7a_i56h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBoxNo_e8da4a7a_i56h",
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
          "resourceId": "momBoxNo_e8da4a7a_e9oi",
          "defaultI18nValue": "箱号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBoxNo_e8da4a7a_e9oi",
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
        "resourceId": "momNotes_de56bff2_nz31",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_de56bff2_nz31",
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
          "resourceId": "momNotes_de56bff2_nfza",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotes_de56bff2_nfza",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNotes",
            "fullPath": "MomNotes",
            "isExpression": false,
            "value": "momNotes"
          },
          "disable": false,
          "maxLength": 0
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
    "showLineNumber": false,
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
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomljcrkmxsym-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momPartListMomPartListCompNameBeforeShow',
        params: {
            planid: '{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}',
            momstoreid: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            planid: { type: 'any' },
            momstoreid: { type: 'any' }
        }
    })
    public momPartListMomPartListCompNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            reservoirareaid: '{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momGoodsAllocation/momGoodsAllocation_MomReservoirAreaMessage}'
        },
        paramDescriptions: {
            val: { type: 'any' },
            reservoirareaid: { type: 'any' }
        }
    })
    public momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            mapFields: '{"id":"momPartList.momPartList","drawing":"momPartList.momPartList_Drawing","compCode":"momPartList.momPartList_CompCode,momMaterialCode","compName":"momPartList.momPartList_CompName","mrl":"momPartList.momPartList_Mrl","singleWeight":"momPartList.momPartList_SingleWeight","plmGuige":"momPartList.momPartList_PlmGuige","routeLine":"momPartList.momPartList_RouteLine","qty":"momNumber","ssbjGuid":"momBJGUID"}'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            mapFields: { type: 'string' }
        }
    })
    public dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenBatchEditDialog1',
        params: {
            frameId: '#{dgmomljcrkmxsym-component}',
            transitAction: 'Edit'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            transitAction: { type: 'string' }
        }
    })
    public rootviewmodelopenBatchEditDialog1(commandParam?: any): Observable<any> { return; }

}