{
  "Header" : {
    "Code" : "DgMomFgmWeldMainZ",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
    "CertId" : null,
    "Name" : "焊缝列表信息Z",
    "FileName" : "DgMomFgmWeldMainZ.frm",
    "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "1a600baf-dcaf-4bc0-b524-3680746572a9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "be56e770-6282-4df8-a306-de2d3802ecbc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
      "Code" : "DgMomFgmWeldMainZ.frm",
      "Name" : "DgMomFgmWeldMainZ.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "1a600baf-dcaf-4bc0-b524-3680746572a9",
    "Contents" : {
      "module" : {
        "id" : "DgMomFgmWeldMainZ",
        "code" : "DgMomFgmWeldMainZ",
        "name" : "焊缝列表信息Z",
        "caption" : "焊缝列表信息Z",
        "type" : "Module",
        "creator" : "FGM",
        "creationDate" : "2023-07-05T02:20:53.509Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "f1ee5c04-21f9-41ef-88b2-e47a8e91ceb4",
          "eapiCode" : "DgMomFgmWeldMainZ_frm",
          "eapiName" : "焊缝列表信息Z_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
          "name" : "焊缝列表信息Z_frm",
          "id" : "c059c203-3641-4c22-92ce-58a9a88f3ba8",
          "sourceType" : "vo",
          "code" : "DgMomFgmWeldMainZ_frm",
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DgMomFgmWeldMainZ_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "焊缝主表BE",
            "id" : "dbd6839c-6094-4d45-9c5d-0bcecbc2f1c0",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : true,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "主键",
                "id" : "8fc254a3-a916-47a2-b4e9-9aa077ef3cd4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "8fc254a3-a916-47a2-b4e9-9aa077ef3cd4",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "版本",
                "id" : "d8a25378-1f93-47be-9a4f-d7c242e940cd",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "d8a25378-1f93-47be-9a4f-d7c242e940cd",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "WI名称（部件图号+焊缝类型名称WI）",
                "id" : "093978bc-e8a6-423f-8e52-091804df6f6a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWeldName",
                "label" : "momWeldName",
                "originalId" : "093978bc-e8a6-423f-8e52-091804df6f6a",
                "code" : "MomWeldName",
                "bindingPath" : "momWeldName",
                "bindingField" : "momWeldName"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "描述",
                "id" : "e01a9e01-91d9-4efb-a5d3-6e1394663928",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDescription",
                "label" : "momDescription",
                "originalId" : "e01a9e01-91d9-4efb-a5d3-6e1394663928",
                "code" : "MomDescription",
                "bindingPath" : "momDescription",
                "bindingField" : "momDescription"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备注",
                "id" : "7c0442de-d8b0-4e87-9b55-9919862413b7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomRemark",
                "label" : "momRemark",
                "originalId" : "7c0442de-d8b0-4e87-9b55-9919862413b7",
                "code" : "MomRemark",
                "bindingPath" : "momRemark",
                "bindingField" : "momRemark"
              }, {
                "$type" : "ComplexField",
                "name" : "备用字段1(部件焊缝ID)",
                "id" : "6e07e5c0-7959-430b-b51e-f5961c015897",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段1(部件焊缝ID)",
                    "id" : "ad317189-e692-45a9-8d59-926945b104a2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1",
                    "label" : "momBy1",
                    "originalId" : "ad317189-e692-45a9-8d59-926945b104a2",
                    "code" : "MomBy1",
                    "bindingPath" : "momBy1.momBy1",
                    "bindingField" : "momBy1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "d9fa1dcd-1caa-4b57-89b0-7a33b75b714a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_ID",
                    "label" : "momBy1_ID",
                    "originalId" : "d9fa1dcd-1caa-4b57-89b0-7a33b75b714a",
                    "code" : "ID",
                    "bindingPath" : "momBy1.momBy1_ID",
                    "bindingField" : "momBy1_MomBy1_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材1图号",
                    "id" : "0c56d9ea-980f-401f-a3d5-e0c4cc4be831",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentDrawing1",
                    "label" : "momBy1_MomParentDrawing1",
                    "originalId" : "0c56d9ea-980f-401f-a3d5-e0c4cc4be831",
                    "code" : "MomParentDrawing1",
                    "bindingPath" : "momBy1.momBy1_MomParentDrawing1",
                    "bindingField" : "momBy1_MomBy1_MomParentDrawing1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材2图号",
                    "id" : "4fe8da31-791b-48dc-8bf9-08df85c19995",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentDrawing2",
                    "label" : "momBy1_MomParentDrawing2",
                    "originalId" : "4fe8da31-791b-48dc-8bf9-08df85c19995",
                    "code" : "MomParentDrawing2",
                    "bindingPath" : "momBy1.momBy1_MomParentDrawing2",
                    "bindingField" : "momBy1_MomBy1_MomParentDrawing2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊缝编码范围",
                    "id" : "13e96a2c-7d89-429d-b415-b214eba68fff",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomHfbm",
                    "label" : "momBy1_MomHfbm",
                    "originalId" : "13e96a2c-7d89-429d-b415-b214eba68fff",
                    "code" : "MomHfbm",
                    "bindingPath" : "momBy1.momBy1_MomHfbm",
                    "bindingField" : "momBy1_MomBy1_MomHfbm"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊缝类型名称",
                    "id" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomWeldTypeName",
                    "label" : "momBy1_MomWeldTypeName",
                    "originalId" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
                    "code" : "MomWeldTypeName",
                    "bindingPath" : "momBy1.momBy1_MomWeldTypeName",
                    "bindingField" : "momBy1_MomBy1_MomWeldTypeName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材1材质",
                    "id" : "3682d18c-5a15-4426-99b5-fc64b23038a8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentMaterial1",
                    "label" : "momBy1_MomParentMaterial1",
                    "originalId" : "3682d18c-5a15-4426-99b5-fc64b23038a8",
                    "code" : "MomParentMaterial1",
                    "bindingPath" : "momBy1.momBy1_MomParentMaterial1",
                    "bindingField" : "momBy1_MomBy1_MomParentMaterial1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材1外径",
                    "id" : "4ec8bc10-1330-49f1-b211-cd836af6492f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentOutDiameter1",
                    "label" : "momBy1_MomParentOutDiameter1",
                    "originalId" : "4ec8bc10-1330-49f1-b211-cd836af6492f",
                    "code" : "MomParentOutDiameter1",
                    "bindingPath" : "momBy1.momBy1_MomParentOutDiameter1",
                    "bindingField" : "momBy1_MomBy1_MomParentOutDiameter1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材1壁厚",
                    "id" : "55c03baf-c65d-40dc-8ae8-4ced7515aefc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentWallThickness1",
                    "label" : "momBy1_MomParentWallThickness1",
                    "originalId" : "55c03baf-c65d-40dc-8ae8-4ced7515aefc",
                    "code" : "MomParentWallThickness1",
                    "bindingPath" : "momBy1.momBy1_MomParentWallThickness1",
                    "bindingField" : "momBy1_MomBy1_MomParentWallThickness1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材1坡口形式",
                    "id" : "4f93cae6-99b9-4f77-a0de-bddc905a1b8c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveType1",
                    "label" : "momBy1_MomParentGrooveType1",
                    "originalId" : "4f93cae6-99b9-4f77-a0de-bddc905a1b8c",
                    "code" : "MomParentGrooveType1",
                    "bindingPath" : "momBy1.momBy1_MomParentGrooveType1",
                    "bindingField" : "momBy1_MomBy1_MomParentGrooveType1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材1坡口角度",
                    "id" : "825b9a20-6eb6-4001-b875-ab9a2296176d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveAngle1",
                    "label" : "momBy1_MomParentGrooveAngle1",
                    "originalId" : "825b9a20-6eb6-4001-b875-ab9a2296176d",
                    "code" : "MomParentGrooveAngle1",
                    "bindingPath" : "momBy1.momBy1_MomParentGrooveAngle1",
                    "bindingField" : "momBy1_MomBy1_MomParentGrooveAngle1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材2材质",
                    "id" : "f870dfeb-59e3-4efc-ba9f-d29b3b7da3fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentMaterial2",
                    "label" : "momBy1_MomParentMaterial2",
                    "originalId" : "f870dfeb-59e3-4efc-ba9f-d29b3b7da3fc",
                    "code" : "MomParentMaterial2",
                    "bindingPath" : "momBy1.momBy1_MomParentMaterial2",
                    "bindingField" : "momBy1_MomBy1_MomParentMaterial2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材2外径",
                    "id" : "40fc65c7-04c2-402c-a5de-8c9253b095d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentOutDiameter2",
                    "label" : "momBy1_MomParentOutDiameter2",
                    "originalId" : "40fc65c7-04c2-402c-a5de-8c9253b095d4",
                    "code" : "MomParentOutDiameter2",
                    "bindingPath" : "momBy1.momBy1_MomParentOutDiameter2",
                    "bindingField" : "momBy1_MomBy1_MomParentOutDiameter2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材2壁厚",
                    "id" : "309faa78-85f7-4644-960c-56459e9c3695",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentWallThickness2",
                    "label" : "momBy1_MomParentWallThickness2",
                    "originalId" : "309faa78-85f7-4644-960c-56459e9c3695",
                    "code" : "MomParentWallThickness2",
                    "bindingPath" : "momBy1.momBy1_MomParentWallThickness2",
                    "bindingField" : "momBy1_MomBy1_MomParentWallThickness2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材2坡口形式",
                    "id" : "680c0e01-24d0-4efa-ac57-b525626eeb4b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveType2",
                    "label" : "momBy1_MomParentGrooveType2",
                    "originalId" : "680c0e01-24d0-4efa-ac57-b525626eeb4b",
                    "code" : "MomParentGrooveType2",
                    "bindingPath" : "momBy1.momBy1_MomParentGrooveType2",
                    "bindingField" : "momBy1_MomBy1_MomParentGrooveType2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "母材2坡口角度",
                    "id" : "6229820c-3770-4c51-8cbd-99b32585fd24",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveAngle2",
                    "label" : "momBy1_MomParentGrooveAngle2",
                    "originalId" : "6229820c-3770-4c51-8cbd-99b32585fd24",
                    "code" : "MomParentGrooveAngle2",
                    "bindingPath" : "momBy1.momBy1_MomParentGrooveAngle2",
                    "bindingField" : "momBy1_MomBy1_MomParentGrooveAngle2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段1（部件图号）",
                    "id" : "ed311379-0d25-439e-812f-985556d10167",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomBy1",
                    "label" : "momBy1_MomBy1",
                    "originalId" : "ed311379-0d25-439e-812f-985556d10167",
                    "code" : "MomBy1",
                    "bindingPath" : "momBy1.momBy1_MomBy1",
                    "bindingField" : "momBy1_MomBy1_MomBy1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "Bom版本",
                    "id" : "5324c9d9-59d4-4078-af10-6c2f9caca7fb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber",
                    "label" : "momBy1_MomTopBomLevel_MomVersionNumber",
                    "originalId" : "5324c9d9-59d4-4078-af10-6c2f9caca7fb",
                    "code" : "MomVersionNumber(MomTopBomLevel)",
                    "bindingPath" : "momBy1.momBy1_MomTopBomLevel_MomVersionNumber",
                    "bindingField" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "层级码",
                    "id" : "8a8ea725-2544-42a2-8cff-cd129c65fd37",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomTopBomLevel_MomLevelCode",
                    "label" : "momBy1_MomTopBomLevel_MomLevelCode",
                    "originalId" : "8a8ea725-2544-42a2-8cff-cd129c65fd37",
                    "code" : "MomLevelCode(MomTopBomLevel)",
                    "bindingPath" : "momBy1.momBy1_MomTopBomLevel_MomLevelCode",
                    "bindingField" : "momBy1_MomBy1_MomTopBomLevel_MomLevelCode"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段9(母材1序号)",
                    "id" : "5d4aa1cd-12eb-472d-bb15-8922249bd2bb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomBy9",
                    "label" : "momBy1_MomBy9",
                    "code" : "MomBy9",
                    "originalId" : "5d4aa1cd-12eb-472d-bb15-8922249bd2bb",
                    "bindingField" : "momBy1_MomBy1_MomBy9",
                    "bindingPath" : "momBy1.momBy1_MomBy9"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段10(母材2序号)",
                    "id" : "9cce4500-d416-4a51-85c8-b4887a6f234d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomBy10",
                    "label" : "momBy1_MomBy10",
                    "code" : "MomBy10",
                    "originalId" : "9cce4500-d416-4a51-85c8-b4887a6f234d",
                    "bindingField" : "momBy1_MomBy1_MomBy10",
                    "bindingPath" : "momBy1.momBy1_MomBy10"
                  } ],
                  "primary" : "momBy1",
                  "entities" : [ ],
                  "name" : "DgMomFgmPartWeldAd31",
                  "displayName" : "部件焊缝BE"
                },
                "path" : "MomBy1",
                "label" : "momBy1",
                "originalId" : "6e07e5c0-7959-430b-b51e-f5961c015897",
                "code" : "MomBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段2 （是否转明细状态）",
                "id" : "9a794607-fe3a-405b-97e4-40c237319aeb",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "label" : "momBy2",
                "originalId" : "9a794607-fe3a-405b-97e4-40c237319aeb",
                "code" : "MomBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段3",
                "id" : "308f5ef0-e40a-42c8-9ea3-c5027ba3c340",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "label" : "momBy3",
                "originalId" : "308f5ef0-e40a-42c8-9ea3-c5027ba3c340",
                "code" : "MomBy3",
                "bindingPath" : "momBy3",
                "bindingField" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段4",
                "id" : "17752f60-7cec-4588-9279-3564d9d7d863",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "label" : "momBy4",
                "originalId" : "17752f60-7cec-4588-9279-3564d9d7d863",
                "code" : "MomBy4",
                "bindingPath" : "momBy4",
                "bindingField" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段5",
                "id" : "4cbd633f-bdfa-4e20-b0dc-70d1ee54773a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "label" : "momBy5",
                "originalId" : "4cbd633f-bdfa-4e20-b0dc-70d1ee54773a",
                "code" : "MomBy5",
                "bindingPath" : "momBy5",
                "bindingField" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段6",
                "id" : "ac0875ca-1517-4201-a6c1-5ab800c31d30",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "label" : "momBy6",
                "originalId" : "ac0875ca-1517-4201-a6c1-5ab800c31d30",
                "code" : "MomBy6",
                "bindingPath" : "momBy6",
                "bindingField" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段7",
                "id" : "54f6c15e-54ae-48af-9248-b63c525e51fd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "label" : "momBy7",
                "originalId" : "54f6c15e-54ae-48af-9248-b63c525e51fd",
                "code" : "MomBy7",
                "bindingPath" : "momBy7",
                "bindingField" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段8",
                "id" : "e254ab3d-d055-4fa5-8cb7-628cca442d8c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "label" : "momBy8",
                "originalId" : "e254ab3d-d055-4fa5-8cb7-628cca442d8c",
                "code" : "MomBy8",
                "bindingPath" : "momBy8",
                "bindingField" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段9",
                "id" : "81fdcb58-c1e3-41c9-bf38-a59103e99882",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "label" : "momBy9",
                "originalId" : "81fdcb58-c1e3-41c9-bf38-a59103e99882",
                "code" : "MomBy9",
                "bindingPath" : "momBy9",
                "bindingField" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段10",
                "id" : "6f526eb4-c80d-4292-9121-33db5eaf53e6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "label" : "momBy10",
                "originalId" : "6f526eb4-c80d-4292-9121-33db5eaf53e6",
                "code" : "MomBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "a24547ae-19ff-4f36-951c-29e9f817eeb8",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoA245",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "创建人",
                    "id" : "a24547ae-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "创建时间",
                    "id" : "a24547ae-1961-459e-8e08-c613ea144d1c",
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
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "最后修改人",
                    "id" : "a24547ae-db7d-4441-a911-2d11ca7e8a44",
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
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "最后修改时间",
                    "id" : "a24547ae-495b-4f29-a8fa-30644dd72fe6",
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
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "a24547ae-19ff-4f36-951c-29e9f817eeb8",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "6415e2b4-f64d-4bf2-b50f-798da92f5c05",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "6415e2b4-f64d-4bf2-b50f-798da92f5c05",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "数据所属车间",
                "id" : "768d1931-df7c-4e85-9229-2fef68ac977c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WorkshopId",
                "label" : "workshopId",
                "originalId" : "768d1931-df7c-4e85-9229-2fef68ac977c",
                "code" : "WorkshopId",
                "bindingPath" : "workshopId",
                "bindingField" : "workshopId"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "焊缝文件BE",
                "id" : "c37ec0df-b6f3-4250-a366-153804aaf121",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : true,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "453b97f3-2272-4497-851f-2c6a6a5f216f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "453b97f3-2272-4497-851f-2c6a6a5f216f",
                    "code" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : true,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "上级对象主键",
                    "id" : "29a56b47-5ebb-42bc-a44a-0a7733584e74",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "29a56b47-5ebb-42bc-a44a-0a7733584e74",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "附件信息",
                    "id" : "ad5acc19-44ce-4f07-9976-626c41f80036",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfoAd5A",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "附件Id",
                        "id" : "ad5acc19-4fd6-49ff-a18a-f466a068f905",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FileInfo.AttachmentId",
                        "label" : "attachmentId",
                        "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                        "code" : "AttachmentId",
                        "bindingPath" : "fileInfo.attachmentId",
                        "bindingField" : "fileInfo_AttachmentId"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "附件名称",
                        "id" : "ad5acc19-1497-4526-86f9-290aab400e0b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 128,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FileInfo.FileName",
                        "label" : "fileName",
                        "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                        "code" : "FileName",
                        "bindingPath" : "fileInfo.fileName",
                        "bindingField" : "fileInfo_FileName"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "附件大小",
                        "id" : "ad5acc19-dd56-4cab-a54b-577a65f9eb6e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 128,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 8
                        },
                        "path" : "FileInfo.FileSize",
                        "label" : "fileSize",
                        "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                        "code" : "FileSize",
                        "bindingPath" : "fileInfo.fileSize",
                        "bindingField" : "fileInfo_FileSize"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "附件上传时间",
                        "id" : "ad5acc19-a1f5-4f6c-9c82-ddb10864c652",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "FileInfo.FileCreateTime",
                        "label" : "fileCreateTime",
                        "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                        "code" : "FileCreateTime",
                        "bindingPath" : "fileInfo.fileCreateTime",
                        "bindingField" : "fileInfo_FileCreateTime"
                      } ],
                      "displayName" : "附件信息"
                    },
                    "path" : "FileInfo",
                    "label" : "fileInfo",
                    "originalId" : "ad5acc19-44ce-4f07-9976-626c41f80036",
                    "code" : "FileInfo",
                    "bindingPath" : "fileInfo",
                    "bindingField" : "fileInfo"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段1",
                    "id" : "48543fce-971c-435c-b8af-0089fc84f239",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "48543fce-971c-435c-b8af-0089fc84f239",
                    "code" : "MomBy1",
                    "bindingPath" : "momBy1",
                    "bindingField" : "momBy1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段2",
                    "id" : "81175ebf-01a0-433b-beea-1d19430f9373",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "81175ebf-01a0-433b-beea-1d19430f9373",
                    "code" : "MomBy2",
                    "bindingPath" : "momBy2",
                    "bindingField" : "momBy2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段3",
                    "id" : "3da13f67-2738-4a5d-bb9a-933a0d0c71e6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "3da13f67-2738-4a5d-bb9a-933a0d0c71e6",
                    "code" : "MomBy3",
                    "bindingPath" : "momBy3",
                    "bindingField" : "momBy3"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段4",
                    "id" : "b6e33758-1247-41cd-a18f-1d56437c5876",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "b6e33758-1247-41cd-a18f-1d56437c5876",
                    "code" : "MomBy4",
                    "bindingPath" : "momBy4",
                    "bindingField" : "momBy4"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段5",
                    "id" : "51124288-9a6b-4736-97cb-fb9373396893",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "51124288-9a6b-4736-97cb-fb9373396893",
                    "code" : "MomBy5",
                    "bindingPath" : "momBy5",
                    "bindingField" : "momBy5"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段6",
                    "id" : "c917a75b-5794-4cc3-a45c-c39ce438be6e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "c917a75b-5794-4cc3-a45c-c39ce438be6e",
                    "code" : "MomBy6",
                    "bindingPath" : "momBy6",
                    "bindingField" : "momBy6"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段7",
                    "id" : "9f552754-d120-4f00-9757-dddb6009f4bb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "9f552754-d120-4f00-9757-dddb6009f4bb",
                    "code" : "MomBy7",
                    "bindingPath" : "momBy7",
                    "bindingField" : "momBy7"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段8",
                    "id" : "09d4c4ee-3d7e-4361-9927-9ed1c1964830",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "09d4c4ee-3d7e-4361-9927-9ed1c1964830",
                    "code" : "MomBy8",
                    "bindingPath" : "momBy8",
                    "bindingField" : "momBy8"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段9",
                    "id" : "39c04370-d772-4157-870f-0a215a9695e5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "39c04370-d772-4157-870f-0a215a9695e5",
                    "code" : "MomBy9",
                    "bindingPath" : "momBy9",
                    "bindingField" : "momBy9"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段10",
                    "id" : "f5a3f6d6-be88-4c3d-a4d2-293c76a71c04",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "f5a3f6d6-be88-4c3d-a4d2-293c76a71c04",
                    "code" : "MomBy10",
                    "bindingPath" : "momBy10",
                    "bindingField" : "momBy10"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据新增和更新的人和时间",
                    "id" : "7a420f55-b4f8-4b2a-8091-bffec7e63ac9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "7a420f55-b4f8-4b2a-8091-bffec7e63ac9",
                    "code" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "83acb39b-d81c-418b-99e4-5ecb2ddbb66c",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "83acb39b-d81c-418b-99e4-5ecb2ddbb66c",
                    "code" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据所属车间",
                    "id" : "7e2e6930-8aef-4bfa-a96b-306f3efdccb6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "WorkshopId",
                    "label" : "workshopId",
                    "originalId" : "7e2e6930-8aef-4bfa-a96b-306f3efdccb6",
                    "code" : "WorkshopId",
                    "bindingPath" : "workshopId",
                    "bindingField" : "workshopId"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "DgMomFgmWeldFile",
                  "displayName" : "焊缝文件BE"
                },
                "label" : "dgMomFgmWeldFiles",
                "code" : "DgMomFgmWeldFile"
              }, {
                "name" : "焊缝明细BE",
                "id" : "d5bec249-4d31-40cf-9579-74ecb86ecb70",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : true,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "1b990fe8-302e-4c0e-b4a6-c24f922efd5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "1b990fe8-302e-4c0e-b4a6-c24f922efd5a",
                    "code" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : true,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "上级对象主键",
                    "id" : "656ac884-636b-4725-81fb-bdee4de6fd3b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "656ac884-636b-4725-81fb-bdee4de6fd3b",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊接方法ID",
                    "id" : "95bb1bf8-d5b8-43cc-aba6-1a01df1117aa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMethodID",
                    "label" : "momWeldMethodID",
                    "originalId" : "95bb1bf8-d5b8-43cc-aba6-1a01df1117aa",
                    "code" : "MomWeldMethodID",
                    "bindingPath" : "momWeldMethodID",
                    "bindingField" : "momWeldMethodID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊接方法名称",
                    "id" : "b8f9e73b-c599-435c-97a6-e0b39375e554",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMethodName",
                    "label" : "momWeldMethodName",
                    "originalId" : "b8f9e73b-c599-435c-97a6-e0b39375e554",
                    "code" : "MomWeldMethodName",
                    "bindingPath" : "momWeldMethodName",
                    "bindingField" : "momWeldMethodName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊材ID",
                    "id" : "e901f2dd-b621-438b-a9d3-6b2c287eaf9a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterial",
                    "label" : "momWeldMaterial",
                    "originalId" : "e901f2dd-b621-438b-a9d3-6b2c287eaf9a",
                    "code" : "MomWeldMaterial",
                    "bindingPath" : "momWeldMaterial",
                    "bindingField" : "momWeldMaterial"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊材类型 （焊材名称）",
                    "id" : "79f4eeac-3bf5-43c2-8e0a-e93aa8841281",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterialType",
                    "label" : "momWeldMaterialType",
                    "originalId" : "79f4eeac-3bf5-43c2-8e0a-e93aa8841281",
                    "code" : "MomWeldMaterialType",
                    "bindingPath" : "momWeldMaterialType",
                    "bindingField" : "momWeldMaterialType"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊材牌号",
                    "id" : "42f42e79-f91b-4479-917d-6f827c8fc4a3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterialPH",
                    "label" : "momWeldMaterialPH",
                    "originalId" : "42f42e79-f91b-4479-917d-6f827c8fc4a3",
                    "code" : "MomWeldMaterialPH",
                    "bindingPath" : "momWeldMaterialPH",
                    "bindingField" : "momWeldMaterialPH"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "焊材规格",
                    "id" : "44b4522e-504d-4719-9d20-c8d77ca2ed11",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterialGG",
                    "label" : "momWeldMaterialGG",
                    "originalId" : "44b4522e-504d-4719-9d20-c8d77ca2ed11",
                    "code" : "MomWeldMaterialGG",
                    "bindingPath" : "momWeldMaterialGG",
                    "bindingField" : "momWeldMaterialGG"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "name" : "焊材用量（浮点型、4位小数）",
                    "id" : "47345ad4-6780-4abf-a83f-1216e3909878",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomWeldMaterialYL",
                    "label" : "momWeldMaterialYL",
                    "originalId" : "47345ad4-6780-4abf-a83f-1216e3909878",
                    "code" : "MomWeldMaterialYL",
                    "bindingPath" : "momWeldMaterialYL",
                    "bindingField" : "momWeldMaterialYL"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "基础焊接资质ID(暂时未空)",
                    "id" : "feb9f80f-6424-4024-b48b-40b426a96a13",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldingQualificationID",
                    "label" : "momWeldingQualificationID",
                    "originalId" : "feb9f80f-6424-4024-b48b-40b426a96a13",
                    "code" : "MomWeldingQualificationID",
                    "bindingPath" : "momWeldingQualificationID",
                    "bindingField" : "momWeldingQualificationID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "基础焊接资质",
                    "id" : "f98519cb-9e9b-49d3-bc40-279ddf08f401",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldingQualification",
                    "label" : "momWeldingQualification",
                    "originalId" : "f98519cb-9e9b-49d3-bc40-279ddf08f401",
                    "code" : "MomWeldingQualification",
                    "bindingPath" : "momWeldingQualification",
                    "bindingField" : "momWeldingQualification"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段1",
                    "id" : "0fc8a5cf-9264-483e-87e8-e2cac70db22f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "0fc8a5cf-9264-483e-87e8-e2cac70db22f",
                    "code" : "MomBy1",
                    "bindingPath" : "momBy1",
                    "bindingField" : "momBy1"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段2",
                    "id" : "ed85fe23-e3ed-476e-b487-f0a7d2b8b4cd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "ed85fe23-e3ed-476e-b487-f0a7d2b8b4cd",
                    "code" : "MomBy2",
                    "bindingPath" : "momBy2",
                    "bindingField" : "momBy2"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段3",
                    "id" : "f49224f6-14c0-4b12-8511-4060fd42dd81",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "f49224f6-14c0-4b12-8511-4060fd42dd81",
                    "code" : "MomBy3",
                    "bindingPath" : "momBy3",
                    "bindingField" : "momBy3"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段4",
                    "id" : "5398848c-9eba-4f96-a234-d26c88f765ea",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "5398848c-9eba-4f96-a234-d26c88f765ea",
                    "code" : "MomBy4",
                    "bindingPath" : "momBy4",
                    "bindingField" : "momBy4"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段5",
                    "id" : "64759c05-3e8d-4af7-806e-2c074d2e7703",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "64759c05-3e8d-4af7-806e-2c074d2e7703",
                    "code" : "MomBy5",
                    "bindingPath" : "momBy5",
                    "bindingField" : "momBy5"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段6",
                    "id" : "584dd2d9-402b-4a08-a289-054bc1f911dd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "584dd2d9-402b-4a08-a289-054bc1f911dd",
                    "code" : "MomBy6",
                    "bindingPath" : "momBy6",
                    "bindingField" : "momBy6"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段7",
                    "id" : "98c67666-2e82-4e08-b44f-e8a47a7f7f74",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "98c67666-2e82-4e08-b44f-e8a47a7f7f74",
                    "code" : "MomBy7",
                    "bindingPath" : "momBy7",
                    "bindingField" : "momBy7"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段8",
                    "id" : "b23e30e7-b8aa-4f54-85d6-181efa8dabed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "b23e30e7-b8aa-4f54-85d6-181efa8dabed",
                    "code" : "MomBy8",
                    "bindingPath" : "momBy8",
                    "bindingField" : "momBy8"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段9",
                    "id" : "ac454a9c-6600-4acc-8bd8-3eee0f50e089",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "ac454a9c-6600-4acc-8bd8-3eee0f50e089",
                    "code" : "MomBy9",
                    "bindingPath" : "momBy9",
                    "bindingField" : "momBy9"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段10",
                    "id" : "a07d8b1c-dd46-419c-baab-d49ea78420b8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "a07d8b1c-dd46-419c-baab-d49ea78420b8",
                    "code" : "MomBy10",
                    "bindingPath" : "momBy10",
                    "bindingField" : "momBy10"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "0bb7ff40-1fe7-4eeb-aecd-4ddb1b2a5336",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo0bb7",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "创建人",
                        "id" : "0bb7ff40-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "创建时间",
                        "id" : "0bb7ff40-1961-459e-8e08-c613ea144d1c",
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
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "最后修改人",
                        "id" : "0bb7ff40-db7d-4441-a911-2d11ca7e8a44",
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
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "最后修改时间",
                        "id" : "0bb7ff40-495b-4f29-a8fa-30644dd72fe6",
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
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "0bb7ff40-1fe7-4eeb-aecd-4ddb1b2a5336",
                    "code" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "6f25ff84-d89e-4d7b-b78c-1f1ac9844902",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "6f25ff84-d89e-4d7b-b78c-1f1ac9844902",
                    "code" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据所属车间",
                    "id" : "76d934b7-df0e-402a-adda-38c0b37cd489",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "WorkshopId",
                    "label" : "workshopId",
                    "originalId" : "76d934b7-df0e-402a-adda-38c0b37cd489",
                    "code" : "WorkshopId",
                    "bindingPath" : "workshopId",
                    "bindingField" : "workshopId"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "DgMomFgmWeldDetail",
                  "displayName" : "焊缝明细BE"
                },
                "label" : "dgMomFgmWeldDetails",
                "code" : "DgMomFgmWeldDetail"
              } ],
              "name" : "DgMomFgmWeldMain",
              "displayName" : "焊缝主表BE"
            },
            "label" : "dgMomFgmWeldMains",
            "code" : "DgMomFgmWeldMain"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DgMomFgmWeldMainZ_state_machine",
          "name" : "焊缝列表信息Z_frm",
          "uri" : "6727cb1f-1d54-4b70-939e-3c6ef1aeecd0",
          "code" : "DgMomFgmWeldMainZ_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊缝主表BE",
          "fields" : [ ],
          "stateMachine" : "DgMomFgmWeldMainZ_state_machine",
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
              "value" : "[{\"sortField\":\"MomBy1.MomBy1_MomBy1\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomParentDrawing1\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomParentDrawing2\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomHfbm\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomWeldTypeName\",\"sortType\":0}]",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ce7272b5-f6ea-4f2a-a87b-c3e863df9003",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1600\",\"height\":\"1000\",\"title\":\"焊缝焊材详细信息\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0866",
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
          }, {
            "id" : "9f6a5108-c993-4379-b923-04306465e016",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1600\",\"height\":\"1000\",\"title\":\"焊缝焊材详细信息\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0866",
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
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "焊缝主表BE",
          "fields" : [ {
            "type" : "Form",
            "id" : "093978bc-e8a6-423f-8e52-091804df6f6a",
            "fieldName" : "momWeldName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "WI名称"
            }
          }, {
            "type" : "Form",
            "id" : "0c56d9ea-980f-401f-a3d5-e0c4cc4be831",
            "fieldName" : "momBy1_MomBy1_MomParentDrawing1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4fe8da31-791b-48dc-8bf9-08df85c19995",
            "fieldName" : "momBy1_MomBy1_MomParentDrawing2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "13e96a2c-7d89-429d-b415-b214eba68fff",
            "fieldName" : "momBy1_MomBy1_MomHfbm",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
            "fieldName" : "momBy1_MomBy1_MomWeldTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3682d18c-5a15-4426-99b5-fc64b23038a8",
            "fieldName" : "momBy1_MomBy1_MomParentMaterial1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4ec8bc10-1330-49f1-b211-cd836af6492f",
            "fieldName" : "momBy1_MomBy1_MomParentOutDiameter1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "55c03baf-c65d-40dc-8ae8-4ced7515aefc",
            "fieldName" : "momBy1_MomBy1_MomParentWallThickness1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4f93cae6-99b9-4f77-a0de-bddc905a1b8c",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveType1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "825b9a20-6eb6-4001-b875-ab9a2296176d",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveAngle1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f870dfeb-59e3-4efc-ba9f-d29b3b7da3fc",
            "fieldName" : "momBy1_MomBy1_MomParentMaterial2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "40fc65c7-04c2-402c-a5de-8c9253b095d4",
            "fieldName" : "momBy1_MomBy1_MomParentOutDiameter2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "309faa78-85f7-4644-960c-56459e9c3695",
            "fieldName" : "momBy1_MomBy1_MomParentWallThickness2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "680c0e01-24d0-4efa-ac57-b525626eeb4b",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveType2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6229820c-3770-4c51-8cbd-99b32585fd24",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveAngle2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ed311379-0d25-439e-812f-985556d10167",
            "fieldName" : "momBy1_MomBy1_MomBy1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件图号"
            }
          }, {
            "type" : "Form",
            "id" : "5324c9d9-59d4-4078-af10-6c2f9caca7fb",
            "fieldName" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件版本"
            }
          }, {
            "type" : "Form",
            "id" : "5d4aa1cd-12eb-472d-bb15-8922249bd2bb",
            "fieldName" : "momBy1_MomBy1_MomBy9",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "母材1序号"
            }
          }, {
            "type" : "Form",
            "id" : "9cce4500-d416-4a51-85c8-b4887a6f234d",
            "fieldName" : "momBy1_MomBy1_MomBy10",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "母材2序号"
            }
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
                  "id" : "8fc254a3-a916-47a2-b4e9-9aa077ef3cd4",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "8fc254a3-a916-47a2-b4e9-9aa077ef3cd4",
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
                  "id" : "d8a25378-1f93-47be-9a4f-d7c242e940cd",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "d8a25378-1f93-47be-9a4f-d7c242e940cd",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "093978bc-e8a6-423f-8e52-091804df6f6a",
                  "labelCode" : "MomWeldName",
                  "code" : "MomWeldName",
                  "name" : "WI名称",
                  "control" : {
                    "id" : "093978bc-e8a6-423f-8e52-091804df6f6a",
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
                  "id" : "e01a9e01-91d9-4efb-a5d3-6e1394663928",
                  "labelCode" : "MomDescription",
                  "code" : "MomDescription",
                  "name" : "描述",
                  "control" : {
                    "id" : "e01a9e01-91d9-4efb-a5d3-6e1394663928",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7c0442de-d8b0-4e87-9b55-9919862413b7",
                  "labelCode" : "MomRemark",
                  "code" : "MomRemark",
                  "name" : "备注",
                  "control" : {
                    "id" : "7c0442de-d8b0-4e87-9b55-9919862413b7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ad317189-e692-45a9-8d59-926945b104a2",
                  "labelCode" : "MomBy1.MomBy1",
                  "code" : "MomBy1",
                  "name" : "备用字段1(部件焊缝ID)",
                  "control" : {
                    "id" : "ad317189-e692-45a9-8d59-926945b104a2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d9fa1dcd-1caa-4b57-89b0-7a33b75b714a",
                  "labelCode" : "MomBy1.MomBy1_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "d9fa1dcd-1caa-4b57-89b0-7a33b75b714a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0c56d9ea-980f-401f-a3d5-e0c4cc4be831",
                  "labelCode" : "MomBy1.MomBy1_MomParentDrawing1",
                  "code" : "MomParentDrawing1",
                  "name" : "母材1图号",
                  "control" : {
                    "id" : "0c56d9ea-980f-401f-a3d5-e0c4cc4be831",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4fe8da31-791b-48dc-8bf9-08df85c19995",
                  "labelCode" : "MomBy1.MomBy1_MomParentDrawing2",
                  "code" : "MomParentDrawing2",
                  "name" : "母材2图号",
                  "control" : {
                    "id" : "4fe8da31-791b-48dc-8bf9-08df85c19995",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "13e96a2c-7d89-429d-b415-b214eba68fff",
                  "labelCode" : "MomBy1.MomBy1_MomHfbm",
                  "code" : "MomHfbm",
                  "name" : "焊缝编码范围",
                  "control" : {
                    "id" : "13e96a2c-7d89-429d-b415-b214eba68fff",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
                  "labelCode" : "MomBy1.MomBy1_MomWeldTypeName",
                  "code" : "MomWeldTypeName",
                  "name" : "焊缝类型",
                  "control" : {
                    "id" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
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
                  "id" : "3682d18c-5a15-4426-99b5-fc64b23038a8",
                  "labelCode" : "MomBy1.MomBy1_MomParentMaterial1",
                  "code" : "MomParentMaterial1",
                  "name" : "母材1材质",
                  "control" : {
                    "id" : "3682d18c-5a15-4426-99b5-fc64b23038a8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4ec8bc10-1330-49f1-b211-cd836af6492f",
                  "labelCode" : "MomBy1.MomBy1_MomParentOutDiameter1",
                  "code" : "MomParentOutDiameter1",
                  "name" : "母材1外径",
                  "control" : {
                    "id" : "4ec8bc10-1330-49f1-b211-cd836af6492f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "55c03baf-c65d-40dc-8ae8-4ced7515aefc",
                  "labelCode" : "MomBy1.MomBy1_MomParentWallThickness1",
                  "code" : "MomParentWallThickness1",
                  "name" : "母材1壁厚",
                  "control" : {
                    "id" : "55c03baf-c65d-40dc-8ae8-4ced7515aefc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4f93cae6-99b9-4f77-a0de-bddc905a1b8c",
                  "labelCode" : "MomBy1.MomBy1_MomParentGrooveType1",
                  "code" : "MomParentGrooveType1",
                  "name" : "母材1坡口形式",
                  "control" : {
                    "id" : "4f93cae6-99b9-4f77-a0de-bddc905a1b8c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "825b9a20-6eb6-4001-b875-ab9a2296176d",
                  "labelCode" : "MomBy1.MomBy1_MomParentGrooveAngle1",
                  "code" : "MomParentGrooveAngle1",
                  "name" : "母材1坡口角度",
                  "control" : {
                    "id" : "825b9a20-6eb6-4001-b875-ab9a2296176d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f870dfeb-59e3-4efc-ba9f-d29b3b7da3fc",
                  "labelCode" : "MomBy1.MomBy1_MomParentMaterial2",
                  "code" : "MomParentMaterial2",
                  "name" : "母材2材质",
                  "control" : {
                    "id" : "f870dfeb-59e3-4efc-ba9f-d29b3b7da3fc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "40fc65c7-04c2-402c-a5de-8c9253b095d4",
                  "labelCode" : "MomBy1.MomBy1_MomParentOutDiameter2",
                  "code" : "MomParentOutDiameter2",
                  "name" : "母材2外径",
                  "control" : {
                    "id" : "40fc65c7-04c2-402c-a5de-8c9253b095d4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "309faa78-85f7-4644-960c-56459e9c3695",
                  "labelCode" : "MomBy1.MomBy1_MomParentWallThickness2",
                  "code" : "MomParentWallThickness2",
                  "name" : "母材2壁厚",
                  "control" : {
                    "id" : "309faa78-85f7-4644-960c-56459e9c3695",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "680c0e01-24d0-4efa-ac57-b525626eeb4b",
                  "labelCode" : "MomBy1.MomBy1_MomParentGrooveType2",
                  "code" : "MomParentGrooveType2",
                  "name" : "母材2坡口形式",
                  "control" : {
                    "id" : "680c0e01-24d0-4efa-ac57-b525626eeb4b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6229820c-3770-4c51-8cbd-99b32585fd24",
                  "labelCode" : "MomBy1.MomBy1_MomParentGrooveAngle2",
                  "code" : "MomParentGrooveAngle2",
                  "name" : "母材2坡口角度",
                  "control" : {
                    "id" : "6229820c-3770-4c51-8cbd-99b32585fd24",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ed311379-0d25-439e-812f-985556d10167",
                  "labelCode" : "MomBy1.MomBy1_MomBy1",
                  "code" : "MomBy1",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "ed311379-0d25-439e-812f-985556d10167",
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
                  "id" : "88fe50af-3bc9-4c1b-8627-368a4b51b3cd",
                  "labelCode" : "MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber",
                  "code" : "MomVersionNumber(MomTopBomLevel)",
                  "name" : "部件版本",
                  "control" : {
                    "id" : "88fe50af-3bc9-4c1b-8627-368a4b51b3cd",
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
                  "id" : "9a794607-fe3a-405b-97e4-40c237319aeb",
                  "labelCode" : "MomBy2",
                  "code" : "MomBy2",
                  "name" : "备用字段2 （是否转明细状态）",
                  "control" : {
                    "id" : "9a794607-fe3a-405b-97e4-40c237319aeb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "308f5ef0-e40a-42c8-9ea3-c5027ba3c340",
                  "labelCode" : "MomBy3",
                  "code" : "MomBy3",
                  "name" : "备用字段3",
                  "control" : {
                    "id" : "308f5ef0-e40a-42c8-9ea3-c5027ba3c340",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "17752f60-7cec-4588-9279-3564d9d7d863",
                  "labelCode" : "MomBy4",
                  "code" : "MomBy4",
                  "name" : "备用字段4",
                  "control" : {
                    "id" : "17752f60-7cec-4588-9279-3564d9d7d863",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4cbd633f-bdfa-4e20-b0dc-70d1ee54773a",
                  "labelCode" : "MomBy5",
                  "code" : "MomBy5",
                  "name" : "备用字段5",
                  "control" : {
                    "id" : "4cbd633f-bdfa-4e20-b0dc-70d1ee54773a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ac0875ca-1517-4201-a6c1-5ab800c31d30",
                  "labelCode" : "MomBy6",
                  "code" : "MomBy6",
                  "name" : "备用字段6",
                  "control" : {
                    "id" : "ac0875ca-1517-4201-a6c1-5ab800c31d30",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "54f6c15e-54ae-48af-9248-b63c525e51fd",
                  "labelCode" : "MomBy7",
                  "code" : "MomBy7",
                  "name" : "备用字段7",
                  "control" : {
                    "id" : "54f6c15e-54ae-48af-9248-b63c525e51fd",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e254ab3d-d055-4fa5-8cb7-628cca442d8c",
                  "labelCode" : "MomBy8",
                  "code" : "MomBy8",
                  "name" : "备用字段8",
                  "control" : {
                    "id" : "e254ab3d-d055-4fa5-8cb7-628cca442d8c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "81fdcb58-c1e3-41c9-bf38-a59103e99882",
                  "labelCode" : "MomBy9",
                  "code" : "MomBy9",
                  "name" : "备用字段9",
                  "control" : {
                    "id" : "81fdcb58-c1e3-41c9-bf38-a59103e99882",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6f526eb4-c80d-4292-9121-33db5eaf53e6",
                  "labelCode" : "MomBy10",
                  "code" : "MomBy10",
                  "name" : "备用字段10",
                  "control" : {
                    "id" : "6f526eb4-c80d-4292-9121-33db5eaf53e6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a24547ae-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "a24547ae-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a24547ae-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "a24547ae-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "a24547ae-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "a24547ae-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a24547ae-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "a24547ae-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "6415e2b4-f64d-4bf2-b50f-798da92f5c05",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "6415e2b4-f64d-4bf2-b50f-798da92f5c05",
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
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "768d1931-df7c-4e85-9229-2fef68ac977c",
                  "labelCode" : "WorkshopId",
                  "code" : "WorkshopId",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "768d1931-df7c-4e85-9229-2fef68ac977c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "ed311379-0d25-439e-812f-985556d10167",
                  "labelCode" : "MomBy1.MomBy1_MomBy1",
                  "code" : "MomBy1",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "ed311379-0d25-439e-812f-985556d10167",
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
                  "id" : "88fe50af-3bc9-4c1b-8627-368a4b51b3cd",
                  "labelCode" : "MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber",
                  "code" : "MomVersionNumber(MomTopBomLevel)",
                  "name" : "部件版本",
                  "control" : {
                    "id" : "88fe50af-3bc9-4c1b-8627-368a4b51b3cd",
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
                  "id" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
                  "labelCode" : "MomBy1.MomBy1_MomWeldTypeName",
                  "code" : "MomWeldTypeName",
                  "name" : "焊缝类型",
                  "control" : {
                    "id" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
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
                } ],
                "formId" : "DgMomFgmWeldMainZ",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'焊缝列表信息Z'}}</h4>"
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
                  "items" : [ {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog2",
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
                    "click" : "rootviewmodelopenDialog1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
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
              }, {
                "id" : "modalcontainer_0866",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DgMomFgmWeldMainTK-23b9-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DgMomFgmWeldMainTK-23b9-component-DgMomFgmWeldMainTK-root-component"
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
              "dataSource" : "dgMomFgmWeldMains",
              "fields" : [ {
                "id" : "momBy1_MomBy1_MomBy1_ed311379_1ab7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomBy1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomBy1",
                  "field" : "ed311379-0d25-439e-812f-985556d10167",
                  "fullPath" : "MomBy1.MomBy1_MomBy1"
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
                "id" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber_5324c9d9_g3bs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件版本",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber",
                  "field" : "5324c9d9-59d4-4078-af10-6c2f9caca7fb",
                  "fullPath" : "MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBy1.momBy1_MomTopBomLevel_MomVersionNumber",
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
              }, {
                "id" : "momWeldName_093978bc_zrgw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "WI名称",
                "captionTemplate" : null,
                "dataField" : "momWeldName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldName",
                  "field" : "093978bc-e8a6-423f-8e52-091804df6f6a",
                  "fullPath" : "MomWeldName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 300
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
                "id" : "momBy1_MomBy1_MomHfbm_13e96a2c_l2h9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝编码范围",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomHfbm",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomHfbm",
                  "field" : "13e96a2c-7d89-429d-b415-b214eba68fff",
                  "fullPath" : "MomBy1.MomBy1_MomHfbm"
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
                "id" : "momBy1_MomBy1_MomParentDrawing1_0c56d9ea_s353",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1图号",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentDrawing1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentDrawing1",
                  "field" : "0c56d9ea-980f-401f-a3d5-e0c4cc4be831",
                  "fullPath" : "MomBy1.MomBy1_MomParentDrawing1"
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
                "id" : "momBy1_MomBy1_MomBy9_5d4aa1cd_m0o2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1序号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomBy9",
                  "field" : "5d4aa1cd-12eb-472d-bb15-8922249bd2bb",
                  "fullPath" : "MomBy1.MomBy1_MomBy9"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBy1.momBy1_MomBy9",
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
              }, {
                "id" : "momBy1_MomBy1_MomParentMaterial1_3682d18c_n4xn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1材质",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentMaterial1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentMaterial1",
                  "field" : "3682d18c-5a15-4426-99b5-fc64b23038a8",
                  "fullPath" : "MomBy1.MomBy1_MomParentMaterial1"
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
                "id" : "momBy1_MomBy1_MomParentOutDiameter1_4ec8bc10_lj8u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1外径",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentOutDiameter1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentOutDiameter1",
                  "field" : "4ec8bc10-1330-49f1-b211-cd836af6492f",
                  "fullPath" : "MomBy1.MomBy1_MomParentOutDiameter1"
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
                "id" : "momBy1_MomBy1_MomParentWallThickness1_55c03baf_p0me",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1壁厚",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentWallThickness1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentWallThickness1",
                  "field" : "55c03baf-c65d-40dc-8ae8-4ced7515aefc",
                  "fullPath" : "MomBy1.MomBy1_MomParentWallThickness1"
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
                "id" : "momBy1_MomBy1_MomParentGrooveType1_4f93cae6_3q8u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1坡口形式",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentGrooveType1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentGrooveType1",
                  "field" : "4f93cae6-99b9-4f77-a0de-bddc905a1b8c",
                  "fullPath" : "MomBy1.MomBy1_MomParentGrooveType1"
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
                "id" : "momBy1_MomBy1_MomParentGrooveAngle1_825b9a20_dlva",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材1坡口角度",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentGrooveAngle1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentGrooveAngle1",
                  "field" : "825b9a20-6eb6-4001-b875-ab9a2296176d",
                  "fullPath" : "MomBy1.MomBy1_MomParentGrooveAngle1"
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
                "id" : "momBy1_MomBy1_MomParentDrawing2_4fe8da31_gj0k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2图号",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentDrawing2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentDrawing2",
                  "field" : "4fe8da31-791b-48dc-8bf9-08df85c19995",
                  "fullPath" : "MomBy1.MomBy1_MomParentDrawing2"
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
                "id" : "momBy1_MomBy1_MomBy10_9cce4500_u0lb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2序号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomBy10",
                  "field" : "9cce4500-d416-4a51-85c8-b4887a6f234d",
                  "fullPath" : "MomBy1.MomBy1_MomBy10"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBy1.momBy1_MomBy10",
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
              }, {
                "id" : "momBy1_MomBy1_MomParentMaterial2_f870dfeb_e2pc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2材质",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentMaterial2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentMaterial2",
                  "field" : "f870dfeb-59e3-4efc-ba9f-d29b3b7da3fc",
                  "fullPath" : "MomBy1.MomBy1_MomParentMaterial2"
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
                "id" : "momBy1_MomBy1_MomParentOutDiameter2_40fc65c7_33yu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2外径",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentOutDiameter2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentOutDiameter2",
                  "field" : "40fc65c7-04c2-402c-a5de-8c9253b095d4",
                  "fullPath" : "MomBy1.MomBy1_MomParentOutDiameter2"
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
                "id" : "momBy1_MomBy1_MomParentWallThickness2_309faa78_v6t9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2壁厚",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentWallThickness2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentWallThickness2",
                  "field" : "309faa78-85f7-4644-960c-56459e9c3695",
                  "fullPath" : "MomBy1.MomBy1_MomParentWallThickness2"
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
                "id" : "momBy1_MomBy1_MomParentGrooveType2_680c0e01_4q84",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2坡口形式",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentGrooveType2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentGrooveType2",
                  "field" : "680c0e01-24d0-4efa-ac57-b525626eeb4b",
                  "fullPath" : "MomBy1.MomBy1_MomParentGrooveType2"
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
                "id" : "momBy1_MomBy1_MomParentGrooveAngle2_6229820c_ziku",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材2坡口角度",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomParentGrooveAngle2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomParentGrooveAngle2",
                  "field" : "6229820c-3770-4c51-8cbd-99b32585fd24",
                  "fullPath" : "MomBy1.MomBy1_MomParentGrooveAngle2"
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
                "id" : "momBy1_MomBy1_MomWeldTypeName_5afd8fc7_wf44",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝类型名称",
                "captionTemplate" : null,
                "dataField" : "momBy1.momBy1_MomWeldTypeName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1_MomBy1_MomWeldTypeName",
                  "field" : "5afd8fc7-a02d-412b-a99b-5eeb7e4ad567",
                  "fullPath" : "MomBy1.MomBy1_MomWeldTypeName"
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
              "fitColumns" : true,
              "autoFitColumns" : true,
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
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "ce7272b5-f6ea-4f2a-a87b-c3e863df9003",
            "handler" : "openDialog"
          }, {
            "host" : "9f6a5108-c993-4379-b923-04306465e016",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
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
        "metadataId" : "1a600baf-dcaf-4bc0-b524-3680746572a9",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "[{\"sortField\":\"MomBy1.MomBy1_MomBy1\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomParentDrawing1\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomParentDrawing2\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomHfbm\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomWeldTypeName\",\"sortType\":0}]",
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
                "id" : "9f6a5108-c993-4379-b923-04306465e016",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1600\",\"height\":\"1000\",\"title\":\"焊缝焊材详细信息\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0866",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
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
                "id" : "ce7272b5-f6ea-4f2a-a87b-c3e863df9003",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1600\",\"height\":\"1000\",\"title\":\"焊缝焊材详细信息\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0866",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "[{\"sortField\":\"MomBy1.MomBy1_MomBy1\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomParentDrawing1\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomParentDrawing2\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomHfbm\",\"sortType\":0},{\"sortField\":\"MomBy1.MomBy1_MomWeldTypeName\",\"sortType\":0}]",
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
        } ],
        "externalComponents" : [ {
          "id" : "DgMomFgmWeldMainTK-23b9-component",
          "uri" : "677f88fe-945c-413e-8053-7cf4e498ca13",
          "name" : "焊缝列表详细信息弹框",
          "code" : "DgMomFgmWeldMainTK",
          "fileName" : "DgMomFgmWeldMainTK.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_0866",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmhfhcxxhcxh-front",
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