{
  "Header" : {
    "Code" : "QTHCRKWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
    "CertId" : null,
    "Name" : "其他焊材入库维护",
    "FileName" : "QTHCRKWH.frm",
    "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "7a54e220-a720-4494-a21d-d893b4faed5b",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "bf706792-20e5-4a9a-a1e7-24d0f8d1b03b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
      "Code" : "QTHCRKWH.frm",
      "Name" : "QTHCRKWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "QTHCRKWH",
        "code" : "QTHCRKWH",
        "name" : "其他焊材入库维护",
        "caption" : "其他焊材入库维护",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-07-02T07:59:41.089Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "7fb755a9-2fcc-48cc-ae0b-b618bd4d54f3",
          "eapiCode" : "QTHCRKWH_frm",
          "eapiName" : "其他焊材入库维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "59fac2f7-eaba-4502-bd56-bfe024a1068f",
                    "id" : "59fac2f7-eaba-4502-bd56-bfe024a1068f",
                    "path" : "ID",
                    "code" : "ID",
                    "label" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "35182ca8-e6cb-4a06-a451-1464e3990c98",
                    "id" : "35182ca8-e6cb-4a06-a451-1464e3990c98",
                    "path" : "ParentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momMaterialId",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momMaterialId",
                        "bindingPath" : "momMaterialId.momMaterialId",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "183d1841-dec5-4f54-ac67-ecec83d1a10f",
                        "id" : "183d1841-dec5-4f54-ac67-ecec83d1a10f",
                        "path" : "MomMaterialId.MomMaterialId",
                        "code" : "MomMaterialId",
                        "label" : "momMaterialId",
                        "name" : "物料id"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "d64f6409-b7c2-4f40-adaa-b35a51d2f24f",
                        "id" : "d64f6409-b7c2-4f40-adaa-b35a51d2f24f",
                        "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "label" : "momMaterialId_MomMaterialCode",
                        "name" : "物料编码"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "510cd790-4d85-4c8a-87dc-4666e75b067c",
                        "id" : "510cd790-4d85-4c8a-87dc-4666e75b067c",
                        "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName",
                        "label" : "momMaterialId_MomMaterialName",
                        "name" : "物料名称"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "a9deeb5f-e312-4df3-82d1-518055dcb236",
                        "id" : "a9deeb5f-e312-4df3-82d1-518055dcb236",
                        "path" : "MomMaterialId.MomMaterialId_MomMark",
                        "code" : "MomMark",
                        "label" : "momMaterialId_MomMark",
                        "name" : "牌号"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "cd59270c-b5a4-4a72-a79a-9e1f9ffda38e",
                        "id" : "cd59270c-b5a4-4a72-a79a-9e1f9ffda38e",
                        "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications",
                        "label" : "momMaterialId_MomSpecifications",
                        "name" : "规格"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                        "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                        "type" : {
                          "$type" : "EnumType",
                          "displayName" : "枚举",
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
                            "length" : 36,
                            "name" : "String"
                          },
                          "name" : "Enum"
                        },
                        "originalId" : "e51d9ff9-0f77-4cd5-bc9a-a178d3fa45e7",
                        "id" : "e51d9ff9-0f77-4cd5-bc9a-a178d3fa45e7",
                        "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                        "code" : "MomIsSpecialUse",
                        "label" : "momMaterialId_MomIsSpecialUse",
                        "name" : "是否专用"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                        "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "originalId" : "5fc14fd2-eb56-47c1-9ac6-fbb2814cd39d",
                        "id" : "5fc14fd2-eb56-47c1-9ac6-fbb2814cd39d",
                        "path" : "MomMaterialId.MomMaterialId_MomUnit",
                        "code" : "MomUnit",
                        "label" : "momMaterialId_MomUnit",
                        "name" : "单位"
                      } ],
                      "displayName" : "基础数据维护",
                      "name" : "DGMOMGLLJJCKGLJCSJWH183d"
                    },
                    "originalId" : "4ba9dfbd-4529-4c0b-96f8-cfa338891f20",
                    "id" : "4ba9dfbd-4529-4c0b-96f8-cfa338891f20",
                    "path" : "MomMaterialId",
                    "code" : "MomMaterialId",
                    "label" : "momMaterialId",
                    "name" : "物料id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momQuantity",
                    "bindingPath" : "momQuantity",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "originalId" : "77d9f688-6f1c-4042-bad5-e2302de6915b",
                    "id" : "77d9f688-6f1c-4042-bad5-e2302de6915b",
                    "path" : "MomQuantity",
                    "code" : "MomQuantity",
                    "label" : "momQuantity",
                    "name" : "出入库数量"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momGoodsAllocation",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "caeaab20-b8ee-4045-b82e-9725a014aca2",
                        "id" : "caeaab20-b8ee-4045-b82e-9725a014aca2",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "label" : "momGoodsAllocation",
                        "name" : "出入库货位"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "77f232f3-0068-4907-bbb6-86ffd1e5a37c",
                        "id" : "77f232f3-0068-4907-bbb6-86ffd1e5a37c",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "name" : "货位"
                      } ],
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXCaea"
                    },
                    "originalId" : "c41d5242-f314-43c6-9a2e-0cd1c67ccaa7",
                    "id" : "c41d5242-f314-43c6-9a2e-0cd1c67ccaa7",
                    "path" : "MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "label" : "momGoodsAllocation",
                    "name" : "出入库货位"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momWorkOrderRemarks",
                    "bindingPath" : "momWorkOrderRemarks",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 4000,
                      "name" : "String"
                    },
                    "originalId" : "22eb2b85-8328-47f9-be7d-443e6f1dcf70",
                    "id" : "22eb2b85-8328-47f9-be7d-443e6f1dcf70",
                    "path" : "MomWorkOrderRemarks",
                    "code" : "MomWorkOrderRemarks",
                    "label" : "momWorkOrderRemarks",
                    "name" : "备注"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momAvailableStock",
                    "bindingPath" : "momAvailableStock",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "originalId" : "bece2deb-acd6-42f0-ad2b-efbe26ccddfc",
                    "id" : "bece2deb-acd6-42f0-ad2b-efbe26ccddfc",
                    "path" : "MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "label" : "momAvailableStock",
                    "name" : "可用库存"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momReservoirArea",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momReservoirArea",
                        "bindingPath" : "momReservoirArea.momReservoirArea",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "55967889-8d5c-47ea-ac55-5b0904cf0ad3",
                        "id" : "55967889-8d5c-47ea-ac55-5b0904cf0ad3",
                        "path" : "MomReservoirArea.MomReservoirArea",
                        "code" : "MomReservoirArea",
                        "label" : "momReservoirArea",
                        "name" : "出入库货区"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "e9b19696-04e5-4e3f-9e06-b0c0015f1f8a",
                        "id" : "e9b19696-04e5-4e3f-9e06-b0c0015f1f8a",
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "name" : "库区名称"
                      } ],
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX5596"
                    },
                    "originalId" : "18dc9d60-d482-4214-a991-9ee3caf6f824",
                    "id" : "18dc9d60-d482-4214-a991-9ee3caf6f824",
                    "path" : "MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "name" : "出入库货区"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "05ea7cba-876d-40ea-ab5b-8884bdb75262",
                    "id" : "05ea7cba-876d-40ea-ab5b-8884bdb75262",
                    "path" : "MomBy1",
                    "code" : "MomBy1",
                    "label" : "momBy1",
                    "name" : "备用字段1"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "9419e947-ba8c-414e-b79f-cb8b009732d3",
                    "id" : "9419e947-ba8c-414e-b79f-cb8b009732d3",
                    "path" : "MomBy2",
                    "code" : "MomBy2",
                    "label" : "momBy2",
                    "name" : "备用字段2"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "350dd2cd-ec81-48b8-91a9-62eff673ae41",
                    "id" : "350dd2cd-ec81-48b8-91a9-62eff673ae41",
                    "path" : "MomBy3",
                    "code" : "MomBy3",
                    "label" : "momBy3",
                    "name" : "备用字段3"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "8ae5506b-55b1-404b-8187-319fab9fd557",
                    "id" : "8ae5506b-55b1-404b-8187-319fab9fd557",
                    "path" : "MomBy4",
                    "code" : "MomBy4",
                    "label" : "momBy4",
                    "name" : "备用字段4"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "91f7ae22-2301-4bc6-9d7b-96210e540f3e",
                    "id" : "91f7ae22-2301-4bc6-9d7b-96210e540f3e",
                    "path" : "MomBy5",
                    "code" : "MomBy5",
                    "label" : "momBy5",
                    "name" : "备用字段5"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "cf4e6b98-ba70-4d71-941e-0cb4bbe81dba",
                    "id" : "cf4e6b98-ba70-4d71-941e-0cb4bbe81dba",
                    "path" : "MomBy6",
                    "code" : "MomBy6",
                    "label" : "momBy6",
                    "name" : "备用字段6"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "66c03fe5-160f-4540-b6d6-16d24b98c4c0",
                    "id" : "66c03fe5-160f-4540-b6d6-16d24b98c4c0",
                    "path" : "MomBy7",
                    "code" : "MomBy7",
                    "label" : "momBy7",
                    "name" : "备用字段7"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "e5ea65aa-64ff-48ec-9a77-4bf3a51db137",
                    "id" : "e5ea65aa-64ff-48ec-9a77-4bf3a51db137",
                    "path" : "MomBy8",
                    "code" : "MomBy8",
                    "label" : "momBy8",
                    "name" : "备用字段8"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "c80aca03-6bc8-4097-83a1-a2748a196484",
                    "id" : "c80aca03-6bc8-4097-83a1-a2748a196484",
                    "path" : "MomBy9",
                    "code" : "MomBy9",
                    "label" : "momBy9",
                    "name" : "备用字段9"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "a33fc716-041e-4dc5-9d89-d44790fe7df1",
                    "id" : "a33fc716-041e-4dc5-9d89-d44790fe7df1",
                    "path" : "MomBy10",
                    "code" : "MomBy10",
                    "label" : "momBy10",
                    "name" : "备用字段10"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo18ca",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "id" : "18ca9ce7-cbd0-415b-b9b5-2dd85c02e3d8",
                        "path" : "MomCreateEdit.CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "name" : "创建人"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "id" : "18ca9ce7-1961-459e-8e08-c613ea144d1c",
                        "path" : "MomCreateEdit.CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "id" : "18ca9ce7-db7d-4441-a911-2d11ca7e8a44",
                        "path" : "MomCreateEdit.LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "name" : "最后修改人"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "id" : "18ca9ce7-495b-4f29-a8fa-30644dd72fe6",
                        "path" : "MomCreateEdit.LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "name" : "最后修改时间"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "创建人ID",
                        "id" : "18ca9ce7-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById",
                        "label" : "createdById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                        "code" : "CreatedById"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "最后修改人ID",
                        "id" : "18ca9ce7-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "label" : "lastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                        "code" : "LastChangedById"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "originalId" : "18ca9ce7-9468-4581-9185-ce4ab8d713be",
                    "id" : "18ca9ce7-9468-4581-9185-ce4ab8d713be",
                    "path" : "MomCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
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
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "originalId" : "32fba42b-4505-4771-b075-a11feaffa2b4",
                    "id" : "32fba42b-4505-4771-b075-a11feaffa2b4",
                    "path" : "MomlsAbandon",
                    "code" : "MomlsAbandon",
                    "label" : "momlsAbandon",
                    "name" : "是否弃用(0:否，1: 是)"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "有效",
                        "value" : "0"
                      }, {
                        "name" : "无效",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "originalId" : "ded1fd39-2a51-4d88-8040-c43959f2ca93",
                    "id" : "ded1fd39-2a51-4d88-8040-c43959f2ca93",
                    "path" : "MomDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "workshopld",
                    "bindingPath" : "workshopld",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "d97a8770-4c4f-4e4a-83fe-54759fc7d07c",
                    "id" : "d97a8770-4c4f-4e4a-83fe-54759fc7d07c",
                    "path" : "Workshopld",
                    "code" : "Workshopld",
                    "label" : "workshopld",
                    "name" : "数据所属车间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momRedRush",
                    "bindingPath" : "momRedRush",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "未红冲",
                        "value" : "0"
                      }, {
                        "name" : "被红冲",
                        "value" : "1"
                      }, {
                        "name" : "已红冲",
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
                    "originalId" : "c02d2b25-4999-47de-9f5a-ed051ef2abb2",
                    "id" : "c02d2b25-4999-47de-9f5a-ed051ef2abb2",
                    "path" : "MomRedRush",
                    "code" : "MomRedRush",
                    "label" : "momRedRush",
                    "name" : "是否红冲"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momBorrowedAndReturned",
                    "bindingPath" : "momBorrowedAndReturned",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "originalId" : "48dc4d66-f385-43d8-ba5a-5bb0388c7f98",
                    "id" : "48dc4d66-f385-43d8-ba5a-5bb0388c7f98",
                    "path" : "MomBorrowedAndReturned",
                    "code" : "MomBorrowedAndReturned",
                    "label" : "momBorrowedAndReturned",
                    "name" : "借出已还回"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momBorrowedButNotReturned",
                    "bindingPath" : "momBorrowedButNotReturned",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "originalId" : "261aacd8-8180-49bd-bd0b-8e52b0fac2bb",
                    "id" : "261aacd8-8180-49bd-bd0b-8e52b0fac2bb",
                    "path" : "MomBorrowedButNotReturned",
                    "code" : "MomBorrowedButNotReturned",
                    "label" : "momBorrowedButNotReturned",
                    "name" : "借出未还回"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momGoodsAllocationName",
                    "bindingPath" : "momGoodsAllocationName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "eaa7fdc9-bc9a-4530-9e49-c6fc42596651",
                    "id" : "eaa7fdc9-bc9a-4530-9e49-c6fc42596651",
                    "path" : "MomGoodsAllocationName",
                    "code" : "MomGoodsAllocationName",
                    "label" : "momGoodsAllocationName",
                    "name" : "出入库货位名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momReservoirAreaName",
                    "bindingPath" : "momReservoirAreaName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "44998292-00b7-479d-9efe-7b05c01e8700",
                    "id" : "44998292-00b7-479d-9efe-7b05c01e8700",
                    "path" : "MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirAreaName",
                    "name" : "出入库库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingField" : "momInOrOutBoundTime",
                    "bindingPath" : "momInOrOutBoundTime",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "originalId" : "b1656d4b-55cd-4242-884d-f6f8b09afd30",
                    "id" : "b1656d4b-55cd-4242-884d-f6f8b09afd30",
                    "path" : "MomInOrOutBoundTime",
                    "code" : "MomInOrOutBoundTime",
                    "label" : "momInOrOutBoundTime",
                    "name" : "出入库时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momInspectionCode",
                    "bindingPath" : "momInspectionCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "a3fa103a-b48c-4317-bad8-c3f19696e721",
                    "id" : "a3fa103a-b48c-4317-bad8-c3f19696e721",
                    "path" : "MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "label" : "momInspectionCode",
                    "name" : "检验编码"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momLendTime",
                    "bindingPath" : "momLendTime",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "originalId" : "749b27f9-80bd-4612-87f9-4c788f038266",
                    "id" : "749b27f9-80bd-4612-87f9-4c788f038266",
                    "path" : "MomLendTime",
                    "code" : "MomLendTime",
                    "label" : "momLendTime",
                    "name" : "借出时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingField" : "momPeriodValidity",
                    "bindingPath" : "momPeriodValidity",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "originalId" : "335754bd-e77f-443b-8a25-1314c7adfb5d",
                    "id" : "335754bd-e77f-443b-8a25-1314c7adfb5d",
                    "path" : "MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "label" : "momPeriodValidity",
                    "name" : "有效期"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momDeductionsQty",
                    "bindingPath" : "momDeductionsQty",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "originalId" : "36e7c319-4920-4479-bf6c-907fea9eb1b7",
                    "id" : "36e7c319-4920-4479-bf6c-907fea9eb1b7",
                    "path" : "MomDeductionsQty",
                    "code" : "MomDeductionsQty",
                    "label" : "momDeductionsQty",
                    "name" : "扣减数量"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momWarehousingType",
                    "bindingPath" : "momWarehousingType",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "手动新增",
                        "value" : "0"
                      }, {
                        "name" : "同步新增",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "originalId" : "7efad758-d1b6-40a3-893c-ff2c33d7731a",
                    "id" : "7efad758-d1b6-40a3-893c-ff2c33d7731a",
                    "path" : "MomWarehousingType",
                    "code" : "MomWarehousingType",
                    "label" : "momWarehousingType",
                    "name" : "入库类型"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momWeldedParts",
                    "bindingPath" : "momWeldedParts",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "originalId" : "ca6b74a4-bf44-40c1-88dc-e3bb2af6a397",
                    "id" : "ca6b74a4-bf44-40c1-88dc-e3bb2af6a397",
                    "path" : "MomWeldedParts",
                    "code" : "MomWeldedParts",
                    "label" : "momWeldedParts",
                    "name" : "焊接部位"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momTranshipmentHW",
                    "bindingPath" : "momTranshipmentHW",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momTranshipmentHW",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momTranshipmentHW",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "ff672858-88d2-4dc6-95ae-d69ab6f2f55b",
                        "id" : "ff672858-88d2-4dc6-95ae-d69ab6f2f55b",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW",
                        "code" : "MomTranshipmentHW",
                        "label" : "momTranshipmentHW",
                        "name" : "转运货位"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momTranshipmentHW_MomTranshipmentHW_ID",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW_ID",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "e8850ce3-53b5-4022-8363-0603ff2e4c08",
                        "id" : "e8850ce3-53b5-4022-8363-0603ff2e4c08",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_ID",
                        "code" : "ID",
                        "label" : "momTranshipmentHW_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW_MomGoodsAllocation",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "3fd0b0c3-a0b6-467d-869b-f2071c2e1c29",
                        "id" : "3fd0b0c3-a0b6-467d-869b-f2071c2e1c29",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "label" : "momTranshipmentHW_MomGoodsAllocation",
                        "name" : "货位"
                      } ],
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXFF67"
                    },
                    "originalId" : "466e0cb6-4c95-4685-becd-6d4d523860d6",
                    "id" : "466e0cb6-4c95-4685-becd-6d4d523860d6",
                    "path" : "MomTranshipmentHW",
                    "code" : "MomTranshipmentHW",
                    "label" : "momTranshipmentHW",
                    "name" : "转运货位"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momTranshipmentKQ",
                    "bindingPath" : "momTranshipmentKQ",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momTranshipmentKQ",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momTranshipmentKQ",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "2f0c1f0c-b7cb-4eea-99a2-2e49968cb19d",
                        "id" : "2f0c1f0c-b7cb-4eea-99a2-2e49968cb19d",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ",
                        "code" : "MomTranshipmentKQ",
                        "label" : "momTranshipmentKQ",
                        "name" : "转运库区"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momTranshipmentKQ_MomTranshipmentKQ_ID",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ_ID",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "8bb92aca-551a-4d3d-a08d-033e17b28853",
                        "id" : "8bb92aca-551a-4d3d-a08d-033e17b28853",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_ID",
                        "code" : "ID",
                        "label" : "momTranshipmentKQ_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ_MomReservoirAreaName",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "originalId" : "44beb43c-f4ea-41a7-9019-0d5cd81eef4b",
                        "id" : "44beb43c-f4ea-41a7-9019-0d5cd81eef4b",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "label" : "momTranshipmentKQ_MomReservoirAreaName",
                        "name" : "库区名称"
                      } ],
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX2f0c"
                    },
                    "originalId" : "ea962814-e00f-4008-8eb9-b28c1e7a33cd",
                    "id" : "ea962814-e00f-4008-8eb9-b28c1e7a33cd",
                    "path" : "MomTranshipmentKQ",
                    "code" : "MomTranshipmentKQ",
                    "label" : "momTranshipmentKQ",
                    "name" : "转运库区"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momJobNumber",
                    "bindingPath" : "momJobNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "a4ae188b-964a-438c-b814-4a0a1451a984",
                    "id" : "a4ae188b-964a-438c-b814-4a0a1451a984",
                    "path" : "MomJobNumber",
                    "code" : "MomJobNumber",
                    "label" : "momJobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momComponentDrawing",
                    "bindingPath" : "momComponentDrawing",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "4a4c2665-cced-4644-bd03-76443692ec7e",
                    "id" : "4a4c2665-cced-4644-bd03-76443692ec7e",
                    "path" : "MomComponentDrawing",
                    "code" : "MomComponentDrawing",
                    "label" : "momComponentDrawing",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momIsSpecialUse",
                    "bindingPath" : "momIsSpecialUse",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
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
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "originalId" : "5b223a25-8201-42b5-be57-eef974c80f7b",
                    "id" : "5b223a25-8201-42b5-be57-eef974c80f7b",
                    "path" : "MomIsSpecialUse",
                    "code" : "MomIsSpecialUse",
                    "label" : "momIsSpecialUse",
                    "name" : "是否专用"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momBakingCount",
                    "bindingPath" : "momBakingCount",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "originalId" : "2ee298ac-b1bf-40b6-938c-a5724132da4a",
                    "id" : "2ee298ac-b1bf-40b6-938c-a5724132da4a",
                    "path" : "MomBakingCount",
                    "code" : "MomBakingCount",
                    "label" : "momBakingCount",
                    "name" : "烘焙次数"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momOutboundId",
                    "bindingPath" : "momOutboundId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "bd6b8811-389e-4fa2-9adc-d9923e3ace8a",
                    "id" : "bd6b8811-389e-4fa2-9adc-d9923e3ace8a",
                    "path" : "MomOutboundId",
                    "code" : "MomOutboundId",
                    "label" : "momOutboundId",
                    "name" : "出库明细id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "bindingField" : "momInitialQty",
                    "bindingPath" : "momInitialQty",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "originalId" : "992f9540-c348-4b1a-8ec1-040d4b376c3c",
                    "id" : "992f9540-c348-4b1a-8ec1-040d4b376c3c",
                    "path" : "MomInitialQty",
                    "code" : "MomInitialQty",
                    "label" : "momInitialQty",
                    "name" : "原始出库数量"
                  } ],
                  "displayName" : "申领出入库明细",
                  "name" : "LJSLCRKMX"
                },
                "id" : "1566ba44-cf27-4044-af65-07beca4bf136",
                "code" : "LJSLCRKMX",
                "label" : "ljslcrkmxs",
                "name" : "申领出入库明细"
              } ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "id",
                "bindingPath" : "id",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "16645984-6d8a-4ad4-a4e9-714ac3e25392",
                "id" : "16645984-6d8a-4ad4-a4e9-714ac3e25392",
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingField" : "version",
                "bindingPath" : "version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "originalId" : "f2126c97-b3a2-4585-ac45-4e5cd813674c",
                "id" : "f2126c97-b3a2-4585-ac45-4e5cd813674c",
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "576412d1-7fbe-4956-952c-a53b7ce1c1c3",
                "id" : "576412d1-7fbe-4956-952c-a53b7ce1c1c3",
                "path" : "MomNumber",
                "code" : "MomNumber",
                "label" : "momNumber",
                "name" : "单据编号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "originalId" : "0a6e844b-8c37-42f0-892a-bee905837706",
                "id" : "0a6e844b-8c37-42f0-892a-bee905837706",
                "path" : "MomDocumentTime",
                "code" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "name" : "单据时间"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momWarehouse",
                "bindingPath" : "momWarehouse",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momWarehouse",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momWarehouse",
                    "bindingPath" : "momWarehouse.momWarehouse",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "4436edb0-d0ff-41f6-ad68-d0905bd03e76",
                    "id" : "4436edb0-d0ff-41f6-ad68-d0905bd03e76",
                    "path" : "MomWarehouse.MomWarehouse",
                    "code" : "MomWarehouse",
                    "label" : "momWarehouse",
                    "name" : "出入库仓库"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momWarehouse_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouse.momWarehouse_MomWarehouseName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "originalId" : "38a5a28d-fba5-4337-aa73-9ae505c524a3",
                    "id" : "38a5a28d-fba5-4337-aa73-9ae505c524a3",
                    "path" : "MomWarehouse.MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momWarehouse_MomWarehouseName",
                    "name" : "仓库名称"
                  } ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX4436"
                },
                "originalId" : "afe9dcf7-fd4b-48f3-b4b1-e5b9a9bd5213",
                "id" : "afe9dcf7-fd4b-48f3-b4b1-e5b9a9bd5213",
                "path" : "MomWarehouse",
                "code" : "MomWarehouse",
                "label" : "momWarehouse",
                "name" : "出入库仓库"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "bindingField" : "momDocumentStatus",
                "bindingPath" : "momDocumentStatus",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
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
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 255,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "originalId" : "a3796776-1ef4-45a8-aed9-b9543bcbb576",
                "id" : "a3796776-1ef4-45a8-aed9-b9543bcbb576",
                "path" : "MomDocumentStatus",
                "code" : "MomDocumentStatus",
                "label" : "momDocumentStatus",
                "name" : "单据状态"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "75081be9-2670-4cae-b10c-5befa7da2bc0",
                "id" : "75081be9-2670-4cae-b10c-5befa7da2bc0",
                "path" : "MomHandledBy",
                "code" : "MomHandledBy",
                "label" : "momHandledBy",
                "name" : "经手人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "994d40e3-a077-492b-954b-9716a0bcaa38",
                "id" : "994d40e3-a077-492b-954b-9716a0bcaa38",
                "path" : "MomJobNumber",
                "code" : "MomJobNumber",
                "label" : "momJobNumber",
                "name" : "工号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "3b98953c-7616-4b93-892f-a469c9ebb50f",
                "id" : "3b98953c-7616-4b93-892f-a469c9ebb50f",
                "path" : "MomApplicant",
                "code" : "MomApplicant",
                "label" : "momApplicant",
                "name" : "申请人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momAssignmentGroup",
                "bindingPath" : "momAssignmentGroup",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "e759e862-57b3-4b36-9ddd-e074d61d362a",
                "id" : "e759e862-57b3-4b36-9ddd-e074d61d362a",
                "path" : "MomAssignmentGroup",
                "code" : "MomAssignmentGroup",
                "label" : "momAssignmentGroup",
                "name" : "所属作业组"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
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
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "originalId" : "032e4038-3f52-4f20-abd8-7f14f2ee7e02",
                "id" : "032e4038-3f52-4f20-abd8-7f14f2ee7e02",
                "path" : "MomDocumentType",
                "code" : "MomDocumentType",
                "label" : "momDocumentType",
                "name" : "单据类型"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momComponentDrawing",
                "bindingPath" : "momComponentDrawing",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "ba54f4ec-26c8-43f7-b8e0-4b8ab8bc8366",
                "id" : "ba54f4ec-26c8-43f7-b8e0-4b8ab8bc8366",
                "path" : "MomComponentDrawing",
                "code" : "MomComponentDrawing",
                "label" : "momComponentDrawing",
                "name" : "部件图号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momProcessName",
                "bindingPath" : "momProcessName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "3a6c4ac7-30b9-4104-bd07-11451f84e7f0",
                "id" : "3a6c4ac7-30b9-4104-bd07-11451f84e7f0",
                "path" : "MomProcessName",
                "code" : "MomProcessName",
                "label" : "momProcessName",
                "name" : "工序名称"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "68071e20-1f42-48a1-b926-e4b9e72af71f",
                "id" : "68071e20-1f42-48a1-b926-e4b9e72af71f",
                "path" : "MomBy1",
                "code" : "MomBy1",
                "label" : "momBy1",
                "name" : "备用字段1"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "11d91f84-6310-4a4c-a416-4c352d93b568",
                "id" : "11d91f84-6310-4a4c-a416-4c352d93b568",
                "path" : "MomBy2",
                "code" : "MomBy2",
                "label" : "momBy2",
                "name" : "备用字段2"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "97304057-9bfc-48d8-88ba-c6a36d69e0e6",
                "id" : "97304057-9bfc-48d8-88ba-c6a36d69e0e6",
                "path" : "MomBy3",
                "code" : "MomBy3",
                "label" : "momBy3",
                "name" : "备用字段3"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "32289cf2-4ece-4a69-8d26-6ef914a6dc83",
                "id" : "32289cf2-4ece-4a69-8d26-6ef914a6dc83",
                "path" : "MomBy4",
                "code" : "MomBy4",
                "label" : "momBy4",
                "name" : "备用字段4"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "20197a38-69c9-4136-be05-333f84b4bdd8",
                "id" : "20197a38-69c9-4136-be05-333f84b4bdd8",
                "path" : "MomBy5",
                "code" : "MomBy5",
                "label" : "momBy5",
                "name" : "备用字段5"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "1bb52083-9ac3-45e8-8831-99bb7b40b4f1",
                "id" : "1bb52083-9ac3-45e8-8831-99bb7b40b4f1",
                "path" : "MomBy6",
                "code" : "MomBy6",
                "label" : "momBy6",
                "name" : "备用字段6"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "f7bebcce-bace-4c9c-8e6b-5fd29627c4b4",
                "id" : "f7bebcce-bace-4c9c-8e6b-5fd29627c4b4",
                "path" : "MomBy7",
                "code" : "MomBy7",
                "label" : "momBy7",
                "name" : "备用字段7"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "8259c137-6fee-4100-83c4-f738e2e782ae",
                "id" : "8259c137-6fee-4100-83c4-f738e2e782ae",
                "path" : "MomBy8",
                "code" : "MomBy8",
                "label" : "momBy8",
                "name" : "备用字段8"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "2d85a1d7-edf1-4c80-a818-5b2a27f87753",
                "id" : "2d85a1d7-edf1-4c80-a818-5b2a27f87753",
                "path" : "MomBy9",
                "code" : "MomBy9",
                "label" : "momBy9",
                "name" : "备用字段9"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "2aa24d55-a105-4e82-bb03-a38fffbba33f",
                "id" : "2aa24d55-a105-4e82-bb03-a38fffbba33f",
                "path" : "MomBy10",
                "code" : "MomBy10",
                "label" : "momBy10",
                "name" : "备用字段10"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo36b1",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "id" : "36b1e914-cbd0-415b-b9b5-2dd85c02e3d8",
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "id" : "36b1e914-1961-459e-8e08-c613ea144d1c",
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "id" : "36b1e914-db7d-4441-a911-2d11ca7e8a44",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "id" : "36b1e914-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "name" : "最后修改时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人ID",
                    "id" : "36b1e914-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "label" : "createdById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "code" : "CreatedById"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人ID",
                    "id" : "36b1e914-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "label" : "lastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "code" : "LastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "originalId" : "36b1e914-0cd9-4252-9287-123590290000",
                "id" : "36b1e914-0cd9-4252-9287-123590290000",
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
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
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "originalId" : "e2f87f15-12e2-4e3f-a1d0-a7bc91ab781c",
                "id" : "e2f87f15-12e2-4e3f-a1d0-a7bc91ab781c",
                "path" : "MomlsAbandon",
                "code" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "name" : "是否弃用(0:否，1: 是)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "originalId" : "89e02601-929f-4a4e-87b5-0a0edc96a579",
                "id" : "89e02601-929f-4a4e-87b5-0a0edc96a579",
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "c8ef8128-4211-40c6-abe8-ec279a783162",
                "id" : "c8ef8128-4211-40c6-abe8-ec279a783162",
                "path" : "Workshopld",
                "code" : "Workshopld",
                "label" : "workshopld",
                "name" : "数据所属车间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "originalId" : "e4b70244-5357-4534-8698-a3d8996c8ec6",
                "id" : "e4b70244-5357-4534-8698-a3d8996c8ec6",
                "path" : "MomNotes",
                "code" : "MomNotes",
                "label" : "momNotes",
                "name" : "备注"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momIssuedBy",
                "bindingPath" : "momIssuedBy",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "49a3dbb2-fe67-4078-823d-1f4aa6d9aba0",
                "id" : "49a3dbb2-fe67-4078-823d-1f4aa6d9aba0",
                "path" : "MomIssuedBy",
                "code" : "MomIssuedBy",
                "label" : "momIssuedBy",
                "name" : "发放人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momWarehouseName",
                "bindingPath" : "momWarehouseName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "2e679330-fc06-40a1-be1c-d73e5f918d5c",
                "id" : "2e679330-fc06-40a1-be1c-d73e5f918d5c",
                "path" : "MomWarehouseName",
                "code" : "MomWarehouseName",
                "label" : "momWarehouseName",
                "name" : "出入库仓库名称"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBorrowAndLendUnits",
                "bindingPath" : "momBorrowAndLendUnits",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "4cdef53d-b524-486b-8cf9-5fa385a3dec0",
                "id" : "4cdef53d-b524-486b-8cf9-5fa385a3dec0",
                "path" : "MomBorrowAndLendUnits",
                "code" : "MomBorrowAndLendUnits",
                "label" : "momBorrowAndLendUnits",
                "name" : "借出入单位id"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBorrowAndLendUnitsName",
                "bindingPath" : "momBorrowAndLendUnitsName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "38a2f9ee-90c8-402c-8618-9e3831985085",
                "id" : "38a2f9ee-90c8-402c-8618-9e3831985085",
                "path" : "MomBorrowAndLendUnitsName",
                "code" : "MomBorrowAndLendUnitsName",
                "label" : "momBorrowAndLendUnitsName",
                "name" : "借出入单位名称"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "bindingField" : "momReportLossesType",
                "bindingPath" : "momReportLossesType",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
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
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "originalId" : "f551c5ef-f13c-43e4-99ae-a915195fff3f",
                "id" : "f551c5ef-f13c-43e4-99ae-a915195fff3f",
                "path" : "MomReportLossesType",
                "code" : "MomReportLossesType",
                "label" : "momReportLossesType",
                "name" : "报损类型"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momReviewer",
                "bindingPath" : "momReviewer",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "originalId" : "9d8343f4-8572-4c6e-9e25-e6f8d51145c2",
                "id" : "9d8343f4-8572-4c6e-9e25-e6f8d51145c2",
                "path" : "MomReviewer",
                "code" : "MomReviewer",
                "label" : "momReviewer",
                "name" : "审核人"
              } ],
              "displayName" : "申领出入库信息",
              "name" : "DGMOMGLLJJCKGLSLCRK"
            },
            "id" : "4f6c1646-9297-4c99-b969-6750011ddf1e",
            "code" : "DGMOMGLLJJCKGLSLCRK",
            "label" : "dgmomglljjckglslcrks",
            "name" : "申领出入库信息"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/QTHCRKWH_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "id" : "801a624f-17b7-41ea-bd21-dce8dd0b317f",
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "QTHCRKWH_frm",
          "name" : "其他焊材入库维护_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "QTHCRKWH_state_machine",
          "name" : "其他焊材入库维护_frm",
          "uri" : "401fad05-2610-467d-b483-b58b063f129c",
          "code" : "QTHCRKWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ ],
          "stateMachine" : "QTHCRKWH_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "id" : "0f2a8075-b28f-4e4f-b61c-a34b91bd43c9",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "3273ced6-3e38-4263-ac6e-a9ccb03832b0",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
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
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "1542d79c-f522-4855-b57c-b3361c91b6e8",
            "code" : "rootviewmodelmyload11",
            "name" : "初始化默认仓库1",
            "params" : [ ],
            "handlerName" : "myload1",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "228c8cd3-805a-4afe-a667-cae20ab9f638",
            "code" : "tabToolbarItemClick",
            "name" : "按钮点击事件",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ba6598d9-8614-49f3-ae9f-4a0de7b7d412",
            "code" : "rootviewmodelcuncaogao1",
            "name" : "自定义存草稿1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}"
            }, {
              "name" : "ckName",
              "shownName" : "ckName",
              "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}"
            }, {
              "name" : "momApplicant",
              "shownName" : "momApplicant",
              "value" : "{DATA~/#{basic-form-component}/momApplicant}"
            }, {
              "name" : "bzId",
              "shownName" : "bzId",
              "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}"
            }, {
              "name" : "notes",
              "shownName" : "notes",
              "value" : "{DATA~/#{basic-form-component}/momNotes}"
            }, {
              "name" : "djsj",
              "shownName" : "djsj",
              "value" : "{DATA~/#{basic-form-component}/momDocumentTime}"
            } ],
            "handlerName" : "cuncaogao",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c08fba2a-882a-454c-b375-65643f746a84",
            "code" : "rootviewmodelcopy1",
            "name" : "复制1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "copy",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8ada644f-6094-4745-bfa8-998b8d865ea1",
            "code" : "rootviewmodeltableAdd1",
            "name" : "明细批量新增数据1",
            "params" : [ ],
            "handlerName" : "tableAdd",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "0ab9f11f-4d63-44c7-a973-abe50878077c",
            "code" : "addlisttableinfo",
            "name" : "基础数据物料信息添加",
            "type" : "Array",
            "category" : "locale"
          }, {
            "id" : "6be3fabb-e14b-4bd5-8126-3d4e7edf6306",
            "code" : "iscopy",
            "name" : "是否复制",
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
            "id" : "576412d1-7fbe-4956-952c-a53b7ce1c1c3",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0a6e844b-8c37-42f0-892a-bee905837706",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false,
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "38a5a28d-fba5-4337-aa73-9ae505c524a3",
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
                "mapFields" : "{'id':'momWarehouse.momWarehouse','momWarehouseHead.momWarehouseHead_Name':'momWarehouse.momWarehouse_MomWarehouseName'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "032e4038-3f52-4f20-abd8-7f14f2ee7e02",
            "fieldName" : "momDocumentType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "name" : "其他入库",
                  "value" : "7"
                } ]
              },
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "e4b70244-5357-4534-8698-a3d8996c8ec6",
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
            "id" : "3b98953c-7616-4b93-892f-a469c9ebb50f",
            "fieldName" : "momApplicant",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLLJJCKGLSLCRK.momApplicant",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "name",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'name':'momApplicant'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "申请人",
              "require" : true,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "b3ef104d-f591-4234-9b5e-becccf188a93",
            "code" : "momAssignmentGroupLookupPicking",
            "name" : "所属作业组帮助前事件",
            "params" : [ {
              "name" : "EmployeeId",
              "shownName" : "EmployeeId",
              "value" : "{DATA~/#{basic-form-component}/momApplicant}"
            } ],
            "handlerName" : "momAssignmentGroupLookupPicking",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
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
            "id" : "d64f6409-b7c2-4f40-adaa-b35a51d2f24f",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "510cd790-4d85-4c8a-87dc-4666e75b067c",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName",
                  "displayName" : "其他申领基础数据帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momMaterialName",
                "displayType" : "List",
                "mapFields" : "{'id':'momMaterialId.momMaterialId','momMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMark':'momMaterialId.momMaterialId_MomMark','momSpecifications':'momMaterialId.momMaterialId_MomSpecifications','momUnit':'momMaterialId.momMaterialId_MomUnit','momPeriodValidity':'momPeriodValidity','momInspectionCode':'momInspectionCode'}",
                "helpId" : "d012d763-b9dc-498e-81bd-6c4a7fa477e8"
              },
              "name" : "物料名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "a9deeb5f-e312-4df3-82d1-518055dcb236",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "cd59270c-b5a4-4a72-a79a-9e1f9ffda38e",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5fc14fd2-eb56-47c1-9ac6-fbb2814cd39d",
            "fieldName" : "momMaterialId_MomMaterialId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "77d9f688-6f1c-4042-bad5-e2302de6915b",
            "fieldName" : "momQuantity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "require" : true,
              "name" : "入库数量"
            }
          }, {
            "type" : "Form",
            "id" : "22eb2b85-8328-47f9-be7d-443e6f1dcf70",
            "fieldName" : "momWorkOrderRemarks",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a3fa103a-b48c-4317-bad8-c3f19696e721",
            "fieldName" : "momInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false,
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "335754bd-e77f-443b-8a25-1314c7adfb5d",
            "fieldName" : "momPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false,
              "require" : true,
              "editor" : {
                "format" : "yyyy-MM-dd"
              }
            }
          }, {
            "type" : "Form",
            "id" : "5b223a25-8201-42b5-be57-eef974c80f7b",
            "fieldName" : "momIsSpecialUse",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "2ee298ac-b1bf-40b6-938c-a5724132da4a",
            "fieldName" : "momBakingCount",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "a4ae188b-964a-438c-b814-4a0a1451a984",
            "fieldName" : "momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "MultiTextBox"
              },
              "name" : "工号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "4a4c2665-cced-4644-bd03-76443692ec7e",
            "fieldName" : "momComponentDrawing",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "77f232f3-0068-4907-bbb6-86ffd1e5a37c",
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
                  "uri" : "LJSLCRKMX.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "displayName" : "货位帮助其它焊材用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "helpId" : "0091e694-c131-4b3a-8e68-d33f5786516d"
              },
              "name" : "货位",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "e9b19696-04e5-4e3f-9e06-b0c0015f1f8a",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/ljslcrkmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "aa6f3a7f-bb83-4cb6-97bb-7a46a88f49f6",
            "code" : "ljslcrkmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7c0f6af9-b627-4d20-803d-7fd31af7b211",
            "code" : "ljslcrkmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1f801529-542d-49a2-b8dc-a26e763616ec",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{ljslcrkmx-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "033e5387-5973-4d28-8181-bfc2f7045750",
            "code" : "momIsSpecialUseValueChanged",
            "name" : "是否专用值变化事件",
            "params" : [ {
              "name" : "sfzy",
              "shownName" : "sfzy",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}"
            } ],
            "handlerName" : "momIsSpecialUseValueChanged",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "c5c7eaa7-be73-47a5-ac82-da0b087dad92",
            "code" : "momIsSpecialUseFieldValueChanged",
            "name" : "是否专用绑定字段值变化后事件",
            "params" : [ {
              "name" : "sfzy",
              "shownName" : "sfzy",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}"
            } ],
            "handlerName" : "momIsSpecialUseFieldValueChanged",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "1c5ce4f3-81cd-46e8-8c34-a3c96103cf95",
            "code" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking",
            "name" : "货位帮助前事件",
            "params" : [ {
              "name" : "momstoreid",
              "shownName" : "momstoreid",
              "value" : "{DATA~/#{root-component}/momWarehouse/momWarehouse}"
            }, {
              "name" : "reservoirareaid",
              "shownName" : "reservoirareaid",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momReservoirArea/momReservoirArea}"
            } ],
            "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "ljslcrkmx-component"
          }, {
            "id" : "3ba977e0-c704-42a7-b521-5f93f9509450",
            "code" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged",
            "name" : "物料名称绑定字段值变化后事件",
            "params" : [ {
              "name" : "wlname",
              "shownName" : "wlname",
              "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momMaterialId/momMaterialId_MomMaterialName}"
            } ],
            "handlerName" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged",
            "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'其他焊材入库维护'}}</h4>"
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
                    "text" : "提交",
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
                    "click" : "rootviewmodelClose1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-6b9b",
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
                "class" : "f-page-main",
                "style" : "width:100%;"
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
                            "id" : "tabToolbarItem-yb99",
                            "type" : "TabToolbarItem",
                            "title" : "按钮",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "tabToolbarItemClick",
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
              "isLikeCardContainer" : false,
              "inlineStyle" : null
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
                "id" : "momNumber_576412d1_vxkm",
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
                  "field" : "576412d1-7fbe-4956-952c-a53b7ce1c1c3",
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
                "id" : "momDocumentTime_0a6e844b_jybw",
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
                  "field" : "0a6e844b-8c37-42f0-892a-bee905837706",
                  "fullPath" : "MomDocumentTime"
                },
                "readonly" : "!viewModel.stateMachine['canEdit']",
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
                "path" : "momDocumentTime",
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
                "requireControlledByRules" : true
              }, {
                "id" : "momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28",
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
                  "field" : "38a5a28d-fba5-4337-aa73-9ae505c524a3",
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
                "mapFields" : "{'id':'momWarehouse.momWarehouse','momWarehouseHead.momWarehouseHead_Name':'momWarehouse.momWarehouse_MomWarehouseName'}",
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
                "id" : "momApplicant_3b98953c_3u1r",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "申请人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momApplicant",
                  "field" : "3b98953c-7616-4b93-892f-a469c9ebb50f",
                  "fullPath" : "MomApplicant"
                },
                "readonly" : "!viewModel.stateMachine['canEdit']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLLJJCKGLSLCRK.momApplicant",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "name",
                "valueField" : "name",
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
                "mapFields" : "{'name':'momApplicant'}",
                "lookupStyle" : "combolist",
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
                "path" : "momApplicant",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentType_032e4038_rx05",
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
                  "field" : "032e4038-3f52-4f20-abd8-7f14f2ee7e02",
                  "fullPath" : "MomDocumentType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['canEdit']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "其他入库",
                  "value" : "7"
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
                "id" : "momNotes_e4b70244_t22c",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "e4b70244-5357-4534-8698-a3d8996c8ec6",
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
                "uniqueColClassInMD" : null,
                "uniqueColClassInLG" : null,
                "uniqueColClassInEL" : null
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "510cd790-4d85-4c8a-87dc-4666e75b067c",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60",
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
                    "field" : "510cd790-4d85-4c8a-87dc-4666e75b067c",
                    "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName",
                    "displayName" : "其他申领基础数据帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialName",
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
                  "mapFields" : "{'id':'momMaterialId.momMaterialId','momMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMark':'momMaterialId.momMaterialId_MomMark','momSpecifications':'momMaterialId.momMaterialId_MomSpecifications','momUnit':'momMaterialId.momMaterialId_MomUnit','momPeriodValidity':'momPeriodValidity','momInspectionCode':'momInspectionCode'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged",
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
                    "config" : [ {
                      "linkedFieldsMapping" : {
                        "sourceField" : "MomMaterialId.MomMaterialId",
                        "sourceObjCode" : "LJSLCRKMX",
                        "targetField" : "ID",
                        "targetObjCode" : "DGMOMGLLJJCKGLJCSJWH"
                      },
                      "linkedType" : "Normal",
                      "sourceFieldInChild" : true,
                      "enableFilterWhenConditionEmpty" : true,
                      "targetFieldName" : "主键",
                      "sourceFieldName" : "物料id"
                    } ]
                  },
                  "path" : "momMaterialId.momMaterialId_MomMaterialName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "d012d763-b9dc-498e-81bd-6c4a7fa477e8",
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
                  },
                  "styler" : null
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "d64f6409-b7c2-4f40-adaa-b35a51d2f24f",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_5op8",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "field" : "d64f6409-b7c2-4f40-adaa-b35a51d2f24f"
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
                "headerStyler" : null,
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
                "id" : "momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "a9deeb5f-e312-4df3-82d1-518055dcb236",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMark_a9deeb5f_s5fs",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMark",
                    "field" : "a9deeb5f-e312-4df3-82d1-518055dcb236"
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
                "id" : "momInspectionCode_a3fa103a_i4la",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "a3fa103a-b48c-4317-bad8-c3f19696e721",
                  "fullPath" : "MomInspectionCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionCode_a3fa103a_b49w",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionCode",
                    "field" : "a3fa103a-b48c-4317-bad8-c3f19696e721"
                  },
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
                "id" : "momPeriodValidity_335754bd_ensv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "335754bd-e77f-443b-8a25-1314c7adfb5d",
                  "fullPath" : "MomPeriodValidity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPeriodValidity_335754bd_l97m",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPeriodValidity",
                    "field" : "335754bd-e77f-443b-8a25-1314c7adfb5d"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "validation" : null,
                  "value" : null,
                  "editable" : true,
                  "dateRange" : false,
                  "showTime" : true,
                  "showType" : 1,
                  "dateFormat" : "yyyy-MM-dd",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd"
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momBakingCount_2ee298ac_qhrp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "2ee298ac-b1bf-40b6-938c-a5724132da4a",
                  "fullPath" : "MomBakingCount"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : "(rowData) => { \r\n\r\n    if (rowData['momMaterialId']['momMaterialId_MomMaterialName'] == '焊丝') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}",
                "dataField" : "momBakingCount",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBakingCount_2ee298ac_0gih",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "烘焙次数",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBakingCount",
                    "field" : "2ee298ac-b1bf-40b6-938c-a5724132da4a",
                    "fullPath" : "MomBakingCount"
                  },
                  "require" : true,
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momBakingCount",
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
                  "precision" : 0,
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
                "id" : "momQuantity_77d9f688_rmcq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库数量",
                "captionTemplate" : null,
                "dataField" : "momQuantity",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momQuantity",
                  "field" : "77d9f688-6f1c-4042-bad5-e2302de6915b",
                  "fullPath" : "MomQuantity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momQuantity_77d9f688_3d4w",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "入库数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momQuantity",
                    "field" : "77d9f688-6f1c-4042-bad5-e2302de6915b"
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
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "77f232f3-0068-4907-bbb6-86ffd1e5a37c",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : false,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "77f232f3-0068-4907-bbb6-86ffd1e5a37c",
                    "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "LJSLCRKMX.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "displayName" : "货位帮助其它焊材用",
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
                  "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking",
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
                  "path" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "0091e694-c131-4b3a-8e68-d33f5786516d",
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
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "cd59270c-b5a4-4a72-a79a-9e1f9ffda38e",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomSpecifications_cd59270c_pqu2",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "field" : "cd59270c-b5a4-4a72-a79a-9e1f9ffda38e"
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
                "id" : "momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomUnit",
                  "field" : "5fc14fd2-eb56-47c1-9ac6-fbb2814cd39d",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomUnit"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomUnit_5fc14fd2_7r73",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomUnit",
                    "field" : "5fc14fd2-eb56-47c1-9ac6-fbb2814cd39d"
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "e9b19696-04e5-4e3f-9e06-b0c0015f1f8a",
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
                  "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_5q4t",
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
                    "field" : "e9b19696-04e5-4e3f-9e06-b0c0015f1f8a",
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
                "id" : "momIsSpecialUse_5b223a25_xcox",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否专用",
                "captionTemplate" : null,
                "dataField" : "momIsSpecialUse",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIsSpecialUse",
                  "field" : "5b223a25-8201-42b5-be57-eef974c80f7b",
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
                  "id" : "momIsSpecialUse_5b223a25_smqg",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "是否专用",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momIsSpecialUse",
                    "field" : "5b223a25-8201-42b5-be57-eef974c80f7b"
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
                "colTemplate" : "<span *ngIf=\"ctx.rowData.momIsSpecialUse === '0'\">\r\n   <span class=\"badge-round-danger mr-2\"></span>{{'GridField/momIsSpecialUse_5b223a25_xcox/enumData/0'|lang:lang:'否'}}\r\n</span>\r\n<span *ngIf=\"ctx.rowData.momIsSpecialUse === '1'\">\r\n   <span class=\"badge-round-success mr-2\"></span>{{'GridField/momIsSpecialUse_5b223a25_xcox/enumData/1'|lang:lang:'是'}}\r\n</span>",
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
                "iconConfigForEnumData" : {
                  "type" : "process",
                  "iconEnumMapping" : {
                    "dangerRound" : "0",
                    "infoRound" : null,
                    "successRound" : "1"
                  }
                },
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momJobNumber_a4ae188b_xni0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJobNumber",
                  "field" : "a4ae188b-964a-438c-b814-4a0a1451a984",
                  "fullPath" : "MomJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 400
                },
                "readonly" : {
                  "type" : "Expression",
                  "expressionId" : "a4ae188b-964a-438c-b814-4a0a1451a984_readonly"
                },
                "dataField" : "momJobNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momJobNumber_a4ae188b_p8yp",
                  "type" : "MultiTextBox",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momJobNumber",
                    "field" : "a4ae188b-964a-438c-b814-4a0a1451a984",
                    "fullPath" : "MomJobNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "maxLength" : 255,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "editType" : "dialog",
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
                  "path" : "momJobNumber",
                  "requireControlledByRules" : true,
                  "isRTControl" : false,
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
                "localizationType" : "Date",
                "colTemplate" : null,
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momComponentDrawing_4a4c2665_njur",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momComponentDrawing",
                  "field" : "4a4c2665-cced-4644-bd03-76443692ec7e",
                  "fullPath" : "MomComponentDrawing"
                },
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "readonly" : false,
                "dataField" : "momComponentDrawing",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momComponentDrawing_4a4c2665_9yoo",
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
                    "field" : "4a4c2665-cced-4644-bd03-76443692ec7e",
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
                "id" : "momWorkOrderRemarks_22eb2b85_11wa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momWorkOrderRemarks",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkOrderRemarks",
                  "field" : "22eb2b85-8328-47f9-be7d-443e6f1dcf70",
                  "fullPath" : "MomWorkOrderRemarks"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWorkOrderRemarks_22eb2b85_3lfy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWorkOrderRemarks",
                    "field" : "22eb2b85-8328-47f9-be7d-443e6f1dcf70"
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
                "class" : "f-component-grid f-utils-fill",
                "style" : null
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
            "host" : "aa6f3a7f-bb83-4cb6-97bb-7a46a88f49f6",
            "handler" : "AddItem"
          }, {
            "host" : "7c0f6af9-b627-4d20-803d-7fd31af7b211",
            "handler" : "RemoveItem"
          }, {
            "host" : "1f801529-542d-49a2-b8dc-a26e763616ec",
            "handler" : "batchDelete"
          }, {
            "host" : "0f2a8075-b28f-4e4f-b61c-a34b91bd43c9",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "name" : "QTHCRKWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "3273ced6-3e38-4263-ac6e-a9ccb03832b0",
            "handler" : "mysave"
          }, {
            "host" : "1542d79c-f522-4855-b57c-b3361c91b6e8",
            "handler" : "myload1"
          }, {
            "host" : "228c8cd3-805a-4afe-a667-cae20ab9f638",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "ba6598d9-8614-49f3-ae9f-4a0de7b7d412",
            "handler" : "cuncaogao"
          }, {
            "host" : "c08fba2a-882a-454c-b375-65643f746a84",
            "handler" : "copy"
          }, {
            "host" : "8ada644f-6094-4745-bfa8-998b8d865ea1",
            "handler" : "tableAdd"
          }, {
            "host" : "033e5387-5973-4d28-8181-bfc2f7045750",
            "handler" : "momIsSpecialUseValueChanged"
          }, {
            "host" : "c5c7eaa7-be73-47a5-ac82-da0b087dad92",
            "handler" : "momIsSpecialUseFieldValueChanged"
          }, {
            "host" : "b3ef104d-f591-4234-9b5e-becccf188a93",
            "handler" : "momAssignmentGroupLookupPicking"
          }, {
            "host" : "1c5ce4f3-81cd-46e8-8c34-a3c96103cf95",
            "handler" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking"
          }, {
            "host" : "3ba977e0-c704-42a7-b521-5f93f9509450",
            "handler" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged"
          } ],
          "code" : "QTHCRKWH_frm_Controller",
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
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-6b9b",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "rootviewmodeltableAdd1",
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
          "fieldId" : "a4ae188b-964a-438c-b814-4a0a1451a984",
          "expression" : [ {
            "id" : "a4ae188b-964a-438c-b814-4a0a1451a984_readonly",
            "type" : "readonly",
            "value" : "{\"expr\":\"if(DGMOMGLLJJCKGLSLCRK.ljslcrkmxs['momIsSpecialUse']==0){return true}else{return false}\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "4a4c2665-cced-4644-bd03-76443692ec7e",
          "expression" : [ ]
        }, {
          "fieldId" : "5b223a25-8201-42b5-be57-eef974c80f7b",
          "expression" : [ ]
        }, {
          "fieldId" : "0a6e844b-8c37-42f0-892a-bee905837706",
          "expression" : [ {
            "id" : "0a6e844b-8c37-42f0-892a-bee905837706_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "7a54e220-a720-4494-a21d-d893b4faed5b",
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
                "id" : "3273ced6-3e38-4263-ac6e-a9ccb03832b0",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存1",
                "handlerName" : "mysave",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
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
                "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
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
                "id" : "0f2a8075-b28f-4e4f-b61c-a34b91bd43c9",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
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
            "id" : "toolBarItem-6b9b",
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
                "id" : "ba6598d9-8614-49f3-ae9f-4a0de7b7d412",
                "label" : "rootviewmodelcuncaogao1",
                "name" : "自定义存草稿1",
                "handlerName" : "cuncaogao",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}"
                }, {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}"
                }, {
                  "name" : "ckName",
                  "shownName" : "ckName",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}"
                }, {
                  "name" : "momApplicant",
                  "shownName" : "momApplicant",
                  "value" : "{DATA~/#{basic-form-component}/momApplicant}"
                }, {
                  "name" : "bzId",
                  "shownName" : "bzId",
                  "value" : "{DATA~/#{basic-form-component}/momAssignmentGroup}"
                }, {
                  "name" : "notes",
                  "shownName" : "notes",
                  "value" : "{DATA~/#{basic-form-component}/momNotes}"
                }, {
                  "name" : "djsj",
                  "shownName" : "djsj",
                  "value" : "{DATA~/#{basic-form-component}/momDocumentTime}"
                } ],
                "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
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
                "id" : "aa6f3a7f-bb83-4cb6-97bb-7a46a88f49f6",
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
                "id" : "1f801529-542d-49a2-b8dc-a26e763616ec",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{ljslcrkmx-component}/ids}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
            "id" : "tabToolbarItem-yb99",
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
                "id" : "228c8cd3-805a-4afe-a667-cae20ab9f638",
                "label" : "tabToolbarItemClick",
                "name" : "按钮点击事件",
                "handlerName" : "tabToolbarItemClick",
                "params" : [ ],
                "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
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
                "id" : "1542d79c-f522-4855-b57c-b3361c91b6e8",
                "label" : "rootviewmodelmyload11",
                "name" : "初始化默认仓库1",
                "handlerName" : "myload1",
                "params" : [ ],
                "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60",
            "viewModelId" : "ljslcrkmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "ljslcrkmx-component",
                "viewModelId" : "ljslcrkmx-component-viewmodel"
              },
              "command" : {
                "id" : "3ba977e0-c704-42a7-b521-5f93f9509450",
                "label" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged",
                "name" : "物料名称绑定字段值变化后事件",
                "handlerName" : "momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged",
                "params" : [ {
                  "name" : "wlname",
                  "shownName" : "wlname",
                  "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momMaterialId/momMaterialId_MomMaterialName}"
                } ],
                "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29",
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
                "id" : "1c5ce4f3-81cd-46e8-8c34-a3c96103cf95",
                "label" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking",
                "name" : "货位帮助前事件",
                "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking",
                "params" : [ {
                  "id" : "df001398-de91-4b4f-b244-75880ca2b48b",
                  "name" : "momstoreid",
                  "value" : "{DATA~/#{root-component}/momWarehouse/momWarehouse}",
                  "shownName" : "momstoreid",
                  "description" : "",
                  "editorType" : "",
                  "isRetVal" : false,
                  "origin" : {
                    "dict" : null,
                    "required" : null,
                    "defaultValue" : null,
                    "constraint" : null,
                    "kind" : "DefaultParameter",
                    "controlType" : null,
                    "helpInfo" : null,
                    "paramConstraint" : null,
                    "enumCollection" : [ ],
                    "extensionKeys" : null,
                    "Code" : "momstoreid",
                    "Name" : "momstoreid",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "df001398-de91-4b4f-b244-75880ca2b48b",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                }, {
                  "id" : "c6cc21de-adc4-4b80-b0c3-bdf8ba7a4d89",
                  "name" : "reservoirareaid",
                  "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momReservoirArea/momReservoirArea}",
                  "shownName" : "reservoirareaid",
                  "description" : "",
                  "editorType" : "",
                  "isRetVal" : false,
                  "origin" : {
                    "dict" : null,
                    "required" : null,
                    "defaultValue" : null,
                    "constraint" : null,
                    "kind" : "DefaultParameter",
                    "controlType" : null,
                    "helpInfo" : null,
                    "paramConstraint" : null,
                    "enumCollection" : [ ],
                    "extensionKeys" : null,
                    "Code" : "reservoirareaid",
                    "Name" : "reservoirareaid",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "c6cc21de-adc4-4b80-b0c3-bdf8ba7a4d89",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                } ],
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momIsSpecialUse_5b223a25_smqg",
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
                "id" : "033e5387-5973-4d28-8181-bfc2f7045750",
                "label" : "momIsSpecialUseValueChanged",
                "name" : "是否专用值变化事件",
                "handlerName" : "momIsSpecialUseValueChanged",
                "params" : [ {
                  "name" : "sfzy",
                  "shownName" : "sfzy",
                  "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/momIsSpecialUse}"
                } ],
                "cmpId" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "01209b32-8c11-4e54-86bb-abd612723c32",
                "label" : "QTHCRKWH_frm_Controller",
                "name" : "其他焊材入库维护_frm_Controller"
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
                "id" : "aa6f3a7f-bb83-4cb6-97bb-7a46a88f49f6",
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
        } ],
        "customClass" : {
          "root-component" : ""
        }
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
    "Id" : "7a54e220-a720-4494-a21d-d893b4faed5b",
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}