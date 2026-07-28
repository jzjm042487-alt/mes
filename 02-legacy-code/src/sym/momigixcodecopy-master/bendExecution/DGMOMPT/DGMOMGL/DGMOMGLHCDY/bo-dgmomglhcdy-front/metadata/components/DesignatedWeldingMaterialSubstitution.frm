{
  "Header" : {
    "Code" : "DesignatedWeldingMaterialSubstitution",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
    "CertId" : null,
    "Name" : "指定焊材代用",
    "FileName" : "DesignatedWeldingMaterialSubstitution.frm",
    "BizobjectID" : "3b6f7229-0815-361c-89b6-e511620f967e",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "a1085492-7ec8-46ee-9ed2-263b5676299e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "67a96e48-3944-4880-a02d-807b433c63c6",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
      "Code" : "DesignatedWeldingMaterialSubstitution.frm",
      "Name" : "DesignatedWeldingMaterialSubstitution.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3b6f7229-0815-361c-89b6-e511620f967e"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "DesignatedWeldingMaterialSubstitution",
        "code" : "DesignatedWeldingMaterialSubstitution",
        "name" : "指定焊材代用",
        "caption" : "指定焊材代用",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-08-18T05:30:53.396Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "954255ff-950f-491c-aa4c-f06b8d3e9c1e",
          "eapiCode" : "DesignatedWeldingMaterialSubstitution_frm",
          "eapiName" : "指定焊材代用_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front",
          "name" : "指定焊材代用_frm",
          "id" : "9a0ce76b-579e-4a2e-8e25-ce01980907c6",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "code" : "DesignatedWeldingMaterialSubstitution_frm",
          "entities" : [ {
            "name" : "指定焊材代用",
            "id" : "4c28b24b-527f-49c7-8674-3d8933f28f01",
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
                "id" : "9e7bf137-aaed-416a-be9e-6faa27aa5ec3",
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
                "originalId" : "9e7bf137-aaed-416a-be9e-6faa27aa5ec3"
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
                "id" : "186f5cce-580e-4c3d-a7eb-d747d412a23e",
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
                "originalId" : "186f5cce-580e-4c3d-a7eb-d747d412a23e"
              }, {
                "$type" : "ComplexField",
                "name" : "物料id（基础数据维护）",
                "id" : "882065b8-447c-44d2-a597-757522457b91",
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
                    "id" : "0466ebbc-a28b-4d4c-b877-9caf604f0ab7",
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
                    "originalId" : "0466ebbc-a28b-4d4c-b877-9caf604f0ab7"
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
                    "id" : "86216cde-f021-48ec-8d15-42e91ad663aa",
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
                    "originalId" : "86216cde-f021-48ec-8d15-42e91ad663aa"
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
                    "id" : "49f8c360-1430-43ab-93b3-2b5f91d8c00a",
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
                    "originalId" : "49f8c360-1430-43ab-93b3-2b5f91d8c00a"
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
                    "id" : "378f9e31-db87-4f87-a7d5-b13d10e45726",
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
                    "originalId" : "378f9e31-db87-4f87-a7d5-b13d10e45726"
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
                    "id" : "87af7408-347a-41a6-9188-72ec2bb935ef",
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
                    "originalId" : "87af7408-347a-41a6-9188-72ec2bb935ef"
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
                "originalId" : "882065b8-447c-44d2-a597-757522457b91"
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
                "id" : "af30ab90-0e06-4c21-bf36-4b7706084be0",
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
                "originalId" : "af30ab90-0e06-4c21-bf36-4b7706084be0"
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
                "id" : "75d4f601-547d-47e1-8015-0be0164d437c",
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
                "originalId" : "75d4f601-547d-47e1-8015-0be0164d437c"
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
                "id" : "8beebaf5-a98c-4826-aecc-7a9e80601c45",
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
                "originalId" : "8beebaf5-a98c-4826-aecc-7a9e80601c45"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "2dd4ec5a-573e-433b-8441-7b8752f6bdbf",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo2dd4",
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
                    "id" : "2dd4ec5a-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "2dd4ec5a-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "2dd4ec5a-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "2dd4ec5a-495b-4f29-a8fa-30644dd72fe6",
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
                    "id" : "2dd4ec5a-a671-4a90-82ba-273972ffa1ab",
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
                    "id" : "2dd4ec5a-bc80-478d-a669-a4728588686c",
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
                "originalId" : "2dd4ec5a-573e-433b-8441-7b8752f6bdbf"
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
                "id" : "1e0d1b5c-6b26-49b1-a003-1f7e179bd663",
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
                "originalId" : "1e0d1b5c-6b26-49b1-a003-1f7e179bd663"
              }, {
                "$type" : "ComplexField",
                "name" : "部件id（生产管理）",
                "id" : "02d0294f-74c1-4aff-9234-36fdd612c3b7",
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
                    "id" : "6fd161c0-02d2-4393-b36a-a12b302a74ec",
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
                    "originalId" : "6fd161c0-02d2-4393-b36a-a12b302a74ec"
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
                    "id" : "7e5ef4e8-2660-4f94-a279-0cf1a3f6fae7",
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
                    "originalId" : "7e5ef4e8-2660-4f94-a279-0cf1a3f6fae7"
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
                    "id" : "9bc559b6-a506-480f-a046-64a8754eee56",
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
                    "originalId" : "9bc559b6-a506-480f-a046-64a8754eee56"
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
                    "id" : "cc26d5c1-23f4-4304-923a-f71b985c0c83",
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
                    "originalId" : "cc26d5c1-23f4-4304-923a-f71b985c0c83"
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
                "originalId" : "02d0294f-74c1-4aff-9234-36fdd612c3b7"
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
                "id" : "8bec3ee2-6517-48bc-bb21-fe024a865067",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomUseCode",
                "label" : "momUseCode",
                "originalId" : "8bec3ee2-6517-48bc-bb21-fe024a865067",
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
                "id" : "1acef3f5-8cc6-47f1-a276-21d0d476be86",
                "type" : {
                  "$type" : "StringType",
                  "length" : 2000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomConcat",
                "label" : "momConcat",
                "originalId" : "1acef3f5-8cc6-47f1-a276-21d0d476be86",
                "code" : "MomConcat",
                "bindingPath" : "momConcat",
                "bindingField" : "momConcat"
              } ],
              "entities" : [ {
                "name" : "焊材代用明细",
                "id" : "03eb3b1c-320e-43cd-83d3-3b355a0e8f11",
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
                    "id" : "567a3115-14aa-4263-9b8b-6b7582df7a1a",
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
                    "originalId" : "567a3115-14aa-4263-9b8b-6b7582df7a1a"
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
                    "id" : "188c6cff-d0ef-4e53-8abd-ded27e7848b4",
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
                    "originalId" : "188c6cff-d0ef-4e53-8abd-ded27e7848b4"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "代用物料id（基础数据维护）",
                    "id" : "48d2262e-3131-4835-945b-23be19f31daf",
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
                        "id" : "dcb235ad-3d2a-4043-b3d8-1f9306418639",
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
                        "originalId" : "dcb235ad-3d2a-4043-b3d8-1f9306418639"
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
                        "id" : "12b9f3ec-38f4-4ec8-a14c-956a153cd6f9",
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
                        "originalId" : "12b9f3ec-38f4-4ec8-a14c-956a153cd6f9"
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
                        "id" : "867055c4-b246-4924-85f6-eb56b38931e1",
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
                        "originalId" : "867055c4-b246-4924-85f6-eb56b38931e1"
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
                        "id" : "34db566c-2f44-44c6-b1a6-c604ffc39132",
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
                        "originalId" : "34db566c-2f44-44c6-b1a6-c604ffc39132"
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
                        "id" : "62e2d1d2-c35b-4a08-9041-bd2e3179b53f",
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
                        "originalId" : "62e2d1d2-c35b-4a08-9041-bd2e3179b53f"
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
                    "originalId" : "48d2262e-3131-4835-945b-23be19f31daf"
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
                    "id" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887",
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
                    "originalId" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887"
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
                    "id" : "08ac6116-2e0f-4071-b7f2-66271d3b21e6",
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
                    "originalId" : "08ac6116-2e0f-4071-b7f2-66271d3b21e6"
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
                    "id" : "fca5f071-cf19-441f-a677-3e7cbea2cfa8",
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
                    "originalId" : "fca5f071-cf19-441f-a677-3e7cbea2cfa8"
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
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DesignatedWeldingMaterialSubstitution_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DesignatedWeldingMaterialSubstitution_state_machine",
          "name" : "指定焊材代用_frm",
          "uri" : "d9e20cc7-7596-493c-b64b-0c7a9a2b98f4",
          "code" : "DesignatedWeldingMaterialSubstitution_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊材代用",
          "fields" : [ {
            "type" : "Variable",
            "id" : "586bfc08-5d1f-43ba-a289-f2b16388f65c",
            "fieldName" : "materialinformation",
            "groupId" : "",
            "groupName" : ""
          } ],
          "stateMachine" : "DesignatedWeldingMaterialSubstitution_state_machine",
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
            "id" : "99ece63f-950a-47df-80af-fd52141c8c30",
            "code" : "rootviewmodeladdmaterial1",
            "name" : "添加物料点击事件1",
            "params" : [ ],
            "handlerName" : "addmaterial",
            "cmpId" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0e702d54-a659-42b2-8bd9-60c9dc0fc31a",
            "code" : "rootviewmodeladdcomponent1",
            "name" : "添加部件点击事件1",
            "params" : [ ],
            "handlerName" : "addcomponent",
            "cmpId" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e814db83-aad2-4a27-bdd3-eb5611eea0df",
            "code" : "toolBarItemClick",
            "name" : "取消点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a60eaa30-7463-4a15-bb6a-61abeace168b",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c6ee98e3-e758-4b1c-9564-c4494db1183e",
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
            "id" : "2610936e-5747-4dc1-8264-8707324a2a7f",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}"
            } ],
            "handlerName" : "mysave",
            "cmpId" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "586bfc08-5d1f-43ba-a289-f2b16388f65c",
            "code" : "materialinformation",
            "name" : "materialinformation",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "焊材代用",
          "fields" : [ {
            "type" : "Form",
            "id" : "af30ab90-0e06-4c21-bf36-4b7706084be0",
            "fieldName" : "momSubstituteType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "9bc559b6-a506-480f-a046-64a8754eee56",
            "fieldName" : "momPartPlanld_MomPartPlanld_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHCDY.momPartPlanld_MomPartPlanld_momPartsDrawingName",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "id",
                "displayType" : "List",
                "mapFields" : "{'id':'momPartPlanld.momPartPlanld','momPartsDrawingName':'momPartPlanld.momPartPlanld_momPartsDrawingName','momPartsDrawingNumber':'momPartPlanld.momPartPlanld_momPartsDrawingNumber','momJobNumber':'momPartPlanld.momPartPlanld_momJobNumber'}",
                "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df"
              },
              "name" : "部件名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "cc26d5c1-23f4-4304-923a-f71b985c0c83",
            "fieldName" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true,
              "require" : false
            }
          }, {
            "type" : "Form",
            "id" : "7e5ef4e8-2660-4f94-a279-0cf1a3f6fae7",
            "fieldName" : "momPartPlanld_MomPartPlanld_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "工号",
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "75d4f601-547d-47e1-8015-0be0164d437c",
            "fieldName" : "momTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8beebaf5-a98c-4826-aecc-7a9e80601c45",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8bec3ee2-6517-48bc-bb21-fe024a865067",
            "fieldName" : "momUseCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglhcdymx-component-viewmodel",
          "code" : "dgmomglhcdymx-component-viewmodel",
          "name" : "焊材代用明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "12b9f3ec-38f4-4ec8-a14c-956a153cd6f9",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHCDYMX.momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
                  "displayName" : "物料帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momMaterialCode",
                "displayType" : "List",
                "mapFields" : "{'id':'momSubstituteMateriallD.momSubstituteMateriallD','momMaterialCode':'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode','momMark':'momSubstituteMateriallD.momSubstituteMateriallD_MomMark','momSpecifications':'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications','momMaterialName':'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName'}",
                "helpId" : "f2eedb8d-2d95-442c-9dca-36bdf701b94a"
              },
              "name" : "物料编码",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "867055c4-b246-4924-85f6-eb56b38931e1",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "34db566c-2f44-44c6-b1a6-c604ffc39132",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true,
              "name" : "物料牌号"
            }
          }, {
            "type" : "Form",
            "id" : "62e2d1d2-c35b-4a08-9041-bd2e3179b53f",
            "fieldName" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true,
              "name" : "物料规格"
            }
          }, {
            "type" : "Form",
            "id" : "08ac6116-2e0f-4071-b7f2-66271d3b21e6",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887",
            "fieldName" : "momTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglhcdymxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "a961b9c4-ed68-4774-b79d-44f6beb2b7b9",
            "code" : "dgmomglhcdymxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "96954d73-a7a2-4bda-8847-f2244e873767",
            "code" : "dgmomglhcdymxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglhcdymx-component}/dgmomglhcdymxs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3ad0457a-4ec2-4f06-9bfc-00b6e5ac88f8",
            "code" : "dgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
            "name" : "批量新增从表/从从表1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomglhcdymx-component}",
              "defaultValue" : null
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "{\"id\":\"momSubstituteMateriallD.momSubstituteMateriallD,momSubstituteMateriallD.momSubstituteMateriallD_ID\",\"momMaterialName\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName\",\"momMaterialCode\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode\",\"momMark\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMark\",\"momSpecifications\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "batchAppendByPathBasedOnHelpSelections",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhcdymx-component"
          }, {
            "id" : "4e94e603-f306-4865-b135-5224a462c273",
            "code" : "dgmomglhcdymxcomponentviewmodelcheckCurrentRow1",
            "name" : "勾选帮助中当前行1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomglhcdymx-component}",
              "defaultValue" : null
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "{\"id\":\"momSubstituteMateriallD.momSubstituteMateriallD,momSubstituteMateriallD.momSubstituteMateriallD_ID\",\"momMaterialName\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName\",\"momMaterialCode\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode\",\"momMark\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMark\",\"momSpecifications\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications\"}",
              "defaultValue" : null
            }, {
              "name" : "primaryKeyValue",
              "shownName" : "帮助主键字段",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "checkCurrentRow",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhcdymx-component"
          }, {
            "id" : "42ede394-b4f3-423d-a398-01bd9c2da7df",
            "code" : "dgmomglhcdymxcomponentviewmodelopenHiddenHelp1",
            "name" : "参照帮助批量新增数据1",
            "params" : [ {
              "name" : "helpId",
              "shownName" : "帮助元数据标识",
              "value" : "helpId"
            } ],
            "handlerName" : "openHiddenHelp",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhcdymx-component"
          }, {
            "id" : "34b7407f-8826-427a-b1fa-ed49b6bb8f4a",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomglhcdymx-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "dgmomglhcdymx-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'指定焊材代用'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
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
                    "visible" : false,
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
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "visible" : false,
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
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelmysave1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : {
                      "class" : ""
                    },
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
                "draggable" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "HiddenContainer-form",
                "type" : "HiddenContainer",
                "appearance" : {
                  "class" : "d-flex flex-wrap  flex-fill"
                },
                "border" : null,
                "font" : null,
                "margin" : null,
                "padding" : null,
                "size" : null,
                "contents" : [ {
                  "id" : "helpId",
                  "type" : "LookupEdit",
                  "title" : "userHelp",
                  "appearance" : {
                    "class" : "col-12"
                  },
                  "border" : null,
                  "font" : null,
                  "margin" : null,
                  "padding" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Variable",
                    "path" : "materialinformation",
                    "field" : "586bfc08-5d1f-43ba-a289-f2b16388f65c",
                    "fullPath" : "materialinformation"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "dataSource" : {
                    "uri" : "root-viewmodel.materialinformation",
                    "displayName" : "物料帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialName",
                  "valueField" : "id",
                  "displayType" : "List",
                  "multiSelect" : true,
                  "pageSize" : 20,
                  "pageIndex" : null,
                  "pagination" : null,
                  "dialogTitle" : "",
                  "showMaxButton" : null,
                  "showCloseButton" : null,
                  "resizable" : null,
                  "buttonAlign" : null,
                  "mapFields" : "",
                  "lookupPicking" : "root-viewmodel.dgmomglhcdymx-component-viewmodel.dgmomglhcdymxcomponentviewmodelcheckCurrentRow1",
                  "lookupPicked" : "root-viewmodel.dgmomglhcdymx-component-viewmodel.dgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : false,
                  "clear" : null,
                  "helpId" : "f2eedb8d-2d95-442c-9dca-36bdf701b94a",
                  "expandLevel" : -1,
                  "isRecordSize" : false,
                  "lookupStyle" : "popup",
                  "enableFullTree" : false,
                  "loadTreeDataType" : "default",
                  "isTextArea" : null,
                  "holdPlace" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "titleSourceType" : "static",
                  "enableClear" : true,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "useExtendInfo" : false,
                  "textAlign" : "left",
                  "selectFirstInNav" : false,
                  "loadDataWhenOpen" : true,
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "onlySelectLeaf" : "default",
                  "pageList" : "10,20,30,50",
                  "viewType" : "text",
                  "autoHeight" : false,
                  "showHeader" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "beforeSelectData" : null,
                  "quickSelect" : {
                    "enable" : false,
                    "showItemsCount" : 10,
                    "formatter" : null,
                    "showMore" : true
                  },
                  "useTip" : false,
                  "useFavorite" : true,
                  "enableToSelect" : true,
                  "tabindex" : 0,
                  "extInfoFields" : null,
                  "extInfoFormatter" : null,
                  "customFormatter" : null,
                  "customNavFormatter" : null,
                  "maxHeight" : 500,
                  "autoWidth" : true,
                  "enableContextMenu" : false,
                  "treeToList" : false,
                  "navTreeToList" : false,
                  "showNavigation" : true,
                  "labelAutoOverflow" : false,
                  "showCascadeControl" : true,
                  "linkConfig" : {
                    "enable" : false,
                    "config" : [ ]
                  },
                  "lookupPickingExpression" : null,
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ","
                } ],
                "controlsInline" : false,
                "visible" : true,
                "formAutoIntl" : true,
                "draggable" : false
              }, {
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
                      "selected" : "dgmomglhcdymx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglhcdymx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "焊材代用信息",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglhcdymx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglhcdymx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglhcdymx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglhcdymxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglhcdymx-component-viewmodel.dgmomglhcdymxcomponentviewmodelopenHiddenHelp1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "dgmomglhcdymxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglhcdymx-component-viewmodel.rootviewmodelbatchDelete1",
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
                      "visible" : true,
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "dgmomglhcdymx-tab-page",
                      "titleLength" : 7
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
                  "draggable" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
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
            "mainTitle" : "焊材信息",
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
                "id" : "momUseCode_8bec3ee2_i5yn",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "代用编码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momUseCode",
                  "field" : "8bec3ee2-6517-48bc-bb21-fe024a865067",
                  "fullPath" : "MomUseCode"
                },
                "readonly" : true,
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
                "path" : "momUseCode",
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
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momSubstituteType_af30ab90_rxv1",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "代用类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteType",
                  "field" : "af30ab90-0e06-4c21-bf36-4b7706084be0",
                  "fullPath" : "MomSubstituteType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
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
                "holdPlace" : false,
                "isTextArea" : true,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "idField" : "value",
                "textField" : "name",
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
                "path" : "momSubstituteType",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "showDisabledItem" : true,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "部件名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartPlanld_MomPartPlanld_momPartsDrawingName",
                  "field" : "9bc559b6-a506-480f-a046-64a8754eee56",
                  "fullPath" : "MomPartPlanld.MomPartPlanld_momPartsDrawingName"
                },
                "readonly" : false,
                "require" : {
                  "type" : "Expression",
                  "expressionId" : "9bc559b6-a506-480f-a046-64a8754eee56_require"
                },
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHCDY.momPartPlanld_MomPartPlanld_momPartsDrawingName",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "id",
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
                "mapFields" : "{'id':'momPartPlanld.momPartPlanld','momPartsDrawingName':'momPartPlanld.momPartPlanld_momPartsDrawingName','momPartsDrawingNumber':'momPartPlanld.momPartPlanld_momPartsDrawingNumber','momJobNumber':'momPartPlanld.momPartPlanld_momJobNumber'}",
                "lookupStyle" : "popup",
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
                "path" : "momPartPlanld.momPartPlanld_momPartsDrawingName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartPlanld_MomPartPlanld_momJobNumber",
                  "field" : "7e5ef4e8-2660-4f94-a279-0cf1a3f6fae7",
                  "fullPath" : "MomPartPlanld.MomPartPlanld_momJobNumber"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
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
                "path" : "momPartPlanld.momPartPlanld_momJobNumber",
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
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "部件图号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartPlanld_MomPartPlanld_momPartsDrawingNumber",
                  "field" : "cc26d5c1-23f4-4304-923a-f71b985c0c83",
                  "fullPath" : "MomPartPlanld.MomPartPlanld_momPartsDrawingNumber"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 255,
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
                "path" : "momPartPlanld.momPartPlanld_momPartsDrawingNumber",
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
                "id" : "momTime_75d4f601_3h9s",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "新增时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTime",
                  "field" : "75d4f601-547d-47e1-8015-0be0164d437c",
                  "fullPath" : "MomTime"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "validation" : null,
                "value" : null,
                "editable" : true,
                "dateRange" : false,
                "showTime" : true,
                "showType" : 1,
                "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                "maxValue" : null,
                "minValue" : null,
                "disableDates" : [ ],
                "showWeekNumbers" : false,
                "dateRangeDatesDelimiter" : "~",
                "shortcuts" : [ ],
                "fieldType" : "DateTime",
                "useDefault" : false,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : false,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "path" : "momTime",
                "localizationType" : "DateTime",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "firstDayOfWeek" : "mo",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momNotes_8beebaf5_p06z",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "8beebaf5-a98c-4826-aecc-7a9e80601c45",
                  "fullPath" : "MomNotes"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "maxLength" : 0,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "editType" : "default",
                "dialogWidth" : 500,
                "dialogHeight" : 400,
                "autoHeight" : false,
                "maxHeight" : 500,
                "enableWordCount" : false,
                "countType" : "surplus",
                "onlyShowInDialog" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "useComments" : false,
                "path" : "momNotes",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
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
              },
              "draggable" : false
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
          "id" : "dgmomglhcdymx-component",
          "type" : "Component",
          "viewModel" : "dgmomglhcdymx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglhcdymx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglhcdymx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglhcdymxs",
              "fields" : [ {
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
                  "field" : "12b9f3ec-38f4-4ec8-a14c-956a153cd6f9",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
                    "field" : "12b9f3ec-38f4-4ec8-a14c-956a153cd6f9",
                    "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLHCDYMX.momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode",
                    "displayName" : "物料帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialCode",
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
                  "mapFields" : "{'id':'momSubstituteMateriallD.momSubstituteMateriallD','momMaterialCode':'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode','momMark':'momSubstituteMateriallD.momSubstituteMateriallD_MomMark','momSpecifications':'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications','momMaterialName':'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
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
                  "path" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "f2eedb8d-2d95-442c-9dca-36bdf701b94a",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
                  "field" : "867055c4-b246-4924-85f6-eb56b38931e1",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_9lgi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName",
                    "field" : "867055c4-b246-4924-85f6-eb56b38931e1"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料牌号",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
                  "field" : "34db566c-2f44-44c6-b1a6-c604ffc39132",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_pbac",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomMark",
                    "field" : "34db566c-2f44-44c6-b1a6-c604ffc39132"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momSubstituteMateriallD.momSubstituteMateriallD_MomMark",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料规格",
                "captionTemplate" : null,
                "dataField" : "momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
                  "field" : "62e2d1d2-c35b-4a08-9041-bd2e3179b53f",
                  "fullPath" : "MomSubstituteMateriallD.MomSubstituteMateriallD_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_txc9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications",
                    "field" : "62e2d1d2-c35b-4a08-9041-bd2e3179b53f"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNotes_08ac6116_s66x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "08ac6116-2e0f-4071-b7f2-66271d3b21e6",
                  "fullPath" : "MomNotes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momNotes_08ac6116_4dzq",
                  "type" : "MultiTextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNotes",
                    "field" : "08ac6116-2e0f-4071-b7f2-66271d3b21e6"
                  },
                  "placeHolder" : "",
                  "appearance" : null,
                  "size" : null,
                  "require" : false,
                  "disable" : false,
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 0,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "autoHeight" : false,
                  "path" : "momNotes",
                  "editType" : "default",
                  "dialogWidth" : 500,
                  "dialogHeight" : 400,
                  "maxHeight" : 500,
                  "enableWordCount" : false,
                  "countType" : "surplus",
                  "onlyShowInDialog" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "useComments" : false,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momTime_9cc0c11d_595e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "新增时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTime",
                  "field" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887",
                  "fullPath" : "MomTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTime",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momTime_9cc0c11d_r9v4",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "新增时间",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momTime",
                    "field" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887",
                    "fullPath" : "MomTime"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "validation" : null,
                  "value" : null,
                  "editable" : true,
                  "dateRange" : false,
                  "showTime" : true,
                  "showType" : 1,
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                  "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                  "maxValue" : null,
                  "minValue" : null,
                  "disableDates" : [ ],
                  "showWeekNumbers" : false,
                  "dateRangeDatesDelimiter" : "~",
                  "shortcuts" : [ ],
                  "fieldType" : "DateTime",
                  "useDefault" : false,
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
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "path" : "momTime",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "firstDayOfWeek" : "mo",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "DateTime",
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
              "showAllCheckbox" : false,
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
              "appendRow" : "dgmomglhcdymxAddItem1",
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
              "draggable" : false,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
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
            "host" : "a961b9c4-ed68-4774-b79d-44f6beb2b7b9",
            "handler" : "AddItem"
          }, {
            "host" : "96954d73-a7a2-4bda-8847-f2244e873767",
            "handler" : "RemoveItem"
          }, {
            "host" : "a60eaa30-7463-4a15-bb6a-61abeace168b",
            "handler" : "SaveAndClose"
          }, {
            "host" : "ec094baf-1971-4558-9872-06c3189679bb",
            "handler" : "SaveAndClose"
          }, {
            "host" : "34b7407f-8826-427a-b1fa-ed49b6bb8f4a",
            "handler" : "batchDelete"
          }, {
            "host" : "c6ee98e3-e758-4b1c-9564-c4494db1183e",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-front/metadata/components",
          "name" : "DesignatedWeldingMaterialSubstitution_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "99ece63f-950a-47df-80af-fd52141c8c30",
            "handler" : "addmaterial"
          }, {
            "host" : "0e702d54-a659-42b2-8bd9-60c9dc0fc31a",
            "handler" : "addcomponent"
          }, {
            "host" : "e814db83-aad2-4a27-bdd3-eb5611eea0df",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "2610936e-5747-4dc1-8264-8707324a2a7f",
            "handler" : "mysave"
          } ],
          "code" : "DesignatedWeldingMaterialSubstitution_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Front"
        }, {
          "id" : "43f68561-eae4-4495-b318-d629615523f8",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "BatchEditCommands.webcmd",
          "code" : "BatchEditCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "3ad0457a-4ec2-4f06-9bfc-00b6e5ac88f8",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "4e94e603-f306-4865-b135-5224a462c273",
            "handler" : "checkCurrentRow"
          }, {
            "host" : "42ede394-b4f3-423d-a398-01bd9c2da7df",
            "handler" : "openHiddenHelp"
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
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "9bc559b6-a506-480f-a046-64a8754eee56",
          "expression" : [ {
            "id" : "9bc559b6-a506-480f-a046-64a8754eee56_require",
            "type" : "require",
            "value" : "{\"expr\":\"DGMOMGLHCDY.momSubstituteType==0\",\"sexpr\":\"\"}",
            "message" : ""
          } ]
        }, {
          "fieldId" : "75d4f601-547d-47e1-8015-0be0164d437c",
          "expression" : [ {
            "id" : "75d4f601-547d-47e1-8015-0be0164d437c_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887",
          "expression" : [ {
            "id" : "9cc0c11d-5dd6-4a6a-88bb-17d3fa09c887_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "a1085492-7ec8-46ee-9ed2-263b5676299e",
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
                "id" : "2610936e-5747-4dc1-8264-8707324a2a7f",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存1",
                "handlerName" : "mysave",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}"
                } ],
                "cmpId" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "3c962db1-eacd-48fc-a6b2-8bbd0f095db3",
                "label" : "DesignatedWeldingMaterialSubstitution_frm_Controller",
                "name" : "指定焊材代用_frm_Controller"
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
                "id" : "c6ee98e3-e758-4b1c-9564-c4494db1183e",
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
            "id" : "helpId",
            "viewModelId" : "dgmomglhcdymx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhcdymx-component",
                "viewModelId" : "dgmomglhcdymx-component-viewmodel"
              },
              "command" : {
                "id" : "4e94e603-f306-4865-b135-5224a462c273",
                "label" : "dgmomglhcdymxcomponentviewmodelcheckCurrentRow1",
                "name" : "勾选帮助中当前行1",
                "handlerName" : "checkCurrentRow",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{dgmomglhcdymx-component}",
                  "defaultValue" : null
                }, {
                  "name" : "mapFields",
                  "shownName" : "字段映射",
                  "value" : "{\"id\":\"momSubstituteMateriallD.momSubstituteMateriallD,momSubstituteMateriallD.momSubstituteMateriallD_ID\",\"momMaterialName\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName\",\"momMaterialCode\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode\",\"momMark\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMark\",\"momSpecifications\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications\"}",
                  "defaultValue" : null
                }, {
                  "name" : "primaryKeyValue",
                  "shownName" : "帮助主键字段",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "43f68561-eae4-4495-b318-d629615523f8",
                "label" : "BatchEditCommands",
                "name" : "批量编辑控制器"
              }
            }, {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhcdymx-component",
                "viewModelId" : "dgmomglhcdymx-component-viewmodel"
              },
              "command" : {
                "id" : "3ad0457a-4ec2-4f06-9bfc-00b6e5ac88f8",
                "label" : "dgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
                "name" : "批量新增从表/从从表1",
                "handlerName" : "batchAppendByPathBasedOnHelpSelections",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{dgmomglhcdymx-component}",
                  "defaultValue" : null
                }, {
                  "name" : "mapFields",
                  "shownName" : "字段映射",
                  "value" : "{\"id\":\"momSubstituteMateriallD.momSubstituteMateriallD,momSubstituteMateriallD.momSubstituteMateriallD_ID\",\"momMaterialName\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName\",\"momMaterialCode\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode\",\"momMark\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomMark\",\"momSpecifications\":\"momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "43f68561-eae4-4495-b318-d629615523f8",
                "label" : "BatchEditCommands",
                "name" : "批量编辑控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglhcdymxAddButton",
            "viewModelId" : "dgmomglhcdymx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhcdymx-component",
                "viewModelId" : "dgmomglhcdymx-component-viewmodel"
              },
              "command" : {
                "id" : "42ede394-b4f3-423d-a398-01bd9c2da7df",
                "label" : "dgmomglhcdymxcomponentviewmodelopenHiddenHelp1",
                "name" : "参照帮助批量新增数据1",
                "handlerName" : "openHiddenHelp",
                "params" : [ {
                  "name" : "helpId",
                  "shownName" : "帮助元数据标识",
                  "value" : "helpId"
                } ],
                "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "43f68561-eae4-4495-b318-d629615523f8",
                "label" : "BatchEditCommands",
                "name" : "批量编辑控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglhcdymxRemoveButton",
            "viewModelId" : "dgmomglhcdymx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhcdymx-component",
                "viewModelId" : "dgmomglhcdymx-component-viewmodel"
              },
              "command" : {
                "id" : "34b7407f-8826-427a-b1fa-ed49b6bb8f4a",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomglhcdymx-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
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
            "id" : "dataGrid_dgmomglhcdymx",
            "viewModelId" : "dgmomglhcdymx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhcdymx-component",
                "viewModelId" : "dgmomglhcdymx-component-viewmodel"
              },
              "command" : {
                "id" : "a961b9c4-ed68-4774-b79d-44f6beb2b7b9",
                "label" : "dgmomglhcdymxAddItem1",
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
        "enableServerSideChangeDetection" : false,
        "combineFormMode" : "custom"
      }
    },
    "Id" : "a1085492-7ec8-46ee-9ed2-263b5676299e",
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