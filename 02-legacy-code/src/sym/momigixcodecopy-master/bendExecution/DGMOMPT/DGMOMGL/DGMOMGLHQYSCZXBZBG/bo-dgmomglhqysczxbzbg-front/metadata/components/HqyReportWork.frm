{
  "Header" : {
    "Code" : "HqyReportWork",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "班组派工单报工",
    "FileName" : "HqyReportWork.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "e4f05910-c147-4e1c-b70e-09f555e556c4",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "a8dd5009-fb5f-4722-a318-fe53b112d3ae",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "HqyReportWork.frm",
      "Name" : "HqyReportWork.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "e4f05910-c147-4e1c-b70e-09f555e556c4",
    "Contents" : {
      "module" : {
        "id" : "HqyReportWork",
        "code" : "HqyReportWork",
        "name" : "班组派工单报工",
        "caption" : "班组派工单报工",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-07-13T02:33:08.490Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "4358f1df-7e9d-4fe9-a901-c79f2fd29ee6",
          "eapiCode" : "HqyReportWork_frm",
          "eapiName" : "班组派工单报工_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "班组派工单报工_frm",
          "id" : "309789c9-8f4d-4d1c-8243-f688f27b8296",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "班组派工单派工单详情",
            "id" : "5c85938b-c305-4c84-b747-067c45bdaba2",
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
                "id" : "695eb319-e94d-485d-8d0a-096633d904c7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "695eb319-e94d-485d-8d0a-096633d904c7",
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
                "id" : "cedc8403-9759-49a9-b025-0feb821851ea",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "cedc8403-9759-49a9-b025-0feb821851ea",
                "label" : "version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单ID",
                "id" : "a8f70993-6357-4d63-b7f9-e113732b86cc",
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
                    "name" : "派工单ID",
                    "id" : "14b1c16e-6965-4511-bdc1-06c01bde1be3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId",
                    "originalId" : "14b1c16e-6965-4511-bdc1-06c01bde1be3",
                    "label" : "dispatchOrderId",
                    "code" : "dispatchOrderId",
                    "bindingField" : "dispatchOrderId",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "批次号",
                    "id" : "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_batchNo",
                    "originalId" : "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
                    "label" : "dispatchOrderId_batchNo",
                    "code" : "batchNo",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_batchNo",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_batchNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "项目名称",
                    "id" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_projectName",
                    "originalId" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                    "label" : "dispatchOrderId_projectName",
                    "code" : "projectName",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_projectName",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_projectName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工号",
                    "id" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_jobNumber",
                    "originalId" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                    "label" : "dispatchOrderId_jobNumber",
                    "code" : "jobNumber",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_jobNumber",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_jobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件图号",
                    "id" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
                    "originalId" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                    "label" : "dispatchOrderId_partsDrawingNumber",
                    "code" : "partsDrawingNumber",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_partsDrawingNumber",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_partsDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件名称",
                    "id" : "c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_partsDrawingName",
                    "originalId" : "c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec",
                    "label" : "dispatchOrderId_partsDrawingName",
                    "code" : "partsDrawingName",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_partsDrawingName",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_partsDrawingName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件图号",
                    "id" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
                    "originalId" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                    "label" : "dispatchOrderId_componentDrawingNumber",
                    "code" : "componentDrawingNumber",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_componentDrawingNumber",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_componentDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件名称",
                    "id" : "cc8dbf10-ef90-40d8-8cbd-45f78b370a10",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_componentDrawingName",
                    "originalId" : "cc8dbf10-ef90-40d8-8cbd-45f78b370a10",
                    "label" : "dispatchOrderId_componentDrawingName",
                    "code" : "componentDrawingName",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_componentDrawingName",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_componentDrawingName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序名称",
                    "id" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_processName",
                    "originalId" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                    "label" : "dispatchOrderId_processName",
                    "code" : "processName",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_processName",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_processName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序内容",
                    "id" : "d51e185c-c207-4256-b0c0-48a9cc4f724d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 2000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_processContent",
                    "originalId" : "d51e185c-c207-4256-b0c0-48a9cc4f724d",
                    "label" : "dispatchOrderId_processContent",
                    "code" : "processContent",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_processContent",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_processContent"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序编码",
                    "id" : "65e3106e-68fd-4405-953f-b23adf5410b6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_processNo",
                    "originalId" : "65e3106e-68fd-4405-953f-b23adf5410b6",
                    "label" : "dispatchOrderId_processNo",
                    "code" : "processNo",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_processNo",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_processNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序序号",
                    "id" : "ad5042b2-7b85-49bd-811a-71c47def5b34",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 10,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_processSerialNumber",
                    "originalId" : "ad5042b2-7b85-49bd-811a-71c47def5b34",
                    "label" : "dispatchOrderId_processSerialNumber",
                    "code" : "processSerialNumber",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_processSerialNumber",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_processSerialNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "单件工时",
                    "id" : "8f9471a6-4f31-464e-b6a9-464e55a3419f",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 8,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 4
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_singleManHour",
                    "originalId" : "8f9471a6-4f31-464e-b6a9-464e55a3419f",
                    "label" : "dispatchOrderId_singleManHour",
                    "code" : "singleManHour",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_singleManHour",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_singleManHour"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "准结工时",
                    "id" : "54d56adc-3fc4-400d-b2b9-d84db4c00153",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 8,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 4
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_quasiManHour",
                    "originalId" : "54d56adc-3fc4-400d-b2b9-d84db4c00153",
                    "label" : "dispatchOrderId_quasiManHour",
                    "code" : "quasiManHour",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_quasiManHour",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_quasiManHour"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "合计工时",
                    "id" : "8aa83add-e053-42dd-9995-06d3c2e03976",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 8,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 4
                    },
                    "path" : "dispatchOrderId.dispatchOrderId_baseTotalManHour",
                    "originalId" : "8aa83add-e053-42dd-9995-06d3c2e03976",
                    "label" : "dispatchOrderId_baseTotalManHour",
                    "code" : "baseTotalManHour",
                    "bindingField" : "dispatchOrderId_dispatchOrderId_baseTotalManHour",
                    "bindingPath" : "dispatchOrderId.dispatchOrderId_baseTotalManHour"
                  } ],
                  "primary" : "dispatchOrderId",
                  "entities" : [ ],
                  "name" : "DGMOMGLDispatchOrder14b1",
                  "displayName" : "班组派工单派工"
                },
                "path" : "dispatchOrderId",
                "originalId" : "a8f70993-6357-4d63-b7f9-e113732b86cc",
                "label" : "dispatchOrderId",
                "code" : "dispatchOrderId",
                "bindingField" : "dispatchOrderId",
                "bindingPath" : "dispatchOrderId"
              }, {
                "$type" : "ComplexField",
                "name" : "派工人ID",
                "id" : "4ff7e60e-ad68-4d24-8b20-4a43ed07052a",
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
                    "name" : "派工人ID",
                    "id" : "383ee815-d580-420a-a4f2-92b38e918d6b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchWorkerId.dispatchWorkerId",
                    "originalId" : "383ee815-d580-420a-a4f2-92b38e918d6b",
                    "label" : "dispatchWorkerId",
                    "code" : "dispatchWorkerId",
                    "bindingField" : "dispatchWorkerId",
                    "bindingPath" : "dispatchWorkerId.dispatchWorkerId"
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
                    "id" : "7ac4144c-6413-46f4-8f41-c90d6768f2bb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchWorkerId.dispatchWorkerId_Name",
                    "originalId" : "7ac4144c-6413-46f4-8f41-c90d6768f2bb",
                    "label" : "dispatchWorkerId_Name",
                    "code" : "Name",
                    "bindingField" : "dispatchWorkerId_dispatchWorkerId_Name",
                    "bindingPath" : "dispatchWorkerId.dispatchWorkerId_Name"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "8da84de1-396c-46b3-ac45-7c504cc8740c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "dispatchWorkerId.dispatchWorkerId_Code",
                    "originalId" : "8da84de1-396c-46b3-ac45-7c504cc8740c",
                    "label" : "dispatchWorkerId_Code",
                    "code" : "Code",
                    "bindingField" : "dispatchWorkerId_dispatchWorkerId_Code",
                    "bindingPath" : "dispatchWorkerId.dispatchWorkerId_Code"
                  } ],
                  "primary" : "dispatchWorkerId",
                  "entities" : [ ],
                  "name" : "GspUser383e",
                  "displayName" : "用户"
                },
                "path" : "dispatchWorkerId",
                "originalId" : "4ff7e60e-ad68-4d24-8b20-4a43ed07052a",
                "label" : "dispatchWorkerId",
                "code" : "dispatchWorkerId",
                "bindingField" : "dispatchWorkerId",
                "bindingPath" : "dispatchWorkerId"
              }, {
                "$type" : "ComplexField",
                "name" : "报工人ID",
                "id" : "375d05cf-6eab-4ac2-91ee-fee094531c87",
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
                    "name" : "报工人ID",
                    "id" : "25b84641-1303-4ff3-ba98-6f73a230ccb6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "reporterId.reporterId",
                    "originalId" : "25b84641-1303-4ff3-ba98-6f73a230ccb6",
                    "label" : "reporterId",
                    "code" : "reporterId",
                    "bindingField" : "reporterId",
                    "bindingPath" : "reporterId.reporterId"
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
                    "id" : "edfaa3a3-ceca-4b32-874a-2f76313e9760",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "reporterId.reporterId_Name",
                    "originalId" : "edfaa3a3-ceca-4b32-874a-2f76313e9760",
                    "label" : "reporterId_Name",
                    "code" : "Name",
                    "bindingField" : "reporterId_reporterId_Name",
                    "bindingPath" : "reporterId.reporterId_Name"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "556e1c42-9b6a-4d6d-97d7-7a294bc34484",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "reporterId.reporterId_Code",
                    "originalId" : "556e1c42-9b6a-4d6d-97d7-7a294bc34484",
                    "label" : "reporterId_Code",
                    "code" : "Code",
                    "bindingField" : "reporterId_reporterId_Code",
                    "bindingPath" : "reporterId.reporterId_Code"
                  } ],
                  "primary" : "reporterId",
                  "entities" : [ ],
                  "name" : "GspUser25b8",
                  "displayName" : "用户"
                },
                "path" : "reporterId",
                "originalId" : "375d05cf-6eab-4ac2-91ee-fee094531c87",
                "label" : "reporterId",
                "code" : "reporterId",
                "bindingField" : "reporterId",
                "bindingPath" : "reporterId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "报工状态(0:未报工,1:已报工,2:已完工,11:暂停)",
                "id" : "97f6a857-637c-4a4e-92c5-fb221192a0ed",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 5,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "未报工",
                    "value" : "WBG"
                  }, {
                    "name" : "已报工",
                    "value" : "YBG"
                  }, {
                    "name" : "已完工",
                    "value" : "YWG"
                  }, {
                    "name" : "已暂停",
                    "value" : "YZT"
                  } ]
                },
                "path" : "reportStatus",
                "originalId" : "97f6a857-637c-4a4e-92c5-fb221192a0ed",
                "label" : "reportStatus",
                "code" : "reportStatus",
                "bindingField" : "reportStatus",
                "bindingPath" : "reportStatus"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "派工单生产类型(1手动派工（工艺工序）,2:排料(备料工序)，3:外协，4：外委,5:焊接)",
                "id" : "f068df98-80fa-43b8-a004-d66475fd10a2",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 5,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "手动派工",
                    "value" : "SDPG"
                  }, {
                    "name" : "外协",
                    "value" : "WX"
                  }, {
                    "name" : "外委",
                    "value" : "WW"
                  }, {
                    "name" : "焊接",
                    "value" : "HJ"
                  } ]
                },
                "path" : "dispatchType",
                "originalId" : "f068df98-80fa-43b8-a004-d66475fd10a2",
                "label" : "dispatchType",
                "code" : "dispatchType",
                "bindingField" : "dispatchType",
                "bindingPath" : "dispatchType"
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
                "name" : "派工时间",
                "id" : "a23ff5b1-28fa-4b0b-80a5-aed0c497e053",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "dispatchDate",
                "originalId" : "a23ff5b1-28fa-4b0b-80a5-aed0c497e053",
                "label" : "dispatchDate",
                "code" : "dispatchDate",
                "bindingField" : "dispatchDate",
                "bindingPath" : "dispatchDate"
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
                "name" : "报工时间",
                "id" : "29e5d6da-b669-49b4-8267-a98fc34a0614",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "reportDate",
                "originalId" : "29e5d6da-b669-49b4-8267-a98fc34a0614",
                "label" : "reportDate",
                "code" : "reportDate",
                "bindingField" : "reportDate",
                "bindingPath" : "reportDate"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "报废数量",
                "id" : "4415e37b-a8d7-4ace-9407-24cf1e865d32",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "wasteQty",
                "originalId" : "4415e37b-a8d7-4ace-9407-24cf1e865d32",
                "label" : "wasteQty",
                "code" : "wasteQty",
                "bindingField" : "wasteQty",
                "bindingPath" : "wasteQty"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "工序备注",
                "id" : "40c10c63-9c40-4615-be2a-d8963cd42664",
                "type" : {
                  "$type" : "StringType",
                  "length" : 1000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "processRemark",
                "originalId" : "40c10c63-9c40-4615-be2a-d8963cd42664",
                "label" : "processRemark",
                "code" : "processRemark",
                "bindingField" : "processRemark",
                "bindingPath" : "processRemark"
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
                "name" : "计划日期",
                "id" : "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "planDate",
                "originalId" : "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
                "label" : "planDate",
                "code" : "planDate",
                "bindingField" : "planDate",
                "bindingPath" : "planDate"
              }, {
                "$type" : "ComplexField",
                "name" : "创建和信息",
                "id" : "2e965305-d196-4e90-b1f1-cfbf5795e420",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo2e96",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建人",
                    "id" : "2e965305-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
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
                    "name" : "创建时间",
                    "id" : "2e965305-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改人",
                    "id" : "2e965305-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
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
                    "name" : "最后修改时间",
                    "id" : "2e965305-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "2e965305-d196-4e90-b1f1-cfbf5795e420",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "是否已删除",
                "id" : "a02911f1-37a8-42ae-9d64-3a9cc1ea51ad",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "hasDeleted",
                "originalId" : "a02911f1-37a8-42ae-9d64-3a9cc1ea51ad",
                "label" : "hasDeleted",
                "code" : "hasDeleted",
                "bindingField" : "hasDeleted",
                "bindingPath" : "hasDeleted"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "所属车间",
                "id" : "716a7724-73d8-4219-bc6f-6a7146fe836a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWorkshopld",
                "originalId" : "716a7724-73d8-4219-bc6f-6a7146fe836a",
                "label" : "momWorkshopld",
                "code" : "MomWorkshopld",
                "bindingField" : "momWorkshopld",
                "bindingPath" : "momWorkshopld"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "派工数量(班计划数量)",
                "id" : "7295982e-3b9c-40e4-9813-22ce45f47308",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "dispatchNumber",
                "originalId" : "7295982e-3b9c-40e4-9813-22ce45f47308",
                "label" : "dispatchNumber",
                "code" : "dispatchNumber",
                "bindingField" : "dispatchNumber",
                "bindingPath" : "dispatchNumber"
              }, {
                "$type" : "ComplexField",
                "name" : "物料规格(来源于物料基础数据表)",
                "id" : "da37cca6-e8d9-4c7f-84bc-82707660f1b4",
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
                    "name" : "物料规格(来源于物料基础数据表)",
                    "id" : "8d83393f-e2af-4a5a-a759-a9ff98109a1b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "materialSpecification.materialSpecification",
                    "originalId" : "8d83393f-e2af-4a5a-a759-a9ff98109a1b",
                    "label" : "materialSpecification",
                    "code" : "materialSpecification",
                    "bindingField" : "materialSpecification",
                    "bindingPath" : "materialSpecification.materialSpecification"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "规格",
                    "id" : "574f1226-04e5-4a2f-b347-0f690c2e2de2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "materialSpecification.materialSpecification_MomSpecification",
                    "originalId" : "574f1226-04e5-4a2f-b347-0f690c2e2de2",
                    "label" : "materialSpecification_MomSpecification",
                    "code" : "MomSpecification",
                    "bindingField" : "materialSpecification_materialSpecification_MomSpecification",
                    "bindingPath" : "materialSpecification.materialSpecification_MomSpecification"
                  } ],
                  "primary" : "materialSpecification",
                  "entities" : [ ],
                  "name" : "DgFgmBzComponent8d83",
                  "displayName" : "物料管理实体"
                },
                "path" : "materialSpecification",
                "originalId" : "da37cca6-e8d9-4c7f-84bc-82707660f1b4",
                "label" : "materialSpecification",
                "code" : "materialSpecification",
                "bindingField" : "materialSpecification",
                "bindingPath" : "materialSpecification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "返修数量",
                "id" : "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "RepairQuantity",
                "originalId" : "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
                "label" : "repairQuantity",
                "code" : "RepairQuantity",
                "bindingField" : "repairQuantity",
                "bindingPath" : "repairQuantity"
              }, {
                "$type" : "ComplexField",
                "name" : "班组",
                "id" : "8f78d220-edbb-4adb-8242-699c26034113",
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
                    "name" : "班组",
                    "id" : "9e98aee2-c248-4cb2-a550-06a3f876b96e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "teamId.teamId",
                    "originalId" : "9e98aee2-c248-4cb2-a550-06a3f876b96e",
                    "label" : "teamId",
                    "code" : "teamId",
                    "bindingField" : "teamId",
                    "bindingPath" : "teamId.teamId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "班组名称",
                    "id" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "teamId.teamId_MomTeamName",
                    "originalId" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                    "label" : "teamId_MomTeamName",
                    "code" : "MomTeamName",
                    "bindingField" : "teamId_teamId_MomTeamName",
                    "bindingPath" : "teamId.teamId_MomTeamName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "班组编码",
                    "id" : "6df9a5ec-0006-48a5-b1dc-a1c90d2149ca",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "teamId.teamId_MomTeamCode",
                    "originalId" : "6df9a5ec-0006-48a5-b1dc-a1c90d2149ca",
                    "label" : "teamId_MomTeamCode",
                    "code" : "MomTeamCode",
                    "bindingField" : "teamId_teamId_MomTeamCode",
                    "bindingPath" : "teamId.teamId_MomTeamCode"
                  } ],
                  "primary" : "teamId",
                  "entities" : [ ],
                  "name" : "DGMOMGLHQYBZGL9e98",
                  "displayName" : "班组管理"
                },
                "path" : "teamId",
                "originalId" : "8f78d220-edbb-4adb-8242-699c26034113",
                "label" : "teamId",
                "code" : "teamId",
                "bindingField" : "teamId",
                "bindingPath" : "teamId"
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
                "name" : "计划结束时间",
                "id" : "f62853e9-7474-48bd-a897-be3798a3c5a0",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "planEndDate",
                "originalId" : "f62853e9-7474-48bd-a897-be3798a3c5a0",
                "label" : "planEndDate",
                "code" : "planEndDate",
                "bindingField" : "planEndDate",
                "bindingPath" : "planEndDate"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "label" : "reportQty",
                "path" : "reportQty",
                "bindingPath" : "reportQty",
                "bindingField" : "reportQty",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "id" : "5b3a62dd-e616-4cea-acf0-059e73a9d736",
                "originalId" : "5b3a62dd-e616-4cea-acf0-059e73a9d736",
                "code" : "reportQty",
                "name" : "报工数量"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "weldingTaskId",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "weldingTaskId",
                "label" : "weldingTaskId",
                "id" : "4c5112c3-6930-47f8-8dae-a98e41caf23d",
                "originalId" : "4c5112c3-6930-47f8-8dae-a98e41caf23d",
                "bindingField" : "weldingTaskId",
                "bindingPath" : "weldingTaskId",
                "name" : "焊接任务ID"
              }, {
                "$type" : "ComplexField",
                "path" : "teamClasses",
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
                    "path" : "teamClasses.teamClasses",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "teamClasses",
                    "label" : "teamClasses",
                    "id" : "27db9dad-512f-4c6f-9d1b-a3a652db9ce7",
                    "originalId" : "27db9dad-512f-4c6f-9d1b-a3a652db9ce7",
                    "bindingField" : "teamClasses",
                    "bindingPath" : "teamClasses.teamClasses",
                    "name" : "班次"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "teamClasses.teamClasses_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "teamClasses_ID",
                    "id" : "6f870b14-fe52-4580-93ba-8953c80e257c",
                    "originalId" : "6f870b14-fe52-4580-93ba-8953c80e257c",
                    "bindingField" : "teamClasses_teamClasses_ID",
                    "bindingPath" : "teamClasses.teamClasses_ID",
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
                    "path" : "teamClasses.teamClasses_MomClassesCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomClassesCode",
                    "label" : "teamClasses_MomClassesCode",
                    "id" : "8c2fbdab-c318-49e9-aecd-5cd9d6d856f3",
                    "originalId" : "8c2fbdab-c318-49e9-aecd-5cd9d6d856f3",
                    "bindingField" : "teamClasses_teamClasses_MomClassesCode",
                    "bindingPath" : "teamClasses.teamClasses_MomClassesCode",
                    "name" : "班次编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "teamClasses.teamClasses_MomClassesName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomClassesName",
                    "label" : "teamClasses_MomClassesName",
                    "id" : "aaf4fb98-c432-4f7b-9dd2-6aee37ecba8d",
                    "originalId" : "aaf4fb98-c432-4f7b-9dd2-6aee37ecba8d",
                    "bindingField" : "teamClasses_teamClasses_MomClassesName",
                    "bindingPath" : "teamClasses.teamClasses_MomClassesName",
                    "name" : "班次名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "teamClasses",
                  "displayName" : "班次管理",
                  "name" : "DgYjyClassesManage27db"
                },
                "code" : "teamClasses",
                "label" : "teamClasses",
                "id" : "80119620-c18d-4614-9e71-64c4eb4260fe",
                "originalId" : "80119620-c18d-4614-9e71-64c4eb4260fe",
                "bindingField" : "teamClasses",
                "bindingPath" : "teamClasses",
                "name" : "班次"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "groupNo",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "groupNo",
                "label" : "groupNo",
                "id" : "930f6acc-62af-4953-aced-a6ae2b500591",
                "originalId" : "930f6acc-62af-4953-aced-a6ae2b500591",
                "bindingField" : "groupNo",
                "bindingPath" : "groupNo",
                "name" : "分组号(aps)"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "sequenceNo",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "sequenceNo",
                "label" : "sequenceNo",
                "id" : "918c84a0-b3b1-41d4-9ad3-8804458c859e",
                "originalId" : "918c84a0-b3b1-41d4-9ad3-8804458c859e",
                "bindingField" : "sequenceNo",
                "bindingPath" : "sequenceNo",
                "name" : "顺序号(aps)"
              }, {
                "$type" : "ComplexField",
                "path" : "productionLineId",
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
                    "path" : "productionLineId.productionLineId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "productionLineId",
                    "label" : "productionLineId",
                    "id" : "d09fab3d-6c86-43fd-9c70-1f5660094bc8",
                    "originalId" : "d09fab3d-6c86-43fd-9c70-1f5660094bc8",
                    "bindingField" : "productionLineId",
                    "bindingPath" : "productionLineId.productionLineId",
                    "name" : "生产线ID(aps)"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "productionLineId.productionLineId_MomLineCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineCode",
                    "label" : "productionLineId_MomLineCode",
                    "id" : "4c9cf0d0-9bc3-4e25-b9eb-68eebffb367a",
                    "originalId" : "4c9cf0d0-9bc3-4e25-b9eb-68eebffb367a",
                    "bindingField" : "productionLineId_productionLineId_MomLineCode",
                    "bindingPath" : "productionLineId.productionLineId_MomLineCode",
                    "name" : "产线编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "productionLineId.productionLineId_MomLineName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineName",
                    "label" : "productionLineId_MomLineName",
                    "id" : "40a3e5d5-416d-43ef-a539-85eea32a30fd",
                    "originalId" : "40a3e5d5-416d-43ef-a539-85eea32a30fd",
                    "bindingField" : "productionLineId_productionLineId_MomLineName",
                    "bindingPath" : "productionLineId.productionLineId_MomLineName",
                    "name" : "产线名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "productionLineId",
                  "displayName" : "产线管理",
                  "name" : "DgYjylineManagementD09f"
                },
                "code" : "productionLineId",
                "label" : "productionLineId",
                "id" : "59b91b81-eabf-42f7-8a16-a327fcaae3d6",
                "originalId" : "59b91b81-eabf-42f7-8a16-a327fcaae3d6",
                "bindingField" : "productionLineId",
                "bindingPath" : "productionLineId",
                "name" : "生产线ID(aps)"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "cuttingWayId",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "cuttingWayId",
                "label" : "cuttingWayId",
                "id" : "6728d40f-1dca-4073-8959-d57818ac0c69",
                "originalId" : "6728d40f-1dca-4073-8959-d57818ac0c69",
                "bindingField" : "cuttingWayId",
                "bindingPath" : "cuttingWayId",
                "name" : "切法ID(aps)"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "balanceOrderNumber",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "balanceOrderNumber",
                "label" : "balanceOrderNumber",
                "id" : "431e0e05-094f-4501-a9c4-a3d3cf739f57",
                "originalId" : "431e0e05-094f-4501-a9c4-a3d3cf739f57",
                "bindingField" : "balanceOrderNumber",
                "bindingPath" : "balanceOrderNumber",
                "name" : "平衡单号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "BalanceSequenceNumber",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "BalanceSequenceNumber",
                "label" : "balanceSequenceNumber",
                "id" : "5031306f-5188-46dc-aac3-d0084151224b",
                "originalId" : "5031306f-5188-46dc-aac3-d0084151224b",
                "bindingField" : "balanceSequenceNumber",
                "bindingPath" : "balanceSequenceNumber",
                "name" : "平衡单顺序号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "path" : "SettleAccountStatus",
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
                "code" : "SettleAccountStatus",
                "label" : "settleAccountStatus",
                "id" : "cce3adde-3a0c-4edc-9986-6a5ffa02d2aa",
                "originalId" : "cce3adde-3a0c-4edc-9986-6a5ffa02d2aa",
                "bindingField" : "settleAccountStatus",
                "bindingPath" : "settleAccountStatus",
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
                "path" : "centralizedLocking",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "未锁定",
                    "value" : "1"
                  }, {
                    "name" : "锁定",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum"
                },
                "code" : "centralizedLocking",
                "label" : "centralizedLocking",
                "id" : "f95e7eb9-5588-4736-a8c9-9e85b7f32a3a",
                "originalId" : "f95e7eb9-5588-4736-a8c9-9e85b7f32a3a",
                "bindingField" : "centralizedLocking",
                "bindingPath" : "centralizedLocking",
                "name" : "集控锁定"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "path" : "rawMaterial",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum"
                },
                "code" : "rawMaterial",
                "label" : "rawMaterial",
                "id" : "e5c007f1-a7b7-4b7a-a79a-ef305d660137",
                "originalId" : "e5c007f1-a7b7-4b7a-a79a-ef305d660137",
                "bindingField" : "rawMaterial",
                "bindingPath" : "rawMaterial",
                "name" : "是否为原料"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "path" : "apsGenerate",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum"
                },
                "code" : "apsGenerate",
                "label" : "apsGenerate",
                "id" : "0ec9aa0b-cd8d-46c9-98c0-58a8d3202193",
                "originalId" : "0ec9aa0b-cd8d-46c9-98c0-58a8d3202193",
                "bindingField" : "apsGenerate",
                "bindingPath" : "apsGenerate",
                "name" : "是否为APS生成"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "dispatchOrderDetail",
              "displayName" : "班组派工单派工单详情"
            },
            "label" : "dispatchOrderDetails",
            "code" : "dispatchOrderDetail"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/HqyReportWork_frm",
          "variables" : [ ],
          "code" : "HqyReportWork_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "HqyReportWork_state_machine",
          "name" : "班组派工单报工_frm",
          "uri" : "b7a62c79-b9ce-4d0f-bba7-a1d286d0d343",
          "code" : "HqyReportWork_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组派工单派工单详情",
          "fields" : [ ],
          "stateMachine" : "HqyReportWork_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Load",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "specialFilterValues",
              "shownName" : "要排除的过滤条件值",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
            "name" : "在新页签中新增数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndAdd1\"}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : "true"
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2cd6fe4b-6cbe-4163-a48b-0d81ca942817",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"报工弹窗\",\"width\":\"1000\",\"height\":\"700\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6964"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"selectId\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"rootviewmodelinitData_11\",\"detailsid\":\"{DATA~/#{data-grid-component}/id}\",\"dispatchNumber\":\"{DATA~/#{data-grid-component}/dispatchNumber}\",\"reportQty\":\"{DATA~/#{data-grid-component}/reportQty}\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "31842ffd-0751-4582-8505-7b132655a51c",
            "code" : "toolBarItemClick",
            "name" : "按钮点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "3dd50166-69e7-49cc-8cec-c93c29903f5c",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b3788f5b-36b6-4da9-9af6-6cb3ea8cb81d",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1252",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d2e5c879-9911-42ce-91fa-8df7c4b2be37",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "Filter1",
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
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "班组派工单派工单详情",
          "fields" : [ {
            "type" : "Form",
            "id" : "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
            "fieldName" : "dispatchOrderId_dispatchOrderId_batchNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
            "fieldName" : "dispatchOrderId_dispatchOrderId_jobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
            "fieldName" : "dispatchOrderId_dispatchOrderId_partsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
            "fieldName" : "dispatchOrderId_dispatchOrderId_componentDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
            "fieldName" : "dispatchOrderId_dispatchOrderId_processName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d51e185c-c207-4256-b0c0-48a9cc4f724d",
            "fieldName" : "dispatchOrderId_dispatchOrderId_processContent",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ad5042b2-7b85-49bd-811a-71c47def5b34",
            "fieldName" : "dispatchOrderId_dispatchOrderId_processSerialNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "97f6a857-637c-4a4e-92c5-fb221192a0ed",
            "fieldName" : "reportStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "生产状态"
            }
          }, {
            "type" : "Form",
            "id" : "4415e37b-a8d7-4ace-9407-24cf1e865d32",
            "fieldName" : "wasteQty",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "574f1226-04e5-4a2f-b347-0f690c2e2de2",
            "fieldName" : "materialSpecification_materialSpecification_MomSpecification",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "材质规格"
            }
          }, {
            "type" : "Form",
            "id" : "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
            "fieldName" : "repairQuantity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f62853e9-7474-48bd-a897-be3798a3c5a0",
            "fieldName" : "planEndDate",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "计划完成时间"
            }
          }, {
            "type" : "Form",
            "id" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
            "fieldName" : "dispatchOrderId_dispatchOrderId_projectName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "7295982e-3b9c-40e4-9813-22ce45f47308",
            "fieldName" : "dispatchNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "计划数量"
            }
          }, {
            "type" : "Form",
            "id" : "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
            "fieldName" : "planDate",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "计划开始时间"
            }
          }, {
            "type" : "Form",
            "id" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
            "fieldName" : "teamId_teamId_MomTeamName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "5b3a62dd-e616-4cea-acf0-059e73a9d736",
            "fieldName" : "reportQty",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Filter1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "root-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : false,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Filter1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-section",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
              },
              "size" : null,
              "fill" : false,
              "expanded" : true,
              "showHeader" : false,
              "contents" : [ {
                "id" : "query-scheme-1",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "695eb319-e94d-485d-8d0a-096633d904c7",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "695eb319-e94d-485d-8d0a-096633d904c7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "cedc8403-9759-49a9-b025-0feb821851ea",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "cedc8403-9759-49a9-b025-0feb821851ea",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "14b1c16e-6965-4511-bdc1-06c01bde1be3",
                  "labelCode" : "dispatchOrderId.dispatchOrderId",
                  "code" : "dispatchOrderId",
                  "name" : "派工单ID",
                  "control" : {
                    "id" : "14b1c16e-6965-4511-bdc1-06c01bde1be3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_batchNo",
                  "code" : "batchNo",
                  "name" : "批次号",
                  "control" : {
                    "id" : "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_projectName",
                  "code" : "projectName",
                  "name" : "项目名称",
                  "control" : {
                    "id" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_partsDrawingName",
                  "code" : "partsDrawingName",
                  "name" : "部件名称",
                  "control" : {
                    "id" : "c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
                  "code" : "componentDrawingNumber",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cc8dbf10-ef90-40d8-8cbd-45f78b370a10",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_componentDrawingName",
                  "code" : "componentDrawingName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "cc8dbf10-ef90-40d8-8cbd-45f78b370a10",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d51e185c-c207-4256-b0c0-48a9cc4f724d",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_processContent",
                  "code" : "processContent",
                  "name" : "工序内容",
                  "control" : {
                    "id" : "d51e185c-c207-4256-b0c0-48a9cc4f724d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "65e3106e-68fd-4405-953f-b23adf5410b6",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "control" : {
                    "id" : "65e3106e-68fd-4405-953f-b23adf5410b6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ad5042b2-7b85-49bd-811a-71c47def5b34",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_processSerialNumber",
                  "code" : "processSerialNumber",
                  "name" : "工序序号",
                  "control" : {
                    "id" : "ad5042b2-7b85-49bd-811a-71c47def5b34",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8f9471a6-4f31-464e-b6a9-464e55a3419f",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_singleManHour",
                  "code" : "singleManHour",
                  "name" : "单件工时",
                  "control" : {
                    "id" : "8f9471a6-4f31-464e-b6a9-464e55a3419f",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 4,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "54d56adc-3fc4-400d-b2b9-d84db4c00153",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_quasiManHour",
                  "code" : "quasiManHour",
                  "name" : "准结工时",
                  "control" : {
                    "id" : "54d56adc-3fc4-400d-b2b9-d84db4c00153",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 4,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "8aa83add-e053-42dd-9995-06d3c2e03976",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_baseTotalManHour",
                  "code" : "baseTotalManHour",
                  "name" : "合计工时",
                  "control" : {
                    "id" : "8aa83add-e053-42dd-9995-06d3c2e03976",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 4,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "383ee815-d580-420a-a4f2-92b38e918d6b",
                  "labelCode" : "dispatchWorkerId.dispatchWorkerId",
                  "code" : "dispatchWorkerId",
                  "name" : "派工人ID",
                  "control" : {
                    "id" : "383ee815-d580-420a-a4f2-92b38e918d6b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7ac4144c-6413-46f4-8f41-c90d6768f2bb",
                  "labelCode" : "dispatchWorkerId.dispatchWorkerId_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "7ac4144c-6413-46f4-8f41-c90d6768f2bb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8da84de1-396c-46b3-ac45-7c504cc8740c",
                  "labelCode" : "dispatchWorkerId.dispatchWorkerId_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "8da84de1-396c-46b3-ac45-7c504cc8740c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "25b84641-1303-4ff3-ba98-6f73a230ccb6",
                  "labelCode" : "reporterId.reporterId",
                  "code" : "reporterId",
                  "name" : "报工人ID",
                  "control" : {
                    "id" : "25b84641-1303-4ff3-ba98-6f73a230ccb6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "edfaa3a3-ceca-4b32-874a-2f76313e9760",
                  "labelCode" : "reporterId.reporterId_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "edfaa3a3-ceca-4b32-874a-2f76313e9760",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "556e1c42-9b6a-4d6d-97d7-7a294bc34484",
                  "labelCode" : "reporterId.reporterId_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "556e1c42-9b6a-4d6d-97d7-7a294bc34484",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "97f6a857-637c-4a4e-92c5-fb221192a0ed",
                  "labelCode" : "reportStatus",
                  "code" : "reportStatus",
                  "name" : "报工状态(0:未报工,1:已报工,2:已完工,11:暂停)",
                  "control" : {
                    "id" : "97f6a857-637c-4a4e-92c5-fb221192a0ed",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未报工",
                      "value" : "WBG"
                    }, {
                      "name" : "已报工",
                      "value" : "YBG"
                    }, {
                      "name" : "已完工",
                      "value" : "YWG"
                    }, {
                      "name" : "已暂停",
                      "value" : "YZT"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "f068df98-80fa-43b8-a004-d66475fd10a2",
                  "labelCode" : "dispatchType",
                  "code" : "dispatchType",
                  "name" : "派工单生产类型(1手动派工（工艺工序）,2:排料(备料工序)，3:外协，4：外委,5:焊接)",
                  "control" : {
                    "id" : "f068df98-80fa-43b8-a004-d66475fd10a2",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "手动派工",
                      "value" : "SDPG"
                    }, {
                      "name" : "外协",
                      "value" : "WX"
                    }, {
                      "name" : "外委",
                      "value" : "WW"
                    }, {
                      "name" : "焊接",
                      "value" : "HJ"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "a23ff5b1-28fa-4b0b-80a5-aed0c497e053",
                  "labelCode" : "dispatchDate",
                  "code" : "dispatchDate",
                  "name" : "派工时间",
                  "control" : {
                    "id" : "a23ff5b1-28fa-4b0b-80a5-aed0c497e053",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "dispatchDate",
                    "endFieldCode" : "dispatchDate",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "29e5d6da-b669-49b4-8267-a98fc34a0614",
                  "labelCode" : "reportDate",
                  "code" : "reportDate",
                  "name" : "报工时间",
                  "control" : {
                    "id" : "29e5d6da-b669-49b4-8267-a98fc34a0614",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "reportDate",
                    "endFieldCode" : "reportDate",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "4415e37b-a8d7-4ace-9407-24cf1e865d32",
                  "labelCode" : "wasteQty",
                  "code" : "wasteQty",
                  "name" : "报废数量",
                  "control" : {
                    "id" : "4415e37b-a8d7-4ace-9407-24cf1e865d32",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "40c10c63-9c40-4615-be2a-d8963cd42664",
                  "labelCode" : "processRemark",
                  "code" : "processRemark",
                  "name" : "工序备注",
                  "control" : {
                    "id" : "40c10c63-9c40-4615-be2a-d8963cd42664",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
                  "labelCode" : "planDate",
                  "code" : "planDate",
                  "name" : "计划日期",
                  "control" : {
                    "id" : "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "planDate",
                    "endFieldCode" : "planDate",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "2e965305-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "2e965305-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2e965305-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "2e965305-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "2e965305-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "2e965305-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2e965305-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "2e965305-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "a02911f1-37a8-42ae-9d64-3a9cc1ea51ad",
                  "labelCode" : "hasDeleted",
                  "code" : "hasDeleted",
                  "name" : "是否已删除",
                  "control" : {
                    "id" : "a02911f1-37a8-42ae-9d64-3a9cc1ea51ad",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "2",
                    "enumValues" : [ {
                      "value" : true,
                      "name" : "true"
                    }, {
                      "value" : false,
                      "name" : "false"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "716a7724-73d8-4219-bc6f-6a7146fe836a",
                  "labelCode" : "MomWorkshopld",
                  "code" : "MomWorkshopld",
                  "name" : "工厂",
                  "control" : {
                    "id" : "716a7724-73d8-4219-bc6f-6a7146fe836a",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "dispatchOrderDetail.momWorkshopld",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : false,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "mapFields" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "7295982e-3b9c-40e4-9813-22ce45f47308",
                  "labelCode" : "dispatchNumber",
                  "code" : "dispatchNumber",
                  "name" : "派工数量(班计划数量)",
                  "control" : {
                    "id" : "7295982e-3b9c-40e4-9813-22ce45f47308",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "8d83393f-e2af-4a5a-a759-a9ff98109a1b",
                  "labelCode" : "materialSpecification.materialSpecification",
                  "code" : "materialSpecification",
                  "name" : "物料规格(来源于物料基础数据表)",
                  "control" : {
                    "id" : "8d83393f-e2af-4a5a-a759-a9ff98109a1b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "574f1226-04e5-4a2f-b347-0f690c2e2de2",
                  "labelCode" : "materialSpecification.materialSpecification_MomSpecification",
                  "code" : "MomSpecification",
                  "name" : "规格",
                  "control" : {
                    "id" : "574f1226-04e5-4a2f-b347-0f690c2e2de2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
                  "labelCode" : "RepairQuantity",
                  "code" : "RepairQuantity",
                  "name" : "返修数量",
                  "control" : {
                    "id" : "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "9e98aee2-c248-4cb2-a550-06a3f876b96e",
                  "labelCode" : "teamId.teamId",
                  "code" : "teamId",
                  "name" : "班组",
                  "control" : {
                    "id" : "9e98aee2-c248-4cb2-a550-06a3f876b96e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                  "labelCode" : "teamId.teamId_MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "012e4902-252b-4b36-b273-b2958b514906",
                    "uri" : "dispatchOrderDetail.teamId_teamId_MomTeamName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momTeamName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ ],
                    "mapFields" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "6df9a5ec-0006-48a5-b1dc-a1c90d2149ca",
                  "labelCode" : "teamId.teamId_MomTeamCode",
                  "code" : "MomTeamCode",
                  "name" : "班组编码",
                  "control" : {
                    "id" : "6df9a5ec-0006-48a5-b1dc-a1c90d2149ca",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f62853e9-7474-48bd-a897-be3798a3c5a0",
                  "labelCode" : "planEndDate",
                  "code" : "planEndDate",
                  "name" : "计划结束时间",
                  "control" : {
                    "id" : "f62853e9-7474-48bd-a897-be3798a3c5a0",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "planEndDate",
                    "endFieldCode" : "planEndDate",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "716a7724-73d8-4219-bc6f-6a7146fe836a",
                  "labelCode" : "MomWorkshopld",
                  "code" : "MomWorkshopld",
                  "name" : "工厂",
                  "control" : {
                    "id" : "716a7724-73d8-4219-bc6f-6a7146fe836a",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "dispatchOrderDetail.momWorkshopld",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : false,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "mapFields" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                  "labelCode" : "teamId.teamId_MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "012e4902-252b-4b36-b273-b2958b514906",
                    "uri" : "dispatchOrderDetail.teamId_teamId_MomTeamName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momTeamName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ ],
                    "mapFields" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_projectName",
                  "code" : "projectName",
                  "name" : "项目名称",
                  "control" : {
                    "id" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
                  "code" : "componentDrawingNumber",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                  "labelCode" : "dispatchOrderId.dispatchOrderId_processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "HqyReportWork",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "Filter1",
                "isControlInline" : true,
                "visible" : true,
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
              "visible" : true,
              "mainTitle" : "主标题",
              "subTitle" : "",
              "headerClass" : "",
              "titleClass" : "",
              "extendedHeaderAreaClass" : "",
              "toolbarClass" : "",
              "extendedAreaClass" : "",
              "contentTemplateClass" : "",
              "enableMaximize" : false,
              "enableAccordion" : true,
              "accordionMode" : "default",
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "isScrollSpyItem" : false,
              "toolbar" : {
                "type" : "SectionToolbar",
                "position" : "inHead",
                "contents" : [ ]
              }
            }, {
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'班组派工单'}}</h4>"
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
                    "id" : "button-add",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : ""
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
                    "text" : "报工",
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog1",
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
                "draggable" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
              }, {
                "id" : "modalcontainer_6964",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "HqyReportWindow-cjw8-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "HqyReportWindow-cjw8-component-HqyReportWindow-root-component"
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
          "id" : "data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-managelist"
            },
            "size" : null,
            "mainTitle" : "",
            "subTitle" : "",
            "headerClass" : "",
            "titleClass" : "",
            "extendedHeaderAreaClass" : "",
            "toolbarClass" : "",
            "extendedAreaClass" : "",
            "contentTemplateClass" : "",
            "fill" : true,
            "expanded" : true,
            "enableMaximize" : true,
            "enableAccordion" : true,
            "accordionMode" : "default",
            "showHeader" : false,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "dataGrid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dispatchOrderDetails",
              "fields" : [ {
                "id" : "reportStatus_97f6a857_r1hb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生产状态",
                "captionTemplate" : null,
                "dataField" : "reportStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "reportStatus",
                  "field" : "97f6a857-637c-4a4e-92c5-fb221192a0ed",
                  "fullPath" : "reportStatus"
                },
                "enumData" : [ {
                  "name" : "未报工",
                  "value" : "WBG"
                }, {
                  "name" : "已报工",
                  "value" : "YBG"
                }, {
                  "name" : "已完工",
                  "value" : "YWG"
                }, {
                  "name" : "已暂停",
                  "value" : "YZT"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "captionTipStyler" : ""
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_projectName_ac8cf42c_fab3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "项目名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_projectName",
                  "field" : "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_projectName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "dispatchOrderId.dispatchOrderId_projectName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value;\r\n}",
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
                "id" : "dispatchOrderId_dispatchOrderId_jobNumber_b210b48a_3g3d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_jobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_jobNumber",
                  "field" : "b210b48a-8393-41ef-aba3-c58c122c2abc",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_jobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_partsDrawingNumber_e53da0be_8m9w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_partsDrawingNumber",
                  "field" : "e53da0be-2fe1-4801-812f-7b82d5e396b6",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_partsDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_componentDrawingNumber_14440eb6_fl3h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_componentDrawingNumber",
                  "field" : "14440eb6-764a-43c9-a88e-f18f627e3d95",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_componentDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_batchNo_3e4f7b56_wi2d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "批次号",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_batchNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_batchNo",
                  "field" : "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_batchNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "materialSpecification_materialSpecification_MomSpecification_574f1226_8c3u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质规格",
                "captionTemplate" : null,
                "dataField" : "materialSpecification.materialSpecification_MomSpecification",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "materialSpecification_materialSpecification_MomSpecification",
                  "field" : "574f1226-04e5-4a2f-b347-0f690c2e2de2",
                  "fullPath" : "materialSpecification.materialSpecification_MomSpecification"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_processSerialNumber_ad5042b2_eqhd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序序号",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_processSerialNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_processSerialNumber",
                  "field" : "ad5042b2-7b85-49bd-811a-71c47def5b34",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_processSerialNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_processName_25ae6020_fsoa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_processName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_processName",
                  "field" : "25ae6020-5fa3-4784-add0-f30b90f72fb2",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_processName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchOrderId_dispatchOrderId_processContent_d51e185c_ki88",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序内容",
                "captionTemplate" : null,
                "dataField" : "dispatchOrderId.dispatchOrderId_processContent",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchOrderId_dispatchOrderId_processContent",
                  "field" : "d51e185c-c207-4256-b0c0-48a9cc4f724d",
                  "fullPath" : "dispatchOrderId.dispatchOrderId_processContent"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
              }, {
                "id" : "dispatchNumber_7295982e_mck6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "计划数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "dispatchNumber",
                  "field" : "7295982e-3b9c-40e4-9813-22ce45f47308",
                  "fullPath" : "dispatchNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "dispatchNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                  "type" : "number",
                  "precision" : 0,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "wasteQty_4415e37b_8l9o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "报废数量",
                "captionTemplate" : null,
                "dataField" : "wasteQty",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "wasteQty",
                  "field" : "4415e37b-a8d7-4ace-9407-24cf1e865d32",
                  "fullPath" : "wasteQty"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "number",
                  "precision" : 0,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
                "captionTipStyler" : ""
              }, {
                "id" : "repairQuantity_ed66083e_xgii",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "返修数量",
                "captionTemplate" : null,
                "dataField" : "repairQuantity",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "repairQuantity",
                  "field" : "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
                  "fullPath" : "RepairQuantity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "number",
                  "precision" : 0,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
                "captionTipStyler" : ""
              }, {
                "id" : "planDate_4fd0d549_u6vq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "计划开始时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "planDate",
                  "field" : "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
                  "fullPath" : "planDate"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "planDate",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
                "localizationType" : "DateTime"
              }, {
                "id" : "planEndDate_f62853e9_mjed",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "计划完成时间",
                "captionTemplate" : null,
                "dataField" : "planEndDate",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "planEndDate",
                  "field" : "f62853e9-7474-48bd-a897-be3798a3c5a0",
                  "fullPath" : "planEndDate"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "teamId_teamId_MomTeamName_6ca7ee15_npm3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "teamId_teamId_MomTeamName",
                  "field" : "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
                  "fullPath" : "teamId.teamId_MomTeamName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "teamId.teamId_MomTeamName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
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
                "id" : "reportQty_5b3a62dd_995h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "报工数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "reportQty",
                  "field" : "5b3a62dd-e616-4cea-acf0-059e73a9d736",
                  "fullPath" : "reportQty"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "reportQty",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : true,
                "tipContent" : "(value, rowData, column) => {\r\n    return value ;\r\n}",
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : false,
              "selectable" : null,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : "",
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : true,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "footerHeight" : 29,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "rowClick" : null,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 36,
              "maxHeight" : 300,
              "rowHeight" : 30,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "allways",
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
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "draggable" : false
            } ],
            "visible" : true,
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
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "handler" : "Load"
          }, {
            "host" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "handler" : "Search"
          }, {
            "host" : "77556491-41c0-4356-8ccf-25e39817060e",
            "handler" : "Add"
          }, {
            "host" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "handler" : "View"
          }, {
            "host" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "handler" : "Edit"
          }, {
            "host" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "handler" : "RemoveRows"
          }, {
            "host" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "handler" : "ChangePage"
          }, {
            "host" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "handler" : "Remove"
          }, {
            "host" : "d2e5c879-9911-42ce-91fa-8df7c4b2be37",
            "handler" : "refresh"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "2cd6fe4b-6cbe-4163-a48b-0d81ca942817",
            "handler" : "openDialog"
          }, {
            "host" : "b3788f5b-36b6-4da9-9af6-6cb3ea8cb81d",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "3dd50166-69e7-49cc-8cec-c93c29903f5c",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "HqyReportWork_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "31842ffd-0751-4582-8505-7b132655a51c",
            "handler" : "toolBarItemClick"
          } ],
          "code" : "HqyReportWork_frm_Controller",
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
            "code" : "loadData",
            "name" : "加载数据",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "HqyReportWindow-cjw8-component",
          "subscribeOn" : "windowsClick",
          "targetComponent" : "HqyReportWork",
          "invoke" : "loadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "e4f05910-c147-4e1c-b70e-09f555e556c4",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-1",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onQuery",
                "name" : "查询事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "label" : "LoadCommands",
                "name" : "数据加载相关命令"
              }
            } ]
          }
        }, {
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
                "id" : "2cd6fe4b-6cbe-4163-a48b-0d81ca942817",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"报工弹窗\",\"width\":\"1000\",\"height\":\"700\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6964"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"selectId\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"rootviewmodelinitData_11\",\"detailsid\":\"{DATA~/#{data-grid-component}/id}\",\"dispatchNumber\":\"{DATA~/#{data-grid-component}/dispatchNumber}\",\"reportQty\":\"{DATA~/#{data-grid-component}/reportQty}\"}"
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
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "label" : "LoadCommands",
                "name" : "数据加载相关命令"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            }, {
              "event" : {
                "label" : "scrollYLoad",
                "name" : "滚动加载事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "HqyReportWindow-cjw8-component",
          "uri" : "dfa79f77-0c78-4dad-9ff9-ebb17d51b299",
          "name" : "班组派工单报工弹窗",
          "code" : "HqyReportWindow",
          "fileName" : "HqyReportWindow.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "declarations" : {
            "events" : [ {
              "code" : "windowsClick",
              "name" : "点击事件",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-8ukh",
              "params" : [ ],
              "type" : "controlEvent"
            }, {
              "code" : "testClick",
              "name" : "test点击",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-n4v2",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ {
              "code" : "loaddata",
              "name" : "加载数据",
              "command" : "Load1",
              "path" : "root-viewmodel.Load1",
              "componentId" : "root-component"
            } ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_6964",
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
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}