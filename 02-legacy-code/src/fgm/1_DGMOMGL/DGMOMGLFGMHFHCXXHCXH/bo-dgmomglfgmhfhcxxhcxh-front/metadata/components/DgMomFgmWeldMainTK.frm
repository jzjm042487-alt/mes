{
  "Header" : {
    "Code" : "DgMomFgmWeldMainTK",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
    "CertId" : null,
    "Name" : "焊缝列表详细信息弹框",
    "FileName" : "DgMomFgmWeldMainTK.frm",
    "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "677f88fe-945c-413e-8053-7cf4e498ca13",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "e91cb8ed-ee16-426b-a4c1-22381e659830",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
      "Code" : "DgMomFgmWeldMainTK.frm",
      "Name" : "DgMomFgmWeldMainTK.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "677f88fe-945c-413e-8053-7cf4e498ca13",
    "Contents" : {
      "module" : {
        "id" : "DgMomFgmWeldMainTK",
        "code" : "DgMomFgmWeldMainTK",
        "name" : "焊缝列表详细信息弹框",
        "caption" : "焊缝列表详细信息弹框",
        "type" : "Module",
        "creator" : "FGM",
        "creationDate" : "2023-07-05T03:50:51.139Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "279748cb-9faf-4c3c-9de1-3c37472ae229",
          "eapiCode" : "DgMomFgmWeldMainTK_frm",
          "eapiName" : "焊缝列表详细信息弹框_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front",
          "name" : "焊缝列表详细信息弹框_frm",
          "id" : "5dd6a8c5-9ee5-40dd-8a7f-2cad1acbbc4f",
          "sourceType" : "vo",
          "code" : "DgMomFgmWeldMainTK_frm",
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DgMomFgmWeldMainTK_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "焊缝主表BE",
            "id" : "3eb2c4c6-9cfc-49a2-84c3-0034efc5875e",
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
                "id" : "26938ba1-55ac-4456-857d-616a43d038e8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "26938ba1-55ac-4456-857d-616a43d038e8",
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
                "id" : "65521fc8-4da0-4495-8336-cf28a389c0f4",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "65521fc8-4da0-4495-8336-cf28a389c0f4",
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
                "id" : "67c967af-4a36-4ad8-ad6f-f40e1b9ce975",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWeldName",
                "label" : "momWeldName",
                "originalId" : "67c967af-4a36-4ad8-ad6f-f40e1b9ce975",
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
                "id" : "a3612afa-b589-45e1-802f-11550c242650",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDescription",
                "label" : "momDescription",
                "originalId" : "a3612afa-b589-45e1-802f-11550c242650",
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
                "id" : "b22505af-efa5-4071-bfdc-7d454293ef25",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomRemark",
                "label" : "momRemark",
                "originalId" : "b22505af-efa5-4071-bfdc-7d454293ef25",
                "code" : "MomRemark",
                "bindingPath" : "momRemark",
                "bindingField" : "momRemark"
              }, {
                "$type" : "ComplexField",
                "name" : "备用字段1(部件焊缝ID)",
                "id" : "7638e689-8c8f-4bf1-970b-f06f3dbd3cb2",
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
                    "id" : "e60fbd9c-6208-4a70-a6f8-75d5de75fa67",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_ID",
                    "label" : "momBy1_ID",
                    "originalId" : "e60fbd9c-6208-4a70-a6f8-75d5de75fa67",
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
                    "id" : "3185e4e8-cf2c-45d8-bda6-10592749863e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentDrawing1",
                    "label" : "momBy1_MomParentDrawing1",
                    "originalId" : "3185e4e8-cf2c-45d8-bda6-10592749863e",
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
                    "id" : "33bdddd4-85a9-4b00-a52d-c94a20772a71",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentDrawing2",
                    "label" : "momBy1_MomParentDrawing2",
                    "originalId" : "33bdddd4-85a9-4b00-a52d-c94a20772a71",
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
                    "id" : "a2f4a404-aa55-49c2-b00d-ed2c545a7f04",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomHfbm",
                    "label" : "momBy1_MomHfbm",
                    "originalId" : "a2f4a404-aa55-49c2-b00d-ed2c545a7f04",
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
                    "id" : "dda44b43-8176-4cb6-95e6-879d145cb5b4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomWeldTypeName",
                    "label" : "momBy1_MomWeldTypeName",
                    "originalId" : "dda44b43-8176-4cb6-95e6-879d145cb5b4",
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
                    "id" : "e9200d9d-94c2-4d27-8014-32d31eb4aafd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentMaterial1",
                    "label" : "momBy1_MomParentMaterial1",
                    "originalId" : "e9200d9d-94c2-4d27-8014-32d31eb4aafd",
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
                    "id" : "8fe56398-dd32-4d8c-890b-ca86154d5b0e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentOutDiameter1",
                    "label" : "momBy1_MomParentOutDiameter1",
                    "originalId" : "8fe56398-dd32-4d8c-890b-ca86154d5b0e",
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
                    "id" : "0bdfdb3b-a64b-4af9-a81d-ae50a2c5e1f3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentWallThickness1",
                    "label" : "momBy1_MomParentWallThickness1",
                    "originalId" : "0bdfdb3b-a64b-4af9-a81d-ae50a2c5e1f3",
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
                    "id" : "a260882a-3130-437c-97d5-3cc1f9768173",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveType1",
                    "label" : "momBy1_MomParentGrooveType1",
                    "originalId" : "a260882a-3130-437c-97d5-3cc1f9768173",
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
                    "id" : "c0b5dc2a-3950-461e-aaef-8e03956845eb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveAngle1",
                    "label" : "momBy1_MomParentGrooveAngle1",
                    "originalId" : "c0b5dc2a-3950-461e-aaef-8e03956845eb",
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
                    "id" : "17df1381-f53e-443b-9c17-27545976d18c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentMaterial2",
                    "label" : "momBy1_MomParentMaterial2",
                    "originalId" : "17df1381-f53e-443b-9c17-27545976d18c",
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
                    "id" : "97e35a6e-ee47-4c78-a748-9d9e287b2884",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentOutDiameter2",
                    "label" : "momBy1_MomParentOutDiameter2",
                    "originalId" : "97e35a6e-ee47-4c78-a748-9d9e287b2884",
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
                    "id" : "4a27340d-217b-408c-9f72-aa19d8268c8c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentWallThickness2",
                    "label" : "momBy1_MomParentWallThickness2",
                    "originalId" : "4a27340d-217b-408c-9f72-aa19d8268c8c",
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
                    "id" : "0ee66117-b0f8-4a8a-92ec-daa69d797173",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveType2",
                    "label" : "momBy1_MomParentGrooveType2",
                    "originalId" : "0ee66117-b0f8-4a8a-92ec-daa69d797173",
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
                    "id" : "c2799ddb-41fc-4902-981e-aa4f7e405523",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomParentGrooveAngle2",
                    "label" : "momBy1_MomParentGrooveAngle2",
                    "originalId" : "c2799ddb-41fc-4902-981e-aa4f7e405523",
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
                    "id" : "7064d233-9a1a-4249-8bde-74971b6434c9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomBy1",
                    "label" : "momBy1_MomBy1",
                    "originalId" : "7064d233-9a1a-4249-8bde-74971b6434c9",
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
                    "id" : "4dc89335-68eb-4b6f-b809-4777c1da5100",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber",
                    "label" : "momBy1_MomTopBomLevel_MomVersionNumber",
                    "originalId" : "4dc89335-68eb-4b6f-b809-4777c1da5100",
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
                    "id" : "f44599e4-5777-40cd-866e-a5d7cf7d4b55",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1.MomBy1_MomTopBomLevel_MomLevelCode",
                    "label" : "momBy1_MomTopBomLevel_MomLevelCode",
                    "originalId" : "f44599e4-5777-40cd-866e-a5d7cf7d4b55",
                    "code" : "MomLevelCode(MomTopBomLevel)",
                    "bindingPath" : "momBy1.momBy1_MomTopBomLevel_MomLevelCode",
                    "bindingField" : "momBy1_MomBy1_MomTopBomLevel_MomLevelCode"
                  } ],
                  "primary" : "momBy1",
                  "entities" : [ ],
                  "name" : "DgMomFgmPartWeldAd31",
                  "displayName" : "部件焊缝BE"
                },
                "path" : "MomBy1",
                "label" : "momBy1",
                "originalId" : "7638e689-8c8f-4bf1-970b-f06f3dbd3cb2",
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
                "id" : "5e7d4fd5-dbcd-4e5e-8f26-1b646d487f7a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "label" : "momBy2",
                "originalId" : "5e7d4fd5-dbcd-4e5e-8f26-1b646d487f7a",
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
                "id" : "3e70c3f9-0f72-4d31-ac5b-28de9694607b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "label" : "momBy3",
                "originalId" : "3e70c3f9-0f72-4d31-ac5b-28de9694607b",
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
                "id" : "359d7bf4-5a7d-447d-8643-81fe279fa789",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "label" : "momBy4",
                "originalId" : "359d7bf4-5a7d-447d-8643-81fe279fa789",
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
                "id" : "e75bf4a8-370f-4e91-bd9a-ce738ebf5f74",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "label" : "momBy5",
                "originalId" : "e75bf4a8-370f-4e91-bd9a-ce738ebf5f74",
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
                "id" : "81387c08-cad1-4a08-87f1-5fa5f8c449ff",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "label" : "momBy6",
                "originalId" : "81387c08-cad1-4a08-87f1-5fa5f8c449ff",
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
                "id" : "0380438b-8406-42ef-a587-1a83d0cff672",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "label" : "momBy7",
                "originalId" : "0380438b-8406-42ef-a587-1a83d0cff672",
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
                "id" : "b9218111-ce83-4481-9ee5-8dc79dee363e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "label" : "momBy8",
                "originalId" : "b9218111-ce83-4481-9ee5-8dc79dee363e",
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
                "id" : "5ce9e886-ce4c-4f95-8531-025c172cda40",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "label" : "momBy9",
                "originalId" : "5ce9e886-ce4c-4f95-8531-025c172cda40",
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
                "id" : "dd92f8d0-f6b2-4988-a182-fe6380fdaf49",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "label" : "momBy10",
                "originalId" : "dd92f8d0-f6b2-4988-a182-fe6380fdaf49",
                "code" : "MomBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "7d2143e0-d9b4-4183-8d72-4b7aec4c0322",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo7d21",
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
                    "id" : "7d2143e0-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "7d2143e0-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "7d2143e0-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "7d2143e0-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "7d2143e0-d9b4-4183-8d72-4b7aec4c0322",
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
                "id" : "ec08b8e1-4afd-45a9-811d-8715e85d293f",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "ec08b8e1-4afd-45a9-811d-8715e85d293f",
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
                "id" : "c6805059-a8ce-43fe-985e-030a5dcf1eb4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WorkshopId",
                "label" : "workshopId",
                "originalId" : "c6805059-a8ce-43fe-985e-030a5dcf1eb4",
                "code" : "WorkshopId",
                "bindingPath" : "workshopId",
                "bindingField" : "workshopId"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "焊缝文件BE",
                "id" : "1d94f0c6-5a69-4c23-89d9-5d859743bb6d",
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
                    "id" : "99b9d585-014f-45bb-9815-58793d1f217a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "99b9d585-014f-45bb-9815-58793d1f217a",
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
                    "id" : "1a9928d7-4df4-428c-8f1a-498c080cab05",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "1a9928d7-4df4-428c-8f1a-498c080cab05",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "附件信息",
                    "id" : "dd0bf0f4-f70e-4e21-8270-5f834e97b43d",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfoDD0b",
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
                        "id" : "dd0bf0f4-4fd6-49ff-a18a-f466a068f905",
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
                        "id" : "dd0bf0f4-1497-4526-86f9-290aab400e0b",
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
                        "id" : "dd0bf0f4-dd56-4cab-a54b-577a65f9eb6e",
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
                        "id" : "dd0bf0f4-a1f5-4f6c-9c82-ddb10864c652",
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
                    "originalId" : "dd0bf0f4-f70e-4e21-8270-5f834e97b43d",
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
                    "id" : "f9713a71-1860-4658-bf98-a7a5692d0d68",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "f9713a71-1860-4658-bf98-a7a5692d0d68",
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
                    "id" : "6a6a7274-1366-4ee2-82cb-9f7680957a99",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "6a6a7274-1366-4ee2-82cb-9f7680957a99",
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
                    "id" : "ecda55fb-2b5a-4a66-98e6-fd7e0610c789",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "ecda55fb-2b5a-4a66-98e6-fd7e0610c789",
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
                    "id" : "4ddec5b3-2580-49ba-93c8-836588b6abed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "4ddec5b3-2580-49ba-93c8-836588b6abed",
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
                    "id" : "fb18c51f-be3e-4c12-9347-1cdc355e8667",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "fb18c51f-be3e-4c12-9347-1cdc355e8667",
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
                    "id" : "e2f7e380-5693-42b1-969f-b576c3054be1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "e2f7e380-5693-42b1-969f-b576c3054be1",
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
                    "id" : "5f6a4db0-e3ad-4790-8298-9de7362d0930",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "5f6a4db0-e3ad-4790-8298-9de7362d0930",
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
                    "id" : "b5ae145a-6317-40f3-b228-cf8312964e33",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "b5ae145a-6317-40f3-b228-cf8312964e33",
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
                    "id" : "643b3665-b45c-4d2f-81c4-4ef5776125aa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "643b3665-b45c-4d2f-81c4-4ef5776125aa",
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
                    "id" : "042b84fb-aa8d-4092-b3f4-836bbc64f446",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "042b84fb-aa8d-4092-b3f4-836bbc64f446",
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
                    "id" : "48ca47d0-8538-40be-8e46-7a98d14d0a28",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "48ca47d0-8538-40be-8e46-7a98d14d0a28",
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
                    "id" : "4449d38e-61d0-4e23-9098-950a033c0668",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "4449d38e-61d0-4e23-9098-950a033c0668",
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
                    "id" : "513e8ea6-cea0-4b9c-a14f-f1b925f70b6e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "WorkshopId",
                    "label" : "workshopId",
                    "originalId" : "513e8ea6-cea0-4b9c-a14f-f1b925f70b6e",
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
                "id" : "99ea00db-c037-4bf7-bfa3-2b68989d1c25",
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
                    "id" : "1e0ef345-e31b-46d5-bd52-cd4abb187df6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "1e0ef345-e31b-46d5-bd52-cd4abb187df6",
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
                    "id" : "882d25da-ae88-4e1e-8bcb-9700e0c2e4a4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "882d25da-ae88-4e1e-8bcb-9700e0c2e4a4",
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
                    "id" : "8dec8181-d5d9-441d-a301-d7acd0688e06",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMethodID",
                    "label" : "momWeldMethodID",
                    "originalId" : "8dec8181-d5d9-441d-a301-d7acd0688e06",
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
                    "id" : "cc0182d3-19d2-4616-8894-00c039fe2325",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMethodName",
                    "label" : "momWeldMethodName",
                    "originalId" : "cc0182d3-19d2-4616-8894-00c039fe2325",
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
                    "id" : "bd108998-4e61-4554-976f-3171f9605c07",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterial",
                    "label" : "momWeldMaterial",
                    "originalId" : "bd108998-4e61-4554-976f-3171f9605c07",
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
                    "id" : "5a8729f8-9469-42a5-a63c-5ab160e5ab1b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterialType",
                    "label" : "momWeldMaterialType",
                    "originalId" : "5a8729f8-9469-42a5-a63c-5ab160e5ab1b",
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
                    "id" : "6510a5db-b190-4223-8ac5-d6f5f8d50d9b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterialPH",
                    "label" : "momWeldMaterialPH",
                    "originalId" : "6510a5db-b190-4223-8ac5-d6f5f8d50d9b",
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
                    "id" : "fc01559f-2b5c-4c5a-8ea0-7a9befb6d977",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldMaterialGG",
                    "label" : "momWeldMaterialGG",
                    "originalId" : "fc01559f-2b5c-4c5a-8ea0-7a9befb6d977",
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
                    "id" : "e24292d2-7004-4996-b812-29eb107f347a",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomWeldMaterialYL",
                    "label" : "momWeldMaterialYL",
                    "originalId" : "e24292d2-7004-4996-b812-29eb107f347a",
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
                    "id" : "2f19b6cc-29fe-47b1-98c9-abd71f1e09da",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldingQualificationID",
                    "label" : "momWeldingQualificationID",
                    "originalId" : "2f19b6cc-29fe-47b1-98c9-abd71f1e09da",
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
                    "id" : "e614faaa-1290-441f-a010-f17bae55d5e6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldingQualification",
                    "label" : "momWeldingQualification",
                    "originalId" : "e614faaa-1290-441f-a010-f17bae55d5e6",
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
                    "id" : "f5ad8768-945b-40f3-a799-51a9dec98ad2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "f5ad8768-945b-40f3-a799-51a9dec98ad2",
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
                    "id" : "96a210de-23b0-4a51-ae03-638ddef40e2d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "96a210de-23b0-4a51-ae03-638ddef40e2d",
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
                    "id" : "2bad4ec2-123e-4a9a-b590-6118ead018aa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "2bad4ec2-123e-4a9a-b590-6118ead018aa",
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
                    "id" : "94963f0d-bd15-451e-8ae5-07c08b6fff62",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "94963f0d-bd15-451e-8ae5-07c08b6fff62",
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
                    "id" : "fa4f6199-4e28-496f-a8ed-f74d7775785f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "fa4f6199-4e28-496f-a8ed-f74d7775785f",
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
                    "id" : "85afd8cc-7ee9-431c-9242-01662c92ad53",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "85afd8cc-7ee9-431c-9242-01662c92ad53",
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
                    "id" : "ba6d64be-85af-4ea9-9547-a5d7eac01ae7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "ba6d64be-85af-4ea9-9547-a5d7eac01ae7",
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
                    "id" : "6a689636-a3b9-43ca-a63a-307a36b65ad7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "6a689636-a3b9-43ca-a63a-307a36b65ad7",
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
                    "id" : "23bc73c5-0f24-4864-b810-e9e2dbb1bbb7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "23bc73c5-0f24-4864-b810-e9e2dbb1bbb7",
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
                    "id" : "ce671e35-9eca-4200-9d90-05d2bd8f7cc3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "ce671e35-9eca-4200-9d90-05d2bd8f7cc3",
                    "code" : "MomBy10",
                    "bindingPath" : "momBy10",
                    "bindingField" : "momBy10"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "bbb77f57-f9d0-4525-971a-8013e0f1d670",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfoBBB7",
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
                        "id" : "bbb77f57-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "bbb77f57-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "bbb77f57-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "bbb77f57-495b-4f29-a8fa-30644dd72fe6",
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
                    "originalId" : "bbb77f57-f9d0-4525-971a-8013e0f1d670",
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
                    "id" : "0dea4553-705a-434d-a56a-223ebc0f5d2e",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "0dea4553-705a-434d-a56a-223ebc0f5d2e",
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
                    "id" : "dea2748f-ba6d-4f28-bc43-9f633e41a51f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "WorkshopId",
                    "label" : "workshopId",
                    "originalId" : "dea2748f-ba6d-4f28-bc43-9f633e41a51f",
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
          "id" : "DgMomFgmWeldMainTK_state_machine",
          "name" : "焊缝列表详细信息弹框_frm",
          "uri" : "fca594b4-fe7a-4492-b88d-fd1c7244694d",
          "code" : "DgMomFgmWeldMainTK_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊缝主表BE",
          "fields" : [ ],
          "stateMachine" : "DgMomFgmWeldMainTK_state_machine",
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
            "id" : "31886ca5-b69d-4fef-88eb-741a12dc48f0",
            "code" : "rootviewmodelUploadAndBatchAddRows1",
            "name" : "上传并批量新增行1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "dgMomFgmWeldFiles/fileInfo"
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root"
            }, {
              "name" : "subDirName",
              "shownName" : "子目录名称",
              "value" : ""
            }, {
              "name" : "fileType",
              "shownName" : "附件类型",
              "value" : ""
            } ],
            "handlerName" : "UploadAndBatchAddRows",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f8205027-f083-4c51-8a62-9b2d67034502",
            "code" : "rootviewmodeldownload1",
            "name" : "下载附件1",
            "params" : [ {
              "name" : "attachmentId",
              "shownName" : "附件id",
              "value" : "{DATA~/#{dgmomfgmweldfile-component}/dgMomFgmWeldFiles/fileInfo/attachmentId}"
            }, {
              "name" : "rootId",
              "shownName" : "根目录id",
              "value" : "default-root"
            } ],
            "handlerName" : "download",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6a17f98f-7528-4c76-8399-d1c8817e2aff",
            "code" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
            "name" : "预览指定字段对应的附件1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件UDT字段路径",
              "value" : "dgMomFgmWeldFiles/fileInfo"
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root"
            }, {
              "name" : "ids",
              "shownName" : "要预览的数据的id数组",
              "value" : "{DATA~/#{dgmomfgmweldfile-component}/dgMomFgmWeldFiles/id}"
            } ],
            "handlerName" : "PreviewByAttachmentInfoFieldPath",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "焊缝主表BE",
          "fields" : [ {
            "type" : "Form",
            "id" : "67c967af-4a36-4ad8-ad6f-f40e1b9ce975",
            "fieldName" : "momWeldName",
            "groupId" : "ab37ced4-3363-4aad-8cdd-28647b7aaf73",
            "groupName" : "焊缝信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "WI名称",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "3185e4e8-cf2c-45d8-bda6-10592749863e",
            "fieldName" : "momBy1_MomBy1_MomParentDrawing1",
            "groupId" : "710003f5-ec32-469f-aced-abe562f78914",
            "groupName" : "母材1信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "图号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "33bdddd4-85a9-4b00-a52d-c94a20772a71",
            "fieldName" : "momBy1_MomBy1_MomParentDrawing2",
            "groupId" : "bb69e184-b566-4b84-82fa-150267acc02b",
            "groupName" : "母材2信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "图号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a2f4a404-aa55-49c2-b00d-ed2c545a7f04",
            "fieldName" : "momBy1_MomBy1_MomHfbm",
            "groupId" : "ab37ced4-3363-4aad-8cdd-28647b7aaf73",
            "groupName" : "焊缝信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "dda44b43-8176-4cb6-95e6-879d145cb5b4",
            "fieldName" : "momBy1_MomBy1_MomWeldTypeName",
            "groupId" : "ab37ced4-3363-4aad-8cdd-28647b7aaf73",
            "groupName" : "焊缝信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "e9200d9d-94c2-4d27-8014-32d31eb4aafd",
            "fieldName" : "momBy1_MomBy1_MomParentMaterial1",
            "groupId" : "710003f5-ec32-469f-aced-abe562f78914",
            "groupName" : "母材1信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "材质",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8fe56398-dd32-4d8c-890b-ca86154d5b0e",
            "fieldName" : "momBy1_MomBy1_MomParentOutDiameter1",
            "groupId" : "710003f5-ec32-469f-aced-abe562f78914",
            "groupName" : "母材1信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "外径",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0bdfdb3b-a64b-4af9-a81d-ae50a2c5e1f3",
            "fieldName" : "momBy1_MomBy1_MomParentWallThickness1",
            "groupId" : "710003f5-ec32-469f-aced-abe562f78914",
            "groupName" : "母材1信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "壁厚",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a260882a-3130-437c-97d5-3cc1f9768173",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveType1",
            "groupId" : "710003f5-ec32-469f-aced-abe562f78914",
            "groupName" : "母材1信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "坡口形式",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c0b5dc2a-3950-461e-aaef-8e03956845eb",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveAngle1",
            "groupId" : "710003f5-ec32-469f-aced-abe562f78914",
            "groupName" : "母材1信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "坡口角度",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "17df1381-f53e-443b-9c17-27545976d18c",
            "fieldName" : "momBy1_MomBy1_MomParentMaterial2",
            "groupId" : "bb69e184-b566-4b84-82fa-150267acc02b",
            "groupName" : "母材2信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "材质",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "97e35a6e-ee47-4c78-a748-9d9e287b2884",
            "fieldName" : "momBy1_MomBy1_MomParentOutDiameter2",
            "groupId" : "bb69e184-b566-4b84-82fa-150267acc02b",
            "groupName" : "母材2信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "外径",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "4a27340d-217b-408c-9f72-aa19d8268c8c",
            "fieldName" : "momBy1_MomBy1_MomParentWallThickness2",
            "groupId" : "bb69e184-b566-4b84-82fa-150267acc02b",
            "groupName" : "母材2信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "壁厚",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0ee66117-b0f8-4a8a-92ec-daa69d797173",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveType2",
            "groupId" : "bb69e184-b566-4b84-82fa-150267acc02b",
            "groupName" : "母材2信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "坡口形式",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c2799ddb-41fc-4902-981e-aa4f7e405523",
            "fieldName" : "momBy1_MomBy1_MomParentGrooveAngle2",
            "groupId" : "bb69e184-b566-4b84-82fa-150267acc02b",
            "groupName" : "母材2信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "坡口角度",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "4dc89335-68eb-4b6f-b809-4777c1da5100",
            "fieldName" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber",
            "groupId" : "ab37ced4-3363-4aad-8cdd-28647b7aaf73",
            "groupName" : "焊缝信息",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件版本",
              "readonly" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomfgmweldfile-component-viewmodel",
          "code" : "dgmomfgmweldfile-component-viewmodel",
          "name" : "焊缝文件BE",
          "fields" : [ {
            "type" : "Form",
            "id" : "dd0bf0f4-1497-4526-86f9-290aab400e0b",
            "fieldName" : "fileInfo_FileName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "dd0bf0f4-dd56-4cab-a54b-577a65f9eb6e",
            "fieldName" : "fileInfo_FileSize",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "dd0bf0f4-a1f5-4f6c-9c82-ddb10864c652",
            "fieldName" : "fileInfo_FileCreateTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f9713a71-1860-4658-bf98-a7a5692d0d68",
            "fieldName" : "momBy1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "附件类型",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "6a6a7274-1366-4ee2-82cb-9f7680957a99",
            "fieldName" : "momBy2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "备注"
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgMomFgmWeldFiles",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "11926f2c-1a84-4ea4-8abf-31fb36f185a5",
            "code" : "dgmomfgmweldfileAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3709f333-0ff6-47ad-9c91-7bc57303486f",
            "code" : "dgmomfgmweldfileRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomfgmweldfile-component}/dgMomFgmWeldFiles/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        }, {
          "id" : "dgmomfgmwelddetail-component-viewmodel",
          "code" : "dgmomfgmwelddetail-component-viewmodel",
          "name" : "焊缝明细BE",
          "fields" : [ {
            "type" : "Form",
            "id" : "cc0182d3-19d2-4616-8894-00c039fe2325",
            "fieldName" : "momWeldMethodName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "焊接方法",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5a8729f8-9469-42a5-a63c-5ab160e5ab1b",
            "fieldName" : "momWeldMaterialType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "焊材类型",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "6510a5db-b190-4223-8ac5-d6f5f8d50d9b",
            "fieldName" : "momWeldMaterialPH",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "fc01559f-2b5c-4c5a-8ea0-7a9befb6d977",
            "fieldName" : "momWeldMaterialGG",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "e24292d2-7004-4996-b812-29eb107f347a",
            "fieldName" : "momWeldMaterialYL",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "焊材用量",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "e614faaa-1290-441f-a010-f17bae55d5e6",
            "fieldName" : "momWeldingQualification",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "焊接资质",
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgMomFgmWeldDetails",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "78ae1058-0261-4b4b-aa64-8446f8ac6018",
            "code" : "dgmomfgmwelddetailAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2bace594-8476-4acd-b67f-fbc994028de5",
            "code" : "dgmomfgmwelddetailRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomfgmwelddetail-component}/dgMomFgmWeldDetails/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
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
              "class" : "f-page f-page-card f-page-is-mainsubcard"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'焊缝列表详细信息弹框'}}</h4><div class=\"f-title-pagination\"><span class=\"f-icon f-icon-arrow-w\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem1()\"></span><span class=\"f-icon f-icon-arrow-e\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem2()\"></span></div>"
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
                    "text" : "编辑",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "Save1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "Cancel1",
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
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "like-card-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-like-card"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "detail-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "detail-section",
                    "type" : "Section",
                    "appearance" : {
                      "class" : "f-section-tabs f-section-in-mainsubcard"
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
                    "enableAccordion" : true,
                    "accordionMode" : "default",
                    "showHeader" : false,
                    "headerTemplate" : "",
                    "titleTemplate" : "",
                    "extendedHeaderAreaTemplate" : "",
                    "toolbarTemplate" : "",
                    "extendedAreaTemplate" : "",
                    "contents" : [ {
                      "id" : "detail-tab",
                      "type" : "Tab",
                      "controlSource" : "Farris",
                      "appearance" : {
                        "class" : "f-component-tabs f-tabs-has-grid"
                      },
                      "selected" : "dgmomfgmwelddetail-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomfgmwelddetail-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "焊缝焊材明细",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomfgmwelddetail-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomfgmwelddetail-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomfgmwelddetail-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ ]
                        },
                        "visible" : true
                      }, {
                        "id" : "dgmomfgmweldfile-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "焊缝文件列表",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomfgmweldfile-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomfgmweldfile-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomfgmweldfile-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "tabToolbarItem-5hje",
                            "type" : "TabToolbarItem",
                            "title" : "上传",
                            "disable" : "!viewModel.stateMachine['editable']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelUploadAndBatchAddRows1"
                          }, {
                            "id" : "tabToolbarItem-iq0x",
                            "type" : "TabToolbarItem",
                            "title" : "预览",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelPreviewByAttachmentInfoFieldPath1"
                          }, {
                            "id" : "tabToolbarItem-6wo0",
                            "type" : "TabToolbarItem",
                            "title" : "下载",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodeldownload1"
                          }, {
                            "id" : "dgmomfgmweldfileRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomfgmweldfile-component-viewmodel.dgmomfgmweldfileRemoveItem1"
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "titleLength" : 7,
                      "visible" : true,
                      "currentTabPageInDesignerView" : "dgmomfgmweldfile-tab-page"
                    } ],
                    "isScrollSpyItem" : false,
                    "toolbar" : {
                      "id" : "detail-section-toolbar",
                      "type" : "SectionToolbar",
                      "position" : "inHead",
                      "contents" : [ ]
                    }
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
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
          "id" : "basic-form-component",
          "type" : "Component",
          "viewModel" : "basic-form-viewmodel",
          "componentType" : "form-col-4",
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
            "mainTitle" : "焊缝焊材信息",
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
            "enableAccordion" : true,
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
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "ab37ced4-3363-4aad-8cdd-28647b7aaf73",
                "type" : "FieldSet",
                "title" : "焊缝信息",
                "appearance" : {
                  "class" : "col-12 px-0"
                },
                "collapse" : false,
                "expandText" : "",
                "collapseText" : "",
                "contentTemplate" : null,
                "headerTemplate" : null,
                "contents" : [ {
                  "id" : "momWeldName_67c967af_jqdp",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "WI名称",
                  "appearance" : {
                    "class" : "col-12 col-md-12 col-xl-6 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldName",
                    "field" : "67c967af-4a36-4ad8-ad6f-f40e1b9ce975",
                    "fullPath" : "MomWeldName"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momWeldName",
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
                  "id" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber_4dc89335_x9fd",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件版本",
                  "appearance" : {
                    "class" : "col-12 col-md-12 col-xl-6 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomTopBomLevel_MomVersionNumber",
                    "field" : "4dc89335-68eb-4b6f-b809-4777c1da5100",
                    "fullPath" : "MomBy1.MomBy1_MomTopBomLevel_MomVersionNumber"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomTopBomLevel_MomVersionNumber",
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
                  "id" : "momBy1_MomBy1_MomHfbm_a2f4a404_vyog",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊缝编码范围",
                  "appearance" : {
                    "class" : "col-12 col-md-12 col-xl-6 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomHfbm",
                    "field" : "a2f4a404-aa55-49c2-b00d-ed2c545a7f04",
                    "fullPath" : "MomBy1.MomBy1_MomHfbm"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomHfbm",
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
                  "id" : "momBy1_MomBy1_MomWeldTypeName_dda44b43_fdst",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊缝类型名称",
                  "appearance" : {
                    "class" : "col-12 col-md-12 col-xl-6 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomWeldTypeName",
                    "field" : "dda44b43-8176-4cb6-95e6-879d145cb5b4",
                    "fullPath" : "MomBy1.MomBy1_MomWeldTypeName"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomWeldTypeName",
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
                } ],
                "sectionCollapseVisible" : false,
                "isScrollSpyItem" : false,
                "visible" : true,
                "collapseStateInDesignerView" : false
              }, {
                "id" : "710003f5-ec32-469f-aced-abe562f78914",
                "type" : "FieldSet",
                "title" : "母材1信息",
                "appearance" : {
                  "class" : "col-12 px-0"
                },
                "collapse" : false,
                "expandText" : "",
                "collapseText" : "",
                "contentTemplate" : null,
                "headerTemplate" : null,
                "contents" : [ {
                  "id" : "momBy1_MomBy1_MomParentDrawing1_3185e4e8_ra2c",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "图号",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentDrawing1",
                    "field" : "3185e4e8-cf2c-45d8-bda6-10592749863e",
                    "fullPath" : "MomBy1.MomBy1_MomParentDrawing1"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentDrawing1",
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
                  "id" : "momBy1_MomBy1_MomParentMaterial1_e9200d9d_k18y",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材质",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentMaterial1",
                    "field" : "e9200d9d-94c2-4d27-8014-32d31eb4aafd",
                    "fullPath" : "MomBy1.MomBy1_MomParentMaterial1"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentMaterial1",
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
                  "id" : "momBy1_MomBy1_MomParentOutDiameter1_8fe56398_zjbs",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "外径",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentOutDiameter1",
                    "field" : "8fe56398-dd32-4d8c-890b-ca86154d5b0e",
                    "fullPath" : "MomBy1.MomBy1_MomParentOutDiameter1"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentOutDiameter1",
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
                  "id" : "momBy1_MomBy1_MomParentWallThickness1_0bdfdb3b_sczi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "壁厚",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentWallThickness1",
                    "field" : "0bdfdb3b-a64b-4af9-a81d-ae50a2c5e1f3",
                    "fullPath" : "MomBy1.MomBy1_MomParentWallThickness1"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentWallThickness1",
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
                  "id" : "momBy1_MomBy1_MomParentGrooveType1_a260882a_nasn",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "坡口形式",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentGrooveType1",
                    "field" : "a260882a-3130-437c-97d5-3cc1f9768173",
                    "fullPath" : "MomBy1.MomBy1_MomParentGrooveType1"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentGrooveType1",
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
                  "id" : "momBy1_MomBy1_MomParentGrooveAngle1_c0b5dc2a_ac40",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "坡口角度",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentGrooveAngle1",
                    "field" : "c0b5dc2a-3950-461e-aaef-8e03956845eb",
                    "fullPath" : "MomBy1.MomBy1_MomParentGrooveAngle1"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentGrooveAngle1",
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
                } ],
                "sectionCollapseVisible" : false,
                "isScrollSpyItem" : false,
                "visible" : true,
                "collapseStateInDesignerView" : false
              }, {
                "id" : "bb69e184-b566-4b84-82fa-150267acc02b",
                "type" : "FieldSet",
                "title" : "母材2信息",
                "appearance" : {
                  "class" : "col-12 px-0"
                },
                "collapse" : false,
                "expandText" : "",
                "collapseText" : "",
                "contentTemplate" : null,
                "headerTemplate" : null,
                "contents" : [ {
                  "id" : "momBy1_MomBy1_MomParentDrawing2_33bdddd4_xz7a",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "图号",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentDrawing2",
                    "field" : "33bdddd4-85a9-4b00-a52d-c94a20772a71",
                    "fullPath" : "MomBy1.MomBy1_MomParentDrawing2"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentDrawing2",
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
                  "id" : "momBy1_MomBy1_MomParentMaterial2_17df1381_n5zz",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材质",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentMaterial2",
                    "field" : "17df1381-f53e-443b-9c17-27545976d18c",
                    "fullPath" : "MomBy1.MomBy1_MomParentMaterial2"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentMaterial2",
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
                  "id" : "momBy1_MomBy1_MomParentOutDiameter2_97e35a6e_9utk",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "外径",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentOutDiameter2",
                    "field" : "97e35a6e-ee47-4c78-a748-9d9e287b2884",
                    "fullPath" : "MomBy1.MomBy1_MomParentOutDiameter2"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentOutDiameter2",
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
                  "id" : "momBy1_MomBy1_MomParentWallThickness2_4a27340d_zoa6",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "壁厚",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentWallThickness2",
                    "field" : "4a27340d-217b-408c-9f72-aa19d8268c8c",
                    "fullPath" : "MomBy1.MomBy1_MomParentWallThickness2"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentWallThickness2",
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
                  "id" : "momBy1_MomBy1_MomParentGrooveType2_0ee66117_rhbk",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "坡口形式",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentGrooveType2",
                    "field" : "0ee66117-b0f8-4a8a-92ec-daa69d797173",
                    "fullPath" : "MomBy1.MomBy1_MomParentGrooveType2"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentGrooveType2",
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
                  "id" : "momBy1_MomBy1_MomParentGrooveAngle2_c2799ddb_lroa",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "坡口角度",
                  "appearance" : {
                    "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1_MomBy1_MomParentGrooveAngle2",
                    "field" : "c2799ddb-41fc-4902-981e-aa4f7e405523",
                    "fullPath" : "MomBy1.MomBy1_MomParentGrooveAngle2"
                  },
                  "readonly" : true,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momBy1.momBy1_MomParentGrooveAngle2",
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
                } ],
                "sectionCollapseVisible" : false,
                "isScrollSpyItem" : false,
                "visible" : true,
                "collapseStateInDesignerView" : false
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
        }, {
          "id" : "dgmomfgmweldfile-component",
          "type" : "Component",
          "viewModel" : "dgmomfgmweldfile-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomfgmweldfile-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomfgmweldfile",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgMomFgmWeldFiles",
              "fields" : [ {
                "id" : "fileInfo_FileName_dd0bf0f4_p9cq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件名称",
                "captionTemplate" : null,
                "dataField" : "fileInfo.fileName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileName",
                  "field" : "dd0bf0f4-1497-4526-86f9-290aab400e0b",
                  "fullPath" : "FileInfo.FileName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileName_dd0bf0f4_z0si",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "附件名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileName",
                    "field" : "dd0bf0f4-1497-4526-86f9-290aab400e0b"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 128,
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
                  "path" : "fileInfo.fileName",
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
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "fileInfo_FileSize_dd0bf0f4_lipe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件大小",
                "captionTemplate" : null,
                "dataField" : "fileInfo.fileSize",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileSize",
                  "field" : "dd0bf0f4-dd56-4cab-a54b-577a65f9eb6e",
                  "fullPath" : "FileInfo.FileSize"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileSize_dd0bf0f4_p29d",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "附件大小",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileSize",
                    "field" : "dd0bf0f4-dd56-4cab-a54b-577a65f9eb6e"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 8,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 128,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "fileInfo.fileSize",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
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
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : ".",
                  "customFormat" : "(value, rowData) => {\r\n    value = value / 1024;\r\n    return Math.floor(value*100)/100 + 'KB';\r\n  }"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "fileInfo_FileCreateTime_dd0bf0f4_s7wq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件上传时间",
                "captionTemplate" : null,
                "dataField" : "fileInfo.fileCreateTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileCreateTime",
                  "field" : "dd0bf0f4-a1f5-4f6c-9c82-ddb10864c652",
                  "fullPath" : "FileInfo.FileCreateTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileCreateTime_dd0bf0f4_cia7",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "附件上传时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileCreateTime",
                    "field" : "dd0bf0f4-a1f5-4f6c-9c82-ddb10864c652"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "validation" : null,
                  "value" : null,
                  "editable" : true,
                  "dateRange" : false,
                  "showTime" : true,
                  "showType" : 1,
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                  "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                  "maxValue" : null,
                  "minValue" : null,
                  "disableDates" : [ ],
                  "showWeekNumbers" : false,
                  "dateRangeDatesDelimiter" : "~",
                  "shortcuts" : [ ],
                  "fieldType" : "DateTime",
                  "useDefault" : false,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "path" : "fileInfo.fileCreateTime",
                  "localizationType" : "DateTime",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momBy1_f9713a71_uu2i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件类型",
                "captionTemplate" : null,
                "dataField" : "momBy1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy1",
                  "field" : "f9713a71-1860-4658-bf98-a7a5692d0d68",
                  "fullPath" : "MomBy1"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBy1_f9713a71_au01",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "附件类型",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy1",
                    "field" : "f9713a71-1860-4658-bf98-a7a5692d0d68",
                    "fullPath" : "MomBy1"
                  },
                  "require" : false,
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
                  "path" : "momBy1",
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
                  "isRTControl" : false,
                  "updateOn" : "blur"
                },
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
                "id" : "momBy2_6a6a7274_cdta",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBy2",
                  "field" : "6a6a7274-1366-4ee2-82cb-9f7680957a99",
                  "fullPath" : "MomBy2"
                },
                "appearance" : null,
                "size" : {
                  "width" : 300
                },
                "readonly" : false,
                "dataField" : "momBy2",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBy2_6a6a7274_q41d",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBy2",
                    "field" : "6a6a7274-1366-4ee2-82cb-9f7680957a99",
                    "fullPath" : "MomBy2"
                  },
                  "require" : false,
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
                  "path" : "momBy2",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "size" : null,
              "disable" : false,
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageList" : false,
              "identifyField" : null,
              "multiSelect" : true,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "fieldEditable" : true,
              "fitColumns" : true,
              "autoFitColumns" : true,
              "multiSort" : false,
              "showBorder" : true,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : true,
              "appendRow" : "dgmomfgmweldfileAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
              "rowHeight" : 30,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "maxHeight" : 300,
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
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true
            } ],
            "visible" : true,
            "isScrollspyContainer" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
          "afterViewInit" : null
        }, {
          "id" : "dgmomfgmwelddetail-component",
          "type" : "Component",
          "viewModel" : "dgmomfgmwelddetail-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomfgmwelddetail-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomfgmwelddetail",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgMomFgmWeldDetails",
              "fields" : [ {
                "id" : "momWeldMethodName_cc0182d3_45ug",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊接方法",
                "captionTemplate" : null,
                "dataField" : "momWeldMethodName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldMethodName",
                  "field" : "cc0182d3-19d2-4616-8894-00c039fe2325",
                  "fullPath" : "MomWeldMethodName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldMethodName_cc0182d3_f8v7",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊接方法",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldMethodName",
                    "field" : "cc0182d3-19d2-4616-8894-00c039fe2325"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momWeldMethodName",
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
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momWeldMaterialType_5a8729f8_toc7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材类型",
                "captionTemplate" : null,
                "dataField" : "momWeldMaterialType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldMaterialType",
                  "field" : "5a8729f8-9469-42a5-a63c-5ab160e5ab1b",
                  "fullPath" : "MomWeldMaterialType"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldMaterialType_5a8729f8_qceh",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊材类型",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldMaterialType",
                    "field" : "5a8729f8-9469-42a5-a63c-5ab160e5ab1b"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momWeldMaterialType",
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
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momWeldMaterialPH_6510a5db_lsh2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材牌号",
                "captionTemplate" : null,
                "dataField" : "momWeldMaterialPH",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldMaterialPH",
                  "field" : "6510a5db-b190-4223-8ac5-d6f5f8d50d9b",
                  "fullPath" : "MomWeldMaterialPH"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldMaterialPH_6510a5db_cy5l",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊材牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldMaterialPH",
                    "field" : "6510a5db-b190-4223-8ac5-d6f5f8d50d9b"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momWeldMaterialPH",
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
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momWeldMaterialGG_fc01559f_im76",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材规格",
                "captionTemplate" : null,
                "dataField" : "momWeldMaterialGG",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldMaterialGG",
                  "field" : "fc01559f-2b5c-4c5a-8ea0-7a9befb6d977",
                  "fullPath" : "MomWeldMaterialGG"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldMaterialGG_fc01559f_6fad",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊材规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldMaterialGG",
                    "field" : "fc01559f-2b5c-4c5a-8ea0-7a9befb6d977"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momWeldMaterialGG",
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
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momWeldMaterialYL_e24292d2_fec4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊材用量",
                "captionTemplate" : null,
                "dataField" : "momWeldMaterialYL",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldMaterialYL",
                  "field" : "e24292d2-7004-4996-b812-29eb107f347a",
                  "fullPath" : "MomWeldMaterialYL"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldMaterialYL_e24292d2_ijmv",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "焊材用量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldMaterialYL",
                    "field" : "e24292d2-7004-4996-b812-29eb107f347a"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momWeldMaterialYL",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momWeldingQualification_e614faaa_56ql",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊接资质",
                "captionTemplate" : null,
                "dataField" : "momWeldingQualification",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldingQualification",
                  "field" : "e614faaa-1290-441f-a010-f17bae55d5e6",
                  "fullPath" : "MomWeldingQualification"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldingQualification_e614faaa_bmmm",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊接资质",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldingQualification",
                    "field" : "e614faaa-1290-441f-a010-f17bae55d5e6"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "momWeldingQualification",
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
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              } ],
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "size" : null,
              "disable" : false,
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageList" : false,
              "identifyField" : null,
              "multiSelect" : true,
              "showCheckbox" : true,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "fieldEditable" : true,
              "fitColumns" : true,
              "autoFitColumns" : true,
              "multiSort" : false,
              "showBorder" : true,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : true,
              "appendRow" : "dgmomfgmwelddetailAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
              "rowHeight" : 30,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "maxHeight" : 300,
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
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true
            } ],
            "visible" : true,
            "isScrollspyContainer" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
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
            "host" : "11926f2c-1a84-4ea4-8abf-31fb36f185a5",
            "handler" : "AddItem"
          }, {
            "host" : "3709f333-0ff6-47ad-9c91-7bc57303486f",
            "handler" : "RemoveItem"
          }, {
            "host" : "78ae1058-0261-4b4b-aa64-8446f8ac6018",
            "handler" : "AddItem"
          }, {
            "host" : "2bace594-8476-4acd-b67f-fbc994028de5",
            "handler" : "RemoveItem"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-front/metadata/components",
          "name" : "AttachmentController.webcmd",
          "refedHandlers" : [ {
            "host" : "31886ca5-b69d-4fef-88eb-741a12dc48f0",
            "handler" : "UploadAndBatchAddRows"
          }, {
            "host" : "f8205027-f083-4c51-8a62-9b2d67034502",
            "handler" : "download"
          }, {
            "host" : "6a17f98f-7528-4c76-8399-d1c8817e2aff",
            "handler" : "PreviewByAttachmentInfoFieldPath"
          } ],
          "code" : "AttachmentController",
          "nameSpace" : "Inspur.GS.Gsp.Web.AttachmentCmp"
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
        "metadataId" : "677f88fe-945c-413e-8053-7cf4e498ca13",
        "actions" : [ {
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
                "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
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
            "id" : "tabToolbarItem-5hje",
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
                "id" : "31886ca5-b69d-4fef-88eb-741a12dc48f0",
                "label" : "rootviewmodelUploadAndBatchAddRows1",
                "name" : "上传并批量新增行1",
                "handlerName" : "UploadAndBatchAddRows",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件信息字段路径",
                  "value" : "dgMomFgmWeldFiles/fileInfo"
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root"
                }, {
                  "name" : "subDirName",
                  "shownName" : "子目录名称",
                  "value" : ""
                }, {
                  "name" : "fileType",
                  "shownName" : "附件类型",
                  "value" : ""
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-iq0x",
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
                "id" : "6a17f98f-7528-4c76-8399-d1c8817e2aff",
                "label" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
                "name" : "预览指定字段对应的附件1",
                "handlerName" : "PreviewByAttachmentInfoFieldPath",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件UDT字段路径",
                  "value" : "dgMomFgmWeldFiles/fileInfo"
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root"
                }, {
                  "name" : "ids",
                  "shownName" : "要预览的数据的id数组",
                  "value" : "{DATA~/#{dgmomfgmweldfile-component}/dgMomFgmWeldFiles/id}"
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-6wo0",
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
                "id" : "f8205027-f083-4c51-8a62-9b2d67034502",
                "label" : "rootviewmodeldownload1",
                "name" : "下载附件1",
                "handlerName" : "download",
                "params" : [ {
                  "name" : "attachmentId",
                  "shownName" : "附件id",
                  "value" : "{DATA~/#{dgmomfgmweldfile-component}/dgMomFgmWeldFiles/fileInfo/attachmentId}"
                }, {
                  "name" : "rootId",
                  "shownName" : "根目录id",
                  "value" : "default-root"
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomfgmweldfileRemoveButton",
            "viewModelId" : "dgmomfgmweldfile-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomfgmweldfile-component",
                "viewModelId" : "dgmomfgmweldfile-component-viewmodel"
              },
              "command" : {
                "id" : "3709f333-0ff6-47ad-9c91-7bc57303486f",
                "label" : "dgmomfgmweldfileRemoveItem1",
                "name" : "删除一条子表数据",
                "handlerName" : "RemoveItem",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除子表数据的标识",
                  "value" : "{DATA~/#{dgmomfgmweldfile-component}/dgMomFgmWeldFiles/id}"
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
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomfgmweldfile",
            "viewModelId" : "dgmomfgmweldfile-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomfgmweldfile-component",
                "viewModelId" : "dgmomfgmweldfile-component-viewmodel"
              },
              "command" : {
                "id" : "11926f2c-1a84-4ea4-8abf-31fb36f185a5",
                "label" : "dgmomfgmweldfileAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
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
            "id" : "dataGrid_dgmomfgmwelddetail",
            "viewModelId" : "dgmomfgmwelddetail-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomfgmwelddetail-component",
                "viewModelId" : "dgmomfgmwelddetail-component-viewmodel"
              },
              "command" : {
                "id" : "78ae1058-0261-4b4b-aa64-8446f8ac6018",
                "label" : "dgmomfgmwelddetailAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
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