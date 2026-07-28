
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DgmomglsymgjgzcrkmxbComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsymgjgzcrkmxbs';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGrid_dgmomglsymgjgzcrkmxbColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid_dgmomglsymgjgzcrkmxb": {
    "type": "DataGrid",
    "resourceId": "dataGrid_dgmomglsymgjgzcrkmxb",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid_dgmomglsymgjgzcrkmxb",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6",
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
          "path": "momToolinaId_MomToolinaId_MomMaterialCode",
          "fullPath": "MomToolinaId.MomToolinaId_MomMaterialCode",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomMaterialCode"
        },
        "dataField": "momToolinaId.momToolinaId_MomMaterialCode",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料编码/图号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_5lvx",
          "defaultI18nValue": "物料编码/图号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_5lvx",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomMaterialCode",
            "fullPath": "MomToolinaId.MomToolinaId_MomMaterialCode",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomMaterialCode"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy",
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
          "path": "momToolinaId_MomToolinaId_MomMaterialName",
          "fullPath": "MomToolinaId.MomToolinaId_MomMaterialName",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomMaterialName"
        },
        "dataField": "momToolinaId.momToolinaId_MomMaterialName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_rjf3",
          "defaultI18nValue": "物料名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_rjf3",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomMaterialName",
            "fullPath": "MomToolinaId.MomToolinaId_MomMaterialName",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomMaterialName"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momDistributionStatus_b43bf692_bmt8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDistributionStatus_b43bf692_bmt8",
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
          "resourceId": "momDistributionStatus_b43bf692_aahc",
          "defaultI18nValue": "发放状态",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDistributionStatus_b43bf692_aahc",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDistributionStatus",
            "fullPath": "MomDistributionStatus",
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
              "name": "部分发放",
              "value": "1"
            },
            {
              "name": "已发放",
              "value": "2"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "未发放",
            "value": "0"
          },
          {
            "name": "部分发放",
            "value": "1"
          },
          {
            "name": "已发放",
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
        "updateOn": "blur",
        "formatter": {
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momApplicant_fb580753_39hk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momApplicant_fb580753_39hk",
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
          "path": "momApplicant",
          "fullPath": "MomApplicant",
          "isExpression": false,
          "value": "momApplicant"
        },
        "dataField": "momApplicant",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "申请人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momApplicant_fb580753_x836",
          "defaultI18nValue": "申请人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momApplicant_fb580753_x836",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momApplicant",
            "isExpression": false,
            "value": "momApplicant"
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
        "resourceId": "momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw",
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
          "path": "momToolinaId_MomToolinaId_MomMaterialType",
          "fullPath": "MomToolinaId.MomToolinaId_MomMaterialType",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomMaterialType"
        },
        "dataField": "momToolinaId.momToolinaId_MomMaterialType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "物料类型",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_7tqy",
          "defaultI18nValue": "物料类型",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_7tqy",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomMaterialType",
            "fullPath": "MomToolinaId.MomToolinaId_MomMaterialType",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomMaterialType"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momAssignmentGroup_061d134a_8wlc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momAssignmentGroup_061d134a_8wlc",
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
          "path": "momAssignmentGroup",
          "fullPath": "MomAssignmentGroup",
          "isExpression": false,
          "value": "momAssignmentGroup"
        },
        "dataField": "momAssignmentGroup",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "申领班组",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momAssignmentGroup_061d134a_fymf",
          "defaultI18nValue": "申领班组",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momAssignmentGroup_061d134a_fymf",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momAssignmentGroup",
            "isExpression": false,
            "value": "momAssignmentGroup"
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
        "resourceId": "momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e",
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
          "path": "momToolinaId_MomToolinaId_MomModelNumber",
          "fullPath": "MomToolinaId.MomToolinaId_MomModelNumber",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomModelNumber"
        },
        "dataField": "momToolinaId.momToolinaId_MomModelNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "型号",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomModelNumber_2162e35b_647x",
          "defaultI18nValue": "型号",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomModelNumber_2162e35b_647x",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomModelNumber",
            "fullPath": "MomToolinaId.MomToolinaId_MomModelNumber",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomModelNumber"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz",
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
          "path": "momToolinaId_MomToolinaId_MomSpecification",
          "fullPath": "MomToolinaId.MomToolinaId_MomSpecification",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomSpecification"
        },
        "dataField": "momToolinaId.momToolinaId_MomSpecification",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomSpecification_d6857d8e_s80t",
          "defaultI18nValue": "规格",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomSpecification_d6857d8e_s80t",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomSpecification",
            "fullPath": "MomToolinaId.MomToolinaId_MomSpecification",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomSpecification"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momToolinaId_MomToolinaId_MomType_500fc48f_swop",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomType_500fc48f_swop",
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
          "path": "momToolinaId_MomToolinaId_MomType",
          "fullPath": "MomToolinaId.MomToolinaId_MomType",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomType"
        },
        "dataField": "momToolinaId.momToolinaId_MomType",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "分类",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomType_500fc48f_4cui",
          "defaultI18nValue": "分类",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomType_500fc48f_4cui",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomType",
            "fullPath": "MomToolinaId.MomToolinaId_MomType",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomType"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c",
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
          "path": "momToolinaId_MomToolinaId_MomUnit",
          "fullPath": "MomToolinaId.MomToolinaId_MomUnit",
          "isExpression": false,
          "value": "momToolinaId_MomToolinaId_MomUnit"
        },
        "dataField": "momToolinaId.momToolinaId_MomUnit",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "单位",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momToolinaId_MomToolinaId_MomUnit_17e96ad9_12sr",
          "defaultI18nValue": "单位",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momToolinaId_MomToolinaId_MomUnit_17e96ad9_12sr",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momToolinaId_MomToolinaId_MomUnit",
            "fullPath": "MomToolinaId.MomToolinaId_MomUnit",
            "isExpression": false,
            "value": "momToolinaId_MomToolinaId_MomUnit"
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
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momNumber_c054a830_r6u0",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momNumber_c054a830_r6u0",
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
          "path": "momNumber",
          "fullPath": "MomNumber",
          "isExpression": false,
          "value": "momNumber"
        },
        "dataField": "momNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momNumber_c054a830_24gk",
          "defaultI18nValue": "数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momNumber_c054a830_24gk",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momNumber",
            "fullPath": "MomNumber",
            "isExpression": false,
            "value": "momNumber"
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
        "resourceId": "momDistributionNumber_aa6ac8c2_2yfa",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momDistributionNumber_aa6ac8c2_2yfa",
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
          "path": "momDistributionNumber",
          "fullPath": "MomDistributionNumber",
          "isExpression": false,
          "value": "momDistributionNumber"
        },
        "dataField": "momDistributionNumber",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "发放数量",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momDistributionNumber_aa6ac8c2_hbo2",
          "defaultI18nValue": "发放数量",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momDistributionNumber_aa6ac8c2_hbo2",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momDistributionNumber",
            "isExpression": false,
            "value": "momDistributionNumber"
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
        "resourceId": "momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi",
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
          "path": "momGJKCId_MomGJKCId_MomPhysicalInventory",
          "fullPath": "MomGJKCId.MomGJKCId_MomPhysicalInventory",
          "isExpression": false,
          "value": "momGJKCId_MomGJKCId_MomPhysicalInventory"
        },
        "dataField": "momGJKCId.momGJKCId_MomPhysicalInventory",
        "dataType": "number",
        "multiLanguage": false,
        "caption": "实物库存",
        "editor": {
          "type": "FarrisNumberSpinner",
          "isTextArea": true,
          "resourceId": "momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_7p0h",
          "defaultI18nValue": "实物库存",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_7p0h",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGJKCId_MomGJKCId_MomPhysicalInventory",
            "fullPath": "MomGJKCId.MomGJKCId_MomPhysicalInventory",
            "isExpression": false,
            "value": "momGJKCId_MomGJKCId_MomPhysicalInventory"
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
        "formatter": {
          "type": "number",
          "precision": 2,
          "thousand": ",",
          "decimal": "."
        }
      }
    ],
    "multiSelect": false,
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
        name: 'dgmomglsymgjgzcrkmxbAddItem1',
        params: {
        }
    })
    public dgmomglsymgjgzcrkmxbAddItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglsymgjgzcrkmxbRemoveItem1',
        params: {
            id: '{DATA~/#{dgmomglsymgjgzcrkmxb-component}/dgmomglsymgjgzcrkmxbs/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public dgmomglsymgjgzcrkmxbRemoveItem1(commandParam?: any): Observable<any> { return; }

}