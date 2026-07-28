{
  "Header" : {
    "Code" : "reportforms",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "报表",
    "FileName" : "reportforms.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "dd03f0d0-eb0a-4f1b-bbff-40b71a019e9c",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4c0e0051-1c30-4392-81cd-1078be4a3493",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "reportforms.frm",
      "Name" : "reportforms.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "dd03f0d0-eb0a-4f1b-bbff-40b71a019e9c",
    "Contents" : {
      "module" : {
        "id" : "reportforms",
        "code" : "reportforms",
        "name" : "报表",
        "caption" : "报表",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-19T03:59:25.234Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "c5176fc8-1e9b-4e10-8ce4-67082999c633",
          "eapiCode" : "reportforms_frm",
          "eapiName" : "报表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "152d61b9-3618-45ac-bdb0-36f41fa91e36",
                "path" : "ID",
                "originalId" : "152d61b9-3618-45ac-bdb0-36f41fa91e36",
                "label" : "id",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "f1748ac7-eedf-4867-9336-56c8170f072a",
                "path" : "Version",
                "originalId" : "f1748ac7-eedf-4867-9336-56c8170f072a",
                "label" : "version",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "originalId" : "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "name" : "仓库id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "143ad24d-e95b-4aa0-aeb5-2f68ccd12148",
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "originalId" : "143ad24d-e95b-4aa0-aeb5-2f68ccd12148",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "751d35c5-df22-4350-a7e8-a1107da9febe",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "originalId" : "751d35c5-df22-4350-a7e8-a1107da9febe",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "id" : "af2c7cf3-341f-40a6-a52c-a5569279d68c",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "originalId" : "af2c7cf3-341f-40a6-a52c-a5569279d68c",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode",
                    "name" : "仓库编码"
                  } ],
                  "primary" : "momWarehouseId",
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX2f2d"
                },
                "id" : "ea93a6a1-6c9d-466a-9bc5-af8550067f9d",
                "path" : "MomWarehouseId",
                "originalId" : "ea93a6a1-6c9d-466a-9bc5-af8550067f9d",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId",
                "name" : "仓库id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "2d026127-62e0-4b7c-b757-aa713ac7482f",
                    "path" : "MomReservoirArea.MomReservoirArea",
                    "originalId" : "2d026127-62e0-4b7c-b757-aa713ac7482f",
                    "label" : "momReservoirArea",
                    "code" : "MomReservoirArea",
                    "bindingPath" : "momReservoirArea.momReservoirArea",
                    "bindingField" : "momReservoirArea",
                    "name" : "库区id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "807ce272-3b01-45a0-a25b-be1a865b768a",
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "originalId" : "807ce272-3b01-45a0-a25b-be1a865b768a",
                    "label" : "momReservoirArea_ID",
                    "code" : "ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_ID",
                    "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "id" : "4c0e1de7-2c12-4f02-9355-91ba1f6ad94a",
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "originalId" : "4c0e1de7-2c12-4f02-9355-91ba1f6ad94a",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                    "name" : "库区编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "id" : "54650fa4-e615-4645-8d46-60b2911f9fcf",
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "originalId" : "54650fa4-e615-4645-8d46-60b2911f9fcf",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "name" : "库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "普通存储",
                        "value" : "0"
                      }, {
                        "name" : "烘焙存储",
                        "value" : "1"
                      }, {
                        "name" : "在制品存储",
                        "value" : "2"
                      }, {
                        "name" : "超期检修存储",
                        "value" : "3"
                      }, {
                        "name" : "报废存储",
                        "value" : "4"
                      } ],
                      "name" : "Enum"
                    },
                    "id" : "5b75088a-a96a-4b03-9434-eb2dc31bc059",
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                    "originalId" : "5b75088a-a96a-4b03-9434-eb2dc31bc059",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                    "name" : "库区类型"
                  } ],
                  "primary" : "momReservoirArea",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX2d02"
                },
                "id" : "50657aa0-ea15-49be-bf2f-8189e6913333",
                "path" : "MomReservoirArea",
                "originalId" : "50657aa0-ea15-49be-bf2f-8189e6913333",
                "label" : "momReservoirArea",
                "code" : "MomReservoirArea",
                "bindingPath" : "momReservoirArea",
                "bindingField" : "momReservoirArea",
                "name" : "库区id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "c130bc53-01e1-48f9-b388-e56882a1e678",
                    "path" : "MomGoodsAllocation.MomGoodsAllocation",
                    "originalId" : "c130bc53-01e1-48f9-b388-e56882a1e678",
                    "label" : "momGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                    "bindingField" : "momGoodsAllocation",
                    "name" : "入库货位"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "cbddc365-123b-4f0e-a113-a10863baf964",
                    "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                    "originalId" : "cbddc365-123b-4f0e-a113-a10863baf964",
                    "label" : "momGoodsAllocation_ID",
                    "code" : "ID",
                    "bindingPath" : "momGoodsAllocation.momGoodsAllocation_ID",
                    "bindingField" : "momGoodsAllocation_MomGoodsAllocation_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "id" : "1fc3f618-ac1d-4495-bfb9-83d16ccc812b",
                    "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "1fc3f618-ac1d-4495-bfb9-83d16ccc812b",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "name" : "货位"
                  } ],
                  "primary" : "momGoodsAllocation",
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXXC130"
                },
                "id" : "f75bd7a9-557c-4ad9-84c9-696e5c9f2d94",
                "path" : "MomGoodsAllocation",
                "originalId" : "f75bd7a9-557c-4ad9-84c9-696e5c9f2d94",
                "label" : "momGoodsAllocation",
                "code" : "MomGoodsAllocation",
                "bindingPath" : "momGoodsAllocation",
                "bindingField" : "momGoodsAllocation",
                "name" : "入库货位"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "8defe892-1072-4537-912a-73e1b8c61347",
                    "path" : "MomProductionPlan.MomProductionPlan",
                    "originalId" : "8defe892-1072-4537-912a-73e1b8c61347",
                    "label" : "momProductionPlan",
                    "code" : "MomProductionPlan",
                    "bindingPath" : "momProductionPlan.momProductionPlan",
                    "bindingField" : "momProductionPlan",
                    "name" : "生产计划id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "49b98fc5-a4de-4641-95f3-b45b79fdabe6",
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "originalId" : "49b98fc5-a4de-4641-95f3-b45b79fdabe6",
                    "label" : "momProductionPlan_ID",
                    "code" : "ID",
                    "bindingPath" : "momProductionPlan.momProductionPlan_ID",
                    "bindingField" : "momProductionPlan_MomProductionPlan_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "2024bab0-c4dd-4fbf-b059-bdb60973adb0",
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "originalId" : "2024bab0-c4dd-4fbf-b059-bdb60973adb0",
                    "label" : "momProductionPlan_momJobNumber",
                    "code" : "momJobNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momJobNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momJobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "8e22a0c8-9457-4932-9284-6db255a627d0",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "originalId" : "8e22a0c8-9457-4932-9284-6db255a627d0",
                    "label" : "momProductionPlan_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "15bd2a71-4b5d-42b9-9728-bccd44e2d729",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "originalId" : "15bd2a71-4b5d-42b9-9728-bccd44e2d729",
                    "label" : "momProductionPlan_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "name" : "部件名称"
                  } ],
                  "primary" : "momProductionPlan",
                  "displayName" : "生产管理",
                  "name" : "DGMOMGLCLFSCGL8def"
                },
                "id" : "602a278b-08cd-4d47-956c-ca1786996052",
                "path" : "MomProductionPlan",
                "originalId" : "602a278b-08cd-4d47-956c-ca1786996052",
                "label" : "momProductionPlan",
                "code" : "MomProductionPlan",
                "bindingPath" : "momProductionPlan",
                "bindingField" : "momProductionPlan",
                "name" : "生产计划id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 360,
                      "name" : "String"
                    },
                    "id" : "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
                    "path" : "MomPartList.MomPartList",
                    "originalId" : "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
                    "label" : "momPartList",
                    "code" : "MomPartList",
                    "bindingPath" : "momPartList.momPartList",
                    "bindingField" : "momPartList",
                    "name" : "零件清单id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "6518c3b6-3653-4a87-9716-232e1c553288",
                    "path" : "MomPartList.MomPartList_ID",
                    "originalId" : "6518c3b6-3653-4a87-9716-232e1c553288",
                    "label" : "momPartList_ID",
                    "code" : "ID",
                    "bindingPath" : "momPartList.momPartList_ID",
                    "bindingField" : "momPartList_MomPartList_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "fd505ad2-dab5-4e12-a4da-11317dc3b7b6",
                    "path" : "MomPartList.MomPartList_Farm",
                    "originalId" : "fd505ad2-dab5-4e12-a4da-11317dc3b7b6",
                    "label" : "momPartList_Farm",
                    "code" : "Farm",
                    "bindingPath" : "momPartList.momPartList_Farm",
                    "bindingField" : "momPartList_MomPartList_Farm",
                    "name" : "出产车间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "e01f9595-2a22-4660-97a3-e7b7ac656dd6",
                    "path" : "MomPartList.MomPartList_Drawing",
                    "originalId" : "e01f9595-2a22-4660-97a3-e7b7ac656dd6",
                    "label" : "momPartList_Drawing",
                    "code" : "Drawing",
                    "bindingPath" : "momPartList.momPartList_Drawing",
                    "bindingField" : "momPartList_MomPartList_Drawing",
                    "name" : "图号(零件图)"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ec71a6a1-9969-4b21-ab52-462fcf48c7fd",
                    "path" : "MomPartList.MomPartList_CompCode",
                    "originalId" : "ec71a6a1-9969-4b21-ab52-462fcf48c7fd",
                    "label" : "momPartList_CompCode",
                    "code" : "CompCode",
                    "bindingPath" : "momPartList.momPartList_CompCode",
                    "bindingField" : "momPartList_MomPartList_CompCode",
                    "name" : "零件编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "6250ae8b-4469-40fb-8e5a-30b873091aed",
                    "path" : "MomPartList.MomPartList_CompName",
                    "originalId" : "6250ae8b-4469-40fb-8e5a-30b873091aed",
                    "label" : "momPartList_CompName",
                    "code" : "CompName",
                    "bindingPath" : "momPartList.momPartList_CompName",
                    "bindingField" : "momPartList_MomPartList_CompName",
                    "name" : "零件名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "a6086d32-7db1-4872-94c3-163e2ad0a9a7",
                    "path" : "MomPartList.MomPartList_Qty",
                    "originalId" : "a6086d32-7db1-4872-94c3-163e2ad0a9a7",
                    "label" : "momPartList_Qty",
                    "code" : "Qty",
                    "bindingPath" : "momPartList.momPartList_Qty",
                    "bindingField" : "momPartList_MomPartList_Qty",
                    "name" : "数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "46aee74a-9792-4446-961c-9df68bada3b8",
                    "path" : "MomPartList.MomPartList_Mrl",
                    "originalId" : "46aee74a-9792-4446-961c-9df68bada3b8",
                    "label" : "momPartList_Mrl",
                    "code" : "Mrl",
                    "bindingPath" : "momPartList.momPartList_Mrl",
                    "bindingField" : "momPartList_MomPartList_Mrl",
                    "name" : "材料"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "8ce3089a-81db-4deb-acda-9f4d01dd6c1b",
                    "path" : "MomPartList.MomPartList_SingleWeight",
                    "originalId" : "8ce3089a-81db-4deb-acda-9f4d01dd6c1b",
                    "label" : "momPartList_SingleWeight",
                    "code" : "SingleWeight",
                    "bindingPath" : "momPartList.momPartList_SingleWeight",
                    "bindingField" : "momPartList_MomPartList_SingleWeight",
                    "name" : "单重"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "9bce2082-961c-48fb-aaea-a76b1fd4df0c",
                    "path" : "MomPartList.MomPartList_Diameter",
                    "originalId" : "9bce2082-961c-48fb-aaea-a76b1fd4df0c",
                    "label" : "momPartList_Diameter",
                    "code" : "Diameter",
                    "bindingPath" : "momPartList.momPartList_Diameter",
                    "bindingField" : "momPartList_MomPartList_Diameter",
                    "name" : "直径"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ac9836b9-eccf-42a8-ad75-44c5b376bb6e",
                    "path" : "MomPartList.MomPartList_WallThick",
                    "originalId" : "ac9836b9-eccf-42a8-ad75-44c5b376bb6e",
                    "label" : "momPartList_WallThick",
                    "code" : "WallThick",
                    "bindingPath" : "momPartList.momPartList_WallThick",
                    "bindingField" : "momPartList_MomPartList_WallThick",
                    "name" : "壁厚"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "6b5a5baf-9b97-4ca5-8cc3-5c15b65f6c81",
                    "path" : "MomPartList.MomPartList_Len",
                    "originalId" : "6b5a5baf-9b97-4ca5-8cc3-5c15b65f6c81",
                    "label" : "momPartList_Len",
                    "code" : "Len",
                    "bindingPath" : "momPartList.momPartList_Len",
                    "bindingField" : "momPartList_MomPartList_Len",
                    "name" : "长度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "4554ddac-8ae9-4a01-965a-faf12b56b206",
                    "path" : "MomPartList.MomPartList_Width",
                    "originalId" : "4554ddac-8ae9-4a01-965a-faf12b56b206",
                    "label" : "momPartList_Width",
                    "code" : "Width",
                    "bindingPath" : "momPartList.momPartList_Width",
                    "bindingField" : "momPartList_MomPartList_Width",
                    "name" : "宽度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "9d4bf67d-6e8b-4f1d-945f-8947af5224ff",
                    "path" : "MomPartList.MomPartList_Height",
                    "originalId" : "9d4bf67d-6e8b-4f1d-945f-8947af5224ff",
                    "label" : "momPartList_Height",
                    "code" : "Height",
                    "bindingPath" : "momPartList.momPartList_Height",
                    "bindingField" : "momPartList_MomPartList_Height",
                    "name" : "高度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "e14ed1dd-e059-41d6-94b5-4c2894e0b5d1",
                    "path" : "MomPartList.MomPartList_BlankSize",
                    "originalId" : "e14ed1dd-e059-41d6-94b5-4c2894e0b5d1",
                    "label" : "momPartList_BlankSize",
                    "code" : "BlankSize",
                    "bindingPath" : "momPartList.momPartList_BlankSize",
                    "bindingField" : "momPartList_MomPartList_BlankSize",
                    "name" : "下料尺寸"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "9e9b6504-b568-4565-ab49-b40a5299ad7a",
                    "path" : "MomPartList.MomPartList_RouteLine",
                    "originalId" : "9e9b6504-b568-4565-ab49-b40a5299ad7a",
                    "label" : "momPartList_RouteLine",
                    "code" : "RouteLine",
                    "bindingPath" : "momPartList.momPartList_RouteLine",
                    "bindingField" : "momPartList_MomPartList_RouteLine",
                    "name" : "工艺路线"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "7b7e0463-4c8b-4708-86b6-beefaf300774",
                    "path" : "MomPartList.MomPartList_Thick",
                    "originalId" : "7b7e0463-4c8b-4708-86b6-beefaf300774",
                    "label" : "momPartList_Thick",
                    "code" : "Thick",
                    "bindingPath" : "momPartList.momPartList_Thick",
                    "bindingField" : "momPartList_MomPartList_Thick",
                    "name" : "厚度"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "PLM零件规格",
                    "id" : "adf08705-aff1-439e-8971-e55f67ed1e61",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_PlmGuige",
                    "label" : "momPartList_PlmGuige",
                    "code" : "PlmGuige",
                    "originalId" : "adf08705-aff1-439e-8971-e55f67ed1e61",
                    "bindingPath" : "momPartList.momPartList_PlmGuige",
                    "bindingField" : "momPartList_MomPartList_PlmGuige"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "所属部件GUID",
                    "id" : "0bfb4c21-a1e6-4d07-9b36-752cc6321571",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartList.MomPartList_SsbjGuid",
                    "label" : "momPartList_SsbjGuid",
                    "code" : "SsbjGuid",
                    "originalId" : "0bfb4c21-a1e6-4d07-9b36-752cc6321571",
                    "bindingPath" : "momPartList.momPartList_SsbjGuid",
                    "bindingField" : "momPartList_MomPartList_SsbjGuid"
                  } ],
                  "primary" : "momPartList",
                  "displayName" : "零件清单实体",
                  "name" : "DgFgmComponentAA13"
                },
                "id" : "501e88ad-c2fc-4be0-b5a5-4e9ddef56954",
                "path" : "MomPartList",
                "originalId" : "501e88ad-c2fc-4be0-b5a5-4e9ddef56954",
                "label" : "momPartList",
                "code" : "MomPartList",
                "bindingPath" : "momPartList",
                "bindingField" : "momPartList",
                "name" : "零件清单id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "a9403ae9-cbd0-415b-b9b5-2dd85c02e3d8",
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "a9403ae9-1961-459e-8e08-c613ea144d1c",
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "a9403ae9-db7d-4441-a911-2d11ca7e8a44",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "a9403ae9-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfoA940",
                  "displayName" : "更新信息"
                },
                "id" : "a9403ae9-8d34-4323-8b5d-fdeff7d4d511",
                "path" : "MomCreateEdit",
                "originalId" : "a9403ae9-8d34-4323-8b5d-fdeff7d4d511",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "name" : "新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "e17802c0-7f1d-4a86-acb3-eb77c5c8de94",
                "path" : "MomBoxNo",
                "originalId" : "e17802c0-7f1d-4a86-acb3-eb77c5c8de94",
                "label" : "momBoxNo",
                "code" : "MomBoxNo",
                "bindingPath" : "momBoxNo",
                "bindingField" : "momBoxNo",
                "name" : "箱号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "id" : "d497a46b-5df2-479c-babe-363db803e686",
                "path" : "CurrentInventory",
                "originalId" : "d497a46b-5df2-479c-babe-363db803e686",
                "label" : "currentInventory",
                "code" : "CurrentInventory",
                "bindingPath" : "currentInventory",
                "bindingField" : "currentInventory",
                "name" : "当前·库存"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "工号",
                "id" : "61fa327b-f154-41b2-94ac-c90e7c6d1566",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJobNumber",
                "label" : "momJobNumber",
                "code" : "MomJobNumber",
                "originalId" : "61fa327b-f154-41b2-94ac-c90e7c6d1566",
                "bindingPath" : "momJobNumber",
                "bindingField" : "momJobNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "部件图号",
                "id" : "3699f1e7-52c8-4879-b466-b6f69335c5db",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartDrawingNo",
                "label" : "momPartDrawingNo",
                "code" : "MomPartDrawingNo",
                "originalId" : "3699f1e7-52c8-4879-b466-b6f69335c5db",
                "bindingPath" : "momPartDrawingNo",
                "bindingField" : "momPartDrawingNo"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "部件guid",
                "id" : "d90d3a47-6162-4fb7-897d-0eadad7cec61",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBJGUID",
                "label" : "momBJGUID",
                "code" : "MomBJGUID",
                "originalId" : "d90d3a47-6162-4fb7-897d-0eadad7cec61",
                "bindingPath" : "momBJGUID",
                "bindingField" : "momBJGUID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "物料ID",
                "id" : "2524ce66-ae9f-47f9-94e4-d72d340c546b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterialId",
                "label" : "momMaterialId",
                "code" : "MomMaterialId",
                "originalId" : "2524ce66-ae9f-47f9-94e4-d72d340c546b",
                "bindingPath" : "momMaterialId",
                "bindingField" : "momMaterialId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "物料编码",
                "id" : "63e6200e-8514-4d85-b027-890872827d4e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterialCode",
                "label" : "momMaterialCode",
                "code" : "MomMaterialCode",
                "originalId" : "63e6200e-8514-4d85-b027-890872827d4e",
                "bindingPath" : "momMaterialCode",
                "bindingField" : "momMaterialCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "f7dd0391-206b-410c-be0b-594e2660ffac",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "f7dd0391-206b-410c-be0b-594e2660ffac",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              } ],
              "primary" : "id",
              "displayName" : "零件出入库报表",
              "name" : "DGMOMGLSYMLJCRKBB"
            },
            "id" : "cdbb6ce7-246e-47aa-91c6-7b2b17256864",
            "label" : "dgmomglsymljcrkbbs",
            "code" : "DGMOMGLSYMLJCRKBB",
            "name" : "零件出入库报表"
          } ],
          "variables" : [ ],
          "sourceType" : "vo",
          "id" : "3f41a782-443b-42ac-bf99-7edb48a52896",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/reportforms_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "reportforms_frm",
          "name" : "报表_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "reportforms_state_machine",
          "name" : "报表_frm",
          "uri" : "d7636171-3da0-4697-835d-77fc5aef1408",
          "code" : "reportforms_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库报表",
          "fields" : [ ],
          "stateMachine" : "reportforms_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "执行加载页面后初始方法",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "{UISTATE~/#{root-component}/action}"
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "code" : "LoadAndAdd1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "LoadAndAdd",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "code" : "LoadAndView1",
            "name" : "查看一条数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "LoadAndView",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "code" : "LoadAndEdit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待编辑数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "LoadAndEdit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "Add",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "Edit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Save",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "code" : "ChangeItem1",
            "name" : "切换上一条或下一条1",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "prev"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "code" : "ChangeItem2",
            "name" : "切换上一条或下一条2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "next"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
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
                  "id" : "container_6569",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper"
                  },
                  "visible" : true,
                  "contents" : [ {
                    "id" : "section_6569",
                    "type" : "Section",
                    "appearance" : {
                      "class" : "f-section-tabs f-section-in-mainsubcard"
                    },
                    "visible" : true,
                    "mainTitle" : "主标题",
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
                      "id" : "tab_6569",
                      "type" : "Tab",
                      "controlSource" : "Farris",
                      "appearance" : {
                        "class" : "f-component-tabs f-tabs-has-grid"
                      },
                      "selected" : "tabpage_6569",
                      "size" : null,
                      "position" : "top",
                      "contentFill" : false,
                      "autoTitleWidth" : true,
                      "titleLength" : 7,
                      "contents" : [ {
                        "id" : "tabpage_6569",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "库存查询",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "externalcontainer_6689",
                          "type" : "ExternalContainer",
                          "appearance" : {
                            "class" : "position-relative",
                            "style" : "height:85vh"
                          },
                          "visible" : true,
                          "useIsolateJs" : false,
                          "externalCmp" : "InventoryInquiry-bgya-component",
                          "component" : "InventoryInquiry-bgya-component-InventoryInquiry-root-component"
                        } ],
                        "toolbar" : {
                          "id" : "tab_toolbar_6569",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ ]
                        },
                        "enableExtend" : false,
                        "extendTemplate" : "",
                        "visible" : true
                      }, {
                        "id" : "tab-page-mkkx",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "货位查询",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "externalcontainer_2055",
                          "type" : "ExternalContainer",
                          "appearance" : {
                            "class" : "position-relative",
                            "style" : "height:85vh"
                          },
                          "visible" : true,
                          "useIsolateJs" : false,
                          "externalCmp" : "SpaceInventory-w2am-component",
                          "component" : "SpaceInventory-w2am-component-SpaceInventory-root-component"
                        } ],
                        "toolbar" : {
                          "id" : "tab-toolbar-mkkx",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ ]
                        },
                        "enableExtend" : false,
                        "extendTemplate" : "",
                        "visible" : true
                      }, {
                        "id" : "tab-page-rpfk",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "零件清单库存",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "externalcontainer_2751",
                          "type" : "ExternalContainer",
                          "appearance" : {
                            "class" : "position-relative",
                            "style" : "height:85vh"
                          },
                          "visible" : true,
                          "useIsolateJs" : false,
                          "externalCmp" : "PartsListInventory-ihda-component",
                          "component" : "PartsListInventory-ihda-component-PartsListInventory-root-component"
                        } ],
                        "toolbar" : {
                          "id" : "tab-toolbar-rpfk",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ ]
                        },
                        "enableExtend" : false,
                        "extendTemplate" : "",
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "visible" : true,
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "tab-page-mkkx"
                    } ],
                    "isScrollSpyItem" : false,
                    "toolbar" : {
                      "type" : "SectionToolbar",
                      "position" : "inHead",
                      "contents" : [ ]
                    }
                  } ],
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
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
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
        "expressions" : [ ],
        "metadataId" : "dd03f0d0-eb0a-4f1b-bbff-40b71a019e9c",
        "actions" : [ {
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
                  "value" : "{UISTATE~/#{root-component}/action}"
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
          "id" : "InventoryInquiry-bgya-component",
          "uri" : "ee5518b2-a037-4c60-a1ac-8f58adb7c892",
          "name" : "库存查询",
          "code" : "InventoryInquiry",
          "fileName" : "InventoryInquiry.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_6689",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        }, {
          "id" : "SpaceInventory-w2am-component",
          "uri" : "62c8435f-fb8e-460d-9100-66bef01f8534",
          "name" : "货位库存",
          "code" : "SpaceInventory",
          "fileName" : "SpaceInventory.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ {
              "code" : "load",
              "name" : "load",
              "command" : "Load1",
              "path" : "root-viewmodel.Load1",
              "componentId" : "root-component"
            } ],
            "states" : [ ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_2055",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        }, {
          "id" : "PartsListInventory-ihda-component",
          "uri" : "d29da968-5828-46ab-b2a0-151bee988185",
          "name" : "零件清单库存",
          "code" : "PartsListInventory",
          "fileName" : "PartsListInventory.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_2751",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        } ],
        "isComposedFrm" : true
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true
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