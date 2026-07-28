
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Externalcontainer2057dgmomglsymkcmxDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "externalcontainer_2057_dgmomglsymkcmx_dataGrid",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomMaterialCode_bab598da_s8fy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialCode_bab598da_s8fy",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomMaterialName_fdbf8a89_kcbw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialName_fdbf8a89_kcbw",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momInspectionCode_3ff0796e_2ro8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_3ff0796e_2ro8",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomSpecifications_13417c10_28h9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomSpecifications_13417c10_28h9",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomMark_4ab52713_aaze",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMark_4ab52713_aaze",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomUnit_00ef83a8_omb1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomUnit_00ef83a8_omb1",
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
          "path": "momMaterialId_MomMaterialId_MomUnit",
          "fullPath": "MomMaterialId.MomMaterialId_MomUnit",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomUnit"
        },
        "dataField": "momMaterialId.momMaterialId_MomUnit",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momPhysicallnventory_3ad243b1_cl8r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPhysicallnventory_3ad243b1_cl8r",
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
          "path": "momPhysicallnventory",
          "fullPath": "MomPhysicallnventory",
          "isExpression": false,
          "value": "momPhysicallnventory"
        },
        "dataField": "momPhysicallnventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实物库存",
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
          "type": "number",
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_72fcc8c2_fj7b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_72fcc8c2_fj7b",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momStartBakingTime_dd27dd06_4k2w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momStartBakingTime_dd27dd06_4k2w",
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
          "path": "momStartBakingTime",
          "fullPath": "MomStartBakingTime",
          "isExpression": false,
          "value": "momStartBakingTime"
        },
        "dataField": "momStartBakingTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "开始烘焙时间",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momEndBakingTime_9b9169c5_9xwm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEndBakingTime_9b9169c5_9xwm",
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
          "path": "momEndBakingTime",
          "fullPath": "MomEndBakingTime",
          "isExpression": false,
          "value": "momEndBakingTime"
        },
        "dataField": "momEndBakingTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "完成烘焙时间",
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
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momBakingCount_3933c652_5irt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingCount_3933c652_5irt",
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
          "path": "momBakingCount",
          "fullPath": "MomBakingCount",
          "isExpression": false,
          "value": "momBakingCount"
        },
        "dataField": "momBakingCount",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "烘焙次数",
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
          "type": "number",
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_momPeriodValidity_8dc4efe1_1ija",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_8dc4efe1_1ija",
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