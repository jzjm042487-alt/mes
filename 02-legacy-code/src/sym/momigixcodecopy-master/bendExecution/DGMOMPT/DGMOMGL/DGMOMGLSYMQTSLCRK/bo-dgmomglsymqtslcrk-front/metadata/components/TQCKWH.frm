{
  "Header" : {
    "Code" : "TQCKWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
    "CertId" : null,
    "Name" : "其他出库维护",
    "FileName" : "TQCKWH.frm",
    "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "f91f95f6-c0ef-46fb-8a26-a89cbf29becb",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4adeb9ec-cfc6-4ffd-9705-8d88773cbf6b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
      "Code" : "TQCKWH.frm",
      "Name" : "TQCKWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "f91f95f6-c0ef-46fb-8a26-a89cbf29becb",
    "Contents" : {
      "module" : {
        "id" : "TQCKWH",
        "code" : "TQCKWH",
        "name" : "其他出库维护",
        "caption" : "其他出库维护",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-07-05T08:35:46.635Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "2315cee1-7381-4fb3-8382-bf889be750bc",
          "eapiCode" : "TQCKWH_frm",
          "eapiName" : "其他出库维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "code" : "TQCKWH_frm",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : true,
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "ID",
                "id" : "15e624ac-a8a9-45e5-b684-003c514d7e60",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "originalId" : "15e624ac-a8a9-45e5-b684-003c514d7e60",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "Version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "code" : "Version",
                "id" : "933c9a68-e9fd-440f-a1ad-2457bddb1121",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "originalId" : "933c9a68-e9fd-440f-a1ad-2457bddb1121",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomNumber",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomNumber",
                "id" : "bf915071-abc7-4ce6-b218-fc16e213369b",
                "label" : "momNumber",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber",
                "originalId" : "bf915071-abc7-4ce6-b218-fc16e213369b",
                "name" : "单据编号"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomDocumentTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "code" : "MomDocumentTime",
                "id" : "a65bac13-1b03-4b62-8cf9-19f54f6b43e4",
                "label" : "momDocumentTime",
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime",
                "originalId" : "a65bac13-1b03-4b62-8cf9-19f54f6b43e4",
                "name" : "单据时间"
              }, {
                "$type" : "ComplexField",
                "path" : "MomWarehouse",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouse.MomWarehouse",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomWarehouse",
                    "id" : "4436edb0-d0ff-41f6-ad68-d0905bd03e76",
                    "label" : "momWarehouse",
                    "bindingField" : "momWarehouse",
                    "bindingPath" : "momWarehouse.momWarehouse",
                    "originalId" : "4436edb0-d0ff-41f6-ad68-d0905bd03e76",
                    "name" : "出入库仓库"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouse.MomWarehouse_MomWarehouseName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseName",
                    "id" : "10075109-ac0e-44ee-b6ac-05824557d342",
                    "label" : "momWarehouse_MomWarehouseName",
                    "bindingField" : "momWarehouse_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouse.momWarehouse_MomWarehouseName",
                    "originalId" : "10075109-ac0e-44ee-b6ac-05824557d342",
                    "name" : "仓库名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWarehouse",
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX4436"
                },
                "code" : "MomWarehouse",
                "id" : "d57e8db2-265c-4e63-b03b-ad60ade6b4aa",
                "label" : "momWarehouse",
                "bindingField" : "momWarehouse",
                "bindingPath" : "momWarehouse",
                "originalId" : "d57e8db2-265c-4e63-b03b-ad60ade6b4aa",
                "name" : "出入库仓库"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomDocumentStatus",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 255,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "存草稿",
                    "value" : "0"
                  }, {
                    "name" : "已完成",
                    "value" : "1"
                  }, {
                    "name" : "已红冲",
                    "value" : "2"
                  }, {
                    "name" : "待出库",
                    "value" : "3"
                  }, {
                    "name" : "待入库",
                    "value" : "4"
                  }, {
                    "name" : "借出待还回",
                    "value" : "5"
                  }, {
                    "name" : "借入待还回",
                    "value" : "6"
                  }, {
                    "name" : "已出库待收货",
                    "value" : "7"
                  } ]
                },
                "code" : "MomDocumentStatus",
                "id" : "1d638982-51d9-4927-a0cf-55b6de67e305",
                "label" : "momDocumentStatus",
                "bindingField" : "momDocumentStatus",
                "bindingPath" : "momDocumentStatus",
                "originalId" : "1d638982-51d9-4927-a0cf-55b6de67e305",
                "name" : "单据状态"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomHandledBy",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomHandledBy",
                "id" : "fc8dbef5-0afb-4c41-b382-e0de65687b71",
                "label" : "momHandledBy",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy",
                "originalId" : "fc8dbef5-0afb-4c41-b382-e0de65687b71",
                "name" : "经手人"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomJobNumber",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomJobNumber",
                "id" : "aab3d5cd-51bb-49eb-9b89-c8e47cd221e0",
                "label" : "momJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "originalId" : "aab3d5cd-51bb-49eb-9b89-c8e47cd221e0",
                "name" : "工号"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomApplicant",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomApplicant",
                "id" : "7166b0e7-cf4d-4316-a2e7-c533fba2e953",
                "label" : "momApplicant",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant",
                "originalId" : "7166b0e7-cf4d-4316-a2e7-c533fba2e953",
                "name" : "申请人"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomAssignmentGroup",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomAssignmentGroup",
                "id" : "4fd571d3-f774-4c65-bd52-099b7d7a8bdd",
                "label" : "momAssignmentGroup",
                "bindingField" : "momAssignmentGroup",
                "bindingPath" : "momAssignmentGroup",
                "originalId" : "4fd571d3-f774-4c65-bd52-099b7d7a8bdd",
                "name" : "所属作业组"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomDocumentType",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "申领入库",
                    "value" : "0"
                  }, {
                    "name" : "申领出库",
                    "value" : "1"
                  }, {
                    "name" : "退库",
                    "value" : "2"
                  }, {
                    "name" : "借出",
                    "value" : "3"
                  }, {
                    "name" : "借入",
                    "value" : "4"
                  }, {
                    "name" : "报损",
                    "value" : "5"
                  }, {
                    "name" : "报溢",
                    "value" : "6"
                  }, {
                    "name" : "其他入库",
                    "value" : "7"
                  }, {
                    "name" : "其他出库",
                    "value" : "8"
                  }, {
                    "name" : "转运",
                    "value" : "9"
                  } ]
                },
                "code" : "MomDocumentType",
                "id" : "9ef40d24-3d55-47d4-a16a-084a7563c169",
                "label" : "momDocumentType",
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType",
                "originalId" : "9ef40d24-3d55-47d4-a16a-084a7563c169",
                "name" : "单据类型"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomComponentDrawing",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomComponentDrawing",
                "id" : "c72c523b-7a8e-4bfd-a44c-fdd1d3ff5db1",
                "label" : "momComponentDrawing",
                "bindingField" : "momComponentDrawing",
                "bindingPath" : "momComponentDrawing",
                "originalId" : "c72c523b-7a8e-4bfd-a44c-fdd1d3ff5db1",
                "name" : "部件图号"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomProcessName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomProcessName",
                "id" : "f9c122bf-1e2c-4c7e-8919-2f5df8eed043",
                "label" : "momProcessName",
                "bindingField" : "momProcessName",
                "bindingPath" : "momProcessName",
                "originalId" : "f9c122bf-1e2c-4c7e-8919-2f5df8eed043",
                "name" : "工序名称"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy1",
                "id" : "7def5875-7cca-4e72-8a6e-8facc69ef779",
                "label" : "momBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "originalId" : "7def5875-7cca-4e72-8a6e-8facc69ef779",
                "name" : "备用字段1"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy2",
                "id" : "9263950d-cce3-4c3d-8bfc-ab0625693a3b",
                "label" : "momBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "originalId" : "9263950d-cce3-4c3d-8bfc-ab0625693a3b",
                "name" : "备用字段2"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy3",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy3",
                "id" : "3cea402c-2ba3-4c20-aa67-ccbb434bd98b",
                "label" : "momBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "originalId" : "3cea402c-2ba3-4c20-aa67-ccbb434bd98b",
                "name" : "备用字段3"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy4",
                "id" : "14175af3-c897-4122-a46c-f7a83376bdf9",
                "label" : "momBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "originalId" : "14175af3-c897-4122-a46c-f7a83376bdf9",
                "name" : "备用字段4"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy5",
                "id" : "8b526d04-490b-4986-a0b5-22f2f7300b87",
                "label" : "momBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "originalId" : "8b526d04-490b-4986-a0b5-22f2f7300b87",
                "name" : "备用字段5"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy6",
                "id" : "ee9a7c44-d5f5-4d5c-b4b2-dbd849271517",
                "label" : "momBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "originalId" : "ee9a7c44-d5f5-4d5c-b4b2-dbd849271517",
                "name" : "备用字段6"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy7",
                "id" : "b2aeb6ed-8c53-4bb2-a942-01032659ed44",
                "label" : "momBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "originalId" : "b2aeb6ed-8c53-4bb2-a942-01032659ed44",
                "name" : "备用字段7"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy8",
                "id" : "3591c6d3-7ea7-4116-96cb-5940b306ccca",
                "label" : "momBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "originalId" : "3591c6d3-7ea7-4116-96cb-5940b306ccca",
                "name" : "备用字段8"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy9",
                "id" : "f03006db-2ad1-4411-886c-23a1bb3c10fc",
                "label" : "momBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "originalId" : "f03006db-2ad1-4411-886c-23a1bb3c10fc",
                "name" : "备用字段9"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBy10",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBy10",
                "id" : "9b760940-9e78-4a22-b3d7-673263dbadd3",
                "label" : "momBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "originalId" : "9b760940-9e78-4a22-b3d7-673263dbadd3",
                "name" : "备用字段10"
              }, {
                "$type" : "ComplexField",
                "path" : "MomCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.CreatedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "code" : "CreatedBy",
                    "id" : "3ec56f25-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.CreatedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "CreatedOn",
                    "id" : "3ec56f25-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.LastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "code" : "LastChangedBy",
                    "id" : "3ec56f25-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.LastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "LastChangedOn",
                    "id" : "3ec56f25-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo3ec5",
                  "displayName" : "更新信息"
                },
                "code" : "MomCreateEdit",
                "id" : "3ec56f25-c595-4fe8-9a1a-18a765d87760",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "originalId" : "3ec56f25-c595-4fe8-9a1a-18a765d87760",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomlsAbandon",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "code" : "MomlsAbandon",
                "id" : "e6c199c2-6cff-4405-8e5b-ccb4dd2c1248",
                "label" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "originalId" : "e6c199c2-6cff-4405-8e5b-ccb4dd2c1248",
                "name" : "是否弃用(0:否，1: 是)"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "code" : "MomDataState",
                "id" : "70e7f0a9-0315-4c48-b79d-cb2646680a13",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "originalId" : "70e7f0a9-0315-4c48-b79d-cb2646680a13",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "Workshopld",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "Workshopld",
                "id" : "43dd380f-4c89-40a4-9fb6-b18d2171ed5a",
                "label" : "workshopld",
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld",
                "originalId" : "43dd380f-4c89-40a4-9fb6-b18d2171ed5a",
                "name" : "数据所属车间"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomNotes",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "code" : "MomNotes",
                "id" : "246914f6-d92e-41a5-9278-0dc8366adcaf",
                "label" : "momNotes",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes",
                "originalId" : "246914f6-d92e-41a5-9278-0dc8366adcaf",
                "name" : "备注"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomIssuedBy",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomIssuedBy",
                "id" : "11b32673-4683-4681-8d3d-08c948657fc0",
                "label" : "momIssuedBy",
                "bindingField" : "momIssuedBy",
                "bindingPath" : "momIssuedBy",
                "originalId" : "11b32673-4683-4681-8d3d-08c948657fc0",
                "name" : "发放人"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomWarehouseName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomWarehouseName",
                "id" : "f3a64d70-7399-4211-bd86-aaf6f533672e",
                "label" : "momWarehouseName",
                "bindingField" : "momWarehouseName",
                "bindingPath" : "momWarehouseName",
                "originalId" : "f3a64d70-7399-4211-bd86-aaf6f533672e",
                "name" : "出入库仓库名称"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBorrowAndLendUnits",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomBorrowAndLendUnits",
                "id" : "aafb69eb-3c05-4fa7-8487-9b982611f85c",
                "label" : "momBorrowAndLendUnits",
                "bindingField" : "momBorrowAndLendUnits",
                "bindingPath" : "momBorrowAndLendUnits",
                "originalId" : "aafb69eb-3c05-4fa7-8487-9b982611f85c",
                "name" : "借出入单位id"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomBorrowAndLendUnitsName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "MomBorrowAndLendUnitsName",
                "id" : "dd4d5b10-87b2-4ee5-b6c6-dd65e36783b2",
                "label" : "momBorrowAndLendUnitsName",
                "bindingField" : "momBorrowAndLendUnitsName",
                "bindingPath" : "momBorrowAndLendUnitsName",
                "originalId" : "dd4d5b10-87b2-4ee5-b6c6-dd65e36783b2",
                "name" : "借出入单位名称"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomReportLossesType",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "盘点报废",
                    "value" : "0"
                  }, {
                    "name" : "盘点报溢",
                    "value" : "1"
                  }, {
                    "name" : "超期报废",
                    "value" : "2"
                  }, {
                    "name" : "正常报溢",
                    "value" : "3"
                  }, {
                    "name" : "正常报损",
                    "value" : "4"
                  }, {
                    "name" : "烘干超次",
                    "value" : "5"
                  }, {
                    "name" : "复检不合格",
                    "value" : "6"
                  }, {
                    "name" : "其他原因",
                    "value" : "7"
                  } ]
                },
                "code" : "MomReportLossesType",
                "id" : "dc09d7e4-fca3-4c7d-af2f-b9524bdb2a86",
                "label" : "momReportLossesType",
                "bindingField" : "momReportLossesType",
                "bindingPath" : "momReportLossesType",
                "originalId" : "dc09d7e4-fca3-4c7d-af2f-b9524bdb2a86",
                "name" : "报损类型"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "MomReviewer",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "code" : "MomReviewer",
                "id" : "214548cb-c508-4093-8e95-9522a5dce097",
                "label" : "momReviewer",
                "bindingField" : "momReviewer",
                "bindingPath" : "momReviewer",
                "originalId" : "214548cb-c508-4093-8e95-9522a5dce097",
                "name" : "审核人"
              } ],
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : true,
                    "path" : "ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "id" : "f1c14138-0e18-4d92-8036-fb6ed3f7e755",
                    "label" : "id",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "originalId" : "f1c14138-0e18-4d92-8036-fb6ed3f7e755",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : true,
                    "path" : "ParentID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ParentID",
                    "id" : "f01ac309-af15-45cc-acfd-041eb4aa521b",
                    "label" : "parentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "originalId" : "f01ac309-af15-45cc-acfd-041eb4aa521b",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomMaterialId",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "code" : "MomMaterialId",
                        "id" : "183d1841-dec5-4f54-ac67-ecec83d1a10f",
                        "label" : "momMaterialId",
                        "bindingField" : "momMaterialId",
                        "bindingPath" : "momMaterialId.momMaterialId",
                        "originalId" : "183d1841-dec5-4f54-ac67-ecec83d1a10f",
                        "name" : "物料id"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomMaterialCode",
                        "id" : "c4f0e408-5079-4565-839d-c1c4cbfeb8ee",
                        "label" : "momMaterialId_MomMaterialCode",
                        "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                        "originalId" : "c4f0e408-5079-4565-839d-c1c4cbfeb8ee",
                        "name" : "物料编码"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomMaterialName",
                        "id" : "67d04585-0ec7-4b0d-adff-1643f2732140",
                        "label" : "momMaterialId_MomMaterialName",
                        "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                        "originalId" : "67d04585-0ec7-4b0d-adff-1643f2732140",
                        "name" : "物料名称"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId_MomMark",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomMark",
                        "id" : "b0466668-b067-4d61-8187-de3653be8961",
                        "label" : "momMaterialId_MomMark",
                        "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                        "originalId" : "b0466668-b067-4d61-8187-de3653be8961",
                        "name" : "牌号"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomSpecifications",
                        "id" : "971e63b3-5583-466a-8755-22c6834b89b9",
                        "label" : "momMaterialId_MomSpecifications",
                        "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                        "originalId" : "971e63b3-5583-466a-8755-22c6834b89b9",
                        "name" : "规格"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                        "type" : {
                          "$type" : "EnumType",
                          "valueType" : {
                            "$type" : "StringType",
                            "displayName" : "字符串",
                            "length" : 36,
                            "name" : "String"
                          },
                          "displayName" : "枚举",
                          "name" : "Enum",
                          "enumValues" : [ {
                            "name" : "否",
                            "value" : "0"
                          }, {
                            "name" : "是",
                            "value" : "1"
                          } ]
                        },
                        "code" : "MomIsSpecialUse",
                        "id" : "246eea50-cb37-464d-aee9-980ddfa817ca",
                        "label" : "momMaterialId_MomIsSpecialUse",
                        "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                        "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                        "originalId" : "246eea50-cb37-464d-aee9-980ddfa817ca",
                        "name" : "是否专用"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomMaterialId.MomMaterialId_MomUnit",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "code" : "MomUnit",
                        "id" : "f8cfd1ad-2de7-438f-aa77-5ae58b5a4c2e",
                        "label" : "momMaterialId_MomUnit",
                        "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                        "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                        "originalId" : "f8cfd1ad-2de7-438f-aa77-5ae58b5a4c2e",
                        "name" : "单位"
                      } ],
                      "entities" : [ ],
                      "primary" : "momMaterialId",
                      "displayName" : "基础数据维护",
                      "name" : "DGMOMGLLJJCKGLJCSJWH183d"
                    },
                    "code" : "MomMaterialId",
                    "id" : "bd7d2ac4-38bb-486a-8778-a4f696d59af9",
                    "label" : "momMaterialId",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId",
                    "originalId" : "bd7d2ac4-38bb-486a-8778-a4f696d59af9",
                    "name" : "物料id"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomQuantity",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "MomQuantity",
                    "id" : "5274269d-4219-4c74-9e53-f478c81b6a91",
                    "label" : "momQuantity",
                    "bindingField" : "momQuantity",
                    "bindingPath" : "momQuantity",
                    "originalId" : "5274269d-4219-4c74-9e53-f478c81b6a91",
                    "name" : "出入库数量"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomGoodsAllocation",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomGoodsAllocation.MomGoodsAllocation",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "code" : "MomGoodsAllocation",
                        "id" : "caeaab20-b8ee-4045-b82e-9725a014aca2",
                        "label" : "momGoodsAllocation",
                        "bindingField" : "momGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                        "originalId" : "caeaab20-b8ee-4045-b82e-9725a014aca2",
                        "name" : "出入库货位"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomGoodsAllocation",
                        "id" : "b4295bf3-60f7-43a3-9177-eb77a98f5d20",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                        "originalId" : "b4295bf3-60f7-43a3-9177-eb77a98f5d20",
                        "name" : "货位"
                      } ],
                      "entities" : [ ],
                      "primary" : "momGoodsAllocation",
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXCaea"
                    },
                    "code" : "MomGoodsAllocation",
                    "id" : "389f6bf9-e671-416c-aab7-f8ed31ee3745",
                    "label" : "momGoodsAllocation",
                    "bindingField" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation",
                    "originalId" : "389f6bf9-e671-416c-aab7-f8ed31ee3745",
                    "name" : "出入库货位"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWorkOrderRemarks",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 4000,
                      "name" : "String"
                    },
                    "code" : "MomWorkOrderRemarks",
                    "id" : "2b76e3ac-e6b2-44ee-a52d-38223dddbc48",
                    "label" : "momWorkOrderRemarks",
                    "bindingField" : "momWorkOrderRemarks",
                    "bindingPath" : "momWorkOrderRemarks",
                    "originalId" : "2b76e3ac-e6b2-44ee-a52d-38223dddbc48",
                    "name" : "备注"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomAvailableStock",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "MomAvailableStock",
                    "id" : "f5435f6e-8fb7-4f6b-af00-d2a34cafc23f",
                    "label" : "momAvailableStock",
                    "bindingField" : "momAvailableStock",
                    "bindingPath" : "momAvailableStock",
                    "originalId" : "f5435f6e-8fb7-4f6b-af00-d2a34cafc23f",
                    "name" : "可用库存"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy1",
                    "id" : "61742e5d-c45b-4934-83cd-117d3a8603bd",
                    "label" : "momBy1",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "originalId" : "61742e5d-c45b-4934-83cd-117d3a8603bd",
                    "name" : "备用字段1"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy2",
                    "id" : "f6138fa5-6141-4722-81b6-5e189eb088e7",
                    "label" : "momBy2",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "originalId" : "f6138fa5-6141-4722-81b6-5e189eb088e7",
                    "name" : "备用字段2"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy3",
                    "id" : "e590e175-dd43-4c63-ae1e-bafeefae005f",
                    "label" : "momBy3",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "originalId" : "e590e175-dd43-4c63-ae1e-bafeefae005f",
                    "name" : "备用字段3"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy4",
                    "id" : "1419fa3a-63b2-4425-a24b-18d9e3e2169e",
                    "label" : "momBy4",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "originalId" : "1419fa3a-63b2-4425-a24b-18d9e3e2169e",
                    "name" : "备用字段4"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy5",
                    "id" : "c50572c2-e031-4fbe-947c-65a24fd07572",
                    "label" : "momBy5",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "originalId" : "c50572c2-e031-4fbe-947c-65a24fd07572",
                    "name" : "备用字段5"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy6",
                    "id" : "d9df12ad-3f0e-4a76-8216-74ae6294b335",
                    "label" : "momBy6",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "originalId" : "d9df12ad-3f0e-4a76-8216-74ae6294b335",
                    "name" : "备用字段6"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy7",
                    "id" : "e60eccb1-a205-481a-8a87-7fb0500368a2",
                    "label" : "momBy7",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "originalId" : "e60eccb1-a205-481a-8a87-7fb0500368a2",
                    "name" : "备用字段7"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy8",
                    "id" : "7772ee60-e796-4c65-a752-81ac25ff445c",
                    "label" : "momBy8",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "originalId" : "7772ee60-e796-4c65-a752-81ac25ff445c",
                    "name" : "备用字段8"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy9",
                    "id" : "2c0bd3dd-ad98-4dbc-a3c7-55d244e75012",
                    "label" : "momBy9",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "originalId" : "2c0bd3dd-ad98-4dbc-a3c7-55d244e75012",
                    "name" : "备用字段9"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBy10",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomBy10",
                    "id" : "acb3b625-8ce3-44a8-82e9-3ed7217a17a0",
                    "label" : "momBy10",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "originalId" : "acb3b625-8ce3-44a8-82e9-3ed7217a17a0",
                    "name" : "备用字段10"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomCreateEdit",
                    "type" : {
                      "$type" : "ObjectType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomCreateEdit.CreatedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "code" : "CreatedBy",
                        "id" : "26c67415-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "name" : "创建人"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomCreateEdit.CreatedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "code" : "CreatedOn",
                        "id" : "26c67415-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomCreateEdit.LastChangedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "code" : "LastChangedBy",
                        "id" : "26c67415-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "name" : "最后修改人"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomCreateEdit.LastChangedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "code" : "LastChangedOn",
                        "id" : "26c67415-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "name" : "最后修改时间"
                      } ],
                      "name" : "AdministrativeInfo26c6",
                      "displayName" : "更新信息"
                    },
                    "code" : "MomCreateEdit",
                    "id" : "26c67415-365d-4ffb-b64a-15b20b81e734",
                    "label" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "originalId" : "26c67415-365d-4ffb-b64a-15b20b81e734",
                    "name" : "数据新增和更新的人和时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomlsAbandon",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "code" : "MomlsAbandon",
                    "id" : "0592c51b-b342-4851-a2cb-cc4aa14e11d2",
                    "label" : "momlsAbandon",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "originalId" : "0592c51b-b342-4851-a2cb-cc4aa14e11d2",
                    "name" : "是否弃用(0:否，1: 是)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDataState",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "有效",
                        "value" : "0"
                      }, {
                        "name" : "无效",
                        "value" : "1"
                      } ]
                    },
                    "code" : "MomDataState",
                    "id" : "ce06273d-e3b1-423a-9db7-f830b3e31628",
                    "label" : "momDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "originalId" : "ce06273d-e3b1-423a-9db7-f830b3e31628",
                    "name" : "数据状态(0:有效，1:无效)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "Workshopld",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "Workshopld",
                    "id" : "35cfd16c-385f-452a-8344-66cfaa9cef8b",
                    "label" : "workshopld",
                    "bindingField" : "workshopld",
                    "bindingPath" : "workshopld",
                    "originalId" : "35cfd16c-385f-452a-8344-66cfaa9cef8b",
                    "name" : "数据所属车间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomRedRush",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "未红冲",
                        "value" : "0"
                      }, {
                        "name" : "被红冲",
                        "value" : "1"
                      }, {
                        "name" : "已红冲",
                        "value" : "2"
                      } ]
                    },
                    "code" : "MomRedRush",
                    "id" : "113009b7-fe46-4746-b04f-c78c7b4f6887",
                    "label" : "momRedRush",
                    "bindingField" : "momRedRush",
                    "bindingPath" : "momRedRush",
                    "originalId" : "113009b7-fe46-4746-b04f-c78c7b4f6887",
                    "name" : "是否红冲"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBorrowedAndReturned",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "MomBorrowedAndReturned",
                    "id" : "d41bb63f-f2d7-46a4-8413-90789ef384af",
                    "label" : "momBorrowedAndReturned",
                    "bindingField" : "momBorrowedAndReturned",
                    "bindingPath" : "momBorrowedAndReturned",
                    "originalId" : "d41bb63f-f2d7-46a4-8413-90789ef384af",
                    "name" : "借出已还回"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBorrowedButNotReturned",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "MomBorrowedButNotReturned",
                    "id" : "86dda110-3601-4f11-a22a-34bd7b082593",
                    "label" : "momBorrowedButNotReturned",
                    "bindingField" : "momBorrowedButNotReturned",
                    "bindingPath" : "momBorrowedButNotReturned",
                    "originalId" : "86dda110-3601-4f11-a22a-34bd7b082593",
                    "name" : "借出未还回"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomGoodsAllocationName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomGoodsAllocationName",
                    "id" : "ff85c0c6-574d-412a-8315-559e78bff5f2",
                    "label" : "momGoodsAllocationName",
                    "bindingField" : "momGoodsAllocationName",
                    "bindingPath" : "momGoodsAllocationName",
                    "originalId" : "ff85c0c6-574d-412a-8315-559e78bff5f2",
                    "name" : "出入库货位名称"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomReservoirAreaName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomReservoirAreaName",
                    "id" : "91f819a2-bda0-45ee-8002-ab7b1a12d948",
                    "label" : "momReservoirAreaName",
                    "bindingField" : "momReservoirAreaName",
                    "bindingPath" : "momReservoirAreaName",
                    "originalId" : "91f819a2-bda0-45ee-8002-ab7b1a12d948",
                    "name" : "出入库库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomInOrOutBoundTime",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "MomInOrOutBoundTime",
                    "id" : "222e9994-be57-459e-8352-e6c4b247fa41",
                    "label" : "momInOrOutBoundTime",
                    "bindingField" : "momInOrOutBoundTime",
                    "bindingPath" : "momInOrOutBoundTime",
                    "originalId" : "222e9994-be57-459e-8352-e6c4b247fa41",
                    "name" : "出入库时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomInspectionCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomInspectionCode",
                    "id" : "694b0801-f8be-4933-8bd7-f9f7273f016a",
                    "label" : "momInspectionCode",
                    "bindingField" : "momInspectionCode",
                    "bindingPath" : "momInspectionCode",
                    "originalId" : "694b0801-f8be-4933-8bd7-f9f7273f016a",
                    "name" : "检验编码"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomLendTime",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "code" : "MomLendTime",
                    "id" : "38801099-cd42-4306-bd5a-daa5063117ab",
                    "label" : "momLendTime",
                    "bindingField" : "momLendTime",
                    "bindingPath" : "momLendTime",
                    "originalId" : "38801099-cd42-4306-bd5a-daa5063117ab",
                    "name" : "借出时间"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomPeriodValidity",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "MomPeriodValidity",
                    "id" : "653aaf90-b14c-419c-8992-4f1b78f9e272",
                    "label" : "momPeriodValidity",
                    "bindingField" : "momPeriodValidity",
                    "bindingPath" : "momPeriodValidity",
                    "originalId" : "653aaf90-b14c-419c-8992-4f1b78f9e272",
                    "name" : "有效期"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomDeductionsQty",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "MomDeductionsQty",
                    "id" : "b66600e2-01da-414d-a172-3156efc57158",
                    "label" : "momDeductionsQty",
                    "bindingField" : "momDeductionsQty",
                    "bindingPath" : "momDeductionsQty",
                    "originalId" : "b66600e2-01da-414d-a172-3156efc57158",
                    "name" : "扣减数量"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehousingType",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "手动新增",
                        "value" : "0"
                      }, {
                        "name" : "同步新增",
                        "value" : "1"
                      } ]
                    },
                    "code" : "MomWarehousingType",
                    "id" : "0a2f3559-7552-406c-a9b3-eb72b2bbf8ea",
                    "label" : "momWarehousingType",
                    "bindingField" : "momWarehousingType",
                    "bindingPath" : "momWarehousingType",
                    "originalId" : "0a2f3559-7552-406c-a9b3-eb72b2bbf8ea",
                    "name" : "入库类型"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWeldedParts",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "code" : "MomWeldedParts",
                    "id" : "9505fff7-f874-4910-bef8-3483fb8e9f64",
                    "label" : "momWeldedParts",
                    "bindingField" : "momWeldedParts",
                    "bindingPath" : "momWeldedParts",
                    "originalId" : "9505fff7-f874-4910-bef8-3483fb8e9f64",
                    "name" : "焊接部位"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomTranshipmentHW",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomTranshipmentHW.MomTranshipmentHW",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "code" : "MomTranshipmentHW",
                        "id" : "ff672858-88d2-4dc6-95ae-d69ab6f2f55b",
                        "label" : "momTranshipmentHW",
                        "bindingField" : "momTranshipmentHW",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW",
                        "originalId" : "ff672858-88d2-4dc6-95ae-d69ab6f2f55b",
                        "name" : "转运货位"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_ID",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "code" : "ID",
                        "id" : "5b6fea12-18e0-42f4-9990-ef8234bf3222",
                        "label" : "momTranshipmentHW_ID",
                        "bindingField" : "momTranshipmentHW_MomTranshipmentHW_ID",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW_ID",
                        "originalId" : "5b6fea12-18e0-42f4-9990-ef8234bf3222",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_MomGoodsAllocation",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomGoodsAllocation",
                        "id" : "ca8e7175-099f-4091-9bf2-8c59e77c4c41",
                        "label" : "momTranshipmentHW_MomGoodsAllocation",
                        "bindingField" : "momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW_MomGoodsAllocation",
                        "originalId" : "ca8e7175-099f-4091-9bf2-8c59e77c4c41",
                        "name" : "货位"
                      } ],
                      "entities" : [ ],
                      "primary" : "momTranshipmentHW",
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXFF67"
                    },
                    "code" : "MomTranshipmentHW",
                    "id" : "96617598-8036-4fa6-82a9-c785657dc46e",
                    "label" : "momTranshipmentHW",
                    "bindingField" : "momTranshipmentHW",
                    "bindingPath" : "momTranshipmentHW",
                    "originalId" : "96617598-8036-4fa6-82a9-c785657dc46e",
                    "name" : "转运货位"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomTranshipmentKQ",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "code" : "MomTranshipmentKQ",
                        "id" : "2f0c1f0c-b7cb-4eea-99a2-2e49968cb19d",
                        "label" : "momTranshipmentKQ",
                        "bindingField" : "momTranshipmentKQ",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ",
                        "originalId" : "2f0c1f0c-b7cb-4eea-99a2-2e49968cb19d",
                        "name" : "转运库区"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_ID",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "code" : "ID",
                        "id" : "3ddf7c99-38b1-4e60-989a-5bb33b6770c1",
                        "label" : "momTranshipmentKQ_ID",
                        "bindingField" : "momTranshipmentKQ_MomTranshipmentKQ_ID",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ_ID",
                        "originalId" : "3ddf7c99-38b1-4e60-989a-5bb33b6770c1",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_MomReservoirAreaName",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "code" : "MomReservoirAreaName",
                        "id" : "30a809f9-29ea-4879-81e0-3ba8807e0b2e",
                        "label" : "momTranshipmentKQ_MomReservoirAreaName",
                        "bindingField" : "momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ_MomReservoirAreaName",
                        "originalId" : "30a809f9-29ea-4879-81e0-3ba8807e0b2e",
                        "name" : "库区名称"
                      } ],
                      "entities" : [ ],
                      "primary" : "momTranshipmentKQ",
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX2f0c"
                    },
                    "code" : "MomTranshipmentKQ",
                    "id" : "88ba11b5-086d-4dd9-95cc-739a91d34b35",
                    "label" : "momTranshipmentKQ",
                    "bindingField" : "momTranshipmentKQ",
                    "bindingPath" : "momTranshipmentKQ",
                    "originalId" : "88ba11b5-086d-4dd9-95cc-739a91d34b35",
                    "name" : "转运库区"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomJobNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomJobNumber",
                    "id" : "9749537c-bd52-432d-98d8-add447a88f7d",
                    "label" : "momJobNumber",
                    "bindingField" : "momJobNumber",
                    "bindingPath" : "momJobNumber",
                    "originalId" : "9749537c-bd52-432d-98d8-add447a88f7d",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomComponentDrawing",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomComponentDrawing",
                    "id" : "d45c6f8a-2326-4c2f-a0d3-551a6873d126",
                    "label" : "momComponentDrawing",
                    "bindingField" : "momComponentDrawing",
                    "bindingPath" : "momComponentDrawing",
                    "originalId" : "d45c6f8a-2326-4c2f-a0d3-551a6873d126",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomIsSpecialUse",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "code" : "MomIsSpecialUse",
                    "id" : "95bb842d-ee52-4a97-b11e-ab875f97ed37",
                    "label" : "momIsSpecialUse",
                    "bindingField" : "momIsSpecialUse",
                    "bindingPath" : "momIsSpecialUse",
                    "originalId" : "95bb842d-ee52-4a97-b11e-ab875f97ed37",
                    "name" : "是否专用"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomBakingCount",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "code" : "MomBakingCount",
                    "id" : "bd51b3d9-08e8-43e4-bf65-9ebcbd16e1dd",
                    "label" : "momBakingCount",
                    "bindingField" : "momBakingCount",
                    "bindingPath" : "momBakingCount",
                    "originalId" : "bd51b3d9-08e8-43e4-bf65-9ebcbd16e1dd",
                    "name" : "烘焙次数"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomOutboundId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomOutboundId",
                    "id" : "0f4191e3-24d4-42b4-8148-5864d3b5f9bd",
                    "label" : "momOutboundId",
                    "bindingField" : "momOutboundId",
                    "bindingPath" : "momOutboundId",
                    "originalId" : "0f4191e3-24d4-42b4-8148-5864d3b5f9bd",
                    "name" : "出库明细id"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomInitialQty",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "code" : "MomInitialQty",
                    "id" : "313e59b2-07e9-4b4b-96d8-88251cf02d15",
                    "label" : "momInitialQty",
                    "bindingField" : "momInitialQty",
                    "bindingPath" : "momInitialQty",
                    "originalId" : "313e59b2-07e9-4b4b-96d8-88251cf02d15",
                    "name" : "原始出库数量"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "出入库货区",
                    "id" : "746acd5a-0160-4d56-b436-8722e04b320a",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "出入库货区",
                        "id" : "55967889-8d5c-47ea-ac55-5b0904cf0ad3",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea",
                        "code" : "MomReservoirArea",
                        "label" : "momReservoirArea",
                        "originalId" : "55967889-8d5c-47ea-ac55-5b0904cf0ad3",
                        "bindingField" : "momReservoirArea",
                        "bindingPath" : "momReservoirArea.momReservoirArea"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "库区名称",
                        "id" : "8449a5ed-8590-42d1-9bdf-1301f3606f5f",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "originalId" : "8449a5ed-8590-42d1-9bdf-1301f3606f5f",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName"
                      } ],
                      "primary" : "momReservoirArea",
                      "entities" : [ ],
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX5596"
                    },
                    "path" : "MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "originalId" : "746acd5a-0160-4d56-b436-8722e04b320a",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "displayName" : "申领出入库明细",
                  "name" : "LJSLCRKMX"
                },
                "code" : "LJSLCRKMX",
                "id" : "18539e99-5b73-4b45-87b9-d1a7ac4c1eba",
                "label" : "ljslcrkmxs",
                "name" : "申领出入库明细"
              } ],
              "primary" : "id",
              "displayName" : "申领出入库信息",
              "name" : "DGMOMGLLJJCKGLSLCRK"
            },
            "code" : "DGMOMGLLJJCKGLSLCRK",
            "id" : "4dcd0718-4be9-4ba7-8755-2b33efd44f6e",
            "label" : "dgmomglljjckglslcrks",
            "name" : "申领出入库信息"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/TQCKWH_frm",
          "variables" : [ ],
          "id" : "46dd3738-5cfe-4e8a-b95b-77d6afc413df",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "其他出库维护_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "TQCKWH_state_machine",
          "name" : "其他出库维护_frm",
          "uri" : "669a004f-15dc-4635-a26a-f8e5c7263dd4",
          "code" : "TQCKWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ ],
          "stateMachine" : "TQCKWH_state_machine",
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
            "id" : "4135c699-4985-468f-8285-1dfb592cc3ce",
            "code" : "rootviewmodeltabToolbarItemClick1",
            "name" : "按钮点击事件1",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "2900535e-c125-4e1c-a7f2-4f8044d3c025",
            "code" : "rootviewmodeltableAdd1",
            "name" : "明细批量新增数据1",
            "params" : [ ],
            "handlerName" : "tableAdd",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "609d97dd-f2ca-4a37-9a66-53c1a78c6624",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{basic-form-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}",
              "defaultValue" : null
            }, {
              "name" : "ckName",
              "shownName" : "ckName",
              "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}",
              "defaultValue" : null
            }, {
              "name" : "momApplicant",
              "shownName" : "momApplicant",
              "value" : "{DATA~/#{basic-form-component}/momApplicant}",
              "defaultValue" : null
            }, {
              "name" : "bzId",
              "shownName" : "bzId",
              "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}",
              "defaultValue" : null
            }, {
              "name" : "notes",
              "shownName" : "notes",
              "value" : "{DATA~/#{basic-form-component}/momNotes}",
              "defaultValue" : null
            }, {
              "name" : "djsj",
              "shownName" : "djsj",
              "value" : "{DATA~/#{basic-form-component}/momDocumentTime}",
              "defaultValue" : null
            }, {
              "name" : "djlx",
              "shownName" : "djlx",
              "value" : "{DATA~/#{basic-form-component}/momDocumentType}",
              "defaultValue" : null
            } ],
            "handlerName" : "mysave",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "a9bfd87f-51cd-466d-9646-adc6a5047033",
            "code" : "rootviewmodelcuncaogao1",
            "name" : "自定义存草稿1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{basic-form-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}",
              "defaultValue" : null
            }, {
              "name" : "ckName",
              "shownName" : "ckName",
              "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}",
              "defaultValue" : null
            }, {
              "name" : "momApplicant",
              "shownName" : "momApplicant",
              "value" : "{DATA~/#{basic-form-component}/momApplicant}",
              "defaultValue" : null
            }, {
              "name" : "bzId",
              "shownName" : "bzId",
              "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}",
              "defaultValue" : null
            }, {
              "name" : "notes",
              "shownName" : "notes",
              "value" : "{DATA~/#{basic-form-component}/momNotes}",
              "defaultValue" : null
            }, {
              "name" : "djsj",
              "shownName" : "djsj",
              "value" : "{DATA~/#{basic-form-component}/momDocumentTime}",
              "defaultValue" : null
            }, {
              "name" : "djlx",
              "shownName" : "djlx",
              "value" : "{DATA~/#{basic-form-component}/momDocumentType}",
              "defaultValue" : null
            } ],
            "handlerName" : "cuncaogao",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4ab5f239-fc5f-409a-8886-f764234b050b",
            "code" : "rootviewmodelcopy1",
            "name" : "复制1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "copy",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1052c3b0-6804-43e7-bc61-92ea9e25c9b7",
            "code" : "rootviewmodelmyload11",
            "name" : "初始化默认仓库1",
            "params" : [ ],
            "handlerName" : "myload1",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "6027ce4d-97f5-433f-bef1-9a19c3431de6",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4de80f57-ac77-4946-bd57-03eec2be415a",
            "code" : "rootviewmodelClose2",
            "name" : "关闭2",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "44618442-12c4-4949-869d-54f0a2063171",
            "code" : "addlisttableinfo",
            "name" : "基础数据物料信息添加",
            "type" : "Array",
            "category" : "locale"
          }, {
            "id" : "56b30932-ebcc-4e4d-9950-0c3ac4fa0987",
            "code" : "ckId",
            "name" : "ckId",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ {
            "type" : "Form",
            "id" : "bf915071-abc7-4ce6-b218-fc16e213369b",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "10075109-ac0e-44ee-b6ac-05824557d342",
            "fieldName" : "momWarehouse_MomWarehouse_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLLJJCKGLSLCRK.momWarehouse_MomWarehouse_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWarehouseName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWarehouse.momWarehouse','momWarehouseName':'momWarehouse.momWarehouse_MomWarehouseName'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "4fd571d3-f774-4c65-bd52-099b7d7a8bdd",
            "fieldName" : "momAssignmentGroup",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLLJJCKGLSLCRK.momAssignmentGroup",
                  "displayName" : "班组帮助hqy",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momTeamName",
                "textField" : "momTeamName",
                "displayType" : "List",
                "mapFields" : "{'momTeamName':'momAssignmentGroup'}",
                "helpId" : "012e4902-252b-4b36-b273-b2958b514906"
              },
              "name" : "所属作业组",
              "require" : false,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "9ef40d24-3d55-47d4-a16a-084a7563c169",
            "fieldName" : "momDocumentType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "enumValues" : [ {
                  "name" : "其他出库",
                  "value" : "8"
                }, {
                  "value" : "9",
                  "name" : "其他车间出库"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "246914f6-d92e-41a5-9278-0dc8366adcaf",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "MultiTextBox"
              },
              "name" : "备注",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "a65bac13-1b03-4b62-8cf9-19f54f6b43e4",
            "fieldName" : "momDocumentTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "7166b0e7-cf4d-4316-a2e7-c533fba2e953",
            "fieldName" : "momApplicant",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "申请人",
              "require" : true,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "d844559b-1bf3-4006-a863-6ca5282592e9",
            "code" : "momApplicantLookupPicking",
            "name" : "申请人帮助前事件",
            "params" : [ {
              "name" : "groupid",
              "shownName" : "groupid",
              "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}",
              "defaultValue" : null
            }, {
              "name" : "type",
              "shownName" : "type",
              "value" : "{DATA~/#{basic-form-component}/momDocumentType}",
              "defaultValue" : null
            } ],
            "handlerName" : "momApplicantLookupPicking",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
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
          "id" : "ljslcrkmx-component-viewmodel",
          "code" : "ljslcrkmx-component-viewmodel",
          "name" : "申领出入库明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "c4f0e408-5079-4565-839d-c1c4cbfeb8ee",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "物料编码",
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "67d04585-0ec7-4b0d-adff-1643f2732140",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName",
                  "displayName" : "库存明细焊材用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momMaterialId.momMaterialId_MomMaterialName",
                "displayType" : "List",
                "mapFields" : "{'momMaterialId.momMaterialId':'momMaterialId.momMaterialId','momMaterialId.momMaterialId_MomMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momMaterialId.momMaterialId_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momMaterialId.momMaterialId_MomMark','id':'momBy9,momOutboundId','momMaterialId.momMaterialId_MomUnit':'momMaterialId.momMaterialId_MomUnit','momInspectionCode':'momInspectionCode','momBakingCount':'momBakingCount','momIsSpecialUse':'momIsSpecialUse','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaId.momReservoirAreaId':'momReservoirArea.momReservoirArea','momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momPeriodValidity':'momPeriodValidity','momPhysicallnventory':'momBy1'}",
                "helpId" : "78b01015-300d-469b-8cbe-7b841fc3569a"
              },
              "name" : "物料名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "b0466668-b067-4d61-8187-de3653be8961",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "971e63b3-5583-466a-8755-22c6834b89b9",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f8cfd1ad-2de7-438f-aa77-5ae58b5a4c2e",
            "fieldName" : "momMaterialId_MomMaterialId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5274269d-4219-4c74-9e53-f478c81b6a91",
            "fieldName" : "momQuantity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "name" : "出库数量"
            }
          }, {
            "type" : "Form",
            "id" : "b4295bf3-60f7-43a3-9177-eb77a98f5d20",
            "fieldName" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "货位",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2b76e3ac-e6b2-44ee-a52d-38223dddbc48",
            "fieldName" : "momWorkOrderRemarks",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "694b0801-f8be-4933-8bd7-f9f7273f016a",
            "fieldName" : "momInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "653aaf90-b14c-419c-8992-4f1b78f9e272",
            "fieldName" : "momPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "95bb842d-ee52-4a97-b11e-ab875f97ed37",
            "fieldName" : "momIsSpecialUse",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "valueChanging" : null,
            "valueChanged" : null,
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bd51b3d9-08e8-43e4-bf65-9ebcbd16e1dd",
            "fieldName" : "momBakingCount",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "9749537c-bd52-432d-98d8-add447a88f7d",
            "fieldName" : "momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "LJSLCRKMX.momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'momPartsDrawingNumber':'momComponentDrawing','momJobNumber':'momJobNumber'}",
                "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708"
              },
              "name" : "工号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "d45c6f8a-2326-4c2f-a0d3-551a6873d126",
            "fieldName" : "momComponentDrawing",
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
            "id" : "8449a5ed-8590-42d1-9bdf-1301f3606f5f",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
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
            "id" : "61742e5d-c45b-4934-83cd-117d3a8603bd",
            "fieldName" : "momBy1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "实物库存",
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/ljslcrkmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "9a850ff4-c0b4-48d5-898b-7c60abbbd7b4",
            "code" : "ljslcrkmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3d1ba893-5b5e-4e4f-bbb5-2e6eb6ecd8e4",
            "code" : "ljslcrkmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/id}",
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
            "id" : "e32f2042-c969-49cf-8f6f-0534e7042341",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{ljslcrkmx-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "4a81fb89-61c4-4bdf-8502-79bac5adabd6",
            "code" : "momIsSpecialUseFieldValueChanged",
            "name" : "是否专用绑定字段值变化后事件",
            "params" : [ {
              "name" : "sfzy",
              "shownName" : "sfzy",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momIsSpecialUseFieldValueChanged",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "3f70894d-b9a9-4c84-bf2c-251a7a268429",
            "code" : "ljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1",
            "name" : "是否专用绑定字段值变化后事件1",
            "params" : [ {
              "name" : "sfzy",
              "shownName" : "sfzy",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momIsSpecialUseFieldValueChanged",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "c676d9b5-7192-4c99-a89b-b787312e424e",
            "code" : "momIsSpecialUseValueChanged",
            "name" : "是否专用值变化事件",
            "params" : [ {
              "name" : "sfzy",
              "shownName" : "sfzy",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momIsSpecialUseValueChanged",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "f1d2b2a9-fa15-4413-aba1-965e66f15ba4",
            "code" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2",
            "name" : "物料名称绑定字段值变化前事件2",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{root-component}/momWarehouse/momWarehouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "d3462cbd-2fb3-48e7-a024-64f4f1db40d5",
            "code" : "ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21",
            "name" : "物料名称绑定字段值变化前事件21",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{root-component}/momWarehouse/momWarehouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2",
            "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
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
          "onInit" : "rootviewmodelmyload11",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'其他出库维护'}}</h4>"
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelmysave1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-cl1l",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "存草稿",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelcuncaogao1",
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
                      "selected" : "ljslcrkmx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "ljslcrkmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "申领出入库明细",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "ljslcrkmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "ljslcrkmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "ljslcrkmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "ljslcrkmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.ljslcrkmx-component-viewmodel.ljslcrkmxAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "ljslcrkmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.ljslcrkmx-component-viewmodel.rootviewmodelbatchDelete1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-kv7t",
                            "type" : "TabToolbarItem",
                            "title" : "按钮",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "rootviewmodeltabToolbarItemClick1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "titleLength" : 7,
                      "visible" : true,
                      "beforeSelect" : null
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
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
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
          "componentType" : "form-col-4",
          "appearance" : {
            "class" : "f-struct-wrapper"
          },
          "onInit" : "",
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
                "id" : "momNumber_bf915071_7mth",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "单据编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "bf915071-abc7-4ce6-b218-fc16e213369b",
                  "fullPath" : "MomNumber"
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
                "path" : "momNumber",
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
                "id" : "momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouse_MomWarehouse_MomWarehouseName",
                  "field" : "10075109-ac0e-44ee-b6ac-05824557d342",
                  "fullPath" : "MomWarehouse.MomWarehouse_MomWarehouseName"
                },
                "readonly" : false,
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLLJJCKGLSLCRK.momWarehouse_MomWarehouse_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momWarehouseName",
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
                "mapFields" : "{'id':'momWarehouse.momWarehouse','momWarehouseName':'momWarehouse.momWarehouse_MomWarehouseName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 100,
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
                "enableClear" : false,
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
                "path" : "momWarehouse.momWarehouse_MomWarehouseName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momAssignmentGroup_4fd571d3_biuj",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "所属作业组",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssignmentGroup",
                  "field" : "4fd571d3-f774-4c65-bd52-099b7d7a8bdd",
                  "fullPath" : "MomAssignmentGroup"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLLJJCKGLSLCRK.momAssignmentGroup",
                  "displayName" : "班组帮助hqy",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momTeamName",
                "valueField" : "momTeamName",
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
                "mapFields" : "{'momTeamName':'momAssignmentGroup'}",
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
                "editable" : true,
                "enableFullTree" : false,
                "enableClear" : false,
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
                "path" : "momAssignmentGroup",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "012e4902-252b-4b36-b273-b2958b514906",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momApplicant_7166b0e7_2hkv",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "申请人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momApplicant",
                  "field" : "7166b0e7-cf4d-4316-a2e7-c533fba2e953",
                  "fullPath" : "MomApplicant"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momApplicant",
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
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentType_9ef40d24_p014",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "单据类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentType",
                  "field" : "9ef40d24-3d55-47d4-a16a-084a7563c169",
                  "fullPath" : "MomDocumentType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "其他出库",
                  "value" : "8"
                }, {
                  "value" : "9",
                  "name" : "其他车间出库"
                } ],
                "holdPlace" : false,
                "isTextArea" : true,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "idField" : "value",
                "textField" : "name",
                "multiSelect" : false,
                "uri" : "",
                "autoWidth" : true,
                "enableClear" : false,
                "onClear" : null,
                "valueChanged" : null,
                "onShown" : null,
                "onHidden" : null,
                "editable" : false,
                "enableCancelSelected" : false,
                "beforeShow" : null,
                "beforeHide" : null,
                "dataSourceType" : "static",
                "path" : "momDocumentType",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "showDisabledItem" : true,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentTime_a65bac13_u3je",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "单据时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "a65bac13-1b03-4b62-8cf9-19f54f6b43e4",
                  "fullPath" : "MomDocumentTime"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "firstDayOfWeek" : "mo",
                "path" : "momDocumentTime",
                "localizationType" : "DateTime",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momNotes_246914f6_be28",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "246914f6-d92e-41a5-9278-0dc8366adcaf",
                  "fullPath" : "MomNotes"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "maxLength" : 4000,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "editType" : "default",
                "dialogWidth" : 500,
                "dialogHeight" : 400,
                "autoHeight" : false,
                "maxHeight" : 500,
                "enableWordCount" : false,
                "countType" : "surplus",
                "onlyShowInDialog" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "useComments" : false,
                "path" : "momNotes",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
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
              }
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
          "id" : "ljslcrkmx-component",
          "type" : "Component",
          "viewModel" : "ljslcrkmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "ljslcrkmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_ljslcrkmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "ljslcrkmxs",
              "fields" : [ {
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "67d04585-0ec7-4b0d-adff-1643f2732140",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "field" : "67d04585-0ec7-4b0d-adff-1643f2732140",
                    "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName",
                    "displayName" : "库存明细焊材用",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialId.momMaterialId_MomMaterialName",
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
                  "mapFields" : "{'momMaterialId.momMaterialId':'momMaterialId.momMaterialId','momMaterialId.momMaterialId_MomMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momMaterialId.momMaterialId_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momMaterialId.momMaterialId_MomMark','id':'momBy9,momOutboundId','momMaterialId.momMaterialId_MomUnit':'momMaterialId.momMaterialId_MomUnit','momInspectionCode':'momInspectionCode','momBakingCount':'momBakingCount','momIsSpecialUse':'momIsSpecialUse','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaId.momReservoirAreaId':'momReservoirArea.momReservoirArea','momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momPeriodValidity':'momPeriodValidity','momPhysicallnventory':'momBy1'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : true,
                  "maxSearchLength" : 99,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : "ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21",
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : false,
                  "editable" : false,
                  "enableFullTree" : false,
                  "enableClear" : false,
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
                  "path" : "momMaterialId.momMaterialId_MomMaterialName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "78b01015-300d-469b-8cbe-7b841fc3569a",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "c4f0e408-5079-4565-839d-c1c4cbfeb8ee",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "field" : "c4f0e408-5079-4565-839d-c1c4cbfeb8ee",
                    "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momMaterialId.momMaterialId_MomMaterialCode",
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
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialId_MomMaterialId_MomMark_b0466668_4z4d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "b0466668-b067-4d61-8187-de3653be8961",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMark_b0466668_ignu",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMark",
                    "field" : "b0466668-b067-4d61-8187-de3653be8961"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momMaterialId.momMaterialId_MomMark",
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
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomUnit",
                  "field" : "f8cfd1ad-2de7-438f-aa77-5ae58b5a4c2e",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomUnit"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_l2bk",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomUnit",
                    "field" : "f8cfd1ad-2de7-438f-aa77-5ae58b5a4c2e"
                  },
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
                  "path" : "momMaterialId.momMaterialId_MomUnit",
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
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "971e63b3-5583-466a-8755-22c6834b89b9",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomSpecifications_971e63b3_t0n9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "field" : "971e63b3-5583-466a-8755-22c6834b89b9"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momMaterialId.momMaterialId_MomSpecifications",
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
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momInspectionCode_694b0801_w8m2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "694b0801-f8be-4933-8bd7-f9f7273f016a",
                  "fullPath" : "MomInspectionCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionCode_694b0801_57m8",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionCode",
                    "field" : "694b0801-f8be-4933-8bd7-f9f7273f016a"
                  },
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
                  "path" : "momInspectionCode",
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
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPeriodValidity_653aaf90_jzk8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "653aaf90-b14c-419c-8992-4f1b78f9e272",
                  "fullPath" : "MomPeriodValidity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPeriodValidity_653aaf90_0wnm",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPeriodValidity",
                    "field" : "653aaf90-b14c-419c-8992-4f1b78f9e272"
                  },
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
                  "path" : "momPeriodValidity",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                  "type" : "date"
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momBakingCount_bd51b3d9_eljk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "captionTemplate" : null,
                "dataField" : "momBakingCount",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "bd51b3d9-08e8-43e4-bf65-9ebcbd16e1dd",
                  "fullPath" : "MomBakingCount"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBakingCount_bd51b3d9_xzj1",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "烘焙次数",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBakingCount",
                    "field" : "bd51b3d9-08e8-43e4-bf65-9ebcbd16e1dd"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 0,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momBakingCount",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                  "type" : "number",
                  "precision" : 0,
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momBy1_61742e5d_299j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1",
                  "field" : "61742e5d-c45b-4934-83cd-117d3a8603bd",
                  "fullPath" : "MomBy1"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBy1",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBy1_61742e5d_bfj5",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1",
                    "field" : "61742e5d-c45b-4934-83cd-117d3a8603bd",
                    "fullPath" : "MomBy1"
                  },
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
                  "path" : "momBy1",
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
                  "requireControlledByRules" : true,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momQuantity_5274269d_9o56",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库数量",
                "captionTemplate" : null,
                "dataField" : "momQuantity",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momQuantity",
                  "field" : "5274269d-4219-4c74-9e53-f478c81b6a91",
                  "fullPath" : "MomQuantity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momQuantity_5274269d_2ija",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "出库数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momQuantity",
                    "field" : "5274269d-4219-4c74-9e53-f478c81b6a91"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momQuantity",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "b4295bf3-60f7-43a3-9177-eb77a98f5d20",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "b4295bf3-60f7-43a3-9177-eb77a98f5d20",
                    "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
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
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "8449a5ed-8590-42d1-9bdf-1301f3606f5f",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_kncf",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "field" : "8449a5ed-8590-42d1-9bdf-1301f3606f5f",
                    "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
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
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momIsSpecialUse_95bb842d_hq27",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否专用",
                "captionTemplate" : null,
                "dataField" : "momIsSpecialUse",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIsSpecialUse",
                  "field" : "95bb842d-ee52-4a97-b11e-ab875f97ed37",
                  "fullPath" : "MomIsSpecialUse"
                },
                "enumData" : [ {
                  "name" : "否",
                  "value" : "0"
                }, {
                  "name" : "是",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momIsSpecialUse_95bb842d_mtmn",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "是否专用",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momIsSpecialUse",
                    "field" : "95bb842d-ee52-4a97-b11e-ab875f97ed37"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "idField" : "value",
                  "textField" : "name",
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : "momIsSpecialUseValueChanged",
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "path" : "momIsSpecialUse",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "change",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "showDisabledItem" : true,
                  "requireControlledByRules" : true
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
                "colTemplate" : "<span *ngIf=\"ctx.rowData.momIsSpecialUse === '0'\">\r\n   <span class=\"badge-round-danger mr-2\"></span>{{'GridField/momIsSpecialUse_95bb842d_hq27/enumData/0'|lang:lang:'否'}}\r\n</span>\r\n<span *ngIf=\"ctx.rowData.momIsSpecialUse === '1'\">\r\n   <span class=\"badge-round-success mr-2\"></span>{{'GridField/momIsSpecialUse_95bb842d_hq27/enumData/1'|lang:lang:'是'}}\r\n</span>",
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "iconConfigForEnumData" : {
                  "type" : "process",
                  "iconEnumMapping" : {
                    "dangerRound" : "0",
                    "successRound" : "1"
                  }
                },
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momJobNumber_9749537c_pnhq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJobNumber",
                  "field" : "9749537c-bd52-432d-98d8-add447a88f7d",
                  "fullPath" : "MomJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : {
                  "type" : "Expression",
                  "expressionId" : "9749537c-bd52-432d-98d8-add447a88f7d_readonly"
                },
                "dataField" : "momJobNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momJobNumber_9749537c_6arg",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJobNumber",
                    "field" : "9749537c-bd52-432d-98d8-add447a88f7d",
                    "fullPath" : "MomJobNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "LJSLCRKMX.momJobNumber",
                    "displayName" : "生产管理帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momJobNumber",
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
                  "mapFields" : "{'momPartsDrawingNumber':'momComponentDrawing','momJobNumber':'momJobNumber'}",
                  "lookupStyle" : "combolist",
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
                  "path" : "momJobNumber",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momComponentDrawing_d45c6f8a_t3ms",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momComponentDrawing",
                  "field" : "d45c6f8a-2326-4c2f-a0d3-551a6873d126",
                  "fullPath" : "MomComponentDrawing"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : true,
                "dataField" : "momComponentDrawing",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momComponentDrawing_d45c6f8a_bu9y",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件图号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momComponentDrawing",
                    "field" : "d45c6f8a-2326-4c2f-a0d3-551a6873d126",
                    "fullPath" : "MomComponentDrawing"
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
                  "path" : "momComponentDrawing",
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
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momWorkOrderRemarks_2b76e3ac_05ag",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momWorkOrderRemarks",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkOrderRemarks",
                  "field" : "2b76e3ac-e6b2-44ee-a52d-38223dddbc48",
                  "fullPath" : "MomWorkOrderRemarks"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWorkOrderRemarks_2b76e3ac_ek50",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWorkOrderRemarks",
                    "field" : "2b76e3ac-e6b2-44ee-a52d-38223dddbc48"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 4000,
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
                  "path" : "momWorkOrderRemarks",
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
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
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
              "multiSelect" : true,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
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
              "fitColumns" : false,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "(rowData) => {\r\n    return {\r\n        style: {\r\n            \"font-size\": \"20px\",\r\n        }\r\n    };\r\n}",
              "showLineNumber" : false,
              "appendRow" : "ljslcrkmxAddItem1",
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
              "rowHeight" : 45,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 150,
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
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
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
            "host" : "9a850ff4-c0b4-48d5-898b-7c60abbbd7b4",
            "handler" : "AddItem"
          }, {
            "host" : "3d1ba893-5b5e-4e4f-bbb5-2e6eb6ecd8e4",
            "handler" : "RemoveItem"
          }, {
            "host" : "e32f2042-c969-49cf-8f6f-0534e7042341",
            "handler" : "batchDelete"
          }, {
            "host" : "6027ce4d-97f5-433f-bef1-9a19c3431de6",
            "handler" : "Close"
          }, {
            "host" : "74ad198c-fa4a-44a7-9f75-e9d393585644",
            "handler" : "addSubChild"
          }, {
            "host" : "4de80f57-ac77-4946-bd57-03eec2be415a",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "name" : "TQCKWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "4135c699-4985-468f-8285-1dfb592cc3ce",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "2900535e-c125-4e1c-a7f2-4f8044d3c025",
            "handler" : "tableAdd"
          }, {
            "host" : "609d97dd-f2ca-4a37-9a66-53c1a78c6624",
            "handler" : "mysave"
          }, {
            "host" : "a9bfd87f-51cd-466d-9646-adc6a5047033",
            "handler" : "cuncaogao"
          }, {
            "host" : "4ab5f239-fc5f-409a-8886-f764234b050b",
            "handler" : "copy"
          }, {
            "host" : "1052c3b0-6804-43e7-bc61-92ea9e25c9b7",
            "handler" : "myload1"
          }, {
            "host" : "4a81fb89-61c4-4bdf-8502-79bac5adabd6",
            "handler" : "momIsSpecialUseFieldValueChanged"
          }, {
            "host" : "3f70894d-b9a9-4c84-bf2c-251a7a268429",
            "handler" : "momIsSpecialUseFieldValueChanged"
          }, {
            "host" : "c676d9b5-7192-4c99-a89b-b787312e424e",
            "handler" : "momIsSpecialUseValueChanged"
          }, {
            "host" : "d844559b-1bf3-4006-a863-6ca5282592e9",
            "handler" : "momApplicantLookupPicking"
          }, {
            "host" : "f1d2b2a9-fa15-4413-aba1-965e66f15ba4",
            "handler" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2"
          }, {
            "host" : "d3462cbd-2fb3-48e7-a024-64f4f1db40d5",
            "handler" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2"
          } ],
          "code" : "TQCKWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglsymqtslcrk-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "saveclick",
            "name" : "点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          }, {
            "code" : "cuncaogao",
            "name" : "存草稿",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-cl1l",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "基础数据物料信息添加",
            "name" : "明细添加",
            "command" : "rootviewmodeltableAdd1",
            "path" : "root-viewmodel.rootviewmodeltableAdd1",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "addlisttableinfo",
            "name" : "基础数据物料信息添加",
            "state" : "addlisttableinfo",
            "path" : "root-viewmodel.addlisttableinfo"
          } ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "9749537c-bd52-432d-98d8-add447a88f7d",
          "expression" : [ {
            "id" : "9749537c-bd52-432d-98d8-add447a88f7d_readonly",
            "type" : "readonly",
            "value" : "{\"expr\":\"if(DGMOMGLLJJCKGLSLCRK.ljslcrkmxs.momIsSpecialUse==0){return true}else{return false}\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "95bb842d-ee52-4a97-b11e-ab875f97ed37",
          "expression" : [ ]
        }, {
          "fieldId" : "a65bac13-1b03-4b62-8cf9-19f54f6b43e4",
          "expression" : [ {
            "id" : "a65bac13-1b03-4b62-8cf9-19f54f6b43e4_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "f91f95f6-c0ef-46fb-8a26-a89cbf29becb",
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
                "id" : "609d97dd-f2ca-4a37-9a66-53c1a78c6624",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存1",
                "handlerName" : "mysave",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{basic-form-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}",
                  "defaultValue" : null
                }, {
                  "name" : "ckName",
                  "shownName" : "ckName",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}",
                  "defaultValue" : null
                }, {
                  "name" : "momApplicant",
                  "shownName" : "momApplicant",
                  "value" : "{DATA~/#{basic-form-component}/momApplicant}",
                  "defaultValue" : null
                }, {
                  "name" : "bzId",
                  "shownName" : "bzId",
                  "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}",
                  "defaultValue" : null
                }, {
                  "name" : "notes",
                  "shownName" : "notes",
                  "value" : "{DATA~/#{basic-form-component}/momNotes}",
                  "defaultValue" : null
                }, {
                  "name" : "djsj",
                  "shownName" : "djsj",
                  "value" : "{DATA~/#{basic-form-component}/momDocumentTime}",
                  "defaultValue" : null
                }, {
                  "name" : "djlx",
                  "shownName" : "djlx",
                  "value" : "{DATA~/#{basic-form-component}/momDocumentType}",
                  "defaultValue" : null
                } ],
                "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "label" : "TQCKWH_frm_Controller",
                "name" : "其他出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel",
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
                "id" : "4de80f57-ac77-4946-bd57-03eec2be415a",
                "label" : "rootviewmodelClose2",
                "name" : "关闭2",
                "handlerName" : "Close",
                "params" : [ ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : true,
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
            "id" : "toolBarItem-cl1l",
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
                "id" : "a9bfd87f-51cd-466d-9646-adc6a5047033",
                "label" : "rootviewmodelcuncaogao1",
                "name" : "自定义存草稿1",
                "handlerName" : "cuncaogao",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{basic-form-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}",
                  "defaultValue" : null
                }, {
                  "name" : "ckName",
                  "shownName" : "ckName",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}",
                  "defaultValue" : null
                }, {
                  "name" : "momApplicant",
                  "shownName" : "momApplicant",
                  "value" : "{DATA~/#{basic-form-component}/momApplicant}",
                  "defaultValue" : null
                }, {
                  "name" : "bzId",
                  "shownName" : "bzId",
                  "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}",
                  "defaultValue" : null
                }, {
                  "name" : "notes",
                  "shownName" : "notes",
                  "value" : "{DATA~/#{basic-form-component}/momNotes}",
                  "defaultValue" : null
                }, {
                  "name" : "djsj",
                  "shownName" : "djsj",
                  "value" : "{DATA~/#{basic-form-component}/momDocumentTime}",
                  "defaultValue" : null
                }, {
                  "name" : "djlx",
                  "shownName" : "djlx",
                  "value" : "{DATA~/#{basic-form-component}/momDocumentType}",
                  "defaultValue" : null
                } ],
                "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "label" : "TQCKWH_frm_Controller",
                "name" : "其他出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "ljslcrkmxAddButton",
            "viewModelId" : "ljslcrkmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "ljslcrkmx-component",
                "viewModelId" : "ljslcrkmx-component-viewmodel"
              },
              "command" : {
                "id" : "9a850ff4-c0b4-48d5-898b-7c60abbbd7b4",
                "label" : "ljslcrkmxAddItem1",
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
            "id" : "ljslcrkmxRemoveButton",
            "viewModelId" : "ljslcrkmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "ljslcrkmx-component",
                "viewModelId" : "ljslcrkmx-component-viewmodel"
              },
              "command" : {
                "id" : "e32f2042-c969-49cf-8f6f-0534e7042341",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{ljslcrkmx-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : true,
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
            "id" : "tabToolbarItem-kv7t",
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
                "id" : "4135c699-4985-468f-8285-1dfb592cc3ce",
                "label" : "rootviewmodeltabToolbarItemClick1",
                "name" : "按钮点击事件1",
                "handlerName" : "tabToolbarItemClick",
                "params" : [ ],
                "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "label" : "TQCKWH_frm_Controller",
                "name" : "其他出库维护_frm_Controller"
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
                "id" : "1052c3b0-6804-43e7-bc61-92ea9e25c9b7",
                "label" : "rootviewmodelmyload11",
                "name" : "初始化默认仓库1",
                "handlerName" : "myload1",
                "params" : [ ],
                "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "label" : "TQCKWH_frm_Controller",
                "name" : "其他出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn",
            "viewModelId" : "ljslcrkmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "ljslcrkmx-component",
                "viewModelId" : "ljslcrkmx-component-viewmodel"
              },
              "command" : {
                "id" : "d3462cbd-2fb3-48e7-a024-64f4f1db40d5",
                "label" : "ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21",
                "name" : "物料名称绑定字段值变化前事件21",
                "handlerName" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{root-component}/momWarehouse/momWarehouse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "label" : "TQCKWH_frm_Controller",
                "name" : "其他出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momIsSpecialUse_95bb842d_mtmn",
            "viewModelId" : "ljslcrkmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "valueChanged",
                "name" : "值变化事件"
              },
              "targetComponent" : {
                "id" : "ljslcrkmx-component",
                "viewModelId" : "ljslcrkmx-component-viewmodel"
              },
              "command" : {
                "id" : "c676d9b5-7192-4c99-a89b-b787312e424e",
                "label" : "momIsSpecialUseValueChanged",
                "name" : "是否专用值变化事件",
                "handlerName" : "momIsSpecialUseValueChanged",
                "params" : [ {
                  "name" : "sfzy",
                  "shownName" : "sfzy",
                  "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "89c1af20-e8e9-41c2-bb53-e3db4ccb9a57",
                "label" : "TQCKWH_frm_Controller",
                "name" : "其他出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_ljslcrkmx",
            "viewModelId" : "ljslcrkmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "ljslcrkmx-component",
                "viewModelId" : "ljslcrkmx-component-viewmodel"
              },
              "command" : {
                "id" : "9a850ff4-c0b4-48d5-898b-7c60abbbd7b4",
                "label" : "ljslcrkmxAddItem1",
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
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}