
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
        "resourceId": "momReplaceReturnState_3fd006b7_n9xw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplaceReturnState_3fd006b7_n9xw",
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
          "path": "momReplaceReturnState",
          "fullPath": "MomReplaceReturnState",
          "isExpression": false,
          "value": "momReplaceReturnState"
        },
        "dataField": "momReplaceReturnState",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "更换还回状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "更换",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "归还",
            "value": "1"
          },
          {
            "disabled": false,
            "name": "报废",
            "value": "2"
          },
          {
            "disabled": false,
            "name": "续借",
            "value": "3"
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
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialCode_3093fbc2_jc6w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialCode_3093fbc2_jc6w",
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
          "path": "momToolinaId_MomToolinaId_MomMaterialCode",
          "fullPath": "MomToolinaId.MomToolinaId_MomMaterialCode",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomMaterialCode"
        },
        "dataField": "momToolinaId.momToolinaId_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码/图号",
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
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialName_b4d17582_kiw9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialName_b4d17582_kiw9",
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
          "path": "momToolinaId_MomToolinaId_MomMaterialName",
          "fullPath": "MomToolinaId.MomToolinaId_MomMaterialName",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomMaterialName"
        },
        "dataField": "momToolinaId.momToolinaId_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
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
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialType_7c9f0d78_f1gz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialType_7c9f0d78_f1gz",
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
          "path": "momToolinaId_MomToolinaId_MomMaterialType",
          "fullPath": "MomToolinaId.MomToolinaId_MomMaterialType",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomMaterialType"
        },
        "dataField": "momToolinaId.momToolinaId_MomMaterialType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料类型",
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
        "resourceId": "momToolinaId_MomToolinaId_MomModelNumber_71b9337a_5a6d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomModelNumber_71b9337a_5a6d",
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
          "path": "momToolinaId_MomToolinaId_MomModelNumber",
          "fullPath": "MomToolinaId.MomToolinaId_MomModelNumber",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomModelNumber"
        },
        "dataField": "momToolinaId.momToolinaId_MomModelNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "型号",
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
        "resourceId": "momToolinaId_MomToolinaId_MomSpecification_52717d5b_04ll",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomSpecification_52717d5b_04ll",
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
          "path": "momToolinaId_MomToolinaId_MomSpecification",
          "fullPath": "MomToolinaId.MomToolinaId_MomSpecification",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomSpecification"
        },
        "dataField": "momToolinaId.momToolinaId_MomSpecification",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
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
        "resourceId": "momToolinaId_MomToolinaId_MomType_eba8e0ef_0m8e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomType_eba8e0ef_0m8e",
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
          "path": "momToolinaId_MomToolinaId_MomType",
          "fullPath": "MomToolinaId.MomToolinaId_MomType",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomType"
        },
        "dataField": "momToolinaId.momToolinaId_MomType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "分类",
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
        "resourceId": "momToolinaId_MomToolinaId_MomUnit_b6987169_3b9t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomUnit_b6987169_3b9t",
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
          "path": "momToolinaId_MomToolinaId_MomUnit",
          "fullPath": "MomToolinaId.MomToolinaId_MomUnit",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomUnit"
        },
        "dataField": "momToolinaId.momToolinaId_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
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
        "resourceId": "momReplacementTime_48aa2594_08d5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplacementTime_48aa2594_08d5",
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
          "path": "momReplacementTime",
          "fullPath": "MomReplacementTime",
          "isExpression": false,
          "value": "momReplacementTime"
        },
        "dataField": "momReplacementTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "更换时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momReplacement_d8d45e25_mvjr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplacement_d8d45e25_mvjr",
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
          "path": "momReplacement",
          "fullPath": "MomReplacement",
          "isExpression": false,
          "value": "momReplacement"
        },
        "dataField": "momReplacement",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "更换人（库管）",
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
        "resourceId": "momReplaceReason_a90e9630_9axp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplaceReason_a90e9630_9axp",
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
          "path": "momReplaceReason",
          "fullPath": "MomReplaceReason",
          "isExpression": false,
          "value": "momReplaceReason"
        },
        "dataField": "momReplaceReason",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "更换原因",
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
        "resourceId": "momReturnTime_dae02197_bqkx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReturnTime_dae02197_bqkx",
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
          "path": "momReturnTime",
          "fullPath": "MomReturnTime",
          "isExpression": false,
          "value": "momReturnTime"
        },
        "dataField": "momReturnTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "预计还回时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momNumber_4130c9b2_q5ec",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_4130c9b2_q5ec",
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
        "caption": "更换/还回数量",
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
        "resourceId": "momRealReturnTime_c338f269_8lb5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRealReturnTime_c338f269_8lb5",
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
          "path": "momRealReturnTime",
          "fullPath": "MomRealReturnTime",
          "isExpression": false,
          "value": "momRealReturnTime"
        },
        "dataField": "momRealReturnTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "实际还回时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_a961503e_zci7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_a961503e_zci7",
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
          "path": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
          "fullPath": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName"
        },
        "dataField": "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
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
        "resourceId": "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_6c922d18_gasb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_6c922d18_gasb",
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
          "path": "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation",
          "fullPath": "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation"
        },
        "dataField": "momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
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
        "resourceId": "momCreateEdit_LastChangedBy_82c41195_v7m4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_82c41195_v7m4",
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
          "path": "momCreateEdit_LastChangedBy",
          "fullPath": "MomCreateEdit.LastChangedBy",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedBy"
        },
        "dataField": "momCreateEdit.lastChangedBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "经手人",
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
        "resourceId": "momPassOrNotPass_9adbeda7_z7m7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPassOrNotPass_9adbeda7_z7m7",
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
          "path": "momPassOrNotPass",
          "fullPath": "MomPassOrNotPass",
          "isExpression": false,
          "value": "momPassOrNotPass"
        },
        "dataField": "momPassOrNotPass",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "是否通过",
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
        "resourceId": "momWorkShopId_65f6c253_u422",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkShopId_65f6c253_u422",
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
          "path": "momWorkShopId",
          "fullPath": "MomWorkShopId",
          "isExpression": false,
          "value": "momWorkShopId"
        },
        "dataField": "momWorkShopId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "所属车间ID",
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
        "resourceId": "momProcessType_6212336e_zgb7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessType_6212336e_zgb7",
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
          "path": "momProcessType",
          "fullPath": "MomProcessType",
          "isExpression": false,
          "value": "momProcessType"
        },
        "dataField": "momProcessType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "处理类型",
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
        "updateOn": "change",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momProcessState_a0429698_dg5v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessState_a0429698_dg5v",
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
          "path": "momProcessState",
          "fullPath": "MomProcessState",
          "isExpression": false,
          "value": "momProcessState"
        },
        "dataField": "momProcessState",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "处理状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "待处理",
            "value": "0"
          },
          {
            "name": "已处理",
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
        "resourceId": "billStatus_BillState_f0bf3b7b_zk7y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "billStatus_BillState_f0bf3b7b_zk7y",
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
          "path": "billStatus_BillState",
          "fullPath": "BillStatus.BillState",
          "isExpression": false,
          "value": "billStatus_BillState"
        },
        "dataField": "billStatus.billState",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "制单",
            "value": "Billing"
          },
          {
            "name": "提交审批",
            "value": "SubmitApproval"
          },
          {
            "name": "审批通过",
            "value": "Approved"
          },
          {
            "name": "审批不通过",
            "value": "ApprovalNotPassed"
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
        "formatter": {
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "processInstance_ProcessInstance_9295df32_jqr9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processInstance_ProcessInstance_9295df32_jqr9",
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
          "path": "processInstance_ProcessInstance",
          "fullPath": "ProcessInstance.ProcessInstance",
          "isExpression": false,
          "value": "processInstance_ProcessInstance"
        },
        "dataField": "processInstance.processInstance",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "流程实例",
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
        "resourceId": "beforeReplacementBS_083062d8_x0kt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "beforeReplacementBS_083062d8_x0kt",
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
          "path": "beforeReplacementBS",
          "fullPath": "BeforeReplacementBS",
          "isExpression": false,
          "value": "beforeReplacementBS"
        },
        "dataField": "beforeReplacementBS",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "更换前唯一标识",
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
        "resourceId": "afterReplacementBS_556b85c6_76j8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "afterReplacementBS_556b85c6_76j8",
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
          "path": "afterReplacementBS",
          "fullPath": "AfterReplacementBS",
          "isExpression": false,
          "value": "afterReplacementBS"
        },
        "dataField": "afterReplacementBS",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "更换后唯一标识",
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
    "multiSelect": false,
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
            loadCommandName: 'Filter1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridViewProcess1',
        params: {
            procInstId: '{DATA~/#{data-grid-component}/processInstance/processInstance}'
        },
        paramDescriptions: {
            procInstId: { type: 'string' }
        }
    })
    public datagridViewProcess1(commandParam?: any): Observable<any> { return; }

}