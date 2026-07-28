{
  "Header" : {
    "Code" : "QTHCRKTAB",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
    "CertId" : null,
    "Name" : "其他出入库tab",
    "FileName" : "QTHCRKTAB.frm",
    "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "e0472053-97d0-40c7-a807-edf04a6f288f",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "3bc4a255-7a91-4f1f-8cea-ddc19a3a358e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
      "Code" : "QTHCRKTAB.frm",
      "Name" : "QTHCRKTAB.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "e0472053-97d0-40c7-a807-edf04a6f288f",
    "Contents" : {
      "module" : {
        "id" : "QTHCRKTAB",
        "code" : "QTHCRKTAB",
        "name" : "其他出入库tab",
        "caption" : "其他出入库tab",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-07-02T09:02:04.659Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "6bfb9e28-95e4-42e2-9ff3-f63b715c9328",
          "eapiCode" : "QTHCRKTAB_frm",
          "eapiName" : "其他出入库tab_frm",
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
                    "originalId" : "d48778e4-7fd2-487b-be98-e8c874427f50",
                    "id" : "d48778e4-7fd2-487b-be98-e8c874427f50",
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
                    "originalId" : "95b295ed-fd27-452e-a9ec-358020dbb5d2",
                    "id" : "95b295ed-fd27-452e-a9ec-358020dbb5d2",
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
                        "originalId" : "95322df4-52ce-4884-bff6-b705177ed40d",
                        "id" : "95322df4-52ce-4884-bff6-b705177ed40d",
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
                        "originalId" : "38479465-2494-468f-b71a-2ef78b5a785e",
                        "id" : "38479465-2494-468f-b71a-2ef78b5a785e",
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
                        "originalId" : "ffbe74bb-78f5-4138-a738-21fd17c7db12",
                        "id" : "ffbe74bb-78f5-4138-a738-21fd17c7db12",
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
                        "originalId" : "84598e02-6be5-493b-bd91-6436223e52a4",
                        "id" : "84598e02-6be5-493b-bd91-6436223e52a4",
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
                        "originalId" : "eef97c88-80af-4763-a75b-2ba4b4d899aa",
                        "id" : "eef97c88-80af-4763-a75b-2ba4b4d899aa",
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
                        "originalId" : "72fae9a1-525c-4e8a-b11f-f5d4aa4a484f",
                        "id" : "72fae9a1-525c-4e8a-b11f-f5d4aa4a484f",
                        "path" : "MomMaterialId.MomMaterialId_MomUnit",
                        "code" : "MomUnit",
                        "label" : "momMaterialId_MomUnit",
                        "name" : "单位"
                      } ],
                      "displayName" : "基础数据维护",
                      "name" : "DGMOMGLLJJCKGLJCSJWH183d"
                    },
                    "originalId" : "ab7dd1df-9549-4c13-9c77-3dabe3ceaf0e",
                    "id" : "ab7dd1df-9549-4c13-9c77-3dabe3ceaf0e",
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
                    "originalId" : "dfe6a486-cda7-4af0-8f2c-3cdc67d829cb",
                    "id" : "dfe6a486-cda7-4af0-8f2c-3cdc67d829cb",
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
                        "originalId" : "03901c80-d11b-4b1a-8984-9c797a52f780",
                        "id" : "03901c80-d11b-4b1a-8984-9c797a52f780",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "name" : "货位"
                      } ],
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXCaea"
                    },
                    "originalId" : "c7623ced-e22f-414c-ad78-9a85373e2bb7",
                    "id" : "c7623ced-e22f-414c-ad78-9a85373e2bb7",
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
                    "originalId" : "a365c979-b7ee-4e7f-a3e5-85951c7d7874",
                    "id" : "a365c979-b7ee-4e7f-a3e5-85951c7d7874",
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
                    "originalId" : "eee2f5d4-b128-4ef1-a120-74a30f225d5c",
                    "id" : "eee2f5d4-b128-4ef1-a120-74a30f225d5c",
                    "path" : "MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "label" : "momAvailableStock",
                    "name" : "可用库存"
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
                    "originalId" : "c2248f9c-f26f-4b39-babf-09fa13c8ce46",
                    "id" : "c2248f9c-f26f-4b39-babf-09fa13c8ce46",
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
                    "originalId" : "20a81466-330b-4c43-9374-f57636a14200",
                    "id" : "20a81466-330b-4c43-9374-f57636a14200",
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
                    "originalId" : "b4b564b8-c889-4e0c-a403-2ce20bd7dc0e",
                    "id" : "b4b564b8-c889-4e0c-a403-2ce20bd7dc0e",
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
                    "originalId" : "63909c33-d611-4f44-b154-1246475cc5e2",
                    "id" : "63909c33-d611-4f44-b154-1246475cc5e2",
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
                    "originalId" : "2de3392f-7aec-45d7-8139-efc55b07151d",
                    "id" : "2de3392f-7aec-45d7-8139-efc55b07151d",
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
                    "originalId" : "c16f62e3-798e-435c-bc01-247ed905653b",
                    "id" : "c16f62e3-798e-435c-bc01-247ed905653b",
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
                    "originalId" : "1b6fa5b2-7cf3-4118-a465-24f316091037",
                    "id" : "1b6fa5b2-7cf3-4118-a465-24f316091037",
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
                    "originalId" : "80eb9ef6-85e8-4989-8b5f-aae5653e9c4a",
                    "id" : "80eb9ef6-85e8-4989-8b5f-aae5653e9c4a",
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
                    "originalId" : "01453420-daa7-4cd8-b8e2-7b794a243e81",
                    "id" : "01453420-daa7-4cd8-b8e2-7b794a243e81",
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
                    "originalId" : "ab54afdc-dfa4-40ec-82c2-36563e3aee1e",
                    "id" : "ab54afdc-dfa4-40ec-82c2-36563e3aee1e",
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
                      "name" : "AdministrativeInfo6a8e",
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
                        "id" : "6a8e13d7-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "6a8e13d7-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "6a8e13d7-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "6a8e13d7-495b-4f29-a8fa-30644dd72fe6",
                        "path" : "MomCreateEdit.LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "name" : "最后修改时间"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "originalId" : "6a8e13d7-246b-4d84-b7b3-117742ad0fdf",
                    "id" : "6a8e13d7-246b-4d84-b7b3-117742ad0fdf",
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
                    "originalId" : "dd1007e6-6ebe-4c78-a4d2-3ad242837909",
                    "id" : "dd1007e6-6ebe-4c78-a4d2-3ad242837909",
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
                    "originalId" : "87ec0cc3-a17d-499d-b9f0-c5cf67a07cf4",
                    "id" : "87ec0cc3-a17d-499d-b9f0-c5cf67a07cf4",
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
                    "originalId" : "a870142f-580e-4565-9687-c4d35d302e5e",
                    "id" : "a870142f-580e-4565-9687-c4d35d302e5e",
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
                    "originalId" : "ae1bfe56-13e8-4657-94cb-cd894120a302",
                    "id" : "ae1bfe56-13e8-4657-94cb-cd894120a302",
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
                    "originalId" : "20244be1-276f-4fd3-a468-1dfa6427044d",
                    "id" : "20244be1-276f-4fd3-a468-1dfa6427044d",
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
                    "originalId" : "18f19d32-b1b2-423c-96a9-8f0584175805",
                    "id" : "18f19d32-b1b2-423c-96a9-8f0584175805",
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
                    "originalId" : "f8ae476a-55ed-402f-8e22-bc214304a226",
                    "id" : "f8ae476a-55ed-402f-8e22-bc214304a226",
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
                    "originalId" : "abbac661-a2b5-446f-9fc2-5c70fa6c55bf",
                    "id" : "abbac661-a2b5-446f-9fc2-5c70fa6c55bf",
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
                    "originalId" : "28d191bf-6017-43a5-b51d-2b8bb31adf04",
                    "id" : "28d191bf-6017-43a5-b51d-2b8bb31adf04",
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
                    "originalId" : "7759889f-9174-499c-9ed2-0ad20e1c6c7d",
                    "id" : "7759889f-9174-499c-9ed2-0ad20e1c6c7d",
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
                    "originalId" : "927d06e0-3b6c-4068-8819-6dc8af24c69c",
                    "id" : "927d06e0-3b6c-4068-8819-6dc8af24c69c",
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
                    "originalId" : "ebc9ffc6-00af-4303-b9ed-92ffe976ab2e",
                    "id" : "ebc9ffc6-00af-4303-b9ed-92ffe976ab2e",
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
                    "originalId" : "d00559c6-3a44-41e7-a444-50bd06518008",
                    "id" : "d00559c6-3a44-41e7-a444-50bd06518008",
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
                    "originalId" : "3ee2a0c3-714f-4630-84d8-cad08cd9762e",
                    "id" : "3ee2a0c3-714f-4630-84d8-cad08cd9762e",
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
                    "originalId" : "24523972-07df-4104-995c-b36be443a020",
                    "id" : "24523972-07df-4104-995c-b36be443a020",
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
                        "originalId" : "da7fe4b5-2dd6-46f6-b477-5c7c460cda8c",
                        "id" : "da7fe4b5-2dd6-46f6-b477-5c7c460cda8c",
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
                        "originalId" : "f020a7a5-ccdf-41cb-a1a4-97c9af66be50",
                        "id" : "f020a7a5-ccdf-41cb-a1a4-97c9af66be50",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "label" : "momTranshipmentHW_MomGoodsAllocation",
                        "name" : "货位"
                      } ],
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXFF67"
                    },
                    "originalId" : "686811ef-27f9-41f0-af17-f175561e1eea",
                    "id" : "686811ef-27f9-41f0-af17-f175561e1eea",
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
                        "originalId" : "2f65a776-f447-4c28-9693-7317ac968161",
                        "id" : "2f65a776-f447-4c28-9693-7317ac968161",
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
                        "originalId" : "02418645-8306-4f22-b388-e267d8fdb672",
                        "id" : "02418645-8306-4f22-b388-e267d8fdb672",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "label" : "momTranshipmentKQ_MomReservoirAreaName",
                        "name" : "库区名称"
                      } ],
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX2f0c"
                    },
                    "originalId" : "9a01a958-2231-49dc-9cce-119142b0f8e1",
                    "id" : "9a01a958-2231-49dc-9cce-119142b0f8e1",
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
                    "originalId" : "e0563394-df78-4912-9604-20ac6e587eac",
                    "id" : "e0563394-df78-4912-9604-20ac6e587eac",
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
                    "originalId" : "bc97a1d6-2dc9-4869-ac28-6ebfdac9f0cc",
                    "id" : "bc97a1d6-2dc9-4869-ac28-6ebfdac9f0cc",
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
                    "originalId" : "9f688b24-16fc-42ea-b024-6618959d1137",
                    "id" : "9f688b24-16fc-42ea-b024-6618959d1137",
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
                    "originalId" : "83810432-55d8-4498-ade8-4327b3e05150",
                    "id" : "83810432-55d8-4498-ade8-4327b3e05150",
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
                    "originalId" : "65813151-90d7-4f6a-82ac-1ba5a1289127",
                    "id" : "65813151-90d7-4f6a-82ac-1ba5a1289127",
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
                    "originalId" : "4b22d293-7bdb-4d1f-bd34-3c7d865c811f",
                    "id" : "4b22d293-7bdb-4d1f-bd34-3c7d865c811f",
                    "path" : "MomInitialQty",
                    "code" : "MomInitialQty",
                    "label" : "momInitialQty",
                    "name" : "原始出库数量"
                  } ],
                  "displayName" : "申领出入库明细",
                  "name" : "LJSLCRKMX"
                },
                "id" : "3596e255-f992-4bad-8468-fee1b8e43dda",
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
                "originalId" : "f7a4bb56-5a2a-4421-abe2-8d0e274b5c41",
                "id" : "f7a4bb56-5a2a-4421-abe2-8d0e274b5c41",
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
                "originalId" : "7ffd715f-cb70-4269-b522-363164e5b7e9",
                "id" : "7ffd715f-cb70-4269-b522-363164e5b7e9",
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
                "originalId" : "3bc42cd0-6489-4c10-bade-089044533d62",
                "id" : "3bc42cd0-6489-4c10-bade-089044533d62",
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
                "originalId" : "886e6897-1953-4394-bd72-b7a349821c77",
                "id" : "886e6897-1953-4394-bd72-b7a349821c77",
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
                    "originalId" : "389034f0-c10d-4796-922c-251cda8ef8af",
                    "id" : "389034f0-c10d-4796-922c-251cda8ef8af",
                    "path" : "MomWarehouse.MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momWarehouse_MomWarehouseName",
                    "name" : "仓库名称"
                  } ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX4436"
                },
                "originalId" : "b86672e8-47c4-478a-bce1-f5dd19721c80",
                "id" : "b86672e8-47c4-478a-bce1-f5dd19721c80",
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
                "originalId" : "857580a8-152c-41d1-a378-39223f305527",
                "id" : "857580a8-152c-41d1-a378-39223f305527",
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
                "originalId" : "9f36dba0-654d-4f90-9bf4-4ac9ef792e73",
                "id" : "9f36dba0-654d-4f90-9bf4-4ac9ef792e73",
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
                "originalId" : "a0f75fdb-ef63-4037-afb2-59ace60e256a",
                "id" : "a0f75fdb-ef63-4037-afb2-59ace60e256a",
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
                "originalId" : "f0e64a27-6b80-419b-a4ab-23fb4bf96db9",
                "id" : "f0e64a27-6b80-419b-a4ab-23fb4bf96db9",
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
                "originalId" : "93983141-0488-42cf-b186-71bf15cbf4ef",
                "id" : "93983141-0488-42cf-b186-71bf15cbf4ef",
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
                "originalId" : "96be7f0e-6ab8-40c9-a843-15f51d350423",
                "id" : "96be7f0e-6ab8-40c9-a843-15f51d350423",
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
                "originalId" : "f34b32a9-5690-4eed-8a0b-91056ac18819",
                "id" : "f34b32a9-5690-4eed-8a0b-91056ac18819",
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
                "originalId" : "1548273f-fe8a-4a3f-aa1b-3e1e2e71e66e",
                "id" : "1548273f-fe8a-4a3f-aa1b-3e1e2e71e66e",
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
                "originalId" : "7d404a2f-297f-40f6-b489-e70fe6e999fd",
                "id" : "7d404a2f-297f-40f6-b489-e70fe6e999fd",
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
                "originalId" : "c23e9826-8834-4a18-a946-15e73e3647d7",
                "id" : "c23e9826-8834-4a18-a946-15e73e3647d7",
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
                "originalId" : "d570480a-a797-4f7f-abe5-00829e1ef75a",
                "id" : "d570480a-a797-4f7f-abe5-00829e1ef75a",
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
                "originalId" : "9f333fa5-f11d-44d2-a9ea-e99b894a5017",
                "id" : "9f333fa5-f11d-44d2-a9ea-e99b894a5017",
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
                "originalId" : "3805be7e-9bb6-42c2-991c-9be46ac839b9",
                "id" : "3805be7e-9bb6-42c2-991c-9be46ac839b9",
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
                "originalId" : "c82ca7f5-a3e2-44f1-b5d9-9235be6016f9",
                "id" : "c82ca7f5-a3e2-44f1-b5d9-9235be6016f9",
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
                "originalId" : "8612a123-f8a6-4951-914e-f3197d42b1e1",
                "id" : "8612a123-f8a6-4951-914e-f3197d42b1e1",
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
                "originalId" : "4e826105-e0e0-4d44-8dfd-fb6222fff5ee",
                "id" : "4e826105-e0e0-4d44-8dfd-fb6222fff5ee",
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
                "originalId" : "a6459133-2932-4cd5-adc6-94cc7112b77b",
                "id" : "a6459133-2932-4cd5-adc6-94cc7112b77b",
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
                "originalId" : "df2d9d47-38f5-444e-b62e-82085e320a87",
                "id" : "df2d9d47-38f5-444e-b62e-82085e320a87",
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
                  "name" : "AdministrativeInfo5d84",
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
                    "id" : "5d84d6e6-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "5d84d6e6-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "5d84d6e6-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "5d84d6e6-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "displayName" : "更新信息"
                },
                "originalId" : "5d84d6e6-c1cd-48f2-8e38-8e1eda5b71e0",
                "id" : "5d84d6e6-c1cd-48f2-8e38-8e1eda5b71e0",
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
                "originalId" : "f48a76df-3317-44d2-bac0-108ff2e7081c",
                "id" : "f48a76df-3317-44d2-bac0-108ff2e7081c",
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
                "originalId" : "08768a53-715e-47e2-939b-6f47b0dd699d",
                "id" : "08768a53-715e-47e2-939b-6f47b0dd699d",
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
                "originalId" : "ab4959be-4aba-454f-acfe-de8f77d1af94",
                "id" : "ab4959be-4aba-454f-acfe-de8f77d1af94",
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
                "originalId" : "95463a22-9ff9-4288-b7b6-2a4a27c631e4",
                "id" : "95463a22-9ff9-4288-b7b6-2a4a27c631e4",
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
                "originalId" : "3ec6cb60-315c-42ee-82e4-fdd31cecb4ab",
                "id" : "3ec6cb60-315c-42ee-82e4-fdd31cecb4ab",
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
                "originalId" : "a3f9a67d-2964-40bf-a095-5ad6d02316c4",
                "id" : "a3f9a67d-2964-40bf-a095-5ad6d02316c4",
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
                "originalId" : "2991e569-a84d-40d5-9e91-55f8f651fdbb",
                "id" : "2991e569-a84d-40d5-9e91-55f8f651fdbb",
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
                "originalId" : "e43a1294-0183-4d2a-bf46-c55b8c467c9f",
                "id" : "e43a1294-0183-4d2a-bf46-c55b8c467c9f",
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
                "originalId" : "1b0e6186-fe7d-449a-baca-59beb7c790d1",
                "id" : "1b0e6186-fe7d-449a-baca-59beb7c790d1",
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
                "originalId" : "aa05f857-5f91-4d71-8949-e3c1da2d2684",
                "id" : "aa05f857-5f91-4d71-8949-e3c1da2d2684",
                "path" : "MomReviewer",
                "code" : "MomReviewer",
                "label" : "momReviewer",
                "name" : "审核人"
              } ],
              "displayName" : "申领出入库信息",
              "name" : "DGMOMGLLJJCKGLSLCRK"
            },
            "id" : "4a277b7f-5f66-4a58-b21c-114c084c43ca",
            "code" : "DGMOMGLLJJCKGLSLCRK",
            "label" : "dgmomglljjckglslcrks",
            "name" : "申领出入库信息"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/QTHCRKTAB_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "id" : "4ede05aa-0fc2-4f49-b9e5-40c932695b6b",
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "QTHCRKTAB_frm",
          "name" : "其他出入库tab_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "QTHCRKTAB_state_machine",
          "name" : "其他出入库tab_frm",
          "uri" : "53f11858-2f24-4a5e-a34e-5a702e4e9f11",
          "code" : "QTHCRKTAB_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ ],
          "stateMachine" : "QTHCRKTAB_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
              "defaultValue" : "false"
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
              "defaultValue" : "false"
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
              "defaultValue" : "false"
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
            "id" : "230cbd65-dcda-423d-b8f5-9e6d383f187f",
            "code" : "rootviewmodelFilter1",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "d874ee68-06c4-4942-949b-69bebd09ff00",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ {
            "type" : "Form",
            "id" : "f7a4bb56-5a2a-4421-abe2-8d0e274b5c41",
            "fieldName" : "id",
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
              "value" : "Load1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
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
          "enableValidation" : false
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : null,
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist "
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "container_9196",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-wrapper"
                },
                "visible" : true,
                "contents" : [ {
                  "id" : "section_9196",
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
                    "id" : "tab_9196",
                    "type" : "Tab",
                    "controlSource" : "Farris",
                    "appearance" : {
                      "class" : "f-component-tabs f-tabs-has-grid",
                      "style" : null
                    },
                    "selected" : "tabpage_9196",
                    "size" : null,
                    "position" : "top",
                    "contentFill" : false,
                    "autoTitleWidth" : false,
                    "titleLength" : 7,
                    "contents" : [ {
                      "id" : "tabpage_9196",
                      "type" : "TabPage",
                      "controlSource" : "Farris",
                      "title" : "其他申领入库",
                      "appearance" : {
                        "class" : "",
                        "style" : "flex:1"
                      },
                      "size" : {
                        "width" : null
                      },
                      "removeable" : false,
                      "headerTemplate" : null,
                      "contents" : [ {
                        "id" : "externalcontainer_3045",
                        "type" : "ExternalContainer",
                        "appearance" : {
                          "class" : "position-relative",
                          "style" : "height:85vh"
                        },
                        "visible" : true,
                        "useIsolateJs" : true,
                        "externalCmp" : "QTRKLIST-vuf2-component",
                        "component" : "QTRKLIST-vuf2-component-QTRKLIST-root-component"
                      } ],
                      "toolbar" : {
                        "id" : "tab_toolbar_9196",
                        "type" : "TabToolbar",
                        "position" : "inHead",
                        "contents" : [ ]
                      },
                      "enableExtend" : false,
                      "extendTemplate" : "",
                      "visible" : true
                    }, {
                      "id" : "tab-page-z809",
                      "type" : "TabPage",
                      "controlSource" : "Farris",
                      "title" : "其他申领出库",
                      "appearance" : {
                        "style" : "flex:1",
                        "class" : ""
                      },
                      "size" : null,
                      "removeable" : false,
                      "headerTemplate" : null,
                      "contents" : [ {
                        "id" : "externalcontainer_1837",
                        "type" : "ExternalContainer",
                        "appearance" : {
                          "class" : "position-relative",
                          "style" : "height:85vh"
                        },
                        "visible" : true,
                        "useIsolateJs" : true,
                        "externalCmp" : "QTCKLIST-6v3x-component",
                        "component" : "QTCKLIST-6v3x-component-QTCKLIST-root-component"
                      } ],
                      "toolbar" : {
                        "id" : "tab-toolbar-z809",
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
                    "currentTabPageInDesignerView" : "tabpage_9196",
                    "titleWidth" : 50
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
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : {
            "class" : "",
            "style" : ""
          },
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
              "dataSource" : "dgmomglljjckglslcrks",
              "fields" : [ {
                "id" : "id_f7a4bb56_3srd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "主键",
                "captionTemplate" : null,
                "dataField" : "id",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "id",
                  "field" : "f7a4bb56-5a2a-4421-abe2-8d0e274b5c41",
                  "fullPath" : "ID"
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
              "onSelectionChange" : "",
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
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "230cbd65-dcda-423d-b8f5-9e6d383f187f",
            "handler" : "Filter"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglsymqtslcrk-front",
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
        "metadataId" : "e0472053-97d0-40c7-a807-edf04a6f288f",
        "actions" : [ {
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
                  "value" : "Load1"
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
                  "value" : "Load1"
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
                  "value" : "Load1"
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
        } ],
        "externalComponents" : [ {
          "id" : "QTCKLIST-6v3x-component",
          "uri" : "1a45da22-a3dd-4a8e-b10b-022615d779a4",
          "name" : "其他出库列表",
          "code" : "QTCKLIST",
          "fileName" : "QTCKLIST.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_1837",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglsymqtslcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        }, {
          "id" : "QTRKLIST-vuf2-component",
          "uri" : "315e674b-ad11-48b7-ba5f-5c7150c3fc75",
          "name" : "其他入库列表",
          "code" : "QTRKLIST",
          "fileName" : "QTRKLIST.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_3045",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglsymqtslcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        } ],
        "isComposedFrm" : true
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false,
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