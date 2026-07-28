
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class RightDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglhcdymxs';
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
        "resourceId": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_63433809_cbm0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_63433809_cbm0",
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
          "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
          "fullPath": "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode",
          "isExpression": false,
          "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode"
        },
        "dataField": "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode",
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
        "resourceId": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_b2e8fd29_1f2g",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_b2e8fd29_1f2g",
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
          "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
          "fullPath": "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialName",
          "isExpression": false,
          "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName"
        },
        "dataField": "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName",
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
        "resourceId": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_f357c9e3_vpdv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_f357c9e3_vpdv",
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
          "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
          "fullPath": "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMark",
          "isExpression": false,
          "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark"
        },
        "dataField": "momSubstituteMateriallD.momSubstituteMateriallD_MomMark",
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
        "resourceId": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_764c4f5b_agv5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_764c4f5b_agv5",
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
          "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
          "fullPath": "MomSubstituteMateriallD.MomSubstituteMateriallD_MomSpecifications",
          "isExpression": false,
          "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications"
        },
        "dataField": "momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications",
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
        "resourceId": "momTime_3527360a_bv5n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTime_3527360a_bv5n",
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
          "path": "momTime",
          "fullPath": "MomTime",
          "isExpression": false,
          "value": "momTime"
        },
        "dataField": "momTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "新增时间",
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
        "resourceId": "momNotes_ada00360_m3ru",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_ada00360_m3ru",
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
        name: 'Remove1',
        params: {
            id: '{DATA~/#{right-data-grid-component}/dgmomglhcdymxs/id}',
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
        name: 'rightdatagridcomponentviewmodelLoadNavList1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelLoadNavList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelLoadSubList1',
        params: {
            fid: '{DATA~/#{right-data-grid-component}/dgmomglhcdymxs/id}',
            frameId: 'right-data-grid-component'
        },
        paramDescriptions: {
            fid: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelLoadSubList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelLoad1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelFilter1',
        params: {
            commandName: 'rightdatagridcomponentviewmodelLoadSubList1',
            frameId: '#{right-data-grid-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelChangePage1',
        params: {
            loadCommandName: 'rightdatagridcomponentviewmodelLoadNavList1',
            loadCommandFrameId: 'right-data-grid-component'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelChangePage1(commandParam?: any): Observable<any> { return; }

}