{
  "Header" : {
    "Code" : "DgYjyChangeFactorsFromT",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
    "CertId" : null,
    "Name" : "换模因素维护",
    "FileName" : "DgYjyChangeFactorsFromT.frm",
    "BizobjectID" : "3c5605d9-c884-3584-860d-95df3de675eb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "6a8d6bca-2f28-4a47-aca9-f95115f3bb13",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "858dd59e-0097-4a75-a84a-314c67b8fd8b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
      "Code" : "DgYjyChangeFactorsFromT.frm",
      "Name" : "DgYjyChangeFactorsFromT.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3c5605d9-c884-3584-860d-95df3de675eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "DgYjyChangeFactorsFromT",
        "code" : "DgYjyChangeFactorsFromT",
        "name" : "换模因素维护",
        "caption" : "换模因素维护",
        "type" : "Module",
        "creator" : "yjy",
        "creationDate" : "2023-07-11T07:05:00.344Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "fe10766d-ed3a-493a-af27-1aebbc07fba7",
          "eapiCode" : "DgYjyChangeFactorsFromT_frm",
          "eapiName" : "换模因素维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
          "sourceType" : "vo",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "9dbad7f8-9776-4318-8662-3e49418b29b1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "label" : "id",
                "path" : "ID",
                "id" : "9dbad7f8-9776-4318-8662-3e49418b29b1",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键"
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
                "originalId" : "a68df2b1-a9f0-47d1-859c-59c6516f4df1",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "label" : "version",
                "path" : "Version",
                "id" : "a68df2b1-a9f0-47d1-859c-59c6516f4df1",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "a7bd825d-b0f1-4080-9a09-cdb907eb22e8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy1",
                "path" : "MomBy1",
                "id" : "a7bd825d-b0f1-4080-9a09-cdb907eb22e8",
                "code" : "MomBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1",
                "name" : "备用字段1"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "d361fd20-6ece-4462-8137-6a22f9c1b550",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy2",
                "path" : "MomBy2",
                "id" : "d361fd20-6ece-4462-8137-6a22f9c1b550",
                "code" : "MomBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2",
                "name" : "备用字段2"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "ec653060-d944-460f-b907-1a2d45d3b8fe",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy3",
                "path" : "MomBy3",
                "id" : "ec653060-d944-460f-b907-1a2d45d3b8fe",
                "code" : "MomBy3",
                "bindingPath" : "momBy3",
                "bindingField" : "momBy3",
                "name" : "备用字段3"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "cb72f3c7-12b5-47da-9639-f06ef21d8f88",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy4",
                "path" : "MomBy4",
                "id" : "cb72f3c7-12b5-47da-9639-f06ef21d8f88",
                "code" : "MomBy4",
                "bindingPath" : "momBy4",
                "bindingField" : "momBy4",
                "name" : "备用字段4"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "ae3dbbe8-fcb3-4bcc-8a87-c7113c943576",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy5",
                "path" : "MomBy5",
                "id" : "ae3dbbe8-fcb3-4bcc-8a87-c7113c943576",
                "code" : "MomBy5",
                "bindingPath" : "momBy5",
                "bindingField" : "momBy5",
                "name" : "备用字段5"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "8dd7a5db-8389-4360-bee5-7a0c704b62ed",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy6",
                "path" : "MomBy6",
                "id" : "8dd7a5db-8389-4360-bee5-7a0c704b62ed",
                "code" : "MomBy6",
                "bindingPath" : "momBy6",
                "bindingField" : "momBy6",
                "name" : "备用字段6"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "84a493e1-b26f-45f8-842d-e4a48ad058a5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy7",
                "path" : "MomBy7",
                "id" : "84a493e1-b26f-45f8-842d-e4a48ad058a5",
                "code" : "MomBy7",
                "bindingPath" : "momBy7",
                "bindingField" : "momBy7",
                "name" : "备用字段7"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "681cf63b-ea24-46b9-a977-dd9491973f58",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy8",
                "path" : "MomBy8",
                "id" : "681cf63b-ea24-46b9-a977-dd9491973f58",
                "code" : "MomBy8",
                "bindingPath" : "momBy8",
                "bindingField" : "momBy8",
                "name" : "备用字段8"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "b00f6619-2408-4847-9f4e-ab9112fb2530",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy9",
                "path" : "MomBy9",
                "id" : "b00f6619-2408-4847-9f4e-ab9112fb2530",
                "code" : "MomBy9",
                "bindingPath" : "momBy9",
                "bindingField" : "momBy9",
                "name" : "备用字段9"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "4d7c701e-e13c-459d-a9b9-084461945836",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy10",
                "path" : "MomBy10",
                "id" : "4d7c701e-e13c-459d-a9b9-084461945836",
                "code" : "MomBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10",
                "name" : "备用字段10"
              }, {
                "$type" : "ComplexField",
                "originalId" : "90199949-ef42-4fb7-83b0-b70e0512d3b7",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "label" : "createdBy",
                    "path" : "MomCreateEdit.CreatedBy",
                    "id" : "90199949-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人"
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
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "label" : "createdOn",
                    "path" : "MomCreateEdit.CreatedOn",
                    "id" : "90199949-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "label" : "lastChangedBy",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "id" : "90199949-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人"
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
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "label" : "lastChangedOn",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "id" : "90199949-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo9019",
                  "displayName" : "更新信息"
                },
                "label" : "momCreateEdit",
                "path" : "MomCreateEdit",
                "id" : "90199949-ef42-4fb7-83b0-b70e0512d3b7",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "originalId" : "eb90745c-cc25-467b-b469-a5279eb41081",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "label" : "momDataState",
                "path" : "MomDataState",
                "id" : "eb90745c-cc25-467b-b469-a5279eb41081",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "ComplexField",
                "originalId" : "64b91dc8-3d73-4f8e-8214-a789189c378f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "224fe727-ab19-4106-b7ed-0e4f3ff22d14",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momFactoryName",
                    "path" : "MomFactoryName.MomFactoryName",
                    "id" : "224fe727-ab19-4106-b7ed-0e4f3ff22d14",
                    "code" : "MomFactoryName",
                    "bindingPath" : "momFactoryName.momFactoryName",
                    "bindingField" : "momFactoryName",
                    "name" : "所属工厂"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "f15e3db9-d488-47a7-9694-4a70560443e4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momFactoryName_MomFactoryName",
                    "path" : "MomFactoryName.MomFactoryName_MomFactoryName",
                    "id" : "f15e3db9-d488-47a7-9694-4a70560443e4",
                    "code" : "MomFactoryName",
                    "bindingPath" : "momFactoryName.momFactoryName_MomFactoryName",
                    "bindingField" : "momFactoryName_MomFactoryName_MomFactoryName",
                    "name" : "工厂名称"
                  } ],
                  "primary" : "momFactoryName",
                  "entities" : [ ],
                  "displayName" : "工厂管理",
                  "name" : "GCJMSYMGCGL224f"
                },
                "label" : "momFactoryName",
                "path" : "MomFactoryName",
                "id" : "64b91dc8-3d73-4f8e-8214-a789189c378f",
                "code" : "MomFactoryName",
                "bindingPath" : "momFactoryName",
                "bindingField" : "momFactoryName",
                "name" : "所属工厂"
              }, {
                "$type" : "ComplexField",
                "originalId" : "e822f136-d6fe-4448-b846-13cbcada0d78",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momWorkCenterName",
                    "path" : "MomWorkCenterName.MomWorkCenterName",
                    "id" : "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
                    "code" : "MomWorkCenterName",
                    "bindingPath" : "momWorkCenterName.momWorkCenterName",
                    "bindingField" : "momWorkCenterName",
                    "name" : "所属工作中心"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "e3095388-621c-4902-b6c7-61ef9e5f9660",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "label" : "momWorkCenterName_MomWorkCenterName",
                    "path" : "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
                    "id" : "e3095388-621c-4902-b6c7-61ef9e5f9660",
                    "code" : "MomWorkCenterName",
                    "bindingPath" : "momWorkCenterName.momWorkCenterName_MomWorkCenterName",
                    "bindingField" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                    "name" : "工作中心名称"
                  } ],
                  "primary" : "momWorkCenterName",
                  "entities" : [ ],
                  "displayName" : "工作中心管理",
                  "name" : "GCJMHQYGZZXGL2a59"
                },
                "label" : "momWorkCenterName",
                "path" : "MomWorkCenterName",
                "id" : "e822f136-d6fe-4448-b846-13cbcada0d78",
                "code" : "MomWorkCenterName",
                "bindingPath" : "momWorkCenterName",
                "bindingField" : "momWorkCenterName",
                "name" : "所属工作中心"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "originalId" : "8571a0b8-7c81-428e-8933-f3cee3289e7d",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 255,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "管子外径变化",
                    "value" : "0"
                  }, {
                    "name" : "管子壁厚变换 ",
                    "value" : "1"
                  }, {
                    "name" : "弯管半径变化",
                    "value" : "2"
                  }, {
                    "name" : "管子规格变化",
                    "value" : "3"
                  } ]
                },
                "label" : "momChangeFactors",
                "path" : "MomChangeFactors",
                "id" : "8571a0b8-7c81-428e-8933-f3cee3289e7d",
                "code" : "MomChangeFactors",
                "bindingPath" : "momChangeFactors",
                "bindingField" : "momChangeFactors",
                "name" : "换模因素"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : true,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "originalId" : "8cd808a2-f3b1-4483-b6b5-25065bd3ac09",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "label" : "momChangeTimes",
                "path" : "MomChangeTimes",
                "id" : "8cd808a2-f3b1-4483-b6b5-25065bd3ac09",
                "code" : "MomChangeTimes",
                "bindingPath" : "momChangeTimes",
                "bindingField" : "momChangeTimes",
                "name" : "换模时间"
              }, {
                "$type" : "ComplexField",
                "path" : "MomLineManagemen",
                "id" : "1f476a73-f87a-4a61-a999-f9da87108576",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomLineManagemen.MomLineManagemen",
                    "id" : "385ebe7b-42da-49a4-ae9a-79c9e874338d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "originalId" : "385ebe7b-42da-49a4-ae9a-79c9e874338d",
                    "label" : "momLineManagemen",
                    "code" : "MomLineManagemen",
                    "bindingField" : "momLineManagemen",
                    "bindingPath" : "momLineManagemen.momLineManagemen",
                    "name" : "产线管理"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomLineManagemen.MomLineManagemen_MomLineName",
                    "id" : "4ca590b0-f9a8-49f0-8a6c-eff793b7d056",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "4ca590b0-f9a8-49f0-8a6c-eff793b7d056",
                    "label" : "momLineManagemen_MomLineName",
                    "code" : "MomLineName",
                    "bindingField" : "momLineManagemen_MomLineManagemen_MomLineName",
                    "bindingPath" : "momLineManagemen.momLineManagemen_MomLineName",
                    "name" : "产线名称"
                  } ],
                  "primary" : "momLineManagemen",
                  "displayName" : "产线管理",
                  "name" : "DgYjylineManagement385e"
                },
                "originalId" : "1f476a73-f87a-4a61-a999-f9da87108576",
                "label" : "momLineManagemen",
                "code" : "MomLineManagemen",
                "bindingField" : "momLineManagemen",
                "bindingPath" : "momLineManagemen",
                "name" : "产线管理"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "MOMCHANGETIME",
                "id" : "fdcec65b-b26b-4320-82d0-1145af84739c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomChangeTime",
                "label" : "momChangeTime",
                "originalId" : "fdcec65b-b26b-4320-82d0-1145af84739c",
                "code" : "MomChangeTime",
                "bindingField" : "momChangeTime",
                "bindingPath" : "momChangeTime"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "displayName" : "换模因素",
              "name" : "DgYjyChangeFactors"
            },
            "label" : "dgYjyChangeFactorss",
            "id" : "3eab614d-65bb-49ff-a4ee-3bda13eb765b",
            "code" : "DgYjyChangeFactors",
            "name" : "换模因素"
          } ],
          "variables" : [ ],
          "id" : "e4effc38-7c43-403a-a551-f66ee7fdaea2",
          "code" : "DgYjyChangeFactorsFromT_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DgYjyChangeFactorsFromT_frm",
          "name" : "换模因素维护_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DgYjyChangeFactorsFromT_state_machine",
          "name" : "换模因素维护_frm",
          "uri" : "971d5d12-f425-407a-9986-4200c8a6164b",
          "code" : "DgYjyChangeFactorsFromT_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "换模因素",
          "fields" : [ ],
          "stateMachine" : "DgYjyChangeFactorsFromT_state_machine",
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
            "id" : "3d94e5b6-38b8-41bb-8512-1126b1bd2149",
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
            "id" : "a06d4774-2d2a-4c12-ad88-544b4542e889",
            "code" : "toolBarItemClick",
            "name" : "保存点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "0a9f4cbf-24ac-4b36-9814-4278a388df6e",
            "code" : "momAffFactoryid",
            "name" : "工厂id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "换模因素",
          "fields" : [ {
            "type" : "Form",
            "id" : "f15e3db9-d488-47a7-9694-4a70560443e4",
            "fieldName" : "momFactoryName_MomFactoryName_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DgYjyChangeFactors.momFactoryName_MomFactoryName_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momFactoryName",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "工厂名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "e3095388-621c-4902-b6c7-61ef9e5f9660",
            "fieldName" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DgYjyChangeFactors.momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                  "displayName" : "工作中心帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momWorkCenterName",
                "textField" : "momWorkCenterName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWorkCenterName.momWorkCenterName','momWorkCenterName':'momWorkCenterName.momWorkCenterName_MomWorkCenterName'}",
                "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99"
              },
              "name" : "工作中心名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "8571a0b8-7c81-428e-8933-f3cee3289e7d",
            "fieldName" : "momChangeFactors",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "8cd808a2-f3b1-4483-b6b5-25065bd3ac09",
            "fieldName" : "momChangeTimes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0.01
              },
              "name" : "换模时间(h)"
            }
          }, {
            "type" : "Form",
            "id" : "4ca590b0-f9a8-49f0-8a6c-eff793b7d056",
            "fieldName" : "momLineManagemen_MomLineManagemen_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DgYjyChangeFactors.momLineManagemen_MomLineManagemen_MomLineName",
                  "displayName" : "所属产线帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momLineName",
                "displayType" : "List",
                "mapFields" : "{'id':'momLineManagemen.momLineManagemen','momLineName':'momLineManagemen.momLineManagemen_MomLineName'}",
                "helpId" : "7654051a-5ec0-4db2-b823-52e539ebc933"
              },
              "name" : "产线名称",
              "require" : true,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "c19b6638-cb4d-437b-a1eb-cb71643bcc0d",
            "code" : "method1",
            "name" : "方法1",
            "params" : [ ],
            "handlerName" : "method1",
            "cmpId" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true
          }, {
            "id" : "a4c82d00-9fa9-4ba9-9419-ead3bdc28985",
            "code" : "basicformviewmodelbeforeEmp1",
            "name" : "beforeEmp1",
            "params" : [ ],
            "handlerName" : "beforeEmp",
            "cmpId" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'换模因素维护'}}</h4>"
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
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "toolBarItemClick",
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
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工厂名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFactoryName_MomFactoryName_MomFactoryName",
                  "field" : "f15e3db9-d488-47a7-9694-4a70560443e4",
                  "fullPath" : "MomFactoryName.MomFactoryName_MomFactoryName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DgYjyChangeFactors.momFactoryName_MomFactoryName_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momFactoryName",
                "valueField" : "momFactoryName",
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
                "mapFields" : "{'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'}",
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
                "path" : "momFactoryName.momFactoryName_MomFactoryName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              }, {
                "id" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工作中心名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                  "field" : "e3095388-621c-4902-b6c7-61ef9e5f9660",
                  "fullPath" : "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DgYjyChangeFactors.momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                  "displayName" : "工作中心帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momWorkCenterName",
                "valueField" : "momWorkCenterName",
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
                "mapFields" : "{'id':'momWorkCenterName.momWorkCenterName','momWorkCenterName':'momWorkCenterName.momWorkCenterName_MomWorkCenterName'}",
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
                "enableClear" : false,
                "clear" : null,
                "loadTreeDataType" : "default",
                "expandLevel" : -1,
                "enableCascade" : false,
                "cascadeStatus" : "enable",
                "onShown" : null,
                "onHidden" : null,
                "beforeShow" : "basicformviewmodelbeforeEmp1",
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
                "path" : "momWorkCenterName.momWorkCenterName_MomWorkCenterName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "valueChange" : null
              }, {
                "id" : "momChangeFactors_8571a0b8_aqoa",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "换模因素",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momChangeFactors",
                  "field" : "8571a0b8-7c81-428e-8933-f3cee3289e7d",
                  "fullPath" : "MomChangeFactors"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "管子外径变化",
                  "value" : "0"
                }, {
                  "name" : "管子壁厚变换 ",
                  "value" : "1"
                }, {
                  "name" : "弯管半径变化",
                  "value" : "2"
                }, {
                  "name" : "管子规格变化",
                  "value" : "3"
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
                "path" : "momChangeFactors",
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momChangeTimes_8cd808a2_uv4f",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "换模时间(h)",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momChangeTimes",
                  "field" : "8cd808a2-f3b1-4483-b6b5-25065bd3ac09",
                  "fullPath" : "MomChangeTimes"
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
                "minValue" : 0.01,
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
                "path" : "momChangeTimes",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "产线名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momLineManagemen_MomLineManagemen_MomLineName",
                  "field" : "4ca590b0-f9a8-49f0-8a6c-eff793b7d056",
                  "fullPath" : "MomLineManagemen.MomLineManagemen_MomLineName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DgYjyChangeFactors.momLineManagemen_MomLineManagemen_MomLineName",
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
                "mapFields" : "{'id':'momLineManagemen.momLineManagemen','momLineName':'momLineManagemen.momLineManagemen_MomLineName'}",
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
                "path" : "momLineManagemen.momLineManagemen_MomLineName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "7654051a-5ec0-4db2-b823-52e539ebc933"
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
            "host" : "3d94e5b6-38b8-41bb-8512-1126b1bd2149",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
          "name" : "DgYjyChangeFactorsFromT_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "c19b6638-cb4d-437b-a1eb-cb71643bcc0d",
            "handler" : "method1"
          }, {
            "host" : "a4c82d00-9fa9-4ba9-9419-ead3bdc28985",
            "handler" : "beforeEmp"
          }, {
            "host" : "a06d4774-2d2a-4c12-ad88-544b4542e889",
            "handler" : "toolBarItemClick"
          } ],
          "code" : "DgYjyChangeFactorsFromT_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglyjyjcsjhmys-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "save",
            "name" : "保存校验",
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
          "fieldId" : "8cd808a2-f3b1-4483-b6b5-25065bd3ac09",
          "expression" : [ ]
        } ],
        "metadataId" : "6a8d6bca-2f28-4a47-aca9-f95115f3bb13",
        "actions" : [ {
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
            "id" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "a4c82d00-9fa9-4ba9-9419-ead3bdc28985",
                "label" : "basicformviewmodelbeforeEmp1",
                "name" : "beforeEmp1",
                "handlerName" : "beforeEmp",
                "params" : [ ],
                "cmpId" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
                "label" : "DgYjyChangeFactorsFromT_frm_Controller",
                "name" : "换模因素维护_frm_Controller"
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
                "id" : "a06d4774-2d2a-4c12-ad88-544b4542e889",
                "label" : "toolBarItemClick",
                "name" : "保存点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6dfd366e-2d7f-40cb-9a10-50827af2ac4c",
                "label" : "DgYjyChangeFactorsFromT_frm_Controller",
                "name" : "换模因素维护_frm_Controller"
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
    "Id" : "6a8d6bca-2f28-4a47-aca9-f95115f3bb13"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}