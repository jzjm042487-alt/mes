{
  "Header" : {
    "Code" : "RCLLCZCBList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "热处理炉次暂存列表",
    "FileName" : "RCLLCZCBList.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "热处理炉次暂存列表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "31d4e88e-f6e2-447b-a3b3-4a069f37f99f",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "8e20f259-ca22-419c-b59f-b926d4e50730",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "RCLLCZCBList.frm",
      "Name" : "RCLLCZCBList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "31d4e88e-f6e2-447b-a3b3-4a069f37f99f",
    "Contents" : {
      "module" : {
        "id" : "RCLLCZCBList",
        "code" : "RCLLCZCBList",
        "name" : "热处理炉次暂存列表",
        "caption" : "热处理炉次暂存列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-10-23T07:55:31.405Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "0dd0b44c-b91e-4c5d-8de0-2bdff52b0b73",
          "eapiCode" : "RCLLCZCBList_frm",
          "eapiName" : "热处理炉次暂存列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "sourceType" : "vo",
          "entities" : [ {
            "code" : "DGMOMGLSYMRCLLCB",
            "name" : "热处理炉次表",
            "id" : "1558b2f2-78ed-4b67-9431-e29a670ce687",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "code" : "DGMOMGLSYMRCLLCMXB",
                "name" : "热处理炉次明细表",
                "id" : "64b231a2-dd51-4efc-bde7-8b7fcbb77a92",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : true,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "name" : "主键",
                    "id" : "a4e02050-369f-4d21-9d73-ddadf03f66f7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "a4e02050-369f-4d21-9d73-ddadf03f66f7",
                    "label" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : true,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "name" : "上级对象主键",
                    "id" : "b9cefd01-e90d-4f3d-aa9c-f61dda2dcec3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "b9cefd01-e90d-4f3d-aa9c-f61dda2dcec3",
                    "label" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomLayerNumber",
                    "bindingField" : "momLayerNumber",
                    "bindingPath" : "momLayerNumber",
                    "name" : "热处理层号",
                    "id" : "890fd474-20b7-4618-a866-5efdbdea1162",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomLayerNumber",
                    "originalId" : "890fd474-20b7-4618-a866-5efdbdea1162",
                    "label" : "momLayerNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomXBKId",
                    "bindingField" : "momXBKId",
                    "bindingPath" : "momXBKId",
                    "name" : "在制品Id",
                    "id" : "f85bba4e-73eb-4671-bdab-9aed89b1b24d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomXBKId",
                    "originalId" : "f85bba4e-73eb-4671-bdab-9aed89b1b24d",
                    "label" : "momXBKId"
                  }, {
                    "$type" : "ComplexField",
                    "code" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "4f6718d6-795b-4537-8152-b326df16f21b",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo4f67",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "CreatedBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "name" : "创建人",
                        "id" : "4f6718d6-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "code" : "CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "name" : "创建时间",
                        "id" : "4f6718d6-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "LastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "name" : "最后修改人",
                        "id" : "4f6718d6-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "code" : "LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "name" : "最后修改时间",
                        "id" : "4f6718d6-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "CreatedById",
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById",
                        "name" : "创建人ID",
                        "id" : "4f6718d6-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                        "label" : "createdById"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "LastChangedById",
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "name" : "最后修改人ID",
                        "id" : "4f6718d6-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                        "label" : "lastChangedById"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "originalId" : "4f6718d6-795b-4537-8152-b326df16f21b",
                    "label" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "8ff252bf-3166-45ac-8c61-73b69cbd1cb1",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "originalId" : "8ff252bf-3166-45ac-8c61-73b69cbd1cb1",
                    "label" : "momDataState"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomHeatTreatmentNum",
                    "bindingField" : "momHeatTreatmentNum",
                    "bindingPath" : "momHeatTreatmentNum",
                    "name" : "热处理数量",
                    "id" : "70e24fd3-6d94-47cc-bda4-18dcaf14686a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHeatTreatmentNum",
                    "originalId" : "70e24fd3-6d94-47cc-bda4-18dcaf14686a",
                    "label" : "momHeatTreatmentNum"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomDispatcherOrderId",
                    "bindingField" : "momDispatcherOrderId",
                    "bindingPath" : "momDispatcherOrderId",
                    "name" : "派工单Id",
                    "id" : "34982f2d-a892-4c0c-bf58-0ce65ceb1a88",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatcherOrderId",
                    "originalId" : "34982f2d-a892-4c0c-bf58-0ce65ceb1a88",
                    "label" : "momDispatcherOrderId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomStyleNumber",
                    "bindingField" : "momStyleNumber",
                    "bindingPath" : "momStyleNumber",
                    "name" : "式样编号",
                    "id" : "89204554-03cb-444e-884a-eba29cae00c0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStyleNumber",
                    "originalId" : "89204554-03cb-444e-884a-eba29cae00c0",
                    "label" : "momStyleNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomDispatcherDetailId",
                    "bindingField" : "momDispatcherDetailId",
                    "bindingPath" : "momDispatcherDetailId",
                    "name" : "派工单详情id",
                    "id" : "3da0ba01-6b0e-47a6-bf77-255ba5ea6e8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatcherDetailId",
                    "originalId" : "3da0ba01-6b0e-47a6-bf77-255ba5ea6e8e",
                    "label" : "momDispatcherDetailId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "code" : "MomSpotCheckScreen",
                    "bindingField" : "momSpotCheckScreen",
                    "bindingPath" : "momSpotCheckScreen",
                    "name" : "抽检管屏",
                    "id" : "b40f1fd1-0b6b-45ec-adc3-d384d542ac98",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "最顶层管屏",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "中间层管屏",
                        "value" : "1"
                      }, {
                        "disabled" : false,
                        "name" : "最底层管屏",
                        "value" : "2"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "MomSpotCheckScreen",
                    "originalId" : "b40f1fd1-0b6b-45ec-adc3-d384d542ac98",
                    "label" : "momSpotCheckScreen"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomPosition",
                    "bindingField" : "momPosition",
                    "bindingPath" : "momPosition",
                    "name" : "位置",
                    "id" : "441820f6-de64-4ccd-b567-7fcf29200b93",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPosition",
                    "originalId" : "441820f6-de64-4ccd-b567-7fcf29200b93",
                    "label" : "momPosition"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomMaterial",
                    "bindingField" : "momMaterial",
                    "bindingPath" : "momMaterial",
                    "name" : "材质",
                    "id" : "a09d6b4c-65f7-4664-93e9-df700ae730d2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterial",
                    "originalId" : "a09d6b4c-65f7-4664-93e9-df700ae730d2",
                    "label" : "momMaterial"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomSpecifications",
                    "bindingField" : "momSpecifications",
                    "bindingPath" : "momSpecifications",
                    "name" : "规格",
                    "id" : "338c92d6-f393-4d8e-9c29-594e2e0b3ff6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSpecifications",
                    "originalId" : "338c92d6-f393-4d8e-9c29-594e2e0b3ff6",
                    "label" : "momSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "jobNumber",
                    "bindingField" : "jobNumber",
                    "bindingPath" : "jobNumber",
                    "name" : "工号",
                    "id" : "554e3171-35fa-4169-8018-f1a80f65ddf0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "jobNumber",
                    "originalId" : "554e3171-35fa-4169-8018-f1a80f65ddf0",
                    "label" : "jobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "partNumber",
                    "bindingField" : "partNumber",
                    "bindingPath" : "partNumber",
                    "name" : "部件号",
                    "id" : "06cfa6a1-c7ad-4c07-8c8c-e732b996eac2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "partNumber",
                    "originalId" : "06cfa6a1-c7ad-4c07-8c8c-e732b996eac2",
                    "label" : "partNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "compNumber",
                    "bindingField" : "compNumber",
                    "bindingPath" : "compNumber",
                    "name" : "零件图号",
                    "id" : "61a377d6-cc3f-4a0d-98c1-daa4b4078809",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "compNumber",
                    "originalId" : "61a377d6-cc3f-4a0d-98c1-daa4b4078809",
                    "label" : "compNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "batchNo",
                    "bindingField" : "batchNo",
                    "bindingPath" : "batchNo",
                    "name" : "批次号",
                    "id" : "ab1b8f1d-356b-4d2d-bc14-b982723c51d3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "batchNo",
                    "originalId" : "ab1b8f1d-356b-4d2d-bc14-b982723c51d3",
                    "label" : "batchNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "materialForm",
                    "bindingField" : "materialForm",
                    "bindingPath" : "materialForm",
                    "name" : "物料形式",
                    "id" : "63800798-befc-4309-afae-9981e05b4178",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "materialForm",
                    "originalId" : "63800798-befc-4309-afae-9981e05b4178",
                    "label" : "materialForm"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "code" : "isQualified",
                    "bindingField" : "isQualified",
                    "bindingPath" : "isQualified",
                    "name" : "是否合格",
                    "id" : "7e843ede-aba3-46cd-990b-cfb40f3d10d5",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "不合格",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "合格",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "isQualified",
                    "originalId" : "7e843ede-aba3-46cd-990b-cfb40f3d10d5",
                    "label" : "isQualified"
                  } ],
                  "name" : "DGMOMGLSYMRCLLCMXB",
                  "displayName" : "热处理炉次明细表"
                },
                "label" : "dgmomglsymrcllcmxbs"
              }, {
                "code" : "DGMOMGLSYMRCLLCZCB",
                "name" : "热处理炉次明细暂存表",
                "id" : "5035a43d-952d-4260-be72-56030092c194",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : true,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "name" : "主键",
                    "id" : "5d10789c-fa96-4cda-9bc7-6571dcf7c36d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "5d10789c-fa96-4cda-9bc7-6571dcf7c36d",
                    "label" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : true,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "name" : "上级对象主键",
                    "id" : "742b493b-94f2-44c9-928c-88a12151d908",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "742b493b-94f2-44c9-928c-88a12151d908",
                    "label" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomLayerNumber",
                    "bindingField" : "momLayerNumber",
                    "bindingPath" : "momLayerNumber",
                    "name" : "热处理层号",
                    "id" : "fc240c96-8f53-4871-8019-c0ef2f9235b0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomLayerNumber",
                    "originalId" : "fc240c96-8f53-4871-8019-c0ef2f9235b0",
                    "label" : "momLayerNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomXBKId",
                    "bindingField" : "momXBKId",
                    "bindingPath" : "momXBKId",
                    "name" : "在制品Id",
                    "id" : "e6915b77-4fc4-48b3-bdc5-22b57750b772",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomXBKId",
                    "originalId" : "e6915b77-4fc4-48b3-bdc5-22b57750b772",
                    "label" : "momXBKId"
                  }, {
                    "$type" : "ComplexField",
                    "code" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "0cf6e35b-1ec6-40ba-9347-797b6078d9fe",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo0cf6",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "CreatedBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "name" : "创建人",
                        "id" : "0cf6e35b-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "code" : "CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "name" : "创建时间",
                        "id" : "0cf6e35b-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "LastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "name" : "最后修改人",
                        "id" : "0cf6e35b-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "code" : "LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "name" : "最后修改时间",
                        "id" : "0cf6e35b-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "CreatedById",
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById",
                        "name" : "创建人ID",
                        "id" : "0cf6e35b-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                        "label" : "createdById"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "LastChangedById",
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "name" : "最后修改人ID",
                        "id" : "0cf6e35b-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                        "label" : "lastChangedById"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "originalId" : "0cf6e35b-1ec6-40ba-9347-797b6078d9fe",
                    "label" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "68bb41b5-17f2-4aeb-b218-4284ed3b4dc7",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "originalId" : "68bb41b5-17f2-4aeb-b218-4284ed3b4dc7",
                    "label" : "momDataState"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomHeatTreatmentNum",
                    "bindingField" : "momHeatTreatmentNum",
                    "bindingPath" : "momHeatTreatmentNum",
                    "name" : "热处理数量",
                    "id" : "faf87fc3-3035-4cbe-9a33-63f4082612bf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHeatTreatmentNum",
                    "originalId" : "faf87fc3-3035-4cbe-9a33-63f4082612bf",
                    "label" : "momHeatTreatmentNum"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomDispatcherOrderId",
                    "bindingField" : "momDispatcherOrderId",
                    "bindingPath" : "momDispatcherOrderId",
                    "name" : "派工单Id",
                    "id" : "8424d199-b198-4cdc-95aa-1fede6782b9b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatcherOrderId",
                    "originalId" : "8424d199-b198-4cdc-95aa-1fede6782b9b",
                    "label" : "momDispatcherOrderId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomStyleNumber",
                    "bindingField" : "momStyleNumber",
                    "bindingPath" : "momStyleNumber",
                    "name" : "式样编号",
                    "id" : "b43136a6-42f0-415a-8151-e7f59604824e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStyleNumber",
                    "originalId" : "b43136a6-42f0-415a-8151-e7f59604824e",
                    "label" : "momStyleNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomDispatcherDetailId",
                    "bindingField" : "momDispatcherDetailId",
                    "bindingPath" : "momDispatcherDetailId",
                    "name" : "派工单详情id",
                    "id" : "aec20be0-44f3-4b33-a50e-fdc13455a5f1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDispatcherDetailId",
                    "originalId" : "aec20be0-44f3-4b33-a50e-fdc13455a5f1",
                    "label" : "momDispatcherDetailId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "code" : "MomSpotCheckScreen",
                    "bindingField" : "momSpotCheckScreen",
                    "bindingPath" : "momSpotCheckScreen",
                    "name" : "抽检管屏",
                    "id" : "619e75ef-c283-49a1-baa5-c5dbf055cfa1",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "最顶层管屏",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "中间层管屏",
                        "value" : "1"
                      }, {
                        "disabled" : false,
                        "name" : "最底层管屏",
                        "value" : "2"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "MomSpotCheckScreen",
                    "originalId" : "619e75ef-c283-49a1-baa5-c5dbf055cfa1",
                    "label" : "momSpotCheckScreen"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomPosition",
                    "bindingField" : "momPosition",
                    "bindingPath" : "momPosition",
                    "name" : "位置",
                    "id" : "a8e7fa98-b02c-4476-9a52-166378fe0b8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPosition",
                    "originalId" : "a8e7fa98-b02c-4476-9a52-166378fe0b8e",
                    "label" : "momPosition"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomMaterial",
                    "bindingField" : "momMaterial",
                    "bindingPath" : "momMaterial",
                    "name" : "材质",
                    "id" : "35904f44-73d0-4dc8-89db-770f63c9b446",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterial",
                    "originalId" : "35904f44-73d0-4dc8-89db-770f63c9b446",
                    "label" : "momMaterial"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomSpecifications",
                    "bindingField" : "momSpecifications",
                    "bindingPath" : "momSpecifications",
                    "name" : "规格",
                    "id" : "3173ac7f-d167-4acc-99be-a80e1a853bb9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSpecifications",
                    "originalId" : "3173ac7f-d167-4acc-99be-a80e1a853bb9",
                    "label" : "momSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "jobNumber",
                    "bindingField" : "jobNumber",
                    "bindingPath" : "jobNumber",
                    "name" : "工号",
                    "id" : "98592b0e-049d-4b5d-817a-147aa2dbfb17",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "jobNumber",
                    "originalId" : "98592b0e-049d-4b5d-817a-147aa2dbfb17",
                    "label" : "jobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "partNumber",
                    "bindingField" : "partNumber",
                    "bindingPath" : "partNumber",
                    "name" : "部件号",
                    "id" : "da051359-afd4-45f9-b283-d38c43aa477b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "partNumber",
                    "originalId" : "da051359-afd4-45f9-b283-d38c43aa477b",
                    "label" : "partNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "compNumber",
                    "bindingField" : "compNumber",
                    "bindingPath" : "compNumber",
                    "name" : "零件图号",
                    "id" : "cbb7a312-ff79-4f07-8b1b-04ab333cec17",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "compNumber",
                    "originalId" : "cbb7a312-ff79-4f07-8b1b-04ab333cec17",
                    "label" : "compNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "batchNo",
                    "bindingField" : "batchNo",
                    "bindingPath" : "batchNo",
                    "name" : "批次号",
                    "id" : "eb332936-9cbe-49cc-85d5-be5db3a1554f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "batchNo",
                    "originalId" : "eb332936-9cbe-49cc-85d5-be5db3a1554f",
                    "label" : "batchNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "materialForm",
                    "bindingField" : "materialForm",
                    "bindingPath" : "materialForm",
                    "name" : "物料形式",
                    "id" : "b5b2b4a8-c610-4cc4-abf4-c43bfb7cd1a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "materialForm",
                    "originalId" : "b5b2b4a8-c610-4cc4-abf4-c43bfb7cd1a9",
                    "label" : "materialForm"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "code" : "isQualified",
                    "bindingField" : "isQualified",
                    "bindingPath" : "isQualified",
                    "name" : "是否合格",
                    "id" : "da2a6143-1447-44c2-9f03-32cfa4e60446",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "不合格",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "合格",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "isQualified",
                    "originalId" : "da2a6143-1447-44c2-9f03-32cfa4e60446",
                    "label" : "isQualified"
                  } ],
                  "name" : "DGMOMGLSYMRCLLCZCB",
                  "displayName" : "热处理炉次明细暂存表"
                },
                "label" : "dgmomglsymrcllczcbs"
              } ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : true,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键",
                "id" : "a59eec7d-c539-4c76-b341-bae4ca47e9ce",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "a59eec7d-c539-4c76-b341-bae4ca47e9ce",
                "label" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本",
                "id" : "d05dc83b-0c8c-422a-96f7-873fa85361f3",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "d05dc83b-0c8c-422a-96f7-873fa85361f3",
                "label" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomHeatTreatmentMethod",
                "bindingField" : "momHeatTreatmentMethod",
                "bindingPath" : "momHeatTreatmentMethod",
                "name" : "热处理方式",
                "id" : "424114bd-d3c5-47f9-aad2-a5f28243ee8d",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "正火",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "回火",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "退火",
                    "value" : "2"
                  }, {
                    "disabled" : false,
                    "name" : "淬火",
                    "value" : "3"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "path" : "MomHeatTreatmentMethod",
                "originalId" : "424114bd-d3c5-47f9-aad2-a5f28243ee8d",
                "label" : "momHeatTreatmentMethod"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "code" : "MomHeatTreatmentTime",
                "bindingField" : "momHeatTreatmentTime",
                "bindingPath" : "momHeatTreatmentTime",
                "name" : "热处理时间",
                "id" : "30799c1f-5ca5-4270-b36e-31e8af8477a4",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomHeatTreatmentTime",
                "originalId" : "30799c1f-5ca5-4270-b36e-31e8af8477a4",
                "label" : "momHeatTreatmentTime"
              }, {
                "$type" : "ComplexField",
                "code" : "MomEmployeeId",
                "bindingField" : "momEmployeeId",
                "bindingPath" : "momEmployeeId",
                "name" : "热处理执行人",
                "id" : "1e5acd20-f792-4370-b9a7-f01499a8bc87",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momEmployeeId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId.momEmployeeId",
                    "name" : "热处理执行人",
                    "id" : "7c23d3f2-2964-40db-b53f-c839929609f5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId",
                    "originalId" : "7c23d3f2-2964-40db-b53f-c839929609f5",
                    "label" : "momEmployeeId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                    "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                    "name" : "ID",
                    "id" : "f4a38a3f-2bee-422a-a043-a83a34798c99",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_ID",
                    "originalId" : "f4a38a3f-2bee-422a-a043-a83a34798c99",
                    "label" : "momEmployeeId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "Name",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                    "name" : "名称",
                    "id" : "c63434b3-3acc-41c8-8f02-d97c390e0ce5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Name",
                    "originalId" : "c63434b3-3acc-41c8-8f02-d97c390e0ce5",
                    "label" : "momEmployeeId_Name"
                  } ],
                  "name" : "GspUser7c23",
                  "displayName" : "用户"
                },
                "path" : "MomEmployeeId",
                "originalId" : "1e5acd20-f792-4370-b9a7-f01499a8bc87",
                "label" : "momEmployeeId"
              }, {
                "$type" : "ComplexField",
                "code" : "MomEquipmentId",
                "bindingField" : "momEquipmentId",
                "bindingPath" : "momEquipmentId",
                "name" : "热处理设备Id",
                "id" : "2ba250c6-c1b4-47b2-91dc-8997a8c812cd",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momEquipmentId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomEquipmentId",
                    "bindingField" : "momEquipmentId",
                    "bindingPath" : "momEquipmentId.momEquipmentId",
                    "name" : "热处理设备Id",
                    "id" : "aee7679a-2834-4361-90a1-586529baf200",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId",
                    "originalId" : "aee7679a-2834-4361-90a1-586529baf200",
                    "label" : "momEquipmentId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "bindingField" : "momEquipmentId_MomEquipmentId_ID",
                    "bindingPath" : "momEquipmentId.momEquipmentId_ID",
                    "name" : "主键",
                    "id" : "b5d9be97-2b76-46ad-aa54-a2bafddf4ff4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId_ID",
                    "originalId" : "b5d9be97-2b76-46ad-aa54-a2bafddf4ff4",
                    "label" : "momEquipmentId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomEquipmentNumber",
                    "bindingField" : "momEquipmentId_MomEquipmentId_MomEquipmentNumber",
                    "bindingPath" : "momEquipmentId.momEquipmentId_MomEquipmentNumber",
                    "name" : "设备编号",
                    "id" : "2372ef73-700c-4803-abcd-a1e423aaa2c9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId_MomEquipmentNumber",
                    "originalId" : "2372ef73-700c-4803-abcd-a1e423aaa2c9",
                    "label" : "momEquipmentId_MomEquipmentNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomEquipmentName",
                    "bindingField" : "momEquipmentId_MomEquipmentId_MomEquipmentName",
                    "bindingPath" : "momEquipmentId.momEquipmentId_MomEquipmentName",
                    "name" : "设备名称",
                    "id" : "8b45fd0e-328f-416b-9f5c-35405eb5cc7c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId_MomEquipmentName",
                    "originalId" : "8b45fd0e-328f-416b-9f5c-35405eb5cc7c",
                    "label" : "momEquipmentId_MomEquipmentName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomSpecificationModel",
                    "bindingField" : "momEquipmentId_MomEquipmentId_MomSpecificationModel",
                    "bindingPath" : "momEquipmentId.momEquipmentId_MomSpecificationModel",
                    "name" : "规格型号",
                    "id" : "adf76454-d141-44e4-985b-e04932d6c530",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId_MomSpecificationModel",
                    "originalId" : "adf76454-d141-44e4-985b-e04932d6c530",
                    "label" : "momEquipmentId_MomSpecificationModel"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomTypeNumber",
                    "bindingField" : "momEquipmentId_MomEquipmentId_MomTypeNumber",
                    "bindingPath" : "momEquipmentId.momEquipmentId_MomTypeNumber",
                    "name" : "类型编号",
                    "id" : "a664d890-545f-4911-b0fc-246baccd38ec",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId_MomTypeNumber",
                    "originalId" : "a664d890-545f-4911-b0fc-246baccd38ec",
                    "label" : "momEquipmentId_MomTypeNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomTypeName",
                    "bindingField" : "momEquipmentId_MomEquipmentId_MomTypeName",
                    "bindingPath" : "momEquipmentId.momEquipmentId_MomTypeName",
                    "name" : "类型名称",
                    "id" : "e9212b9d-9e4a-4d5f-acb8-ec141add7049",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEquipmentId.MomEquipmentId_MomTypeName",
                    "originalId" : "e9212b9d-9e4a-4d5f-acb8-ec141add7049",
                    "label" : "momEquipmentId_MomTypeName"
                  } ],
                  "name" : "DGMOMGLSYMXTSJSBTZAee7",
                  "displayName" : "设备台账"
                },
                "path" : "MomEquipmentId",
                "originalId" : "2ba250c6-c1b4-47b2-91dc-8997a8c812cd",
                "label" : "momEquipmentId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomFurnaceBatch",
                "bindingField" : "momFurnaceBatch",
                "bindingPath" : "momFurnaceBatch",
                "name" : "炉批次",
                "id" : "7201516a-78fe-461f-8974-f2bd8eae04f4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFurnaceBatch",
                "originalId" : "7201516a-78fe-461f-8974-f2bd8eae04f4",
                "label" : "momFurnaceBatch"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomHeatTreatmentStatus",
                "bindingField" : "momHeatTreatmentStatus",
                "bindingPath" : "momHeatTreatmentStatus",
                "name" : "热处理状态",
                "id" : "4907b0cb-2014-458e-b2b6-eeaf0f3335b7",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "热处理中",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "热处理已完成",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "暂存",
                    "value" : "2"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "path" : "MomHeatTreatmentStatus",
                "originalId" : "4907b0cb-2014-458e-b2b6-eeaf0f3335b7",
                "label" : "momHeatTreatmentStatus"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "a183b537-470a-4f85-956b-fcd8899635b4",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoA183",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人",
                    "id" : "a183b537-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间",
                    "id" : "a183b537-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "a183b537-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "a183b537-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "name" : "创建人ID",
                    "id" : "a183b537-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "label" : "createdById"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "LastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "name" : "最后修改人ID",
                    "id" : "a183b537-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "label" : "lastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "a183b537-470a-4f85-956b-fcd8899635b4",
                "label" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "c10847a4-3c98-4d63-83f5-9b9400668e5c",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "c10847a4-3c98-4d63-83f5-9b9400668e5c",
                "label" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomStandardCardId",
                "bindingField" : "momStandardCardId",
                "bindingPath" : "momStandardCardId",
                "name" : "热处理典卡表Id",
                "id" : "ec7254e9-dbd6-4af0-b577-617d2f70e618",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomStandardCardId",
                "originalId" : "ec7254e9-dbd6-4af0-b577-617d2f70e618",
                "label" : "momStandardCardId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "code" : "MomCompleteTime",
                "bindingField" : "momCompleteTime",
                "bindingPath" : "momCompleteTime",
                "name" : "热处理完成时间",
                "id" : "858dbebf-6a9b-4571-9ab7-61daa38609a2",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomCompleteTime",
                "originalId" : "858dbebf-6a9b-4571-9ab7-61daa38609a2",
                "label" : "momCompleteTime"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCompleteEmployeeId",
                "bindingField" : "momCompleteEmployeeId",
                "bindingPath" : "momCompleteEmployeeId",
                "name" : "热处理完成人",
                "id" : "911a24a9-e29a-4442-9e9d-2cb3f3fbe400",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momCompleteEmployeeId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomCompleteEmployeeId",
                    "bindingField" : "momCompleteEmployeeId",
                    "bindingPath" : "momCompleteEmployeeId.momCompleteEmployeeId",
                    "name" : "热处理完成人",
                    "id" : "9abdad0c-2c3a-4081-91b8-7ebde0ba5c92",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCompleteEmployeeId.MomCompleteEmployeeId",
                    "originalId" : "9abdad0c-2c3a-4081-91b8-7ebde0ba5c92",
                    "label" : "momCompleteEmployeeId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "bindingField" : "momCompleteEmployeeId_MomCompleteEmployeeId_ID",
                    "bindingPath" : "momCompleteEmployeeId.momCompleteEmployeeId_ID",
                    "name" : "ID",
                    "id" : "f59546e2-64f5-4110-a69f-d948e8a7c194",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCompleteEmployeeId.MomCompleteEmployeeId_ID",
                    "originalId" : "f59546e2-64f5-4110-a69f-d948e8a7c194",
                    "label" : "momCompleteEmployeeId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "Name",
                    "bindingField" : "momCompleteEmployeeId_MomCompleteEmployeeId_Name",
                    "bindingPath" : "momCompleteEmployeeId.momCompleteEmployeeId_Name",
                    "name" : "名称",
                    "id" : "b2320d87-afa3-4b92-b585-5b0871db1f48",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCompleteEmployeeId.MomCompleteEmployeeId_Name",
                    "originalId" : "b2320d87-afa3-4b92-b585-5b0871db1f48",
                    "label" : "momCompleteEmployeeId_Name"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "Code",
                    "bindingField" : "momCompleteEmployeeId_MomCompleteEmployeeId_Code",
                    "bindingPath" : "momCompleteEmployeeId.momCompleteEmployeeId_Code",
                    "name" : "编号",
                    "id" : "261916b6-8cc8-48c6-8d0c-c31e16bbaeed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCompleteEmployeeId.MomCompleteEmployeeId_Code",
                    "originalId" : "261916b6-8cc8-48c6-8d0c-c31e16bbaeed",
                    "label" : "momCompleteEmployeeId_Code"
                  } ],
                  "name" : "GspUser9abd",
                  "displayName" : "用户"
                },
                "path" : "MomCompleteEmployeeId",
                "originalId" : "911a24a9-e29a-4442-9e9d-2cb3f3fbe400",
                "label" : "momCompleteEmployeeId"
              }, {
                "$type" : "ComplexField",
                "code" : "MomWorkShopId",
                "bindingField" : "momWorkShopId",
                "bindingPath" : "momWorkShopId",
                "name" : "工厂ID",
                "id" : "604b0e71-3bd3-461e-93d8-0c5e0cb7abc7",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momWorkShopId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomWorkShopId",
                    "bindingField" : "momWorkShopId",
                    "bindingPath" : "momWorkShopId.momWorkShopId",
                    "name" : "工厂ID",
                    "id" : "91ed5f6d-ff94-495f-a6ff-6aa50fc02ff6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId",
                    "originalId" : "91ed5f6d-ff94-495f-a6ff-6aa50fc02ff6",
                    "label" : "momWorkShopId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "bindingField" : "momWorkShopId_MomWorkShopId_ID",
                    "bindingPath" : "momWorkShopId.momWorkShopId_ID",
                    "name" : "主键",
                    "id" : "e00f0ec3-9aa0-430e-9cf6-07ceea99ae78",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_ID",
                    "originalId" : "e00f0ec3-9aa0-430e-9cf6-07ceea99ae78",
                    "label" : "momWorkShopId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomFactoryCode",
                    "bindingField" : "momWorkShopId_MomWorkShopId_MomFactoryCode",
                    "bindingPath" : "momWorkShopId.momWorkShopId_MomFactoryCode",
                    "name" : "工厂编码",
                    "id" : "7fb54a89-8573-4acb-ac75-a3336f44a9a3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryCode",
                    "originalId" : "7fb54a89-8573-4acb-ac75-a3336f44a9a3",
                    "label" : "momWorkShopId_MomFactoryCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomFactoryName",
                    "bindingField" : "momWorkShopId_MomWorkShopId_MomFactoryName",
                    "bindingPath" : "momWorkShopId.momWorkShopId_MomFactoryName",
                    "name" : "工厂名称",
                    "id" : "192e9788-31a4-4e52-b442-539de7bb8b2c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryName",
                    "originalId" : "192e9788-31a4-4e52-b442-539de7bb8b2c",
                    "label" : "momWorkShopId_MomFactoryName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomFactoryShortName",
                    "bindingField" : "momWorkShopId_MomWorkShopId_MomFactoryShortName",
                    "bindingPath" : "momWorkShopId.momWorkShopId_MomFactoryShortName",
                    "name" : "工厂短名",
                    "id" : "22ef27ac-824a-446c-9a52-2b337d2e308e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryShortName",
                    "originalId" : "22ef27ac-824a-446c-9a52-2b337d2e308e",
                    "label" : "momWorkShopId_MomFactoryShortName"
                  } ],
                  "name" : "GCJMSYMGCGL91ed",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkShopId",
                "originalId" : "604b0e71-3bd3-461e-93d8-0c5e0cb7abc7",
                "label" : "momWorkShopId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomQCTaskID",
                "bindingField" : "momQCTaskID",
                "bindingPath" : "momQCTaskID",
                "name" : "质检任务表单ID（自检）",
                "id" : "da0f614a-d49b-4336-853c-5140156a6400",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomQCTaskID",
                "originalId" : "da0f614a-d49b-4336-853c-5140156a6400",
                "label" : "momQCTaskID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "code" : "MomBWTemperature",
                "bindingField" : "momBWTemperature",
                "bindingPath" : "momBWTemperature",
                "name" : "保温温度",
                "id" : "7623f324-440d-40a3-9451-47006cc67699",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomBWTemperature",
                "originalId" : "7623f324-440d-40a3-9451-47006cc67699",
                "label" : "momBWTemperature"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "code" : "MomBWTime",
                "bindingField" : "momBWTime",
                "bindingPath" : "momBWTime",
                "name" : "保温时间",
                "id" : "e443ac8d-709c-4340-a2b1-44c44f979876",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomBWTime",
                "originalId" : "e443ac8d-709c-4340-a2b1-44c44f979876",
                "label" : "momBWTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomCoolMethod",
                "bindingField" : "momCoolMethod",
                "bindingPath" : "momCoolMethod",
                "name" : "冷却方式",
                "id" : "24f63a82-4caa-45d9-8382-affe7980dce8",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "空冷",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "<300度空冷",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "path" : "MomCoolMethod",
                "originalId" : "24f63a82-4caa-45d9-8382-affe7980dce8",
                "label" : "momCoolMethod"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomQCTaskIDZJ",
                "bindingField" : "momQCTaskIDZJ",
                "bindingPath" : "momQCTaskIDZJ",
                "name" : "质检任务表单ID（专检）",
                "id" : "a07864f6-79c6-4a0e-a2e8-65c5280a1d08",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomQCTaskIDZJ",
                "originalId" : "a07864f6-79c6-4a0e-a2e8-65c5280a1d08",
                "label" : "momQCTaskIDZJ"
              } ],
              "name" : "DGMOMGLSYMRCLLCB",
              "displayName" : "热处理炉次表"
            },
            "label" : "dgmomglsymrcllcbs"
          } ],
          "variables" : [ ],
          "code" : "RCLLCZCBList_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/RCLLCZCBList_frm",
          "name" : "热处理炉次暂存列表_frm",
          "id" : "7f32a66c-19f5-4ff1-bfff-d44d19dec065"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "热处理炉次表",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "enableValidation" : false,
          "enableUnifiedSession" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "热处理炉次表",
          "fields" : [ {
            "type" : "Form",
            "id" : "424114bd-d3c5-47f9-aad2-a5f28243ee8d",
            "fieldName" : "momHeatTreatmentMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "30799c1f-5ca5-4270-b36e-31e8af8477a4",
            "fieldName" : "momHeatTreatmentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8b45fd0e-328f-416b-9f5c-35405eb5cc7c",
            "fieldName" : "momEquipmentId_MomEquipmentId_MomEquipmentName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7201516a-78fe-461f-8974-f2bd8eae04f4",
            "fieldName" : "momFurnaceBatch",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4907b0cb-2014-458e-b2b6-eeaf0f3335b7",
            "fieldName" : "momHeatTreatmentStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "858dbebf-6a9b-4571-9ab7-61daa38609a2",
            "fieldName" : "momCompleteTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "commands" : [ {
            "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "code" : "LoadNavList1",
            "name" : "加载导航列表数据",
            "params" : [ ],
            "handlerName" : "LoadNavList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "code" : "LoadSubList1",
            "name" : "加载子列表数据",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/#{left-data-grid-component}/id}"
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "#{right-data-grid-component}"
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadNavList1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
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
        }, {
          "id" : "right-data-grid-component-viewmodel",
          "code" : "right-data-grid-component-viewmodel",
          "name" : "热处理炉次明细暂存表",
          "fields" : [ {
            "type" : "Form",
            "id" : "fc240c96-8f53-4871-8019-c0ef2f9235b0",
            "fieldName" : "momLayerNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e6915b77-4fc4-48b3-bdc5-22b57750b772",
            "fieldName" : "momXBKId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "faf87fc3-3035-4cbe-9a33-63f4082612bf",
            "fieldName" : "momHeatTreatmentNum",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8424d199-b198-4cdc-95aa-1fede6782b9b",
            "fieldName" : "momDispatcherOrderId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b43136a6-42f0-415a-8151-e7f59604824e",
            "fieldName" : "momStyleNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "aec20be0-44f3-4b33-a50e-fdc13455a5f1",
            "fieldName" : "momDispatcherDetailId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "619e75ef-c283-49a1-baa5-c5dbf055cfa1",
            "fieldName" : "momSpotCheckScreen",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "a8e7fa98-b02c-4476-9a52-166378fe0b8e",
            "fieldName" : "momPosition",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "35904f44-73d0-4dc8-89db-770f63c9b446",
            "fieldName" : "momMaterial",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3173ac7f-d167-4acc-99be-a80e1a853bb9",
            "fieldName" : "momSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "98592b0e-049d-4b5d-817a-147aa2dbfb17",
            "fieldName" : "jobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "da051359-afd4-45f9-b283-d38c43aa477b",
            "fieldName" : "partNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cbb7a312-ff79-4f07-8b1b-04ab333cec17",
            "fieldName" : "compNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "eb332936-9cbe-49cc-85d5-be5db3a1554f",
            "fieldName" : "batchNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b5b2b4a8-c610-4cc4-abf4-c43bfb7cd1a9",
            "fieldName" : "materialForm",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "da2a6143-1447-44c2-9f03-32cfa4e60446",
            "fieldName" : "isQualified",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglsymrcllczcbs/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "code" : "RouteToAdd1",
            "name" : "在新页签中新增数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "code" : "RouteToEdit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c383dcc6-1270-473a-9b71-78d695788231",
            "code" : "RouteToView1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/dgmomglsymrcllczcbs",
          "parent" : "root-viewmodel",
          "enableValidation" : false,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-navigate f-page-is-grid-grid"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'热处理炉次暂存列表'}}</h4>"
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
                    "disable" : false,
                    "text" : "新增",
                    "visible" : true,
                    "click" : "root-viewmodel.right-data-grid-component-viewmodel.RouteToAdd1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "root-viewmodel.right-data-grid-component-viewmodel.RouteToEdit1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "查看",
                    "visible" : true,
                    "click" : "root-viewmodel.right-data-grid-component-viewmodel.RouteToView1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "visible" : true,
                    "click" : "root-viewmodel.right-data-grid-component-viewmodel.Remove1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "content-splitter",
                "type" : "Splitter",
                "appearance" : {
                  "class" : "f-page-content f-utils-flex-column"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "content-list",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-col-h6 f-page-content-nav"
                  },
                  "size" : null,
                  "resizable" : true,
                  "resizeHandlers" : "s",
                  "contents" : [ {
                    "id" : "left-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "left-data-grid-component",
                    "visible" : true
                  } ],
                  "visible" : true
                }, {
                  "id" : "content-main",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-page-content-main"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "right-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "right-data-grid-component",
                    "visible" : true
                  } ],
                  "visible" : true,
                  "resizable" : false,
                  "resizeHandlers" : ""
                } ],
                "visible" : true,
                "orientation" : "horizontal"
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
          "id" : "left-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "left-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "LoadNavList1",
          "contents" : [ {
            "id" : "left-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-nav"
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
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglsymrcllcbs",
              "fields" : [ {
                "id" : "momHeatTreatmentMethod_424114bd_hm07",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理方式",
                "captionTemplate" : null,
                "dataField" : "momHeatTreatmentMethod",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHeatTreatmentMethod",
                  "field" : "424114bd-d3c5-47f9-aad2-a5f28243ee8d",
                  "fullPath" : "MomHeatTreatmentMethod"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "正火",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "回火",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "退火",
                  "value" : "2"
                }, {
                  "disabled" : false,
                  "name" : "淬火",
                  "value" : "3"
                } ],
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momHeatTreatmentTime_30799c1f_g3pu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理时间",
                "captionTemplate" : null,
                "dataField" : "momHeatTreatmentTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHeatTreatmentTime",
                  "field" : "30799c1f-5ca5-4270-b36e-31e8af8477a4",
                  "fullPath" : "MomHeatTreatmentTime"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momEquipmentId_MomEquipmentId_MomEquipmentName_8b45fd0e_jhvf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备名称",
                "captionTemplate" : null,
                "dataField" : "momEquipmentId.momEquipmentId_MomEquipmentName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentId_MomEquipmentId_MomEquipmentName",
                  "field" : "8b45fd0e-328f-416b-9f5c-35405eb5cc7c",
                  "fullPath" : "MomEquipmentId.MomEquipmentId_MomEquipmentName"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momFurnaceBatch_7201516a_7xvd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "炉批次",
                "captionTemplate" : null,
                "dataField" : "momFurnaceBatch",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFurnaceBatch",
                  "field" : "7201516a-78fe-461f-8974-f2bd8eae04f4",
                  "fullPath" : "MomFurnaceBatch"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momHeatTreatmentStatus_4907b0cb_wtfh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理状态",
                "captionTemplate" : null,
                "dataField" : "momHeatTreatmentStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHeatTreatmentStatus",
                  "field" : "4907b0cb-2014-458e-b2b6-eeaf0f3335b7",
                  "fullPath" : "MomHeatTreatmentStatus"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "热处理中",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "热处理已完成",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "暂存",
                  "value" : "2"
                } ],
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momCompleteTime_858dbebf_e7qv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理完成时间",
                "captionTemplate" : null,
                "dataField" : "momCompleteTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompleteTime",
                  "field" : "858dbebf-6a9b-4571-9ab7-61daa38609a2",
                  "fullPath" : "MomCompleteTime"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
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
              "groupTotalText" : "",
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "onSelectionChange" : "LoadSubList1",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : false,
              "autoFitColumns" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : null,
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
              "emptyDataHeight" : 240,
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
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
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
        }, {
          "id" : "right-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "right-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "right-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-main"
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
              "id" : "right-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglsymrcllczcbs",
              "fields" : [ {
                "id" : "momLayerNumber_fc240c96_5ltg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理层号",
                "captionTemplate" : null,
                "dataField" : "momLayerNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLayerNumber",
                  "field" : "fc240c96-8f53-4871-8019-c0ef2f9235b0",
                  "fullPath" : "MomLayerNumber"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momXBKId_e6915b77_o9pq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "在制品Id",
                "captionTemplate" : null,
                "dataField" : "momXBKId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momXBKId",
                  "field" : "e6915b77-4fc4-48b3-bdc5-22b57750b772",
                  "fullPath" : "MomXBKId"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momHeatTreatmentNum_faf87fc3_d4ny",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理数量",
                "captionTemplate" : null,
                "dataField" : "momHeatTreatmentNum",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHeatTreatmentNum",
                  "field" : "faf87fc3-3035-4cbe-9a33-63f4082612bf",
                  "fullPath" : "MomHeatTreatmentNum"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momDispatcherOrderId_8424d199_4wxc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "派工单Id",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId",
                  "field" : "8424d199-b198-4cdc-95aa-1fede6782b9b",
                  "fullPath" : "MomDispatcherOrderId"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momStyleNumber_b43136a6_905v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "式样编号",
                "captionTemplate" : null,
                "dataField" : "momStyleNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momStyleNumber",
                  "field" : "b43136a6-42f0-415a-8151-e7f59604824e",
                  "fullPath" : "MomStyleNumber"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momDispatcherDetailId_aec20be0_tv0b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "派工单详情id",
                "captionTemplate" : null,
                "dataField" : "momDispatcherDetailId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherDetailId",
                  "field" : "aec20be0-44f3-4b33-a50e-fdc13455a5f1",
                  "fullPath" : "MomDispatcherDetailId"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSpotCheckScreen_619e75ef_kdky",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "抽检管屏",
                "captionTemplate" : null,
                "dataField" : "momSpotCheckScreen",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpotCheckScreen",
                  "field" : "619e75ef-c283-49a1-baa5-c5dbf055cfa1",
                  "fullPath" : "MomSpotCheckScreen"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "最顶层管屏",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "中间层管屏",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "最底层管屏",
                  "value" : "2"
                } ],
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momPosition_a8e7fa98_29oz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "位置",
                "captionTemplate" : null,
                "dataField" : "momPosition",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPosition",
                  "field" : "a8e7fa98-b02c-4476-9a52-166378fe0b8e",
                  "fullPath" : "MomPosition"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momMaterial_35904f44_2y02",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "captionTemplate" : null,
                "dataField" : "momMaterial",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterial",
                  "field" : "35904f44-73d0-4dc8-89db-770f63c9b446",
                  "fullPath" : "MomMaterial"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSpecifications_3173ac7f_pg0v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecifications",
                  "field" : "3173ac7f-d167-4acc-99be-a80e1a853bb9",
                  "fullPath" : "MomSpecifications"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "jobNumber_98592b0e_i9ee",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "jobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "jobNumber",
                  "field" : "98592b0e-049d-4b5d-817a-147aa2dbfb17",
                  "fullPath" : "jobNumber"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "partNumber_da051359_qgq5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件号",
                "captionTemplate" : null,
                "dataField" : "partNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partNumber",
                  "field" : "da051359-afd4-45f9-b283-d38c43aa477b",
                  "fullPath" : "partNumber"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "compNumber_cbb7a312_sn6f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "compNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "compNumber",
                  "field" : "cbb7a312-ff79-4f07-8b1b-04ab333cec17",
                  "fullPath" : "compNumber"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "batchNo_eb332936_ohke",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "批次号",
                "captionTemplate" : null,
                "dataField" : "batchNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "batchNo",
                  "field" : "eb332936-9cbe-49cc-85d5-be5db3a1554f",
                  "fullPath" : "batchNo"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "materialForm_b5b2b4a8_5ir1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料形式",
                "captionTemplate" : null,
                "dataField" : "materialForm",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "materialForm",
                  "field" : "b5b2b4a8-c610-4cc4-abf4-c43bfb7cd1a9",
                  "fullPath" : "materialForm"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "isQualified_da2a6143_xn9f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否合格",
                "captionTemplate" : null,
                "dataField" : "isQualified",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "isQualified",
                  "field" : "da2a6143-1447-44c2-9f03-32cfa4e60446",
                  "fullPath" : "isQualified"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "不合格",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "合格",
                  "value" : "1"
                } ],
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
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
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "styler" : null,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : false,
              "pageChange" : null,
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
              "pagination" : false,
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
              "emptyDataHeight" : 240,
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
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "allowEmpty" : true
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
          "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListListController.webcmd",
          "refedHandlers" : [ {
            "host" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "handler" : "LoadNavList"
          }, {
            "host" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "handler" : "LoadSubList"
          }, {
            "host" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "handler" : "Remove"
          }, {
            "host" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "handler" : "RouteToAdd"
          }, {
            "host" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "handler" : "RouteToEdit"
          }, {
            "host" : "c383dcc6-1270-473a-9b71-78d695788231",
            "handler" : "RouteToView"
          }, {
            "host" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "handler" : "ChangePage"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqywgzx-front",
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
        "metadataId" : "31d4e88e-f6e2-447b-a3b3-4a069f37f99f",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "button-add",
            "viewModelId" : "right-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
                "label" : "RouteToAdd1",
                "name" : "在新页签中新增数据",
                "handlerName" : "RouteToAdd",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-edit",
            "viewModelId" : "right-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
                "label" : "RouteToEdit1",
                "name" : "在新页签中编辑数据",
                "handlerName" : "RouteToEdit",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-view",
            "viewModelId" : "right-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "c383dcc6-1270-473a-9b71-78d695788231",
                "label" : "RouteToView1",
                "name" : "在新页签中查看数据",
                "handlerName" : "RouteToView",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-delete",
            "viewModelId" : "right-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{right-data-grid-component}/dgmomglsymrcllczcbs/id}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "left-data-grid",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onSelectionChange",
                "name" : "行切换事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
                "label" : "LoadSubList1",
                "name" : "加载子列表数据",
                "handlerName" : "LoadSubList",
                "params" : [ {
                  "name" : "fid",
                  "shownName" : "待加载列表数据的父对象标识",
                  "value" : "{DATA~/#{left-data-grid-component}/id}"
                }, {
                  "name" : "frameId",
                  "shownName" : "子列表组件标识",
                  "value" : "#{right-data-grid-component}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}"
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "left-data-grid-component",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
                "label" : "LoadNavList1",
                "name" : "加载导航列表数据",
                "handlerName" : "LoadNavList",
                "params" : [ ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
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
        "formRulePushMode" : "pushToVO",
        "combineFormMode" : "strict",
        "enableServerSideChangeDetection" : false
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}