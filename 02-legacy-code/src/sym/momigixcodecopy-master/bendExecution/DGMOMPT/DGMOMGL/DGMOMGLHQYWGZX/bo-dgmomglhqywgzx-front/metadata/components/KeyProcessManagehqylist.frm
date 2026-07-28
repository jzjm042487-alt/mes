{
  "Header" : {
    "Code" : "KeyProcessManagehqylist",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "关键工序管理",
    "FileName" : "KeyProcessManagehqylist.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "13fdbbd3-c8f7-4c73-ab96-8b38daaa72ec",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "82ae877b-5ab9-4ee3-938c-7a886e3dbb28",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "KeyProcessManagehqylist.frm",
      "Name" : "KeyProcessManagehqylist.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "13fdbbd3-c8f7-4c73-ab96-8b38daaa72ec",
    "Contents" : {
      "module" : {
        "id" : "KeyProcessManagehqylist",
        "code" : "KeyProcessManagehqylist",
        "name" : "关键工序管理",
        "caption" : "关键工序管理",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-06-03T08:38:39.504Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "d9b1643a-4c40-4f91-a46c-8638392a42ff",
          "eapiCode" : "KeyprocessmanhqyVo",
          "eapiName" : "关键工序管理vo",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "关键工序管理vo",
          "id" : "99ba826e-fa6a-453b-b619-b3c26ec49354",
          "code" : "KeyprocessmanhqyVo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/KeyprocessmanhqyVo",
          "sourceType" : "vo",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "关键工序管理vo",
            "id" : "9fbeb6a4-b3a0-4747-a04f-6b90d4d13b92",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : true,
                "name" : "ID",
                "id" : "05b526a1-f73b-4b75-8e6c-14986ea1fc27",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "originalId" : "05b526a1-f73b-4b75-8e6c-14986ea1fc27"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工号",
                "id" : "a80bf06f-cc48-4350-9548-c82541c849cc",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "jobNumber",
                "code" : "jobNumber",
                "label" : "jobNumber",
                "bindingField" : "jobNumber",
                "bindingPath" : "jobNumber",
                "originalId" : "a80bf06f-cc48-4350-9548-c82541c849cc"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "部件号",
                "id" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PartDrawNumber",
                "code" : "PartDrawNumber",
                "label" : "partDrawNumber",
                "bindingField" : "partDrawNumber",
                "bindingPath" : "partDrawNumber",
                "originalId" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "零件号",
                "id" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "CompDrawNumber",
                "code" : "CompDrawNumber",
                "label" : "compDrawNumber",
                "bindingField" : "compDrawNumber",
                "bindingPath" : "compDrawNumber",
                "originalId" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "流程号",
                "id" : "fa127746-6e97-4c89-a009-339c08c5cc54",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ProcessNumber",
                "code" : "ProcessNumber",
                "label" : "processNumber",
                "bindingField" : "processNumber",
                "bindingPath" : "processNumber",
                "originalId" : "fa127746-6e97-4c89-a009-339c08c5cc54"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工作中心",
                "id" : "bc589e7c-8316-40ea-bc28-30961f391389",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WorkCenter",
                "code" : "WorkCenter",
                "label" : "workCenter",
                "bindingField" : "workCenter",
                "bindingPath" : "workCenter",
                "originalId" : "bc589e7c-8316-40ea-bc28-30961f391389"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "规格",
                "id" : "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Specifications",
                "code" : "Specifications",
                "label" : "specifications",
                "bindingField" : "specifications",
                "bindingPath" : "specifications",
                "originalId" : "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "重量",
                "id" : "26e7adfa-c7aa-4329-aea6-c12c94da3bb6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Weight",
                "code" : "Weight",
                "label" : "weight",
                "bindingField" : "weight",
                "bindingPath" : "weight",
                "originalId" : "26e7adfa-c7aa-4329-aea6-c12c94da3bb6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "材质",
                "id" : "58e98b24-309e-47e8-9925-ad83e9b283af",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MaterialQuality",
                "code" : "MaterialQuality",
                "label" : "materialQuality",
                "bindingField" : "materialQuality",
                "bindingPath" : "materialQuality",
                "originalId" : "58e98b24-309e-47e8-9925-ad83e9b283af"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "长度",
                "id" : "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Len",
                "code" : "Len",
                "label" : "len",
                "bindingField" : "len",
                "bindingPath" : "len",
                "originalId" : "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "下料",
                "id" : "0385076e-bd97-4fe4-8182-2f7ddbaabbfe",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "CuttingMaterials",
                "code" : "CuttingMaterials",
                "label" : "cuttingMaterials",
                "bindingField" : "cuttingMaterials",
                "bindingPath" : "cuttingMaterials",
                "originalId" : "0385076e-bd97-4fe4-8182-2f7ddbaabbfe"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "坡口加工",
                "id" : "30b4502f-de97-48e1-a6c1-b59437dcb6e3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "BevelingProcessing",
                "code" : "BevelingProcessing",
                "label" : "bevelingProcessing",
                "bindingField" : "bevelingProcessing",
                "bindingPath" : "bevelingProcessing",
                "originalId" : "30b4502f-de97-48e1-a6c1-b59437dcb6e3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "拼焊",
                "id" : "31f8d50f-802a-4f51-9490-2b04a266337b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "SplicingWelding",
                "code" : "SplicingWelding",
                "label" : "splicingWelding",
                "bindingField" : "splicingWelding",
                "bindingPath" : "splicingWelding",
                "originalId" : "31f8d50f-802a-4f51-9490-2b04a266337b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "划孔线",
                "id" : "e967a3b6-19ab-4350-8898-d53d3f2e4c55",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "DrawHoleLines",
                "code" : "DrawHoleLines",
                "label" : "drawHoleLines",
                "bindingField" : "drawHoleLines",
                "bindingPath" : "drawHoleLines",
                "originalId" : "e967a3b6-19ab-4350-8898-d53d3f2e4c55"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "钻镗孔",
                "id" : "f045f6da-87ac-47f7-98e7-adf8ab2a04c4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "DrillBorHoles",
                "code" : "DrillBorHoles",
                "label" : "drillBorHoles",
                "bindingField" : "drillBorHoles",
                "bindingPath" : "drillBorHoles",
                "originalId" : "f045f6da-87ac-47f7-98e7-adf8ab2a04c4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "环焊",
                "id" : "a0173d08-ee06-43ad-977d-14574fce7cd7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "CircumferentialWeld",
                "code" : "CircumferentialWeld",
                "label" : "circumferentialWeld",
                "bindingField" : "circumferentialWeld",
                "bindingPath" : "circumferentialWeld",
                "originalId" : "a0173d08-ee06-43ad-977d-14574fce7cd7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "装耳板",
                "id" : "d0124f63-f371-45c9-a55c-dabd6c9cb499",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstallEarPlates",
                "code" : "InstallEarPlates",
                "label" : "installEarPlates",
                "bindingField" : "installEarPlates",
                "bindingPath" : "installEarPlates",
                "originalId" : "d0124f63-f371-45c9-a55c-dabd6c9cb499"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "装大管",
                "id" : "df93e5c0-eef5-4d84-be87-658785154382",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstallLargePipes",
                "code" : "InstallLargePipes",
                "label" : "installLargePipes",
                "bindingField" : "installLargePipes",
                "bindingPath" : "installLargePipes",
                "originalId" : "df93e5c0-eef5-4d84-be87-658785154382"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "装小管",
                "id" : "0b977464-4f19-4225-8100-744dfdfcbcfe",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstallSmallPipes",
                "code" : "InstallSmallPipes",
                "label" : "installSmallPipes",
                "bindingField" : "installSmallPipes",
                "bindingPath" : "installSmallPipes",
                "originalId" : "0b977464-4f19-4225-8100-744dfdfcbcfe"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "装附件",
                "id" : "63419eec-86cd-4319-94d3-f08eeb80f00d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstallAccessories",
                "code" : "InstallAccessories",
                "label" : "installAccessories",
                "bindingField" : "installAccessories",
                "bindingPath" : "installAccessories",
                "originalId" : "63419eec-86cd-4319-94d3-f08eeb80f00d"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "装水压端盖",
                "id" : "225f6c9b-f1bc-43ca-869f-48313d23cb52",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstallWaterPressureCover",
                "code" : "InstallWaterPressureCover",
                "label" : "installWaterPressureCover",
                "bindingField" : "installWaterPressureCover",
                "bindingPath" : "installWaterPressureCover",
                "originalId" : "225f6c9b-f1bc-43ca-869f-48313d23cb52"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "热处理",
                "id" : "429b9781-e1e4-4cfa-8fde-73d89d9866c6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "HeatTreatment",
                "code" : "HeatTreatment",
                "label" : "heatTreatment",
                "bindingField" : "heatTreatment",
                "bindingPath" : "heatTreatment",
                "originalId" : "429b9781-e1e4-4cfa-8fde-73d89d9866c6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "水压实验",
                "id" : "8a977938-5be2-4b88-96c5-81b0e6b845ea",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WaterPressureTest",
                "code" : "WaterPressureTest",
                "label" : "waterPressureTest",
                "bindingField" : "waterPressureTest",
                "bindingPath" : "waterPressureTest",
                "originalId" : "8a977938-5be2-4b88-96c5-81b0e6b845ea"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "画余量线",
                "id" : "36f4db9f-a52b-4801-b1dc-741588589bfe",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "DrawMarginLines",
                "code" : "DrawMarginLines",
                "label" : "drawMarginLines",
                "originalId" : "36f4db9f-a52b-4801-b1dc-741588589bfe",
                "bindingPath" : "drawMarginLines",
                "bindingField" : "drawMarginLines"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "KeyprocessmanhqyVo",
              "displayName" : "关键工序管理vo"
            },
            "code" : "KeyprocessmanhqyVo",
            "label" : "keyprocessmanhqyVos"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "KeyProcessManagehqylist_state_machine",
          "name" : "关键工序管理_frm",
          "uri" : "b7ac77c5-4e1c-4dbc-a20d-818eadb7a73b",
          "code" : "KeyProcessManagehqylist_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "关键工序管理vo",
          "fields" : [ ],
          "stateMachine" : "KeyProcessManagehqylist_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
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
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : ""
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : ""
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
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
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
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
          "name" : "关键工序管理vo",
          "fields" : [ {
            "type" : "Form",
            "id" : "a80bf06f-cc48-4350-9548-c82541c849cc",
            "fieldName" : "jobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
            "fieldName" : "partDrawNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
            "fieldName" : "compDrawNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "fa127746-6e97-4c89-a009-339c08c5cc54",
            "fieldName" : "processNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bc589e7c-8316-40ea-bc28-30961f391389",
            "fieldName" : "workCenter",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b",
            "fieldName" : "specifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "26e7adfa-c7aa-4329-aea6-c12c94da3bb6",
            "fieldName" : "weight",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "58e98b24-309e-47e8-9925-ad83e9b283af",
            "fieldName" : "materialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b",
            "fieldName" : "len",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0385076e-bd97-4fe4-8182-2f7ddbaabbfe",
            "fieldName" : "cuttingMaterials",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "30b4502f-de97-48e1-a6c1-b59437dcb6e3",
            "fieldName" : "bevelingProcessing",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "31f8d50f-802a-4f51-9490-2b04a266337b",
            "fieldName" : "splicingWelding",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e967a3b6-19ab-4350-8898-d53d3f2e4c55",
            "fieldName" : "drawHoleLines",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f045f6da-87ac-47f7-98e7-adf8ab2a04c4",
            "fieldName" : "drillBorHoles",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a0173d08-ee06-43ad-977d-14574fce7cd7",
            "fieldName" : "circumferentialWeld",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d0124f63-f371-45c9-a55c-dabd6c9cb499",
            "fieldName" : "installEarPlates",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "df93e5c0-eef5-4d84-be87-658785154382",
            "fieldName" : "installLargePipes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0b977464-4f19-4225-8100-744dfdfcbcfe",
            "fieldName" : "installSmallPipes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "63419eec-86cd-4319-94d3-f08eeb80f00d",
            "fieldName" : "installAccessories",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "225f6c9b-f1bc-43ca-869f-48313d23cb52",
            "fieldName" : "installWaterPressureCover",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "429b9781-e1e4-4cfa-8fde-73d89d9866c6",
            "fieldName" : "heatTreatment",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8a977938-5be2-4b88-96c5-81b0e6b845ea",
            "fieldName" : "waterPressureTest",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "36f4db9f-a52b-4801-b1dc-741588589bfe",
            "fieldName" : "drawMarginLines",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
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
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : false,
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
          "onInit" : null,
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
                  "id" : "05b526a1-f73b-4b75-8e6c-14986ea1fc27",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "05b526a1-f73b-4b75-8e6c-14986ea1fc27",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a80bf06f-cc48-4350-9548-c82541c849cc",
                  "labelCode" : "jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "a80bf06f-cc48-4350-9548-c82541c849cc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
                  "labelCode" : "PartDrawNumber",
                  "code" : "PartDrawNumber",
                  "name" : "部件号",
                  "control" : {
                    "id" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
                  "labelCode" : "CompdrawNumber",
                  "code" : "CompdrawNumber",
                  "name" : "零件号",
                  "control" : {
                    "id" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fa127746-6e97-4c89-a009-339c08c5cc54",
                  "labelCode" : "ProcessNumber",
                  "code" : "ProcessNumber",
                  "name" : "流程号",
                  "control" : {
                    "id" : "fa127746-6e97-4c89-a009-339c08c5cc54",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bc589e7c-8316-40ea-bc28-30961f391389",
                  "labelCode" : "WorkCenter",
                  "code" : "WorkCenter",
                  "name" : "工作中心",
                  "control" : {
                    "id" : "bc589e7c-8316-40ea-bc28-30961f391389",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b",
                  "labelCode" : "Specifications",
                  "code" : "Specifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "26e7adfa-c7aa-4329-aea6-c12c94da3bb6",
                  "labelCode" : "Weight",
                  "code" : "Weight",
                  "name" : "重量",
                  "control" : {
                    "id" : "26e7adfa-c7aa-4329-aea6-c12c94da3bb6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "58e98b24-309e-47e8-9925-ad83e9b283af",
                  "labelCode" : "MaterialQuality",
                  "code" : "MaterialQuality",
                  "name" : "材质",
                  "control" : {
                    "id" : "58e98b24-309e-47e8-9925-ad83e9b283af",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b",
                  "labelCode" : "Len",
                  "code" : "Len",
                  "name" : "长度",
                  "control" : {
                    "id" : "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0385076e-bd97-4fe4-8182-2f7ddbaabbfe",
                  "labelCode" : "CuttingMaterials",
                  "code" : "CuttingMaterials",
                  "name" : "下料",
                  "control" : {
                    "id" : "0385076e-bd97-4fe4-8182-2f7ddbaabbfe",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "30b4502f-de97-48e1-a6c1-b59437dcb6e3",
                  "labelCode" : "BevelingProcessing",
                  "code" : "BevelingProcessing",
                  "name" : "坡口加工",
                  "control" : {
                    "id" : "30b4502f-de97-48e1-a6c1-b59437dcb6e3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "31f8d50f-802a-4f51-9490-2b04a266337b",
                  "labelCode" : "SplicingWelding",
                  "code" : "SplicingWelding",
                  "name" : "拼焊",
                  "control" : {
                    "id" : "31f8d50f-802a-4f51-9490-2b04a266337b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e967a3b6-19ab-4350-8898-d53d3f2e4c55",
                  "labelCode" : "DrawHoleLines",
                  "code" : "DrawHoleLines",
                  "name" : "划孔线",
                  "control" : {
                    "id" : "e967a3b6-19ab-4350-8898-d53d3f2e4c55",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f045f6da-87ac-47f7-98e7-adf8ab2a04c4",
                  "labelCode" : "DrillBorHoles",
                  "code" : "DrillBorHoles",
                  "name" : "钻镗孔",
                  "control" : {
                    "id" : "f045f6da-87ac-47f7-98e7-adf8ab2a04c4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a0173d08-ee06-43ad-977d-14574fce7cd7",
                  "labelCode" : "CircumferentialWeld",
                  "code" : "CircumferentialWeld",
                  "name" : "环焊",
                  "control" : {
                    "id" : "a0173d08-ee06-43ad-977d-14574fce7cd7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d0124f63-f371-45c9-a55c-dabd6c9cb499",
                  "labelCode" : "InstallEarPlates",
                  "code" : "InstallEarPlates",
                  "name" : "装耳板",
                  "control" : {
                    "id" : "d0124f63-f371-45c9-a55c-dabd6c9cb499",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "df93e5c0-eef5-4d84-be87-658785154382",
                  "labelCode" : "InstallLargePipes",
                  "code" : "InstallLargePipes",
                  "name" : "装大管",
                  "control" : {
                    "id" : "df93e5c0-eef5-4d84-be87-658785154382",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0b977464-4f19-4225-8100-744dfdfcbcfe",
                  "labelCode" : "InstallSmallPipes",
                  "code" : "InstallSmallPipes",
                  "name" : "装小管",
                  "control" : {
                    "id" : "0b977464-4f19-4225-8100-744dfdfcbcfe",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63419eec-86cd-4319-94d3-f08eeb80f00d",
                  "labelCode" : "InstallAccessories",
                  "code" : "InstallAccessories",
                  "name" : "装附件",
                  "control" : {
                    "id" : "63419eec-86cd-4319-94d3-f08eeb80f00d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "225f6c9b-f1bc-43ca-869f-48313d23cb52",
                  "labelCode" : "InstallWaterPressureCover",
                  "code" : "InstallWaterPressureCover",
                  "name" : "装水压端盖",
                  "control" : {
                    "id" : "225f6c9b-f1bc-43ca-869f-48313d23cb52",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "429b9781-e1e4-4cfa-8fde-73d89d9866c6",
                  "labelCode" : "HeatTreatment",
                  "code" : "HeatTreatment",
                  "name" : "热处理",
                  "control" : {
                    "id" : "429b9781-e1e4-4cfa-8fde-73d89d9866c6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8a977938-5be2-4b88-96c5-81b0e6b845ea",
                  "labelCode" : "WaterPressureTest",
                  "code" : "WaterPressureTest",
                  "name" : "水压实验",
                  "control" : {
                    "id" : "8a977938-5be2-4b88-96c5-81b0e6b845ea",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "a80bf06f-cc48-4350-9548-c82541c849cc",
                  "labelCode" : "jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "a80bf06f-cc48-4350-9548-c82541c849cc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
                  "labelCode" : "PartDrawNumber",
                  "code" : "PartDrawNumber",
                  "name" : "部件号",
                  "control" : {
                    "id" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
                  "labelCode" : "CompdrawNumber",
                  "code" : "CompdrawNumber",
                  "name" : "零件号",
                  "control" : {
                    "id" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fa127746-6e97-4c89-a009-339c08c5cc54",
                  "labelCode" : "ProcessNumber",
                  "code" : "ProcessNumber",
                  "name" : "流程号",
                  "control" : {
                    "id" : "fa127746-6e97-4c89-a009-339c08c5cc54",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "KeyProcessManagehqylist",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'关键工序管理'}}</h4>"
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
                    "visible" : true,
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
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : true,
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
                    "visible" : true,
                    "click" : "Remove1",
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
              "dataSource" : "keyprocessmanhqyVos",
              "fields" : [ {
                "id" : "jobNumber_a80bf06f_x7ki",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "jobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "jobNumber",
                  "field" : "a80bf06f-cc48-4350-9548-c82541c849cc",
                  "fullPath" : "jobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "partDrawNumber_54f551a3_i3i8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件号",
                "captionTemplate" : null,
                "dataField" : "partDrawNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partDrawNumber",
                  "field" : "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
                  "fullPath" : "PartDrawNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "compdrawNumber_c2e1fdb3_iz5y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件号",
                "captionTemplate" : null,
                "dataField" : "compDrawNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "compDrawNumber",
                  "field" : "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
                  "fullPath" : "CompDrawNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "localizationType" : "Date",
                "path" : "compDrawNumber"
              }, {
                "id" : "processNumber_fa127746_19hr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "流程号",
                "captionTemplate" : null,
                "dataField" : "processNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processNumber",
                  "field" : "fa127746-6e97-4c89-a009-339c08c5cc54",
                  "fullPath" : "ProcessNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "workCenter_bc589e7c_rtfe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工作中心",
                "captionTemplate" : null,
                "dataField" : "workCenter",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "workCenter",
                  "field" : "bc589e7c-8316-40ea-bc28-30961f391389",
                  "fullPath" : "WorkCenter"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "specifications_cc10869f_q97i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "specifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "specifications",
                  "field" : "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b",
                  "fullPath" : "Specifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "weight_26e7adfa_z9m1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量",
                "captionTemplate" : null,
                "dataField" : "weight",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "weight",
                  "field" : "26e7adfa-c7aa-4329-aea6-c12c94da3bb6",
                  "fullPath" : "Weight"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "materialQuality_58e98b24_0mte",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "captionTemplate" : null,
                "dataField" : "materialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "materialQuality",
                  "field" : "58e98b24-309e-47e8-9925-ad83e9b283af",
                  "fullPath" : "MaterialQuality"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "len_c805dc3e_ggcc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度",
                "captionTemplate" : null,
                "dataField" : "len",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "len",
                  "field" : "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b",
                  "fullPath" : "Len"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "cuttingMaterials_0385076e_6dg4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "下料",
                "captionTemplate" : null,
                "dataField" : "cuttingMaterials",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "cuttingMaterials",
                  "field" : "0385076e-bd97-4fe4-8182-2f7ddbaabbfe",
                  "fullPath" : "CuttingMaterials"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "bevelingProcessing_30b4502f_6c4y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "坡口加工",
                "captionTemplate" : null,
                "dataField" : "bevelingProcessing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "bevelingProcessing",
                  "field" : "30b4502f-de97-48e1-a6c1-b59437dcb6e3",
                  "fullPath" : "BevelingProcessing"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "splicingWelding_31f8d50f_d1qf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "拼焊",
                "captionTemplate" : null,
                "dataField" : "splicingWelding",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "splicingWelding",
                  "field" : "31f8d50f-802a-4f51-9490-2b04a266337b",
                  "fullPath" : "SplicingWelding"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "drawHoleLines_e967a3b6_h8q1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "划孔线",
                "captionTemplate" : null,
                "dataField" : "drawHoleLines",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "drawHoleLines",
                  "field" : "e967a3b6-19ab-4350-8898-d53d3f2e4c55",
                  "fullPath" : "DrawHoleLines"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "drillBorHoles_f045f6da_fjt9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "钻镗孔",
                "captionTemplate" : null,
                "dataField" : "drillBorHoles",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "drillBorHoles",
                  "field" : "f045f6da-87ac-47f7-98e7-adf8ab2a04c4",
                  "fullPath" : "DrillBorHoles"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "circumferentialWeld_a0173d08_qp9m",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "环焊",
                "captionTemplate" : null,
                "dataField" : "circumferentialWeld",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "circumferentialWeld",
                  "field" : "a0173d08-ee06-43ad-977d-14574fce7cd7",
                  "fullPath" : "CircumferentialWeld"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "installEarPlates_d0124f63_y6dz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "装耳板",
                "captionTemplate" : null,
                "dataField" : "installEarPlates",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "installEarPlates",
                  "field" : "d0124f63-f371-45c9-a55c-dabd6c9cb499",
                  "fullPath" : "InstallEarPlates"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "installLargePipes_df93e5c0_ml2b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "装大管",
                "captionTemplate" : null,
                "dataField" : "installLargePipes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "installLargePipes",
                  "field" : "df93e5c0-eef5-4d84-be87-658785154382",
                  "fullPath" : "InstallLargePipes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "installSmallPipes_0b977464_2a12",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "装小管",
                "captionTemplate" : null,
                "dataField" : "installSmallPipes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "installSmallPipes",
                  "field" : "0b977464-4f19-4225-8100-744dfdfcbcfe",
                  "fullPath" : "InstallSmallPipes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "installAccessories_63419eec_ql4x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "装附件",
                "captionTemplate" : null,
                "dataField" : "installAccessories",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "installAccessories",
                  "field" : "63419eec-86cd-4319-94d3-f08eeb80f00d",
                  "fullPath" : "InstallAccessories"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "installWaterPressureCover_225f6c9b_n6wp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "装水压端盖",
                "captionTemplate" : null,
                "dataField" : "installWaterPressureCover",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "installWaterPressureCover",
                  "field" : "225f6c9b-f1bc-43ca-869f-48313d23cb52",
                  "fullPath" : "InstallWaterPressureCover"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "heatTreatment_429b9781_0a9d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "热处理",
                "captionTemplate" : null,
                "dataField" : "heatTreatment",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "heatTreatment",
                  "field" : "429b9781-e1e4-4cfa-8fde-73d89d9866c6",
                  "fullPath" : "HeatTreatment"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "waterPressureTest_8a977938_oe1v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "水压实验",
                "captionTemplate" : null,
                "dataField" : "waterPressureTest",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "waterPressureTest",
                  "field" : "8a977938-5be2-4b88-96c5-81b0e6b845ea",
                  "fullPath" : "WaterPressureTest"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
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
                "id" : "drawMarginLines_36f4db9f_u4b4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "画余量线",
                "binding" : {
                  "type" : "Form",
                  "path" : "drawMarginLines",
                  "field" : "36f4db9f-a52b-4801-b1dc-741588589bfe",
                  "fullPath" : "DrawMarginLines"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "drawMarginLines",
                "dataType" : "string",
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
              "showLineNumber" : true,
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
              "commandColumnWidth" : 200,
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
        "metadataId" : "13fdbbd3-c8f7-4c73-ab96-8b38daaa72ec",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToEdit",
                  "shownName" : "待编辑数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToView",
                  "shownName" : "待查看数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}