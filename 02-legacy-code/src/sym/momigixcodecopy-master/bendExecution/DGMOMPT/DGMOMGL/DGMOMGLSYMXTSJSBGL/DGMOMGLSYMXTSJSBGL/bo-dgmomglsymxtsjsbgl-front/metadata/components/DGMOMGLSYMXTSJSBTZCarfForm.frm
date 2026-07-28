{
  "Header" : {
    "Code" : "DGMOMGLSYMXTSJSBTZCarfForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
    "CertId" : null,
    "Name" : "设备台账维护表单",
    "FileName" : "DGMOMGLSYMXTSJSBTZCarfForm.frm",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "ef077951-87c5-4d5d-aaa3-b3c5c10712a6",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "f36b78cd-2f48-46f6-ac35-2147820a3555",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
      "Code" : "DGMOMGLSYMXTSJSBTZCarfForm.frm",
      "Name" : "DGMOMGLSYMXTSJSBTZCarfForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "ef077951-87c5-4d5d-aaa3-b3c5c10712a6",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMXTSJSBTZCarfForm",
        "code" : "DGMOMGLSYMXTSJSBTZCarfForm",
        "name" : "设备台账维护表单",
        "caption" : "设备台账维护表单",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-06-13T08:44:47.849Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "sourceType" : "vo",
          "entities" : [ {
            "code" : "DGMOMGLSYMXTSJSBTZ",
            "label" : "dgmomglsymxtsjsbtzs",
            "name" : "设备台账",
            "id" : "ef691e7a-15f6-4dc2-9250-428ca31c384e",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "name" : "设备产能详情",
                "id" : "c4f8ebcc-e94e-4ef8-8b00-73d8e8eeef47",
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
                    "id" : "051328c2-2518-430b-8911-b7c6c0f48c1c",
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
                    "originalId" : "051328c2-2518-430b-8911-b7c6c0f48c1c"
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
                    "id" : "5d106ed9-3693-4540-b109-8eddc5deb386",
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
                    "originalId" : "5d106ed9-3693-4540-b109-8eddc5deb386"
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
                    "id" : "2f1a3652-4fac-4299-b1c7-dbf44c680935",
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
                    "originalId" : "2f1a3652-4fac-4299-b1c7-dbf44c680935"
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
                    "id" : "d5bfce03-f7c5-47a8-a924-f0f71b0d3371",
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
                    "originalId" : "d5bfce03-f7c5-47a8-a924-f0f71b0d3371"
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
                    "id" : "4ee65f08-c45e-4e86-8f84-5bab02e79b1a",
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
                    "originalId" : "4ee65f08-c45e-4e86-8f84-5bab02e79b1a"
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
                    "id" : "0e35e03b-1513-42e0-99c2-6b6b221ccda9",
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
                    "originalId" : "0e35e03b-1513-42e0-99c2-6b6b221ccda9"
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
                    "id" : "2b5347b3-92dc-41f2-9ba5-59440e6778ee",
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
                    "originalId" : "2b5347b3-92dc-41f2-9ba5-59440e6778ee"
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
                    "id" : "dbe94e61-07dc-4e2f-b5ea-93f04a0d64ef",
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
                    "originalId" : "dbe94e61-07dc-4e2f-b5ea-93f04a0d64ef"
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
                    "id" : "9f1f78e4-b719-4451-b529-674bc95d7f9b",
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
                    "originalId" : "9f1f78e4-b719-4451-b529-674bc95d7f9b"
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
                    "id" : "7a210f37-6688-4262-bebb-1837f588253f",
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
                    "originalId" : "7a210f37-6688-4262-bebb-1837f588253f"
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
                    "id" : "3eeb485c-7cef-4dd6-875d-e7ee5c43b2e2",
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
                    "originalId" : "3eeb485c-7cef-4dd6-875d-e7ee5c43b2e2"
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
                    "id" : "6eb0760a-7c17-4a0c-9760-00650430ae6d",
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
                    "originalId" : "6eb0760a-7c17-4a0c-9760-00650430ae6d"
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
                    "id" : "0b4e1613-d344-49b3-b3f0-4050d7905f2f",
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
                    "originalId" : "0b4e1613-d344-49b3-b3f0-4050d7905f2f"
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
                    "id" : "0edbb2cd-c279-42f7-bb48-9491369bc4ac",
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
                    "originalId" : "0edbb2cd-c279-42f7-bb48-9491369bc4ac"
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
                    "id" : "3af0bb8f-65bd-4a6e-8456-319ba29efaea",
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
                    "originalId" : "3af0bb8f-65bd-4a6e-8456-319ba29efaea"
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
                    "id" : "d554fa17-f177-4bd9-91e8-f0a2b535e844",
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
                    "originalId" : "d554fa17-f177-4bd9-91e8-f0a2b535e844"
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
                    "id" : "73748e08-75fe-4b81-aef5-2b22cfd9c1da",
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
                    "originalId" : "73748e08-75fe-4b81-aef5-2b22cfd9c1da"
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
                    "id" : "d148110b-832a-47f3-9e15-89b1c7553a6c",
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
                    "originalId" : "d148110b-832a-47f3-9e15-89b1c7553a6c"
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
                    "id" : "9850d1ed-891f-410a-8204-c35a294ccfaa",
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
                    "originalId" : "9850d1ed-891f-410a-8204-c35a294ccfaa"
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
                    "id" : "6953e283-9180-404e-8e7b-7511ad57dade",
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
                    "originalId" : "6953e283-9180-404e-8e7b-7511ad57dade"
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
                    "id" : "a1caa239-1d26-4f21-8dcb-7f1191f9943b",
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
                    "originalId" : "a1caa239-1d26-4f21-8dcb-7f1191f9943b"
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
                    "id" : "f8f113a1-7cbf-46b9-af0e-93c1b786558b",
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
                    "originalId" : "f8f113a1-7cbf-46b9-af0e-93c1b786558b"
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
                    "id" : "2fe05908-8151-4c0e-b501-902875d1f189",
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
                    "originalId" : "2fe05908-8151-4c0e-b501-902875d1f189"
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
                    "id" : "324c8d0c-81b7-4c67-8519-f405a4d02d67",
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
                    "originalId" : "324c8d0c-81b7-4c67-8519-f405a4d02d67"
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
                    "id" : "f8d2a714-c812-49d6-b7bf-2c2f8484146c",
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
                    "originalId" : "f8d2a714-c812-49d6-b7bf-2c2f8484146c"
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
                    "id" : "a75fc4a2-1ba2-45a5-8c89-bf8572f24920",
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
                    "originalId" : "a75fc4a2-1ba2-45a5-8c89-bf8572f24920"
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
                    "id" : "b64459e0-98bf-4ce4-8718-29211b1a7652",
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
                    "originalId" : "b64459e0-98bf-4ce4-8718-29211b1a7652"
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
                    "id" : "418e7d6b-6d7b-4781-af23-7162040e563a",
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
                    "originalId" : "418e7d6b-6d7b-4781-af23-7162040e563a"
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
                    "id" : "2e6045f1-2cdd-4d98-a948-05828434aaf8",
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
                    "originalId" : "2e6045f1-2cdd-4d98-a948-05828434aaf8"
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
                    "id" : "618b0f82-1d41-4b72-b92f-888a75d6e748",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness1UP",
                    "bindingPath" : "momWalkThickness1UP",
                    "bindingField" : "momWalkThickness1UP",
                    "originalId" : "618b0f82-1d41-4b72-b92f-888a75d6e748",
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
                    "id" : "6ee8a51d-2098-4361-8dfb-041e4ae2c9a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness2UP",
                    "bindingPath" : "momWalkThickness2UP",
                    "bindingField" : "momWalkThickness2UP",
                    "originalId" : "6ee8a51d-2098-4361-8dfb-041e4ae2c9a9",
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
                    "id" : "ad7140c2-5704-4b1d-98ab-3d3d9f66af93",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter1UP",
                    "bindingPath" : "momDiameter1UP",
                    "bindingField" : "momDiameter1UP",
                    "originalId" : "ad7140c2-5704-4b1d-98ab-3d3d9f66af93",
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
                    "id" : "da0f7565-c7a5-4301-b5fe-4db9dccb05d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter2UP",
                    "bindingPath" : "momDiameter2UP",
                    "bindingField" : "momDiameter2UP",
                    "originalId" : "da0f7565-c7a5-4301-b5fe-4db9dccb05d4",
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
                    "id" : "2efe8858-9b44-4151-9696-fa9426e4f4b6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTactTimeUP",
                    "bindingPath" : "momTactTimeUP",
                    "bindingField" : "momTactTimeUP",
                    "originalId" : "2efe8858-9b44-4151-9696-fa9426e4f4b6",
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
                    "id" : "1f29c303-c105-43d2-99bb-5a7791fbabd0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMaximumlen1",
                    "label" : "momMaximumlen1",
                    "originalId" : "1f29c303-c105-43d2-99bb-5a7791fbabd0",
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
                    "id" : "3a08837e-a3e5-4a02-b7c6-15e93bf41b05",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMaximumlen2",
                    "label" : "momMaximumlen2",
                    "originalId" : "3a08837e-a3e5-4a02-b7c6-15e93bf41b05",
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
                    "id" : "1f775edb-fde5-45eb-a00a-3bf20747e99e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMinimumlen1",
                    "label" : "momMinimumlen1",
                    "originalId" : "1f775edb-fde5-45eb-a00a-3bf20747e99e",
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
                    "id" : "eb6caf9e-caba-4a6e-83a1-652d5d2b6910",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMinimumlen2",
                    "label" : "momMinimumlen2",
                    "originalId" : "eb6caf9e-caba-4a6e-83a1-652d5d2b6910",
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
                "id" : "34412e6b-cf29-4094-97ab-c27182a33d33",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "34412e6b-cf29-4094-97ab-c27182a33d33"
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
                "id" : "d3fd9881-abe1-4275-9947-a0223e27b250",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "d3fd9881-abe1-4275-9947-a0223e27b250"
              }, {
                "$type" : "ComplexField",
                "code" : "BillStatus",
                "label" : "billStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "name" : "状态",
                "id" : "ad65a107-338b-4272-87ee-9e57dcb664ba",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateAd65",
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
                    "id" : "ad65a107-0101-468f-ae3f-40c76c0f06b0",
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
                "originalId" : "ad65a107-338b-4272-87ee-9e57dcb664ba"
              }, {
                "$type" : "ComplexField",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "name" : "流程实例",
                "id" : "96231511-3fca-4dd8-908f-282cd3d823ce",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance9623",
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
                    "id" : "96231511-ad8f-4da3-a430-c8a7f2162135",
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
                "originalId" : "96231511-3fca-4dd8-908f-282cd3d823ce"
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
                "id" : "9c20f833-08ee-4921-be8c-d11f80da4023",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentNumber",
                "originalId" : "9c20f833-08ee-4921-be8c-d11f80da4023"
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
                "id" : "cfdb8a32-d200-4bf2-bf48-10de6b76d88b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentName",
                "originalId" : "cfdb8a32-d200-4bf2-bf48-10de6b76d88b"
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
                "id" : "c806a6cc-684a-4247-bf0b-759de85521c3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSpecificationModel",
                "originalId" : "c806a6cc-684a-4247-bf0b-759de85521c3"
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
                "id" : "8365f274-aad9-4163-b014-ef6e71c43689",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTypeNumber",
                "originalId" : "8365f274-aad9-4163-b014-ef6e71c43689"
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
                "id" : "a0b69b13-1d74-4e64-8ed1-c5598f6c3265",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTypeName",
                "originalId" : "a0b69b13-1d74-4e64-8ed1-c5598f6c3265"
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
                "id" : "2445bd6c-ffca-4025-9efe-c5f7b55df752",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentPrimarySecondary",
                "originalId" : "2445bd6c-ffca-4025-9efe-c5f7b55df752"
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
                "id" : "1b933288-8d90-4421-8113-24d42aa2427b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFunctionLocation",
                "originalId" : "1b933288-8d90-4421-8113-24d42aa2427b"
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
                "id" : "78550b8b-117b-48e2-b6bd-883be9b57185",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInstallationLocation",
                "originalId" : "78550b8b-117b-48e2-b6bd-883be9b57185"
              }, {
                "$type" : "ComplexField",
                "code" : "MomWorkshop",
                "label" : "momWorkshop",
                "bindingField" : "momWorkshop",
                "bindingPath" : "momWorkshop",
                "name" : "所属车间",
                "id" : "38870f62-79b9-4197-8335-ac1b19a54952",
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
                    "id" : "9ce94476-b966-4c26-9fd9-e4290acae59b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_ID",
                    "bindingField" : "momWorkshop_MomWorkshop_ID",
                    "bindingPath" : "momWorkshop.momWorkshop_ID",
                    "originalId" : "9ce94476-b966-4c26-9fd9-e4290acae59b",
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
                    "id" : "8f5e9c83-8816-4baa-b7b6-26a2bb197398",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_MomFactoryName",
                    "bindingField" : "momWorkshop_MomWorkshop_MomFactoryName",
                    "bindingPath" : "momWorkshop.momWorkshop_MomFactoryName",
                    "originalId" : "8f5e9c83-8816-4baa-b7b6-26a2bb197398",
                    "code" : "MomFactoryName",
                    "label" : "momWorkshop_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWorkshop",
                  "name" : "GCJMSYMGCGL7278",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkshop",
                "originalId" : "38870f62-79b9-4197-8335-ac1b19a54952"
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
                "id" : "6a2c2dfe-43ca-4cf1-90d5-f0c9a7582a62",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDepartmentCharge",
                "originalId" : "6a2c2dfe-43ca-4cf1-90d5-f0c9a7582a62"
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
                "id" : "8eec6469-169d-49ec-9299-51c72a97e59d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSupplier",
                "originalId" : "8eec6469-169d-49ec-9299-51c72a97e59d"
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
                "id" : "6df591a5-0131-4a85-9393-37da03fcafbe",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDateManufacture",
                "originalId" : "6df591a5-0131-4a85-9393-37da03fcafbe"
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
                "id" : "2f9f8156-53e3-41fe-b349-6f038afec964",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDeviceStatus",
                "originalId" : "2f9f8156-53e3-41fe-b349-6f038afec964"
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
                "id" : "5fa1710e-3485-4592-9dc5-bf3a7881d5f2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "originalId" : "5fa1710e-3485-4592-9dc5-bf3a7881d5f2"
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
                "id" : "eec415a5-c030-4eea-a23f-842696ed8a16",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "originalId" : "eec415a5-c030-4eea-a23f-842696ed8a16"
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
                "id" : "c810964c-64cf-4d18-913d-de7e6b1a6a07",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "originalId" : "c810964c-64cf-4d18-913d-de7e6b1a6a07"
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
                "id" : "3ba37920-c5b0-4c19-9d1d-d5c3762c7c91",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "originalId" : "3ba37920-c5b0-4c19-9d1d-d5c3762c7c91"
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
                "id" : "1cc4d108-c0b5-41ff-af3f-32980355f387",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "originalId" : "1cc4d108-c0b5-41ff-af3f-32980355f387"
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
                "id" : "aecf54ee-a83a-44e2-970f-5cfcce226b23",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "originalId" : "aecf54ee-a83a-44e2-970f-5cfcce226b23"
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
                "id" : "c1a6bb25-87f3-46c8-8444-5264072917b1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "originalId" : "c1a6bb25-87f3-46c8-8444-5264072917b1"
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
                "id" : "f52e4a12-7ed4-46eb-bb0c-145fcf61b5ba",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "originalId" : "f52e4a12-7ed4-46eb-bb0c-145fcf61b5ba"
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
                "id" : "301c595c-3fd5-4c57-b801-76627df88aaa",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "originalId" : "301c595c-3fd5-4c57-b801-76627df88aaa"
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
                "id" : "13e55c1d-787e-40f6-ad76-9fa27b055915",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "originalId" : "13e55c1d-787e-40f6-ad76-9fa27b055915"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "91a3a45f-a00a-4ccc-8e6c-d31816eb81b7",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo91a3",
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
                    "id" : "91a3a45f-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "91a3a45f-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "91a3a45f-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "91a3a45f-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "91a3a45f-a00a-4ccc-8e6c-d31816eb81b7"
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
                "id" : "f525d28d-ef13-4dc5-b0fc-4617ed0c4b37",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "originalId" : "f525d28d-ef13-4dc5-b0fc-4617ed0c4b37"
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
                "id" : "db143a08-a182-4217-a581-f38774a54a9e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataState",
                "originalId" : "db143a08-a182-4217-a581-f38774a54a9e"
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
                "id" : "1ab724c9-6b71-4fea-8916-72d6a9c497ce",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomRemarks",
                "originalId" : "1ab724c9-6b71-4fea-8916-72d6a9c497ce"
              }, {
                "$type" : "ComplexField",
                "name" : "所属车间组织",
                "id" : "7433a159-7fd6-4ef7-8b43-114e5c675414",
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
                    "id" : "158d5fff-4f15-42be-83f1-a29efce2fb81",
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
                    "originalId" : "158d5fff-4f15-42be-83f1-a29efce2fb81"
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
                    "id" : "1c892675-bd34-468a-93ee-3dc73530c059",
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
                    "originalId" : "1c892675-bd34-468a-93ee-3dc73530c059"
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
                    "id" : "b7abd2ce-081e-4756-88c6-03b9dd252959",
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
                    "originalId" : "b7abd2ce-081e-4756-88c6-03b9dd252959"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "父节点树信息",
                    "id" : "58aa9573-a063-4ec4-9ace-c97649dde673",
                    "type" : {
                      "$type" : "HierarchyType",
                      "name" : "ParentHierarchyInfo58aa",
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
                        "id" : "58aa9573-b2b6-4ff2-bcc4-5c4d5534d02c",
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
                        "id" : "58aa9573-f606-4999-ae4a-1357b2970daa",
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
                        "id" : "58aa9573-09d1-42ed-9cd0-b823d9098a5d",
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
                        "id" : "58aa9573-c6cd-46a5-b05f-9f25f02edf7f",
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
                    "originalId" : "58aa9573-a063-4ec4-9ace-c97649dde673"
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
                "originalId" : "7433a159-7fd6-4ef7-8b43-114e5c675414"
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
                "id" : "e32c64f4-8c3e-47cb-a37f-adfb0684cee4",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomBy11",
                "label" : "momBy11",
                "originalId" : "e32c64f4-8c3e-47cb-a37f-adfb0684cee4",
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
                "id" : "3429821c-3150-4162-868d-6bc7fce36f96",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomUpdateUser",
                "label" : "momUpdateUser",
                "originalId" : "3429821c-3150-4162-868d-6bc7fce36f96",
                "bindingField" : "momUpdateUser",
                "bindingPath" : "momUpdateUser",
                "name" : "设备更新人",
                "path" : "MomUpdateUser"
              }, {
                "$type" : "ComplexField",
                "id" : "c06b8c15-b264-49a0-90d3-855d7c143c6b",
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
                    "id" : "5152857c-4114-43dc-8a13-9aa5b1db9c32",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momproductionine_ID",
                    "originalId" : "5152857c-4114-43dc-8a13-9aa5b1db9c32",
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
                    "id" : "640ed0c6-eb14-4a96-9ea9-b618bcd1e80e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineName",
                    "label" : "momproductionine_MomLineName",
                    "originalId" : "640ed0c6-eb14-4a96-9ea9-b618bcd1e80e",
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
                "originalId" : "c06b8c15-b264-49a0-90d3-855d7c143c6b",
                "bindingField" : "momproductionine",
                "bindingPath" : "momproductionine",
                "name" : "关联产线管理",
                "path" : "Momproductionine"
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
                "id" : "f1724cf8-ab33-45a4-9e0c-34645af2b07b",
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
                "originalId" : "f1724cf8-ab33-45a4-9e0c-34645af2b07b",
                "bindingField" : "processingArea",
                "bindingPath" : "processingArea"
              } ],
              "name" : "DGMOMGLSYMXTSJSBTZ",
              "displayName" : "设备台账"
            }
          } ],
          "variables" : [ ],
          "code" : "DGMOMGLSYMXTSJSBTZCarfForm_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMXTSJSBTZCarfForm_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "设备台账维护表单_frm",
          "id" : "711331aa-e92c-4c14-bcd8-6f1c3934db8c",
          "eapiId" : "65feb06d-6c03-4f93-849d-69a6030f0019",
          "eapiCode" : "DGMOMGLSYMXTSJSBTZCarfForm_frm",
          "eapiName" : "设备台账维护表单_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMXTSJSBTZCarfForm_state_machine",
          "name" : "设备台账维护表单_frm",
          "uri" : "4fa63981-d748-4093-8985-72dd676021d5",
          "code" : "DGMOMGLSYMXTSJSBTZCarfForm_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "设备台账",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMXTSJSBTZCarfForm_state_machine",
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
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/basic-form-component/id}",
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
              "value" : "{DATA~/basic-form-component/id}",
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
            "id" : "2127764a-4447-4803-82f1-4a1888daab40",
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
          }, {
            "id" : "603b5098-68c6-4462-bcf9-134ed597cb48",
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
            "id" : "17069b9a-0ba1-427a-a370-abb1d7a9b1dd",
            "code" : "rootviewmodelbeforeSave1",
            "name" : "保存前赋值状态1",
            "params" : [ {
              "name" : "str",
              "shownName" : "str",
              "value" : "{DATA~/#{basic-form-component}/momproductionine/momproductionine_MomLineName}"
            }, {
              "name" : "str2",
              "shownName" : "str2",
              "value" : "{DATA~/#{basic-form-component}/momWorkshop/momWorkshop_MomFactoryName}"
            } ],
            "handlerName" : "beforeSave",
            "cmpId" : "69ce2e9f-c6b6-498a-9a4b-2c600d56e7ce",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "设备台账",
          "fields" : [ {
            "type" : "Form",
            "id" : "9c20f833-08ee-4921-be8c-d11f80da4023",
            "fieldName" : "momEquipmentNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "cfdb8a32-d200-4bf2-bf48-10de6b76d88b",
            "fieldName" : "momEquipmentName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c806a6cc-684a-4247-bf0b-759de85521c3",
            "fieldName" : "momSpecificationModel",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8365f274-aad9-4163-b014-ef6e71c43689",
            "fieldName" : "momTypeNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "a0b69b13-1d74-4e64-8ed1-c5598f6c3265",
            "fieldName" : "momTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "2445bd6c-ffca-4025-9efe-c5f7b55df752",
            "fieldName" : "momEquipmentPrimarySecondary",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "1b933288-8d90-4421-8113-24d42aa2427b",
            "fieldName" : "momFunctionLocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "78550b8b-117b-48e2-b6bd-883be9b57185",
            "fieldName" : "momInstallationLocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2f9f8156-53e3-41fe-b349-6f038afec964",
            "fieldName" : "momDeviceStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8f5e9c83-8816-4baa-b7b6-26a2bb197398",
            "fieldName" : "momWorkshop_MomWorkshop_MomFactoryName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMXTSJSBTZ.momWorkshop_MomWorkshop_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWorkshop.momWorkshop','momFactoryName':'momWorkshop.momWorkshop_MomFactoryName'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "所属车间",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "640ed0c6-eb14-4a96-9ea9-b618bcd1e80e",
            "fieldName" : "momproductionine_Momproductionine_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMXTSJSBTZ.momproductionine_Momproductionine_MomLineName",
                  "displayName" : "所属产线帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momLineName",
                "displayType" : "List",
                "mapFields" : "{'id':'momproductionine.momproductionine','momLineName':'momproductionine.momproductionine_MomLineName'}",
                "helpId" : "7654051a-5ec0-4db2-b823-52e539ebc933"
              },
              "name" : "所属产线",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "f1724cf8-ab33-45a4-9e0c-34645af2b07b",
            "fieldName" : "processingArea",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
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
                "class" : "f-page-layout",
                "style" : ""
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'设备台账维护表单'}}</h4>"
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
                        "visible" : false,
                        "click" : "Add1",
                        "items" : [ ],
                        "usageMode" : "button",
                        "modalConfig" : null,
                        "visibleControlledByRules" : true,
                        "disableControlledByRules" : true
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
                    "id" : "button-approve",
                    "type" : "Button",
                    "text" : "提交",
                    "appearance" : {
                      "class" : "btn btn-primary btn-lg btn-px"
                    },
                    "disable" : "!viewModel.stateMachine['canApprove']",
                    "icon" : null,
                    "iconPosition" : null,
                    "seperate" : true,
                    "textAligment" : "center",
                    "click" : "submitWithBizDefKey1",
                    "template" : null,
                    "visible" : false,
                    "dataSourceType" : "static",
                    "usageMode" : "button",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel-approve",
                    "type" : "Button",
                    "text" : "取消提交",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canCancelApprove']",
                    "icon" : null,
                    "iconPosition" : null,
                    "seperate" : true,
                    "textAligment" : "center",
                    "click" : "cancelSubmitWithDataId1",
                    "template" : null,
                    "visible" : false,
                    "dataSourceType" : "static",
                    "usageMode" : "button",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-save",
                    "type" : "Button",
                    "text" : "保存",
                    "appearance" : {
                      "class" : "btn btn-primary btn-lg btn-px"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelbeforeSave1",
                    "dataSourceType" : "static",
                    "usageMode" : "button",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-primary btn-lg btn-px"
                    },
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
              "inlineStyle" : null,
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
                "id" : "momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "所属产线",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momproductionine_Momproductionine_MomLineName",
                  "field" : "640ed0c6-eb14-4a96-9ea9-b618bcd1e80e",
                  "fullPath" : "Momproductionine.Momproductionine_MomLineName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMXTSJSBTZ.momproductionine_Momproductionine_MomLineName",
                  "displayName" : "所属产线帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momLineName",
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
                "mapFields" : "{'id':'momproductionine.momproductionine','momLineName':'momproductionine.momproductionine_MomLineName'}",
                "lookupStyle" : "popup",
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
                "path" : "momproductionine.momproductionine_MomLineName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "7654051a-5ec0-4db2-b823-52e539ebc933",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "所属车间",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkshop_MomWorkshop_MomFactoryName",
                  "field" : "8f5e9c83-8816-4baa-b7b6-26a2bb197398",
                  "fullPath" : "MomWorkshop.MomWorkshop_MomFactoryName"
                },
                "readonly" : false,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMXTSJSBTZ.momWorkshop_MomWorkshop_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momFactoryName",
                "valueField" : "",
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
                "mapFields" : "{'id':'momWorkshop.momWorkshop','momFactoryName':'momWorkshop.momWorkshop_MomFactoryName'}",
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
                "path" : "momWorkshop.momWorkshop_MomFactoryName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                },
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momEquipmentNumber_9c20f833_yzxi",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "设备编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentNumber",
                  "field" : "9c20f833-08ee-4921-be8c-d11f80da4023",
                  "fullPath" : "MomEquipmentNumber"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momEquipmentNumber",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momTypeNumber_8365f274_47pp",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "类型编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTypeNumber",
                  "field" : "8365f274-aad9-4163-b014-ef6e71c43689",
                  "fullPath" : "MomTypeNumber"
                },
                "readonly" : false,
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
                "path" : "momTypeNumber",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momEquipmentName_cfdb8a32_3srl",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "设备名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentName",
                  "field" : "cfdb8a32-d200-4bf2-bf48-10de6b76d88b",
                  "fullPath" : "MomEquipmentName"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momEquipmentName",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momTypeName_a0b69b13_gvaq",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "类型名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTypeName",
                  "field" : "a0b69b13-1d74-4e64-8ed1-c5598f6c3265",
                  "fullPath" : "MomTypeName"
                },
                "readonly" : false,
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
                "path" : "momTypeName",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momSpecificationModel_c806a6cc_e9pd",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "规格型号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecificationModel",
                  "field" : "c806a6cc-684a-4247-bf0b-759de85521c3",
                  "fullPath" : "MomSpecificationModel"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momSpecificationModel",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momEquipmentPrimarySecondary_2445bd6c_0qx0",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "设备主次",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentPrimarySecondary",
                  "field" : "2445bd6c-ffca-4025-9efe-c5f7b55df752",
                  "fullPath" : "MomEquipmentPrimarySecondary"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momEquipmentPrimarySecondary",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momInstallationLocation_78550b8b_yac5",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "安装地点",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momInstallationLocation",
                  "field" : "78550b8b-117b-48e2-b6bd-883be9b57185",
                  "fullPath" : "MomInstallationLocation"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momInstallationLocation",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDeviceStatus_2f9f8156_a8ea",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "设备状态",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDeviceStatus",
                  "field" : "2f9f8156-53e3-41fe-b349-6f038afec964",
                  "fullPath" : "MomDeviceStatus"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momDeviceStatus",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momFunctionLocation_1b933288_hxd6",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "功能位置",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFunctionLocation",
                  "field" : "1b933288-8d90-4421-8113-24d42aa2427b",
                  "fullPath" : "MomFunctionLocation"
                },
                "readonly" : "viewModel.stateMachine['onlyread']",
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
                "path" : "momFunctionLocation",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "processingArea_f1724cf8_tcol",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "加工区域",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "processingArea",
                  "field" : "f1724cf8-ab33-45a4-9e0c-34645af2b07b",
                  "fullPath" : "ProcessingArea"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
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
                "showDisabledItem" : true,
                "path" : "processingArea",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false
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
            "host" : "2127764a-4447-4803-82f1-4a1888daab40",
            "handler" : "SaveAndClose"
          }, {
            "host" : "603b5098-68c6-4462-bcf9-134ed597cb48",
            "handler" : "Close"
          } ],
          "code" : "CardController",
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
          "id" : "69ce2e9f-c6b6-498a-9a4b-2c600d56e7ce",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "name" : "DGMOMGLSYMXTSJSBTZCarfForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "17069b9a-0ba1-427a-a370-abb1d7a9b1dd",
            "handler" : "beforeSave"
          } ],
          "code" : "DGMOMGLSYMXTSJSBTZCarfForm_frm_Controller",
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
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "ef077951-87c5-4d5d-aaa3-b3c5c10712a6",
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
                "name" : "新增数据",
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
            "id" : "button-approve",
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
                "id" : "0d34f338-b601-4716-8530-493b0752483b",
                "label" : "submitWithBizDefKey1",
                "name" : "提交审批",
                "handlerName" : "submitWithBizDefKey",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/basic-form-component/id}",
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
                "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "label" : "ApproveController",
                "name" : "审批控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel-approve",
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
                "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
                "label" : "cancelSubmitWithDataId1",
                "name" : "取消提交",
                "handlerName" : "cancelSubmitWithDataId",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/basic-form-component/id}",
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
                "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "label" : "ApproveController",
                "name" : "审批控制器"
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
                "id" : "17069b9a-0ba1-427a-a370-abb1d7a9b1dd",
                "label" : "rootviewmodelbeforeSave1",
                "name" : "保存前赋值状态1",
                "handlerName" : "beforeSave",
                "params" : [ {
                  "id" : "465fcf61-c7f3-4516-bd73-a2a126a8234f",
                  "name" : "str",
                  "value" : "{DATA~/#{basic-form-component}/momproductionine/momproductionine_MomLineName}",
                  "shownName" : "str",
                  "description" : "",
                  "editorType" : "",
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
                    "Code" : "str",
                    "Name" : "str",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "465fcf61-c7f3-4516-bd73-a2a126a8234f",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                }, {
                  "id" : "edb8c9f2-f682-4885-a0a1-5301573da976",
                  "name" : "str2",
                  "value" : "{DATA~/#{basic-form-component}/momWorkshop/momWorkshop_MomFactoryName}",
                  "shownName" : "str2",
                  "description" : "",
                  "editorType" : "",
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
                    "Code" : "str2",
                    "Name" : "str2",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "edb8c9f2-f682-4885-a0a1-5301573da976",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                } ],
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "69ce2e9f-c6b6-498a-9a4b-2c600d56e7ce",
                "label" : "DGMOMGLSYMXTSJSBTZCarfForm_frm_Controller",
                "name" : "设备台账维护表单_frm_Controller"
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
                "id" : "603b5098-68c6-4462-bcf9-134ed597cb48",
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
        "enableServerSideChangeDetection" : false,
        "combineFormMode" : "custom"
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}