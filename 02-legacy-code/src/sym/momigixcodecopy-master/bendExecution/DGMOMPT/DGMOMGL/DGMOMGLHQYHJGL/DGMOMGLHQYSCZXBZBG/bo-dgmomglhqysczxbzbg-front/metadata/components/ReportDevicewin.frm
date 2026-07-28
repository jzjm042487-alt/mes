{
  "Header" : {
    "Code" : "ReportDevicewin",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "报工设备弹窗",
    "FileName" : "ReportDevicewin.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "0eff9dc4-0852-4806-8c4b-b104256c22b5",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "7adbe594-f6bc-49ae-b691-93405a1f9c57",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "ReportDevicewin.frm",
      "Name" : "ReportDevicewin.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "0eff9dc4-0852-4806-8c4b-b104256c22b5",
    "Contents" : {
      "module" : {
        "id" : "ReportDevicewin",
        "code" : "ReportDevicewin",
        "name" : "报工设备弹窗",
        "caption" : "报工设备弹窗",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-08-03T06:46:18.226Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "58ebefe2-bc59-4fba-9c90-77adb9589cea",
          "eapiCode" : "ReportingEquipmentNew",
          "eapiName" : "报工设备",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "报工设备",
          "id" : "70d1fe36-ffa3-47d5-a592-29f96d9951ba",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "ReportingEquipmentNew",
          "variables" : [ {
            "$type" : "SimpleField",
            "defaultValue" : "",
            "multiLanguage" : false,
            "editor" : {
              "$type" : "TextBox"
            },
            "readonly" : false,
            "require" : false,
            "name" : "LineId",
            "id" : "2afd63a5-a8bf-4b0d-86a7-0ecb54666270",
            "type" : {
              "$type" : "StringType",
              "length" : 36,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "LineId",
            "bindingField" : "lineId",
            "bindingPath" : "lineId",
            "code" : "LineId",
            "label" : "lineId",
            "originalId" : "2afd63a5-a8bf-4b0d-86a7-0ecb54666270"
          } ],
          "entities" : [ {
            "name" : "班组派工单报工",
            "id" : "1960e3f7-53ac-40cb-b919-38173eee7b91",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "name" : "主键",
                "id" : "c79b8398-8468-4ba6-a378-36bacc5fbc45",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "label" : "id",
                "originalId" : "c79b8398-8468-4ba6-a378-36bacc5fbc45"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "版本",
                "id" : "3c96d3f7-571c-4f07-b2c4-f33387dd0976",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "3c96d3f7-571c-4f07-b2c4-f33387dd0976"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单主表",
                "id" : "72883fae-206d-43df-8fe3-17181703f0fc",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "派工单主表",
                    "id" : "239edea2-5af6-4390-8a7d-06f171fd7973",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrder.MomDispatchOrder",
                    "bindingField" : "momDispatchOrder",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder",
                    "code" : "MomDispatchOrder",
                    "label" : "momDispatchOrder",
                    "originalId" : "239edea2-5af6-4390-8a7d-06f171fd7973"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "123a6cf2-88b7-4baa-8b69-83f7e8b1325b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrder.MomDispatchOrder_ID",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_ID",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_ID",
                    "code" : "ID",
                    "label" : "momDispatchOrder_ID",
                    "originalId" : "123a6cf2-88b7-4baa-8b69-83f7e8b1325b"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_qty",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number"
                    },
                    "code" : "qty",
                    "label" : "momDispatchOrder_qty",
                    "id" : "5a8d505b-b49a-4102-9c59-ecad0210dfd7",
                    "originalId" : "5a8d505b-b49a-4102-9c59-ecad0210dfd7",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_qty",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_qty",
                    "name" : "计划数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_finishedNum",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "finishedNum",
                    "label" : "momDispatchOrder_finishedNum",
                    "id" : "aa0f2626-e965-46aa-9a7e-74e17edc0319",
                    "originalId" : "aa0f2626-e965-46aa-9a7e-74e17edc0319",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_finishedNum",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_finishedNum",
                    "name" : "已报数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_projectName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "projectName",
                    "label" : "momDispatchOrder_projectName",
                    "id" : "4fbaaa34-28dd-4a25-9c8f-f0d28d082453",
                    "originalId" : "4fbaaa34-28dd-4a25-9c8f-f0d28d082453",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_projectName",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_projectName",
                    "name" : "项目名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_jobNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "jobNumber",
                    "label" : "momDispatchOrder_jobNumber",
                    "id" : "6bc956f9-7a1e-4781-b37a-81f4923027c4",
                    "originalId" : "6bc956f9-7a1e-4781-b37a-81f4923027c4",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_jobNumber",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_jobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_partsDrawingNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "partsDrawingNumber",
                    "label" : "momDispatchOrder_partsDrawingNumber",
                    "id" : "d8d2647e-05f2-46fb-bae4-541cb223a3f0",
                    "originalId" : "d8d2647e-05f2-46fb-bae4-541cb223a3f0",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_partsDrawingNumber",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_partsDrawingNumber",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_batchNo",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "batchNo",
                    "label" : "momDispatchOrder_batchNo",
                    "id" : "bf25e8b9-c5c3-4234-b9bb-08d1b7be7949",
                    "originalId" : "bf25e8b9-c5c3-4234-b9bb-08d1b7be7949",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_batchNo",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_batchNo",
                    "name" : "批次号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_partsDrawingName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "partsDrawingName",
                    "label" : "momDispatchOrder_partsDrawingName",
                    "id" : "75f16bc9-a257-445a-aef8-eb45cdcaf2af",
                    "originalId" : "75f16bc9-a257-445a-aef8-eb45cdcaf2af",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_partsDrawingName",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_partsDrawingName",
                    "name" : "部件名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_componentDrawingNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "componentDrawingNumber",
                    "label" : "momDispatchOrder_componentDrawingNumber",
                    "id" : "ec6686b3-5544-4a29-824d-dbd54b899094",
                    "originalId" : "ec6686b3-5544-4a29-824d-dbd54b899094",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_componentDrawingNumber",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_componentDrawingNumber",
                    "name" : "零件图号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDispatchOrder.MomDispatchOrder_componentDrawingName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "componentDrawingName",
                    "label" : "momDispatchOrder_componentDrawingName",
                    "id" : "6f1d3e98-2763-4a99-8303-b8e7ed7f2b80",
                    "originalId" : "6f1d3e98-2763-4a99-8303-b8e7ed7f2b80",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_componentDrawingName",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_componentDrawingName",
                    "name" : "零件名称"
                  } ],
                  "primary" : "momDispatchOrder",
                  "entities" : [ ],
                  "name" : "dispatchOrder239e",
                  "displayName" : "班组派工单派工"
                },
                "path" : "MomDispatchOrder",
                "bindingField" : "momDispatchOrder",
                "bindingPath" : "momDispatchOrder",
                "code" : "MomDispatchOrder",
                "label" : "momDispatchOrder",
                "originalId" : "72883fae-206d-43df-8fe3-17181703f0fc"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单明细",
                "id" : "2ff91434-2aaf-4f54-a49e-146303ba8567",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "派工单明细",
                    "id" : "06ce9b3d-fa45-4e16-8522-1dde1221edbe",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail",
                    "bindingField" : "momDispatchOrderDetail",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail",
                    "code" : "MomDispatchOrderDetail",
                    "label" : "momDispatchOrderDetail",
                    "originalId" : "06ce9b3d-fa45-4e16-8522-1dde1221edbe"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "a0c7f14c-2c25-4bf5-9f59-72a828d772ba",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_ID",
                    "code" : "ID",
                    "label" : "momDispatchOrderDetail_ID",
                    "originalId" : "a0c7f14c-2c25-4bf5-9f59-72a828d772ba"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "派工单ID",
                    "id" : "25fa90db-08f7-4320-8ddb-8e25db6a3ecb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId",
                    "code" : "dispatchOrderId",
                    "label" : "momDispatchOrderDetail_dispatchOrderId",
                    "originalId" : "25fa90db-08f7-4320-8ddb-8e25db6a3ecb"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "计划日期",
                    "id" : "dd16e717-7446-481c-8d9d-edf63496c894",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_planDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_planDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_planDate",
                    "code" : "planDate",
                    "label" : "momDispatchOrderDetail_planDate",
                    "originalId" : "dd16e717-7446-481c-8d9d-edf63496c894"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "派工数量(班计划数量)",
                    "id" : "be42461e-7d2e-4ed9-94e5-cd7f3ec03c18",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchNumber",
                    "code" : "dispatchNumber",
                    "label" : "momDispatchOrderDetail_dispatchNumber",
                    "originalId" : "be42461e-7d2e-4ed9-94e5-cd7f3ec03c18"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料规格(来源于物料基础数据表)",
                    "id" : "9af433b0-efff-4069-bde8-1dabf33f50f8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification",
                    "code" : "materialSpecification",
                    "label" : "momDispatchOrderDetail_materialSpecification",
                    "originalId" : "9af433b0-efff-4069-bde8-1dabf33f50f8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "班组",
                    "id" : "a182625b-66d5-42ea-8b2f-40e0ad32333d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId",
                    "code" : "teamId",
                    "label" : "momDispatchOrderDetail_teamId",
                    "originalId" : "a182625b-66d5-42ea-8b2f-40e0ad32333d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "计划结束时间",
                    "id" : "b37a18e8-7ce6-4a8f-af0b-251610d5f143",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_planEndDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_planEndDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_planEndDate",
                    "code" : "planEndDate",
                    "label" : "momDispatchOrderDetail_planEndDate",
                    "originalId" : "b37a18e8-7ce6-4a8f-af0b-251610d5f143"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "报工数量",
                    "id" : "01af4cdd-062a-4f50-8cb8-861a09be37a8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_reportQty",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_reportQty",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_reportQty",
                    "code" : "reportQty",
                    "label" : "momDispatchOrderDetail_reportQty",
                    "originalId" : "01af4cdd-062a-4f50-8cb8-861a09be37a8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "318fee25-e0e5-4524-a0fd-1be0541bf3a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_ID",
                    "code" : "ID(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_ID",
                    "originalId" : "318fee25-e0e5-4524-a0fd-1be0541bf3a9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "批次号",
                    "id" : "9b22c5b3-ab21-4bea-a779-90a1e65985fa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_batchNo",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo",
                    "code" : "batchNo(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_batchNo",
                    "originalId" : "9b22c5b3-ab21-4bea-a779-90a1e65985fa"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工号",
                    "id" : "b2bde697-29f0-43bf-add8-9711633fdc85",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "code" : "jobNumber(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "originalId" : "b2bde697-29f0-43bf-add8-9711633fdc85"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "部件图号",
                    "id" : "5650d396-d941-4e1f-bc3b-8bfc65219de7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "code" : "partsDrawingNumber(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "originalId" : "5650d396-d941-4e1f-bc3b-8bfc65219de7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "零件图号",
                    "id" : "a220e3b2-59e1-4308-bb3d-d86ef2a856e6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "code" : "componentDrawingNumber(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "originalId" : "a220e3b2-59e1-4308-bb3d-d86ef2a856e6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "零件名称",
                    "id" : "10d3b501-09ae-44be-99c1-d05f34aa5868",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "code" : "componentDrawingName(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "originalId" : "10d3b501-09ae-44be-99c1-d05f34aa5868"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工序名称",
                    "id" : "a38b9120-f2a7-4c70-af1d-96a9b42092a7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processName",
                    "code" : "processName(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_processName",
                    "originalId" : "a38b9120-f2a7-4c70-af1d-96a9b42092a7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工序内容",
                    "id" : "cbc07005-0ef6-4d68-8bff-609d30d7f1d1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 2000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processContent",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processContent",
                    "code" : "processContent(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_processContent",
                    "originalId" : "cbc07005-0ef6-4d68-8bff-609d30d7f1d1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工序序号",
                    "id" : "3728a7a7-531d-430e-9ded-00c1204d09f9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 10,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "code" : "processSerialNumber(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "originalId" : "3728a7a7-531d-430e-9ded-00c1204d09f9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "单件工时",
                    "id" : "6edbea0c-8a4e-477d-b1f3-f6f841544d2d",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 8,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 4
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "code" : "singleManHour(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "originalId" : "6edbea0c-8a4e-477d-b1f3-f6f841544d2d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "准结工时",
                    "id" : "08bafae8-a772-4254-996d-89990b46258f",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 8,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 4
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "code" : "quasiManHour(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "originalId" : "08bafae8-a772-4254-996d-89990b46258f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "合计工时",
                    "id" : "49594fd6-43b6-412e-bd6f-930b7f98e750",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 8,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 4
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "code" : "baseTotalManHour(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "originalId" : "49594fd6-43b6-412e-bd6f-930b7f98e750"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "计划开始时间",
                    "id" : "cac95543-5cbb-4055-a78d-f1cff249cb08",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_beginDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_beginDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_beginDate",
                    "code" : "beginDate(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_beginDate",
                    "originalId" : "cac95543-5cbb-4055-a78d-f1cff249cb08"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "计划结束时间",
                    "id" : "17bbd99e-2bc5-48dd-a84a-ed60edd5a588",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_endDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_endDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_endDate",
                    "code" : "endDate(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_endDate",
                    "originalId" : "17bbd99e-2bc5-48dd-a84a-ed60edd5a588"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "41d437cc-fbbd-44a2-9b3b-a946cb91e0a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_reporterId_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_reporterId_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_reporterId_ID",
                    "code" : "ID(reporterId)",
                    "label" : "momDispatchOrderDetail_reporterId_ID",
                    "originalId" : "41d437cc-fbbd-44a2-9b3b-a946cb91e0a9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "30eb8e35-d3b9-436c-90a7-384a3b2aa0e6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification_MomSpecification",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification_MomSpecification",
                    "code" : "MomSpecification(materialSpecification)",
                    "label" : "momDispatchOrderDetail_materialSpecification_MomSpecification",
                    "originalId" : "30eb8e35-d3b9-436c-90a7-384a3b2aa0e6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "6eea82ad-e01c-48aa-b6b2-de055185f4e7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId_ID",
                    "code" : "ID(teamId)",
                    "label" : "momDispatchOrderDetail_teamId_ID",
                    "originalId" : "6eea82ad-e01c-48aa-b6b2-de055185f4e7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "班组名称",
                    "id" : "821446f0-b533-4875-a07e-1e89946dcebd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_MomTeamName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId_MomTeamName",
                    "code" : "MomTeamName(teamId)",
                    "label" : "momDispatchOrderDetail_teamId_MomTeamName",
                    "originalId" : "821446f0-b533-4875-a07e-1e89946dcebd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "e166bbd2-77f6-4832-9667-173df0dcd609",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamClasses_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamClasses_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamClasses_ID",
                    "code" : "ID(teamClasses)",
                    "label" : "momDispatchOrderDetail_teamClasses_ID",
                    "originalId" : "e166bbd2-77f6-4832-9667-173df0dcd609"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "项目名称",
                    "id" : "901f395b-43c5-4f5b-ab1d-a5fea763be0b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_projectName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_projectName",
                    "code" : "projectName(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_projectName",
                    "originalId" : "901f395b-43c5-4f5b-ab1d-a5fea763be0b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "部件名称",
                    "id" : "938eac65-f661-4d68-a514-1ae866ff371f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "code" : "partsDrawingName(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "originalId" : "938eac65-f661-4d68-a514-1ae866ff371f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "计划数量",
                    "id" : "128ee0fd-54df-4c2c-9813-c833c546a8c8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_qty",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_qty",
                    "code" : "qty(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_qty",
                    "originalId" : "128ee0fd-54df-4c2c-9813-c833c546a8c8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "已报数量",
                    "id" : "04192d9b-2293-4b26-aee6-fdd304f81459",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "code" : "finishedNum(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "originalId" : "04192d9b-2293-4b26-aee6-fdd304f81459"
                  } ],
                  "primary" : "momDispatchOrderDetail",
                  "entities" : [ ],
                  "name" : "dispatchOrderDetail06ce",
                  "displayName" : "派工单详情"
                },
                "path" : "MomDispatchOrderDetail",
                "bindingField" : "momDispatchOrderDetail",
                "bindingPath" : "momDispatchOrderDetail",
                "code" : "MomDispatchOrderDetail",
                "label" : "momDispatchOrderDetail",
                "originalId" : "2ff91434-2aaf-4f54-a49e-146303ba8567"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "产线信息",
                "id" : "ecbc306f-fff6-48b1-8742-bcec1c4c0d13",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "productionLineInfo",
                "bindingField" : "productionLineInfo",
                "bindingPath" : "productionLineInfo",
                "code" : "productionLineInfo",
                "label" : "productionLineInfo",
                "originalId" : "ecbc306f-fff6-48b1-8742-bcec1c4c0d13"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "产线名称",
                "id" : "375c4167-1557-417f-88af-4e5f0f27b6ff",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "productionLineName",
                "bindingField" : "productionLineName",
                "bindingPath" : "productionLineName",
                "code" : "productionLineName",
                "label" : "productionLineName",
                "originalId" : "375c4167-1557-417f-88af-4e5f0f27b6ff"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "执行工序",
                "id" : "48bf4863-cd9d-424b-9184-455f87bb7433",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "executeProcess",
                "bindingField" : "executeProcess",
                "bindingPath" : "executeProcess",
                "code" : "executeProcess",
                "label" : "executeProcess",
                "originalId" : "48bf4863-cd9d-424b-9184-455f87bb7433"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "设备报工数量",
                "id" : "d0639be3-6085-41b7-88c9-c43185f0de83",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "ReportingEquipment",
                "bindingField" : "reportingEquipment",
                "bindingPath" : "reportingEquipment",
                "code" : "ReportingEquipment",
                "label" : "reportingEquipment",
                "originalId" : "d0639be3-6085-41b7-88c9-c43185f0de83"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "产线编号",
                "id" : "fe15a0d6-4478-4a95-8cf6-40118d3c7cc1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "productionLineCode",
                "bindingField" : "productionLineCode",
                "bindingPath" : "productionLineCode",
                "code" : "productionLineCode",
                "label" : "productionLineCode",
                "originalId" : "fe15a0d6-4478-4a95-8cf6-40118d3c7cc1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "料箱条码",
                "id" : "f49fab7f-11d8-4b83-b54e-a2c8701bc626",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBinBarCode",
                "bindingField" : "momBinBarCode",
                "bindingPath" : "momBinBarCode",
                "code" : "MomBinBarCode",
                "label" : "momBinBarCode",
                "originalId" : "f49fab7f-11d8-4b83-b54e-a2c8701bc626"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "完工数量(实际报工)",
                "id" : "142ffdd9-41ad-47c8-b764-944172a41695",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCompletedQuantNo",
                "bindingField" : "momCompletedQuantNo",
                "bindingPath" : "momCompletedQuantNo",
                "code" : "MomCompletedQuantNo",
                "label" : "momCompletedQuantNo",
                "originalId" : "142ffdd9-41ad-47c8-b764-944172a41695"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "数据标识",
                "id" : "15839eb7-9316-44ac-87e1-f566045744f0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "UUID",
                "code" : "UUID",
                "label" : "uuid",
                "bindingPath" : "uuid",
                "bindingField" : "uuid",
                "originalId" : "15839eb7-9316-44ac-87e1-f566045744f0"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomSettlementState",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "未结算",
                    "value" : "0"
                  }, {
                    "name" : "已结算",
                    "value" : "1"
                  }, {
                    "name" : "已驳回",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum"
                },
                "code" : "MomSettlementState",
                "label" : "momSettlementState",
                "id" : "fa5ab3e8-19d7-4f63-89bf-07aeae5c9e1c",
                "originalId" : "fa5ab3e8-19d7-4f63-89bf-07aeae5c9e1c",
                "bindingField" : "momSettlementState",
                "bindingPath" : "momSettlementState",
                "name" : "结算状态"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomSynchronizationStatus",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "未同步",
                    "value" : "0"
                  }, {
                    "name" : "已同步",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum"
                },
                "code" : "MomSynchronizationStatus",
                "label" : "momSynchronizationStatus",
                "id" : "0f1ce0eb-9b53-44e5-a829-8719babffbb1",
                "originalId" : "0f1ce0eb-9b53-44e5-a829-8719babffbb1",
                "bindingField" : "momSynchronizationStatus",
                "bindingPath" : "momSynchronizationStatus",
                "name" : "同步状态"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomFailureReason",
                "type" : {
                  "$type" : "TextType",
                  "displayName" : "文本",
                  "length" : 0,
                  "name" : "Text"
                },
                "code" : "MomFailureReason",
                "label" : "momFailureReason",
                "id" : "dcc45fb2-fba8-41a0-a2cb-a605340a3763",
                "originalId" : "dcc45fb2-fba8-41a0-a2cb-a605340a3763",
                "bindingField" : "momFailureReason",
                "bindingPath" : "momFailureReason",
                "name" : "失败原因"
              }, {
                "$type" : "ComplexField",
                "path" : "MomProductionLine",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomProductionLine.MomProductionLine",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomProductionLine",
                    "label" : "momProductionLine",
                    "id" : "65242deb-78b2-4fee-8a47-30a201eae1cb",
                    "originalId" : "65242deb-78b2-4fee-8a47-30a201eae1cb",
                    "bindingField" : "momProductionLine",
                    "bindingPath" : "momProductionLine.momProductionLine",
                    "name" : "产线id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomProductionLine.MomProductionLine_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momProductionLine_ID",
                    "id" : "7d784aef-cf39-47d0-b18a-d4e58fbafa64",
                    "originalId" : "7d784aef-cf39-47d0-b18a-d4e58fbafa64",
                    "bindingField" : "momProductionLine_MomProductionLine_ID",
                    "bindingPath" : "momProductionLine.momProductionLine_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomProductionLine.MomProductionLine_MomLineName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineName",
                    "label" : "momProductionLine_MomLineName",
                    "id" : "6a8c49e8-68b2-4cfd-8f28-6dd565f818c4",
                    "originalId" : "6a8c49e8-68b2-4cfd-8f28-6dd565f818c4",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineName",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineName",
                    "name" : "产线名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomProductionLine.MomProductionLine_MomLineCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineCode",
                    "label" : "momProductionLine_MomLineCode",
                    "id" : "90d49b21-737f-462d-a68e-a334437e8bb6",
                    "originalId" : "90d49b21-737f-462d-a68e-a334437e8bb6",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineCode",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineCode",
                    "name" : "产线编码"
                  } ],
                  "entities" : [ ],
                  "primary" : "momProductionLine",
                  "displayName" : "产线管理",
                  "name" : "DgYjylineManagement6524"
                },
                "code" : "MomProductionLine",
                "label" : "momProductionLine",
                "id" : "f0b7c93e-baf4-4f8a-86b6-63a557f88eb5",
                "originalId" : "f0b7c93e-baf4-4f8a-86b6-63a557f88eb5",
                "bindingField" : "momProductionLine",
                "bindingPath" : "momProductionLine",
                "name" : "产线id"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomPeportingWorker",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomPeportingWorker",
                "label" : "momPeportingWorker",
                "id" : "bcab0331-8094-4b4f-87ad-2fde2fa5c420",
                "originalId" : "bcab0331-8094-4b4f-87ad-2fde2fa5c420",
                "bindingField" : "momPeportingWorker",
                "bindingPath" : "momPeportingWorker",
                "name" : "报工人（临时展示字段）"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomEndTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "code" : "MomEndTime",
                "label" : "momEndTime",
                "id" : "32394760-4101-4838-9efb-2f16749f036d",
                "originalId" : "32394760-4101-4838-9efb-2f16749f036d",
                "bindingField" : "momEndTime",
                "bindingPath" : "momEndTime",
                "name" : "完工时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomReportingEquipment",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 0,
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number"
                },
                "code" : "MomReportingEquipment",
                "label" : "momReportingEquipment",
                "id" : "1daba559-5085-4ac8-a135-db0ba29b4a68",
                "originalId" : "1daba559-5085-4ac8-a135-db0ba29b4a68",
                "bindingField" : "momReportingEquipment",
                "bindingPath" : "momReportingEquipment",
                "name" : "设备报工"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "班组报工单明细",
                "id" : "868b7d4e-764d-4917-b4d6-eb1ffe884a50",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "name" : "主键",
                    "id" : "53abce7c-56a4-4dde-8e0b-676f427a340f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "code" : "ID",
                    "label" : "id",
                    "originalId" : "53abce7c-56a4-4dde-8e0b-676f427a340f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "a5d419af-a803-4e08-b8a0-487f0496c7af",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "a5d419af-a803-4e08-b8a0-487f0496c7af"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "是否本班组",
                    "id" : "1bc2d933-a548-466e-9417-5c68d9bfb950",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "是",
                        "value" : "0"
                      }, {
                        "name" : "否",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomIsThisTeam",
                    "bindingField" : "momIsThisTeam",
                    "bindingPath" : "momIsThisTeam",
                    "code" : "MomIsThisTeam",
                    "label" : "momIsThisTeam",
                    "originalId" : "1bc2d933-a548-466e-9417-5c68d9bfb950"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "完工数量",
                    "id" : "92b9bd11-3263-4b38-b8af-58f16a37c5bb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCompletedQuantNo",
                    "bindingField" : "momCompletedQuantNo",
                    "bindingPath" : "momCompletedQuantNo",
                    "code" : "MomCompletedQuantNo",
                    "label" : "momCompletedQuantNo",
                    "originalId" : "92b9bd11-3263-4b38-b8af-58f16a37c5bb"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "班组",
                    "id" : "8f149fb4-f12b-4564-bcb9-76c3ce5c6689",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "班组",
                        "id" : "80f0b6b7-e66e-400a-a7d9-04f1cba1f47f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomTeamGroup.MomTeamGroup",
                        "bindingField" : "momTeamGroup",
                        "bindingPath" : "momTeamGroup.momTeamGroup",
                        "code" : "MomTeamGroup",
                        "label" : "momTeamGroup",
                        "originalId" : "80f0b6b7-e66e-400a-a7d9-04f1cba1f47f"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "4117faaf-1cea-44aa-8537-8a02564915b7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomTeamGroup.MomTeamGroup_ID",
                        "bindingField" : "momTeamGroup_MomTeamGroup_ID",
                        "bindingPath" : "momTeamGroup.momTeamGroup_ID",
                        "code" : "ID",
                        "label" : "momTeamGroup_ID",
                        "originalId" : "4117faaf-1cea-44aa-8537-8a02564915b7"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "班组名称",
                        "id" : "f0f57a66-016a-4ea9-90f3-52e7af937e62",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomTeamGroup.MomTeamGroup_MomTeamName",
                        "bindingField" : "momTeamGroup_MomTeamGroup_MomTeamName",
                        "bindingPath" : "momTeamGroup.momTeamGroup_MomTeamName",
                        "code" : "MomTeamName",
                        "label" : "momTeamGroup_MomTeamName",
                        "originalId" : "f0f57a66-016a-4ea9-90f3-52e7af937e62"
                      } ],
                      "primary" : "momTeamGroup",
                      "entities" : [ ],
                      "name" : "DGMOMGLHQYBZGL80f0",
                      "displayName" : "班组管理"
                    },
                    "path" : "MomTeamGroup",
                    "bindingField" : "momTeamGroup",
                    "bindingPath" : "momTeamGroup",
                    "code" : "MomTeamGroup",
                    "label" : "momTeamGroup",
                    "originalId" : "8f149fb4-f12b-4564-bcb9-76c3ce5c6689"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "报工人",
                    "id" : "39579738-4900-428d-bbd6-fd9eedd49944",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "报工人",
                        "id" : "9ea949c5-6b91-43d6-ab1a-8d17373ad3ed",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId",
                        "code" : "MomEmployeeId",
                        "label" : "momEmployeeId",
                        "originalId" : "9ea949c5-6b91-43d6-ab1a-8d17373ad3ed"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "ID",
                        "id" : "871d30ad-c392-4d21-aae3-3eb34b255155",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                        "code" : "ID",
                        "label" : "momEmployeeId_ID",
                        "originalId" : "871d30ad-c392-4d21-aae3-3eb34b255155"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "名称",
                        "id" : "51fb6c01-b792-477b-800b-02a666ab4d1b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                        "code" : "Name",
                        "label" : "momEmployeeId_Name",
                        "originalId" : "51fb6c01-b792-477b-800b-02a666ab4d1b"
                      } ],
                      "primary" : "momEmployeeId",
                      "entities" : [ ],
                      "name" : "GspUser9ea9",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId",
                    "code" : "MomEmployeeId",
                    "label" : "momEmployeeId",
                    "originalId" : "39579738-4900-428d-bbd6-fd9eedd49944"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "报工人（临时）",
                    "id" : "1177c616-ac1f-4ebe-b900-4df5b803eebc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomUserName",
                    "bindingField" : "momUserName",
                    "bindingPath" : "momUserName",
                    "code" : "MomUserName",
                    "label" : "momUserName",
                    "originalId" : "1177c616-ac1f-4ebe-b900-4df5b803eebc"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段1",
                    "id" : "2611dd24-0f1e-4d1b-b89f-18adcc8e69fe",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "code" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "2611dd24-0f1e-4d1b-b89f-18adcc8e69fe"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段2",
                    "id" : "431d447e-9027-4cf5-99fc-1685a2227be9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "code" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "431d447e-9027-4cf5-99fc-1685a2227be9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段3",
                    "id" : "bfd44431-e1a5-43c8-a57a-b17d52ff6096",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "code" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "bfd44431-e1a5-43c8-a57a-b17d52ff6096"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段4",
                    "id" : "61a5fcb7-7951-44d9-83cf-75d5ef2fb1b1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "code" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "61a5fcb7-7951-44d9-83cf-75d5ef2fb1b1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段5",
                    "id" : "63f0efe0-0c8e-454a-a0e8-895f46daf0b3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "code" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "63f0efe0-0c8e-454a-a0e8-895f46daf0b3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段6",
                    "id" : "45228273-9e5a-4ead-b404-4393fa6850af",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "code" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "45228273-9e5a-4ead-b404-4393fa6850af"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段7",
                    "id" : "b408e06a-4f9d-4e43-82e0-ad531f3d2b5b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "code" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "b408e06a-4f9d-4e43-82e0-ad531f3d2b5b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段8",
                    "id" : "a9b5ac5b-2b9d-4336-9b39-ba7de0c4b583",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "code" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "a9b5ac5b-2b9d-4336-9b39-ba7de0c4b583"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段9",
                    "id" : "8b8ec44b-ed5c-49dc-8e12-d87f8a14a4db",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "code" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "8b8ec44b-ed5c-49dc-8e12-d87f8a14a4db"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "备用字段10",
                    "id" : "4ca35125-442f-4a97-869a-2043bb260cff",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "code" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "4ca35125-442f-4a97-869a-2043bb260cff"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数据新增和更新的人和时间",
                    "id" : "7fb07f62-1791-41c4-85dc-a74ea81876ee",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "7fb07f62-1791-41c4-85dc-a74ea81876ee"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "是否弃用(0:否，1: 是)",
                    "id" : "03fa9b0a-2db6-4fee-9939-285bb0cc7bb0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlsAbandon",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "code" : "MomlsAbandon",
                    "label" : "momlsAbandon",
                    "originalId" : "03fa9b0a-2db6-4fee-9939-285bb0cc7bb0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "6dcb8b9e-3523-48fb-9eb1-7d69ee5f8f94",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "6dcb8b9e-3523-48fb-9eb1-7d69ee5f8f94"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "DGMOMHQYBZBGDMX",
                  "displayName" : "班组报工单明细"
                },
                "code" : "DGMOMHQYBZBGDMX",
                "label" : "dgmomhqybzbgdmxs"
              } ],
              "name" : "DGMOMGLSCZXBZBG",
              "displayName" : "班组派工单报工"
            },
            "code" : "DGMOMGLSCZXBZBG",
            "label" : "dgmomglsczxbzbgs"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/ReportingEquipmentNew"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "ReportDevicewin_state_machine",
          "name" : "报工设备弹窗_frm",
          "uri" : "e7e62b36-fa51-49a5-9453-89c4da2028b6",
          "code" : "ReportDevicewin_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组派工单报工",
          "fields" : [ ],
          "stateMachine" : "ReportDevicewin_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "执行加载页面后初始方法",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "{UISTATE~/#{root-component}/action}",
              "defaultValue" : null
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "code" : "LoadAndAdd1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndAdd",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "code" : "LoadAndView1",
            "name" : "查看一条数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "transitionActionParamName",
              "shownName" : "状态迁移动作参数编号",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndView",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "code" : "LoadAndEdit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待编辑数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            }, {
              "name" : "transitionActionParamName",
              "shownName" : "状态迁移动作参数编号",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndEdit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "code" : "ChangeItem1",
            "name" : "切换上一条或下一条1",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "prev",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "code" : "ChangeItem2",
            "name" : "切换上一条或下一条2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "next",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a2ab8b43-41f5-4748-86e5-6b872288f913",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_7725",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"buttonClick\",\"id\":\"{DATA~/#{basic-form-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "7a9769ed-2781-421e-ab44-445a4a96f896",
            "code" : "buttonClick",
            "name" : "取消点击事件",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d889821f-fc6e-4823-a90f-183f98dacae0",
            "code" : "rootviewmodelbuttonClick1",
            "name" : "测试数据1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "5e352ad7-f63f-4cc0-bf37-53931f05076a",
            "code" : "buttonClick2",
            "name" : "报工点击事件2",
            "params" : [ {
              "name" : "momCompletedQuantNo",
              "shownName" : "momCompletedQuantNo",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "reportingEquipment",
              "shownName" : "reportingEquipment",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "dispatchOrderId_qty",
              "shownName" : "dispatchOrderId_qty",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "finishedNum",
              "shownName" : "finishedNum",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick2",
            "cmpId" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2206b89d-0f6a-4384-89f5-3a3e1f3c340e",
            "code" : "rootviewmodelbuttonClick21",
            "name" : "报工校验并弹窗1",
            "params" : [ {
              "name" : "momCompletedQuantNo",
              "shownName" : "momCompletedQuantNo",
              "value" : "{DATA~/#{basic-form-component}/momCompletedQuantNo}",
              "defaultValue" : null
            }, {
              "name" : "reportingEquipment",
              "shownName" : "reportingEquipment",
              "value" : "{DATA~/#{basic-form-component}/reportingEquipment}",
              "defaultValue" : null
            }, {
              "name" : "dispatchOrderId_qty",
              "shownName" : "dispatchOrderId_qty",
              "value" : "{DATA~/#{basic-form-component}/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_qty}",
              "defaultValue" : null
            }, {
              "name" : "finishedNum",
              "shownName" : "finishedNum",
              "value" : "{DATA~/#{basic-form-component}/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_finishedNum}",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick2",
            "cmpId" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "fd61afd9-616a-4ce5-9e99-b0f5e56b55d3",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "2afd63a5-a8bf-4b0d-86a7-0ecb54666270",
            "code" : "lineid",
            "name" : "lineid",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "c0d1f687-50b6-4579-8385-1c8541db56db",
            "code" : "uuid",
            "name" : "uuid",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "班组派工单报工",
          "fields" : [ {
            "type" : "Form",
            "id" : "ecbc306f-fff6-48b1-8742-bcec1c4c0d13",
            "fieldName" : "productionLineInfo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "375c4167-1557-417f-88af-4e5f0f27b6ff",
            "fieldName" : "productionLineName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "48bf4863-cd9d-424b-9184-455f87bb7433",
            "fieldName" : "executeProcess",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "901f395b-43c5-4f5b-ab1d-a5fea763be0b",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "938eac65-f661-4d68-a514-1ae866ff371f",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5650d396-d941-4e1f-bc3b-8bfc65219de7",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a220e3b2-59e1-4308-bb3d-d86ef2a856e6",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "10d3b501-09ae-44be-99c1-d05f34aa5868",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d0639be3-6085-41b7-88c9-c43185f0de83",
            "fieldName" : "reportingEquipment",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "设备报工",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "128ee0fd-54df-4c2c-9813-c833c546a8c8",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "04192d9b-2293-4b26-aee6-fdd304f81459",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "fe15a0d6-4478-4a95-8cf6-40118d3c7cc1",
            "fieldName" : "productionLineCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "142ffdd9-41ad-47c8-b764-944172a41695",
            "fieldName" : "momCompletedQuantNo",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "实际报工"
            }
          }, {
            "type" : "Form",
            "id" : "b2bde697-29f0-43bf-add8-9711633fdc85",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "9b22c5b3-ab21-4bea-a779-90a1e65985fa",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f49fab7f-11d8-4b83-b54e-a2c8701bc626",
            "fieldName" : "momBinBarCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "587a5855-6685-4ddd-a516-6e585139a331",
            "code" : "basicformviewmodelbuttonClick1",
            "name" : "测试数据1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-card  f-page-is-midcard"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-layout",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-layout"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block",
                  "style" : "width:100%;"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "page-header",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-page-header"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "header-nav",
                    "type" : "ContentContainer",
                    "appearance" : {
                      "class" : "f-page-header-base"
                    },
                    "size" : null,
                    "contents" : [ {
                      "id" : "header-title-container",
                      "type" : "ContentContainer",
                      "appearance" : {
                        "class" : "f-title"
                      },
                      "size" : null,
                      "contents" : [ {
                        "id" : "page-header-title",
                        "type" : "HtmlTemplate",
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'报工设备弹窗'}}</h4>"
                      } ],
                      "visible" : true,
                      "isScrollspyContainer" : false,
                      "isLikeCardContainer" : false
                    }, {
                      "id" : "page-header-toolbar",
                      "type" : "ToolBar",
                      "appearance" : {
                        "class" : "col-7 f-toolbar"
                      },
                      "size" : null,
                      "items" : [ {
                        "id" : "button-add",
                        "type" : "ToolBarItem",
                        "text" : "新增",
                        "appearance" : {
                          "class" : "btn-primary"
                        },
                        "disable" : "!viewModel.stateMachine['canAdd']",
                        "visible" : true,
                        "click" : "Add1",
                        "items" : [ ],
                        "usageMode" : "button",
                        "modalConfig" : null
                      }, {
                        "id" : "button-edit",
                        "type" : "ToolBarItem",
                        "text" : "编辑",
                        "appearance" : null,
                        "disable" : "!viewModel.stateMachine['canEdit']",
                        "visible" : true,
                        "click" : "Edit1",
                        "items" : [ ],
                        "usageMode" : "button",
                        "modalConfig" : null
                      } ],
                      "visible" : true,
                      "buttonSize" : "default",
                      "popDirection" : "default"
                    } ],
                    "visible" : true,
                    "isScrollspyContainer" : false,
                    "isLikeCardContainer" : false
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                }, {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "modalcontainer_7725",
                  "type" : "ModalContainer",
                  "appearance" : null,
                  "visible" : true,
                  "contentType" : "form",
                  "externalCmp" : "ReportDeviceCon-3khl-component",
                  "url" : null,
                  "useIsolateJs" : false,
                  "component" : "ReportDeviceCon-3khl-component-ReportDeviceCon-root-component"
                }, {
                  "id" : "footer-buttons",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-btn-wrapper d-block"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "button-save",
                    "type" : "Button",
                    "text" : "报工",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelbuttonClick21",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  }, {
                    "id" : "Button-cloned-e46s",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false,
                "inlineStyle" : null
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "basic-form-component",
          "type" : "Component",
          "viewModel" : "basic-form-viewmodel",
          "componentType" : "form-col-2",
          "appearance" : {
            "class" : "f-struct-wrapper"
          },
          "onInit" : null,
          "contents" : [ {
            "id" : "basic-form-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-form f-section-in-mainsubcard"
            },
            "visible" : true,
            "mainTitle" : "报工弹窗",
            "subTitle" : "",
            "headerClass" : "",
            "titleClass" : "",
            "extendedHeaderAreaClass" : "",
            "toolbarClass" : "",
            "extendedAreaClass" : "",
            "contentTemplateClass" : "",
            "fill" : false,
            "expanded" : true,
            "enableMaximize" : false,
            "enableAccordion" : false,
            "accordionMode" : "default",
            "showHeader" : true,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "basic-form-layout",
              "type" : "Form",
              "appearance" : {
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "productionLineInfo_ecbc306f_evym",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "产线信息",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "productionLineInfo",
                  "field" : "ecbc306f-fff6-48b1-8742-bcec1c4c0d13",
                  "fullPath" : "productionLineInfo"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 5000,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "productionLineInfo",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "productionLineName_375c4167_hwiq",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "产线名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "productionLineName",
                  "field" : "375c4167-1557-417f-88af-4e5f0f27b6ff",
                  "fullPath" : "productionLineName"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "productionLineName",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "productionLineId_fe15a0d6_m3n1",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "产线编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "productionLineCode",
                  "field" : "fe15a0d6-4478-4a95-8cf6-40118d3c7cc1",
                  "fullPath" : "productionLineCode"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "productionLineCode",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_34ek",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "项目名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName",
                  "field" : "901f395b-43c5-4f5b-ab1d-a5fea763be0b",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_projectName"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_projectName",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_viix",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber",
                  "field" : "b2bde697-29f0-43bf-add8-9711633fdc85",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_jobNumber"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_cmh4",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "部件名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                  "field" : "938eac65-f661-4d68-a514-1ae866ff371f",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingName"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_k3kf",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "部件图号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                  "field" : "5650d396-d941-4e1f-bc3b-8bfc65219de7",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_ufnq",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "零件名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                  "field" : "10d3b501-09ae-44be-99c1-d05f34aa5868",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingName"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_68hm",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "零件图号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                  "field" : "a220e3b2-59e1-4308-bb3d-d86ef2a856e6",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "executeProcess_48bf4863_9c5r",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "执行工序",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "executeProcess",
                  "field" : "48bf4863-cd9d-424b-9184-455f87bb7433",
                  "fullPath" : "executeProcess"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 5000,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "executeProcess",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_9b22c5b3_hqvo",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "批次号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo",
                  "field" : "9b22c5b3-ab21-4bea-a779-90a1e65985fa",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_batchNo"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_37sw",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "计划数量",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty",
                  "field" : "128ee0fd-54df-4c2c-9813-c833c546a8c8",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_qty"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 0,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 0,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "showZero" : true,
                "showButton" : true,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_qty",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_szny",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "已报数量",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum",
                  "field" : "04192d9b-2293-4b26-aee6-fdd304f81459",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_finishedNum"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 2,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 18,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "showZero" : true,
                "showButton" : true,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_finishedNum",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "reportingEquipment_d0639be3_74zf",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "设备报工",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "reportingEquipment",
                  "field" : "d0639be3-6085-41b7-88c9-c43185f0de83",
                  "fullPath" : "ReportingEquipment"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 0,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 0,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "showZero" : true,
                "showButton" : true,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "path" : "reportingEquipment",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momCompletedQuantNo_142ffdd9_fzhb",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "实际报工",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompletedQuantNo",
                  "field" : "142ffdd9-41ad-47c8-b764-944172a41695",
                  "fullPath" : "MomCompletedQuantNo"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momCompletedQuantNo",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momBinBarCode_f49fab7f_sybo",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "料箱条码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momBinBarCode",
                  "field" : "f49fab7f-11d8-4b83-b54e-a2c8701bc626",
                  "fullPath" : "MomBinBarCode"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momBinBarCode",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false
            } ],
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            }
          } ],
          "visible" : true,
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "CardController.webcmd",
          "refedHandlers" : [ {
            "host" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "handler" : "Load"
          }, {
            "host" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "handler" : "LoadAndAdd"
          }, {
            "host" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "handler" : "LoadAndView"
          }, {
            "host" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "handler" : "LoadAndEdit"
          }, {
            "host" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "handler" : "Add"
          }, {
            "host" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "handler" : "Edit"
          }, {
            "host" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "handler" : "Save"
          }, {
            "host" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "handler" : "Cancel"
          }, {
            "host" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "handler" : "ChangeItem"
          }, {
            "host" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "handler" : "ChangeItem"
          }, {
            "host" : "fd61afd9-616a-4ce5-9e99-b0f5e56b55d3",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "a2ab8b43-41f5-4748-86e5-6b872288f913",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "ReportDevicewin_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "7a9769ed-2781-421e-ab44-445a4a96f896",
            "handler" : "buttonClick"
          }, {
            "host" : "d889821f-fc6e-4823-a90f-183f98dacae0",
            "handler" : "buttonClick"
          }, {
            "host" : "587a5855-6685-4ddd-a516-6e585139a331",
            "handler" : "buttonClick"
          }, {
            "host" : "5e352ad7-f63f-4cc0-bf37-53931f05076a",
            "handler" : "buttonClick2"
          }, {
            "host" : "2206b89d-0f6a-4384-89f5-3a3e1f3c340e",
            "handler" : "buttonClick2"
          } ],
          "code" : "ReportDevicewin_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysczxbzbg-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "clickSave",
            "name" : "点击确认",
            "command" : "Save1",
            "path" : "root-viewmodel.Save1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "142ffdd9-41ad-47c8-b764-944172a41695",
          "expression" : [ ]
        } ],
        "metadataId" : "0eff9dc4-0852-4806-8c4b-b104256c22b5",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "button-add",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-edit",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-save",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "2206b89d-0f6a-4384-89f5-3a3e1f3c340e",
                "label" : "rootviewmodelbuttonClick21",
                "name" : "报工校验并弹窗1",
                "handlerName" : "buttonClick2",
                "params" : [ {
                  "name" : "momCompletedQuantNo",
                  "shownName" : "momCompletedQuantNo",
                  "value" : "{DATA~/#{basic-form-component}/momCompletedQuantNo}",
                  "defaultValue" : null
                }, {
                  "name" : "reportingEquipment",
                  "shownName" : "reportingEquipment",
                  "value" : "{DATA~/#{basic-form-component}/reportingEquipment}",
                  "defaultValue" : null
                }, {
                  "name" : "dispatchOrderId_qty",
                  "shownName" : "dispatchOrderId_qty",
                  "value" : "{DATA~/#{basic-form-component}/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_qty}",
                  "defaultValue" : null
                }, {
                  "name" : "finishedNum",
                  "shownName" : "finishedNum",
                  "value" : "{DATA~/#{basic-form-component}/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_finishedNum}",
                  "defaultValue" : null
                } ],
                "cmpId" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9992dbb0-f5d1-499d-9003-59b7cdc297ff",
                "label" : "ReportDevicewin_frm_Controller",
                "name" : "报工设备弹窗_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "Button-cloned-e46s",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "fd61afd9-616a-4ce5-9e99-b0f5e56b55d3",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
                "params" : [ ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "root-component",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
                "label" : "Load1",
                "name" : "执行加载页面后初始方法",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "action",
                  "shownName" : "初始方法",
                  "value" : "{UISTATE~/#{root-component}/action}",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "ReportDeviceCon-3khl-component",
          "uri" : "ab29cc8e-7a32-418d-9772-14127a8f3786",
          "name" : "报工设备确认",
          "code" : "ReportDeviceCon",
          "fileName" : "ReportDeviceCon.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_7725",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqysczxbzbg-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}