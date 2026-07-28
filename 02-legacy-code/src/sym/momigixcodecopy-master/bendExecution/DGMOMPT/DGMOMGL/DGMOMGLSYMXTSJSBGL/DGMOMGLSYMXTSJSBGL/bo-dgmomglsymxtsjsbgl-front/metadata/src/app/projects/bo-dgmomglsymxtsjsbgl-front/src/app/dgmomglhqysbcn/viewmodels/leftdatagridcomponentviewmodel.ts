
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
        "resourceId": "momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0",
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
          "path": "momWorkshop_MomWorkshop_MomFactoryName",
          "fullPath": "MomWorkshop.MomWorkshop_MomFactoryName",
          "isExpression": false,
          "value": "momWorkshop_MomWorkshop_MomFactoryName"
        },
        "dataField": "momWorkshop.momWorkshop_MomFactoryName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "所属车间",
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
        "resourceId": "momproductionine_Momproductionine_MomLineName_dc80140e_xz72",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momproductionine_Momproductionine_MomLineName_dc80140e_xz72",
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
          "path": "momproductionine_Momproductionine_MomLineName",
          "fullPath": "Momproductionine.Momproductionine_MomLineName",
          "isExpression": false,
          "value": "momproductionine_Momproductionine_MomLineName"
        },
        "dataField": "momproductionine.momproductionine_MomLineName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "所属产线",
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
        "resourceId": "momEquipmentNumber_3c151454_2lfl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentNumber_3c151454_2lfl",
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
          "path": "momEquipmentNumber",
          "fullPath": "MomEquipmentNumber",
          "isExpression": false,
          "value": "momEquipmentNumber"
        },
        "dataField": "momEquipmentNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "设备编号",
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
        "resourceId": "momEquipmentName_4161c993_sxr9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentName_4161c993_sxr9",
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
          "path": "momEquipmentName",
          "fullPath": "MomEquipmentName",
          "isExpression": false,
          "value": "momEquipmentName"
        },
        "dataField": "momEquipmentName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "设备名称",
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
        "resourceId": "momSpecificationModel_58357a19_q5zw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecificationModel_58357a19_q5zw",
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
          "path": "momSpecificationModel",
          "fullPath": "MomSpecificationModel",
          "isExpression": false,
          "value": "momSpecificationModel"
        },
        "dataField": "momSpecificationModel",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格型号",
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
        "resourceId": "momTypeNumber_0611786e_x8ap",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTypeNumber_0611786e_x8ap",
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
          "path": "momTypeNumber",
          "fullPath": "MomTypeNumber",
          "isExpression": false,
          "value": "momTypeNumber"
        },
        "dataField": "momTypeNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "类型编号",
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
        "resourceId": "momTypeName_3759d9ae_tswt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTypeName_3759d9ae_tswt",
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
          "path": "momTypeName",
          "fullPath": "MomTypeName",
          "isExpression": false,
          "value": "momTypeName"
        },
        "dataField": "momTypeName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "类型名称",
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
        "resourceId": "momEquipmentPrimarySecondary_7a9238c9_mf6m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentPrimarySecondary_7a9238c9_mf6m",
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
          "path": "momEquipmentPrimarySecondary",
          "fullPath": "MomEquipmentPrimarySecondary",
          "isExpression": false,
          "value": "momEquipmentPrimarySecondary"
        },
        "dataField": "momEquipmentPrimarySecondary",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "设备主次",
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
        "resourceId": "momFunctionLocation_973b16de_0cvj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momFunctionLocation_973b16de_0cvj",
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
          "path": "momFunctionLocation",
          "fullPath": "MomFunctionLocation",
          "isExpression": false,
          "value": "momFunctionLocation"
        },
        "dataField": "momFunctionLocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "功能位置",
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
        "resourceId": "momInstallationLocation_cba91122_zrbn",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInstallationLocation_cba91122_zrbn",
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
          "path": "momInstallationLocation",
          "fullPath": "MomInstallationLocation",
          "isExpression": false,
          "value": "momInstallationLocation"
        },
        "dataField": "momInstallationLocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "安装地点",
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
        "resourceId": "momDepartmentCharge_65fb3671_1k1e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDepartmentCharge_65fb3671_1k1e",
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
          "path": "momDepartmentCharge",
          "fullPath": "MomDepartmentCharge",
          "isExpression": false,
          "value": "momDepartmentCharge"
        },
        "dataField": "momDepartmentCharge",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "分管部门",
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
        "resourceId": "momSupplier_e6725ebf_izs4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSupplier_e6725ebf_izs4",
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
          "path": "momSupplier",
          "fullPath": "MomSupplier",
          "isExpression": false,
          "value": "momSupplier"
        },
        "dataField": "momSupplier",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "供货商",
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
        name: 'LoadNavList1',
        params: {
            filter: 'null',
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
            fid: '{DATA~/left-data-grid-component/id}',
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
            commandName: 'LoadNavList1',
            frameId: 'left-data-grid-component'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelLoad1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelLoad2',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelLoad2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelopenDialog1',
        params: {
            config: '{"title":"设备台账","width":"1000","height":"800","cancelChanges":true}',
            modalId: 'modalcontainer_8029',
            params: '{"sysOrgID":"{UISTATE~/root-component/tarSysOrgID}","sysOrgName":"{UISTATE~/root-component/tarSysOrgName}","action":"rootviewmodelinitData2","ParentIDMy":"{DATA~/#{left-data-grid-component}/id}","mainTableCode":"{DATA~/#{left-data-grid-component}/momEquipmentNumber}","mainTableName":"{DATA~/#{left-data-grid-component}/momEquipmentName}","momBy1":"1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodelmethod11',
        params: {
            methods: 'rootviewmodelopenDialog2'
        },
        paramDescriptions: {
            methods: { type: 'any' }
        }
    })
    public leftdatagridcomponentviewmodelmethod11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'leftdatagridcomponentviewmodeldelete1',
        params: {
            mainid: '',
            sonid: '',
            loadCmdName: '',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            mainid: { type: 'any' },
            sonid: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public leftdatagridcomponentviewmodeldelete1(commandParam?: any): Observable<any> { return; }

}