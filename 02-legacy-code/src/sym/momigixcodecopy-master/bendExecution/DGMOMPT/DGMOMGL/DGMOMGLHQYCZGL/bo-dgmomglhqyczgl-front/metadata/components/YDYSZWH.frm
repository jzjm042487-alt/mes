{
  "Header" : {
    "Code" : "YDYSZWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
    "CertId" : null,
    "Name" : "硬度原始值维护",
    "FileName" : "YDYSZWH.frm",
    "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "d1203564-7942-4e0c-af02-9542e3189d59",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "17154764-bf33-41b3-96af-79b6f6ff6788",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
      "Code" : "YDYSZWH.frm",
      "Name" : "YDYSZWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "d1203564-7942-4e0c-af02-9542e3189d59",
    "Contents" : {
      "module" : {
        "id" : "YDYSZWH",
        "code" : "YDYSZWH",
        "name" : "硬度原始值维护",
        "caption" : "硬度原始值维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-11-12T08:31:44.038Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "38c6021c-a20b-45bb-adef-2b55ff3edbdf",
          "eapiCode" : "YDYSZWH_frm",
          "eapiName" : "硬度原始值维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
          "name" : "硬度原始值维护_frm",
          "id" : "ece7b8f7-0968-4513-8aec-791d07a7a7c3",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "硬度原始值",
            "id" : "e5671084-8ba3-458e-93ce-339147041fab",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "f7ecb6ab-d7e5-42ee-8b0e-4407f8818600",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "label" : "id",
                "code" : "ID",
                "originalId" : "f7ecb6ab-d7e5-42ee-8b0e-4407f8818600"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "fe669473-c1e2-48da-8bbc-9cf2d98c803d",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "label" : "version",
                "code" : "Version",
                "originalId" : "fe669473-c1e2-48da-8bbc-9cf2d98c803d"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "9ac8b1f6-b6d3-437d-9ff4-56927cd94543",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo9ac8",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "9ac8b1f6-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "9ac8b1f6-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "9ac8b1f6-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "9ac8b1f6-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "9ac8b1f6-b6d3-437d-9ff4-56927cd94543"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "5fa063ef-ecb5-48f5-ba6c-921a631d66a4",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "5fa063ef-ecb5-48f5-ba6c-921a631d66a4"
              }, {
                "$type" : "ComplexField",
                "name" : "材质管理ID",
                "id" : "5c2d4db2-3d32-4427-bea0-692374b62e7b",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "材质管理ID",
                    "id" : "58de866a-bcca-436a-9236-9125ba4378a8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomCZGLID.MomCZGLID",
                    "bindingPath" : "momCZGLID.momCZGLID",
                    "bindingField" : "momCZGLID",
                    "label" : "momCZGLID",
                    "code" : "MomCZGLID",
                    "originalId" : "58de866a-bcca-436a-9236-9125ba4378a8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "8a9516d6-6f3d-4f3f-ac74-8924727e0c8d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomCZGLID.MomCZGLID_ID",
                    "bindingPath" : "momCZGLID.momCZGLID_ID",
                    "bindingField" : "momCZGLID_MomCZGLID_ID",
                    "label" : "momCZGLID_ID",
                    "code" : "ID",
                    "originalId" : "8a9516d6-6f3d-4f3f-ac74-8924727e0c8d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "材质",
                    "id" : "bc065ba0-9caa-4e9f-8ce4-5bce6da06e10",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomCZGLID.MomCZGLID_MomMaterialQuality",
                    "bindingPath" : "momCZGLID.momCZGLID_MomMaterialQuality",
                    "bindingField" : "momCZGLID_MomCZGLID_MomMaterialQuality",
                    "label" : "momCZGLID_MomMaterialQuality",
                    "code" : "MomMaterialQuality",
                    "originalId" : "bc065ba0-9caa-4e9f-8ce4-5bce6da06e10"
                  } ],
                  "entities" : [ ],
                  "primary" : "momCZGLID",
                  "displayName" : "材质管理",
                  "name" : "DGMOMGLHQYCZGL58de"
                },
                "path" : "MomCZGLID",
                "bindingPath" : "momCZGLID",
                "bindingField" : "momCZGLID",
                "label" : "momCZGLID",
                "code" : "MomCZGLID",
                "originalId" : "5c2d4db2-3d32-4427-bea0-692374b62e7b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "外径",
                "id" : "6765a78b-9d37-47be-b446-75134cb19031",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomOutsideDiameter",
                "bindingPath" : "momOutsideDiameter",
                "bindingField" : "momOutsideDiameter",
                "label" : "momOutsideDiameter",
                "code" : "MomOutsideDiameter",
                "originalId" : "6765a78b-9d37-47be-b446-75134cb19031"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "壁厚",
                "id" : "c2249503-25ad-4026-9b97-9542631297ab",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomWallThickness",
                "bindingPath" : "momWallThickness",
                "bindingField" : "momWallThickness",
                "label" : "momWallThickness",
                "code" : "MomWallThickness",
                "originalId" : "c2249503-25ad-4026-9b97-9542631297ab"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "工号",
                "id" : "153ddf27-496d-4d8f-acc6-0b7d9dfd06d5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomJobNumber",
                "bindingPath" : "momJobNumber",
                "bindingField" : "momJobNumber",
                "label" : "momJobNumber",
                "code" : "MomJobNumber",
                "originalId" : "153ddf27-496d-4d8f-acc6-0b7d9dfd06d5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "补偿值",
                "id" : "c0587ab3-f1c2-4133-aa59-a41b133f3eca",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomHardnessBc",
                "bindingPath" : "momHardnessBc",
                "bindingField" : "momHardnessBc",
                "label" : "momHardnessBc",
                "code" : "MomHardnessBc",
                "originalId" : "c0587ab3-f1c2-4133-aa59-a41b133f3eca"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "硬度值上限",
                "id" : "cbad7499-55c1-438f-bf84-79b40200b863",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomHardnessTop",
                "label" : "momHardnessTop",
                "code" : "MomHardnessTop",
                "originalId" : "cbad7499-55c1-438f-bf84-79b40200b863",
                "bindingPath" : "momHardnessTop",
                "bindingField" : "momHardnessTop"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "硬度值下限",
                "id" : "f29ea101-c233-4eab-9717-1be5df7caf1d",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomHardnessBot",
                "label" : "momHardnessBot",
                "code" : "MomHardnessBot",
                "originalId" : "f29ea101-c233-4eab-9717-1be5df7caf1d",
                "bindingPath" : "momHardnessBot",
                "bindingField" : "momHardnessBot"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "所属车间",
                "id" : "1d10b40d-2d3c-41dc-82c3-aa8b7d5b9535",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWorkshop",
                "code" : "MomWorkshop",
                "label" : "momWorkshop",
                "bindingPath" : "momWorkshop",
                "bindingField" : "momWorkshop",
                "originalId" : "1d10b40d-2d3c-41dc-82c3-aa8b7d5b9535"
              } ],
              "entities" : [ {
                "name" : "硬度原始值明细表",
                "id" : "f426f40f-e915-47a3-aad9-03498a34cc2b",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "主键",
                    "id" : "5bd56cf4-c54f-421d-8019-f659c150a90d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "label" : "id",
                    "code" : "ID",
                    "originalId" : "5bd56cf4-c54f-421d-8019-f659c150a90d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "660473b7-9d9e-401d-b572-a203e445b891",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "originalId" : "660473b7-9d9e-401d-b572-a203e445b891"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "3efcd2df-d185-4714-9c7c-7704bf804b9f",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo3efc",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "readonly" : false,
                        "require" : false,
                        "name" : "创建人",
                        "id" : "3efcd2df-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "readonly" : false,
                        "require" : false,
                        "name" : "创建时间",
                        "id" : "3efcd2df-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "readonly" : false,
                        "require" : false,
                        "name" : "最后修改人",
                        "id" : "3efcd2df-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "readonly" : false,
                        "require" : false,
                        "name" : "最后修改时间",
                        "id" : "3efcd2df-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "originalId" : "3efcd2df-d185-4714-9c7c-7704bf804b9f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "843b94aa-9981-4833-86b4-085787fa16f9",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "originalId" : "843b94aa-9981-4833-86b4-085787fa16f9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "设备名称",
                    "id" : "ea58a912-9685-4350-90a4-05e39bcfb595",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEquipmentName",
                    "bindingPath" : "momEquipmentName",
                    "bindingField" : "momEquipmentName",
                    "label" : "momEquipmentName",
                    "code" : "MomEquipmentName",
                    "originalId" : "ea58a912-9685-4350-90a4-05e39bcfb595"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "原始值",
                    "id" : "f8699d4f-dc6f-4874-a757-6b2e93726f54",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomOriginalValue",
                    "bindingPath" : "momOriginalValue",
                    "bindingField" : "momOriginalValue",
                    "label" : "momOriginalValue",
                    "code" : "MomOriginalValue",
                    "originalId" : "f8699d4f-dc6f-4874-a757-6b2e93726f54"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "displayName" : "硬度原始值明细表",
                  "name" : "DGMOMGLSYMYDYSZMX"
                },
                "label" : "dgmomglsymydyszmxs",
                "code" : "DGMOMGLSYMYDYSZMX"
              } ],
              "primary" : "id",
              "displayName" : "硬度原始值",
              "name" : "DGMOMGLSYMYDYSZ"
            },
            "label" : "dgmomglsymydyszs",
            "code" : "DGMOMGLSYMYDYSZ"
          } ],
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "YDYSZWH_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/YDYSZWH_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "YDYSZWH_state_machine",
          "name" : "硬度原始值维护_frm",
          "uri" : "ce13c958-e550-4f74-9d57-0a6ec866ab4c",
          "code" : "YDYSZWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "硬度原始值",
          "fields" : [ ],
          "stateMachine" : "YDYSZWH_state_machine",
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
            "id" : "00373947-d81a-4856-b134-06121f12d69e",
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
            "id" : "3b966e68-d894-4be5-9e26-91e344312f28",
            "code" : "rootSaveAndClose1",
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
          "name" : "硬度原始值",
          "fields" : [ {
            "type" : "Form",
            "id" : "bc065ba0-9caa-4e9f-8ce4-5bce6da06e10",
            "fieldName" : "momCZGLID_MomCZGLID_MomMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMYDYSZ.momCZGLID_MomCZGLID_MomMaterialQuality",
                  "displayName" : "材质管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momMaterialQuality",
                "displayType" : "List",
                "mapFields" : "{'id':'momCZGLID.momCZGLID','momMaterialQuality':'momCZGLID.momCZGLID_MomMaterialQuality','momWorkshop.momWorkshop':'momWorkshop'}",
                "helpId" : "19552d86-845d-41b7-8805-8e15a1d55f1e"
              },
              "name" : "材质",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "6765a78b-9d37-47be-b446-75134cb19031",
            "fieldName" : "momOutsideDiameter",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "c2249503-25ad-4026-9b97-9542631297ab",
            "fieldName" : "momWallThickness",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "153ddf27-496d-4d8f-acc6-0b7d9dfd06d5",
            "fieldName" : "momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMYDYSZ.momJobNumber",
                  "displayName" : "工号帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'momJobNumber':'momJobNumber'}",
                "helpId" : "41708c31-e02a-45b4-a72d-21fc9a91ed28"
              },
              "name" : "工号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "c0587ab3-f1c2-4133-aa59-a41b133f3eca",
            "fieldName" : "momHardnessBc",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "cbad7499-55c1-438f-bf84-79b40200b863",
            "fieldName" : "momHardnessTop",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "f29ea101-c233-4eab-9717-1be5df7caf1d",
            "fieldName" : "momHardnessBot",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "require" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglsymydyszmx-component-viewmodel",
          "code" : "dgmomglsymydyszmx-component-viewmodel",
          "name" : "硬度原始值明细表",
          "fields" : [ {
            "type" : "Form",
            "id" : "ea58a912-9685-4350-90a4-05e39bcfb595",
            "fieldName" : "momEquipmentName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f8699d4f-dc6f-4874-a757-6b2e93726f54",
            "fieldName" : "momOriginalValue",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglsymydyszmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "19adda1a-9762-43f6-9492-9a3a3f012f0d",
            "code" : "dgmomglsymydyszmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f236bc5-aab1-46a3-ba9e-0f728467e549",
            "code" : "dgmomglsymydyszmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglsymydyszmx-component}/dgmomglsymydyszmxs/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8d1d570e-57c6-4a60-9342-79b0cc8dc18c",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomglsymydyszmx-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "dgmomglsymydyszmx-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'材质补偿弹窗'}}</h4><div class=\"f-title-pagination\"><span class=\"f-icon f-icon-arrow-w\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem1()\"></span><span class=\"f-icon f-icon-arrow-e\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem2()\"></span></div>"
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
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootSaveAndClose1",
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
                    "click" : "rootviewmodelClose1",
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
                      "selected" : "dgmomglsymydyszmx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglsymydyszmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "硬度原始值明细表",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglsymydyszmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglsymydyszmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglsymydyszmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglsymydyszmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglsymydyszmx-component-viewmodel.dgmomglsymydyszmxAddItem1"
                          }, {
                            "id" : "dgmomglsymydyszmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglsymydyszmx-component-viewmodel.rootviewmodelbatchDelete1"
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
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "dgmomglsymydyszmx-tab-page"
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
                "id" : "momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "材质",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCZGLID_MomCZGLID_MomMaterialQuality",
                  "field" : "bc065ba0-9caa-4e9f-8ce4-5bce6da06e10",
                  "fullPath" : "MomCZGLID.MomCZGLID_MomMaterialQuality"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMYDYSZ.momCZGLID_MomCZGLID_MomMaterialQuality",
                  "displayName" : "材质管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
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
                "mapFields" : "{'id':'momCZGLID.momCZGLID','momMaterialQuality':'momCZGLID.momCZGLID_MomMaterialQuality','momWorkshop.momWorkshop':'momWorkshop'}",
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
                "path" : "momCZGLID.momCZGLID_MomMaterialQuality",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "19552d86-845d-41b7-8805-8e15a1d55f1e"
              }, {
                "id" : "momOutsideDiameter_6765a78b_r8z8",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "外径",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momOutsideDiameter",
                  "field" : "6765a78b-9d37-47be-b446-75134cb19031",
                  "fullPath" : "MomOutsideDiameter"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momOutsideDiameter",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momWallThickness_c2249503_4ppg",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "壁厚",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWallThickness",
                  "field" : "c2249503-25ad-4026-9b97-9542631297ab",
                  "fullPath" : "MomWallThickness"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momWallThickness",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momHardnessBc_c0587ab3_14cr",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "补偿值",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHardnessBc",
                  "field" : "c0587ab3-f1c2-4133-aa59-a41b133f3eca",
                  "fullPath" : "MomHardnessBc"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momHardnessBc",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momHardnessBot_f29ea101_0vi4",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "硬度值下限",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHardnessBot",
                  "field" : "f29ea101-c233-4eab-9717-1be5df7caf1d",
                  "fullPath" : "MomHardnessBot"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "localization" : false,
                "showZero" : true,
                "showButton" : true,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "path" : "momHardnessBot",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momHardnessTop_cbad7499_uxgm",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "硬度值上限",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHardnessTop",
                  "field" : "cbad7499-55c1-438f-bf84-79b40200b863",
                  "fullPath" : "MomHardnessTop"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "localization" : false,
                "showZero" : true,
                "showButton" : true,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "path" : "momHardnessTop",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momJobNumber_153ddf27_1ti1",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momJobNumber",
                  "field" : "153ddf27-496d-4d8f-acc6-0b7d9dfd06d5",
                  "fullPath" : "MomJobNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMYDYSZ.momJobNumber",
                  "displayName" : "工号帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momJobNumber",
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
                "mapFields" : "{'momJobNumber':'momJobNumber'}",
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
                "path" : "momJobNumber",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "41708c31-e02a-45b4-a72d-21fc9a91ed28"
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
          "id" : "dgmomglsymydyszmx-component",
          "type" : "Component",
          "viewModel" : "dgmomglsymydyszmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglsymydyszmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglsymydyszmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglsymydyszmxs",
              "fields" : [ {
                "id" : "momEquipmentName_ea58a912_8mr0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备名称",
                "captionTemplate" : null,
                "dataField" : "momEquipmentName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentName",
                  "field" : "ea58a912-9685-4350-90a4-05e39bcfb595",
                  "fullPath" : "MomEquipmentName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momEquipmentName_ea58a912_vkn8",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "设备名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momEquipmentName",
                    "field" : "ea58a912-9685-4350-90a4-05e39bcfb595"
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
                "id" : "momOriginalValue_f8699d4f_h5ij",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "原始值",
                "captionTemplate" : null,
                "dataField" : "momOriginalValue",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOriginalValue",
                  "field" : "f8699d4f-dc6f-4874-a757-6b2e93726f54",
                  "fullPath" : "MomOriginalValue"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momOriginalValue_f8699d4f_3lwd",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "原始值",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momOriginalValue",
                    "field" : "f8699d4f-dc6f-4874-a757-6b2e93726f54"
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
                  "path" : "momOriginalValue",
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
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
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : false,
              "appendRow" : "dgmomglsymydyszmxAddItem1",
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
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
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
            "host" : "19adda1a-9762-43f6-9492-9a3a3f012f0d",
            "handler" : "AddItem"
          }, {
            "host" : "4f236bc5-aab1-46a3-ba9e-0f728467e549",
            "handler" : "RemoveItem"
          }, {
            "host" : "00373947-d81a-4856-b134-06121f12d69e",
            "handler" : "Close"
          }, {
            "host" : "3b966e68-d894-4be5-9e26-91e344312f28",
            "handler" : "SaveAndClose"
          }, {
            "host" : "8d1d570e-57c6-4a60-9342-79b0cc8dc18c",
            "handler" : "batchDelete"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyczgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "saveClick",
            "name" : "点击保存",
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
        "expressions" : [ {
          "fieldId" : "cbad7499-55c1-438f-bf84-79b40200b863",
          "expression" : [ {
            "id" : "cbad7499-55c1-438f-bf84-79b40200b863_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLSYMYDYSZ.momHardnessTop>DGMOMGLSYMYDYSZ.momHardnessBot\",\"sexpr\":\"\"}",
            "message" : "硬度上限值不能小于硬度下限值！"
          } ]
        }, {
          "fieldId" : "f29ea101-c233-4eab-9717-1be5df7caf1d",
          "expression" : [ {
            "id" : "f29ea101-c233-4eab-9717-1be5df7caf1d_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLSYMYDYSZ.momHardnessBot<DGMOMGLSYMYDYSZ.momHardnessTop\",\"sexpr\":\"\"}",
            "message" : "硬度下限值不能大于硬度上限值！"
          } ]
        } ],
        "metadataId" : "d1203564-7942-4e0c-af02-9542e3189d59",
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
                "id" : "3b966e68-d894-4be5-9e26-91e344312f28",
                "label" : "rootSaveAndClose1",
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
                "id" : "00373947-d81a-4856-b134-06121f12d69e",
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
            "id" : "dgmomglsymydyszmxAddButton",
            "viewModelId" : "dgmomglsymydyszmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsymydyszmx-component",
                "viewModelId" : "dgmomglsymydyszmx-component-viewmodel"
              },
              "command" : {
                "id" : "19adda1a-9762-43f6-9492-9a3a3f012f0d",
                "label" : "dgmomglsymydyszmxAddItem1",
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
            "id" : "dgmomglsymydyszmxRemoveButton",
            "viewModelId" : "dgmomglsymydyszmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsymydyszmx-component",
                "viewModelId" : "dgmomglsymydyszmx-component-viewmodel"
              },
              "command" : {
                "id" : "8d1d570e-57c6-4a60-9342-79b0cc8dc18c",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomglsymydyszmx-component}/ids}"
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
            "id" : "dataGrid_dgmomglsymydyszmx",
            "viewModelId" : "dgmomglsymydyszmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsymydyszmx-component",
                "viewModelId" : "dgmomglsymydyszmx-component-viewmodel"
              },
              "command" : {
                "id" : "19adda1a-9762-43f6-9492-9a3a3f012f0d",
                "label" : "dgmomglsymydyszmxAddItem1",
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
        "enableServerSideChangeDetection" : true
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}