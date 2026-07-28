{
  "Header" : {
    "Code" : "GSTZLIST",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "工时调整列表",
    "FileName" : "GSTZLIST.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "2ca6f47b-2534-42a3-8089-c2e3745d1ffd",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4d7944c0-dd0c-408a-9108-99d680797a69",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "GSTZLIST.frm",
      "Name" : "GSTZLIST.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "2ca6f47b-2534-42a3-8089-c2e3745d1ffd",
    "Contents" : {
      "module" : {
        "id" : "GSTZLIST",
        "code" : "GSTZLIST",
        "name" : "工时调整列表",
        "caption" : "工时调整列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-10-15T07:25:29.062Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "ad85a077-3d11-45c3-b053-4dd1d45d701d",
          "eapiCode" : "GSTZLIST_frm",
          "eapiName" : "工时调整列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "工时调整列表_frm",
          "id" : "10e8eff3-f18d-45e3-8d5d-5667012e5a2a",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GSTZLIST_frm",
          "sourceType" : "vo",
          "code" : "GSTZLIST_frm",
          "entities" : [ {
            "name" : "工时配置表",
            "id" : "6e26c616-9325-42be-bb42-3887d899a866",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : true,
                "name" : "主键",
                "id" : "2a69b20d-3aba-4bd1-aab6-cbf601ff466f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "originalId" : "2a69b20d-3aba-4bd1-aab6-cbf601ff466f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "版本",
                "id" : "b7969caf-5906-4e27-a766-c785aa6e4ca6",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "originalId" : "b7969caf-5906-4e27-a766-c785aa6e4ca6"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "a224968b-6c5e-4374-91dd-047d6dde04d0",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoA224",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "a224968b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "a224968b-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "a224968b-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "a224968b-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "a224968b-6c5e-4374-91dd-047d6dde04d0"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "6b5ebfee-6cba-4f4a-8071-0eefca28f0b2",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "6b5ebfee-6cba-4f4a-8071-0eefca28f0b2"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单Id",
                "id" : "a1d89b9a-c133-452a-959c-1a4e465145b2",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "派工单Id",
                    "id" : "3aa22b5b-f042-4db2-968f-10269976497f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId",
                    "label" : "momDispatcherOrderId",
                    "bindingField" : "momDispatcherOrderId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId",
                    "code" : "MomDispatcherOrderId",
                    "originalId" : "3aa22b5b-f042-4db2-968f-10269976497f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "591525cc-3faf-41b5-8240-7a866e631d69",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_ID",
                    "label" : "momDispatcherOrderId_ID",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_ID",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_ID",
                    "code" : "ID",
                    "originalId" : "591525cc-3faf-41b5-8240-7a866e631d69"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "零件订单分批ID",
                    "id" : "97d71b78-d16b-4e6c-bf7e-76829c38b1cd",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_batchComponentOrderId",
                    "label" : "momDispatcherOrderId_batchComponentOrderId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_batchComponentOrderId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_batchComponentOrderId",
                    "code" : "batchComponentOrderId",
                    "originalId" : "97d71b78-d16b-4e6c-bf7e-76829c38b1cd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "部件订单ID",
                    "id" : "178470e4-90ab-45c4-b73d-4ec8e325caae",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_partOrderPlanId",
                    "label" : "momDispatcherOrderId_partOrderPlanId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_partOrderPlanId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_partOrderPlanId",
                    "code" : "partOrderPlanId",
                    "originalId" : "178470e4-90ab-45c4-b73d-4ec8e325caae"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "物料ID",
                    "id" : "ad7f7176-9514-424b-b528-dd9a2c4d2409",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_materialId",
                    "label" : "momDispatcherOrderId_materialId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_materialId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_materialId",
                    "code" : "materialId",
                    "originalId" : "ad7f7176-9514-424b-b528-dd9a2c4d2409"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "零件清单ID",
                    "id" : "16f7a357-9b89-40d0-b40c-a1dce8baffe6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_componentGid",
                    "label" : "momDispatcherOrderId_componentGid",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_componentGid",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_componentGid",
                    "code" : "componentGid",
                    "originalId" : "16f7a357-9b89-40d0-b40c-a1dce8baffe6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工艺路线明细ID",
                    "id" : "10655bf8-68ea-4b5e-b36e-37816267da6f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_routingDetailId",
                    "label" : "momDispatcherOrderId_routingDetailId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_routingDetailId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_routingDetailId",
                    "code" : "routingDetailId",
                    "originalId" : "10655bf8-68ea-4b5e-b36e-37816267da6f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "焊接任务ID",
                    "id" : "a6e362fd-d6f3-4201-ae21-3b837391f33f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_weldingTaskId",
                    "label" : "momDispatcherOrderId_weldingTaskId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_weldingTaskId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_weldingTaskId",
                    "code" : "weldingTaskId",
                    "originalId" : "a6e362fd-d6f3-4201-ae21-3b837391f33f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "批次号",
                    "id" : "e9437e84-9ad5-45eb-a0b2-5707e3e06cb8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_batchNo",
                    "label" : "momDispatcherOrderId_batchNo",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_batchNo",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_batchNo",
                    "code" : "batchNo",
                    "originalId" : "e9437e84-9ad5-45eb-a0b2-5707e3e06cb8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "计划数量",
                    "id" : "67c3981d-39e2-4314-81df-cf7c26dec5dd",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_qty",
                    "label" : "momDispatcherOrderId_qty",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_qty",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_qty",
                    "code" : "qty",
                    "originalId" : "67c3981d-39e2-4314-81df-cf7c26dec5dd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "已报数量",
                    "id" : "4db781fc-ceb2-4e3d-be89-eb9c667a0117",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_finishedNum",
                    "label" : "momDispatcherOrderId_finishedNum",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_finishedNum",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_finishedNum",
                    "code" : "finishedNum",
                    "originalId" : "4db781fc-ceb2-4e3d-be89-eb9c667a0117"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "报废数量",
                    "id" : "7442756d-8b45-4179-9123-04aca0ac4f8e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_wasteQty",
                    "label" : "momDispatcherOrderId_wasteQty",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_wasteQty",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_wasteQty",
                    "code" : "wasteQty",
                    "originalId" : "7442756d-8b45-4179-9123-04aca0ac4f8e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工号",
                    "id" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
                    "label" : "momDispatcherOrderId_jobNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
                    "code" : "jobNumber",
                    "originalId" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "部件图号",
                    "id" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
                    "label" : "momDispatcherOrderId_partsDrawingNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
                    "code" : "partsDrawingNumber",
                    "originalId" : "63d339cf-c75c-4dee-8de9-feb75d58dd83"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "部件名称",
                    "id" : "98dcb29b-6284-4d3d-abf7-cf037af4cb8d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingName",
                    "label" : "momDispatcherOrderId_partsDrawingName",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingName",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingName",
                    "code" : "partsDrawingName",
                    "originalId" : "98dcb29b-6284-4d3d-abf7-cf037af4cb8d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "零件图号",
                    "id" : "128c886c-1ef6-48c6-8646-a019560093b5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
                    "label" : "momDispatcherOrderId_componentDrawingNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
                    "code" : "componentDrawingNumber",
                    "originalId" : "128c886c-1ef6-48c6-8646-a019560093b5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "零件名称",
                    "id" : "78a2fa82-96a9-4263-8756-2e7d23be8bc5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingName",
                    "label" : "momDispatcherOrderId_componentDrawingName",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingName",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingName",
                    "code" : "componentDrawingName",
                    "originalId" : "78a2fa82-96a9-4263-8756-2e7d23be8bc5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工序名称",
                    "id" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 2000,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processName",
                    "label" : "momDispatcherOrderId_processName",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processName",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processName",
                    "code" : "processName",
                    "originalId" : "eed4238b-c3ec-48f6-9337-92ae2305de1d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工序内容",
                    "id" : "2596915c-06ce-4f41-a161-b72172dff4ed",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 2000,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processContent",
                    "label" : "momDispatcherOrderId_processContent",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processContent",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processContent",
                    "code" : "processContent",
                    "originalId" : "2596915c-06ce-4f41-a161-b72172dff4ed"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工序编码",
                    "id" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
                    "label" : "momDispatcherOrderId_processNo",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processNo",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processNo",
                    "code" : "processNo",
                    "originalId" : "549133d3-e739-4e2a-b771-dfe09aaa821d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工序序号",
                    "id" : "e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 10,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processSerialNumber",
                    "label" : "momDispatcherOrderId_processSerialNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processSerialNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processSerialNumber",
                    "code" : "processSerialNumber",
                    "originalId" : "e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "单件工时(分钟)",
                    "id" : "6ace948d-252e-4fd9-92f7-16bc87c233df",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 10,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_singleManHour",
                    "label" : "momDispatcherOrderId_singleManHour",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_singleManHour",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_singleManHour",
                    "code" : "singleManHour",
                    "originalId" : "6ace948d-252e-4fd9-92f7-16bc87c233df"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "准结工时(分钟)",
                    "id" : "bd7c670b-77de-4bc7-8441-30642494f1ae",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 10,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_quasiManHour",
                    "label" : "momDispatcherOrderId_quasiManHour",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_quasiManHour",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_quasiManHour",
                    "code" : "quasiManHour",
                    "originalId" : "bd7c670b-77de-4bc7-8441-30642494f1ae"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "合计工时(分钟)",
                    "id" : "909bec01-4516-4399-9322-4f1a04b8cb0f",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 10,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_baseTotalManHour",
                    "label" : "momDispatcherOrderId_baseTotalManHour",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_baseTotalManHour",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_baseTotalManHour",
                    "code" : "baseTotalManHour",
                    "originalId" : "909bec01-4516-4399-9322-4f1a04b8cb0f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "计划开始时间",
                    "id" : "9cfbe670-7e00-4c17-a173-90e25e4c146d",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_beginDate",
                    "label" : "momDispatcherOrderId_beginDate",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_beginDate",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_beginDate",
                    "code" : "beginDate",
                    "originalId" : "9cfbe670-7e00-4c17-a173-90e25e4c146d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "计划结束时间",
                    "id" : "b62a7f0d-e467-4771-a4e3-a2221882d56e",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_endDate",
                    "label" : "momDispatcherOrderId_endDate",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_endDate",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_endDate",
                    "code" : "endDate",
                    "originalId" : "b62a7f0d-e467-4771-a4e3-a2221882d56e"
                  } ],
                  "primary" : "momDispatcherOrderId",
                  "entities" : [ ],
                  "displayName" : "派工单",
                  "name" : "dispatchOrder3aa2"
                },
                "path" : "MomDispatcherOrderId",
                "label" : "momDispatcherOrderId",
                "bindingField" : "momDispatcherOrderId",
                "bindingPath" : "momDispatcherOrderId",
                "code" : "MomDispatcherOrderId",
                "originalId" : "a1d89b9a-c133-452a-959c-1a4e465145b2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "原始工时",
                "id" : "f25fb2fb-27ea-46a9-84ba-2408afbeb030",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomOriginalWorkHours",
                "label" : "momOriginalWorkHours",
                "bindingField" : "momOriginalWorkHours",
                "bindingPath" : "momOriginalWorkHours",
                "code" : "MomOriginalWorkHours",
                "originalId" : "f25fb2fb-27ea-46a9-84ba-2408afbeb030"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "调整工时",
                "id" : "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomActualHour",
                "label" : "momActualHour",
                "bindingField" : "momActualHour",
                "bindingPath" : "momActualHour",
                "code" : "MomActualHour",
                "originalId" : "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "审核状态",
                "id" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "未审核",
                    "value" : "0"
                  }, {
                    "name" : "审核通过",
                    "value" : "1"
                  }, {
                    "name" : "驳回",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomAuditStatus",
                "label" : "momAuditStatus",
                "bindingField" : "momAuditStatus",
                "bindingPath" : "momAuditStatus",
                "code" : "MomAuditStatus",
                "originalId" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9"
              }, {
                "$type" : "ComplexField",
                "name" : "审核人",
                "id" : "deecbd6f-d095-4e5f-81bb-d47ca20e99c2",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "审核人",
                    "id" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser",
                    "label" : "momAuditUser",
                    "bindingField" : "momAuditUser",
                    "bindingPath" : "momAuditUser.momAuditUser",
                    "code" : "MomAuditUser",
                    "originalId" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "d1d4ee53-cabc-4e1a-ae4d-babce215dec0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser_ID",
                    "label" : "momAuditUser_ID",
                    "bindingField" : "momAuditUser_MomAuditUser_ID",
                    "bindingPath" : "momAuditUser.momAuditUser_ID",
                    "code" : "ID",
                    "originalId" : "d1d4ee53-cabc-4e1a-ae4d-babce215dec0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "编号",
                    "id" : "e5488b0a-69b5-410d-b070-f460b6cf0c7c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser_Code",
                    "label" : "momAuditUser_Code",
                    "bindingField" : "momAuditUser_MomAuditUser_Code",
                    "bindingPath" : "momAuditUser.momAuditUser_Code",
                    "code" : "Code",
                    "originalId" : "e5488b0a-69b5-410d-b070-f460b6cf0c7c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "名称",
                    "id" : "d3deeec7-8223-45a4-a93c-bc50206d97ab",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser_Name",
                    "label" : "momAuditUser_Name",
                    "bindingField" : "momAuditUser_MomAuditUser_Name",
                    "bindingPath" : "momAuditUser.momAuditUser_Name",
                    "code" : "Name",
                    "originalId" : "d3deeec7-8223-45a4-a93c-bc50206d97ab"
                  } ],
                  "primary" : "momAuditUser",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser76ec"
                },
                "path" : "MomAuditUser",
                "label" : "momAuditUser",
                "bindingField" : "momAuditUser",
                "bindingPath" : "momAuditUser",
                "code" : "MomAuditUser",
                "originalId" : "deecbd6f-d095-4e5f-81bb-d47ca20e99c2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "审核时间",
                "id" : "ad5d78e3-de74-48af-9d45-8d56b6a12e75",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomAuditTime",
                "label" : "momAuditTime",
                "bindingField" : "momAuditTime",
                "bindingPath" : "momAuditTime",
                "code" : "MomAuditTime",
                "originalId" : "ad5d78e3-de74-48af-9d45-8d56b6a12e75"
              }, {
                "$type" : "ComplexField",
                "name" : "调整人",
                "id" : "8c328908-59e5-4675-9f16-8434857fef0e",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "调整人",
                    "id" : "3c91fd35-5dd0-4fdd-82bd-46048a488156",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster",
                    "label" : "momAdjuster",
                    "bindingField" : "momAdjuster",
                    "bindingPath" : "momAdjuster.momAdjuster",
                    "code" : "MomAdjuster",
                    "originalId" : "3c91fd35-5dd0-4fdd-82bd-46048a488156"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "6cf1b78b-965d-49d0-b458-2525506414fb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster_ID",
                    "label" : "momAdjuster_ID",
                    "bindingField" : "momAdjuster_MomAdjuster_ID",
                    "bindingPath" : "momAdjuster.momAdjuster_ID",
                    "code" : "ID",
                    "originalId" : "6cf1b78b-965d-49d0-b458-2525506414fb"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "编号",
                    "id" : "ee92e061-b30b-4afa-af9d-3ecfe05ce627",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster_Code",
                    "label" : "momAdjuster_Code",
                    "bindingField" : "momAdjuster_MomAdjuster_Code",
                    "bindingPath" : "momAdjuster.momAdjuster_Code",
                    "code" : "Code",
                    "originalId" : "ee92e061-b30b-4afa-af9d-3ecfe05ce627"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "名称",
                    "id" : "100b6506-24ef-45cd-8b0a-e2c9a8378d2f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster_Name",
                    "label" : "momAdjuster_Name",
                    "bindingField" : "momAdjuster_MomAdjuster_Name",
                    "bindingPath" : "momAdjuster.momAdjuster_Name",
                    "code" : "Name",
                    "originalId" : "100b6506-24ef-45cd-8b0a-e2c9a8378d2f"
                  } ],
                  "primary" : "momAdjuster",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser3c91"
                },
                "path" : "MomAdjuster",
                "label" : "momAdjuster",
                "bindingField" : "momAdjuster",
                "bindingPath" : "momAdjuster",
                "code" : "MomAdjuster",
                "originalId" : "8c328908-59e5-4675-9f16-8434857fef0e"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "调整时间",
                "id" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomAdjustTime",
                "label" : "momAdjustTime",
                "bindingField" : "momAdjustTime",
                "bindingPath" : "momAdjustTime",
                "code" : "MomAdjustTime",
                "originalId" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "流程号",
                "id" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomCodeNumber",
                "label" : "momCodeNumber",
                "bindingField" : "momCodeNumber",
                "bindingPath" : "momCodeNumber",
                "code" : "MomCodeNumber",
                "originalId" : "30939dac-57f9-4ed8-8361-437fbcaa760f"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "displayName" : "工时配置表",
              "name" : "DGMOMGLHQYGSPZB"
            },
            "label" : "dgmomglhqygspzbs",
            "code" : "DGMOMGLHQYGSPZB"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GSTZLIST_state_machine",
          "name" : "工时调整列表_frm",
          "uri" : "68057036-d48b-4257-b203-6fd3d44546b2",
          "code" : "GSTZLIST_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工时配置表",
          "fields" : [ ],
          "stateMachine" : "GSTZLIST_state_machine",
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
            "isInvalid" : false
          }, {
            "id" : "532b068c-4ad3-4666-9abd-4c5482410630",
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
              "value" : "#{data-grid-component}",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c7efb104-e694-469d-abed-7fcc10775fa1",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"修改工时\",\"areaResponse\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2173",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"Add1\"}",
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
            "id" : "c7bdbe3d-6cb1-4c66-bae4-73818b05c7e2",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"areaResponse\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2173",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"Edit1\"}",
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
            "id" : "a9d40dce-b60b-45f1-a348-94cb6d94368f",
            "code" : "rootviewmodelEdit1",
            "name" : "编辑当前数据1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "d98136d2-972f-4db7-87ce-6a4d96701f70",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "xxxx1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "5913f396-2b21-4f04-9981-807ac7fdb258",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "eb1599ef-3cd6-48e5-b815-baed2e2071a1",
            "code" : "rootviewmodeltoolBarItemClick21",
            "name" : "删除点击事件21",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "5913f396-2b21-4f04-9981-807ac7fdb258",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "c7659c2e-b888-4eb6-9803-ec3645d431b9",
            "code" : "rootFilter1",
            "name" : "过滤并加载数据1",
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
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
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
          "name" : "工时配置表",
          "fields" : [ {
            "type" : "Form",
            "id" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "128c886c-1ef6-48c6-8646-a019560093b5",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_processName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_processNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f25fb2fb-27ea-46a9-84ba-2408afbeb030",
            "fieldName" : "momOriginalWorkHours",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0",
            "fieldName" : "momActualHour",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
            "fieldName" : "momAuditStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "d3deeec7-8223-45a4-a93c-bc50206d97ab",
            "fieldName" : "momAuditUser_MomAuditUser_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "审核人"
            }
          }, {
            "type" : "Form",
            "id" : "ad5d78e3-de74-48af-9d45-8d56b6a12e75",
            "fieldName" : "momAuditTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "100b6506-24ef-45cd-8b0a-e2c9a8378d2f",
            "fieldName" : "momAdjuster_MomAdjuster_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "调整人"
            }
          }, {
            "type" : "Form",
            "id" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
            "fieldName" : "momAdjustTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
            "fieldName" : "momCodeNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Filter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "root-component"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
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
                "appearance" : null,
                "fieldConfigs" : [ {
                  "id" : "2a69b20d-3aba-4bd1-aab6-cbf601ff466f",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "2a69b20d-3aba-4bd1-aab6-cbf601ff466f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b7969caf-5906-4e27-a766-c785aa6e4ca6",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "b7969caf-5906-4e27-a766-c785aa6e4ca6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "a224968b-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "a224968b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a224968b-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "a224968b-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "a224968b-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "a224968b-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a224968b-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "a224968b-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "6b5ebfee-6cba-4f4a-8071-0eefca28f0b2",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "6b5ebfee-6cba-4f4a-8071-0eefca28f0b2",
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
                  "id" : "3aa22b5b-f042-4db2-968f-10269976497f",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId",
                  "code" : "MomDispatcherOrderId",
                  "name" : "派工单Id",
                  "control" : {
                    "id" : "3aa22b5b-f042-4db2-968f-10269976497f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "591525cc-3faf-41b5-8240-7a866e631d69",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "591525cc-3faf-41b5-8240-7a866e631d69",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "97d71b78-d16b-4e6c-bf7e-76829c38b1cd",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_batchComponentOrderId",
                  "code" : "batchComponentOrderId",
                  "name" : "零件订单分批ID",
                  "control" : {
                    "id" : "97d71b78-d16b-4e6c-bf7e-76829c38b1cd",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "178470e4-90ab-45c4-b73d-4ec8e325caae",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_partOrderPlanId",
                  "code" : "partOrderPlanId",
                  "name" : "部件订单ID",
                  "control" : {
                    "id" : "178470e4-90ab-45c4-b73d-4ec8e325caae",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ad7f7176-9514-424b-b528-dd9a2c4d2409",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_materialId",
                  "code" : "materialId",
                  "name" : "物料ID",
                  "control" : {
                    "id" : "ad7f7176-9514-424b-b528-dd9a2c4d2409",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "16f7a357-9b89-40d0-b40c-a1dce8baffe6",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_componentGid",
                  "code" : "componentGid",
                  "name" : "零件清单ID",
                  "control" : {
                    "id" : "16f7a357-9b89-40d0-b40c-a1dce8baffe6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "10655bf8-68ea-4b5e-b36e-37816267da6f",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_routingDetailId",
                  "code" : "routingDetailId",
                  "name" : "工艺路线明细ID",
                  "control" : {
                    "id" : "10655bf8-68ea-4b5e-b36e-37816267da6f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a6e362fd-d6f3-4201-ae21-3b837391f33f",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_weldingTaskId",
                  "code" : "weldingTaskId",
                  "name" : "焊接任务ID",
                  "control" : {
                    "id" : "a6e362fd-d6f3-4201-ae21-3b837391f33f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e9437e84-9ad5-45eb-a0b2-5707e3e06cb8",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_batchNo",
                  "code" : "batchNo",
                  "name" : "批次号",
                  "control" : {
                    "id" : "e9437e84-9ad5-45eb-a0b2-5707e3e06cb8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "67c3981d-39e2-4314-81df-cf7c26dec5dd",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_qty",
                  "code" : "qty",
                  "name" : "计划数量",
                  "control" : {
                    "id" : "67c3981d-39e2-4314-81df-cf7c26dec5dd",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "4db781fc-ceb2-4e3d-be89-eb9c667a0117",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_finishedNum",
                  "code" : "finishedNum",
                  "name" : "已报数量",
                  "control" : {
                    "id" : "4db781fc-ceb2-4e3d-be89-eb9c667a0117",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "7442756d-8b45-4179-9123-04aca0ac4f8e",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_wasteQty",
                  "code" : "wasteQty",
                  "name" : "报废数量",
                  "control" : {
                    "id" : "7442756d-8b45-4179-9123-04aca0ac4f8e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "98dcb29b-6284-4d3d-abf7-cf037af4cb8d",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingName",
                  "code" : "partsDrawingName",
                  "name" : "部件名称",
                  "control" : {
                    "id" : "98dcb29b-6284-4d3d-abf7-cf037af4cb8d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "128c886c-1ef6-48c6-8646-a019560093b5",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
                  "code" : "componentDrawingNumber",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "128c886c-1ef6-48c6-8646-a019560093b5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "78a2fa82-96a9-4263-8756-2e7d23be8bc5",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingName",
                  "code" : "componentDrawingName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "78a2fa82-96a9-4263-8756-2e7d23be8bc5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2596915c-06ce-4f41-a161-b72172dff4ed",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processContent",
                  "code" : "processContent",
                  "name" : "工序内容",
                  "control" : {
                    "id" : "2596915c-06ce-4f41-a161-b72172dff4ed",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "control" : {
                    "id" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processSerialNumber",
                  "code" : "processSerialNumber",
                  "name" : "工序序号",
                  "control" : {
                    "id" : "e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6ace948d-252e-4fd9-92f7-16bc87c233df",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_singleManHour",
                  "code" : "singleManHour",
                  "name" : "单件工时(分钟)",
                  "control" : {
                    "id" : "6ace948d-252e-4fd9-92f7-16bc87c233df",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "bd7c670b-77de-4bc7-8441-30642494f1ae",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_quasiManHour",
                  "code" : "quasiManHour",
                  "name" : "准结工时(分钟)",
                  "control" : {
                    "id" : "bd7c670b-77de-4bc7-8441-30642494f1ae",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "909bec01-4516-4399-9322-4f1a04b8cb0f",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_baseTotalManHour",
                  "code" : "baseTotalManHour",
                  "name" : "合计工时(分钟)",
                  "control" : {
                    "id" : "909bec01-4516-4399-9322-4f1a04b8cb0f",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "9cfbe670-7e00-4c17-a173-90e25e4c146d",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_beginDate",
                  "code" : "beginDate",
                  "name" : "计划开始时间",
                  "control" : {
                    "id" : "9cfbe670-7e00-4c17-a173-90e25e4c146d",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "b62a7f0d-e467-4771-a4e3-a2221882d56e",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_endDate",
                  "code" : "endDate",
                  "name" : "计划结束时间",
                  "control" : {
                    "id" : "b62a7f0d-e467-4771-a4e3-a2221882d56e",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "f25fb2fb-27ea-46a9-84ba-2408afbeb030",
                  "labelCode" : "MomOriginalWorkHours",
                  "code" : "MomOriginalWorkHours",
                  "name" : "原始工时",
                  "control" : {
                    "id" : "f25fb2fb-27ea-46a9-84ba-2408afbeb030",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0",
                  "labelCode" : "MomActualHour",
                  "code" : "MomActualHour",
                  "name" : "调整工时",
                  "control" : {
                    "id" : "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
                  "labelCode" : "MomAuditStatus",
                  "code" : "MomAuditStatus",
                  "name" : "审核状态",
                  "control" : {
                    "id" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未审核",
                      "value" : "0"
                    }, {
                      "name" : "审核通过",
                      "value" : "1"
                    }, {
                      "name" : "驳回",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
                  "labelCode" : "MomAuditUser.MomAuditUser",
                  "code" : "MomAuditUser",
                  "name" : "审核人",
                  "control" : {
                    "id" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d1d4ee53-cabc-4e1a-ae4d-babce215dec0",
                  "labelCode" : "MomAuditUser.MomAuditUser_ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "d1d4ee53-cabc-4e1a-ae4d-babce215dec0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e5488b0a-69b5-410d-b070-f460b6cf0c7c",
                  "labelCode" : "MomAuditUser.MomAuditUser_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "e5488b0a-69b5-410d-b070-f460b6cf0c7c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d3deeec7-8223-45a4-a93c-bc50206d97ab",
                  "labelCode" : "MomAuditUser.MomAuditUser_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "d3deeec7-8223-45a4-a93c-bc50206d97ab",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ad5d78e3-de74-48af-9d45-8d56b6a12e75",
                  "labelCode" : "MomAuditTime",
                  "code" : "MomAuditTime",
                  "name" : "审核时间",
                  "control" : {
                    "id" : "ad5d78e3-de74-48af-9d45-8d56b6a12e75",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "3c91fd35-5dd0-4fdd-82bd-46048a488156",
                  "labelCode" : "MomAdjuster.MomAdjuster",
                  "code" : "MomAdjuster",
                  "name" : "调整人",
                  "control" : {
                    "id" : "3c91fd35-5dd0-4fdd-82bd-46048a488156",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6cf1b78b-965d-49d0-b458-2525506414fb",
                  "labelCode" : "MomAdjuster.MomAdjuster_ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "6cf1b78b-965d-49d0-b458-2525506414fb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ee92e061-b30b-4afa-af9d-3ecfe05ce627",
                  "labelCode" : "MomAdjuster.MomAdjuster_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "ee92e061-b30b-4afa-af9d-3ecfe05ce627",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "100b6506-24ef-45cd-8b0a-e2c9a8378d2f",
                  "labelCode" : "MomAdjuster.MomAdjuster_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "100b6506-24ef-45cd-8b0a-e2c9a8378d2f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
                  "labelCode" : "MomAdjustTime",
                  "code" : "MomAdjustTime",
                  "name" : "调整时间",
                  "control" : {
                    "id" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "流程号",
                  "control" : {
                    "id" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "128c886c-1ef6-48c6-8646-a019560093b5",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
                  "code" : "componentDrawingNumber",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "128c886c-1ef6-48c6-8646-a019560093b5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "流程号",
                  "control" : {
                    "id" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
                  "labelCode" : "MomAuditStatus",
                  "code" : "MomAuditStatus",
                  "name" : "审核状态",
                  "control" : {
                    "id" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未审核",
                      "value" : "0"
                    }, {
                      "name" : "审核通过",
                      "value" : "1"
                    }, {
                      "name" : "驳回",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
                  "labelCode" : "MomAdjustTime",
                  "code" : "MomAdjustTime",
                  "name" : "调整时间",
                  "control" : {
                    "id" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "control" : {
                    "id" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "GSTZLIST",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工时调整列表'}}</h4>"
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
                    "click" : "rootviewmodelopenDialog1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : false,
                    "click" : "rootviewmodeltoolBarItemClick1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : false,
                    "click" : "View1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-dur7",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "修改",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "rootviewmodelopenDialog2",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick21",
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
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "modalcontainer_2173",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "GSTZWH-0uqs-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "GSTZWH-0uqs-component-GSTZWH-root-component"
              }, {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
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
              "dataSource" : "dgmomglhqygspzbs",
              "fields" : [ {
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_ad0e85d3_ph0r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
                  "field" : "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber"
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
                "localizationType" : "Date"
              }, {
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_63d339cf_1shb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
                  "field" : "63d339cf-c75c-4dee-8de9-feb75d58dd83",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber"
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
                "localizationType" : "Date"
              }, {
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_128c886c_hcg9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
                  "field" : "128c886c-1ef6-48c6-8646-a019560093b5",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber"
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
                "localizationType" : "Date"
              }, {
                "id" : "momCodeNumber_30939dac_glor",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "流程号",
                "captionTemplate" : null,
                "dataField" : "momCodeNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCodeNumber",
                  "field" : "30939dac-57f9-4ed8-8361-437fbcaa760f",
                  "fullPath" : "MomCodeNumber"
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
                "localizationType" : "Date"
              }, {
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_processName_eed4238b_vvov",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_processName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_processName",
                  "field" : "eed4238b-c3ec-48f6-9337-92ae2305de1d",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_processName"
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
                "localizationType" : "Date"
              }, {
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_processNo_549133d3_82ay",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序编码",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_processNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_processNo",
                  "field" : "549133d3-e739-4e2a-b771-dfe09aaa821d",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo"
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
                "localizationType" : "Date"
              }, {
                "id" : "momOriginalWorkHours_f25fb2fb_1o56",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "原始工时",
                "captionTemplate" : null,
                "dataField" : "momOriginalWorkHours",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOriginalWorkHours",
                  "field" : "f25fb2fb-27ea-46a9-84ba-2408afbeb030",
                  "fullPath" : "MomOriginalWorkHours"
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
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "id" : "momActualHour_d64dff96_3qqb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整工时",
                "captionTemplate" : null,
                "dataField" : "momActualHour",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momActualHour",
                  "field" : "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0",
                  "fullPath" : "MomActualHour"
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
                "colTemplate" : null,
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
                "id" : "momAuditStatus_6e16b968_e7af",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核状态",
                "captionTemplate" : null,
                "dataField" : "momAuditStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAuditStatus",
                  "field" : "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
                  "fullPath" : "MomAuditStatus"
                },
                "enumData" : [ {
                  "name" : "未审核",
                  "value" : "0"
                }, {
                  "name" : "审核通过",
                  "value" : "1"
                }, {
                  "name" : "驳回",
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
                "captionTipStyler" : ""
              }, {
                "id" : "momAdjuster_MomAdjuster_Name_100b6506_c6mc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整人",
                "captionTemplate" : null,
                "dataField" : "momAdjuster.momAdjuster_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAdjuster_MomAdjuster_Name",
                  "field" : "100b6506-24ef-45cd-8b0a-e2c9a8378d2f",
                  "fullPath" : "MomAdjuster.MomAdjuster_Name"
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
                "localizationType" : "Date"
              }, {
                "id" : "momAdjustTime_7e6d52ae_w8xe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整时间",
                "captionTemplate" : null,
                "dataField" : "momAdjustTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAdjustTime",
                  "field" : "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
                  "fullPath" : "MomAdjustTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "captionTipStyler" : ""
              }, {
                "id" : "momAuditUser_MomAuditUser_Name_d3deeec7_b152",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核人",
                "captionTemplate" : null,
                "dataField" : "momAuditUser.momAuditUser_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAuditUser_MomAuditUser_Name",
                  "field" : "d3deeec7-8223-45a4-a93c-bc50206d97ab",
                  "fullPath" : "MomAuditUser.MomAuditUser_Name"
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
                "localizationType" : "Date"
              }, {
                "id" : "momAuditTime_ad5d78e3_civa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核时间",
                "captionTemplate" : null,
                "dataField" : "momAuditTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAuditTime",
                  "field" : "ad5d78e3-de74-48af-9d45-8d56b6a12e75",
                  "fullPath" : "MomAuditTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "captionTipStyler" : ""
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
              "fitColumns" : false,
              "autoFitColumns" : false,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : null,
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
              "filterChanged" : null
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
            "host" : "532b068c-4ad3-4666-9abd-4c5482410630",
            "handler" : "RemoveRows"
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
          }, {
            "host" : "c7659c2e-b888-4eb6-9803-ec3645d431b9",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "c7efb104-e694-469d-abed-7fcc10775fa1",
            "handler" : "openDialog"
          }, {
            "host" : "c7bdbe3d-6cb1-4c66-bae4-73818b05c7e2",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "5913f396-2b21-4f04-9981-807ac7fdb258",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "GSTZLIST_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "d98136d2-972f-4db7-87ce-6a4d96701f70",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "eb1599ef-3cd6-48e5-b815-baed2e2071a1",
            "handler" : "toolBarItemClick2"
          } ],
          "code" : "GSTZLIST_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        }, {
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "EditableListController.webcmd",
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "1bb00efc-af39-4677-91fe-b2d5cfbb4ce0",
            "handler" : "openBatchEditDialog"
          }, {
            "host" : "a9d40dce-b60b-45f1-a348-94cb6d94368f",
            "handler" : "Edit"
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
          "events" : [ ],
          "commands" : [ {
            "code" : "Filter1",
            "name" : "filter",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "2ca6f47b-2534-42a3-8089-c2e3745d1ffd",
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
                "id" : "c7efb104-e694-469d-abed-7fcc10775fa1",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"修改工时\",\"areaResponse\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2173",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"Add1\"}",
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
                "id" : "d98136d2-972f-4db7-87ce-6a4d96701f70",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "xxxx1",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "action",
                  "shownName" : "迁移动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "5913f396-2b21-4f04-9981-807ac7fdb258",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "5913f396-2b21-4f04-9981-807ac7fdb258",
                "label" : "GSTZLIST_frm_Controller",
                "name" : "工时调整列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-view",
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
                "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
                "label" : "View1",
                "name" : "在新页签中查看数据",
                "handlerName" : "View",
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
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-dur7",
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
                "id" : "c7bdbe3d-6cb1-4c66-bae4-73818b05c7e2",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"areaResponse\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2173",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"Edit1\"}",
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
                "id" : "eb1599ef-3cd6-48e5-b815-baed2e2071a1",
                "label" : "rootviewmodeltoolBarItemClick21",
                "name" : "删除点击事件21",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "5913f396-2b21-4f04-9981-807ac7fdb258",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "5913f396-2b21-4f04-9981-807ac7fdb258",
                "label" : "GSTZLIST_frm_Controller",
                "name" : "工时调整列表_frm_Controller"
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
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
          "id" : "GSTZWH-0uqs-component",
          "uri" : "bad445a0-e98f-442e-aa2f-ac24c666ff00",
          "name" : "工时调整维护",
          "code" : "GSTZWH",
          "fileName" : "GSTZWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveClick",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_2173",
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