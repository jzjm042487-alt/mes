{
  "Header" : {
    "Code" : "DgMomFgmHfHcXhZ",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
    "CertId" : null,
    "Name" : "焊缝焊材消耗列表",
    "FileName" : "DgMomFgmHfHcXhZ.frm",
    "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "8a477b55-2e3a-466d-9a71-bae7f3aef4eb",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "2aa0635b-5c68-42fa-8604-f7ea2ec1751b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
      "Code" : "DgMomFgmHfHcXhZ.frm",
      "Name" : "DgMomFgmHfHcXhZ.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "8a477b55-2e3a-466d-9a71-bae7f3aef4eb",
    "Contents" : {
      "module" : {
        "id" : "DgMomFgmHfHcXhZ",
        "code" : "DgMomFgmHfHcXhZ",
        "name" : "焊缝焊材消耗列表",
        "caption" : "焊缝焊材消耗列表",
        "type" : "Module",
        "creator" : "FGM",
        "creationDate" : "2023-06-30T10:10:24.202Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DgMomFgmHfHcXhZ_frm",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "ec806da2-c3c9-4a53-8ab9-2a64261f05ca",
                "id" : "ec806da2-c3c9-4a53-8ab9-2a64261f05ca",
                "code" : "ID",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "Version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "originalId" : "ba4bd08c-1d09-489f-9a93-8fa7fc52e416",
                "id" : "ba4bd08c-1d09-489f-9a93-8fa7fc52e416",
                "code" : "Version",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Bjguid",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "a8143fad-6510-49fc-ba46-6e6d9a99b881",
                "id" : "a8143fad-6510-49fc-ba46-6e6d9a99b881",
                "code" : "Bjguid",
                "label" : "bjguid",
                "bindingPath" : "bjguid",
                "bindingField" : "bjguid",
                "name" : "部件guid"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Fileguid",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "48ac6642-4c29-4f45-a26a-a35e246e5316",
                "id" : "48ac6642-4c29-4f45-a26a-a35e246e5316",
                "code" : "Fileguid",
                "label" : "fileguid",
                "bindingPath" : "fileguid",
                "bindingField" : "fileguid",
                "name" : "capp工艺文件guid"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Fileid",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "ace5ac76-c4d2-4141-a285-c4e5002425a2",
                "id" : "ace5ac76-c4d2-4141-a285-c4e5002425a2",
                "code" : "Fileid",
                "label" : "fileid",
                "bindingPath" : "fileid",
                "bindingField" : "fileid",
                "name" : "capp工艺文件id"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Code",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "ab89cf48-2eaf-4126-a004-378682cbe24d",
                "id" : "ab89cf48-2eaf-4126-a004-378682cbe24d",
                "code" : "Code",
                "label" : "code",
                "bindingPath" : "code",
                "bindingField" : "code",
                "name" : "capp工艺文件代号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Capprevision",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "da9671c7-17bf-4d82-9b33-31557fc9de93",
                "id" : "da9671c7-17bf-4d82-9b33-31557fc9de93",
                "code" : "Capprevision",
                "label" : "capprevision",
                "bindingPath" : "capprevision",
                "bindingField" : "capprevision",
                "name" : "capp工艺文件版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ssljguid",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "35374d66-330e-4e4e-984f-a5c577666d12",
                "id" : "35374d66-330e-4e4e-984f-a5c577666d12",
                "code" : "Ssljguid",
                "label" : "ssljguid",
                "bindingPath" : "ssljguid",
                "bindingField" : "ssljguid",
                "name" : "所属零件guid"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ssljdh",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "0f35088b-c9f7-4ed1-a530-9e705bc9c7cc",
                "id" : "0f35088b-c9f7-4ed1-a530-9e705bc9c7cc",
                "code" : "Ssljdh",
                "label" : "ssljdh",
                "bindingPath" : "ssljdh",
                "bindingField" : "ssljdh",
                "name" : "所属零件代号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ssljbb",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "22392c11-0856-4acf-9432-7130efb8df6b",
                "id" : "22392c11-0856-4acf-9432-7130efb8df6b",
                "code" : "Ssljbb",
                "label" : "ssljbb",
                "bindingPath" : "ssljbb",
                "bindingField" : "ssljbb",
                "name" : "所属零件版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ssbjguid",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "6e6ce7b5-5bc9-4f7a-8e5a-c11315fc0a41",
                "id" : "6e6ce7b5-5bc9-4f7a-8e5a-c11315fc0a41",
                "code" : "Ssbjguid",
                "label" : "ssbjguid",
                "bindingPath" : "ssbjguid",
                "bindingField" : "ssbjguid",
                "name" : "所属部件guid"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ssbjdh",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
                "id" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
                "code" : "Ssbjdh",
                "label" : "ssbjdh",
                "bindingPath" : "ssbjdh",
                "bindingField" : "ssbjdh",
                "name" : "所属部件代号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ssbjbb",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
                "id" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
                "code" : "Ssbjbb",
                "label" : "ssbjbb",
                "bindingPath" : "ssbjbb",
                "bindingField" : "ssbjbb",
                "name" : "所属部件版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ljqdth",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "originalId" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
                "id" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
                "code" : "Ljqdth",
                "label" : "ljqdth",
                "bindingPath" : "ljqdth",
                "bindingField" : "ljqdth",
                "name" : "零件清单图号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ljqdmc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "originalId" : "ad9ad8f1-62a2-4c43-8f30-7be37bce2829",
                "id" : "ad9ad8f1-62a2-4c43-8f30-7be37bce2829",
                "code" : "Ljqdmc",
                "label" : "ljqdmc",
                "bindingPath" : "ljqdmc",
                "bindingField" : "ljqdmc",
                "name" : "零件清单名称"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Bb",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "caf55ad3-4088-41ec-bad2-738f599393df",
                "id" : "caf55ad3-4088-41ec-bad2-738f599393df",
                "code" : "Bb",
                "label" : "bb",
                "bindingPath" : "bb",
                "bindingField" : "bb",
                "name" : "版本111111"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Xdh",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "originalId" : "7383b42b-01ce-4584-9ad3-706fed11ba42",
                "id" : "7383b42b-01ce-4584-9ad3-706fed11ba42",
                "code" : "Xdh",
                "label" : "xdh",
                "bindingPath" : "xdh",
                "bindingField" : "xdh",
                "name" : "修订号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Xh",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "e8ebfabb-d868-4dad-a83e-5142d3d87359",
                "id" : "e8ebfabb-d868-4dad-a83e-5142d3d87359",
                "code" : "Xh",
                "label" : "xh",
                "bindingPath" : "xh",
                "bindingField" : "xh",
                "name" : "序号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Bh",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "14a2f1e2-f485-4969-bb21-5c69878c8b3f",
                "id" : "14a2f1e2-f485-4969-bb21-5c69878c8b3f",
                "code" : "Bh",
                "label" : "bh",
                "bindingPath" : "bh",
                "bindingField" : "bh",
                "name" : "编号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hfbm",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "2561eadd-e919-4668-91bc-fab49b7b2e4f",
                "id" : "2561eadd-e919-4668-91bc-fab49b7b2e4f",
                "code" : "Hfbm",
                "label" : "hfbm",
                "bindingPath" : "hfbm",
                "bindingField" : "hfbm",
                "name" : "焊缝编码"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ljth1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "2f8b9868-6c18-4e84-9c0a-e98368c6901d",
                "id" : "2f8b9868-6c18-4e84-9c0a-e98368c6901d",
                "code" : "Ljth1",
                "label" : "ljth1",
                "bindingPath" : "ljth1",
                "bindingField" : "ljth1",
                "name" : "零件图号1"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Ljth2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "4a097eab-5f58-46c1-9256-2e9c2c62aefb",
                "id" : "4a097eab-5f58-46c1-9256-2e9c2c62aefb",
                "code" : "Ljth2",
                "label" : "ljth2",
                "bindingPath" : "ljth2",
                "bindingField" : "ljth2",
                "name" : "零件图号2"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hjff",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                "id" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                "code" : "Hjff",
                "label" : "hjff",
                "bindingPath" : "hjff",
                "bindingField" : "hjff",
                "name" : "焊接方法"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hflx",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                "id" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                "code" : "Hflx",
                "label" : "hflx",
                "bindingPath" : "hflx",
                "bindingField" : "hflx",
                "name" : "焊缝类型"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hcmc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "abf52734-fdfe-4dcd-af38-c2042f11c0f4",
                "id" : "abf52734-fdfe-4dcd-af38-c2042f11c0f4",
                "code" : "Hcmc",
                "label" : "hcmc",
                "bindingPath" : "hcmc",
                "bindingField" : "hcmc",
                "name" : "焊材名称"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hcph",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "0fdbff04-b246-4aff-976d-655748d068de",
                "id" : "0fdbff04-b246-4aff-976d-655748d068de",
                "code" : "Hcph",
                "label" : "hcph",
                "bindingPath" : "hcph",
                "bindingField" : "hcph",
                "name" : "焊材牌号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hcgg",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "559eed77-d655-44bc-9c54-22b05dcb1580",
                "id" : "559eed77-d655-44bc-9c54-22b05dcb1580",
                "code" : "Hcgg",
                "label" : "hcgg",
                "bindingPath" : "hcgg",
                "bindingField" : "hcgg",
                "name" : "焊材规格"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Hcde",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "80b41a46-6e51-4a7d-b7e4-f5adf0c85742",
                "id" : "80b41a46-6e51-4a7d-b7e4-f5adf0c85742",
                "code" : "Hcde",
                "label" : "hcde",
                "bindingPath" : "hcde",
                "bindingField" : "hcde",
                "name" : "焊材定额"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Cj",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "ff649227-f8cf-496f-92af-0b5b80738638",
                "id" : "ff649227-f8cf-496f-92af-0b5b80738638",
                "code" : "Cj",
                "label" : "cj",
                "bindingPath" : "cj",
                "bindingField" : "cj",
                "name" : "车间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Wjmc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "ed9973ae-c5ac-45b7-8401-5c180ceeef23",
                "id" : "ed9973ae-c5ac-45b7-8401-5c180ceeef23",
                "code" : "Wjmc",
                "label" : "wjmc",
                "bindingPath" : "wjmc",
                "bindingField" : "wjmc",
                "name" : "文件名称"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "CreateUser",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "1deea233-056f-4800-8bd7-e8dcdcd1b48f",
                "id" : "1deea233-056f-4800-8bd7-e8dcdcd1b48f",
                "code" : "CreateUser",
                "label" : "createUser",
                "bindingPath" : "createUser",
                "bindingField" : "createUser",
                "name" : "创建人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "CreateDate",
                "type" : {
                  "$type" : "DateType",
                  "displayName" : "日期",
                  "name" : "Date"
                },
                "originalId" : "5b931fd9-2400-400a-927b-2d850fffcfc7",
                "id" : "5b931fd9-2400-400a-927b-2d850fffcfc7",
                "code" : "CreateDate",
                "label" : "createDate",
                "bindingPath" : "createDate",
                "bindingField" : "createDate",
                "name" : "创建时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "ModifyUser",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "originalId" : "dad4d497-d44d-4d0e-a461-5a71f5dc621c",
                "id" : "dad4d497-d44d-4d0e-a461-5a71f5dc621c",
                "code" : "ModifyUser",
                "label" : "modifyUser",
                "bindingPath" : "modifyUser",
                "bindingField" : "modifyUser",
                "name" : "修改人"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "ModifyDate",
                "type" : {
                  "$type" : "DateType",
                  "displayName" : "日期",
                  "name" : "Date"
                },
                "originalId" : "f8865d77-fb02-4136-90b9-7d7f0fd86ed0",
                "id" : "f8865d77-fb02-4136-90b9-7d7f0fd86ed0",
                "code" : "ModifyDate",
                "label" : "modifyDate",
                "bindingPath" : "modifyDate",
                "bindingField" : "modifyDate",
                "name" : "修改时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "f4bdf507-a9ad-4a36-a75f-870b8d97fb1d",
                "id" : "f4bdf507-a9ad-4a36-a75f-870b8d97fb1d",
                "code" : "MomBy1",
                "label" : "momBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1",
                "name" : "备用字段1"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "fcd515e2-8a8b-4802-9ff7-df10e6c266dc",
                "id" : "fcd515e2-8a8b-4802-9ff7-df10e6c266dc",
                "code" : "MomBy2",
                "label" : "momBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2",
                "name" : "备用字段2"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy3",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "d96f6ae4-f0c7-4829-a1dd-195815cd5a60",
                "id" : "d96f6ae4-f0c7-4829-a1dd-195815cd5a60",
                "code" : "MomBy3",
                "label" : "momBy3",
                "bindingPath" : "momBy3",
                "bindingField" : "momBy3",
                "name" : "备用字段3"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "f92d9723-0ff0-4267-8305-be7bda407f0d",
                "id" : "f92d9723-0ff0-4267-8305-be7bda407f0d",
                "code" : "MomBy4",
                "label" : "momBy4",
                "bindingPath" : "momBy4",
                "bindingField" : "momBy4",
                "name" : "备用字段4"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "2ca2dc3e-61ea-46f3-a70e-a6d4ea07e5fd",
                "id" : "2ca2dc3e-61ea-46f3-a70e-a6d4ea07e5fd",
                "code" : "MomBy5",
                "label" : "momBy5",
                "bindingPath" : "momBy5",
                "bindingField" : "momBy5",
                "name" : "备用字段5"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "694821b6-5d22-465d-ad96-fd27c5e68cf7",
                "id" : "694821b6-5d22-465d-ad96-fd27c5e68cf7",
                "code" : "MomBy6",
                "label" : "momBy6",
                "bindingPath" : "momBy6",
                "bindingField" : "momBy6",
                "name" : "备用字段6"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "86b4b372-edec-4855-bcbd-387af0dbe672",
                "id" : "86b4b372-edec-4855-bcbd-387af0dbe672",
                "code" : "MomBy7",
                "label" : "momBy7",
                "bindingPath" : "momBy7",
                "bindingField" : "momBy7",
                "name" : "备用字段7"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "281a8022-ca88-446f-affa-a82fc1ba8a2c",
                "id" : "281a8022-ca88-446f-affa-a82fc1ba8a2c",
                "code" : "MomBy8",
                "label" : "momBy8",
                "bindingPath" : "momBy8",
                "bindingField" : "momBy8",
                "name" : "备用字段8"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "e628b58a-274e-4fef-969d-83caeaed4281",
                "id" : "e628b58a-274e-4fef-969d-83caeaed4281",
                "code" : "MomBy9",
                "label" : "momBy9",
                "bindingPath" : "momBy9",
                "bindingField" : "momBy9",
                "name" : "备用字段9"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomBy10",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "1f9735ca-e91f-40bc-859b-aaa439fc5c55",
                "id" : "1f9735ca-e91f-40bc-859b-aaa439fc5c55",
                "code" : "MomBy10",
                "label" : "momBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10",
                "name" : "备用字段10"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "path" : "MomDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "originalId" : "89c5afae-7d43-4ab2-bf38-697fbf67b994",
                "id" : "89c5afae-7d43-4ab2-bf38-697fbf67b994",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "Workshopld",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "originalId" : "1c9cbc80-4d82-40e9-80ba-a7448917c75b",
                "id" : "1c9cbc80-4d82-40e9-80ba-a7448917c75b",
                "code" : "Workshopld",
                "label" : "workshopld",
                "bindingPath" : "workshopld",
                "bindingField" : "workshopld",
                "name" : "数据所属车间"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "displayName" : "焊缝焊材消耗信息BE",
              "name" : "DgMomFgmHfHcXh"
            },
            "id" : "4ca8cded-a9a8-4948-a3ed-ef6766bf9e92",
            "code" : "DgMomFgmHfHcXh",
            "label" : "dgMomFgmHfHcXhs",
            "name" : "焊缝焊材消耗信息BE"
          } ],
          "variables" : [ ],
          "id" : "61101459-cd9c-44dc-ab23-ec5f509c8aa1",
          "code" : "DgMomFgmHfHcXhZ_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "焊缝焊材消耗列表_frm",
          "eapiId" : "1a47be64-56c6-44e3-8e38-df50525e8460",
          "eapiCode" : "DgMomFgmHfHcXhZ_frm",
          "eapiName" : "焊缝焊材消耗列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DgMomFgmHfHcXhZ_state_machine",
          "name" : "焊缝焊材消耗列表_frm",
          "uri" : "1bbd63c3-3e22-48a0-93ab-66e2ac5fdbc7",
          "code" : "DgMomFgmHfHcXhZ_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊缝焊材消耗信息BE",
          "fields" : [ ],
          "stateMachine" : "DgMomFgmHfHcXhZ_state_machine",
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
          "name" : "焊缝焊材消耗信息BE",
          "fields" : [ {
            "type" : "Form",
            "id" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
            "fieldName" : "ssbjdh",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件图号"
            }
          }, {
            "type" : "Form",
            "id" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
            "fieldName" : "ssbjbb",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件版本"
            }
          }, {
            "type" : "Form",
            "id" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
            "fieldName" : "ljqdth",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件图号"
            }
          }, {
            "type" : "Form",
            "id" : "ad9ad8f1-62a2-4c43-8f30-7be37bce2829",
            "fieldName" : "ljqdmc",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件名称"
            }
          }, {
            "type" : "Form",
            "id" : "e8ebfabb-d868-4dad-a83e-5142d3d87359",
            "fieldName" : "xh",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "记录序号"
            }
          }, {
            "type" : "Form",
            "id" : "14a2f1e2-f485-4969-bb21-5c69878c8b3f",
            "fieldName" : "bh",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2561eadd-e919-4668-91bc-fab49b7b2e4f",
            "fieldName" : "hfbm",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2f8b9868-6c18-4e84-9c0a-e98368c6901d",
            "fieldName" : "ljth1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件序号1"
            }
          }, {
            "type" : "Form",
            "id" : "4a097eab-5f58-46c1-9256-2e9c2c62aefb",
            "fieldName" : "ljth2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件序号2"
            }
          }, {
            "type" : "Form",
            "id" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
            "fieldName" : "hjff",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
            "fieldName" : "hflx",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "abf52734-fdfe-4dcd-af38-c2042f11c0f4",
            "fieldName" : "hcmc",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0fdbff04-b246-4aff-976d-655748d068de",
            "fieldName" : "hcph",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "559eed77-d655-44bc-9c54-22b05dcb1580",
            "fieldName" : "hcgg",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "80b41a46-6e51-4a7d-b7e4-f5adf0c85742",
            "fieldName" : "hcde",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ff649227-f8cf-496f-92af-0b5b80738638",
            "fieldName" : "cj",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ed9973ae-c5ac-45b7-8401-5c180ceeef23",
            "fieldName" : "wjmc",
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
              "value" : "Filter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "root-component"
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
                  "id" : "ec806da2-c3c9-4a53-8ab9-2a64261f05ca",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "ec806da2-c3c9-4a53-8ab9-2a64261f05ca",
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
                  "id" : "ba4bd08c-1d09-489f-9a93-8fa7fc52e416",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "ba4bd08c-1d09-489f-9a93-8fa7fc52e416",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "a8143fad-6510-49fc-ba46-6e6d9a99b881",
                  "labelCode" : "Bjguid",
                  "code" : "Bjguid",
                  "name" : "部件guid",
                  "control" : {
                    "id" : "a8143fad-6510-49fc-ba46-6e6d9a99b881",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "48ac6642-4c29-4f45-a26a-a35e246e5316",
                  "labelCode" : "Fileguid",
                  "code" : "Fileguid",
                  "name" : "capp工艺文件guid",
                  "control" : {
                    "id" : "48ac6642-4c29-4f45-a26a-a35e246e5316",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ace5ac76-c4d2-4141-a285-c4e5002425a2",
                  "labelCode" : "Fileid",
                  "code" : "Fileid",
                  "name" : "capp工艺文件id",
                  "control" : {
                    "id" : "ace5ac76-c4d2-4141-a285-c4e5002425a2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ab89cf48-2eaf-4126-a004-378682cbe24d",
                  "labelCode" : "Code",
                  "code" : "Code",
                  "name" : "capp工艺文件代号",
                  "control" : {
                    "id" : "ab89cf48-2eaf-4126-a004-378682cbe24d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "da9671c7-17bf-4d82-9b33-31557fc9de93",
                  "labelCode" : "Capprevision",
                  "code" : "Capprevision",
                  "name" : "capp工艺文件版本",
                  "control" : {
                    "id" : "da9671c7-17bf-4d82-9b33-31557fc9de93",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35374d66-330e-4e4e-984f-a5c577666d12",
                  "labelCode" : "Ssljguid",
                  "code" : "Ssljguid",
                  "name" : "所属零件guid",
                  "control" : {
                    "id" : "35374d66-330e-4e4e-984f-a5c577666d12",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0f35088b-c9f7-4ed1-a530-9e705bc9c7cc",
                  "labelCode" : "Ssljdh",
                  "code" : "Ssljdh",
                  "name" : "所属零件代号",
                  "control" : {
                    "id" : "0f35088b-c9f7-4ed1-a530-9e705bc9c7cc",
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
                  "id" : "22392c11-0856-4acf-9432-7130efb8df6b",
                  "labelCode" : "Ssljbb",
                  "code" : "Ssljbb",
                  "name" : "所属零件版本",
                  "control" : {
                    "id" : "22392c11-0856-4acf-9432-7130efb8df6b",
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
                  "id" : "6e6ce7b5-5bc9-4f7a-8e5a-c11315fc0a41",
                  "labelCode" : "Ssbjguid",
                  "code" : "Ssbjguid",
                  "name" : "所属部件guid",
                  "control" : {
                    "id" : "6e6ce7b5-5bc9-4f7a-8e5a-c11315fc0a41",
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
                  "id" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
                  "labelCode" : "Ssbjdh",
                  "code" : "Ssbjdh",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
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
                  "id" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
                  "labelCode" : "Ssbjbb",
                  "code" : "Ssbjbb",
                  "name" : "部件版本",
                  "control" : {
                    "id" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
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
                  "id" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
                  "labelCode" : "Ljqdth",
                  "code" : "Ljqdth",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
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
                  "id" : "ad9ad8f1-62a2-4c43-8f30-7be37bce2829",
                  "labelCode" : "Ljqdmc",
                  "code" : "Ljqdmc",
                  "name" : "零件清单名称",
                  "control" : {
                    "id" : "ad9ad8f1-62a2-4c43-8f30-7be37bce2829",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "caf55ad3-4088-41ec-bad2-738f599393df",
                  "labelCode" : "Bb",
                  "code" : "Bb",
                  "name" : "版本111111",
                  "control" : {
                    "id" : "caf55ad3-4088-41ec-bad2-738f599393df",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7383b42b-01ce-4584-9ad3-706fed11ba42",
                  "labelCode" : "Xdh",
                  "code" : "Xdh",
                  "name" : "修订号",
                  "control" : {
                    "id" : "7383b42b-01ce-4584-9ad3-706fed11ba42",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e8ebfabb-d868-4dad-a83e-5142d3d87359",
                  "labelCode" : "Xh",
                  "code" : "Xh",
                  "name" : "序号",
                  "control" : {
                    "id" : "e8ebfabb-d868-4dad-a83e-5142d3d87359",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "14a2f1e2-f485-4969-bb21-5c69878c8b3f",
                  "labelCode" : "Bh",
                  "code" : "Bh",
                  "name" : "编号",
                  "control" : {
                    "id" : "14a2f1e2-f485-4969-bb21-5c69878c8b3f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2561eadd-e919-4668-91bc-fab49b7b2e4f",
                  "labelCode" : "Hfbm",
                  "code" : "Hfbm",
                  "name" : "焊缝编码",
                  "control" : {
                    "id" : "2561eadd-e919-4668-91bc-fab49b7b2e4f",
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
                  "id" : "2f8b9868-6c18-4e84-9c0a-e98368c6901d",
                  "labelCode" : "Ljth1",
                  "code" : "Ljth1",
                  "name" : "零件图号1",
                  "control" : {
                    "id" : "2f8b9868-6c18-4e84-9c0a-e98368c6901d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4a097eab-5f58-46c1-9256-2e9c2c62aefb",
                  "labelCode" : "Ljth2",
                  "code" : "Ljth2",
                  "name" : "零件图号2",
                  "control" : {
                    "id" : "4a097eab-5f58-46c1-9256-2e9c2c62aefb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                  "labelCode" : "Hjff",
                  "code" : "Hjff",
                  "name" : "焊接方法",
                  "control" : {
                    "id" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                  "labelCode" : "Hflx",
                  "code" : "Hflx",
                  "name" : "焊缝类型",
                  "control" : {
                    "id" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "abf52734-fdfe-4dcd-af38-c2042f11c0f4",
                  "labelCode" : "Hcmc",
                  "code" : "Hcmc",
                  "name" : "焊材名称",
                  "control" : {
                    "id" : "abf52734-fdfe-4dcd-af38-c2042f11c0f4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0fdbff04-b246-4aff-976d-655748d068de",
                  "labelCode" : "Hcph",
                  "code" : "Hcph",
                  "name" : "焊材牌号",
                  "control" : {
                    "id" : "0fdbff04-b246-4aff-976d-655748d068de",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "559eed77-d655-44bc-9c54-22b05dcb1580",
                  "labelCode" : "Hcgg",
                  "code" : "Hcgg",
                  "name" : "焊材规格",
                  "control" : {
                    "id" : "559eed77-d655-44bc-9c54-22b05dcb1580",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "80b41a46-6e51-4a7d-b7e4-f5adf0c85742",
                  "labelCode" : "Hcde",
                  "code" : "Hcde",
                  "name" : "焊材定额",
                  "control" : {
                    "id" : "80b41a46-6e51-4a7d-b7e4-f5adf0c85742",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ff649227-f8cf-496f-92af-0b5b80738638",
                  "labelCode" : "Cj",
                  "code" : "Cj",
                  "name" : "车间",
                  "control" : {
                    "id" : "ff649227-f8cf-496f-92af-0b5b80738638",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ed9973ae-c5ac-45b7-8401-5c180ceeef23",
                  "labelCode" : "Wjmc",
                  "code" : "Wjmc",
                  "name" : "文件名称",
                  "control" : {
                    "id" : "ed9973ae-c5ac-45b7-8401-5c180ceeef23",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1deea233-056f-4800-8bd7-e8dcdcd1b48f",
                  "labelCode" : "CreateUser",
                  "code" : "CreateUser",
                  "name" : "创建人",
                  "control" : {
                    "id" : "1deea233-056f-4800-8bd7-e8dcdcd1b48f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5b931fd9-2400-400a-927b-2d850fffcfc7",
                  "labelCode" : "CreateDate",
                  "code" : "CreateDate",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "5b931fd9-2400-400a-927b-2d850fffcfc7",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "dad4d497-d44d-4d0e-a461-5a71f5dc621c",
                  "labelCode" : "ModifyUser",
                  "code" : "ModifyUser",
                  "name" : "修改人",
                  "control" : {
                    "id" : "dad4d497-d44d-4d0e-a461-5a71f5dc621c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f8865d77-fb02-4136-90b9-7d7f0fd86ed0",
                  "labelCode" : "ModifyDate",
                  "code" : "ModifyDate",
                  "name" : "修改时间",
                  "control" : {
                    "id" : "f8865d77-fb02-4136-90b9-7d7f0fd86ed0",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "f4bdf507-a9ad-4a36-a75f-870b8d97fb1d",
                  "labelCode" : "MomBy1",
                  "code" : "MomBy1",
                  "name" : "备用字段1",
                  "control" : {
                    "id" : "f4bdf507-a9ad-4a36-a75f-870b8d97fb1d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fcd515e2-8a8b-4802-9ff7-df10e6c266dc",
                  "labelCode" : "MomBy2",
                  "code" : "MomBy2",
                  "name" : "备用字段2",
                  "control" : {
                    "id" : "fcd515e2-8a8b-4802-9ff7-df10e6c266dc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d96f6ae4-f0c7-4829-a1dd-195815cd5a60",
                  "labelCode" : "MomBy3",
                  "code" : "MomBy3",
                  "name" : "备用字段3",
                  "control" : {
                    "id" : "d96f6ae4-f0c7-4829-a1dd-195815cd5a60",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f92d9723-0ff0-4267-8305-be7bda407f0d",
                  "labelCode" : "MomBy4",
                  "code" : "MomBy4",
                  "name" : "备用字段4",
                  "control" : {
                    "id" : "f92d9723-0ff0-4267-8305-be7bda407f0d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2ca2dc3e-61ea-46f3-a70e-a6d4ea07e5fd",
                  "labelCode" : "MomBy5",
                  "code" : "MomBy5",
                  "name" : "备用字段5",
                  "control" : {
                    "id" : "2ca2dc3e-61ea-46f3-a70e-a6d4ea07e5fd",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "694821b6-5d22-465d-ad96-fd27c5e68cf7",
                  "labelCode" : "MomBy6",
                  "code" : "MomBy6",
                  "name" : "备用字段6",
                  "control" : {
                    "id" : "694821b6-5d22-465d-ad96-fd27c5e68cf7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "86b4b372-edec-4855-bcbd-387af0dbe672",
                  "labelCode" : "MomBy7",
                  "code" : "MomBy7",
                  "name" : "备用字段7",
                  "control" : {
                    "id" : "86b4b372-edec-4855-bcbd-387af0dbe672",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "281a8022-ca88-446f-affa-a82fc1ba8a2c",
                  "labelCode" : "MomBy8",
                  "code" : "MomBy8",
                  "name" : "备用字段8",
                  "control" : {
                    "id" : "281a8022-ca88-446f-affa-a82fc1ba8a2c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e628b58a-274e-4fef-969d-83caeaed4281",
                  "labelCode" : "MomBy9",
                  "code" : "MomBy9",
                  "name" : "备用字段9",
                  "control" : {
                    "id" : "e628b58a-274e-4fef-969d-83caeaed4281",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1f9735ca-e91f-40bc-859b-aaa439fc5c55",
                  "labelCode" : "MomBy10",
                  "code" : "MomBy10",
                  "name" : "备用字段10",
                  "control" : {
                    "id" : "1f9735ca-e91f-40bc-859b-aaa439fc5c55",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "89c5afae-7d43-4ab2-bf38-697fbf67b994",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "89c5afae-7d43-4ab2-bf38-697fbf67b994",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "2",
                    "enumValues" : [ {
                      "value" : true,
                      "name" : "true"
                    }, {
                      "value" : false,
                      "name" : "false"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null
                  }
                }, {
                  "id" : "1c9cbc80-4d82-40e9-80ba-a7448917c75b",
                  "labelCode" : "Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "1c9cbc80-4d82-40e9-80ba-a7448917c75b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
                  "labelCode" : "Ssbjdh",
                  "code" : "Ssbjdh",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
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
                  "id" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
                  "labelCode" : "Ssbjbb",
                  "code" : "Ssbjbb",
                  "name" : "部件版本",
                  "control" : {
                    "id" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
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
                  "id" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
                  "labelCode" : "Ljqdth",
                  "code" : "Ljqdth",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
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
                  "id" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                  "labelCode" : "Hflx",
                  "code" : "Hflx",
                  "name" : "焊缝类型",
                  "control" : {
                    "id" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                  "labelCode" : "Hjff",
                  "code" : "Hjff",
                  "name" : "焊接方法",
                  "control" : {
                    "id" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "DgMomFgmHfHcXhZ",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "Filter1",
                "isControlInline" : true,
                "visible" : true,
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'焊缝焊材消耗列表'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false
                }, {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-7 f-toolbar"
                  },
                  "size" : null,
                  "items" : [ ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false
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
              "isScrollspyContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false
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
              "dataSource" : "dgMomFgmHfHcXhs",
              "fields" : [ {
                "id" : "ssbjdh_b0901077_2g31",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "ssbjdh",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "ssbjdh",
                  "field" : "b0901077-ab0b-40c8-9bfa-4a40388e68aa",
                  "fullPath" : "Ssbjdh"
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
                  "type" : "custom",
                  "customFormat" : "(value, rowData) => {\r\n    if (value!=null){\r\n         return value.split(\"/\")[0];\r\n    }\r\n    return value;\r\n  }"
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
                "id" : "ssbjbb_dd6157c8_clwj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件版本",
                "captionTemplate" : null,
                "dataField" : "ssbjbb",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "ssbjbb",
                  "field" : "dd6157c8-a181-4ee7-b664-7f113cefe2e9",
                  "fullPath" : "Ssbjbb"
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
              }, {
                "id" : "ljqdth_7f7f2bc4_x4md",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "ljqdth",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "ljqdth",
                  "field" : "7f7f2bc4-0b3e-4c6b-aa49-6e8b2816ab13",
                  "fullPath" : "Ljqdth"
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
              }, {
                "id" : "ljqdmc_ad9ad8f1_ko5l",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "ljqdmc",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "ljqdmc",
                  "field" : "ad9ad8f1-62a2-4c43-8f30-7be37bce2829",
                  "fullPath" : "Ljqdmc"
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
              }, {
                "id" : "hfbm_2561eadd_dfjm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝编码",
                "captionTemplate" : null,
                "dataField" : "hfbm",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hfbm",
                  "field" : "2561eadd-e919-4668-91bc-fab49b7b2e4f",
                  "fullPath" : "Hfbm"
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
              }, {
                "id" : "ljth1_2f8b9868_r7lb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件序号1",
                "captionTemplate" : null,
                "dataField" : "ljth1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "ljth1",
                  "field" : "2f8b9868-6c18-4e84-9c0a-e98368c6901d",
                  "fullPath" : "Ljth1"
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
              }, {
                "id" : "ljth2_4a097eab_5alf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件序号2",
                "captionTemplate" : null,
                "dataField" : "ljth2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "ljth2",
                  "field" : "4a097eab-5f58-46c1-9256-2e9c2c62aefb",
                  "fullPath" : "Ljth2"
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
              }, {
                "id" : "hjff_227ac4ad_b9vd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊接方法",
                "captionTemplate" : null,
                "dataField" : "hjff",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hjff",
                  "field" : "227ac4ad-fcc7-4826-9494-51e21a1a18df",
                  "fullPath" : "Hjff"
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
              }, {
                "id" : "hflx_77c01b5a_k4i5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝类型",
                "captionTemplate" : null,
                "dataField" : "hflx",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hflx",
                  "field" : "77c01b5a-0225-45e2-a673-421a49ae8cf5",
                  "fullPath" : "Hflx"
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
              }, {
                "id" : "hcmc_abf52734_2gqr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材名称",
                "captionTemplate" : null,
                "dataField" : "hcmc",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hcmc",
                  "field" : "abf52734-fdfe-4dcd-af38-c2042f11c0f4",
                  "fullPath" : "Hcmc"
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
              }, {
                "id" : "hcph_0fdbff04_5bxv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材牌号",
                "captionTemplate" : null,
                "dataField" : "hcph",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hcph",
                  "field" : "0fdbff04-b246-4aff-976d-655748d068de",
                  "fullPath" : "Hcph"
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
              }, {
                "id" : "hcgg_559eed77_7yfy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材规格",
                "captionTemplate" : null,
                "dataField" : "hcgg",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hcgg",
                  "field" : "559eed77-d655-44bc-9c54-22b05dcb1580",
                  "fullPath" : "Hcgg"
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
              }, {
                "id" : "hcde_80b41a46_c08w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材定额",
                "captionTemplate" : null,
                "dataField" : "hcde",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "hcde",
                  "field" : "80b41a46-6e51-4a7d-b7e4-f5adf0c85742",
                  "fullPath" : "Hcde"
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
              }, {
                "id" : "wjmc_ed9973ae_38ck",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "文件名称",
                "captionTemplate" : null,
                "dataField" : "wjmc",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "wjmc",
                  "field" : "ed9973ae-c5ac-45b7-8401-5c180ceeef23",
                  "fullPath" : "Wjmc"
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
              }, {
                "id" : "xh_e8ebfabb_1rwv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "记录序号",
                "captionTemplate" : null,
                "dataField" : "xh",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "xh",
                  "field" : "e8ebfabb-d868-4dad-a83e-5142d3d87359",
                  "fullPath" : "Xh"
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
              }, {
                "id" : "cj_ff649227_3c79",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "车间",
                "captionTemplate" : null,
                "dataField" : "cj",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "cj",
                  "field" : "ff649227-f8cf-496f-92af-0b5b80738638",
                  "fullPath" : "Cj"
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
              }, {
                "id" : "bh_14a2f1e2_6wf7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "编号",
                "captionTemplate" : null,
                "dataField" : "bh",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "bh",
                  "field" : "14a2f1e2-f485-4969-bb21-5c69878c8b3f",
                  "fullPath" : "Bh"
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
              "showPageSize" : true,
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
        "projectName" : "bo-dgmomglfgmhfhcxxhcxh-front",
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
        "metadataId" : "8a477b55-2e3a-466d-9a71-bae7f3aef4eb",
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
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
                  "value" : "root-component"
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
                  "value" : "root-component"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}