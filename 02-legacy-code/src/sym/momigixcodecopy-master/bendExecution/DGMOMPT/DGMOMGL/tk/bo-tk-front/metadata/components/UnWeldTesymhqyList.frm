{
  "Header" : {
    "Code" : "UnWeldTesymhqyList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
    "CertId" : null,
    "Name" : "非常规焊缝模板",
    "FileName" : "UnWeldTesymhqyList.frm",
    "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "非常规焊缝模板",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "a2d9eee4-9908-46f3-a6a9-2ba04f7f6aeb",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "bc0659ae-2430-4982-a7d9-43eeed84ea1d",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
      "Code" : "UnWeldTesymhqyList.frm",
      "Name" : "UnWeldTesymhqyList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "a2d9eee4-9908-46f3-a6a9-2ba04f7f6aeb",
    "Contents" : {
      "module" : {
        "id" : "UnWeldTesymhqyList",
        "code" : "UnWeldTesymhqyList",
        "name" : "非常规焊缝模板",
        "caption" : "非常规焊缝模板",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2025-08-28T06:22:17.441Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "4b87d575-f1d3-4cff-b063-40177c2431b3",
          "eapiCode" : "UnWeldTesymhqyList_frm",
          "eapiName" : "非常规焊缝模板_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "voPath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "variables" : [ ],
          "entities" : [ {
            "name" : "非常规焊缝模板",
            "id" : "97d143a8-3341-4fbb-9ce1-70762165b0f0",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "name" : "非常规焊缝模板明细",
                "id" : "a984c322-03a6-45c4-bd5d-cdbe406cd9e1",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "cc3441ba-cf77-420f-a693-1d707adafa1a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "cc3441ba-cf77-420f-a693-1d707adafa1a",
                    "code" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "上级对象主键",
                    "id" : "9c37ca57-97f1-45fb-bbd2-9b4b9c2ef2ce",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "9c37ca57-97f1-45fb-bbd2-9b4b9c2ef2ce",
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "f7581a38-c19c-40fc-a90d-8dbc59783c73",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfoF758",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "创建人",
                        "id" : "f7581a38-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy"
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
                        "name" : "创建时间",
                        "id" : "f7581a38-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "label" : "createdOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "code" : "CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "最后修改人",
                        "id" : "f7581a38-db7d-4441-a911-2d11ca7e8a44",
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
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy"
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
                        "name" : "最后修改时间",
                        "id" : "f7581a38-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "label" : "lastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "code" : "LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "创建人ID",
                        "id" : "f7581a38-a671-4a90-82ba-273972ffa1ab",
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
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "最后修改人ID",
                        "id" : "f7581a38-bc80-478d-a669-a4728588686c",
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
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "f7581a38-c19c-40fc-a90d-8dbc59783c73",
                    "code" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "c2364b33-0467-4352-8f2f-0d566ceaeb22",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "c2364b33-0467-4352-8f2f-0d566ceaeb22",
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "焊缝类型",
                    "id" : "46a19544-ebff-4d85-92d6-c25140ba0f5c",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "焊缝类型",
                        "id" : "cec3fd43-e6e9-4bee-bf89-88b8ccb2a0f2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWeldType.MomWeldType",
                        "label" : "momWeldType",
                        "originalId" : "cec3fd43-e6e9-4bee-bf89-88b8ccb2a0f2",
                        "code" : "MomWeldType",
                        "bindingField" : "momWeldType",
                        "bindingPath" : "momWeldType.momWeldType"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "6248965d-1d45-4aa2-bf2b-2b3bc3bec7ec",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWeldType.MomWeldType_ID",
                        "label" : "momWeldType_ID",
                        "originalId" : "6248965d-1d45-4aa2-bf2b-2b3bc3bec7ec",
                        "code" : "ID",
                        "bindingField" : "momWeldType_MomWeldType_ID",
                        "bindingPath" : "momWeldType.momWeldType_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "焊缝类型名称",
                        "id" : "79e00e13-260c-4e3f-9ee4-bd0514998f78",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 600,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWeldType.MomWeldType_MomWeldTypeName",
                        "label" : "momWeldType_MomWeldTypeName",
                        "originalId" : "79e00e13-260c-4e3f-9ee4-bd0514998f78",
                        "code" : "MomWeldTypeName",
                        "bindingField" : "momWeldType_MomWeldType_MomWeldTypeName",
                        "bindingPath" : "momWeldType.momWeldType_MomWeldTypeName"
                      } ],
                      "primary" : "momWeldType",
                      "name" : "DgMomFgmWeldTypeCeC3",
                      "displayName" : "焊缝类型BE"
                    },
                    "path" : "MomWeldType",
                    "label" : "momWeldType",
                    "originalId" : "46a19544-ebff-4d85-92d6-c25140ba0f5c",
                    "code" : "MomWeldType",
                    "bindingField" : "momWeldType",
                    "bindingPath" : "momWeldType"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "母材材质",
                    "id" : "97b85cf0-d2b8-45d4-8c7e-bb26279609c6",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "母材材质",
                        "id" : "b58d7be3-e08d-4903-be50-2e9afcbc9cda",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWoodMaterial.MomWoodMaterial",
                        "label" : "momWoodMaterial",
                        "originalId" : "b58d7be3-e08d-4903-be50-2e9afcbc9cda",
                        "code" : "MomWoodMaterial",
                        "bindingField" : "momWoodMaterial",
                        "bindingPath" : "momWoodMaterial.momWoodMaterial"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "cea849d5-60f3-4033-9d25-14ccc1a1e3a2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWoodMaterial.MomWoodMaterial_ID",
                        "label" : "momWoodMaterial_ID",
                        "originalId" : "cea849d5-60f3-4033-9d25-14ccc1a1e3a2",
                        "code" : "ID",
                        "bindingField" : "momWoodMaterial_MomWoodMaterial_ID",
                        "bindingPath" : "momWoodMaterial.momWoodMaterial_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "材质",
                        "id" : "462de280-fc38-499b-b359-ec0927fc48ac",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality",
                        "label" : "momWoodMaterial_MomMaterialQuality",
                        "originalId" : "462de280-fc38-499b-b359-ec0927fc48ac",
                        "code" : "MomMaterialQuality",
                        "bindingField" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
                        "bindingPath" : "momWoodMaterial.momWoodMaterial_MomMaterialQuality"
                      } ],
                      "primary" : "momWoodMaterial",
                      "name" : "DGMOMGLHQYCZGLB58d",
                      "displayName" : "材质管理"
                    },
                    "path" : "MomWoodMaterial",
                    "label" : "momWoodMaterial",
                    "originalId" : "97b85cf0-d2b8-45d4-8c7e-bb26279609c6",
                    "code" : "MomWoodMaterial",
                    "bindingField" : "momWoodMaterial",
                    "bindingPath" : "momWoodMaterial"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "子材材质",
                    "id" : "3b3e2783-c3fb-4351-a5bb-d972393429c8",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "子材材质",
                        "id" : "9e28876a-22e2-43ed-b275-7342f0ed3069",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSonMaterial.MomSonMaterial",
                        "label" : "momSonMaterial",
                        "originalId" : "9e28876a-22e2-43ed-b275-7342f0ed3069",
                        "code" : "MomSonMaterial",
                        "bindingField" : "momSonMaterial",
                        "bindingPath" : "momSonMaterial.momSonMaterial"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "07a021c0-58b3-46b4-a8af-32f8a14ccdf5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSonMaterial.MomSonMaterial_ID",
                        "label" : "momSonMaterial_ID",
                        "originalId" : "07a021c0-58b3-46b4-a8af-32f8a14ccdf5",
                        "code" : "ID",
                        "bindingField" : "momSonMaterial_MomSonMaterial_ID",
                        "bindingPath" : "momSonMaterial.momSonMaterial_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "材质",
                        "id" : "dcfa4a9e-51f8-4d6d-a9b0-44509bd94b1b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSonMaterial.MomSonMaterial_MomMaterialQuality",
                        "label" : "momSonMaterial_MomMaterialQuality",
                        "originalId" : "dcfa4a9e-51f8-4d6d-a9b0-44509bd94b1b",
                        "code" : "MomMaterialQuality",
                        "bindingField" : "momSonMaterial_MomSonMaterial_MomMaterialQuality",
                        "bindingPath" : "momSonMaterial.momSonMaterial_MomMaterialQuality"
                      } ],
                      "primary" : "momSonMaterial",
                      "name" : "DGMOMGLHQYCZGL9e28",
                      "displayName" : "材质管理"
                    },
                    "path" : "MomSonMaterial",
                    "label" : "momSonMaterial",
                    "originalId" : "3b3e2783-c3fb-4351-a5bb-d972393429c8",
                    "code" : "MomSonMaterial",
                    "bindingField" : "momSonMaterial",
                    "bindingPath" : "momSonMaterial"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "探伤节点",
                    "id" : "55b4460d-1009-4f60-a424-64f8073ded28",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "探伤节点",
                        "id" : "807ae127-672c-4716-9d34-b01438348384",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionNode.MomInspectionNode",
                        "label" : "momInspectionNode",
                        "originalId" : "807ae127-672c-4716-9d34-b01438348384",
                        "code" : "MomInspectionNode",
                        "bindingField" : "momInspectionNode",
                        "bindingPath" : "momInspectionNode.momInspectionNode"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "e6a0d619-7a9c-45c5-be00-c6e5785d8450",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionNode.MomInspectionNode_ID",
                        "label" : "momInspectionNode_ID",
                        "originalId" : "e6a0d619-7a9c-45c5-be00-c6e5785d8450",
                        "code" : "ID",
                        "bindingField" : "momInspectionNode_MomInspectionNode_ID",
                        "bindingPath" : "momInspectionNode.momInspectionNode_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "探伤节点",
                        "id" : "6fce7e1c-5e21-4161-97bf-4869c006e8b0",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionNode.MomInspectionNode_MomTsNode",
                        "label" : "momInspectionNode_MomTsNode",
                        "originalId" : "6fce7e1c-5e21-4161-97bf-4869c006e8b0",
                        "code" : "MomTsNode",
                        "bindingField" : "momInspectionNode_MomInspectionNode_MomTsNode",
                        "bindingPath" : "momInspectionNode.momInspectionNode_MomTsNode"
                      } ],
                      "primary" : "momInspectionNode",
                      "name" : "DgMomFgmTSnode807a",
                      "displayName" : "探伤节点BE"
                    },
                    "path" : "MomInspectionNode",
                    "label" : "momInspectionNode",
                    "originalId" : "55b4460d-1009-4f60-a424-64f8073ded28",
                    "code" : "MomInspectionNode",
                    "bindingField" : "momInspectionNode",
                    "bindingPath" : "momInspectionNode"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "探伤方式",
                    "id" : "d40bb3ca-9c3a-4e1f-8831-e6a35493e56f",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "探伤方式",
                        "id" : "741419ba-7a4a-49ae-89e4-f79d16c0e4da",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionType.MomInspectionType",
                        "label" : "momInspectionType",
                        "originalId" : "741419ba-7a4a-49ae-89e4-f79d16c0e4da",
                        "code" : "MomInspectionType",
                        "bindingField" : "momInspectionType",
                        "bindingPath" : "momInspectionType.momInspectionType"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "2ddc3796-ccab-4be6-8291-f3cea8c7dff4",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionType.MomInspectionType_ID",
                        "label" : "momInspectionType_ID",
                        "originalId" : "2ddc3796-ccab-4be6-8291-f3cea8c7dff4",
                        "code" : "ID",
                        "bindingField" : "momInspectionType_MomInspectionType_ID",
                        "bindingPath" : "momInspectionType.momInspectionType_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "探伤方式",
                        "id" : "0afe9373-01df-4aa2-bb3e-c9f2a55a7f73",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionType.MomInspectionType_MomTsMethod",
                        "label" : "momInspectionType_MomTsMethod",
                        "originalId" : "0afe9373-01df-4aa2-bb3e-c9f2a55a7f73",
                        "code" : "MomTsMethod",
                        "bindingField" : "momInspectionType_MomInspectionType_MomTsMethod",
                        "bindingPath" : "momInspectionType.momInspectionType_MomTsMethod"
                      } ],
                      "primary" : "momInspectionType",
                      "name" : "DgMomFgmTSmethod7414",
                      "displayName" : "探伤方式BE"
                    },
                    "path" : "MomInspectionType",
                    "label" : "momInspectionType",
                    "originalId" : "d40bb3ca-9c3a-4e1f-8831-e6a35493e56f",
                    "code" : "MomInspectionType",
                    "bindingField" : "momInspectionType",
                    "bindingPath" : "momInspectionType"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "焊缝数量",
                    "id" : "72722659-8ff6-44cf-8e6f-4b492602f9dd",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomWeldNum",
                    "label" : "momWeldNum",
                    "originalId" : "72722659-8ff6-44cf-8e6f-4b492602f9dd",
                    "code" : "MomWeldNum",
                    "bindingField" : "momWeldNum",
                    "bindingPath" : "momWeldNum"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "母材外径",
                    "id" : "baf899e7-c00b-491e-846e-a379005332f5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWoodMaterialWJ",
                    "label" : "momWoodMaterialWJ",
                    "originalId" : "baf899e7-c00b-491e-846e-a379005332f5",
                    "code" : "MomWoodMaterialWJ",
                    "bindingField" : "momWoodMaterialWJ",
                    "bindingPath" : "momWoodMaterialWJ"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "母材壁厚",
                    "id" : "e670d8b2-ffff-4e52-97eb-5a18ea1a8ad0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWoodMaterialBH",
                    "label" : "momWoodMaterialBH",
                    "originalId" : "e670d8b2-ffff-4e52-97eb-5a18ea1a8ad0",
                    "code" : "MomWoodMaterialBH",
                    "bindingField" : "momWoodMaterialBH",
                    "bindingPath" : "momWoodMaterialBH"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "子材外径",
                    "id" : "3637e8b5-1e17-4ea2-adda-db72de771aa7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSonMaterialWJ",
                    "label" : "momSonMaterialWJ",
                    "originalId" : "3637e8b5-1e17-4ea2-adda-db72de771aa7",
                    "code" : "MomSonMaterialWJ",
                    "bindingField" : "momSonMaterialWJ",
                    "bindingPath" : "momSonMaterialWJ"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "子材壁厚",
                    "id" : "7c0d8fe6-f9de-4b2b-860d-fdec9eb64b5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSonMaterialBH",
                    "label" : "momSonMaterialBH",
                    "originalId" : "7c0d8fe6-f9de-4b2b-860d-fdec9eb64b5a",
                    "code" : "MomSonMaterialBH",
                    "bindingField" : "momSonMaterialBH",
                    "bindingPath" : "momSonMaterialBH"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "坡口形式",
                    "id" : "e763ad26-f969-410c-a381-f4b395e84c43",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBreakagePattern",
                    "label" : "momBreakagePattern",
                    "originalId" : "e763ad26-f969-410c-a381-f4b395e84c43",
                    "code" : "MomBreakagePattern",
                    "bindingField" : "momBreakagePattern",
                    "bindingPath" : "momBreakagePattern"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "焊接方法",
                    "id" : "0afba533-6e3f-4c99-bdc2-06f2b676e138",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldingMethod",
                    "label" : "momWeldingMethod",
                    "originalId" : "0afba533-6e3f-4c99-bdc2-06f2b676e138",
                    "code" : "MomWeldingMethod",
                    "bindingField" : "momWeldingMethod",
                    "bindingPath" : "momWeldingMethod"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "探伤比例",
                    "id" : "dbb685a8-0649-4433-92ef-6e65a41c1b47",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInspectionper",
                    "label" : "momInspectionper",
                    "originalId" : "dbb685a8-0649-4433-92ef-6e65a41c1b47",
                    "code" : "MomInspectionper",
                    "bindingField" : "momInspectionper",
                    "bindingPath" : "momInspectionper"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "code" : "MomWeldCode",
                    "label" : "momWeldCode",
                    "name" : "焊缝编码",
                    "id" : "b6cefd52-900f-4304-96a1-590c7e2750e4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldCode",
                    "originalId" : "b6cefd52-900f-4304-96a1-590c7e2750e4",
                    "bindingField" : "momWeldCode",
                    "bindingPath" : "momWeldCode"
                  } ],
                  "primary" : "id",
                  "name" : "UnWeldTemsms",
                  "displayName" : "非常规焊缝模板明细"
                },
                "label" : "unWeldTemsmss",
                "code" : "UnWeldTemsms"
              } ],
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "ae7dd579-c92e-4750-b7a1-d7655695d1f0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "ae7dd579-c92e-4750-b7a1-d7655695d1f0",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id"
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
                "name" : "版本",
                "id" : "b372b31b-ccc9-4ab0-b1df-b87ee86c6cae",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "b372b31b-ccc9-4ab0-b1df-b87ee86c6cae",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "37b6aca6-6d37-4a45-b111-c48a4904018f",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo37b6",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "37b6aca6-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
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
                    "name" : "创建时间",
                    "id" : "37b6aca6-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "37b6aca6-db7d-4441-a911-2d11ca7e8a44",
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
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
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
                    "name" : "最后修改时间",
                    "id" : "37b6aca6-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人ID",
                    "id" : "37b6aca6-a671-4a90-82ba-273972ffa1ab",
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
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人ID",
                    "id" : "37b6aca6-bc80-478d-a669-a4728588686c",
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
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "37b6aca6-6d37-4a45-b111-c48a4904018f",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "632663b8-fcad-44a5-8315-55f5594110ed",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "632663b8-fcad-44a5-8315-55f5594110ed",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "部件类型",
                "id" : "15c7e919-1f13-4277-8195-c17d75173d88",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件类型",
                    "id" : "9ca1c7cb-a571-4b65-9cdd-c024cb8d674b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartType.MomPartType",
                    "label" : "momPartType",
                    "originalId" : "9ca1c7cb-a571-4b65-9cdd-c024cb8d674b",
                    "code" : "MomPartType",
                    "bindingField" : "momPartType",
                    "bindingPath" : "momPartType.momPartType"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "5a9a3774-c5dc-496a-bd8f-a434ca19b59d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartType.MomPartType_ID",
                    "label" : "momPartType_ID",
                    "originalId" : "5a9a3774-c5dc-496a-bd8f-a434ca19b59d",
                    "code" : "ID",
                    "bindingField" : "momPartType_MomPartType_ID",
                    "bindingPath" : "momPartType.momPartType_ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件类型",
                    "id" : "43037e75-cc63-41db-8953-403168558c72",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartType.MomPartType_MomPartType",
                    "label" : "momPartType_MomPartType",
                    "originalId" : "43037e75-cc63-41db-8953-403168558c72",
                    "code" : "MomPartType",
                    "bindingField" : "momPartType_MomPartType_MomPartType",
                    "bindingPath" : "momPartType.momPartType_MomPartType"
                  } ],
                  "primary" : "momPartType",
                  "name" : "DgFgmPartType9ca1",
                  "displayName" : "部件类型"
                },
                "path" : "MomPartType",
                "label" : "momPartType",
                "originalId" : "15c7e919-1f13-4277-8195-c17d75173d88",
                "code" : "MomPartType",
                "bindingField" : "momPartType",
                "bindingPath" : "momPartType"
              }, {
                "$type" : "ComplexField",
                "name" : "车间",
                "id" : "c9434ef9-6dfd-4396-98d8-5b816990e128",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "车间",
                    "id" : "fd91d920-65c8-4dd1-9c73-f41d2e787a6b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShop.MomWorkShop",
                    "label" : "momWorkShop",
                    "originalId" : "fd91d920-65c8-4dd1-9c73-f41d2e787a6b",
                    "code" : "MomWorkShop",
                    "bindingField" : "momWorkShop",
                    "bindingPath" : "momWorkShop.momWorkShop"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "5bf9ae34-539d-45d7-a918-e885fbb2f31f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShop.MomWorkShop_ID",
                    "label" : "momWorkShop_ID",
                    "originalId" : "5bf9ae34-539d-45d7-a918-e885fbb2f31f",
                    "code" : "ID",
                    "bindingField" : "momWorkShop_MomWorkShop_ID",
                    "bindingPath" : "momWorkShop.momWorkShop_ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂名称",
                    "id" : "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShop.MomWorkShop_MomFactoryName",
                    "label" : "momWorkShop_MomFactoryName",
                    "originalId" : "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
                    "code" : "MomFactoryName",
                    "bindingField" : "momWorkShop_MomWorkShop_MomFactoryName",
                    "bindingPath" : "momWorkShop.momWorkShop_MomFactoryName"
                  } ],
                  "primary" : "momWorkShop",
                  "name" : "GCJMSYMGCGLFd91",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkShop",
                "label" : "momWorkShop",
                "originalId" : "c9434ef9-6dfd-4396-98d8-5b816990e128",
                "code" : "MomWorkShop",
                "bindingField" : "momWorkShop",
                "bindingPath" : "momWorkShop"
              }, {
                "$type" : "ComplexField",
                "name" : "制造标准",
                "id" : "ddfba886-30e7-4587-830e-61c4af9b369f",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "制造标准",
                    "id" : "99507340-38d0-4a7c-b78c-65d8e2a74bf4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMakeStandard.MomMakeStandard",
                    "label" : "momMakeStandard",
                    "originalId" : "99507340-38d0-4a7c-b78c-65d8e2a74bf4",
                    "code" : "MomMakeStandard",
                    "bindingField" : "momMakeStandard",
                    "bindingPath" : "momMakeStandard.momMakeStandard"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "3dbd2421-a46e-4671-acdf-1660e27fd65f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMakeStandard.MomMakeStandard_ID",
                    "label" : "momMakeStandard_ID",
                    "originalId" : "3dbd2421-a46e-4671-acdf-1660e27fd65f",
                    "code" : "ID",
                    "bindingField" : "momMakeStandard_MomMakeStandard_ID",
                    "bindingPath" : "momMakeStandard.momMakeStandard_ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "标准名称",
                    "id" : "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMakeStandard.MomMakeStandard_MomLevelName",
                    "label" : "momMakeStandard_MomLevelName",
                    "originalId" : "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
                    "code" : "MomLevelName",
                    "bindingField" : "momMakeStandard_MomMakeStandard_MomLevelName",
                    "bindingPath" : "momMakeStandard.momMakeStandard_MomLevelName"
                  } ],
                  "primary" : "momMakeStandard",
                  "name" : "DGMOMGLYJYZZJY9950",
                  "displayName" : "制造检验标准"
                },
                "path" : "MomMakeStandard",
                "label" : "momMakeStandard",
                "originalId" : "ddfba886-30e7-4587-830e-61c4af9b369f",
                "code" : "MomMakeStandard",
                "bindingField" : "momMakeStandard",
                "bindingPath" : "momMakeStandard"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "表单名称",
                "id" : "91a96864-a11c-4135-b648-c886b6d6264c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFormInfo",
                "label" : "momFormInfo",
                "originalId" : "91a96864-a11c-4135-b648-c886b6d6264c",
                "code" : "MomFormInfo",
                "bindingField" : "momFormInfo",
                "bindingPath" : "momFormInfo"
              } ],
              "primary" : "id",
              "name" : "UnconvenlWeldTems",
              "displayName" : "非常规焊缝模板"
            },
            "label" : "unconvenlWeldTemss",
            "code" : "UnconvenlWeldTems"
          } ],
          "name" : "非常规焊缝模板_frm",
          "id" : "df4653d0-62dc-443f-aa15-295ca8431a2c",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "UnWeldTesymhqyList_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/UnWeldTesymhqyList_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "非常规焊缝模板",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "8d4732c6-0d3c-4d89-a94e-6dde76ddd044",
            "code" : "rootRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}",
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
            "id" : "fb05189f-7f8f-400e-8b4a-d527a8d8ae76",
            "code" : "rootOpenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6772"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "5a42a7ca-1df6-427e-bb46-713baf2c95da",
            "code" : "rootOpenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6772"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "5499cc98-cad4-4cb6-ba38-8e19a5c2d1aa",
            "code" : "rootOpenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6772"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndView1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "47e6f658-6216-41f2-831b-123678ce78d9",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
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
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableValidation" : false,
          "enableUnifiedSession" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "非常规焊缝模板",
          "fields" : [ {
            "type" : "Form",
            "id" : "37b6aca6-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "37b6aca6-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "37b6aca6-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "37b6aca6-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "43037e75-cc63-41db-8953-403168558c72",
            "fieldName" : "momPartType_MomPartType_MomPartType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
            "fieldName" : "momWorkShop_MomWorkShop_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "车间名称"
            }
          }, {
            "type" : "Form",
            "id" : "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
            "fieldName" : "momMakeStandard_MomMakeStandard_MomLevelName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "91a96864-a11c-4135-b648-c886b6d6264c",
            "fieldName" : "momFormInfo",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "code" : "LoadNavList1",
            "name" : "加载导航列表数据",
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
            "handlerName" : "LoadNavList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "code" : "LoadSubList1",
            "name" : "加载子列表数据",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/#{left-data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "#{right-data-grid-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e3fcf179-966a-48e3-8fa3-6fbd3c02545a",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rootviewmodelFilter1"
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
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
        }, {
          "id" : "right-data-grid-component-viewmodel",
          "code" : "right-data-grid-component-viewmodel",
          "name" : "非常规焊缝模板明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "f7581a38-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f7581a38-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f7581a38-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f7581a38-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "79e00e13-260c-4e3f-9ee4-bd0514998f78",
            "fieldName" : "momWeldType_MomWeldType_MomWeldTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "焊缝类型"
            }
          }, {
            "type" : "Form",
            "id" : "462de280-fc38-499b-b359-ec0927fc48ac",
            "fieldName" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "母材材质"
            }
          }, {
            "type" : "Form",
            "id" : "dcfa4a9e-51f8-4d6d-a9b0-44509bd94b1b",
            "fieldName" : "momSonMaterial_MomSonMaterial_MomMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "子材材质"
            }
          }, {
            "type" : "Form",
            "id" : "6fce7e1c-5e21-4161-97bf-4869c006e8b0",
            "fieldName" : "momInspectionNode_MomInspectionNode_MomTsNode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0afe9373-01df-4aa2-bb3e-c9f2a55a7f73",
            "fieldName" : "momInspectionType_MomInspectionType_MomTsMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "72722659-8ff6-44cf-8e6f-4b492602f9dd",
            "fieldName" : "momWeldNum",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "baf899e7-c00b-491e-846e-a379005332f5",
            "fieldName" : "momWoodMaterialWJ",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e670d8b2-ffff-4e52-97eb-5a18ea1a8ad0",
            "fieldName" : "momWoodMaterialBH",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3637e8b5-1e17-4ea2-adda-db72de771aa7",
            "fieldName" : "momSonMaterialWJ",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7c0d8fe6-f9de-4b2b-860d-fdec9eb64b5a",
            "fieldName" : "momSonMaterialBH",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e763ad26-f969-410c-a381-f4b395e84c43",
            "fieldName" : "momBreakagePattern",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0afba533-6e3f-4c99-bdc2-06f2b676e138",
            "fieldName" : "momWeldingMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dbb685a8-0649-4433-92ef-6e65a41c1b47",
            "fieldName" : "momInspectionper",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b6cefd52-900f-4304-96a1-590c7e2750e4",
            "fieldName" : "momWeldCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/unWeldTemsmss/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "code" : "RouteToAdd1",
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
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "code" : "RouteToEdit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c383dcc6-1270-473a-9b71-78d695788231",
            "code" : "RouteToView1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/unWeldTemsmss",
          "parent" : "root-viewmodel",
          "enableValidation" : false,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-navigate f-page-is-grid-grid"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'非常规焊缝模板'}}</h4>",
                    "__parentId__" : "header-title-container"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false,
                  "__parentId__" : "header-nav"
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
                    "disable" : false,
                    "text" : "新增",
                    "visible" : true,
                    "click" : "rootOpenDialog1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootOpenDialog2",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "查看",
                    "visible" : true,
                    "click" : "rootOpenDialog3",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootRemoveRows1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default",
                  "__parentId__" : "header-nav"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false,
                "__parentId__" : "page-header"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "root-layout"
            }, {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "content-splitter",
                "type" : "Splitter",
                "appearance" : {
                  "class" : "f-page-content f-utils-flex-column"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "content-list",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-col-h6 f-page-content-nav"
                  },
                  "size" : null,
                  "resizable" : true,
                  "resizeHandlers" : "s",
                  "contents" : [ {
                    "id" : "left-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "left-data-grid-component",
                    "visible" : true,
                    "__parentId__" : "content-list"
                  } ],
                  "visible" : true,
                  "__parentId__" : "content-splitter"
                }, {
                  "id" : "content-main",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-page-content-main"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "right-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "right-data-grid-component",
                    "visible" : true,
                    "__parentId__" : "content-main"
                  }, {
                    "id" : "modalcontainer_6772",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "UnWeldTesymhqyCard-47ae-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "UnWeldTesymhqyCard-47ae-component-UnWeldTesymhqyCard-root-component",
                    "__parentId__" : "content-main"
                  } ],
                  "visible" : true,
                  "resizable" : false,
                  "resizeHandlers" : "",
                  "__parentId__" : "content-splitter"
                } ],
                "visible" : true,
                "orientation" : "horizontal",
                "__parentId__" : "main-container"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "root-layout"
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false,
            "__parentId__" : "root-component"
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
        }, {
          "id" : "left-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "left-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "LoadNavList1",
          "contents" : [ {
            "id" : "left-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-nav"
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
              "id" : "list-filter-container-okc6",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-okc6",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "91a96864-a11c-4135-b648-c886b6d6264c",
                  "labelCode" : "MomFormInfo",
                  "code" : "MomFormInfo",
                  "name" : "表单名称",
                  "control" : {
                    "id" : "91a96864-a11c-4135-b648-c886b6d6264c",
                    "controltype" : "text",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : "",
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "43037e75-cc63-41db-8953-403168558c72",
                  "labelCode" : "MomPartType.MomPartType_MomPartType",
                  "code" : "MomPartType",
                  "name" : "部件类型",
                  "control" : {
                    "id" : "43037e75-cc63-41db-8953-403168558c72",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3",
                    "uri" : "UnconvenlWeldTems.momPartType_MomPartType_MomPartType",
                    "idField" : "id",
                    "valueField" : "momPartType",
                    "textField" : "momPartType",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
                    "editable" : false,
                    "displayName" : "部件类型帮助",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyPartTypeHelp",
                    "conditions" : [ {
                      "filterField" : "MomDataType",
                      "filterNode" : null,
                      "value" : "质量",
                      "extenalParameter" : [ ],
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
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "mapFields" : null
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
                  "labelCode" : "MomWorkShop.MomWorkShop_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "车间名称",
                  "control" : {
                    "id" : "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "UnconvenlWeldTems.momWorkShop_MomWorkShop_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
                    "editable" : false,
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
                      "rbracket" : "",
                      "lbracket" : "",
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
                      "rbracket" : "",
                      "lbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "mapFields" : null
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
                  "labelCode" : "MomMakeStandard.MomMakeStandard_MomLevelName",
                  "code" : "MomLevelName",
                  "name" : "制造标准",
                  "control" : {
                    "id" : "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "9691d9c9-8e2e-44fa-b321-ff5f2cb25cc5",
                    "uri" : "UnconvenlWeldTems.momMakeStandard_MomMakeStandard_MomLevelName",
                    "idField" : "id",
                    "valueField" : "momLevelName",
                    "textField" : "momLevelName",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
                    "editable" : false,
                    "displayName" : "制造检验标准",
                    "type" : "ViewObject",
                    "helpCode" : "zzjybzgzy",
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 50,
                    "mapFields" : null
                  },
                  "placeHolder" : ""
                } ],
                "liveSearch" : false,
                "alLeft" : true,
                "autoWidth" : false,
                "filterClass" : "",
                "autoLabel" : true,
                "query" : "leftdatagridcomponentviewmodelFilter1",
                "binding" : null,
                "disable" : false,
                "showReminder" : false,
                "showExtendInSidebar" : true,
                "visible" : true,
                "searchChange" : null,
                "clearSelectedText" : "清空筛选",
                "clear" : null,
                "defaultEmptyValueSearch" : false
              } ],
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "unconvenlWeldTemss",
              "fields" : [ {
                "id" : "momFormInfo_91a96864_t8dg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "表单名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFormInfo",
                  "field" : "91a96864-a11c-4135-b648-c886b6d6264c",
                  "fullPath" : "MomFormInfo"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momFormInfo",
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
                "id" : "momPartType_MomPartType_MomPartType_43037e75_n87p",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件类型",
                "captionTemplate" : null,
                "dataField" : "momPartType.momPartType_MomPartType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartType_MomPartType_MomPartType",
                  "field" : "43037e75-cc63-41db-8953-403168558c72",
                  "fullPath" : "MomPartType.MomPartType_MomPartType"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWorkShop_MomWorkShop_MomFactoryName_ffa8e7f2_xdi2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "车间名称",
                "captionTemplate" : null,
                "dataField" : "momWorkShop.momWorkShop_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkShop_MomWorkShop_MomFactoryName",
                  "field" : "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
                  "fullPath" : "MomWorkShop.MomWorkShop_MomFactoryName"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momMakeStandard_MomMakeStandard_MomLevelName_e2f772b3_dec9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "标准名称",
                "captionTemplate" : null,
                "dataField" : "momMakeStandard.momMakeStandard_MomLevelName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMakeStandard_MomMakeStandard_MomLevelName",
                  "field" : "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
                  "fullPath" : "MomMakeStandard.MomMakeStandard_MomLevelName"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedBy_37b6aca6_1q2b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "37b6aca6-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedOn_37b6aca6_zt7o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "37b6aca6-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momCreateEdit_LastChangedBy_37b6aca6_7kni",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "37b6aca6-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_LastChangedOn_37b6aca6_neai",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "37b6aca6-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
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
              "groupTotalText" : "",
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "onSelectionChange" : "LoadSubList1",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : null,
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
              "emptyDataHeight" : 240,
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "__parentId__" : "left-data-grid-section"
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "left-data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
        }, {
          "id" : "right-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "right-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "right-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-main"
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
            "enableAccordion" : "true",
            "accordionMode" : "default",
            "showHeader" : false,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "right-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "unWeldTemsmss",
              "fields" : [ {
                "id" : "momWeldType_MomWeldType_MomWeldTypeName_79e00e13_06qx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝类型",
                "captionTemplate" : null,
                "dataField" : "momWeldType.momWeldType_MomWeldTypeName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldType_MomWeldType_MomWeldTypeName",
                  "field" : "79e00e13-260c-4e3f-9ee4-bd0514998f78",
                  "fullPath" : "MomWeldType.MomWeldType_MomWeldTypeName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWeldCode_b6cefd52_hapg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldCode",
                  "field" : "b6cefd52-900f-4304-96a1-590c7e2750e4",
                  "fullPath" : "MomWeldCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 180
                },
                "readonly" : false,
                "dataField" : "momWeldCode",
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
                "id" : "momWeldNum_72722659_jo2k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝数量",
                "captionTemplate" : null,
                "dataField" : "momWeldNum",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldNum",
                  "field" : "72722659-8ff6-44cf-8e6f-4b492602f9dd",
                  "fullPath" : "MomWeldNum"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false
              }, {
                "id" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality_462de280_5hvy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材材质",
                "captionTemplate" : null,
                "dataField" : "momWoodMaterial.momWoodMaterial_MomMaterialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
                  "field" : "462de280-fc38-499b-b359-ec0927fc48ac",
                  "fullPath" : "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWoodMaterialWJ_baf899e7_6em7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材外径",
                "captionTemplate" : null,
                "dataField" : "momWoodMaterialWJ",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWoodMaterialWJ",
                  "field" : "baf899e7-c00b-491e-846e-a379005332f5",
                  "fullPath" : "MomWoodMaterialWJ"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWoodMaterialBH_e670d8b2_u9py",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材壁厚",
                "captionTemplate" : null,
                "dataField" : "momWoodMaterialBH",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWoodMaterialBH",
                  "field" : "e670d8b2-ffff-4e52-97eb-5a18ea1a8ad0",
                  "fullPath" : "MomWoodMaterialBH"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSonMaterial_MomSonMaterial_MomMaterialQuality_dcfa4a9e_pksz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "子材材质",
                "captionTemplate" : null,
                "dataField" : "momSonMaterial.momSonMaterial_MomMaterialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSonMaterial_MomSonMaterial_MomMaterialQuality",
                  "field" : "dcfa4a9e-51f8-4d6d-a9b0-44509bd94b1b",
                  "fullPath" : "MomSonMaterial.MomSonMaterial_MomMaterialQuality"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSonMaterialWJ_3637e8b5_3czj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "子材外径",
                "captionTemplate" : null,
                "dataField" : "momSonMaterialWJ",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSonMaterialWJ",
                  "field" : "3637e8b5-1e17-4ea2-adda-db72de771aa7",
                  "fullPath" : "MomSonMaterialWJ"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSonMaterialBH_7c0d8fe6_88c9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "子材壁厚",
                "captionTemplate" : null,
                "dataField" : "momSonMaterialBH",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSonMaterialBH",
                  "field" : "7c0d8fe6-f9de-4b2b-860d-fdec9eb64b5a",
                  "fullPath" : "MomSonMaterialBH"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momInspectionNode_MomInspectionNode_MomTsNode_6fce7e1c_6vq9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "探伤节点",
                "captionTemplate" : null,
                "dataField" : "momInspectionNode.momInspectionNode_MomTsNode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionNode_MomInspectionNode_MomTsNode",
                  "field" : "6fce7e1c-5e21-4161-97bf-4869c006e8b0",
                  "fullPath" : "MomInspectionNode.MomInspectionNode_MomTsNode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momInspectionType_MomInspectionType_MomTsMethod_0afe9373_11po",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "探伤方式",
                "captionTemplate" : null,
                "dataField" : "momInspectionType.momInspectionType_MomTsMethod",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionType_MomInspectionType_MomTsMethod",
                  "field" : "0afe9373-01df-4aa2-bb3e-c9f2a55a7f73",
                  "fullPath" : "MomInspectionType.MomInspectionType_MomTsMethod"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momBreakagePattern_e763ad26_mjap",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "坡口形式",
                "captionTemplate" : null,
                "dataField" : "momBreakagePattern",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBreakagePattern",
                  "field" : "e763ad26-f969-410c-a381-f4b395e84c43",
                  "fullPath" : "MomBreakagePattern"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWeldingMethod_0afba533_3p8w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊接方法",
                "captionTemplate" : null,
                "dataField" : "momWeldingMethod",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldingMethod",
                  "field" : "0afba533-6e3f-4c99-bdc2-06f2b676e138",
                  "fullPath" : "MomWeldingMethod"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momInspectionper_dbb685a8_gdsd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "探伤比例",
                "captionTemplate" : null,
                "dataField" : "momInspectionper",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionper",
                  "field" : "dbb685a8-0649-4433-92ef-6e65a41c1b47",
                  "fullPath" : "MomInspectionper"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedBy_f7581a38_gmgu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "f7581a38-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedOn_f7581a38_rjf8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "f7581a38-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momCreateEdit_LastChangedBy_f7581a38_g2ry",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "f7581a38-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_LastChangedOn_f7581a38_mrgc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "f7581a38-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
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
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "styler" : null,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : false,
              "pageChange" : null,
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
              "emptyDataHeight" : 240,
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "__parentId__" : "right-data-grid-section",
              "allowEmpty" : true
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "right-data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
        } ],
        "webcmds" : [ {
          "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListListController.webcmd",
          "refedHandlers" : [ {
            "host" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "handler" : "LoadNavList"
          }, {
            "host" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "handler" : "LoadSubList"
          }, {
            "host" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "handler" : "Remove"
          }, {
            "host" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "handler" : "RouteToAdd"
          }, {
            "host" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "handler" : "RouteToEdit"
          }, {
            "host" : "c383dcc6-1270-473a-9b71-78d695788231",
            "handler" : "RouteToView"
          }, {
            "host" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "handler" : "ChangePage"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "8d4732c6-0d3c-4d89-a94e-6dde76ddd044",
            "handler" : "RemoveRows"
          }, {
            "host" : "e3fcf179-966a-48e3-8fa3-6fbd3c02545a",
            "handler" : "Filter"
          } ]
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "fb05189f-7f8f-400e-8b4a-d527a8d8ae76",
            "handler" : "openDialog"
          }, {
            "host" : "5a42a7ca-1df6-427e-bb46-713baf2c95da",
            "handler" : "openDialog"
          }, {
            "host" : "5499cc98-cad4-4cb6-ba38-8e19a5c2d1aa",
            "handler" : "openDialog"
          } ]
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "47e6f658-6216-41f2-831b-123678ce78d9",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-tk-front",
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
            "command" : "LoadNavList1",
            "path" : "root-viewmodel.left-data-grid-component-viewmodel.LoadNavList1",
            "componentId" : "left-data-grid-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "UnWeldTesymhqyCard-47ae-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "UnWeldTesymhqyList",
          "invoke" : "load",
          "invokeComponentId" : "left-data-grid-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "a2d9eee4-9908-46f3-a6a9-2ba04f7f6aeb",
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
                "id" : "fb05189f-7f8f-400e-8b4a-d527a8d8ae76",
                "label" : "rootOpenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6772"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                "id" : "5a42a7ca-1df6-427e-bb46-713baf2c95da",
                "label" : "rootOpenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6772"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}"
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
                "id" : "5499cc98-cad4-4cb6-ba38-8e19a5c2d1aa",
                "label" : "rootOpenDialog3",
                "name" : "弹出窗口3",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6772"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndView1\"}"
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
                "id" : "8d4732c6-0d3c-4d89-a94e-6dde76ddd044",
                "label" : "rootRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}",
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
            "id" : "list-filter-okc6",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "query",
                "name" : "查询事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "e3fcf179-966a-48e3-8fa3-6fbd3c02545a",
                "label" : "leftdatagridcomponentviewmodelFilter1",
                "name" : "过滤列表数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "rootviewmodelFilter1"
                }, {
                  "name" : "frameId",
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
        }, {
          "sourceComponent" : {
            "id" : "left-data-grid",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onSelectionChange",
                "name" : "行切换事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
                "label" : "LoadSubList1",
                "name" : "加载子列表数据",
                "handlerName" : "LoadSubList",
                "params" : [ {
                  "name" : "fid",
                  "shownName" : "待加载列表数据的父对象标识",
                  "value" : "{DATA~/#{left-data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "子列表组件标识",
                  "value" : "#{right-data-grid-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "left-data-grid-component",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
                "label" : "LoadNavList1",
                "name" : "加载导航列表数据",
                "handlerName" : "LoadNavList",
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
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "UnWeldTesymhqyCard-47ae-component",
          "uri" : "53ca798b-9fec-4992-bce1-5f7f9c2c3cc3",
          "name" : "非常规焊缝模板卡片",
          "code" : "UnWeldTesymhqyCard",
          "fileName" : "UnWeldTesymhqyCard.frm",
          "filePath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "保存点击",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_6772",
          "useIsolateJs" : false,
          "projectName" : "bo-tk-front",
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
        "formRulePushMode" : "pushToVO",
        "combineFormMode" : "strict",
        "enableServerSideChangeDetection" : false
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}