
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
        "resourceId": "momOutCode_88bff518_n9ly",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOutCode_88bff518_n9ly",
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
          "path": "momOutCode",
          "fullPath": "MomOutCode",
          "isExpression": false,
          "value": "momOutCode"
        },
        "dataField": "momOutCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单据编号",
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
        "resourceId": "momDocumentTime_8df074cb_gcle",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentTime_8df074cb_gcle",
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
        "resourceId": "momWarehouseId_MomWarehouseId_MomWarehouseName_7731cc9b_kfis",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouseId_MomWarehouseId_MomWarehouseName_7731cc9b_kfis",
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
          "path": "momWarehouseId_MomWarehouseId_MomWarehouseName",
          "fullPath": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momWarehouseId_MomWarehouseId_MomWarehouseName"
        },
        "dataField": "momWarehouseId.momWarehouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "出库仓库",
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
        "resourceId": "momDocumentState_620964b3_b86u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDocumentState_620964b3_b86u",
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
          "path": "momDocumentState",
          "fullPath": "MomDocumentState",
          "isExpression": false,
          "value": "momDocumentState"
        },
        "dataField": "momDocumentState",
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
            "name": "存草稿",
            "value": "1"
          },
          {
            "name": "已红冲",
            "value": "2"
          },
          {
            "name": "待出库",
            "value": "3"
          },
          {
            "value": "4",
            "name": "待入库"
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
        "resourceId": "momProductionPlan_MomProductionPlan_momJobNumber_8f643978_4rzc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momJobNumber_8f643978_4rzc",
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
          "path": "momProductionPlan_MomProductionPlan_momJobNumber",
          "fullPath": "MomProductionPlan.MomProductionPlan_momJobNumber",
          "isExpression": false,
          "value": "momProductionPlan_MomProductionPlan_momJobNumber"
        },
        "dataField": "momProductionPlan.momProductionPlan_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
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
        "resourceId": "momProductionPlan_MomProductionPlan_momPartsDrawingName_e79daf77_gvoh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momPartsDrawingName_e79daf77_gvoh",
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
          "path": "momProductionPlan_MomProductionPlan_momPartsDrawingName",
          "fullPath": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
          "isExpression": false,
          "value": "momProductionPlan_MomProductionPlan_momPartsDrawingName"
        },
        "dataField": "momProductionPlan.momProductionPlan_momPartsDrawingName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件名称",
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
        "resourceId": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b0492c93_jo7v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b0492c93_jo7v",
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
          "path": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
          "fullPath": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momProductionPlan_MomProductionPlan_momPartsDrawingNumber"
        },
        "dataField": "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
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
        "resourceId": "momPartNumber_de27d2b0_qfr6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartNumber_de27d2b0_qfr6",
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
          "path": "momPartNumber",
          "fullPath": "MomPartNumber",
          "isExpression": false,
          "value": "momPartNumber"
        },
        "dataField": "momPartNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件编号",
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
        "resourceId": "momPartName_c642cf8c_nc9v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartName_c642cf8c_nc9v",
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
          "path": "momPartName",
          "fullPath": "MomPartName",
          "isExpression": false,
          "value": "momPartName"
        },
        "dataField": "momPartName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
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
        "resourceId": "momPartDrawingNumber_a54c533b_rq2n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartDrawingNumber_a54c533b_rq2n",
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
          "path": "momPartDrawingNumber",
          "fullPath": "MomPartDrawingNumber",
          "isExpression": false,
          "value": "momPartDrawingNumber"
        },
        "dataField": "momPartDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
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
        "resourceId": "momMaterialQuality_fc715f9c_iecd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialQuality_fc715f9c_iecd",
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
          "path": "momMaterialQuality",
          "fullPath": "MomMaterialQuality",
          "isExpression": false,
          "value": "momMaterialQuality"
        },
        "dataField": "momMaterialQuality",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质",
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
        "resourceId": "momSpecifications_1563fea8_dyq0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecifications_1563fea8_dyq0",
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
          "path": "momSpecifications",
          "fullPath": "MomSpecifications",
          "isExpression": false,
          "value": "momSpecifications"
        },
        "dataField": "momSpecifications",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momWeight_696213a8_q2xo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWeight_696213a8_q2xo",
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
          "path": "momWeight",
          "fullPath": "MomWeight",
          "isExpression": false,
          "value": "momWeight"
        },
        "dataField": "momWeight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "重量",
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
        "resourceId": "momNumber_a5215cc9_nz5x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_a5215cc9_nz5x",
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
        "caption": "出库数量",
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
        "resourceId": "momGoodsAllocation_545a01e9_9nkn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_545a01e9_9nkn",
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
          "path": "momGoodsAllocation",
          "fullPath": "MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocation"
        },
        "dataField": "momGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "出库货位",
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
        "resourceId": "momlnOrOutBoundTime_a1050108_x07x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momlnOrOutBoundTime_a1050108_x07x",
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
          "path": "momlnOrOutBoundTime",
          "fullPath": "MomlnOrOutBoundTime",
          "isExpression": false,
          "value": "momlnOrOutBoundTime"
        },
        "dataField": "momlnOrOutBoundTime",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "出库时间",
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
        "resourceId": "momHandledBy_MomHandledBy_Name_29bb4aa5_y6gk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHandledBy_MomHandledBy_Name_29bb4aa5_y6gk",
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
          "path": "momHandledBy_MomHandledBy_Name",
          "fullPath": "MomHandledBy.MomHandledBy_Name",
          "isExpression": false,
          "value": "momHandledBy_MomHandledBy_Name"
        },
        "dataField": "momHandledBy.momHandledBy_Name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "经办人",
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
        "resourceId": "momNotes_338eaacc_4gu1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_338eaacc_4gu1",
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

    @NgCommand({
        name: 'datagridcomponentviewmodelopenDialog1',
        params: {
            config: '{"width":"1200","height":"800","cancelChanges":true,"title":""}',
            modalId: 'modalcontainer_6126',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

}