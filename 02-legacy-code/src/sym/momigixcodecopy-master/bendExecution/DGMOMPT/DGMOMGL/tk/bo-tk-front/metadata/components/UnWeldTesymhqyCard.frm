{
  "Header" : {
    "Code" : "UnWeldTesymhqyCard",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
    "CertId" : null,
    "Name" : "非常规焊缝模板卡片",
    "FileName" : "UnWeldTesymhqyCard.frm",
    "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "非常规焊缝模板卡片",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "53ca798b-9fec-4992-bce1-5f7f9c2c3cc3",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "2ce7865f-4b20-4ba8-beab-1fabe3639786",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
      "Code" : "UnWeldTesymhqyCard.frm",
      "Name" : "UnWeldTesymhqyCard.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "53ca798b-9fec-4992-bce1-5f7f9c2c3cc3",
    "Contents" : {
      "module" : {
        "id" : "UnWeldTesymhqyCard",
        "code" : "UnWeldTesymhqyCard",
        "name" : "非常规焊缝模板卡片",
        "caption" : "非常规焊缝模板卡片",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2025-08-28T06:23:52.073Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "c389f4dd-9dab-43b3-8cea-0959e251e92b",
          "eapiCode" : "UnWeldTesymhqyCard_frm",
          "eapiName" : "非常规焊缝模板卡片_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "voPath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "variables" : [ ],
          "entities" : [ {
            "name" : "非常规焊缝模板",
            "id" : "c55e9c51-ad3f-4106-974b-1368c3c5a310",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "name" : "非常规焊缝模板明细",
                "id" : "41a12f9c-5fe2-4452-b1f9-a9b17d93a31d",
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
                    "id" : "5a8d9a7d-9392-4854-acdc-668a33ff2ecf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "5a8d9a7d-9392-4854-acdc-668a33ff2ecf",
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
                    "id" : "c4a81153-32e6-41f7-8df5-c31befea1442",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "c4a81153-32e6-41f7-8df5-c31befea1442",
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "a3de64f6-4621-4fbe-90c7-c8a1cfeb54ea",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfoA3de",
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
                        "id" : "a3de64f6-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "a3de64f6-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "a3de64f6-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "a3de64f6-495b-4f29-a8fa-30644dd72fe6",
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
                        "id" : "a3de64f6-a671-4a90-82ba-273972ffa1ab",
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
                        "id" : "a3de64f6-bc80-478d-a669-a4728588686c",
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
                    "originalId" : "a3de64f6-4621-4fbe-90c7-c8a1cfeb54ea",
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
                    "id" : "500c9199-ca2d-40c5-957b-1d745902cb9b",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "500c9199-ca2d-40c5-957b-1d745902cb9b",
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "焊缝类型",
                    "id" : "cf7c1b6d-fd1e-42a3-8703-e3351c0bb4ef",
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
                        "id" : "86def079-d879-4175-944e-1858a6fae956",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWeldType.MomWeldType_ID",
                        "label" : "momWeldType_ID",
                        "originalId" : "86def079-d879-4175-944e-1858a6fae956",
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
                        "id" : "3d4df132-8c8d-4593-b245-4f130742c989",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 600,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWeldType.MomWeldType_MomWeldTypeName",
                        "label" : "momWeldType_MomWeldTypeName",
                        "originalId" : "3d4df132-8c8d-4593-b245-4f130742c989",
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
                    "originalId" : "cf7c1b6d-fd1e-42a3-8703-e3351c0bb4ef",
                    "code" : "MomWeldType",
                    "bindingField" : "momWeldType",
                    "bindingPath" : "momWeldType"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "母材材质",
                    "id" : "6338f71a-f552-4912-b8b6-c71b521df0f9",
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
                        "id" : "d8da4b61-cf0a-4f38-931a-745c3b7c9011",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWoodMaterial.MomWoodMaterial_ID",
                        "label" : "momWoodMaterial_ID",
                        "originalId" : "d8da4b61-cf0a-4f38-931a-745c3b7c9011",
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
                        "id" : "9fd1946d-26fb-43b0-a522-a4c25a451cbf",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality",
                        "label" : "momWoodMaterial_MomMaterialQuality",
                        "originalId" : "9fd1946d-26fb-43b0-a522-a4c25a451cbf",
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
                    "originalId" : "6338f71a-f552-4912-b8b6-c71b521df0f9",
                    "code" : "MomWoodMaterial",
                    "bindingField" : "momWoodMaterial",
                    "bindingPath" : "momWoodMaterial"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "子材材质",
                    "id" : "5b2dbeee-ef10-4341-a7f4-3a279d661666",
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
                        "id" : "b27eaf54-54fa-40e5-a70f-eb66379d0d39",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSonMaterial.MomSonMaterial_ID",
                        "label" : "momSonMaterial_ID",
                        "originalId" : "b27eaf54-54fa-40e5-a70f-eb66379d0d39",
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
                        "id" : "47884c7e-4686-4380-bb75-eeda891c14aa",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSonMaterial.MomSonMaterial_MomMaterialQuality",
                        "label" : "momSonMaterial_MomMaterialQuality",
                        "originalId" : "47884c7e-4686-4380-bb75-eeda891c14aa",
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
                    "originalId" : "5b2dbeee-ef10-4341-a7f4-3a279d661666",
                    "code" : "MomSonMaterial",
                    "bindingField" : "momSonMaterial",
                    "bindingPath" : "momSonMaterial"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "探伤节点",
                    "id" : "e61e2d8c-6f6e-4b7c-8d20-90de333975ec",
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
                        "id" : "0230d23a-50c7-4e13-9405-5b19fd1e8943",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionNode.MomInspectionNode_ID",
                        "label" : "momInspectionNode_ID",
                        "originalId" : "0230d23a-50c7-4e13-9405-5b19fd1e8943",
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
                        "id" : "5ebbf0a6-894f-4f64-abe7-d61260c10c37",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionNode.MomInspectionNode_MomTsNode",
                        "label" : "momInspectionNode_MomTsNode",
                        "originalId" : "5ebbf0a6-894f-4f64-abe7-d61260c10c37",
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
                    "originalId" : "e61e2d8c-6f6e-4b7c-8d20-90de333975ec",
                    "code" : "MomInspectionNode",
                    "bindingField" : "momInspectionNode",
                    "bindingPath" : "momInspectionNode"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "探伤方式",
                    "id" : "83aca290-48a4-4f20-ae76-cf5d2b002eb0",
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
                        "id" : "39160479-c052-482b-a7c4-5514963d52d3",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionType.MomInspectionType_ID",
                        "label" : "momInspectionType_ID",
                        "originalId" : "39160479-c052-482b-a7c4-5514963d52d3",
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
                        "id" : "f8361dc0-85d8-4de6-90cb-d4fb81ac5f6c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 360,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInspectionType.MomInspectionType_MomTsMethod",
                        "label" : "momInspectionType_MomTsMethod",
                        "originalId" : "f8361dc0-85d8-4de6-90cb-d4fb81ac5f6c",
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
                    "originalId" : "83aca290-48a4-4f20-ae76-cf5d2b002eb0",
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
                    "id" : "e6145588-8cce-4006-ba9a-ec50d373c3c3",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomWeldNum",
                    "label" : "momWeldNum",
                    "originalId" : "e6145588-8cce-4006-ba9a-ec50d373c3c3",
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
                    "id" : "5ac207d3-0013-475d-abb6-7134060bda17",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWoodMaterialWJ",
                    "label" : "momWoodMaterialWJ",
                    "originalId" : "5ac207d3-0013-475d-abb6-7134060bda17",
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
                    "id" : "4ee1ceb8-4353-4b94-a1b1-aca12b0023ad",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWoodMaterialBH",
                    "label" : "momWoodMaterialBH",
                    "originalId" : "4ee1ceb8-4353-4b94-a1b1-aca12b0023ad",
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
                    "id" : "2a02a411-81e7-4953-b54c-12cc7c8129fe",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSonMaterialWJ",
                    "label" : "momSonMaterialWJ",
                    "originalId" : "2a02a411-81e7-4953-b54c-12cc7c8129fe",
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
                    "id" : "29482a36-43e1-4b99-b190-e59a748addd5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSonMaterialBH",
                    "label" : "momSonMaterialBH",
                    "originalId" : "29482a36-43e1-4b99-b190-e59a748addd5",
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
                    "id" : "c7365027-e91a-4c86-af41-f60446cd4c9d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBreakagePattern",
                    "label" : "momBreakagePattern",
                    "originalId" : "c7365027-e91a-4c86-af41-f60446cd4c9d",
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
                    "id" : "7418da97-4a39-4f3a-8645-3b77525720b4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldingMethod",
                    "label" : "momWeldingMethod",
                    "originalId" : "7418da97-4a39-4f3a-8645-3b77525720b4",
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
                    "id" : "95c47cd3-f111-442a-bfb9-ecb22cea512f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInspectionper",
                    "label" : "momInspectionper",
                    "originalId" : "95c47cd3-f111-442a-bfb9-ecb22cea512f",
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
                    "id" : "c5ff1e58-7a2a-4bd1-87e9-bc9861ad6547",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWeldCode",
                    "originalId" : "c5ff1e58-7a2a-4bd1-87e9-bc9861ad6547",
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
                "id" : "73a76cf5-7805-4704-a845-988b9a7581e2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "73a76cf5-7805-4704-a845-988b9a7581e2",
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
                "id" : "792343d4-b589-4b2d-89ef-1a8e498c63e6",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "792343d4-b589-4b2d-89ef-1a8e498c63e6",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "76880d9d-cb4f-4b3a-a7e1-de1b00799416",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo7688",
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
                    "id" : "76880d9d-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "76880d9d-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "76880d9d-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "76880d9d-495b-4f29-a8fa-30644dd72fe6",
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
                    "id" : "76880d9d-a671-4a90-82ba-273972ffa1ab",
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
                    "id" : "76880d9d-bc80-478d-a669-a4728588686c",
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
                "originalId" : "76880d9d-cb4f-4b3a-a7e1-de1b00799416",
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
                "id" : "0e3de1a3-f33a-4f07-9f6a-ea94ee09f6ef",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "0e3de1a3-f33a-4f07-9f6a-ea94ee09f6ef",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "部件类型",
                "id" : "520af490-90ae-4bef-b8a7-6eaf7f5bae4f",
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
                    "id" : "41ef7c89-fc4f-424f-809c-28bd7d3af332",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartType.MomPartType_ID",
                    "label" : "momPartType_ID",
                    "originalId" : "41ef7c89-fc4f-424f-809c-28bd7d3af332",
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
                    "id" : "a14f459c-f9d0-4479-ba69-764036b1d066",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartType.MomPartType_MomPartType",
                    "label" : "momPartType_MomPartType",
                    "originalId" : "a14f459c-f9d0-4479-ba69-764036b1d066",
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
                "originalId" : "520af490-90ae-4bef-b8a7-6eaf7f5bae4f",
                "code" : "MomPartType",
                "bindingField" : "momPartType",
                "bindingPath" : "momPartType"
              }, {
                "$type" : "ComplexField",
                "name" : "车间",
                "id" : "d3dc8fe8-1641-45fe-acf8-115a3cad9917",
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
                    "id" : "6a888d78-2c38-4e8c-b65b-69e768037f0b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShop.MomWorkShop_ID",
                    "label" : "momWorkShop_ID",
                    "originalId" : "6a888d78-2c38-4e8c-b65b-69e768037f0b",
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
                    "id" : "6f81a1b5-fc87-4631-a5e1-92769f960270",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkShop.MomWorkShop_MomFactoryName",
                    "label" : "momWorkShop_MomFactoryName",
                    "originalId" : "6f81a1b5-fc87-4631-a5e1-92769f960270",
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
                "originalId" : "d3dc8fe8-1641-45fe-acf8-115a3cad9917",
                "code" : "MomWorkShop",
                "bindingField" : "momWorkShop",
                "bindingPath" : "momWorkShop"
              }, {
                "$type" : "ComplexField",
                "name" : "制造标准",
                "id" : "dcee2500-478d-4adc-87ab-c2d23be9d774",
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
                    "id" : "b021bd71-661f-4219-afb6-71e221484e38",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMakeStandard.MomMakeStandard_ID",
                    "label" : "momMakeStandard_ID",
                    "originalId" : "b021bd71-661f-4219-afb6-71e221484e38",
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
                    "id" : "e1c88550-2ffa-4732-9df5-03283c07a9e9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMakeStandard.MomMakeStandard_MomLevelName",
                    "label" : "momMakeStandard_MomLevelName",
                    "originalId" : "e1c88550-2ffa-4732-9df5-03283c07a9e9",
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
                "originalId" : "dcee2500-478d-4adc-87ab-c2d23be9d774",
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
                "id" : "5d069d0e-c628-45f0-8a37-927713dfa71a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFormInfo",
                "label" : "momFormInfo",
                "originalId" : "5d069d0e-c628-45f0-8a37-927713dfa71a",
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
          "name" : "非常规焊缝模板卡片_frm",
          "id" : "fdb185c2-7f83-448b-9b19-eebc1fd935ab",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "UnWeldTesymhqyCard_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/UnWeldTesymhqyCard_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "UnWeldTesymhqyCard_state_machine",
          "name" : "非常规焊缝模板卡片",
          "uri" : "07fc8d14-b1b2-414b-99d0-3b2abb9825f3",
          "code" : "UnWeldTesymhqyCard_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "非常规焊缝模板",
          "fields" : [ ],
          "stateMachine" : "UnWeldTesymhqyCard_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "执行加载页面后初始方法",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "{UISTATE~/#{root-component}/action}"
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "code" : "LoadAndAdd1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "LoadAndAdd",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "code" : "LoadAndView1",
            "name" : "查看一条数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "LoadAndView",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "code" : "LoadAndEdit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待编辑数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "LoadAndEdit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "Add",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "Edit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Save",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "code" : "ChangeItem1",
            "name" : "切换上一条或下一条1",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "prev"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "code" : "ChangeItem2",
            "name" : "切换上一条或下一条2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "next"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableValidation" : false,
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "非常规焊缝模板",
          "fields" : [ {
            "type" : "Form",
            "id" : "a14f459c-f9d0-4479-ba69-764036b1d066",
            "fieldName" : "momPartType_MomPartType_MomPartType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnconvenlWeldTems.momPartType_MomPartType_MomPartType",
                  "displayName" : "部件类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyPartTypeHelp"
                },
                "valueField" : "id",
                "textField" : "momPartType",
                "displayType" : "List",
                "mapFields" : "{'id':'momPartType.momPartType','momPartType':'momPartType.momPartType_MomPartType'}",
                "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3"
              },
              "name" : "部件类型",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "6f81a1b5-fc87-4631-a5e1-92769f960270",
            "fieldName" : "momWorkShop_MomWorkShop_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnconvenlWeldTems.momWorkShop_MomWorkShop_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "GCJMSYMCQGLLookup"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWorkShop.momWorkShop','momFactoryName':'momWorkShop.momWorkShop_MomFactoryName'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "车间名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "e1c88550-2ffa-4732-9df5-03283c07a9e9",
            "fieldName" : "momMakeStandard_MomMakeStandard_MomLevelName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnconvenlWeldTems.momMakeStandard_MomMakeStandard_MomLevelName",
                  "displayName" : "制造检验标准",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "zzjybzgzy"
                },
                "valueField" : "id",
                "textField" : "momLevelName",
                "displayType" : "List",
                "mapFields" : "{'id':'momMakeStandard.momMakeStandard','momLevelName':'momMakeStandard.momMakeStandard_MomLevelName'}",
                "helpId" : "9691d9c9-8e2e-44fa-b321-ff5f2cb25cc5"
              },
              "name" : "制造标准",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "5d069d0e-c628-45f0-8a37-927713dfa71a",
            "fieldName" : "momFormInfo",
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
        }, {
          "id" : "unweldtemsms-component-viewmodel",
          "code" : "unweldtemsms-component-viewmodel",
          "name" : "非常规焊缝模板明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "3d4df132-8c8d-4593-b245-4f130742c989",
            "fieldName" : "momWeldType_MomWeldType_MomWeldTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnWeldTemsms.momWeldType_MomWeldType_MomWeldTypeName",
                  "displayName" : "焊缝类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyWeldHelp"
                },
                "valueField" : "id",
                "textField" : "momWeldTypeName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWeldType.momWeldType','momWeldTypeName':'momWeldType.momWeldType_MomWeldTypeName'}",
                "helpId" : "173fc65d-f43e-4fe3-9e2c-4b1ea8c6584e"
              },
              "name" : "焊缝类型",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "9fd1946d-26fb-43b0-a522-a4c25a451cbf",
            "fieldName" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnWeldTemsms.momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
                  "displayName" : "材质帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyMaterialHelp"
                },
                "valueField" : "id",
                "textField" : "momMaterialQuality",
                "displayType" : "List",
                "mapFields" : "{'id':'momWoodMaterial.momWoodMaterial','momMaterialQuality':'momWoodMaterial.momWoodMaterial_MomMaterialQuality'}",
                "helpId" : "f4ca805f-f127-435d-b983-ee2871ce632d"
              },
              "name" : "母材材质",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "47884c7e-4686-4380-bb75-eeda891c14aa",
            "fieldName" : "momSonMaterial_MomSonMaterial_MomMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnWeldTemsms.momSonMaterial_MomSonMaterial_MomMaterialQuality",
                  "displayName" : "材质帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyMaterialHelp"
                },
                "valueField" : "id",
                "textField" : "momMaterialQuality",
                "displayType" : "List",
                "mapFields" : "{'id':'momSonMaterial.momSonMaterial','momMaterialQuality':'momSonMaterial.momSonMaterial_MomMaterialQuality'}",
                "helpId" : "f4ca805f-f127-435d-b983-ee2871ce632d"
              },
              "name" : "子材材质",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "5ebbf0a6-894f-4f64-abe7-d61260c10c37",
            "fieldName" : "momInspectionNode_MomInspectionNode_MomTsNode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnWeldTemsms.momInspectionNode_MomInspectionNode_MomTsNode",
                  "displayName" : "探伤节点帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyTSnodeHelp"
                },
                "valueField" : "id",
                "textField" : "momTsNode",
                "displayType" : "List",
                "mapFields" : "{'id':'momInspectionNode.momInspectionNode','momTsNode':'momInspectionNode.momInspectionNode_MomTsNode'}",
                "helpId" : "5ab4d82f-2965-4cc6-b271-3d1ba53888a2"
              },
              "name" : "探伤节点",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "f8361dc0-85d8-4de6-90cb-d4fb81ac5f6c",
            "fieldName" : "momInspectionType_MomInspectionType_MomTsMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "UnWeldTemsms.momInspectionType_MomInspectionType_MomTsMethod",
                  "displayName" : "探伤方法帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyTSmethodHelp"
                },
                "valueField" : "id",
                "textField" : "momTsMethod",
                "displayType" : "List",
                "mapFields" : "{'id':'momInspectionType.momInspectionType','momTsMethod':'momInspectionType.momInspectionType_MomTsMethod'}",
                "helpId" : "42daf385-52a3-4d8c-a326-ea6aa59052d5"
              },
              "name" : "探伤方式",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "e6145588-8cce-4006-ba9a-ec50d373c3c3",
            "fieldName" : "momWeldNum",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "5ac207d3-0013-475d-abb6-7134060bda17",
            "fieldName" : "momWoodMaterialWJ",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4ee1ceb8-4353-4b94-a1b1-aca12b0023ad",
            "fieldName" : "momWoodMaterialBH",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2a02a411-81e7-4953-b54c-12cc7c8129fe",
            "fieldName" : "momSonMaterialWJ",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "29482a36-43e1-4b99-b190-e59a748addd5",
            "fieldName" : "momSonMaterialBH",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c7365027-e91a-4c86-af41-f60446cd4c9d",
            "fieldName" : "momBreakagePattern",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7418da97-4a39-4f3a-8645-3b77525720b4",
            "fieldName" : "momWeldingMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "95c47cd3-f111-442a-bfb9-ecb22cea512f",
            "fieldName" : "momInspectionper",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c5ff1e58-7a2a-4bd1-87e9-bc9861ad6547",
            "fieldName" : "momWeldCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "states" : [ ],
          "bindTo" : "/unWeldTemsmss",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "7b29042c-5cbd-46a2-a17f-1fdda4a0e6de",
            "code" : "unweldtemsmsAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2f147700-986a-460d-b7dc-44cbec8707cc",
            "code" : "unweldtemsmsRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{unweldtemsms-component}/unWeldTemsmss/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2d63fb99-3635-4de3-b83f-2931f390107e",
            "code" : "rootBatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{unweldtemsms-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "unweldtemsms-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'非常规焊缝模板卡片'}}</h4><div class=\"f-title-pagination\"><span class=\"f-icon f-icon-arrow-w\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem1()\"></span><span class=\"f-icon f-icon-arrow-e\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem2()\"></span></div>"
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
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "visibleControlledByRules" : false,
                    "disableControlledByRules" : false,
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
                      "selected" : "unweldtemsms-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "unweldtemsms-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "非常规焊缝模板明细",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "unweldtemsms-component-ref",
                          "type" : "ComponentRef",
                          "component" : "unweldtemsms-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "unweldtemsms-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "unweldtemsmsAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.unweldtemsms-component-viewmodel.unweldtemsmsAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "unweldtemsmsRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.unweldtemsms-component-viewmodel.rootBatchDelete1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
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
                      "beforeSelect" : null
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
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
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
            "mainTitle" : "基本信息",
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
                "id" : "momFormInfo_5d069d0e_0xp3",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "表单名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFormInfo",
                  "field" : "5d069d0e-c628-45f0-8a37-927713dfa71a",
                  "fullPath" : "MomFormInfo"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momFormInfo",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momPartType_MomPartType_MomPartType_a14f459c_jpq2",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "部件类型",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartType_MomPartType_MomPartType",
                  "field" : "a14f459c-f9d0-4479-ba69-764036b1d066",
                  "fullPath" : "MomPartType.MomPartType_MomPartType"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "UnconvenlWeldTems.momPartType_MomPartType_MomPartType",
                  "displayName" : "部件类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "DgYjyPartTypeHelp"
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
                "mapFields" : "{'id':'momPartType.momPartType','momPartType':'momPartType.momPartType_MomPartType'}",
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
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "path" : "momPartType.momPartType_MomPartType",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3"
              }, {
                "id" : "momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "车间名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkShop_MomWorkShop_MomFactoryName",
                  "field" : "6f81a1b5-fc87-4631-a5e1-92769f960270",
                  "fullPath" : "MomWorkShop.MomWorkShop_MomFactoryName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "UnconvenlWeldTems.momWorkShop_MomWorkShop_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "GCJMSYMCQGLLookup"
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
                "mapFields" : "{'id':'momWorkShop.momWorkShop','momFactoryName':'momWorkShop.momWorkShop_MomFactoryName'}",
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
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "path" : "momWorkShop.momWorkShop_MomFactoryName",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              }, {
                "id" : "momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "制造标准",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momMakeStandard_MomMakeStandard_MomLevelName",
                  "field" : "e1c88550-2ffa-4732-9df5-03283c07a9e9",
                  "fullPath" : "MomMakeStandard.MomMakeStandard_MomLevelName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "UnconvenlWeldTems.momMakeStandard_MomMakeStandard_MomLevelName",
                  "displayName" : "制造检验标准",
                  "idField" : "id",
                  "type" : "ViewObject",
                  "helpCode" : "zzjybzgzy"
                },
                "textField" : "momLevelName",
                "valueField" : "id",
                "displayType" : "List",
                "multiSelect" : false,
                "pageList" : "10,20,30,50",
                "pageSize" : 50,
                "pageIndex" : null,
                "pagination" : null,
                "dialogTitle" : "",
                "showMaxButton" : null,
                "showCloseButton" : null,
                "resizable" : null,
                "buttonAlign" : null,
                "mapFields" : "{'id':'momMakeStandard.momMakeStandard','momLevelName':'momMakeStandard.momMakeStandard_MomLevelName'}",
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
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "path" : "momMakeStandard.momMakeStandard_MomLevelName",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "9691d9c9-8e2e-44fa-b321-ff5f2cb25cc5"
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
        }, {
          "id" : "unweldtemsms-component",
          "type" : "Component",
          "viewModel" : "unweldtemsms-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "unweldtemsms-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_unweldtemsms",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "unWeldTemsmss",
              "fields" : [ {
                "id" : "momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝类型",
                "captionTemplate" : null,
                "dataField" : "momWeldType.momWeldType_MomWeldTypeName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldType_MomWeldType_MomWeldTypeName",
                  "field" : "3d4df132-8c8d-4593-b245-4f130742c989",
                  "fullPath" : "MomWeldType.MomWeldType_MomWeldTypeName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "焊缝类型",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldType_MomWeldType_MomWeldTypeName",
                    "field" : "3d4df132-8c8d-4593-b245-4f130742c989",
                    "fullPath" : "MomWeldType.MomWeldType_MomWeldTypeName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "UnWeldTemsms.momWeldType_MomWeldType_MomWeldTypeName",
                    "displayName" : "焊缝类型帮助",
                    "idField" : "id",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyWeldHelp"
                  },
                  "textField" : "momWeldTypeName",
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
                  "mapFields" : "{'id':'momWeldType.momWeldType','momWeldTypeName':'momWeldType.momWeldType_MomWeldTypeName'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 600,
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
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "path" : "momWeldType.momWeldType_MomWeldTypeName",
                  "requireControlledByRules" : true,
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "173fc65d-f43e-4fe3-9e2c-4b1ea8c6584e"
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWeldCode_c5ff1e58_hmjg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldCode",
                  "field" : "c5ff1e58-7a2a-4bd1-87e9-bc9861ad6547",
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
                "editor" : {
                  "id" : "momWeldCode_c5ff1e58_71np",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊缝编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldCode",
                    "field" : "c5ff1e58-7a2a-4bd1-87e9-bc9861ad6547",
                    "fullPath" : "MomWeldCode"
                  },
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
                  "path" : "momWeldCode",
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
                  "requireControlledByRules" : true,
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
                "enableBatchEdit" : false,
                "localizationType" : "Date",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momWeldNum_e6145588_719n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊缝数量",
                "captionTemplate" : null,
                "dataField" : "momWeldNum",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldNum",
                  "field" : "e6145588-8cce-4006-ba9a-ec50d373c3c3",
                  "fullPath" : "MomWeldNum"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldNum_e6145588_sjae",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "焊缝数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldNum",
                    "field" : "e6145588-8cce-4006-ba9a-ec50d373c3c3"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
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
                  "path" : "momWeldNum",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false
              }, {
                "id" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材材质",
                "captionTemplate" : null,
                "dataField" : "momWoodMaterial.momWoodMaterial_MomMaterialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
                  "field" : "9fd1946d-26fb-43b0-a522-a4c25a451cbf",
                  "fullPath" : "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "母材材质",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
                    "field" : "9fd1946d-26fb-43b0-a522-a4c25a451cbf",
                    "fullPath" : "MomWoodMaterial.MomWoodMaterial_MomMaterialQuality"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "UnWeldTemsms.momWoodMaterial_MomWoodMaterial_MomMaterialQuality",
                    "displayName" : "材质帮助",
                    "idField" : "id",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyMaterialHelp"
                  },
                  "textField" : "momMaterialQuality",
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
                  "mapFields" : "{'id':'momWoodMaterial.momWoodMaterial','momMaterialQuality':'momWoodMaterial.momWoodMaterial_MomMaterialQuality'}",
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
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "path" : "momWoodMaterial.momWoodMaterial_MomMaterialQuality",
                  "requireControlledByRules" : true,
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "f4ca805f-f127-435d-b983-ee2871ce632d"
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWoodMaterialWJ_5ac207d3_fpl0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材外径",
                "captionTemplate" : null,
                "dataField" : "momWoodMaterialWJ",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWoodMaterialWJ",
                  "field" : "5ac207d3-0013-475d-abb6-7134060bda17",
                  "fullPath" : "MomWoodMaterialWJ"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWoodMaterialWJ_5ac207d3_eopq",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "母材外径",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWoodMaterialWJ",
                    "field" : "5ac207d3-0013-475d-abb6-7134060bda17"
                  },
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
                  "path" : "momWoodMaterialWJ",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWoodMaterialBH_4ee1ceb8_iw9x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材壁厚",
                "captionTemplate" : null,
                "dataField" : "momWoodMaterialBH",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWoodMaterialBH",
                  "field" : "4ee1ceb8-4353-4b94-a1b1-aca12b0023ad",
                  "fullPath" : "MomWoodMaterialBH"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWoodMaterialBH_4ee1ceb8_kgew",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "母材壁厚",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWoodMaterialBH",
                    "field" : "4ee1ceb8-4353-4b94-a1b1-aca12b0023ad"
                  },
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
                  "path" : "momWoodMaterialBH",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "子材材质",
                "captionTemplate" : null,
                "dataField" : "momSonMaterial.momSonMaterial_MomMaterialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSonMaterial_MomSonMaterial_MomMaterialQuality",
                  "field" : "47884c7e-4686-4380-bb75-eeda891c14aa",
                  "fullPath" : "MomSonMaterial.MomSonMaterial_MomMaterialQuality"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "子材材质",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSonMaterial_MomSonMaterial_MomMaterialQuality",
                    "field" : "47884c7e-4686-4380-bb75-eeda891c14aa",
                    "fullPath" : "MomSonMaterial.MomSonMaterial_MomMaterialQuality"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "UnWeldTemsms.momSonMaterial_MomSonMaterial_MomMaterialQuality",
                    "displayName" : "材质帮助",
                    "idField" : "id",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyMaterialHelp"
                  },
                  "textField" : "momMaterialQuality",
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
                  "mapFields" : "{'id':'momSonMaterial.momSonMaterial','momMaterialQuality':'momSonMaterial.momSonMaterial_MomMaterialQuality'}",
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
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "path" : "momSonMaterial.momSonMaterial_MomMaterialQuality",
                  "requireControlledByRules" : true,
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "f4ca805f-f127-435d-b983-ee2871ce632d"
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSonMaterialWJ_2a02a411_eb7i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "子材外径",
                "captionTemplate" : null,
                "dataField" : "momSonMaterialWJ",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSonMaterialWJ",
                  "field" : "2a02a411-81e7-4953-b54c-12cc7c8129fe",
                  "fullPath" : "MomSonMaterialWJ"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSonMaterialWJ_2a02a411_tg2m",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "子材外径",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSonMaterialWJ",
                    "field" : "2a02a411-81e7-4953-b54c-12cc7c8129fe"
                  },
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
                  "path" : "momSonMaterialWJ",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momSonMaterialBH_29482a36_n0qp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "子材壁厚",
                "captionTemplate" : null,
                "dataField" : "momSonMaterialBH",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSonMaterialBH",
                  "field" : "29482a36-43e1-4b99-b190-e59a748addd5",
                  "fullPath" : "MomSonMaterialBH"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSonMaterialBH_29482a36_pvcr",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "子材壁厚",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSonMaterialBH",
                    "field" : "29482a36-43e1-4b99-b190-e59a748addd5"
                  },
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
                  "path" : "momSonMaterialBH",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "探伤节点",
                "captionTemplate" : null,
                "dataField" : "momInspectionNode.momInspectionNode_MomTsNode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionNode_MomInspectionNode_MomTsNode",
                  "field" : "5ebbf0a6-894f-4f64-abe7-d61260c10c37",
                  "fullPath" : "MomInspectionNode.MomInspectionNode_MomTsNode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "探伤节点",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionNode_MomInspectionNode_MomTsNode",
                    "field" : "5ebbf0a6-894f-4f64-abe7-d61260c10c37",
                    "fullPath" : "MomInspectionNode.MomInspectionNode_MomTsNode"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "UnWeldTemsms.momInspectionNode_MomInspectionNode_MomTsNode",
                    "displayName" : "探伤节点帮助",
                    "idField" : "id",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyTSnodeHelp"
                  },
                  "textField" : "momTsNode",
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
                  "mapFields" : "{'id':'momInspectionNode.momInspectionNode','momTsNode':'momInspectionNode.momInspectionNode_MomTsNode'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 360,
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
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "path" : "momInspectionNode.momInspectionNode_MomTsNode",
                  "requireControlledByRules" : true,
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "5ab4d82f-2965-4cc6-b271-3d1ba53888a2"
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "探伤方式",
                "captionTemplate" : null,
                "dataField" : "momInspectionType.momInspectionType_MomTsMethod",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionType_MomInspectionType_MomTsMethod",
                  "field" : "f8361dc0-85d8-4de6-90cb-d4fb81ac5f6c",
                  "fullPath" : "MomInspectionType.MomInspectionType_MomTsMethod"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "探伤方式",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionType_MomInspectionType_MomTsMethod",
                    "field" : "f8361dc0-85d8-4de6-90cb-d4fb81ac5f6c",
                    "fullPath" : "MomInspectionType.MomInspectionType_MomTsMethod"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "UnWeldTemsms.momInspectionType_MomInspectionType_MomTsMethod",
                    "displayName" : "探伤方法帮助",
                    "idField" : "id",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyTSmethodHelp"
                  },
                  "textField" : "momTsMethod",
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
                  "mapFields" : "{'id':'momInspectionType.momInspectionType','momTsMethod':'momInspectionType.momInspectionType_MomTsMethod'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 360,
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
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "path" : "momInspectionType.momInspectionType_MomTsMethod",
                  "requireControlledByRules" : true,
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "42daf385-52a3-4d8c-a326-ea6aa59052d5"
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momBreakagePattern_c7365027_zxwz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "坡口形式",
                "captionTemplate" : null,
                "dataField" : "momBreakagePattern",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBreakagePattern",
                  "field" : "c7365027-e91a-4c86-af41-f60446cd4c9d",
                  "fullPath" : "MomBreakagePattern"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBreakagePattern_c7365027_pq49",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "坡口形式",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBreakagePattern",
                    "field" : "c7365027-e91a-4c86-af41-f60446cd4c9d"
                  },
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
                  "path" : "momBreakagePattern",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momWeldingMethod_7418da97_38o4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "焊接方法",
                "captionTemplate" : null,
                "dataField" : "momWeldingMethod",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldingMethod",
                  "field" : "7418da97-4a39-4f3a-8645-3b77525720b4",
                  "fullPath" : "MomWeldingMethod"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWeldingMethod_7418da97_effg",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "焊接方法",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWeldingMethod",
                    "field" : "7418da97-4a39-4f3a-8645-3b77525720b4"
                  },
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
                  "path" : "momWeldingMethod",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momInspectionper_95c47cd3_nnpi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "探伤比例",
                "captionTemplate" : null,
                "dataField" : "momInspectionper",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionper",
                  "field" : "95c47cd3-f111-442a-bfb9-ecb22cea512f",
                  "fullPath" : "MomInspectionper"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionper_95c47cd3_edlb",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "探伤比例",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionper",
                    "field" : "95c47cd3-f111-442a-bfb9-ecb22cea512f"
                  },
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
                  "path" : "momInspectionper",
                  "requireControlledByRules" : true,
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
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
              "fitColumns" : false,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : false,
              "appendRow" : "unweldtemsmsAddItem1",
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
              "commandColumnWidth" : 150,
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
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "allowEmpty" : true
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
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
            "host" : "7b29042c-5cbd-46a2-a17f-1fdda4a0e6de",
            "handler" : "AddItem"
          }, {
            "host" : "2f147700-986a-460d-b7dc-44cbec8707cc",
            "handler" : "RemoveItem"
          }, {
            "host" : "2d63fb99-3635-4de3-b83f-2931f390107e",
            "handler" : "batchDelete"
          } ],
          "code" : "CardController",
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
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "53ca798b-9fec-4992-bce1-5f7f9c2c3cc3",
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
                  "value" : "Create"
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
                  "value" : "Edit"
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
                  "value" : "Cancel"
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
                  "value" : "Cancel"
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
            "id" : "unweldtemsmsAddButton",
            "viewModelId" : "unweldtemsms-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "unweldtemsms-component",
                "viewModelId" : "unweldtemsms-component-viewmodel"
              },
              "command" : {
                "id" : "7b29042c-5cbd-46a2-a17f-1fdda4a0e6de",
                "label" : "unweldtemsmsAddItem1",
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
            "id" : "unweldtemsmsRemoveButton",
            "viewModelId" : "unweldtemsms-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "unweldtemsms-component",
                "viewModelId" : "unweldtemsms-component-viewmodel"
              },
              "command" : {
                "id" : "2d63fb99-3635-4de3-b83f-2931f390107e",
                "label" : "rootBatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{unweldtemsms-component}/ids}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
                  "value" : "{UISTATE~/#{root-component}/action}"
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
            "id" : "dataGrid_unweldtemsms",
            "viewModelId" : "unweldtemsms-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "unweldtemsms-component",
                "viewModelId" : "unweldtemsms-component-viewmodel"
              },
              "command" : {
                "id" : "7b29042c-5cbd-46a2-a17f-1fdda4a0e6de",
                "label" : "unweldtemsmsAddItem1",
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
        "formRulePushMode" : "pushToVO",
        "combineFormMode" : "strict",
        "enableServerSideChangeDetection" : true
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