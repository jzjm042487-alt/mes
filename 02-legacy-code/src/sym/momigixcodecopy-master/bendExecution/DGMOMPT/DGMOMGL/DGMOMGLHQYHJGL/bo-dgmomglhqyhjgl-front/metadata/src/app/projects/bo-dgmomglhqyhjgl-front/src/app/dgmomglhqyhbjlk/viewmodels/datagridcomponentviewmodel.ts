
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
        "resourceId": "momHJGLId_MomHJGLId_MomDryingMachineName_7b7e053a_rs10",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHJGLId_MomHJGLId_MomDryingMachineName_7b7e053a_rs10",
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
          "path": "momHJGLId_MomHJGLId_MomDryingMachineName",
          "fullPath": "MomHJGLId.MomHJGLId_MomDryingMachineName",
          "isExpression": false,
          "value": "momHJGLId_MomHJGLId_MomDryingMachineName"
        },
        "dataField": "momHJGLId.momHJGLId_MomDryingMachineName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "烘机名称",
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
        "resourceId": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode_b44c3e8c_l75t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode_b44c3e8c_l75t",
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
          "path": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode",
          "fullPath": "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialCode",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode"
        },
        "dataField": "momInventoryId.momInventoryId_MomMaterialId_MomMaterialCode",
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
        "resourceId": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName_278fc16c_tbtp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName_278fc16c_tbtp",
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
          "path": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName",
          "fullPath": "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialName",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName"
        },
        "dataField": "momInventoryId.momInventoryId_MomMaterialId_MomMaterialName",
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
        "resourceId": "momInventoryId_MomInventoryId_MomMaterialId_MomMark_e6bdf0dc_zic1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomMaterialId_MomMark_e6bdf0dc_zic1",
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
          "path": "momInventoryId_MomInventoryId_MomMaterialId_MomMark",
          "fullPath": "MomInventoryId.MomInventoryId_MomMaterialId_MomMark",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomMaterialId_MomMark"
        },
        "dataField": "momInventoryId.momInventoryId_MomMaterialId_MomMark",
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
        "resourceId": "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications_e9042099_cwzt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications_e9042099_cwzt",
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
          "path": "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications",
          "fullPath": "MomInventoryId.MomInventoryId_MomMaterialId_MomSpecifications",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications"
        },
        "dataField": "momInventoryId.momInventoryId_MomMaterialId_MomSpecifications",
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
        "resourceId": "momInspectionCode_a7975dd4_yxox",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_a7975dd4_yxox",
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
        "resourceId": "momInventoryId_MomInventoryId_MomMaterialId_MomUnit_1bbd059e_u7n6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomMaterialId_MomUnit_1bbd059e_u7n6",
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
          "path": "momInventoryId_MomInventoryId_MomMaterialId_MomUnit",
          "fullPath": "MomInventoryId.MomInventoryId_MomMaterialId_MomUnit",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomMaterialId_MomUnit"
        },
        "dataField": "momInventoryId.momInventoryId_MomMaterialId_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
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
        "resourceId": "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_b733fefb_hpzm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_b733fefb_hpzm",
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
          "path": "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation",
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
        "resourceId": "momInventoryId_MomInventoryId_MomStartBakingTime_2c4e4aeb_94yj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomStartBakingTime_2c4e4aeb_94yj",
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
          "path": "momInventoryId_MomInventoryId_MomStartBakingTime",
          "fullPath": "MomInventoryId.MomInventoryId_MomStartBakingTime",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomStartBakingTime"
        },
        "dataField": "momInventoryId.momInventoryId_MomStartBakingTime",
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
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomEndBakingTime_d9d3c7fe_gq17",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomEndBakingTime_d9d3c7fe_gq17",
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
          "path": "momInventoryId_MomInventoryId_MomEndBakingTime",
          "fullPath": "MomInventoryId.MomInventoryId_MomEndBakingTime",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomEndBakingTime"
        },
        "dataField": "momInventoryId.momInventoryId_MomEndBakingTime",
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
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momBakingNumber_6b211d32_ko3s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingNumber_6b211d32_ko3s",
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
          "path": "momBakingNumber",
          "fullPath": "MomBakingNumber",
          "isExpression": false,
          "value": "momBakingNumber"
        },
        "dataField": "momBakingNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "烘焙数量",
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
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momBakingCount_aa6de294_te3j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingCount_aa6de294_te3j",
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
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomActualMinTemp_110019be_4741",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomActualMinTemp_110019be_4741",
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
          "path": "momInventoryId_MomInventoryId_MomActualMinTemp",
          "fullPath": "MomInventoryId.MomInventoryId_MomActualMinTemp",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomActualMinTemp"
        },
        "dataField": "momInventoryId.momInventoryId_MomActualMinTemp",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实际最低温度",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomActualMaxTemp_4c4d2d18_c116",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomActualMaxTemp_4c4d2d18_c116",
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
          "path": "momInventoryId_MomInventoryId_MomActualMaxTemp",
          "fullPath": "MomInventoryId.MomInventoryId_MomActualMaxTemp",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomActualMaxTemp"
        },
        "dataField": "momInventoryId.momInventoryId_MomActualMaxTemp",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实际最高温度",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomReachTempTime_effaf34b_p3do",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomReachTempTime_effaf34b_p3do",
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
          "path": "momInventoryId_MomInventoryId_MomReachTempTime",
          "fullPath": "MomInventoryId.MomInventoryId_MomReachTempTime",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomReachTempTime"
        },
        "dataField": "momInventoryId.momInventoryId_MomReachTempTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "达到温度时间",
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
      },
      {
        "type": "GridField",
        "resourceId": "momEmployeeId_MomEmployeeId_Name_74273ca4_bhxa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_MomEmployeeId_Name_74273ca4_bhxa",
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
          "path": "momEmployeeId_MomEmployeeId_Name",
          "fullPath": "MomEmployeeId.MomEmployeeId_Name",
          "isExpression": false,
          "value": "momEmployeeId_MomEmployeeId_Name"
        },
        "dataField": "momEmployeeId.momEmployeeId_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "操作人",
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
        "resourceId": "momCreateEdit_CreatedOn_5dffa7b5_2kma",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_5dffa7b5_2kma",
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
          "path": "momCreateEdit_CreatedOn",
          "fullPath": "MomCreateEdit.CreatedOn",
          "isExpression": false,
          "value": "momCreateEdit_CreatedOn"
        },
        "dataField": "momCreateEdit.createdOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "记录操作时间",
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