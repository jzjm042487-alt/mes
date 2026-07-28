{
  "Header" : {
    "Code" : "InventoryInquiry",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "库存查询",
    "FileName" : "InventoryInquiry.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "ee5518b2-a037-4c60-a1ac-8f58adb7c892",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "7434d7b6-f7ea-40bc-81dd-f8ec7cc07851",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "InventoryInquiry.frm",
      "Name" : "InventoryInquiry.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "ee5518b2-a037-4c60-a1ac-8f58adb7c892",
    "Contents" : {
      "module" : {
        "id" : "InventoryInquiry",
        "code" : "InventoryInquiry",
        "name" : "库存查询",
        "caption" : "库存查询",
        "type" : "Module",
        "creator" : "wj123",
        "creationDate" : "2023-10-19T02:52:27.076Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "3ec8f7ab-dc1a-45ff-abf1-a1e1f40f936d",
          "eapiCode" : "InventoryInquiry_frm",
          "eapiName" : "库存查询_frm",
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
                "id" : "ea0a5704-b301-41e8-bf2d-b923f4e3d2f1",
                "path" : "ID",
                "originalId" : "ea0a5704-b301-41e8-bf2d-b923f4e3d2f1",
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
                "id" : "b8b352c1-566b-4363-93bc-a125aeb962f5",
                "path" : "Version",
                "originalId" : "b8b352c1-566b-4363-93bc-a125aeb962f5",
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
                    "id" : "6e6c5a15-6d0f-418a-9e16-8bac633b6a55",
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "originalId" : "6e6c5a15-6d0f-418a-9e16-8bac633b6a55",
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
                    "id" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "originalId" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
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
                    "id" : "c42762c5-a08f-48c9-9d30-9df3408cac8f",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "originalId" : "c42762c5-a08f-48c9-9d30-9df3408cac8f",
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
                "id" : "416f10c4-cedc-41d9-9296-4ab770b005d4",
                "path" : "MomWarehouseId",
                "originalId" : "416f10c4-cedc-41d9-9296-4ab770b005d4",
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
                    "id" : "15280a95-11e0-4a4c-82c4-d54d12118a9e",
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "originalId" : "15280a95-11e0-4a4c-82c4-d54d12118a9e",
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
                    "id" : "3dfab183-6b1d-498a-b9f1-8826b03e628c",
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "originalId" : "3dfab183-6b1d-498a-b9f1-8826b03e628c",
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
                    "id" : "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "originalId" : "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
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
                      } ],
                      "name" : "Enum"
                    },
                    "id" : "49b0e32c-8def-40a9-b0ed-aa8b46db1152",
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                    "originalId" : "49b0e32c-8def-40a9-b0ed-aa8b46db1152",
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
                "id" : "c8f1479a-8264-4d15-8a12-e76f61dab7de",
                "path" : "MomReservoirArea",
                "originalId" : "c8f1479a-8264-4d15-8a12-e76f61dab7de",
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
                    "id" : "7253a9ac-4e03-423b-9106-ddf92e11bcd3",
                    "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                    "originalId" : "7253a9ac-4e03-423b-9106-ddf92e11bcd3",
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
                    "id" : "a853a6da-206e-460d-844f-983722c7dd59",
                    "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "a853a6da-206e-460d-844f-983722c7dd59",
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
                "id" : "7a83bafd-27a9-4a6a-99e7-06787af9003b",
                "path" : "MomGoodsAllocation",
                "originalId" : "7a83bafd-27a9-4a6a-99e7-06787af9003b",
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
                    "id" : "7491a43b-a486-4e45-89cb-4409b9e1d108",
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "originalId" : "7491a43b-a486-4e45-89cb-4409b9e1d108",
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
                    "id" : "2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86",
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "originalId" : "2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86",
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
                    "id" : "c0522179-0e8f-4995-b51e-a07d6770577c",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "originalId" : "c0522179-0e8f-4995-b51e-a07d6770577c",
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
                    "id" : "16de1341-32f4-43e2-b86e-0c4107ca2ae5",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "originalId" : "16de1341-32f4-43e2-b86e-0c4107ca2ae5",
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
                "id" : "9f7b117b-ba4a-4c70-8b6d-571c53ff790a",
                "path" : "MomProductionPlan",
                "originalId" : "9f7b117b-ba4a-4c70-8b6d-571c53ff790a",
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
                      "length" : 36,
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
                    "id" : "fc5d8293-6daa-41cc-8ee4-0ddba80f42eb",
                    "path" : "MomPartList.MomPartList_ID",
                    "originalId" : "fc5d8293-6daa-41cc-8ee4-0ddba80f42eb",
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
                    "id" : "11d4f255-4529-43e9-bc84-574e7fe9c86e",
                    "path" : "MomPartList.MomPartList_Farm",
                    "originalId" : "11d4f255-4529-43e9-bc84-574e7fe9c86e",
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
                    "id" : "eacfae3d-4228-4390-be0a-93aad16ea180",
                    "path" : "MomPartList.MomPartList_Drawing",
                    "originalId" : "eacfae3d-4228-4390-be0a-93aad16ea180",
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
                    "id" : "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
                    "path" : "MomPartList.MomPartList_CompCode",
                    "originalId" : "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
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
                    "id" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
                    "path" : "MomPartList.MomPartList_CompName",
                    "originalId" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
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
                    "id" : "5dc75c29-1eef-45aa-badb-13295253f5dc",
                    "path" : "MomPartList.MomPartList_Qty",
                    "originalId" : "5dc75c29-1eef-45aa-badb-13295253f5dc",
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
                    "id" : "1549ad05-8660-4f25-83ca-4f1734b60332",
                    "path" : "MomPartList.MomPartList_Mrl",
                    "originalId" : "1549ad05-8660-4f25-83ca-4f1734b60332",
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
                    "id" : "109b76e2-7130-4f83-9307-1cb5b6f5d098",
                    "path" : "MomPartList.MomPartList_SingleWeight",
                    "originalId" : "109b76e2-7130-4f83-9307-1cb5b6f5d098",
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
                    "id" : "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
                    "path" : "MomPartList.MomPartList_Diameter",
                    "originalId" : "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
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
                    "id" : "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
                    "path" : "MomPartList.MomPartList_WallThick",
                    "originalId" : "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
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
                    "id" : "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
                    "path" : "MomPartList.MomPartList_Len",
                    "originalId" : "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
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
                    "id" : "6267c4b6-8a15-44e9-b0dc-53f681be137f",
                    "path" : "MomPartList.MomPartList_Width",
                    "originalId" : "6267c4b6-8a15-44e9-b0dc-53f681be137f",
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
                    "id" : "305a0e86-95dc-481d-9e62-7b31b653f765",
                    "path" : "MomPartList.MomPartList_Height",
                    "originalId" : "305a0e86-95dc-481d-9e62-7b31b653f765",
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
                    "id" : "049e21c6-4638-462b-b302-9bce69bd8562",
                    "path" : "MomPartList.MomPartList_BlankSize",
                    "originalId" : "049e21c6-4638-462b-b302-9bce69bd8562",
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
                    "id" : "b3137644-c18b-4df9-93ab-fb614fc227c1",
                    "path" : "MomPartList.MomPartList_RouteLine",
                    "originalId" : "b3137644-c18b-4df9-93ab-fb614fc227c1",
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
                    "id" : "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
                    "path" : "MomPartList.MomPartList_Thick",
                    "originalId" : "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
                    "label" : "momPartList_Thick",
                    "code" : "Thick",
                    "bindingPath" : "momPartList.momPartList_Thick",
                    "bindingField" : "momPartList_MomPartList_Thick",
                    "name" : "厚度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomPartList.MomPartList_PlmGuige",
                    "id" : "0c4a198b-13ab-4f96-8eef-6423a2d68ccb",
                    "originalId" : "0c4a198b-13ab-4f96-8eef-6423a2d68ccb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "label" : "momPartList_PlmGuige",
                    "code" : "PlmGuige",
                    "bindingField" : "momPartList_MomPartList_PlmGuige",
                    "bindingPath" : "momPartList.momPartList_PlmGuige",
                    "name" : "PLM零件规格"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomPartList.MomPartList_SsbjGuid",
                    "id" : "f5db7c71-fe15-4432-91a7-917b7d51385b",
                    "originalId" : "f5db7c71-fe15-4432-91a7-917b7d51385b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "label" : "momPartList_SsbjGuid",
                    "code" : "SsbjGuid",
                    "bindingField" : "momPartList_MomPartList_SsbjGuid",
                    "bindingPath" : "momPartList.momPartList_SsbjGuid",
                    "name" : "所属部件GUID"
                  } ],
                  "primary" : "momPartList",
                  "displayName" : "零件清单实体",
                  "name" : "DgFgmComponentAA13"
                },
                "id" : "73203ad9-09e7-4fd4-8f62-f8a9f7d1ada2",
                "path" : "MomPartList",
                "originalId" : "73203ad9-09e7-4fd4-8f62-f8a9f7d1ada2",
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
                    "id" : "63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "63caf5b3-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "63caf5b3-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "63caf5b3-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo63ca",
                  "displayName" : "更新信息"
                },
                "id" : "63caf5b3-3e5f-4834-a95e-f3454994620b",
                "path" : "MomCreateEdit",
                "originalId" : "63caf5b3-3e5f-4834-a95e-f3454994620b",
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
                "id" : "fb28562c-cea4-4a98-9e3e-92fe7a0b95e7",
                "path" : "MomBoxNo",
                "originalId" : "fb28562c-cea4-4a98-9e3e-92fe7a0b95e7",
                "label" : "momBoxNo",
                "code" : "MomBoxNo",
                "bindingPath" : "momBoxNo",
                "bindingField" : "momBoxNo",
                "name" : "箱号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "CurrentInventory",
                "id" : "0e4f94a5-137d-4a76-a1e3-261561c590a8",
                "originalId" : "0e4f94a5-137d-4a76-a1e3-261561c590a8",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "label" : "currentInventory",
                "code" : "CurrentInventory",
                "bindingField" : "currentInventory",
                "bindingPath" : "currentInventory",
                "name" : "当前·库存"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomJobNumber",
                "id" : "38864fa3-142f-474b-88ea-588677b48d93",
                "originalId" : "38864fa3-142f-474b-88ea-588677b48d93",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momJobNumber",
                "code" : "MomJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "name" : "工号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomPartDrawingNo",
                "id" : "77a0afe9-d5bf-4538-8371-7a186d2aea05",
                "originalId" : "77a0afe9-d5bf-4538-8371-7a186d2aea05",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momPartDrawingNo",
                "code" : "MomPartDrawingNo",
                "bindingField" : "momPartDrawingNo",
                "bindingPath" : "momPartDrawingNo",
                "name" : "部件图号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomBJGUID",
                "id" : "7e4e1b21-ea8f-463b-8484-7a9f923e63d2",
                "originalId" : "7e4e1b21-ea8f-463b-8484-7a9f923e63d2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momBJGUID",
                "code" : "MomBJGUID",
                "bindingField" : "momBJGUID",
                "bindingPath" : "momBJGUID",
                "name" : "部件guid"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomMaterialId",
                "id" : "a4420315-7471-4029-8def-b789d28f2aa6",
                "originalId" : "a4420315-7471-4029-8def-b789d28f2aa6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momMaterialId",
                "code" : "MomMaterialId",
                "bindingField" : "momMaterialId",
                "bindingPath" : "momMaterialId",
                "name" : "物料ID"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomMaterialCode",
                "id" : "614ebbc3-baf0-407a-8b94-1b4cabda5d14",
                "originalId" : "614ebbc3-baf0-407a-8b94-1b4cabda5d14",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momMaterialCode",
                "code" : "MomMaterialCode",
                "bindingField" : "momMaterialCode",
                "bindingPath" : "momMaterialCode",
                "name" : "物料编码"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomDataState",
                "id" : "cc0e828c-9a36-44be-96f6-cfa50aca8f93",
                "originalId" : "cc0e828c-9a36-44be-96f6-cfa50aca8f93",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              } ],
              "primary" : "id",
              "displayName" : "零件出入库报表",
              "name" : "DGMOMGLSYMLJCRKBB"
            },
            "id" : "7c0d2075-81d7-476d-a7f5-152c7ad3c791",
            "label" : "dgmomglsymljcrkbbs",
            "code" : "DGMOMGLSYMLJCRKBB",
            "name" : "零件出入库报表"
          } ],
          "variables" : [ ],
          "sourceType" : "vo",
          "id" : "ffeb716d-2d01-4427-b642-70921d88d0e9",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/InventoryInquiry_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "InventoryInquiry_frm",
          "name" : "库存查询_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "InventoryInquiry_state_machine",
          "name" : "库存查询_frm",
          "uri" : "ff481296-776a-4fe0-ae1d-05b36a8fa983",
          "code" : "InventoryInquiry_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库报表",
          "fields" : [ ],
          "stateMachine" : "InventoryInquiry_state_machine",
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
          "name" : "零件出入库报表",
          "fields" : [ {
            "type" : "Form",
            "id" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a853a6da-206e-460d-844f-983722c7dd59",
            "fieldName" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "11d4f255-4529-43e9-bc84-574e7fe9c86e",
            "fieldName" : "momPartList_MomPartList_Farm",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
            "fieldName" : "momPartList_MomPartList_CompCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
            "fieldName" : "momPartList_MomPartList_CompName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1549ad05-8660-4f25-83ca-4f1734b60332",
            "fieldName" : "momPartList_MomPartList_Mrl",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "109b76e2-7130-4f83-9307-1cb5b6f5d098",
            "fieldName" : "momPartList_MomPartList_SingleWeight",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
            "fieldName" : "momPartList_MomPartList_Diameter",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
            "fieldName" : "momPartList_MomPartList_WallThick",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
            "fieldName" : "momPartList_MomPartList_Len",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6267c4b6-8a15-44e9-b0dc-53f681be137f",
            "fieldName" : "momPartList_MomPartList_Width",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "305a0e86-95dc-481d-9e62-7b31b653f765",
            "fieldName" : "momPartList_MomPartList_Height",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b3137644-c18b-4df9-93ab-fb614fc227c1",
            "fieldName" : "momPartList_MomPartList_RouteLine",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
            "fieldName" : "momPartList_MomPartList_Thick",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0e4f94a5-137d-4a76-a1e3-261561c590a8",
            "fieldName" : "currentInventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "当前库存"
            }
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
              "value" : "#{root-component}"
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
                  "id" : "ea0a5704-b301-41e8-bf2d-b923f4e3d2f1",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "ea0a5704-b301-41e8-bf2d-b923f4e3d2f1",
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
                  "id" : "b8b352c1-566b-4363-93bc-a125aeb962f5",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "b8b352c1-566b-4363-93bc-a125aeb962f5",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
                  "labelCode" : "MomWarehouseId.MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "仓库id",
                  "control" : {
                    "id" : "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6e6c5a15-6d0f-418a-9e16-8bac633b6a55",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "6e6c5a15-6d0f-418a-9e16-8bac633b6a55",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c42762c5-a08f-48c9-9d30-9df3408cac8f",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "c42762c5-a08f-48c9-9d30-9df3408cac8f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2d026127-62e0-4b7c-b757-aa713ac7482f",
                  "labelCode" : "MomReservoirArea.MomReservoirArea",
                  "code" : "MomReservoirArea",
                  "name" : "库区id",
                  "control" : {
                    "id" : "2d026127-62e0-4b7c-b757-aa713ac7482f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "15280a95-11e0-4a4c-82c4-d54d12118a9e",
                  "labelCode" : "MomReservoirArea.MomReservoirArea_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "15280a95-11e0-4a4c-82c4-d54d12118a9e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3dfab183-6b1d-498a-b9f1-8826b03e628c",
                  "labelCode" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "3dfab183-6b1d-498a-b9f1-8826b03e628c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
                  "labelCode" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "49b0e32c-8def-40a9-b0ed-aa8b46db1152",
                  "labelCode" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                  "code" : "MomReservoirAreaType",
                  "name" : "库区类型",
                  "control" : {
                    "id" : "49b0e32c-8def-40a9-b0ed-aa8b46db1152",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "c130bc53-01e1-48f9-b388-e56882a1e678",
                  "labelCode" : "MomGoodsAllocation.MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "入库货位",
                  "control" : {
                    "id" : "c130bc53-01e1-48f9-b388-e56882a1e678",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7253a9ac-4e03-423b-9106-ddf92e11bcd3",
                  "labelCode" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "7253a9ac-4e03-423b-9106-ddf92e11bcd3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a853a6da-206e-460d-844f-983722c7dd59",
                  "labelCode" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "a853a6da-206e-460d-844f-983722c7dd59",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8defe892-1072-4537-912a-73e1b8c61347",
                  "labelCode" : "MomProductionPlan.MomProductionPlan",
                  "code" : "MomProductionPlan",
                  "name" : "生产计划id",
                  "control" : {
                    "id" : "8defe892-1072-4537-912a-73e1b8c61347",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7491a43b-a486-4e45-89cb-4409b9e1d108",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "7491a43b-a486-4e45-89cb-4409b9e1d108",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c0522179-0e8f-4995-b51e-a07d6770577c",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "c0522179-0e8f-4995-b51e-a07d6770577c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "16de1341-32f4-43e2-b86e-0c4107ca2ae5",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                  "code" : "momPartsDrawingName",
                  "name" : "部件名称",
                  "control" : {
                    "id" : "16de1341-32f4-43e2-b86e-0c4107ca2ae5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
                  "labelCode" : "MomPartList.MomPartList",
                  "code" : "MomPartList",
                  "name" : "零件清单id",
                  "control" : {
                    "id" : "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fc5d8293-6daa-41cc-8ee4-0ddba80f42eb",
                  "labelCode" : "MomPartList.MomPartList_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "fc5d8293-6daa-41cc-8ee4-0ddba80f42eb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "11d4f255-4529-43e9-bc84-574e7fe9c86e",
                  "labelCode" : "MomPartList.MomPartList_Farm",
                  "code" : "Farm",
                  "name" : "出产车间",
                  "control" : {
                    "id" : "11d4f255-4529-43e9-bc84-574e7fe9c86e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "eacfae3d-4228-4390-be0a-93aad16ea180",
                  "labelCode" : "MomPartList.MomPartList_Drawing",
                  "code" : "Drawing",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "eacfae3d-4228-4390-be0a-93aad16ea180",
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
                  "id" : "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
                  "labelCode" : "MomPartList.MomPartList_CompCode",
                  "code" : "CompCode",
                  "name" : "零件编码",
                  "control" : {
                    "id" : "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
                  "labelCode" : "MomPartList.MomPartList_CompName",
                  "code" : "CompName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5dc75c29-1eef-45aa-badb-13295253f5dc",
                  "labelCode" : "MomPartList.MomPartList_Qty",
                  "code" : "Qty",
                  "name" : "数量",
                  "control" : {
                    "id" : "5dc75c29-1eef-45aa-badb-13295253f5dc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1549ad05-8660-4f25-83ca-4f1734b60332",
                  "labelCode" : "MomPartList.MomPartList_Mrl",
                  "code" : "Mrl",
                  "name" : "材料",
                  "control" : {
                    "id" : "1549ad05-8660-4f25-83ca-4f1734b60332",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "109b76e2-7130-4f83-9307-1cb5b6f5d098",
                  "labelCode" : "MomPartList.MomPartList_SingleWeight",
                  "code" : "SingleWeight",
                  "name" : "单重",
                  "control" : {
                    "id" : "109b76e2-7130-4f83-9307-1cb5b6f5d098",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
                  "labelCode" : "MomPartList.MomPartList_Diameter",
                  "code" : "Diameter",
                  "name" : "直径",
                  "control" : {
                    "id" : "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
                  "labelCode" : "MomPartList.MomPartList_WallThick",
                  "code" : "WallThick",
                  "name" : "壁厚",
                  "control" : {
                    "id" : "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
                  "labelCode" : "MomPartList.MomPartList_Len",
                  "code" : "Len",
                  "name" : "长度",
                  "control" : {
                    "id" : "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6267c4b6-8a15-44e9-b0dc-53f681be137f",
                  "labelCode" : "MomPartList.MomPartList_Width",
                  "code" : "Width",
                  "name" : "宽度",
                  "control" : {
                    "id" : "6267c4b6-8a15-44e9-b0dc-53f681be137f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "305a0e86-95dc-481d-9e62-7b31b653f765",
                  "labelCode" : "MomPartList.MomPartList_Height",
                  "code" : "Height",
                  "name" : "高度",
                  "control" : {
                    "id" : "305a0e86-95dc-481d-9e62-7b31b653f765",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "049e21c6-4638-462b-b302-9bce69bd8562",
                  "labelCode" : "MomPartList.MomPartList_BlankSize",
                  "code" : "BlankSize",
                  "name" : "下料尺寸",
                  "control" : {
                    "id" : "049e21c6-4638-462b-b302-9bce69bd8562",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b3137644-c18b-4df9-93ab-fb614fc227c1",
                  "labelCode" : "MomPartList.MomPartList_RouteLine",
                  "code" : "RouteLine",
                  "name" : "工艺路线",
                  "control" : {
                    "id" : "b3137644-c18b-4df9-93ab-fb614fc227c1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
                  "labelCode" : "MomPartList.MomPartList_Thick",
                  "code" : "Thick",
                  "name" : "厚度",
                  "control" : {
                    "id" : "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63caf5b3-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "63caf5b3-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "63caf5b3-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "63caf5b3-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63caf5b3-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "63caf5b3-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "fb28562c-cea4-4a98-9e3e-92fe7a0b95e7",
                  "labelCode" : "MomBoxNo",
                  "code" : "MomBoxNo",
                  "name" : "箱号",
                  "control" : {
                    "id" : "fb28562c-cea4-4a98-9e3e-92fe7a0b95e7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "eacfae3d-4228-4390-be0a-93aad16ea180",
                  "labelCode" : "MomPartList.MomPartList_Drawing",
                  "code" : "Drawing",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "eacfae3d-4228-4390-be0a-93aad16ea180",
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
                  "id" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
                  "labelCode" : "MomPartList.MomPartList_CompName",
                  "code" : "CompName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1549ad05-8660-4f25-83ca-4f1734b60332",
                  "labelCode" : "MomPartList.MomPartList_Mrl",
                  "code" : "Mrl",
                  "name" : "材料",
                  "control" : {
                    "id" : "1549ad05-8660-4f25-83ca-4f1734b60332",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "InventoryInquiry",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'库存查询'}}</h4>"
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
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : false,
                    "click" : "Edit1",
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
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
                    "click" : "Remove1",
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
              "dataSource" : "dgmomglsymljcrkbbs",
              "fields" : [ {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_c033c5c7_n74c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "c033c5c7-f15b-4571-93f8-2d0d357346ed",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_f0e58da9_ekt2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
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
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a853a6da_2tnt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "a853a6da-206e-460d-844f-983722c7dd59",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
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
                "id" : "momPartList_MomPartList_Farm_11d4f255_i59r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出产车间",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Farm",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Farm",
                  "field" : "11d4f255-4529-43e9-bc84-574e7fe9c86e",
                  "fullPath" : "MomPartList.MomPartList_Farm"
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
                "id" : "momPartList_MomPartList_CompCode_70753c98_m2nh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编码",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompCode",
                  "field" : "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
                  "fullPath" : "MomPartList.MomPartList_CompCode"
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
                "id" : "momPartList_MomPartList_CompName_9fef42db_u3u8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompName",
                  "field" : "9fef42db-608c-4a72-8592-40b2ceb1621d",
                  "fullPath" : "MomPartList.MomPartList_CompName"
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
                "id" : "momPartList_MomPartList_Mrl_1549ad05_t56u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Mrl",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Mrl",
                  "field" : "1549ad05-8660-4f25-83ca-4f1734b60332",
                  "fullPath" : "MomPartList.MomPartList_Mrl"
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
                "id" : "momPartList_MomPartList_SingleWeight_109b76e2_lxcv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单重",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_SingleWeight",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_SingleWeight",
                  "field" : "109b76e2-7130-4f83-9307-1cb5b6f5d098",
                  "fullPath" : "MomPartList.MomPartList_SingleWeight"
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
                "id" : "momPartList_MomPartList_Diameter_951667e3_y4hz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "直径",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Diameter",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Diameter",
                  "field" : "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
                  "fullPath" : "MomPartList.MomPartList_Diameter"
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
                "id" : "momPartList_MomPartList_WallThick_e71e7ed2_mcw8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_WallThick",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_WallThick",
                  "field" : "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
                  "fullPath" : "MomPartList.MomPartList_WallThick"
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
                "id" : "momPartList_MomPartList_Len_7e000ec0_t52d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Len",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Len",
                  "field" : "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
                  "fullPath" : "MomPartList.MomPartList_Len"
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
                "id" : "momPartList_MomPartList_Width_6267c4b6_xwnu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "宽度",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Width",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Width",
                  "field" : "6267c4b6-8a15-44e9-b0dc-53f681be137f",
                  "fullPath" : "MomPartList.MomPartList_Width"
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
                "id" : "momPartList_MomPartList_Height_305a0e86_a15z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "高度",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Height",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Height",
                  "field" : "305a0e86-95dc-481d-9e62-7b31b653f765",
                  "fullPath" : "MomPartList.MomPartList_Height"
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
                "id" : "momPartList_MomPartList_RouteLine_b3137644_xc2r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工艺路线",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_RouteLine",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_RouteLine",
                  "field" : "b3137644-c18b-4df9-93ab-fb614fc227c1",
                  "fullPath" : "MomPartList.MomPartList_RouteLine"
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
                "id" : "momPartList_MomPartList_Thick_37f538d0_8rfe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "厚度",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Thick",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Thick",
                  "field" : "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
                  "fullPath" : "MomPartList.MomPartList_Thick"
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
                "id" : "currentInventory_0e4f94a5_fb78",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "当前库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "currentInventory",
                  "field" : "0e4f94a5-137d-4a76-a1e3-261561c590a8",
                  "fullPath" : "CurrentInventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "currentInventory",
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
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20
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
        "metadataId" : "ee5518b2-a037-4c60-a1ac-8f58adb7c892",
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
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
                "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
                "label" : "Edit1",
                "name" : "在新页签中编辑数据",
                "handlerName" : "Edit",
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
                "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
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
                  "value" : "#{root-component}"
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
                  "value" : "#{root-component}"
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
                  "value" : "#{root-component}"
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
        } ]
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}