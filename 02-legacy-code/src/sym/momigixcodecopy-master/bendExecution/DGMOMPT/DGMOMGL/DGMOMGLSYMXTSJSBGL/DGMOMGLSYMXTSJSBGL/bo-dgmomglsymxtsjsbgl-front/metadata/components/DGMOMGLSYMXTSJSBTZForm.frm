{
  "Header" : {
    "Code" : "DGMOMGLSYMXTSJSBTZForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
    "CertId" : null,
    "Name" : "设备台账",
    "FileName" : "DGMOMGLSYMXTSJSBTZForm.frm",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "85503fc3-5cf8-412c-8068-f6e58a829cbe",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c34deb1a-12dd-471a-8ace-96534b786f35",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
      "Code" : "DGMOMGLSYMXTSJSBTZForm.frm",
      "Name" : "DGMOMGLSYMXTSJSBTZForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "85503fc3-5cf8-412c-8068-f6e58a829cbe",
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMXTSJSBTZForm",
        "code" : "DGMOMGLSYMXTSJSBTZForm",
        "name" : "设备台账",
        "caption" : "设备台账",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-06-13T08:14:47.845Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "sourceType" : "vo",
          "entities" : [ {
            "code" : "DGMOMGLSYMXTSJSBTZ",
            "label" : "dgmomglsymxtsjsbtzs",
            "name" : "设备台账",
            "id" : "a99a69c1-a226-4309-a6c3-7db71e26dfba",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "name" : "设备产能详情",
                "id" : "2e3fdd21-7e88-47a4-8b42-a2c1eb44e6d2",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "3ca32234-d32e-4022-bac3-992b85d3bbfc",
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
                    "originalId" : "3ca32234-d32e-4022-bac3-992b85d3bbfc"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "上级对象主键",
                    "id" : "9d1ace14-f8a1-4f63-aab8-f138af406835",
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
                    "originalId" : "9d1ace14-f8a1-4f63-aab8-f138af406835"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "设备编号",
                    "id" : "8f213878-cd55-4145-b34e-0894b7dcd147",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MominfoCode",
                    "bindingField" : "mominfoCode",
                    "bindingPath" : "mominfoCode",
                    "code" : "MominfoCode",
                    "label" : "mominfoCode",
                    "originalId" : "8f213878-cd55-4145-b34e-0894b7dcd147"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "设备名字",
                    "id" : "a8a13592-db53-4ea8-8c1b-97226835b129",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInfoName",
                    "bindingField" : "momInfoName",
                    "bindingPath" : "momInfoName",
                    "code" : "MomInfoName",
                    "label" : "momInfoName",
                    "originalId" : "a8a13592-db53-4ea8-8c1b-97226835b129"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "材质1",
                    "id" : "f4dd2f36-4278-4fcc-a5b3-02c030830850",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInfoMaterial1",
                    "bindingField" : "momInfoMaterial1",
                    "bindingPath" : "momInfoMaterial1",
                    "code" : "MomInfoMaterial1",
                    "label" : "momInfoMaterial1",
                    "originalId" : "f4dd2f36-4278-4fcc-a5b3-02c030830850"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "材质2",
                    "id" : "eb970329-cd10-450e-887b-bb36e7798fe4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInfoMaterial12",
                    "bindingField" : "momInfoMaterial12",
                    "bindingPath" : "momInfoMaterial12",
                    "code" : "MomInfoMaterial12",
                    "label" : "momInfoMaterial12",
                    "originalId" : "eb970329-cd10-450e-887b-bb36e7798fe4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "壁厚1",
                    "id" : "9c4f7e37-946e-46d8-abae-ebd9f0c84367",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness1",
                    "bindingField" : "momWalkThickness1",
                    "bindingPath" : "momWalkThickness1",
                    "code" : "MomWalkThickness1",
                    "label" : "momWalkThickness1",
                    "originalId" : "9c4f7e37-946e-46d8-abae-ebd9f0c84367"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "壁厚2",
                    "id" : "f773756e-31d4-4f19-83d3-900ca5ba066b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness2",
                    "bindingField" : "momWalkThickness2",
                    "bindingPath" : "momWalkThickness2",
                    "code" : "MomWalkThickness2",
                    "label" : "momWalkThickness2",
                    "originalId" : "f773756e-31d4-4f19-83d3-900ca5ba066b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "直径1",
                    "id" : "791859f4-1339-4bf6-acdf-009102a06716",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter1",
                    "bindingField" : "momDiameter1",
                    "bindingPath" : "momDiameter1",
                    "code" : "MomDiameter1",
                    "label" : "momDiameter1",
                    "originalId" : "791859f4-1339-4bf6-acdf-009102a06716"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "直径2",
                    "id" : "41faee89-4d9e-411e-890c-c13f0d1ec798",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter2",
                    "bindingField" : "momDiameter2",
                    "bindingPath" : "momDiameter2",
                    "code" : "MomDiameter2",
                    "label" : "momDiameter2",
                    "originalId" : "41faee89-4d9e-411e-890c-c13f0d1ec798"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "弯曲半径",
                    "id" : "171794d4-6035-4fdb-a820-cd88fa5ce7e7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBendingRa",
                    "bindingField" : "momBendingRa",
                    "bindingPath" : "momBendingRa",
                    "code" : "MomBendingRa",
                    "label" : "momBendingRa",
                    "originalId" : "171794d4-6035-4fdb-a820-cd88fa5ce7e7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "弯曲角度",
                    "id" : "12ce8aa7-6ec1-437b-adee-397cdd4b1267",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBendingAn",
                    "bindingField" : "momBendingAn",
                    "bindingPath" : "momBendingAn",
                    "code" : "MomBendingAn",
                    "label" : "momBendingAn",
                    "originalId" : "12ce8aa7-6ec1-437b-adee-397cdd4b1267"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "统计维度",
                    "id" : "854c9ed8-129a-463b-a605-c8578d2f0fdd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStatisticalDi",
                    "bindingField" : "momStatisticalDi",
                    "bindingPath" : "momStatisticalDi",
                    "code" : "MomStatisticalDi",
                    "label" : "momStatisticalDi",
                    "originalId" : "854c9ed8-129a-463b-a605-c8578d2f0fdd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "生产节拍",
                    "id" : "432dea97-2a3c-41f7-91d4-948126e065e3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTactTime",
                    "bindingField" : "momTactTime",
                    "bindingPath" : "momTactTime",
                    "code" : "MomTactTime",
                    "label" : "momTactTime",
                    "originalId" : "432dea97-2a3c-41f7-91d4-948126e065e3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备注",
                    "id" : "e57a9ce0-9cbc-4824-ad49-f1e0d578c9fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomRemarks",
                    "bindingField" : "momRemarks",
                    "bindingPath" : "momRemarks",
                    "code" : "MomRemarks",
                    "label" : "momRemarks",
                    "originalId" : "e57a9ce0-9cbc-4824-ad49-f1e0d578c9fc"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段1",
                    "id" : "0a7e3a75-6b4d-4ad4-9e20-6d6e919a832a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "code" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "0a7e3a75-6b4d-4ad4-9e20-6d6e919a832a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段2",
                    "id" : "b3ae1664-cf68-4f8d-b8b2-ba9be1569d62",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "code" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "b3ae1664-cf68-4f8d-b8b2-ba9be1569d62"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段3",
                    "id" : "e49a5554-d7c6-4a18-9b48-b116125dce43",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "code" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "e49a5554-d7c6-4a18-9b48-b116125dce43"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段4",
                    "id" : "e86f846f-430b-4b81-8479-6822407698fb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "code" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "e86f846f-430b-4b81-8479-6822407698fb"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段5",
                    "id" : "de6aef5c-b7d6-48c8-bc50-d28c4e21114f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "code" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "de6aef5c-b7d6-48c8-bc50-d28c4e21114f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段6",
                    "id" : "e02ddf8a-b783-4284-a5d8-fb07f6bae62b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "code" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "e02ddf8a-b783-4284-a5d8-fb07f6bae62b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段7",
                    "id" : "2068ead3-49e4-433f-a052-4d9a12094ab7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "code" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "2068ead3-49e4-433f-a052-4d9a12094ab7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段8",
                    "id" : "b60b632a-3add-4efb-9167-0c4e1884e3a3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "code" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "b60b632a-3add-4efb-9167-0c4e1884e3a3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段9",
                    "id" : "8de5b464-fbbd-4dda-bc6c-f405b10d0cee",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "code" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "8de5b464-fbbd-4dda-bc6c-f405b10d0cee"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段10",
                    "id" : "16fa6e8c-4152-40f9-b73f-a33f53c23dde",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "code" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "16fa6e8c-4152-40f9-b73f-a33f53c23dde"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据新增和更新的人和时间",
                    "id" : "7adfb953-07ad-4bf4-8eb1-9f46cd77b111",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "7adfb953-07ad-4bf4-8eb1-9f46cd77b111"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "是否弃用(0:否，1: 是)",
                    "id" : "50edb574-5fcd-49a8-8835-63702f145353",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlsAbandon",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "code" : "MomlsAbandon",
                    "label" : "momlsAbandon",
                    "originalId" : "50edb574-5fcd-49a8-8835-63702f145353"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "417d72f7-faec-4084-9363-319cc36a025b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "417d72f7-faec-4084-9363-319cc36a025b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "工序",
                    "id" : "529fb8cb-45c1-4fdc-8d95-b9a0a9c333ce",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkOrder",
                    "bindingField" : "momWorkOrder",
                    "bindingPath" : "momWorkOrder",
                    "code" : "MomWorkOrder",
                    "label" : "momWorkOrder",
                    "originalId" : "529fb8cb-45c1-4fdc-8d95-b9a0a9c333ce"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "壁厚上下限1上限",
                    "id" : "fcfc7a2e-c4d3-4405-980d-1e858a76922b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness1UP",
                    "bindingPath" : "momWalkThickness1UP",
                    "bindingField" : "momWalkThickness1UP",
                    "originalId" : "fcfc7a2e-c4d3-4405-980d-1e858a76922b",
                    "label" : "momWalkThickness1UP",
                    "code" : "MomWalkThickness1UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "壁厚上下限2上限",
                    "id" : "71c883b8-55b4-4ece-9ab5-47dc696205eb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness2UP",
                    "bindingPath" : "momWalkThickness2UP",
                    "bindingField" : "momWalkThickness2UP",
                    "originalId" : "71c883b8-55b4-4ece-9ab5-47dc696205eb",
                    "label" : "momWalkThickness2UP",
                    "code" : "MomWalkThickness2UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "直径上下限1上限",
                    "id" : "4290aea5-0550-46e6-b768-e85e48c2c646",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter1UP",
                    "bindingPath" : "momDiameter1UP",
                    "bindingField" : "momDiameter1UP",
                    "originalId" : "4290aea5-0550-46e6-b768-e85e48c2c646",
                    "label" : "momDiameter1UP",
                    "code" : "MomDiameter1UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "直径上下限2上限",
                    "id" : "6329f6fb-f8bb-434d-b4d2-300961ef339f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter2UP",
                    "bindingPath" : "momDiameter2UP",
                    "bindingField" : "momDiameter2UP",
                    "originalId" : "6329f6fb-f8bb-434d-b4d2-300961ef339f",
                    "label" : "momDiameter2UP",
                    "code" : "MomDiameter2UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "节拍上下限上限",
                    "id" : "5bc3ca9c-3688-4a1a-8439-28c19c58c8ac",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTactTimeUP",
                    "bindingPath" : "momTactTimeUP",
                    "bindingField" : "momTactTimeUP",
                    "originalId" : "5bc3ca9c-3688-4a1a-8439-28c19c58c8ac",
                    "label" : "momTactTimeUP",
                    "code" : "MomTactTimeUP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "60225203-ba01-4151-ab52-c421eea0495a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMaximumlen1",
                    "label" : "momMaximumlen1",
                    "originalId" : "60225203-ba01-4151-ab52-c421eea0495a",
                    "bindingField" : "momMaximumlen1",
                    "bindingPath" : "momMaximumlen1",
                    "name" : "长度上限1",
                    "path" : "MomMaximumlen1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "1fd8eef4-ebda-4e72-88d3-897badafe3a3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMaximumlen2",
                    "label" : "momMaximumlen2",
                    "originalId" : "1fd8eef4-ebda-4e72-88d3-897badafe3a3",
                    "bindingField" : "momMaximumlen2",
                    "bindingPath" : "momMaximumlen2",
                    "name" : "长度上限2",
                    "path" : "MomMaximumlen2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "331f4008-edde-4dcd-b60e-2a4f120c678b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMinimumlen1",
                    "label" : "momMinimumlen1",
                    "originalId" : "331f4008-edde-4dcd-b60e-2a4f120c678b",
                    "bindingField" : "momMinimumlen1",
                    "bindingPath" : "momMinimumlen1",
                    "name" : "长度下限1",
                    "path" : "MomMinimumlen1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "8121a0ae-2322-4cd5-bd06-503de95a6994",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMinimumlen2",
                    "label" : "momMinimumlen2",
                    "originalId" : "8121a0ae-2322-4cd5-bd06-503de95a6994",
                    "bindingField" : "momMinimumlen2",
                    "bindingPath" : "momMinimumlen2",
                    "name" : "长度下限2",
                    "path" : "MomMinimumlen2"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "sbcnxq",
                  "displayName" : "设备产能详情"
                },
                "code" : "sbcnxq",
                "label" : "sbcnxqs"
              } ],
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
                "code" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键",
                "id" : "e9718472-3560-4962-814d-f38b316861f4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "e9718472-3560-4962-814d-f38b316861f4"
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
                "code" : "Version",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本",
                "id" : "90f612fe-b689-4ee5-b2ba-c3b6ff59dd95",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "90f612fe-b689-4ee5-b2ba-c3b6ff59dd95"
              }, {
                "$type" : "ComplexField",
                "code" : "BillStatus",
                "label" : "billStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "name" : "状态",
                "id" : "16d0cb38-3b05-4069-bc2c-07574ac5e878",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState16d0",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "BillState",
                    "label" : "billState",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "name" : "状态",
                    "id" : "16d0cb38-0101-468f-ae3f-40c76c0f06b0",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "制单",
                        "value" : "Billing"
                      }, {
                        "name" : "提交审批",
                        "value" : "SubmitApproval"
                      }, {
                        "name" : "审批通过",
                        "value" : "Approved"
                      }, {
                        "name" : "审批不通过",
                        "value" : "ApprovalNotPassed"
                      } ]
                    },
                    "path" : "BillStatus.BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "originalId" : "16d0cb38-3b05-4069-bc2c-07574ac5e878"
              }, {
                "$type" : "ComplexField",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "name" : "流程实例",
                "id" : "35cb69d8-cbc4-478d-8a46-67a872b8bc1e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance35cb",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "ProcessInstance",
                    "label" : "processInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "name" : "流程实例",
                    "id" : "35cb69d8-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "originalId" : "35cb69d8-cbc4-478d-8a46-67a872b8bc1e"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomEquipmentNumber",
                "label" : "momEquipmentNumber",
                "bindingField" : "momEquipmentNumber",
                "bindingPath" : "momEquipmentNumber",
                "name" : "设备编号",
                "id" : "e9dd8816-b054-4c57-a2ed-a5646bdc8197",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentNumber",
                "originalId" : "e9dd8816-b054-4c57-a2ed-a5646bdc8197"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomEquipmentName",
                "label" : "momEquipmentName",
                "bindingField" : "momEquipmentName",
                "bindingPath" : "momEquipmentName",
                "name" : "设备名称",
                "id" : "eced41e6-bdc9-44e7-a44d-0dd6951cf2ff",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentName",
                "originalId" : "eced41e6-bdc9-44e7-a44d-0dd6951cf2ff"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomSpecificationModel",
                "label" : "momSpecificationModel",
                "bindingField" : "momSpecificationModel",
                "bindingPath" : "momSpecificationModel",
                "name" : "规格型号",
                "id" : "04e364ae-31a7-411c-8358-0b2dbdb66b41",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSpecificationModel",
                "originalId" : "04e364ae-31a7-411c-8358-0b2dbdb66b41"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomTypeNumber",
                "label" : "momTypeNumber",
                "bindingField" : "momTypeNumber",
                "bindingPath" : "momTypeNumber",
                "name" : "类型编号",
                "id" : "99da5aba-4780-4a69-b59a-472cb4060678",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTypeNumber",
                "originalId" : "99da5aba-4780-4a69-b59a-472cb4060678"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomTypeName",
                "label" : "momTypeName",
                "bindingField" : "momTypeName",
                "bindingPath" : "momTypeName",
                "name" : "类型名称",
                "id" : "960c5551-7ccb-4a0e-9f40-d1d63c3c19f0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTypeName",
                "originalId" : "960c5551-7ccb-4a0e-9f40-d1d63c3c19f0"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomEquipmentPrimarySecondary",
                "label" : "momEquipmentPrimarySecondary",
                "bindingField" : "momEquipmentPrimarySecondary",
                "bindingPath" : "momEquipmentPrimarySecondary",
                "name" : "设备主次",
                "id" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentPrimarySecondary",
                "originalId" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomFunctionLocation",
                "label" : "momFunctionLocation",
                "bindingField" : "momFunctionLocation",
                "bindingPath" : "momFunctionLocation",
                "name" : "功能位置",
                "id" : "865523f8-8337-4616-8c3a-11bd4aaa1f2f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFunctionLocation",
                "originalId" : "865523f8-8337-4616-8c3a-11bd4aaa1f2f"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomInstallationLocation",
                "label" : "momInstallationLocation",
                "bindingField" : "momInstallationLocation",
                "bindingPath" : "momInstallationLocation",
                "name" : "安装地点",
                "id" : "2cae9c74-a580-4798-9e8f-3d34a86eae2e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInstallationLocation",
                "originalId" : "2cae9c74-a580-4798-9e8f-3d34a86eae2e"
              }, {
                "$type" : "ComplexField",
                "code" : "MomWorkshop",
                "label" : "momWorkshop",
                "bindingField" : "momWorkshop",
                "bindingPath" : "momWorkshop",
                "name" : "所属车间",
                "id" : "57a51ecc-554d-4bb4-9216-38ae643b6890",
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
                    "name" : "所属车间",
                    "id" : "72788e6b-158e-4674-a388-0b1c091af8cc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop",
                    "bindingField" : "momWorkshop",
                    "bindingPath" : "momWorkshop.momWorkshop",
                    "originalId" : "72788e6b-158e-4674-a388-0b1c091af8cc",
                    "code" : "MomWorkshop",
                    "label" : "momWorkshop"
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
                    "id" : "97239174-1504-432e-af21-6abaf39300c4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_ID",
                    "bindingField" : "momWorkshop_MomWorkshop_ID",
                    "bindingPath" : "momWorkshop.momWorkshop_ID",
                    "originalId" : "97239174-1504-432e-af21-6abaf39300c4",
                    "code" : "ID",
                    "label" : "momWorkshop_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工厂名称",
                    "id" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_MomFactoryName",
                    "bindingField" : "momWorkshop_MomWorkshop_MomFactoryName",
                    "bindingPath" : "momWorkshop.momWorkshop_MomFactoryName",
                    "originalId" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                    "code" : "MomFactoryName",
                    "label" : "momWorkshop_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWorkshop",
                  "name" : "GCJMSYMGCGL7278",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkshop",
                "originalId" : "57a51ecc-554d-4bb4-9216-38ae643b6890"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomDepartmentCharge",
                "label" : "momDepartmentCharge",
                "bindingField" : "momDepartmentCharge",
                "bindingPath" : "momDepartmentCharge",
                "name" : "分管部门",
                "id" : "cb0d6087-6f81-470b-b04d-e3b40e0b7eca",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDepartmentCharge",
                "originalId" : "cb0d6087-6f81-470b-b04d-e3b40e0b7eca"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomSupplier",
                "label" : "momSupplier",
                "bindingField" : "momSupplier",
                "bindingPath" : "momSupplier",
                "name" : "供货商",
                "id" : "8e851943-7af9-4521-8009-9f07fa0f40c3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSupplier",
                "originalId" : "8e851943-7af9-4521-8009-9f07fa0f40c3"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomDateManufacture",
                "label" : "momDateManufacture",
                "bindingField" : "momDateManufacture",
                "bindingPath" : "momDateManufacture",
                "name" : "生产日期",
                "id" : "4062f02c-b48b-479f-aff9-b7d3c8d28bb0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDateManufacture",
                "originalId" : "4062f02c-b48b-479f-aff9-b7d3c8d28bb0"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomDeviceStatus",
                "label" : "momDeviceStatus",
                "bindingField" : "momDeviceStatus",
                "bindingPath" : "momDeviceStatus",
                "name" : "设备状态",
                "id" : "0b9dd22a-f587-4be5-9d80-b55e25ffdb8d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDeviceStatus",
                "originalId" : "0b9dd22a-f587-4be5-9d80-b55e25ffdb8d"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy1",
                "label" : "momBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "name" : "备用字段1",
                "id" : "ff44b203-dd5d-4cce-a864-6246faf6b349",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "originalId" : "ff44b203-dd5d-4cce-a864-6246faf6b349"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy2",
                "label" : "momBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "name" : "备用字段2",
                "id" : "db09d41d-245f-4acd-bc8a-7a4a40374a8a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "originalId" : "db09d41d-245f-4acd-bc8a-7a4a40374a8a"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy3",
                "label" : "momBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "name" : "备用字段3",
                "id" : "1adcbedf-887a-4b51-b1a5-3f66ef80801d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "originalId" : "1adcbedf-887a-4b51-b1a5-3f66ef80801d"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy4",
                "label" : "momBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "name" : "备用字段4",
                "id" : "ce092c2b-c4be-4256-b740-33c848a2fe8f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "originalId" : "ce092c2b-c4be-4256-b740-33c848a2fe8f"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy5",
                "label" : "momBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "name" : "备用字段5",
                "id" : "1ee14169-cda9-429c-a7aa-25fe2f5a89b0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "originalId" : "1ee14169-cda9-429c-a7aa-25fe2f5a89b0"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy6",
                "label" : "momBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "name" : "备用字段6",
                "id" : "ed367a54-7b62-4751-a90c-59142e7fa845",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "originalId" : "ed367a54-7b62-4751-a90c-59142e7fa845"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy7",
                "label" : "momBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "name" : "备用字段7",
                "id" : "352add7c-5005-40e2-a467-bff0927aa74c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "originalId" : "352add7c-5005-40e2-a467-bff0927aa74c"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy8",
                "label" : "momBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "name" : "备用字段8",
                "id" : "24a92b50-0ded-47fd-aa7c-d28d7a437af8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "originalId" : "24a92b50-0ded-47fd-aa7c-d28d7a437af8"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy9",
                "label" : "momBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "name" : "备用字段9",
                "id" : "8fb48063-21df-441b-991b-2c3081568635",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "originalId" : "8fb48063-21df-441b-991b-2c3081568635"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomBy10",
                "label" : "momBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "name" : "备用字段10",
                "id" : "315bcfad-ba35-4060-8988-8ca02063e2cb",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "originalId" : "315bcfad-ba35-4060-8988-8ca02063e2cb"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "21923d17-a723-4b01-8f99-6c58750eb13e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo2192",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人",
                    "id" : "21923d17-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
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
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间",
                    "id" : "21923d17-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "21923d17-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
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
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "21923d17-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "21923d17-a723-4b01-8f99-6c58750eb13e"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "b412b741-ac69-4497-837d-805ed6bbf95a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "originalId" : "b412b741-ac69-4497-837d-805ed6bbf95a"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "ed6ed642-3426-4f8d-a544-7faf773f4b72",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataState",
                "originalId" : "ed6ed642-3426-4f8d-a544-7faf773f4b72"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "MomRemarks",
                "label" : "momRemarks",
                "bindingField" : "momRemarks",
                "bindingPath" : "momRemarks",
                "name" : "备注",
                "id" : "47f4c91c-d6ee-4693-a78d-474d148218a0",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomRemarks",
                "originalId" : "47f4c91c-d6ee-4693-a78d-474d148218a0"
              }, {
                "$type" : "ComplexField",
                "name" : "所属车间组织",
                "id" : "9b15ad83-0ccc-4747-90c2-24b3a8e52371",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "所属车间组织",
                    "id" : "3041b0d6-c4c4-41c6-b6cb-292c9f31177c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy",
                    "bindingField" : "momOrgMy",
                    "bindingPath" : "momOrgMy.momOrgMy",
                    "code" : "MomOrgMy",
                    "label" : "momOrgMy",
                    "originalId" : "3041b0d6-c4c4-41c6-b6cb-292c9f31177c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "ID",
                    "id" : "7bb03da0-58a5-4037-a65c-4bcb98b791d9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy_ID",
                    "bindingField" : "momOrgMy_MomOrgMy_ID",
                    "bindingPath" : "momOrgMy.momOrgMy_ID",
                    "code" : "ID",
                    "label" : "momOrgMy_ID",
                    "originalId" : "7bb03da0-58a5-4037-a65c-4bcb98b791d9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "编号",
                    "id" : "be80b037-1b79-4295-b1b8-2798998812d7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy_code",
                    "bindingField" : "momOrgMy_MomOrgMy_code",
                    "bindingPath" : "momOrgMy.momOrgMy_code",
                    "code" : "code",
                    "label" : "momOrgMy_code",
                    "originalId" : "be80b037-1b79-4295-b1b8-2798998812d7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "名称",
                    "id" : "eea19b15-3fc1-45bf-b094-b8ac30f749f4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy_name",
                    "bindingField" : "momOrgMy_MomOrgMy_name",
                    "bindingPath" : "momOrgMy.momOrgMy_name",
                    "code" : "name",
                    "label" : "momOrgMy_name",
                    "originalId" : "eea19b15-3fc1-45bf-b094-b8ac30f749f4"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "父节点树信息",
                    "id" : "61082ad9-a7b6-4454-a3df-5d66969d292d",
                    "type" : {
                      "$type" : "HierarchyType",
                      "name" : "ParentHierarchyInfo6108",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "父节点字段",
                        "id" : "61082ad9-b2b6-4ff2-bcc4-5c4d5534d02c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.ParentElement",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_ParentElement",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.parentElement",
                        "code" : "ParentElement",
                        "label" : "parentElement",
                        "originalId" : "37a3529a-b2b6-4ff2-bcc4-5c4d5534d02c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "顺序号",
                        "id" : "61082ad9-f606-4999-ae4a-1357b2970daa",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.Sequence",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_Sequence",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.sequence",
                        "code" : "Sequence",
                        "label" : "sequence",
                        "originalId" : "b5a7caf0-f606-4999-ae4a-1357b2970daa"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "级数",
                        "id" : "61082ad9-09d1-42ed-9cd0-b823d9098a5d",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.Layer",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_Layer",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.layer",
                        "code" : "Layer",
                        "label" : "layer",
                        "originalId" : "592e17a0-09d1-42ed-9cd0-b823d9098a5d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "CheckBox"
                        },
                        "readonly" : false,
                        "name" : "是否明细",
                        "id" : "61082ad9-c6cd-46a5-b05f-9f25f02edf7f",
                        "type" : {
                          "$type" : "BooleanType",
                          "name" : "Boolean",
                          "displayName" : "布尔"
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.IsDetail",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_IsDetail",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.isDetail",
                        "code" : "IsDetail",
                        "label" : "isDetail",
                        "originalId" : "79aff7ce-c6cd-46a5-b05f-9f25f02edf7f"
                      } ],
                      "displayName" : "父节点分级信息"
                    },
                    "path" : "MomOrgMy.MomOrgMy_treeinfo",
                    "bindingField" : "momOrgMy_MomOrgMy_treeinfo",
                    "bindingPath" : "momOrgMy.momOrgMy_treeinfo",
                    "code" : "treeinfo",
                    "label" : "momOrgMy_treeinfo",
                    "originalId" : "61082ad9-a7b6-4454-a3df-5d66969d292d"
                  } ],
                  "entities" : [ ],
                  "primary" : "momOrgMy",
                  "name" : "SysOrg3041",
                  "displayName" : "系统组织"
                },
                "path" : "MomOrgMy",
                "bindingField" : "momOrgMy",
                "bindingPath" : "momOrgMy",
                "code" : "MomOrgMy",
                "label" : "momOrgMy",
                "originalId" : "9b15ad83-0ccc-4747-90c2-24b3a8e52371"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "逻辑删除",
                "id" : "29b7129c-282d-49e1-92a3-8c271a673269",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomBy11",
                "label" : "momBy11",
                "originalId" : "29b7129c-282d-49e1-92a3-8c271a673269",
                "code" : "MomBy11",
                "bindingField" : "momBy11",
                "bindingPath" : "momBy11"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "id" : "b5d062f7-2986-4632-8557-bc1f219e0e85",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomUpdateUser",
                "label" : "momUpdateUser",
                "originalId" : "b5d062f7-2986-4632-8557-bc1f219e0e85",
                "bindingField" : "momUpdateUser",
                "bindingPath" : "momUpdateUser",
                "name" : "设备更新人",
                "path" : "MomUpdateUser"
              }, {
                "$type" : "ComplexField",
                "id" : "cb626e35-3f2d-46f1-915d-f553ed2f191f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "Momproductionine",
                    "label" : "momproductionine",
                    "originalId" : "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5",
                    "bindingField" : "momproductionine",
                    "bindingPath" : "momproductionine.momproductionine",
                    "name" : "关联产线管理",
                    "path" : "Momproductionine.Momproductionine"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "35480657-8083-4f15-a358-dd9b4d69af7e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momproductionine_ID",
                    "originalId" : "35480657-8083-4f15-a358-dd9b4d69af7e",
                    "bindingField" : "momproductionine_Momproductionine_ID",
                    "bindingPath" : "momproductionine.momproductionine_ID",
                    "name" : "主键",
                    "path" : "Momproductionine.Momproductionine_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "4d9adb5e-10c5-479d-85fb-b06f4d46cc85",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineName",
                    "label" : "momproductionine_MomLineName",
                    "originalId" : "4d9adb5e-10c5-479d-85fb-b06f4d46cc85",
                    "bindingField" : "momproductionine_Momproductionine_MomLineName",
                    "bindingPath" : "momproductionine.momproductionine_MomLineName",
                    "name" : "产线名称",
                    "path" : "Momproductionine.Momproductionine_MomLineName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momproductionine",
                  "displayName" : "产线管理",
                  "name" : "DgYjylineManagement8a4a"
                },
                "code" : "Momproductionine",
                "label" : "momproductionine",
                "originalId" : "cb626e35-3f2d-46f1-915d-f553ed2f191f",
                "bindingField" : "momproductionine",
                "bindingPath" : "momproductionine",
                "name" : "关联产线管理",
                "path" : "Momproductionine"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "启用状态",
                "id" : "f289bc21-5084-4de7-86cf-ef4408a32504",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "启用",
                    "value" : "0"
                  }, {
                    "name" : "禁用",
                    "value" : "1"
                  } ]
                },
                "path" : "MomEnableStatus",
                "bindingField" : "momEnableStatus",
                "bindingPath" : "momEnableStatus",
                "label" : "momEnableStatus",
                "code" : "MomEnableStatus",
                "originalId" : "f289bc21-5084-4de7-86cf-ef4408a32504"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "加工区域",
                "id" : "d209abab-4b79-426c-9fa2-ec36077e5734",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "精加工",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "粗加工",
                    "value" : "1"
                  } ]
                },
                "path" : "ProcessingArea",
                "code" : "ProcessingArea",
                "label" : "processingArea",
                "originalId" : "d209abab-4b79-426c-9fa2-ec36077e5734",
                "bindingField" : "processingArea",
                "bindingPath" : "processingArea"
              } ],
              "name" : "DGMOMGLSYMXTSJSBTZ",
              "displayName" : "设备台账"
            }
          } ],
          "variables" : [ ],
          "code" : "DGMOMGLSYMXTSJSBTZForm_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMXTSJSBTZForm_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "设备台账_frm",
          "id" : "d462d678-189b-4b37-a881-ab9ea7de1267",
          "eapiId" : "7dc50bda-fe37-46ba-98a4-66df744f364f",
          "eapiCode" : "DGMOMGLSYMXTSJSBTZForm_frm",
          "eapiName" : "设备台账_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMXTSJSBTZForm_state_machine",
          "name" : "设备台账_frm",
          "uri" : "f5b558d2-1075-4a60-a22e-6628dd24c5a2",
          "code" : "DGMOMGLSYMXTSJSBTZForm_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "设备台账",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMXTSJSBTZForm_state_machine",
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
              "value" : "{UISTATE~/data-grid-component/ids}",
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
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/data-grid-component/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/data-grid-component/id}",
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
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/data-grid-component/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/data-grid-component/id}",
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
              "value" : "{DATA~/data-grid-component/id}",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/data-grid-component/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "submitWithBizDefKey",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "code" : "cancelSubmitWithDataId1",
            "name" : "取消提交",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/data-grid-component/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "cancelSubmitWithDataId",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f95a3df9-3e3f-4a91-a409-7ed80dbe2fb0",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备台账维护\",\"width\":\"1000\",\"height\":\"500\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0376",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/data-grid-component/id}\",\"action\":\"LoadAndEdit1\",\"momBy1\":\"2\",\"momBy2\":\"2\"}",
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
            "id" : "549b82f3-6c77-4606-b0ef-f18cfdc1bb26",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备台账新增\",\"width\":\"1000\",\"height\":\"500\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0376"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\",\"momBy1\":\"1\",\"momBy2\":\"1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4b672c3b-43cb-4cb3-992e-d2b9d3e6da5b",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "e55f7db8-7da8-4e6c-abcf-3230a97c8f30",
            "code" : "rootviewmodelmydelete1",
            "name" : "自定义删除1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "RemoveRows1",
              "defaultValue" : null
            } ],
            "handlerName" : "mydelete",
            "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c103e027-7db0-42ab-be5a-afa2ef772e8e",
            "code" : "rootviewmodelmymethod2",
            "name" : "自定义调用弹窗2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog1",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6599d95c-4770-43b4-9401-0d5bfcf429ed",
            "code" : "rootviewmodelEnableDeactivateClick1",
            "name" : "启用停用点击事件1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "ids",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "0",
              "defaultValue" : null
            } ],
            "handlerName" : "EnableDeactivateClick",
            "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "f1bdfdb1-0098-4c9e-b1cb-a9df82b0c882",
            "code" : "rootviewmodelEnableDeactivateClick2",
            "name" : "启用停用点击事件2",
            "params" : [ {
              "name" : "ids",
              "shownName" : "ids",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1",
              "defaultValue" : null
            } ],
            "handlerName" : "EnableDeactivateClick",
            "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "07025e5f-523c-4d20-9c33-5b8976081dac",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "Load1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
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
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "设备台账",
          "fields" : [ {
            "type" : "Form",
            "id" : "e9dd8816-b054-4c57-a2ed-a5646bdc8197",
            "fieldName" : "momEquipmentNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "eced41e6-bdc9-44e7-a44d-0dd6951cf2ff",
            "fieldName" : "momEquipmentName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "04e364ae-31a7-411c-8358-0b2dbdb66b41",
            "fieldName" : "momSpecificationModel",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "99da5aba-4780-4a69-b59a-472cb4060678",
            "fieldName" : "momTypeNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "960c5551-7ccb-4a0e-9f40-d1d63c3c19f0",
            "fieldName" : "momTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
            "fieldName" : "momEquipmentPrimarySecondary",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "865523f8-8337-4616-8c3a-11bd4aaa1f2f",
            "fieldName" : "momFunctionLocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2cae9c74-a580-4798-9e8f-3d34a86eae2e",
            "fieldName" : "momInstallationLocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cb0d6087-6f81-470b-b04d-e3b40e0b7eca",
            "fieldName" : "momDepartmentCharge",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8e851943-7af9-4521-8009-9f07fa0f40c3",
            "fieldName" : "momSupplier",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4062f02c-b48b-479f-aff9-b7d3c8d28bb0",
            "fieldName" : "momDateManufacture",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0b9dd22a-f587-4be5-9d80-b55e25ffdb8d",
            "fieldName" : "momDeviceStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
            "fieldName" : "momWorkshop_MomWorkshop_MomFactoryName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属车间"
            }
          }, {
            "type" : "Form",
            "id" : "4d9adb5e-10c5-479d-85fb-b06f4d46cc85",
            "fieldName" : "momproductionine_Momproductionine_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属产线"
            }
          }, {
            "type" : "Form",
            "id" : "f289bc21-5084-4de7-86cf-ef4408a32504",
            "fieldName" : "momEnableStatus",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d209abab-4b79-426c-9fa2-ec36077e5734",
            "fieldName" : "processingArea",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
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
              "value" : "root-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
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
              "class" : "f-page f-page-is-managelist  f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-2xnt",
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
                "id" : "query-scheme-2xnt",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                  "labelCode" : "MomWorkshop.MomWorkshop_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "所属车间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLSYMXTSJSBTZ.momWorkshop_MomWorkshop_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "rbracket" : "",
                      "lbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "rbracket" : "",
                      "lbracket" : "",
                      "parsed" : false
                    } ]
                  }
                }, {
                  "id" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
                  "labelCode" : "MomEquipmentPrimarySecondary",
                  "code" : "MomEquipmentPrimarySecondary",
                  "name" : "设备主次",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                  "labelCode" : "MomWorkshop.MomWorkshop_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "所属车间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLSYMXTSJSBTZ.momWorkshop_MomWorkshop_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "rbracket" : "",
                      "lbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "rbracket" : "",
                      "lbracket" : "",
                      "parsed" : false
                    } ]
                  }
                }, {
                  "id" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
                  "labelCode" : "MomEquipmentPrimarySecondary",
                  "code" : "MomEquipmentPrimarySecondary",
                  "name" : "设备主次",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "DGMOMGLSYMXTSJSBTZForm",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'设备台账'}}</h4>"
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
                    "click" : "rootviewmodelopenDialog2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "修改",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod2",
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
                    "click" : "rootviewmodelmydelete1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-x9j2",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "启用",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelEnableDeactivateClick1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-qiom",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "停用",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelEnableDeactivateClick2",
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
                "id" : "modalcontainer_0376",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLSYMXTSJSBTZCarfForm-ysl0-component",
                "url" : null,
                "useIsolateJs" : true,
                "component" : "DGMOMGLSYMXTSJSBTZCarfForm-ysl0-component-DGMOMGLSYMXTSJSBTZCarfForm-root-component"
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
              "dataSource" : "dgmomglsymxtsjsbtzs",
              "fields" : [ {
                "id" : "momWorkshop_MomWorkshop_MomFactoryName_6ae9c64e_up3a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属车间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkshop_MomWorkshop_MomFactoryName",
                  "field" : "6ae9c64e-36a6-461d-86fc-eaeca2689aa9",
                  "fullPath" : "MomWorkshop.MomWorkshop_MomFactoryName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWorkshop.momWorkshop_MomFactoryName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momproductionine_Momproductionine_MomLineName_4d9adb5e_8fj4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属产线",
                "binding" : {
                  "type" : "Form",
                  "path" : "momproductionine_Momproductionine_MomLineName",
                  "field" : "4d9adb5e-10c5-479d-85fb-b06f4d46cc85",
                  "fullPath" : "Momproductionine.Momproductionine_MomLineName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momproductionine.momproductionine_MomLineName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momEquipmentNumber_e9dd8816_qzda",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备编号",
                "captionTemplate" : null,
                "dataField" : "momEquipmentNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentNumber",
                  "field" : "e9dd8816-b054-4c57-a2ed-a5646bdc8197",
                  "fullPath" : "MomEquipmentNumber"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momEquipmentName_eced41e6_d1zy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备名称",
                "captionTemplate" : null,
                "dataField" : "momEquipmentName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentName",
                  "field" : "eced41e6-bdc9-44e7-a44d-0dd6951cf2ff",
                  "fullPath" : "MomEquipmentName"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momSpecificationModel_04e364ae_40nh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格型号",
                "captionTemplate" : null,
                "dataField" : "momSpecificationModel",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecificationModel",
                  "field" : "04e364ae-31a7-411c-8358-0b2dbdb66b41",
                  "fullPath" : "MomSpecificationModel"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momTypeNumber_99da5aba_soqo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "类型编号",
                "captionTemplate" : null,
                "dataField" : "momTypeNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTypeNumber",
                  "field" : "99da5aba-4780-4a69-b59a-472cb4060678",
                  "fullPath" : "MomTypeNumber"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momTypeName_960c5551_kel5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "类型名称",
                "captionTemplate" : null,
                "dataField" : "momTypeName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTypeName",
                  "field" : "960c5551-7ccb-4a0e-9f40-d1d63c3c19f0",
                  "fullPath" : "MomTypeName"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momEquipmentPrimarySecondary_dc66236a_icic",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备主次",
                "captionTemplate" : null,
                "dataField" : "momEquipmentPrimarySecondary",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentPrimarySecondary",
                  "field" : "dc66236a-8ccf-438d-afda-71ff96f1e9ef",
                  "fullPath" : "MomEquipmentPrimarySecondary"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momFunctionLocation_865523f8_ue3c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "功能位置",
                "captionTemplate" : null,
                "dataField" : "momFunctionLocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFunctionLocation",
                  "field" : "865523f8-8337-4616-8c3a-11bd4aaa1f2f",
                  "fullPath" : "MomFunctionLocation"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momInstallationLocation_2cae9c74_8nry",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "安装地点",
                "captionTemplate" : null,
                "dataField" : "momInstallationLocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInstallationLocation",
                  "field" : "2cae9c74-a580-4798-9e8f-3d34a86eae2e",
                  "fullPath" : "MomInstallationLocation"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDepartmentCharge_cb0d6087_vna3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "分管部门",
                "captionTemplate" : null,
                "dataField" : "momDepartmentCharge",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDepartmentCharge",
                  "field" : "cb0d6087-6f81-470b-b04d-e3b40e0b7eca",
                  "fullPath" : "MomDepartmentCharge"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momSupplier_8e851943_chkv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "供货商",
                "captionTemplate" : null,
                "dataField" : "momSupplier",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSupplier",
                  "field" : "8e851943-7af9-4521-8009-9f07fa0f40c3",
                  "fullPath" : "MomSupplier"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDateManufacture_4062f02c_u5f9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生产日期",
                "captionTemplate" : null,
                "dataField" : "momDateManufacture",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDateManufacture",
                  "field" : "4062f02c-b48b-479f-aff9-b7d3c8d28bb0",
                  "fullPath" : "MomDateManufacture"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDeviceStatus_0b9dd22a_h0qu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDeviceStatus",
                  "field" : "0b9dd22a-f587-4be5-9d80-b55e25ffdb8d",
                  "fullPath" : "MomDeviceStatus"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDeviceStatus",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momEnableStatus_f289bc21_rx6j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "启用状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEnableStatus",
                  "field" : "f289bc21-5084-4de7-86cf-ef4408a32504",
                  "fullPath" : "MomEnableStatus"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEnableStatus",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "启用",
                  "value" : "0"
                }, {
                  "name" : "禁用",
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
                "id" : "processingArea_d209abab_v54w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "加工区域",
                "binding" : {
                  "type" : "Form",
                  "path" : "processingArea",
                  "field" : "d209abab-4b79-426c-9fa2-ec36077e5734",
                  "fullPath" : "ProcessingArea"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "processingArea",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "精加工",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "粗加工",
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
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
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
              "showBorder" : true,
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
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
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
            "host" : "07025e5f-523c-4d20-9c33-5b8976081dac",
            "handler" : "refresh"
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
          "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
          "path" : null,
          "name" : "ApproveController.webcmd",
          "refedHandlers" : [ {
            "host" : "0d34f338-b601-4716-8530-493b0752483b",
            "handler" : "submitWithBizDefKey"
          }, {
            "host" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "handler" : "cancelSubmitWithDataId"
          } ],
          "code" : "ApproveController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebApprove"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "f95a3df9-3e3f-4a91-a409-7ed80dbe2fb0",
            "handler" : "openDialog"
          }, {
            "host" : "549b82f3-6c77-4606-b0ef-f18cfdc1bb26",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "29656173-0664-425b-9cc7-400a51cf12bd",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "name" : "DGMOMGLSYMXTSJSBTZForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "7e5f8613-3dc6-425a-85fb-28203fa387ac",
            "handler" : "mymethod"
          }, {
            "host" : "e55f7db8-7da8-4e6c-abcf-3230a97c8f30",
            "handler" : "mydelete"
          }, {
            "host" : "4b672c3b-43cb-4cb3-992e-d2b9d3e6da5b",
            "handler" : "mymethod"
          }, {
            "host" : "c103e027-7db0-42ab-be5a-afa2ef772e8e",
            "handler" : "mymethod"
          }, {
            "host" : "6599d95c-4770-43b4-9401-0d5bfcf429ed",
            "handler" : "EnableDeactivateClick"
          }, {
            "host" : "f1bdfdb1-0098-4c9e-b1cb-a9df82b0c882",
            "handler" : "EnableDeactivateClick"
          } ],
          "code" : "DGMOMGLSYMXTSJSBTZForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglsymxtsjsbgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "LoadData",
            "name" : "加载数据",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLSYMXTSJSBTZCarfForm-ysl0-component",
          "subscribeOn" : "SaveClick",
          "targetComponent" : "DGMOMGLSYMXTSJSBTZForm",
          "invoke" : "LoadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "85503fc3-5cf8-412c-8068-f6e58a829cbe",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-2xnt",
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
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
                "id" : "549b82f3-6c77-4606-b0ef-f18cfdc1bb26",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"设备台账新增\",\"width\":\"1000\",\"height\":\"500\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0376"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\",\"momBy1\":\"1\",\"momBy2\":\"1\"}"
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
                "id" : "c103e027-7db0-42ab-be5a-afa2ef772e8e",
                "label" : "rootviewmodelmymethod2",
                "name" : "自定义调用弹窗2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog1",
                  "defaultValue" : null
                } ],
                "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "label" : "DGMOMGLSYMXTSJSBTZForm_frm_Controller",
                "name" : "设备台账_frm_Controller"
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
                "id" : "e55f7db8-7da8-4e6c-abcf-3230a97c8f30",
                "label" : "rootviewmodelmydelete1",
                "name" : "自定义删除1",
                "handlerName" : "mydelete",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "RemoveRows1",
                  "defaultValue" : null
                } ],
                "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "label" : "DGMOMGLSYMXTSJSBTZForm_frm_Controller",
                "name" : "设备台账_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-x9j2",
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
                "id" : "6599d95c-4770-43b4-9401-0d5bfcf429ed",
                "label" : "rootviewmodelEnableDeactivateClick1",
                "name" : "启用停用点击事件1",
                "handlerName" : "EnableDeactivateClick",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "ids",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "flag",
                  "shownName" : "flag",
                  "value" : "0",
                  "defaultValue" : null
                } ],
                "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "label" : "DGMOMGLSYMXTSJSBTZForm_frm_Controller",
                "name" : "设备台账_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-qiom",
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
                "id" : "f1bdfdb1-0098-4c9e-b1cb-a9df82b0c882",
                "label" : "rootviewmodelEnableDeactivateClick2",
                "name" : "启用停用点击事件2",
                "handlerName" : "EnableDeactivateClick",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "ids",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "flag",
                  "shownName" : "flag",
                  "value" : "1",
                  "defaultValue" : null
                } ],
                "cmpId" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "29656173-0664-425b-9cc7-400a51cf12bd",
                "label" : "DGMOMGLSYMXTSJSBTZForm_frm_Controller",
                "name" : "设备台账_frm_Controller"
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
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
                  "value" : "root-component",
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
                  "value" : "root-component",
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
                  "value" : "root-component",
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
          "id" : "DGMOMGLSYMXTSJSBTZCarfForm-ysl0-component",
          "uri" : "ef077951-87c5-4d5d-aaa3-b3c5c10712a6",
          "name" : "设备台账维护表单",
          "code" : "DGMOMGLSYMXTSJSBTZCarfForm",
          "fileName" : "DGMOMGLSYMXTSJSBTZCarfForm.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "SaveClick",
              "name" : "保存事件",
              "event" : "click",
              "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_0376",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglsymxtsjsbgl-front",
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
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}