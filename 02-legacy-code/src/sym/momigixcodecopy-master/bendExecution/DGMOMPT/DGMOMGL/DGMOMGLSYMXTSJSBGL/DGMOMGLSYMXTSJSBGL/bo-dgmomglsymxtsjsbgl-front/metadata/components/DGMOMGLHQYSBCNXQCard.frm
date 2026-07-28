{
  "Header" : {
    "Code" : "DGMOMGLHQYSBCNXQCard",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
    "CertId" : null,
    "Name" : "设备产能详情维护",
    "FileName" : "DGMOMGLHQYSBCNXQCard.frm",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "eb471df1-95e2-4cba-b914-b65a01d9afd9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "707a45fb-032e-4d90-9e19-e05d55bfde27",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
      "Code" : "DGMOMGLHQYSBCNXQCard.frm",
      "Name" : "DGMOMGLHQYSBCNXQCard.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYSBCNXQCard",
        "code" : "DGMOMGLHQYSBCNXQCard",
        "name" : "设备产能详情维护",
        "caption" : "设备产能详情维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-15T06:00:04.743Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "name" : "设备产能详情维护_frm",
          "id" : "cf477aa3-8b63-483e-ace3-ad048703c1f9",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "entities" : [ {
            "name" : "设备产能详情",
            "id" : "486a6719-63c9-4e41-ab35-818e0dad61af",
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
                "name" : "ID",
                "id" : "fbe0004a-41d1-4751-aa6b-c711c982ecd7",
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
                "originalId" : "fbe0004a-41d1-4751-aa6b-c711c982ecd7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "上级对象主键",
                "id" : "4117316b-e514-4adc-9a41-595967ed431d",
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
                "originalId" : "4117316b-e514-4adc-9a41-595967ed431d"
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
                "id" : "f476b6ee-f933-4f32-8d96-3717bde7ac5a",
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
                "originalId" : "f476b6ee-f933-4f32-8d96-3717bde7ac5a"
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
                "id" : "285cd982-5cb8-47c9-a5c3-f1d41523971b",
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
                "originalId" : "285cd982-5cb8-47c9-a5c3-f1d41523971b"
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
                "id" : "da3aa821-d674-4070-bec9-25cbe2551a91",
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
                "originalId" : "da3aa821-d674-4070-bec9-25cbe2551a91"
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
                "id" : "b8bed707-5907-4699-a5fb-a255cd0626aa",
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
                "originalId" : "b8bed707-5907-4699-a5fb-a255cd0626aa"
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
                "id" : "e377a112-9548-49b8-92dd-bb9859f09f64",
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
                "originalId" : "e377a112-9548-49b8-92dd-bb9859f09f64"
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
                "id" : "fd996985-6124-480b-8319-d12d4d133c2e",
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
                "originalId" : "fd996985-6124-480b-8319-d12d4d133c2e"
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
                "id" : "7b6251fb-ffdc-40c8-8d59-112b5062daf2",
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
                "originalId" : "7b6251fb-ffdc-40c8-8d59-112b5062daf2"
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
                "id" : "fe3b44b5-e008-439e-a5bd-744a057d18cc",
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
                "originalId" : "fe3b44b5-e008-439e-a5bd-744a057d18cc"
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
                "id" : "3f579a9c-a536-438a-8a99-4cf22d6afc08",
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
                "originalId" : "3f579a9c-a536-438a-8a99-4cf22d6afc08"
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
                "id" : "ad52bc6f-a925-4b91-867a-a92fa486d2e7",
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
                "originalId" : "ad52bc6f-a925-4b91-867a-a92fa486d2e7"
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
                "id" : "2e38df15-76c3-4499-b73d-a5877a10d439",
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
                "originalId" : "2e38df15-76c3-4499-b73d-a5877a10d439"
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
                "id" : "affb21e2-8164-498b-af88-ebb3568be8d5",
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
                "originalId" : "affb21e2-8164-498b-af88-ebb3568be8d5"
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
                "id" : "4c6a6fa0-8b1f-472c-9790-1351af557f8b",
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
                "originalId" : "4c6a6fa0-8b1f-472c-9790-1351af557f8b"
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
                "id" : "c71955ff-aba3-4a7b-b8b9-0912935617cb",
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
                "originalId" : "c71955ff-aba3-4a7b-b8b9-0912935617cb"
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
                "id" : "c624e07c-8184-4234-a1e1-5bd04ece21ef",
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
                "originalId" : "c624e07c-8184-4234-a1e1-5bd04ece21ef"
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
                "id" : "535be5cc-2038-4ea9-8f9e-a1e6a63b277c",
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
                "originalId" : "535be5cc-2038-4ea9-8f9e-a1e6a63b277c"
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
                "id" : "d6049fe6-a586-409f-a083-8e0b49cc7338",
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
                "originalId" : "d6049fe6-a586-409f-a083-8e0b49cc7338"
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
                "id" : "f7307cd9-7ca6-4858-bea9-242e9f8313e9",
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
                "originalId" : "f7307cd9-7ca6-4858-bea9-242e9f8313e9"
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
                "id" : "56412323-c9e5-445a-8cf0-8fb939631650",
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
                "originalId" : "56412323-c9e5-445a-8cf0-8fb939631650"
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
                "id" : "65120bbc-f51f-4f94-ba43-6ca5e09f0c12",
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
                "originalId" : "65120bbc-f51f-4f94-ba43-6ca5e09f0c12"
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
                "id" : "c8e97aad-9ff1-4a60-adbe-e12cc498c8fa",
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
                "originalId" : "c8e97aad-9ff1-4a60-adbe-e12cc498c8fa"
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
                "id" : "dd929eb7-29d9-4779-9755-8215fbb11ba5",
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
                "originalId" : "dd929eb7-29d9-4779-9755-8215fbb11ba5"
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
                "id" : "7e914d2f-4899-4e9e-9497-0919cd556929",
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
                "originalId" : "7e914d2f-4899-4e9e-9497-0919cd556929"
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
                "id" : "b173beb4-b96d-4969-80c1-d23b66f3db5c",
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
                "originalId" : "b173beb4-b96d-4969-80c1-d23b66f3db5c"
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
                "id" : "f31d5d9c-f0b5-4bbc-8837-bde4361dbedb",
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
                "originalId" : "f31d5d9c-f0b5-4bbc-8837-bde4361dbedb"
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
                "id" : "01a099b7-8ac4-49f6-b054-18b918394e0e",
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
                "originalId" : "01a099b7-8ac4-49f6-b054-18b918394e0e"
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
                "id" : "2811bd8e-6227-44ed-b0f9-b559ff191fde",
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
                "originalId" : "2811bd8e-6227-44ed-b0f9-b559ff191fde"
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
                "id" : "617f36c3-43e2-4034-8543-a1584043037a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWalkThickness1UP",
                "bindingPath" : "momWalkThickness1UP",
                "bindingField" : "momWalkThickness1UP",
                "originalId" : "617f36c3-43e2-4034-8543-a1584043037a",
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
                "id" : "7caec150-a9f2-41cf-8c2b-df3ecd3201e9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWalkThickness2UP",
                "bindingPath" : "momWalkThickness2UP",
                "bindingField" : "momWalkThickness2UP",
                "originalId" : "7caec150-a9f2-41cf-8c2b-df3ecd3201e9",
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
                "id" : "b2d66cb8-9e7c-458d-9d8d-49bd276850c9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDiameter1UP",
                "bindingPath" : "momDiameter1UP",
                "bindingField" : "momDiameter1UP",
                "originalId" : "b2d66cb8-9e7c-458d-9d8d-49bd276850c9",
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
                "id" : "2d06cc2c-8a89-49f0-8c45-c3fafe458472",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDiameter2UP",
                "bindingPath" : "momDiameter2UP",
                "bindingField" : "momDiameter2UP",
                "originalId" : "2d06cc2c-8a89-49f0-8c45-c3fafe458472",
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
                "id" : "3e58b40d-6fad-4fde-888e-8920c81a20fe",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTactTimeUP",
                "bindingPath" : "momTactTimeUP",
                "bindingField" : "momTactTimeUP",
                "originalId" : "3e58b40d-6fad-4fde-888e-8920c81a20fe",
                "label" : "momTactTimeUP",
                "code" : "MomTactTimeUP"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "批量删除",
                "id" : "4331dd2b-5df7-430a-8f8d-1fdc573a5984",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomBYY11",
                "label" : "momBYY11",
                "originalId" : "4331dd2b-5df7-430a-8f8d-1fdc573a5984",
                "code" : "MomBYY11",
                "bindingField" : "momBYY11",
                "bindingPath" : "momBYY11"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "长度上限1",
                "id" : "f8409be9-09e9-4521-9dea-33154758b9fd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaximumlen1",
                "label" : "momMaximumlen1",
                "originalId" : "f8409be9-09e9-4521-9dea-33154758b9fd",
                "code" : "MomMaximumlen1",
                "bindingPath" : "momMaximumlen1",
                "bindingField" : "momMaximumlen1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "长度上限2",
                "id" : "13cb6ef3-0701-4b70-aaa6-5f88d6715edd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaximumlen2",
                "label" : "momMaximumlen2",
                "originalId" : "13cb6ef3-0701-4b70-aaa6-5f88d6715edd",
                "code" : "MomMaximumlen2",
                "bindingPath" : "momMaximumlen2",
                "bindingField" : "momMaximumlen2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "长度下限1",
                "id" : "2c7308eb-a2b4-46aa-8cc2-1c8c938508aa",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMinimumlen1",
                "label" : "momMinimumlen1",
                "originalId" : "2c7308eb-a2b4-46aa-8cc2-1c8c938508aa",
                "code" : "MomMinimumlen1",
                "bindingPath" : "momMinimumlen1",
                "bindingField" : "momMinimumlen1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "长度下限2",
                "id" : "84772be2-c7d3-4d12-be53-6053df9d9531",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMinimumlen2",
                "label" : "momMinimumlen2",
                "originalId" : "84772be2-c7d3-4d12-be53-6053df9d9531",
                "code" : "MomMinimumlen2",
                "bindingPath" : "momMinimumlen2",
                "bindingField" : "momMinimumlen2"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMHQYCNXQBe",
              "displayName" : "设备产能详情"
            },
            "code" : "DGMOMHQYCNXQBe",
            "label" : "dgmomhqycnxqBes"
          } ],
          "code" : "DGMOMGLHQYSBCNXQCard_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYSBCNXQCard_frm",
          "eapiId" : "851eb9d2-bc1f-43da-b47c-b9aa236c1c12",
          "eapiCode" : "DGMOMGLHQYSBCNXQCard_frm",
          "eapiName" : "设备产能详情维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYSBCNXQCard_state_machine",
          "name" : "设备产能详情维护_frm",
          "uri" : "9a56033c-6ca5-449d-8eca-ec1af5fae84a",
          "code" : "DGMOMGLHQYSBCNXQCard_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "设备产能详情",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYSBCNXQCard_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "加载",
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
            "name" : "加载并新增",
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
            "name" : "加载并查看",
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
            "name" : "加载并编辑",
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
            "name" : "新增数据",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑数据",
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
            "name" : "保存数据",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "name" : "ChangeItem",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/root-component/id}",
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
            "name" : "ChangeItem2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/root-component/id}",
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
            "id" : "f7c2a360-9229-48b7-be16-52b91a998c0c",
            "code" : "rootviewmodelinitData2",
            "name" : "自定义加载2",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "initData",
            "cmpId" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "7a3570ea-0c64-4a2e-b9a9-635baa30ac1b",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d4e00e4-34ca-4ce5-bb2d-83298fbcc4af",
            "code" : "rootviewmodelSaveAndClose1",
            "name" : "保存并关闭1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            } ],
            "handlerName" : "SaveAndClose",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c9f5d81f-7b3d-4f8e-9e6e-21b86f919817",
            "code" : "rootviewmodelbeforeSave1",
            "name" : "保存前赋值状态1",
            "params" : [ ],
            "handlerName" : "beforeSave",
            "cmpId" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : true
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "设备产能详情",
          "fields" : [ {
            "type" : "Form",
            "id" : "f476b6ee-f933-4f32-8d96-3717bde7ac5a",
            "fieldName" : "mominfoCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "设备编码",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "285cd982-5cb8-47c9-a5c3-f1d41523971b",
            "fieldName" : "momInfoName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "da3aa821-d674-4070-bec9-25cbe2551a91",
            "fieldName" : "momInfoMaterial1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momInfoMaterial1",
                  "displayName" : "设备材质1帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momInfoMaterial1",
                "displayType" : "List",
                "mapFields" : "{'momInfoMaterial1':'momInfoMaterial1'}",
                "helpId" : "2b02e774-0ee5-4c78-bc1e-d173c9169ed1"
              },
              "name" : "材质1",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "b8bed707-5907-4699-a5fb-a255cd0626aa",
            "fieldName" : "momInfoMaterial12",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momInfoMaterial12",
                  "displayName" : "设备材质2帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momInfoMaterial2",
                "displayType" : "List",
                "mapFields" : "{'momInfoMaterial2':'momInfoMaterial12'}",
                "helpId" : "8733ac3b-51bd-4394-a503-8fb013c56afa"
              },
              "name" : "材质2",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "e377a112-9548-49b8-92dd-bb9859f09f64",
            "fieldName" : "momWalkThickness1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "壁厚下限1"
            }
          }, {
            "type" : "Form",
            "id" : "fd996985-6124-480b-8319-d12d4d133c2e",
            "fieldName" : "momWalkThickness2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "壁厚下限2"
            }
          }, {
            "type" : "Form",
            "id" : "7b6251fb-ffdc-40c8-8d59-112b5062daf2",
            "fieldName" : "momDiameter1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "直径下限1"
            }
          }, {
            "type" : "Form",
            "id" : "fe3b44b5-e008-439e-a5bd-744a057d18cc",
            "fieldName" : "momDiameter2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "直径下限2"
            }
          }, {
            "type" : "Form",
            "id" : "3f579a9c-a536-438a-8a99-4cf22d6afc08",
            "fieldName" : "momBendingRa",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ad52bc6f-a925-4b91-867a-a92fa486d2e7",
            "fieldName" : "momBendingAn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2e38df15-76c3-4499-b73d-a5877a10d439",
            "fieldName" : "momStatisticalDi",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momStatisticalDi",
                  "displayName" : "设备节拍维度帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momStatisticalDi",
                "displayType" : "List",
                "mapFields" : "{'momStatisticalDi':'momStatisticalDi'}",
                "helpId" : "370923a8-bfe3-45a9-8244-9536bca9625d"
              },
              "name" : "节拍维度",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "affb21e2-8164-498b-af88-ebb3568be8d5",
            "fieldName" : "momTactTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "节拍上下限下限"
            }
          }, {
            "type" : "Form",
            "id" : "2811bd8e-6227-44ed-b0f9-b559ff191fde",
            "fieldName" : "momWorkOrder",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momWorkOrder",
                  "displayName" : "设备工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWorkOrder",
                "displayType" : "List",
                "mapFields" : "{'momWorkOrder':'momWorkOrder'}",
                "helpId" : "703596b5-bd8d-492b-93cf-78cb807011f1"
              },
              "name" : "工序",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "617f36c3-43e2-4034-8543-a1584043037a",
            "fieldName" : "momWalkThickness1UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "壁厚上限1"
            }
          }, {
            "type" : "Form",
            "id" : "7caec150-a9f2-41cf-8c2b-df3ecd3201e9",
            "fieldName" : "momWalkThickness2UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "壁厚上限2"
            }
          }, {
            "type" : "Form",
            "id" : "b2d66cb8-9e7c-458d-9d8d-49bd276850c9",
            "fieldName" : "momDiameter1UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "直径上限1"
            }
          }, {
            "type" : "Form",
            "id" : "2d06cc2c-8a89-49f0-8c45-c3fafe458472",
            "fieldName" : "momDiameter2UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "直径上限2"
            }
          }, {
            "type" : "Form",
            "id" : "3e58b40d-6fad-4fde-888e-8920c81a20fe",
            "fieldName" : "momTactTimeUP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "f8409be9-09e9-4521-9dea-33154758b9fd",
            "fieldName" : "momMaximumlen1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "13cb6ef3-0701-4b70-aaa6-5f88d6715edd",
            "fieldName" : "momMaximumlen2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2c7308eb-a2b4-46aa-8cc2-1c8c938508aa",
            "fieldName" : "momMinimumlen1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "84772be2-c7d3-4d12-be53-6053df9d9531",
            "fieldName" : "momMinimumlen2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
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
                "class" : "f-page-layout"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block",
                  "style" : "width:100%;"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'设备产能详情维护'}}</h4>"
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
                        "click" : "rootviewmodelinitData2",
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
                    "click" : "rootviewmodelbeforeSave1",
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
                    "click" : "Cancel1",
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
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null,
          "name" : "根组件"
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
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "mominfoCode_f476b6ee_9bo0",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "设备编码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "mominfoCode",
                  "field" : "f476b6ee-f933-4f32-8d96-3717bde7ac5a",
                  "fullPath" : "MominfoCode"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "mominfoCode",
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
                "id" : "momStatisticalDi_2e38df15_rg80",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "节拍维度",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momStatisticalDi",
                  "field" : "2e38df15-76c3-4499-b73d-a5877a10d439",
                  "fullPath" : "MomStatisticalDi"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momStatisticalDi",
                  "displayName" : "设备节拍维度帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momStatisticalDi",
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
                "mapFields" : "{'momStatisticalDi':'momStatisticalDi'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 3600,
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
                "tabindex" : 0,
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
                "path" : "momStatisticalDi",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "370923a8-bfe3-45a9-8244-9536bca9625d",
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                }
              }, {
                "id" : "momInfoName_285cd982_fv9e",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "设备名字",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momInfoName",
                  "field" : "285cd982-5cb8-47c9-a5c3-f1d41523971b",
                  "fullPath" : "MomInfoName"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momInfoName",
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
                "id" : "momWorkOrder_2811bd8e_y3vh",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工序",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkOrder",
                  "field" : "2811bd8e-6227-44ed-b0f9-b559ff191fde",
                  "fullPath" : "MomWorkOrder"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momWorkOrder",
                  "displayName" : "设备工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momWorkOrder",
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
                "mapFields" : "{'momWorkOrder':'momWorkOrder'}",
                "lookupStyle" : "popup",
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
                "editable" : false,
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
                "tabindex" : 0,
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
                "path" : "momWorkOrder",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "703596b5-bd8d-492b-93cf-78cb807011f1",
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                }
              }, {
                "id" : "momInfoMaterial1_da3aa821_4ywv",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "材质1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momInfoMaterial1",
                  "field" : "da3aa821-d674-4070-bec9-25cbe2551a91",
                  "fullPath" : "MomInfoMaterial1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momInfoMaterial1",
                  "displayName" : "设备材质1帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momInfoMaterial1",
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
                "mapFields" : "{'momInfoMaterial1':'momInfoMaterial1'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 3600,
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
                "tabindex" : 0,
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
                "path" : "momInfoMaterial1",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "2b02e774-0ee5-4c78-bc1e-d173c9169ed1",
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                }
              }, {
                "id" : "momInfoMaterial12_b8bed707_mh06",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "材质2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momInfoMaterial12",
                  "field" : "b8bed707-5907-4699-a5fb-a255cd0626aa",
                  "fullPath" : "MomInfoMaterial12"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMHQYCNXQBe.momInfoMaterial12",
                  "displayName" : "设备材质2帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momInfoMaterial2",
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
                "mapFields" : "{'momInfoMaterial2':'momInfoMaterial12'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 3600,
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
                "tabindex" : 0,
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
                "path" : "momInfoMaterial12",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "8733ac3b-51bd-4394-a503-8fb013c56afa",
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                }
              }, {
                "id" : "momWalkThickness1UP_617f36c3_l2pw",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "壁厚上限1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness1UP",
                  "field" : "617f36c3-43e2-4034-8543-a1584043037a",
                  "fullPath" : "MomWalkThickness1UP"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "tabindex" : 0,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momWalkThickness1UP",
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
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momWalkThickness1_e377a112_ysco",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "壁厚下限1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness1",
                  "field" : "e377a112-9548-49b8-92dd-bb9859f09f64",
                  "fullPath" : "MomWalkThickness1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momWalkThickness1",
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
                "id" : "momWalkThickness2UP_7caec150_pxc0",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "壁厚上限2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness2UP",
                  "field" : "7caec150-a9f2-41cf-8c2b-df3ecd3201e9",
                  "fullPath" : "MomWalkThickness2UP"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "tabindex" : 0,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momWalkThickness2UP",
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
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momWalkThickness2_fd996985_n6qa",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "壁厚下限2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness2",
                  "field" : "fd996985-6124-480b-8319-d12d4d133c2e",
                  "fullPath" : "MomWalkThickness2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momWalkThickness2",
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
                "id" : "momDiameter1UP_b2d66cb8_hfsn",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "直径上限1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter1UP",
                  "field" : "b2d66cb8-9e7c-458d-9d8d-49bd276850c9",
                  "fullPath" : "MomDiameter1UP"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "tabindex" : 0,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDiameter1UP",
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
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDiameter1_7b6251fb_5mlw",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "直径下限1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter1",
                  "field" : "7b6251fb-ffdc-40c8-8d59-112b5062daf2",
                  "fullPath" : "MomDiameter1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momDiameter1",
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
                "id" : "momDiameter2UP_2d06cc2c_02m4",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "直径上限2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter2UP",
                  "field" : "2d06cc2c-8a89-49f0-8c45-c3fafe458472",
                  "fullPath" : "MomDiameter2UP"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "tabindex" : 0,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDiameter2UP",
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
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momDiameter2_fe3b44b5_c5kd",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "直径下限2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter2",
                  "field" : "fe3b44b5-e008-439e-a5bd-744a057d18cc",
                  "fullPath" : "MomDiameter2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momDiameter2",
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
                "id" : "momBendingRa_3f579a9c_isnx",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "弯曲半径",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momBendingRa",
                  "field" : "3f579a9c-a536-438a-8a99-4cf22d6afc08",
                  "fullPath" : "MomBendingRa"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momBendingRa",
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
                "id" : "momBendingAn_ad52bc6f_gkwy",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "弯曲角度",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momBendingAn",
                  "field" : "ad52bc6f-a925-4b91-867a-a92fa486d2e7",
                  "fullPath" : "MomBendingAn"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momBendingAn",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500
              }, {
                "id" : "momTactTime_affb21e2_hv4k",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "节拍上下限下限",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTactTime",
                  "field" : "affb21e2-8164-498b-af88-ebb3568be8d5",
                  "fullPath" : "MomTactTime"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 3600,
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
                "path" : "momTactTime",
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
                "id" : "momTactTimeUP_3e58b40d_0avw",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "节拍上下限上限",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTactTimeUP",
                  "field" : "3e58b40d-6fad-4fde-888e-8920c81a20fe",
                  "fullPath" : "MomTactTimeUP"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "tabindex" : 0,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momTactTimeUP",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500
              }, {
                "id" : "momMaximumlen1_f8409be9_b8sy",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "长度上限1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaximumlen1",
                  "field" : "f8409be9-09e9-4521-9dea-33154758b9fd",
                  "fullPath" : "MomMaximumlen1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momMaximumlen1",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500
              }, {
                "id" : "momMaximumlen2_13cb6ef3_gh8s",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "长度上限2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaximumlen2",
                  "field" : "13cb6ef3-0701-4b70-aaa6-5f88d6715edd",
                  "fullPath" : "MomMaximumlen2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momMaximumlen2",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500
              }, {
                "id" : "momMinimumlen1_2c7308eb_ddbr",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "长度下限1",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momMinimumlen1",
                  "field" : "2c7308eb-a2b4-46aa-8cc2-1c8c938508aa",
                  "fullPath" : "MomMinimumlen1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momMinimumlen1",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500
              }, {
                "id" : "momMinimumlen2_84772be2_vgag",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "长度下限2",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momMinimumlen2",
                  "field" : "84772be2-c7d3-4d12-be53-6053df9d9531",
                  "fullPath" : "MomMinimumlen2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momMinimumlen2",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500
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
          "afterViewInit" : null,
          "name" : "填报信息组件"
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
            "host" : "0d4e00e4-34ca-4ce5-bb2d-83298fbcc4af",
            "handler" : "SaveAndClose"
          }, {
            "host" : "7b99996f-829e-4534-b34a-6971dc55cfd9",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "name" : "DGMOMGLHQYSBCNXQCard_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "95f081da-9061-4f93-9a09-eb5950666a03",
            "handler" : "initData"
          }, {
            "host" : "f7c2a360-9229-48b7-be16-52b91a998c0c",
            "handler" : "initData"
          }, {
            "host" : "0d2b38fb-d3a9-4117-b3fe-2b0d3c990a2a",
            "handler" : "initData"
          }, {
            "host" : "56ab84e2-bcae-45ea-9fec-4378c1119bd8",
            "handler" : "initData"
          }, {
            "host" : "c6896c84-1e05-4f37-affb-ad9035c33a2e",
            "handler" : "initData"
          }, {
            "host" : "c9f5d81f-7b3d-4f8e-9e6e-21b86f919817",
            "handler" : "beforeSave"
          } ],
          "code" : "DGMOMGLHQYSBCNXQCard_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "7a3570ea-0c64-4a2e-b9a9-635baa30ac1b",
            "handler" : "refresh"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglsymxtsjsbgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "SaveClick",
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
        "metadataId" : "eb471df1-95e2-4cba-b914-b65a01d9afd9",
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
                "id" : "f7c2a360-9229-48b7-be16-52b91a998c0c",
                "label" : "rootviewmodelinitData2",
                "name" : "自定义加载2",
                "handlerName" : "initData",
                "params" : [ {
                  "name" : "action",
                  "shownName" : "迁移动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
                "label" : "DGMOMGLHQYSBCNXQCard_frm_Controller",
                "name" : "设备产能详情维护_frm_Controller"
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
                "name" : "编辑数据",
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
                "id" : "c9f5d81f-7b3d-4f8e-9e6e-21b86f919817",
                "label" : "rootviewmodelbeforeSave1",
                "name" : "保存前赋值状态1",
                "handlerName" : "beforeSave",
                "params" : [ ],
                "cmpId" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b0e8360e-2191-4a94-8ee3-fbad900cb2db",
                "label" : "DGMOMGLHQYSBCNXQCard_frm_Controller",
                "name" : "设备产能详情维护_frm_Controller"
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
                "name" : "加载",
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
        "enableServerSideChangeDetection" : false
      }
    },
    "CreationDate" : null,
    "Id" : "eb471df1-95e2-4cba-b914-b65a01d9afd9"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}