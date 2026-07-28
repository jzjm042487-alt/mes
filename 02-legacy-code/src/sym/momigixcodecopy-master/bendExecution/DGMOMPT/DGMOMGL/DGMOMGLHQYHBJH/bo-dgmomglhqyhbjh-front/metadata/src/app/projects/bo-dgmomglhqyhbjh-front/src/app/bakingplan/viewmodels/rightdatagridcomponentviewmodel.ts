
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class RightDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglhqyhbjhmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public right_data_gridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "right-data-grid": {
    "type": "DataGrid",
    "resourceId": "right-data-grid",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "right-data-grid",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momProductionOrderId_MomProductionOrderId_momJobNumber_cef10866_g8si",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionOrderId_MomProductionOrderId_momJobNumber_cef10866_g8si",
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
          "path": "momProductionOrderId_MomProductionOrderId_momJobNumber",
          "fullPath": "MomProductionOrderId.MomProductionOrderId_momJobNumber",
          "isExpression": false,
          "value": "momProductionOrderId_MomProductionOrderId_momJobNumber"
        },
        "dataField": "momProductionOrderId.momProductionOrderId_momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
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
        "resourceId": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_22065a43_50ua",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_22065a43_50ua",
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
          "path": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
          "fullPath": "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber"
        },
        "dataField": "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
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
        "resourceId": "momMaterialID_MomMaterialID_MomMark_2e03a651_g9jr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomMark_2e03a651_g9jr",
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
          "path": "momMaterialID_MomMaterialID_MomMark",
          "fullPath": "MomMaterialID.MomMaterialID_MomMark",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomMark"
        },
        "dataField": "momMaterialID.momMaterialID_MomMark",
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
        "resourceId": "momMaterialID_MomMaterialID_MomSpecifications_f9e8c692_30sk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomSpecifications_f9e8c692_30sk",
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
          "path": "momMaterialID_MomMaterialID_MomSpecifications",
          "fullPath": "MomMaterialID.MomMaterialID_MomSpecifications",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomSpecifications"
        },
        "dataField": "momMaterialID.momMaterialID_MomSpecifications",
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
        "resourceId": "momMaterialID_MomMaterialID_MomMaterialName_61e01e1b_vtkm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomMaterialName_61e01e1b_vtkm",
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
          "path": "momMaterialID_MomMaterialID_MomMaterialName",
          "fullPath": "MomMaterialID.MomMaterialID_MomMaterialName",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomMaterialName"
        },
        "dataField": "momMaterialID.momMaterialID_MomMaterialName",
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
        "resourceId": "momMaterialID_MomMaterialID_MomMaterialCode_bc790af8_c7wp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomMaterialCode_bc790af8_c7wp",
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
          "path": "momMaterialID_MomMaterialID_MomMaterialCode",
          "fullPath": "MomMaterialID.MomMaterialID_MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomMaterialCode"
        },
        "dataField": "momMaterialID.momMaterialID_MomMaterialCode",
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
        "resourceId": "momMaterialID_MomMaterialID_MomUnit_3b750eea_9t2h",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialID_MomMaterialID_MomUnit_3b750eea_9t2h",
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
          "path": "momMaterialID_MomMaterialID_MomUnit",
          "fullPath": "MomMaterialID.MomMaterialID_MomUnit",
          "isExpression": false,
          "value": "momMaterialID_MomMaterialID_MomUnit"
        },
        "dataField": "momMaterialID.momMaterialID_MomUnit",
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
        "resourceId": "momNumber_ea82bf2e_8ip2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_ea82bf2e_8ip2",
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
        "caption": "数量",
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
          "decimal": ".",
          "prefix": "",
          "suffix": ""
        }
      },
      {
        "type": "GridField",
        "resourceId": "momNetRequirement_0f6668c3_kp6y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNetRequirement_0f6668c3_kp6y",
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
          "path": "momNetRequirement",
          "fullPath": "MomNetRequirement",
          "isExpression": false,
          "value": "momNetRequirement"
        },
        "dataField": "momNetRequirement",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "净需求量",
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
        "resourceId": "momNotes_abcfe1de_pkyf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_abcfe1de_pkyf",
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
        name: 'Remove1',
        params: {
            id: '{DATA~/#{left-data-grid-component}/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public Remove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'RouteToAdd1',
        params: {
            url: '',
            params: '{"action":"LoadAndAdd1"}',
            tabName: '',
            enableRefresh: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            tabName: { type: 'string' },
            enableRefresh: { type: 'string' }
        }
    })
    public RouteToAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'RouteToEdit1',
        params: {
            url: '',
            params: '{"action":"LoadAndEdit1", "id":"{DATA~/#{left-data-grid-component}/id}"}',
            idToEdit: '',
            tabName: '',
            enableRefresh: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            idToEdit: { type: 'string' },
            tabName: { type: 'string' },
            enableRefresh: { type: 'string' }
        }
    })
    public RouteToEdit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'RouteToView1',
        params: {
            url: '',
            params: '{"action":"LoadAndView1", "id":"{DATA~/#{left-data-grid-component}/id}"}',
            idToView: '',
            tabName: '',
            enableRefresh: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            idToView: { type: 'string' },
            tabName: { type: 'string' },
            enableRefresh: { type: 'string' }
        }
    })
    public RouteToView1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/#{left-data-grid-component}/ids}',
            refreshCommandName: 'LoadNavList1',
            refreshCommandFrameId: '#{left-data-grid-component}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'decimal' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelRemoveRows1(commandParam?: any): Observable<any> { return; }

}