{
  "Header" : {
    "Code" : "DGMOMGLHQYWTQDFKList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "问题清单反馈",
    "FileName" : "DGMOMGLHQYWTQDFKList.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "9ad8c498-ee88-4e77-8cad-c47f03bc5e7e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b53ad318-8661-4cde-a690-09ec83cd9e9c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "DGMOMGLHQYWTQDFKList.frm",
      "Name" : "DGMOMGLHQYWTQDFKList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "9ad8c498-ee88-4e77-8cad-c47f03bc5e7e",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYWTQDFKList",
        "code" : "DGMOMGLHQYWTQDFKList",
        "name" : "问题清单反馈",
        "caption" : "问题清单反馈",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-07-15T01:47:27.206Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-card-template",
        "templateId" : "list-with-sidebar-template",
        "schemas" : [ {
          "eapiId" : "ecbb28f3-e883-4596-9961-0096a36af5e7",
          "eapiCode" : "DGMOMGLHQYWTQDFKList_frm",
          "eapiName" : "问题清单反馈_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "问题清单反馈_frm",
          "id" : "f9925fde-b85a-4d69-b8f0-9c125c1b682c",
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "DGMOMGLHQYWTQDFKList_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "问题清单反馈表",
            "id" : "e940b1bf-10e2-46db-9f27-a7b6dbf441fd",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : true,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "主键",
                "id" : "627c5940-34e3-408b-9bfb-a628bd299985",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "code" : "ID",
                "originalId" : "627c5940-34e3-408b-9bfb-a628bd299985",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "版本",
                "id" : "b911d97e-5ad5-4124-9a3c-bbc73c052a7d",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "code" : "Version",
                "originalId" : "b911d97e-5ad5-4124-9a3c-bbc73c052a7d",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "ecc76b8b-d3d9-4290-803a-187cd8f71e50",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoEcc7",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "创建人",
                    "id" : "ecc76b8b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "创建时间",
                    "id" : "ecc76b8b-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "最后修改人",
                    "id" : "ecc76b8b-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "最后修改时间",
                    "id" : "ecc76b8b-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建人ID",
                    "id" : "ecc76b8b-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "label" : "createdById",
                    "code" : "CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "bindingField" : "momCreateEdit_CreatedById"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改人ID",
                    "id" : "ecc76b8b-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "label" : "lastChangedById",
                    "code" : "LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "ecc76b8b-d3d9-4290-803a-187cd8f71e50",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "e8a4da0a-10b5-483b-9aee-f8e272bdfd91",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "originalId" : "e8a4da0a-10b5-483b-9aee-f8e272bdfd91",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "问题清单号",
                "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomProblemNumber",
                "code" : "MomProblemNumber",
                "originalId" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                "label" : "momProblemNumber",
                "bindingField" : "momProblemNumber",
                "bindingPath" : "momProblemNumber"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "部件图号",
                "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber",
                "code" : "MomPartNumber",
                "originalId" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                "label" : "momPartNumber",
                "bindingField" : "momPartNumber",
                "bindingPath" : "momPartNumber"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "问题",
                "id" : "76eb9b6d-9210-4cbf-9d5b-1d86bcfd3244",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomQuestion",
                "code" : "MomQuestion",
                "originalId" : "76eb9b6d-9210-4cbf-9d5b-1d86bcfd3244",
                "label" : "momQuestion",
                "bindingField" : "momQuestion",
                "bindingPath" : "momQuestion"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "问题描述",
                "id" : "b1ff3411-440c-4467-a93b-8258480a428a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 1000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDescription",
                "code" : "MomDescription",
                "originalId" : "b1ff3411-440c-4467-a93b-8258480a428a",
                "label" : "momDescription",
                "bindingField" : "momDescription",
                "bindingPath" : "momDescription"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "建议处理方式",
                "id" : "130a651f-771e-412d-b010-3cf4dc3bb3fa",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "SuggestedHandMethod",
                "code" : "SuggestedHandMethod",
                "originalId" : "130a651f-771e-412d-b010-3cf4dc3bb3fa",
                "label" : "suggestedHandMethod",
                "bindingField" : "suggestedHandMethod",
                "bindingPath" : "suggestedHandMethod"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "提出车间ID",
                "id" : "fa49d8c0-2198-4b76-88f0-1aa812ae538e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ProposeWorkshopId",
                "code" : "ProposeWorkshopId",
                "originalId" : "fa49d8c0-2198-4b76-88f0-1aa812ae538e",
                "label" : "proposeWorkshopId",
                "bindingField" : "proposeWorkshopId",
                "bindingPath" : "proposeWorkshopId"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "提出车间",
                "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ProposeWorkshop",
                "code" : "ProposeWorkshop",
                "originalId" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                "label" : "proposeWorkshop",
                "bindingField" : "proposeWorkshop",
                "bindingPath" : "proposeWorkshop"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserId\\\")\",\"sexpr\":\"\"}",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "提出人Id",
                "id" : "a9d3221d-485e-4df5-ba24-613fb5d1cdf1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ProposerId",
                "code" : "ProposerId",
                "originalId" : "a9d3221d-485e-4df5-ba24-613fb5d1cdf1",
                "label" : "proposerId",
                "bindingField" : "proposerId",
                "bindingPath" : "proposerId"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserName\\\")\",\"sexpr\":\"\"}",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "提出人",
                "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Proposer",
                "code" : "Proposer",
                "originalId" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                "label" : "proposer",
                "bindingField" : "proposer",
                "bindingPath" : "proposer"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "提出时间",
                "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "ProposeTime",
                "code" : "ProposeTime",
                "originalId" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                "label" : "proposeTime",
                "bindingField" : "proposeTime",
                "bindingPath" : "proposeTime"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "处理状态",
                "id" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "未处理",
                    "value" : "0"
                  }, {
                    "name" : "处理未解决",
                    "value" : "1"
                  }, {
                    "name" : "处理已解决",
                    "value" : "2"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "ProcessingStatus",
                "code" : "ProcessingStatus",
                "originalId" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                "label" : "processingStatus",
                "bindingField" : "processingStatus",
                "bindingPath" : "processingStatus"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "同步状态",
                "id" : "54a02a61-6151-4808-9a70-4db7eb2f90df",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "未同步",
                    "value" : "0"
                  }, {
                    "name" : "已同步",
                    "value" : "1"
                  }, {
                    "name" : "已撤回",
                    "value" : "2"
                  }, {
                    "name" : "同步失败",
                    "value" : "3"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "SynStatus",
                "code" : "SynStatus",
                "originalId" : "54a02a61-6151-4808-9a70-4db7eb2f90df",
                "label" : "synStatus",
                "bindingField" : "synStatus",
                "bindingPath" : "synStatus"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "设计人员",
                "id" : "5c3a7abb-7d7e-4bf2-9e12-9efd5573ba34",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Designers",
                "code" : "Designers",
                "originalId" : "5c3a7abb-7d7e-4bf2-9e12-9efd5573ba34",
                "label" : "designers",
                "bindingField" : "designers",
                "bindingPath" : "designers"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "设计日期",
                "id" : "da539a2d-42c3-41d2-9dbc-08c6dfb7251d",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "DesignDate",
                "code" : "DesignDate",
                "originalId" : "da539a2d-42c3-41d2-9dbc-08c6dfb7251d",
                "label" : "designDate",
                "bindingField" : "designDate",
                "bindingPath" : "designDate"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "处理时间",
                "id" : "170fbc77-016a-43b6-abef-0133066ec95a",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "ProcessingTime",
                "code" : "ProcessingTime",
                "originalId" : "170fbc77-016a-43b6-abef-0133066ec95a",
                "label" : "processingTime",
                "bindingField" : "processingTime",
                "bindingPath" : "processingTime"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "处理意见",
                "id" : "d8ebc745-6f5c-42ec-b127-9824f92b10cd",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "name" : "处理未解决",
                    "value" : "0"
                  }, {
                    "name" : "处理已解决",
                    "value" : "1"
                  }, {
                    "name" : " ",
                    "value" : "2"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "HandlingSuggestions",
                "code" : "HandlingSuggestions",
                "originalId" : "d8ebc745-6f5c-42ec-b127-9824f92b10cd",
                "label" : "handlingSuggestions",
                "bindingField" : "handlingSuggestions",
                "bindingPath" : "handlingSuggestions"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "处理备注",
                "id" : "de7fa815-da70-406d-886a-72a2380acd12",
                "type" : {
                  "$type" : "StringType",
                  "length" : 1000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "HandlingNotes",
                "code" : "HandlingNotes",
                "originalId" : "de7fa815-da70-406d-886a-72a2380acd12",
                "label" : "handlingNotes",
                "bindingField" : "handlingNotes",
                "bindingPath" : "handlingNotes"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "同步失败原因",
                "id" : "be1dba6e-24d2-44c8-b9b0-0881b2a68ed4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 500,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "FailureReason",
                "code" : "FailureReason",
                "originalId" : "be1dba6e-24d2-44c8-b9b0-0881b2a68ed4",
                "label" : "failureReason",
                "bindingField" : "failureReason",
                "bindingPath" : "failureReason"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "处理结果",
                "id" : "a45e27f0-2bcc-43ab-a022-caf2ee0b6fc6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ProcessingResults",
                "code" : "ProcessingResults",
                "originalId" : "a45e27f0-2bcc-43ab-a022-caf2ee0b6fc6",
                "label" : "processingResults",
                "bindingField" : "processingResults",
                "bindingPath" : "processingResults"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "更改单号",
                "id" : "9ebfe09e-ea49-4d43-a6a4-205361b19b20",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ChangeOrderNumber",
                "code" : "ChangeOrderNumber",
                "originalId" : "9ebfe09e-ea49-4d43-a6a4-205361b19b20",
                "label" : "changeOrderNumber",
                "bindingField" : "changeOrderNumber",
                "bindingPath" : "changeOrderNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "部件名称",
                "id" : "f25e4959-c469-448d-8e79-6d538f07b950",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PartName",
                "originalId" : "f25e4959-c469-448d-8e79-6d538f07b950",
                "label" : "partName",
                "code" : "PartName",
                "bindingPath" : "partName",
                "bindingField" : "partName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "责任部门",
                "id" : "665c75cb-cabb-4c38-864e-29a36956cef9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Department",
                "originalId" : "665c75cb-cabb-4c38-864e-29a36956cef9",
                "label" : "department",
                "code" : "Department",
                "bindingPath" : "department",
                "bindingField" : "department"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "责任人",
                "id" : "4f9d00bd-22dd-40f5-9a73-f7fd411abca1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PersonResponsible",
                "originalId" : "4f9d00bd-22dd-40f5-9a73-f7fd411abca1",
                "label" : "personResponsible",
                "code" : "PersonResponsible",
                "bindingPath" : "personResponsible",
                "bindingField" : "personResponsible"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLSYMWTQDFK",
              "displayName" : "问题清单反馈表"
            },
            "code" : "DGMOMGLSYMWTQDFK",
            "label" : "dgmomglsymwtqdfks"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYWTQDFKList_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYWTQDFKList_state_machine",
          "name" : "问题清单反馈_frm",
          "uri" : "30ecf280-bd56-485c-b570-f072a4d5347a",
          "code" : "DGMOMGLHQYWTQDFKList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "问题清单反馈表",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYWTQDFKList_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "18586d00-c490-4d34-b1f7-18cb98327100",
            "code" : "LoadList1",
            "name" : "加载列表数据",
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
            "handlerName" : "LoadList",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "919594d1-2755-43c2-8fa3-fb588f84ebf5",
            "code" : "OpenSidebarAndAdd1",
            "name" : "通过侧边栏新增数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "OpenSidebarAndAdd",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "cb66d018-8489-46f2-8175-51efcc74b5f5",
            "code" : "OpenSidebarAndEdit1",
            "name" : "通过侧边栏编辑数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "OpenSidebarAndEdit",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1c906619-3a24-491e-9aac-831ab76a76ac",
            "code" : "OpenSidebarAndView1",
            "name" : "通过侧边栏查看数据",
            "params" : [ ],
            "handlerName" : "OpenSidebarAndView",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "241844e1-22d9-4409-95ad-5e9d2d96866f",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "currentId",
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
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "5db076fd-52df-41be-b5b0-b7a87efe51d2",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitState",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "80ab18d8-0c63-417c-af0a-c63446bd3316",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitState",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3ab6b1b4-ea88-4dc2-8bb6-b431b25f0f07",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitState",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7c87ee03-b4c6-45a8-872b-9f5cbf2dbb5f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitState",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "取消后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7a402aac-571c-4c28-a07c-7af52beabc1e",
            "code" : "AddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77c1ce7f-287c-4f42-b459-568b7a462f8c",
            "code" : "RemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d41a00a0-c401-44f9-90a8-dc2f4b4b8d45",
            "code" : "CheckBeforeClosingSidebar1",
            "name" : "关闭侧边栏前置检查方法",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "CheckBeforeClosingSidebar",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "fd3076ef-3123-4818-ab12-ea43e16b2de5",
            "code" : "CloseSidebar1",
            "name" : "关闭侧边栏（侧边栏）",
            "params" : [ ],
            "handlerName" : "CloseSidebar",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "cd07e161-8e92-46d2-8864-db9f6058297d",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
            "isInvalid" : false
          }, {
            "id" : "ae58f5ac-6ad9-46b5-b323-f4da74ee2e75",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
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
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "fa1d5ae0-5a23-4a36-824c-8bd86a4e3fae",
            "code" : "toolBarItemClick",
            "name" : "同步点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "fb689ac3-0428-4518-b170-f8f523478fa0",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "bff3026d-8100-4a6c-b993-2338121d08c7",
            "code" : "toolBarItemClick3",
            "name" : "撤回点击事件3",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "fb689ac3-0428-4518-b170-f8f523478fa0",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "a090f61b-38d7-42d9-b977-9b92ee1ad422",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "问题清单反馈表",
          "fields" : [ {
            "type" : "Form",
            "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
            "fieldName" : "momProblemNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
            "fieldName" : "momPartNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "76eb9b6d-9210-4cbf-9d5b-1d86bcfd3244",
            "fieldName" : "momQuestion",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b1ff3411-440c-4467-a93b-8258480a428a",
            "fieldName" : "momDescription",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "130a651f-771e-412d-b010-3cf4dc3bb3fa",
            "fieldName" : "suggestedHandMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
            "fieldName" : "proposeWorkshop",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
            "fieldName" : "proposer",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
            "fieldName" : "proposeTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
            "fieldName" : "processingStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "54a02a61-6151-4808-9a70-4db7eb2f90df",
            "fieldName" : "synStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "同步状态"
            }
          }, {
            "type" : "Form",
            "id" : "5c3a7abb-7d7e-4bf2-9e12-9efd5573ba34",
            "fieldName" : "designers",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "da539a2d-42c3-41d2-9dbc-08c6dfb7251d",
            "fieldName" : "designDate",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "170fbc77-016a-43b6-abef-0133066ec95a",
            "fieldName" : "processingTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d8ebc745-6f5c-42ec-b127-9824f92b10cd",
            "fieldName" : "handlingSuggestions",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "name" : "处理未解决",
                  "value" : " 0"
                }, {
                  "name" : "处理已解决",
                  "value" : "1"
                }, {
                  "value" : "2",
                  "name" : " "
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "de7fa815-da70-406d-886a-72a2380acd12",
            "fieldName" : "handlingNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "be1dba6e-24d2-44c8-b9b0-0881b2a68ed4",
            "fieldName" : "failureReason",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a45e27f0-2bcc-43ab-a022-caf2ee0b6fc6",
            "fieldName" : "processingResults",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9ebfe09e-ea49-4d43-a6a4-205361b19b20",
            "fieldName" : "changeOrderNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f25e4959-c469-448d-8e79-6d538f07b950",
            "fieldName" : "partName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "665c75cb-cabb-4c38-864e-29a36956cef9",
            "fieldName" : "department",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "4f9d00bd-22dd-40f5-9a73-f7fd411abca1",
            "fieldName" : "personResponsible",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "26755aa7-706a-4e0e-bc05-ad7aefe1417f",
            "code" : "LoadCard1",
            "name" : "加载卡片数据",
            "params" : [ {
              "name" : "currentId",
              "shownName" : "数据标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "LoadCard",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a305a0af-feaa-41e1-ac96-6fe00790f06f",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadList1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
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
        }, {
          "id" : "detail-form-component-viewmodel",
          "code" : "detail-form-component-viewmodel",
          "name" : "问题清单反馈表",
          "fields" : [ {
            "type" : "Form",
            "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
            "fieldName" : "momProblemNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
            "fieldName" : "momPartNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK.momPartNumber",
                  "displayName" : "零件清单帮助问题清单反馈用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "drawing",
                "textField" : "drawing",
                "displayType" : "List",
                "mapFields" : "{'drawing':'momPartNumber','compName':'partName'}",
                "helpId" : "23216e0f-7e6f-447d-839a-4e2cc7b65c56"
              },
              "name" : "部件图号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "76eb9b6d-9210-4cbf-9d5b-1d86bcfd3244",
            "fieldName" : "momQuestion",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b1ff3411-440c-4467-a93b-8258480a428a",
            "fieldName" : "momDescription",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "130a651f-771e-412d-b010-3cf4dc3bb3fa",
            "fieldName" : "suggestedHandMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
            "fieldName" : "proposeWorkshop",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK.proposeWorkshop",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'proposeWorkshopId','momFactoryName':'proposeWorkshop'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "提出车间",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
            "fieldName" : "proposer",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
            "fieldName" : "proposeTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f25e4959-c469-448d-8e79-6d538f07b950",
            "fieldName" : "partName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "LoadList1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelistwithsidebar f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-giip",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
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
              "enableAccordion" : false,
              "accordionMode" : "default",
              "showHeader" : false,
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "contents" : [ {
                "id" : "query-scheme-giip",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                  "labelCode" : "MomProblemNumber",
                  "code" : "MomProblemNumber",
                  "name" : "问题清单号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                  "labelCode" : "MomPartNumber",
                  "code" : "MomPartNumber",
                  "name" : "部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                  "labelCode" : "ProposeWorkshop",
                  "code" : "ProposeWorkshop",
                  "name" : "提出车间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                  "labelCode" : "Proposer",
                  "code" : "Proposer",
                  "name" : "提出人",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                  "labelCode" : "ProposeTime",
                  "code" : "ProposeTime",
                  "name" : "提出时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "ProposeTime",
                    "endFieldCode" : "ProposeTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                  "labelCode" : "ProcessingStatus",
                  "code" : "ProcessingStatus",
                  "name" : "处理状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未处理",
                      "value" : "0"
                    }, {
                      "name" : "处理未解决",
                      "value" : "1"
                    }, {
                      "name" : "处理已解决",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                  "labelCode" : "MomProblemNumber",
                  "code" : "MomProblemNumber",
                  "name" : "问题清单号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                  "labelCode" : "MomPartNumber",
                  "code" : "MomPartNumber",
                  "name" : "部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                  "labelCode" : "ProposeWorkshop",
                  "code" : "ProposeWorkshop",
                  "name" : "提出车间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                  "labelCode" : "Proposer",
                  "code" : "Proposer",
                  "name" : "提出人",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                  "labelCode" : "ProposeTime",
                  "code" : "ProposeTime",
                  "name" : "提出时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "ProposeTime",
                    "endFieldCode" : "ProposeTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                  "labelCode" : "ProcessingStatus",
                  "code" : "ProcessingStatus",
                  "name" : "处理状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未处理",
                      "value" : "0"
                    }, {
                      "name" : "处理未解决",
                      "value" : "1"
                    }, {
                      "name" : "处理已解决",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "DGMOMGLHQYWTQDFKList",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootviewmodelFilter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选",
                "openAdvancedMode" : false,
                "queryAfterValueChange" : false,
                "hideOrgselector" : false
              } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'问题清单反馈'}}</h4>"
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
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
                    "text" : "新增",
                    "visible" : true,
                    "click" : "OpenSidebarAndAdd1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "OpenSidebarAndEdit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-e337",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "同步",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-3o1y",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "撤回",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick3",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "detail-form-sidebar",
              "type" : "Sidebar",
              "size" : null,
              "position" : "right",
              "showHeader" : true,
              "showEntry" : false,
              "maskable" : false,
              "iconCls" : null,
              "width" : null,
              "headerTemplate" : "",
              "headerTemplateClass" : "",
              "headerTitleTemplate" : "",
              "headerTitleTemplateClass" : "",
              "headerContentTemplate" : "",
              "headerContentTemplateClass" : "",
              "toolbar" : {
                "id" : "detail-form-toolbar",
                "type" : "ToolBar",
                "appearance" : {
                  "class" : ""
                },
                "size" : null,
                "items" : [ {
                  "id" : "button-sidebar-add",
                  "type" : "ToolBarItem",
                  "appearance" : null,
                  "disable" : "!viewModel.stateMachine['canAdd']",
                  "text" : "新增",
                  "visible" : true,
                  "click" : "Add1",
                  "items" : [ ],
                  "usageMode" : "button",
                  "modalConfig" : null,
                  "visibleControlledByRules" : true,
                  "disableControlledByRules" : true
                }, {
                  "id" : "button-sidebar-edit",
                  "type" : "ToolBarItem",
                  "appearance" : null,
                  "disable" : "!viewModel.stateMachine['canEdit']",
                  "text" : "编辑",
                  "visible" : true,
                  "click" : "Edit1",
                  "items" : [ ],
                  "usageMode" : "button",
                  "modalConfig" : null,
                  "visibleControlledByRules" : true,
                  "disableControlledByRules" : true
                } ],
                "visible" : true,
                "buttonSize" : "default",
                "popDirection" : "default"
              },
              "toolbarTemplateClass" : "col-7 f-toolbar",
              "customEntryTemplate" : "",
              "customEntryTemplateClass" : "",
              "contents" : [ {
                "id" : "detail-component-ref",
                "type" : "ComponentRef",
                "component" : "detail-form-component",
                "visible" : true
              } ],
              "visible" : true,
              "showClose" : true,
              "showFooter" : true,
              "footerContentTemplate" : "<button type=\"button\" class=\"btn btn-primary f-btn-ml\" [disabled]=\"!viewModel.stateMachine['canSave'] \" (click)=\"viewModel['Save1']()\">保存</button>\r\n<button type=\"button\" class=\"btn btn-secondary f-btn-ml\" [disabled]=\"!viewModel.stateMachine['canCancel']\" (click)=\"viewModel['Cancel1']()\">取消</button>\r\n<button type=\"button\" class=\"btn btn-secondary f-btn-ml\" (click)=\"viewModel.CloseSidebar1()\">关闭</button>",
              "footerContentTemplateClass" : "",
              "changeState" : null,
              "beforeCloseSidebar" : "CheckBeforeClosingSidebar1",
              "appearance" : {
                "class" : "",
                "style" : ""
              },
              "maskClosable" : true,
              "height" : null,
              "contentTemplateClass" : ""
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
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
            "fill" : false,
            "expanded" : true,
            "enableMaximize" : true,
            "enableAccordion" : "true",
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
              "dataSource" : "dgmomglsymwtqdfks",
              "fields" : [ {
                "id" : "momProblemNumber_7a9969ff_ah24",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "问题清单号",
                "captionTemplate" : null,
                "dataField" : "momProblemNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProblemNumber",
                  "field" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                  "fullPath" : "MomProblemNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momPartNumber_ca0d805d_ak6g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momPartNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                  "fullPath" : "MomPartNumber"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "partName_f25e4959_ubdt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "partName",
                  "field" : "f25e4959-c469-448d-8e79-6d538f07b950",
                  "fullPath" : "PartName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "partName",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momQuestion_76eb9b6d_sfda",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "问题",
                "captionTemplate" : null,
                "dataField" : "momQuestion",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momQuestion",
                  "field" : "76eb9b6d-9210-4cbf-9d5b-1d86bcfd3244",
                  "fullPath" : "MomQuestion"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDescription_b1ff3411_g5vy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "问题描述",
                "captionTemplate" : null,
                "dataField" : "momDescription",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDescription",
                  "field" : "b1ff3411-440c-4467-a93b-8258480a428a",
                  "fullPath" : "MomDescription"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "suggestedHandMethod_130a651f_hu5f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "建议处理方式",
                "captionTemplate" : null,
                "dataField" : "suggestedHandMethod",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "suggestedHandMethod",
                  "field" : "130a651f-771e-412d-b010-3cf4dc3bb3fa",
                  "fullPath" : "SuggestedHandMethod"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "proposeWorkshop_f0a6b19c_3m3t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "提出车间",
                "captionTemplate" : null,
                "dataField" : "proposeWorkshop",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "proposeWorkshop",
                  "field" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                  "fullPath" : "ProposeWorkshop"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "proposer_4558557d_gfg6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "提出人",
                "captionTemplate" : null,
                "dataField" : "proposer",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "proposer",
                  "field" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                  "fullPath" : "Proposer"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "proposeTime_5efa5cc6_lf5t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "提出时间",
                "captionTemplate" : null,
                "dataField" : "proposeTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "proposeTime",
                  "field" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                  "fullPath" : "ProposeTime"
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
                "showTips" : false,
                "tipContent" : null,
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "processingStatus_1a7ff187_q2vv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理状态",
                "captionTemplate" : null,
                "dataField" : "processingStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "processingStatus",
                  "field" : "1a7ff187-75d7-4be7-9cb6-e007d609f258",
                  "fullPath" : "ProcessingStatus"
                },
                "enumData" : [ {
                  "name" : "未处理",
                  "value" : "0"
                }, {
                  "name" : "处理未解决",
                  "value" : "1"
                }, {
                  "name" : "处理已解决",
                  "value" : "2"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "synStatus_54a02a61_hg9a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "同步状态",
                "captionTemplate" : null,
                "dataField" : "synStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "synStatus",
                  "field" : "54a02a61-6151-4808-9a70-4db7eb2f90df",
                  "fullPath" : "SynStatus"
                },
                "enumData" : [ {
                  "name" : "未同步",
                  "value" : "0"
                }, {
                  "name" : "已同步",
                  "value" : "1"
                }, {
                  "name" : "已撤回",
                  "value" : "2"
                }, {
                  "name" : "同步失败",
                  "value" : "3"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "failureReason_be1dba6e_fnal",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "同步失败原因",
                "captionTemplate" : null,
                "dataField" : "failureReason",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "failureReason",
                  "field" : "be1dba6e-24d2-44c8-b9b0-0881b2a68ed4",
                  "fullPath" : "FailureReason"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "designers_5c3a7abb_jckm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设计人员",
                "captionTemplate" : null,
                "dataField" : "designers",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "designers",
                  "field" : "5c3a7abb-7d7e-4bf2-9e12-9efd5573ba34",
                  "fullPath" : "Designers"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "designDate_da539a2d_fkje",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设计日期",
                "captionTemplate" : null,
                "dataField" : "designDate",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "designDate",
                  "field" : "da539a2d-42c3-41d2-9dbc-08c6dfb7251d",
                  "fullPath" : "DesignDate"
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
                "showTips" : false,
                "tipContent" : null,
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "processingTime_170fbc77_3tps",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理时间",
                "captionTemplate" : null,
                "dataField" : "processingTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "processingTime",
                  "field" : "170fbc77-016a-43b6-abef-0133066ec95a",
                  "fullPath" : "ProcessingTime"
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
                "showTips" : false,
                "tipContent" : null,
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "handlingSuggestions_d8ebc745_461b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理意见",
                "captionTemplate" : null,
                "dataField" : "handlingSuggestions",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "handlingSuggestions",
                  "field" : "d8ebc745-6f5c-42ec-b127-9824f92b10cd",
                  "fullPath" : "HandlingSuggestions"
                },
                "enumData" : [ {
                  "name" : "处理未解决",
                  "value" : " 0"
                }, {
                  "name" : "处理已解决",
                  "value" : "1"
                }, {
                  "value" : "2",
                  "name" : " "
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "handlingNotes_de7fa815_jl48",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理备注",
                "captionTemplate" : null,
                "dataField" : "handlingNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "handlingNotes",
                  "field" : "de7fa815-da70-406d-886a-72a2380acd12",
                  "fullPath" : "HandlingNotes"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "processingResults_a45e27f0_rtgm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理结果",
                "captionTemplate" : null,
                "dataField" : "processingResults",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processingResults",
                  "field" : "a45e27f0-2bcc-43ab-a022-caf2ee0b6fc6",
                  "fullPath" : "ProcessingResults"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "changeOrderNumber_9ebfe09e_9kye",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更改单号",
                "captionTemplate" : null,
                "dataField" : "changeOrderNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "changeOrderNumber",
                  "field" : "9ebfe09e-ea49-4d43-a6a4-205361b19b20",
                  "fullPath" : "ChangeOrderNumber"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "department_665c75cb_cmgw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "责任部门",
                "binding" : {
                  "type" : "Form",
                  "path" : "department",
                  "field" : "665c75cb-cabb-4c38-864e-29a36956cef9",
                  "fullPath" : "Department"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "department",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "personResponsible_4f9d00bd_u668",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "责任人",
                "binding" : {
                  "type" : "Form",
                  "path" : "personResponsible",
                  "field" : "4f9d00bd-22dd-40f5-9a73-f7fd411abca1",
                  "fullPath" : "PersonResponsible"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "personResponsible",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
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
              "onSelectionChange" : "LoadCard1",
              "fieldEditable" : false,
              "fitColumns" : true,
              "autoFitColumns" : true,
              "appendRow" : null,
              "disable" : "viewModel.stateMachine['editable']",
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : "",
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : false,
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
              "showScrollArrow" : true,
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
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
        }, {
          "id" : "detail-form-component",
          "type" : "Component",
          "componentType" : "form-col-1",
          "viewModel" : "detail-form-component-viewmodel",
          "onInit" : "",
          "appearance" : {
            "class" : "d-block"
          },
          "contents" : [ {
            "id" : "detail-form-layout",
            "type" : "Form",
            "appearance" : {
              "class" : "farris-form d-flex flex-wrap farris-form-controls-inline"
            },
            "size" : null,
            "contents" : [ {
              "id" : "momProblemNumber_7a9969ff_6lio",
              "type" : "TextBox",
              "titleSourceType" : "static",
              "title" : "问题清单号",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "momProblemNumber",
                "field" : "7a9969ff-0643-4c48-b547-123a3dbc18d8",
                "fullPath" : "MomProblemNumber"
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
              "path" : "momProblemNumber",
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
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "momPartNumber_ca0d805d_qzsh",
              "type" : "LookupEdit",
              "titleSourceType" : "static",
              "title" : "部件图号",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "momPartNumber",
                "field" : "ca0d805d-f65e-4964-88c4-c97c91083434",
                "fullPath" : "MomPartNumber"
              },
              "readonly" : "!viewModel.stateMachine['editable']",
              "require" : false,
              "disable" : false,
              "placeHolder" : "",
              "dataSource" : {
                "uri" : "DGMOMGLSYMWTQDFK.momPartNumber",
                "displayName" : "零件清单帮助问题清单反馈用",
                "idField" : "id",
                "type" : "ViewObject"
              },
              "textField" : "drawing",
              "valueField" : "drawing",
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
              "mapFields" : "{'drawing':'momPartNumber','compName':'partName'}",
              "lookupStyle" : "combolist",
              "holdPlace" : false,
              "isTextArea" : true,
              "useTip" : false,
              "useFavorite" : true,
              "noSearch" : true,
              "maxSearchLength" : 36,
              "enableToSelect" : true,
              "isRecordSize" : false,
              "lookupPicking" : null,
              "lookupPicked" : null,
              "linkedLabelEnabled" : false,
              "linkedLabelClick" : null,
              "visible" : true,
              "enableExtendLoadMethod" : true,
              "editable" : true,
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
              "path" : "momPartNumber",
              "isRTControl" : false,
              "labelAutoOverflow" : false,
              "updateOn" : "blur",
              "helpId" : "23216e0f-7e6f-447d-839a-4e2cc7b65c56",
              "showSelected" : false,
              "useNewLayout" : false,
              "enableMultiFieldSearch" : false,
              "separator" : ",",
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "partName_f25e4959_zo5r",
              "type" : "TextBox",
              "titleSourceType" : "static",
              "title" : "部件名称",
              "appearance" : {
                "class" : "col-12 col-md-12 col-xl-12 col-el-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "partName",
                "field" : "f25e4959-c469-448d-8e79-6d538f07b950",
                "fullPath" : "PartName"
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
              "path" : "partName",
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
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "momQuestion_76eb9b6d_zvoz",
              "type" : "TextBox",
              "titleSourceType" : "static",
              "title" : "问题",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "momQuestion",
                "field" : "76eb9b6d-9210-4cbf-9d5b-1d86bcfd3244",
                "fullPath" : "MomQuestion"
              },
              "readonly" : "!viewModel.stateMachine['editable']",
              "require" : false,
              "disable" : false,
              "placeHolder" : "",
              "format" : null,
              "validation" : null,
              "value" : null,
              "maxLength" : 100,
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
              "path" : "momQuestion",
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
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true,
              "labelAutoOverflow" : false,
              "updateOn" : "blur"
            }, {
              "id" : "momDescription_b1ff3411_tnwf",
              "type" : "TextBox",
              "titleSourceType" : "static",
              "title" : "问题描述",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "momDescription",
                "field" : "b1ff3411-440c-4467-a93b-8258480a428a",
                "fullPath" : "MomDescription"
              },
              "readonly" : "!viewModel.stateMachine['editable']",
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
              "path" : "momDescription",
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
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "suggestedHandMethod_130a651f_5dwj",
              "type" : "TextBox",
              "titleSourceType" : "static",
              "title" : "建议处理方式",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "suggestedHandMethod",
                "field" : "130a651f-771e-412d-b010-3cf4dc3bb3fa",
                "fullPath" : "SuggestedHandMethod"
              },
              "readonly" : "!viewModel.stateMachine['editable']",
              "require" : false,
              "disable" : false,
              "placeHolder" : "",
              "format" : null,
              "validation" : null,
              "value" : null,
              "maxLength" : 100,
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
              "path" : "suggestedHandMethod",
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
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "proposeWorkshop_f0a6b19c_f3lb",
              "type" : "LookupEdit",
              "titleSourceType" : "static",
              "title" : "提出车间",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "proposeWorkshop",
                "field" : "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
                "fullPath" : "ProposeWorkshop"
              },
              "readonly" : "!viewModel.stateMachine['editable']",
              "require" : false,
              "disable" : false,
              "placeHolder" : "",
              "dataSource" : {
                "uri" : "DGMOMGLSYMWTQDFK.proposeWorkshop",
                "displayName" : "所属工厂帮助",
                "idField" : "id",
                "type" : "ViewObject"
              },
              "textField" : "momFactoryName",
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
              "mapFields" : "{'id':'proposeWorkshopId','momFactoryName':'proposeWorkshop'}",
              "lookupStyle" : "combolist",
              "holdPlace" : false,
              "isTextArea" : true,
              "useTip" : false,
              "useFavorite" : true,
              "noSearch" : true,
              "maxSearchLength" : 50,
              "enableToSelect" : true,
              "isRecordSize" : false,
              "lookupPicking" : null,
              "lookupPicked" : null,
              "linkedLabelEnabled" : false,
              "linkedLabelClick" : null,
              "visible" : true,
              "enableExtendLoadMethod" : true,
              "editable" : true,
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
              "path" : "proposeWorkshop",
              "isRTControl" : false,
              "labelAutoOverflow" : false,
              "updateOn" : "blur",
              "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
              "showSelected" : false,
              "useNewLayout" : false,
              "enableMultiFieldSearch" : false,
              "separator" : ",",
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "proposer_4558557d_ia44",
              "type" : "TextBox",
              "titleSourceType" : "static",
              "title" : "提出人",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "proposer",
                "field" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
                "fullPath" : "Proposer"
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
              "path" : "proposer",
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
              "defaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserName\\\")\",\"sexpr\":\"\"}",
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true
            }, {
              "id" : "proposeTime_5efa5cc6_v3zc",
              "type" : "DateBox",
              "titleSourceType" : "static",
              "title" : "提出时间",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "col-12"
              },
              "size" : null,
              "binding" : {
                "type" : "Form",
                "path" : "proposeTime",
                "field" : "5efa5cc6-484d-4c94-9786-281f27b20742",
                "fullPath" : "ProposeTime"
              },
              "readonly" : "!viewModel.stateMachine['editable']",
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
              "path" : "proposeTime",
              "localizationType" : "DateTime",
              "enableAppend" : false,
              "inputAppendType" : "button",
              "inputAppendDisabled" : false,
              "autoHeight" : false,
              "maxHeight" : 500,
              "hourStep" : 1,
              "minuteStep" : 1,
              "secondStep" : 1,
              "firstDayOfWeek" : "mo",
              "labelAutoOverflow" : false,
              "updateOn" : "blur",
              "visibleControlledByRules" : true,
              "readonlyControlledByRules" : true,
              "requireControlledByRules" : true,
              "defaultValue" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}"
            } ],
            "controlsInline" : true,
            "formAutoIntl" : true,
            "visible" : true,
            "labelAutoOverflow" : false
          } ],
          "visible" : true,
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "AdvancedListCardWithSidebarController.webcmd",
          "refedHandlers" : [ {
            "host" : "18586d00-c490-4d34-b1f7-18cb98327100",
            "handler" : "LoadList"
          }, {
            "host" : "919594d1-2755-43c2-8fa3-fb588f84ebf5",
            "handler" : "OpenSidebarAndAdd"
          }, {
            "host" : "cb66d018-8489-46f2-8175-51efcc74b5f5",
            "handler" : "OpenSidebarAndEdit"
          }, {
            "host" : "1c906619-3a24-491e-9aac-831ab76a76ac",
            "handler" : "OpenSidebarAndView"
          }, {
            "host" : "241844e1-22d9-4409-95ad-5e9d2d96866f",
            "handler" : "Remove"
          }, {
            "host" : "26755aa7-706a-4e0e-bc05-ad7aefe1417f",
            "handler" : "LoadCard"
          }, {
            "host" : "a305a0af-feaa-41e1-ac96-6fe00790f06f",
            "handler" : "ChangePage"
          }, {
            "host" : "5db076fd-52df-41be-b5b0-b7a87efe51d2",
            "handler" : "Add"
          }, {
            "host" : "80ab18d8-0c63-417c-af0a-c63446bd3316",
            "handler" : "Edit"
          }, {
            "host" : "3ab6b1b4-ea88-4dc2-8bb6-b431b25f0f07",
            "handler" : "Save"
          }, {
            "host" : "7c87ee03-b4c6-45a8-872b-9f5cbf2dbb5f",
            "handler" : "Cancel"
          }, {
            "host" : "7a402aac-571c-4c28-a07c-7af52beabc1e",
            "handler" : "AddItem"
          }, {
            "host" : "77c1ce7f-287c-4f42-b459-568b7a462f8c",
            "handler" : "RemoveItem"
          }, {
            "host" : "d41a00a0-c401-44f9-90a8-dc2f4b4b8d45",
            "handler" : "CheckBeforeClosingSidebar"
          }, {
            "host" : "fd3076ef-3123-4818-ab12-ea43e16b2de5",
            "handler" : "CloseSidebar"
          } ],
          "code" : "AdvancedListCardWithSidebarController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "cd07e161-8e92-46d2-8864-db9f6058297d",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "ae58f5ac-6ad9-46b5-b323-f4da74ee2e75",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "fb689ac3-0428-4518-b170-f8f523478fa0",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "DGMOMGLHQYWTQDFKList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "fa1d5ae0-5a23-4a36-824c-8bd86a4e3fae",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "bff3026d-8100-4a6c-b993-2338121d08c7",
            "handler" : "toolBarItemClick3"
          } ],
          "code" : "DGMOMGLHQYWTQDFKList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqywgzx-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
          "expression" : [ ]
        } ],
        "metadataId" : "9ad8c498-ee88-4e77-8cad-c47f03bc5e7e",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-giip",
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
                "id" : "cd07e161-8e92-46d2-8864-db9f6058297d",
                "label" : "rootviewmodelFilter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
                "id" : "919594d1-2755-43c2-8fa3-fb588f84ebf5",
                "label" : "OpenSidebarAndAdd1",
                "name" : "通过侧边栏新增数据",
                "handlerName" : "OpenSidebarAndAdd",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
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
                "id" : "cb66d018-8489-46f2-8175-51efcc74b5f5",
                "label" : "OpenSidebarAndEdit1",
                "name" : "通过侧边栏编辑数据",
                "handlerName" : "OpenSidebarAndEdit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-e337",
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
                "id" : "fa1d5ae0-5a23-4a36-824c-8bd86a4e3fae",
                "label" : "toolBarItemClick",
                "name" : "同步点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "fb689ac3-0428-4518-b170-f8f523478fa0",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "fb689ac3-0428-4518-b170-f8f523478fa0",
                "label" : "DGMOMGLHQYWTQDFKList_frm_Controller",
                "name" : "问题清单反馈_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-3o1y",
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
                "id" : "bff3026d-8100-4a6c-b993-2338121d08c7",
                "label" : "toolBarItemClick3",
                "name" : "撤回点击事件3",
                "handlerName" : "toolBarItemClick3",
                "params" : [ ],
                "cmpId" : "fb689ac3-0428-4518-b170-f8f523478fa0",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "fb689ac3-0428-4518-b170-f8f523478fa0",
                "label" : "DGMOMGLHQYWTQDFKList_frm_Controller",
                "name" : "问题清单反馈_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-delete",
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
                "id" : "ae58f5ac-6ad9-46b5-b323-f4da74ee2e75",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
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
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-sidebar-add",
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
                "id" : "5db076fd-52df-41be-b5b0-b7a87efe51d2",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitState",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-sidebar-edit",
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
                "id" : "80ab18d8-0c63-417c-af0a-c63446bd3316",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitState",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-sidebar-add",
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
                "id" : "5db076fd-52df-41be-b5b0-b7a87efe51d2",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitState",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-sidebar-edit",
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
                "id" : "80ab18d8-0c63-417c-af0a-c63446bd3316",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitState",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "detail-form-sidebar",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeCloseSidebar",
                "name" : "侧边栏关闭前事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "d41a00a0-c401-44f9-90a8-dc2f4b4b8d45",
                "label" : "CheckBeforeClosingSidebar1",
                "name" : "关闭侧边栏前置检查方法",
                "handlerName" : "CheckBeforeClosingSidebar",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
                  "defaultValue" : null
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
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
                "id" : "18586d00-c490-4d34-b1f7-18cb98327100",
                "label" : "LoadList1",
                "name" : "加载列表数据",
                "handlerName" : "LoadList",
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
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onSelectionChange",
                "name" : "行切换事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "26755aa7-706a-4e0e-bc05-ad7aefe1417f",
                "label" : "LoadCard1",
                "name" : "加载卡片数据",
                "handlerName" : "LoadCard",
                "params" : [ {
                  "name" : "currentId",
                  "shownName" : "数据标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            }, {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "a305a0af-feaa-41e1-ac96-6fe00790f06f",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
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
                "id" : "a305a0af-feaa-41e1-ac96-6fe00790f06f",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c121742e-6028-48bf-817c-1dda7fb098df",
                "label" : "AdvancedListCardWithSidebarController",
                "name" : "高级列卡控制器（侧边栏）"
              }
            } ]
          }
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true,
        "combineFormMode" : "custom"
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}