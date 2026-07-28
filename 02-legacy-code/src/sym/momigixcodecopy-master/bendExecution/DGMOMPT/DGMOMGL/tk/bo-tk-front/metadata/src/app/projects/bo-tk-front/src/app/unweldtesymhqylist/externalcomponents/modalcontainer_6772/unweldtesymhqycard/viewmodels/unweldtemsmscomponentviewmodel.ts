
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodel extends ViewModel {
    public bindingPath = '/unWeldTemsmss';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_unweldtemsmsColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_unweldtemsms": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_6772_unweldtesymhqycard_dataGrid_unweldtemsms",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_unweldtemsms",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z",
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
          "path": "momWeldType_MomWeldType_MomWeldTypeName",
          "fullPath": "MomWeldType.MomWeldType_MomWeldTypeName",
          "isExpression": false,
          "value": "momWeldType_MomWeldType_MomWeldTypeName"
        },
        "dataField": "momWeldType.momWeldType_MomWeldTypeName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "焊缝类型",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p",
          "defaultI18nValue": "焊缝类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWeldType_MomWeldType_MomWeldTypeName",
            "fullPath": "MomWeldType.MomWeldType_MomWeldTypeName",
            "isExpression": false,
            "value": "momWeldType_MomWeldType_MomWeldTypeName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momWeldTypeName",
          "uri": "UnWeldTemsms.momWeldType_MomWeldType_MomWeldTypeName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momWeldType.momWeldType','momWeldTypeName':'momWeldType.momWeldType_MomWeldTypeName'}",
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldCode_c5ff1e58_hmjg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWeldCode_c5ff1e58_hmjg",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momWeldCode",
          "fullPath": "MomWeldCode",
          "isExpression": false,
          "value": "momWeldCode"
        },
        "dataField": "momWeldCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "焊缝编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldCode_c5ff1e58_71np",
          "defaultI18nValue": "焊缝编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWeldCode_c5ff1e58_71np",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWeldCode",
            "fullPath": "MomWeldCode",
            "isExpression": false,
            "value": "momWeldCode"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldNum_e6145588_719n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWeldNum_e6145588_719n",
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
          "path": "momWeldNum",
          "fullPath": "MomWeldNum",
          "isExpression": false,
          "value": "momWeldNum"
        },
        "dataField": "momWeldNum",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "焊缝数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldNum_e6145588_sjae",
          "defaultI18nValue": "焊缝数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWeldNum_e6145588_sjae",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWeldNum",
            "isExpression": false,
            "value": "momWeldNum"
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1",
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
          "path": "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
          "fullPath": "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality",
          "isExpression": false,
          "value": "momWoodMaterial_MomWoodMaterial_MomMaterialQuality"
        },
        "dataField": "momWoodMaterial.momWoodMaterial_MomMaterialQuality",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材材质",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t",
          "defaultI18nValue": "母材材质",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
            "fullPath": "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality",
            "isExpression": false,
            "value": "momWoodMaterial_MomWoodMaterial_MomMaterialQuality"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momMaterialQuality",
          "uri": "UnWeldTemsms.momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momWoodMaterial.momWoodMaterial','momMaterialQuality':'momWoodMaterial.momWoodMaterial_MomMaterialQuality'}",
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWoodMaterialWJ_5ac207d3_fpl0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWoodMaterialWJ_5ac207d3_fpl0",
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
          "path": "momWoodMaterialWJ",
          "fullPath": "MomWoodMaterialWJ",
          "isExpression": false,
          "value": "momWoodMaterialWJ"
        },
        "dataField": "momWoodMaterialWJ",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材外径",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWoodMaterialWJ_5ac207d3_eopq",
          "defaultI18nValue": "母材外径",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWoodMaterialWJ_5ac207d3_eopq",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWoodMaterialWJ",
            "isExpression": false,
            "value": "momWoodMaterialWJ"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWoodMaterialBH_4ee1ceb8_iw9x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWoodMaterialBH_4ee1ceb8_iw9x",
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
          "path": "momWoodMaterialBH",
          "fullPath": "MomWoodMaterialBH",
          "isExpression": false,
          "value": "momWoodMaterialBH"
        },
        "dataField": "momWoodMaterialBH",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "母材壁厚",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWoodMaterialBH_4ee1ceb8_kgew",
          "defaultI18nValue": "母材壁厚",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWoodMaterialBH_4ee1ceb8_kgew",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWoodMaterialBH",
            "isExpression": false,
            "value": "momWoodMaterialBH"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h",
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
          "path": "momSonMaterial_MomSonMaterial_MomMaterialQuality",
          "fullPath": "MomSonMaterial.MomSonMaterial_MomMaterialQuality",
          "isExpression": false,
          "value": "momSonMaterial_MomSonMaterial_MomMaterialQuality"
        },
        "dataField": "momSonMaterial.momSonMaterial_MomMaterialQuality",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "子材材质",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0",
          "defaultI18nValue": "子材材质",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSonMaterial_MomSonMaterial_MomMaterialQuality",
            "fullPath": "MomSonMaterial.MomSonMaterial_MomMaterialQuality",
            "isExpression": false,
            "value": "momSonMaterial_MomSonMaterial_MomMaterialQuality"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momMaterialQuality",
          "uri": "UnWeldTemsms.momSonMaterial_MomSonMaterial_MomMaterialQuality",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momSonMaterial.momSonMaterial','momMaterialQuality':'momSonMaterial.momSonMaterial_MomMaterialQuality'}",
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momSonMaterialWJ_2a02a411_eb7i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSonMaterialWJ_2a02a411_eb7i",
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
          "path": "momSonMaterialWJ",
          "fullPath": "MomSonMaterialWJ",
          "isExpression": false,
          "value": "momSonMaterialWJ"
        },
        "dataField": "momSonMaterialWJ",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "子材外径",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momSonMaterialWJ_2a02a411_tg2m",
          "defaultI18nValue": "子材外径",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSonMaterialWJ_2a02a411_tg2m",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSonMaterialWJ",
            "isExpression": false,
            "value": "momSonMaterialWJ"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momSonMaterialBH_29482a36_n0qp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSonMaterialBH_29482a36_n0qp",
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
          "path": "momSonMaterialBH",
          "fullPath": "MomSonMaterialBH",
          "isExpression": false,
          "value": "momSonMaterialBH"
        },
        "dataField": "momSonMaterialBH",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "子材壁厚",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momSonMaterialBH_29482a36_pvcr",
          "defaultI18nValue": "子材壁厚",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSonMaterialBH_29482a36_pvcr",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSonMaterialBH",
            "isExpression": false,
            "value": "momSonMaterialBH"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj",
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
          "path": "momInspectionNode_MomInspectionNode_MomTsNode",
          "fullPath": "MomInspectionNode.MomInspectionNode_MomTsNode",
          "isExpression": false,
          "value": "momInspectionNode_MomInspectionNode_MomTsNode"
        },
        "dataField": "momInspectionNode.momInspectionNode_MomTsNode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "探伤节点",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t",
          "defaultI18nValue": "探伤节点",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInspectionNode_MomInspectionNode_MomTsNode",
            "fullPath": "MomInspectionNode.MomInspectionNode_MomTsNode",
            "isExpression": false,
            "value": "momInspectionNode_MomInspectionNode_MomTsNode"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momTsNode",
          "uri": "UnWeldTemsms.momInspectionNode_MomInspectionNode_MomTsNode",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momInspectionNode.momInspectionNode','momTsNode':'momInspectionNode.momInspectionNode_MomTsNode'}",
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer",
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
          "path": "momInspectionType_MomInspectionType_MomTsMethod",
          "fullPath": "MomInspectionType.MomInspectionType_MomTsMethod",
          "isExpression": false,
          "value": "momInspectionType_MomInspectionType_MomTsMethod"
        },
        "dataField": "momInspectionType.momInspectionType_MomTsMethod",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "探伤方式",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz",
          "defaultI18nValue": "探伤方式",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInspectionType_MomInspectionType_MomTsMethod",
            "fullPath": "MomInspectionType.MomInspectionType_MomTsMethod",
            "isExpression": false,
            "value": "momInspectionType_MomInspectionType_MomTsMethod"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momTsMethod",
          "uri": "UnWeldTemsms.momInspectionType_MomInspectionType_MomTsMethod",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momInspectionType.momInspectionType','momTsMethod':'momInspectionType.momInspectionType_MomTsMethod'}",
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momBreakagePattern_c7365027_zxwz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBreakagePattern_c7365027_zxwz",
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
          "path": "momBreakagePattern",
          "fullPath": "MomBreakagePattern",
          "isExpression": false,
          "value": "momBreakagePattern"
        },
        "dataField": "momBreakagePattern",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "坡口形式",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momBreakagePattern_c7365027_pq49",
          "defaultI18nValue": "坡口形式",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBreakagePattern_c7365027_pq49",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBreakagePattern",
            "isExpression": false,
            "value": "momBreakagePattern"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldingMethod_7418da97_38o4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWeldingMethod_7418da97_38o4",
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
          "path": "momWeldingMethod",
          "fullPath": "MomWeldingMethod",
          "isExpression": false,
          "value": "momWeldingMethod"
        },
        "dataField": "momWeldingMethod",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "焊接方法",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momWeldingMethod_7418da97_effg",
          "defaultI18nValue": "焊接方法",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWeldingMethod_7418da97_effg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWeldingMethod",
            "isExpression": false,
            "value": "momWeldingMethod"
          },
          "disable": false,
          "maxLength": 360,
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
        "resourceId": "modalcontainer_6772_unweldtesymhqycard_momInspectionper_95c47cd3_nnpi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionper_95c47cd3_nnpi",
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
          "path": "momInspectionper",
          "fullPath": "MomInspectionper",
          "isExpression": false,
          "value": "momInspectionper"
        },
        "dataField": "momInspectionper",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "探伤比例",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_6772_unweldtesymhqycard_momInspectionper_95c47cd3_edlb",
          "defaultI18nValue": "探伤比例",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionper_95c47cd3_edlb",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInspectionper",
            "isExpression": false,
            "value": "momInspectionper"
          },
          "disable": false,
          "maxLength": 360,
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
        name: 'unweldtemsmsAddItem1',
        params: {
        }
    })
    public unweldtemsmsAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'unweldtemsmsRemoveItem1',
        params: {
            id: '{DATA~/#{unweldtemsms-component}/unWeldTemsmss/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public unweldtemsmsRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootBatchDelete1',
        params: {
            ids: '{UISTATE~/#{unweldtemsms-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootBatchDelete1(commandParam?: any): Observable<any> { return; }

}