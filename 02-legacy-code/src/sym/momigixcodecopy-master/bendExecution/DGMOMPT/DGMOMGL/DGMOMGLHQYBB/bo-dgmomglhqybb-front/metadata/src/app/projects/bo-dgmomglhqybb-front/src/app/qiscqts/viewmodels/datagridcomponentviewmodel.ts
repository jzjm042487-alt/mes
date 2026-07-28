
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
        "resourceId": "momWarehouseId_MomWarehouse_MomWarehouseName_b6265993_fn3g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouseId_MomWarehouse_MomWarehouseName_b6265993_fn3g",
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
          "path": "momWarehouseId_MomWarehouse_MomWarehouseName",
          "fullPath": "MomWarehouseId.MomWarehouse_MomWarehouseName",
          "isExpression": false,
          "value": "momWarehouseId_MomWarehouse_MomWarehouseName"
        },
        "dataField": "momWarehouseId.momWarehouse_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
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
        "resourceId": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_4b0ca5cc_nbrp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_4b0ca5cc_nbrp",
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
        "resourceId": "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_403bf76b_afqh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_403bf76b_afqh",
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
          "path": "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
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
        "resourceId": "momMaterialId_MomMaterialId_MomMaterialName_72523a75_aeuk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialName_72523a75_aeuk",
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
          "path": "momMaterialId_MomMaterialId_MomMaterialName",
          "fullPath": "MomMaterialId.MomMaterialId_MomMaterialName",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMaterialName"
        },
        "dataField": "momMaterialId.momMaterialId_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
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
        "resourceId": "momMaterialId_MomMaterialId_MomMaterialCode_4825534c_o25x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialCode_4825534c_o25x",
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
          "path": "momMaterialId_MomMaterialId_MomMaterialCode",
          "fullPath": "MomMaterialId.MomMaterialId_MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMaterialCode"
        },
        "dataField": "momMaterialId.momMaterialId_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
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
        "resourceId": "momMaterialId_MomMaterialId_MomSpecifications_8a886b6e_uweg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomSpecifications_8a886b6e_uweg",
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
          "path": "momMaterialId_MomMaterialId_MomSpecifications",
          "fullPath": "MomMaterialId.MomMaterialId_MomSpecifications",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomSpecifications"
        },
        "dataField": "momMaterialId.momMaterialId_MomSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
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
        "resourceId": "momMaterialId_MomMaterialId_MomMark_2aae92ff_q5az",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMark_2aae92ff_q5az",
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
          "path": "momMaterialId_MomMaterialId_MomMark",
          "fullPath": "MomMaterialId.MomMaterialId_MomMark",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMark"
        },
        "dataField": "momMaterialId.momMaterialId_MomMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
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
        "resourceId": "momInspectionCode_d0562b83_bgbq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_d0562b83_bgbq",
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
          "path": "momInspectionCode",
          "fullPath": "MomInspectionCode",
          "isExpression": false,
          "value": "momInspectionCode"
        },
        "dataField": "momInspectionCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检验编码",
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
        "resourceId": "momPeriodValidity_5864f435_zgoc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_5864f435_zgoc",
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
          "path": "momPeriodValidity",
          "fullPath": "MomPeriodValidity",
          "isExpression": false,
          "value": "momPeriodValidity"
        },
        "dataField": "momPeriodValidity",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "有效期",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momOverdueIdentification_b0ad2dfa_3sq2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOverdueIdentification_b0ad2dfa_3sq2",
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
          "path": "momOverdueIdentification",
          "fullPath": "MomOverdueIdentification",
          "isExpression": false,
          "value": "momOverdueIdentification"
        },
        "dataField": "momOverdueIdentification",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "超期标识",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未处理",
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
        "resourceId": "momOverdueDays_4911edb6_vioz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOverdueDays_4911edb6_vioz",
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
          "path": "momOverdueDays",
          "fullPath": "MomOverdueDays",
          "isExpression": false,
          "value": "momOverdueDays"
        },
        "dataField": "momOverdueDays",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "超期天数",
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
          "type": "custom",
          "customFormat": "(value, rowData) => {\r\n    if (rowData.momPeriodValidity != null) {\r\n        let totalDays, diffDate;\r\n        let myDate1 = new Date(rowData.momPeriodValidity); //有效期\r\n        let myDate2 = new Date(); //当前时间\r\n        diffDate = myDate1.getTime() - myDate2.getTime();\r\n        if (diffDate>0){ \r\n            return '';\r\n        }\r\n        totalDays = Math.floor(diffDate / (1000 * 3600 * 24));\r\n        return Math.abs(totalDays);\r\n    }\r\n    return '';\r\n}"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_LastChangedOn_3012f3f4_u2qs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_3012f3f4_u2qs",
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
          "path": "momCreateEdit_LastChangedOn",
          "fullPath": "MomCreateEdit.LastChangedOn",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedOn"
        },
        "dataField": "momCreateEdit.lastChangedOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "更新时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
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