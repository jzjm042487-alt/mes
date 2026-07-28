
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Externalcontainer2751partslistinventoryDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "externalcontainer_2751_partslistinventory_dataGrid",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Drawing_39636742_0y0l",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Drawing_39636742_0y0l",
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
          "path": "momPartList_MomPartList_Drawing",
          "fullPath": "MomPartList.MomPartList_Drawing",
          "isExpression": false,
          "value": "momPartList_MomPartList_Drawing"
        },
        "dataField": "momPartList.momPartList_Drawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_CompName_781b09eb_40mk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_CompName_781b09eb_40mk",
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
          "path": "momPartList_MomPartList_CompName",
          "fullPath": "MomPartList.MomPartList_CompName",
          "isExpression": false,
          "value": "momPartList_MomPartList_CompName"
        },
        "dataField": "momPartList.momPartList_CompName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Mrl_6af72e3b_s9xz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Mrl_6af72e3b_s9xz",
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
          "path": "momPartList_MomPartList_Mrl",
          "fullPath": "MomPartList.MomPartList_Mrl",
          "isExpression": false,
          "value": "momPartList_MomPartList_Mrl"
        },
        "dataField": "momPartList.momPartList_Mrl",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材料",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_SingleWeight_bdd89b50_gxyv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_SingleWeight_bdd89b50_gxyv",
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
          "path": "momPartList_MomPartList_SingleWeight",
          "fullPath": "MomPartList.MomPartList_SingleWeight",
          "isExpression": false,
          "value": "momPartList_MomPartList_SingleWeight"
        },
        "dataField": "momPartList.momPartList_SingleWeight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单重",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Diameter_43c9b123_8ha2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Diameter_43c9b123_8ha2",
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
          "path": "momPartList_MomPartList_Diameter",
          "fullPath": "MomPartList.MomPartList_Diameter",
          "isExpression": false,
          "value": "momPartList_MomPartList_Diameter"
        },
        "dataField": "momPartList.momPartList_Diameter",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "直径",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_WallThick_9a14b467_wdep",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_WallThick_9a14b467_wdep",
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
          "path": "momPartList_MomPartList_WallThick",
          "fullPath": "MomPartList.MomPartList_WallThick",
          "isExpression": false,
          "value": "momPartList_MomPartList_WallThick"
        },
        "dataField": "momPartList.momPartList_WallThick",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "壁厚",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Len_331d9112_4w6j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Len_331d9112_4w6j",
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
          "path": "momPartList_MomPartList_Len",
          "fullPath": "MomPartList.MomPartList_Len",
          "isExpression": false,
          "value": "momPartList_MomPartList_Len"
        },
        "dataField": "momPartList.momPartList_Len",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "长度",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Width_b445c246_okmv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Width_b445c246_okmv",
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
          "path": "momPartList_MomPartList_Width",
          "fullPath": "MomPartList.MomPartList_Width",
          "isExpression": false,
          "value": "momPartList_MomPartList_Width"
        },
        "dataField": "momPartList.momPartList_Width",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "宽度",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Height_142340b4_hcdz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Height_142340b4_hcdz",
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
          "path": "momPartList_MomPartList_Height",
          "fullPath": "MomPartList.MomPartList_Height",
          "isExpression": false,
          "value": "momPartList_MomPartList_Height"
        },
        "dataField": "momPartList.momPartList_Height",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "高度",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_BlankSize_4d56114a_dz10",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_BlankSize_4d56114a_dz10",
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
          "path": "momPartList_MomPartList_BlankSize",
          "fullPath": "MomPartList.MomPartList_BlankSize",
          "isExpression": false,
          "value": "momPartList_MomPartList_BlankSize"
        },
        "dataField": "momPartList.momPartList_BlankSize",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "下料尺寸",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_RouteLine_9a5187aa_v2nw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_RouteLine_9a5187aa_v2nw",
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
          "path": "momPartList_MomPartList_RouteLine",
          "fullPath": "MomPartList.MomPartList_RouteLine",
          "isExpression": false,
          "value": "momPartList_MomPartList_RouteLine"
        },
        "dataField": "momPartList.momPartList_RouteLine",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工艺路线",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momPartList_MomPartList_Thick_451c6bfa_cbcm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartList_MomPartList_Thick_451c6bfa_cbcm",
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
          "path": "momPartList_MomPartList_Thick",
          "fullPath": "MomPartList.MomPartList_Thick",
          "isExpression": false,
          "value": "momPartList_MomPartList_Thick"
        },
        "dataField": "momPartList.momPartList_Thick",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "厚度",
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
        "resourceId": "externalcontainer_2751_partslistinventory_momCurrentInventory_528649a4_g70n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCurrentInventory_528649a4_g70n",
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
          "path": "momCurrentInventory",
          "fullPath": "MomCurrentInventory",
          "isExpression": false,
          "value": "momCurrentInventory"
        },
        "dataField": "momCurrentInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "当前库存",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      }
    ],
    "multiSelect": false,
    "showLineNumber": true,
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
            loadCommandName: 'Filter1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

}