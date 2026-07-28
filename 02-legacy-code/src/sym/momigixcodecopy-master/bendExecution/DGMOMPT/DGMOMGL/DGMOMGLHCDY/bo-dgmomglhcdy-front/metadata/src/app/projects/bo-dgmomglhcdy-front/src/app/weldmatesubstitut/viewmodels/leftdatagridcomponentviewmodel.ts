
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
        "resourceId": "momUseCode_013e4fdd_4opv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUseCode_013e4fdd_4opv",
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
          "path": "momUseCode",
          "fullPath": "MomUseCode",
          "isExpression": false,
          "value": "momUseCode"
        },
        "dataField": "momUseCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "代用编码",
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
        "resourceId": "momSubstituteType_0243ecf6_im7s",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteType_0243ecf6_im7s",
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
          "path": "momSubstituteType",
          "fullPath": "MomSubstituteType",
          "isExpression": false,
          "value": "momSubstituteType"
        },
        "dataField": "momSubstituteType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "代用类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "指定代用",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "普通代用",
            "value": "1"
          },
          {
            "disabled": false,
            "name": "组合代用",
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
        "resourceId": "momTime_07d8b207_2izu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTime_07d8b207_2izu",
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
        "resourceId": "momPartPlanld_MomPartPlanld_momJobNumber_18f11fd9_8azv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartPlanld_MomPartPlanld_momJobNumber_18f11fd9_8azv",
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
          "path": "momPartPlanld_MomPartPlanld_momJobNumber",
          "fullPath": "MomPartPlanld.MomPartPlanld_momJobNumber",
          "isExpression": false,
          "value": "momPartPlanld_MomPartPlanld_momJobNumber"
        },
        "dataField": "momPartPlanld.momPartPlanld_momJobNumber",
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
        "resourceId": "momPartPlanld_MomPartPlanld_momPartsDrawingName_8a2fce8f_znca",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartPlanld_MomPartPlanld_momPartsDrawingName_8a2fce8f_znca",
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
          "path": "momPartPlanld_MomPartPlanld_momPartsDrawingName",
          "fullPath": "MomPartPlanld.MomPartPlanld_momPartsDrawingName",
          "isExpression": false,
          "value": "momPartPlanld_MomPartPlanld_momPartsDrawingName"
        },
        "dataField": "momPartPlanld.momPartPlanld_momPartsDrawingName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件名称",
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
        "resourceId": "momPartPlanld_MomPartPlanld_momPartsDrawingNumber_6e7d14b2_frec",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartPlanld_MomPartPlanld_momPartsDrawingNumber_6e7d14b2_frec",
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
          "path": "momPartPlanld_MomPartPlanld_momPartsDrawingNumber",
          "fullPath": "MomPartPlanld.MomPartPlanld_momPartsDrawingNumber",
          "isExpression": false,
          "value": "momPartPlanld_MomPartPlanld_momPartsDrawingNumber"
        },
        "dataField": "momPartPlanld.momPartPlanld_momPartsDrawingNumber",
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
        "resourceId": "momNotes_2d5dc748_62qu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_2d5dc748_62qu",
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
    "showLineNumber": false,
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
            frameId: 'right-data-grid-component'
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
        name: 'leftdatagridcomponentviewmodelFilter2',
        params: {
            commandName: 'rootviewmodelLoadNavList1',
            frameId: '#{root-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelFilter2(commandParam?: any): Observable<any> { return; }

}