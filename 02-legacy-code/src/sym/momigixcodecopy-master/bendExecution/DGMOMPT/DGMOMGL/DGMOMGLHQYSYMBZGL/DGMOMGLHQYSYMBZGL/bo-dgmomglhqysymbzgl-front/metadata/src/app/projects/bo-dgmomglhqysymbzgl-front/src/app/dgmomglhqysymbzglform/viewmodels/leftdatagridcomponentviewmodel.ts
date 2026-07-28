
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class LeftDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public left_data_gridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "left-data-grid": {
    "type": "DataGrid",
    "resourceId": "left-data-grid",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "left-data-grid",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momTeamCode_18bc1ce2_lqh5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTeamCode_18bc1ce2_lqh5",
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
          "path": "momTeamCode",
          "fullPath": "MomTeamCode",
          "isExpression": false,
          "value": "momTeamCode"
        },
        "dataField": "momTeamCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组编码",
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
        "resourceId": "momTeamName_53dabe49_36s3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTeamName_53dabe49_36s3",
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
          "path": "momTeamName",
          "fullPath": "MomTeamName",
          "isExpression": false,
          "value": "momTeamName"
        },
        "dataField": "momTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组名称",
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
        "resourceId": "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_49b3c960_bsss",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_49b3c960_bsss",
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
          "path": "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
          "fullPath": "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName",
          "isExpression": false,
          "value": "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName"
        },
        "dataField": "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "所属工厂",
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
        "resourceId": "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_b6c4227c_ixzn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_b6c4227c_ixzn",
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
          "path": "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
          "fullPath": "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName",
          "isExpression": false,
          "value": "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName"
        },
        "dataField": "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "所属工作中心",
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
        "resourceId": "momProductionLine_MomProductionLine_MomLineName_6cd81abf_8i7n",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProductionLine_MomProductionLine_MomLineName_6cd81abf_8i7n",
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
          "path": "momProductionLine_MomProductionLine_MomLineName",
          "fullPath": "MomProductionLine.MomProductionLine_MomLineName",
          "isExpression": false,
          "value": "momProductionLine_MomProductionLine_MomLineName"
        },
        "dataField": "momProductionLine.momProductionLine_MomLineName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "产线名称",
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
        "resourceId": "momCreateEdit_CreatedBy_7f756355_ygj5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_7f756355_ygj5",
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
        "resourceId": "momCreateEdit_CreatedOn_7f756355_a2u1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_7f756355_a2u1",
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
        "resourceId": "momCreateEdit_LastChangedBy_7f756355_hgzo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_7f756355_hgzo",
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
        "resourceId": "momCreateEdit_LastChangedOn_7f756355_fyt8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_7f756355_fyt8",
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
        name: 'LoadNavList1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public LoadNavList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadSubList1',
        params: {
            fid: '{DATA~/#{left-data-grid-component}/id}',
            frameId: '#{right-data-grid-component}'
        },
        paramDescriptions: {
            fid: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public LoadSubList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangePage1',
        params: {
            loadCommandName: 'LoadNavList1',
            loadCommandFrameId: 'left-data-grid-component'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelFilter1',
        params: {
            commandName: 'rootviewmodelLoadNavList1',
            frameId: '#{root-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{right-data-grid-component}/aboutUserss/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rightdatagridcomponentviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelLoad1',
        params: {
            filter: '[{"filterField":"MomDataState","value":"0","lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}]',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelLoad1(commandParam?: any): Observable<any> { return; }

}