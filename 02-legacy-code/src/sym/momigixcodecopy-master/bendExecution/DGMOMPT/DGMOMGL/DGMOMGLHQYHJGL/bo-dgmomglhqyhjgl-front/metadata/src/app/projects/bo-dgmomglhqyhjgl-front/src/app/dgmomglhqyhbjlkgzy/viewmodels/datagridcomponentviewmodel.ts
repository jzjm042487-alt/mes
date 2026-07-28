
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
        "resourceId": "id_dc2ec69a_55sw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "id_dc2ec69a_55sw",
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
          "path": "id",
          "fullPath": "ID",
          "isExpression": false,
          "value": "id"
        },
        "dataField": "id",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "主键",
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
        "resourceId": "version_66949638_iajm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "version_66949638_iajm",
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
          "path": "version",
          "fullPath": "Version",
          "isExpression": false,
          "value": "version"
        },
        "dataField": "version",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "版本",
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
        "resourceId": "momHJGLId_1a02c1b9_zruz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHJGLId_1a02c1b9_zruz",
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
          "path": "momHJGLId",
          "fullPath": "MomHJGLId.MomHJGLId",
          "isExpression": false,
          "value": "momHJGLId"
        },
        "dataField": "momHJGLId.momHJGLId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "烘机管理id",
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
        "resourceId": "momHJGLId_MomHJGLId_ID_eb4788b8_23ce",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHJGLId_MomHJGLId_ID_eb4788b8_23ce",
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
          "path": "momHJGLId_MomHJGLId_ID",
          "fullPath": "MomHJGLId.MomHJGLId_ID",
          "isExpression": false,
          "value": "momHJGLId_MomHJGLId_ID"
        },
        "dataField": "momHJGLId.momHJGLId_ID",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "主键",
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
        "resourceId": "momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79",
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
          "path": "momHJGLId_MomHJGLId_MomDryingMachineNumber",
          "fullPath": "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
          "isExpression": false,
          "value": "momHJGLId_MomHJGLId_MomDryingMachineNumber"
        },
        "dataField": "momHJGLId.momHJGLId_MomDryingMachineNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "烘机编号",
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
        "resourceId": "momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb",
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
        "resourceId": "momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44",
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
          "path": "momHJGLId_MomHJGLId_MomDryingMachineType",
          "fullPath": "MomHJGLId.MomHJGLId_MomDryingMachineType",
          "isExpression": false,
          "value": "momHJGLId_MomHJGLId_MomDryingMachineType"
        },
        "dataField": "momHJGLId.momHJGLId_MomDryingMachineType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "烘机类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "常规",
            "value": "0"
          },
          {
            "name": "核电",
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_794967ec_wtlf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_794967ec_wtlf",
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
          "path": "momInventoryId",
          "fullPath": "MomInventoryId.MomInventoryId",
          "isExpression": false,
          "value": "momInventoryId"
        },
        "dataField": "momInventoryId.momInventoryId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库存明细id",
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
        "resourceId": "momInventoryId_MomInventoryId_ID_22f10d7e_spst",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_ID_22f10d7e_spst",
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
          "path": "momInventoryId_MomInventoryId_ID",
          "fullPath": "MomInventoryId.MomInventoryId_ID",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_ID"
        },
        "dataField": "momInventoryId.momInventoryId_ID",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "主键",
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
        "resourceId": "momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz",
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
          "path": "momInventoryId_MomInventoryId_MomPhysicallnventory",
          "fullPath": "MomInventoryId.MomInventoryId_MomPhysicallnventory",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomPhysicallnventory"
        },
        "dataField": "momInventoryId.momInventoryId_MomPhysicallnventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实物库存",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm",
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
          "path": "momInventoryId_MomInventoryId_MomMaterialId",
          "fullPath": "MomInventoryId.MomInventoryId_MomMaterialId",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomMaterialId"
        },
        "dataField": "momInventoryId.momInventoryId_MomMaterialId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料信息id",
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
        "resourceId": "momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5",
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
          "path": "momInventoryId_MomInventoryId_MomGoodsAllocationId",
          "fullPath": "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomGoodsAllocationId"
        },
        "dataField": "momInventoryId.momInventoryId_MomGoodsAllocationId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位id",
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
        "resourceId": "momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna",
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
          "path": "momInventoryId_MomInventoryId_MomInspectionCode",
          "fullPath": "MomInventoryId.MomInventoryId_MomInspectionCode",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomInspectionCode"
        },
        "dataField": "momInventoryId.momInventoryId_MomInspectionCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检验编码",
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
        "resourceId": "momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k",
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
          "path": "momInventoryId_MomInventoryId_MomPeriodValidity",
          "fullPath": "MomInventoryId.MomInventoryId_MomPeriodValidity",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomPeriodValidity"
        },
        "dataField": "momInventoryId.momInventoryId_MomPeriodValidity",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "有效期",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf",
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
          "path": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
          "fullPath": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"
        },
        "dataField": "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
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
        "resourceId": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh",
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
          "path": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
          "fullPath": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"
        },
        "dataField": "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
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
        "resourceId": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li",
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
          "path": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
          "fullPath": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark"
        },
        "dataField": "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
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
        "resourceId": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f",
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
          "path": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
          "fullPath": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"
        },
        "dataField": "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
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
        "resourceId": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l",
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
          "path": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
          "fullPath": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
          "isExpression": false,
          "value": "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit"
        },
        "dataField": "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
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
        "resourceId": "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r",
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
        "resourceId": "momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momEmployeeId_6f2af5fd_jkld",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_6f2af5fd_jkld",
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
          "path": "momEmployeeId",
          "fullPath": "MomEmployeeId.MomEmployeeId",
          "isExpression": false,
          "value": "momEmployeeId"
        },
        "dataField": "momEmployeeId.momEmployeeId",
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
        "resourceId": "momEmployeeId_MomEmployeeId_ID_1e847470_bwac",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_MomEmployeeId_ID_1e847470_bwac",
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
          "path": "momEmployeeId_MomEmployeeId_ID",
          "fullPath": "MomEmployeeId.MomEmployeeId_ID",
          "isExpression": false,
          "value": "momEmployeeId_MomEmployeeId_ID"
        },
        "dataField": "momEmployeeId.momEmployeeId_ID",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "ID",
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
        "resourceId": "momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3",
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
          "path": "momEmployeeId_MomEmployeeId_Code",
          "fullPath": "MomEmployeeId.MomEmployeeId_Code",
          "isExpression": false,
          "value": "momEmployeeId_MomEmployeeId_Code"
        },
        "dataField": "momEmployeeId.momEmployeeId_Code",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "编号",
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
        "resourceId": "momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia",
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
          "path": "momEmployeeId_MomEmployeeId_Name",
          "fullPath": "MomEmployeeId.MomEmployeeId_Name",
          "isExpression": false,
          "value": "momEmployeeId_MomEmployeeId_Name"
        },
        "dataField": "momEmployeeId.momEmployeeId_Name",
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
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_9b7d73e4_2xcs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_9b7d73e4_2xcs",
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
          "path": "momCreateEdit",
          "fullPath": "MomCreateEdit",
          "isExpression": false,
          "value": "momCreateEdit"
        },
        "dataField": "momCreateEdit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "数据新增和更新的人和时间",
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
        "resourceId": "momDataState_05b9b511_s22g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDataState_05b9b511_s22g",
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
          "path": "momDataState",
          "fullPath": "MomDataState",
          "isExpression": false,
          "value": "momDataState"
        },
        "dataField": "momDataState",
        "dataType": "boolean",
        "multiLanguage": false,
        "caption": "数据状态(0:有效，1:无效)",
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
        "updateOn": "change",
        "formatter": {
          "type": "boolean",
          "trueText": "是",
          "falseText": "否"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_6b44afb3_h4zh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_6b44afb3_h4zh",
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
          "path": "momMigrationTaskId",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId",
          "isExpression": false,
          "value": "momMigrationTaskId"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "移库任务主表Id",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_ID",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_ID",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_ID"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_ID",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "主键",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomExecutionStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "执行状态 (0: 未开始 1：执行中 2：已完成）",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未开始",
            "value": "0"
          },
          {
            "name": "执行中",
            "value": "1"
          },
          {
            "name": "已完成",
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomTansferTime",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomTansferTime",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomTansferTime"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomTansferTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "移库时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomTaskTime",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomTaskTime",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomTaskTime"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomTaskTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "任务时间",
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomEmployeeld",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "申请人",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomGenerationMethod",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "生成方式 (0: 手动生成 1：自动生成）",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "手动生成",
            "value": "0"
          },
          {
            "name": "自动生成",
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomTaskNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "任务编号",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomWarehouseId",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "作业仓库",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomBakingTime",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomBakingTime",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomBakingTime"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomBakingTime",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "烘焙时间",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomBakingTemperature",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "烘焙温度",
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
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "总烘焙量",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "待烘焙量",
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo",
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
          "path": "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails",
          "fullPath": "MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails",
          "isExpression": false,
          "value": "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails"
        },
        "dataField": "momMigrationTaskId.momMigrationTaskId_MomBakingDetails",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "烘焙明细",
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
        "resourceId": "momBakingStatus_a66717e1_6khh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingStatus_a66717e1_6khh",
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
          "path": "momBakingStatus",
          "fullPath": "MomBakingStatus",
          "isExpression": false,
          "value": "momBakingStatus"
        },
        "dataField": "momBakingStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "烘焙状态（郭老板，烘焙执行app用）",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "待烘焙",
            "value": "0"
          },
          {
            "name": "烘焙中",
            "value": "1"
          },
          {
            "name": "停炉中",
            "value": "2"
          },
          {
            "name": "保温中",
            "value": "3"
          },
          {
            "name": "已结束",
            "value": "4"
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
        "resourceId": "momBakingStartTime_f665732b_7pvm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingStartTime_f665732b_7pvm",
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
          "path": "momBakingStartTime",
          "fullPath": "MomBakingStartTime",
          "isExpression": false,
          "value": "momBakingStartTime"
        },
        "dataField": "momBakingStartTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "烘焙开始时间（郭老板，烘焙执行app用）",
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
        "resourceId": "momBakingEndTime_a17aa565_bqtu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingEndTime_a17aa565_bqtu",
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
          "path": "momBakingEndTime",
          "fullPath": "MomBakingEndTime",
          "isExpression": false,
          "value": "momBakingEndTime"
        },
        "dataField": "momBakingEndTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "烘焙结束时间（郭老板，烘焙执行app用）",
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
        "resourceId": "momBWStartTime_5b2f7a2d_zve0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBWStartTime_5b2f7a2d_zve0",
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
          "path": "momBWStartTime",
          "fullPath": "MomBWStartTime",
          "isExpression": false,
          "value": "momBWStartTime"
        },
        "dataField": "momBWStartTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "保温开始时间（郭老板，烘焙执行app用）",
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
        "resourceId": "momMaxBWTime_7977ac46_golj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaxBWTime_7977ac46_golj",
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
          "path": "momMaxBWTime",
          "fullPath": "MomMaxBWTime",
          "isExpression": false,
          "value": "momMaxBWTime"
        },
        "dataField": "momMaxBWTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "最大保温时间（郭老板，烘焙执行app用）",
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
        "resourceId": "momMaxFurnacesNum_09009124_wq7m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaxFurnacesNum_09009124_wq7m",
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
          "path": "momMaxFurnacesNum",
          "fullPath": "MomMaxFurnacesNum",
          "isExpression": false,
          "value": "momMaxFurnacesNum"
        },
        "dataField": "momMaxFurnacesNum",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "最大装炉量（郭老板，烘焙执行app用）",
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
        "resourceId": "momActualFurnacesNum_39c43cd9_isu3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momActualFurnacesNum_39c43cd9_isu3",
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
          "path": "momActualFurnacesNum",
          "fullPath": "MomActualFurnacesNum",
          "isExpression": false,
          "value": "momActualFurnacesNum"
        },
        "dataField": "momActualFurnacesNum",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实际装炉量（郭老板，烘焙执行app用）",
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
        "resourceId": "momType_ad7d6a3e_i78x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momType_ad7d6a3e_i78x",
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
          "path": "momType",
          "fullPath": "MomType",
          "isExpression": false,
          "value": "momType"
        },
        "dataField": "momType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "数据区分（列表过滤用-----正常烘焙）",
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