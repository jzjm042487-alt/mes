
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
        "resourceId": "id_4efb3d65_fipi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "id_4efb3d65_fipi",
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
        "resourceId": "version_9cf5ada2_ulnu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "version_9cf5ada2_ulnu",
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
        "resourceId": "momApplicant_1f2c4c93_h10y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momApplicant_1f2c4c93_h10y",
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
          "path": "momApplicant",
          "fullPath": "MomApplicant",
          "isExpression": false,
          "value": "momApplicant"
        },
        "dataField": "momApplicant",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momAssignmentGroup_ad510733_00cc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAssignmentGroup_ad510733_00cc",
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
          "path": "momAssignmentGroup",
          "fullPath": "MomAssignmentGroup",
          "isExpression": false,
          "value": "momAssignmentGroup"
        },
        "dataField": "momAssignmentGroup",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "所属作业组",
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
        "resourceId": "momDocumentStatus_e509b989_1s1d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentStatus_e509b989_1s1d",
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
          "path": "momDocumentStatus",
          "fullPath": "MomDocumentStatus",
          "isExpression": false,
          "value": "momDocumentStatus"
        },
        "dataField": "momDocumentStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "单据状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "已完成",
            "value": "0"
          },
          {
            "name": "待出库",
            "value": "1"
          },
          {
            "name": "借出待还回",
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
        "resourceId": "momDocumentTime_4a0ea59b_2ot1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentTime_4a0ea59b_2ot1",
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
          "path": "momDocumentTime",
          "fullPath": "MomDocumentTime",
          "isExpression": false,
          "value": "momDocumentTime"
        },
        "dataField": "momDocumentTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "单据时间",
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
        "resourceId": "momDocumentType_c223ff15_arfd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentType_c223ff15_arfd",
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
          "path": "momDocumentType",
          "fullPath": "MomDocumentType",
          "isExpression": false,
          "value": "momDocumentType"
        },
        "dataField": "momDocumentType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "单据类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "入库",
            "value": "0"
          },
          {
            "name": "出库",
            "value": "1"
          },
          {
            "name": "借用申请",
            "value": "2"
          },
          {
            "name": "换新",
            "value": "3"
          },
          {
            "name": "申请出库",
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
        "resourceId": "momHandledBy_da8f8545_0n29",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHandledBy_da8f8545_0n29",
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
          "path": "momHandledBy",
          "fullPath": "MomHandledBy",
          "isExpression": false,
          "value": "momHandledBy"
        },
        "dataField": "momHandledBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "经手人",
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
        "resourceId": "momNumber_dbd33155_ur1x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_dbd33155_ur1x",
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
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单据编号",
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
        "resourceId": "momProcessName_006344d5_ctgg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessName_006344d5_ctgg",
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
          "path": "momProcessName",
          "fullPath": "MomProcessName",
          "isExpression": false,
          "value": "momProcessName"
        },
        "dataField": "momProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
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
        "resourceId": "momWareHouseID_b5867b1a_isz8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWareHouseID_b5867b1a_isz8",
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
          "path": "momWareHouseID",
          "fullPath": "MomWareHouseID",
          "isExpression": false,
          "value": "momWareHouseID"
        },
        "dataField": "momWareHouseID",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "出入库仓库(仓库信息 的ID)",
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
        "resourceId": "momWorkShopId_54830d37_g9vf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkShopId_54830d37_g9vf",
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
        "caption": "数据所属车间",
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
        "resourceId": "momNotes_f48c12fe_1co7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_f48c12fe_1co7",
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
        "resourceId": "momIssuedBy_cece8d38_6aes",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIssuedBy_cece8d38_6aes",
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
          "path": "momIssuedBy",
          "fullPath": "MomIssuedBy",
          "isExpression": false,
          "value": "momIssuedBy"
        },
        "dataField": "momIssuedBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "发放人",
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
        "resourceId": "momWareHouseName_99af2225_dfy2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWareHouseName_99af2225_dfy2",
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
          "path": "momWareHouseName",
          "fullPath": "MomWareHouseName",
          "isExpression": false,
          "value": "momWareHouseName"
        },
        "dataField": "momWareHouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "出入库仓库名称",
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
        "resourceId": "momDataState_5c90a7cb_ro7n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDataState_5c90a7cb_ro7n",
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
        "resourceId": "momReviewer_69fbbf5f_3ffs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReviewer_69fbbf5f_3ffs",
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
          "path": "momReviewer",
          "fullPath": "MomReviewer",
          "isExpression": false,
          "value": "momReviewer"
        },
        "dataField": "momReviewer",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "审核人",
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
        "resourceId": "momCreateEdit_CreatedBy_1b1b6357_49kb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_1b1b6357_49kb",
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
          "path": "momCreateEdit_CreatedBy",
          "fullPath": "MomCreateEdit.CreatedBy",
          "isExpression": false,
          "value": "momCreateEdit_CreatedBy"
        },
        "dataField": "momCreateEdit.createdBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "创建人",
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
        "resourceId": "momCreateEdit_CreatedOn_1b1b6357_qe2o",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_1b1b6357_qe2o",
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
        "caption": "创建时间",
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
        "resourceId": "momCreateEdit_LastChangedBy_1b1b6357_nwpe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_1b1b6357_nwpe",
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
        "caption": "最后修改人",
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
        "resourceId": "momCreateEdit_LastChangedOn_1b1b6357_o0y1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_1b1b6357_o0y1",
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
        "caption": "最后修改时间",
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
        "resourceId": "momType_095d2771_qprh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momType_095d2771_qprh",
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
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "类型（0：工具工装 1：劳保）",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "工具工装",
            "value": "0"
          },
          {
            "name": "劳保",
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
        "resourceId": "billStatus_BillState_f519107a_zwwu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "billStatus_BillState_f519107a_zwwu",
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
        "resizeable": true,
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
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "processInstance_ProcessInstance_3ae1f902_75t3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processInstance_ProcessInstance_3ae1f902_75t3",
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