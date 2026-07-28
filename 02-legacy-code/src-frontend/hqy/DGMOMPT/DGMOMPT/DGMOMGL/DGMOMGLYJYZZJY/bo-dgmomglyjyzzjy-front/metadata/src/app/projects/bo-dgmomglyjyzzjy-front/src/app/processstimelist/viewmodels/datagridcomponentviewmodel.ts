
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
        "resourceId": "processName_f983d68f_kepw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processName_f983d68f_kepw",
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
          "path": "processName",
          "fullPath": "ProcessName",
          "isExpression": false,
          "value": "processName"
        },
        "dataField": "processName",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "工序名称",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "机焊",
            "value": "0"
          },
          {
            "name": "手氩",
            "value": "1"
          },
          {
            "name": "机弯单R",
            "value": "2"
          },
          {
            "name": "机弯双R",
            "value": "3"
          },
          {
            "name": "手弯",
            "value": "4"
          },
          {
            "name": "装配",
            "value": "5"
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
        "resourceId": "processType_0675c360_s98e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processType_0675c360_s98e",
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
          "path": "processType",
          "fullPath": "ProcessType",
          "isExpression": false,
          "value": "processType"
        },
        "dataField": "processType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "工序类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "人工工序",
            "value": "0"
          },
          {
            "name": "设备工序",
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
        "resourceId": "numberOfDevices_0cdfd411_lgcb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "numberOfDevices_0cdfd411_lgcb",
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
          "path": "numberOfDevices",
          "fullPath": "NumberOfDevices",
          "isExpression": false,
          "value": "numberOfDevices"
        },
        "dataField": "numberOfDevices",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "设备台数",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "classes_cf93b6ed_2k2u",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "classes_cf93b6ed_2k2u",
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
          "path": "classes",
          "fullPath": "Classes",
          "isExpression": false,
          "value": "classes"
        },
        "dataField": "classes",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "班次",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "一班",
            "value": "0"
          },
          {
            "name": "两班",
            "value": "1"
          },
          {
            "name": "三班",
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
        "resourceId": "classesTime_c4318c87_epfm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "classesTime_c4318c87_epfm",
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
          "path": "classesTime",
          "fullPath": "ClassesTime",
          "isExpression": false,
          "value": "classesTime"
        },
        "dataField": "classesTime",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "每班时间",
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
        "resourceId": "classesNumber_9f73acf2_vzzo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "classesNumber_9f73acf2_vzzo",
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
          "path": "classesNumber",
          "fullPath": "ClassesNumber",
          "isExpression": false,
          "value": "classesNumber"
        },
        "dataField": "classesNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "班组数量",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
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
            loadCommandFrameId: 'root-component'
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
            config: '{"width":"1500","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_9300',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelopenDialog2',
        params: {
            config: '{"width":"1500","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_9300',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndView1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

}