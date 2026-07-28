{
  "Header" : {
    "Code" : "WeldMateSubstitut",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
    "CertId" : null,
    "Name" : "焊材代用列表",
    "FileName" : "WeldMateSubstitut.frm",
    "BizobjectID" : "3b6f7229-0815-361c-89b6-e511620f967e",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "2108c666-0d79-4e0a-be01-9f8f3d9eb45e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "690a922c-185f-46f1-b528-10afdcd368a5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
      "Code" : "WeldMateSubstitut.frm",
      "Name" : "WeldMateSubstitut.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3b6f7229-0815-361c-89b6-e511620f967e"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "WeldMateSubstitut",
        "code" : "WeldMateSubstitut",
        "name" : "焊材代用列表",
        "caption" : "焊材代用列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-08-18T04:52:24.193Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "6c2aab3b-077d-47bd-8e93-63bf5086cab8",
          "eapiCode" : "WeldMateSubstitut_frm",
          "eapiName" : "焊材代用列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
          "name" : "焊材代用列表_frm",
          "id" : "2630accf-8638-4723-99e2-71272ddbbcc5",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "code" : "WeldMateSubstitut_frm",
          "entities" : [ {
            "name" : "焊材代用",
            "id" : "8928bd60-d756-4350-aaf4-4c210caafb0c",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "主键",
                "id" : "0daaf51f-46a9-494d-8f10-12751f120ae4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "originalId" : "0daaf51f-46a9-494d-8f10-12751f120ae4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "版本",
                "id" : "c031248b-7f62-4611-85e0-d58acaf3aaa8",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "originalId" : "c031248b-7f62-4611-85e0-d58acaf3aaa8"
              }, {
                "$type" : "ComplexField",
                "name" : "物料id（基础数据维护）",
                "id" : "d6927fca-7bcc-4e5f-8063-8ef20c6c5937",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "物料id（基础数据维护）",
                    "id" : "cafff762-f4a4-46bd-9542-144dc78b3515",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMateriallD.MomMateriallD",
                    "label" : "momMateriallD",
                    "code" : "MomMateriallD",
                    "bindingField" : "momMateriallD",
                    "bindingPath" : "momMateriallD.momMateriallD",
                    "originalId" : "cafff762-f4a4-46bd-9542-144dc78b3515"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "dd20db45-d9c9-4127-afde-19346882066f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMateriallD.MomMateriallD_ID",
                    "label" : "momMateriallD_ID",
                    "code" : "ID",
                    "bindingField" : "momMateriallD_MomMateriallD_ID",
                    "bindingPath" : "momMateriallD.momMateriallD_ID",
                    "originalId" : "dd20db45-d9c9-4127-afde-19346882066f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "物料编码",
                    "id" : "612a1bcf-e61d-451c-b655-4ba03ec050e9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMateriallD.MomMateriallD_MomMaterialCode",
                    "label" : "momMateriallD_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "bindingField" : "momMateriallD_MomMateriallD_MomMaterialCode",
                    "bindingPath" : "momMateriallD.momMateriallD_MomMaterialCode",
                    "originalId" : "612a1bcf-e61d-451c-b655-4ba03ec050e9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "物料名称",
                    "id" : "d7a5a70a-05a2-41c1-a497-bb741fd772ed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMateriallD.MomMateriallD_MomMaterialName",
                    "label" : "momMateriallD_MomMaterialName",
                    "code" : "MomMaterialName",
                    "bindingField" : "momMateriallD_MomMateriallD_MomMaterialName",
                    "bindingPath" : "momMateriallD.momMateriallD_MomMaterialName",
                    "originalId" : "d7a5a70a-05a2-41c1-a497-bb741fd772ed"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "牌号",
                    "id" : "d07b198e-3a1d-442b-ad90-7eb483362897",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMateriallD.MomMateriallD_MomMark",
                    "label" : "momMateriallD_MomMark",
                    "code" : "MomMark",
                    "bindingField" : "momMateriallD_MomMateriallD_MomMark",
                    "bindingPath" : "momMateriallD.momMateriallD_MomMark",
                    "originalId" : "d07b198e-3a1d-442b-ad90-7eb483362897"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "规格",
                    "id" : "e5fb9828-18a0-48ba-abf2-44a2ab8b1b50",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMateriallD.MomMateriallD_MomSpecifications",
                    "label" : "momMateriallD_MomSpecifications",
                    "code" : "MomSpecifications",
                    "bindingField" : "momMateriallD_MomMateriallD_MomSpecifications",
                    "bindingPath" : "momMateriallD.momMateriallD_MomSpecifications",
                    "originalId" : "e5fb9828-18a0-48ba-abf2-44a2ab8b1b50"
                  } ],
                  "entities" : [ ],
                  "primary" : "momMateriallD",
                  "name" : "DGMOMGLLJJCKGLJCSJWHCaff",
                  "displayName" : "基础数据维护"
                },
                "path" : "MomMateriallD",
                "label" : "momMateriallD",
                "code" : "MomMateriallD",
                "bindingField" : "momMateriallD",
                "bindingPath" : "momMateriallD",
                "originalId" : "d6927fca-7bcc-4e5f-8063-8ef20c6c5937"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "代用类型",
                "id" : "0243ecf6-be7e-4617-b376-c5f160b45e18",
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
                    "name" : "指定代用",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "普通代用",
                    "value" : "1"
                  }, {
                    "disabled" : false,
                    "name" : "组合代用",
                    "value" : "2"
                  } ]
                },
                "path" : "MomSubstituteType",
                "label" : "momSubstituteType",
                "code" : "MomSubstituteType",
                "bindingField" : "momSubstituteType",
                "bindingPath" : "momSubstituteType",
                "originalId" : "0243ecf6-be7e-4617-b376-c5f160b45e18"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "新增时间",
                "id" : "07d8b207-a50c-441a-8d58-27b2ab9002e1",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomTime",
                "label" : "momTime",
                "code" : "MomTime",
                "bindingField" : "momTime",
                "bindingPath" : "momTime",
                "originalId" : "07d8b207-a50c-441a-8d58-27b2ab9002e1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "readonly" : false,
                "name" : "备注",
                "id" : "2d5dc748-61af-46b6-9e4a-2bd2e36fd627",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "code" : "MomNotes",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes",
                "originalId" : "2d5dc748-61af-46b6-9e4a-2bd2e36fd627"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "77cd6e74-e134-4a6a-bb64-352538f0caea",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo77cd",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "创建人",
                    "id" : "77cd6e74-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "创建时间",
                    "id" : "77cd6e74-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "最后修改人",
                    "id" : "77cd6e74-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "最后修改时间",
                    "id" : "77cd6e74-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.CreatedById",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "77cd6e74-a671-4a90-82ba-273972ffa1ab",
                    "label" : "createdById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "code" : "CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "name" : "创建人ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.LastChangedById",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "77cd6e74-bc80-478d-a669-a4728588686c",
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
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "originalId" : "77cd6e74-e134-4a6a-bb64-352538f0caea"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "1e8fdd7d-372f-4924-87bc-26ee47318dfb",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "originalId" : "1e8fdd7d-372f-4924-87bc-26ee47318dfb"
              }, {
                "$type" : "ComplexField",
                "name" : "部件id（生产管理）",
                "id" : "26ac3143-02e2-401b-80a7-639bf64f3aed",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "部件id（生产管理）",
                    "id" : "9ba3fa77-feea-4d80-b4c3-531c53ae1d99",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartPlanld.MomPartPlanld",
                    "label" : "momPartPlanld",
                    "code" : "MomPartPlanld",
                    "bindingField" : "momPartPlanld",
                    "bindingPath" : "momPartPlanld.momPartPlanld",
                    "originalId" : "9ba3fa77-feea-4d80-b4c3-531c53ae1d99"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "53473744-9e3b-4e96-b23a-4ab6b828cb95",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartPlanld.MomPartPlanld_ID",
                    "label" : "momPartPlanld_ID",
                    "code" : "ID",
                    "bindingField" : "momPartPlanld_MomPartPlanld_ID",
                    "bindingPath" : "momPartPlanld.momPartPlanld_ID",
                    "originalId" : "53473744-9e3b-4e96-b23a-4ab6b828cb95"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "工号",
                    "id" : "18f11fd9-2119-4c79-a191-75683880a980",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartPlanld.MomPartPlanld_momJobNumber",
                    "label" : "momPartPlanld_momJobNumber",
                    "code" : "momJobNumber",
                    "bindingField" : "momPartPlanld_MomPartPlanld_momJobNumber",
                    "bindingPath" : "momPartPlanld.momPartPlanld_momJobNumber",
                    "originalId" : "18f11fd9-2119-4c79-a191-75683880a980"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "部件名称",
                    "id" : "8a2fce8f-1ae9-42f6-b52b-283d51ed97f2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartPlanld.MomPartPlanld_momPartsDrawingName",
                    "label" : "momPartPlanld_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "bindingField" : "momPartPlanld_MomPartPlanld_momPartsDrawingName",
                    "bindingPath" : "momPartPlanld.momPartPlanld_momPartsDrawingName",
                    "originalId" : "8a2fce8f-1ae9-42f6-b52b-283d51ed97f2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "部件图号",
                    "id" : "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPartPlanld.MomPartPlanld_momPartsDrawingNumber",
                    "label" : "momPartPlanld_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "bindingField" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber",
                    "bindingPath" : "momPartPlanld.momPartPlanld_momPartsDrawingNumber",
                    "originalId" : "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b"
                  } ],
                  "entities" : [ ],
                  "primary" : "momPartPlanld",
                  "name" : "DGMOMGLCLFSCGL9ba3",
                  "displayName" : "生产管理"
                },
                "path" : "MomPartPlanld",
                "label" : "momPartPlanld",
                "code" : "MomPartPlanld",
                "bindingField" : "momPartPlanld",
                "bindingPath" : "momPartPlanld",
                "originalId" : "26ac3143-02e2-401b-80a7-639bf64f3aed"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "代用编码",
                "id" : "013e4fdd-6554-40e2-9efa-60904aaffad3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomUseCode",
                "label" : "momUseCode",
                "originalId" : "013e4fdd-6554-40e2-9efa-60904aaffad3",
                "code" : "MomUseCode",
                "bindingPath" : "momUseCode",
                "bindingField" : "momUseCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "合并(牌号和规格)",
                "id" : "e08c54c8-4058-4638-9ced-184b034c8c8d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 2000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomConcat",
                "label" : "momConcat",
                "originalId" : "e08c54c8-4058-4638-9ced-184b034c8c8d",
                "code" : "MomConcat",
                "bindingPath" : "momConcat",
                "bindingField" : "momConcat"
              } ],
              "entities" : [ {
                "name" : "焊材代用明细",
                "id" : "c1134bc6-6d8d-493c-bacb-3e0923ee871a",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : true,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "1de66f9d-4618-44fb-a8cd-ace30c97002f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "code" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "originalId" : "1de66f9d-4618-44fb-a8cd-ace30c97002f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : true,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "上级对象主键",
                    "id" : "8d2f16eb-fb0f-486c-b06a-f22319624e22",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "originalId" : "8d2f16eb-fb0f-486c-b06a-f22319624e22"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "代用物料id（基础数据维护）",
                    "id" : "03f8718c-9ed9-4b46-8aae-e02a69cb3f19",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "代用物料id（基础数据维护）",
                        "id" : "a0f4d40c-8582-426e-867a-4f17835073c6",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSubstituteMateriallD.MomSubstituteMateriallD",
                        "label" : "momSubstituteMateriallD",
                        "code" : "MomSubstituteMateriallD",
                        "bindingField" : "momSubstituteMateriallD",
                        "bindingPath" : "momSubstituteMateriallD.momSubstituteMateriallD",
                        "originalId" : "a0f4d40c-8582-426e-867a-4f17835073c6"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "主键",
                        "id" : "6985c97c-8eac-48fe-8676-39433370a0e8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSubstituteMateriallD.MomSubstituteMateriallD_ID",
                        "label" : "momSubstituteMateriallD_ID",
                        "code" : "ID",
                        "bindingField" : "momSubstituteMateriallD_MomSubstituteMateriallD_ID",
                        "bindingPath" : "momSubstituteMateriallD.momSubstituteMateriallD_ID",
                        "originalId" : "6985c97c-8eac-48fe-8676-39433370a0e8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料编码",
                        "id" : "63433809-9084-4847-9315-694c027073c5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode",
                        "label" : "momSubstituteMateriallD_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "bindingField" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
                        "bindingPath" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode",
                        "originalId" : "63433809-9084-4847-9315-694c027073c5"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料名称",
                        "id" : "b2e8fd29-a29c-432e-91ab-399193c33ee5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialName",
                        "label" : "momSubstituteMateriallD_MomMaterialName",
                        "code" : "MomMaterialName",
                        "bindingField" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
                        "bindingPath" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName",
                        "originalId" : "b2e8fd29-a29c-432e-91ab-399193c33ee5"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "牌号",
                        "id" : "f357c9e3-c705-4300-8f65-2aed1d087817",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMark",
                        "label" : "momSubstituteMateriallD_MomMark",
                        "code" : "MomMark",
                        "bindingField" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
                        "bindingPath" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMark",
                        "originalId" : "f357c9e3-c705-4300-8f65-2aed1d087817"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "规格",
                        "id" : "764c4f5b-4cd0-4d6c-b4e6-28cda574b686",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomSpecifications",
                        "label" : "momSubstituteMateriallD_MomSpecifications",
                        "code" : "MomSpecifications",
                        "bindingField" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
                        "bindingPath" : "momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications",
                        "originalId" : "764c4f5b-4cd0-4d6c-b4e6-28cda574b686"
                      } ],
                      "entities" : [ ],
                      "primary" : "momSubstituteMateriallD",
                      "name" : "DGMOMGLLJJCKGLJCSJWHA0f4",
                      "displayName" : "基础数据维护"
                    },
                    "path" : "MomSubstituteMateriallD",
                    "label" : "momSubstituteMateriallD",
                    "code" : "MomSubstituteMateriallD",
                    "bindingField" : "momSubstituteMateriallD",
                    "bindingPath" : "momSubstituteMateriallD",
                    "originalId" : "03f8718c-9ed9-4b46-8aae-e02a69cb3f19"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "name" : "新增时间",
                    "id" : "3527360a-dfaf-4b77-801e-a418ac1bba29",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomTime",
                    "label" : "momTime",
                    "code" : "MomTime",
                    "bindingField" : "momTime",
                    "bindingPath" : "momTime",
                    "originalId" : "3527360a-dfaf-4b77-801e-a418ac1bba29"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "readonly" : false,
                    "name" : "备注",
                    "id" : "ada00360-fb29-431a-b066-cf6409747b3d",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomNotes",
                    "label" : "momNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes",
                    "originalId" : "ada00360-fb29-431a-b066-cf6409747b3d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "26d8c96d-ea41-4234-80ec-4314756141fa",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "originalId" : "26d8c96d-ea41-4234-80ec-4314756141fa"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "DGMOMGLHCDYMX",
                  "displayName" : "焊材代用明细"
                },
                "label" : "dgmomglhcdymxs",
                "code" : "DGMOMGLHCDYMX"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLHCDY",
              "displayName" : "焊材代用"
            },
            "label" : "dgmomglhcdys",
            "code" : "DGMOMGLHCDY"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/WeldMateSubstitut_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊材代用",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e9c99323-acf6-4332-bc66-e95c9acf6c71",
            "code" : "rootviewmodelLoadNavList1",
            "name" : "加载导航列表数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : null,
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f8f76e23-1bcc-420b-9605-2092ea44f2d5",
            "code" : "rootviewmodelRouteToAdd1",
            "name" : "在新页签中新增数据1",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f0468a71-efb8-406e-b4a2-1aee7fcc26da",
            "code" : "rootviewmodelRouteToEdit1",
            "name" : "在新页签中编辑数据1",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d1c220b0-9ddf-4a94-bcd7-f7f4e60fb74b",
            "code" : "rootviewmodelRouteToView1",
            "name" : "在新页签中查看数据1",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9d051920-99d4-45de-bf29-d0d9c010e4ff",
            "code" : "rootviewmodelRemove1",
            "name" : "删除子表数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ef4ed07b-460b-48b2-89c0-36374d46f420",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "38f53159-3c83-441b-aa97-29610fdef2f5",
            "code" : "rootviewmodelChangePage1",
            "name" : "切换页码1",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "95258fc0-57b2-4e9b-b7b7-8ac9e0d4597d",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0985",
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
            "id" : "7aad3af7-b05f-43a1-8b55-bb0b8af20dc7",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0985",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
            "id" : "2b3d7d3e-9f01-4874-8f0b-94f6efc24a10",
            "code" : "rootviewmodelmyDelete1",
            "name" : "自定义删除1",
            "params" : [ ],
            "handlerName" : "myDelete",
            "cmpId" : "6ec742f0-66af-4078-873e-b179b7297eb7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "607fc8ee-a1ed-4229-8954-11168be81b87",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "rootviewmodelLoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b9c625f4-c82e-4673-a031-026e35d7897f",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "rootviewmodelrefresh1",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "删除成功！",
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
            "id" : "23a8cf53-c586-419c-82bd-65c3a6b051d6",
            "code" : "rootviewmodelLoadSubList1",
            "name" : "加载子列表数据1",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglhcdymxs/id}",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a7fcdff6-32f5-4865-823d-9c96f8d30522",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog1"
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "left-data-grid-component"
            }, {
              "name" : "dataGrid",
              "shownName" : "dataGrid",
              "value" : "left-data-grid"
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "6ec742f0-66af-4078-873e-b179b7297eb7",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "焊材代用",
          "fields" : [ {
            "type" : "Form",
            "id" : "0243ecf6-be7e-4617-b376-c5f160b45e18",
            "fieldName" : "momSubstituteType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "07d8b207-a50c-441a-8d58-27b2ab9002e1",
            "fieldName" : "momTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2d5dc748-61af-46b6-9e4a-2bd2e36fd627",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "18f11fd9-2119-4c79-a191-75683880a980",
            "fieldName" : "momPartPlanld_MomPartPlanld_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8a2fce8f-1ae9-42f6-b52b-283d51ed97f2",
            "fieldName" : "momPartPlanld_MomPartPlanld_momPartsDrawingName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b",
            "fieldName" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "013e4fdd-6554-40e2-9efa-60904aaffad3",
            "fieldName" : "momUseCode",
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
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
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
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "2b04ae5b-4d86-41d2-b0bc-2fa83ab00268",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rootviewmodelLoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "a4b60eb0-2ced-449d-afef-644c1b9b7734",
            "code" : "leftdatagridcomponentviewmodelFilter2",
            "name" : "使用筛选条过滤列表数据2",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rootviewmodelLoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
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
          "name" : "焊材代用明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "63433809-9084-4847-9315-694c027073c5",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b2e8fd29-a29c-432e-91ab-399193c33ee5",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f357c9e3-c705-4300-8f65-2aed1d087817",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "764c4f5b-4cd0-4d6c-b4e6-28cda574b686",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3527360a-dfaf-4b77-801e-a418ac1bba29",
            "fieldName" : "momTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ada00360-fb29-431a-b066-cf6409747b3d",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglhcdymxs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "code" : "RouteToAdd1",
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
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "code" : "RouteToEdit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c383dcc6-1270-473a-9b71-78d695788231",
            "code" : "RouteToView1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7f48c3d9-22f7-4906-98a9-9323c501a233",
            "code" : "rightdatagridcomponentviewmodelLoadNavList1",
            "name" : "加载导航列表数据1",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "37d5de89-3475-43e4-82d9-14e8a21f5726",
            "code" : "rightdatagridcomponentviewmodelLoadSubList1",
            "name" : "加载子列表数据1",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglhcdymxs/id}",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9b007865-d66c-4ac4-bd8c-d3d63bbdf177",
            "code" : "rightdatagridcomponentviewmodelLoad1",
            "name" : "加载数据1",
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
            "id" : "1dd657aa-d7c3-4690-9c3a-19d171143ab7",
            "code" : "rightdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rightdatagridcomponentviewmodelLoadSubList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{right-data-grid-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "1d8f7115-6dc4-4304-8843-70a9319a2f08",
            "code" : "rightdatagridcomponentviewmodelChangePage1",
            "name" : "切换页码1",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "rightdatagridcomponentviewmodelLoadNavList1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "right-data-grid-component"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/dgmomglhcdymxs",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'焊材代用列表'}}</h4>"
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
                    "id" : "toolBarItem-tbz7",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "焊材代用新增",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog2",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelmyDelete1",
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
                    "visible" : true
                  } ],
                  "visible" : true
                }, {
                  "id" : "content-main",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-page-content-main"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "modalcontainer_0985",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "DesignatedWeldingMaterialSubstitution-8k7q-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "DesignatedWeldingMaterialSubstitution-8k7q-component-DesignatedWeldingMaterialSubstitution-root-component"
                  }, {
                    "id" : "right-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "right-data-grid-component",
                    "visible" : true
                  } ],
                  "visible" : true,
                  "resizable" : false,
                  "resizeHandlers" : ""
                } ],
                "visible" : true,
                "orientation" : "horizontal"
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
              "id" : "list-filter-container-v86p",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-v86p",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "013e4fdd-6554-40e2-9efa-60904aaffad3",
                  "labelCode" : "MomUseCode",
                  "code" : "MomUseCode",
                  "name" : "代用编码",
                  "control" : {
                    "id" : "013e4fdd-6554-40e2-9efa-60904aaffad3",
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
                  "id" : "e08c54c8-4058-4638-9ced-184b034c8c8d",
                  "labelCode" : "MomConcat",
                  "code" : "MomConcat",
                  "name" : "物料筛选",
                  "control" : {
                    "id" : "e08c54c8-4058-4638-9ced-184b034c8c8d",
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
                  "id" : "0243ecf6-be7e-4617-b376-c5f160b45e18",
                  "labelCode" : "MomSubstituteType",
                  "code" : "MomSubstituteType",
                  "name" : "代用类型",
                  "control" : {
                    "id" : "0243ecf6-be7e-4617-b376-c5f160b45e18",
                    "controltype" : "dropdown",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "指定代用",
                      "value" : "0"
                    }, {
                      "disabled" : false,
                      "name" : "普通代用",
                      "value" : "1"
                    }, {
                      "disabled" : false,
                      "name" : "组合代用",
                      "value" : "2"
                    } ]
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b",
                  "labelCode" : "MomPartPlanld.MomPartPlanld_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b",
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
                  "id" : "18f11fd9-2119-4c79-a191-75683880a980",
                  "labelCode" : "MomPartPlanld.MomPartPlanld_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "18f11fd9-2119-4c79-a191-75683880a980",
                    "controltype" : "text",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true
                  },
                  "placeHolder" : ""
                } ],
                "liveSearch" : false,
                "alLeft" : true,
                "autoWidth" : false,
                "filterClass" : "",
                "autoLabel" : true,
                "query" : "leftdatagridcomponentviewmodelFilter2",
                "binding" : null,
                "disable" : false,
                "showReminder" : false,
                "showExtendInSidebar" : true,
                "visible" : true,
                "searchChange" : null,
                "clearSelectedText" : "清空筛选",
                "clear" : null,
                "defaultEmptyValueSearch" : true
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
              "dataSource" : "dgmomglhcdys",
              "fields" : [ {
                "id" : "momUseCode_013e4fdd_4opv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "代用编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momUseCode",
                  "field" : "013e4fdd-6554-40e2-9efa-60904aaffad3",
                  "fullPath" : "MomUseCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momUseCode",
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
                "id" : "momSubstituteType_0243ecf6_im7s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "代用类型",
                "captionTemplate" : null,
                "dataField" : "momSubstituteType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteType",
                  "field" : "0243ecf6-be7e-4617-b376-c5f160b45e18",
                  "fullPath" : "MomSubstituteType"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "指定代用",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "普通代用",
                  "value" : "1"
                }, {
                  "disabled" : false,
                  "name" : "组合代用",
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
                "id" : "momTime_07d8b207_2izu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "新增时间",
                "captionTemplate" : null,
                "dataField" : "momTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTime",
                  "field" : "07d8b207-a50c-441a-8d58-27b2ab9002e1",
                  "fullPath" : "MomTime"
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
                "id" : "momPartPlanld_MomPartPlanld_momJobNumber_18f11fd9_8azv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartPlanld_MomPartPlanld_momJobNumber",
                  "field" : "18f11fd9-2119-4c79-a191-75683880a980",
                  "fullPath" : "MomPartPlanld.MomPartPlanld_momJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPartPlanld.momPartPlanld_momJobNumber",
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
                "id" : "momPartPlanld_MomPartPlanld_momPartsDrawingName_8a2fce8f_znca",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartPlanld_MomPartPlanld_momPartsDrawingName",
                  "field" : "8a2fce8f-1ae9-42f6-b52b-283d51ed97f2",
                  "fullPath" : "MomPartPlanld.MomPartPlanld_momPartsDrawingName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPartPlanld.momPartPlanld_momPartsDrawingName",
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
                "id" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber_6e7d14b2_frec",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber",
                  "field" : "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b",
                  "fullPath" : "MomPartPlanld.MomPartPlanld_momPartsDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPartPlanld.momPartPlanld_momPartsDrawingNumber",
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
                "id" : "momNotes_2d5dc748_62qu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "2d5dc748-61af-46b6-9e4a-2bd2e36fd627",
                  "fullPath" : "MomNotes"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNotes",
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
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : false,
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
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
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
        }, {
          "id" : "right-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "right-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : null,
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
              "dataSource" : "dgmomglhcdymxs",
              "fields" : [ {
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_63433809_cbm0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
                  "field" : "63433809-9084-4847-9315-694c027073c5",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode"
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
                "enableFilter" : true,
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
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_b2e8fd29_1f2g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
                  "field" : "b2e8fd29-a29c-432e-91ab-399193c33ee5",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialName"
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
                "enableFilter" : true,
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
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_f357c9e3_vpdv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
                  "field" : "f357c9e3-c705-4300-8f65-2aed1d087817",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMark"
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
                "enableFilter" : true,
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
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_764c4f5b_agv5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
                  "field" : "764c4f5b-4cd0-4d6c-b4e6-28cda574b686",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomSpecifications"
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
                "enableFilter" : true,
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
                "id" : "momTime_3527360a_bv5n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "新增时间",
                "captionTemplate" : null,
                "dataField" : "momTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTime",
                  "field" : "3527360a-dfaf-4b77-801e-a418ac1bba29",
                  "fullPath" : "MomTime"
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
                "enableFilter" : true,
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
                "id" : "momNotes_ada00360_m3ru",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "ada00360-fb29-431a-b066-cf6409747b3d",
                  "fullPath" : "MomNotes"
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
                "enableFilter" : true,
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
              "fitColumns" : true,
              "autoFitColumns" : false,
              "onSelectionChange" : null,
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "styler" : null,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : false,
              "pageChange" : "rightdatagridcomponentviewmodelChangePage1",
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
              "enableFilterRow" : true,
              "remoteFilter" : false,
              "showFilterBar" : true,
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
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "footerHeight" : 29,
              "filterType" : "enableFilterRow",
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
              "pageSizeChanged" : "rightdatagridcomponentviewmodelChangePage1",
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
              "allowEmpty" : true,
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
          }, {
            "host" : "e9c99323-acf6-4332-bc66-e95c9acf6c71",
            "handler" : "LoadNavList"
          }, {
            "host" : "f8f76e23-1bcc-420b-9605-2092ea44f2d5",
            "handler" : "RouteToAdd"
          }, {
            "host" : "f0468a71-efb8-406e-b4a2-1aee7fcc26da",
            "handler" : "RouteToEdit"
          }, {
            "host" : "d1c220b0-9ddf-4a94-bcd7-f7f4e60fb74b",
            "handler" : "RouteToView"
          }, {
            "host" : "9d051920-99d4-45de-bf29-d0d9c010e4ff",
            "handler" : "Remove"
          }, {
            "host" : "ef4ed07b-460b-48b2-89c0-36374d46f420",
            "handler" : "Close"
          }, {
            "host" : "38f53159-3c83-441b-aa97-29610fdef2f5",
            "handler" : "ChangePage"
          }, {
            "host" : "7f48c3d9-22f7-4906-98a9-9323c501a233",
            "handler" : "LoadNavList"
          }, {
            "host" : "36efda40-ea05-451c-a908-29016c7fab39",
            "handler" : "LoadNavList"
          }, {
            "host" : "821e7206-97c9-42b7-9bed-8d4a996bce8b",
            "handler" : "LoadSubList"
          }, {
            "host" : "37d5de89-3475-43e4-82d9-14e8a21f5726",
            "handler" : "LoadSubList"
          }, {
            "host" : "23a8cf53-c586-419c-82bd-65c3a6b051d6",
            "handler" : "LoadSubList"
          }, {
            "host" : "1d8f7115-6dc4-4304-8843-70a9319a2f08",
            "handler" : "ChangePage"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "95258fc0-57b2-4e9b-b7b7-8ac9e0d4597d",
            "handler" : "openDialog"
          }, {
            "host" : "7aad3af7-b05f-43a1-8b55-bb0b8af20dc7",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "6ec742f0-66af-4078-873e-b179b7297eb7",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
          "name" : "WeldMateSubstitut_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "2b3d7d3e-9f01-4874-8f0b-94f6efc24a10",
            "handler" : "myDelete"
          }, {
            "host" : "a7fcdff6-32f5-4865-823d-9c96f8d30522",
            "handler" : "mymethod"
          } ],
          "code" : "WeldMateSubstitut_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "607fc8ee-a1ed-4229-8954-11168be81b87",
            "handler" : "refresh"
          }, {
            "host" : "42d98b4e-beb8-4e3e-a871-2eb6c9d9f4a9",
            "handler" : "RemoveRows"
          }, {
            "host" : "b9c625f4-c82e-4673-a031-026e35d7897f",
            "handler" : "RemoveRows"
          }, {
            "host" : "2b04ae5b-4d86-41d2-b0bc-2fa83ab00268",
            "handler" : "Filter"
          }, {
            "host" : "9b007865-d66c-4ac4-bd8c-d3d63bbdf177",
            "handler" : "Load"
          }, {
            "host" : "a4b60eb0-2ced-449d-afef-644c1b9b7734",
            "handler" : "Filter"
          }, {
            "host" : "1dd657aa-d7c3-4690-9c3a-19d171143ab7",
            "handler" : "Filter"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhcdy-front",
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
            "command" : "rootviewmodelLoadNavList1",
            "path" : "root-viewmodel.rootviewmodelLoadNavList1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DesignatedWeldingMaterialSubstitution-8k7q-component",
          "subscribeOn" : "SaveClick",
          "targetComponent" : "WeldMateSubstitut",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "2108c666-0d79-4e0a-be01-9f8f3d9eb45e",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "toolBarItem-tbz7",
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
                "id" : "95258fc0-57b2-4e9b-b7b7-8ac9e0d4597d",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0985",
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
                "id" : "a7fcdff6-32f5-4865-823d-9c96f8d30522",
                "label" : "rootviewmodelmymethod1",
                "name" : "自定义调用弹窗1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog1"
                }, {
                  "name" : "component",
                  "shownName" : "component",
                  "value" : "left-data-grid-component"
                }, {
                  "name" : "dataGrid",
                  "shownName" : "dataGrid",
                  "value" : "left-data-grid"
                } ],
                "cmpId" : "6ec742f0-66af-4078-873e-b179b7297eb7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ec742f0-66af-4078-873e-b179b7297eb7",
                "label" : "WeldMateSubstitut_frm_Controller",
                "name" : "焊材代用列表_frm_Controller"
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
                "id" : "2b3d7d3e-9f01-4874-8f0b-94f6efc24a10",
                "label" : "rootviewmodelmyDelete1",
                "name" : "自定义删除1",
                "handlerName" : "myDelete",
                "params" : [ ],
                "cmpId" : "6ec742f0-66af-4078-873e-b179b7297eb7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ec742f0-66af-4078-873e-b179b7297eb7",
                "label" : "WeldMateSubstitut_frm_Controller",
                "name" : "焊材代用列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "list-filter-v86p",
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
                "id" : "a4b60eb0-2ced-449d-afef-644c1b9b7734",
                "label" : "leftdatagridcomponentviewmodelFilter2",
                "name" : "使用筛选条过滤列表数据2",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "rootviewmodelLoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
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
                  "value" : "right-data-grid-component",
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
                  "value" : "left-data-grid-component",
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
                  "value" : "left-data-grid-component",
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
        }, {
          "sourceComponent" : {
            "id" : "right-data-grid",
            "viewModelId" : "right-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1d8f7115-6dc4-4304-8843-70a9319a2f08",
                "label" : "rightdatagridcomponentviewmodelChangePage1",
                "name" : "切换页码1",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "rightdatagridcomponentviewmodelLoadNavList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "right-data-grid-component"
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
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1d8f7115-6dc4-4304-8843-70a9319a2f08",
                "label" : "rightdatagridcomponentviewmodelChangePage1",
                "name" : "切换页码1",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "rightdatagridcomponentviewmodelLoadNavList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "right-data-grid-component"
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
          "id" : "DesignatedWeldingMaterialSubstitution-8k7q-component",
          "uri" : "a1085492-7ec8-46ee-9ed2-263b5676299e",
          "name" : "指定焊材代用",
          "code" : "DesignatedWeldingMaterialSubstitution",
          "fileName" : "DesignatedWeldingMaterialSubstitution.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
          "declarations" : {
            "events" : [ {
              "code" : "SaveClick",
              "name" : "点击保存刷新加载",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_0985",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhcdy-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true,
        "customClass" : {
          "root-component" : ""
        }
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false,
        "combineFormMode" : "custom"
      },
      "id" : "list-filter-v89p",
      "type" : "ListFilter",
      "appearance" : null,
      "controlSource" : "light",
      "filterList" : [ {
        "id" : "3527360a-dfaf-4b77-801e-a418ac1bba29",
        "labelCode" : "MomTime",
        "code" : "MomTime",
        "name" : "新增时间",
        "control" : {
          "id" : "3527360a-dfaf-4b77-801e-a418ac1bba29",
          "controltype" : "date",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true,
          "format" : "yyyy-MM-dd"
        },
        "beginPlaceHolder" : "",
        "endPlaceHolder" : ""
      }, {
        "id" : "1de66f9d-4618-44fb-a8cd-ace30c97002f",
        "labelCode" : "ID",
        "code" : "ID",
        "name" : "主键",
        "control" : {
          "id" : "1de66f9d-4618-44fb-a8cd-ace30c97002f",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      }, {
        "id" : "6985c97c-8eac-48fe-8676-39433370a0e8",
        "labelCode" : "MomSubstituteMateriallD.MomSubstituteMateriallD_ID",
        "code" : "ID",
        "name" : "主键",
        "control" : {
          "id" : "6985c97c-8eac-48fe-8676-39433370a0e8",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      }, {
        "id" : "63433809-9084-4847-9315-694c027073c5",
        "labelCode" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode",
        "code" : "MomMaterialCode",
        "name" : "物料编码",
        "control" : {
          "id" : "63433809-9084-4847-9315-694c027073c5",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      }, {
        "id" : "b2e8fd29-a29c-432e-91ab-399193c33ee5",
        "labelCode" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialName",
        "code" : "MomMaterialName",
        "name" : "物料名称",
        "control" : {
          "id" : "b2e8fd29-a29c-432e-91ab-399193c33ee5",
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
        "id" : "f357c9e3-c705-4300-8f65-2aed1d087817",
        "labelCode" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMark",
        "code" : "MomMark",
        "name" : "牌号",
        "control" : {
          "id" : "f357c9e3-c705-4300-8f65-2aed1d087817",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      }, {
        "id" : "764c4f5b-4cd0-4d6c-b4e6-28cda574b686",
        "labelCode" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomSpecifications",
        "code" : "MomSpecifications",
        "name" : "规格",
        "control" : {
          "id" : "764c4f5b-4cd0-4d6c-b4e6-28cda574b686",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      }, {
        "id" : "a0f4d40c-8582-426e-867a-4f17835073c6",
        "labelCode" : "MomSubstituteMateriallD.MomSubstituteMateriallD",
        "code" : "MomSubstituteMateriallD",
        "name" : "代用物料id（基础数据维护）",
        "control" : {
          "id" : "a0f4d40c-8582-426e-867a-4f17835073c6",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      }, {
        "id" : "8d2f16eb-fb0f-486c-b06a-f22319624e22",
        "labelCode" : "ParentID",
        "code" : "ParentID",
        "name" : "上级对象主键",
        "control" : {
          "id" : "8d2f16eb-fb0f-486c-b06a-f22319624e22",
          "controltype" : "text",
          "isExtend" : false,
          "required" : false,
          "showLabel" : true
        },
        "placeHolder" : ""
      } ],
      "liveSearch" : true,
      "alLeft" : true,
      "autoWidth" : false,
      "filterClass" : "",
      "autoLabel" : true,
      "query" : "rightdatagridcomponentviewmodelFilter1",
      "binding" : null,
      "disable" : false,
      "showReminder" : false,
      "showExtendInSidebar" : true,
      "visible" : true,
      "searchChange" : null
    },
    "Id" : "2108c666-0d79-4e0a-be01-9f8f3d9eb45e",
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}