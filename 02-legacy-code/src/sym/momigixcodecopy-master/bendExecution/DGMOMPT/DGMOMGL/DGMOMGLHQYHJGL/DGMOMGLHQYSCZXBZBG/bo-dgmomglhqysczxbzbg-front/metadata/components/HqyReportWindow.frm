{
  "Header" : {
    "Code" : "HqyReportWindow",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "班组派工单报工弹窗",
    "FileName" : "HqyReportWindow.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "dfa79f77-0c78-4dad-9ff9-ebb17d51b299",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "0e05eca1-1eed-4348-b6a8-ede61784e760",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "HqyReportWindow.frm",
      "Name" : "HqyReportWindow.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "HqyReportWindow",
        "code" : "HqyReportWindow",
        "name" : "班组派工单报工弹窗",
        "caption" : "班组派工单报工弹窗",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-07-13T03:29:22.503Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "409fcaf5-2c53-4c0b-8bf7-0ad3f4bd361a",
          "eapiCode" : "HqyReportWindow_frm",
          "eapiName" : "班组派工单报工弹窗_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "班组派工单报工弹窗_frm",
          "id" : "06061e8f-c015-44f7-85d8-b013b8bc9007",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "班组派工单报工",
            "id" : "90535b61-54f3-4b27-bede-52813b178c09",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "ffdb15f5-966d-4fd3-82f6-3edc91c69480",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "ffdb15f5-966d-4fd3-82f6-3edc91c69480",
                "label" : "id",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "6386b558-58f2-43f2-ac4d-5f2b4ecaee75",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "6386b558-58f2-43f2-ac4d-5f2b4ecaee75",
                "label" : "version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单主表",
                "id" : "8a6dbaa0-ae22-4c16-96f6-212caaf6861f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "派工单主表",
                    "id" : "239edea2-5af6-4390-8a7d-06f171fd7973",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrder.MomDispatchOrder",
                    "originalId" : "239edea2-5af6-4390-8a7d-06f171fd7973",
                    "label" : "momDispatchOrder",
                    "code" : "MomDispatchOrder",
                    "bindingField" : "momDispatchOrder",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "82c5c50e-316d-4dbe-af89-3e8b0ecd30b3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrder.MomDispatchOrder_ID",
                    "originalId" : "82c5c50e-316d-4dbe-af89-3e8b0ecd30b3",
                    "label" : "momDispatchOrder_ID",
                    "code" : "ID",
                    "bindingField" : "momDispatchOrder_MomDispatchOrder_ID",
                    "bindingPath" : "momDispatchOrder.momDispatchOrder_ID"
                  } ],
                  "primary" : "momDispatchOrder",
                  "entities" : [ ],
                  "name" : "dispatchOrder239e",
                  "displayName" : "班组派工单派工"
                },
                "path" : "MomDispatchOrder",
                "originalId" : "8a6dbaa0-ae22-4c16-96f6-212caaf6861f",
                "label" : "momDispatchOrder",
                "code" : "MomDispatchOrder",
                "bindingField" : "momDispatchOrder",
                "bindingPath" : "momDispatchOrder"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单明细",
                "id" : "c955aa06-6541-4d7c-a475-b72279906068",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail",
                    "bindingField" : "momDispatchOrderDetail",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "06ce9b3d-fa45-4e16-8522-1dde1221edbe",
                    "originalId" : "06ce9b3d-fa45-4e16-8522-1dde1221edbe",
                    "code" : "MomDispatchOrderDetail",
                    "name" : "派工单明细"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_ID",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "ea8acef4-ce3e-4ea3-837b-d5b878663d3b",
                    "originalId" : "ea8acef4-ce3e-4ea3-837b-d5b878663d3b",
                    "code" : "ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "b5e65bc3-da88-4366-bfd9-0a56ab7b3c25",
                    "originalId" : "b5e65bc3-da88-4366-bfd9-0a56ab7b3c25",
                    "code" : "dispatchOrderId",
                    "name" : "派工单ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_planDate",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_planDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_planDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_planDate",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "b60c24fb-48f6-4229-bd52-4e1e401ac797",
                    "originalId" : "b60c24fb-48f6-4229-bd52-4e1e401ac797",
                    "code" : "planDate",
                    "name" : "计划日期"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchNumber",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchNumber",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "id" : "cb473cae-26b8-416d-90f2-ba3ed6818a62",
                    "originalId" : "cb473cae-26b8-416d-90f2-ba3ed6818a62",
                    "code" : "dispatchNumber",
                    "name" : "派工数量(班计划数量)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_materialSpecification",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "2f90e017-9e75-4ea6-ae96-59f85bcf5411",
                    "originalId" : "2f90e017-9e75-4ea6-ae96-59f85bcf5411",
                    "code" : "materialSpecification",
                    "name" : "物料规格(来源于物料基础数据表)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_teamId",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "d941aa80-1a24-439f-8c9a-db77a6cdcea9",
                    "originalId" : "d941aa80-1a24-439f-8c9a-db77a6cdcea9",
                    "code" : "teamId",
                    "name" : "班组"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_planEndDate",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_planEndDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_planEndDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_planEndDate",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "3e50a0d7-aab9-47c3-9a1d-98de3dedec1d",
                    "originalId" : "3e50a0d7-aab9-47c3-9a1d-98de3dedec1d",
                    "code" : "planEndDate",
                    "name" : "计划结束时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_reportQty",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_reportQty",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_reportQty",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_reportQty",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "id" : "0ccbfeb7-864c-4a02-b86c-f32d818856ad",
                    "originalId" : "0ccbfeb7-864c-4a02-b86c-f32d818856ad",
                    "code" : "reportQty",
                    "name" : "报工数量"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_ID",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "2a8445a5-334f-4b47-b847-6441e3d7a019",
                    "originalId" : "2a8445a5-334f-4b47-b847-6441e3d7a019",
                    "code" : "ID(dispatchOrderId)",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_batchNo",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_batchNo",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ca7024e6-d996-4b7b-a1e4-5e9b9e1525d6",
                    "originalId" : "ca7024e6-d996-4b7b-a1e4-5e9b9e1525d6",
                    "code" : "batchNo(dispatchOrderId)",
                    "name" : "批次号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "353dce02-4e84-46c1-b244-b7dfeaecc9e0",
                    "originalId" : "353dce02-4e84-46c1-b244-b7dfeaecc9e0",
                    "code" : "jobNumber(dispatchOrderId)",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ca500285-6ad8-4bee-94e1-fa6e72c1b690",
                    "originalId" : "ca500285-6ad8-4bee-94e1-fa6e72c1b690",
                    "code" : "partsDrawingNumber(dispatchOrderId)",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "fb409526-45a8-4d0d-846b-a6e779dd4304",
                    "originalId" : "fb409526-45a8-4d0d-846b-a6e779dd4304",
                    "code" : "componentDrawingNumber(dispatchOrderId)",
                    "name" : "零件图号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "da0dd217-75ad-4aa8-a927-359fbd376a71",
                    "originalId" : "da0dd217-75ad-4aa8-a927-359fbd376a71",
                    "code" : "componentDrawingName(dispatchOrderId)",
                    "name" : "零件名称"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_processName",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "0eee1599-db38-484a-952c-69a824e1e243",
                    "originalId" : "0eee1599-db38-484a-952c-69a824e1e243",
                    "code" : "processName(dispatchOrderId)",
                    "name" : "工序名称"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_processContent",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processContent",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processContent",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 2000,
                      "name" : "String"
                    },
                    "id" : "7e83c436-3a3c-460c-98eb-1167f1673536",
                    "originalId" : "7e83c436-3a3c-460c-98eb-1167f1673536",
                    "code" : "processContent(dispatchOrderId)",
                    "name" : "工序内容"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 10,
                      "name" : "String"
                    },
                    "id" : "5b07ccd0-5eba-4551-9751-6a0df2abd4af",
                    "originalId" : "5b07ccd0-5eba-4551-9751-6a0df2abd4af",
                    "code" : "processSerialNumber(dispatchOrderId)",
                    "name" : "工序序号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 4,
                      "length" : 8,
                      "name" : "Number"
                    },
                    "id" : "bd02a2ed-47df-4150-804f-03c2410f7c32",
                    "originalId" : "bd02a2ed-47df-4150-804f-03c2410f7c32",
                    "code" : "singleManHour(dispatchOrderId)",
                    "name" : "单件工时"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 4,
                      "length" : 8,
                      "name" : "Number"
                    },
                    "id" : "bb0f5a91-2aa0-4d6b-92f2-45508bff0045",
                    "originalId" : "bb0f5a91-2aa0-4d6b-92f2-45508bff0045",
                    "code" : "quasiManHour(dispatchOrderId)",
                    "name" : "准结工时"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 4,
                      "length" : 8,
                      "name" : "Number"
                    },
                    "id" : "36421430-2f2b-4982-8afb-1f0e5e6228ed",
                    "originalId" : "36421430-2f2b-4982-8afb-1f0e5e6228ed",
                    "code" : "baseTotalManHour(dispatchOrderId)",
                    "name" : "合计工时"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_beginDate",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_beginDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_beginDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_beginDate",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "4906722d-8120-40ab-afed-71319fbb3261",
                    "originalId" : "4906722d-8120-40ab-afed-71319fbb3261",
                    "code" : "beginDate(dispatchOrderId)",
                    "name" : "计划开始时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_dispatchOrderId_endDate",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_endDate",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_endDate",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_endDate",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "3e65b2ad-44fe-4c78-af04-8641d35746a6",
                    "originalId" : "3e65b2ad-44fe-4c78-af04-8641d35746a6",
                    "code" : "endDate(dispatchOrderId)",
                    "name" : "计划结束时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_reporterId_ID",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_reporterId_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_reporterId_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_reporterId_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "f39d4a65-dafc-4849-b924-30c922604734",
                    "originalId" : "f39d4a65-dafc-4849-b924-30c922604734",
                    "code" : "ID(reporterId)",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_materialSpecification_MomSpecification",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification_MomSpecification",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification_MomSpecification",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "id" : "91c8779c-4d33-4305-9c61-1519ae0d6ae7",
                    "originalId" : "91c8779c-4d33-4305-9c61-1519ae0d6ae7",
                    "code" : "MomSpecification(materialSpecification)",
                    "name" : "规格"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_teamId_ID",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "24468f50-8c5e-4e16-b4b0-d4d126054b06",
                    "originalId" : "24468f50-8c5e-4e16-b4b0-d4d126054b06",
                    "code" : "ID(teamId)",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_teamId_MomTeamName",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_MomTeamName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId_MomTeamName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "940c4b45-46b6-4147-b2e5-61f79629f172",
                    "originalId" : "940c4b45-46b6-4147-b2e5-61f79629f172",
                    "code" : "MomTeamName(teamId)",
                    "name" : "班组名称"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momDispatchOrderDetail_teamClasses_ID",
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamClasses_ID",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_teamClasses_ID",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamClasses_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "cfffb42f-a169-4dc2-a44e-7a2d810ff26c",
                    "originalId" : "cfffb42f-a169-4dc2-a44e-7a2d810ff26c",
                    "code" : "ID(teamClasses)",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "项目名称",
                    "id" : "ca86f983-9ca3-40e6-aaec-f711ddbd8559",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_projectName",
                    "code" : "projectName(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_projectName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_projectName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName",
                    "originalId" : "ca86f983-9ca3-40e6-aaec-f711ddbd8559"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件名称",
                    "id" : "b0c3600e-251b-4578-b34a-66d73981660e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "code" : "partsDrawingName(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName",
                    "originalId" : "b0c3600e-251b-4578-b34a-66d73981660e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "计划数量",
                    "id" : "7cc4a3d6-be51-4a89-a2a0-c56cc7a7b6bb",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_qty",
                    "code" : "qty(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_qty",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_qty",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty",
                    "originalId" : "7cc4a3d6-be51-4a89-a2a0-c56cc7a7b6bb"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "已报数量",
                    "id" : "b8c01efe-f27b-4b12-9f8b-fea622af05f4",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "code" : "finishedNum(dispatchOrderId)",
                    "label" : "momDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "bindingPath" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "bindingField" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum",
                    "originalId" : "b8c01efe-f27b-4b12-9f8b-fea622af05f4"
                  } ],
                  "primary" : "momDispatchOrderDetail",
                  "displayName" : "派工单详情",
                  "name" : "dispatchOrderDetail06ce"
                },
                "path" : "MomDispatchOrderDetail",
                "originalId" : "c955aa06-6541-4d7c-a475-b72279906068",
                "label" : "momDispatchOrderDetail",
                "code" : "MomDispatchOrderDetail",
                "bindingField" : "momDispatchOrderDetail",
                "bindingPath" : "momDispatchOrderDetail"
              }, {
                "$type" : "ComplexField",
                "name" : "部件id",
                "id" : "f0189a7e-8c06-46f3-86f1-ea357f85c3ab",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件id",
                    "id" : "cce22761-7b36-48c5-aaeb-5809c10a398b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartID.MomPartID",
                    "originalId" : "cce22761-7b36-48c5-aaeb-5809c10a398b",
                    "label" : "momPartID",
                    "code" : "MomPartID",
                    "bindingField" : "momPartID",
                    "bindingPath" : "momPartID.momPartID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "681a7f01-9426-4efc-a575-a85c066ca310",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartID.MomPartID_ID",
                    "originalId" : "681a7f01-9426-4efc-a575-a85c066ca310",
                    "label" : "momPartID_ID",
                    "code" : "ID",
                    "bindingField" : "momPartID_MomPartID_ID",
                    "bindingPath" : "momPartID.momPartID_ID"
                  } ],
                  "primary" : "momPartID",
                  "entities" : [ ],
                  "name" : "DgFgmPartTypeCCe2",
                  "displayName" : "部件类型"
                },
                "path" : "MomPartID",
                "originalId" : "f0189a7e-8c06-46f3-86f1-ea357f85c3ab",
                "label" : "momPartID",
                "code" : "MomPartID",
                "bindingField" : "momPartID",
                "bindingPath" : "momPartID"
              }, {
                "$type" : "ComplexField",
                "name" : "零件订单id",
                "id" : "2331a366-a237-45de-b0d1-d4d98074be2f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件订单id",
                    "id" : "85729371-4cba-43a6-91e0-f5ddad57c964",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartOrder.MomPartOrder",
                    "originalId" : "85729371-4cba-43a6-91e0-f5ddad57c964",
                    "label" : "momPartOrder",
                    "code" : "MomPartOrder",
                    "bindingField" : "momPartOrder",
                    "bindingPath" : "momPartOrder.momPartOrder"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "bd82465b-b0ba-4813-8379-123b2a82c90a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartOrder.MomPartOrder_ID",
                    "originalId" : "bd82465b-b0ba-4813-8379-123b2a82c90a",
                    "label" : "momPartOrder_ID",
                    "code" : "ID",
                    "bindingField" : "momPartOrder_MomPartOrder_ID",
                    "bindingPath" : "momPartOrder.momPartOrder_ID"
                  } ],
                  "primary" : "momPartOrder",
                  "entities" : [ ],
                  "name" : "componentBatchOrder8572",
                  "displayName" : "零件分批订单"
                },
                "path" : "MomPartOrder",
                "originalId" : "2331a366-a237-45de-b0d1-d4d98074be2f",
                "label" : "momPartOrder",
                "code" : "MomPartOrder",
                "bindingField" : "momPartOrder",
                "bindingPath" : "momPartOrder"
              }, {
                "$type" : "ComplexField",
                "name" : "班次",
                "id" : "09343f12-7b69-4997-b556-4ee1bb2ebdb4",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "班次",
                    "id" : "d889b7fc-b775-4aee-842f-5843aa56424e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId",
                    "originalId" : "d889b7fc-b775-4aee-842f-5843aa56424e",
                    "label" : "momClassesId",
                    "code" : "MomClassesId",
                    "bindingField" : "momClassesId",
                    "bindingPath" : "momClassesId.momClassesId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "c15a520d-6cc8-4848-a8d2-36167286b4de",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_ID",
                    "originalId" : "c15a520d-6cc8-4848-a8d2-36167286b4de",
                    "label" : "momClassesId_ID",
                    "code" : "ID",
                    "bindingField" : "momClassesId_MomClassesId_ID",
                    "bindingPath" : "momClassesId.momClassesId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "班次名称",
                    "id" : "f7f40355-a6e3-4222-9a30-77d72fa948c6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_MomClassesName",
                    "originalId" : "f7f40355-a6e3-4222-9a30-77d72fa948c6",
                    "label" : "momClassesId_MomClassesName",
                    "code" : "MomClassesName",
                    "bindingField" : "momClassesId_MomClassesId_MomClassesName",
                    "bindingPath" : "momClassesId.momClassesId_MomClassesName"
                  } ],
                  "primary" : "momClassesId",
                  "entities" : [ ],
                  "name" : "DgYjyClassesManageD889",
                  "displayName" : "班次管理"
                },
                "path" : "MomClassesId",
                "originalId" : "09343f12-7b69-4997-b556-4ee1bb2ebdb4",
                "label" : "momClassesId",
                "code" : "MomClassesId",
                "bindingField" : "momClassesId",
                "bindingPath" : "momClassesId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "完工数量",
                "id" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCompletedQuantNo",
                "originalId" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7",
                "label" : "momCompletedQuantNo",
                "code" : "MomCompletedQuantNo",
                "bindingField" : "momCompletedQuantNo",
                "bindingPath" : "momCompletedQuantNo"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "完工时间",
                "id" : "55b720f1-41b8-42ee-a126-96486d73339c",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomEndTime",
                "originalId" : "55b720f1-41b8-42ee-a126-96486d73339c",
                "label" : "momEndTime",
                "code" : "MomEndTime",
                "bindingField" : "momEndTime",
                "bindingPath" : "momEndTime"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "code" : "MomTotalHours",
                "originalId" : "ed1e0f77-e3fa-4fbc-b258-5ef58cc66db7",
                "bindingField" : "momTotalHours",
                "bindingPath" : "momTotalHours",
                "name" : "总工时",
                "id" : "ed1e0f77-e3fa-4fbc-b258-5ef58cc66db7",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 0,
                  "length" : 0,
                  "name" : "Number"
                },
                "path" : "MomTotalHours",
                "label" : "momTotalHours"
              }, {
                "$type" : "ComplexField",
                "id" : "a04b1c8d-3dfa-4da3-b734-40adc7810430",
                "path" : "MomDeviceId",
                "label" : "momDeviceId",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "id" : "629c7650-7289-4946-886f-23c02b598eee",
                    "path" : "MomDeviceId.MomDeviceId",
                    "label" : "momDeviceId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "629c7650-7289-4946-886f-23c02b598eee",
                    "code" : "MomDeviceId",
                    "bindingField" : "momDeviceId",
                    "bindingPath" : "momDeviceId.momDeviceId",
                    "name" : "设备id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "id" : "6fb63602-45ca-4958-9903-9d7e074f66c3",
                    "path" : "MomDeviceId.MomDeviceId_ID",
                    "label" : "momDeviceId_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "6fb63602-45ca-4958-9903-9d7e074f66c3",
                    "code" : "ID",
                    "bindingField" : "momDeviceId_MomDeviceId_ID",
                    "bindingPath" : "momDeviceId.momDeviceId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "id" : "37d781e0-d46a-4696-9ccd-c02659c65f70",
                    "path" : "MomDeviceId.MomDeviceId_MomEquipmentNumber",
                    "label" : "momDeviceId_MomEquipmentNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "37d781e0-d46a-4696-9ccd-c02659c65f70",
                    "code" : "MomEquipmentNumber",
                    "bindingField" : "momDeviceId_MomDeviceId_MomEquipmentNumber",
                    "bindingPath" : "momDeviceId.momDeviceId_MomEquipmentNumber",
                    "name" : "设备编号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "id" : "e9975bcf-be15-400f-b188-717d3140c4f4",
                    "path" : "MomDeviceId.MomDeviceId_MomEquipmentName",
                    "label" : "momDeviceId_MomEquipmentName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "e9975bcf-be15-400f-b188-717d3140c4f4",
                    "code" : "MomEquipmentName",
                    "bindingField" : "momDeviceId_MomDeviceId_MomEquipmentName",
                    "bindingPath" : "momDeviceId.momDeviceId_MomEquipmentName",
                    "name" : "设备名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "momDeviceId",
                  "displayName" : "设备台账",
                  "name" : "DGMOMGLSYMXTSJSBTZ629c"
                },
                "originalId" : "a04b1c8d-3dfa-4da3-b734-40adc7810430",
                "code" : "MomDeviceId",
                "bindingField" : "momDeviceId",
                "bindingPath" : "momDeviceId",
                "name" : "设备id"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "label" : "uuid",
                "path" : "UUID",
                "bindingPath" : "uuid",
                "bindingField" : "uuid",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "723f6b72-0694-4e8f-8d88-633a1c73e7d6",
                "originalId" : "723f6b72-0694-4e8f-8d88-633a1c73e7d6",
                "code" : "UUID",
                "name" : "数据标识"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "报工人（设备）",
                "id" : "a2837859-2caa-4a5e-b984-359906d5744c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPeportingWorker",
                "label" : "momPeportingWorker",
                "code" : "MomPeportingWorker",
                "originalId" : "a2837859-2caa-4a5e-b984-359906d5744c",
                "bindingField" : "momPeportingWorker",
                "bindingPath" : "momPeportingWorker"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段1",
                "id" : "627a3d91-dbad-4033-9a35-1509a2a151ab",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "label" : "momBy1",
                "code" : "MomBy1",
                "originalId" : "627a3d91-dbad-4033-9a35-1509a2a151ab",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段2",
                "id" : "14076068-ab58-41fd-b18e-f693d0920040",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "label" : "momBy2",
                "code" : "MomBy2",
                "originalId" : "14076068-ab58-41fd-b18e-f693d0920040",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段3",
                "id" : "64300aa5-9265-4ee8-ae36-6631ca050d2b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "label" : "momBy3",
                "code" : "MomBy3",
                "originalId" : "64300aa5-9265-4ee8-ae36-6631ca050d2b",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段4",
                "id" : "cf47443a-ea49-4b85-ac58-e3544705fdd9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "label" : "momBy4",
                "code" : "MomBy4",
                "originalId" : "cf47443a-ea49-4b85-ac58-e3544705fdd9",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段5",
                "id" : "e2d21ec0-5d2d-4440-8a83-15758d38f679",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "label" : "momBy5",
                "code" : "MomBy5",
                "originalId" : "e2d21ec0-5d2d-4440-8a83-15758d38f679",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段6",
                "id" : "4080ee8a-753f-4884-8cb6-e6b8b04d5f8f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "label" : "momBy6",
                "code" : "MomBy6",
                "originalId" : "4080ee8a-753f-4884-8cb6-e6b8b04d5f8f",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段7",
                "id" : "70bfb701-628e-47ad-a85a-ca6ead158804",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "label" : "momBy7",
                "code" : "MomBy7",
                "originalId" : "70bfb701-628e-47ad-a85a-ca6ead158804",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段8",
                "id" : "c2de50df-52e6-43a6-8511-4f862603fdea",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "label" : "momBy8",
                "code" : "MomBy8",
                "originalId" : "c2de50df-52e6-43a6-8511-4f862603fdea",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段9",
                "id" : "6cf26f16-2c6f-4f79-93db-dedf250060dd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "label" : "momBy9",
                "code" : "MomBy9",
                "originalId" : "6cf26f16-2c6f-4f79-93db-dedf250060dd",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "备用字段10",
                "id" : "70cc1f2c-b71a-491b-8e7e-c9ed7b16ffb8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "label" : "momBy10",
                "code" : "MomBy10",
                "originalId" : "70cc1f2c-b71a-491b-8e7e-c9ed7b16ffb8",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据新增和更新的人和时间",
                "id" : "857453e9-4d8e-46bf-a590-0d1fe1b621ce",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "857453e9-4d8e-46bf-a590-0d1fe1b621ce",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "65a766c6-e9f0-42cf-a288-ac3aa5d44d89",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "code" : "MomlsAbandon",
                "originalId" : "65a766c6-e9f0-42cf-a288-ac3aa5d44d89",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "920d0c9b-1e0c-4161-9796-87c169c4f66f",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "920d0c9b-1e0c-4161-9796-87c169c4f66f",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "班组报工单明细",
                "id" : "886a93cb-b19d-422b-a6da-5fc5bc69bc8f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "516810fb-8736-4164-ac38-1dcb6eb5a32b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "516810fb-8736-4164-ac38-1dcb6eb5a32b",
                    "label" : "id",
                    "code" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "name" : "上级对象主键",
                    "id" : "fd2387d2-b471-4b74-a643-65e1d9e38665",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "fd2387d2-b471-4b74-a643-65e1d9e38665",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "是否本班组",
                    "id" : "4d39a48d-4fd0-4324-82f6-c819dd8d2d76",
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
                    "originalId" : "4d39a48d-4fd0-4324-82f6-c819dd8d2d76",
                    "label" : "momIsThisTeam",
                    "code" : "MomIsThisTeam",
                    "bindingField" : "momIsThisTeam",
                    "bindingPath" : "momIsThisTeam"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "完工数量",
                    "id" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCompletedQuantNo",
                    "originalId" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3",
                    "label" : "momCompletedQuantNo",
                    "code" : "MomCompletedQuantNo",
                    "bindingField" : "momCompletedQuantNo",
                    "bindingPath" : "momCompletedQuantNo"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "班组",
                    "id" : "20679cd2-3b7c-4aa4-bc7d-26d00847ea63",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "班组",
                        "id" : "80f0b6b7-e66e-400a-a7d9-04f1cba1f47f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomTeamGroup.MomTeamGroup",
                        "code" : "MomTeamGroup",
                        "originalId" : "80f0b6b7-e66e-400a-a7d9-04f1cba1f47f",
                        "label" : "momTeamGroup",
                        "bindingField" : "momTeamGroup",
                        "bindingPath" : "momTeamGroup.momTeamGroup"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "主键",
                        "id" : "92e9174e-bc05-4d5d-9d40-7ca5f70dd8b3",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomTeamGroup.MomTeamGroup_ID",
                        "code" : "ID",
                        "originalId" : "92e9174e-bc05-4d5d-9d40-7ca5f70dd8b3",
                        "label" : "momTeamGroup_ID",
                        "bindingField" : "momTeamGroup_MomTeamGroup_ID",
                        "bindingPath" : "momTeamGroup.momTeamGroup_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "班组名称",
                        "id" : "58ece8d0-8769-4489-9fd3-16fd68d6995e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomTeamGroup.MomTeamGroup_MomTeamName",
                        "code" : "MomTeamName",
                        "originalId" : "58ece8d0-8769-4489-9fd3-16fd68d6995e",
                        "label" : "momTeamGroup_MomTeamName",
                        "bindingField" : "momTeamGroup_MomTeamGroup_MomTeamName",
                        "bindingPath" : "momTeamGroup.momTeamGroup_MomTeamName"
                      } ],
                      "entities" : [ ],
                      "primary" : "momTeamGroup",
                      "name" : "DGMOMGLHQYBZGL80f0",
                      "displayName" : "班组管理"
                    },
                    "path" : "MomTeamGroup",
                    "originalId" : "20679cd2-3b7c-4aa4-bc7d-26d00847ea63",
                    "label" : "momTeamGroup",
                    "code" : "MomTeamGroup",
                    "bindingField" : "momTeamGroup",
                    "bindingPath" : "momTeamGroup"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "报工人",
                    "id" : "9174ad97-16c5-407d-a9eb-951f4e90e9fd",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "报工人",
                        "id" : "9ea949c5-6b91-43d6-ab1a-8d17373ad3ed",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "originalId" : "9ea949c5-6b91-43d6-ab1a-8d17373ad3ed",
                        "label" : "momEmployeeId",
                        "code" : "MomEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "ID",
                        "id" : "a3e20398-ab09-4509-9599-2e3efb05c8bb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "originalId" : "a3e20398-ab09-4509-9599-2e3efb05c8bb",
                        "label" : "momEmployeeId_ID",
                        "code" : "ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "名称",
                        "id" : "7410f95f-61e7-4163-a8cd-9bacbcbf6939",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "originalId" : "7410f95f-61e7-4163-a8cd-9bacbcbf6939",
                        "label" : "momEmployeeId_Name",
                        "code" : "Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name"
                      } ],
                      "primary" : "momEmployeeId",
                      "entities" : [ ],
                      "name" : "GspUser9ea9",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeId",
                    "originalId" : "9174ad97-16c5-407d-a9eb-951f4e90e9fd",
                    "label" : "momEmployeeId",
                    "code" : "MomEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "label" : "momUserName",
                    "path" : "MomUserName",
                    "bindingPath" : "momUserName",
                    "bindingField" : "momUserName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "a8653d76-b527-4e04-863f-4a8879d8a09b",
                    "originalId" : "a8653d76-b527-4e04-863f-4a8879d8a09b",
                    "code" : "MomUserName",
                    "name" : "报工人（临时）"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段1",
                    "id" : "931b198a-4b35-453e-8d89-de32d6d3dcbf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "label" : "momBy1",
                    "code" : "MomBy1",
                    "originalId" : "931b198a-4b35-453e-8d89-de32d6d3dcbf",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段2",
                    "id" : "a444e1ba-6603-4289-87d2-b6fa971f9485",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "label" : "momBy2",
                    "code" : "MomBy2",
                    "originalId" : "a444e1ba-6603-4289-87d2-b6fa971f9485",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段3",
                    "id" : "33c2332a-d1b9-4caa-a59e-167faaf673fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "label" : "momBy3",
                    "code" : "MomBy3",
                    "originalId" : "33c2332a-d1b9-4caa-a59e-167faaf673fc",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段4",
                    "id" : "45ee5ee5-56f4-4bfb-919a-d458ec8128de",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "label" : "momBy4",
                    "code" : "MomBy4",
                    "originalId" : "45ee5ee5-56f4-4bfb-919a-d458ec8128de",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段5",
                    "id" : "a55c359d-e926-42b8-9fcf-c9909d899a64",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "label" : "momBy5",
                    "code" : "MomBy5",
                    "originalId" : "a55c359d-e926-42b8-9fcf-c9909d899a64",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段6",
                    "id" : "a6e210f1-69a6-4789-869f-3b6be0f4526a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "label" : "momBy6",
                    "code" : "MomBy6",
                    "originalId" : "a6e210f1-69a6-4789-869f-3b6be0f4526a",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段7",
                    "id" : "ff0d269b-fb4c-4958-b55a-3357c9baf2a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "label" : "momBy7",
                    "code" : "MomBy7",
                    "originalId" : "ff0d269b-fb4c-4958-b55a-3357c9baf2a9",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段8",
                    "id" : "de2f5bfc-53df-4434-a872-524b754f2f40",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "label" : "momBy8",
                    "code" : "MomBy8",
                    "originalId" : "de2f5bfc-53df-4434-a872-524b754f2f40",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段9",
                    "id" : "0e314948-8fc8-4fe9-9d8a-1e55c0af654e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "label" : "momBy9",
                    "code" : "MomBy9",
                    "originalId" : "0e314948-8fc8-4fe9-9d8a-1e55c0af654e",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "备用字段10",
                    "id" : "55c9529e-33fe-4cb5-ad5e-5f469d7560a1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "label" : "momBy10",
                    "code" : "MomBy10",
                    "originalId" : "55c9529e-33fe-4cb5-ad5e-5f469d7560a1",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "数据新增和更新的人和时间",
                    "id" : "e3809da8-aa09-40d9-89c8-534bf6879c30",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "originalId" : "e3809da8-aa09-40d9-89c8-534bf6879c30",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "是否弃用(0:否，1: 是)",
                    "id" : "fcc16c9f-1925-42e5-b802-7fb227b26df6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlsAbandon",
                    "label" : "momlsAbandon",
                    "code" : "MomlsAbandon",
                    "originalId" : "fcc16c9f-1925-42e5-b802-7fb227b26df6",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "5d337f53-8bb5-45c9-83c7-9e15c2d5f929",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "originalId" : "5d337f53-8bb5-45c9-83c7-9e15c2d5f929",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "DGMOMHQYBZBGDMX",
                  "displayName" : "班组报工单明细"
                },
                "label" : "dgmomhqybzbgdmxs",
                "code" : "DGMOMHQYBZBGDMX"
              } ],
              "name" : "DGMOMGLSCZXBZBG",
              "displayName" : "班组派工单报工"
            },
            "label" : "dgmomglsczxbzbgs",
            "code" : "DGMOMGLSCZXBZBG"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/HqyReportWindow_frm",
          "variables" : [ ],
          "code" : "HqyReportWindow_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "HqyReportWindow_state_machine",
          "name" : "班组派工单报工弹窗_frm",
          "uri" : "d9faf77b-95ac-4c06-b61c-250764df3e3c",
          "code" : "HqyReportWindow_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组派工单报工",
          "fields" : [ ],
          "stateMachine" : "HqyReportWindow_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "id" : "39e375e3-17e5-4be2-a381-ba94d4abbfea",
            "code" : "rootviewmodelLoadAndAdd1",
            "name" : "新增一条数据1",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "bf6b0c9d-b23b-467d-9aa7-2bea29c94e7b",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"选择报工人员\",\"width\":\"1000\",\"height\":\"500\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1383",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"Load1\",\"userdatahqy\":\"{UISTATE~/#{root-component}/userdatahqy}\",\"teamid2\":\"{UISTATE~/#{root-component}/teamid2}\",\"userids\":\"{UISTATE~/#{root-component}/userids}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2c2e4d9c-597a-4314-a487-db36f1407104",
            "code" : "rootviewmodelinitData_11",
            "name" : "测试传递的变量1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "initData_1",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "10140bdb-1e7c-42c9-82b2-c553a2783395",
            "code" : "toolBarItemClick",
            "name" : "取消点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5ea9c730-10d5-4b49-856a-51a142991afd",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "明细表详情1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "170bd9b0-ac45-4513-9246-a3f749f14163",
            "code" : "rootviewmodeltoolBarItemClick2",
            "name" : "明细表详情2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "cec91091-c382-44dd-82cd-1e68518716a9",
            "code" : "basicformviewmodelinitData_12",
            "name" : "测试传递的变量2",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "initData_1",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ce68777b-2644-49b8-af8f-47d21514764d",
            "code" : "tabToolbarItemClick",
            "name" : "返回点击事件",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c73ae9d2-4433-4d7a-b887-979f84dd2fc9",
            "code" : "rootviewmodelSave1",
            "name" : "保存变更1",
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
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "daa6435a-ee86-4a1a-a2ff-11e0e1729e33",
            "code" : "toolBarItemClick2",
            "name" : "报工点击事件2",
            "params" : [ {
              "name" : "save",
              "shownName" : "save",
              "value" : "Save1",
              "defaultValue" : null
            }, {
              "name" : "uuid",
              "shownName" : "uuid",
              "value" : "{DATA~/#{basic-form-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d3288627-5bc8-45ed-9006-f582964058a4",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "Load1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "86ab5785-5e40-46d3-a371-01971394970d",
            "code" : "rootviewmodeluserAdd1",
            "name" : "子表批量新增数据1",
            "params" : [ ],
            "handlerName" : "userAdd",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "95a63d5a-731f-4003-95b5-e808b3035d42",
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
            "id" : "cc3b0b65-ba1b-4ebd-b488-e304333fae64",
            "code" : "userdatahqy",
            "name" : "userdatahqy",
            "type" : "Array",
            "category" : "locale"
          }, {
            "id" : "0708c452-5ae9-4ed2-a387-78b6ec2e1975",
            "code" : "teamid2",
            "name" : "teamid2",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "6873704e-3db0-43c5-975a-710c152bf269",
            "code" : "userids",
            "name" : "userids",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "班组派工单报工",
          "fields" : [ {
            "type" : "Form",
            "id" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7",
            "fieldName" : "momCompletedQuantNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "valueChanging" : null,
            "valueChanged" : "basicformviewmodelmomCompletedQuantNoFieldValueChanged21",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 1
              }
            }
          }, {
            "type" : "Form",
            "id" : "55b720f1-41b8-42ee-a126-96486d73339c",
            "fieldName" : "momEndTime",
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
            "id" : "353dce02-4e84-46c1-b244-b7dfeaecc9e0",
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
            "id" : "ca500285-6ad8-4bee-94e1-fa6e72c1b690",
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
            "id" : "fb409526-45a8-4d0d-846b-a6e779dd4304",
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
            "id" : "da0dd217-75ad-4aa8-a927-359fbd376a71",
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
            "id" : "91c8779c-4d33-4305-9c61-1519ae0d6ae7",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "规格材质",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0eee1599-db38-484a-952c-69a824e1e243",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName",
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
            "id" : "7e83c436-3a3c-460c-98eb-1167f1673536",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent",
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
            "id" : "5b07ccd0-5eba-4551-9751-6a0df2abd4af",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber",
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
            "id" : "bd02a2ed-47df-4150-804f-03c2410f7c32",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour",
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
            "id" : "bb0f5a91-2aa0-4d6b-92f2-45508bff0045",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour",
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
            "id" : "36421430-2f2b-4982-8afb-1f0e5e6228ed",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "总工时",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b60c24fb-48f6-4229-bd52-4e1e401ac797",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_planDate",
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
            "id" : "940c4b45-46b6-4147-b2e5-61f79629f172",
            "fieldName" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName",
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
            "id" : "ca7024e6-d996-4b7b-a1e4-5e9b9e1525d6",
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
            "id" : "f7f40355-a6e3-4222-9a30-77d72fa948c6",
            "fieldName" : "momClassesId_MomClassesId_MomClassesName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSCZXBZBG.momClassesId_MomClassesId_MomClassesName",
                  "displayName" : "班次管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momClassesName",
                "displayType" : "List",
                "mapFields" : "{'id':'momClassesId.momClassesId,momClassesId.momClassesId_ID','momClassesName':'momClassesId.momClassesId_MomClassesName'}",
                "helpId" : "3d80c117-d4aa-4258-960e-a0fb94c547dd"
              },
              "name" : "班次名称",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "18efbaf8-6b92-4ae1-bbd8-70d3135f2727",
            "code" : "basicformviewmodelinitData_11",
            "name" : "测试传递的变量1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "initData_1",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "34605126-5d47-4b89-89e8-a63a8970a240",
            "code" : "momCompletedQuantNoFieldValueChanged",
            "name" : "完工数量绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momCompletedQuantNoFieldValueChanged",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "64cb6993-6abd-4046-81d4-187d25fd8a1f",
            "code" : "momCompletedQuantNoFieldValueChanged2",
            "name" : "完工数量绑定字段值变化后事件2",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "momCompletedQuantNoFieldValueChanged2",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b57a1a09-019f-4bf0-be86-5343fcf9ad14",
            "code" : "basicformviewmodelmomCompletedQuantNoFieldValueChanged21",
            "name" : "卡片完工数量绑定字段值变化后事件1",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momCompletedQuantNo}",
              "defaultValue" : null
            } ],
            "handlerName" : "momCompletedQuantNoFieldValueChanged2",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomhqybzbgdmx-component-viewmodel",
          "code" : "dgmomhqybzbgdmx-component-viewmodel",
          "name" : "班组报工单明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3",
            "fieldName" : "momCompletedQuantNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "valueChanging" : null,
            "valueChanged" : "dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1"
          }, {
            "type" : "Form",
            "id" : "7410f95f-61e7-4163-a8cd-9bacbcbf6939",
            "fieldName" : "momEmployeeId_MomEmployeeId_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYBZBGDMX.momEmployeeId_MomEmployeeId_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momEmployeeId.momEmployeeId','name':'momEmployeeId.momEmployeeId_Name'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "报工人",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "58ece8d0-8769-4489-9fd3-16fd68d6995e",
            "fieldName" : "momTeamGroup_MomTeamGroup_MomTeamName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYBZBGDMX.momTeamGroup_MomTeamGroup_MomTeamName",
                  "displayName" : "班组帮助hqy",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momTeamName",
                "displayType" : "List",
                "mapFields" : "{'id':'momTeamGroup.momTeamGroup','momTeamName':'momTeamGroup.momTeamGroup_MomTeamName'}",
                "helpId" : "012e4902-252b-4b36-b273-b2958b514906"
              },
              "name" : "班组名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "a8653d76-b527-4e04-863f-4a8879d8a09b",
            "fieldName" : "momUserName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYBZBGDMX.momUserName",
                  "displayName" : "关联人员帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momUserName",
                "displayType" : "List",
                "mapFields" : "{'parentID':'momTeamGroup.momTeamGroup_ID','momEmployeeID.momEmployeeID':'momEmployeeId.momEmployeeId_ID'}",
                "helpId" : "2764e362-2a4f-4966-8710-b0f482734245"
              },
              "name" : "报工人",
              "require" : false,
              "readonly" : false
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomhqybzbgdmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "a20afbb6-7129-4acd-8620-1ac78bec9a93",
            "code" : "dgmomhqybzbgdmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "874ec5ec-a3c7-477e-84cb-aa95b975408a",
            "code" : "dgmomhqybzbgdmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomhqybzbgdmx-component}/dgmomhqybzbgdmxs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a68b7275-0290-41fb-b6f8-a8b5cf37c89e",
            "code" : "dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1",
            "name" : "子表完工数量绑定字段值变化后事件1",
            "params" : [ ],
            "handlerName" : "momCompletedQuantNoFieldValueChanged",
            "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomhqybzbgdmx-component"
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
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
              "class" : "f-page f-page-card f-page-is-mainsubcard"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'班组派工单报工弹窗'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
                  "isLikeCardContainer" : false
                }, {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-7 f-toolbar"
                  },
                  "size" : null,
                  "items" : [ {
                    "id" : "toolBarItem-n4v2",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "选择报工人",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog1",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-8ukh",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "报工",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick2",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-qqb1",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "取消",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "draggable" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "like-card-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-like-card"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "modalcontainer_1383",
                  "type" : "ModalContainer",
                  "appearance" : null,
                  "visible" : true,
                  "contentType" : "form",
                  "externalCmp" : "selectReportUser-hgfr-component",
                  "url" : null,
                  "useIsolateJs" : false,
                  "component" : "selectReportUser-hgfr-component-selectReportUser-root-component"
                }, {
                  "id" : "detail-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "detail-section",
                    "type" : "Section",
                    "appearance" : {
                      "class" : "f-section-tabs f-section-in-mainsubcard"
                    },
                    "visible" : true,
                    "mainTitle" : "",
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
                    "enableAccordion" : true,
                    "accordionMode" : "default",
                    "showHeader" : false,
                    "headerTemplate" : "",
                    "titleTemplate" : "",
                    "extendedHeaderAreaTemplate" : "",
                    "toolbarTemplate" : "",
                    "extendedAreaTemplate" : "",
                    "contents" : [ {
                      "id" : "detail-tab",
                      "type" : "Tab",
                      "controlSource" : "Farris",
                      "appearance" : {
                        "class" : "f-component-tabs f-tabs-has-grid"
                      },
                      "selected" : "dgmomhqybzbgdmx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomhqybzbgdmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "报工记录明细表",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomhqybzbgdmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomhqybzbgdmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomhqybzbgdmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomhqybzbgdmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomhqybzbgdmx-component-viewmodel.dgmomhqybzbgdmxAddItem1"
                          }, {
                            "id" : "dgmomhqybzbgdmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomhqybzbgdmx-component-viewmodel.dgmomhqybzbgdmxRemoveItem1"
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "visible" : true,
                      "currentTabPageInDesignerView" : "dgmomhqybzbgdmx-tab-page",
                      "beforeSelect" : null,
                      "titleLength" : 7
                    } ],
                    "isScrollSpyItem" : false,
                    "toolbar" : {
                      "id" : "detail-section-toolbar",
                      "type" : "SectionToolbar",
                      "position" : "inHead",
                      "contents" : [ ]
                    }
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "basic-form-component",
          "type" : "Component",
          "viewModel" : "basic-form-viewmodel",
          "componentType" : "form-col-4",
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
            "mainTitle" : "基本信息",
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
            "enableAccordion" : true,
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
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_353dce02_t7ba",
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
                  "field" : "353dce02-4e84-46c1-b244-b7dfeaecc9e0",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_ca500285_bhup",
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
                  "field" : "ca500285-6ad8-4bee-94e1-fa6e72c1b690",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_fb409526_g5c2",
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
                  "field" : "fb409526-45a8-4d0d-846b-a6e779dd4304",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_da0dd217_czf5",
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
                  "field" : "da0dd217-75ad-4aa8-a927-359fbd376a71",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification_91c8779c_w0al",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "规格材质",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification",
                  "field" : "91c8779c-4d33-4305-9c61-1519ae0d6ae7",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification_MomSpecification"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 1000,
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification_MomSpecification",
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
                "id" : "momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "班次名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momClassesId_MomClassesId_MomClassesName",
                  "field" : "f7f40355-a6e3-4222-9a30-77d72fa948c6",
                  "fullPath" : "MomClassesId.MomClassesId_MomClassesName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSCZXBZBG.momClassesId_MomClassesId_MomClassesName",
                  "displayName" : "班次管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momClassesName",
                "valueField" : "id",
                "displayType" : "List",
                "multiSelect" : false,
                "pageList" : "10,20,30,50",
                "pageSize" : 20,
                "pageIndex" : null,
                "pagination" : null,
                "dialogTitle" : "",
                "showMaxButton" : null,
                "showCloseButton" : null,
                "resizable" : null,
                "buttonAlign" : null,
                "mapFields" : "{'id':'momClassesId.momClassesId,momClassesId.momClassesId_ID','momClassesName':'momClassesId.momClassesId_MomClassesName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 255,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : false,
                "enableFullTree" : false,
                "enableClear" : true,
                "clear" : null,
                "loadTreeDataType" : "default",
                "expandLevel" : -1,
                "enableCascade" : false,
                "cascadeStatus" : "enable",
                "onShown" : null,
                "onHidden" : null,
                "beforeShow" : null,
                "beforeHide" : null,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "textAlign" : "left",
                "useExtendInfo" : false,
                "extInfoFields" : null,
                "extInfoFormatter" : null,
                "customFormatter" : null,
                "customNavFormatter" : null,
                "selectFirstInNav" : false,
                "loadDataWhenOpen" : true,
                "onlySelectLeaf" : "default",
                "viewType" : "text",
                "autoHeight" : false,
                "maxHeight" : 500,
                "autoWidth" : true,
                "showHeader" : true,
                "beforeSelectData" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "enableContextMenu" : false,
                "quickSelect" : {
                  "enable" : false,
                  "showItemsCount" : 10,
                  "formatter" : null,
                  "showMore" : true
                },
                "treeToList" : false,
                "navTreeToList" : false,
                "showNavigation" : true,
                "showCascadeControl" : true,
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                },
                "path" : "momClassesId.momClassesId_MomClassesName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "3d80c117-d4aa-4258-960e-a0fb94c547dd"
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_planDate_b60c24fb_nqgt",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "计划日期",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_planDate",
                  "field" : "b60c24fb-48f6-4229-bd52-4e1e401ac797",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_planDate"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "validation" : null,
                "value" : null,
                "editable" : true,
                "dateRange" : false,
                "showTime" : true,
                "showType" : 1,
                "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                "maxValue" : null,
                "minValue" : null,
                "disableDates" : [ ],
                "showWeekNumbers" : false,
                "dateRangeDatesDelimiter" : "~",
                "shortcuts" : [ ],
                "fieldType" : "DateTime",
                "useDefault" : false,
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
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_planDate",
                "localizationType" : "DateTime",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "firstDayOfWeek" : "mo"
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName_940c4b45_wghz",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "班组名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName",
                  "field" : "940c4b45-46b6-4147-b2e5-61f79629f172",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_MomTeamName"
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_teamId_MomTeamName",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName_0eee1599_ofr2",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName",
                  "field" : "0eee1599-db38-484a-952c-69a824e1e243",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processName"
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processName",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber_5b07ccd0_k70w",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序序号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber",
                  "field" : "5b07ccd0-5eba-4551-9751-6a0df2abd4af",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processSerialNumber"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 10,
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processSerialNumber",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent_7e83c436_08t2",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序内容",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent",
                  "field" : "7e83c436-3a3c-460c-98eb-1167f1673536",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processContent"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 2000,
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processContent",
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
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour_bd02a2ed_i1o6",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "单件工时",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour",
                  "field" : "bd02a2ed-47df-4150-804f-03c2410f7c32",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_singleManHour"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 4,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 8,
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_singleManHour",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour_36421430_u29d",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "总工时",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                  "field" : "36421430-2f2b-4982-8afb-1f0e5e6228ed",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 4,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 8,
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_baseTotalManHour",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour_bb0f5a91_gknv",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "准结工时",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour",
                  "field" : "bb0f5a91-2aa0-4d6b-92f2-45508bff0045",
                  "fullPath" : "MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_quasiManHour"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 4,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 8,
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
                "path" : "momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_quasiManHour",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momEndTime_55b720f1_awr7",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "完工时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEndTime",
                  "field" : "55b720f1-41b8-42ee-a126-96486d73339c",
                  "fullPath" : "MomEndTime"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "validation" : null,
                "value" : null,
                "editable" : true,
                "dateRange" : false,
                "showTime" : false,
                "showType" : 1,
                "dateFormat" : "yyyy-MM-dd",
                "returnFormat" : "yyyy-MM-dd",
                "maxValue" : null,
                "minValue" : null,
                "disableDates" : [ ],
                "showWeekNumbers" : false,
                "dateRangeDatesDelimiter" : "~",
                "shortcuts" : [ ],
                "fieldType" : "DateTime",
                "useDefault" : false,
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
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "path" : "momEndTime",
                "localizationType" : "Date",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "firstDayOfWeek" : "mo"
              }, {
                "id" : "momCompletedQuantNo_9e98d080_snh0",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "完工数量",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompletedQuantNo",
                  "field" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7",
                  "fullPath" : "MomCompletedQuantNo"
                },
                "readonly" : {
                  "type" : "Expression",
                  "expressionId" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7_readonly"
                },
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
                "fieldValueChanging" : null,
                "fieldValueChanged" : "basicformviewmodelmomCompletedQuantNoFieldValueChanged21",
                "controlSource" : "Farris",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : null,
                "maxValue" : null,
                "minValue" : 1,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "localization" : false,
                "showZero" : true,
                "showButton" : true
              }, {
                "id" : "momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_ca7024e6_e01j",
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
                  "field" : "ca7024e6-d996-4b7b-a1e4-5e9b9e1525d6",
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
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false,
              "unifiedLayout" : {
                "uniqueColClassInSM" : 12,
                "uniqueColClassInMD" : 6,
                "uniqueColClassInLG" : 6,
                "uniqueColClassInEL" : 6
              },
              "draggable" : false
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
        }, {
          "id" : "dgmomhqybzbgdmx-component",
          "type" : "Component",
          "viewModel" : "dgmomhqybzbgdmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomhqybzbgdmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomhqybzbgdmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomhqybzbgdmxs",
              "fields" : [ {
                "id" : "momUserName_a8653d76_0gmf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "报工人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momUserName",
                  "field" : "a8653d76-b527-4e04-863f-4a8879d8a09b",
                  "fullPath" : "MomUserName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momUserName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momUserName_a8653d76_4g6t",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "报工人",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momUserName",
                    "field" : "a8653d76-b527-4e04-863f-4a8879d8a09b",
                    "fullPath" : "MomUserName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMHQYBZBGDMX.momUserName",
                    "displayName" : "关联人员帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momUserName",
                  "valueField" : "id",
                  "displayType" : "List",
                  "multiSelect" : false,
                  "pageList" : "10,20,30,50",
                  "pageSize" : 20,
                  "pageIndex" : null,
                  "pagination" : null,
                  "dialogTitle" : "",
                  "showMaxButton" : null,
                  "showCloseButton" : null,
                  "resizable" : null,
                  "buttonAlign" : null,
                  "mapFields" : "{'parentID':'momTeamGroup.momTeamGroup_ID','momEmployeeID.momEmployeeID':'momEmployeeId.momEmployeeId_ID'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 36,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : false,
                  "enableFullTree" : false,
                  "enableClear" : true,
                  "clear" : null,
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : null,
                  "onHidden" : null,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "textAlign" : "left",
                  "useExtendInfo" : false,
                  "extInfoFields" : null,
                  "extInfoFormatter" : null,
                  "customFormatter" : null,
                  "customNavFormatter" : null,
                  "selectFirstInNav" : false,
                  "loadDataWhenOpen" : true,
                  "onlySelectLeaf" : "default",
                  "viewType" : "text",
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "autoWidth" : true,
                  "showHeader" : true,
                  "beforeSelectData" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "enableContextMenu" : false,
                  "quickSelect" : {
                    "enable" : false,
                    "showItemsCount" : 10,
                    "formatter" : null,
                    "showMore" : true
                  },
                  "treeToList" : false,
                  "navTreeToList" : false,
                  "showNavigation" : true,
                  "showCascadeControl" : true,
                  "linkConfig" : {
                    "enable" : false,
                    "config" : [ ]
                  },
                  "path" : "momUserName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "2764e362-2a4f-4966-8710-b0f482734245",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamGroup_MomTeamGroup_MomTeamName",
                  "field" : "58ece8d0-8769-4489-9fd3-16fd68d6995e",
                  "fullPath" : "MomTeamGroup.MomTeamGroup_MomTeamName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTeamGroup.momTeamGroup_MomTeamName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_b11w",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "班组名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momTeamGroup_MomTeamGroup_MomTeamName",
                    "field" : "58ece8d0-8769-4489-9fd3-16fd68d6995e",
                    "fullPath" : "MomTeamGroup.MomTeamGroup_MomTeamName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMHQYBZBGDMX.momTeamGroup_MomTeamGroup_MomTeamName",
                    "displayName" : "班组帮助hqy",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momTeamName",
                  "valueField" : "id",
                  "displayType" : "List",
                  "multiSelect" : false,
                  "pageList" : "10,20,30,50",
                  "pageSize" : 20,
                  "pageIndex" : null,
                  "pagination" : null,
                  "dialogTitle" : "",
                  "showMaxButton" : null,
                  "showCloseButton" : null,
                  "resizable" : null,
                  "buttonAlign" : null,
                  "mapFields" : "{'id':'momTeamGroup.momTeamGroup','momTeamName':'momTeamGroup.momTeamGroup_MomTeamName'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 36,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : false,
                  "enableFullTree" : false,
                  "enableClear" : true,
                  "clear" : null,
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : null,
                  "onHidden" : null,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "textAlign" : "left",
                  "useExtendInfo" : false,
                  "extInfoFields" : null,
                  "extInfoFormatter" : null,
                  "customFormatter" : null,
                  "customNavFormatter" : null,
                  "selectFirstInNav" : false,
                  "loadDataWhenOpen" : true,
                  "onlySelectLeaf" : "default",
                  "viewType" : "text",
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "autoWidth" : true,
                  "showHeader" : true,
                  "beforeSelectData" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "enableContextMenu" : false,
                  "quickSelect" : {
                    "enable" : false,
                    "showItemsCount" : 10,
                    "formatter" : null,
                    "showMore" : true
                  },
                  "treeToList" : false,
                  "navTreeToList" : false,
                  "showNavigation" : true,
                  "showCascadeControl" : true,
                  "linkConfig" : {
                    "enable" : false,
                    "config" : [ ]
                  },
                  "path" : "momTeamGroup.momTeamGroup_MomTeamName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "012e4902-252b-4b36-b273-b2958b514906",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "报工人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_Name",
                  "field" : "7410f95f-61e7-4163-a8cd-9bacbcbf6939",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEmployeeId.momEmployeeId_Name",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momEmployeeId_MomEmployeeId_Name_7410f95f_o54c",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "报工人",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momEmployeeId_MomEmployeeId_Name",
                    "field" : "7410f95f-61e7-4163-a8cd-9bacbcbf6939",
                    "fullPath" : "MomEmployeeId.MomEmployeeId_Name"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMHQYBZBGDMX.momEmployeeId_MomEmployeeId_Name",
                    "displayName" : "系统用户帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "name",
                  "valueField" : "id",
                  "displayType" : "List",
                  "multiSelect" : false,
                  "pageList" : "10,20,30,50",
                  "pageSize" : 20,
                  "pageIndex" : null,
                  "pagination" : null,
                  "dialogTitle" : "",
                  "showMaxButton" : null,
                  "showCloseButton" : null,
                  "resizable" : null,
                  "buttonAlign" : null,
                  "mapFields" : "{'id':'momEmployeeId.momEmployeeId','name':'momEmployeeId.momEmployeeId_Name'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 36,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : false,
                  "enableFullTree" : false,
                  "enableClear" : true,
                  "clear" : null,
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : null,
                  "onHidden" : null,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "textAlign" : "left",
                  "useExtendInfo" : false,
                  "extInfoFields" : null,
                  "extInfoFormatter" : null,
                  "customFormatter" : null,
                  "customNavFormatter" : null,
                  "selectFirstInNav" : false,
                  "loadDataWhenOpen" : true,
                  "onlySelectLeaf" : "default",
                  "viewType" : "text",
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "autoWidth" : true,
                  "showHeader" : true,
                  "beforeSelectData" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "enableContextMenu" : false,
                  "quickSelect" : {
                    "enable" : false,
                    "showItemsCount" : 10,
                    "formatter" : null,
                    "showMore" : true
                  },
                  "treeToList" : false,
                  "navTreeToList" : false,
                  "showNavigation" : true,
                  "showCascadeControl" : true,
                  "linkConfig" : {
                    "enable" : false,
                    "config" : [ ]
                  },
                  "path" : "momEmployeeId.momEmployeeId_Name",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momCompletedQuantNo_d5c0b292_4h9a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "完工数量",
                "captionTemplate" : null,
                "dataField" : "momCompletedQuantNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompletedQuantNo",
                  "field" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3",
                  "fullPath" : "MomCompletedQuantNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCompletedQuantNo_d5c0b292_lvyi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "完工数量",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCompletedQuantNo",
                    "field" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3"
                  },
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              } ],
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "size" : null,
              "disable" : false,
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageList" : false,
              "identifyField" : null,
              "multiSelect" : false,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "fieldEditable" : true,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : true,
              "appendRow" : "dgmomhqybzbgdmxAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
              "rowHeight" : 30,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "maxHeight" : 300,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "pageSizeChanged" : null,
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "auto",
              "showScrollArrow" : false,
              "footerPosition" : "bottom",
              "footerStyler" : null,
              "selectOnEditing" : false,
              "selectionMode" : "default",
              "enableContextMenu" : false,
              "disableGroupOnEditing" : true,
              "enableSimpleMode" : false,
              "enableScheme" : false,
              "beforeEdit" : null,
              "nowrap" : true,
              "mergeCell" : false,
              "remoteSort" : false,
              "columnSorted" : null,
              "enableHeaderGroup" : false,
              "headerGroup" : null,
              "AutoColumnWidthUseDblclick" : true,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "draggable" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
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
            "host" : "a20afbb6-7129-4acd-8620-1ac78bec9a93",
            "handler" : "AddItem"
          }, {
            "host" : "874ec5ec-a3c7-477e-84cb-aa95b975408a",
            "handler" : "RemoveItem"
          }, {
            "host" : "39e375e3-17e5-4be2-a381-ba94d4abbfea",
            "handler" : "LoadAndAdd"
          }, {
            "host" : "82b1ae56-bd67-42a7-9407-272ffcc417c4",
            "handler" : "Load"
          }, {
            "host" : "c73ae9d2-4433-4d7a-b887-979f84dd2fc9",
            "handler" : "Save"
          }, {
            "host" : "95a63d5a-731f-4003-95b5-e808b3035d42",
            "handler" : "Close"
          }, {
            "host" : "072d952b-98d4-4b4c-95e6-502aad765f85",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "HqyReportWindow_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "2c2e4d9c-597a-4314-a487-db36f1407104",
            "handler" : "initData_1"
          }, {
            "host" : "18efbaf8-6b92-4ae1-bbd8-70d3135f2727",
            "handler" : "initData_1"
          }, {
            "host" : "66e0ca9a-9820-483e-a117-ddb5a0d5ab2a",
            "handler" : "initData_1"
          }, {
            "host" : "cec91091-c382-44dd-82cd-1e68518716a9",
            "handler" : "initData_1"
          }, {
            "host" : "099d0372-29c7-4c0f-b532-019c96e9c4bf",
            "handler" : "initData_1"
          }, {
            "host" : "10140bdb-1e7c-42c9-82b2-c553a2783395",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "5ea9c730-10d5-4b49-856a-51a142991afd",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "170bd9b0-ac45-4513-9246-a3f749f14163",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "ce68777b-2644-49b8-af8f-47d21514764d",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "34605126-5d47-4b89-89e8-a63a8970a240",
            "handler" : "momCompletedQuantNoFieldValueChanged"
          }, {
            "host" : "64cb6993-6abd-4046-81d4-187d25fd8a1f",
            "handler" : "momCompletedQuantNoFieldValueChanged2"
          }, {
            "host" : "b57a1a09-019f-4bf0-be86-5343fcf9ad14",
            "handler" : "momCompletedQuantNoFieldValueChanged2"
          }, {
            "host" : "daa6435a-ee86-4a1a-a2ff-11e0e1729e33",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "86ab5785-5e40-46d3-a371-01971394970d",
            "handler" : "userAdd"
          }, {
            "host" : "a68b7275-0290-41fb-b6f8-a8b5cf37c89e",
            "handler" : "momCompletedQuantNoFieldValueChanged"
          } ],
          "code" : "HqyReportWindow_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "bf6b0c9d-b23b-467d-9aa7-2bea29c94e7b",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "d3288627-5bc8-45ed-9006-f582964058a4",
            "handler" : "refresh"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysczxbzbg-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "windowsClick",
            "name" : "点击事件",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-8ukh",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "addSonTable",
            "name" : "addSonTable",
            "command" : "rootviewmodeluserAdd1",
            "path" : "root-viewmodel.rootviewmodeluserAdd1",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "userdatahqy",
            "name" : "userdatahqy",
            "state" : "userdatahqy",
            "path" : "root-viewmodel.userdatahqy"
          }, {
            "code" : "userids",
            "name" : "userids",
            "state" : "userids",
            "path" : "root-viewmodel.userids"
          } ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "selectReportUser-hgfr-component",
          "subscribeOn" : "selectUser",
          "targetComponent" : "HqyReportWindow",
          "invoke" : "addSonTable",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "selectdatas",
            "targetCode" : "userdatahqy",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.userdatahqy"
          } ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "55b720f1-41b8-42ee-a126-96486d73339c",
          "expression" : [ {
            "id" : "55b720f1-41b8-42ee-a126-96486d73339c_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7",
          "expression" : [ {
            "id" : "9e98d080-7e40-413e-892c-d9dcd8e0e7d7_readonly",
            "type" : "readonly",
            "value" : "{\"expr\":\"!DefaultFunction.ExistData(\\\"DGMOMGLSCZXBZBG.dgmomhqybzbgdmxs\\\")\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3",
          "expression" : [ {
            "id" : "d5c0b292-81c4-4bd4-bf78-ec4bbd8433a3_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"(/^-?\\\\d+(\\\\.\\\\d+)?$/).test(DGMOMGLSCZXBZBG.dgmomhqybzbgdmxs[0].momCompletedQuantNo)\",\"sexpr\":\"\"}",
            "message" : "完工数量为数值类型！"
          } ]
        } ],
        "metadataId" : "dfa79f77-0c78-4dad-9ff9-ebb17d51b299",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "toolBarItem-n4v2",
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
                "id" : "bf6b0c9d-b23b-467d-9aa7-2bea29c94e7b",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"选择报工人员\",\"width\":\"1000\",\"height\":\"500\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_1383",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"Load1\",\"userdatahqy\":\"{UISTATE~/#{root-component}/userdatahqy}\",\"teamid2\":\"{UISTATE~/#{root-component}/teamid2}\",\"userids\":\"{UISTATE~/#{root-component}/userids}\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "label" : "DialogController",
                "name" : "弹窗控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-8ukh",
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
                "id" : "daa6435a-ee86-4a1a-a2ff-11e0e1729e33",
                "label" : "toolBarItemClick2",
                "name" : "报工点击事件2",
                "handlerName" : "toolBarItemClick2",
                "params" : [ {
                  "name" : "save",
                  "shownName" : "save",
                  "value" : "Save1",
                  "defaultValue" : null
                }, {
                  "name" : "uuid",
                  "shownName" : "uuid",
                  "value" : "{DATA~/#{basic-form-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
                "label" : "HqyReportWindow_frm_Controller",
                "name" : "班组派工单报工弹窗_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-qqb1",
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
                "id" : "95a63d5a-731f-4003-95b5-e808b3035d42",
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
            "id" : "dgmomhqybzbgdmxAddButton",
            "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomhqybzbgdmx-component",
                "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel"
              },
              "command" : {
                "id" : "a20afbb6-7129-4acd-8620-1ac78bec9a93",
                "label" : "dgmomhqybzbgdmxAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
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
            "id" : "dgmomhqybzbgdmxRemoveButton",
            "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomhqybzbgdmx-component",
                "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel"
              },
              "command" : {
                "id" : "874ec5ec-a3c7-477e-84cb-aa95b975408a",
                "label" : "dgmomhqybzbgdmxRemoveItem1",
                "name" : "删除一条子表数据",
                "handlerName" : "RemoveItem",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除子表数据的标识",
                  "value" : "{DATA~/#{dgmomhqybzbgdmx-component}/dgmomhqybzbgdmxs/id}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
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
        }, {
          "sourceComponent" : {
            "id" : "momCompletedQuantNo_9e98d080_snh0",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "b57a1a09-019f-4bf0-be86-5343fcf9ad14",
                "label" : "basicformviewmodelmomCompletedQuantNoFieldValueChanged21",
                "name" : "卡片完工数量绑定字段值变化后事件1",
                "handlerName" : "momCompletedQuantNoFieldValueChanged2",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momCompletedQuantNo}",
                  "defaultValue" : null
                } ],
                "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
                "label" : "HqyReportWindow_frm_Controller",
                "name" : "班组派工单报工弹窗_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momCompletedQuantNo_d5c0b292_lvyi",
            "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "dgmomhqybzbgdmx-component",
                "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel"
              },
              "command" : {
                "id" : "a68b7275-0290-41fb-b6f8-a8b5cf37c89e",
                "label" : "dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1",
                "name" : "子表完工数量绑定字段值变化后事件1",
                "handlerName" : "momCompletedQuantNoFieldValueChanged",
                "params" : [ ],
                "cmpId" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6d287cb5-dc44-443b-95d0-58259b24f19f",
                "label" : "HqyReportWindow_frm_Controller",
                "name" : "班组派工单报工弹窗_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomhqybzbgdmx",
            "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomhqybzbgdmx-component",
                "viewModelId" : "dgmomhqybzbgdmx-component-viewmodel"
              },
              "command" : {
                "id" : "a20afbb6-7129-4acd-8620-1ac78bec9a93",
                "label" : "dgmomhqybzbgdmxAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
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
        } ],
        "externalComponents" : [ {
          "id" : "selectReportUser-hgfr-component",
          "uri" : "637bdc2d-f6b5-4a17-bb37-b17c00c11ad0",
          "name" : "报工人员选择",
          "code" : "selectReportUser",
          "fileName" : "selectReportUser.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "declarations" : {
            "events" : [ {
              "code" : "selectUser",
              "name" : "报工人确认",
              "event" : "click",
              "path" : "multi-select-component.multi-select-layout.multi-select-toolbar-out.multi-select-toolbar.page-header-toolbar.button-save",
              "params" : [ {
                "code" : "selectdatas",
                "name" : "selectdatas",
                "value" : "{UISTATE~/#{root-component}/userwindow}"
              } ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ {
              "code" : "userwindow",
              "name" : "userwindow",
              "state" : "userwindow",
              "path" : "root-viewmodel.userwindow"
            }, {
              "code" : "userids",
              "name" : "userids",
              "state" : "userids",
              "path" : "root-viewmodel.userids"
            } ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_1383",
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
    },
    "Id" : "dfa79f77-0c78-4dad-9ff9-ebb17d51b299"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}