
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglhcdymxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglhcdymxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglhcdymx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_dataGrid_dgmomglhcdymx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglhcdymx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5",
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
        "editor": {
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu",
          "size": {},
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
          "disable": false,
          "dataSource": {
            "uri": "DGMOMGLHCDYMX.momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
            "displayName": "物料帮助",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momMaterialCode",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "id": "momSubstituteMateriallD.momSubstituteMateriallD",
            "momMaterialCode": "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode",
            "momMark": "momSubstituteMateriallD.momSubstituteMateriallD_MomMark",
            "momSpecifications": "momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications",
            "momMaterialName": "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName"
          },
          "displayType": "List",
          "enableExtendLoadMethod": true,
          "editable": false,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": true
          },
          "loadTreeDataType": "default",
          "enableClear": true,
          "enableCascade": false
        },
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
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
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
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_9lgi",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_9lgi",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
            "isExpression": false,
            "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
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
        "caption": "物料牌号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_pbac",
          "defaultI18nValue": "物料牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_pbac",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
            "isExpression": false,
            "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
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
        "caption": "物料规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_txc9",
          "defaultI18nValue": "物料规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_txc9",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
            "isExpression": false,
            "value": "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications"
          },
          "disable": false,
          "maxLength": 99,
          "isPassword": false,
          "enableViewPassword": false
        },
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
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momNotes_08ac6116_s66x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNotes_08ac6116_s66x",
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
        "editor": {
          "type": "MultiTextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momNotes_08ac6116_4dzq",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNotes_08ac6116_4dzq",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNotes",
            "isExpression": false,
            "value": "momNotes"
          },
          "disable": false,
          "maxLength": 0
        },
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
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momTime_9cc0c11d_595e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "id": "momTime_9cc0c11d_595e",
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
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "新增时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "format": "'yyyy-MM-dd'",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_momTime_9cc0c11d_r9v4",
          "defaultI18nValue": "新增时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momTime_9cc0c11d_r9v4",
          "size": {},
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
          }
        },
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      }
    ],
    "multiSelect": true,
    "editable": "viewModel.stateMachine['editable']",
    "showLineNumber": false,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'dgmomglhcdymxAddItem1',
        params: {
        }
    })
    public dgmomglhcdymxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhcdymxRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglhcdymx-component}/dgmomglhcdymxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public dgmomglhcdymxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1',
        params: {
            frameId: '#{dgmomglhcdymx-component}',
            mapFields: '{"id":"momSubstituteMateriallD.momSubstituteMateriallD,momSubstituteMateriallD.momSubstituteMateriallD_ID","momMaterialName":"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName","momMaterialCode":"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode","momMark":"momSubstituteMateriallD.momSubstituteMateriallD_MomMark","momSpecifications":"momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications"}'
        },
        paramDescriptions: {
            frameId: { type: 'string' },
            mapFields: { type: 'string' }
        }
    })
    public dgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhcdymxcomponentviewmodelcheckCurrentRow1',
        params: {
            frameId: '#{dgmomglhcdymx-component}',
            mapFields: '{"id":"momSubstituteMateriallD.momSubstituteMateriallD,momSubstituteMateriallD.momSubstituteMateriallD_ID","momMaterialName":"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName","momMaterialCode":"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode","momMark":"momSubstituteMateriallD.momSubstituteMateriallD_MomMark","momSpecifications":"momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications"}',
            primaryKeyValue: ''
        },
        paramDescriptions: {
            frameId: { type: '展示数据的组件标识' },
            mapFields: { type: '指定参照字段和目标字段的关系，用来将选择的参照字段赋值到界面目标字段' },
            primaryKeyValue: { type: '' }
        }
    })
    public dgmomglhcdymxcomponentviewmodelcheckCurrentRow1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhcdymxcomponentviewmodelopenHiddenHelp1',
        params: {
            helpId: 'helpId'
        },
        paramDescriptions: {
            helpId: { type: 'string' }
        }
    })
    public dgmomglhcdymxcomponentviewmodelopenHiddenHelp1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{dgmomglhcdymx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

}