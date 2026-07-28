{
  "Header" : {
    "Code" : "QTRKLIST",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
    "CertId" : null,
    "Name" : "其他入库列表",
    "FileName" : "QTRKLIST.frm",
    "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "315e674b-ad11-48b7-ba5f-5c7150c3fc75",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c88507e1-5442-450b-aed6-f7fc7b68dabc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
      "Code" : "QTRKLIST.frm",
      "Name" : "QTRKLIST.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "89615d95-42bd-3480-a5ea-c26d5f24d5eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "QTRKLIST",
        "code" : "QTRKLIST",
        "name" : "其他入库列表",
        "caption" : "其他入库列表",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-07-02T08:47:08.418Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "9c9d1472-5d75-4e80-8844-212b1120bfdc",
          "eapiCode" : "QTRKVO",
          "eapiName" : "其他入库vo",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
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
                "originalId" : "8917ea9e-f12a-4523-b2b3-16e33c706bed",
                "id" : "8917ea9e-f12a-4523-b2b3-16e33c706bed",
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "name" : "ID"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momDocumentCode",
                "bindingPath" : "momDocumentCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 50,
                  "name" : "String"
                },
                "originalId" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                "id" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                "path" : "MomDocumentCode",
                "code" : "MomDocumentCode",
                "label" : "momDocumentCode",
                "name" : "单据编码"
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
                "originalId" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                "id" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                "path" : "MomDocumentTime",
                "code" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "name" : "单据时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momWarehouse",
                "bindingPath" : "momWarehouse",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                "id" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                "path" : "MomWarehouse",
                "code" : "MomWarehouse",
                "label" : "momWarehouse",
                "name" : "仓库"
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
                    "value" : "ccg"
                  }, {
                    "name" : "已完成",
                    "value" : "ywc"
                  }, {
                    "name" : "已红冲",
                    "value" : "yhc"
                  }, {
                    "name" : "待出库",
                    "value" : "dck"
                  }, {
                    "name" : "待入库",
                    "value" : "drk"
                  }, {
                    "name" : "借出待还回",
                    "value" : "jcdhh"
                  }, {
                    "name" : "借入待还回",
                    "value" : "jrdhh"
                  }, {
                    "name" : "已出库待收货",
                    "value" : "yckdsh"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "originalId" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
                "id" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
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
                  "$type" : "EnumField"
                },
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "申领入库",
                    "value" : "slrk"
                  }, {
                    "name" : "申领出库",
                    "value" : "slck"
                  }, {
                    "name" : "退库",
                    "value" : "tk"
                  }, {
                    "name" : "借出",
                    "value" : "jc"
                  }, {
                    "name" : "借入",
                    "value" : "jr"
                  }, {
                    "name" : "报损",
                    "value" : "bs"
                  }, {
                    "name" : "报溢",
                    "value" : "by"
                  }, {
                    "name" : "其他入库",
                    "value" : "qtrk"
                  }, {
                    "name" : "其他出库",
                    "value" : "qtck"
                  }, {
                    "name" : "转运",
                    "value" : "zy"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "originalId" : "455ef979-9a40-456d-85b3-c45576de0ff8",
                "id" : "455ef979-9a40-456d-85b3-c45576de0ff8",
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
                "bindingField" : "momTeamName",
                "bindingPath" : "momTeamName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "originalId" : "b338b112-b175-4d51-9d82-b3fae7217728",
                "id" : "b338b112-b175-4d51-9d82-b3fae7217728",
                "path" : "MomTeamName",
                "code" : "MomTeamName",
                "label" : "momTeamName",
                "name" : "班组名称"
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
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
                "id" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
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
                "bindingField" : "momMaterialName",
                "bindingPath" : "momMaterialName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "originalId" : "9b97ac87-83f4-425d-8371-885e241103c4",
                "id" : "9b97ac87-83f4-425d-8371-885e241103c4",
                "path" : "MomMaterialName",
                "code" : "MomMaterialName",
                "label" : "momMaterialName",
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
                "bindingField" : "momMaterialCode",
                "bindingPath" : "momMaterialCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "originalId" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                "id" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                "path" : "MomMaterialCode",
                "code" : "MomMaterialCode",
                "label" : "momMaterialCode",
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
                "bindingField" : "momMark",
                "bindingPath" : "momMark",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "originalId" : "3a575126-1961-442e-9b5b-b79298a86c34",
                "id" : "3a575126-1961-442e-9b5b-b79298a86c34",
                "path" : "MomMark",
                "code" : "MomMark",
                "label" : "momMark",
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
                "bindingField" : "momSpecifications",
                "bindingPath" : "momSpecifications",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "originalId" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                "id" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                "path" : "MomSpecifications",
                "code" : "MomSpecifications",
                "label" : "momSpecifications",
                "name" : "规格"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momUnit",
                "bindingPath" : "momUnit",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "c679e760-5c74-4304-a65a-d3e6fb9207e3",
                "id" : "c679e760-5c74-4304-a65a-d3e6fb9207e3",
                "path" : "MomUnit",
                "code" : "MomUnit",
                "label" : "momUnit",
                "name" : "单位"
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
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
                "id" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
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
                "originalId" : "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
                "id" : "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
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
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "originalId" : "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
                "id" : "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
                "path" : "MomNumber",
                "code" : "MomNumber",
                "label" : "momNumber",
                "name" : "数量"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momGoodsAllocation",
                "bindingPath" : "momGoodsAllocation",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "496823db-4e72-4265-9b5b-ed9f76102450",
                "id" : "496823db-4e72-4265-9b5b-ed9f76102450",
                "path" : "MomGoodsAllocation",
                "code" : "MomGoodsAllocation",
                "label" : "momGoodsAllocation",
                "name" : "货位"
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
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "711d468f-f724-4135-bbd7-5254d7f7e7a8",
                "id" : "711d468f-f724-4135-bbd7-5254d7f7e7a8",
                "path" : "MomReservoirAreaName",
                "code" : "MomReservoirAreaName",
                "label" : "momReservoirAreaName",
                "name" : "库区"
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
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "not"
                  }, {
                    "name" : "是",
                    "value" : "is"
                  } ],
                  "name" : "Enum"
                },
                "originalId" : "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
                "id" : "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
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
                  "$type" : "TextBox"
                },
                "bindingField" : "childID",
                "bindingPath" : "childID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "64d8f353-163f-4904-a55f-09570a21a757",
                "id" : "64d8f353-163f-4904-a55f-09570a21a757",
                "path" : "ChildID",
                "code" : "ChildID",
                "label" : "childID",
                "name" : "申领出入库明细ID"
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
                  "length" : 2000,
                  "name" : "String"
                },
                "originalId" : "feda93fe-ade6-43d6-a1a9-83258fcbc7ba",
                "id" : "feda93fe-ade6-43d6-a1a9-83258fcbc7ba",
                "path" : "MomNotes",
                "code" : "MomNotes",
                "label" : "momNotes",
                "name" : "备注"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "path" : "kcMxId",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "kcMxId",
                "id" : "3b050055-3003-48c4-9e50-688dace773f7",
                "label" : "kcMxId",
                "bindingField" : "kcMxId",
                "bindingPath" : "kcMxId",
                "originalId" : "3b050055-3003-48c4-9e50-688dace773f7",
                "name" : "库存明细Id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "申请人",
                "id" : "7f7bc000-263e-40d6-99b5-b1f61b9cf264",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomApplicant",
                "code" : "MomApplicant",
                "label" : "momApplicant",
                "originalId" : "7f7bc000-263e-40d6-99b5-b1f61b9cf264",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "id" : "39e48061-3eff-44e3-9996-5e014e260341",
                "path" : "MomBakingCount",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 0,
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "code" : "MomBakingCount",
                "label" : "momBakingCount",
                "originalId" : "39e48061-3eff-44e3-9996-5e014e260341",
                "bindingField" : "momBakingCount",
                "bindingPath" : "momBakingCount",
                "name" : "烘焙次数"
              } ],
              "displayName" : "其他入库vo",
              "name" : "QTRKVO"
            },
            "id" : "604e5add-7392-402c-86a4-a720976b8b89",
            "code" : "QTRKVO",
            "label" : "qtrkvos",
            "name" : "其他入库vo"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/QTRKVO",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "id" : "c9ed1775-c839-4d48-9523-22826598bd6a",
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "QTRKVO",
          "name" : "其他入库vo"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "QTRKLIST_state_machine",
          "name" : "其他入库列表_frm",
          "uri" : "544b697d-2ef7-41ff-8713-4efee9a347cc",
          "code" : "QTRKLIST_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "其他入库vo",
          "fields" : [ ],
          "stateMachine" : "QTRKLIST_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d927a577-e16e-439f-8ede-cfdb06670f77",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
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
              "value" : "#{data-grid-component}",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f5412f1b-c525-4e78-ab88-2e05872fdbdd",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1500\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2114",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b0a55a44-68d8-46c6-ac5e-57a49a09f65e",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1500\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2114",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"rootviewmodelcopy1\",\"iscopy\":\"0\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8ea30425-fb1d-452e-ac9d-5cc1c0f77273",
            "code" : "rootviewmodelsearch1",
            "name" : "自定义筛选事件1",
            "params" : [ ],
            "handlerName" : "search",
            "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ca541474-5740-48ef-8a27-bcd8991cb3f9",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "复制点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "040a2449-fdf0-4a24-a45a-5ab9dd8b4a70",
            "code" : "rootviewmodeltoolBarItemClick21",
            "name" : "删除点击事件21",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "其他入库vo",
          "fields" : [ {
            "type" : "Form",
            "id" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
            "fieldName" : "momDocumentCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
            "fieldName" : "momWarehouse",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
            "fieldName" : "momDocumentStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "type" : {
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
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "b338b112-b175-4d51-9d82-b3fae7217728",
            "fieldName" : "momTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
            "fieldName" : "momHandledBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9b97ac87-83f4-425d-8371-885e241103c4",
            "fieldName" : "momMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
            "fieldName" : "momMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3a575126-1961-442e-9b5b-b79298a86c34",
            "fieldName" : "momMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
            "fieldName" : "momSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c679e760-5c74-4304-a65a-d3e6fb9207e3",
            "fieldName" : "momUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
            "fieldName" : "momInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
            "fieldName" : "momPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "496823db-4e72-4265-9b5b-ed9f76102450",
            "fieldName" : "momGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "711d468f-f724-4135-bbd7-5254d7f7e7a8",
            "fieldName" : "momReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
            "fieldName" : "momIsSpecialUse",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "name" : "否",
                  "value" : "0"
                }, {
                  "name" : "是",
                  "value" : "1"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "39e48061-3eff-44e3-9996-5e014e260341",
            "fieldName" : "momBakingCount",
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
              "value" : "rootviewmodelsearch1"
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
          }, {
            "id" : "e68b258d-c133-4452-8171-dd268f0c623b",
            "code" : "datagridcomponentviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1500\",\"height\":\"800\",\"title\":\"其他入库\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2735",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\",\"type\":\"qtrk\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "64c06c0d-af39-4329-89db-dd42ea223f36",
            "code" : "datagridcomponentviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1500\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2114",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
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
          "enableValidation" : false,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "rootviewmodelsearch1",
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
                  "id" : "8917ea9e-f12a-4523-b2b3-16e33c706bed",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "8917ea9e-f12a-4523-b2b3-16e33c706bed",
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
                  "id" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                  "labelCode" : "MomDocumentCode",
                  "code" : "MomDocumentCode",
                  "name" : "单据编码",
                  "control" : {
                    "id" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDocumentTime",
                    "endFieldCode" : "MomDocumentTime"
                  }
                }, {
                  "id" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                  "labelCode" : "MomWarehouse",
                  "code" : "MomWarehouse",
                  "name" : "仓库",
                  "control" : {
                    "id" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
                  "labelCode" : "MomDocumentStatus",
                  "code" : "MomDocumentStatus",
                  "name" : "单据状态",
                  "control" : {
                    "id" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "存草稿",
                      "value" : "0"
                    }, {
                      "name" : "已完成",
                      "value" : "1"
                    }, {
                      "name" : "已红冲",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "455ef979-9a40-456d-85b3-c45576de0ff8",
                  "labelCode" : "MomDocumentType",
                  "code" : "MomDocumentType",
                  "name" : "单据类型",
                  "control" : {
                    "id" : "455ef979-9a40-456d-85b3-c45576de0ff8",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                      "name" : "其他车间出库",
                      "value" : "9"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "b338b112-b175-4d51-9d82-b3fae7217728",
                  "labelCode" : "MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "b338b112-b175-4d51-9d82-b3fae7217728",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
                  "labelCode" : "MomHandledBy",
                  "code" : "MomHandledBy",
                  "name" : "经手人",
                  "control" : {
                    "id" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                    "uri" : "QTRKVO.momHandledBy",
                    "idField" : "id",
                    "valueField" : "name",
                    "textField" : "name",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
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
                  "id" : "9b97ac87-83f4-425d-8371-885e241103c4",
                  "labelCode" : "MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "9b97ac87-83f4-425d-8371-885e241103c4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                  "labelCode" : "MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3a575126-1961-442e-9b5b-b79298a86c34",
                  "labelCode" : "MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "control" : {
                    "id" : "3a575126-1961-442e-9b5b-b79298a86c34",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                  "labelCode" : "MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c679e760-5c74-4304-a65a-d3e6fb9207e3",
                  "labelCode" : "MomUnit",
                  "code" : "MomUnit",
                  "name" : "单位",
                  "control" : {
                    "id" : "c679e760-5c74-4304-a65a-d3e6fb9207e3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
                  "labelCode" : "MomPeriodValidity",
                  "code" : "MomPeriodValidity",
                  "name" : "有效期",
                  "control" : {
                    "id" : "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomPeriodValidity",
                    "endFieldCode" : "MomPeriodValidity"
                  }
                }, {
                  "id" : "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
                  "labelCode" : "MomNumber",
                  "code" : "MomNumber",
                  "name" : "数量",
                  "control" : {
                    "id" : "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "496823db-4e72-4265-9b5b-ed9f76102450",
                  "labelCode" : "MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "496823db-4e72-4265-9b5b-ed9f76102450",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "711d468f-f724-4135-bbd7-5254d7f7e7a8",
                  "labelCode" : "MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区",
                  "control" : {
                    "id" : "711d468f-f724-4135-bbd7-5254d7f7e7a8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
                  "labelCode" : "MomIsSpecialUse",
                  "code" : "MomIsSpecialUse",
                  "name" : "是否专用",
                  "control" : {
                    "id" : "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "否",
                      "value" : "not"
                    }, {
                      "name" : "是",
                      "value" : "is"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "64d8f353-163f-4904-a55f-09570a21a757",
                  "labelCode" : "SLCRKMXID",
                  "code" : "SLCRKMXID",
                  "name" : "申领出入库明细ID",
                  "control" : {
                    "id" : "64d8f353-163f-4904-a55f-09570a21a757",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                  "labelCode" : "MomDocumentCode",
                  "code" : "MomDocumentCode",
                  "name" : "单据编码",
                  "control" : {
                    "id" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDocumentTime",
                    "endFieldCode" : "MomDocumentTime"
                  }
                }, {
                  "id" : "9b97ac87-83f4-425d-8371-885e241103c4",
                  "labelCode" : "MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "9b97ac87-83f4-425d-8371-885e241103c4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                  "labelCode" : "MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3a575126-1961-442e-9b5b-b79298a86c34",
                  "labelCode" : "MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "control" : {
                    "id" : "3a575126-1961-442e-9b5b-b79298a86c34",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                  "labelCode" : "MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                  "labelCode" : "MomWarehouse",
                  "code" : "MomWarehouse",
                  "name" : "仓库",
                  "control" : {
                    "id" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
                  "labelCode" : "MomHandledBy",
                  "code" : "MomHandledBy",
                  "name" : "经手人",
                  "control" : {
                    "id" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                    "uri" : "QTRKVO.momHandledBy",
                    "idField" : "id",
                    "valueField" : "name",
                    "textField" : "name",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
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
                  "id" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
                  "labelCode" : "MomDocumentStatus",
                  "code" : "MomDocumentStatus",
                  "name" : "单据状态",
                  "control" : {
                    "id" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "存草稿",
                      "value" : "0"
                    }, {
                      "name" : "已完成",
                      "value" : "1"
                    }, {
                      "name" : "已红冲",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "QTRKLIST",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "rootviewmodelsearch1",
                "isControlInline" : true,
                "visible" : true,
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选",
                "openAdvancedMode" : false,
                "queryAfterValueChange" : false,
                "hideOrgselector" : false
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'其他入库列表'}}</h4>"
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
                    "click" : "rootviewmodelopenDialog1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : false,
                    "click" : null,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
                    "click" : "rootviewmodelRemoveRows1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-200o",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "复制",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-fken",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick21",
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
              }, {
                "id" : "modalcontainer_2114",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "QTHCRKWH-6s0n-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "QTHCRKWH-6s0n-component-QTHCRKWH-root-component"
              }, {
                "id" : "modalcontainer_2735",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "QTHCVIEW-tfjy-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "QTHCVIEW-tfjy-component-QTHCVIEW-root-component"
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
              "dataSource" : "qtrkvos",
              "fields" : [ {
                "id" : "momDocumentCode_c29d130e_drqh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据编码",
                "captionTemplate" : null,
                "dataField" : "momDocumentCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentCode",
                  "field" : "c29d130e-ed6c-4122-88b8-edccfe4f228f",
                  "fullPath" : "MomDocumentCode"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDocumentTime_e64eb5cd_x9zm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据时间",
                "captionTemplate" : null,
                "dataField" : "momDocumentTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
                  "fullPath" : "MomDocumentTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWarehouse_27c2d0e8_mmb4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库",
                "captionTemplate" : null,
                "dataField" : "momWarehouse",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouse",
                  "field" : "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
                  "fullPath" : "MomWarehouse"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDocumentStatus_7ccfd50b_skoe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据状态",
                "captionTemplate" : null,
                "dataField" : "momDocumentStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentStatus",
                  "field" : "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
                  "fullPath" : "MomDocumentStatus"
                },
                "enumData" : [ {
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momTeamName_b338b112_u4ia",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组名称",
                "captionTemplate" : null,
                "dataField" : "momTeamName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamName",
                  "field" : "b338b112-b175-4d51-9d82-b3fae7217728",
                  "fullPath" : "MomTeamName"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momHandledBy_9c5fb0df_mvr5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "经手人",
                "captionTemplate" : null,
                "dataField" : "momHandledBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy",
                  "field" : "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
                  "fullPath" : "MomHandledBy"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialName_9b97ac87_d93u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialName",
                  "field" : "9b97ac87-83f4-425d-8371-885e241103c4",
                  "fullPath" : "MomMaterialName"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialCode_a1a50c36_6k6f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialCode",
                  "field" : "a1a50c36-b741-49a7-b7b2-5968081a3607",
                  "fullPath" : "MomMaterialCode"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMark_3a575126_n9nk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMark",
                  "field" : "3a575126-1961-442e-9b5b-b79298a86c34",
                  "fullPath" : "MomMark"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momSpecifications_a42e5cbc_zr38",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecifications",
                  "field" : "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
                  "fullPath" : "MomSpecifications"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momUnit_c679e760_why8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momUnit",
                  "field" : "c679e760-5c74-4304-a65a-d3e6fb9207e3",
                  "fullPath" : "MomUnit"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momInspectionCode_bcd66eae_xl6a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
                  "fullPath" : "MomInspectionCode"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momBakingCount_39e48061_ud5u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "39e48061-3eff-44e3-9996-5e014e260341",
                  "fullPath" : "MomBakingCount"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBakingCount",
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
                "visibleControlledByRules" : true
              }, {
                "id" : "momPeriodValidity_393dee1a_zvyo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
                  "fullPath" : "MomPeriodValidity"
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
                "visibleControlledByRules" : true
              }, {
                "id" : "momNumber_f338b9a5_dqg8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数量",
                "captionTemplate" : null,
                "dataField" : "momNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
                  "fullPath" : "MomNumber"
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
                "visibleControlledByRules" : true
              }, {
                "id" : "momGoodsAllocation_496823db_7i06",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation",
                  "field" : "496823db-4e72-4265-9b5b-ed9f76102450",
                  "fullPath" : "MomGoodsAllocation"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReservoirAreaName_711d468f_ys6t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区",
                "captionTemplate" : null,
                "dataField" : "momReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaName",
                  "field" : "711d468f-f724-4135-bbd7-5254d7f7e7a8",
                  "fullPath" : "MomReservoirAreaName"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momIsSpecialUse_f7e1726e_kt6w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否专用",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIsSpecialUse",
                  "field" : "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
                  "fullPath" : "MomIsSpecialUse"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : false,
                "dataField" : "momIsSpecialUse",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "captionTipStyler" : "",
                "colTemplate" : "<span *ngIf=\"ctx.rowData.momIsSpecialUse === '0'\">\r\n   <span class=\"badge-round-danger mr-2\"></span>{{'GridField/momIsSpecialUse_f7e1726e_kt6w/enumData/0'|lang:lang:'否'}}\r\n</span>\r\n<span *ngIf=\"ctx.rowData.momIsSpecialUse === '1'\">\r\n   <span class=\"badge-round-success mr-2\"></span>{{'GridField/momIsSpecialUse_f7e1726e_kt6w/enumData/1'|lang:lang:'是'}}\r\n</span>",
                "iconConfigForEnumData" : {
                  "type" : "process",
                  "iconEnumMapping" : {
                    "dangerRound" : "0",
                    "successRound" : "1"
                  }
                },
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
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
              "styler" : "(rowData) => {\r\n    return {\r\n        style: {\r\n            \"font-size\": \"20px\",\r\n        }\r\n    };\r\n}",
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
              "enableCommandColumn" : "custom",
              "onEditClicked" : null,
              "onDeleteClicked" : null,
              "commandColumnWidth" : 150,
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
              "rowHeight" : 45,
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
              "pageSize" : 20,
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n\t<div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.datagridcomponentviewmodelopenDialog1()\" class=\"btn-link btn ng-star-inserted\" [disabled]=\"ctx.rowData['momDocumentStatus']==1?false:true\">查看</button>\r\n\t\t<button\r\n\t\t (click)=\"this.viewModel.datagridcomponentviewmodelopenDialog2()\" class=\"btn-link btn ng-star-inserted\" [disabled]=\"ctx.rowData['momDocumentStatus']==0?false:true\">编辑</button>\r\n\t</div>\r\n</div>",
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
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
          }, {
            "host" : "d927a577-e16e-439f-8ede-cfdb06670f77",
            "handler" : "RemoveRows"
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
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "f5412f1b-c525-4e78-ab88-2e05872fdbdd",
            "handler" : "openDialog"
          }, {
            "host" : "e68b258d-c133-4452-8171-dd268f0c623b",
            "handler" : "openDialog"
          }, {
            "host" : "64c06c0d-af39-4329-89db-dd42ea223f36",
            "handler" : "openDialog"
          }, {
            "host" : "b0a55a44-68d8-46c6-ac5e-57a49a09f65e",
            "handler" : "openDialog"
          } ]
        }, {
          "id" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "name" : "QTRKLIST_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "8ea30425-fb1d-452e-ac9d-5cc1c0f77273",
            "handler" : "search"
          }, {
            "host" : "ee3c0fa4-0455-4113-8caf-4ff008cbf710",
            "handler" : "search"
          }, {
            "host" : "ca541474-5740-48ef-8a27-bcd8991cb3f9",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "ca228300-d527-4962-b2e8-51ce83c96d7c",
            "handler" : "search"
          }, {
            "host" : "040a2449-fdf0-4a24-a45a-5ab9dd8b4a70",
            "handler" : "toolBarItemClick2"
          } ],
          "code" : "QTRKLIST_frm_Controller",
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
          "commands" : [ {
            "code" : "Filter1",
            "name" : "Filter1",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "315e674b-ad11-48b7-ba5f-5c7150c3fc75",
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
                "id" : "8ea30425-fb1d-452e-ac9d-5cc1c0f77273",
                "label" : "rootviewmodelsearch1",
                "name" : "自定义筛选事件1",
                "handlerName" : "search",
                "params" : [ ],
                "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "label" : "QTRKLIST_frm_Controller",
                "name" : "其他入库列表_frm_Controller"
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
                "id" : "f5412f1b-c525-4e78-ab88-2e05872fdbdd",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1500\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2114",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "label" : "DialogController",
                "name" : "弹窗控制器"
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
                "id" : "d927a577-e16e-439f-8ede-cfdb06670f77",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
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
                  "value" : "#{data-grid-component}",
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
            "id" : "toolBarItem-200o",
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
                "id" : "ca541474-5740-48ef-8a27-bcd8991cb3f9",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "复制点击事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "label" : "QTRKLIST_frm_Controller",
                "name" : "其他入库列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-fken",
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
                "id" : "040a2449-fdf0-4a24-a45a-5ab9dd8b4a70",
                "label" : "rootviewmodeltoolBarItemClick21",
                "name" : "删除点击事件21",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "label" : "QTRKLIST_frm_Controller",
                "name" : "其他入库列表_frm_Controller"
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
                "id" : "8ea30425-fb1d-452e-ac9d-5cc1c0f77273",
                "label" : "rootviewmodelsearch1",
                "name" : "自定义筛选事件1",
                "handlerName" : "search",
                "params" : [ ],
                "cmpId" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "23bbe62f-715e-43e6-ac03-524c2e788e89",
                "label" : "QTRKLIST_frm_Controller",
                "name" : "其他入库列表_frm_Controller"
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
                  "id" : "17c8cc88-4d8b-22b2-1882-9dad13b13c5f",
                  "name" : "loadCommandName",
                  "value" : "rootviewmodelsearch1",
                  "shownName" : "切换页面后回调方法",
                  "description" : "必填，通常用来加载数据，例如：指定LoadList方法",
                  "editorType" : null,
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
                    "Code" : "loadCommandName",
                    "Name" : "切换页面后回调方法",
                    "Description" : "必填，通常用来加载数据，例如：指定LoadList方法",
                    "ParameterType" : "string",
                    "controlSource" : {
                      "type" : "ComboLookup",
                      "context" : {
                        "columns" : {
                          "type" : "array",
                          "value" : "[{\"field\":\"id\",\"title\":\"Id\"},{\"field\":\"name\",\"title_zh\":\"命令名称\",\"title_zht\":\"命令名稱\",\"title_en\":\"Command Name\"}]"
                        },
                        "data" : {
                          "type" : "string",
                          "value" : ":CommandsTree"
                        }
                      }
                    },
                    "Id" : "17c8cc88-4d8b-22b2-1882-9dad13b13c5f",
                    "IsRetVal" : false,
                    "EditorType" : null
                  }
                }, {
                  "id" : "438fd991-03c7-9e62-bbc7-edd0e1256b92",
                  "name" : "loadCommandFrameId",
                  "value" : "#{root-component}",
                  "shownName" : "目标组件",
                  "description" : "回调方法所在的组件标识",
                  "editorType" : null,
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
                    "Code" : "loadCommandFrameId",
                    "Name" : "目标组件",
                    "Description" : "回调方法所在的组件标识",
                    "ParameterType" : "string",
                    "controlSource" : {
                      "type" : "Select",
                      "context" : {
                        "data" : {
                          "type" : "string",
                          "value" : ":Components"
                        }
                      }
                    },
                    "Id" : "438fd991-03c7-9e62-bbc7-edd0e1256b92",
                    "IsRetVal" : false,
                    "EditorType" : null
                  }
                } ],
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
                  "id" : "17c8cc88-4d8b-22b2-1882-9dad13b13c5f",
                  "name" : "loadCommandName",
                  "value" : "rootviewmodelsearch1",
                  "shownName" : "切换页面后回调方法",
                  "description" : "必填，通常用来加载数据，例如：指定LoadList方法",
                  "editorType" : null,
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
                    "Code" : "loadCommandName",
                    "Name" : "切换页面后回调方法",
                    "Description" : "必填，通常用来加载数据，例如：指定LoadList方法",
                    "ParameterType" : "string",
                    "controlSource" : {
                      "type" : "ComboLookup",
                      "context" : {
                        "columns" : {
                          "type" : "array",
                          "value" : "[{\"field\":\"id\",\"title\":\"Id\"},{\"field\":\"name\",\"title_zh\":\"命令名称\",\"title_zht\":\"命令名稱\",\"title_en\":\"Command Name\"}]"
                        },
                        "data" : {
                          "type" : "string",
                          "value" : ":CommandsTree"
                        }
                      }
                    },
                    "Id" : "17c8cc88-4d8b-22b2-1882-9dad13b13c5f",
                    "IsRetVal" : false,
                    "EditorType" : null
                  }
                }, {
                  "id" : "438fd991-03c7-9e62-bbc7-edd0e1256b92",
                  "name" : "loadCommandFrameId",
                  "value" : "#{root-component}",
                  "shownName" : "目标组件",
                  "description" : "回调方法所在的组件标识",
                  "editorType" : null,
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
                    "Code" : "loadCommandFrameId",
                    "Name" : "目标组件",
                    "Description" : "回调方法所在的组件标识",
                    "ParameterType" : "string",
                    "controlSource" : {
                      "type" : "Select",
                      "context" : {
                        "data" : {
                          "type" : "string",
                          "value" : ":Components"
                        }
                      }
                    },
                    "Id" : "438fd991-03c7-9e62-bbc7-edd0e1256b92",
                    "IsRetVal" : false,
                    "EditorType" : null
                  }
                } ],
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
                  "id" : "17c8cc88-4d8b-22b2-1882-9dad13b13c5f",
                  "name" : "loadCommandName",
                  "value" : "rootviewmodelsearch1",
                  "shownName" : "切换页面后回调方法",
                  "description" : "必填，通常用来加载数据，例如：指定LoadList方法",
                  "editorType" : null,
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
                    "Code" : "loadCommandName",
                    "Name" : "切换页面后回调方法",
                    "Description" : "必填，通常用来加载数据，例如：指定LoadList方法",
                    "ParameterType" : "string",
                    "controlSource" : {
                      "type" : "ComboLookup",
                      "context" : {
                        "columns" : {
                          "type" : "array",
                          "value" : "[{\"field\":\"id\",\"title\":\"Id\"},{\"field\":\"name\",\"title_zh\":\"命令名称\",\"title_zht\":\"命令名稱\",\"title_en\":\"Command Name\"}]"
                        },
                        "data" : {
                          "type" : "string",
                          "value" : ":CommandsTree"
                        }
                      }
                    },
                    "Id" : "17c8cc88-4d8b-22b2-1882-9dad13b13c5f",
                    "IsRetVal" : false,
                    "EditorType" : null
                  }
                }, {
                  "id" : "438fd991-03c7-9e62-bbc7-edd0e1256b92",
                  "name" : "loadCommandFrameId",
                  "value" : "#{root-component}",
                  "shownName" : "目标组件",
                  "description" : "回调方法所在的组件标识",
                  "editorType" : null,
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
                    "Code" : "loadCommandFrameId",
                    "Name" : "目标组件",
                    "Description" : "回调方法所在的组件标识",
                    "ParameterType" : "string",
                    "controlSource" : {
                      "type" : "Select",
                      "context" : {
                        "data" : {
                          "type" : "string",
                          "value" : ":Components"
                        }
                      }
                    },
                    "Id" : "438fd991-03c7-9e62-bbc7-edd0e1256b92",
                    "IsRetVal" : false,
                    "EditorType" : null
                  }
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
          "id" : "QTHCRKWH-6s0n-component",
          "uri" : "7a54e220-a720-4494-a21d-d893b4faed5b",
          "name" : "其他焊材入库维护",
          "code" : "QTHCRKWH",
          "fileName" : "QTHCRKWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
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
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_2114",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglsymqtslcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "QTHCVIEW-tfjy-component",
          "uri" : "100d2d9b-e4a0-4b94-8a42-d869d06f453e",
          "name" : "查看详情",
          "code" : "QTHCVIEW",
          "fileName" : "QTHCVIEW.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMQTSLCRK/bo-dgmomglsymqtslcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMQTSLCRK.DGMOMGLSYMQTSLCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_2735",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglsymqtslcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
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
    },
    "Id" : "315e674b-ad11-48b7-ba5f-5c7150c3fc75",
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