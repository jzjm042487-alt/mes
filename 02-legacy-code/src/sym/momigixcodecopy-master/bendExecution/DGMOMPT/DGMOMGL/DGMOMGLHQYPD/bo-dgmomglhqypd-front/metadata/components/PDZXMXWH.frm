{
  "Header" : {
    "Code" : "PDZXMXWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点执行维护",
    "FileName" : "PDZXMXWH.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "978c5fed-cd57-4ea1-8a46-18861e0e2617",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "033f2dc1-c649-4637-a048-c3eeb8fc472e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "PDZXMXWH.frm",
      "Name" : "PDZXMXWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "978c5fed-cd57-4ea1-8a46-18861e0e2617",
    "Contents" : {
      "module" : {
        "id" : "PDZXMXWH",
        "code" : "PDZXMXWH",
        "name" : "盘点执行维护",
        "caption" : "盘点执行维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-11-28T07:05:07.762Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "4caa0a3b-a6c4-45a7-85d9-7ef7417810dc",
          "eapiCode" : "PDZXMXWH_frm",
          "eapiName" : "盘点执行维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "name" : "盘点执行维护_frm",
          "id" : "f527db8d-4d37-4a1b-b67d-f14dc8e38f60",
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "PDZXMXWH_frm",
          "entities" : [ {
            "name" : "盘点明细",
            "id" : "df0c2ce2-1e3c-4bb1-9661-c1efce48d410",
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
                "name" : "ID",
                "id" : "f24d2afb-55c7-4d5c-98d4-271e7913a2e6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "originalId" : "f24d2afb-55c7-4d5c-98d4-271e7913a2e6",
                "code" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "上级对象主键",
                "id" : "61bbd186-3913-497f-8985-ba8e28be8193",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ParentID",
                "originalId" : "61bbd186-3913-497f-8985-ba8e28be8193",
                "code" : "ParentID",
                "label" : "parentID",
                "bindingField" : "parentID",
                "bindingPath" : "parentID"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "b499c94a-6b4c-49a0-bb75-aa885397af89",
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
                    "name" : "库存明细id",
                    "id" : "8d080cd9-b290-429c-88d9-48061ea59ab8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                    "originalId" : "8d080cd9-b290-429c-88d9-48061ea59ab8",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId"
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
                    "id" : "ab3158af-bf36-46cd-ad85-30294cbb4c93",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                    "originalId" : "ab3158af-bf36-46cd-ad85-30294cbb4c93",
                    "code" : "ID",
                    "label" : "momInventoryDetailsId_ID",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "可用库存",
                    "id" : "1048a6ee-e31b-47d5-b1d8-7f278e1877c4",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                    "originalId" : "1048a6ee-e31b-47d5-b1d8-7f278e1877c4",
                    "code" : "MomAvailableStock",
                    "label" : "momInventoryDetailsId_MomAvailableStock",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "待出库数量",
                    "id" : "149327fb-62d7-4a9c-b742-534dcd1f7f5e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                    "originalId" : "149327fb-62d7-4a9c-b742-534dcd1f7f5e",
                    "code" : "MomOutBoundQuantity",
                    "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "实物库存",
                    "id" : "4f29a859-44e0-4c5b-a78b-c6bd4455e937",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                    "originalId" : "4f29a859-44e0-4c5b-a78b-c6bd4455e937",
                    "code" : "MomPhysicallnventory",
                    "label" : "momInventoryDetailsId_MomPhysicallnventory",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "可领用库存",
                    "id" : "051c54f8-d42b-4c37-adc7-a4420de05a8c",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                    "originalId" : "051c54f8-d42b-4c37-adc7-a4420de05a8c",
                    "code" : "MomCollectibleQuantity",
                    "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "检验编码",
                    "id" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                    "originalId" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                    "code" : "MomInspectionCode",
                    "label" : "momInventoryDetailsId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode"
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
                    "name" : "有效期",
                    "id" : "d3949be2-07a7-42ee-ae7a-c8428a0247d5",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                    "originalId" : "d3949be2-07a7-42ee-ae7a-c8428a0247d5",
                    "code" : "MomPeriodValidity",
                    "label" : "momInventoryDetailsId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料编码",
                    "id" : "e6469b58-9cc7-4e39-86be-d32cf77a58c1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "originalId" : "e6469b58-9cc7-4e39-86be-d32cf77a58c1",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料名称",
                    "id" : "d8f900f9-74ce-494d-af41-41849868001f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "originalId" : "d8f900f9-74ce-494d-af41-41849868001f",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName"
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
                    "id" : "d63a843a-926c-4228-b197-493a599ea61e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "originalId" : "d63a843a-926c-4228-b197-493a599ea61e",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "牌号",
                    "id" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                    "originalId" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark"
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
                    "name" : "有效期",
                    "id" : "9de861db-023c-48f7-995d-5f0b59cb33b4",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "9de861db-023c-48f7-995d-5f0b59cb33b4",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "检验编码",
                    "id" : "e52d6cfd-3c41-4f4a-b7a9-3d1f85e85f7c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "originalId" : "e52d6cfd-3c41-4f4a-b7a9-3d1f85e85f7c",
                    "code" : "MomInspectionCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "货位",
                    "id" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区名称",
                    "id" : "48567f23-c99b-4bf9-ae08-83e4671298a9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "48567f23-c99b-4bf9-ae08-83e4671298a9",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区类型",
                    "id" : "95a1257e-2f32-4a0f-a2fe-53f61be937cc",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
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
                      } ]
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                    "originalId" : "95a1257e-2f32-4a0f-a2fe-53f61be937cc",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区编码",
                    "id" : "f289cf70-d60d-4a4c-9f15-59e14c5abd7a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "f289cf70-d60d-4a4c-9f15-59e14c5abd7a",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode"
                  } ],
                  "primary" : "momInventoryDetailsId",
                  "entities" : [ ],
                  "displayName" : "库存明细",
                  "name" : "DGMOMGLLJJCKGLKCMX8d08"
                },
                "path" : "MomInventoryDetailsId",
                "originalId" : "b499c94a-6b4c-49a0-bb75-aa885397af89",
                "code" : "MomInventoryDetailsId",
                "label" : "momInventoryDetailsId",
                "bindingField" : "momInventoryDetailsId",
                "bindingPath" : "momInventoryDetailsId"
              }, {
                "$type" : "ComplexField",
                "name" : "操作人员",
                "id" : "011bd5c5-59da-4fa3-9df7-5dcb395b75f1",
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
                    "name" : "操作人员",
                    "id" : "439ed1fa-d3bb-4105-a841-0094f3704a99",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId",
                    "originalId" : "439ed1fa-d3bb-4105-a841-0094f3704a99",
                    "code" : "MomEmployeeId",
                    "label" : "momEmployeeId",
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
                    "id" : "d5ae70f8-7dcd-4e04-b782-656e4ed59973",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_ID",
                    "originalId" : "d5ae70f8-7dcd-4e04-b782-656e4ed59973",
                    "code" : "ID",
                    "label" : "momEmployeeId_ID",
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
                    "name" : "编号",
                    "id" : "84d29a37-b1d0-4a44-a0d7-11f5b3bc8758",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Code",
                    "originalId" : "84d29a37-b1d0-4a44-a0d7-11f5b3bc8758",
                    "code" : "Code",
                    "label" : "momEmployeeId_Code",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Code"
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
                    "id" : "b813c8ba-f906-4478-a632-a34cade96c86",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Name",
                    "originalId" : "b813c8ba-f906-4478-a632-a34cade96c86",
                    "code" : "Name",
                    "label" : "momEmployeeId_Name",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Name"
                  } ],
                  "primary" : "momEmployeeId",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser439e"
                },
                "path" : "MomEmployeeId",
                "originalId" : "011bd5c5-59da-4fa3-9df7-5dcb395b75f1",
                "code" : "MomEmployeeId",
                "label" : "momEmployeeId",
                "bindingField" : "momEmployeeId",
                "bindingPath" : "momEmployeeId"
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
                "name" : "盘点时间",
                "id" : "3a789b03-e0db-452d-a0a5-f142b9a4c8c3",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomInventoryTime",
                "originalId" : "3a789b03-e0db-452d-a0a5-f142b9a4c8c3",
                "code" : "MomInventoryTime",
                "label" : "momInventoryTime",
                "bindingField" : "momInventoryTime",
                "bindingPath" : "momInventoryTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "创建人",
                "id" : "617db9d8-5ee1-4fe7-8d2f-7f40761e52b9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 256,
                  "name" : "String"
                },
                "path" : "MomCreateEdit_CreatedBy",
                "originalId" : "617db9d8-5ee1-4fe7-8d2f-7f40761e52b9",
                "code" : "MomCreateEdit_CreatedBy",
                "label" : "momCreateEdit_CreatedBy",
                "bindingField" : "momCreateEdit_CreatedBy",
                "bindingPath" : "momCreateEdit_CreatedBy"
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
                "id" : "fc9ac41f-112c-4942-b4b2-d35a119f776a",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomCreateEdit_CreatedOn",
                "originalId" : "fc9ac41f-112c-4942-b4b2-d35a119f776a",
                "code" : "MomCreateEdit_CreatedOn",
                "label" : "momCreateEdit_CreatedOn",
                "bindingField" : "momCreateEdit_CreatedOn",
                "bindingPath" : "momCreateEdit_CreatedOn"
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
                "id" : "d81f02dc-04ba-4823-bacc-5ff9c2cd2b2c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 256,
                  "name" : "String"
                },
                "path" : "MomCreateEdit_LastChangedBy",
                "originalId" : "d81f02dc-04ba-4823-bacc-5ff9c2cd2b2c",
                "code" : "MomCreateEdit_LastChangedBy",
                "label" : "momCreateEdit_LastChangedBy",
                "bindingField" : "momCreateEdit_LastChangedBy",
                "bindingPath" : "momCreateEdit_LastChangedBy"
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
                "id" : "048950cb-5115-4d6b-8b8e-98789bf7d47c",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomCreateEdit_LastChangedOn",
                "originalId" : "048950cb-5115-4d6b-8b8e-98789bf7d47c",
                "code" : "MomCreateEdit_LastChangedOn",
                "label" : "momCreateEdit_LastChangedOn",
                "bindingField" : "momCreateEdit_LastChangedOn",
                "bindingPath" : "momCreateEdit_LastChangedOn"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "6ac44374-772a-44ca-b98b-531c4e665c93",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1,
                  "name" : "String"
                },
                "path" : "MomDataState",
                "originalId" : "6ac44374-772a-44ca-b98b-531c4e665c93",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "申领出入库信息",
                "id" : "535814a9-e73e-4ddb-a731-4ad3edae25dd",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomSLCRKXX",
                "originalId" : "535814a9-e73e-4ddb-a731-4ad3edae25dd",
                "code" : "MomSLCRKXX",
                "label" : "momSLCRKXX",
                "bindingField" : "momSLCRKXX",
                "bindingPath" : "momSLCRKXX"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "盘点数量",
                "id" : "b69367f3-4b0e-40bd-a102-1f2a097240a0",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomInventoryNumber",
                "originalId" : "b69367f3-4b0e-40bd-a102-1f2a097240a0",
                "code" : "MomInventoryNumber",
                "label" : "momInventoryNumber",
                "bindingField" : "momInventoryNumber",
                "bindingPath" : "momInventoryNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "盈亏数",
                "id" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "ProfitLossFigures",
                "originalId" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8",
                "code" : "ProfitLossFigures",
                "label" : "profitLossFigures",
                "bindingField" : "profitLossFigures",
                "bindingPath" : "profitLossFigures"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "实物库存",
                "id" : "ee706132-f295-4fda-8ca7-71c92a5391bc",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomPhysicalInventory",
                "originalId" : "ee706132-f295-4fda-8ca7-71c92a5391bc",
                "code" : "MomPhysicalInventory",
                "label" : "momPhysicalInventory",
                "bindingField" : "momPhysicalInventory",
                "bindingPath" : "momPhysicalInventory"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "displayName" : "盘点明细",
              "name" : "DGMOMGLHQYPDMXBE"
            },
            "code" : "DGMOMGLHQYPDMXBE",
            "label" : "dgmomglhqypdmxbes"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/PDZXMXWH_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "PDZXMXWH_state_machine",
          "name" : "盘点执行维护_frm",
          "uri" : "c4b78b7b-0330-4b9d-b669-9491a364be70",
          "code" : "PDZXMXWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点明细",
          "fields" : [ ],
          "stateMachine" : "PDZXMXWH_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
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
            "handlerName" : "Load",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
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
            "isInvalid" : false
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
              "value" : "rootviewmodelinitload1",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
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
            "id" : "dee7db87-706e-47f3-b24c-4c263e071090",
            "code" : "rootviewmodelinitload1",
            "name" : "自定义加载列表数据1",
            "params" : [ ],
            "handlerName" : "initload",
            "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "4ee0a0b2-0b6b-429d-92c2-e6fb6cd9cea4",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "自定义保存事件1",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/parentID}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "e8a19c58-2e2d-464c-b502-bc1bf320e733",
            "code" : "rootLoad1",
            "name" : "加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"ParentID\",\"value\":\"{UISTATE~/#{root-component}/mainId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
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
            "isInvalid" : false,
            "isNewGenerated" : true
          }, {
            "id" : "91494b87-4c4b-4e2a-9fdc-69e7bb0bbcca",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"ParentID\",\"value\":\"{UISTATE~/#{root-component}/mainId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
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
            "id" : "3715b7a1-1a5e-4016-8ccb-2ba51f34e07f",
            "code" : "rootInit21",
            "name" : "init21",
            "params" : [ ],
            "handlerName" : "init2",
            "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "742eb9f3-ea15-4358-b3b9-dbbe69e449b0",
            "code" : "mainId",
            "name" : "主表ID",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "9e75f5c1-9c14-48ba-8a34-6569eb9aca21",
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
          "name" : "盘点明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d3949be2-07a7-42ee-ae7a-c8428a0247d5",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "e6469b58-9cc7-4e39-86be-d32cf77a58c1",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b69367f3-4b0e-40bd-a102-1f2a097240a0",
            "fieldName" : "momInventoryNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "valueChanged" : "momInventoryNumberFieldValueChanged"
          }, {
            "type" : "Form",
            "id" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8",
            "fieldName" : "profitLossFigures",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "ee706132-f295-4fda-8ca7-71c92a5391bc",
            "fieldName" : "momPhysicalInventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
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
            "id" : "d8f900f9-74ce-494d-af41-41849868001f",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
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
            "id" : "d63a843a-926c-4228-b197-493a599ea61e",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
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
            "id" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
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
            "id" : "3a789b03-e0db-452d-a0a5-f142b9a4c8c3",
            "fieldName" : "momInventoryTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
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
              "value" : "rootInit21"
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
            "id" : "d775eeb0-9f02-4b45-b08b-2e948f919c5b",
            "code" : "momInventoryNumberFieldValueChanged",
            "name" : "盘点数量绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momInventoryNumberFieldValueChanged",
            "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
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
          "enableValidation" : true,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "rootviewmodelinitload1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-ihjl",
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
                "id" : "query-scheme-ihjl",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                  "name" : "货位",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "d63a843a-926c-4228-b197-493a599ea61e",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications(MomMaterialId)",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d63a843a-926c-4228-b197-493a599ea61e",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                  "name" : "货位",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "d63a843a-926c-4228-b197-493a599ea61e",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications(MomMaterialId)",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d63a843a-926c-4228-b197-493a599ea61e",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "PDZXMXWH",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootInit21",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点执行维护'}}</h4>"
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
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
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
              "dataSource" : "dgmomglhqypdmxbes",
              "fields" : [ {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                  "field" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_7dmt",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                    "field" : "891ec1dd-0a47-40e6-9583-0c64680b1bf0"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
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
                  "updateOn" : "blur"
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
                "localizationType" : "Date"
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                  "field" : "d3949be2-07a7-42ee-ae7a-c8428a0247d5",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_ioxl",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "field" : "d3949be2-07a7-42ee-ae7a-c8428a0247d5"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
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
                  "updateOn" : "blur"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_608d",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "187902f9-754f-452c-b9b2-f3b3db7c112b",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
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
                  "readonly" : true,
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
                "localizationType" : "Date"
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                  "field" : "e6469b58-9cc7-4e39-86be-d32cf77a58c1",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_b7rc",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "field" : "e6469b58-9cc7-4e39-86be-d32cf77a58c1"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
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
                  "updateOn" : "blur"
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
                "localizationType" : "Date"
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "field" : "d8f900f9-74ce-494d-af41-41849868001f",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_brf0",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "field" : "d8f900f9-74ce-494d-af41-41849868001f",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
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
                  "readonly" : false,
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
                "localizationType" : "Date"
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "field" : "d63a843a-926c-4228-b197-493a599ea61e",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_doew",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "field" : "d63a843a-926c-4228-b197-493a599ea61e",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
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
                  "readonly" : false,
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
                "localizationType" : "Date"
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                  "field" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_l0hf",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "field" : "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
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
                  "readonly" : false,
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
                "localizationType" : "Date"
              }, {
                "id" : "momPhysicalInventory_ee706132_e5gh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "captionTemplate" : null,
                "dataField" : "momPhysicalInventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPhysicalInventory",
                  "field" : "ee706132-f295-4fda-8ca7-71c92a5391bc",
                  "fullPath" : "MomPhysicalInventory"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPhysicalInventory_ee706132_bgmq",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPhysicalInventory",
                    "field" : "ee706132-f295-4fda-8ca7-71c92a5391bc"
                  },
                  "readonly" : false,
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
                  "path" : "momPhysicalInventory",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryNumber_b69367f3_pngc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点数量",
                "captionTemplate" : null,
                "dataField" : "momInventoryNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryNumber",
                  "field" : "b69367f3-4b0e-40bd-a102-1f2a097240a0",
                  "fullPath" : "MomInventoryNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryNumber_b69367f3_q347",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盘点数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryNumber",
                    "field" : "b69367f3-4b0e-40bd-a102-1f2a097240a0"
                  },
                  "readonly" : false,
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
                  "canNull" : false,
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
                  "showZero" : false,
                  "showButton" : true,
                  "path" : "momInventoryNumber",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanged" : "momInventoryNumberFieldValueChanged"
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
                "captionTipStyler" : ""
              }, {
                "id" : "profitLossFigures_3a1dbb30_ubp9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盈亏数",
                "captionTemplate" : null,
                "dataField" : "profitLossFigures",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "profitLossFigures",
                  "field" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8",
                  "fullPath" : "ProfitLossFigures"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "profitLossFigures_3a1dbb30_h6p6",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盈亏数",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "profitLossFigures",
                    "field" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8"
                  },
                  "readonly" : false,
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
                  "canNull" : false,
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
                  "showZero" : false,
                  "showButton" : true,
                  "path" : "profitLossFigures",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryTime_3a789b03_sfna",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryTime",
                  "field" : "3a789b03-e0db-452d-a0a5-f142b9a4c8c3",
                  "fullPath" : "MomInventoryTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryTime",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryTime_3a789b03_hnyf",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "盘点时间",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryTime",
                    "field" : "3a789b03-e0db-452d-a0a5-f142b9a4c8c3",
                    "fullPath" : "MomInventoryTime"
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
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "firstDayOfWeek" : "mo",
                  "path" : "momInventoryTime",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
                  "readonly" : false,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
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
              "onSelectionChange" : null,
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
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
              "showPageSize" : false,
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
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "PDZXMXWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "dee7db87-706e-47f3-b24c-4c263e071090",
            "handler" : "initload"
          }, {
            "host" : "4ee0a0b2-0b6b-429d-92c2-e6fb6cd9cea4",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "3715b7a1-1a5e-4016-8ccb-2ba51f34e07f",
            "handler" : "init2"
          }, {
            "host" : "d775eeb0-9f02-4b45-b08b-2e948f919c5b",
            "handler" : "momInventoryNumberFieldValueChanged"
          } ],
          "code" : "PDZXMXWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "e8a19c58-2e2d-464c-b502-bc1bf320e733",
            "handler" : "Load"
          } ]
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "91494b87-4c4b-4e2a-9fdc-69e7bb0bbcca",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqypd-front",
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
          "fieldId" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8",
          "expression" : [ {
            "id" : "3a1dbb30-28ec-42dc-9ee8-2104c572ccb8_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DGMOMGLHQYPDMXBE.profitLossFigures=DGMOMGLHQYPDMXBE.momInventoryNumber-DGMOMGLHQYPDMXBE.momPhysicalInventory\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "3a789b03-e0db-452d-a0a5-f142b9a4c8c3",
          "expression" : [ ]
        }, {
          "fieldId" : "b69367f3-4b0e-40bd-a102-1f2a097240a0",
          "expression" : [ ]
        } ],
        "metadataId" : "978c5fed-cd57-4ea1-8a46-18861e0e2617",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-ihjl",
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
                "id" : "3715b7a1-1a5e-4016-8ccb-2ba51f34e07f",
                "label" : "rootInit21",
                "name" : "init21",
                "handlerName" : "init2",
                "params" : [ ],
                "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "label" : "PDZXMXWH_frm_Controller",
                "name" : "盘点执行维护_frm_Controller"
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
                "id" : "4ee0a0b2-0b6b-429d-92c2-e6fb6cd9cea4",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "自定义保存事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/parentID}",
                  "defaultValue" : null
                } ],
                "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "label" : "PDZXMXWH_frm_Controller",
                "name" : "盘点执行维护_frm_Controller"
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
                  "value" : "rootviewmodelinitload1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
                "id" : "dee7db87-706e-47f3-b24c-4c263e071090",
                "label" : "rootviewmodelinitload1",
                "name" : "自定义加载列表数据1",
                "handlerName" : "initload",
                "params" : [ ],
                "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "label" : "PDZXMXWH_frm_Controller",
                "name" : "盘点执行维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momInventoryNumber_b69367f3_q347",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "d775eeb0-9f02-4b45-b08b-2e948f919c5b",
                "label" : "momInventoryNumberFieldValueChanged",
                "name" : "盘点数量绑定字段值变化后事件",
                "handlerName" : "momInventoryNumberFieldValueChanged",
                "params" : [ ],
                "cmpId" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6f9d48a2-3b2e-4ceb-991d-29b8176b13a0",
                "label" : "PDZXMXWH_frm_Controller",
                "name" : "盘点执行维护_frm_Controller"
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
                  "value" : "rootInit21"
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
                  "value" : "rootInit21"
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
        "enableServerSideChangeDetection" : true
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}