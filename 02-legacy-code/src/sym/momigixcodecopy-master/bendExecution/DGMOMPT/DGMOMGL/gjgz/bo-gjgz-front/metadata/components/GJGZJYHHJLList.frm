{
  "Header" : {
    "Code" : "GJGZJYHHJLList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
    "CertId" : null,
    "Name" : "工具工装借用还回记录列表",
    "FileName" : "GJGZJYHHJLList.frm",
    "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "73bca4fb-768d-4451-9142-586b9fedc84b",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "7d8c668d-7cdb-43b2-b4ec-88bd7064301a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
      "Code" : "GJGZJYHHJLList.frm",
      "Name" : "GJGZJYHHJLList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "73bca4fb-768d-4451-9142-586b9fedc84b",
    "Contents" : {
      "module" : {
        "id" : "GJGZJYHHJLList",
        "code" : "GJGZJYHHJLList",
        "name" : "工具工装借用还回记录列表",
        "caption" : "工具工装借用还回记录列表",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-08-12T02:45:46.723Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "620be90a-9420-4a7c-9ff5-5b815b889509",
          "eapiCode" : "GJGZJYHHJLList_frm",
          "eapiName" : "工具工装借用还回记录列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "voPath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "entities" : [ {
            "code" : "DGMOMGLSYMGJGZJYHHB",
            "label" : "dgmomglsymgjgzjyhhbs",
            "name" : "工具工装借用还回记录表",
            "id" : "99e4c7c6-9cc2-432a-88c1-e1e2c8573331",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "id",
                "bindingField" : "id",
                "code" : "ID",
                "label" : "id",
                "name" : "主键",
                "id" : "4a8ec305-1e5c-4ceb-9a46-0421cf820048",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "4a8ec305-1e5c-4ceb-9a46-0421cf820048"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingPath" : "version",
                "bindingField" : "version",
                "code" : "Version",
                "label" : "version",
                "name" : "版本",
                "id" : "248b592e-ec6b-49d2-abd6-8cee3fb8cf80",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "248b592e-ec6b-49d2-abd6-8cee3fb8cf80"
              }, {
                "$type" : "ComplexField",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "name" : "更新信息",
                "id" : "82c41195-43ab-4f97-84d2-05fb4a475390",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo82c4",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "name" : "创建人",
                    "id" : "82c41195-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "name" : "创建时间",
                    "id" : "82c41195-1961-459e-8e08-c613ea144d1c",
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
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "82c41195-db7d-4441-a911-2d11ca7e8a44",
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
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "82c41195-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "id" : "82c41195-a671-4a90-82ba-273972ffa1ab",
                    "path" : "MomCreateEdit.CreatedById",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "createdById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "code" : "CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "name" : "创建人ID"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "id" : "82c41195-bc80-478d-a669-a4728588686c",
                    "path" : "MomCreateEdit.LastChangedById",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "lastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "code" : "LastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "name" : "最后修改人ID"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "82c41195-43ab-4f97-84d2-05fb4a475390"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "ea918fb3-18ca-4523-8543-22f84a43dd85",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "ea918fb3-18ca-4523-8543-22f84a43dd85"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "parentID",
                "bindingField" : "parentID",
                "code" : "ParentID",
                "label" : "parentID",
                "name" : "出入库明细表ID",
                "id" : "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ParentID",
                "originalId" : "0e92cf01-c1d2-4ae2-a663-9d4639c9024c"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "bindingPath" : "momReplaceReturnState",
                "bindingField" : "momReplaceReturnState",
                "code" : "MomReplaceReturnState",
                "label" : "momReplaceReturnState",
                "name" : "更换还回状态",
                "id" : "3fd006b7-258e-466a-bee4-47c4543c72ba",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "更换",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "归还",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "报废",
                    "value" : "2"
                  }, {
                    "disabled" : false,
                    "name" : "续借",
                    "value" : "3"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "path" : "MomReplaceReturnState",
                "originalId" : "3fd006b7-258e-466a-bee4-47c4543c72ba"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "momGJKCIdGH",
                "bindingField" : "momGJKCIdGH",
                "code" : "MomGJKCIdGH",
                "label" : "momGJKCIdGH",
                "name" : "更换的库存ID",
                "id" : "09f82e37-6f3f-464c-89b1-d2f211877d9c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomGJKCIdGH",
                "originalId" : "09f82e37-6f3f-464c-89b1-d2f211877d9c"
              }, {
                "$type" : "ComplexField",
                "bindingPath" : "momToolinaId",
                "bindingField" : "momToolinaId",
                "code" : "MomToolinaId",
                "label" : "momToolinaId",
                "name" : "更换的工具ID",
                "id" : "dda2a256-efe1-4ea4-905d-ef217a54cd4f",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId",
                    "bindingField" : "momToolinaId",
                    "code" : "MomToolinaId",
                    "label" : "momToolinaId",
                    "name" : "更换的工具ID",
                    "id" : "59d50d7e-03f1-4b3c-b206-e3c3a54a8704",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId",
                    "originalId" : "59d50d7e-03f1-4b3c-b206-e3c3a54a8704"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_ID",
                    "bindingField" : "momToolinaId_MomToolinaId_ID",
                    "code" : "ID",
                    "label" : "momToolinaId_ID",
                    "name" : "主键",
                    "id" : "45c5bd46-76ba-4464-962b-8a1b0a1d3f9b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_ID",
                    "originalId" : "45c5bd46-76ba-4464-962b-8a1b0a1d3f9b"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomMaterialCode",
                    "bindingField" : "momToolinaId_MomToolinaId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "label" : "momToolinaId_MomMaterialCode",
                    "name" : "物料编码/图号",
                    "id" : "3093fbc2-22c9-41bf-8ad4-b446761a1146",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                    "originalId" : "3093fbc2-22c9-41bf-8ad4-b446761a1146"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomMaterialName",
                    "bindingField" : "momToolinaId_MomToolinaId_MomMaterialName",
                    "code" : "MomMaterialName",
                    "label" : "momToolinaId_MomMaterialName",
                    "name" : "物料名称",
                    "id" : "b4d17582-d776-4cb3-8ca1-55e2efd1b98b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomMaterialName",
                    "originalId" : "b4d17582-d776-4cb3-8ca1-55e2efd1b98b"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomMaterialType",
                    "bindingField" : "momToolinaId_MomToolinaId_MomMaterialType",
                    "code" : "MomMaterialType",
                    "label" : "momToolinaId_MomMaterialType",
                    "name" : "物料类型",
                    "id" : "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomMaterialType",
                    "originalId" : "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomModelNumber",
                    "bindingField" : "momToolinaId_MomToolinaId_MomModelNumber",
                    "code" : "MomModelNumber",
                    "label" : "momToolinaId_MomModelNumber",
                    "name" : "型号",
                    "id" : "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomModelNumber",
                    "originalId" : "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomSpecification",
                    "bindingField" : "momToolinaId_MomToolinaId_MomSpecification",
                    "code" : "MomSpecification",
                    "label" : "momToolinaId_MomSpecification",
                    "name" : "规格",
                    "id" : "52717d5b-462c-44a7-a8d5-c4a76965bb24",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomSpecification",
                    "originalId" : "52717d5b-462c-44a7-a8d5-c4a76965bb24"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomType",
                    "bindingField" : "momToolinaId_MomToolinaId_MomType",
                    "code" : "MomType",
                    "label" : "momToolinaId_MomType",
                    "name" : "分类",
                    "id" : "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomType",
                    "originalId" : "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momToolinaId.momToolinaId_MomUnit",
                    "bindingField" : "momToolinaId_MomToolinaId_MomUnit",
                    "code" : "MomUnit",
                    "label" : "momToolinaId_MomUnit",
                    "name" : "单位",
                    "id" : "b6987169-253d-441f-8021-787d249a2d5d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomUnit",
                    "originalId" : "b6987169-253d-441f-8021-787d249a2d5d"
                  } ],
                  "primary" : "momToolinaId",
                  "name" : "DGMOMGLSYMGJGZJCXXB59d5",
                  "displayName" : "工具工装基础信息表"
                },
                "path" : "MomToolinaId",
                "originalId" : "dda2a256-efe1-4ea4-905d-ef217a54cd4f"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingPath" : "momReplacementTime",
                "bindingField" : "momReplacementTime",
                "code" : "MomReplacementTime",
                "label" : "momReplacementTime",
                "name" : "更换时间",
                "id" : "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomReplacementTime",
                "originalId" : "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "momReplacement",
                "bindingField" : "momReplacement",
                "code" : "MomReplacement",
                "label" : "momReplacement",
                "name" : "更换人（库管）",
                "id" : "d8d45e25-6115-42fd-afbb-8e4cda379729",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReplacement",
                "originalId" : "d8d45e25-6115-42fd-afbb-8e4cda379729"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "momReplaceReason",
                "bindingField" : "momReplaceReason",
                "code" : "MomReplaceReason",
                "label" : "momReplaceReason",
                "name" : "更换原因",
                "id" : "a90e9630-6444-4614-840b-9b64f11bdd1d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 500,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReplaceReason",
                "originalId" : "a90e9630-6444-4614-840b-9b64f11bdd1d"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingPath" : "momReturnTime",
                "bindingField" : "momReturnTime",
                "code" : "MomReturnTime",
                "label" : "momReturnTime",
                "name" : "预计还回时间",
                "id" : "dae02197-8601-4fc9-af29-26438b683a0e",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomReturnTime",
                "originalId" : "dae02197-8601-4fc9-af29-26438b683a0e"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "bindingPath" : "momNumber",
                "bindingField" : "momNumber",
                "code" : "MomNumber",
                "label" : "momNumber",
                "name" : "更换/还回数量",
                "id" : "4130c9b2-08ad-4b91-ab69-9797a2e4aac6",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomNumber",
                "originalId" : "4130c9b2-08ad-4b91-ab69-9797a2e4aac6"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingPath" : "momRealReturnTime",
                "bindingField" : "momRealReturnTime",
                "code" : "MomRealReturnTime",
                "label" : "momRealReturnTime",
                "name" : "实际还回时间",
                "id" : "c338f269-b643-4fa2-8df7-f286fa875e91",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomRealReturnTime",
                "originalId" : "c338f269-b643-4fa2-8df7-f286fa875e91"
              }, {
                "$type" : "ComplexField",
                "bindingPath" : "momReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "label" : "momReservoirAreaId",
                "name" : "库区ID",
                "id" : "3adc671e-4ac1-42d7-a691-557048a70d39",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momReservoirAreaId",
                    "name" : "库区ID",
                    "id" : "5668c239-b38b-410f-9aea-618346cc234e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "originalId" : "5668c239-b38b-410f-9aea-618346cc234e"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_ID",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_ID",
                    "code" : "ID",
                    "label" : "momReservoirAreaId_ID",
                    "name" : "主键",
                    "id" : "091945c9-4198-48cc-91c4-441ebe102528",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                    "originalId" : "091945c9-4198-48cc-91c4-441ebe102528"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode",
                    "name" : "库区编码",
                    "id" : "e97eb2fd-3509-4cde-aa77-d15d31ac98be",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "e97eb2fd-3509-4cde-aa77-d15d31ac98be"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirAreaId_MomReservoirAreaName",
                    "name" : "库区名称",
                    "id" : "a961503e-0cec-42e0-ab32-dacd605691a8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "a961503e-0cec-42e0-ab32-dacd605691a8"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "label" : "momReservoirAreaId_MomReservoirAreaType",
                    "name" : "库区类型",
                    "id" : "555970de-d781-4608-9e8c-d4abb736a1bc",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "普通存储",
                        "value" : "0"
                      }, {
                        "name" : "烘焙存储",
                        "value" : "1"
                      }, {
                        "name" : "在制品存储",
                        "value" : "2"
                      }, {
                        "name" : "超期检修存储",
                        "value" : "3"
                      }, {
                        "name" : "报废存储",
                        "value" : "4"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                    "originalId" : "555970de-d781-4608-9e8c-d4abb736a1bc"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "name" : "DGMOMGLLJJCKGLKQXX5668",
                  "displayName" : "库区信息"
                },
                "path" : "MomReservoirAreaId",
                "originalId" : "3adc671e-4ac1-42d7-a691-557048a70d39"
              }, {
                "$type" : "ComplexField",
                "bindingPath" : "momGoodSalLocationId",
                "bindingField" : "momGoodSalLocationId",
                "code" : "MomGoodSalLocationId",
                "label" : "momGoodSalLocationId",
                "name" : "货位ID",
                "id" : "38c1f74e-d7bd-43c5-901c-cdfeb10f6170",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId",
                    "bindingField" : "momGoodSalLocationId",
                    "code" : "MomGoodSalLocationId",
                    "label" : "momGoodSalLocationId",
                    "name" : "货位ID",
                    "id" : "d0624424-ecac-4fa5-99fd-4bdd300d0a0d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId",
                    "originalId" : "d0624424-ecac-4fa5-99fd-4bdd300d0a0d"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_ID",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_ID",
                    "code" : "ID",
                    "label" : "momGoodSalLocationId_ID",
                    "name" : "主键",
                    "id" : "69be35cb-159e-471b-a4e4-d422086d9b3c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_ID",
                    "originalId" : "69be35cb-159e-471b-a4e4-d422086d9b3c"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "label" : "momGoodSalLocationId_MomGoodsAllocation",
                    "name" : "货位",
                    "id" : "6c922d18-e744-4c9b-9dbb-2afaff55f76f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
                    "originalId" : "6c922d18-e744-4c9b-9dbb-2afaff55f76f"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomWarehouseName",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momGoodSalLocationId_MomWarehouseName",
                    "name" : "仓库名称",
                    "id" : "d8486be5-57fb-4c17-ab3a-759682f0cf1f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
                    "originalId" : "d8486be5-57fb-4c17-ab3a-759682f0cf1f"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomReservoirAreaMessage",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomReservoirAreaMessage",
                    "code" : "MomReservoirAreaMessage",
                    "label" : "momGoodSalLocationId_MomReservoirAreaMessage",
                    "name" : "库区信息",
                    "id" : "0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage",
                    "originalId" : "0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2"
                  } ],
                  "primary" : "momGoodSalLocationId",
                  "name" : "DGMOMGLLJJCKGLHWXXD062",
                  "displayName" : "货位信息"
                },
                "path" : "MomGoodSalLocationId",
                "originalId" : "38c1f74e-d7bd-43c5-901c-cdfeb10f6170"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "是否通过",
                "id" : "9adbeda7-5857-4ab6-8331-56b22e53c1ce",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomPassOrNotPass",
                "originalId" : "9adbeda7-5857-4ab6-8331-56b22e53c1ce",
                "label" : "momPassOrNotPass",
                "code" : "MomPassOrNotPass",
                "bindingField" : "momPassOrNotPass",
                "bindingPath" : "momPassOrNotPass"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "所属车间ID",
                "id" : "65f6c253-2d8b-4103-b594-316afa67a476",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "MomWorkShopId",
                "originalId" : "65f6c253-2d8b-4103-b594-316afa67a476",
                "label" : "momWorkShopId",
                "code" : "MomWorkShopId",
                "bindingField" : "momWorkShopId",
                "bindingPath" : "momWorkShopId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "处理类型",
                "id" : "6212336e-9584-4a36-b499-6c5de0786099",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomProcessType",
                "originalId" : "6212336e-9584-4a36-b499-6c5de0786099",
                "label" : "momProcessType",
                "code" : "MomProcessType",
                "bindingField" : "momProcessType",
                "bindingPath" : "momProcessType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "处理状态",
                "id" : "a0429698-1031-40ea-9bf4-99acd0545103",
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
                    "name" : "待处理",
                    "value" : "0"
                  }, {
                    "name" : "已处理",
                    "value" : "1"
                  } ]
                },
                "path" : "MomProcessState",
                "originalId" : "a0429698-1031-40ea-9bf4-99acd0545103",
                "label" : "momProcessState",
                "code" : "MomProcessState",
                "bindingField" : "momProcessState",
                "bindingPath" : "momProcessState"
              }, {
                "$type" : "ComplexField",
                "name" : "处理人",
                "id" : "d443dae6-389b-48b6-b75e-525cd557d0bc",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "处理人",
                    "id" : "07b8617c-3507-4443-ba4f-59230b6ecad2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser",
                    "code" : "MomProcessUser",
                    "bindingField" : "momProcessUser",
                    "bindingPath" : "momProcessUser.momProcessUser",
                    "label" : "momProcessUser",
                    "originalId" : "07b8617c-3507-4443-ba4f-59230b6ecad2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "ID",
                    "id" : "fc64da23-cfee-476f-b18f-bfd7f85bebfc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser_ID",
                    "code" : "ID",
                    "bindingField" : "momProcessUser_MomProcessUser_ID",
                    "bindingPath" : "momProcessUser.momProcessUser_ID",
                    "label" : "momProcessUser_ID",
                    "originalId" : "fc64da23-cfee-476f-b18f-bfd7f85bebfc"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "编号",
                    "id" : "c9c772f8-f6f1-47ff-b519-2f0a256c0837",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser_Code",
                    "code" : "Code",
                    "bindingField" : "momProcessUser_MomProcessUser_Code",
                    "bindingPath" : "momProcessUser.momProcessUser_Code",
                    "label" : "momProcessUser_Code",
                    "originalId" : "c9c772f8-f6f1-47ff-b519-2f0a256c0837"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "名称",
                    "id" : "bc450b0a-e0db-4d81-93ad-0d0bca456089",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser_Name",
                    "code" : "Name",
                    "bindingField" : "momProcessUser_MomProcessUser_Name",
                    "bindingPath" : "momProcessUser.momProcessUser_Name",
                    "label" : "momProcessUser_Name",
                    "originalId" : "bc450b0a-e0db-4d81-93ad-0d0bca456089"
                  } ],
                  "entities" : [ ],
                  "primary" : "momProcessUser",
                  "displayName" : "用户",
                  "name" : "GspUser07b8"
                },
                "path" : "MomProcessUser",
                "code" : "MomProcessUser",
                "bindingField" : "momProcessUser",
                "bindingPath" : "momProcessUser",
                "label" : "momProcessUser",
                "originalId" : "d443dae6-389b-48b6-b75e-525cd557d0bc"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "f0bf3b7b-37cf-4028-b7ae-6b2fae5e0972",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateF0bF",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "状态",
                    "id" : "f0bf3b7b-0101-468f-ae3f-40c76c0f06b0",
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
                    "code" : "BillState",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "label" : "billState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "code" : "BillStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "label" : "billStatus",
                "originalId" : "f0bf3b7b-37cf-4028-b7ae-6b2fae5e0972"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "9295df32-cc31-46b2-b741-4e748f9646b9",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance9295",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "流程实例",
                    "id" : "9295df32-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "code" : "ProcessInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "label" : "processInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "code" : "ProcessInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "label" : "processInstance",
                "originalId" : "9295df32-cc31-46b2-b741-4e748f9646b9"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "id" : "fcde2c66-a979-43ae-9e9f-89b596cbbcbc",
                "path" : "MomKCMXId",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "label" : "momKCMXId",
                "originalId" : "fcde2c66-a979-43ae-9e9f-89b596cbbcbc",
                "code" : "MomKCMXId",
                "bindingField" : "momKCMXId",
                "bindingPath" : "momKCMXId",
                "name" : "库存明细Id"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "id" : "083062d8-a94b-43d0-b404-e0196bca293b",
                "path" : "BeforeReplacementBS",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "label" : "beforeReplacementBS",
                "originalId" : "083062d8-a94b-43d0-b404-e0196bca293b",
                "code" : "BeforeReplacementBS",
                "bindingField" : "beforeReplacementBS",
                "bindingPath" : "beforeReplacementBS",
                "name" : "更换前唯一标识"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "id" : "556b85c6-93a5-461d-8615-045f8d265ba0",
                "path" : "AfterReplacementBS",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "label" : "afterReplacementBS",
                "originalId" : "556b85c6-93a5-461d-8615-045f8d265ba0",
                "code" : "AfterReplacementBS",
                "bindingField" : "afterReplacementBS",
                "bindingPath" : "afterReplacementBS",
                "name" : "更换后唯一标识"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "换入换出状态",
                "id" : "eef682b1-3db8-43e8-aa5c-a36eee0ae58e",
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
                    "name" : " ",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "换入",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "换出",
                    "value" : "2"
                  } ]
                },
                "path" : "InOrOutStatus",
                "bindingField" : "inOrOutStatus",
                "bindingPath" : "inOrOutStatus",
                "code" : "InOrOutStatus",
                "originalId" : "eef682b1-3db8-43e8-aa5c-a36eee0ae58e",
                "label" : "inOrOutStatus"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "是否报废",
                "id" : "22355855-9510-4bca-be64-22d9db429fcc",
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
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "path" : "MomIsScrapped",
                "bindingField" : "momIsScrapped",
                "bindingPath" : "momIsScrapped",
                "code" : "MomIsScrapped",
                "originalId" : "22355855-9510-4bca-be64-22d9db429fcc",
                "label" : "momIsScrapped"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "是否归还",
                "id" : "d85926fe-6ad0-4a26-8040-18ad2a790a29",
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
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "path" : "MomIsReturn",
                "bindingField" : "momIsReturn",
                "bindingPath" : "momIsReturn",
                "code" : "MomIsReturn",
                "originalId" : "d85926fe-6ad0-4a26-8040-18ad2a790a29",
                "label" : "momIsReturn"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "是否维修",
                "id" : "4be93a4a-ef95-48ef-96a4-aa454a08b033",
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
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "path" : "MomIsRepaired",
                "bindingField" : "momIsRepaired",
                "bindingPath" : "momIsRepaired",
                "code" : "MomIsRepaired",
                "originalId" : "4be93a4a-ef95-48ef-96a4-aa454a08b033",
                "label" : "momIsRepaired"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLSYMGJGZJYHHB",
              "displayName" : "工具工装借用还回记录表"
            }
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GJGZJYHHJLList_frm",
          "sourceType" : "vo",
          "code" : "GJGZJYHHJLList_frm",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "工具工装借用还回记录列表_frm",
          "id" : "c45da7ac-a778-4801-af89-b55641df5d49"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GJGZJYHHJLList_state_machine",
          "name" : "工具工装借用还回记录列表_frm",
          "uri" : "fa822714-f93a-41ad-96ec-81be53bbf9ee",
          "code" : "GJGZJYHHJLList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工具工装借用还回记录表",
          "fields" : [ ],
          "stateMachine" : "GJGZJYHHJLList_state_machine",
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
            "id" : "58729849-6a9f-4213-9ea1-496fb4dac36c",
            "code" : "rootviewmodelsubmitWithBizDefKey1",
            "name" : "提交审批1",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "61d20f79-8849-4df2-92bc-7352a5590aff",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c9457440-f54f-4fc4-9c74-210c64c9a86f",
            "code" : "rootViewProcess1",
            "name" : "查看流程图（根据流程实例id）1",
            "params" : [ {
              "name" : "procInstId",
              "shownName" : "流程实例id",
              "value" : "{DATA~/#{data-grid-component}/processInstance/processInstance}",
              "defaultValue" : null
            } ],
            "handlerName" : "viewProcess",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "工具工装借用还回记录表",
          "fields" : [ {
            "type" : "Form",
            "id" : "3fd006b7-258e-466a-bee4-47c4543c72ba",
            "fieldName" : "momReplaceReturnState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "3093fbc2-22c9-41bf-8ad4-b446761a1146",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b4d17582-d776-4cb3-8ca1-55e2efd1b98b",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44",
            "fieldName" : "momToolinaId_MomToolinaId_MomModelNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "52717d5b-462c-44a7-a8d5-c4a76965bb24",
            "fieldName" : "momToolinaId_MomToolinaId_MomSpecification",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba",
            "fieldName" : "momToolinaId_MomToolinaId_MomType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b6987169-253d-441f-8021-787d249a2d5d",
            "fieldName" : "momToolinaId_MomToolinaId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9",
            "fieldName" : "momReplacementTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d8d45e25-6115-42fd-afbb-8e4cda379729",
            "fieldName" : "momReplacement",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a90e9630-6444-4614-840b-9b64f11bdd1d",
            "fieldName" : "momReplaceReason",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dae02197-8601-4fc9-af29-26438b683a0e",
            "fieldName" : "momReturnTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4130c9b2-08ad-4b91-ab69-9797a2e4aac6",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c338f269-b643-4fa2-8df7-f286fa875e91",
            "fieldName" : "momRealReturnTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a961503e-0cec-42e0-ab32-dacd605691a8",
            "fieldName" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6c922d18-e744-4c9b-9dbb-2afaff55f76f",
            "fieldName" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "82c41195-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "经手人"
            }
          }, {
            "type" : "Form",
            "id" : "9adbeda7-5857-4ab6-8331-56b22e53c1ce",
            "fieldName" : "momPassOrNotPass",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "65f6c253-2d8b-4103-b594-316afa67a476",
            "fieldName" : "momWorkShopId",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6212336e-9584-4a36-b499-6c5de0786099",
            "fieldName" : "momProcessType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a0429698-1031-40ea-9bf4-99acd0545103",
            "fieldName" : "momProcessState",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "f0bf3b7b-0101-468f-ae3f-40c76c0f06b0",
            "fieldName" : "billStatus_BillState",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9295df32-ad8f-4da3-a430-c8a7f2162135",
            "fieldName" : "processInstance_ProcessInstance",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "083062d8-a94b-43d0-b404-e0196bca293b",
            "fieldName" : "beforeReplacementBS",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "556b85c6-93a5-461d-8615-045f8d265ba0",
            "fieldName" : "afterReplacementBS",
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
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "44487e20-a024-42ff-80b4-5c71071e617d",
            "code" : "datagridViewProcess1",
            "name" : "查看流程图（根据流程实例id）1",
            "params" : [ {
              "name" : "procInstId",
              "shownName" : "流程实例id",
              "value" : "{DATA~/#{data-grid-component}/processInstance/processInstance}",
              "defaultValue" : null
            } ],
            "handlerName" : "viewProcess",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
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
                  "id" : "4a8ec305-1e5c-4ceb-9a46-0421cf820048",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "4a8ec305-1e5c-4ceb-9a46-0421cf820048",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "248b592e-ec6b-49d2-abd6-8cee3fb8cf80",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "248b592e-ec6b-49d2-abd6-8cee3fb8cf80",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "82c41195-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "82c41195-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "82c41195-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "82c41195-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "82c41195-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "82c41195-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "82c41195-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "82c41195-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "ea918fb3-18ca-4523-8543-22f84a43dd85",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态（0：有效 1：无效）",
                  "control" : {
                    "id" : "ea918fb3-18ca-4523-8543-22f84a43dd85",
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
                  "id" : "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
                  "labelCode" : "ParentID",
                  "code" : "ParentID",
                  "name" : "出入库明细表ID",
                  "control" : {
                    "id" : "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3fd006b7-258e-466a-bee4-47c4543c72ba",
                  "labelCode" : "MomReplaceReturnState",
                  "code" : "MomReplaceReturnState",
                  "name" : "更换还回状态",
                  "control" : {
                    "id" : "3fd006b7-258e-466a-bee4-47c4543c72ba",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "更换",
                      "value" : "0"
                    }, {
                      "disabled" : false,
                      "name" : "归还",
                      "value" : "1"
                    }, {
                      "disabled" : false,
                      "name" : "报废",
                      "value" : "2"
                    }, {
                      "disabled" : false,
                      "name" : "续借",
                      "value" : "3"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "09f82e37-6f3f-464c-89b1-d2f211877d9c",
                  "labelCode" : "MomGJKCIdGH",
                  "code" : "MomGJKCIdGH",
                  "name" : "更换的库存ID",
                  "control" : {
                    "id" : "09f82e37-6f3f-464c-89b1-d2f211877d9c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "59d50d7e-03f1-4b3c-b206-e3c3a54a8704",
                  "labelCode" : "MomToolinaId.MomToolinaId",
                  "code" : "MomToolinaId",
                  "name" : "更换的工具ID",
                  "control" : {
                    "id" : "59d50d7e-03f1-4b3c-b206-e3c3a54a8704",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "45c5bd46-76ba-4464-962b-8a1b0a1d3f9b",
                  "labelCode" : "MomToolinaId.MomToolinaId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "45c5bd46-76ba-4464-962b-8a1b0a1d3f9b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3093fbc2-22c9-41bf-8ad4-b446761a1146",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码/图号",
                  "control" : {
                    "id" : "3093fbc2-22c9-41bf-8ad4-b446761a1146",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b4d17582-d776-4cb3-8ca1-55e2efd1b98b",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "b4d17582-d776-4cb3-8ca1-55e2efd1b98b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialType",
                  "code" : "MomMaterialType",
                  "name" : "物料类型",
                  "control" : {
                    "id" : "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomModelNumber",
                  "code" : "MomModelNumber",
                  "name" : "型号",
                  "control" : {
                    "id" : "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "52717d5b-462c-44a7-a8d5-c4a76965bb24",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomSpecification",
                  "code" : "MomSpecification",
                  "name" : "规格",
                  "control" : {
                    "id" : "52717d5b-462c-44a7-a8d5-c4a76965bb24",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomType",
                  "code" : "MomType",
                  "name" : "分类",
                  "control" : {
                    "id" : "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b6987169-253d-441f-8021-787d249a2d5d",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomUnit",
                  "code" : "MomUnit",
                  "name" : "单位",
                  "control" : {
                    "id" : "b6987169-253d-441f-8021-787d249a2d5d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9",
                  "labelCode" : "MomReplacementTime",
                  "code" : "MomReplacementTime",
                  "name" : "更换时间",
                  "control" : {
                    "id" : "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomReplacementTime",
                    "endFieldCode" : "MomReplacementTime"
                  }
                }, {
                  "id" : "d8d45e25-6115-42fd-afbb-8e4cda379729",
                  "labelCode" : "MomReplacement",
                  "code" : "MomReplacement",
                  "name" : "更换人（库管）",
                  "control" : {
                    "id" : "d8d45e25-6115-42fd-afbb-8e4cda379729",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a90e9630-6444-4614-840b-9b64f11bdd1d",
                  "labelCode" : "MomReplaceReason",
                  "code" : "MomReplaceReason",
                  "name" : "更换原因",
                  "control" : {
                    "id" : "a90e9630-6444-4614-840b-9b64f11bdd1d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "dae02197-8601-4fc9-af29-26438b683a0e",
                  "labelCode" : "MomReturnTime",
                  "code" : "MomReturnTime",
                  "name" : "预计还回时间",
                  "control" : {
                    "id" : "dae02197-8601-4fc9-af29-26438b683a0e",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomReturnTime",
                    "endFieldCode" : "MomReturnTime"
                  }
                }, {
                  "id" : "4130c9b2-08ad-4b91-ab69-9797a2e4aac6",
                  "labelCode" : "MomNumber",
                  "code" : "MomNumber",
                  "name" : "更换/还回数量",
                  "control" : {
                    "id" : "4130c9b2-08ad-4b91-ab69-9797a2e4aac6",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "c338f269-b643-4fa2-8df7-f286fa875e91",
                  "labelCode" : "MomRealReturnTime",
                  "code" : "MomRealReturnTime",
                  "name" : "实际还回时间",
                  "control" : {
                    "id" : "c338f269-b643-4fa2-8df7-f286fa875e91",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomRealReturnTime",
                    "endFieldCode" : "MomRealReturnTime"
                  }
                }, {
                  "id" : "5668c239-b38b-410f-9aea-618346cc234e",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId",
                  "code" : "MomReservoirAreaId",
                  "name" : "库区ID",
                  "control" : {
                    "id" : "5668c239-b38b-410f-9aea-618346cc234e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "091945c9-4198-48cc-91c4-441ebe102528",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "091945c9-4198-48cc-91c4-441ebe102528",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e97eb2fd-3509-4cde-aa77-d15d31ac98be",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "e97eb2fd-3509-4cde-aa77-d15d31ac98be",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a961503e-0cec-42e0-ab32-dacd605691a8",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "a961503e-0cec-42e0-ab32-dacd605691a8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "555970de-d781-4608-9e8c-d4abb736a1bc",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                  "code" : "MomReservoirAreaType",
                  "name" : "库区类型",
                  "control" : {
                    "id" : "555970de-d781-4608-9e8c-d4abb736a1bc",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "普通存储",
                      "value" : "0"
                    }, {
                      "name" : "烘焙存储",
                      "value" : "1"
                    }, {
                      "name" : "在制品存储",
                      "value" : "2"
                    }, {
                      "name" : "超期检修存储",
                      "value" : "3"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "d0624424-ecac-4fa5-99fd-4bdd300d0a0d",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId",
                  "code" : "MomGoodSalLocationId",
                  "name" : "货位ID",
                  "control" : {
                    "id" : "d0624424-ecac-4fa5-99fd-4bdd300d0a0d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "69be35cb-159e-471b-a4e4-d422086d9b3c",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "69be35cb-159e-471b-a4e4-d422086d9b3c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6c922d18-e744-4c9b-9dbb-2afaff55f76f",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "6c922d18-e744-4c9b-9dbb-2afaff55f76f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d8486be5-57fb-4c17-ab3a-759682f0cf1f",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "d8486be5-57fb-4c17-ab3a-759682f0cf1f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage",
                  "code" : "MomReservoirAreaMessage",
                  "name" : "库区信息",
                  "control" : {
                    "id" : "0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
                  "labelCode" : "ParentID",
                  "code" : "ParentID",
                  "name" : "出入库明细表ID",
                  "control" : {
                    "id" : "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "GJGZJYHHJLList",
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
                "filterText" : "筛选",
                "openAdvancedMode" : false,
                "queryAfterValueChange" : false,
                "hideOrgselector" : false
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工具工装借用还回记录列表'}}</h4>"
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
                    "click" : "Add1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : true,
                    "click" : "View1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "Remove1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-o32j",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "提交审批",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelsubmitWithBizDefKey1",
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
              "dataSource" : "dgmomglsymgjgzjyhhbs",
              "fields" : [ {
                "id" : "momReplaceReturnState_3fd006b7_n9xw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换还回状态",
                "captionTemplate" : null,
                "dataField" : "momReplaceReturnState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplaceReturnState",
                  "field" : "3fd006b7-258e-466a-bee4-47c4543c72ba",
                  "fullPath" : "MomReplaceReturnState"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "更换",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "归还",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "报废",
                  "value" : "2"
                }, {
                  "disabled" : false,
                  "name" : "续借",
                  "value" : "3"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomMaterialCode_3093fbc2_jc6w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码/图号",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialCode",
                  "field" : "3093fbc2-22c9-41bf-8ad4-b446761a1146",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialCode"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomMaterialName_b4d17582_kiw9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialName",
                  "field" : "b4d17582-d776-4cb3-8ca1-55e2efd1b98b",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialName"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomMaterialType_7c9f0d78_f1gz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料类型",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialType",
                  "field" : "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialType"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomModelNumber_71b9337a_5a6d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "型号",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomModelNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomModelNumber",
                  "field" : "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomModelNumber"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomSpecification_52717d5b_04ll",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomSpecification",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomSpecification",
                  "field" : "52717d5b-462c-44a7-a8d5-c4a76965bb24",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomSpecification"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomType_eba8e0ef_0m8e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "分类",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomType",
                  "field" : "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomType"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomUnit_b6987169_3b9t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomUnit",
                  "field" : "b6987169-253d-441f-8021-787d249a2d5d",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomUnit"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReplacementTime_48aa2594_08d5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换时间",
                "captionTemplate" : null,
                "dataField" : "momReplacementTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplacementTime",
                  "field" : "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9",
                  "fullPath" : "MomReplacementTime"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReplacement_d8d45e25_mvjr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换人（库管）",
                "captionTemplate" : null,
                "dataField" : "momReplacement",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplacement",
                  "field" : "d8d45e25-6115-42fd-afbb-8e4cda379729",
                  "fullPath" : "MomReplacement"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReplaceReason_a90e9630_9axp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换原因",
                "captionTemplate" : null,
                "dataField" : "momReplaceReason",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplaceReason",
                  "field" : "a90e9630-6444-4614-840b-9b64f11bdd1d",
                  "fullPath" : "MomReplaceReason"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReturnTime_dae02197_bqkx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "预计还回时间",
                "captionTemplate" : null,
                "dataField" : "momReturnTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReturnTime",
                  "field" : "dae02197-8601-4fc9-af29-26438b683a0e",
                  "fullPath" : "MomReturnTime"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNumber_4130c9b2_q5ec",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换/还回数量",
                "captionTemplate" : null,
                "dataField" : "momNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "4130c9b2-08ad-4b91-ab69-9797a2e4aac6",
                  "fullPath" : "MomNumber"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momRealReturnTime_c338f269_8lb5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际还回时间",
                "captionTemplate" : null,
                "dataField" : "momRealReturnTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRealReturnTime",
                  "field" : "c338f269-b643-4fa2-8df7-f286fa875e91",
                  "fullPath" : "MomRealReturnTime"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_a961503e_zci7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "a961503e-0cec-42e0-ab32-dacd605691a8",
                  "fullPath" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_6c922d18_gasb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation",
                  "field" : "6c922d18-e744-4c9b-9dbb-2afaff55f76f",
                  "fullPath" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_LastChangedBy_82c41195_v7m4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "经手人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "82c41195-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.lastChangedBy",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momPassOrNotPass_9adbeda7_z7m7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否通过",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPassOrNotPass",
                  "field" : "9adbeda7-5857-4ab6-8331-56b22e53c1ce",
                  "fullPath" : "MomPassOrNotPass"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPassOrNotPass",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWorkShopId_65f6c253_u422",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属车间ID",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkShopId",
                  "field" : "65f6c253-2d8b-4103-b594-316afa67a476",
                  "fullPath" : "MomWorkShopId"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWorkShopId",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProcessType_6212336e_zgb7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理类型",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessType",
                  "field" : "6212336e-9584-4a36-b499-6c5de0786099",
                  "fullPath" : "MomProcessType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProcessType",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProcessState_a0429698_dg5v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessState",
                  "field" : "a0429698-1031-40ea-9bf4-99acd0545103",
                  "fullPath" : "MomProcessState"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProcessState",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "待处理",
                  "value" : "0"
                }, {
                  "name" : "已处理",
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "billStatus_BillState_f0bf3b7b_zk7y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "billStatus_BillState",
                  "field" : "f0bf3b7b-0101-468f-ae3f-40c76c0f06b0",
                  "fullPath" : "BillStatus.BillState"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "billStatus.billState",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "processInstance_ProcessInstance_9295df32_jqr9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "流程实例",
                "binding" : {
                  "type" : "Form",
                  "path" : "processInstance_ProcessInstance",
                  "field" : "9295df32-ad8f-4da3-a430-c8a7f2162135",
                  "fullPath" : "ProcessInstance.ProcessInstance"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "processInstance.processInstance",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "beforeReplacementBS_083062d8_x0kt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换前唯一标识",
                "binding" : {
                  "type" : "Form",
                  "path" : "beforeReplacementBS",
                  "field" : "083062d8-a94b-43d0-b404-e0196bca293b",
                  "fullPath" : "BeforeReplacementBS"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "beforeReplacementBS",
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
                "id" : "afterReplacementBS_556b85c6_76j8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换后唯一标识",
                "binding" : {
                  "type" : "Form",
                  "path" : "afterReplacementBS",
                  "field" : "556b85c6-93a5-461d-8615-045f8d265ba0",
                  "fullPath" : "AfterReplacementBS"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "afterReplacementBS",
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
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "customCommandColumnTempl" : "<div class=\"f-btn-group\">\r\n\t<div class=\"btn-group-sm btn-group f-btn-group-links\">\r\n\t\t<button (click)=\"this.viewModel.datagridViewProcess1()\" class=\"btn-link btn ng-star-inserted\">审批流程记录查看</button>\r\n\t</div>\r\n</div>",
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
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
          "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
          "path" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
          "name" : "ApproveController.webcmd",
          "refedHandlers" : [ {
            "host" : "58729849-6a9f-4213-9ea1-496fb4dac36c",
            "handler" : "submitWithBizDefKey"
          }, {
            "host" : "c9457440-f54f-4fc4-9c74-210c64c9a86f",
            "handler" : "viewProcess"
          }, {
            "host" : "44487e20-a024-42ff-80b4-5c71071e617d",
            "handler" : "viewProcess"
          } ],
          "code" : "ApproveController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebApprove"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-gjgz-front",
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
        "metadataId" : "73bca4fb-768d-4451-9142-586b9fedc84b",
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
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
                "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
                "label" : "Edit1",
                "name" : "在新页签中编辑数据",
                "handlerName" : "Edit",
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
                "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
                "label" : "View1",
                "name" : "在新页签中查看数据",
                "handlerName" : "View",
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
                "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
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
            "id" : "toolBarItem-o32j",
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
                "id" : "58729849-6a9f-4213-9ea1-496fb4dac36c",
                "label" : "rootviewmodelsubmitWithBizDefKey1",
                "name" : "提交审批1",
                "handlerName" : "submitWithBizDefKey",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "61d20f79-8849-4df2-92bc-7352a5590aff",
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
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
                  "value" : "#{root-component}",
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
                  "value" : "#{root-component}",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}