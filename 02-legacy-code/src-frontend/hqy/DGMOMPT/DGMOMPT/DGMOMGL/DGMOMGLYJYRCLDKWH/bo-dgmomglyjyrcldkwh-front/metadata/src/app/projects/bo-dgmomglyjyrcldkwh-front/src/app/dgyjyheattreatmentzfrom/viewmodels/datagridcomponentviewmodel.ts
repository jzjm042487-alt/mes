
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
        "resourceId": "momHeatNumber_10e3eb94_jh20",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHeatNumber_10e3eb94_jh20",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momHeatNumber",
          "fullPath": "MomHeatNumber",
          "isExpression": false,
          "value": "momHeatNumber"
        },
        "dataField": "momHeatNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "热处理典卡号",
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
        "resourceId": "momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momWorkshop_MomWorkshop_MomFactoryName",
          "fullPath": "MomWorkshop.MomWorkshop_MomFactoryName",
          "isExpression": false,
          "value": "momWorkshop_MomWorkshop_MomFactoryName"
        },
        "dataField": "momWorkshop.momWorkshop_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工厂名称",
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
        "resourceId": "momPage_30f6236c_xya7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPage_30f6236c_xya7",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momPage",
          "fullPath": "MomPage",
          "isExpression": false,
          "value": "momPage"
        },
        "dataField": "momPage",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "页数",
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
        "resourceId": "momMaterial_d04b14ec_9dqh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterial_d04b14ec_9dqh",
        "size": {
          "width": 180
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
        "caption": "材质",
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
        "resourceId": "momInStoveTemp_53f9997a_gjhn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInStoveTemp_53f9997a_gjhn",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momInStoveTemp",
          "fullPath": "MomInStoveTemp",
          "isExpression": false,
          "value": "momInStoveTemp"
        },
        "dataField": "momInStoveTemp",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "入炉温度",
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
        "resourceId": "momInterrogSpeed_04b76c59_8h77",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInterrogSpeed_04b76c59_8h77",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momInterrogSpeed",
          "fullPath": "MomInterrogSpeed",
          "isExpression": false,
          "value": "momInterrogSpeed"
        },
        "dataField": "momInterrogSpeed",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "升温速度",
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
        "resourceId": "momHeatPreservation_e1e18960_oecc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHeatPreservation_e1e18960_oecc",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momHeatPreservation",
          "fullPath": "MomHeatPreservation",
          "isExpression": false,
          "value": "momHeatPreservation"
        },
        "dataField": "momHeatPreservation",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "保温温度",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momHoldingTime_5e3202f1_wj4b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHoldingTime_5e3202f1_wj4b",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momHoldingTime",
          "fullPath": "MomHoldingTime",
          "isExpression": false,
          "value": "momHoldingTime"
        },
        "dataField": "momHoldingTime",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "保温时间",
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
        "resourceId": "momCoolingRate_6f579b70_6zrt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCoolingRate_6f579b70_6zrt",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momCoolingRate",
          "fullPath": "MomCoolingRate",
          "isExpression": false,
          "value": "momCoolingRate"
        },
        "dataField": "momCoolingRate",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "降温速度",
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
        "resourceId": "momCoolingType_c2abfc0a_jd9e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCoolingType_c2abfc0a_jd9e",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momCoolingType",
          "fullPath": "MomCoolingType",
          "isExpression": false,
          "value": "momCoolingType"
        },
        "dataField": "momCoolingType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "冷却方式",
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
        "resourceId": "momOutStoveTemp_d60ee12d_kv03",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momOutStoveTemp_d60ee12d_kv03",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momOutStoveTemp",
          "fullPath": "MomOutStoveTemp",
          "isExpression": false,
          "value": "momOutStoveTemp"
        },
        "dataField": "momOutStoveTemp",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "出炉温度",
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
        "resourceId": "momUpperLimit_3d0bbc27_8njn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momUpperLimit_3d0bbc27_8njn",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momUpperLimit",
          "fullPath": "MomUpperLimit",
          "isExpression": false,
          "value": "momUpperLimit"
        },
        "dataField": "momUpperLimit",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "上限温度",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momLowerLimit_4d41dbb3_vfoz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momLowerLimit_4d41dbb3_vfoz",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momLowerLimit",
          "fullPath": "MomLowerLimit",
          "isExpression": false,
          "value": "momLowerLimit"
        },
        "dataField": "momLowerLimit",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "下限温度",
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momAddTime_8f066ec1_hwj8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAddTime_8f066ec1_hwj8",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momAddTime",
          "fullPath": "MomAddTime",
          "isExpression": false,
          "value": "momAddTime"
        },
        "dataField": "momAddTime",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "允许增加时间",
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
        "resourceId": "momState_68098d8f_ij7w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momState_68098d8f_ij7w",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momState",
          "fullPath": "MomState",
          "isExpression": false,
          "value": "momState"
        },
        "dataField": "momState",
        "dataType": "boolean",
        "multiLanguage": false,
        "caption": "状态",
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
          "trueText": "停用",
          "falseText": "启用"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momNotes_b6b04d67_rzxw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_b6b04d67_rzxw",
        "size": {
          "width": 180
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
        "resourceId": "momCreateEdit_LastChangedBy_24bbcdb8_5jf1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_24bbcdb8_5jf1",
        "size": {
          "width": 180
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
        "resourceId": "momCreateEdit_LastChangedOn_24bbcdb8_ea53",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_24bbcdb8_ea53",
        "size": {
          "width": 180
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
        "resourceId": "mompdfFile_FileName_78ef666a_uas0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "mompdfFile_FileName_78ef666a_uas0",
        "size": {
          "width": 180
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "mompdfFile_FileName",
          "fullPath": "MompdfFile.FileName",
          "isExpression": false,
          "value": "mompdfFile_FileName"
        },
        "dataField": "mompdfFile.fileName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "附件名称",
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
        name: 'datagridcomponentviewmodelstopdata1',
        params: {
        }
    })
    public datagridcomponentviewmodelstopdata1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelopendata1',
        params: {
        }
    })
    public datagridcomponentviewmodelopendata1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelLoad1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public datagridcomponentviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridOpenDialog1',
        params: {
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_9456',
            params: '{"action":"LoadAndView1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public datagridOpenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridUploadAndUpdateRow1',
        params: {
            attachmentInfoFieldPath: '{DATA~/#{data-grid-component}/mompdfFile}',
            rootDirId: 'default-root',
            subDirName: '',
            fileType: '',
            id: '{DATA~/#{data-grid-component}/id}'
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            subDirName: { type: 'string' },
            fileType: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public datagridUploadAndUpdateRow1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridPreviewByAttachmentInfoFieldPath1',
        params: {
            attachmentInfoFieldPath: '/mompdfFile',
            rootDirId: 'default-root',
            ids: '{DATA~/#{data-grid-component}/id}'
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            ids: { type: '' }
        }
    })
    public datagridPreviewByAttachmentInfoFieldPath1(commandParam?: any): Observable<any> { return; }

}