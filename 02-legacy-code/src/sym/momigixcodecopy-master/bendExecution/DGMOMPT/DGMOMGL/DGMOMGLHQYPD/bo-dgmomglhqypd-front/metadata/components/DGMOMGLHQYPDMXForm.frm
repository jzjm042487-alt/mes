{
  "Header" : {
    "Code" : "DGMOMGLHQYPDMXForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点明细表单",
    "FileName" : "DGMOMGLHQYPDMXForm.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3aefe5f5-ae6a-4348-9bd9-d445ac7ef3c8",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "73fa4e14-e0e0-4607-add7-c6749f20fedc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "DGMOMGLHQYPDMXForm.frm",
      "Name" : "DGMOMGLHQYPDMXForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "3aefe5f5-ae6a-4348-9bd9-d445ac7ef3c8",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYPDMXForm",
        "code" : "DGMOMGLHQYPDMXForm",
        "name" : "盘点明细表单",
        "caption" : "盘点明细表单",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-12-25T09:28:48.650Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "2781985b-12f0-426c-a02c-67d552e2d105",
          "eapiCode" : "DGMOMGLHQYPDMXForm_frm",
          "eapiName" : "盘点明细表单_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "name" : "盘点明细表单_frm",
          "id" : "aad349b7-e4b5-4135-a96e-65089eec535c",
          "entities" : [ {
            "name" : "盘点明细",
            "id" : "34f82331-f039-410d-803e-c1b19b6abcba",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "name" : "ID",
                "id" : "d7f2a118-1cef-45ae-a4da-635f5362d8e1",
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
                "originalId" : "d7f2a118-1cef-45ae-a4da-635f5362d8e1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "上级对象主键",
                "id" : "893c792a-6ae2-4d02-a2ab-bbbbc3da4593",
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
                "originalId" : "893c792a-6ae2-4d02-a2ab-bbbbc3da4593"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "fd070bd0-f348-4d33-9eb9-0aba57ff737d",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库存明细id",
                    "id" : "8d080cd9-b290-429c-88d9-48061ea59ab8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "originalId" : "8d080cd9-b290-429c-88d9-48061ea59ab8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "待出库数量",
                    "id" : "d176d2b9-b23e-4073-a9af-c3422cd7b08c",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                    "code" : "MomOutBoundQuantity",
                    "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                    "originalId" : "d176d2b9-b23e-4073-a9af-c3422cd7b08c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "实物库存",
                    "id" : "dbfa488b-0afc-4e87-81f4-76da16d18c7b",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                    "code" : "MomPhysicallnventory",
                    "label" : "momInventoryDetailsId_MomPhysicallnventory",
                    "originalId" : "dbfa488b-0afc-4e87-81f4-76da16d18c7b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "可领用库存",
                    "id" : "7f365524-5d34-4161-9e48-7988cbd0ddcc",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                    "code" : "MomCollectibleQuantity",
                    "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                    "originalId" : "7f365524-5d34-4161-9e48-7988cbd0ddcc"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "可用库存",
                    "id" : "01e6910b-9a2a-4794-8fd0-7b1588526529",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "label" : "momInventoryDetailsId_MomAvailableStock",
                    "originalId" : "01e6910b-9a2a-4794-8fd0-7b1588526529"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "c1b3cf41-b9dd-460a-ba54-45fb3141ab7f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                    "code" : "ID",
                    "label" : "momInventoryDetailsId_ID",
                    "originalId" : "c1b3cf41-b9dd-460a-ba54-45fb3141ab7f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "检验编码",
                    "id" : "e1261af7-886c-4dcc-9724-e5d153fa5862",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "label" : "momInventoryDetailsId_MomInspectionCode",
                    "originalId" : "e1261af7-886c-4dcc-9724-e5d153fa5862"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "有效期",
                    "id" : "8dc737e3-5bd6-4125-96a3-bce6deeabfb6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "label" : "momInventoryDetailsId_MomPeriodValidity",
                    "originalId" : "8dc737e3-5bd6-4125-96a3-bce6deeabfb6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "货位",
                    "id" : "20f7a7e9-19f7-4dad-a644-82582e6c3352",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "20f7a7e9-19f7-4dad-a644-82582e6c3352"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料编码",
                    "id" : "39e48aed-292f-4828-a83f-91e3e1a34d1e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "originalId" : "39e48aed-292f-4828-a83f-91e3e1a34d1e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料名称",
                    "id" : "bba1877f-72fe-41b0-88f9-3397dbda1788",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "originalId" : "bba1877f-72fe-41b0-88f9-3397dbda1788"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "检验编码",
                    "id" : "43e85cba-8d59-482f-bb41-0bdffa9eb1fd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "originalId" : "43e85cba-8d59-482f-bb41-0bdffa9eb1fd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "有效期",
                    "id" : "1df8277c-e8e7-4052-8243-3ba26936015d",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "1df8277c-e8e7-4052-8243-3ba26936015d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "牌号",
                    "id" : "6ddc6afd-5304-41c6-8b18-53ae59156131",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                    "originalId" : "6ddc6afd-5304-41c6-8b18-53ae59156131"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "规格",
                    "id" : "9dcdecf1-b752-4b78-afe4-7e54be34881e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "originalId" : "9dcdecf1-b752-4b78-afe4-7e54be34881e"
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
                    "id" : "1e55e0de-3eb5-49db-bcd5-bf95dc87f587",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "1e55e0de-3eb5-49db-bcd5-bf95dc87f587",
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
                    "id" : "e09c515d-114d-4867-b18a-0386c5c79c94",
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
                    "originalId" : "e09c515d-114d-4867-b18a-0386c5c79c94",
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
                    "id" : "45e0ccfa-2ebd-41d8-803d-a83c93fc0bf9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "45e0ccfa-2ebd-41d8-803d-a83c93fc0bf9",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode"
                  } ],
                  "entities" : [ ],
                  "primary" : "momInventoryDetailsId",
                  "name" : "DGMOMGLLJJCKGLKCMX8d08",
                  "displayName" : "库存明细"
                },
                "path" : "MomInventoryDetailsId",
                "bindingField" : "momInventoryDetailsId",
                "bindingPath" : "momInventoryDetailsId",
                "code" : "MomInventoryDetailsId",
                "label" : "momInventoryDetailsId",
                "originalId" : "fd070bd0-f348-4d33-9eb9-0aba57ff737d"
              }, {
                "$type" : "ComplexField",
                "name" : "操作人员",
                "id" : "63371300-aca9-4432-a58f-312e299b98ec",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "操作人员",
                    "id" : "439ed1fa-d3bb-4105-a841-0094f3704a99",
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
                    "originalId" : "439ed1fa-d3bb-4105-a841-0094f3704a99"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "ID",
                    "id" : "a6c52d1b-39b7-44b7-a6b9-b4db42a50bd8",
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
                    "originalId" : "a6c52d1b-39b7-44b7-a6b9-b4db42a50bd8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "名称",
                    "id" : "96a5b5d7-9289-482f-9438-707dfb1aa1b0",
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
                    "originalId" : "96a5b5d7-9289-482f-9438-707dfb1aa1b0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "b1fa0e12-c324-4078-9357-a490ae1a8e7e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Code",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Code",
                    "code" : "Code",
                    "label" : "momEmployeeId_Code",
                    "originalId" : "b1fa0e12-c324-4078-9357-a490ae1a8e7e"
                  } ],
                  "entities" : [ ],
                  "primary" : "momEmployeeId",
                  "name" : "GspUser439e",
                  "displayName" : "用户"
                },
                "path" : "MomEmployeeId",
                "bindingField" : "momEmployeeId",
                "bindingPath" : "momEmployeeId",
                "code" : "MomEmployeeId",
                "label" : "momEmployeeId",
                "originalId" : "63371300-aca9-4432-a58f-312e299b98ec"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "盘点时间",
                "id" : "8bb87e2b-d7de-4890-a480-1172d10573d9",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomInventoryTime",
                "bindingField" : "momInventoryTime",
                "bindingPath" : "momInventoryTime",
                "code" : "MomInventoryTime",
                "label" : "momInventoryTime",
                "originalId" : "8bb87e2b-d7de-4890-a480-1172d10573d9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "创建人",
                "id" : "81c2441f-557a-4e36-ada9-7f53db46d5b1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 256,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCreateEdit_CreatedBy",
                "bindingField" : "momCreateEdit_CreatedBy",
                "bindingPath" : "momCreateEdit_CreatedBy",
                "code" : "MomCreateEdit_CreatedBy",
                "label" : "momCreateEdit_CreatedBy",
                "originalId" : "81c2441f-557a-4e36-ada9-7f53db46d5b1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "创建时间",
                "id" : "9c1fda7a-5ef3-4c73-850a-0cab1b252323",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomCreateEdit_CreatedOn",
                "bindingField" : "momCreateEdit_CreatedOn",
                "bindingPath" : "momCreateEdit_CreatedOn",
                "code" : "MomCreateEdit_CreatedOn",
                "label" : "momCreateEdit_CreatedOn",
                "originalId" : "9c1fda7a-5ef3-4c73-850a-0cab1b252323"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "最后修改人",
                "id" : "37b2c35d-0900-4613-8f73-2c7e23f99210",
                "type" : {
                  "$type" : "StringType",
                  "length" : 256,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCreateEdit_LastChangedBy",
                "bindingField" : "momCreateEdit_LastChangedBy",
                "bindingPath" : "momCreateEdit_LastChangedBy",
                "code" : "MomCreateEdit_LastChangedBy",
                "label" : "momCreateEdit_LastChangedBy",
                "originalId" : "37b2c35d-0900-4613-8f73-2c7e23f99210"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "最后修改时间",
                "id" : "8fdf93cc-f4b7-4d74-b8fb-411642d8f526",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomCreateEdit_LastChangedOn",
                "bindingField" : "momCreateEdit_LastChangedOn",
                "bindingPath" : "momCreateEdit_LastChangedOn",
                "code" : "MomCreateEdit_LastChangedOn",
                "label" : "momCreateEdit_LastChangedOn",
                "originalId" : "8fdf93cc-f4b7-4d74-b8fb-411642d8f526"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "223fc7f2-941e-477a-84f4-6f0ad1bfec24",
                "type" : {
                  "$type" : "StringType",
                  "length" : 1,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "223fc7f2-941e-477a-84f4-6f0ad1bfec24"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "申领出入库信息",
                "id" : "98577ae6-f1f4-4769-95eb-bf2b41b27cf3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSLCRKXX",
                "bindingField" : "momSLCRKXX",
                "bindingPath" : "momSLCRKXX",
                "code" : "MomSLCRKXX",
                "label" : "momSLCRKXX",
                "originalId" : "98577ae6-f1f4-4769-95eb-bf2b41b27cf3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "MomInventoryNumber",
                "bindingPath" : "momInventoryNumber",
                "bindingField" : "momInventoryNumber",
                "label" : "momInventoryNumber",
                "name" : "盘点数量",
                "id" : "cf342783-2b34-4114-a315-b3a480f34c27",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomInventoryNumber",
                "originalId" : "cf342783-2b34-4114-a315-b3a480f34c27"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "ProfitLossFigures",
                "bindingPath" : "profitLossFigures",
                "bindingField" : "profitLossFigures",
                "label" : "profitLossFigures",
                "name" : "盈亏数",
                "id" : "27d6bb9f-9fce-470d-984d-43ec99783cff",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "ProfitLossFigures",
                "originalId" : "27d6bb9f-9fce-470d-984d-43ec99783cff"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "MomPhysicalInventory",
                "bindingPath" : "momPhysicalInventory",
                "bindingField" : "momPhysicalInventory",
                "label" : "momPhysicalInventory",
                "name" : "实物库存",
                "id" : "94fff282-06b7-4836-8d8a-fd23a69d43f3",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomPhysicalInventory",
                "originalId" : "94fff282-06b7-4836-8d8a-fd23a69d43f3"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMGLHQYPDMXBE",
              "displayName" : "盘点明细"
            },
            "code" : "DGMOMGLHQYPDMXBE",
            "label" : "dgmomglhqypdmxbes"
          } ],
          "variables" : [ ],
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYPDMXForm_frm",
          "code" : "DGMOMGLHQYPDMXForm_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYPDMXForm_state_machine",
          "name" : "盘点明细表单_frm",
          "uri" : "92afdd1b-a14b-4f8a-aa83-cd8f329ddac9",
          "code" : "DGMOMGLHQYPDMXForm_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点明细",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYPDMXForm_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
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
            "id" : "7bb1a2d8-d0c3-4f67-879b-b88f98efa505",
            "code" : "toolBarItemClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f345c6c6-c993-483f-857a-4c3e66aeb9cd",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "自定义保存事件1",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/parentID}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "a694e697-551f-45f1-9ce4-0e2e72b82141",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6e6ddf68-c4b6-4b73-bed9-7edd9b462157",
            "code" : "rootviewmodelinitload1",
            "name" : "自定义加载列表数据1",
            "params" : [ ],
            "handlerName" : "initload",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "8bdeab40-c8a0-474a-bcc5-f34411b2e1c0",
            "code" : "toolBarItemClick2",
            "name" : "按钮点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ff437040-f427-40e4-9205-9c07af82962c",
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
            "id" : "79635a13-7c51-44b9-bc3f-94725b299eb6",
            "code" : "toolBarItemClick3",
            "name" : "666点击事件3",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "5320973d-8e70-4f7c-abee-184eda1183a9",
            "code" : "mainId",
            "name" : "主表id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "8db3d5c1-ee86-4484-aa55-6bc1656c2ec5",
            "code" : "mainpandianstate",
            "name" : "主表行盘点状态",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "盘点明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "e1261af7-886c-4dcc-9724-e5d153fa5862",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "20f7a7e9-19f7-4dad-a644-82582e6c3352",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "39e48aed-292f-4828-a83f-91e3e1a34d1e",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bba1877f-72fe-41b0-88f9-3397dbda1788",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "6ddc6afd-5304-41c6-8b18-53ae59156131",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "9dcdecf1-b752-4b78-afe4-7e54be34881e",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8dc737e3-5bd6-4125-96a3-bce6deeabfb6",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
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
            "id" : "37b2c35d-0900-4613-8f73-2c7e23f99210",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "盘点人",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8fdf93cc-f4b7-4d74-b8fb-411642d8f526",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "盘点时间"
            }
          }, {
            "type" : "Form",
            "id" : "94fff282-06b7-4836-8d8a-fd23a69d43f3",
            "fieldName" : "momPhysicalInventory",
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
            "id" : "cf342783-2b34-4114-a315-b3a480f34c27",
            "fieldName" : "momInventoryNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "27d6bb9f-9fce-470d-984d-43ec99783cff",
            "fieldName" : "profitLossFigures",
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
            "id" : "1e55e0de-3eb5-49db-bcd5-bf95dc87f587",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Load1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3aff62a7-dfe7-43fd-8379-e6244cde6ef1",
            "code" : "momInventoryNumberFieldValueChanged",
            "name" : "盘点数量绑定字段值变化后事件",
            "params" : [ {
              "name" : "pdsl",
              "shownName" : "pdsl",
              "value" : "{DATA~/#{data-grid-component}/momInventoryNumber}"
            }, {
              "name" : "swkc",
              "shownName" : "swkc",
              "value" : "{DATA~/#{data-grid-component}/momInventoryDetailsId/momInventoryDetailsId_MomPhysicallnventory}"
            } ],
            "handlerName" : "momInventoryNumberFieldValueChanged",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "3f57c0b3-590e-45be-b541-d07627252130",
            "code" : "datagridcomponentviewmodelmomInventoryNumberFieldValueChanged1",
            "name" : "盘点数量绑定字段值变化后事件1",
            "params" : [ {
              "name" : "pdsl",
              "shownName" : "pdsl",
              "value" : "{DATA~/#{data-grid-component}/momInventoryNumber}"
            }, {
              "name" : "swkc",
              "shownName" : "swkc",
              "value" : "{DATA~/#{data-grid-component}/momInventoryDetailsId/momInventoryDetailsId_MomPhysicallnventory}"
            } ],
            "handlerName" : "momInventoryNumberFieldValueChanged",
            "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
            "isInvalid" : false,
            "isNewGenerated" : true,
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
              "class" : "f-page f-page-is-managelist  "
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点明细表单'}}</h4>"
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
                    "disable" : false,
                    "text" : "编辑",
                    "visible" : {
                      "path" : "mainpandianstate",
                      "field" : "8db3d5c1-ee86-4484-aa55-6bc1656c2ec5",
                      "fullPath" : "mainpandianstate",
                      "type" : "Variable"
                    },
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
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
                    "disable" : false,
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
                  }, {
                    "id" : "toolBarItem-a726",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "666",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "toolBarItemClick3",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "1e55e0de-3eb5-49db-bcd5-bf95dc87f587",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_joss",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "field" : "1e55e0de-3eb5-49db-bcd5-bf95dc87f587",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "20f7a7e9-19f7-4dad-a644-82582e6c3352",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_l6sr",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "20f7a7e9-19f7-4dad-a644-82582e6c3352"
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                  "field" : "39e48aed-292f-4828-a83f-91e3e1a34d1e",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_0wbx",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "field" : "39e48aed-292f-4828-a83f-91e3e1a34d1e"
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "field" : "bba1877f-72fe-41b0-88f9-3397dbda1788",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_b4t3",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "field" : "bba1877f-72fe-41b0-88f9-3397dbda1788"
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                  "field" : "e1261af7-886c-4dcc-9724-e5d153fa5862",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_1r8g",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                    "field" : "e1261af7-886c-4dcc-9724-e5d153fa5862"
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                  "field" : "8dc737e3-5bd6-4125-96a3-bce6deeabfb6",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_zuik",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "field" : "8dc737e3-5bd6-4125-96a3-bce6deeabfb6",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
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
              }, {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "field" : "9dcdecf1-b752-4b78-afe4-7e54be34881e",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_607y",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "field" : "9dcdecf1-b752-4b78-afe4-7e54be34881e"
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                  "field" : "6ddc6afd-5304-41c6-8b18-53ae59156131",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_nmzs",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "field" : "6ddc6afd-5304-41c6-8b18-53ae59156131"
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
                "id" : "momPhysicalInventory_94fff282_1b8m",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPhysicalInventory",
                  "field" : "94fff282-06b7-4836-8d8a-fd23a69d43f3",
                  "fullPath" : "MomPhysicalInventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momPhysicalInventory",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momPhysicalInventory_94fff282_syzg",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPhysicalInventory",
                    "field" : "94fff282-06b7-4836-8d8a-fd23a69d43f3",
                    "fullPath" : "MomPhysicalInventory"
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
                  "path" : "momPhysicalInventory",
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
              }, {
                "id" : "momInventoryNumber_cf342783_c4yc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryNumber",
                  "field" : "cf342783-2b34-4114-a315-b3a480f34c27",
                  "fullPath" : "MomInventoryNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryNumber_cf342783_8lmw",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盘点数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryNumber",
                    "field" : "cf342783-2b34-4114-a315-b3a480f34c27",
                    "fullPath" : "MomInventoryNumber"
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
                  "path" : "momInventoryNumber",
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
              }, {
                "id" : "profitLossFigures_27d6bb9f_5lva",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盈亏数",
                "binding" : {
                  "type" : "Form",
                  "path" : "profitLossFigures",
                  "field" : "27d6bb9f-9fce-470d-984d-43ec99783cff",
                  "fullPath" : "ProfitLossFigures"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "profitLossFigures",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "profitLossFigures_27d6bb9f_cfux",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盈亏数",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "profitLossFigures",
                    "field" : "27d6bb9f-9fce-470d-984d-43ec99783cff",
                    "fullPath" : "ProfitLossFigures"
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
                  "path" : "profitLossFigures",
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
              }, {
                "id" : "momCreateEdit_LastChangedBy_37b2c35d_gnad",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "37b2c35d-0900-4613-8f73-2c7e23f99210",
                  "fullPath" : "MomCreateEdit_LastChangedBy"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momCreateEdit_LastChangedBy",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedBy_37b2c35d_1kqy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "盘点人",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedBy",
                    "field" : "37b2c35d-0900-4613-8f73-2c7e23f99210",
                    "fullPath" : "MomCreateEdit_LastChangedBy"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 256,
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
                  "path" : "momCreateEdit_LastChangedBy",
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
                "id" : "momCreateEdit_LastChangedOn_8fdf93cc_wbes",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "8fdf93cc-f4b7-4d74-b8fb-411642d8f526",
                  "fullPath" : "MomCreateEdit_LastChangedOn"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit_LastChangedOn",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedOn_8fdf93cc_8bwn",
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
                    "path" : "momCreateEdit_LastChangedOn",
                    "field" : "8fdf93cc-f4b7-4d74-b8fb-411642d8f526",
                    "fullPath" : "MomCreateEdit_LastChangedOn"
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
                  "path" : "momCreateEdit_LastChangedOn",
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
              "onSelectionChange" : "",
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
          "id" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "DGMOMGLHQYPDMXForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "7bb1a2d8-d0c3-4f67-879b-b88f98efa505",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "f345c6c6-c993-483f-857a-4c3e66aeb9cd",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "6e6ddf68-c4b6-4b73-bed9-7edd9b462157",
            "handler" : "initload"
          }, {
            "host" : "8bdeab40-c8a0-474a-bcc5-f34411b2e1c0",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "3aff62a7-dfe7-43fd-8379-e6244cde6ef1",
            "handler" : "momInventoryNumberFieldValueChanged"
          }, {
            "host" : "79635a13-7c51-44b9-bc3f-94725b299eb6",
            "handler" : "toolBarItemClick3"
          }, {
            "host" : "3f57c0b3-590e-45be-b541-d07627252130",
            "handler" : "momInventoryNumberFieldValueChanged"
          } ],
          "code" : "DGMOMGLHQYPDMXForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        }, {
          "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "CardController.webcmd",
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "a694e697-551f-45f1-9ce4-0e2e72b82141",
            "handler" : "Close"
          } ]
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "ff437040-f427-40e4-9205-9c07af82962c",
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
          "fieldId" : "27d6bb9f-9fce-470d-984d-43ec99783cff",
          "expression" : [ {
            "id" : "27d6bb9f-9fce-470d-984d-43ec99783cff_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DGMOMGLHQYPDMXBE.profitLossFigures=DGMOMGLHQYPDMXBE.momInventoryNumber-DGMOMGLHQYPDMXBE.momPhysicalInventory\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "3aefe5f5-ae6a-4348-9bd9-d445ac7ef3c8",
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
                "id" : "f345c6c6-c993-483f-857a-4c3e66aeb9cd",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "自定义保存事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/parentID}",
                  "defaultValue" : null
                } ],
                "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
                "label" : "DGMOMGLHQYPDMXForm_frm_Controller",
                "name" : "盘点明细表单_frm_Controller"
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
            "id" : "toolBarItem-a726",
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
                "id" : "79635a13-7c51-44b9-bc3f-94725b299eb6",
                "label" : "toolBarItemClick3",
                "name" : "666点击事件3",
                "handlerName" : "toolBarItemClick3",
                "params" : [ ],
                "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
                "label" : "DGMOMGLHQYPDMXForm_frm_Controller",
                "name" : "盘点明细表单_frm_Controller"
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
                "id" : "6e6ddf68-c4b6-4b73-bed9-7edd9b462157",
                "label" : "rootviewmodelinitload1",
                "name" : "自定义加载列表数据1",
                "handlerName" : "initload",
                "params" : [ ],
                "cmpId" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "e6e47cb6-2cad-45b1-a8db-59b3965d6183",
                "label" : "DGMOMGLHQYPDMXForm_frm_Controller",
                "name" : "盘点明细表单_frm_Controller"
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
                  "value" : "Load1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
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
                  "value" : "Load1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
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