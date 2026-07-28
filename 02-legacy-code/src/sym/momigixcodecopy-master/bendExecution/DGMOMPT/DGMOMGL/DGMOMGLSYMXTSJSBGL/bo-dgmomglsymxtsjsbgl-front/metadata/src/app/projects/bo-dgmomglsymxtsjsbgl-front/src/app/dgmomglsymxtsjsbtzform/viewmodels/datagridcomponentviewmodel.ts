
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
        "resourceId": "momWorkshop_MomWorkshop_MomFactoryName_6ae9c64e_up3a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkshop_MomWorkshop_MomFactoryName_6ae9c64e_up3a",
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
        "resourceId": "momproductionine_Momproductionine_MomLineName_4d9adb5e_8fj4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momproductionine_Momproductionine_MomLineName_4d9adb5e_8fj4",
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
        "resourceId": "momEquipmentNumber_e9dd8816_qzda",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentNumber_e9dd8816_qzda",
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
        "resourceId": "momEquipmentName_eced41e6_d1zy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentName_eced41e6_d1zy",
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
        "resourceId": "momSpecificationModel_04e364ae_40nh",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecificationModel_04e364ae_40nh",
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
        "resourceId": "momTypeNumber_99da5aba_soqo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTypeNumber_99da5aba_soqo",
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
        "resourceId": "momTypeName_960c5551_kel5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTypeName_960c5551_kel5",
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
        "resourceId": "momEquipmentPrimarySecondary_dc66236a_icic",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEquipmentPrimarySecondary_dc66236a_icic",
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
        "resourceId": "momFunctionLocation_865523f8_ue3c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momFunctionLocation_865523f8_ue3c",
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
        "resourceId": "momInstallationLocation_2cae9c74_8nry",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInstallationLocation_2cae9c74_8nry",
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
        "resourceId": "momDepartmentCharge_cb0d6087_vna3",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDepartmentCharge_cb0d6087_vna3",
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
        "resourceId": "momSupplier_8e851943_chkv",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSupplier_8e851943_chkv",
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
      },
      {
        "type": "GridField",
        "resourceId": "momDateManufacture_4062f02c_u5f9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDateManufacture_4062f02c_u5f9",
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
          "path": "momDateManufacture",
          "fullPath": "MomDateManufacture",
          "isExpression": false,
          "value": "momDateManufacture"
        },
        "dataField": "momDateManufacture",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "生产日期",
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
        "resourceId": "momDeviceStatus_0b9dd22a_h0qu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDeviceStatus_0b9dd22a_h0qu",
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
          "path": "momDeviceStatus",
          "fullPath": "MomDeviceStatus",
          "isExpression": false,
          "value": "momDeviceStatus"
        },
        "dataField": "momDeviceStatus",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "设备状态",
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
        "updateOn": "change",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momEnableStatus_f289bc21_rx6j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momEnableStatus_f289bc21_rx6j",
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
          "path": "momEnableStatus",
          "fullPath": "MomEnableStatus",
          "isExpression": false,
          "value": "momEnableStatus"
        },
        "dataField": "momEnableStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "启用状态",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "启用",
            "value": "0"
          },
          {
            "name": "禁用",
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
        "resourceId": "processingArea_d209abab_v54w",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processingArea_d209abab_v54w",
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
          "path": "processingArea",
          "fullPath": "ProcessingArea",
          "isExpression": false,
          "value": "processingArea"
        },
        "dataField": "processingArea",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "加工区域",
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "disabled": false,
            "name": "精加工",
            "value": "0"
          },
          {
            "disabled": false,
            "name": "粗加工",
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

}