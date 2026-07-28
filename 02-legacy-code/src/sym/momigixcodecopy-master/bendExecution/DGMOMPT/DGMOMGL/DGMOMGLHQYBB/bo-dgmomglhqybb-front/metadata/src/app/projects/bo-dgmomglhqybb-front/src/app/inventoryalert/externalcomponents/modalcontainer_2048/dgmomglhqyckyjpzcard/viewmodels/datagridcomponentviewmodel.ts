
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_dataGrid",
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8",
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
          "path": "momWareHouseId_MomWareHouseId_MomWarehouseName",
          "fullPath": "MomWareHouseId.MomWareHouseId_MomWarehouseName",
          "isExpression": false,
          "value": "momWareHouseId_MomWareHouseId_MomWarehouseName"
        },
        "dataField": "momWareHouseId.momWareHouseId_MomWarehouseName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k",
          "defaultI18nValue": "仓库名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWareHouseId_MomWareHouseId_MomWarehouseName",
            "fullPath": "MomWareHouseId.MomWareHouseId_MomWarehouseName",
            "isExpression": false,
            "value": "momWareHouseId_MomWareHouseId_MomWarehouseName"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momWarehouseName",
          "uri": "DGMOMGLHQYKCYJPZ.momWareHouseId_MomWareHouseId_MomWarehouseName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momWareHouseId.momWareHouseId','momWarehouseName':'momWareHouseId.momWareHouseId_MomWarehouseName'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq",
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
          "path": "momMaterialId_MomMaterialId_MomMaterialCode",
          "fullPath": "MomMaterialId.MomMaterialId_MomMaterialCode",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMaterialCode"
        },
        "dataField": "momMaterialId.momMaterialId_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_nnd4",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_nnd4",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialCode",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMaterialCode"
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl",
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
          "path": "momMaterialId_MomMaterialId_MomMaterialName",
          "fullPath": "MomMaterialId.MomMaterialId_MomMaterialName",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMaterialName"
        },
        "dataField": "momMaterialId.momMaterialId_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialName_81edd53d_027n",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialName_81edd53d_027n",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialName",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMaterialName"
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7",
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
          "path": "momMaterialId_MomMaterialId_MomMark",
          "fullPath": "MomMaterialId.MomMaterialId_MomMark",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomMark"
        },
        "dataField": "momMaterialId.momMaterialId_MomMark",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "牌号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMark_d9c8240c_0htd",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMark_d9c8240c_0htd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMark",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMark"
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm",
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
          "path": "momMaterialId_MomMaterialId_MomSpecifications",
          "fullPath": "MomMaterialId.MomMaterialId_MomSpecifications",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomSpecifications"
        },
        "dataField": "momMaterialId.momMaterialId_MomSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomSpecifications_0b960e32_dwfl",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomSpecifications_0b960e32_dwfl",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomSpecifications",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomSpecifications"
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryUpperLimit_a4156454_4iss",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryUpperLimit_a4156454_4iss",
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
          "path": "momInventoryUpperLimit",
          "fullPath": "MomInventoryUpperLimit",
          "isExpression": false,
          "value": "momInventoryUpperLimit"
        },
        "dataField": "momInventoryUpperLimit",
        "dataType": "NumericBox",
        "multiLanguage": false,
        "caption": "库存上限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryUpperLimit_a4156454_wf4d",
          "defaultI18nValue": "库存上限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryUpperLimit_a4156454_wf4d",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryUpperLimit",
            "isExpression": false,
            "value": "momInventoryUpperLimit"
          },
          "disable": false,
          "minValue": 1,
          "step": 1,
          "useThousands": true,
          "textAlign": "left"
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryLowerLimit_e3313f8e_wc98",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventoryLowerLimit_e3313f8e_wc98",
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
          "path": "momInventoryLowerLimit",
          "fullPath": "MomInventoryLowerLimit",
          "isExpression": false,
          "value": "momInventoryLowerLimit"
        },
        "dataField": "momInventoryLowerLimit",
        "dataType": "NumericBox",
        "multiLanguage": false,
        "caption": "库存下限",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryLowerLimit_e3313f8e_97ql",
          "defaultI18nValue": "库存下限",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventoryLowerLimit_e3313f8e_97ql",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventoryLowerLimit",
            "isExpression": false,
            "value": "momInventoryLowerLimit"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left"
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
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momConfigurationState_0d819bdc_jf9v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momConfigurationState_0d819bdc_jf9v",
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
          "path": "momConfigurationState",
          "fullPath": "MomConfigurationState",
          "isExpression": false,
          "value": "momConfigurationState"
        },
        "dataField": "momConfigurationState",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "配置状态",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_momConfigurationState_0d819bdc_hl32",
          "defaultI18nValue": "配置状态",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momConfigurationState_0d819bdc_hl32",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momConfigurationState",
            "fullPath": "MomConfigurationState",
            "isExpression": false,
            "value": "momConfigurationState"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "未配置",
              "value": "0"
            },
            {
              "name": "已配置",
              "value": "1"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "未配置",
            "value": "0"
          },
          {
            "name": "已配置",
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
        name: 'ChangePage1',
        params: {
            loadCommandName: 'Load1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momInventoryUpperLimitFieldValueChanged',
        params: {
            cksxvalue: '{DATA~/#{data-grid-component}/momInventoryUpperLimit}',
            ckxxvalue: '{DATA~/#{data-grid-component}/momInventoryLowerLimit}'
        },
        paramDescriptions: {
            cksxvalue: { type: 'any' },
            ckxxvalue: { type: 'any' }
        }
    })
    public momInventoryUpperLimitFieldValueChanged(commandParam?: any): Observable<any> { return; }

}