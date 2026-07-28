{
  "Header" : {
    "Code" : "GJGZDCLDJ",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
    "CertId" : null,
    "Name" : "工具工装待处理单据列表",
    "FileName" : "GJGZDCLDJ.frm",
    "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "3dd966c7-baf9-4403-b27e-88b720b8cc0d",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "80c3cbc7-d043-42e6-8658-ef0a600547ca",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
      "Code" : "GJGZDCLDJ.frm",
      "Name" : "GJGZDCLDJ.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "3dd966c7-baf9-4403-b27e-88b720b8cc0d",
    "Contents" : {
      "module" : {
        "id" : "GJGZDCLDJ",
        "code" : "GJGZDCLDJ",
        "name" : "工具工装待处理单据列表",
        "caption" : "工具工装待处理单据列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-02-20T07:18:20.813Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "fd3d5114-7542-4db4-8f59-0d68b955bb49",
          "eapiCode" : "GJGZDCLDJ_frm",
          "eapiName" : "工具工装待处理单据列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "voPath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "name" : "工具工装待处理单据列表_frm",
          "id" : "13246520-c82b-4a84-b964-0ac6536147b8",
          "entities" : [ {
            "name" : "工具工装借用还回记录表",
            "id" : "13907d71-79eb-48d6-9682-b7e8799f60c9",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "name" : "主键",
                "id" : "83695755-857f-4699-b6c2-fcbbeb954b9b",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "83695755-857f-4699-b6c2-fcbbeb954b9b",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "版本",
                "id" : "3b8275cf-8101-45f5-b64e-8014425c9b11",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "3b8275cf-8101-45f5-b64e-8014425c9b11",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "更新信息",
                "id" : "452d7a6f-6b3a-4559-953a-8b479c54f2b3",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo452d",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "452d7a6f-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "452d7a6f-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "452d7a6f-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "452d7a6f-6b3a-4559-953a-8b479c54f2b3",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "282242a9-5095-4e32-b674-7d304461c101",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "282242a9-5095-4e32-b674-7d304461c101",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "出入库明细表ID",
                "id" : "d7b56249-0406-440d-a1d6-6fadefc166d2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ParentID",
                "label" : "parentID",
                "originalId" : "d7b56249-0406-440d-a1d6-6fadefc166d2",
                "code" : "ParentID",
                "bindingField" : "parentID",
                "bindingPath" : "parentID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "name" : "更换还回状态",
                "id" : "68fe6892-8e57-42ae-ad97-db67b029cc18",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "更换",
                    "value" : "0"
                  }, {
                    "name" : "归还",
                    "value" : "1"
                  }, {
                    "name" : "报废",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomReplaceReturnState",
                "label" : "momReplaceReturnState",
                "originalId" : "68fe6892-8e57-42ae-ad97-db67b029cc18",
                "code" : "MomReplaceReturnState",
                "bindingField" : "momReplaceReturnState",
                "bindingPath" : "momReplaceReturnState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "更换的库存ID",
                "id" : "d443b265-90e6-443d-9476-6a9c497b3a5b",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomGJKCIdGH",
                "label" : "momGJKCIdGH",
                "originalId" : "d443b265-90e6-443d-9476-6a9c497b3a5b",
                "code" : "MomGJKCIdGH",
                "bindingField" : "momGJKCIdGH",
                "bindingPath" : "momGJKCIdGH"
              }, {
                "$type" : "ComplexField",
                "name" : "更换的工具ID",
                "id" : "a9ade93b-e58c-4c82-93d3-58cc92fe7895",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "更换的工具ID",
                    "id" : "59d50d7e-03f1-4b3c-b206-e3c3a54a8704",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId",
                    "label" : "momToolinaId",
                    "originalId" : "59d50d7e-03f1-4b3c-b206-e3c3a54a8704",
                    "code" : "MomToolinaId",
                    "bindingField" : "momToolinaId",
                    "bindingPath" : "momToolinaId.momToolinaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "5e1142ae-52df-42f7-b79a-3b20dc0c5269",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_ID",
                    "label" : "momToolinaId_ID",
                    "originalId" : "5e1142ae-52df-42f7-b79a-3b20dc0c5269",
                    "code" : "ID",
                    "bindingField" : "momToolinaId_MomToolinaId_ID",
                    "bindingPath" : "momToolinaId.momToolinaId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料编码/图号",
                    "id" : "818670c2-4659-4efd-ba73-7579e2868dd9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                    "label" : "momToolinaId_MomMaterialCode",
                    "originalId" : "818670c2-4659-4efd-ba73-7579e2868dd9",
                    "code" : "MomMaterialCode",
                    "bindingField" : "momToolinaId_MomToolinaId_MomMaterialCode",
                    "bindingPath" : "momToolinaId.momToolinaId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomMaterialName",
                    "label" : "momToolinaId_MomMaterialName",
                    "originalId" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
                    "code" : "MomMaterialName",
                    "bindingField" : "momToolinaId_MomToolinaId_MomMaterialName",
                    "bindingPath" : "momToolinaId.momToolinaId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料类型",
                    "id" : "4109cd00-528c-424d-b2bc-f1155306e19d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomMaterialType",
                    "label" : "momToolinaId_MomMaterialType",
                    "originalId" : "4109cd00-528c-424d-b2bc-f1155306e19d",
                    "code" : "MomMaterialType",
                    "bindingField" : "momToolinaId_MomToolinaId_MomMaterialType",
                    "bindingPath" : "momToolinaId.momToolinaId_MomMaterialType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "型号",
                    "id" : "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomModelNumber",
                    "label" : "momToolinaId_MomModelNumber",
                    "originalId" : "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
                    "code" : "MomModelNumber",
                    "bindingField" : "momToolinaId_MomToolinaId_MomModelNumber",
                    "bindingPath" : "momToolinaId.momToolinaId_MomModelNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomSpecification",
                    "label" : "momToolinaId_MomSpecification",
                    "originalId" : "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
                    "code" : "MomSpecification",
                    "bindingField" : "momToolinaId_MomToolinaId_MomSpecification",
                    "bindingPath" : "momToolinaId.momToolinaId_MomSpecification"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "分类",
                    "id" : "1c4c6ead-46cc-4a30-9469-4988220dbf16",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomType",
                    "label" : "momToolinaId_MomType",
                    "originalId" : "1c4c6ead-46cc-4a30-9469-4988220dbf16",
                    "code" : "MomType",
                    "bindingField" : "momToolinaId_MomToolinaId_MomType",
                    "bindingPath" : "momToolinaId.momToolinaId_MomType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "单位",
                    "id" : "14529932-4176-4e9d-8207-d9aa195a5388",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomToolinaId.MomToolinaId_MomUnit",
                    "label" : "momToolinaId_MomUnit",
                    "originalId" : "14529932-4176-4e9d-8207-d9aa195a5388",
                    "code" : "MomUnit",
                    "bindingField" : "momToolinaId_MomToolinaId_MomUnit",
                    "bindingPath" : "momToolinaId.momToolinaId_MomUnit"
                  } ],
                  "entities" : [ ],
                  "primary" : "momToolinaId",
                  "displayName" : "工具工装基础信息表",
                  "name" : "DGMOMGLSYMGJGZJCXXB59d5"
                },
                "path" : "MomToolinaId",
                "label" : "momToolinaId",
                "originalId" : "a9ade93b-e58c-4c82-93d3-58cc92fe7895",
                "code" : "MomToolinaId",
                "bindingField" : "momToolinaId",
                "bindingPath" : "momToolinaId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "更换时间",
                "id" : "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomReplacementTime",
                "label" : "momReplacementTime",
                "originalId" : "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
                "code" : "MomReplacementTime",
                "bindingField" : "momReplacementTime",
                "bindingPath" : "momReplacementTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "更换人（库管）",
                "id" : "94e47059-ed51-4bca-a5b6-019d6584fd05",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomReplacement",
                "label" : "momReplacement",
                "originalId" : "94e47059-ed51-4bca-a5b6-019d6584fd05",
                "code" : "MomReplacement",
                "bindingField" : "momReplacement",
                "bindingPath" : "momReplacement"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "更换原因",
                "id" : "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "path" : "MomReplaceReason",
                "label" : "momReplaceReason",
                "originalId" : "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
                "code" : "MomReplaceReason",
                "bindingField" : "momReplaceReason",
                "bindingPath" : "momReplaceReason"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "预计还回时间",
                "id" : "50dd3d72-117d-450d-b73b-0b1de08461f4",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomReturnTime",
                "label" : "momReturnTime",
                "originalId" : "50dd3d72-117d-450d-b73b-0b1de08461f4",
                "code" : "MomReturnTime",
                "bindingField" : "momReturnTime",
                "bindingPath" : "momReturnTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "更换/还回数量",
                "id" : "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomNumber",
                "label" : "momNumber",
                "originalId" : "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
                "code" : "MomNumber",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "实际还回时间",
                "id" : "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomRealReturnTime",
                "label" : "momRealReturnTime",
                "originalId" : "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
                "code" : "MomRealReturnTime",
                "bindingField" : "momRealReturnTime",
                "bindingPath" : "momRealReturnTime"
              }, {
                "$type" : "ComplexField",
                "name" : "库区ID",
                "id" : "2facce03-bfa7-469b-b20c-e3c68aad21b3",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区ID",
                    "id" : "5668c239-b38b-410f-9aea-618346cc234e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "label" : "momReservoirAreaId",
                    "originalId" : "5668c239-b38b-410f-9aea-618346cc234e",
                    "code" : "MomReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "bb87afc9-ecd9-4a9a-93df-15bd2310c0f1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                    "label" : "momReservoirAreaId_ID",
                    "originalId" : "bb87afc9-ecd9-4a9a-93df-15bd2310c0f1",
                    "code" : "ID",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_ID",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区编码",
                    "id" : "bdd0bd12-34ba-487c-ad79-b169fcdd81b1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "bdd0bd12-34ba-487c-ad79-b169fcdd81b1",
                    "code" : "MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区名称",
                    "id" : "42a8e00e-5011-4d61-a86f-c8daed581f96",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "label" : "momReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "42a8e00e-5011-4d61-a86f-c8daed581f96",
                    "code" : "MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区类型",
                    "id" : "6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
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
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      }
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                    "label" : "momReservoirAreaId_MomReservoirAreaType",
                    "originalId" : "6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5",
                    "code" : "MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType"
                  } ],
                  "entities" : [ ],
                  "primary" : "momReservoirAreaId",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX5668"
                },
                "path" : "MomReservoirAreaId",
                "label" : "momReservoirAreaId",
                "originalId" : "2facce03-bfa7-469b-b20c-e3c68aad21b3",
                "code" : "MomReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "bindingPath" : "momReservoirAreaId"
              }, {
                "$type" : "ComplexField",
                "name" : "货位ID",
                "id" : "bdf288b0-b981-4a49-a59c-c6520d5b895b",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "货位ID",
                    "id" : "d0624424-ecac-4fa5-99fd-4bdd300d0a0d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId",
                    "label" : "momGoodSalLocationId",
                    "originalId" : "d0624424-ecac-4fa5-99fd-4bdd300d0a0d",
                    "code" : "MomGoodSalLocationId",
                    "bindingField" : "momGoodSalLocationId",
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "ce75d768-458f-4f91-a4f4-c438eaad0574",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_ID",
                    "label" : "momGoodSalLocationId_ID",
                    "originalId" : "ce75d768-458f-4f91-a4f4-c438eaad0574",
                    "code" : "ID",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_ID",
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "货位",
                    "id" : "c32e143f-55c7-41d4-b577-3990068943fd",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
                    "label" : "momGoodSalLocationId_MomGoodsAllocation",
                    "originalId" : "c32e143f-55c7-41d4-b577-3990068943fd",
                    "code" : "MomGoodsAllocation",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation",
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "044c4868-952a-4d41-943f-607a33b0aec6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
                    "label" : "momGoodSalLocationId_MomWarehouseName",
                    "originalId" : "044c4868-952a-4d41-943f-607a33b0aec6",
                    "code" : "MomWarehouseName",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName",
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区信息",
                    "id" : "ce701753-2bdd-4ac2-8824-6abf69787fce",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage",
                    "label" : "momGoodSalLocationId_MomReservoirAreaMessage",
                    "originalId" : "ce701753-2bdd-4ac2-8824-6abf69787fce",
                    "code" : "MomReservoirAreaMessage",
                    "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomReservoirAreaMessage",
                    "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomReservoirAreaMessage"
                  } ],
                  "entities" : [ ],
                  "primary" : "momGoodSalLocationId",
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXXD062"
                },
                "path" : "MomGoodSalLocationId",
                "label" : "momGoodSalLocationId",
                "originalId" : "bdf288b0-b981-4a49-a59c-c6520d5b895b",
                "code" : "MomGoodSalLocationId",
                "bindingField" : "momGoodSalLocationId",
                "bindingPath" : "momGoodSalLocationId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "是否通过（0：通过 1：不通过）",
                "id" : "9f23b5cb-d26d-4625-9265-613791f2b9d4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomPassOrNotPass",
                "label" : "momPassOrNotPass",
                "originalId" : "9f23b5cb-d26d-4625-9265-613791f2b9d4",
                "code" : "MomPassOrNotPass",
                "bindingField" : "momPassOrNotPass",
                "bindingPath" : "momPassOrNotPass"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "所属车间ID",
                "id" : "1bf7b5aa-6932-4cc7-83c3-57165041c611",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "MomWorkShopId",
                "label" : "momWorkShopId",
                "originalId" : "1bf7b5aa-6932-4cc7-83c3-57165041c611",
                "code" : "MomWorkShopId",
                "bindingField" : "momWorkShopId",
                "bindingPath" : "momWorkShopId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "处理类型（0：报废 1：维修）",
                "id" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomProcessType",
                "label" : "momProcessType",
                "originalId" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                "code" : "MomProcessType",
                "bindingField" : "momProcessType",
                "bindingPath" : "momProcessType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "name" : "处理状态",
                "id" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "待处理",
                    "value" : "0"
                  }, {
                    "name" : "已处理",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomProcessState",
                "label" : "momProcessState",
                "originalId" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                "code" : "MomProcessState",
                "bindingField" : "momProcessState",
                "bindingPath" : "momProcessState"
              }, {
                "$type" : "ComplexField",
                "name" : "处理人",
                "id" : "ab451d28-16a2-44b8-846b-4e5eb5cc1f7d",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "处理人",
                    "id" : "07b8617c-3507-4443-ba4f-59230b6ecad2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser",
                    "label" : "momProcessUser",
                    "originalId" : "07b8617c-3507-4443-ba4f-59230b6ecad2",
                    "code" : "MomProcessUser",
                    "bindingField" : "momProcessUser",
                    "bindingPath" : "momProcessUser.momProcessUser"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "4ee2122b-156e-43ed-9946-5317592680aa",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser_ID",
                    "label" : "momProcessUser_ID",
                    "originalId" : "4ee2122b-156e-43ed-9946-5317592680aa",
                    "code" : "ID",
                    "bindingField" : "momProcessUser_MomProcessUser_ID",
                    "bindingPath" : "momProcessUser.momProcessUser_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "编号",
                    "id" : "b2a4eb57-8e79-4e36-b32f-a9ef3c114e84",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser_Code",
                    "label" : "momProcessUser_Code",
                    "originalId" : "b2a4eb57-8e79-4e36-b32f-a9ef3c114e84",
                    "code" : "Code",
                    "bindingField" : "momProcessUser_MomProcessUser_Code",
                    "bindingPath" : "momProcessUser.momProcessUser_Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "名称",
                    "id" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProcessUser.MomProcessUser_Name",
                    "label" : "momProcessUser_Name",
                    "originalId" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                    "code" : "Name",
                    "bindingField" : "momProcessUser_MomProcessUser_Name",
                    "bindingPath" : "momProcessUser.momProcessUser_Name"
                  } ],
                  "entities" : [ ],
                  "primary" : "momProcessUser",
                  "displayName" : "用户",
                  "name" : "GspUser07b8"
                },
                "path" : "MomProcessUser",
                "label" : "momProcessUser",
                "originalId" : "ab451d28-16a2-44b8-846b-4e5eb5cc1f7d",
                "code" : "MomProcessUser",
                "bindingField" : "momProcessUser",
                "bindingPath" : "momProcessUser"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "displayName" : "工具工装借用还回记录表",
              "name" : "DGMOMGLSYMGJGZJYHHB"
            },
            "label" : "dgmomglsymgjgzjyhhbs",
            "code" : "DGMOMGLSYMGJGZJYHHB"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "GJGZDCLDJ_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GJGZDCLDJ_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GJGZDCLDJ_state_machine",
          "name" : "工具工装待处理单据列表_frm",
          "uri" : "c281008d-427b-4578-adc7-f314a5ab3c5c",
          "code" : "GJGZDCLDJ_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工具工装借用还回记录表",
          "fields" : [ ],
          "stateMachine" : "GJGZDCLDJ_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Load",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : ""
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : ""
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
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
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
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
            "id" : "68fe6892-8e57-42ae-ad97-db67b029cc18",
            "fieldName" : "momReplaceReturnState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "818670c2-4659-4efd-ba73-7579e2868dd9",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4109cd00-528c-424d-b2bc-f1155306e19d",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
            "fieldName" : "momToolinaId_MomToolinaId_MomModelNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
            "fieldName" : "momToolinaId_MomToolinaId_MomSpecification",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1c4c6ead-46cc-4a30-9469-4988220dbf16",
            "fieldName" : "momToolinaId_MomToolinaId_MomType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "14529932-4176-4e9d-8207-d9aa195a5388",
            "fieldName" : "momToolinaId_MomToolinaId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
            "fieldName" : "momReplacementTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "94e47059-ed51-4bca-a5b6-019d6584fd05",
            "fieldName" : "momReplacement",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
            "fieldName" : "momReplaceReason",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "50dd3d72-117d-450d-b73b-0b1de08461f4",
            "fieldName" : "momReturnTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
            "fieldName" : "momRealReturnTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "42a8e00e-5011-4d61-a86f-c8daed581f96",
            "fieldName" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "044c4868-952a-4d41-943f-607a33b0aec6",
            "fieldName" : "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9f23b5cb-d26d-4625-9265-613791f2b9d4",
            "fieldName" : "momPassOrNotPass",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
            "fieldName" : "momProcessType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
            "fieldName" : "momProcessState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
            "fieldName" : "momProcessUser_MomProcessUser_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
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
              "value" : "#{root-component}"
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
          "enableValidation" : false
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
                  "id" : "83695755-857f-4699-b6c2-fcbbeb954b9b",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "83695755-857f-4699-b6c2-fcbbeb954b9b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3b8275cf-8101-45f5-b64e-8014425c9b11",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "3b8275cf-8101-45f5-b64e-8014425c9b11",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "452d7a6f-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "452d7a6f-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "452d7a6f-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "452d7a6f-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "452d7a6f-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "452d7a6f-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "282242a9-5095-4e32-b674-7d304461c101",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态（0：有效 1：无效）",
                  "control" : {
                    "id" : "282242a9-5095-4e32-b674-7d304461c101",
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
                  "id" : "d7b56249-0406-440d-a1d6-6fadefc166d2",
                  "labelCode" : "ParentID",
                  "code" : "ParentID",
                  "name" : "出入库明细表ID",
                  "control" : {
                    "id" : "d7b56249-0406-440d-a1d6-6fadefc166d2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "68fe6892-8e57-42ae-ad97-db67b029cc18",
                  "labelCode" : "MomReplaceReturnState",
                  "code" : "MomReplaceReturnState",
                  "name" : "更换还回状态",
                  "control" : {
                    "id" : "68fe6892-8e57-42ae-ad97-db67b029cc18",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "更换",
                      "value" : "0"
                    }, {
                      "name" : "归还",
                      "value" : "1"
                    }, {
                      "name" : "报废",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "d443b265-90e6-443d-9476-6a9c497b3a5b",
                  "labelCode" : "MomGJKCIdGH",
                  "code" : "MomGJKCIdGH",
                  "name" : "更换的库存ID",
                  "control" : {
                    "id" : "d443b265-90e6-443d-9476-6a9c497b3a5b",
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
                  "id" : "5e1142ae-52df-42f7-b79a-3b20dc0c5269",
                  "labelCode" : "MomToolinaId.MomToolinaId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "5e1142ae-52df-42f7-b79a-3b20dc0c5269",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "818670c2-4659-4efd-ba73-7579e2868dd9",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码/图号",
                  "control" : {
                    "id" : "818670c2-4659-4efd-ba73-7579e2868dd9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4109cd00-528c-424d-b2bc-f1155306e19d",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialType",
                  "code" : "MomMaterialType",
                  "name" : "物料类型",
                  "control" : {
                    "id" : "4109cd00-528c-424d-b2bc-f1155306e19d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomModelNumber",
                  "code" : "MomModelNumber",
                  "name" : "型号",
                  "control" : {
                    "id" : "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomSpecification",
                  "code" : "MomSpecification",
                  "name" : "规格",
                  "control" : {
                    "id" : "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1c4c6ead-46cc-4a30-9469-4988220dbf16",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomType",
                  "code" : "MomType",
                  "name" : "分类",
                  "control" : {
                    "id" : "1c4c6ead-46cc-4a30-9469-4988220dbf16",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "14529932-4176-4e9d-8207-d9aa195a5388",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomUnit",
                  "code" : "MomUnit",
                  "name" : "单位",
                  "control" : {
                    "id" : "14529932-4176-4e9d-8207-d9aa195a5388",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
                  "labelCode" : "MomReplacementTime",
                  "code" : "MomReplacementTime",
                  "name" : "更换时间",
                  "control" : {
                    "id" : "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomReplacementTime",
                    "endFieldCode" : "MomReplacementTime"
                  }
                }, {
                  "id" : "94e47059-ed51-4bca-a5b6-019d6584fd05",
                  "labelCode" : "MomReplacement",
                  "code" : "MomReplacement",
                  "name" : "更换人（库管）",
                  "control" : {
                    "id" : "94e47059-ed51-4bca-a5b6-019d6584fd05",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
                  "labelCode" : "MomReplaceReason",
                  "code" : "MomReplaceReason",
                  "name" : "更换原因",
                  "control" : {
                    "id" : "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "50dd3d72-117d-450d-b73b-0b1de08461f4",
                  "labelCode" : "MomReturnTime",
                  "code" : "MomReturnTime",
                  "name" : "预计还回时间",
                  "control" : {
                    "id" : "50dd3d72-117d-450d-b73b-0b1de08461f4",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomReturnTime",
                    "endFieldCode" : "MomReturnTime"
                  }
                }, {
                  "id" : "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
                  "labelCode" : "MomNumber",
                  "code" : "MomNumber",
                  "name" : "更换/还回数量",
                  "control" : {
                    "id" : "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
                  "labelCode" : "MomRealReturnTime",
                  "code" : "MomRealReturnTime",
                  "name" : "实际还回时间",
                  "control" : {
                    "id" : "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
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
                  "id" : "bb87afc9-ecd9-4a9a-93df-15bd2310c0f1",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "bb87afc9-ecd9-4a9a-93df-15bd2310c0f1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bdd0bd12-34ba-487c-ad79-b169fcdd81b1",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "bdd0bd12-34ba-487c-ad79-b169fcdd81b1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "42a8e00e-5011-4d61-a86f-c8daed581f96",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "42a8e00e-5011-4d61-a86f-c8daed581f96",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                  "code" : "MomReservoirAreaType",
                  "name" : "库区类型",
                  "control" : {
                    "id" : "6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5",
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
                    }, {
                      "name" : "报废存储",
                      "value" : "4"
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
                  "id" : "ce75d768-458f-4f91-a4f4-c438eaad0574",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "ce75d768-458f-4f91-a4f4-c438eaad0574",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c32e143f-55c7-41d4-b577-3990068943fd",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "c32e143f-55c7-41d4-b577-3990068943fd",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "044c4868-952a-4d41-943f-607a33b0aec6",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "044c4868-952a-4d41-943f-607a33b0aec6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ce701753-2bdd-4ac2-8824-6abf69787fce",
                  "labelCode" : "MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage",
                  "code" : "MomReservoirAreaMessage",
                  "name" : "库区信息",
                  "control" : {
                    "id" : "ce701753-2bdd-4ac2-8824-6abf69787fce",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9f23b5cb-d26d-4625-9265-613791f2b9d4",
                  "labelCode" : "MomPassOrNotPass",
                  "code" : "MomPassOrNotPass",
                  "name" : "是否通过（0：通过 1：不通过）",
                  "control" : {
                    "id" : "9f23b5cb-d26d-4625-9265-613791f2b9d4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1bf7b5aa-6932-4cc7-83c3-57165041c611",
                  "labelCode" : "MomWorkShopId",
                  "code" : "MomWorkShopId",
                  "name" : "所属车间ID",
                  "control" : {
                    "id" : "1bf7b5aa-6932-4cc7-83c3-57165041c611",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                  "labelCode" : "MomProcessType",
                  "code" : "MomProcessType",
                  "name" : "处理类型（0：报废 1：维修）",
                  "control" : {
                    "id" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                  "labelCode" : "MomProcessState",
                  "code" : "MomProcessState",
                  "name" : "处理状态",
                  "control" : {
                    "id" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "待处理",
                      "value" : "0"
                    }, {
                      "name" : "已处理",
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
                  "id" : "07b8617c-3507-4443-ba4f-59230b6ecad2",
                  "labelCode" : "MomProcessUser.MomProcessUser",
                  "code" : "MomProcessUser",
                  "name" : "处理人",
                  "control" : {
                    "id" : "07b8617c-3507-4443-ba4f-59230b6ecad2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4ee2122b-156e-43ed-9946-5317592680aa",
                  "labelCode" : "MomProcessUser.MomProcessUser_ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "4ee2122b-156e-43ed-9946-5317592680aa",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b2a4eb57-8e79-4e36-b32f-a9ef3c114e84",
                  "labelCode" : "MomProcessUser.MomProcessUser_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "b2a4eb57-8e79-4e36-b32f-a9ef3c114e84",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                  "labelCode" : "MomProcessUser.MomProcessUser_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                  "labelCode" : "MomProcessUser.MomProcessUser_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                  "labelCode" : "MomProcessState",
                  "code" : "MomProcessState",
                  "name" : "处理状态",
                  "control" : {
                    "id" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "待处理",
                      "value" : "0"
                    }, {
                      "name" : "已处理",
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
                  "id" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                  "labelCode" : "MomProcessType",
                  "code" : "MomProcessType",
                  "name" : "处理类型（0：报废 1：维修）",
                  "control" : {
                    "id" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "818670c2-4659-4efd-ba73-7579e2868dd9",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码/图号",
                  "control" : {
                    "id" : "818670c2-4659-4efd-ba73-7579e2868dd9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4109cd00-528c-424d-b2bc-f1155306e19d",
                  "labelCode" : "MomToolinaId.MomToolinaId_MomMaterialType",
                  "code" : "MomMaterialType",
                  "name" : "物料类型",
                  "control" : {
                    "id" : "4109cd00-528c-424d-b2bc-f1155306e19d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "GJGZDCLDJ",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工具工装待处理单据列表'}}</h4>"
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
                "id" : "momReplaceReturnState_68fe6892_kc7o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换还回状态",
                "captionTemplate" : null,
                "dataField" : "momReplaceReturnState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplaceReturnState",
                  "field" : "68fe6892-8e57-42ae-ad97-db67b029cc18",
                  "fullPath" : "MomReplaceReturnState"
                },
                "enumData" : [ {
                  "name" : "更换",
                  "value" : "0"
                }, {
                  "name" : "归还",
                  "value" : "1"
                }, {
                  "name" : "报废",
                  "value" : "2"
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
                "id" : "momToolinaId_MomToolinaId_MomMaterialCode_818670c2_ovvu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码/图号",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialCode",
                  "field" : "818670c2-4659-4efd-ba73-7579e2868dd9",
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
                "id" : "momToolinaId_MomToolinaId_MomMaterialName_acd08c61_s7nd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialName",
                  "field" : "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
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
                "id" : "momToolinaId_MomToolinaId_MomMaterialType_4109cd00_lnn1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料类型",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialType",
                  "field" : "4109cd00-528c-424d-b2bc-f1155306e19d",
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
                "id" : "momToolinaId_MomToolinaId_MomModelNumber_16f49e07_x4t1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "型号",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomModelNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomModelNumber",
                  "field" : "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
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
                "id" : "momToolinaId_MomToolinaId_MomSpecification_ef05ba3b_ukvx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomSpecification",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomSpecification",
                  "field" : "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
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
                "id" : "momToolinaId_MomToolinaId_MomType_1c4c6ead_sgg3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "分类",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomType",
                  "field" : "1c4c6ead-46cc-4a30-9469-4988220dbf16",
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
                "id" : "momToolinaId_MomToolinaId_MomUnit_14529932_g5gi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momToolinaId.momToolinaId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomUnit",
                  "field" : "14529932-4176-4e9d-8207-d9aa195a5388",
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
                "id" : "momReplacementTime_d0011838_cla7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换时间",
                "captionTemplate" : null,
                "dataField" : "momReplacementTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplacementTime",
                  "field" : "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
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
                "id" : "momReplacement_94e47059_e4d5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换人（库管）",
                "captionTemplate" : null,
                "dataField" : "momReplacement",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplacement",
                  "field" : "94e47059-ed51-4bca-a5b6-019d6584fd05",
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
                "id" : "momReplaceReason_3c6d6a8a_bdsx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换原因",
                "captionTemplate" : null,
                "dataField" : "momReplaceReason",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReplaceReason",
                  "field" : "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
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
                "id" : "momReturnTime_50dd3d72_v6ny",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "预计还回时间",
                "captionTemplate" : null,
                "dataField" : "momReturnTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReturnTime",
                  "field" : "50dd3d72-117d-450d-b73b-0b1de08461f4",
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
                "id" : "momNumber_e4fd2d38_emuu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更换/还回数量",
                "captionTemplate" : null,
                "dataField" : "momNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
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
                "id" : "momRealReturnTime_168b656a_zede",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际还回时间",
                "captionTemplate" : null,
                "dataField" : "momRealReturnTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRealReturnTime",
                  "field" : "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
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
                "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_42a8e00e_ej1a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "42a8e00e-5011-4d61-a86f-c8daed581f96",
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
                "id" : "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName_044c4868_syua",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momGoodSalLocationId.momGoodSalLocationId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName",
                  "field" : "044c4868-952a-4d41-943f-607a33b0aec6",
                  "fullPath" : "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName"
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
                "id" : "momPassOrNotPass_9f23b5cb_lduh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否通过（0：通过 1：不通过）",
                "captionTemplate" : null,
                "dataField" : "momPassOrNotPass",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPassOrNotPass",
                  "field" : "9f23b5cb-d26d-4625-9265-613791f2b9d4",
                  "fullPath" : "MomPassOrNotPass"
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
                "id" : "momProcessType_1934aedb_pfhf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理类型（0：报废 1：维修）",
                "captionTemplate" : null,
                "dataField" : "momProcessType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessType",
                  "field" : "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
                  "fullPath" : "MomProcessType"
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
                "id" : "momProcessState_a24759a8_ycqy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理状态",
                "captionTemplate" : null,
                "dataField" : "momProcessState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessState",
                  "field" : "a24759a8-a76c-489a-b943-99bb4efbcc48",
                  "fullPath" : "MomProcessState"
                },
                "enumData" : [ {
                  "name" : "待处理",
                  "value" : "0"
                }, {
                  "name" : "已处理",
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProcessUser_MomProcessUser_Name_5fdf273d_6ehb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "名称",
                "captionTemplate" : null,
                "dataField" : "momProcessUser.momProcessUser_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessUser_MomProcessUser_Name",
                  "field" : "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
                  "fullPath" : "MomProcessUser.MomProcessUser_Name"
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
        "metadataId" : "3dd966c7-baf9-4403-b27e-88b720b8cc0d",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToEdit",
                  "shownName" : "待编辑数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToView",
                  "shownName" : "待查看数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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