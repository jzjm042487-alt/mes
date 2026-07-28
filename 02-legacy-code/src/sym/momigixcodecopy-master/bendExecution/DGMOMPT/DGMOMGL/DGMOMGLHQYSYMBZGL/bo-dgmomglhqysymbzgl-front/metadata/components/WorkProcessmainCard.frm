{
  "Header" : {
    "Code" : "WorkProcessmainCard",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
    "CertId" : null,
    "Name" : "车间工序维护卡片",
    "FileName" : "WorkProcessmainCard.frm",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "21a84d87-431b-4428-ba3f-dd538fa7c7ec",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "79f7bdb4-5bee-4b16-808a-eb430195f1c2",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
      "Code" : "WorkProcessmainCard.frm",
      "Name" : "WorkProcessmainCard.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "21a84d87-431b-4428-ba3f-dd538fa7c7ec",
    "Contents" : {
      "module" : {
        "id" : "WorkProcessmainCard",
        "code" : "WorkProcessmainCard",
        "name" : "车间工序维护卡片",
        "caption" : "车间工序维护卡片",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-05-28T10:38:50.534Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "06fd92e5-3335-4ca9-a691-45c821c9eb21",
          "eapiCode" : "WorkProcessmainCard_frm",
          "eapiName" : "车间工序维护卡片_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/WorkProcessmainCard_frm",
          "variables" : [ ],
          "id" : "f0c93d1f-9ec8-4ac8-a5cd-4843e8875cf3",
          "sourceType" : "vo",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "ef8c31bd-75c4-40af-8139-db7ca98a0c82",
                "originalId" : "ef8c31bd-75c4-40af-8139-db7ca98a0c82",
                "path" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "label" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "603659ab-9f24-4d89-89b2-10b4e911f0a0",
                "originalId" : "603659ab-9f24-4d89-89b2-10b4e911f0a0",
                "path" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "label" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "id" : "cde951ed-31fe-4c00-b8c1-29edf48d896e",
                "originalId" : "cde951ed-31fe-4c00-b8c1-29edf48d896e",
                "path" : "ProcessCode",
                "bindingField" : "processCode",
                "bindingPath" : "processCode",
                "code" : "ProcessCode",
                "label" : "processCode",
                "name" : "工序编码"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "id" : "a0cf206c-3679-477a-93d0-c892021ca024",
                "originalId" : "a0cf206c-3679-477a-93d0-c892021ca024",
                "path" : "ProcessName",
                "bindingField" : "processName",
                "bindingPath" : "processName",
                "code" : "ProcessName",
                "label" : "processName",
                "name" : "工序名称"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "id" : "c4dea0da-99bd-4af4-9a39-56b9f33e4f03",
                "originalId" : "c4dea0da-99bd-4af4-9a39-56b9f33e4f03",
                "path" : "WorkHourMin",
                "bindingField" : "workHourMin",
                "bindingPath" : "workHourMin",
                "code" : "WorkHourMin",
                "label" : "workHourMin",
                "name" : "工时公分"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 360,
                  "name" : "String"
                },
                "id" : "02f8d6b1-87db-4e87-a74a-f6c934122763",
                "originalId" : "02f8d6b1-87db-4e87-a74a-f6c934122763",
                "path" : "WorkHourMincoefficient",
                "bindingField" : "workHourMincoefficient",
                "bindingPath" : "workHourMincoefficient",
                "code" : "WorkHourMincoefficient",
                "label" : "workHourMincoefficient",
                "name" : "工时公分系数"
              }, {
                "$type" : "ComplexField",
                "originalId" : "c437db7c-fdee-45aa-8f0d-6479dde73d68",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "c437db7c-fdee-45aa-8f0d-6479dde73d68",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoC437",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人",
                    "id" : "c437db7c-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间",
                    "id" : "c437db7c-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "c437db7c-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "c437db7c-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "name" : "创建人ID",
                    "id" : "c437db7c-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "label" : "createdById",
                    "code" : "CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "name" : "最后修改人ID",
                    "id" : "c437db7c-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "label" : "lastChangedById",
                    "code" : "LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "originalId" : "61d19621-a548-494f-9f90-8de02e9fb5de",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)----",
                "id" : "61d19621-a548-494f-9f90-8de02e9fb5de",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState"
              } ],
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "47f8f098-5769-4d37-a39b-1351b48f3bfa",
                    "originalId" : "47f8f098-5769-4d37-a39b-1351b48f3bfa",
                    "path" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "code" : "ID",
                    "label" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "e15b3730-86a7-457e-ad22-53d18b34448e",
                    "originalId" : "e15b3730-86a7-457e-ad22-53d18b34448e",
                    "path" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "d7bf41b0-0152-401b-8d14-384ef9b926b9",
                    "code" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "d7bf41b0-0152-401b-8d14-384ef9b926b9",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfoD7bf",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "code" : "CreatedBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "name" : "创建人",
                        "id" : "d7bf41b0-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "label" : "createdBy"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "code" : "CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "name" : "创建时间",
                        "id" : "d7bf41b0-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "label" : "createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "code" : "LastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "name" : "最后修改人",
                        "id" : "d7bf41b0-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "label" : "lastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "code" : "LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "name" : "最后修改时间",
                        "id" : "d7bf41b0-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "label" : "lastChangedOn"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById",
                        "name" : "创建人ID",
                        "id" : "d7bf41b0-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "label" : "createdById",
                        "code" : "CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "name" : "最后修改人ID",
                        "id" : "d7bf41b0-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "label" : "lastChangedById",
                        "code" : "LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "originalId" : "4fb722c9-4baa-42d4-a77e-deb74f440e45",
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)----",
                    "id" : "4fb722c9-4baa-42d4-a77e-deb74f440e45",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "f95ba37a-eef7-403a-982b-a186b69ed924",
                    "code" : "StandArdWH",
                    "bindingField" : "standArdWH",
                    "bindingPath" : "standArdWH",
                    "name" : "标准工序维护",
                    "id" : "f95ba37a-eef7-403a-982b-a186b69ed924",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "standArdWH",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "originalId" : "78a5cdf4-8f9d-44e0-96bf-80aba5694304",
                        "code" : "StandArdWH",
                        "bindingField" : "standArdWH",
                        "bindingPath" : "standArdWH.standArdWH",
                        "name" : "标准工序维护",
                        "id" : "78a5cdf4-8f9d-44e0-96bf-80aba5694304",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "StandArdWH.StandArdWH",
                        "label" : "standArdWH"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "originalId" : "69540292-9e72-4e3e-9f07-d2bc9fd8b56e",
                        "code" : "ID",
                        "bindingField" : "standArdWH_StandArdWH_ID",
                        "bindingPath" : "standArdWH.standArdWH_ID",
                        "name" : "主键",
                        "id" : "69540292-9e72-4e3e-9f07-d2bc9fd8b56e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "StandArdWH.StandArdWH_ID",
                        "label" : "standArdWH_ID"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "originalId" : "28ae6a6c-4bc7-4352-a6d2-dc23cb7fea55",
                        "code" : "MomProcessCode",
                        "bindingField" : "standArdWH_StandArdWH_MomProcessCode",
                        "bindingPath" : "standArdWH.standArdWH_MomProcessCode",
                        "name" : "工序编码",
                        "id" : "28ae6a6c-4bc7-4352-a6d2-dc23cb7fea55",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "StandArdWH.StandArdWH_MomProcessCode",
                        "label" : "standArdWH_MomProcessCode"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "originalId" : "8f060ad0-179e-477e-a06f-0691539d7ab7",
                        "code" : "MomProcessName",
                        "bindingField" : "standArdWH_StandArdWH_MomProcessName",
                        "bindingPath" : "standArdWH.standArdWH_MomProcessName",
                        "name" : "工序名称",
                        "id" : "8f060ad0-179e-477e-a06f-0691539d7ab7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "StandArdWH.StandArdWH_MomProcessName",
                        "label" : "standArdWH_MomProcessName"
                      } ],
                      "name" : "DgYjyStandardProcess78a5",
                      "displayName" : "标准工序维护"
                    },
                    "path" : "StandArdWH",
                    "label" : "standArdWH"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "displayName" : "车间维护子表",
                  "name" : "DGMOMGLCJGXWHS"
                },
                "id" : "d0bb0d31-8cfb-4199-a59d-c063c6ef8980",
                "code" : "DGMOMGLCJGXWHS",
                "label" : "dgmomglcjgxwhss",
                "name" : "车间维护子表"
              } ],
              "primary" : "id",
              "displayName" : "车间工序维护",
              "name" : "DGMOMGLHQYSYMCJGXWH"
            },
            "id" : "9fac7e27-5c40-4b22-b197-24ccdfbcdf88",
            "code" : "DGMOMGLHQYSYMCJGXWH",
            "label" : "dgmomglhqysymcjgxwhs",
            "name" : "车间工序维护"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "WorkProcessmainCard_frm",
          "name" : "车间工序维护卡片_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "WorkProcessmainCard_state_machine",
          "name" : "车间工序维护卡片_frm",
          "uri" : "75ff15ce-5e52-4ccd-8b44-0a9e18692e12",
          "code" : "WorkProcessmainCard_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "车间工序维护",
          "fields" : [ ],
          "stateMachine" : "WorkProcessmainCard_state_machine",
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
            "id" : "840e4147-e60c-46f7-a6d5-e6b6cc2d5025",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "30efe76b-12c3-4d66-8f20-1347058560b4",
            "code" : "rootviewmodelSaveAndClose1",
            "name" : "保存并关闭1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "SaveAndClose",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "车间工序维护",
          "fields" : [ {
            "type" : "Form",
            "id" : "cde951ed-31fe-4c00-b8c1-29edf48d896e",
            "fieldName" : "processCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "a0cf206c-3679-477a-93d0-c892021ca024",
            "fieldName" : "processName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "c4dea0da-99bd-4af4-9a39-56b9f33e4f03",
            "fieldName" : "workHourMin",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "02f8d6b1-87db-4e87-a74a-f6c934122763",
            "fieldName" : "workHourMincoefficient",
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
          "id" : "dgmomglcjgxwhs-component-viewmodel",
          "code" : "dgmomglcjgxwhs-component-viewmodel",
          "name" : "车间维护子表",
          "fields" : [ {
            "type" : "Form",
            "id" : "28ae6a6c-4bc7-4352-a6d2-dc23cb7fea55",
            "fieldName" : "standArdWH_StandArdWH_MomProcessCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessCode",
                  "displayName" : "标准工序帮助车间用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momProcessCode",
                "displayType" : "List",
                "mapFields" : "{'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'}",
                "helpId" : "511068d3-aab2-40ec-ad1e-f2e3a7cde7de"
              },
              "name" : "工序编码",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "8f060ad0-179e-477e-a06f-0691539d7ab7",
            "fieldName" : "standArdWH_StandArdWH_MomProcessName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessName",
                  "displayName" : "标准工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momProcessName",
                "displayType" : "List",
                "mapFields" : "{'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'}",
                "helpId" : "7df7cd69-3e3c-4471-ab64-d90aca768141"
              },
              "name" : "工序名称",
              "require" : true,
              "readonly" : false
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglcjgxwhss",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "265531e1-6266-48e8-ba9d-3c28d73c0bb2",
            "code" : "dgmomglcjgxwhsAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a04de33-26f4-4484-9e5a-0219a3782312",
            "code" : "dgmomglcjgxwhsRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglcjgxwhs-component}/dgmomglcjgxwhss/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "95562e66-ba8f-4b56-97a7-ae0a1e586cbd",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomglcjgxwhs-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglcjgxwhs-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'车间工序维护卡片'}}</h4>"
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
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelSaveAndClose1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
                      "selected" : "dgmomglcjgxwhs-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglcjgxwhs-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "车间维护子表",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglcjgxwhs-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglcjgxwhs-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglcjgxwhs-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglcjgxwhsAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglcjgxwhs-component-viewmodel.dgmomglcjgxwhsAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "dgmomglcjgxwhsRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglcjgxwhs-component-viewmodel.rootviewmodelbatchDelete1",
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
                "id" : "processCode_cde951ed_1jp8",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序编码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "processCode",
                  "field" : "cde951ed-31fe-4c00-b8c1-29edf48d896e",
                  "fullPath" : "ProcessCode"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "processCode",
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
                "id" : "processName_a0cf206c_ikpx",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "processName",
                  "field" : "a0cf206c-3679-477a-93d0-c892021ca024",
                  "fullPath" : "ProcessName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "processName",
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
                "id" : "workHourMin_c4dea0da_ihz9",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工时公分",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "workHourMin",
                  "field" : "c4dea0da-99bd-4af4-9a39-56b9f33e4f03",
                  "fullPath" : "WorkHourMin"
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
                "path" : "workHourMin",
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
                "id" : "workHourMincoefficient_02f8d6b1_qn3s",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工时公分系数",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "workHourMincoefficient",
                  "field" : "02f8d6b1-87db-4e87-a74a-f6c934122763",
                  "fullPath" : "WorkHourMincoefficient"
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
                "path" : "workHourMincoefficient",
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
          "id" : "dgmomglcjgxwhs-component",
          "type" : "Component",
          "viewModel" : "dgmomglcjgxwhs-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglcjgxwhs-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglcjgxwhs",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglcjgxwhss",
              "fields" : [ {
                "id" : "standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "standArdWH_StandArdWH_MomProcessName",
                  "field" : "8f060ad0-179e-477e-a06f-0691539d7ab7",
                  "fullPath" : "StandArdWH.StandArdWH_MomProcessName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "standArdWH.standArdWH_MomProcessName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "工序名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "standArdWH_StandArdWH_MomProcessName",
                    "field" : "8f060ad0-179e-477e-a06f-0691539d7ab7",
                    "fullPath" : "StandArdWH.StandArdWH_MomProcessName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessName",
                    "displayName" : "标准工序帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momProcessName",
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
                  "mapFields" : "{'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'}",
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
                  "path" : "standArdWH.standArdWH_MomProcessName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "7df7cd69-3e3c-4471-ab64-d90aca768141",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "standArdWH_StandArdWH_MomProcessCode",
                  "field" : "28ae6a6c-4bc7-4352-a6d2-dc23cb7fea55",
                  "fullPath" : "StandArdWH.StandArdWH_MomProcessCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "standArdWH.standArdWH_MomProcessCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "工序编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "standArdWH_StandArdWH_MomProcessCode",
                    "field" : "28ae6a6c-4bc7-4352-a6d2-dc23cb7fea55",
                    "fullPath" : "StandArdWH.StandArdWH_MomProcessCode"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessCode",
                    "displayName" : "标准工序帮助车间用",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momProcessCode",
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
                  "mapFields" : "{'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'}",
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
                  "path" : "standArdWH.standArdWH_MomProcessCode",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "511068d3-aab2-40ec-ad1e-f2e3a7cde7de",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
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
              "showLineNumber" : true,
              "appendRow" : "dgmomglcjgxwhsAddItem1",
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
              "allowEmpty" : true,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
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
            "host" : "265531e1-6266-48e8-ba9d-3c28d73c0bb2",
            "handler" : "AddItem"
          }, {
            "host" : "1a04de33-26f4-4484-9e5a-0219a3782312",
            "handler" : "RemoveItem"
          }, {
            "host" : "840e4147-e60c-46f7-a6d5-e6b6cc2d5025",
            "handler" : "Close"
          }, {
            "host" : "30efe76b-12c3-4d66-8f20-1347058560b4",
            "handler" : "SaveAndClose"
          }, {
            "host" : "95562e66-ba8f-4b56-97a7-ae0a1e586cbd",
            "handler" : "batchDelete"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysymbzgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "saveclick",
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
        "expressions" : [ ],
        "metadataId" : "21a84d87-431b-4428-ba3f-dd538fa7c7ec",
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
                "id" : "30efe76b-12c3-4d66-8f20-1347058560b4",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel"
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
                "id" : "840e4147-e60c-46f7-a6d5-e6b6cc2d5025",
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
            "id" : "dgmomglcjgxwhsAddButton",
            "viewModelId" : "dgmomglcjgxwhs-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglcjgxwhs-component",
                "viewModelId" : "dgmomglcjgxwhs-component-viewmodel"
              },
              "command" : {
                "id" : "265531e1-6266-48e8-ba9d-3c28d73c0bb2",
                "label" : "dgmomglcjgxwhsAddItem1",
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
            "id" : "dgmomglcjgxwhsRemoveButton",
            "viewModelId" : "dgmomglcjgxwhs-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglcjgxwhs-component",
                "viewModelId" : "dgmomglcjgxwhs-component-viewmodel"
              },
              "command" : {
                "id" : "95562e66-ba8f-4b56-97a7-ae0a1e586cbd",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomglcjgxwhs-component}/ids}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
            "id" : "dataGrid_dgmomglcjgxwhs",
            "viewModelId" : "dgmomglcjgxwhs-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglcjgxwhs-component",
                "viewModelId" : "dgmomglcjgxwhs-component-viewmodel"
              },
              "command" : {
                "id" : "265531e1-6266-48e8-ba9d-3c28d73c0bb2",
                "label" : "dgmomglcjgxwhsAddItem1",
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
        "enableServerSideChangeDetection" : true,
        "combineFormMode" : "custom"
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}