{
  "Header" : {
    "Code" : "QTHCVIEW",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
    "CertId" : null,
    "Name" : "查看详情",
    "FileName" : "QTHCVIEW.frm",
    "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "100d2d9b-e4a0-4b94-8a42-d869d06f453e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "a7611f6c-5849-45a6-ba63-4255ceca4419",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
      "Code" : "QTHCVIEW.frm",
      "Name" : "QTHCVIEW.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "100d2d9b-e4a0-4b94-8a42-d869d06f453e",
    "Contents" : {
      "module" : {
        "id" : "QTHCVIEW",
        "code" : "QTHCVIEW",
        "name" : "查看详情",
        "caption" : "查看详情",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-07-06T02:10:49.280Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "cf41251c-490e-4f69-bba4-405ee54d658b",
          "eapiCode" : "QTHCVIEW_frm",
          "eapiName" : "查看详情_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "sourceType" : "vo",
          "id" : "205a37ce-1593-4cf1-b633-3711dedfa31d",
          "entities" : [ {
            "id" : "03c018d8-756b-4f65-b3ff-fd586242812d",
            "label" : "dgmomglljjckglslcrks",
            "name" : "申领出入库信息",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "id" : "c0a876d3-815e-4720-a512-615538809ac1",
                "label" : "ljslcrkmxs",
                "name" : "申领出入库明细",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "ID",
                    "id" : "01ad2386-5f6b-4400-abf9-025e20921bc9",
                    "label" : "id",
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "originalId" : "01ad2386-5f6b-4400-abf9-025e20921bc9",
                    "name" : "主键",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "ParentID",
                    "id" : "ca802a66-66a7-4143-bafa-490a7a6b5949",
                    "label" : "parentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "originalId" : "ca802a66-66a7-4143-bafa-490a7a6b5949",
                    "name" : "上级对象主键",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "ParentID"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomMaterialId",
                    "id" : "59239757-169f-43b2-be64-df708a5d0515",
                    "label" : "momMaterialId",
                    "bindingPath" : "momMaterialId",
                    "bindingField" : "momMaterialId",
                    "originalId" : "59239757-169f-43b2-be64-df708a5d0515",
                    "name" : "物料id",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momMaterialId",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId",
                        "id" : "183d1841-dec5-4f54-ac67-ecec83d1a10f",
                        "label" : "momMaterialId",
                        "bindingPath" : "momMaterialId.momMaterialId",
                        "bindingField" : "momMaterialId",
                        "originalId" : "183d1841-dec5-4f54-ac67-ecec83d1a10f",
                        "name" : "物料id",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomMaterialId"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                        "id" : "152b1a9a-cca4-4177-adf8-b86aa992e1e7",
                        "label" : "momMaterialId_MomMaterialCode",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                        "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                        "originalId" : "152b1a9a-cca4-4177-adf8-b86aa992e1e7",
                        "name" : "物料编码",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                        "id" : "89bb91f7-6840-4186-8aee-1fa7024919b4",
                        "label" : "momMaterialId_MomMaterialName",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                        "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                        "originalId" : "89bb91f7-6840-4186-8aee-1fa7024919b4",
                        "name" : "物料名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId_MomMark",
                        "id" : "f50cd9aa-06f1-4756-a799-5f2cbc6f3229",
                        "label" : "momMaterialId_MomMark",
                        "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                        "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                        "originalId" : "f50cd9aa-06f1-4756-a799-5f2cbc6f3229",
                        "name" : "牌号",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomMark"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                        "id" : "bbeb63cf-946f-4516-9b44-73b741099c06",
                        "label" : "momMaterialId_MomSpecifications",
                        "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                        "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                        "originalId" : "bbeb63cf-946f-4516-9b44-73b741099c06",
                        "name" : "规格",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomSpecifications"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                        "id" : "22363e2f-ad23-4d3b-baf5-0bd7406f309b",
                        "label" : "momMaterialId_MomIsSpecialUse",
                        "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                        "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                        "originalId" : "22363e2f-ad23-4d3b-baf5-0bd7406f309b",
                        "name" : "是否专用",
                        "type" : {
                          "$type" : "EnumType",
                          "valueType" : {
                            "$type" : "StringType",
                            "length" : 36,
                            "name" : "String",
                            "displayName" : "字符串"
                          },
                          "enumValues" : [ {
                            "name" : "否",
                            "value" : "0"
                          }, {
                            "name" : "是",
                            "value" : "1"
                          } ],
                          "name" : "Enum",
                          "displayName" : "枚举"
                        },
                        "code" : "MomIsSpecialUse"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomMaterialId.MomMaterialId_MomUnit",
                        "id" : "f7893555-a7e2-42c2-a072-4c54d4e4be10",
                        "label" : "momMaterialId_MomUnit",
                        "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                        "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                        "originalId" : "f7893555-a7e2-42c2-a072-4c54d4e4be10",
                        "name" : "单位",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomUnit"
                      } ],
                      "name" : "DGMOMGLLJJCKGLJCSJWH183d",
                      "displayName" : "基础数据维护"
                    },
                    "code" : "MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomQuantity",
                    "id" : "6900b555-3660-4636-b183-7c07f8f478d9",
                    "label" : "momQuantity",
                    "bindingPath" : "momQuantity",
                    "bindingField" : "momQuantity",
                    "originalId" : "6900b555-3660-4636-b183-7c07f8f478d9",
                    "name" : "出入库数量",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomQuantity"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomGoodsAllocation",
                    "id" : "8b6c9b70-cb71-4cf0-b274-4b23807b4783",
                    "label" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation",
                    "bindingField" : "momGoodsAllocation",
                    "originalId" : "8b6c9b70-cb71-4cf0-b274-4b23807b4783",
                    "name" : "出入库货位",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momGoodsAllocation",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation",
                        "id" : "caeaab20-b8ee-4045-b82e-9725a014aca2",
                        "label" : "momGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                        "bindingField" : "momGoodsAllocation",
                        "originalId" : "caeaab20-b8ee-4045-b82e-9725a014aca2",
                        "name" : "出入库货位",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "id" : "6da41a5a-4e5b-4255-9323-d9c78aa6eeeb",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                        "originalId" : "6da41a5a-4e5b-4255-9323-d9c78aa6eeeb",
                        "name" : "货位",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomGoodsAllocation"
                      } ],
                      "name" : "DGMOMGLLJJCKGLHWXXCaea",
                      "displayName" : "货位信息"
                    },
                    "code" : "MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomWorkOrderRemarks",
                    "id" : "ad58623e-95fe-4efe-8bf1-a06c6f33011f",
                    "label" : "momWorkOrderRemarks",
                    "bindingPath" : "momWorkOrderRemarks",
                    "bindingField" : "momWorkOrderRemarks",
                    "originalId" : "ad58623e-95fe-4efe-8bf1-a06c6f33011f",
                    "name" : "备注",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 4000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomWorkOrderRemarks"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomAvailableStock",
                    "id" : "2601b00c-e82a-421c-be5c-15fad0f595ff",
                    "label" : "momAvailableStock",
                    "bindingPath" : "momAvailableStock",
                    "bindingField" : "momAvailableStock",
                    "originalId" : "2601b00c-e82a-421c-be5c-15fad0f595ff",
                    "name" : "可用库存",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomAvailableStock"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomReservoirArea",
                    "id" : "6dee3474-1c95-46aa-913d-1dd33303bfd6",
                    "label" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea",
                    "bindingField" : "momReservoirArea",
                    "originalId" : "6dee3474-1c95-46aa-913d-1dd33303bfd6",
                    "name" : "出入库货区",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momReservoirArea",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomReservoirArea.MomReservoirArea",
                        "id" : "55967889-8d5c-47ea-ac55-5b0904cf0ad3",
                        "label" : "momReservoirArea",
                        "bindingPath" : "momReservoirArea.momReservoirArea",
                        "bindingField" : "momReservoirArea",
                        "originalId" : "55967889-8d5c-47ea-ac55-5b0904cf0ad3",
                        "name" : "出入库货区",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomReservoirArea"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "id" : "389652a3-5dc3-425c-812a-ce63751db3d1",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "originalId" : "389652a3-5dc3-425c-812a-ce63751db3d1",
                        "name" : "库区名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomReservoirAreaName"
                      } ],
                      "name" : "DGMOMGLLJJCKGLKQXX5596",
                      "displayName" : "库区信息"
                    },
                    "code" : "MomReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy1",
                    "id" : "d657ad4d-6cae-48bc-949c-34c52cbce592",
                    "label" : "momBy1",
                    "bindingPath" : "momBy1",
                    "bindingField" : "momBy1",
                    "originalId" : "d657ad4d-6cae-48bc-949c-34c52cbce592",
                    "name" : "备用字段1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy1"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy2",
                    "id" : "4ba471cb-f404-4b07-b23b-c881b30cf98a",
                    "label" : "momBy2",
                    "bindingPath" : "momBy2",
                    "bindingField" : "momBy2",
                    "originalId" : "4ba471cb-f404-4b07-b23b-c881b30cf98a",
                    "name" : "备用字段2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy2"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy3",
                    "id" : "053fab2e-d806-42d9-a4ef-999a36ddb0ee",
                    "label" : "momBy3",
                    "bindingPath" : "momBy3",
                    "bindingField" : "momBy3",
                    "originalId" : "053fab2e-d806-42d9-a4ef-999a36ddb0ee",
                    "name" : "备用字段3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy3"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy4",
                    "id" : "63091ce7-5404-4a0e-b736-4cd903a4dacb",
                    "label" : "momBy4",
                    "bindingPath" : "momBy4",
                    "bindingField" : "momBy4",
                    "originalId" : "63091ce7-5404-4a0e-b736-4cd903a4dacb",
                    "name" : "备用字段4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy4"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy5",
                    "id" : "5a01e660-f15c-4f5a-94f7-5fa787786821",
                    "label" : "momBy5",
                    "bindingPath" : "momBy5",
                    "bindingField" : "momBy5",
                    "originalId" : "5a01e660-f15c-4f5a-94f7-5fa787786821",
                    "name" : "备用字段5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy5"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy6",
                    "id" : "ed1efdbf-f813-4098-99d6-8c33205c8f0e",
                    "label" : "momBy6",
                    "bindingPath" : "momBy6",
                    "bindingField" : "momBy6",
                    "originalId" : "ed1efdbf-f813-4098-99d6-8c33205c8f0e",
                    "name" : "备用字段6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy6"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy7",
                    "id" : "c86e7163-7ee9-45ad-88e2-0b4c4f1c1277",
                    "label" : "momBy7",
                    "bindingPath" : "momBy7",
                    "bindingField" : "momBy7",
                    "originalId" : "c86e7163-7ee9-45ad-88e2-0b4c4f1c1277",
                    "name" : "备用字段7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy7"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy8",
                    "id" : "ed376ed4-c2b7-46b9-9b1f-5d1a6942aa36",
                    "label" : "momBy8",
                    "bindingPath" : "momBy8",
                    "bindingField" : "momBy8",
                    "originalId" : "ed376ed4-c2b7-46b9-9b1f-5d1a6942aa36",
                    "name" : "备用字段8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy8"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy9",
                    "id" : "b544d251-7a84-4a5e-b27b-7a78525b5969",
                    "label" : "momBy9",
                    "bindingPath" : "momBy9",
                    "bindingField" : "momBy9",
                    "originalId" : "b544d251-7a84-4a5e-b27b-7a78525b5969",
                    "name" : "备用字段9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy9"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBy10",
                    "id" : "0f6def5a-29e3-445c-9717-fac1a51eb703",
                    "label" : "momBy10",
                    "bindingPath" : "momBy10",
                    "bindingField" : "momBy10",
                    "originalId" : "0f6def5a-29e3-445c-9717-fac1a51eb703",
                    "name" : "备用字段10",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomBy10"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomCreateEdit",
                    "id" : "4445f29a-494b-4c9b-ac03-a2ca285f8ed4",
                    "label" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "originalId" : "4445f29a-494b-4c9b-ac03-a2ca285f8ed4",
                    "name" : "数据新增和更新的人和时间",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo4445",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomCreateEdit.CreatedBy",
                        "id" : "4445f29a-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "name" : "创建人",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "CreatedBy"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomCreateEdit.CreatedOn",
                        "id" : "4445f29a-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "name" : "创建时间",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "code" : "CreatedOn"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomCreateEdit.LastChangedBy",
                        "id" : "4445f29a-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "name" : "最后修改人",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "LastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomCreateEdit.LastChangedOn",
                        "id" : "4445f29a-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "name" : "最后修改时间",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "code" : "LastChangedOn"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "code" : "MomCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomlsAbandon",
                    "id" : "bf55d81a-e927-4142-8521-e36401fc3eba",
                    "label" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "bindingField" : "momlsAbandon",
                    "originalId" : "bf55d81a-e927-4142-8521-e36401fc3eba",
                    "name" : "是否弃用(0:否，1: 是)",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "code" : "MomlsAbandon"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomDataState",
                    "id" : "66b6b9d5-8f04-41a6-8a4e-6fc439185c7b",
                    "label" : "momDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "originalId" : "66b6b9d5-8f04-41a6-8a4e-6fc439185c7b",
                    "name" : "数据状态(0:有效，1:无效)",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "有效",
                        "value" : "0"
                      }, {
                        "name" : "无效",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "code" : "MomDataState"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "Workshopld",
                    "id" : "ea862e27-8efd-478c-9345-1b2aa93c39c4",
                    "label" : "workshopld",
                    "bindingPath" : "workshopld",
                    "bindingField" : "workshopld",
                    "originalId" : "ea862e27-8efd-478c-9345-1b2aa93c39c4",
                    "name" : "数据所属车间",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "Workshopld"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomRedRush",
                    "id" : "2df2a668-340e-4dc5-b7c3-4a79f2f80f2c",
                    "label" : "momRedRush",
                    "bindingPath" : "momRedRush",
                    "bindingField" : "momRedRush",
                    "originalId" : "2df2a668-340e-4dc5-b7c3-4a79f2f80f2c",
                    "name" : "是否红冲",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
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
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "code" : "MomRedRush"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBorrowedAndReturned",
                    "id" : "c63892fa-6a32-47fc-b646-6b200f561cb0",
                    "label" : "momBorrowedAndReturned",
                    "bindingPath" : "momBorrowedAndReturned",
                    "bindingField" : "momBorrowedAndReturned",
                    "originalId" : "c63892fa-6a32-47fc-b646-6b200f561cb0",
                    "name" : "借出已还回",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomBorrowedAndReturned"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBorrowedButNotReturned",
                    "id" : "27805189-75e2-4a40-8fee-b0ab719c7c8e",
                    "label" : "momBorrowedButNotReturned",
                    "bindingPath" : "momBorrowedButNotReturned",
                    "bindingField" : "momBorrowedButNotReturned",
                    "originalId" : "27805189-75e2-4a40-8fee-b0ab719c7c8e",
                    "name" : "借出未还回",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomBorrowedButNotReturned"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomGoodsAllocationName",
                    "id" : "2e1f3fb9-ebdb-4068-89c9-bad0cfdb3b3e",
                    "label" : "momGoodsAllocationName",
                    "bindingPath" : "momGoodsAllocationName",
                    "bindingField" : "momGoodsAllocationName",
                    "originalId" : "2e1f3fb9-ebdb-4068-89c9-bad0cfdb3b3e",
                    "name" : "出入库货位名称",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomGoodsAllocationName"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomReservoirAreaName",
                    "id" : "465e059d-7ced-4591-8ac7-97ee6e8b599e",
                    "label" : "momReservoirAreaName",
                    "bindingPath" : "momReservoirAreaName",
                    "bindingField" : "momReservoirAreaName",
                    "originalId" : "465e059d-7ced-4591-8ac7-97ee6e8b599e",
                    "name" : "出入库库区名称",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomInOrOutBoundTime",
                    "id" : "876b458c-77a6-494c-8841-6f2ee25008f7",
                    "label" : "momInOrOutBoundTime",
                    "bindingPath" : "momInOrOutBoundTime",
                    "bindingField" : "momInOrOutBoundTime",
                    "originalId" : "876b458c-77a6-494c-8841-6f2ee25008f7",
                    "name" : "出入库时间",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "code" : "MomInOrOutBoundTime"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomInspectionCode",
                    "id" : "7f8eefd1-7053-4702-8039-f4b7c2968da7",
                    "label" : "momInspectionCode",
                    "bindingPath" : "momInspectionCode",
                    "bindingField" : "momInspectionCode",
                    "originalId" : "7f8eefd1-7053-4702-8039-f4b7c2968da7",
                    "name" : "检验编码",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomLendTime",
                    "id" : "b6ec24d5-66ba-4f5a-8153-89e6156655f9",
                    "label" : "momLendTime",
                    "bindingPath" : "momLendTime",
                    "bindingField" : "momLendTime",
                    "originalId" : "b6ec24d5-66ba-4f5a-8153-89e6156655f9",
                    "name" : "借出时间",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomLendTime"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomPeriodValidity",
                    "id" : "bb2f8aa1-43aa-418d-8768-f4e1b6d03884",
                    "label" : "momPeriodValidity",
                    "bindingPath" : "momPeriodValidity",
                    "bindingField" : "momPeriodValidity",
                    "originalId" : "bb2f8aa1-43aa-418d-8768-f4e1b6d03884",
                    "name" : "有效期",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "code" : "MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomDeductionsQty",
                    "id" : "97e126aa-d5cd-4dd5-a0d6-1b6e166724a7",
                    "label" : "momDeductionsQty",
                    "bindingPath" : "momDeductionsQty",
                    "bindingField" : "momDeductionsQty",
                    "originalId" : "97e126aa-d5cd-4dd5-a0d6-1b6e166724a7",
                    "name" : "扣减数量",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomDeductionsQty"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomWarehousingType",
                    "id" : "55eda29c-948a-46b9-8ae5-1f95e638c3ce",
                    "label" : "momWarehousingType",
                    "bindingPath" : "momWarehousingType",
                    "bindingField" : "momWarehousingType",
                    "originalId" : "55eda29c-948a-46b9-8ae5-1f95e638c3ce",
                    "name" : "入库类型",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "手动新增",
                        "value" : "0"
                      }, {
                        "name" : "同步新增",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "code" : "MomWarehousingType"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomWeldedParts",
                    "id" : "cf613d0d-dc8b-4749-907e-d621c206dbac",
                    "label" : "momWeldedParts",
                    "bindingPath" : "momWeldedParts",
                    "bindingField" : "momWeldedParts",
                    "originalId" : "cf613d0d-dc8b-4749-907e-d621c206dbac",
                    "name" : "焊接部位",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomWeldedParts"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomTranshipmentHW",
                    "id" : "d6fb92b4-5753-40c4-97ac-eb3abe076c81",
                    "label" : "momTranshipmentHW",
                    "bindingPath" : "momTranshipmentHW",
                    "bindingField" : "momTranshipmentHW",
                    "originalId" : "d6fb92b4-5753-40c4-97ac-eb3abe076c81",
                    "name" : "转运货位",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momTranshipmentHW",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW",
                        "id" : "ff672858-88d2-4dc6-95ae-d69ab6f2f55b",
                        "label" : "momTranshipmentHW",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW",
                        "bindingField" : "momTranshipmentHW",
                        "originalId" : "ff672858-88d2-4dc6-95ae-d69ab6f2f55b",
                        "name" : "转运货位",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomTranshipmentHW"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_ID",
                        "id" : "5384a6ad-69bd-4c48-869c-d59ba071f826",
                        "label" : "momTranshipmentHW_ID",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW_ID",
                        "bindingField" : "momTranshipmentHW_MomTranshipmentHW_ID",
                        "originalId" : "5384a6ad-69bd-4c48-869c-d59ba071f826",
                        "name" : "主键",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomTranshipmentHW.MomTranshipmentHW_MomGoodsAllocation",
                        "id" : "af202435-437d-4f18-8b47-0df8b3a82789",
                        "label" : "momTranshipmentHW_MomGoodsAllocation",
                        "bindingPath" : "momTranshipmentHW.momTranshipmentHW_MomGoodsAllocation",
                        "bindingField" : "momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation",
                        "originalId" : "af202435-437d-4f18-8b47-0df8b3a82789",
                        "name" : "货位",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomGoodsAllocation"
                      } ],
                      "name" : "DGMOMGLLJJCKGLHWXXFF67",
                      "displayName" : "货位信息"
                    },
                    "code" : "MomTranshipmentHW"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomTranshipmentKQ",
                    "id" : "796f446e-8082-4e6c-9bbb-afe654a935e8",
                    "label" : "momTranshipmentKQ",
                    "bindingPath" : "momTranshipmentKQ",
                    "bindingField" : "momTranshipmentKQ",
                    "originalId" : "796f446e-8082-4e6c-9bbb-afe654a935e8",
                    "name" : "转运库区",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momTranshipmentKQ",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ",
                        "id" : "2f0c1f0c-b7cb-4eea-99a2-2e49968cb19d",
                        "label" : "momTranshipmentKQ",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ",
                        "bindingField" : "momTranshipmentKQ",
                        "originalId" : "2f0c1f0c-b7cb-4eea-99a2-2e49968cb19d",
                        "name" : "转运库区",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomTranshipmentKQ"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_ID",
                        "id" : "4849a30d-7681-471a-a3e2-9c88ed709c8d",
                        "label" : "momTranshipmentKQ_ID",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ_ID",
                        "bindingField" : "momTranshipmentKQ_MomTranshipmentKQ_ID",
                        "originalId" : "4849a30d-7681-471a-a3e2-9c88ed709c8d",
                        "name" : "主键",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "path" : "MomTranshipmentKQ.MomTranshipmentKQ_MomReservoirAreaName",
                        "id" : "a205e2b8-f6ca-46a0-a00f-69d7c01daa4b",
                        "label" : "momTranshipmentKQ_MomReservoirAreaName",
                        "bindingPath" : "momTranshipmentKQ.momTranshipmentKQ_MomReservoirAreaName",
                        "bindingField" : "momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName",
                        "originalId" : "a205e2b8-f6ca-46a0-a00f-69d7c01daa4b",
                        "name" : "库区名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "code" : "MomReservoirAreaName"
                      } ],
                      "name" : "DGMOMGLLJJCKGLKQXX2f0c",
                      "displayName" : "库区信息"
                    },
                    "code" : "MomTranshipmentKQ"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomJobNumber",
                    "id" : "b1d562a5-ab1e-46b9-8367-476b60040cfa",
                    "label" : "momJobNumber",
                    "bindingPath" : "momJobNumber",
                    "bindingField" : "momJobNumber",
                    "originalId" : "b1d562a5-ab1e-46b9-8367-476b60040cfa",
                    "name" : "工号",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomComponentDrawing",
                    "id" : "1457d63a-b2d2-47a2-863f-3a51375bc67a",
                    "label" : "momComponentDrawing",
                    "bindingPath" : "momComponentDrawing",
                    "bindingField" : "momComponentDrawing",
                    "originalId" : "1457d63a-b2d2-47a2-863f-3a51375bc67a",
                    "name" : "部件图号",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomComponentDrawing"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomIsSpecialUse",
                    "id" : "e3985f38-bd68-43dc-9891-b9a3f77c0361",
                    "label" : "momIsSpecialUse",
                    "bindingPath" : "momIsSpecialUse",
                    "bindingField" : "momIsSpecialUse",
                    "originalId" : "e3985f38-bd68-43dc-9891-b9a3f77c0361",
                    "name" : "是否专用",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "code" : "MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomBakingCount",
                    "id" : "c19fcca5-d4a7-4f5d-bd9f-17ead37d1217",
                    "label" : "momBakingCount",
                    "bindingPath" : "momBakingCount",
                    "bindingField" : "momBakingCount",
                    "originalId" : "c19fcca5-d4a7-4f5d-bd9f-17ead37d1217",
                    "name" : "烘焙次数",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomBakingCount"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomOutboundId",
                    "id" : "226f4578-158c-4952-a925-e328d226af32",
                    "label" : "momOutboundId",
                    "bindingPath" : "momOutboundId",
                    "bindingField" : "momOutboundId",
                    "originalId" : "226f4578-158c-4952-a925-e328d226af32",
                    "name" : "出库明细id",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomOutboundId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomInitialQty",
                    "id" : "69ed5265-6161-42e0-9a09-d4e432110206",
                    "label" : "momInitialQty",
                    "bindingPath" : "momInitialQty",
                    "bindingField" : "momInitialQty",
                    "originalId" : "69ed5265-6161-42e0-9a09-d4e432110206",
                    "name" : "原始出库数量",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "code" : "MomInitialQty"
                  } ],
                  "name" : "LJSLCRKMX",
                  "displayName" : "申领出入库明细"
                },
                "code" : "LJSLCRKMX"
              } ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "ID",
                "id" : "0f46b2ad-5c69-4cbb-8622-2a5685fcf87b",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "originalId" : "0f46b2ad-5c69-4cbb-8622-2a5685fcf87b",
                "name" : "主键",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "Version",
                "id" : "a3d23e16-643b-4b2e-a501-2631c89f31f7",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "originalId" : "a3d23e16-643b-4b2e-a501-2631c89f31f7",
                "name" : "版本",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "code" : "Version"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomNumber",
                "id" : "eb1d41d6-e4a4-40c0-afff-fa7b2647655c",
                "label" : "momNumber",
                "bindingPath" : "momNumber",
                "bindingField" : "momNumber",
                "originalId" : "eb1d41d6-e4a4-40c0-afff-fa7b2647655c",
                "name" : "单据编号",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomDocumentTime",
                "id" : "c4f73591-91eb-42d7-8787-9240ae50ab7b",
                "label" : "momDocumentTime",
                "bindingPath" : "momDocumentTime",
                "bindingField" : "momDocumentTime",
                "originalId" : "c4f73591-91eb-42d7-8787-9240ae50ab7b",
                "name" : "单据时间",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "code" : "MomDocumentTime"
              }, {
                "$type" : "ComplexField",
                "path" : "MomWarehouse",
                "id" : "bae1d84e-f218-45f0-8cbf-c5b51937a981",
                "label" : "momWarehouse",
                "bindingPath" : "momWarehouse",
                "bindingField" : "momWarehouse",
                "originalId" : "bae1d84e-f218-45f0-8cbf-c5b51937a981",
                "name" : "出入库仓库",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momWarehouse",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomWarehouse.MomWarehouse",
                    "id" : "4436edb0-d0ff-41f6-ad68-d0905bd03e76",
                    "label" : "momWarehouse",
                    "bindingPath" : "momWarehouse.momWarehouse",
                    "bindingField" : "momWarehouse",
                    "originalId" : "4436edb0-d0ff-41f6-ad68-d0905bd03e76",
                    "name" : "出入库仓库",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomWarehouse"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomWarehouse.MomWarehouse_MomWarehouseName",
                    "id" : "824183ac-0f29-45de-8cea-b0947ea16ae8",
                    "label" : "momWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouse.momWarehouse_MomWarehouseName",
                    "bindingField" : "momWarehouse_MomWarehouse_MomWarehouseName",
                    "originalId" : "824183ac-0f29-45de-8cea-b0947ea16ae8",
                    "name" : "仓库名称",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "MomWarehouseName"
                  } ],
                  "name" : "DGMOMGLLJJCKGLCKXX4436",
                  "displayName" : "仓库信息"
                },
                "code" : "MomWarehouse"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomDocumentStatus",
                "id" : "7f1309d5-5d7b-4aea-ba4b-892de4d82cd3",
                "label" : "momDocumentStatus",
                "bindingPath" : "momDocumentStatus",
                "bindingField" : "momDocumentStatus",
                "originalId" : "7f1309d5-5d7b-4aea-ba4b-892de4d82cd3",
                "name" : "单据状态",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 255,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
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
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "code" : "MomDocumentStatus"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomHandledBy",
                "id" : "7e8cb9df-daba-48d1-bbdf-1cd28ef4d478",
                "label" : "momHandledBy",
                "bindingPath" : "momHandledBy",
                "bindingField" : "momHandledBy",
                "originalId" : "7e8cb9df-daba-48d1-bbdf-1cd28ef4d478",
                "name" : "经手人",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomHandledBy"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomJobNumber",
                "id" : "bac53c7d-f010-4ab0-89e7-ff27631273a7",
                "label" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "bindingField" : "momJobNumber",
                "originalId" : "bac53c7d-f010-4ab0-89e7-ff27631273a7",
                "name" : "工号",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomJobNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomApplicant",
                "id" : "aa975653-df38-464a-b5cf-551d76e40d69",
                "label" : "momApplicant",
                "bindingPath" : "momApplicant",
                "bindingField" : "momApplicant",
                "originalId" : "aa975653-df38-464a-b5cf-551d76e40d69",
                "name" : "申请人",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomApplicant"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomAssignmentGroup",
                "id" : "56ccd1f8-85d0-456d-b7c1-8958eeb4f2a7",
                "label" : "momAssignmentGroup",
                "bindingPath" : "momAssignmentGroup",
                "bindingField" : "momAssignmentGroup",
                "originalId" : "56ccd1f8-85d0-456d-b7c1-8958eeb4f2a7",
                "name" : "所属作业组",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomAssignmentGroup"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomDocumentType",
                "id" : "1e320299-4f08-4053-a53e-915bc1b6ccd1",
                "label" : "momDocumentType",
                "bindingPath" : "momDocumentType",
                "bindingField" : "momDocumentType",
                "originalId" : "1e320299-4f08-4053-a53e-915bc1b6ccd1",
                "name" : "单据类型",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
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
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "code" : "MomDocumentType"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomComponentDrawing",
                "id" : "4ae036a2-80f5-45bf-b94a-95f2c71e2d9e",
                "label" : "momComponentDrawing",
                "bindingPath" : "momComponentDrawing",
                "bindingField" : "momComponentDrawing",
                "originalId" : "4ae036a2-80f5-45bf-b94a-95f2c71e2d9e",
                "name" : "部件图号",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomComponentDrawing"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomProcessName",
                "id" : "a3af9d35-a8c0-4dbe-bb59-eba09a69496b",
                "label" : "momProcessName",
                "bindingPath" : "momProcessName",
                "bindingField" : "momProcessName",
                "originalId" : "a3af9d35-a8c0-4dbe-bb59-eba09a69496b",
                "name" : "工序名称",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomProcessName"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy1",
                "id" : "c9de518f-81e3-4fee-b141-9b49c64edae2",
                "label" : "momBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1",
                "originalId" : "c9de518f-81e3-4fee-b141-9b49c64edae2",
                "name" : "备用字段1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy1"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy2",
                "id" : "ca24a264-7445-44bc-b1f3-08c6c5f81a7f",
                "label" : "momBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2",
                "originalId" : "ca24a264-7445-44bc-b1f3-08c6c5f81a7f",
                "name" : "备用字段2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy2"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy3",
                "id" : "25d01514-7bff-4ca0-8169-6e347b0e5926",
                "label" : "momBy3",
                "bindingPath" : "momBy3",
                "bindingField" : "momBy3",
                "originalId" : "25d01514-7bff-4ca0-8169-6e347b0e5926",
                "name" : "备用字段3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy3"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy4",
                "id" : "b546fc21-e485-4e96-be87-69f09f7644c6",
                "label" : "momBy4",
                "bindingPath" : "momBy4",
                "bindingField" : "momBy4",
                "originalId" : "b546fc21-e485-4e96-be87-69f09f7644c6",
                "name" : "备用字段4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy4"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy5",
                "id" : "969db3c5-c2a9-4335-8530-0e7981d8cada",
                "label" : "momBy5",
                "bindingPath" : "momBy5",
                "bindingField" : "momBy5",
                "originalId" : "969db3c5-c2a9-4335-8530-0e7981d8cada",
                "name" : "备用字段5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy5"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy6",
                "id" : "99000746-320f-48e9-b83f-c3d9f2bb4a30",
                "label" : "momBy6",
                "bindingPath" : "momBy6",
                "bindingField" : "momBy6",
                "originalId" : "99000746-320f-48e9-b83f-c3d9f2bb4a30",
                "name" : "备用字段6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy6"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy7",
                "id" : "eb65e781-82f0-419f-91cd-387f9d6bec3b",
                "label" : "momBy7",
                "bindingPath" : "momBy7",
                "bindingField" : "momBy7",
                "originalId" : "eb65e781-82f0-419f-91cd-387f9d6bec3b",
                "name" : "备用字段7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy7"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy8",
                "id" : "bd3a57a8-e2f6-424a-9568-4f5822a6b0b6",
                "label" : "momBy8",
                "bindingPath" : "momBy8",
                "bindingField" : "momBy8",
                "originalId" : "bd3a57a8-e2f6-424a-9568-4f5822a6b0b6",
                "name" : "备用字段8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy8"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy9",
                "id" : "cdadfdf5-fdf6-48a8-a166-05475b562e86",
                "label" : "momBy9",
                "bindingPath" : "momBy9",
                "bindingField" : "momBy9",
                "originalId" : "cdadfdf5-fdf6-48a8-a166-05475b562e86",
                "name" : "备用字段9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy9"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBy10",
                "id" : "2c118fc5-6a02-49ea-a168-5719b9b9dda2",
                "label" : "momBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10",
                "originalId" : "2c118fc5-6a02-49ea-a168-5719b9b9dda2",
                "name" : "备用字段10",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBy10"
              }, {
                "$type" : "ComplexField",
                "path" : "MomCreateEdit",
                "id" : "4dbbefc6-bb8f-435f-8566-f96b5d3691f5",
                "label" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "originalId" : "4dbbefc6-bb8f-435f-8566-f96b5d3691f5",
                "name" : "数据新增和更新的人和时间",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo4dbb",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomCreateEdit.CreatedBy",
                    "id" : "4dbbefc6-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "name" : "创建人",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomCreateEdit.CreatedOn",
                    "id" : "4dbbefc6-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "name" : "创建时间",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "code" : "CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "id" : "4dbbefc6-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "name" : "最后修改人",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "code" : "LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "id" : "4dbbefc6-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "name" : "最后修改时间",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "code" : "LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "code" : "MomCreateEdit"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomlsAbandon",
                "id" : "d3b1e2ee-e9db-45a2-ab84-27f172c958d4",
                "label" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "originalId" : "d3b1e2ee-e9db-45a2-ab84-27f172c958d4",
                "name" : "是否弃用(0:否，1: 是)",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "code" : "MomlsAbandon"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomDataState",
                "id" : "68aa3fd7-646e-4e46-a878-2d6f2ede60ff",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "originalId" : "68aa3fd7-646e-4e46-a878-2d6f2ede60ff",
                "name" : "数据状态(0:有效，1:无效)",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "code" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "Workshopld",
                "id" : "98afd4ae-08fa-4eba-9ce7-b71901d35743",
                "label" : "workshopld",
                "bindingPath" : "workshopld",
                "bindingField" : "workshopld",
                "originalId" : "98afd4ae-08fa-4eba-9ce7-b71901d35743",
                "name" : "数据所属车间",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "Workshopld"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomNotes",
                "id" : "9c940e8d-91a8-439f-86b4-035c395669a3",
                "label" : "momNotes",
                "bindingPath" : "momNotes",
                "bindingField" : "momNotes",
                "originalId" : "9c940e8d-91a8-439f-86b4-035c395669a3",
                "name" : "备注",
                "type" : {
                  "$type" : "StringType",
                  "length" : 4000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomNotes"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomIssuedBy",
                "id" : "e829adbd-6bbc-41a3-9b5e-1cb958581a34",
                "label" : "momIssuedBy",
                "bindingPath" : "momIssuedBy",
                "bindingField" : "momIssuedBy",
                "originalId" : "e829adbd-6bbc-41a3-9b5e-1cb958581a34",
                "name" : "发放人",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomIssuedBy"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomWarehouseName",
                "id" : "dad42c1f-8ad0-4c78-8eae-3742326a7c94",
                "label" : "momWarehouseName",
                "bindingPath" : "momWarehouseName",
                "bindingField" : "momWarehouseName",
                "originalId" : "dad42c1f-8ad0-4c78-8eae-3742326a7c94",
                "name" : "出入库仓库名称",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomWarehouseName"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBorrowAndLendUnits",
                "id" : "cd605f3f-83e6-4a27-bed4-4a881b546902",
                "label" : "momBorrowAndLendUnits",
                "bindingPath" : "momBorrowAndLendUnits",
                "bindingField" : "momBorrowAndLendUnits",
                "originalId" : "cd605f3f-83e6-4a27-bed4-4a881b546902",
                "name" : "借出入单位id",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBorrowAndLendUnits"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomBorrowAndLendUnitsName",
                "id" : "b9cecfb3-5d30-443c-8386-1e10ac399e4c",
                "label" : "momBorrowAndLendUnitsName",
                "bindingPath" : "momBorrowAndLendUnitsName",
                "bindingField" : "momBorrowAndLendUnitsName",
                "originalId" : "b9cecfb3-5d30-443c-8386-1e10ac399e4c",
                "name" : "借出入单位名称",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomBorrowAndLendUnitsName"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomReportLossesType",
                "id" : "f3640bc1-7f29-4cb0-b5ab-0edd7ffed522",
                "label" : "momReportLossesType",
                "bindingPath" : "momReportLossesType",
                "bindingField" : "momReportLossesType",
                "originalId" : "f3640bc1-7f29-4cb0-b5ab-0edd7ffed522",
                "name" : "报损类型",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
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
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "code" : "MomReportLossesType"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "path" : "MomReviewer",
                "id" : "68ab290a-be9e-44a6-b718-15bc565f7b68",
                "label" : "momReviewer",
                "bindingPath" : "momReviewer",
                "bindingField" : "momReviewer",
                "originalId" : "68ab290a-be9e-44a6-b718-15bc565f7b68",
                "name" : "审核人",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "code" : "MomReviewer"
              } ],
              "name" : "DGMOMGLLJJCKGLSLCRK",
              "displayName" : "申领出入库信息"
            },
            "code" : "DGMOMGLLJJCKGLSLCRK"
          } ],
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/QTHCVIEW_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "查看详情_frm",
          "code" : "QTHCVIEW_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "QTHCVIEW_state_machine",
          "name" : "查看详情_frm",
          "uri" : "934dc8c6-fb5c-45ad-9089-3e505dce78ab",
          "code" : "QTHCVIEW_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ ],
          "stateMachine" : "QTHCVIEW_state_machine",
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
            "id" : "60711e30-1caa-46b4-93a0-58fbfe6043a6",
            "code" : "rootviewmodelhongchong1",
            "name" : "红冲点击事件1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "hongchong",
            "cmpId" : "aad4707d-2510-498b-9b78-04928f7d183e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "申领出入库信息",
          "fields" : [ {
            "type" : "Form",
            "id" : "eb1d41d6-e4a4-40c0-afff-fa7b2647655c",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c4f73591-91eb-42d7-8787-9240ae50ab7b",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "824183ac-0f29-45de-8cea-b0947ea16ae8",
            "fieldName" : "momWarehouse_MomWarehouse_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "7e8cb9df-daba-48d1-bbdf-1cd28ef4d478",
            "fieldName" : "momHandledBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "aa975653-df38-464a-b5cf-551d76e40d69",
            "fieldName" : "momApplicant",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "56ccd1f8-85d0-456d-b7c1-8958eeb4f2a7",
            "fieldName" : "momAssignmentGroup",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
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
            "id" : "152b1a9a-cca4-4177-adf8-b86aa992e1e7",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "89bb91f7-6840-4186-8aee-1fa7024919b4",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f50cd9aa-06f1-4756-a799-5f2cbc6f3229",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bbeb63cf-946f-4516-9b44-73b741099c06",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f7893555-a7e2-42c2-a072-4c54d4e4be10",
            "fieldName" : "momMaterialId_MomMaterialId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "6900b555-3660-4636-b183-7c07f8f478d9",
            "fieldName" : "momQuantity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "6da41a5a-4e5b-4255-9323-d9c78aa6eeeb",
            "fieldName" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "389652a3-5dc3-425c-812a-ce63751db3d1",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "7f8eefd1-7053-4702-8039-f4b7c2968da7",
            "fieldName" : "momInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bb2f8aa1-43aa-418d-8768-f4e1b6d03884",
            "fieldName" : "momPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c19fcca5-d4a7-4f5d-bd9f-17ead37d1217",
            "fieldName" : "momBakingCount",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "e3985f38-bd68-43dc-9891-b9a3f77c0361",
            "fieldName" : "momIsSpecialUse",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          } ],
          "states" : [ ],
          "bindTo" : "/ljslcrkmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "2f9aa130-f39a-47ce-b600-a60a5de2b7c3",
            "code" : "ljslcrkmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "efef5880-3802-4b0d-9fda-4f478e716090",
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
          "onInit" : "Load1",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'查看详情'}}</h4>"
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
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "Save1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "Cancel1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : false,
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
                            "visible" : false,
                            "click" : "root-viewmodel.ljslcrkmx-component-viewmodel.ljslcrkmxAddItem1"
                          }, {
                            "id" : "ljslcrkmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.ljslcrkmx-component-viewmodel.ljslcrkmxRemoveItem1"
                          }, {
                            "id" : "tabToolbarItem-hlyy",
                            "type" : "TabToolbarItem",
                            "title" : "红冲",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelhongchong1"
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
                "id" : "momNumber_eb1d41d6_y7r1",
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
                  "field" : "eb1d41d6-e4a4-40c0-afff-fa7b2647655c",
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
                "updateOn" : "blur"
              }, {
                "id" : "momDocumentTime_c4f73591_tnah",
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
                  "field" : "c4f73591-91eb-42d7-8787-9240ae50ab7b",
                  "fullPath" : "MomDocumentTime"
                },
                "readonly" : true,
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
                "updateOn" : "blur"
              }, {
                "id" : "momWarehouse_MomWarehouse_MomWarehouseName_824183ac_ccmt",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouse_MomWarehouse_MomWarehouseName",
                  "field" : "824183ac-0f29-45de-8cea-b0947ea16ae8",
                  "fullPath" : "MomWarehouse.MomWarehouse_MomWarehouseName"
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
                "path" : "momWarehouse.momWarehouse_MomWarehouseName",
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
                "id" : "momHandledBy_7e8cb9df_ie8s",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "经手人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy",
                  "field" : "7e8cb9df-daba-48d1-bbdf-1cd28ef4d478",
                  "fullPath" : "MomHandledBy"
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
                "path" : "momHandledBy",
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
                "id" : "momApplicant_aa975653_4q6u",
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
                  "field" : "aa975653-df38-464a-b5cf-551d76e40d69",
                  "fullPath" : "MomApplicant"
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
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momAssignmentGroup_56ccd1f8_wsnf",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "所属作业组",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssignmentGroup",
                  "field" : "56ccd1f8-85d0-456d-b7c1-8958eeb4f2a7",
                  "fullPath" : "MomAssignmentGroup"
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
                "path" : "momAssignmentGroup",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "152b1a9a-cca4-4177-adf8-b86aa992e1e7",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_hkb1",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "field" : "152b1a9a-cca4-4177-adf8-b86aa992e1e7"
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "89bb91f7-6840-4186-8aee-1fa7024919b4",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_3n90",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "field" : "89bb91f7-6840-4186-8aee-1fa7024919b4"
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
                  "path" : "momMaterialId.momMaterialId_MomMaterialName",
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
                "id" : "momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "f50cd9aa-06f1-4756-a799-5f2cbc6f3229",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMark_f50cd9aa_okrm",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMark",
                    "field" : "f50cd9aa-06f1-4756-a799-5f2cbc6f3229"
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
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "bbeb63cf-946f-4516-9b44-73b741099c06",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_3j1x",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "field" : "bbeb63cf-946f-4516-9b44-73b741099c06"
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
                "id" : "momMaterialId_MomMaterialId_MomUnit_f7893555_ayew",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomUnit",
                  "field" : "f7893555-a7e2-42c2-a072-4c54d4e4be10",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomUnit"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomUnit_f7893555_2tfd",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomUnit",
                    "field" : "f7893555-a7e2-42c2-a072-4c54d4e4be10"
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
                "id" : "momIsSpecialUse_e3985f38_abdf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否专用",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIsSpecialUse",
                  "field" : "e3985f38-bd68-43dc-9891-b9a3f77c0361",
                  "fullPath" : "MomIsSpecialUse"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momIsSpecialUse",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momIsSpecialUse_e3985f38_vem7",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "是否专用",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momIsSpecialUse",
                    "field" : "e3985f38-bd68-43dc-9891-b9a3f77c0361",
                    "fullPath" : "MomIsSpecialUse"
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
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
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
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momIsSpecialUse",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "否",
                  "value" : "0"
                }, {
                  "name" : "是",
                  "value" : "1"
                } ],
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
                  "type" : "enum"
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
                "id" : "momQuantity_6900b555_5h0y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出入库数量",
                "captionTemplate" : null,
                "dataField" : "momQuantity",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momQuantity",
                  "field" : "6900b555-3660-4636-b183-7c07f8f478d9",
                  "fullPath" : "MomQuantity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momQuantity_6900b555_lewo",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "出入库数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momQuantity",
                    "field" : "6900b555-3660-4636-b183-7c07f8f478d9"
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
                  "path" : "momQuantity",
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
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "6da41a5a-4e5b-4255-9323-d9c78aa6eeeb",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_dl69",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "6da41a5a-4e5b-4255-9323-d9c78aa6eeeb"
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "389652a3-5dc3-425c-812a-ce63751db3d1",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_hfo1",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "field" : "389652a3-5dc3-425c-812a-ce63751db3d1"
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
                "id" : "momInspectionCode_7f8eefd1_902g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "7f8eefd1-7053-4702-8039-f4b7c2968da7",
                  "fullPath" : "MomInspectionCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionCode_7f8eefd1_m9yp",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionCode",
                    "field" : "7f8eefd1-7053-4702-8039-f4b7c2968da7"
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
                "id" : "momPeriodValidity_bb2f8aa1_qxe7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "bb2f8aa1-43aa-418d-8768-f4e1b6d03884",
                  "fullPath" : "MomPeriodValidity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPeriodValidity_bb2f8aa1_vei6",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPeriodValidity",
                    "field" : "bb2f8aa1-43aa-418d-8768-f4e1b6d03884"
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
                "id" : "momBakingCount_c19fcca5_el2z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "captionTemplate" : null,
                "dataField" : "momBakingCount",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "c19fcca5-d4a7-4f5d-bd9f-17ead37d1217",
                  "fullPath" : "MomBakingCount"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBakingCount_c19fcca5_8zru",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "烘焙次数",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBakingCount",
                    "field" : "c19fcca5-d4a7-4f5d-bd9f-17ead37d1217"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 0,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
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
                "captionTipStyler" : ""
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
              "styler" : "(rowData) => {\r\n    if ((rowData.momRedRush == '2')) {\r\n        return {\r\n            style: {\r\n                \"font-size\":\"20px\",\r\n                color: '#d13d48',\r\n                background: '#fff'\r\n            }\r\n        }\r\n    }\r\n    else if (rowData.momRedRush=='1') {\r\n        return {\r\n            style: {\r\n                \"font-size\":\"20px\",                \r\n                color: '#07bad6',\r\n                background: '#fff'\r\n            }\r\n        }\r\n    } else {\r\n        return {\r\n            style: {\r\n                \"font-size\":\"20px\",                \r\n                color: '#1e1e1e',\r\n                background: '#fff'\r\n            }\r\n        }\r\n    }\r\n}",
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
              "allowEmpty" : true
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
            "host" : "2f9aa130-f39a-47ce-b600-a60a5de2b7c3",
            "handler" : "AddItem"
          }, {
            "host" : "efef5880-3802-4b0d-9fda-4f478e716090",
            "handler" : "RemoveItem"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "e0b1caaa-048b-4b50-9477-f790eeb06828",
            "handler" : "Load"
          } ]
        }, {
          "id" : "aad4707d-2510-498b-9b78-04928f7d183e",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "name" : "QTHCVIEW_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "60711e30-1caa-46b4-93a0-58fbfe6043a6",
            "handler" : "hongchong"
          } ],
          "code" : "QTHCVIEW_frm_Controller",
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
          "events" : [ ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "100d2d9b-e4a0-4b94-8a42-d869d06f453e",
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
                "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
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
                "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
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
                "id" : "2f9aa130-f39a-47ce-b600-a60a5de2b7c3",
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
                "id" : "efef5880-3802-4b0d-9fda-4f478e716090",
                "label" : "ljslcrkmxRemoveItem1",
                "name" : "删除一条子表数据",
                "handlerName" : "RemoveItem",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除子表数据的标识",
                  "value" : "{DATA~/#{ljslcrkmx-component}/ljslcrkmxs/id}"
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
            "id" : "tabToolbarItem-hlyy",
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
                "id" : "60711e30-1caa-46b4-93a0-58fbfe6043a6",
                "label" : "rootviewmodelhongchong1",
                "name" : "红冲点击事件1",
                "handlerName" : "hongchong",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "aad4707d-2510-498b-9b78-04928f7d183e",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "aad4707d-2510-498b-9b78-04928f7d183e",
                "label" : "QTHCVIEW_frm_Controller",
                "name" : "查看详情_frm_Controller"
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
                "id" : "2f9aa130-f39a-47ce-b600-a60a5de2b7c3",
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
        "enableServerSideChangeDetection" : true
      }
    },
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