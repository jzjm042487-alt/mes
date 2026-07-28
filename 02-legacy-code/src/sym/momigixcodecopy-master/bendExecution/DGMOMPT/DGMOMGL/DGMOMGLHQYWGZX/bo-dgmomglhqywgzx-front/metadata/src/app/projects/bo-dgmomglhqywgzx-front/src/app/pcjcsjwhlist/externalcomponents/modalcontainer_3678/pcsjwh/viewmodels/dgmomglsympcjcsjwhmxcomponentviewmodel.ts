
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3678pcsjwhDgmomglsympcjcsjwhmxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsympcjcsjwhmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglsympcjcsjwhmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglsympcjcsjwhmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_3678_pcsjwh_dataGrid_dgmomglsympcjcsjwhmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglsympcjcsjwhmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3678_pcsjwh_momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug",
        "size": {
          "width": 250
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momMaterial_MomMaterial_MomMaterialQuality",
          "fullPath": "MomMaterial.MomMaterial_MomMaterialQuality",
          "isExpression": false,
          "value": "momMaterial_MomMaterial_MomMaterialQuality"
        },
        "dataField": "momMaterial.momMaterial_MomMaterialQuality",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质",
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_3678_pcsjwh_momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf",
          "defaultI18nValue": "材质",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterial_MomMaterial_MomMaterialQuality",
            "fullPath": "MomMaterial.MomMaterial_MomMaterialQuality",
            "isExpression": false,
            "value": "momMaterial_MomMaterial_MomMaterialQuality"
          },
          "disable": false,
          "dataSource": {
            "uri": "DGMOMGLSYMPCJCSJWHMX.momMaterial_MomMaterial_MomMaterialQuality",
            "displayName": "材质管理帮助",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momMaterialQuality",
          "multiSelect": true,
          "pageSize": 20,
          "mapFields": {
            "id": "momMaterial.momMaterial",
            "momMaterialQuality": "momMaterialMW,momMaterial.momMaterial_MomMaterialQuality"
          },
          "displayType": "List",
          "lookupPicking": "momMaterialMomMaterialMomMaterialQuality36dac535B7sfLookupPicking",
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
        "resourceId": "modalcontainer_3678_pcsjwh_momDiameterUpper_cdea0551_gebr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDiameterUpper_cdea0551_gebr",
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
          "path": "momDiameterUpper",
          "fullPath": "MomDiameterUpper",
          "isExpression": false,
          "value": "momDiameterUpper"
        },
        "dataField": "momDiameterUpper",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "外径上限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3678_pcsjwh_momDiameterUpper_cdea0551_a04s",
          "defaultI18nValue": "外径上限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDiameterUpper_cdea0551_a04s",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDiameterUpper",
            "isExpression": false,
            "value": "momDiameterUpper"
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
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3678_pcsjwh_momDiameterLower_80f9f3ed_rq3s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDiameterLower_80f9f3ed_rq3s",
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
          "path": "momDiameterLower",
          "fullPath": "MomDiameterLower",
          "isExpression": false,
          "value": "momDiameterLower"
        },
        "dataField": "momDiameterLower",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "外径下限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3678_pcsjwh_momDiameterLower_80f9f3ed_3aaf",
          "defaultI18nValue": "外径下限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDiameterLower_80f9f3ed_3aaf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDiameterLower",
            "isExpression": false,
            "value": "momDiameterLower"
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
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3678_pcsjwh_momWallThicknessUpper_56c9a55e_2hrc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWallThicknessUpper_56c9a55e_2hrc",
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
          "path": "momWallThicknessUpper",
          "fullPath": "MomWallThicknessUpper",
          "isExpression": false,
          "value": "momWallThicknessUpper"
        },
        "dataField": "momWallThicknessUpper",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "壁厚上限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3678_pcsjwh_momWallThicknessUpper_56c9a55e_gszl",
          "defaultI18nValue": "壁厚上限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWallThicknessUpper_56c9a55e_gszl",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWallThicknessUpper",
            "isExpression": false,
            "value": "momWallThicknessUpper"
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
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3678_pcsjwh_momWallThicknessLower_ea4f5298_boyd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWallThicknessLower_ea4f5298_boyd",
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
          "path": "momWallThicknessLower",
          "fullPath": "MomWallThicknessLower",
          "isExpression": false,
          "value": "momWallThicknessLower"
        },
        "dataField": "momWallThicknessLower",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "壁厚下限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3678_pcsjwh_momWallThicknessLower_ea4f5298_w3p9",
          "defaultI18nValue": "壁厚下限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWallThicknessLower_ea4f5298_w3p9",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWallThicknessLower",
            "isExpression": false,
            "value": "momWallThicknessLower"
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
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_3678_pcsjwh_momCorrectionFactor_cb3cd05f_v1oa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCorrectionFactor_cb3cd05f_v1oa",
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
          "path": "momCorrectionFactor",
          "fullPath": "MomCorrectionFactor",
          "isExpression": false,
          "value": "momCorrectionFactor"
        },
        "dataField": "momCorrectionFactor",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "修正系数",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_3678_pcsjwh_momCorrectionFactor_cb3cd05f_vhe3",
          "defaultI18nValue": "修正系数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCorrectionFactor_cb3cd05f_vhe3",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCorrectionFactor",
            "isExpression": false,
            "value": "momCorrectionFactor"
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
    "showLineNumber": true,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'dgmomglsympcjcsjwhmxAddItem1',
        params: {
        }
    })
    public dgmomglsympcjcsjwhmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglsympcjcsjwhmxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglsympcjcsjwhmx-component}/dgmomglsympcjcsjwhmxs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglsympcjcsjwhmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMaterialMomMaterialMomMaterialQualityLookupPicking',
        params: {
        }
    })
    public momMaterialMomMaterialMomMaterialQualityLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglsympcjcsjwhmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}