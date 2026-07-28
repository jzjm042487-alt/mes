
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
        "resourceId": "momReplaceReturnState_68fe6892_kc7o",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplaceReturnState_68fe6892_kc7o",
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
            "name": "更换",
            "value": "0"
          },
          {
            "name": "归还",
            "value": "1"
          },
          {
            "name": "报废",
            "value": "2"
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
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialCode_818670c2_ovvu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialCode_818670c2_ovvu",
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
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialName_acd08c61_s7nd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialName_acd08c61_s7nd",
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
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialType_4109cd00_lnn1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialType_4109cd00_lnn1",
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
        "resourceId": "momToolinaId_MomToolinaId_MomModelNumber_16f49e07_x4t1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomModelNumber_16f49e07_x4t1",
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
        "resourceId": "momToolinaId_MomToolinaId_MomSpecification_ef05ba3b_ukvx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomSpecification_ef05ba3b_ukvx",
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
        "resourceId": "momToolinaId_MomToolinaId_MomType_1c4c6ead_sgg3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomType_1c4c6ead_sgg3",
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
        "resourceId": "momToolinaId_MomToolinaId_MomUnit_14529932_g5gi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomUnit_14529932_g5gi",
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
        "resourceId": "momReplacementTime_d0011838_cla7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplacementTime_d0011838_cla7",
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
        "resourceId": "momReplacement_94e47059_e4d5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplacement_94e47059_e4d5",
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
        "resourceId": "momReplaceReason_3c6d6a8a_bdsx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReplaceReason_3c6d6a8a_bdsx",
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
        "resourceId": "momReturnTime_50dd3d72_v6ny",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReturnTime_50dd3d72_v6ny",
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
        "resourceId": "momNumber_e4fd2d38_emuu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_e4fd2d38_emuu",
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
        "resourceId": "momRealReturnTime_168b656a_zede",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momRealReturnTime_168b656a_zede",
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
        "resourceId": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_42a8e00e_ej1a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_42a8e00e_ej1a",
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
        "resourceId": "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName_044c4868_syua",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName_044c4868_syua",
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
          "path": "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName",
          "fullPath": "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
          "isExpression": false,
          "value": "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName"
        },
        "dataField": "momGoodSalLocationId.momGoodSalLocationId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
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
        "resourceId": "momPassOrNotPass_9f23b5cb_lduh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPassOrNotPass_9f23b5cb_lduh",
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
        "caption": "是否通过（0：通过 1：不通过）",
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
        "resourceId": "momProcessType_1934aedb_pfhf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessType_1934aedb_pfhf",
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
        "caption": "处理类型（0：报废 1：维修）",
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
        "resourceId": "momProcessState_a24759a8_ycqy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessState_a24759a8_ycqy",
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
        "resizeable": true,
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
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momProcessUser_MomProcessUser_Name_5fdf273d_6ehb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessUser_MomProcessUser_Name_5fdf273d_6ehb",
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
          "path": "momProcessUser_MomProcessUser_Name",
          "fullPath": "MomProcessUser.MomProcessUser_Name",
          "isExpression": false,
          "value": "momProcessUser_MomProcessUser_Name"
        },
        "dataField": "momProcessUser.momProcessUser_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "名称",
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

}