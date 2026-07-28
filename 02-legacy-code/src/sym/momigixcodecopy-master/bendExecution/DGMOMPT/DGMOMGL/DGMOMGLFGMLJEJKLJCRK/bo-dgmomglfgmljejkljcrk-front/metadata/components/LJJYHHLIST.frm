{
  "Header" : {
    "Code" : "LJJYHHLIST",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件借用还回列表",
    "FileName" : "LJJYHHLIST.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "d363988a-c135-4fc8-9f17-6076777fa96e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "047c71e6-2f5b-4c9f-b977-cebae9498f98",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJJYHHLIST.frm",
      "Name" : "LJJYHHLIST.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "d363988a-c135-4fc8-9f17-6076777fa96e",
    "Contents" : {
      "module" : {
        "id" : "LJJYHHLIST",
        "code" : "LJJYHHLIST",
        "name" : "零件借用还回列表",
        "caption" : "零件借用还回列表",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-07-09T08:53:59.895Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "f3a044ff-19a0-4e48-bcec-79005616c40d",
          "eapiCode" : "LJJYHHLIST_frm",
          "eapiName" : "零件借用还回列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "entities" : [ {
            "name" : "零件借用还回记录表",
            "id" : "753be3c1-77f7-43bc-9ee4-0f38f307375d",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "fde47707-eadd-47fc-be86-09a0d575ac23",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键",
                "id" : "fde47707-eadd-47fc-be86-09a0d575ac23",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "7e2bd3dc-deab-45a7-8459-abf34683aa50",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本",
                "id" : "7e2bd3dc-deab-45a7-8459-abf34683aa50",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "code" : "Version"
              }, {
                "$type" : "ComplexField",
                "originalId" : "382b19eb-cd29-4387-b20e-caefc39e0c2a",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "name" : "仓库ID",
                "id" : "382b19eb-cd29-4387-b20e-caefc39e0c2a",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momWarehouseId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "6bcece67-ed0e-41db-aa20-e6907feecc19",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "name" : "仓库ID",
                    "id" : "6bcece67-ed0e-41db-aa20-e6907feecc19",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "bd79fe11-ee13-48d2-ab2c-05efb46901b9",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "name" : "主键",
                    "id" : "bd79fe11-ee13-48d2-ab2c-05efb46901b9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "name" : "仓库名称",
                    "id" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName"
                  } ],
                  "name" : "DGMOMGLLJJCKGLCKXX6bce",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "7bce81cf-b325-45b2-ad12-fb9a5ce01cd9",
                "bindingField" : "momWarehouseName",
                "bindingPath" : "momWarehouseName",
                "name" : "仓库名称",
                "id" : "7bce81cf-b325-45b2-ad12-fb9a5ce01cd9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWarehouseName",
                "label" : "momWarehouseName",
                "code" : "MomWarehouseName"
              }, {
                "$type" : "ComplexField",
                "originalId" : "408ad3a7-5989-4afd-a001-45c68132cacd",
                "bindingField" : "momJCProductionPlanID",
                "bindingPath" : "momJCProductionPlanID",
                "name" : "借出生产管理ID",
                "id" : "408ad3a7-5989-4afd-a001-45c68132cacd",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momJCProductionPlanID",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "a8c9bdf9-f141-485a-ae15-f466ebdba386",
                    "bindingField" : "momJCProductionPlanID",
                    "bindingPath" : "momJCProductionPlanID.momJCProductionPlanID",
                    "name" : "借出生产管理ID",
                    "id" : "a8c9bdf9-f141-485a-ae15-f466ebdba386",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJCProductionPlanID.MomJCProductionPlanID",
                    "label" : "momJCProductionPlanID",
                    "code" : "MomJCProductionPlanID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "d071dd3c-585f-44ed-bc26-317ff7bb4d6e",
                    "bindingField" : "momJCProductionPlanID_MomJCProductionPlanID_ID",
                    "bindingPath" : "momJCProductionPlanID.momJCProductionPlanID_ID",
                    "name" : "主键",
                    "id" : "d071dd3c-585f-44ed-bc26-317ff7bb4d6e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJCProductionPlanID.MomJCProductionPlanID_ID",
                    "label" : "momJCProductionPlanID_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
                    "bindingField" : "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber",
                    "bindingPath" : "momJCProductionPlanID.momJCProductionPlanID_momJobNumber",
                    "name" : "工号",
                    "id" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber",
                    "label" : "momJCProductionPlanID_momJobNumber",
                    "code" : "momJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "083ce436-42f6-4a96-85af-6dffae17d89e",
                    "bindingField" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber",
                    "bindingPath" : "momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingNumber",
                    "name" : "部件图号",
                    "id" : "083ce436-42f6-4a96-85af-6dffae17d89e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber",
                    "label" : "momJCProductionPlanID_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "e2fe0387-42fc-4237-b682-1441d0508630",
                    "bindingField" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingName",
                    "bindingPath" : "momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingName",
                    "name" : "部件名称",
                    "id" : "e2fe0387-42fc-4237-b682-1441d0508630",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingName",
                    "label" : "momJCProductionPlanID_momPartsDrawingName",
                    "code" : "momPartsDrawingName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomJCProductionPlanID.MomJCProductionPlanID_MomWorkshopld",
                    "id" : "d23681b4-d167-4d56-9f04-7663bdd4993b",
                    "originalId" : "d23681b4-d167-4d56-9f04-7663bdd4993b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "label" : "momJCProductionPlanID_MomWorkshopld",
                    "code" : "MomWorkshopld",
                    "bindingField" : "momJCProductionPlanID_MomJCProductionPlanID_MomWorkshopld",
                    "bindingPath" : "momJCProductionPlanID.momJCProductionPlanID_MomWorkshopld",
                    "name" : "数据所属车间"
                  } ],
                  "name" : "DGMOMGLCLFSCGLA8c9",
                  "displayName" : "生产管理"
                },
                "path" : "MomJCProductionPlanID",
                "label" : "momJCProductionPlanID",
                "code" : "MomJCProductionPlanID"
              }, {
                "$type" : "ComplexField",
                "originalId" : "59d1b6b1-dfcb-44c5-bfc7-354e0081dbf8",
                "bindingField" : "momJRProductionPlanID",
                "bindingPath" : "momJRProductionPlanID",
                "name" : "借用生产管理ID",
                "id" : "59d1b6b1-dfcb-44c5-bfc7-354e0081dbf8",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momJRProductionPlanID",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "69672a26-8fa0-4888-85a1-08fb6cf4269c",
                    "bindingField" : "momJRProductionPlanID",
                    "bindingPath" : "momJRProductionPlanID.momJRProductionPlanID",
                    "name" : "借用生产管理ID",
                    "id" : "69672a26-8fa0-4888-85a1-08fb6cf4269c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJRProductionPlanID.MomJRProductionPlanID",
                    "label" : "momJRProductionPlanID",
                    "code" : "MomJRProductionPlanID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "215d17d0-da61-4cfd-a5a7-ba62c1636cb7",
                    "bindingField" : "momJRProductionPlanID_MomJRProductionPlanID_ID",
                    "bindingPath" : "momJRProductionPlanID.momJRProductionPlanID_ID",
                    "name" : "主键",
                    "id" : "215d17d0-da61-4cfd-a5a7-ba62c1636cb7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJRProductionPlanID.MomJRProductionPlanID_ID",
                    "label" : "momJRProductionPlanID_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
                    "bindingField" : "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber",
                    "bindingPath" : "momJRProductionPlanID.momJRProductionPlanID_momJobNumber",
                    "name" : "工号",
                    "id" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber",
                    "label" : "momJRProductionPlanID_momJobNumber",
                    "code" : "momJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "b4099a82-ebcd-4673-9027-094bf4c10760",
                    "bindingField" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber",
                    "bindingPath" : "momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingNumber",
                    "name" : "部件图号",
                    "id" : "b4099a82-ebcd-4673-9027-094bf4c10760",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber",
                    "label" : "momJRProductionPlanID_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "9aa775bc-5a47-4159-b358-418c58212971",
                    "bindingField" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingName",
                    "bindingPath" : "momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingName",
                    "name" : "部件名称",
                    "id" : "9aa775bc-5a47-4159-b358-418c58212971",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingName",
                    "label" : "momJRProductionPlanID_momPartsDrawingName",
                    "code" : "momPartsDrawingName"
                  } ],
                  "name" : "DGMOMGLCLFSCGL6967",
                  "displayName" : "生产管理"
                },
                "path" : "MomJRProductionPlanID",
                "label" : "momJRProductionPlanID",
                "code" : "MomJRProductionPlanID"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "a4f39f89-6f3a-4639-8faa-c460b7ea594a",
                "bindingField" : "momJCJobNumber",
                "bindingPath" : "momJCJobNumber",
                "name" : "借出工号",
                "id" : "a4f39f89-6f3a-4639-8faa-c460b7ea594a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJCJobNumber",
                "label" : "momJCJobNumber",
                "code" : "MomJCJobNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "ff8a0ec8-69af-487e-80cb-1843455aab4f",
                "bindingField" : "momJRJobNumber",
                "bindingPath" : "momJRJobNumber",
                "name" : "借用工号",
                "id" : "ff8a0ec8-69af-487e-80cb-1843455aab4f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJRJobNumber",
                "label" : "momJRJobNumber",
                "code" : "MomJRJobNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "62778428-24d9-40cc-8c68-402d1a5a63ee",
                "bindingField" : "momJCPartNo",
                "bindingPath" : "momJCPartNo",
                "name" : "借出部件号",
                "id" : "62778428-24d9-40cc-8c68-402d1a5a63ee",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJCPartNo",
                "label" : "momJCPartNo",
                "code" : "MomJCPartNo"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "3ded0964-5967-415a-ab8d-5db4953f2d73",
                "bindingField" : "momJRPartNo",
                "bindingPath" : "momJRPartNo",
                "name" : "借用部件号",
                "id" : "3ded0964-5967-415a-ab8d-5db4953f2d73",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJRPartNo",
                "label" : "momJRPartNo",
                "code" : "MomJRPartNo"
              }, {
                "$type" : "ComplexField",
                "originalId" : "35609881-5c54-4353-ae30-93afc48d8e7e",
                "bindingField" : "momOldBBID",
                "bindingPath" : "momOldBBID",
                "name" : "原报表ID",
                "id" : "35609881-5c54-4353-ae30-93afc48d8e7e",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momOldBBID",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "8273fe7d-137a-4677-b1a6-5aa6102c8d84",
                    "bindingField" : "momOldBBID",
                    "bindingPath" : "momOldBBID.momOldBBID",
                    "name" : "原报表ID",
                    "id" : "8273fe7d-137a-4677-b1a6-5aa6102c8d84",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID",
                    "label" : "momOldBBID",
                    "code" : "MomOldBBID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "32ee830a-fbca-470e-b52e-8f2bed358335",
                    "bindingField" : "momOldBBID_MomOldBBID_ID",
                    "bindingPath" : "momOldBBID.momOldBBID_ID",
                    "name" : "主键",
                    "id" : "32ee830a-fbca-470e-b52e-8f2bed358335",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_ID",
                    "label" : "momOldBBID_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "1932f855-07f0-44ae-994b-78bc9e4fe016",
                    "bindingField" : "momOldBBID_MomOldBBID_MomWarehouseId",
                    "bindingPath" : "momOldBBID.momOldBBID_MomWarehouseId",
                    "name" : "仓库id",
                    "id" : "1932f855-07f0-44ae-994b-78bc9e4fe016",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomWarehouseId",
                    "label" : "momOldBBID_MomWarehouseId",
                    "code" : "MomWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "45060c09-f469-48e2-a586-ebc6231d0b33",
                    "bindingField" : "momOldBBID_MomOldBBID_MomReservoirArea",
                    "bindingPath" : "momOldBBID.momOldBBID_MomReservoirArea",
                    "name" : "库区id",
                    "id" : "45060c09-f469-48e2-a586-ebc6231d0b33",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomReservoirArea",
                    "label" : "momOldBBID_MomReservoirArea",
                    "code" : "MomReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "5e0c2f8a-b60b-42e1-99da-4e92f6d88f60",
                    "bindingField" : "momOldBBID_MomOldBBID_MomGoodsAllocation",
                    "bindingPath" : "momOldBBID.momOldBBID_MomGoodsAllocation",
                    "name" : "入库货位",
                    "id" : "5e0c2f8a-b60b-42e1-99da-4e92f6d88f60",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomGoodsAllocation",
                    "label" : "momOldBBID_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "1e1e325f-91a0-4af8-a6d5-f55263b803ce",
                    "bindingField" : "momOldBBID_MomOldBBID_MomProductionPlan",
                    "bindingPath" : "momOldBBID.momOldBBID_MomProductionPlan",
                    "name" : "生产计划id",
                    "id" : "1e1e325f-91a0-4af8-a6d5-f55263b803ce",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomProductionPlan",
                    "label" : "momOldBBID_MomProductionPlan",
                    "code" : "MomProductionPlan"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "3c9801b0-f5c5-43b5-bbab-07d4f273b8c3",
                    "bindingField" : "momOldBBID_MomOldBBID_MomPartList",
                    "bindingPath" : "momOldBBID.momOldBBID_MomPartList",
                    "name" : "零件清单id",
                    "id" : "3c9801b0-f5c5-43b5-bbab-07d4f273b8c3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomPartList",
                    "label" : "momOldBBID_MomPartList",
                    "code" : "MomPartList"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "c3706d17-f777-4ab4-851f-170af60b3901",
                    "bindingField" : "momOldBBID_MomOldBBID_CurrentInventory",
                    "bindingPath" : "momOldBBID.momOldBBID_CurrentInventory",
                    "name" : "当前库存",
                    "id" : "c3706d17-f777-4ab4-851f-170af60b3901",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomOldBBID.MomOldBBID_CurrentInventory",
                    "label" : "momOldBBID_CurrentInventory",
                    "code" : "CurrentInventory"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "48df9b8c-2cce-4895-a380-1d2027c6fa12",
                    "bindingField" : "momOldBBID_MomOldBBID_MomJobNumber",
                    "bindingPath" : "momOldBBID.momOldBBID_MomJobNumber",
                    "name" : "工号",
                    "id" : "48df9b8c-2cce-4895-a380-1d2027c6fa12",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomJobNumber",
                    "label" : "momOldBBID_MomJobNumber",
                    "code" : "MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "f1a8538a-dd69-4e7f-b338-732cc3b9d1f2",
                    "bindingField" : "momOldBBID_MomOldBBID_MomPartDrawingNo",
                    "bindingPath" : "momOldBBID.momOldBBID_MomPartDrawingNo",
                    "name" : "部件图号",
                    "id" : "f1a8538a-dd69-4e7f-b338-732cc3b9d1f2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomPartDrawingNo",
                    "label" : "momOldBBID_MomPartDrawingNo",
                    "code" : "MomPartDrawingNo"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "5d7a3873-1898-47b5-b0a2-93c09d8865e5",
                    "bindingField" : "momOldBBID_MomOldBBID_MomBJGUID",
                    "bindingPath" : "momOldBBID.momOldBBID_MomBJGUID",
                    "name" : "部件guid",
                    "id" : "5d7a3873-1898-47b5-b0a2-93c09d8865e5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomBJGUID",
                    "label" : "momOldBBID_MomBJGUID",
                    "code" : "MomBJGUID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "70c790c2-40a6-4aab-b8a9-1487ed64a608",
                    "bindingField" : "momOldBBID_MomOldBBID_MomMaterialId",
                    "bindingPath" : "momOldBBID.momOldBBID_MomMaterialId",
                    "name" : "物料ID",
                    "id" : "70c790c2-40a6-4aab-b8a9-1487ed64a608",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomMaterialId",
                    "label" : "momOldBBID_MomMaterialId",
                    "code" : "MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "49278207-aa37-49d3-9585-7190590f4349",
                    "bindingField" : "momOldBBID_MomOldBBID_MomMaterialCode",
                    "bindingPath" : "momOldBBID.momOldBBID_MomMaterialCode",
                    "name" : "物料编码",
                    "id" : "49278207-aa37-49d3-9585-7190590f4349",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomMaterialCode",
                    "label" : "momOldBBID_MomMaterialCode",
                    "code" : "MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "8182ee24-0dd2-43fd-b891-0c5442be0dde",
                    "bindingField" : "momOldBBID_MomOldBBID_MomWarehouseId_MomWarehouseName",
                    "bindingPath" : "momOldBBID.momOldBBID_MomWarehouseId_MomWarehouseName",
                    "name" : "仓库名称",
                    "id" : "8182ee24-0dd2-43fd-b891-0c5442be0dde",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomWarehouseId_MomWarehouseName",
                    "label" : "momOldBBID_MomWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseId)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "5618135e-76e1-485d-b6b7-575ed532a251",
                    "bindingField" : "momOldBBID_MomOldBBID_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momOldBBID.momOldBBID_MomReservoirArea_MomReservoirAreaName",
                    "name" : "库区名称",
                    "id" : "5618135e-76e1-485d-b6b7-575ed532a251",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomReservoirArea_MomReservoirAreaName",
                    "label" : "momOldBBID_MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName(MomReservoirArea)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "44c4d8ea-3ace-4892-bf37-bb879298fc16",
                    "bindingField" : "momOldBBID_MomOldBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momOldBBID.momOldBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "name" : "货位",
                    "id" : "44c4d8ea-3ace-4892-bf37-bb879298fc16",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOldBBID.MomOldBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "label" : "momOldBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocation)"
                  } ],
                  "name" : "DGMOMGLSYMLJCRKBB8273",
                  "displayName" : "零件出入库报表"
                },
                "path" : "MomOldBBID",
                "label" : "momOldBBID",
                "code" : "MomOldBBID"
              }, {
                "$type" : "ComplexField",
                "originalId" : "076399bb-d1fd-4610-83f9-a4c5cb695336",
                "bindingField" : "momNewBBID",
                "bindingPath" : "momNewBBID",
                "name" : "新报表ID",
                "id" : "076399bb-d1fd-4610-83f9-a4c5cb695336",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momNewBBID",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "d2e902fd-5282-4ed2-b556-b49383c4781c",
                    "bindingField" : "momNewBBID",
                    "bindingPath" : "momNewBBID.momNewBBID",
                    "name" : "新报表ID",
                    "id" : "d2e902fd-5282-4ed2-b556-b49383c4781c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID",
                    "label" : "momNewBBID",
                    "code" : "MomNewBBID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "7c3e8981-c503-44d7-991a-ca3ebd283921",
                    "bindingField" : "momNewBBID_MomNewBBID_ID",
                    "bindingPath" : "momNewBBID.momNewBBID_ID",
                    "name" : "主键",
                    "id" : "7c3e8981-c503-44d7-991a-ca3ebd283921",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_ID",
                    "label" : "momNewBBID_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "d5eefedb-e959-41c3-8a65-8495f064f1bf",
                    "bindingField" : "momNewBBID_MomNewBBID_MomWarehouseId",
                    "bindingPath" : "momNewBBID.momNewBBID_MomWarehouseId",
                    "name" : "仓库id",
                    "id" : "d5eefedb-e959-41c3-8a65-8495f064f1bf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomWarehouseId",
                    "label" : "momNewBBID_MomWarehouseId",
                    "code" : "MomWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "cb73d802-aadb-426a-b659-98b169076729",
                    "bindingField" : "momNewBBID_MomNewBBID_MomReservoirArea",
                    "bindingPath" : "momNewBBID.momNewBBID_MomReservoirArea",
                    "name" : "库区id",
                    "id" : "cb73d802-aadb-426a-b659-98b169076729",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomReservoirArea",
                    "label" : "momNewBBID_MomReservoirArea",
                    "code" : "MomReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "76d80002-5690-4883-a8f4-2ccbfc9644a8",
                    "bindingField" : "momNewBBID_MomNewBBID_MomGoodsAllocation",
                    "bindingPath" : "momNewBBID.momNewBBID_MomGoodsAllocation",
                    "name" : "入库货位",
                    "id" : "76d80002-5690-4883-a8f4-2ccbfc9644a8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomGoodsAllocation",
                    "label" : "momNewBBID_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "03e326f7-1c62-418a-8625-87312472863f",
                    "bindingField" : "momNewBBID_MomNewBBID_MomProductionPlan",
                    "bindingPath" : "momNewBBID.momNewBBID_MomProductionPlan",
                    "name" : "生产计划id",
                    "id" : "03e326f7-1c62-418a-8625-87312472863f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomProductionPlan",
                    "label" : "momNewBBID_MomProductionPlan",
                    "code" : "MomProductionPlan"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "97a76b3a-fc25-4f8a-8fea-b6a4bb4a27e0",
                    "bindingField" : "momNewBBID_MomNewBBID_CurrentInventory",
                    "bindingPath" : "momNewBBID.momNewBBID_CurrentInventory",
                    "name" : "当前库存",
                    "id" : "97a76b3a-fc25-4f8a-8fea-b6a4bb4a27e0",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomNewBBID.MomNewBBID_CurrentInventory",
                    "label" : "momNewBBID_CurrentInventory",
                    "code" : "CurrentInventory"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "e2a85815-1004-4844-af49-f1535d55b418",
                    "bindingField" : "momNewBBID_MomNewBBID_MomJobNumber",
                    "bindingPath" : "momNewBBID.momNewBBID_MomJobNumber",
                    "name" : "工号",
                    "id" : "e2a85815-1004-4844-af49-f1535d55b418",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomJobNumber",
                    "label" : "momNewBBID_MomJobNumber",
                    "code" : "MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "de889231-c3f9-481f-b124-ba106b3d3c65",
                    "bindingField" : "momNewBBID_MomNewBBID_MomPartDrawingNo",
                    "bindingPath" : "momNewBBID.momNewBBID_MomPartDrawingNo",
                    "name" : "部件图号",
                    "id" : "de889231-c3f9-481f-b124-ba106b3d3c65",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomPartDrawingNo",
                    "label" : "momNewBBID_MomPartDrawingNo",
                    "code" : "MomPartDrawingNo"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "efd1c453-cd34-4518-8444-bb44fc9b484b",
                    "bindingField" : "momNewBBID_MomNewBBID_MomMaterialId",
                    "bindingPath" : "momNewBBID.momNewBBID_MomMaterialId",
                    "name" : "物料ID",
                    "id" : "efd1c453-cd34-4518-8444-bb44fc9b484b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomMaterialId",
                    "label" : "momNewBBID_MomMaterialId",
                    "code" : "MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "7076cf2d-a764-418e-aa16-3870bdef472d",
                    "bindingField" : "momNewBBID_MomNewBBID_MomMaterialCode",
                    "bindingPath" : "momNewBBID.momNewBBID_MomMaterialCode",
                    "name" : "物料编码",
                    "id" : "7076cf2d-a764-418e-aa16-3870bdef472d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomMaterialCode",
                    "label" : "momNewBBID_MomMaterialCode",
                    "code" : "MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "1b53e4e2-c43f-4d0e-8749-01162a9caf83",
                    "bindingField" : "momNewBBID_MomNewBBID_MomWarehouseId_MomWarehouseName",
                    "bindingPath" : "momNewBBID.momNewBBID_MomWarehouseId_MomWarehouseName",
                    "name" : "仓库名称",
                    "id" : "1b53e4e2-c43f-4d0e-8749-01162a9caf83",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomWarehouseId_MomWarehouseName",
                    "label" : "momNewBBID_MomWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseId)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "1a7508f2-196a-46b6-b5fb-4f9732ca3be6",
                    "bindingField" : "momNewBBID_MomNewBBID_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momNewBBID.momNewBBID_MomReservoirArea_MomReservoirAreaName",
                    "name" : "库区名称",
                    "id" : "1a7508f2-196a-46b6-b5fb-4f9732ca3be6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomReservoirArea_MomReservoirAreaName",
                    "label" : "momNewBBID_MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName(MomReservoirArea)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "51edf2d9-528e-4c0b-897f-0c81da0e69bb",
                    "bindingField" : "momNewBBID_MomNewBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momNewBBID.momNewBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "name" : "货位",
                    "id" : "51edf2d9-528e-4c0b-897f-0c81da0e69bb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNewBBID.MomNewBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "label" : "momNewBBID_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocation)"
                  } ],
                  "name" : "DGMOMGLSYMLJCRKBBD2e9",
                  "displayName" : "零件出入库报表"
                },
                "path" : "MomNewBBID",
                "label" : "momNewBBID",
                "code" : "MomNewBBID"
              }, {
                "$type" : "ComplexField",
                "originalId" : "e8458e20-9f76-4e25-b771-aea26caa3ebb",
                "bindingField" : "momPartList",
                "bindingPath" : "momPartList",
                "name" : "零件ID",
                "id" : "e8458e20-9f76-4e25-b771-aea26caa3ebb",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momPartList",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "f22707b8-4ab8-4d7a-a84c-5ac07722a034",
                    "bindingField" : "momPartList",
                    "bindingPath" : "momPartList.momPartList",
                    "name" : "零件ID",
                    "id" : "f22707b8-4ab8-4d7a-a84c-5ac07722a034",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList",
                    "label" : "momPartList",
                    "code" : "MomPartList"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "c4883dd5-8de6-4644-872c-8a401e9a0ce3",
                    "bindingField" : "momPartList_MomPartList_ID",
                    "bindingPath" : "momPartList.momPartList_ID",
                    "name" : "主键",
                    "id" : "c4883dd5-8de6-4644-872c-8a401e9a0ce3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_ID",
                    "label" : "momPartList_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
                    "bindingField" : "momPartList_MomPartList_Drawing",
                    "bindingPath" : "momPartList.momPartList_Drawing",
                    "name" : "图号(零件图)",
                    "id" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_Drawing",
                    "label" : "momPartList_Drawing",
                    "code" : "Drawing"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "ac8fc1ac-eb85-410c-89b4-ab8724bcb9e9",
                    "bindingField" : "momPartList_MomPartList_CompCode",
                    "bindingPath" : "momPartList.momPartList_CompCode",
                    "name" : "零件编码",
                    "id" : "ac8fc1ac-eb85-410c-89b4-ab8724bcb9e9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_CompCode",
                    "label" : "momPartList_CompCode",
                    "code" : "CompCode"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "96a3a23e-176e-482f-8309-eb3312276e97",
                    "bindingField" : "momPartList_MomPartList_CompName",
                    "bindingPath" : "momPartList.momPartList_CompName",
                    "name" : "零件名称",
                    "id" : "96a3a23e-176e-482f-8309-eb3312276e97",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_CompName",
                    "label" : "momPartList_CompName",
                    "code" : "CompName"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "c923abd9-c491-4bc2-9cf9-c35e3c3fdb49",
                    "bindingField" : "momPartList_MomPartList_PlmName",
                    "bindingPath" : "momPartList.momPartList_PlmName",
                    "name" : "PLM名称(零件类别)",
                    "id" : "c923abd9-c491-4bc2-9cf9-c35e3c3fdb49",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_PlmName",
                    "label" : "momPartList_PlmName",
                    "code" : "PlmName"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "6ee1282f-cc72-42c2-923a-692291ec6b5a",
                    "bindingField" : "momPartList_MomPartList_Qty",
                    "bindingPath" : "momPartList.momPartList_Qty",
                    "name" : "数量",
                    "id" : "6ee1282f-cc72-42c2-923a-692291ec6b5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_Qty",
                    "label" : "momPartList_Qty",
                    "code" : "Qty"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "c4dc10da-9c15-4e2a-a86f-5a89040fe0d4",
                    "bindingField" : "momPartList_MomPartList_Mrl",
                    "bindingPath" : "momPartList.momPartList_Mrl",
                    "name" : "材料",
                    "id" : "c4dc10da-9c15-4e2a-a86f-5a89040fe0d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_Mrl",
                    "label" : "momPartList_Mrl",
                    "code" : "Mrl"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "ce5e895e-ce41-4c95-ad43-9c0da4077e44",
                    "bindingField" : "momPartList_MomPartList_PlmGuige",
                    "bindingPath" : "momPartList.momPartList_PlmGuige",
                    "name" : "PLM零件规格",
                    "id" : "ce5e895e-ce41-4c95-ad43-9c0da4077e44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_PlmGuige",
                    "label" : "momPartList_PlmGuige",
                    "code" : "PlmGuige"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "8b25da9f-62ab-47fd-bf1b-b975754ccc68",
                    "bindingField" : "momPartList_MomPartList_SeqNo",
                    "bindingPath" : "momPartList.momPartList_SeqNo",
                    "name" : "序号",
                    "id" : "8b25da9f-62ab-47fd-bf1b-b975754ccc68",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_SeqNo",
                    "label" : "momPartList_SeqNo",
                    "code" : "SeqNo"
                  } ],
                  "name" : "DgFgmComponentF227",
                  "displayName" : "零件清单实体"
                },
                "path" : "MomPartList",
                "label" : "momPartList",
                "code" : "MomPartList"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "f713fdbd-b646-4a2e-b20a-70f7964302ce",
                "bindingField" : "momJCNumber",
                "bindingPath" : "momJCNumber",
                "name" : "借出数量",
                "id" : "f713fdbd-b646-4a2e-b20a-70f7964302ce",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomJCNumber",
                "label" : "momJCNumber",
                "code" : "MomJCNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "0b2f3d07-dd5b-4a53-8841-e3d87155e122",
                "bindingField" : "momJRNumber",
                "bindingPath" : "momJRNumber",
                "name" : "还回数量",
                "id" : "0b2f3d07-dd5b-4a53-8841-e3d87155e122",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomJRNumber",
                "label" : "momJRNumber",
                "code" : "MomJRNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "a0689aba-dd0a-42e5-a58b-96eb17ffd62f",
                "bindingField" : "momJLStatus",
                "bindingPath" : "momJLStatus",
                "name" : "借出借入状态",
                "id" : "a0689aba-dd0a-42e5-a58b-96eb17ffd62f",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "借用",
                    "value" : "0"
                  }, {
                    "name" : "部分还回",
                    "value" : "1"
                  }, {
                    "name" : "还回",
                    "value" : "2"
                  } ]
                },
                "path" : "MomJLStatus",
                "label" : "momJLStatus",
                "code" : "MomJLStatus"
              }, {
                "$type" : "ComplexField",
                "originalId" : "4dd417c3-5f48-447b-bb78-96a1d3344e4e",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "新增和更新的人和时间",
                "id" : "4dd417c3-5f48-447b-bb78-96a1d3344e4e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo4dd4",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人",
                    "id" : "4dd417c3-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "code" : "CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间",
                    "id" : "4dd417c3-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "code" : "CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "4dd417c3-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "4dd417c3-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "创建人ID",
                    "id" : "4dd417c3-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "label" : "createdById",
                    "code" : "CreatedById"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "最后修改人ID",
                    "id" : "4dd417c3-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "label" : "lastChangedById",
                    "code" : "LastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit"
              }, {
                "$type" : "ComplexField",
                "originalId" : "7aac1cce-7828-40bb-95c5-db7b56e56878",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy",
                "name" : "经手人",
                "id" : "7aac1cce-7828-40bb-95c5-db7b56e56878",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momHandledBy",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "9b8c9f51-c0c7-4527-acb7-06a5ce589468",
                    "bindingField" : "momHandledBy",
                    "bindingPath" : "momHandledBy.momHandledBy",
                    "name" : "经手人",
                    "id" : "9b8c9f51-c0c7-4527-acb7-06a5ce589468",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy",
                    "label" : "momHandledBy",
                    "code" : "MomHandledBy"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "bc326110-81f4-4cdf-b217-f28e0cd98c6b",
                    "bindingField" : "momHandledBy_MomHandledBy_ID",
                    "bindingPath" : "momHandledBy.momHandledBy_ID",
                    "name" : "ID",
                    "id" : "bc326110-81f4-4cdf-b217-f28e0cd98c6b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "2f94ebe0-628c-4873-832f-aee178f63fc0",
                    "bindingField" : "momHandledBy_MomHandledBy_Code",
                    "bindingPath" : "momHandledBy.momHandledBy_Code",
                    "name" : "编号",
                    "id" : "2f94ebe0-628c-4873-832f-aee178f63fc0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "code" : "Code"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "originalId" : "baa4752d-4679-4dbe-8d1b-15abfddc5709",
                    "bindingField" : "momHandledBy_MomHandledBy_Name",
                    "bindingPath" : "momHandledBy.momHandledBy_Name",
                    "name" : "名称",
                    "id" : "baa4752d-4679-4dbe-8d1b-15abfddc5709",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "code" : "Name"
                  } ],
                  "name" : "GspUser9b8c",
                  "displayName" : "用户"
                },
                "path" : "MomHandledBy",
                "label" : "momHandledBy",
                "code" : "MomHandledBy"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "716c57d1-7fbd-419f-a89b-d4300c9bfb60",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "716c57d1-7fbd-419f-a89b-d4300c9bfb60",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "2baf7dd3-b5c9-46c8-a159-a16ccf32f131",
                "bindingField" : "momJCTime",
                "bindingPath" : "momJCTime",
                "name" : "借出时间",
                "id" : "2baf7dd3-b5c9-46c8-a159-a16ccf32f131",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomJCTime",
                "label" : "momJCTime",
                "code" : "MomJCTime"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "b0b29d54-4b9d-41dc-a3c5-a2dee1340d9b",
                "bindingField" : "momHHTime",
                "bindingPath" : "momHHTime",
                "name" : "还回时间",
                "id" : "b0b29d54-4b9d-41dc-a3c5-a2dee1340d9b",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomHHTime",
                "label" : "momHHTime",
                "code" : "MomHHTime"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "ff20bfd7-8963-4710-9306-fd3f614798be",
                "bindingField" : "momNotNumber",
                "bindingPath" : "momNotNumber",
                "name" : "未还回数量",
                "id" : "ff20bfd7-8963-4710-9306-fd3f614798be",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomNotNumber",
                "label" : "momNotNumber",
                "code" : "MomNotNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "originalId" : "776e189f-d45f-4fc1-aa9f-ad6dd7e25520",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber",
                "name" : "本次还回数量",
                "id" : "776e189f-d45f-4fc1-aa9f-ad6dd7e25520",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomNumber",
                "label" : "momNumber",
                "code" : "MomNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "id" : "4773a0d5-e26f-4df5-a727-6ea6f022271e",
                "code" : "MomReturnNumber",
                "path" : "MomReturnNumber",
                "label" : "momReturnNumber",
                "originalId" : "4773a0d5-e26f-4df5-a727-6ea6f022271e",
                "bindingPath" : "momReturnNumber",
                "bindingField" : "momReturnNumber",
                "name" : "待还回数量"
              }, {
                "$type" : "ComplexField",
                "name" : "领用人",
                "id" : "80ee3344-6bbb-491b-a537-d3217e9813b3",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "领用人",
                    "id" : "ad1ae8cd-f8ae-41d5-b6de-81db54556a45",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomRecipient.MomRecipient",
                    "originalId" : "ad1ae8cd-f8ae-41d5-b6de-81db54556a45",
                    "bindingField" : "momRecipient",
                    "bindingPath" : "momRecipient.momRecipient",
                    "label" : "momRecipient",
                    "code" : "MomRecipient"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "ID",
                    "id" : "a6af4e0f-4259-442f-9252-ba3c2f8c82f1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomRecipient.MomRecipient_ID",
                    "originalId" : "a6af4e0f-4259-442f-9252-ba3c2f8c82f1",
                    "bindingField" : "momRecipient_MomRecipient_ID",
                    "bindingPath" : "momRecipient.momRecipient_ID",
                    "label" : "momRecipient_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "编号",
                    "id" : "45b994aa-35f4-49dd-8581-31c7aa2b4dc2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomRecipient.MomRecipient_Code",
                    "originalId" : "45b994aa-35f4-49dd-8581-31c7aa2b4dc2",
                    "bindingField" : "momRecipient_MomRecipient_Code",
                    "bindingPath" : "momRecipient.momRecipient_Code",
                    "label" : "momRecipient_Code",
                    "code" : "Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "名称",
                    "id" : "cb59d396-3edf-469d-a669-ad36d538ed65",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomRecipient.MomRecipient_Name",
                    "originalId" : "cb59d396-3edf-469d-a669-ad36d538ed65",
                    "bindingField" : "momRecipient_MomRecipient_Name",
                    "bindingPath" : "momRecipient.momRecipient_Name",
                    "label" : "momRecipient_Name",
                    "code" : "Name"
                  } ],
                  "primary" : "momRecipient",
                  "entities" : [ ],
                  "name" : "GspUserAd1A",
                  "displayName" : "用户"
                },
                "path" : "MomRecipient",
                "originalId" : "80ee3344-6bbb-491b-a537-d3217e9813b3",
                "bindingField" : "momRecipient",
                "bindingPath" : "momRecipient",
                "label" : "momRecipient",
                "code" : "MomRecipient"
              }, {
                "$type" : "ComplexField",
                "name" : "领用班组",
                "id" : "0cf1ec9c-2472-472f-ab47-bfb796021758",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "领用班组",
                    "id" : "ab2e93ad-9139-4753-a70e-1625d3f1b089",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId",
                    "originalId" : "ab2e93ad-9139-4753-a70e-1625d3f1b089",
                    "bindingField" : "momTeamId",
                    "bindingPath" : "momTeamId.momTeamId",
                    "label" : "momTeamId",
                    "code" : "MomTeamId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "4fa144d4-ace9-4d10-8f99-9eced344a958",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId_ID",
                    "originalId" : "4fa144d4-ace9-4d10-8f99-9eced344a958",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "label" : "momTeamId_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "班组编码",
                    "id" : "3c6d7123-1b00-4333-a217-17b7db27cce4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId_MomTeamCode",
                    "originalId" : "3c6d7123-1b00-4333-a217-17b7db27cce4",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamCode",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamCode",
                    "label" : "momTeamId_MomTeamCode",
                    "code" : "MomTeamCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "班组名称",
                    "id" : "526f9bb8-70c0-4a1e-944e-deab5af8860c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId_MomTeamName",
                    "originalId" : "526f9bb8-70c0-4a1e-944e-deab5af8860c",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "code" : "MomTeamName"
                  } ],
                  "primary" : "momTeamId",
                  "entities" : [ ],
                  "name" : "DGMOMGLHQYBZGLAb2e",
                  "displayName" : "班组管理"
                },
                "path" : "MomTeamId",
                "originalId" : "0cf1ec9c-2472-472f-ab47-bfb796021758",
                "bindingField" : "momTeamId",
                "bindingPath" : "momTeamId",
                "label" : "momTeamId",
                "code" : "MomTeamId"
              } ],
              "name" : "LJJYHHJL",
              "displayName" : "零件借用还回记录表"
            },
            "label" : "ljjyhhjls",
            "code" : "LJJYHHJL"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJJYHHLIST_frm",
          "name" : "零件借用还回列表_frm",
          "id" : "d0419d54-acf3-411d-9aa4-4f67ebe84c05",
          "variables" : [ ],
          "code" : "LJJYHHLIST_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJJYHHLIST_state_machine",
          "name" : "零件借用还回列表_frm",
          "uri" : "06c38658-c877-4110-9b91-cff5e6641a49",
          "code" : "LJJYHHLIST_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件借用还回记录表",
          "fields" : [ ],
          "stateMachine" : "LJJYHHLIST_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Load",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "bdecc92b-ce5a-4964-a0ff-3cbc37817581",
            "code" : "toolBarItemClick",
            "name" : "还回点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "bd7f93ef-7a4a-45ca-9d19-1ea246bbfb1a",
            "code" : "toolBarItemClick2",
            "name" : "按钮点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "fad62c1f-f2d6-4bd2-9ebb-a3e769a80c4f",
            "code" : "rootviewmodelmyload1",
            "name" : "初始化表格1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "View"
            }, {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "myload",
            "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2a54f55f-3325-4f9d-88aa-415926b3a908",
            "code" : "rootviewmodelmysearch1",
            "name" : "表格筛选1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            }, {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "View"
            } ],
            "handlerName" : "mysearch",
            "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "12a9896e-6ccd-451d-94a5-dd64a6544641",
            "code" : "rootviewmodelCancel1",
            "name" : "取消变更1",
            "params" : [ {
              "name" : "transitionAction",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "ed55b82f-b156-464f-869e-4652e63b7e0d",
            "code" : "rootviewmodelLoad1",
            "name" : "加载列表数据1",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "fdce836a-a91c-42a7-950d-14887526f855",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "ee5d198f-43c8-4462-acce-5e8ae50d8b3e",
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
          "name" : "零件借用还回记录表",
          "fields" : [ {
            "type" : "Form",
            "id" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
            "fieldName" : "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "借出工号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "083ce436-42f6-4a96-85af-6dffae17d89e",
            "fieldName" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "借出部件图号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
            "fieldName" : "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "借用工号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b4099a82-ebcd-4673-9027-094bf4c10760",
            "fieldName" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "借用部件图号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
            "fieldName" : "momPartList_MomPartList_Drawing",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件图号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "ac8fc1ac-eb85-410c-89b4-ab8724bcb9e9",
            "fieldName" : "momPartList_MomPartList_CompCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "96a3a23e-176e-482f-8309-eb3312276e97",
            "fieldName" : "momPartList_MomPartList_CompName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f713fdbd-b646-4a2e-b20a-70f7964302ce",
            "fieldName" : "momJCNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "借用数量",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0b2f3d07-dd5b-4a53-8841-e3d87155e122",
            "fieldName" : "momJRNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "已还回数量",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a0689aba-dd0a-42e5-a58b-96eb17ffd62f",
            "fieldName" : "momJLStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "baa4752d-4679-4dbe-8d1b-15abfddc5709",
            "fieldName" : "momHandledBy_MomHandledBy_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "借用人",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2baf7dd3-b5c9-46c8-a159-a16ccf32f131",
            "fieldName" : "momJCTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b0b29d54-4b9d-41dc-a3c5-a2dee1340d9b",
            "fieldName" : "momHHTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8b25da9f-62ab-47fd-bf1b-b975754ccc68",
            "fieldName" : "momPartList_MomPartList_SeqNo",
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
            "id" : "ff20bfd7-8963-4710-9306-fd3f614798be",
            "fieldName" : "momNotNumber",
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
            "id" : "776e189f-d45f-4fc1-aa9f-ad6dd7e25520",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "4773a0d5-e26f-4df5-a727-6ea6f022271e",
            "fieldName" : "momReturnNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "本次还回数量",
              "editor" : {
                "minValue" : 0
              },
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "526f9bb8-70c0-4a1e-944e-deab5af8860c",
            "fieldName" : "momTeamId_MomTeamId_MomTeamName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "领用班组"
            }
          }, {
            "type" : "Form",
            "id" : "cb59d396-3edf-469d-a669-ad36d538ed65",
            "fieldName" : "momRecipient_MomRecipient_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "领用人"
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "rootviewmodelFilter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "a51c586a-cafa-4964-a9d3-0590e15f5c60",
            "code" : "momNumberFieldValueChanged",
            "name" : "本次还回数量绑定字段值变化后事件",
            "params" : [ {
              "name" : "bchhsl",
              "shownName" : "bchhsl",
              "value" : "{DATA~/#{data-grid-component}/momNumber}",
              "defaultValue" : null
            }, {
              "name" : "jcsl",
              "shownName" : "jcsl",
              "value" : "{DATA~/#{data-grid-component}/momJCNumber}",
              "defaultValue" : null
            }, {
              "name" : "yhhsl",
              "shownName" : "yhhsl",
              "value" : "{DATA~/#{data-grid-component}/momJRNumber}",
              "defaultValue" : null
            } ],
            "handlerName" : "momNumberFieldValueChanged",
            "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "ac9c9729-a57d-4de6-8f86-bae59be6dc2d",
            "code" : "datagridcomponentviewmodelmomNumberFieldValueChanged1",
            "name" : "本次还回数量绑定字段值变化后事件1",
            "params" : [ {
              "name" : "bchhsl",
              "shownName" : "bchhsl",
              "value" : "{DATA~/#{data-grid-component}/momNumber}",
              "defaultValue" : null
            }, {
              "name" : "jcsl",
              "shownName" : "jcsl",
              "value" : "{DATA~/#{data-grid-component}/momJCNumber}",
              "defaultValue" : null
            }, {
              "name" : "yhhsl",
              "shownName" : "yhhsl",
              "value" : "{DATA~/#{data-grid-component}/momJRNumber}",
              "defaultValue" : null
            } ],
            "handlerName" : "momNumberFieldValueChanged",
            "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 50,
            "pageList" : "50,100,200,500,1000"
          },
          "enableValidation" : true,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-gjat",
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
                "id" : "query-scheme-gjat",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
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
                  "id" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
                  "labelCode" : "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "借出工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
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
                  "id" : "083ce436-42f6-4a96-85af-6dffae17d89e",
                  "labelCode" : "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "借出部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "083ce436-42f6-4a96-85af-6dffae17d89e",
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
                  "id" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
                  "labelCode" : "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "借用工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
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
                  "id" : "b4099a82-ebcd-4673-9027-094bf4c10760",
                  "labelCode" : "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "借用部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b4099a82-ebcd-4673-9027-094bf4c10760",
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
                  "id" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
                  "labelCode" : "MomPartList.MomPartList_Drawing",
                  "code" : "Drawing",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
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
                  "id" : "96a3a23e-176e-482f-8309-eb3312276e97",
                  "labelCode" : "MomPartList.MomPartList_CompName",
                  "code" : "CompName",
                  "name" : "零件名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "96a3a23e-176e-482f-8309-eb3312276e97",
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
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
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
                  "id" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
                  "labelCode" : "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "借出工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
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
                  "id" : "083ce436-42f6-4a96-85af-6dffae17d89e",
                  "labelCode" : "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "借出部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "083ce436-42f6-4a96-85af-6dffae17d89e",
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
                  "id" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
                  "labelCode" : "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "借用工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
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
                  "id" : "b4099a82-ebcd-4673-9027-094bf4c10760",
                  "labelCode" : "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "借用部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b4099a82-ebcd-4673-9027-094bf4c10760",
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
                  "id" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
                  "labelCode" : "MomPartList.MomPartList_Drawing",
                  "code" : "Drawing",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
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
                  "id" : "96a3a23e-176e-482f-8309-eb3312276e97",
                  "labelCode" : "MomPartList.MomPartList_CompName",
                  "code" : "CompName",
                  "name" : "零件名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "96a3a23e-176e-482f-8309-eb3312276e97",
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
                } ],
                "formId" : "LJJYHHLIST",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件借用还回列表'}}</h4>"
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
                    "visible" : false,
                    "click" : "Add1",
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
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : false,
                    "click" : "Save1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "取消",
                    "visible" : true,
                    "click" : "Cancel1",
                    "items" : [ ],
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
                    "visible" : false,
                    "click" : "Remove1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-jb6a",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "还回",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-2zt5",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "测试",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "toolBarItemClick2",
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
              "dataSource" : "ljjyhhjls",
              "fields" : [ {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "d2fd2538-e2e5-4917-a71a-be4c80939183",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_c3n0",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仓库名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "field" : "d2fd2538-e2e5-4917-a71a-be4c80939183"
                  },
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
                  "path" : "momWarehouseId.momWarehouseId_MomWarehouseName",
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
                "id" : "momJLStatus_a0689aba_foxn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借出借入状态",
                "captionTemplate" : null,
                "dataField" : "momJLStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJLStatus",
                  "field" : "a0689aba-dd0a-42e5-a58b-96eb17ffd62f",
                  "fullPath" : "MomJLStatus"
                },
                "enumData" : [ {
                  "name" : "借用",
                  "value" : "0"
                }, {
                  "name" : "部分还回",
                  "value" : "1"
                }, {
                  "name" : "还回",
                  "value" : "2"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJLStatus_a0689aba_8wzc",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "借出借入状态",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJLStatus",
                    "field" : "a0689aba-dd0a-42e5-a58b-96eb17ffd62f"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "借用",
                    "value" : "0"
                  }, {
                    "name" : "部分还回",
                    "value" : "1"
                  }, {
                    "name" : "还回",
                    "value" : "2"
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
                  "path" : "momJLStatus",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "change",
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momJCTime_2baf7dd3_k75r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借出时间",
                "captionTemplate" : null,
                "dataField" : "momJCTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJCTime",
                  "field" : "2baf7dd3-b5c9-46c8-a159-a16ccf32f131",
                  "fullPath" : "MomJCTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJCTime_2baf7dd3_vqoq",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "借出时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJCTime",
                    "field" : "2baf7dd3-b5c9-46c8-a159-a16ccf32f131"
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
                  "path" : "momJCTime",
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
                "id" : "momHHTime_b0b29d54_ppf9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "还回时间",
                "captionTemplate" : null,
                "dataField" : "momHHTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHHTime",
                  "field" : "b0b29d54-4b9d-41dc-a3c5-a2dee1340d9b",
                  "fullPath" : "MomHHTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momHHTime_b0b29d54_5ncm",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "还回时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momHHTime",
                    "field" : "b0b29d54-4b9d-41dc-a3c5-a2dee1340d9b"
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
                  "path" : "momHHTime",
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
                "id" : "momHandledBy_MomHandledBy_Name_baa4752d_0fb3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借用人",
                "captionTemplate" : null,
                "dataField" : "momHandledBy.momHandledBy_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "baa4752d-4679-4dbe-8d1b-15abfddc5709",
                  "fullPath" : "MomHandledBy.MomHandledBy_Name"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momHandledBy_MomHandledBy_Name_baa4752d_1jyn",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "借用人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momHandledBy_MomHandledBy_Name",
                    "field" : "baa4752d-4679-4dbe-8d1b-15abfddc5709"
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
                  "path" : "momHandledBy.momHandledBy_Name",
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
                "id" : "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借用工号",
                "captionTemplate" : null,
                "dataField" : "momJRProductionPlanID.momJRProductionPlanID_momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber",
                  "field" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
                  "fullPath" : "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_xypr",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "借用工号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJRProductionPlanID_MomJRProductionPlanID_momJobNumber",
                    "field" : "cd053dd6-16cb-4883-bc53-1ed7a65063f9"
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
                  "path" : "momJRProductionPlanID.momJRProductionPlanID_momJobNumber",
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
                "id" : "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借出工号",
                "captionTemplate" : null,
                "dataField" : "momJCProductionPlanID.momJCProductionPlanID_momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber",
                  "field" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
                  "fullPath" : "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_kpzy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "借出工号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJCProductionPlanID_MomJCProductionPlanID_momJobNumber",
                    "field" : "46d04ccf-f862-4272-84ce-e1e406a5ab9f"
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
                  "path" : "momJCProductionPlanID.momJCProductionPlanID_momJobNumber",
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
                "id" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借用部件图号",
                "captionTemplate" : null,
                "dataField" : "momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber",
                  "field" : "b4099a82-ebcd-4673-9027-094bf4c10760",
                  "fullPath" : "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_5l74",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "借用部件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber",
                    "field" : "b4099a82-ebcd-4673-9027-094bf4c10760"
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
                  "path" : "momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingNumber",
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
                "id" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借出部件图号",
                "captionTemplate" : null,
                "dataField" : "momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber",
                  "field" : "083ce436-42f6-4a96-85af-6dffae17d89e",
                  "fullPath" : "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_aax0",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "借出部件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber",
                    "field" : "083ce436-42f6-4a96-85af-6dffae17d89e"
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
                  "path" : "momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingNumber",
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
                "id" : "momPartList_MomPartList_SeqNo_8b25da9f_hgzx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "序号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_SeqNo",
                  "field" : "8b25da9f-62ab-47fd-bf1b-b975754ccc68",
                  "fullPath" : "MomPartList.MomPartList_SeqNo"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : true,
                "dataField" : "momPartList.momPartList_SeqNo",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_SeqNo_8b25da9f_n3i6",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "序号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_SeqNo",
                    "field" : "8b25da9f-62ab-47fd-bf1b-b975754ccc68",
                    "fullPath" : "MomPartList.MomPartList_SeqNo"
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
                  "path" : "momPartList.momPartList_SeqNo",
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
                "id" : "momPartList_MomPartList_Drawing_8c67a16f_7vvs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Drawing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Drawing",
                  "field" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
                  "fullPath" : "MomPartList.MomPartList_Drawing"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Drawing_8c67a16f_lta5",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Drawing",
                    "field" : "8c67a16f-0d10-4873-ac3f-5663a5b29b27"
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
                  "path" : "momPartList.momPartList_Drawing",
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
                "id" : "momPartList_MomPartList_CompCode_ac8fc1ac_yv0i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编码",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompCode",
                  "field" : "ac8fc1ac-eb85-410c-89b4-ab8724bcb9e9",
                  "fullPath" : "MomPartList.MomPartList_CompCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompCode_ac8fc1ac_lr8s",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_CompCode",
                    "field" : "ac8fc1ac-eb85-410c-89b4-ab8724bcb9e9"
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
                  "path" : "momPartList.momPartList_CompCode",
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
                "id" : "momPartList_MomPartList_CompName_96a3a23e_3ixw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompName",
                  "field" : "96a3a23e-176e-482f-8309-eb3312276e97",
                  "fullPath" : "MomPartList.MomPartList_CompName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompName_96a3a23e_mfex",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_CompName",
                    "field" : "96a3a23e-176e-482f-8309-eb3312276e97"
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
                  "path" : "momPartList.momPartList_CompName",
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
                "id" : "momJCNumber_f713fdbd_zy51",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "借用数量",
                "captionTemplate" : null,
                "dataField" : "momJCNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJCNumber",
                  "field" : "f713fdbd-b646-4a2e-b20a-70f7964302ce",
                  "fullPath" : "MomJCNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJCNumber_f713fdbd_quz4",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "借用数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJCNumber",
                    "field" : "f713fdbd-b646-4a2e-b20a-70f7964302ce"
                  },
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momJCNumber",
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
                "id" : "momJRNumber_0b2f3d07_36ee",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "已还回数量",
                "captionTemplate" : null,
                "dataField" : "momJRNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJRNumber",
                  "field" : "0b2f3d07-dd5b-4a53-8841-e3d87155e122",
                  "fullPath" : "MomJRNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momJRNumber_0b2f3d07_jgvu",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "已还回数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJRNumber",
                    "field" : "0b2f3d07-dd5b-4a53-8841-e3d87155e122"
                  },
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momJRNumber",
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
                "id" : "momNotNumber_ff20bfd7_m31c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "未还回数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotNumber",
                  "field" : "ff20bfd7-8963-4710-9306-fd3f614798be",
                  "fullPath" : "MomNotNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : true,
                "dataField" : "momNotNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNotNumber_ff20bfd7_wjkk",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "未还回数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNotNumber",
                    "field" : "ff20bfd7-8963-4710-9306-fd3f614798be",
                    "fullPath" : "MomNotNumber"
                  },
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
                  "path" : "momNotNumber",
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : null,
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "colTemplate" : "<div>{{ctx.rowData['momJCNumber']-ctx.rowData['momJRNumber']}}</div>",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momReturnNumber_4773a0d5_s37u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "本次还回数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReturnNumber",
                  "field" : "4773a0d5-e26f-4df5-a727-6ea6f022271e",
                  "fullPath" : "MomReturnNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momReturnNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momReturnNumber_4773a0d5_e9u5",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "本次还回数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReturnNumber",
                    "field" : "4773a0d5-e26f-4df5-a727-6ea6f022271e",
                    "fullPath" : "MomReturnNumber"
                  },
                  "require" : true,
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momReturnNumber",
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNumber_776e189f_ogo2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "本次还回数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "776e189f-d45f-4fc1-aa9f-ad6dd7e25520",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNumber_776e189f_2cuh",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "本次还回数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "776e189f-d45f-4fc1-aa9f-ad6dd7e25520",
                    "fullPath" : "MomNumber"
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momNumber",
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momRecipient_MomRecipient_Name_cb59d396_wpnx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "领用人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRecipient_MomRecipient_Name",
                  "field" : "cb59d396-3edf-469d-a669-ad36d538ed65",
                  "fullPath" : "MomRecipient.MomRecipient_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momRecipient.momRecipient_Name",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momRecipient_MomRecipient_Name_cb59d396_z4xy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "领用人",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momRecipient_MomRecipient_Name",
                    "field" : "cb59d396-3edf-469d-a669-ad36d538ed65",
                    "fullPath" : "MomRecipient.MomRecipient_Name"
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
                  "path" : "momRecipient.momRecipient_Name",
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
                "id" : "momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "领用班组",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamId_MomTeamId_MomTeamName",
                  "field" : "526f9bb8-70c0-4a1e-944e-deab5af8860c",
                  "fullPath" : "MomTeamId.MomTeamId_MomTeamName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTeamId.momTeamId_MomTeamName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momTeamId_MomTeamId_MomTeamName_526f9bb8_kskb",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "领用班组",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momTeamId_MomTeamId_MomTeamName",
                    "field" : "526f9bb8-70c0-4a1e-944e-deab5af8860c",
                    "fullPath" : "MomTeamId.MomTeamId_MomTeamName"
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
                  "path" : "momTeamId.momTeamId_MomTeamName",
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
              "onSelectionChange" : null,
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : false,
              "autoFitColumns" : false,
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
              "editable" : "viewModel.stateMachine['editable']",
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : true,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 150,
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
              "pageList" : "50,100,200,500,1000",
              "pageSize" : 50,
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
        } ],
        "webcmds" : [ {
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "handler" : "Load"
          }, {
            "host" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "handler" : "Add"
          }, {
            "host" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "handler" : "Edit"
          }, {
            "host" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "handler" : "Save"
          }, {
            "host" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "handler" : "Cancel"
          }, {
            "host" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "handler" : "Remove"
          }, {
            "host" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "handler" : "ChangePage"
          }, {
            "host" : "12a9896e-6ccd-451d-94a5-dd64a6544641",
            "handler" : "Cancel"
          }, {
            "host" : "ed55b82f-b156-464f-869e-4652e63b7e0d",
            "handler" : "Load"
          }, {
            "host" : "8c51d5b4-c4ec-4b23-8bf3-2e435c5db0ea",
            "handler" : "Load"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "f41b1554-666c-422d-b7fa-fed9bb1e32d2",
            "handler" : "Filter"
          }, {
            "host" : "444b163f-88f1-410e-9da3-bbea9b806f66",
            "handler" : "Filter"
          }, {
            "host" : "467437ce-4a8d-45d9-a1e3-83c834b41a06",
            "handler" : "Filter"
          }, {
            "host" : "69bad448-66b5-4800-b462-1fd1e3d257be",
            "handler" : "Filter"
          }, {
            "host" : "fdce836a-a91c-42a7-950d-14887526f855",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "5c004275-474a-4586-9fa3-fabbb6483b93",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJJYHHLIST_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "bdecc92b-ce5a-4964-a0ff-3cbc37817581",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "a51c586a-cafa-4964-a9d3-0590e15f5c60",
            "handler" : "momNumberFieldValueChanged"
          }, {
            "host" : "bd7f93ef-7a4a-45ca-9d19-1ea246bbfb1a",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "fad62c1f-f2d6-4bd2-9ebb-a3e769a80c4f",
            "handler" : "myload"
          }, {
            "host" : "2a54f55f-3325-4f9d-88aa-415926b3a908",
            "handler" : "mysearch"
          }, {
            "host" : "ac9c9729-a57d-4de6-8f86-bae59be6dc2d",
            "handler" : "momNumberFieldValueChanged"
          } ],
          "code" : "LJJYHHLIST_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglfgmljejkljcrk-front",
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
          "fieldId" : "ff20bfd7-8963-4710-9306-fd3f614798be",
          "expression" : [ ]
        }, {
          "fieldId" : "776e189f-d45f-4fc1-aa9f-ad6dd7e25520",
          "expression" : [ ]
        } ],
        "metadataId" : "d363988a-c135-4fc8-9f17-6076777fa96e",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-gjat",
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
                "id" : "fdce836a-a91c-42a7-950d-14887526f855",
                "label" : "rootviewmodelFilter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
                "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Save",
                  "defaultValue" : null
                }, {
                  "name" : "commandName",
                  "shownName" : "保存后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "保存成功提示信息",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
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
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "ifSave",
                  "shownName" : "是否保存",
                  "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-jb6a",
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
                "id" : "bdecc92b-ce5a-4964-a0ff-3cbc37817581",
                "label" : "toolBarItemClick",
                "name" : "还回点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "5c004275-474a-4586-9fa3-fabbb6483b93",
                "label" : "LJJYHHLIST_frm_Controller",
                "name" : "零件借用还回列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-2zt5",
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
                "id" : "bd7f93ef-7a4a-45ca-9d19-1ea246bbfb1a",
                "label" : "toolBarItemClick2",
                "name" : "按钮点击事件2",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "5c004275-474a-4586-9fa3-fabbb6483b93",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "5c004275-474a-4586-9fa3-fabbb6483b93",
                "label" : "LJJYHHLIST_frm_Controller",
                "name" : "零件借用还回列表_frm_Controller"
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
                "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
                "label" : "Load1",
                "name" : "加载列表数据",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : ""
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "rootviewmodelFilter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "rootviewmodelFilter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}