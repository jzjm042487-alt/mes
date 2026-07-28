{
  "Header" : {
    "Code" : "ZZPConfiglist",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "在制品工序配置",
    "FileName" : "ZZPConfiglist.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "7ff038a9-ec42-4700-b416-f1c5d2139596",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c9aa9025-23fc-4461-8a15-1f378ecc1904",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "ZZPConfiglist.frm",
      "Name" : "ZZPConfiglist.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "7ff038a9-ec42-4700-b416-f1c5d2139596",
    "Contents" : {
      "module" : {
        "id" : "ZZPConfiglist",
        "code" : "ZZPConfiglist",
        "name" : "在制品工序配置",
        "caption" : "在制品工序配置",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-04-08T09:03:30.848Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "f67449c2-7864-479d-bbe5-b1d7bb6bc377",
          "eapiCode" : "ZZPConfiglist_frm",
          "eapiName" : "在制品工序配置_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "sourceType" : "vo",
          "id" : "910abc3e-4452-4c5b-b8a4-58a44cb39fdc",
          "code" : "ZZPConfiglist_frm",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "8cbd14bd-eedb-4839-b9bd-b35d90b7df3d",
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "originalId" : "8cbd14bd-eedb-4839-b9bd-b35d90b7df3d",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "defaultValue" : "",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "33203d46-f14e-4355-9a2a-78545a12d989",
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "33203d46-f14e-4355-9a2a-78545a12d989",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本"
              }, {
                "$type" : "ComplexField",
                "name" : "零件类别",
                "id" : "0e2ee37c-c33d-474e-8461-cd687521fe3e",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "零件类别",
                    "id" : "801d6d16-2e65-40a5-b4c4-9846de1bfd5d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomComponentCategory.MomComponentCategory",
                    "label" : "momComponentCategory",
                    "originalId" : "801d6d16-2e65-40a5-b4c4-9846de1bfd5d",
                    "code" : "MomComponentCategory",
                    "bindingPath" : "momComponentCategory.momComponentCategory",
                    "bindingField" : "momComponentCategory"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "fb1185b8-673e-4b01-8544-21a1e416007f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomComponentCategory.MomComponentCategory_ID",
                    "label" : "momComponentCategory_ID",
                    "originalId" : "fb1185b8-673e-4b01-8544-21a1e416007f",
                    "code" : "ID",
                    "bindingPath" : "momComponentCategory.momComponentCategory_ID",
                    "bindingField" : "momComponentCategory_MomComponentCategory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "零件类型名称",
                    "id" : "71c5ba99-c111-4d14-9617-fdf03e8e6e71",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomComponentCategory.MomComponentCategory_MomComponentTypeName",
                    "label" : "momComponentCategory_MomComponentTypeName",
                    "originalId" : "71c5ba99-c111-4d14-9617-fdf03e8e6e71",
                    "code" : "MomComponentTypeName",
                    "bindingPath" : "momComponentCategory.momComponentCategory_MomComponentTypeName",
                    "bindingField" : "momComponentCategory_MomComponentCategory_MomComponentTypeName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momComponentCategory",
                  "name" : "DgYjyPartCategory801d",
                  "displayName" : "零件类别"
                },
                "path" : "MomComponentCategory",
                "label" : "momComponentCategory",
                "originalId" : "0e2ee37c-c33d-474e-8461-cd687521fe3e",
                "code" : "MomComponentCategory",
                "bindingPath" : "momComponentCategory",
                "bindingField" : "momComponentCategory"
              }, {
                "$type" : "ComplexField",
                "name" : "部件类别",
                "id" : "06f951c1-e3a1-4427-a91b-b8fb70419574",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件类别",
                    "id" : "dfda322b-37dd-4c90-ac8f-a75b100d9714",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartCategory.MomPartCategory",
                    "label" : "momPartCategory",
                    "originalId" : "dfda322b-37dd-4c90-ac8f-a75b100d9714",
                    "code" : "MomPartCategory",
                    "bindingPath" : "momPartCategory.momPartCategory",
                    "bindingField" : "momPartCategory"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "5d5bd0cd-bbdf-4dd5-b75f-b3a57975777b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartCategory.MomPartCategory_ID",
                    "label" : "momPartCategory_ID",
                    "originalId" : "5d5bd0cd-bbdf-4dd5-b75f-b3a57975777b",
                    "code" : "ID",
                    "bindingPath" : "momPartCategory.momPartCategory_ID",
                    "bindingField" : "momPartCategory_MomPartCategory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件类型",
                    "id" : "485db6b8-bf75-4aa9-9966-0140c046491c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartCategory.MomPartCategory_MomPartType",
                    "label" : "momPartCategory_MomPartType",
                    "originalId" : "485db6b8-bf75-4aa9-9966-0140c046491c",
                    "code" : "MomPartType",
                    "bindingPath" : "momPartCategory.momPartCategory_MomPartType",
                    "bindingField" : "momPartCategory_MomPartCategory_MomPartType"
                  } ],
                  "entities" : [ ],
                  "primary" : "momPartCategory",
                  "name" : "DgFgmPartTypeDfDa",
                  "displayName" : "部件类型"
                },
                "path" : "MomPartCategory",
                "label" : "momPartCategory",
                "originalId" : "06f951c1-e3a1-4427-a91b-b8fb70419574",
                "code" : "MomPartCategory",
                "bindingPath" : "momPartCategory",
                "bindingField" : "momPartCategory"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "工序类型",
                "id" : "3c773dd5-7011-4416-a9b4-b99936d773bc",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "热处理",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "油漆",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "水压",
                    "value" : "2"
                  }, {
                    "disabled" : false,
                    "name" : "气割",
                    "value" : "3"
                  }, {
                    "disabled" : false,
                    "name" : "加工坡口",
                    "value" : "4"
                  }, {
                    "disabled" : false,
                    "name" : "发运",
                    "value" : "5"
                  }, {
                    "disabled" : false,
                    "name" : "包装",
                    "value" : "6"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomProcessType",
                "label" : "momProcessType",
                "originalId" : "3c773dd5-7011-4416-a9b4-b99936d773bc",
                "code" : "MomProcessType",
                "bindingPath" : "momProcessType",
                "bindingField" : "momProcessType"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "在制品形式",
                "id" : "ee02c1e8-e2d7-4538-a024-43de20f48aab",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "机焊后管圈",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "弯管后管圈",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "装配管屏",
                    "value" : "2"
                  }, {
                    "disabled" : false,
                    "name" : "热处理管屏",
                    "value" : "3"
                  }, {
                    "disabled" : false,
                    "name" : "水压管屏",
                    "value" : "4"
                  }, {
                    "disabled" : false,
                    "name" : "油包管屏",
                    "value" : "5"
                  }, {
                    "disabled" : false,
                    "name" : "备料管段",
                    "value" : "6"
                  }, {
                    "disabled" : false,
                    "name" : "共用段管圈",
                    "value" : "7"
                  }, {
                    "disabled" : false,
                    "name" : "共用弯管",
                    "value" : "8"
                  }, {
                    "disabled" : false,
                    "name" : "包装后管屏",
                    "value" : "9"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomZZPForm",
                "label" : "momZZPForm",
                "originalId" : "ee02c1e8-e2d7-4538-a024-43de20f48aab",
                "code" : "MomZZPForm",
                "bindingPath" : "momZZPForm",
                "bindingField" : "momZZPForm"
              }, {
                "$type" : "ComplexField",
                "name" : "标准工序Id",
                "id" : "aa1f73f3-1ee4-4f01-b3de-6b0d06c36c3c",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "标准工序Id",
                    "id" : "ad5a100d-46a3-474c-b47f-0797b1d8ea39",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStandardProcessId.MomStandardProcessId",
                    "label" : "momStandardProcessId",
                    "originalId" : "ad5a100d-46a3-474c-b47f-0797b1d8ea39",
                    "code" : "MomStandardProcessId",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId",
                    "bindingField" : "momStandardProcessId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "c90764f2-a331-4733-ba7f-7ed0eef30d98",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStandardProcessId.MomStandardProcessId_ID",
                    "label" : "momStandardProcessId_ID",
                    "originalId" : "c90764f2-a331-4733-ba7f-7ed0eef30d98",
                    "code" : "ID",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_ID",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "工序类型",
                    "id" : "e47c72f3-cdde-4e88-a3ea-273f27096099",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "备料标准工序",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "工艺标准工序",
                        "value" : "1"
                      }, {
                        "disabled" : false,
                        "name" : "返修标准工序",
                        "value" : "2"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 255,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessType",
                    "label" : "momStandardProcessId_MomProcessType",
                    "originalId" : "e47c72f3-cdde-4e88-a3ea-273f27096099",
                    "code" : "MomProcessType",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessType",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessType"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工序编码",
                    "id" : "0ceac1da-ba4c-4644-9913-219077b2e334",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessCode",
                    "label" : "momStandardProcessId_MomProcessCode",
                    "originalId" : "0ceac1da-ba4c-4644-9913-219077b2e334",
                    "code" : "MomProcessCode",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessCode",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessCode"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工序名称",
                    "id" : "b182c596-b2f5-4e15-84f0-5d1d4ce97740",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessName",
                    "label" : "momStandardProcessId_MomProcessName",
                    "originalId" : "b182c596-b2f5-4e15-84f0-5d1d4ce97740",
                    "code" : "MomProcessName",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessName",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "name" : "工序内容",
                    "id" : "947fdb37-2beb-4564-8b5b-4fc654df6882",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessContent",
                    "label" : "momStandardProcessId_MomProcessContent",
                    "originalId" : "947fdb37-2beb-4564-8b5b-4fc654df6882",
                    "code" : "MomProcessContent",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessContent",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessContent"
                  } ],
                  "entities" : [ ],
                  "primary" : "momStandardProcessId",
                  "name" : "DgYjyStandardProcessAd5A",
                  "displayName" : "标准工序维护"
                },
                "path" : "MomStandardProcessId",
                "label" : "momStandardProcessId",
                "originalId" : "aa1f73f3-1ee4-4f01-b3de-6b0d06c36c3c",
                "code" : "MomStandardProcessId",
                "bindingPath" : "momStandardProcessId",
                "bindingField" : "momStandardProcessId"
              }, {
                "$type" : "ComplexField",
                "name" : "工厂Id",
                "id" : "3079e7d4-5409-447f-8bee-2081c0bfeb34",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂Id",
                    "id" : "7e59763e-1309-487d-bf86-4581a5704f29",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFactoryId.MomFactoryId",
                    "label" : "momFactoryId",
                    "originalId" : "7e59763e-1309-487d-bf86-4581a5704f29",
                    "code" : "MomFactoryId",
                    "bindingPath" : "momFactoryId.momFactoryId",
                    "bindingField" : "momFactoryId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "085ed521-7aa4-49d0-b1cd-0fb24c3c7d9b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFactoryId.MomFactoryId_ID",
                    "label" : "momFactoryId_ID",
                    "originalId" : "085ed521-7aa4-49d0-b1cd-0fb24c3c7d9b",
                    "code" : "ID",
                    "bindingPath" : "momFactoryId.momFactoryId_ID",
                    "bindingField" : "momFactoryId_MomFactoryId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂编码",
                    "id" : "76b33480-ada0-4dca-82b0-0fa067143999",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryCode",
                    "label" : "momFactoryId_MomFactoryCode",
                    "originalId" : "76b33480-ada0-4dca-82b0-0fa067143999",
                    "code" : "MomFactoryCode",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryCode",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryCode"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂名称",
                    "id" : "ba0262ce-3e71-4b23-b9ad-e2df23ba1fcb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryName",
                    "label" : "momFactoryId_MomFactoryName",
                    "originalId" : "ba0262ce-3e71-4b23-b9ad-e2df23ba1fcb",
                    "code" : "MomFactoryName",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryName",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂短名",
                    "id" : "5f0a1d70-da0f-4c5b-9643-edd0219b5417",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryShortName",
                    "label" : "momFactoryId_MomFactoryShortName",
                    "originalId" : "5f0a1d70-da0f-4c5b-9643-edd0219b5417",
                    "code" : "MomFactoryShortName",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryShortName",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryShortName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂类型",
                    "id" : "1e8a0da0-8aa8-4938-bb6c-2dc9c14da1a0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryType",
                    "label" : "momFactoryId_MomFactoryType",
                    "originalId" : "1e8a0da0-8aa8-4938-bb6c-2dc9c14da1a0",
                    "code" : "MomFactoryType",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryType",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryType"
                  } ],
                  "entities" : [ ],
                  "primary" : "momFactoryId",
                  "name" : "GCJMSYMGCGL7e59",
                  "displayName" : "工厂管理"
                },
                "path" : "MomFactoryId",
                "label" : "momFactoryId",
                "originalId" : "3079e7d4-5409-447f-8bee-2081c0bfeb34",
                "code" : "MomFactoryId",
                "bindingPath" : "momFactoryId",
                "bindingField" : "momFactoryId"
              }, {
                "$type" : "ComplexField",
                "name" : "质检表单模板Id",
                "id" : "ecdaea2d-1b02-41df-876c-3d164af7e436",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "质检表单模板Id",
                    "id" : "6fcb42d3-9abf-48e5-9b24-50f196bc6398",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomQualityInspectionFormId.MomQualityInspectionFormId",
                    "label" : "momQualityInspectionFormId",
                    "originalId" : "6fcb42d3-9abf-48e5-9b24-50f196bc6398",
                    "code" : "MomQualityInspectionFormId",
                    "bindingPath" : "momQualityInspectionFormId.momQualityInspectionFormId",
                    "bindingField" : "momQualityInspectionFormId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "fc50d6fe-1ef8-481a-8603-55bbf8403be6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomQualityInspectionFormId.MomQualityInspectionFormId_ID",
                    "label" : "momQualityInspectionFormId_ID",
                    "originalId" : "fc50d6fe-1ef8-481a-8603-55bbf8403be6",
                    "code" : "ID",
                    "bindingPath" : "momQualityInspectionFormId.momQualityInspectionFormId_ID",
                    "bindingField" : "momQualityInspectionFormId_MomQualityInspectionFormId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "模板名称",
                    "id" : "e6f6d0b2-b15e-44ef-a0a2-18bbce9cd5a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomQualityInspectionFormId.MomQualityInspectionFormId_name",
                    "label" : "momQualityInspectionFormId_name",
                    "originalId" : "e6f6d0b2-b15e-44ef-a0a2-18bbce9cd5a9",
                    "code" : "name",
                    "bindingPath" : "momQualityInspectionFormId.momQualityInspectionFormId_name",
                    "bindingField" : "momQualityInspectionFormId_MomQualityInspectionFormId_name"
                  } ],
                  "entities" : [ ],
                  "primary" : "momQualityInspectionFormId",
                  "name" : "QcFormTemplate6fcb",
                  "displayName" : "质检表单模板"
                },
                "path" : "MomQualityInspectionFormId",
                "label" : "momQualityInspectionFormId",
                "originalId" : "ecdaea2d-1b02-41df-876c-3d164af7e436",
                "code" : "MomQualityInspectionFormId",
                "bindingPath" : "momQualityInspectionFormId",
                "bindingField" : "momQualityInspectionFormId"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "262ac26e-7b5c-4d14-8a29-9d2b2c0cad69",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo262a",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "262ac26e-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "创建时间",
                    "id" : "262ac26e-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "262ac26e-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "最后修改时间",
                    "id" : "262ac26e-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人ID",
                    "id" : "262ac26e-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "label" : "createdById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "code" : "CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "bindingField" : "momCreateEdit_CreatedById"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人ID",
                    "id" : "262ac26e-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "label" : "lastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "code" : "LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "262ac26e-7b5c-4d14-8a29-9d2b2c0cad69",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "a3351dc9-6ffd-47b6-8308-c4fe49f82944",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "a3351dc9-6ffd-47b6-8308-c4fe49f82944",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "启用状态",
                "id" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "启用",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "停用",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomEnable",
                "label" : "momEnable",
                "originalId" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                "code" : "MomEnable",
                "bindingPath" : "momEnable",
                "bindingField" : "momEnable"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "displayName" : "在制品配置表",
              "name" : "DGMOMGLSYMZZPPZ"
            },
            "id" : "a7317a8c-80c1-4468-8917-e5a60f0287c0",
            "code" : "DGMOMGLSYMZZPPZ",
            "label" : "dgmomglsymzzppzs",
            "name" : "在制品配置表"
          } ],
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/ZZPConfiglist_frm",
          "name" : "在制品工序配置_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "ZZPConfiglist_state_machine",
          "name" : "在制品工序配置_frm",
          "uri" : "bdf0a1da-1259-4dbf-99ee-2e87d6365e47",
          "code" : "ZZPConfiglist_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "在制品配置表",
          "fields" : [ ],
          "stateMachine" : "ZZPConfiglist_state_machine",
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
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "9a9557b9-38fc-41bf-a97f-04f61c54404d",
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
              "value" : "Load1",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "d4b36e12-7024-4210-be9d-5288b734e4d9",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4046",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "0d778a8b-8556-43f6-be28-3a2151dd9108",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4046",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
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
            "id" : "bcd16050-ac2d-4180-be2e-d51c0a3eba64",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4046",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "64c44c35-3da4-4193-9195-d9fdb0b04cca",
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
          "name" : "在制品配置表",
          "fields" : [ {
            "type" : "Form",
            "id" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
            "fieldName" : "momEnable",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3c773dd5-7011-4416-a9b4-b99936d773bc",
            "fieldName" : "momProcessType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ee02c1e8-e2d7-4538-a024-43de20f48aab",
            "fieldName" : "momZZPForm",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "e6f6d0b2-b15e-44ef-a0a2-18bbce9cd5a9",
            "fieldName" : "momQualityInspectionFormId_MomQualityInspectionFormId_name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ba0262ce-3e71-4b23-b9ad-e2df23ba1fcb",
            "fieldName" : "momFactoryId_MomFactoryId_MomFactoryName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "76b33480-ada0-4dca-82b0-0fa067143999",
            "fieldName" : "momFactoryId_MomFactoryId_MomFactoryCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "262ac26e-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "262ac26e-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "262ac26e-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "262ac26e-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "71c5ba99-c111-4d14-9617-fdf03e8e6e71",
            "fieldName" : "momComponentCategory_MomComponentCategory_MomComponentTypeName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "485db6b8-bf75-4aa9-9966-0140c046491c",
            "fieldName" : "momPartCategory_MomPartCategory_MomPartType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b182c596-b2f5-4e15-84f0-5d1d4ce97740",
            "fieldName" : "momStandardProcessId_MomStandardProcessId_MomProcessName",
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
              "value" : "Filter1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dbf085a1-82b0-467a-8820-11c62f497080",
            "code" : "datagridcomponentviewmodelstart1",
            "name" : "启用1",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "{DATA~/#{data-grid-component}/momEnable}",
              "defaultValue" : null
            } ],
            "handlerName" : "start",
            "cmpId" : "f94bb37d-8010-4984-85ff-f3bd6802e434",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0c8a2a41-0950-420a-a64a-163ceb9491a9",
            "code" : "datagridcomponentviewmodelstop1",
            "name" : "停用1",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "{DATA~/#{data-grid-component}/momEnable}",
              "defaultValue" : null
            } ],
            "handlerName" : "stop",
            "cmpId" : "f94bb37d-8010-4984-85ff-f3bd6802e434",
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
          "onInit" : "Filter1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist   f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-c3ot",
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
                "id" : "query-scheme-c3ot",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                  "labelCode" : "MomEnable",
                  "code" : "MomEnable",
                  "name" : "启用状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "启用",
                      "value" : "0"
                    }, {
                      "disabled" : false,
                      "name" : "停用",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "e47c72f3-cdde-4e88-a3ea-273f27096099",
                  "labelCode" : "MomStandardProcessId.MomStandardProcessId_MomProcessType",
                  "code" : "MomProcessType",
                  "name" : "工序类型",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "e47c72f3-cdde-4e88-a3ea-273f27096099",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "备料标准工序",
                      "value" : "0"
                    }, {
                      "disabled" : false,
                      "name" : "工艺标准工序",
                      "value" : "1"
                    }, {
                      "disabled" : false,
                      "name" : "返修标准工序",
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
                  "id" : "7e59763e-1309-487d-bf86-4581a5704f29",
                  "labelCode" : "MomFactoryId.MomFactoryId",
                  "code" : "MomFactoryId",
                  "name" : "工厂Id",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7e59763e-1309-487d-bf86-4581a5704f29",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLSYMZZPPZ.momFactoryId",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "displayName" : "所属工厂帮助",
                    "type" : "ViewObject",
                    "helpCode" : "GCJMSYMCQGLLookup",
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "extenalParameter" : [ ],
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "extenalParameter" : [ ],
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "mapFields" : null,
                    "displayFields" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                  "labelCode" : "MomEnable",
                  "code" : "MomEnable",
                  "name" : "启用状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "启用",
                      "value" : "0"
                    }, {
                      "disabled" : false,
                      "name" : "停用",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "e47c72f3-cdde-4e88-a3ea-273f27096099",
                  "labelCode" : "MomStandardProcessId.MomStandardProcessId_MomProcessType",
                  "code" : "MomProcessType",
                  "name" : "工序类型",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "e47c72f3-cdde-4e88-a3ea-273f27096099",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "备料标准工序",
                      "value" : "0"
                    }, {
                      "disabled" : false,
                      "name" : "工艺标准工序",
                      "value" : "1"
                    }, {
                      "disabled" : false,
                      "name" : "返修标准工序",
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
                  "id" : "7e59763e-1309-487d-bf86-4581a5704f29",
                  "labelCode" : "MomFactoryId.MomFactoryId",
                  "code" : "MomFactoryId",
                  "name" : "工厂Id",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7e59763e-1309-487d-bf86-4581a5704f29",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLSYMZZPPZ.momFactoryId",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "displayName" : "所属工厂帮助",
                    "type" : "ViewObject",
                    "helpCode" : "GCJMSYMCQGLLookup",
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "extenalParameter" : [ ],
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "extenalParameter" : [ ],
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "mapFields" : null,
                    "displayFields" : ""
                  }
                } ],
                "formId" : "ZZPConfiglist",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "Filter1",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'在制品工序配置'}}</h4>"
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
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog2",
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
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog3",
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
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
                    "items" : [ ],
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
                "id" : "modalcontainer_4046",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "ZZPConfigcard-s4yq-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "ZZPConfigcard-s4yq-component-ZZPConfigcard-root-component"
              }, {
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
              "dataSource" : "dgmomglsymzzppzs",
              "fields" : [ {
                "id" : "momEnable_3f4b499b_niw6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "启用状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEnable",
                  "field" : "3f4b499b-9c90-40b9-a90c-f4b3840e241d",
                  "fullPath" : "MomEnable"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEnable",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "启用",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "停用",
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProcessType_3c773dd5_s7yb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序类型",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessType",
                  "field" : "3c773dd5-7011-4416-a9b4-b99936d773bc",
                  "fullPath" : "MomProcessType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProcessType",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "热处理",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "油漆",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "水压",
                  "value" : "2"
                }, {
                  "disabled" : false,
                  "name" : "气割",
                  "value" : "3"
                }, {
                  "disabled" : false,
                  "name" : "加工坡口",
                  "value" : "4"
                }, {
                  "disabled" : false,
                  "name" : "发运",
                  "value" : "5"
                }, {
                  "disabled" : false,
                  "name" : "包装",
                  "value" : "6"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momComponentCategory_MomComponentCategory_MomComponentTypeName_71c5ba99_oe48",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件类型名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momComponentCategory_MomComponentCategory_MomComponentTypeName",
                  "field" : "71c5ba99-c111-4d14-9617-fdf03e8e6e71",
                  "fullPath" : "MomComponentCategory.MomComponentCategory_MomComponentTypeName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momComponentCategory.momComponentCategory_MomComponentTypeName",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momZZPForm_ee02c1e8_tbck",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "在制品形式",
                "binding" : {
                  "type" : "Form",
                  "path" : "momZZPForm",
                  "field" : "ee02c1e8-e2d7-4538-a024-43de20f48aab",
                  "fullPath" : "MomZZPForm"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momZZPForm",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "机焊后管圈",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "弯管后管圈",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "装配管屏",
                  "value" : "2"
                }, {
                  "disabled" : false,
                  "name" : "热处理管屏",
                  "value" : "3"
                }, {
                  "disabled" : false,
                  "name" : "水压管屏",
                  "value" : "4"
                }, {
                  "disabled" : false,
                  "name" : "油包管屏",
                  "value" : "5"
                }, {
                  "disabled" : false,
                  "name" : "备料管段",
                  "value" : "6"
                }, {
                  "disabled" : false,
                  "name" : "共用段管圈",
                  "value" : "7"
                }, {
                  "disabled" : false,
                  "name" : "共用弯管",
                  "value" : "8"
                }, {
                  "disabled" : false,
                  "name" : "包装后管屏",
                  "value" : "9"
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momQualityInspectionFormId_MomQualityInspectionFormId_name_e6f6d0b2_m4gm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "模板名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momQualityInspectionFormId_MomQualityInspectionFormId_name",
                  "field" : "e6f6d0b2-b15e-44ef-a0a2-18bbce9cd5a9",
                  "fullPath" : "MomQualityInspectionFormId.MomQualityInspectionFormId_name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momQualityInspectionFormId.momQualityInspectionFormId_name",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momPartCategory_MomPartCategory_MomPartType_485db6b8_vsk0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件类型",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartCategory_MomPartCategory_MomPartType",
                  "field" : "485db6b8-bf75-4aa9-9966-0140c046491c",
                  "fullPath" : "MomPartCategory.MomPartCategory_MomPartType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPartCategory.momPartCategory_MomPartType",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momFactoryId_MomFactoryId_MomFactoryName_ba0262ce_23yq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工厂名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFactoryId_MomFactoryId_MomFactoryName",
                  "field" : "ba0262ce-3e71-4b23-b9ad-e2df23ba1fcb",
                  "fullPath" : "MomFactoryId.MomFactoryId_MomFactoryName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momFactoryId.momFactoryId_MomFactoryName",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momFactoryId_MomFactoryId_MomFactoryCode_76b33480_befm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工厂编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFactoryId_MomFactoryId_MomFactoryCode",
                  "field" : "76b33480-ada0-4dca-82b0-0fa067143999",
                  "fullPath" : "MomFactoryId.MomFactoryId_MomFactoryCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momFactoryId.momFactoryId_MomFactoryCode",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedBy_262ac26e_5s2r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "262ac26e-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.createdBy",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedOn_262ac26e_kjmh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "262ac26e-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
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
                "enableBatchEdit" : false,
                "localizationType" : "DateTime",
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_LastChangedBy_262ac26e_r1bd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "262ac26e-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.lastChangedBy",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_LastChangedOn_262ac26e_x224",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "262ac26e-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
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
                "enableBatchEdit" : false,
                "localizationType" : "DateTime",
                "visibleControlledByRules" : true
              }, {
                "id" : "momStandardProcessId_MomStandardProcessId_MomProcessName_b182c596_8pi4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momStandardProcessId_MomStandardProcessId_MomProcessName",
                  "field" : "b182c596-b2f5-4e15-84f0-5d1d4ce97740",
                  "fullPath" : "MomStandardProcessId.MomStandardProcessId_MomProcessName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momStandardProcessId.momStandardProcessId_MomProcessName",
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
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
              "fitColumns" : true,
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
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : "custom",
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
              "pageSize" : 20,
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button *ngIf=\"ctx.rowData['momEnable'] === '1'\" (click)=\"this.viewModel.datagridcomponentviewmodelstart1()\" class=\"btn-link btn ng-star-inserted\">启用</button><button *ngIf=\"ctx.rowData['momEnable'] === '0'\" (click)=\"this.viewModel.datagridcomponentviewmodelstop1()\" class=\"btn-link btn ng-star-inserted\">停用</button></div>\r\n</div>",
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
            "host" : "9a9557b9-38fc-41bf-a97f-04f61c54404d",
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
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "d4b36e12-7024-4210-be9d-5288b734e4d9",
            "handler" : "openDialog"
          }, {
            "host" : "0d778a8b-8556-43f6-be28-3a2151dd9108",
            "handler" : "openDialog"
          }, {
            "host" : "bcd16050-ac2d-4180-be2e-d51c0a3eba64",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "f94bb37d-8010-4984-85ff-f3bd6802e434",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "ZZPConfiglist_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "dbf085a1-82b0-467a-8820-11c62f497080",
            "handler" : "start"
          }, {
            "host" : "0c8a2a41-0950-420a-a64a-163ceb9491a9",
            "handler" : "stop"
          } ],
          "code" : "ZZPConfiglist_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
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
          "commands" : [ {
            "code" : "load",
            "name" : "load",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "ZZPConfigcard-s4yq-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "ZZPConfiglist",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "7ff038a9-ec42-4700-b416-f1c5d2139596",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-c3ot",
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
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
                "id" : "d4b36e12-7024-4210-be9d-5288b734e4d9",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_4046",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : true,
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
                "id" : "0d778a8b-8556-43f6-be28-3a2151dd9108",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_4046",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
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
                "id" : "bcd16050-ac2d-4180-be2e-d51c0a3eba64",
                "label" : "rootviewmodelopenDialog3",
                "name" : "弹出窗口3",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_4046",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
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
                "id" : "9a9557b9-38fc-41bf-a97f-04f61c54404d",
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
                  "value" : "Load1",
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
                "isNewGenerated" : true,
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
        } ],
        "externalComponents" : [ {
          "id" : "ZZPConfigcard-s4yq-component",
          "uri" : "f75b9d46-1b8d-4a5d-95de-574a61faf6f9",
          "name" : "在制品工序配置维护",
          "code" : "ZZPConfigcard",
          "fileName" : "ZZPConfigcard.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_4046",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqywgzx-front",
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