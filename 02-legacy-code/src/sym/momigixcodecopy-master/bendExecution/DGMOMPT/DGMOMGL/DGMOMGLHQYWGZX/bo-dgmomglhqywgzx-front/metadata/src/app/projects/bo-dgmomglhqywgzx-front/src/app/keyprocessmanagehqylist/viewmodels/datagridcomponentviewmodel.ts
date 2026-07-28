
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
        "resourceId": "jobNumber_a80bf06f_x7ki",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "jobNumber_a80bf06f_x7ki",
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
          "path": "jobNumber",
          "fullPath": "jobNumber",
          "isExpression": false,
          "value": "jobNumber"
        },
        "dataField": "jobNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工号",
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
        "resourceId": "partDrawNumber_54f551a3_i3i8",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "partDrawNumber_54f551a3_i3i8",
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
          "path": "partDrawNumber",
          "fullPath": "PartDrawNumber",
          "isExpression": false,
          "value": "partDrawNumber"
        },
        "dataField": "partDrawNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "部件号",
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
        "resourceId": "compdrawNumber_c2e1fdb3_iz5y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "compdrawNumber_c2e1fdb3_iz5y",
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
          "path": "compDrawNumber",
          "fullPath": "CompDrawNumber",
          "isExpression": false,
          "value": "compDrawNumber"
        },
        "dataField": "compDrawNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "零件号",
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
        "resourceId": "processNumber_fa127746_19hr",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "processNumber_fa127746_19hr",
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
          "path": "processNumber",
          "fullPath": "ProcessNumber",
          "isExpression": false,
          "value": "processNumber"
        },
        "dataField": "processNumber",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "流程号",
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
        "resourceId": "workCenter_bc589e7c_rtfe",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "workCenter_bc589e7c_rtfe",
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
          "path": "workCenter",
          "fullPath": "WorkCenter",
          "isExpression": false,
          "value": "workCenter"
        },
        "dataField": "workCenter",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "工作中心",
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
        "resourceId": "specifications_cc10869f_q97i",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "specifications_cc10869f_q97i",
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
          "path": "specifications",
          "fullPath": "Specifications",
          "isExpression": false,
          "value": "specifications"
        },
        "dataField": "specifications",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "规格",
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
        "resourceId": "weight_26e7adfa_z9m1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "weight_26e7adfa_z9m1",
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
          "path": "weight",
          "fullPath": "Weight",
          "isExpression": false,
          "value": "weight"
        },
        "dataField": "weight",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "重量",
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
        "resourceId": "materialQuality_58e98b24_0mte",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "materialQuality_58e98b24_0mte",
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
          "path": "materialQuality",
          "fullPath": "MaterialQuality",
          "isExpression": false,
          "value": "materialQuality"
        },
        "dataField": "materialQuality",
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
        "resourceId": "len_c805dc3e_ggcc",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "len_c805dc3e_ggcc",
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
          "path": "len",
          "fullPath": "Len",
          "isExpression": false,
          "value": "len"
        },
        "dataField": "len",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "长度",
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
        "resourceId": "cuttingMaterials_0385076e_6dg4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "cuttingMaterials_0385076e_6dg4",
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
          "path": "cuttingMaterials",
          "fullPath": "CuttingMaterials",
          "isExpression": false,
          "value": "cuttingMaterials"
        },
        "dataField": "cuttingMaterials",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "下料",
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
        "resourceId": "bevelingProcessing_30b4502f_6c4y",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "bevelingProcessing_30b4502f_6c4y",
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
          "path": "bevelingProcessing",
          "fullPath": "BevelingProcessing",
          "isExpression": false,
          "value": "bevelingProcessing"
        },
        "dataField": "bevelingProcessing",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "坡口加工",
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
        "resourceId": "splicingWelding_31f8d50f_d1qf",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "splicingWelding_31f8d50f_d1qf",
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
          "path": "splicingWelding",
          "fullPath": "SplicingWelding",
          "isExpression": false,
          "value": "splicingWelding"
        },
        "dataField": "splicingWelding",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "拼焊",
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
        "resourceId": "drawHoleLines_e967a3b6_h8q1",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "drawHoleLines_e967a3b6_h8q1",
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
          "path": "drawHoleLines",
          "fullPath": "DrawHoleLines",
          "isExpression": false,
          "value": "drawHoleLines"
        },
        "dataField": "drawHoleLines",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "划孔线",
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
        "resourceId": "drillBorHoles_f045f6da_fjt9",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "drillBorHoles_f045f6da_fjt9",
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
          "path": "drillBorHoles",
          "fullPath": "DrillBorHoles",
          "isExpression": false,
          "value": "drillBorHoles"
        },
        "dataField": "drillBorHoles",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "钻镗孔",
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
        "resourceId": "circumferentialWeld_a0173d08_qp9m",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "circumferentialWeld_a0173d08_qp9m",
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
          "path": "circumferentialWeld",
          "fullPath": "CircumferentialWeld",
          "isExpression": false,
          "value": "circumferentialWeld"
        },
        "dataField": "circumferentialWeld",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "环焊",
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
        "resourceId": "installEarPlates_d0124f63_y6dz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "installEarPlates_d0124f63_y6dz",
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
          "path": "installEarPlates",
          "fullPath": "InstallEarPlates",
          "isExpression": false,
          "value": "installEarPlates"
        },
        "dataField": "installEarPlates",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "装耳板",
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
        "resourceId": "installLargePipes_df93e5c0_ml2b",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "installLargePipes_df93e5c0_ml2b",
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
          "path": "installLargePipes",
          "fullPath": "InstallLargePipes",
          "isExpression": false,
          "value": "installLargePipes"
        },
        "dataField": "installLargePipes",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "装大管",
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
        "resourceId": "installSmallPipes_0b977464_2a12",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "installSmallPipes_0b977464_2a12",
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
          "path": "installSmallPipes",
          "fullPath": "InstallSmallPipes",
          "isExpression": false,
          "value": "installSmallPipes"
        },
        "dataField": "installSmallPipes",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "装小管",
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
        "resourceId": "installAccessories_63419eec_ql4x",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "installAccessories_63419eec_ql4x",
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
          "path": "installAccessories",
          "fullPath": "InstallAccessories",
          "isExpression": false,
          "value": "installAccessories"
        },
        "dataField": "installAccessories",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "装附件",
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
        "resourceId": "installWaterPressureCover_225f6c9b_n6wp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "installWaterPressureCover_225f6c9b_n6wp",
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
          "path": "installWaterPressureCover",
          "fullPath": "InstallWaterPressureCover",
          "isExpression": false,
          "value": "installWaterPressureCover"
        },
        "dataField": "installWaterPressureCover",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "装水压端盖",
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
        "resourceId": "heatTreatment_429b9781_0a9d",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "heatTreatment_429b9781_0a9d",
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
          "path": "heatTreatment",
          "fullPath": "HeatTreatment",
          "isExpression": false,
          "value": "heatTreatment"
        },
        "dataField": "heatTreatment",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "热处理",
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
        "resourceId": "waterPressureTest_8a977938_oe1v",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "waterPressureTest_8a977938_oe1v",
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
          "path": "waterPressureTest",
          "fullPath": "WaterPressureTest",
          "isExpression": false,
          "value": "waterPressureTest"
        },
        "dataField": "waterPressureTest",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "水压实验",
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
        "resourceId": "drawMarginLines_36f4db9f_u4b4",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "drawMarginLines_36f4db9f_u4b4",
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
          "path": "drawMarginLines",
          "fullPath": "DrawMarginLines",
          "isExpression": false,
          "value": "drawMarginLines"
        },
        "dataField": "drawMarginLines",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "画余量线",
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
      }
    ],
    "multiSelect": false,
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

}