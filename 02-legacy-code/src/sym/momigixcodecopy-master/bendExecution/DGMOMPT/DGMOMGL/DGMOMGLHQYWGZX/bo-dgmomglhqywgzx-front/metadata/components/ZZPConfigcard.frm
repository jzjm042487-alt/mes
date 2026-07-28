{
  "Header" : {
    "Code" : "ZZPConfigcard",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "在制品工序配置维护",
    "FileName" : "ZZPConfigcard.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f75b9d46-1b8d-4a5d-95de-574a61faf6f9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "92ebe316-1a00-4bd0-bb20-a37d04680aac",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "ZZPConfigcard.frm",
      "Name" : "ZZPConfigcard.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "f75b9d46-1b8d-4a5d-95de-574a61faf6f9",
    "Contents" : {
      "module" : {
        "id" : "ZZPConfigcard",
        "code" : "ZZPConfigcard",
        "name" : "在制品工序配置维护",
        "caption" : "在制品工序配置维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-04-08T09:30:12.782Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "b23523c4-dff1-470b-9bc4-3ecd25c04d04",
          "eapiCode" : "ZZPConfigcard_frm",
          "eapiName" : "在制品工序配置维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "sourceType" : "vo",
          "id" : "c8fb8fd2-aa7e-48ae-b0a1-5bd0a994f30a",
          "code" : "ZZPConfigcard_frm",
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
                "id" : "abe0e8a9-9bc5-477f-a8c9-bc15569db3eb",
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "originalId" : "abe0e8a9-9bc5-477f-a8c9-bc15569db3eb",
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
                "id" : "dec62ca5-ccb9-446a-a341-c734934ccac9",
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "dec62ca5-ccb9-446a-a341-c734934ccac9",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "9886de73-da6e-4614-8b83-c39bb9bacbeb",
                    "path" : "MomComponentCategory.MomComponentCategory",
                    "code" : "MomComponentCategory",
                    "label" : "momComponentCategory",
                    "originalId" : "9886de73-da6e-4614-8b83-c39bb9bacbeb",
                    "bindingField" : "momComponentCategory",
                    "bindingPath" : "momComponentCategory.momComponentCategory",
                    "name" : "零件类别"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "c1e292a4-8d08-4d6e-9f08-28bd62207c4d",
                    "path" : "MomComponentCategory.MomComponentCategory_ID",
                    "code" : "ID",
                    "label" : "momComponentCategory_ID",
                    "originalId" : "c1e292a4-8d08-4d6e-9f08-28bd62207c4d",
                    "bindingField" : "momComponentCategory_MomComponentCategory_ID",
                    "bindingPath" : "momComponentCategory.momComponentCategory_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "fc85ba10-404a-4121-b953-bfe0224888df",
                    "path" : "MomComponentCategory.MomComponentCategory_MomComponentTypeName",
                    "code" : "MomComponentTypeName",
                    "label" : "momComponentCategory_MomComponentTypeName",
                    "originalId" : "fc85ba10-404a-4121-b953-bfe0224888df",
                    "bindingField" : "momComponentCategory_MomComponentCategory_MomComponentTypeName",
                    "bindingPath" : "momComponentCategory.momComponentCategory_MomComponentTypeName",
                    "name" : "零件类型名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "momComponentCategory",
                  "displayName" : "零件类别",
                  "name" : "DgYjyPartCategory9886"
                },
                "id" : "ef01cd56-7d6c-43c5-89f8-10c025880056",
                "path" : "MomComponentCategory",
                "code" : "MomComponentCategory",
                "label" : "momComponentCategory",
                "originalId" : "ef01cd56-7d6c-43c5-89f8-10c025880056",
                "bindingField" : "momComponentCategory",
                "bindingPath" : "momComponentCategory",
                "name" : "零件类别"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "345b5d99-820e-40ea-b7f3-1f8b14928938",
                    "path" : "MomPartCategory.MomPartCategory",
                    "code" : "MomPartCategory",
                    "label" : "momPartCategory",
                    "originalId" : "345b5d99-820e-40ea-b7f3-1f8b14928938",
                    "bindingField" : "momPartCategory",
                    "bindingPath" : "momPartCategory.momPartCategory",
                    "name" : "部件类别"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "75d60037-fec9-447c-89c2-16f8d71f988c",
                    "path" : "MomPartCategory.MomPartCategory_ID",
                    "code" : "ID",
                    "label" : "momPartCategory_ID",
                    "originalId" : "75d60037-fec9-447c-89c2-16f8d71f988c",
                    "bindingField" : "momPartCategory_MomPartCategory_ID",
                    "bindingPath" : "momPartCategory.momPartCategory_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "05a6fca7-36b6-41a8-a1a3-01a8773dd1c2",
                    "path" : "MomPartCategory.MomPartCategory_MomPartType",
                    "code" : "MomPartType",
                    "label" : "momPartCategory_MomPartType",
                    "originalId" : "05a6fca7-36b6-41a8-a1a3-01a8773dd1c2",
                    "bindingField" : "momPartCategory_MomPartCategory_MomPartType",
                    "bindingPath" : "momPartCategory.momPartCategory_MomPartType",
                    "name" : "部件类型"
                  } ],
                  "entities" : [ ],
                  "primary" : "momPartCategory",
                  "displayName" : "部件类型",
                  "name" : "DgFgmPartType345b"
                },
                "id" : "cc250946-07dd-4a02-a000-5d3d18c8d746",
                "path" : "MomPartCategory",
                "code" : "MomPartCategory",
                "label" : "momPartCategory",
                "originalId" : "cc250946-07dd-4a02-a000-5d3d18c8d746",
                "bindingField" : "momPartCategory",
                "bindingPath" : "momPartCategory",
                "name" : "部件类别"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "defaultValue" : "",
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
                    "name" : "热处理",
                    "value" : "0"
                  }, {
                    "name" : "油漆",
                    "value" : "1"
                  }, {
                    "name" : "水压",
                    "value" : "2"
                  }, {
                    "name" : "气割",
                    "value" : "3"
                  }, {
                    "name" : "加工坡口",
                    "value" : "4"
                  }, {
                    "name" : "发运",
                    "value" : "5"
                  }, {
                    "name" : "包装",
                    "value" : "6"
                  } ],
                  "name" : "Enum"
                },
                "id" : "a5b13326-5b45-4530-8d88-64476dbca31c",
                "path" : "MomProcessType",
                "code" : "MomProcessType",
                "label" : "momProcessType",
                "originalId" : "a5b13326-5b45-4530-8d88-64476dbca31c",
                "bindingField" : "momProcessType",
                "bindingPath" : "momProcessType",
                "name" : "工序类型"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "defaultValue" : "",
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
                    "name" : "机焊后管圈",
                    "value" : "0"
                  }, {
                    "name" : "弯管后管圈",
                    "value" : "1"
                  }, {
                    "name" : "装配管屏",
                    "value" : "2"
                  }, {
                    "name" : "热处理管屏",
                    "value" : "3"
                  }, {
                    "name" : "水压管屏",
                    "value" : "4"
                  }, {
                    "name" : "油包管屏",
                    "value" : "5"
                  }, {
                    "name" : "备料管段",
                    "value" : "6"
                  }, {
                    "name" : "共用段管圈",
                    "value" : "7"
                  }, {
                    "name" : "共用弯管",
                    "value" : "8"
                  }, {
                    "name" : "包装后管屏",
                    "value" : "9"
                  } ],
                  "name" : "Enum"
                },
                "id" : "48f896ed-5473-425f-a6cd-53b1c0dd84eb",
                "path" : "MomZZPForm",
                "code" : "MomZZPForm",
                "label" : "momZZPForm",
                "originalId" : "48f896ed-5473-425f-a6cd-53b1c0dd84eb",
                "bindingField" : "momZZPForm",
                "bindingPath" : "momZZPForm",
                "name" : "在制品形式"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "c5509732-1bc5-429c-a51b-c3ddc6edf5e3",
                    "path" : "MomStandardProcessId.MomStandardProcessId",
                    "code" : "MomStandardProcessId",
                    "label" : "momStandardProcessId",
                    "originalId" : "c5509732-1bc5-429c-a51b-c3ddc6edf5e3",
                    "bindingField" : "momStandardProcessId",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId",
                    "name" : "标准工序Id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "978766f1-9d55-4b76-8bed-e5ed8d7ca50b",
                    "path" : "MomStandardProcessId.MomStandardProcessId_ID",
                    "code" : "ID",
                    "label" : "momStandardProcessId_ID",
                    "originalId" : "978766f1-9d55-4b76-8bed-e5ed8d7ca50b",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_ID",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 255,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "备料标准工序",
                        "value" : "0"
                      }, {
                        "name" : "工艺标准工序",
                        "value" : "1"
                      }, {
                        "name" : "返修标准工序",
                        "value" : "2"
                      } ],
                      "name" : "Enum"
                    },
                    "id" : "f83ed281-9c29-4a4c-9c11-d806703e67c2",
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessType",
                    "code" : "MomProcessType",
                    "label" : "momStandardProcessId_MomProcessType",
                    "originalId" : "f83ed281-9c29-4a4c-9c11-d806703e67c2",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessType",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessType",
                    "name" : "工序类型"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "d4a1053c-68cb-410a-a0d2-3afd5036be4c",
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessCode",
                    "code" : "MomProcessCode",
                    "label" : "momStandardProcessId_MomProcessCode",
                    "originalId" : "d4a1053c-68cb-410a-a0d2-3afd5036be4c",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessCode",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessCode",
                    "name" : "工序编码"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "1d8f36fd-7ab1-451e-b168-876f5f777db0",
                    "path" : "MomStandardProcessId.MomStandardProcessId_MomProcessName",
                    "code" : "MomProcessName",
                    "label" : "momStandardProcessId_MomProcessName",
                    "originalId" : "1d8f36fd-7ab1-451e-b168-876f5f777db0",
                    "bindingField" : "momStandardProcessId_MomStandardProcessId_MomProcessName",
                    "bindingPath" : "momStandardProcessId.momStandardProcessId_MomProcessName",
                    "name" : "工序名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "momStandardProcessId",
                  "displayName" : "标准工序维护",
                  "name" : "DgYjyStandardProcessC550"
                },
                "id" : "2e7c3bc1-5ddd-4717-97d3-1985613fb726",
                "path" : "MomStandardProcessId",
                "code" : "MomStandardProcessId",
                "label" : "momStandardProcessId",
                "originalId" : "2e7c3bc1-5ddd-4717-97d3-1985613fb726",
                "bindingField" : "momStandardProcessId",
                "bindingPath" : "momStandardProcessId",
                "name" : "标准工序Id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "7e59763e-1309-487d-bf86-4581a5704f29",
                    "path" : "MomFactoryId.MomFactoryId",
                    "code" : "MomFactoryId",
                    "label" : "momFactoryId",
                    "originalId" : "7e59763e-1309-487d-bf86-4581a5704f29",
                    "bindingField" : "momFactoryId",
                    "bindingPath" : "momFactoryId.momFactoryId",
                    "name" : "工厂Id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "e95edae4-5d22-4d36-92b7-344a166db9ed",
                    "path" : "MomFactoryId.MomFactoryId_ID",
                    "code" : "ID",
                    "label" : "momFactoryId_ID",
                    "originalId" : "e95edae4-5d22-4d36-92b7-344a166db9ed",
                    "bindingField" : "momFactoryId_MomFactoryId_ID",
                    "bindingPath" : "momFactoryId.momFactoryId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "54093026-c471-493d-a69b-e377c1e852d1",
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryCode",
                    "code" : "MomFactoryCode",
                    "label" : "momFactoryId_MomFactoryCode",
                    "originalId" : "54093026-c471-493d-a69b-e377c1e852d1",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryCode",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryCode",
                    "name" : "工厂编码"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "99d1f3db-ed3b-4a05-92b7-b84c63ccafbe",
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryName",
                    "code" : "MomFactoryName",
                    "label" : "momFactoryId_MomFactoryName",
                    "originalId" : "99d1f3db-ed3b-4a05-92b7-b84c63ccafbe",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryName",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryName",
                    "name" : "工厂名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "e719f8f9-68e8-47a5-aabf-13de26590558",
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryShortName",
                    "code" : "MomFactoryShortName",
                    "label" : "momFactoryId_MomFactoryShortName",
                    "originalId" : "e719f8f9-68e8-47a5-aabf-13de26590558",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryShortName",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryShortName",
                    "name" : "工厂短名"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "91a428ce-c9a6-4ad0-9854-457b0e548b9b",
                    "path" : "MomFactoryId.MomFactoryId_MomFactoryType",
                    "code" : "MomFactoryType",
                    "label" : "momFactoryId_MomFactoryType",
                    "originalId" : "91a428ce-c9a6-4ad0-9854-457b0e548b9b",
                    "bindingField" : "momFactoryId_MomFactoryId_MomFactoryType",
                    "bindingPath" : "momFactoryId.momFactoryId_MomFactoryType",
                    "name" : "工厂类型"
                  } ],
                  "entities" : [ ],
                  "primary" : "momFactoryId",
                  "displayName" : "工厂管理",
                  "name" : "GCJMSYMGCGL7e59"
                },
                "id" : "d65e9f28-6c83-4395-96c3-31b8244faaa7",
                "path" : "MomFactoryId",
                "code" : "MomFactoryId",
                "label" : "momFactoryId",
                "originalId" : "d65e9f28-6c83-4395-96c3-31b8244faaa7",
                "bindingField" : "momFactoryId",
                "bindingPath" : "momFactoryId",
                "name" : "工厂Id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "72777a3b-0012-4b55-bfde-79b7a1520ef1",
                    "path" : "MomQualityInspectionFormId.MomQualityInspectionFormId",
                    "code" : "MomQualityInspectionFormId",
                    "label" : "momQualityInspectionFormId",
                    "originalId" : "72777a3b-0012-4b55-bfde-79b7a1520ef1",
                    "bindingField" : "momQualityInspectionFormId",
                    "bindingPath" : "momQualityInspectionFormId.momQualityInspectionFormId",
                    "name" : "质检表单模板Id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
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
                    "id" : "1f0a3748-a2b5-4ef9-aca8-b392a4e2e82e",
                    "path" : "MomQualityInspectionFormId.MomQualityInspectionForm_ID",
                    "code" : "ID",
                    "label" : "momQualityInspectionForm_ID",
                    "originalId" : "1f0a3748-a2b5-4ef9-aca8-b392a4e2e82e",
                    "bindingField" : "momQualityInspectionFormId_MomQualityInspectionForm_ID",
                    "bindingPath" : "momQualityInspectionFormId.momQualityInspectionForm_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "9ef41613-97f0-4e2a-8e8e-63d186f6245e",
                    "path" : "MomQualityInspectionFormId.MomQualityInspectionForm_name",
                    "code" : "name",
                    "label" : "momQualityInspectionForm_name",
                    "originalId" : "9ef41613-97f0-4e2a-8e8e-63d186f6245e",
                    "bindingField" : "momQualityInspectionFormId_MomQualityInspectionForm_name",
                    "bindingPath" : "momQualityInspectionFormId.momQualityInspectionForm_name",
                    "name" : "模板名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "momQualityInspectionFormId",
                  "displayName" : "质检表单模板",
                  "name" : "QcFormTemplate7277"
                },
                "id" : "4a1764a4-d1f1-4636-aa1b-34e0307dffca",
                "path" : "MomQualityInspectionFormId",
                "code" : "MomQualityInspectionFormId",
                "label" : "momQualityInspectionFormId",
                "originalId" : "4a1764a4-d1f1-4636-aa1b-34e0307dffca",
                "bindingField" : "momQualityInspectionFormId",
                "bindingPath" : "momQualityInspectionFormId",
                "name" : "质检表单模板Id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "d1db7b55-cbd0-415b-b9b5-2dd85c02e3d8",
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人"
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
                    "id" : "d1db7b55-1961-459e-8e08-c613ea144d1c",
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "d1db7b55-db7d-4441-a911-2d11ca7e8a44",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人"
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
                    "id" : "d1db7b55-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfoD1Db",
                  "displayName" : "更新信息"
                },
                "id" : "d1db7b55-c9af-450c-b41a-7b815e1e9fb4",
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "d1db7b55-c9af-450c-b41a-7b815e1e9fb4",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "defaultValue" : "",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "id" : "5c48d403-1817-46fe-9577-308f0c1069e2",
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "5c48d403-1817-46fe-9577-308f0c1069e2",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "defaultValue" : "",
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
                    "name" : "启用",
                    "value" : "0"
                  }, {
                    "name" : "停用",
                    "value" : "1"
                  } ],
                  "name" : "Enum"
                },
                "id" : "d090ac53-79a9-47d4-8f34-9dc92d4cdb64",
                "path" : "MomEnable",
                "code" : "MomEnable",
                "label" : "momEnable",
                "originalId" : "d090ac53-79a9-47d4-8f34-9dc92d4cdb64",
                "bindingField" : "momEnable",
                "bindingPath" : "momEnable",
                "name" : "启用状态"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "displayName" : "在制品配置表",
              "name" : "DGMOMGLSYMZZPPZ"
            },
            "id" : "9303ca3a-aae8-4aaa-87bf-0ba9c8a0dea6",
            "code" : "DGMOMGLSYMZZPPZ",
            "label" : "dgmomglsymzzppzs",
            "name" : "在制品配置表"
          } ],
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/ZZPConfigcard_frm",
          "name" : "在制品工序配置维护_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "ZZPConfigcard_state_machine",
          "name" : "在制品工序配置维护_frm",
          "uri" : "80258946-8aa7-4e72-af64-6e8886933e00",
          "code" : "ZZPConfigcard_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "在制品配置表",
          "fields" : [ ],
          "stateMachine" : "ZZPConfigcard_state_machine",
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
            "id" : "28e28be9-ff63-447a-a4ce-5d8880c9a66e",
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
          }, {
            "id" : "fb3d2348-0ea4-45c0-8d84-1aec3f2e1b13",
            "code" : "rootviewmodelSaveAndClose1",
            "name" : "保存并关闭1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "SaveAndClose",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "在制品配置表",
          "fields" : [ {
            "type" : "Form",
            "id" : "fc85ba10-404a-4121-b953-bfe0224888df",
            "fieldName" : "momComponentCategory_MomComponentCategory_MomComponentTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momComponentCategory_MomComponentCategory_MomComponentTypeName",
                  "displayName" : "零件类别",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momComponentTypeName",
                "displayType" : "List",
                "mapFields" : "{'id':'momComponentCategory.momComponentCategory','momComponentTypeName':'momComponentCategory.momComponentCategory_MomComponentTypeName'}",
                "helpId" : "59693b4b-c1cd-4c78-8294-9ab179eb9887"
              },
              "name" : "零件类别",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "05a6fca7-36b6-41a8-a1a3-01a8773dd1c2",
            "fieldName" : "momPartCategory_MomPartCategory_MomPartType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momPartCategory_MomPartCategory_MomPartType",
                  "displayName" : "部件类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momPartType",
                "displayType" : "List",
                "mapFields" : "{'id':'momPartCategory.momPartCategory','momPartType':'momPartCategory.momPartCategory_MomPartType'}",
                "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3"
              },
              "name" : "部件类型",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "a5b13326-5b45-4530-8d88-64476dbca31c",
            "fieldName" : "momProcessType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "48f896ed-5473-425f-a6cd-53b1c0dd84eb",
            "fieldName" : "momZZPForm",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "d4a1053c-68cb-410a-a0d2-3afd5036be4c",
            "fieldName" : "momStandardProcessId_MomStandardProcessId_MomProcessCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momStandardProcessId_MomStandardProcessId_MomProcessCode",
                  "displayName" : "标准工序Code",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momProcessCode",
                "displayType" : "List",
                "mapFields" : "{'id':'momStandardProcessId.momStandardProcessId','momProcessCode':'momStandardProcessId.momStandardProcessId_MomProcessCode','momProcessName':'momStandardProcessId.momStandardProcessId_MomProcessName'}",
                "helpId" : "6662e0ac-a1af-4bdd-99dc-09e3fda30d0f"
              },
              "name" : "工序编码",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "1d8f36fd-7ab1-451e-b168-876f5f777db0",
            "fieldName" : "momStandardProcessId_MomStandardProcessId_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "99d1f3db-ed3b-4a05-92b7-b84c63ccafbe",
            "fieldName" : "momFactoryId_MomFactoryId_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momFactoryId_MomFactoryId_MomFactoryName",
                  "displayName" : "工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momFactoryId.momFactoryId','momFactoryName':'momFactoryId.momFactoryId_MomFactoryName'}",
                "helpId" : "c7ab86fb-5953-4c35-8784-81648d7ed9a9"
              },
              "name" : "工厂名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "9ef41613-97f0-4e2a-8e8e-63d186f6245e",
            "fieldName" : "momQualityInspectionFormId_MomQualityInspectionForm_name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momQualityInspectionFormId_MomQualityInspectionForm_name",
                  "displayName" : "质检表单模板",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momQualityInspectionFormId.momQualityInspectionFormId','name':'momQualityInspectionFormId.momQualityInspectionForm_name'}",
                "helpId" : "ed6dcf91-9fe7-45bb-94a4-5ad0203d48fa"
              },
              "name" : "模板名称",
              "require" : true,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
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
                "class" : "f-page-layout",
                "style" : ""
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block",
                  "style" : "width:100%"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'在制品工序配置维护'}}</h4>"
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
                    "click" : "rootviewmodelSaveAndClose1",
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
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline",
                "style" : null
              },
              "size" : null,
              "contents" : [ {
                "id" : "momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "零件类别",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momComponentCategory_MomComponentCategory_MomComponentTypeName",
                  "field" : "fc85ba10-404a-4121-b953-bfe0224888df",
                  "fullPath" : "MomComponentCategory.MomComponentCategory_MomComponentTypeName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momComponentCategory_MomComponentCategory_MomComponentTypeName",
                  "displayName" : "零件类别",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momComponentTypeName",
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
                "mapFields" : "{'id':'momComponentCategory.momComponentCategory','momComponentTypeName':'momComponentCategory.momComponentCategory_MomComponentTypeName'}",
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
                "path" : "momComponentCategory.momComponentCategory_MomComponentTypeName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "59693b4b-c1cd-4c78-8294-9ab179eb9887"
              }, {
                "id" : "momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "部件类型",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartCategory_MomPartCategory_MomPartType",
                  "field" : "05a6fca7-36b6-41a8-a1a3-01a8773dd1c2",
                  "fullPath" : "MomPartCategory.MomPartCategory_MomPartType"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momPartCategory_MomPartCategory_MomPartType",
                  "displayName" : "部件类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momPartType",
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
                "mapFields" : "{'id':'momPartCategory.momPartCategory','momPartType':'momPartCategory.momPartCategory_MomPartType'}",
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
                "path" : "momPartCategory.momPartCategory_MomPartType",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3"
              }, {
                "id" : "momProcessType_a5b13326_fyuv",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "工序类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessType",
                  "field" : "a5b13326-5b45-4530-8d88-64476dbca31c",
                  "fullPath" : "MomProcessType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "热处理",
                  "value" : "0"
                }, {
                  "name" : "油漆",
                  "value" : "1"
                }, {
                  "name" : "水压",
                  "value" : "2"
                }, {
                  "name" : "气割",
                  "value" : "3"
                }, {
                  "name" : "加工坡口",
                  "value" : "4"
                }, {
                  "name" : "发运",
                  "value" : "5"
                }, {
                  "name" : "包装",
                  "value" : "6"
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
                "path" : "momProcessType",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change"
              }, {
                "id" : "momZZPForm_48f896ed_9xmq",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "在制品形式",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momZZPForm",
                  "field" : "48f896ed-5473-425f-a6cd-53b1c0dd84eb",
                  "fullPath" : "MomZZPForm"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "机焊后管圈",
                  "value" : "0"
                }, {
                  "name" : "弯管后管圈",
                  "value" : "1"
                }, {
                  "name" : "装配管屏",
                  "value" : "2"
                }, {
                  "name" : "热处理管屏",
                  "value" : "3"
                }, {
                  "name" : "水压管屏",
                  "value" : "4"
                }, {
                  "name" : "油包管屏",
                  "value" : "5"
                }, {
                  "name" : "备料管段",
                  "value" : "6"
                }, {
                  "name" : "共用段管圈",
                  "value" : "7"
                }, {
                  "name" : "共用弯管",
                  "value" : "8"
                }, {
                  "name" : "包装后管屏",
                  "value" : "9"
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
                "path" : "momZZPForm",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change"
              }, {
                "id" : "momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工序编码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momStandardProcessId_MomStandardProcessId_MomProcessCode",
                  "field" : "d4a1053c-68cb-410a-a0d2-3afd5036be4c",
                  "fullPath" : "MomStandardProcessId.MomStandardProcessId_MomProcessCode"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momStandardProcessId_MomStandardProcessId_MomProcessCode",
                  "displayName" : "标准工序Code",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momProcessCode",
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
                "mapFields" : "{'id':'momStandardProcessId.momStandardProcessId','momProcessCode':'momStandardProcessId.momStandardProcessId_MomProcessCode','momProcessName':'momStandardProcessId.momStandardProcessId_MomProcessName'}",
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
                "path" : "momStandardProcessId.momStandardProcessId_MomProcessCode",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "6662e0ac-a1af-4bdd-99dc-09e3fda30d0f"
              }, {
                "id" : "momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momStandardProcessId_MomStandardProcessId_MomProcessName",
                  "field" : "1d8f36fd-7ab1-451e-b168-876f5f777db0",
                  "fullPath" : "MomStandardProcessId.MomStandardProcessId_MomProcessName"
                },
                "readonly" : true,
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
                "path" : "momStandardProcessId.momStandardProcessId_MomProcessName",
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
                "id" : "momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工厂名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFactoryId_MomFactoryId_MomFactoryName",
                  "field" : "99d1f3db-ed3b-4a05-92b7-b84c63ccafbe",
                  "fullPath" : "MomFactoryId.MomFactoryId_MomFactoryName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momFactoryId_MomFactoryId_MomFactoryName",
                  "displayName" : "工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momFactoryName",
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
                "mapFields" : "{'id':'momFactoryId.momFactoryId','momFactoryName':'momFactoryId.momFactoryId_MomFactoryName'}",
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
                "path" : "momFactoryId.momFactoryId_MomFactoryName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "c7ab86fb-5953-4c35-8784-81648d7ed9a9"
              }, {
                "id" : "momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "模板名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momQualityInspectionFormId_MomQualityInspectionForm_name",
                  "field" : "9ef41613-97f0-4e2a-8e8e-63d186f6245e",
                  "fullPath" : "MomQualityInspectionFormId.MomQualityInspectionForm_name"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMZZPPZ.momQualityInspectionFormId_MomQualityInspectionForm_name",
                  "displayName" : "质检表单模板",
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
                "mapFields" : "{'id':'momQualityInspectionFormId.momQualityInspectionFormId','name':'momQualityInspectionFormId.momQualityInspectionForm_name'}",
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
                "path" : "momQualityInspectionFormId.momQualityInspectionForm_name",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "ed6dcf91-9fe7-45bb-94a4-5ad0203d48fa"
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
            "host" : "28e28be9-ff63-447a-a4ce-5d8880c9a66e",
            "handler" : "Close"
          }, {
            "host" : "fb3d2348-0ea4-45c0-8d84-1aec3f2e1b13",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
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
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "f75b9d46-1b8d-4a5d-95de-574a61faf6f9",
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
                "id" : "fb3d2348-0ea4-45c0-8d84-1aec3f2e1b13",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
                  "defaultValue" : null
                } ],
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
                "id" : "28e28be9-ff63-447a-a4ce-5d8880c9a66e",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}