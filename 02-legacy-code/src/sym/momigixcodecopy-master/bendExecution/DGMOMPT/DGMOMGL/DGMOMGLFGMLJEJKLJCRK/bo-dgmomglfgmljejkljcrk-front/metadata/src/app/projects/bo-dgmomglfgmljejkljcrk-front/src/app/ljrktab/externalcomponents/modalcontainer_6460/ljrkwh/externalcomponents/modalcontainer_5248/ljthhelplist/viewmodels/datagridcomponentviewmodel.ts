
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer5248ljthhelplistDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_dataGrid",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partDrawingNumber_4e9b5cb2_vp3t",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partDrawingNumber_4e9b5cb2_vp3t",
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
          "path": "partDrawingNumber",
          "fullPath": "PartDrawingNumber",
          "isExpression": false,
          "value": "partDrawingNumber"
        },
        "dataField": "partDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partDrawingName_bc36ada7_dxmh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partDrawingName_bc36ada7_dxmh",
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
          "path": "partDrawingName",
          "fullPath": "PartDrawingName",
          "isExpression": false,
          "value": "partDrawingName"
        },
        "dataField": "partDrawingName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_momMaterial_86594f87_1uh9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterial_86594f87_1uh9",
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
          "path": "momMaterial",
          "fullPath": "MomMaterial",
          "isExpression": false,
          "value": "momMaterial"
        },
        "dataField": "momMaterial",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材料",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partSpecifications_3fb80bc9_3hwx",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partSpecifications_3fb80bc9_3hwx",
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
          "path": "partSpecifications",
          "fullPath": "PartSpecifications",
          "isExpression": false,
          "value": "partSpecifications"
        },
        "dataField": "partSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件规格",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partNumber_1da6dfac_mxn6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partNumber_1da6dfac_mxn6",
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
          "path": "partNumber",
          "fullPath": "PartNumber",
          "isExpression": false,
          "value": "partNumber"
        },
        "dataField": "partNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "零件数量",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_processRouteLine_96ff9ce9_je36",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processRouteLine_96ff9ce9_je36",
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
          "path": "processRouteLine",
          "fullPath": "ProcessRouteLine",
          "isExpression": false,
          "value": "processRouteLine"
        },
        "dataField": "processRouteLine",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工艺路线",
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
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partDrawingCode_bb236412_iybk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partDrawingCode_bb236412_iybk",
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
          "path": "partDrawingCode",
          "fullPath": "PartDrawingCode",
          "isExpression": false,
          "value": "partDrawingCode"
        },
        "dataField": "partDrawingCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件编码",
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
            loadCommandName: 'datagridcomponentviewmodelinit21',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelinit21',
        params: {
        }
    })
    public datagridcomponentviewmodelinit21(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelinit22',
        params: {
        }
    })
    public datagridcomponentviewmodelinit22(commandParam?: any): Observable<any> { return; }

}