{
  "Header" : {
    "Code" : "LJPDRWWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
    "CertId" : null,
    "Name" : "零件盘点任务维护",
    "FileName" : "LJPDRWWH.frm",
    "BizobjectID" : "b60fb81d-a965-fc50-be94-0abf1fd7af4f",
    "Language" : null,
    "Extendable" : false,
    "ID" : "060f6893-ee5c-4623-b69f-40344f5a9e7e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4c967924-c833-41b7-b538-99065220afc7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
      "Code" : "LJPDRWWH.frm",
      "Name" : "LJPDRWWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b60fb81d-a965-fc50-be94-0abf1fd7af4f"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "LJPDRWWH",
        "code" : "LJPDRWWH",
        "name" : "零件盘点任务维护",
        "caption" : "零件盘点任务维护",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-06-28T04:02:05.652Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "a1a8fa96-40a8-47d8-ac20-dcb168acd085",
          "eapiCode" : "LJPDRWWH_frm",
          "eapiName" : "零件盘点任务维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front",
          "variables" : [ ],
          "code" : "LJPDRWWH_frm",
          "id" : "634a0e69-d47b-4030-af83-8c29f07c8a1a",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "originalId" : "623f6cf5-a720-4e52-abee-aeee4829f2f0",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "id" : "623f6cf5-a720-4e52-abee-aeee4829f2f0",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "fe32991f-3451-4005-87dc-65ff9e016ddc",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "id" : "fe32991f-3451-4005-87dc-65ff9e016ddc",
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "f0529325-1ec0-4c92-bce5-151bf06bd3e5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "MomCode",
                "code" : "MomCode",
                "label" : "momCode",
                "id" : "f0529325-1ec0-4c92-bce5-151bf06bd3e5",
                "bindingPath" : "momCode",
                "bindingField" : "momCode",
                "name" : "盘点编号"
              }, {
                "$type" : "ComplexField",
                "originalId" : "8093e8a2-66ca-4a83-8886-58a4ee3ac069",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momWarehouseId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "54d8099f-1568-4009-9a6c-25a6a627d795",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "label" : "momWarehouseId",
                    "id" : "54d8099f-1568-4009-9a6c-25a6a627d795",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "name" : "仓库ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "f5a786b1-7301-40b3-98e0-33459b017cc7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "code" : "ID",
                    "label" : "momWarehouseId_ID",
                    "id" : "f5a786b1-7301-40b3-98e0-33459b017cc7",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "5a1554df-9278-41f7-8060-486fc8595af4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "id" : "5a1554df-9278-41f7-8060-486fc8595af4",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "fa6e41fd-3d41-4933-a06c-3495f69b944f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "id" : "fa6e41fd-3d41-4933-a06c-3495f69b944f",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode",
                    "name" : "仓库编码"
                  } ],
                  "entities" : [ ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX54d8"
                },
                "path" : "MomWarehouseId",
                "code" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "id" : "8093e8a2-66ca-4a83-8886-58a4ee3ac069",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId",
                "name" : "仓库ID"
              }, {
                "$type" : "ComplexField",
                "originalId" : "a55664ad-0c68-40ab-b8ea-b9388b4ed06e",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momReservoirArea",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "05ba8fb3-094e-4d30-a78d-9e999078d9bb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "id" : "05ba8fb3-094e-4d30-a78d-9e999078d9bb",
                    "bindingPath" : "momReservoirArea.momReservoirArea",
                    "bindingField" : "momReservoirArea",
                    "name" : "库区ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "22547d0f-fd53-4616-bc06-40ddfa120dbe",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "code" : "ID",
                    "label" : "momReservoirArea_ID",
                    "id" : "22547d0f-fd53-4616-bc06-40ddfa120dbe",
                    "bindingPath" : "momReservoirArea.momReservoirArea_ID",
                    "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "cccae8c1-97d9-4b26-b510-dfdf05066b84",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "id" : "cccae8c1-97d9-4b26-b510-dfdf05066b84",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                    "name" : "库区编码"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "5d09b9ca-ea26-4d6d-a568-345049f42de5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "id" : "5d09b9ca-ea26-4d6d-a568-345049f42de5",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "name" : "库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "1fb95462-6346-4c8a-a86d-0e2a202cabfc",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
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
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "id" : "1fb95462-6346-4c8a-a86d-0e2a202cabfc",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                    "name" : "库区类型"
                  } ],
                  "entities" : [ ],
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX05ba"
                },
                "path" : "MomReservoirArea",
                "code" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "id" : "a55664ad-0c68-40ab-b8ea-b9388b4ed06e",
                "bindingPath" : "momReservoirArea",
                "bindingField" : "momReservoirArea",
                "name" : "库区ID"
              }, {
                "$type" : "ComplexField",
                "originalId" : "dd9e2fcc-cf33-4d5b-b78e-8c3c8752c481",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momGoodsAllocation",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "88df0f1c-a134-4aa8-b50a-92fdf99647e5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodsAllocation.MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "label" : "momGoodsAllocation",
                    "id" : "88df0f1c-a134-4aa8-b50a-92fdf99647e5",
                    "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                    "bindingField" : "momGoodsAllocation",
                    "name" : "货位ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "0077a2d2-127c-442c-a42b-42b3510b0770",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                    "code" : "ID",
                    "label" : "momGoodsAllocation_ID",
                    "id" : "0077a2d2-127c-442c-a42b-42b3510b0770",
                    "bindingPath" : "momGoodsAllocation.momGoodsAllocation_ID",
                    "bindingField" : "momGoodsAllocation_MomGoodsAllocation_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "f5e39b5e-8f94-44ea-97f7-4920fb47d7d4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "id" : "f5e39b5e-8f94-44ea-97f7-4920fb47d7d4",
                    "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "name" : "货位"
                  } ],
                  "entities" : [ ],
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXX88df"
                },
                "path" : "MomGoodsAllocation",
                "code" : "MomGoodsAllocation",
                "label" : "momGoodsAllocation",
                "id" : "dd9e2fcc-cf33-4d5b-b78e-8c3c8752c481",
                "bindingPath" : "momGoodsAllocation",
                "bindingField" : "momGoodsAllocation",
                "name" : "货位ID"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "8b11f025-a7cc-441e-87c1-4cd32e9992da",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "id" : "8b11f025-a7cc-441e-87c1-4cd32e9992da",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "ComplexField",
                "originalId" : "9fa3764b-02ec-42bf-b2f0-b99d859e05a4",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "id" : "9fa3764b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "id" : "9fa3764b-1961-459e-8e08-c613ea144d1c",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "id" : "9fa3764b-db7d-4441-a911-2d11ca7e8a44",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "id" : "9fa3764b-495b-4f29-a8fa-30644dd72fe6",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo9fa3",
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "id" : "9fa3764b-02ec-42bf-b2f0-b99d859e05a4",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "name" : "新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "9892a658-72d3-4b18-b3d3-75dd03e9f4b7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "InventoryProgress",
                "code" : "InventoryProgress",
                "label" : "inventoryProgress",
                "id" : "9892a658-72d3-4b18-b3d3-75dd03e9f4b7",
                "bindingPath" : "inventoryProgress",
                "bindingField" : "inventoryProgress",
                "name" : "盘点进度"
              }, {
                "$type" : "ComplexField",
                "originalId" : "56f39cab-bee6-4aba-af10-d6a1b1db6c32",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momEmployee",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "58221a3f-b31b-4da1-accc-3d3af97258c6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee",
                    "code" : "MomEmployee",
                    "label" : "momEmployee",
                    "id" : "58221a3f-b31b-4da1-accc-3d3af97258c6",
                    "bindingPath" : "momEmployee.momEmployee",
                    "bindingField" : "momEmployee",
                    "name" : "指定人员"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "1505da9d-916d-4fd0-8df3-a7569091e7e0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee_ID",
                    "code" : "ID",
                    "label" : "momEmployee_ID",
                    "id" : "1505da9d-916d-4fd0-8df3-a7569091e7e0",
                    "bindingPath" : "momEmployee.momEmployee_ID",
                    "bindingField" : "momEmployee_MomEmployee_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "da3319f2-04a8-4b82-80e9-da2674fdd149",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee_Code",
                    "code" : "Code",
                    "label" : "momEmployee_Code",
                    "id" : "da3319f2-04a8-4b82-80e9-da2674fdd149",
                    "bindingPath" : "momEmployee.momEmployee_Code",
                    "bindingField" : "momEmployee_MomEmployee_Code",
                    "name" : "编号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "f010ebf5-7024-4d9c-b58d-130d0c1b7fc6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEmployee.MomEmployee_Name",
                    "code" : "Name",
                    "label" : "momEmployee_Name",
                    "id" : "f010ebf5-7024-4d9c-b58d-130d0c1b7fc6",
                    "bindingPath" : "momEmployee.momEmployee_Name",
                    "bindingField" : "momEmployee_MomEmployee_Name",
                    "name" : "名称"
                  } ],
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser5822"
                },
                "path" : "MomEmployee",
                "code" : "MomEmployee",
                "label" : "momEmployee",
                "id" : "56f39cab-bee6-4aba-af10-d6a1b1db6c32",
                "bindingPath" : "momEmployee",
                "bindingField" : "momEmployee",
                "name" : "指定人员"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "fd3be0ff-c352-414a-a104-98f6269dddf3",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "未盘点",
                    "value" : "0"
                  }, {
                    "name" : "盘点中",
                    "value" : "1"
                  }, {
                    "name" : "已盘点",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "path" : "MomInventoryState",
                "code" : "MomInventoryState",
                "label" : "momInventoryState",
                "id" : "fd3be0ff-c352-414a-a104-98f6269dddf3",
                "bindingPath" : "momInventoryState",
                "bindingField" : "momInventoryState",
                "name" : "盘点状态"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "d5e643c0-4f30-45c1-8bf3-9c3ea83a1133",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomPartId",
                "code" : "MomPartId",
                "label" : "momPartId",
                "id" : "d5e643c0-4f30-45c1-8bf3-9c3ea83a1133",
                "bindingPath" : "momPartId",
                "bindingField" : "momPartId",
                "name" : "零件"
              } ],
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "originalId" : "c40a92f6-d719-4261-ad46-0abeda45fc83",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "code" : "ID",
                    "label" : "id",
                    "id" : "c40a92f6-d719-4261-ad46-0abeda45fc83",
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "originalId" : "2ad54620-5b34-436e-9e66-a6649c1daa10",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "id" : "2ad54620-5b34-436e-9e66-a6649c1daa10",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "4ec03025-a898-418a-8ad5-6febdefff762",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "id" : "4ec03025-a898-418a-8ad5-6febdefff762",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "9741f21f-b8c6-4bda-9538-1377c76db3d1",
                    "type" : {
                      "$type" : "ObjectType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "id" : "9741f21f-cbd0-415b-b9b5-2dd85c02e3d8",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "name" : "创建人"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "id" : "9741f21f-1961-459e-8e08-c613ea144d1c",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "id" : "9741f21f-db7d-4441-a911-2d11ca7e8a44",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "name" : "最后修改人"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "id" : "9741f21f-495b-4f29-a8fa-30644dd72fe6",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "name" : "最后修改时间"
                      } ],
                      "name" : "AdministrativeInfo9741",
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "id" : "9741f21f-b8c6-4bda-9538-1377c76db3d1",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "name" : "新增和更新的人和时间"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "1792dd6c-33ca-4464-9443-ce9962b1d9b9",
                    "type" : {
                      "$type" : "EntityType",
                      "primary" : "momPartId",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "3d3ed2f3-8aa9-4b60-a403-fd61ae622bb4",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId",
                        "code" : "MomPartId",
                        "label" : "momPartId",
                        "id" : "3d3ed2f3-8aa9-4b60-a403-fd61ae622bb4",
                        "bindingPath" : "momPartId.momPartId",
                        "bindingField" : "momPartId",
                        "name" : "零件ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "94b96c6e-bd26-4b1e-9c0a-d0c1a76f383a",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_ID",
                        "code" : "ID",
                        "label" : "momPartId_ID",
                        "id" : "94b96c6e-bd26-4b1e-9c0a-d0c1a76f383a",
                        "bindingPath" : "momPartId.momPartId_ID",
                        "bindingField" : "momPartId_MomPartId_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "90086c75-a29a-4b91-816c-33533dea9560",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_Drawing",
                        "code" : "Drawing",
                        "label" : "momPartId_Drawing",
                        "id" : "90086c75-a29a-4b91-816c-33533dea9560",
                        "bindingPath" : "momPartId.momPartId_Drawing",
                        "bindingField" : "momPartId_MomPartId_Drawing",
                        "name" : "图号(零件图)"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "1f18846d-fe68-45b6-ac72-c85af56f9c8c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_CompCode",
                        "code" : "CompCode",
                        "label" : "momPartId_CompCode",
                        "id" : "1f18846d-fe68-45b6-ac72-c85af56f9c8c",
                        "bindingPath" : "momPartId.momPartId_CompCode",
                        "bindingField" : "momPartId_MomPartId_CompCode",
                        "name" : "零件编码"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "245e1598-2895-429d-b4d2-3ae89c823f99",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_CompName",
                        "code" : "CompName",
                        "label" : "momPartId_CompName",
                        "id" : "245e1598-2895-429d-b4d2-3ae89c823f99",
                        "bindingPath" : "momPartId.momPartId_CompName",
                        "bindingField" : "momPartId_MomPartId_CompName",
                        "name" : "零件名称"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "e911d6a2-76d1-4dac-a1a4-bae5605399cc",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_PlmName",
                        "code" : "PlmName",
                        "label" : "momPartId_PlmName",
                        "id" : "e911d6a2-76d1-4dac-a1a4-bae5605399cc",
                        "bindingPath" : "momPartId.momPartId_PlmName",
                        "bindingField" : "momPartId_MomPartId_PlmName",
                        "name" : "PLM名称(零件类别)"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "b10741d5-423c-423c-95c6-3a472b82a591",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_Qty",
                        "code" : "Qty",
                        "label" : "momPartId_Qty",
                        "id" : "b10741d5-423c-423c-95c6-3a472b82a591",
                        "bindingPath" : "momPartId.momPartId_Qty",
                        "bindingField" : "momPartId_MomPartId_Qty",
                        "name" : "数量"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "22d00e12-9bfb-49b6-84cd-2efe545e77ea",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_Mrl",
                        "code" : "Mrl",
                        "label" : "momPartId_Mrl",
                        "id" : "22d00e12-9bfb-49b6-84cd-2efe545e77ea",
                        "bindingPath" : "momPartId.momPartId_Mrl",
                        "bindingField" : "momPartId_MomPartId_Mrl",
                        "name" : "材料"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "29ff5e69-d574-4f70-ad57-ce9b48f8b2c6",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_SingleWeight",
                        "code" : "SingleWeight",
                        "label" : "momPartId_SingleWeight",
                        "id" : "29ff5e69-d574-4f70-ad57-ce9b48f8b2c6",
                        "bindingPath" : "momPartId.momPartId_SingleWeight",
                        "bindingField" : "momPartId_MomPartId_SingleWeight",
                        "name" : "单重"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "b01eba3e-9b48-4193-bf7d-90ee805c988c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_RouteLine",
                        "code" : "RouteLine",
                        "label" : "momPartId_RouteLine",
                        "id" : "b01eba3e-9b48-4193-bf7d-90ee805c988c",
                        "bindingPath" : "momPartId.momPartId_RouteLine",
                        "bindingField" : "momPartId_MomPartId_RouteLine",
                        "name" : "工艺路线"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "865bfc9b-cd6d-472c-a8f7-411d4c6dc230",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartId.MomPartId_SsbjGuid",
                        "code" : "SsbjGuid",
                        "label" : "momPartId_SsbjGuid",
                        "id" : "865bfc9b-cd6d-472c-a8f7-411d4c6dc230",
                        "bindingPath" : "momPartId.momPartId_SsbjGuid",
                        "bindingField" : "momPartId_MomPartId_SsbjGuid",
                        "name" : "所属部件GUID"
                      } ],
                      "entities" : [ ],
                      "displayName" : "零件清单实体",
                      "name" : "DgFgmComponent3d3e"
                    },
                    "path" : "MomPartId",
                    "code" : "MomPartId",
                    "label" : "momPartId",
                    "id" : "1792dd6c-33ca-4464-9443-ce9962b1d9b9",
                    "bindingPath" : "momPartId",
                    "bindingField" : "momPartId",
                    "name" : "零件ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "9365c98d-4755-4a35-a49f-eff0772e223f",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomNumber",
                    "code" : "MomNumber",
                    "label" : "momNumber",
                    "id" : "9365c98d-4755-4a35-a49f-eff0772e223f",
                    "bindingPath" : "momNumber",
                    "bindingField" : "momNumber",
                    "name" : "盘点数量"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "7c427c3c-3dc8-4623-96b3-d3a8d9e4acef",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomYKNumber",
                    "code" : "MomYKNumber",
                    "label" : "momYKNumber",
                    "id" : "7c427c3c-3dc8-4623-96b3-d3a8d9e4acef",
                    "bindingPath" : "momYKNumber",
                    "bindingField" : "momYKNumber",
                    "name" : "盈亏数"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "59ef0842-f57c-467c-a5cb-e4119132693b",
                    "type" : {
                      "$type" : "EntityType",
                      "primary" : "momEmployee",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "ea1ab370-1c1b-401e-b4c4-faeaac158321",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployee.MomEmployee",
                        "code" : "MomEmployee",
                        "label" : "momEmployee",
                        "id" : "ea1ab370-1c1b-401e-b4c4-faeaac158321",
                        "bindingPath" : "momEmployee.momEmployee",
                        "bindingField" : "momEmployee",
                        "name" : "操作人"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "ba22184e-7bdf-488c-b997-6370a45e749f",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployee.MomEmployee_ID",
                        "code" : "ID",
                        "label" : "momEmployee_ID",
                        "id" : "ba22184e-7bdf-488c-b997-6370a45e749f",
                        "bindingPath" : "momEmployee.momEmployee_ID",
                        "bindingField" : "momEmployee_MomEmployee_ID",
                        "name" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "f8df0cb0-4ce5-49f5-8f40-548d1fa2444c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployee.MomEmployee_Code",
                        "code" : "Code",
                        "label" : "momEmployee_Code",
                        "id" : "f8df0cb0-4ce5-49f5-8f40-548d1fa2444c",
                        "bindingPath" : "momEmployee.momEmployee_Code",
                        "bindingField" : "momEmployee_MomEmployee_Code",
                        "name" : "编号"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "5bcb62fc-1b0a-4a82-b64c-7da15de3e727",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployee.MomEmployee_Name",
                        "code" : "Name",
                        "label" : "momEmployee_Name",
                        "id" : "5bcb62fc-1b0a-4a82-b64c-7da15de3e727",
                        "bindingPath" : "momEmployee.momEmployee_Name",
                        "bindingField" : "momEmployee_MomEmployee_Name",
                        "name" : "名称"
                      } ],
                      "entities" : [ ],
                      "displayName" : "用户",
                      "name" : "GspUserEa1a"
                    },
                    "path" : "MomEmployee",
                    "code" : "MomEmployee",
                    "label" : "momEmployee",
                    "id" : "59ef0842-f57c-467c-a5cb-e4119132693b",
                    "bindingPath" : "momEmployee",
                    "bindingField" : "momEmployee",
                    "name" : "操作人"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "400e838c-7816-425f-a5fb-33049a2c7466",
                    "type" : {
                      "$type" : "EntityType",
                      "primary" : "momBBId",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "a2f2b217-52b8-4044-967b-4cc51a96860e",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 360,
                          "name" : "String"
                        },
                        "path" : "MomBBId.MomBBId",
                        "code" : "MomBBId",
                        "label" : "momBBId",
                        "id" : "a2f2b217-52b8-4044-967b-4cc51a96860e",
                        "bindingPath" : "momBBId.momBBId",
                        "bindingField" : "momBBId",
                        "name" : "报表ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "1df2b07c-b729-48d2-8981-9e1abb4cefae",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomBBId.MomBBId_ID",
                        "code" : "ID",
                        "label" : "momBBId_ID",
                        "id" : "1df2b07c-b729-48d2-8981-9e1abb4cefae",
                        "bindingPath" : "momBBId.momBBId_ID",
                        "bindingField" : "momBBId_MomBBId_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "f230bc61-a4a2-44df-a827-5bcda862c068",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomBBId.MomBBId_MomBoxNo",
                        "code" : "MomBoxNo",
                        "label" : "momBBId_MomBoxNo",
                        "id" : "f230bc61-a4a2-44df-a827-5bcda862c068",
                        "bindingPath" : "momBBId.momBBId_MomBoxNo",
                        "bindingField" : "momBBId_MomBBId_MomBoxNo",
                        "name" : "箱号"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "e1d04e62-b231-4c14-a1a7-367b951a02e5",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 2,
                          "length" : 18,
                          "name" : "Number"
                        },
                        "path" : "MomBBId.MomBBId_CurrentInventory",
                        "code" : "CurrentInventory",
                        "label" : "momBBId_CurrentInventory",
                        "id" : "e1d04e62-b231-4c14-a1a7-367b951a02e5",
                        "bindingPath" : "momBBId.momBBId_CurrentInventory",
                        "bindingField" : "momBBId_MomBBId_CurrentInventory",
                        "name" : "当前·库存"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "c3d0f823-72ea-4a7d-bcd7-68a8fadb3df4",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomBBId.MomBBId_MomJobNumber",
                        "code" : "MomJobNumber",
                        "label" : "momBBId_MomJobNumber",
                        "id" : "c3d0f823-72ea-4a7d-bcd7-68a8fadb3df4",
                        "bindingPath" : "momBBId.momBBId_MomJobNumber",
                        "bindingField" : "momBBId_MomBBId_MomJobNumber",
                        "name" : "工号"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "originalId" : "0cf019bd-34bf-4c4f-9bd0-7845f7cfed2d",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomBBId.MomBBId_MomPartDrawingNo",
                        "code" : "MomPartDrawingNo",
                        "label" : "momBBId_MomPartDrawingNo",
                        "id" : "0cf019bd-34bf-4c4f-9bd0-7845f7cfed2d",
                        "bindingPath" : "momBBId.momBBId_MomPartDrawingNo",
                        "bindingField" : "momBBId_MomBBId_MomPartDrawingNo",
                        "name" : "部件图号"
                      } ],
                      "entities" : [ ],
                      "displayName" : "零件出入库报表",
                      "name" : "DGMOMGLSYMLJCRKBBA2f2"
                    },
                    "path" : "MomBBId",
                    "code" : "MomBBId",
                    "label" : "momBBId",
                    "id" : "400e838c-7816-425f-a5fb-33049a2c7466",
                    "bindingPath" : "momBBId",
                    "bindingField" : "momBBId",
                    "name" : "报表ID"
                  } ],
                  "entities" : [ ],
                  "displayName" : "盘点任务明细表",
                  "name" : "DGMOMGLSYMLJPDMX"
                },
                "code" : "DGMOMGLSYMLJPDMX",
                "label" : "dgmomglsymljpdmxs",
                "id" : "c88a51ad-e83f-4391-a07c-832c5473fd8d",
                "name" : "盘点任务明细表"
              } ],
              "displayName" : "零件盘点主表",
              "name" : "DGMOMGLSYMLJPD"
            },
            "code" : "DGMOMGLSYMLJPD",
            "label" : "dgmomglsymljpds",
            "id" : "ad72e01a-f770-46de-941d-e3e581238ea8",
            "name" : "零件盘点主表"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJPDRWWH_frm",
          "name" : "零件盘点任务维护_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJPDRWWH_state_machine",
          "name" : "零件盘点任务维护_frm",
          "uri" : "c41b1296-e0bd-47ed-a0e8-e45913c692de",
          "code" : "LJPDRWWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件盘点主表",
          "fields" : [ ],
          "stateMachine" : "LJPDRWWH_state_machine",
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
            "id" : "234a060b-fbd9-4ac3-95f7-32bde9a74864",
            "code" : "buttonClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "pdCode",
              "shownName" : "pdCode",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "kqId",
              "shownName" : "kqId",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "hwId",
              "shownName" : "hwId",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "partId",
              "shownName" : "partId",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "ryId",
              "shownName" : "ryId",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ec2fb88d-d528-4df1-9cae-82a7ec2ae028",
            "code" : "rootviewmodelbuttonClick1",
            "name" : "自定义保存事件1",
            "params" : [ {
              "name" : "pdCode",
              "shownName" : "pdCode",
              "value" : "{DATA~/#{basic-form-component}/momCode}"
            }, {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            }, {
              "name" : "kqId",
              "shownName" : "kqId",
              "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
            }, {
              "name" : "hwId",
              "shownName" : "hwId",
              "value" : "{DATA~/#{basic-form-component}/momGoodsAllocation/momGoodsAllocation}"
            }, {
              "name" : "partId",
              "shownName" : "partId",
              "value" : "{DATA~/#{root-component}/momPartId}"
            }, {
              "name" : "ryId",
              "shownName" : "ryId",
              "value" : "{DATA~/#{basic-form-component}/momEmployee/momEmployee}"
            }, {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{basic-form-component}/id}"
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "bce74039-5baa-4ddf-9d73-e8d1ad3ad458",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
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
            "id" : "33cb41e8-c700-4267-9917-8296888ca22b",
            "code" : "ckId",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "cfa73c22-900b-4261-ab01-59b6ff5b0eab",
            "code" : "kqId",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "3ac0d872-2301-4214-95aa-467f2b782449",
            "code" : "hwId",
            "name" : "货位id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "零件盘点主表",
          "fields" : [ {
            "type" : "Form",
            "id" : "f0529325-1ec0-4c92-bce5-151bf06bd3e5",
            "fieldName" : "momCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f010ebf5-7024-4d9c-b58d-130d0c1b7fc6",
            "fieldName" : "momEmployee_MomEmployee_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momEmployee_MomEmployee_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momEmployee.momEmployee','name':'momEmployee.momEmployee_Name','code':'momEmployee.momEmployee_Code'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "指定人员",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "d5e643c0-4f30-45c1-8bf3-9c3ea83a1133",
            "fieldName" : "momPartId",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momPartId",
                  "displayName" : "零件报表帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momPartList.momPartList_CompName",
                "displayType" : "List",
                "mapFields" : "{'momPartList.momPartList':'momPartId'}",
                "helpId" : "25ec1178-75ba-461e-8ea5-33f427e21f49"
              },
              "name" : "零件",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "5a1554df-9278-41f7-8060-486fc8595af4",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWarehouseName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "5d09b9ca-ea26-4d6d-a568-345049f42de5",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "displayName" : "库区帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momReservoirAreaName",
                "displayType" : "List",
                "mapFields" : "{'id':'momReservoirArea.momReservoirArea,momReservoirArea.momReservoirArea_ID','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132"
              },
              "name" : "库区名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "f5e39b5e-8f94-44ea-97f7-4920fb47d7d4",
            "fieldName" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "displayName" : "零件出入库用货位帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation,momGoodsAllocation.momGoodsAllocation_ID','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation'}",
                "helpId" : "cdee1cd2-bb06-41f1-92e8-95b2e91407fc"
              },
              "name" : "货位",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "4f06d7d3-863f-43b3-be18-890617bab96c",
            "code" : "momEmployeeMomEmployeeNameBeforeShow",
            "name" : "指定人员面板显示前事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}"
            }, {
              "name" : "kqId",
              "shownName" : "kqId",
              "value" : "{DATA~/#{root-component}/momReservoirArea/momReservoirArea}"
            } ],
            "handlerName" : "momEmployeeMomEmployeeNameBeforeShow",
            "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
            "isInvalid" : true,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "6ce29ea8-1c89-4370-a06b-a1f22baa8957",
            "code" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "name" : "库区名称面板显示前事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "7a85faf8-e453-4b4e-9dfb-57b5d9773048",
            "code" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "name" : "货位面板显示前事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            }, {
              "name" : "kqId",
              "shownName" : "kqId",
              "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
            } ],
            "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "82313367-8a83-4781-b8b5-5591563c41f7",
            "code" : "momPartIdBeforeShow",
            "name" : "零件面板显示前事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            }, {
              "name" : "kqId",
              "shownName" : "kqId",
              "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
            }, {
              "name" : "hwId",
              "shownName" : "hwId",
              "value" : "{DATA~/#{basic-form-component}/momGoodsAllocation/momGoodsAllocation}"
            } ],
            "handlerName" : "momPartIdBeforeShow",
            "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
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
              "class" : "f-page f-page-card  f-page-is-midcard"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-layout",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-layout"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block",
                  "style" : "width:100%;"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件盘点任务维护'}}</h4>"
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
                        "modalConfig" : null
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
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "footer-buttons",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-btn-wrapper d-block"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "button-save",
                    "type" : "Button",
                    "text" : "保存",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelbuttonClick1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  }, {
                    "id" : "button-cancel",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false,
                "inlineStyle" : null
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
          "componentType" : "form-col-2",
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
            "mainTitle" : "填报信息",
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
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momCode_f0529325_0urd",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "盘点编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCode",
                  "field" : "f0529325-1ec0-4c92-bce5-151bf06bd3e5",
                  "fullPath" : "MomCode"
                },
                "readonly" : true,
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
                "path" : "momCode",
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
                "updateOn" : "blur"
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "5a1554df-9278-41f7-8060-486fc8595af4",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momWarehouseId_MomWarehouseId_MomWarehouseName",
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
                "mapFields" : "{'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'}",
                "lookupStyle" : "combolist",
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
                "path" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              }, {
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "库区名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "5d09b9ca-ea26-4d6d-a568-345049f42de5",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "displayName" : "库区帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momReservoirAreaName",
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
                "mapFields" : "{'id':'momReservoirArea.momReservoirArea,momReservoirArea.momReservoirArea_ID','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 99,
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
                "beforeShow" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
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
                "path" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132"
              }, {
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "货位",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "f5e39b5e-8f94-44ea-97f7-4920fb47d7d4",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "displayName" : "零件出入库用货位帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momGoodsAllocation",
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
                "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation,momGoodsAllocation.momGoodsAllocation_ID','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 99,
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
                "beforeShow" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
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
                "path" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "cdee1cd2-bb06-41f1-92e8-95b2e91407fc"
              }, {
                "id" : "momPartId_d5e643c0_eusa",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "零件",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartId",
                  "field" : "d5e643c0-4f30-45c1-8bf3-9c3ea83a1133",
                  "fullPath" : "MomPartId"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momPartId",
                  "displayName" : "零件报表帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momPartList.momPartList_CompName",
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
                "mapFields" : "{'momPartList.momPartList':'momPartId'}",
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
                "beforeShow" : "momPartIdBeforeShow",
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
                "path" : "momPartId",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "25ec1178-75ba-461e-8ea5-33f427e21f49"
              }, {
                "id" : "momEmployee_MomEmployee_Name_f010ebf5_k8k8",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "指定人员",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployee_MomEmployee_Name",
                  "field" : "f010ebf5-7024-4d9c-b58d-130d0c1b7fc6",
                  "fullPath" : "MomEmployee.MomEmployee_Name"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMLJPD.momEmployee_MomEmployee_Name",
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
                "mapFields" : "{'id':'momEmployee.momEmployee','name':'momEmployee.momEmployee_Name','code':'momEmployee.momEmployee_Code'}",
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
                "path" : "momEmployee.momEmployee_Name",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false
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
            "host" : "bce74039-5baa-4ddf-9d73-e8d1ad3ad458",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-front/metadata/components",
          "name" : "LJPDRWWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "234a060b-fbd9-4ac3-95f7-32bde9a74864",
            "handler" : "buttonClick"
          }, {
            "host" : "ec2fb88d-d528-4df1-9cae-82a7ec2ae028",
            "handler" : "buttonClick"
          }, {
            "host" : "4f06d7d3-863f-43b3-be18-890617bab96c",
            "handler" : "momEmployeeMomEmployeeNameBeforeShow"
          }, {
            "host" : "6ce29ea8-1c89-4370-a06b-a1f22baa8957",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow"
          }, {
            "host" : "7a85faf8-e453-4b4e-9dfb-57b5d9773048",
            "handler" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow"
          }, {
            "host" : "82313367-8a83-4781-b8b5-5591563c41f7",
            "handler" : "momPartIdBeforeShow"
          } ],
          "code" : "LJPDRWWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJPDSYM.DGMOMGLLJPDSYM.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglljpdsym-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "savsclick",
            "name" : "点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "060f6893-ee5c-4623-b69f-40344f5a9e7e",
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
                "id" : "ec2fb88d-d528-4df1-9cae-82a7ec2ae028",
                "label" : "rootviewmodelbuttonClick1",
                "name" : "自定义保存事件1",
                "handlerName" : "buttonClick",
                "params" : [ {
                  "name" : "pdCode",
                  "shownName" : "pdCode",
                  "value" : "{DATA~/#{basic-form-component}/momCode}"
                }, {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                }, {
                  "name" : "kqId",
                  "shownName" : "kqId",
                  "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
                }, {
                  "name" : "hwId",
                  "shownName" : "hwId",
                  "value" : "{DATA~/#{basic-form-component}/momGoodsAllocation/momGoodsAllocation}"
                }, {
                  "name" : "partId",
                  "shownName" : "partId",
                  "value" : "{DATA~/#{root-component}/momPartId}"
                }, {
                  "name" : "ryId",
                  "shownName" : "ryId",
                  "value" : "{DATA~/#{basic-form-component}/momEmployee/momEmployee}"
                }, {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{basic-form-component}/id}"
                } ],
                "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "label" : "LJPDRWWH_frm_Controller",
                "name" : "零件盘点任务维护_frm_Controller"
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
                "id" : "bce74039-5baa-4ddf-9d73-e8d1ad3ad458",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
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
            "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "6ce29ea8-1c89-4370-a06b-a1f22baa8957",
                "label" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
                "name" : "库区名称面板显示前事件",
                "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                } ],
                "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "label" : "LJPDRWWH_frm_Controller",
                "name" : "零件盘点任务维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "7a85faf8-e453-4b4e-9dfb-57b5d9773048",
                "label" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "name" : "货位面板显示前事件",
                "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                }, {
                  "name" : "kqId",
                  "shownName" : "kqId",
                  "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
                } ],
                "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "label" : "LJPDRWWH_frm_Controller",
                "name" : "零件盘点任务维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momPartId_d5e643c0_eusa",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "82313367-8a83-4781-b8b5-5591563c41f7",
                "label" : "momPartIdBeforeShow",
                "name" : "零件面板显示前事件",
                "handlerName" : "momPartIdBeforeShow",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                }, {
                  "name" : "kqId",
                  "shownName" : "kqId",
                  "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
                }, {
                  "name" : "hwId",
                  "shownName" : "hwId",
                  "value" : "{DATA~/#{basic-form-component}/momGoodsAllocation/momGoodsAllocation}"
                } ],
                "cmpId" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8cdabc3d-00f3-491e-a56f-4bd4d2ca3586",
                "label" : "LJPDRWWH_frm_Controller",
                "name" : "零件盘点任务维护_frm_Controller"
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
    "CreationDate" : null,
    "Id" : "060f6893-ee5c-4623-b69f-40344f5a9e7e"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLLJPDSYM/bo-dgmomglljpdsym-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}