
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
        "resourceId": "momEnable_3f4b499b_niw6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEnable_3f4b499b_niw6",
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
          "path": "momEnable",
          "fullPath": "MomEnable",
          "isExpression": false,
          "value": "momEnable"
        },
        "dataField": "momEnable",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "启用状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "启用",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "停用",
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momProcessType_3c773dd5_s7yb",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momProcessType_3c773dd5_s7yb",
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
          "path": "momProcessType",
          "fullPath": "MomProcessType",
          "isExpression": false,
          "value": "momProcessType"
        },
        "dataField": "momProcessType",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "工序类型",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "热处理",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "油漆",
            "value": "1"
          },
          {
            "disabled": false,
            "name": "水压",
            "value": "2"
          },
          {
            "disabled": false,
            "name": "气割",
            "value": "3"
          },
          {
            "disabled": false,
            "name": "加工坡口",
            "value": "4"
          },
          {
            "disabled": false,
            "name": "发运",
            "value": "5"
          },
          {
            "disabled": false,
            "name": "包装",
            "value": "6"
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momComponentCategory_MomComponentCategory_MomComponentTypeName_71c5ba99_oe48",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momComponentCategory_MomComponentCategory_MomComponentTypeName_71c5ba99_oe48",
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
          "path": "momComponentCategory_MomComponentCategory_MomComponentTypeName",
          "fullPath": "MomComponentCategory.MomComponentCategory_MomComponentTypeName",
          "isExpression": false,
          "value": "momComponentCategory_MomComponentCategory_MomComponentTypeName"
        },
        "dataField": "momComponentCategory.momComponentCategory_MomComponentTypeName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件类型名称",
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
        "resourceId": "momZZPForm_ee02c1e8_tbck",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momZZPForm_ee02c1e8_tbck",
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
          "path": "momZZPForm",
          "fullPath": "MomZZPForm",
          "isExpression": false,
          "value": "momZZPForm"
        },
        "dataField": "momZZPForm",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "在制品形式",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "机焊后管圈",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "弯管后管圈",
            "value": "1"
          },
          {
            "disabled": false,
            "name": "装配管屏",
            "value": "2"
          },
          {
            "disabled": false,
            "name": "热处理管屏",
            "value": "3"
          },
          {
            "disabled": false,
            "name": "水压管屏",
            "value": "4"
          },
          {
            "disabled": false,
            "name": "油包管屏",
            "value": "5"
          },
          {
            "disabled": false,
            "name": "备料管段",
            "value": "6"
          },
          {
            "disabled": false,
            "name": "共用段管圈",
            "value": "7"
          },
          {
            "disabled": false,
            "name": "共用弯管",
            "value": "8"
          },
          {
            "disabled": false,
            "name": "包装后管屏",
            "value": "9"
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
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momQualityInspectionFormId_MomQualityInspectionFormId_name_e6f6d0b2_m4gm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momQualityInspectionFormId_MomQualityInspectionFormId_name_e6f6d0b2_m4gm",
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
          "path": "momQualityInspectionFormId_MomQualityInspectionFormId_name",
          "fullPath": "MomQualityInspectionFormId.MomQualityInspectionFormId_name",
          "isExpression": false,
          "value": "momQualityInspectionFormId_MomQualityInspectionFormId_name"
        },
        "dataField": "momQualityInspectionFormId.momQualityInspectionFormId_name",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "模板名称",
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
        "resourceId": "momPartCategory_MomPartCategory_MomPartType_485db6b8_vsk0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartCategory_MomPartCategory_MomPartType_485db6b8_vsk0",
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
          "path": "momPartCategory_MomPartCategory_MomPartType",
          "fullPath": "MomPartCategory.MomPartCategory_MomPartType",
          "isExpression": false,
          "value": "momPartCategory_MomPartCategory_MomPartType"
        },
        "dataField": "momPartCategory.momPartCategory_MomPartType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件类型",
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
        "resourceId": "momFactoryId_MomFactoryId_MomFactoryName_ba0262ce_23yq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momFactoryId_MomFactoryId_MomFactoryName_ba0262ce_23yq",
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
          "path": "momFactoryId_MomFactoryId_MomFactoryName",
          "fullPath": "MomFactoryId.MomFactoryId_MomFactoryName",
          "isExpression": false,
          "value": "momFactoryId_MomFactoryId_MomFactoryName"
        },
        "dataField": "momFactoryId.momFactoryId_MomFactoryName",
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
        "resourceId": "momFactoryId_MomFactoryId_MomFactoryCode_76b33480_befm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momFactoryId_MomFactoryId_MomFactoryCode_76b33480_befm",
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
          "path": "momFactoryId_MomFactoryId_MomFactoryCode",
          "fullPath": "MomFactoryId.MomFactoryId_MomFactoryCode",
          "isExpression": false,
          "value": "momFactoryId_MomFactoryId_MomFactoryCode"
        },
        "dataField": "momFactoryId.momFactoryId_MomFactoryCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工厂编码",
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
        "resourceId": "momCreateEdit_CreatedBy_262ac26e_5s2r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_262ac26e_5s2r",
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
        "resourceId": "momCreateEdit_CreatedOn_262ac26e_kjmh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_262ac26e_kjmh",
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
        "resourceId": "momCreateEdit_LastChangedBy_262ac26e_r1bd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_262ac26e_r1bd",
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
        "resourceId": "momCreateEdit_LastChangedOn_262ac26e_x224",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_262ac26e_x224",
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
        "resourceId": "momStandardProcessId_MomStandardProcessId_MomProcessName_b182c596_8pi4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momStandardProcessId_MomStandardProcessId_MomProcessName_b182c596_8pi4",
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
          "path": "momStandardProcessId_MomStandardProcessId_MomProcessName",
          "fullPath": "MomStandardProcessId.MomStandardProcessId_MomProcessName",
          "isExpression": false,
          "value": "momStandardProcessId_MomStandardProcessId_MomProcessName"
        },
        "dataField": "momStandardProcessId.momStandardProcessId_MomProcessName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工序名称",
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
        name: 'datagridcomponentviewmodelstart1',
        params: {
            mainIds: '{DATA~/#{root-component}/id}',
            flag: '{DATA~/#{data-grid-component}/momEnable}'
        },
        paramDescriptions: {
            mainIds: { type: 'any' }
        }
    })
    public datagridcomponentviewmodelstart1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'datagridcomponentviewmodelstop1',
        params: {
            mainIds: '{DATA~/#{root-component}/id}',
            flag: '{DATA~/#{data-grid-component}/momEnable}'
        },
        paramDescriptions: {
            mainIds: { type: 'any' }
        }
    })
    public datagridcomponentviewmodelstop1(commandParam?: any): Observable<any> { return; }

}