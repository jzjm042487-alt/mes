{
  "Header" : {
    "Code" : "DGMOMGLHQYCZGLForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
    "CertId" : null,
    "Name" : "材质管理表单",
    "FileName" : "DGMOMGLHQYCZGLForm.frm",
    "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f598a2f1-cb6d-4322-900f-58a55268eace",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "dfd799ab-1a49-4b1d-b6c1-e40fce4da999",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
      "Code" : "DGMOMGLHQYCZGLForm.frm",
      "Name" : "DGMOMGLHQYCZGLForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "f598a2f1-cb6d-4322-900f-58a55268eace",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYCZGLForm",
        "code" : "DGMOMGLHQYCZGLForm",
        "name" : "材质管理表单",
        "caption" : "材质管理表单",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-21T08:18:31.914Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "name" : "材质管理表单_frm",
          "id" : "70dc4ed4-6ed8-4fb3-b15d-24fb7254069e",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYCZGLForm_frm",
          "entities" : [ {
            "name" : "材质管理",
            "id" : "ff087ffa-7508-40ce-9bb9-66f8b035138f",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : true,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "e46fac04-0f50-481c-84f6-8471648aaa56",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "originalId" : "e46fac04-0f50-481c-84f6-8471648aaa56",
                "label" : "id",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "版本",
                "id" : "12c6ad21-8ed2-4c76-b117-c8460a1e34ca",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "originalId" : "12c6ad21-8ed2-4c76-b117-c8460a1e34ca",
                "label" : "version",
                "code" : "Version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "材料分类",
                "id" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterialPage",
                "bindingPath" : "momMaterialPage",
                "bindingField" : "momMaterialPage",
                "originalId" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                "label" : "momMaterialPage",
                "code" : "MomMaterialPage"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "材料类型",
                "id" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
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
                    "name" : "合金钢",
                    "value" : "0"
                  }, {
                    "name" : "非合金钢",
                    "value" : "1"
                  } ]
                },
                "path" : "MomMaterialType",
                "bindingPath" : "momMaterialType",
                "bindingField" : "momMaterialType",
                "originalId" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
                "label" : "momMaterialType",
                "code" : "MomMaterialType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "材质",
                "id" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterialQuality",
                "bindingPath" : "momMaterialQuality",
                "bindingField" : "momMaterialQuality",
                "originalId" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                "label" : "momMaterialQuality",
                "code" : "MomMaterialQuality"
              }, {
                "$type" : "ComplexField",
                "name" : "所属车间",
                "id" : "fe55bd0d-435c-47ab-9125-7fec46bb62c1",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "所属车间",
                    "id" : "96bf998a-63b6-46c9-b699-100fe258d61e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop",
                    "bindingPath" : "momWorkshop.momWorkshop",
                    "bindingField" : "momWorkshop",
                    "originalId" : "96bf998a-63b6-46c9-b699-100fe258d61e",
                    "label" : "momWorkshop",
                    "code" : "MomWorkshop"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "fa3ce510-3cdd-4507-944b-f8ca2a522cd9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_ID",
                    "bindingPath" : "momWorkshop.momWorkshop_ID",
                    "bindingField" : "momWorkshop_MomWorkshop_ID",
                    "originalId" : "fa3ce510-3cdd-4507-944b-f8ca2a522cd9",
                    "label" : "momWorkshop_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂名称",
                    "id" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_MomFactoryName",
                    "bindingPath" : "momWorkshop.momWorkshop_MomFactoryName",
                    "bindingField" : "momWorkshop_MomWorkshop_MomFactoryName",
                    "originalId" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                    "label" : "momWorkshop_MomFactoryName",
                    "code" : "MomFactoryName"
                  } ],
                  "primary" : "momWorkshop",
                  "entities" : [ ],
                  "name" : "GCJMSYMGCGL96bf",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkshop",
                "bindingPath" : "momWorkshop",
                "bindingField" : "momWorkshop",
                "originalId" : "fe55bd0d-435c-47ab-9125-7fec46bb62c1",
                "label" : "momWorkshop",
                "code" : "MomWorkshop"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "牌号",
                "id" : "2afd6c61-ad70-4755-80e3-e473b31e6458",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMark",
                "bindingPath" : "momMark",
                "bindingField" : "momMark",
                "originalId" : "2afd6c61-ad70-4755-80e3-e473b31e6458",
                "label" : "momMark",
                "code" : "MomMark"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备注",
                "id" : "c30a6d17-4574-47f5-95a7-178b291f0266",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5200,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomRemark",
                "bindingPath" : "momRemark",
                "bindingField" : "momRemark",
                "originalId" : "c30a6d17-4574-47f5-95a7-178b291f0266",
                "label" : "momRemark",
                "code" : "MomRemark"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段1",
                "id" : "7211d1f5-4449-4018-8f98-8fcbfeed12bd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1",
                "originalId" : "7211d1f5-4449-4018-8f98-8fcbfeed12bd",
                "label" : "momBy1",
                "code" : "MomBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段2",
                "id" : "f0a43af2-e3ac-46cf-95ae-d3fe8bd7b224",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2",
                "originalId" : "f0a43af2-e3ac-46cf-95ae-d3fe8bd7b224",
                "label" : "momBy2",
                "code" : "MomBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段3",
                "id" : "a3706506-af9c-41fe-a53a-34192f3c02d8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "bindingPath" : "momBy3",
                "bindingField" : "momBy3",
                "originalId" : "a3706506-af9c-41fe-a53a-34192f3c02d8",
                "label" : "momBy3",
                "code" : "MomBy3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段4",
                "id" : "de37ad15-2580-48e9-8553-1f7e3d61dc9d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "bindingPath" : "momBy4",
                "bindingField" : "momBy4",
                "originalId" : "de37ad15-2580-48e9-8553-1f7e3d61dc9d",
                "label" : "momBy4",
                "code" : "MomBy4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段5",
                "id" : "ee13bce9-9e31-4c8e-843a-1d0b8a0e8c7f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "bindingPath" : "momBy5",
                "bindingField" : "momBy5",
                "originalId" : "ee13bce9-9e31-4c8e-843a-1d0b8a0e8c7f",
                "label" : "momBy5",
                "code" : "MomBy5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段6",
                "id" : "235a9913-c656-4059-b8e2-324c0b7445d4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "bindingPath" : "momBy6",
                "bindingField" : "momBy6",
                "originalId" : "235a9913-c656-4059-b8e2-324c0b7445d4",
                "label" : "momBy6",
                "code" : "MomBy6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段7",
                "id" : "361682f1-0326-40da-830a-b9c47d12569f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "bindingPath" : "momBy7",
                "bindingField" : "momBy7",
                "originalId" : "361682f1-0326-40da-830a-b9c47d12569f",
                "label" : "momBy7",
                "code" : "MomBy7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段8",
                "id" : "07b18b63-fedf-4626-aab4-e7d9de6e8727",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "bindingPath" : "momBy8",
                "bindingField" : "momBy8",
                "originalId" : "07b18b63-fedf-4626-aab4-e7d9de6e8727",
                "label" : "momBy8",
                "code" : "MomBy8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段9",
                "id" : "b57cfa25-fe6e-4a37-876e-e81b3e4ab519",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "bindingPath" : "momBy9",
                "bindingField" : "momBy9",
                "originalId" : "b57cfa25-fe6e-4a37-876e-e81b3e4ab519",
                "label" : "momBy9",
                "code" : "MomBy9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段10",
                "id" : "f1c34315-7eee-4cd1-8c00-dcf9dd75d080",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10",
                "originalId" : "f1c34315-7eee-4cd1-8c00-dcf9dd75d080",
                "label" : "momBy10",
                "code" : "MomBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "bcb22abf-cb02-4245-a8ea-fa5862658014",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoBcB2",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "bcb22abf-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "创建时间",
                    "id" : "bcb22abf-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "bcb22abf-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "最后修改时间",
                    "id" : "bcb22abf-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "originalId" : "bcb22abf-cb02-4245-a8ea-fa5862658014",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "ad481aef-7097-49fa-b6c2-9989bf34d456",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "bindingPath" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "originalId" : "ad481aef-7097-49fa-b6c2-9989bf34d456",
                "label" : "momlsAbandon",
                "code" : "MomlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "4bed25b7-6d25-423e-b557-ca96ee904619",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "originalId" : "4bed25b7-6d25-423e-b557-ca96ee904619",
                "label" : "momDataState",
                "code" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "bindingField" : "momSpecifiCations",
                "bindingPath" : "momSpecifiCations",
                "code" : "MomSpecifiCations",
                "originalId" : "7740fc65-0162-4fe1-9824-102974396007",
                "name" : "规格",
                "id" : "7740fc65-0162-4fe1-9824-102974396007",
                "type" : {
                  "$type" : "StringType",
                  "length" : 3000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSpecifiCations",
                "label" : "momSpecifiCations"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "defaultValue" : "",
                "require" : false,
                "readonly" : false,
                "bindingField" : "momGroove",
                "bindingPath" : "momGroove",
                "code" : "MomGroove",
                "originalId" : "94049d89-05fd-494e-a2a2-8f528ab9d43c",
                "name" : "坡口",
                "id" : "94049d89-05fd-494e-a2a2-8f528ab9d43c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 3000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomGroove",
                "label" : "momGroove"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "是否硬度检测",
                "id" : "b4d35ac9-ed5e-48e2-b76f-9d7f5db54f8f",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "path" : "MomIsYDCheck",
                "label" : "momIsYDCheck",
                "code" : "MomIsYDCheck",
                "originalId" : "b4d35ac9-ed5e-48e2-b76f-9d7f5db54f8f",
                "bindingField" : "momIsYDCheck",
                "bindingPath" : "momIsYDCheck"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "硬度值上限",
                "id" : "172454e0-fedd-43c8-a526-91aec8551749",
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
                "originalId" : "172454e0-fedd-43c8-a526-91aec8551749",
                "bindingField" : "momHardnessTop",
                "bindingPath" : "momHardnessTop"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "硬度值下限",
                "id" : "bbed516a-4228-4ba7-bc04-4806cfcb5473",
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
                "originalId" : "bbed516a-4228-4ba7-bc04-4806cfcb5473",
                "bindingField" : "momHardnessBot",
                "bindingPath" : "momHardnessBot"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "硬度补偿值",
                "id" : "22a4180e-d2ac-4b51-8e28-c91484c67592",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomHardnessBc",
                "label" : "momHardnessBc",
                "code" : "MomHardnessBc",
                "originalId" : "22a4180e-d2ac-4b51-8e28-c91484c67592",
                "bindingField" : "momHardnessBc",
                "bindingPath" : "momHardnessBc"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "一体化材质",
                "id" : "269c783f-d2ca-445b-b5e2-603adb6c8872",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 3600,
                  "name" : "String"
                },
                "path" : "MomYTHMaterial",
                "code" : "MomYTHMaterial",
                "bindingField" : "momYTHMaterial",
                "bindingPath" : "momYTHMaterial",
                "label" : "momYTHMaterial",
                "originalId" : "269c783f-d2ca-445b-b5e2-603adb6c8872"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLHQYCZGL",
              "displayName" : "材质管理"
            },
            "label" : "dgmomglhqyczgls",
            "code" : "DGMOMGLHQYCZGL"
          } ],
          "code" : "DGMOMGLHQYCZGLForm_frm",
          "eapiId" : "673f1bca-2103-49c3-99c6-2fbef907a00e",
          "eapiCode" : "DGMOMGLHQYCZGLForm_frm",
          "eapiName" : "材质管理表单_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYCZGLForm_state_machine",
          "name" : "材质管理表单_frm",
          "uri" : "d3b0bdc6-2a20-4b81-b930-60bdd7238060",
          "code" : "DGMOMGLHQYCZGLForm_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "材质管理",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYCZGLForm_state_machine",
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
              "value" : "{UISTATE~/data-grid-component/ids}",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/data-grid-component/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/data-grid-component/id}",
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
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/data-grid-component/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/data-grid-component/id}",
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
              "value" : "{DATA~/data-grid-component/id}",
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
              "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "70ec6403-d11e-42a5-92b3-ce8c84f67947",
            "code" : "dataImport1",
            "name" : "数据导入1",
            "params" : [ {
              "name" : "type",
              "shownName" : "导入类型",
              "value" : "0",
              "defaultValue" : null
            }, {
              "name" : "ruleID",
              "shownName" : "规则Id",
              "value" : "0166a71f-3603-473e-8e1d-ac00fcc49b6e",
              "defaultValue" : null
            }, {
              "name" : "option",
              "shownName" : "参数配置",
              "value" : "{\"importdbRefresh\":true}",
              "defaultValue" : null
            } ],
            "handlerName" : "DataImport",
            "cmpId" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4cc18d88-b8cd-485a-bcc3-75d5ebc6f708",
            "code" : "dataExport1",
            "name" : "数据导出1",
            "params" : [ {
              "name" : "type",
              "shownName" : "导出类型",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "ruleID",
              "shownName" : "规则Id",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "option",
              "shownName" : "参数配置",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "DataExport",
            "cmpId" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1d4fc8b3-58a8-46d3-953c-8ee595a1012f",
            "code" : "listDataExport1",
            "name" : "列表导出命令1",
            "params" : [ {
              "name" : "ruleID",
              "shownName" : "规则ID",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "option",
              "shownName" : "参数配置",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "ListDataExport",
            "cmpId" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "63a3f608-61d3-4504-94b3-76d9a57fbe74",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"材质新增\",\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8888",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "1c395e16-7414-479b-bc6e-afbed2e03144",
            "code" : "rootviewmodelselectOpenTk1",
            "name" : "判断是否选择多条并打开弹框1",
            "params" : [ {
              "name" : "id",
              "shownName" : "数据id",
              "value" : "{UISTATE~/data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "method",
              "shownName" : "需要调用的方法",
              "value" : "RemoveRows1",
              "defaultValue" : null
            } ],
            "handlerName" : "selectOpenTk",
            "cmpId" : "aa846119-b365-4eae-b339-b9e4cb0c644b",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "91cfa6a5-3fde-4389-97b1-87cfb0889032",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"材质新增\",\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8888"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "7814b0f8-005d-47b6-b168-ae03dac4a983",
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
          "name" : "材质管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
            "fieldName" : "momMaterialPage",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
            "fieldName" : "momMaterialType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "b40f269b-4638-40f4-8d2d-481367df93ad",
            "fieldName" : "momMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
            "fieldName" : "momWorkshop_MomWorkshop_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属车间"
            }
          }, {
            "type" : "Form",
            "id" : "2afd6c61-ad70-4755-80e3-e473b31e6458",
            "fieldName" : "momMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bcb22abf-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bcb22abf-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bcb22abf-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bcb22abf-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "94049d89-05fd-494e-a2a2-8f528ab9d43c",
            "fieldName" : "momGroove",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "7740fc65-0162-4fe1-9824-102974396007",
            "fieldName" : "momSpecifiCations",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b4d35ac9-ed5e-48e2-b76f-9d7f5db54f8f",
            "fieldName" : "momIsYDCheck",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "269c783f-d2ca-445b-b5e2-603adb6c8872",
            "fieldName" : "momYTHMaterial",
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
              "value" : "Filter1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "root-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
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
              "class" : "f-page f-page-is-managelist  f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-yf35",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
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
              "enableAccordion" : false,
              "accordionMode" : "default",
              "showHeader" : false,
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "contents" : [ {
                "id" : "query-scheme-yf35",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                  "labelCode" : "MomMaterialPage",
                  "code" : "MomMaterialPage",
                  "name" : "材料分类",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                  "labelCode" : "MomWorkshop.MomWorkshop_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "工厂名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
                  "labelCode" : "MomMaterialType",
                  "code" : "MomMaterialType",
                  "name" : "材料类型",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "合金钢",
                      "value" : "0"
                    }, {
                      "name" : "非合金钢",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                  "labelCode" : "MomMaterialQuality",
                  "code" : "MomMaterialQuality",
                  "name" : "材质",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                  "labelCode" : "MomMaterialPage",
                  "code" : "MomMaterialPage",
                  "name" : "材料分类",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                  "labelCode" : "MomWorkshop.MomWorkshop_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "工厂名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
                  "labelCode" : "MomMaterialType",
                  "code" : "MomMaterialType",
                  "name" : "材料类型",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "合金钢",
                      "value" : "0"
                    }, {
                      "name" : "非合金钢",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                  "labelCode" : "MomMaterialQuality",
                  "code" : "MomMaterialQuality",
                  "name" : "材质",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "DGMOMGLHQYCZGLForm",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "Filter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'材质管理表单'}}</h4>"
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
                    "id" : "toolBarItem-sg1c",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog2",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "RemoveRows1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-data-import",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "导入",
                    "visible" : true,
                    "click" : "dataImport1",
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
                "id" : "modalcontainer_8888",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLHQYCZGLWHForm-i3qz-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DGMOMGLHQYCZGLWHForm-i3qz-component-DGMOMGLHQYCZGLWHForm-root-component"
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
          "afterViewInit" : null,
          "name" : "根组件"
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
              "dataSource" : "dgmomglhqyczgls",
              "fields" : [ {
                "id" : "momMaterialPage_620ab94d_lp3o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料分类",
                "captionTemplate" : null,
                "dataField" : "momMaterialPage",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialPage",
                  "field" : "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
                  "fullPath" : "MomMaterialPage"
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
                "id" : "momMaterialType_4d70a2ae_6sx3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料类型",
                "captionTemplate" : null,
                "dataField" : "momMaterialType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialType",
                  "field" : "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
                  "fullPath" : "MomMaterialType"
                },
                "enumData" : [ {
                  "name" : "合金钢",
                  "value" : "0"
                }, {
                  "name" : "非合金钢",
                  "value" : "1"
                } ],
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
                "captionTipStyler" : ""
              }, {
                "id" : "momMaterialQuality_b40f269b_auta",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "captionTemplate" : null,
                "dataField" : "momMaterialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialQuality",
                  "field" : "b40f269b-4638-40f4-8d2d-481367df93ad",
                  "fullPath" : "MomMaterialQuality"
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
                "id" : "momWorkshop_MomWorkshop_MomFactoryName_b72c7f14_fb74",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属车间",
                "captionTemplate" : null,
                "dataField" : "momWorkshop.momWorkshop_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkshop_MomWorkshop_MomFactoryName",
                  "field" : "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
                  "fullPath" : "MomWorkshop.MomWorkshop_MomFactoryName"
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
                "id" : "momMark_2afd6c61_zvxw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMark",
                  "field" : "2afd6c61-ad70-4755-80e3-e473b31e6458",
                  "fullPath" : "MomMark"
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
                "id" : "momGroove_94049d89_60am",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "坡口",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGroove",
                  "field" : "94049d89-05fd-494e-a2a2-8f528ab9d43c",
                  "fullPath" : "MomGroove"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momGroove",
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
                "id" : "momSpecifiCations_7740fc65_iglm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecifiCations",
                  "field" : "7740fc65-0162-4fe1-9824-102974396007",
                  "fullPath" : "MomSpecifiCations"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momSpecifiCations",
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
                "id" : "momYTHMaterial_269c783f_47tj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "一体化材质",
                "binding" : {
                  "type" : "Form",
                  "path" : "momYTHMaterial",
                  "field" : "269c783f-d2ca-445b-b5e2-603adb6c8872",
                  "fullPath" : "MomYTHMaterial"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momYTHMaterial",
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
                "id" : "momIsYDCheck_b4d35ac9_n5ij",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否硬度检测",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIsYDCheck",
                  "field" : "b4d35ac9-ed5e-48e2-b76f-9d7f5db54f8f",
                  "fullPath" : "MomIsYDCheck"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momIsYDCheck",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "否",
                  "value" : "0"
                }, {
                  "name" : "是",
                  "value" : "1"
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
                "id" : "momCreateEdit_CreatedBy_bcb22abf_rk54",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "bcb22abf-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "id" : "momCreateEdit_CreatedOn_bcb22abf_hxac",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "bcb22abf-1961-459e-8e08-c613ea144d1c",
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
                "id" : "momCreateEdit_LastChangedBy_bcb22abf_wf91",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "bcb22abf-db7d-4441-a911-2d11ca7e8a44",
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
                "id" : "momCreateEdit_LastChangedOn_bcb22abf_k47q",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "bcb22abf-495b-4f29-a8fa-30644dd72fe6",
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
          "afterViewInit" : null,
          "name" : "表格组件"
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
          }, {
            "host" : "9fa2fa3a-3bba-40ae-b00f-5b6a1fb1758b",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
          "path" : null,
          "name" : "DataImportExportCommand.webcmd",
          "refedHandlers" : [ {
            "host" : "70ec6403-d11e-42a5-92b3-ce8c84f67947",
            "handler" : "DataImport"
          }, {
            "host" : "4cc18d88-b8cd-485a-bcc3-75d5ebc6f708",
            "handler" : "DataExport"
          }, {
            "host" : "1d4fc8b3-58a8-46d3-953c-8ee595a1012f",
            "handler" : "ListDataExport"
          } ],
          "code" : "DataImportExportCommand",
          "nameSpace" : "Inspur.GS.Gsp.Common.DataIE"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "63a3f608-61d3-4504-94b3-76d9a57fbe74",
            "handler" : "openDialog"
          }, {
            "host" : "91cfa6a5-3fde-4389-97b1-87cfb0889032",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "aa846119-b365-4eae-b339-b9e4cb0c644b",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
          "name" : "DGMOMGLHQYCZGLForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "1c395e16-7414-479b-bc6e-afbed2e03144",
            "handler" : "selectOpenTk"
          } ],
          "code" : "DGMOMGLHQYCZGLForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyczgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "LoadData",
            "name" : "加载数据",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLHQYCZGLWHForm-i3qz-component",
          "subscribeOn" : "ClickSave",
          "targetComponent" : "DGMOMGLHQYCZGLForm",
          "invoke" : "LoadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "f598a2f1-cb6d-4322-900f-58a55268eace",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-yf35",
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
                "id" : "63a3f608-61d3-4504-94b3-76d9a57fbe74",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"材质新增\",\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_8888",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}",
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
            "id" : "toolBarItem-sg1c",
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
                "id" : "91cfa6a5-3fde-4389-97b1-87cfb0889032",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"材质新增\",\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_8888"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}"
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
                "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
                "label" : "RemoveRows1",
                "name" : "删除多行数据",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/data-grid-component/ids}",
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
            "id" : "button-data-import",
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
                "id" : "70ec6403-d11e-42a5-92b3-ce8c84f67947",
                "label" : "dataImport1",
                "name" : "数据导入1",
                "handlerName" : "DataImport",
                "params" : [ {
                  "name" : "type",
                  "shownName" : "导入类型",
                  "value" : "0",
                  "defaultValue" : null
                }, {
                  "name" : "ruleID",
                  "shownName" : "规则Id",
                  "value" : "0166a71f-3603-473e-8e1d-ac00fcc49b6e",
                  "defaultValue" : null
                }, {
                  "name" : "option",
                  "shownName" : "参数配置",
                  "value" : "{\"importdbRefresh\":true}",
                  "defaultValue" : null
                } ],
                "cmpId" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
                "label" : "DataImportExportCommand",
                "name" : "导入导出通用命令构件"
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component",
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component",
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component",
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
        } ],
        "externalComponents" : [ {
          "id" : "DGMOMGLHQYCZGLWHForm-i3qz-component",
          "uri" : "dae708f2-c6b9-41e4-8930-556a0119fd43",
          "name" : "材质管理维护表单",
          "code" : "DGMOMGLHQYCZGLWHForm",
          "fileName" : "DGMOMGLHQYCZGLWHForm.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "ClickSave",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_8888",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyczgl-front",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}