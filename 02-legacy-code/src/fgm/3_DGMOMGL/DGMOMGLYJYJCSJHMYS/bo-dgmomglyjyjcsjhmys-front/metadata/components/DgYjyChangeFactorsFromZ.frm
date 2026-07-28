{
  "Header" : {
    "Code" : "DgYjyChangeFactorsFromZ",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
    "CertId" : null,
    "Name" : "换模因素主页",
    "FileName" : "DgYjyChangeFactorsFromZ.frm",
    "BizobjectID" : "3c5605d9-c884-3584-860d-95df3de675eb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "830defce-2658-4342-ac6b-36f6bdc80bcb",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "fcca7d0d-af2d-41e9-9b37-ed9f9a8be7ae",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
      "Code" : "DgYjyChangeFactorsFromZ.frm",
      "Name" : "DgYjyChangeFactorsFromZ.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3c5605d9-c884-3584-860d-95df3de675eb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "DgYjyChangeFactorsFromZ",
        "code" : "DgYjyChangeFactorsFromZ",
        "name" : "换模因素主页",
        "caption" : "换模因素主页",
        "type" : "Module",
        "creator" : "yjy",
        "creationDate" : "2023-07-11T06:59:26.852Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "2fcc8670-32f9-4db6-a1d6-eec94feac558",
          "eapiCode" : "DgYjyChangeFactorsFromZ_frm",
          "eapiName" : "换模因素主页_frm",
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
                "originalId" : "8fd6f5c3-28d0-4456-a00d-c7eb07db1f23",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "label" : "id",
                "path" : "ID",
                "id" : "8fd6f5c3-28d0-4456-a00d-c7eb07db1f23",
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
                "originalId" : "86b46c92-9264-4bfb-9bc2-cae1c3a22747",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "label" : "version",
                "path" : "Version",
                "id" : "86b46c92-9264-4bfb-9bc2-cae1c3a22747",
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
                "originalId" : "fb915bd4-2942-4160-9df8-9d67b031041c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy1",
                "path" : "MomBy1",
                "id" : "fb915bd4-2942-4160-9df8-9d67b031041c",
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
                "originalId" : "6a708f0e-6c1a-4071-b300-79f5958589ec",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy2",
                "path" : "MomBy2",
                "id" : "6a708f0e-6c1a-4071-b300-79f5958589ec",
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
                "originalId" : "2471dae3-a426-42b8-bf5f-4591a3bd08c1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy3",
                "path" : "MomBy3",
                "id" : "2471dae3-a426-42b8-bf5f-4591a3bd08c1",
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
                "originalId" : "62b4c6df-9a72-4562-b6ed-6aa6f77f7943",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy4",
                "path" : "MomBy4",
                "id" : "62b4c6df-9a72-4562-b6ed-6aa6f77f7943",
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
                "originalId" : "ec7fa7f4-7c5d-470c-87a8-d2b6ca992663",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy5",
                "path" : "MomBy5",
                "id" : "ec7fa7f4-7c5d-470c-87a8-d2b6ca992663",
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
                "originalId" : "a7a10aac-2ce3-4b75-a152-75d82f9f0399",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy6",
                "path" : "MomBy6",
                "id" : "a7a10aac-2ce3-4b75-a152-75d82f9f0399",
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
                "originalId" : "9fd62c88-9e6e-4512-9bbc-79dfb435da6e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy7",
                "path" : "MomBy7",
                "id" : "9fd62c88-9e6e-4512-9bbc-79dfb435da6e",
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
                "originalId" : "9093b8bf-0de1-4d3d-80c5-6690941d0bfe",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy8",
                "path" : "MomBy8",
                "id" : "9093b8bf-0de1-4d3d-80c5-6690941d0bfe",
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
                "originalId" : "ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy9",
                "path" : "MomBy9",
                "id" : "ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb",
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
                "originalId" : "dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "label" : "momBy10",
                "path" : "MomBy10",
                "id" : "dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4",
                "code" : "MomBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10",
                "name" : "备用字段10"
              }, {
                "$type" : "ComplexField",
                "originalId" : "4be9e370-274a-4442-9350-c487f04c7cae",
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
                    "id" : "4be9e370-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "4be9e370-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "4be9e370-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "4be9e370-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo4be9",
                  "displayName" : "更新信息"
                },
                "label" : "momCreateEdit",
                "path" : "MomCreateEdit",
                "id" : "4be9e370-274a-4442-9350-c487f04c7cae",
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
                "originalId" : "1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "label" : "momDataState",
                "path" : "MomDataState",
                "id" : "1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "ComplexField",
                "originalId" : "d48c29ba-7058-44de-a4d3-b9625ac19bbe",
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
                    "originalId" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momFactoryName_MomFactoryName",
                    "path" : "MomFactoryName.MomFactoryName_MomFactoryName",
                    "id" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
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
                "id" : "d48c29ba-7058-44de-a4d3-b9625ac19bbe",
                "code" : "MomFactoryName",
                "bindingPath" : "momFactoryName",
                "bindingField" : "momFactoryName",
                "name" : "所属工厂"
              }, {
                "$type" : "ComplexField",
                "originalId" : "29465245-55cb-4363-9bf9-55bc1cdb4fc5",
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
                    "originalId" : "112ce25c-7811-4ca7-b8da-3a854f97862b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "label" : "momWorkCenterName_MomWorkCenterName",
                    "path" : "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
                    "id" : "112ce25c-7811-4ca7-b8da-3a854f97862b",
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
                "id" : "29465245-55cb-4363-9bf9-55bc1cdb4fc5",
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
                "originalId" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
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
                "id" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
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
                "originalId" : "7be5baed-61b1-4fe6-a56a-3bd92b62accc",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "label" : "momChangeTimes",
                "path" : "MomChangeTimes",
                "id" : "7be5baed-61b1-4fe6-a56a-3bd92b62accc",
                "code" : "MomChangeTimes",
                "bindingPath" : "momChangeTimes",
                "bindingField" : "momChangeTimes",
                "name" : "换模时间"
              }, {
                "$type" : "ComplexField",
                "path" : "MomLineManagemen",
                "id" : "f7f449f8-f2bc-4f18-8773-65a04bbd277b",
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
                    "id" : "54627ba3-80b1-48b8-9622-d1f76b75f78a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "originalId" : "54627ba3-80b1-48b8-9622-d1f76b75f78a",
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
                "originalId" : "f7f449f8-f2bc-4f18-8773-65a04bbd277b",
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
                "id" : "2d4d7e04-1f51-4c2c-8527-0f7352b50a55",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomChangeTime",
                "label" : "momChangeTime",
                "originalId" : "2d4d7e04-1f51-4c2c-8527-0f7352b50a55",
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
            "id" : "3524e43b-f55c-43ce-b62d-ed8610d40d68",
            "code" : "DgYjyChangeFactors",
            "name" : "换模因素"
          } ],
          "variables" : [ ],
          "id" : "57f0a06c-f0c5-4e92-8bff-ad4f85155638",
          "code" : "DgYjyChangeFactorsFromZ_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DgYjyChangeFactorsFromZ_frm",
          "name" : "换模因素主页_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DgYjyChangeFactorsFromZ_state_machine",
          "name" : "换模因素主页_frm",
          "uri" : "186b9611-7db1-44b8-bf1f-38991af0f881",
          "code" : "DgYjyChangeFactorsFromZ_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "换模因素",
          "fields" : [ ],
          "stateMachine" : "DgYjyChangeFactorsFromZ_state_machine",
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
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3d5db572-ba50-4958-89c3-fbcf43d3898d",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/data-grid-component/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "Load1"
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f8edf31d-82e3-49d7-b653-de7f05018ac7",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"换模因素维护\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4310",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "9eb6b410-6c7e-444f-ade4-24a89d4d00a4",
            "code" : "method1",
            "name" : "方法1",
            "params" : [ ],
            "handlerName" : "method1",
            "cmpId" : "f5ecac31-19fd-4aca-b997-6c83af1a1dec",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true
          }, {
            "id" : "77cdac37-a888-4326-b334-f923da956534",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"换模因维护\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4310",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{UISTATE~/data-grid-component/ids}\",\"action\":\"LoadAndEdit1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "52fa459b-de58-4718-a478-96cb23da007a",
            "code" : "rootviewmodelselectOpenTk1",
            "name" : "判断是否选择多条并打开弹框1",
            "params" : [ {
              "name" : "id",
              "shownName" : "数据id",
              "value" : "{UISTATE~/data-grid-component/ids}"
            }, {
              "name" : "method",
              "shownName" : "需要调用的方法",
              "value" : "rootviewmodelopenDialog2"
            } ],
            "handlerName" : "selectOpenTk",
            "cmpId" : "f5ecac31-19fd-4aca-b997-6c83af1a1dec",
            "isInvalid" : false,
            "isNewGenerated" : false,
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
          "name" : "换模因素",
          "fields" : [ {
            "type" : "Form",
            "id" : "4be9e370-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4be9e370-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4be9e370-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4be9e370-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
            "fieldName" : "momFactoryName_MomFactoryName_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "112ce25c-7811-4ca7-b8da-3a854f97862b",
            "fieldName" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
            "fieldName" : "momChangeFactors",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "7be5baed-61b1-4fe6-a56a-3bd92b62accc",
            "fieldName" : "momChangeTimes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "54627ba3-80b1-48b8-9622-d1f76b75f78a",
            "fieldName" : "momLineManagemen_MomLineManagemen_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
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
                  "id" : "8fd6f5c3-28d0-4456-a00d-c7eb07db1f23",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "8fd6f5c3-28d0-4456-a00d-c7eb07db1f23",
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
                  "id" : "86b46c92-9264-4bfb-9bc2-cae1c3a22747",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "86b46c92-9264-4bfb-9bc2-cae1c3a22747",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "fb915bd4-2942-4160-9df8-9d67b031041c",
                  "labelCode" : "MomBy1",
                  "code" : "MomBy1",
                  "name" : "备用字段1",
                  "control" : {
                    "id" : "fb915bd4-2942-4160-9df8-9d67b031041c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6a708f0e-6c1a-4071-b300-79f5958589ec",
                  "labelCode" : "MomBy2",
                  "code" : "MomBy2",
                  "name" : "备用字段2",
                  "control" : {
                    "id" : "6a708f0e-6c1a-4071-b300-79f5958589ec",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2471dae3-a426-42b8-bf5f-4591a3bd08c1",
                  "labelCode" : "MomBy3",
                  "code" : "MomBy3",
                  "name" : "备用字段3",
                  "control" : {
                    "id" : "2471dae3-a426-42b8-bf5f-4591a3bd08c1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "62b4c6df-9a72-4562-b6ed-6aa6f77f7943",
                  "labelCode" : "MomBy4",
                  "code" : "MomBy4",
                  "name" : "备用字段4",
                  "control" : {
                    "id" : "62b4c6df-9a72-4562-b6ed-6aa6f77f7943",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ec7fa7f4-7c5d-470c-87a8-d2b6ca992663",
                  "labelCode" : "MomBy5",
                  "code" : "MomBy5",
                  "name" : "备用字段5",
                  "control" : {
                    "id" : "ec7fa7f4-7c5d-470c-87a8-d2b6ca992663",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a7a10aac-2ce3-4b75-a152-75d82f9f0399",
                  "labelCode" : "MomBy6",
                  "code" : "MomBy6",
                  "name" : "备用字段6",
                  "control" : {
                    "id" : "a7a10aac-2ce3-4b75-a152-75d82f9f0399",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9fd62c88-9e6e-4512-9bbc-79dfb435da6e",
                  "labelCode" : "MomBy7",
                  "code" : "MomBy7",
                  "name" : "备用字段7",
                  "control" : {
                    "id" : "9fd62c88-9e6e-4512-9bbc-79dfb435da6e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9093b8bf-0de1-4d3d-80c5-6690941d0bfe",
                  "labelCode" : "MomBy8",
                  "code" : "MomBy8",
                  "name" : "备用字段8",
                  "control" : {
                    "id" : "9093b8bf-0de1-4d3d-80c5-6690941d0bfe",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb",
                  "labelCode" : "MomBy9",
                  "code" : "MomBy9",
                  "name" : "备用字段9",
                  "control" : {
                    "id" : "ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4",
                  "labelCode" : "MomBy10",
                  "code" : "MomBy10",
                  "name" : "备用字段10",
                  "control" : {
                    "id" : "dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4be9e370-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "4be9e370-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4be9e370-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "4be9e370-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "4be9e370-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "4be9e370-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4be9e370-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "4be9e370-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e",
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
                  "id" : "224fe727-ab19-4106-b7ed-0e4f3ff22d14",
                  "labelCode" : "MomFactoryName.MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "224fe727-ab19-4106-b7ed-0e4f3ff22d14",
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
                  "id" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
                  "labelCode" : "MomFactoryName.MomFactoryName_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DgYjyChangeFactors.momFactoryName_MomFactoryName_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : true,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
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
                    "displayFields" : "",
                    "mapFields" : "{'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'}"
                  }
                }, {
                  "id" : "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
                  "labelCode" : "MomWorkCenterName.MomWorkCenterName",
                  "code" : "MomWorkCenterName",
                  "name" : "所属工作中心",
                  "control" : {
                    "id" : "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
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
                  "id" : "112ce25c-7811-4ca7-b8da-3a854f97862b",
                  "labelCode" : "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
                  "code" : "MomWorkCenterName",
                  "name" : "工作中心名称",
                  "control" : {
                    "id" : "112ce25c-7811-4ca7-b8da-3a854f97862b",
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
                  "id" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
                  "labelCode" : "MomChangeFactors",
                  "code" : "MomChangeFactors",
                  "name" : "换模因素",
                  "control" : {
                    "id" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  },
                  "placeHolder" : ""
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
                  "labelCode" : "MomFactoryName.MomFactoryName_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DgYjyChangeFactors.momFactoryName_MomFactoryName_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : true,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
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
                    "displayFields" : "",
                    "mapFields" : "{'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'}"
                  }
                }, {
                  "id" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
                  "labelCode" : "MomChangeFactors",
                  "code" : "MomChangeFactors",
                  "name" : "换模因素",
                  "control" : {
                    "id" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  },
                  "placeHolder" : ""
                } ],
                "formId" : "DgYjyChangeFactorsFromZ",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "Filter1",
                "isControlInline" : true,
                "visible" : true,
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'换模因素主页'}}</h4>"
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
                    "click" : "rootviewmodelopenDialog1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelselectOpenTk1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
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
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "modalcontainer_4310",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DgYjyChangeFactorsFromT-488a-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DgYjyChangeFactorsFromT-488a-component-DgYjyChangeFactorsFromT-root-component"
              }, {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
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
              "dataSource" : "dgYjyChangeFactorss",
              "fields" : [ {
                "id" : "momFactoryName_MomFactoryName_MomFactoryName_c6c1da04_01oc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工厂名称",
                "captionTemplate" : null,
                "dataField" : "momFactoryName.momFactoryName_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFactoryName_MomFactoryName_MomFactoryName",
                  "field" : "c6c1da04-9330-4dbf-a968-acfa17bee490",
                  "fullPath" : "MomFactoryName.MomFactoryName_MomFactoryName"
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
                "id" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_112ce25c_4g0q",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工作中心名称",
                "captionTemplate" : null,
                "dataField" : "momWorkCenterName.momWorkCenterName_MomWorkCenterName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                  "field" : "112ce25c-7811-4ca7-b8da-3a854f97862b",
                  "fullPath" : "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName"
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
                "id" : "momChangeFactors_bb05aa48_fy0z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "换模因素",
                "binding" : {
                  "type" : "Form",
                  "path" : "momChangeFactors",
                  "field" : "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
                  "fullPath" : "MomChangeFactors"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momChangeFactors",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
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
                "captionTipStyler" : ""
              }, {
                "id" : "momChangeTimes_7be5baed_02u5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "换模时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momChangeTimes",
                  "field" : "7be5baed-61b1-4fe6-a56a-3bd92b62accc",
                  "fullPath" : "MomChangeTimes"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momChangeTimes",
                "dataType" : "number",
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "captionTipStyler" : ""
              }, {
                "id" : "momCreateEdit_CreatedBy_4be9e370_ldit",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "4be9e370-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedOn_4be9e370_78nd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "4be9e370-1961-459e-8e08-c613ea144d1c",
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momCreateEdit_LastChangedBy_4be9e370_qylc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "4be9e370-db7d-4441-a911-2d11ca7e8a44",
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_LastChangedOn_4be9e370_ak2k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "4be9e370-495b-4f29-a8fa-30644dd72fe6",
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momLineManagemen_MomLineManagemen_MomLineName_54627ba3_frbl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "产线名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLineManagemen_MomLineManagemen_MomLineName",
                  "field" : "54627ba3-80b1-48b8-9622-d1f76b75f78a",
                  "fullPath" : "MomLineManagemen.MomLineManagemen_MomLineName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momLineManagemen.momLineManagemen_MomLineName",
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
              "filterChanged" : null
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
            "host" : "3d5db572-ba50-4958-89c3-fbcf43d3898d",
            "handler" : "RemoveRows"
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
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "f8edf31d-82e3-49d7-b653-de7f05018ac7",
            "handler" : "openDialog"
          }, {
            "host" : "77cdac37-a888-4326-b334-f923da956534",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "f5ecac31-19fd-4aca-b997-6c83af1a1dec",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
          "name" : "DgYjyChangeFactorsFromZ_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "9eb6b410-6c7e-444f-ade4-24a89d4d00a4",
            "handler" : "method1"
          }, {
            "host" : "52fa459b-de58-4718-a478-96cb23da007a",
            "handler" : "selectOpenTk"
          } ],
          "code" : "DgYjyChangeFactorsFromZ_frm_Controller",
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
          "events" : [ ],
          "commands" : [ {
            "code" : "Load",
            "name" : "加载数据",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DgYjyChangeFactorsFromT-488a-component",
          "subscribeOn" : "save",
          "targetComponent" : "DgYjyChangeFactorsFromZ",
          "invoke" : "Load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "830defce-2658-4342-ac6b-36f6bdc80bcb",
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
                "id" : "f8edf31d-82e3-49d7-b653-de7f05018ac7",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"换模因素维护\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_4310",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}",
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
                "id" : "52fa459b-de58-4718-a478-96cb23da007a",
                "label" : "rootviewmodelselectOpenTk1",
                "name" : "判断是否选择多条并打开弹框1",
                "handlerName" : "selectOpenTk",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "数据id",
                  "value" : "{UISTATE~/data-grid-component/ids}"
                }, {
                  "name" : "method",
                  "shownName" : "需要调用的方法",
                  "value" : "rootviewmodelopenDialog2"
                } ],
                "cmpId" : "f5ecac31-19fd-4aca-b997-6c83af1a1dec",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "f5ecac31-19fd-4aca-b997-6c83af1a1dec",
                "label" : "DgYjyChangeFactorsFromZ_frm_Controller",
                "name" : "换模因素主页_frm_Controller"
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
                "id" : "3d5db572-ba50-4958-89c3-fbcf43d3898d",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/data-grid-component/ids}"
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
        } ],
        "externalComponents" : [ {
          "id" : "DgYjyChangeFactorsFromT-488a-component",
          "uri" : "6a8d6bca-2f28-4a47-aca9-f95115f3bb13",
          "name" : "换模因素维护",
          "code" : "DgYjyChangeFactorsFromT",
          "fileName" : "DgYjyChangeFactorsFromT.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Front",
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
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_4310",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglyjyjcsjhmys-front",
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
    "CreationDate" : null,
    "Id" : "830defce-2658-4342-ac6b-36f6bdc80bcb"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}