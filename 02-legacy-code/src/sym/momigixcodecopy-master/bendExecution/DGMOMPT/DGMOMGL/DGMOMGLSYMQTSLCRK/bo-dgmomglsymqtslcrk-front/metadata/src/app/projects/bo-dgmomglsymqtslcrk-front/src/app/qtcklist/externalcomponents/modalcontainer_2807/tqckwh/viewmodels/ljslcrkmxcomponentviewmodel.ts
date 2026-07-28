
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel extends ViewModel {
    public bindingPath = '/ljslcrkmxs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_ljslcrkmxColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_ljslcrkmx": {
    "type": "DataGrid",
    "resourceId": "modalcontainer_2807_tqckwh_dataGrid_ljslcrkmx",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_ljslcrkmx",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg",
        "size": {
          "width": 300
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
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
          "type": "LookupEdit",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialName",
            "fullPath": "MomMaterialId.MomMaterialId_MomMaterialName",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomMaterialName"
          },
          "disable": false,
          "dataSource": {
            "uri": "LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName",
            "displayName": "库存明细焊材用",
            "idField": "id",
            "type": "ViewObject"
          },
          "valueField": "id",
          "textField": "momMaterialId.momMaterialId_MomMaterialName",
          "multiSelect": false,
          "pageSize": 20,
          "mapFields": {
            "momMaterialId.momMaterialId": "momMaterialId.momMaterialId",
            "momMaterialId.momMaterialId_MomMaterialCode": "momMaterialId.momMaterialId_MomMaterialCode",
            "momMaterialId.momMaterialId_MomMaterialName": "momMaterialId.momMaterialId_MomMaterialName",
            "momMaterialId.momMaterialId_MomSpecifications": "momMaterialId.momMaterialId_MomSpecifications",
            "momMaterialId.momMaterialId_MomMark": "momMaterialId.momMaterialId_MomMark",
            "id": "momBy9,momOutboundId",
            "momMaterialId.momMaterialId_MomUnit": "momMaterialId.momMaterialId_MomUnit",
            "momInspectionCode": "momInspectionCode",
            "momBakingCount": "momBakingCount",
            "momIsSpecialUse": "momIsSpecialUse",
            "momGoodsAllocationId.momGoodsAllocationId": "momGoodsAllocation.momGoodsAllocation",
            "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation": "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
            "momReservoirAreaId.momReservoirAreaId": "momReservoirArea.momReservoirArea",
            "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
            "momPeriodValidity": "momPeriodValidity",
            "momPhysicallnventory": "momBy1"
          },
          "displayType": "List",
          "lookupPicking": "momMaterialIdMomMaterialIdMomMaterialName67d04585TomnLookupPicking",
          "enableExtendLoadMethod": false,
          "editable": false,
          "noSearch": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "useTip": false,
          "useFavorite": true,
          "enableToSelect": true,
          "isRecordSize": false,
          "expandLevel": -1,
          "enableFullTree": false,
          "context": {
            "enableExtendLoadMethod": false
          },
          "loadTreeDataType": "default",
          "enableClear": false,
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
        "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7",
        "size": {
          "width": 300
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
          "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx",
          "defaultI18nValue": "物料编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomMaterialCode",
            "fullPath": "MomMaterialId.MomMaterialId_MomMaterialCode",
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
        "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMark_b0466668_4z4d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomMark_b0466668_4z4d",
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
          "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMark_b0466668_ignu",
          "defaultI18nValue": "牌号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomMark_b0466668_ignu",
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
        "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99",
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
          "path": "momMaterialId_MomMaterialId_MomUnit",
          "fullPath": "MomMaterialId.MomMaterialId_MomUnit",
          "isExpression": false,
          "value": "momMaterialId_MomMaterialId_MomUnit"
        },
        "dataField": "momMaterialId.momMaterialId_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_l2bk",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_l2bk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momMaterialId_MomMaterialId_MomUnit",
            "isExpression": false,
            "value": "momMaterialId_MomMaterialId_MomUnit"
          },
          "disable": false,
          "maxLength": 255,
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
        "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs",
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
          "resourceId": "modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomSpecifications_971e63b3_t0n9",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momMaterialId_MomMaterialId_MomSpecifications_971e63b3_t0n9",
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
        "resourceId": "modalcontainer_2807_tqckwh_momInspectionCode_694b0801_w8m2",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momInspectionCode_694b0801_w8m2",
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
          "path": "momInspectionCode",
          "fullPath": "MomInspectionCode",
          "isExpression": false,
          "value": "momInspectionCode"
        },
        "dataField": "momInspectionCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "检验编码",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momInspectionCode_694b0801_57m8",
          "defaultI18nValue": "检验编码",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momInspectionCode_694b0801_57m8",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momInspectionCode",
            "isExpression": false,
            "value": "momInspectionCode"
          },
          "disable": false,
          "maxLength": 255,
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
        "resourceId": "modalcontainer_2807_tqckwh_momPeriodValidity_653aaf90_jzk8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momPeriodValidity_653aaf90_jzk8",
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
          "path": "momPeriodValidity",
          "fullPath": "MomPeriodValidity",
          "isExpression": false,
          "value": "momPeriodValidity"
        },
        "dataField": "momPeriodValidity",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "有效期",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "有效期",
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
          "resourceId": "modalcontainer_2807_tqckwh_momPeriodValidity_653aaf90_0wnm",
          "defaultI18nValue": "有效期",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momPeriodValidity_653aaf90_0wnm",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momPeriodValidity",
            "isExpression": false,
            "value": "momPeriodValidity"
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
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "type": "date"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2807_tqckwh_momBakingCount_bd51b3d9_eljk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBakingCount_bd51b3d9_eljk",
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
          "path": "momBakingCount",
          "fullPath": "MomBakingCount",
          "isExpression": false,
          "value": "momBakingCount"
        },
        "dataField": "momBakingCount",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "烘焙次数",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momBakingCount_bd51b3d9_xzj1",
          "defaultI18nValue": "烘焙次数",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBakingCount_bd51b3d9_xzj1",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBakingCount",
            "isExpression": false,
            "value": "momBakingCount"
          },
          "disable": false,
          "minValue": 0,
          "step": 1,
          "useThousands": true,
          "textAlign": "left",
          "precision": 0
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
          "precision": 0,
          "thousand": ",",
          "decimal": "."
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2807_tqckwh_momBy1_61742e5d_299j",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momBy1_61742e5d_299j",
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
          "path": "momBy1",
          "fullPath": "MomBy1",
          "isExpression": false,
          "value": "momBy1"
        },
        "dataField": "momBy1",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "实物库存",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momBy1_61742e5d_bfj5",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momBy1_61742e5d_bfj5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momBy1",
            "fullPath": "MomBy1",
            "isExpression": false,
            "value": "momBy1"
          },
          "disable": false,
          "maxLength": 255,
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
        "resourceId": "modalcontainer_2807_tqckwh_momQuantity_5274269d_9o56",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momQuantity_5274269d_9o56",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momQuantity",
          "fullPath": "MomQuantity",
          "isExpression": false,
          "value": "momQuantity"
        },
        "dataField": "momQuantity",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "出库数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momQuantity_5274269d_2ija",
          "defaultI18nValue": "出库数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momQuantity_5274269d_2ija",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momQuantity",
            "isExpression": false,
            "value": "momQuantity"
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
        "resourceId": "modalcontainer_2807_tqckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu",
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
          "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
          "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
          "isExpression": false,
          "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
        },
        "dataField": "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "货位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz",
          "defaultI18nValue": "货位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "fullPath": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "isExpression": false,
            "value": "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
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
        "resourceId": "modalcontainer_2807_tqckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r",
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
          "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
          "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
          "isExpression": false,
          "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
        },
        "dataField": "momReservoirArea.momReservoirArea_MomReservoirAreaName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "库区名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_kncf",
          "defaultI18nValue": "库区名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_kncf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "fullPath": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "isExpression": false,
            "value": "momReservoirArea_MomReservoirArea_MomReservoirAreaName"
          },
          "disable": false,
          "maxLength": 99,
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2807_tqckwh_momIsSpecialUse_95bb842d_hq27",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsSpecialUse_95bb842d_hq27",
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
          "path": "momIsSpecialUse",
          "fullPath": "MomIsSpecialUse",
          "isExpression": false,
          "value": "momIsSpecialUse"
        },
        "dataField": "momIsSpecialUse",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否专用",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momIsSpecialUse_95bb842d_mtmn",
          "defaultI18nValue": "是否专用",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momIsSpecialUse_95bb842d_mtmn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momIsSpecialUse",
            "isExpression": false,
            "value": "momIsSpecialUse"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "valueChanged": "this.viewModel.momIsSpecialUseValueChanged($event)",
          "data": [
            {
              "name": "否",
              "value": "0"
            },
            {
              "name": "是",
              "value": "1"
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
            "name": "否",
            "value": "0"
          },
          {
            "name": "是",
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
        "resourceId": "modalcontainer_2807_tqckwh_momJobNumber_9749537c_pnhq",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momJobNumber_9749537c_pnhq",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": true,
          "type": "Expression",
          "isExpression": true,
          "value": "this.viewModel.expressionResult['9749537c-bd52-432d-98d8-add447a88f7d_readonly']"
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
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momJobNumber_9749537c_6arg",
          "defaultI18nValue": "工号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momJobNumber_9749537c_6arg",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momJobNumber",
            "fullPath": "MomJobNumber",
            "isExpression": false,
            "value": "momJobNumber"
          },
          "disable": false,
          "editable": true,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momJobNumber",
          "uri": "LJSLCRKMX.momJobNumber",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'momPartsDrawingNumber':'momComponentDrawing','momJobNumber':'momJobNumber'}",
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
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "modalcontainer_2807_tqckwh_momComponentDrawing_d45c6f8a_t3ms",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momComponentDrawing_d45c6f8a_t3ms",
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
          "path": "momComponentDrawing",
          "fullPath": "MomComponentDrawing",
          "isExpression": false,
          "value": "momComponentDrawing"
        },
        "dataField": "momComponentDrawing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momComponentDrawing_d45c6f8a_bu9y",
          "defaultI18nValue": "部件图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momComponentDrawing_d45c6f8a_bu9y",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momComponentDrawing",
            "fullPath": "MomComponentDrawing",
            "isExpression": false,
            "value": "momComponentDrawing"
          },
          "disable": false,
          "maxLength": 36,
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
        "resourceId": "modalcontainer_2807_tqckwh_momWorkOrderRemarks_2b76e3ac_05ag",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momWorkOrderRemarks_2b76e3ac_05ag",
        "size": {
          "width": 200
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momWorkOrderRemarks",
          "fullPath": "MomWorkOrderRemarks",
          "isExpression": false,
          "value": "momWorkOrderRemarks"
        },
        "dataField": "momWorkOrderRemarks",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "备注",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "modalcontainer_2807_tqckwh_momWorkOrderRemarks_2b76e3ac_ek50",
          "defaultI18nValue": "备注",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momWorkOrderRemarks_2b76e3ac_ek50",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momWorkOrderRemarks",
            "isExpression": false,
            "value": "momWorkOrderRemarks"
          },
          "disable": false,
          "maxLength": 4000,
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
        name: 'ljslcrkmxAddItem1',
        params: {
        }
    })
    public ljslcrkmxAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ljslcrkmxRemoveItem1',
        params: {
            id: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public ljslcrkmxRemoveItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbatchDelete1',
        params: {
            ids: '{UISTATE~/#{ljslcrkmx-component}/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelbatchDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momIsSpecialUseFieldValueChanged',
        params: {
            sfzy: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}'
        },
        paramDescriptions: {
            sfzy: { type: 'any' }
        }
    })
    public momIsSpecialUseFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1',
        params: {
            sfzy: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}'
        },
        paramDescriptions: {
            sfzy: { type: 'any' }
        }
    })
    public ljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momIsSpecialUseValueChanged',
        params: {
            sfzy: '{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}'
        },
        paramDescriptions: {
            sfzy: { type: 'any' }
        }
    })
    public momIsSpecialUseValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2',
        params: {
            ckId: '{DATA~/#{root-component}/momWarehouse/momWarehouse}'
        },
        paramDescriptions: {
            ckId: { type: 'any' }
        }
    })
    public momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21',
        params: {
            ckId: '{DATA~/#{root-component}/momWarehouse/momWarehouse}'
        },
        paramDescriptions: {
            ckId: { type: 'any' }
        }
    })
    public ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21(commandParam?: any): Observable<any> { return; }

}