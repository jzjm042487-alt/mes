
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
        "resourceId": "momCode_ff62fdc7_lqln",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCode_ff62fdc7_lqln",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momCode",
          "fullPath": "MomCode",
          "isExpression": false,
          "value": "momCode"
        },
        "dataField": "momCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单据编号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCode_ff62fdc7_0r77",
          "defaultI18nValue": "单据编号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCode_ff62fdc7_0r77",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCode",
            "isExpression": false,
            "value": "momCode"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momWarehouse_8db7df9c_8tfj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWarehouse_8db7df9c_8tfj",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momWarehouse",
          "fullPath": "MomWarehouse",
          "isExpression": false,
          "value": "momWarehouse"
        },
        "dataField": "momWarehouse",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "仓库",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momWarehouse_8db7df9c_mxfa",
          "defaultI18nValue": "仓库",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWarehouse_8db7df9c_mxfa",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWarehouse",
            "isExpression": false,
            "value": "momWarehouse"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momReservoirArea_679dcba7_8cgm",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_679dcba7_8cgm",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momReservoirArea",
          "fullPath": "MomReservoirArea",
          "isExpression": false,
          "value": "momReservoirArea"
        },
        "dataField": "momReservoirArea",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momReservoirArea_679dcba7_6c64",
          "defaultI18nValue": "库区",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_679dcba7_6c64",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirArea",
            "isExpression": false,
            "value": "momReservoirArea"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momGoodsalLocation_5aced33a_nde5",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsalLocation_5aced33a_nde5",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momGoodsalLocation",
          "fullPath": "MomGoodsalLocation",
          "isExpression": false,
          "value": "momGoodsalLocation"
        },
        "dataField": "momGoodsalLocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momGoodsalLocation_5aced33a_0sat",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsalLocation_5aced33a_0sat",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsalLocation",
            "fullPath": "MomGoodsalLocation",
            "isExpression": false,
            "value": "momGoodsalLocation"
          },
          "disable": false,
          "maxLength": 100,
          "isPassword": false,
          "enableViewPassword": false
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
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDistributionStatus_35973ec2_uais",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDistributionStatus_35973ec2_uais",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momDistributionStatus",
          "fullPath": "MomDistributionStatus",
          "isExpression": false,
          "value": "momDistributionStatus"
        },
        "dataField": "momDistributionStatus",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "发放状态",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momDistributionStatus_35973ec2_ydea",
          "defaultI18nValue": "发放状态",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDistributionStatus_35973ec2_ydea",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDistributionStatus",
            "isExpression": false,
            "value": "momDistributionStatus"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "data": [
            {
              "name": "未发放",
              "value": "0"
            },
            {
              "name": "已发放",
              "value": "1"
            },
            {
              "name": "关闭",
              "value": "2"
            },
            {
              "value": "3",
              "name": "部分发放"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "enumData": [
          {
            "name": "未发放",
            "value": "0"
          },
          {
            "name": "已发放",
            "value": "1"
          },
          {
            "name": "关闭",
            "value": "2"
          },
          {
            "value": "3",
            "name": "部分发放"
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
        "resourceId": "momJobNumber_924614c6_irrk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobNumber_924614c6_irrk",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momJobNumber",
          "fullPath": "MomJobNumber",
          "isExpression": false,
          "value": "momJobNumber"
        },
        "dataField": "momJobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momJobNumber_924614c6_7krn",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJobNumber_924614c6_7krn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJobNumber",
            "isExpression": false,
            "value": "momJobNumber"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momPartDrawingNumber_282ab519_vnp1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPartDrawingNumber_282ab519_vnp1",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momPartDrawingNumber",
          "fullPath": "MomPartDrawingNumber",
          "isExpression": false,
          "value": "momPartDrawingNumber"
        },
        "dataField": "momPartDrawingNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momPartDrawingNumber_282ab519_juws",
          "defaultI18nValue": "部件号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPartDrawingNumber_282ab519_juws",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPartDrawingNumber",
            "isExpression": false,
            "value": "momPartDrawingNumber"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momComponentDrawingNo_d0cc548b_1zy6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momComponentDrawingNo_d0cc548b_1zy6",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momComponentDrawingNo",
          "fullPath": "MomComponentDrawingNo",
          "isExpression": false,
          "value": "momComponentDrawingNo"
        },
        "dataField": "momComponentDrawingNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momComponentDrawingNo_d0cc548b_1bam",
          "defaultI18nValue": "零件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momComponentDrawingNo_d0cc548b_1bam",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momComponentDrawingNo",
            "isExpression": false,
            "value": "momComponentDrawingNo"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momComponentName_2ce5bb49_1esa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momComponentName_2ce5bb49_1esa",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momComponentName",
          "fullPath": "MomComponentName",
          "isExpression": false,
          "value": "momComponentName"
        },
        "dataField": "momComponentName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momComponentName_2ce5bb49_eq30",
          "defaultI18nValue": "零件名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momComponentName_2ce5bb49_eq30",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momComponentName",
            "isExpression": false,
            "value": "momComponentName"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momSeqNo_ff802ea7_5u47",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSeqNo_ff802ea7_5u47",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momSeqNo",
          "fullPath": "MomSeqNo",
          "isExpression": false,
          "value": "momSeqNo"
        },
        "dataField": "momSeqNo",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "序号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momSeqNo_ff802ea7_88df",
          "defaultI18nValue": "序号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSeqNo_ff802ea7_88df",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSeqNo",
            "isExpression": false,
            "value": "momSeqNo"
          },
          "disable": false,
          "maxLength": 36,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momMrl_85d21e3b_eavl",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMrl_85d21e3b_eavl",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momMrl",
          "fullPath": "MomMrl",
          "isExpression": false,
          "value": "momMrl"
        },
        "dataField": "momMrl",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "材质",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momMrl_85d21e3b_4n7k",
          "defaultI18nValue": "材质",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMrl_85d21e3b_4n7k",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMrl",
            "isExpression": false,
            "value": "momMrl"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momSpecifications_592cb150_3cvt",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momSpecifications_592cb150_3cvt",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momSpecifications",
          "fullPath": "MomSpecifications",
          "isExpression": false,
          "value": "momSpecifications"
        },
        "dataField": "momSpecifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momSpecifications_592cb150_7hyp",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momSpecifications_592cb150_7hyp",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momSpecifications",
            "isExpression": false,
            "value": "momSpecifications"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momApplyer_c0762176_eoot",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momApplyer_c0762176_eoot",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momApplyer",
          "fullPath": "MomApplyer",
          "isExpression": false,
          "value": "momApplyer"
        },
        "dataField": "momApplyer",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "申请人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momApplyer_c0762176_dibe",
          "defaultI18nValue": "申请人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momApplyer_c0762176_dibe",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momApplyer",
            "isExpression": false,
            "value": "momApplyer"
          },
          "disable": false,
          "maxLength": 100,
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momApplyTime_2c4e85c9_h6u7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momApplyTime_2c4e85c9_h6u7",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momApplyTime",
          "fullPath": "MomApplyTime",
          "isExpression": false,
          "value": "momApplyTime"
        },
        "dataField": "momApplyTime",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "申请时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "申请时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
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
          "resourceId": "momApplyTime_2c4e85c9_mztk",
          "defaultI18nValue": "申请时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momApplyTime_2c4e85c9_mztk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momApplyTime",
            "isExpression": false,
            "value": "momApplyTime"
          }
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
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momApplyNumber_26e7a2fd_mg5a",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momApplyNumber_26e7a2fd_mg5a",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momApplyNumber",
          "fullPath": "MomApplyNumber",
          "isExpression": false,
          "value": "momApplyNumber"
        },
        "dataField": "momApplyNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "申请数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momApplyNumber_26e7a2fd_p1zd",
          "defaultI18nValue": "申请数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momApplyNumber_26e7a2fd_p1zd",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momApplyNumber",
            "isExpression": false,
            "value": "momApplyNumber"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momHasGrantNumber_c6423a99_j9oo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momHasGrantNumber_c6423a99_j9oo",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momHasGrantNumber",
          "fullPath": "MomHasGrantNumber",
          "isExpression": false,
          "value": "momHasGrantNumber"
        },
        "dataField": "momHasGrantNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "已发放数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momHasGrantNumber_c6423a99_xe9j",
          "defaultI18nValue": "已发放数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momHasGrantNumber_c6423a99_xe9j",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momHasGrantNumber",
            "fullPath": "MomHasGrantNumber",
            "isExpression": false,
            "value": "momHasGrantNumber"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momInventory_fce8dd6b_bl34",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInventory_fce8dd6b_bl34",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momInventory",
          "fullPath": "MomInventory",
          "isExpression": false,
          "value": "momInventory"
        },
        "dataField": "momInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "零件库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momInventory_fce8dd6b_pkjk",
          "defaultI18nValue": "零件库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInventory_fce8dd6b_pkjk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInventory",
            "isExpression": false,
            "value": "momInventory"
          },
          "disable": false,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "momGrantNumber_37307266_erdo",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGrantNumber_37307266_erdo",
        "size": {
          "width": 150
        },
        "readonly": {
          "useQuote": true,
          "type": "Expression",
          "isExpression": true,
          "value": "this.viewModel.expressionResult['37307266-7df0-4b15-9dba-51da2dcd481f_readonly']"
        },
        "binding": {
          "type": "Form",
          "path": "momGrantNumber",
          "fullPath": "MomGrantNumber",
          "isExpression": false,
          "value": "momGrantNumber"
        },
        "dataField": "momGrantNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "发放数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momGrantNumber_37307266_ssyu",
          "defaultI18nValue": "发放数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGrantNumber_37307266_ssyu",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGrantNumber",
            "fullPath": "MomGrantNumber",
            "isExpression": false,
            "value": "momGrantNumber"
          },
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 2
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
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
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
            loadCommandName: 'rootMysearch_11',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGrantNumberFieldValueChanged',
        params: {
            sqsl: '{DATA~/#{data-grid-component}/momApplyNumber}',
            ffsl: '{DATA~/#{data-grid-component}/momGrantNumber}'
        },
        paramDescriptions: {
            sqsl: { type: 'any' },
            ffsl: { type: 'any' }
        }
    })
    public momGrantNumberFieldValueChanged(commandParam?: any): Observable<any> { return; }

}