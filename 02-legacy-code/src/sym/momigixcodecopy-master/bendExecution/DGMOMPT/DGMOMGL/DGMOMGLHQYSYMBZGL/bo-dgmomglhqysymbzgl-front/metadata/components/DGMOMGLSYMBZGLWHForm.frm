{
  "Header" : {
    "Code" : "DGMOMGLSYMBZGLWHForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
    "CertId" : null,
    "Name" : "班组管理维护表单",
    "FileName" : "DGMOMGLSYMBZGLWHForm.frm",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "20204856-082d-4c1e-afe5-892af299dba2",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "622281c7-1de3-4211-80a2-f7559e2d7bc0",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
      "Code" : "DGMOMGLSYMBZGLWHForm.frm",
      "Name" : "DGMOMGLSYMBZGLWHForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "20204856-082d-4c1e-afe5-892af299dba2",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMBZGLWHForm",
        "code" : "DGMOMGLSYMBZGLWHForm",
        "name" : "班组管理维护表单",
        "caption" : "班组管理维护表单",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-12T10:13:50.210Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "id" : "33f11ec4-03d2-4685-9380-ac5b29e1d06b",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMBZGLWHForm_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "DGMOMGLSYMBZGLWHForm_frm",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "189125bd-0b80-4d1a-adca-839c6f653137",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "originalId" : "189125bd-0b80-4d1a-adca-839c6f653137",
                "label" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "path" : "Version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "14994d0c-812a-461b-ab01-8dddea4f848a",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "originalId" : "14994d0c-812a-461b-ab01-8dddea4f848a",
                "label" : "version",
                "name" : "版本"
              }, {
                "$type" : "ComplexField",
                "path" : "BillStatus",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "path" : "BillStatus.BillState",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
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
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "id" : "c493eb63-0101-468f-ae3f-40c76c0f06b0",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "code" : "BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "label" : "billState",
                    "name" : "状态"
                  } ],
                  "name" : "BillStateC493",
                  "displayName" : "状态"
                },
                "id" : "c493eb63-9004-47c0-9788-6486776da0bd",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "code" : "BillStatus",
                "originalId" : "c493eb63-9004-47c0-9788-6486776da0bd",
                "label" : "billStatus",
                "name" : "状态"
              }, {
                "$type" : "ComplexField",
                "path" : "ProcessInstance",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "ProcessInstance.ProcessInstance",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "7a2e90b0-ad8f-4da3-a430-c8a7f2162135",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "code" : "ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "label" : "processInstance",
                    "name" : "流程实例"
                  } ],
                  "name" : "ProcessInstance7a2e",
                  "displayName" : "流程实例"
                },
                "id" : "7a2e90b0-0b3a-422d-8621-da982147ab8c",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "code" : "ProcessInstance",
                "originalId" : "7a2e90b0-0b3a-422d-8621-da982147ab8c",
                "label" : "processInstance",
                "name" : "流程实例"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomTeamCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "85d0ccf4-1c55-41a1-bd94-b8b1919574e2",
                "bindingField" : "momTeamCode",
                "bindingPath" : "momTeamCode",
                "code" : "MomTeamCode",
                "originalId" : "85d0ccf4-1c55-41a1-bd94-b8b1919574e2",
                "label" : "momTeamCode",
                "name" : "班组编码"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomTeamName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "480aa200-cefe-47ff-98dc-d1cc6e8ccb26",
                "bindingField" : "momTeamName",
                "bindingPath" : "momTeamName",
                "code" : "MomTeamName",
                "originalId" : "480aa200-cefe-47ff-98dc-d1cc6e8ccb26",
                "label" : "momTeamName",
                "name" : "班组名称"
              }, {
                "$type" : "SimpleField",
                "path" : "MomAffFactory",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "id" : "3a530861-7959-4d39-9af4-fd980b4feba4",
                "bindingField" : "momAffFactory",
                "bindingPath" : "momAffFactory",
                "code" : "MomAffFactory",
                "originalId" : "3a530861-7959-4d39-9af4-fd980b4feba4",
                "label" : "momAffFactory",
                "name" : "所属工厂",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                }
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomAffWorkCenter",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "e960214e-f530-49d9-aef3-d1657b9e4f53",
                "bindingField" : "momAffWorkCenter",
                "bindingPath" : "momAffWorkCenter",
                "code" : "MomAffWorkCenter",
                "originalId" : "e960214e-f530-49d9-aef3-d1657b9e4f53",
                "label" : "momAffWorkCenter",
                "name" : "工作中心"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "45bdc791-8e38-4fdf-88bc-0f61ad9a2caf",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "code" : "MomBy1",
                "originalId" : "45bdc791-8e38-4fdf-88bc-0f61ad9a2caf",
                "label" : "momBy1",
                "name" : "备用字段1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "4a0bf4db-0426-4e8e-afaf-c5724afec248",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "code" : "MomBy2",
                "originalId" : "4a0bf4db-0426-4e8e-afaf-c5724afec248",
                "label" : "momBy2",
                "name" : "备用字段2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy3",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "8ae7ab0c-eeaf-44b3-bc5b-70e2d5de5513",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "code" : "MomBy3",
                "originalId" : "8ae7ab0c-eeaf-44b3-bc5b-70e2d5de5513",
                "label" : "momBy3",
                "name" : "备用字段3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "430a3176-0cb9-4659-977a-c0336f9ec1d1",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "code" : "MomBy4",
                "originalId" : "430a3176-0cb9-4659-977a-c0336f9ec1d1",
                "label" : "momBy4",
                "name" : "备用字段4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "61d5cf0a-f219-4d62-a6d3-65feb4515669",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "code" : "MomBy5",
                "originalId" : "61d5cf0a-f219-4d62-a6d3-65feb4515669",
                "label" : "momBy5",
                "name" : "备用字段5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "2499d8d8-7dfa-443a-92df-7459417124aa",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "code" : "MomBy6",
                "originalId" : "2499d8d8-7dfa-443a-92df-7459417124aa",
                "label" : "momBy6",
                "name" : "备用字段6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "56eb306c-1dde-4e4e-89e7-272e042a6cc2",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "code" : "MomBy7",
                "originalId" : "56eb306c-1dde-4e4e-89e7-272e042a6cc2",
                "label" : "momBy7",
                "name" : "备用字段7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "a2cb6c6d-a92d-47fe-86fb-f16de635015e",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "code" : "MomBy8",
                "originalId" : "a2cb6c6d-a92d-47fe-86fb-f16de635015e",
                "label" : "momBy8",
                "name" : "备用字段8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "27dd5060-671d-4425-8ecb-bab497998065",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "code" : "MomBy9",
                "originalId" : "27dd5060-671d-4425-8ecb-bab497998065",
                "label" : "momBy9",
                "name" : "备用字段9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy10",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "72a0ffd2-be12-4215-b0e6-a441b93f5f6c",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "code" : "MomBy10",
                "originalId" : "72a0ffd2-be12-4215-b0e6-a441b93f5f6c",
                "label" : "momBy10",
                "name" : "备用字段10"
              }, {
                "$type" : "ComplexField",
                "path" : "MomCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomCreateEdit.CreatedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "9431516b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "path" : "MomCreateEdit.CreatedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "9431516b-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomCreateEdit.LastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "9431516b-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "path" : "MomCreateEdit.LastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "9431516b-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "name" : "最后修改时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "创建人ID",
                    "id" : "9431516b-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "label" : "createdById",
                    "code" : "CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "最后修改人ID",
                    "id" : "9431516b-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "label" : "lastChangedById",
                    "code" : "LastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById"
                  } ],
                  "name" : "AdministrativeInfo9431",
                  "displayName" : "更新信息"
                },
                "id" : "9431516b-164e-49ce-93e8-8d42a21614bb",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "9431516b-164e-49ce-93e8-8d42a21614bb",
                "label" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "path" : "MomlsAbandon",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "是",
                    "value" : "True"
                  }, {
                    "name" : "否",
                    "value" : "False"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "id" : "3c43a80c-fce2-41fe-9443-cae6ee8a6bb2",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "code" : "MomlsAbandon",
                "originalId" : "3c43a80c-fce2-41fe-9443-cae6ee8a6bb2",
                "label" : "momlsAbandon",
                "name" : "是否弃用(0:否，1: 是)"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "path" : "MomDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "id" : "d8df9603-a91c-4c2e-97af-7a8067e7f8a1",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "d8df9603-a91c-4c2e-97af-7a8067e7f8a1",
                "label" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "Momremarks",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 5200,
                  "name" : "String"
                },
                "id" : "d2c7cc90-56b0-4972-92f6-bdd9330f66ed",
                "bindingField" : "momremarks",
                "bindingPath" : "momremarks",
                "code" : "Momremarks",
                "originalId" : "d2c7cc90-56b0-4972-92f6-bdd9330f66ed",
                "label" : "momremarks",
                "name" : "备注"
              }, {
                "$type" : "ComplexField",
                "id" : "597c01e9-052e-4f3f-9c32-654295d2da5f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomAssociatedFactory",
                    "label" : "momAssociatedFactory",
                    "originalId" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "bindingField" : "momAssociatedFactory",
                    "bindingPath" : "momAssociatedFactory.momAssociatedFactory",
                    "name" : "关联工厂",
                    "path" : "MomAssociatedFactory.MomAssociatedFactory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "d73441f9-fe32-499c-93b8-846fa8db6b5c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momMomAssociatedFactory_ID",
                    "originalId" : "d73441f9-fe32-499c-93b8-846fa8db6b5c",
                    "bindingField" : "momAssociatedFactory_MomMomAssociatedFactory_ID",
                    "bindingPath" : "momAssociatedFactory.momMomAssociatedFactory_ID",
                    "name" : "主键",
                    "path" : "MomAssociatedFactory.MomMomAssociatedFactory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "b4d8532c-9453-40f1-ae58-24a42832236a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomFactoryName",
                    "label" : "momMomAssociatedFactory_MomFactoryName",
                    "originalId" : "b4d8532c-9453-40f1-ae58-24a42832236a",
                    "bindingField" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                    "bindingPath" : "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName",
                    "name" : "工厂名称",
                    "path" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momAssociatedFactory",
                  "displayName" : "工厂管理",
                  "name" : "GCJMSYMGCGLBd7c"
                },
                "code" : "MomAssociatedFactory",
                "label" : "momAssociatedFactory",
                "originalId" : "597c01e9-052e-4f3f-9c32-654295d2da5f",
                "bindingField" : "momAssociatedFactory",
                "bindingPath" : "momAssociatedFactory",
                "name" : "关联工厂",
                "path" : "MomAssociatedFactory"
              }, {
                "$type" : "ComplexField",
                "id" : "104a04d2-0706-4ed3-8db2-be481e26222e",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomAssociatedWorkCenter",
                    "label" : "momAssociatedWorkCenter",
                    "originalId" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "bindingField" : "momAssociatedWorkCenter",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter",
                    "name" : "关联工作中心",
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "de91afdf-3b7f-4bf5-82e1-7b32dadf7598",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomWorkCenterName",
                    "label" : "momAssociatedWorkCenter_MomWorkCenterName",
                    "originalId" : "de91afdf-3b7f-4bf5-82e1-7b32dadf7598",
                    "bindingField" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName",
                    "name" : "工作中心名称",
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "30ee2255-2d82-4c00-b302-1fcf24832970",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momAssociatedWorkCenter_ID",
                    "originalId" : "30ee2255-2d82-4c00-b302-1fcf24832970",
                    "bindingField" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_ID",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter_ID",
                    "name" : "主键",
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_ID"
                  } ],
                  "entities" : [ ],
                  "primary" : "momAssociatedWorkCenter",
                  "displayName" : "工作中心管理",
                  "name" : "GCJMHQYGZZXGL7ace"
                },
                "code" : "MomAssociatedWorkCenter",
                "label" : "momAssociatedWorkCenter",
                "originalId" : "104a04d2-0706-4ed3-8db2-be481e26222e",
                "bindingField" : "momAssociatedWorkCenter",
                "bindingPath" : "momAssociatedWorkCenter",
                "name" : "关联工作中心",
                "path" : "MomAssociatedWorkCenter"
              }, {
                "$type" : "ComplexField",
                "id" : "f0e96e69-58cc-41c3-951f-dcb24be16ab9",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momProductionLine",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine",
                    "code" : "MomProductionLine",
                    "label" : "momProductionLine",
                    "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "originalId" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "bindingPath" : "momProductionLine.momProductionLine",
                    "bindingField" : "momProductionLine",
                    "name" : "关联产线",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_ID",
                    "code" : "ID",
                    "label" : "momProductionLine_ID",
                    "id" : "84d511ed-8154-4a3a-b87b-41906caac389",
                    "originalId" : "84d511ed-8154-4a3a-b87b-41906caac389",
                    "bindingPath" : "momProductionLine.momProductionLine_ID",
                    "bindingField" : "momProductionLine_MomProductionLine_ID",
                    "name" : "主键",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomLineCode",
                    "code" : "MomLineCode",
                    "label" : "momProductionLine_MomLineCode",
                    "id" : "20524dc3-702b-43ad-88ed-8fec0490f003",
                    "originalId" : "20524dc3-702b-43ad-88ed-8fec0490f003",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineCode",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineCode",
                    "name" : "产线编码",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomLineName",
                    "code" : "MomLineName",
                    "label" : "momProductionLine_MomLineName",
                    "id" : "99c9b3b9-ca7f-4306-84eb-60a7a084b9b6",
                    "originalId" : "99c9b3b9-ca7f-4306-84eb-60a7a084b9b6",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineName",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineName",
                    "name" : "产线名称",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomProductionType",
                    "code" : "MomProductionType",
                    "label" : "momProductionLine_MomProductionType",
                    "id" : "72f1544f-2d4f-4d01-90c6-c8e982cbc15b",
                    "originalId" : "72f1544f-2d4f-4d01-90c6-c8e982cbc15b",
                    "bindingPath" : "momProductionLine.momProductionLine_MomProductionType",
                    "bindingField" : "momProductionLine_MomProductionLine_MomProductionType",
                    "name" : "生产类型",
                    "type" : {
                      "$type" : "EnumType",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 255,
                        "name" : "String",
                        "displayName" : "字符串"
                      },
                      "enumValues" : [ {
                        "name" : "连续生产",
                        "value" : "0"
                      }, {
                        "name" : "不连续生产",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomWorkCenterName",
                    "code" : "MomWorkCenterName",
                    "label" : "momProductionLine_MomWorkCenterName",
                    "id" : "fdd7d7fb-2c56-468e-9ad2-3209789ff7ba",
                    "originalId" : "fdd7d7fb-2c56-468e-9ad2-3209789ff7ba",
                    "bindingPath" : "momProductionLine.momProductionLine_MomWorkCenterName",
                    "bindingField" : "momProductionLine_MomProductionLine_MomWorkCenterName",
                    "name" : "工作中心",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  } ],
                  "name" : "DgYjylineManagement7a57",
                  "displayName" : "产线管理"
                },
                "path" : "MomProductionLine",
                "code" : "MomProductionLine",
                "label" : "momProductionLine",
                "bindingPath" : "momProductionLine",
                "bindingField" : "momProductionLine",
                "originalId" : "f0e96e69-58cc-41c3-951f-dcb24be16ab9",
                "name" : "关联产线"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段11（光明用）",
                "id" : "f3008492-6886-4117-a61c-69cb482b9dc9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy11",
                "originalId" : "f3008492-6886-4117-a61c-69cb482b9dc9",
                "label" : "momBy11",
                "code" : "MomBy11",
                "bindingField" : "momBy11",
                "bindingPath" : "momBy11"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段12（光明用）",
                "id" : "6472dbf4-8db2-4b8e-8529-c6dcd6702718",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy12",
                "originalId" : "6472dbf4-8db2-4b8e-8529-c6dcd6702718",
                "label" : "momBy12",
                "code" : "MomBy12",
                "bindingField" : "momBy12",
                "bindingPath" : "momBy12"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段13（光明用）",
                "id" : "1e506a05-862c-4add-bcb4-f29472d1657c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy13",
                "originalId" : "1e506a05-862c-4add-bcb4-f29472d1657c",
                "label" : "momBy13",
                "code" : "MomBy13",
                "bindingField" : "momBy13",
                "bindingPath" : "momBy13"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段14（光明用）",
                "id" : "86a0520a-8c97-4060-96b3-00fe38010882",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy14",
                "originalId" : "86a0520a-8c97-4060-96b3-00fe38010882",
                "label" : "momBy14",
                "code" : "MomBy14",
                "bindingField" : "momBy14",
                "bindingPath" : "momBy14"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段15（光明用）",
                "id" : "89c30533-1a52-44d7-8dc7-1220cecc3bde",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy15",
                "originalId" : "89c30533-1a52-44d7-8dc7-1220cecc3bde",
                "label" : "momBy15",
                "code" : "MomBy15",
                "bindingField" : "momBy15",
                "bindingPath" : "momBy15"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "车间编码",
                "id" : "fd62e8f9-b306-44fd-ab9d-6531ad2d83af",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "A102",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "A102_2",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "WorkshopCode",
                "originalId" : "fd62e8f9-b306-44fd-ab9d-6531ad2d83af",
                "label" : "workshopCode",
                "code" : "WorkshopCode",
                "bindingField" : "workshopCode",
                "bindingPath" : "workshopCode"
              } ],
              "primary" : "id",
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "1df5fdde-ff1c-4b82-a85f-272feeb64060",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "code" : "ID",
                    "originalId" : "1df5fdde-ff1c-4b82-a85f-272feeb64060",
                    "label" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "ParentID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "fcca60a4-079a-4bdd-accc-6f73a2f37ffb",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "code" : "ParentID",
                    "originalId" : "fcca60a4-079a-4bdd-accc-6f73a2f37ffb",
                    "label" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomUserCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "e57971f7-7ca9-4b72-8c25-b3cdcc18e994",
                    "bindingField" : "momUserCode",
                    "bindingPath" : "momUserCode",
                    "code" : "MomUserCode",
                    "originalId" : "e57971f7-7ca9-4b72-8c25-b3cdcc18e994",
                    "label" : "momUserCode",
                    "name" : "用户编码"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomUserName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "06e1541d-7980-4d36-8253-02fb746eab30",
                    "bindingField" : "momUserName",
                    "bindingPath" : "momUserName",
                    "code" : "MomUserName",
                    "originalId" : "06e1541d-7980-4d36-8253-02fb746eab30",
                    "label" : "momUserName",
                    "name" : "用户名称"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomPostName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 500,
                      "name" : "String"
                    },
                    "id" : "bdfb97ca-db68-4b63-86d3-e9ca75d0637d",
                    "bindingField" : "momPostName",
                    "bindingPath" : "momPostName",
                    "code" : "MomPostName",
                    "originalId" : "bdfb97ca-db68-4b63-86d3-e9ca75d0637d",
                    "label" : "momPostName",
                    "name" : "岗位名称"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "10bbc235-f928-4749-b758-15903510add0",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "code" : "MomBy1",
                    "originalId" : "10bbc235-f928-4749-b758-15903510add0",
                    "label" : "momBy1",
                    "name" : "备用字段1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "058711b7-57a1-45bb-953a-c8f3c8b06a29",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "code" : "MomBy2",
                    "originalId" : "058711b7-57a1-45bb-953a-c8f3c8b06a29",
                    "label" : "momBy2",
                    "name" : "备用字段2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "cddd94a0-a768-4a71-a0bb-e7335576d0d6",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "code" : "MomBy3",
                    "originalId" : "cddd94a0-a768-4a71-a0bb-e7335576d0d6",
                    "label" : "momBy3",
                    "name" : "备用字段3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "e52b4219-c6b7-4b0d-8932-6e5c7ecded76",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "code" : "MomBy4",
                    "originalId" : "e52b4219-c6b7-4b0d-8932-6e5c7ecded76",
                    "label" : "momBy4",
                    "name" : "备用字段4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "5fdcd27e-a6fb-48f2-b9a3-c02ae2149b5d",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "code" : "MomBy5",
                    "originalId" : "5fdcd27e-a6fb-48f2-b9a3-c02ae2149b5d",
                    "label" : "momBy5",
                    "name" : "备用字段5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "01535021-70f8-4a4c-95ce-32ef6c5c5b20",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "code" : "MomBy6",
                    "originalId" : "01535021-70f8-4a4c-95ce-32ef6c5c5b20",
                    "label" : "momBy6",
                    "name" : "备用字段6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ba5623ff-513a-49b4-bd5b-e3662256f062",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "code" : "MomBy7",
                    "originalId" : "ba5623ff-513a-49b4-bd5b-e3662256f062",
                    "label" : "momBy7",
                    "name" : "备用字段7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "888a60cb-35aa-49e6-9329-c0f6a0522395",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "code" : "MomBy8",
                    "originalId" : "888a60cb-35aa-49e6-9329-c0f6a0522395",
                    "label" : "momBy8",
                    "name" : "备用字段8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "66adf13b-8dd0-4698-9240-dd4a88bede99",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "code" : "MomBy9",
                    "originalId" : "66adf13b-8dd0-4698-9240-dd4a88bede99",
                    "label" : "momBy9",
                    "name" : "备用字段9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy10",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "3c5a8501-5f22-4389-89fd-2201bd2e0945",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "code" : "MomBy10",
                    "originalId" : "3c5a8501-5f22-4389-89fd-2201bd2e0945",
                    "label" : "momBy10",
                    "name" : "备用字段10"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomCreateEdit",
                    "type" : {
                      "$type" : "ObjectType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "path" : "MomCreateEdit.CreatedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "id" : "db517c3f-cbd0-415b-b9b5-2dd85c02e3d8",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "code" : "CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "name" : "创建人"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "path" : "MomCreateEdit.CreatedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "id" : "db517c3f-1961-459e-8e08-c613ea144d1c",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "code" : "CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "path" : "MomCreateEdit.LastChangedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "id" : "db517c3f-db7d-4441-a911-2d11ca7e8a44",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "code" : "LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "name" : "最后修改人"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "path" : "MomCreateEdit.LastChangedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "id" : "db517c3f-495b-4f29-a8fa-30644dd72fe6",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "code" : "LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "name" : "最后修改时间"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "创建人ID",
                        "id" : "db517c3f-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                        "label" : "createdById",
                        "code" : "CreatedById",
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "最后修改人ID",
                        "id" : "db517c3f-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                        "label" : "lastChangedById",
                        "code" : "LastChangedById",
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById"
                      } ],
                      "name" : "AdministrativeInfoDb51",
                      "displayName" : "更新信息"
                    },
                    "id" : "db517c3f-328b-4cff-ba76-20c11bab7d15",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "originalId" : "db517c3f-328b-4cff-ba76-20c11bab7d15",
                    "label" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomlsAbandon",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "3a903f8e-6bff-4b24-8fb4-a598b0a7af33",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "code" : "MomlsAbandon",
                    "originalId" : "3a903f8e-6bff-4b24-8fb4-a598b0a7af33",
                    "label" : "momlsAbandon",
                    "name" : "是否弃用(0:否，1: 是)"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "path" : "MomDataState",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "id" : "b3c0060d-13fb-407f-a970-b4e65dc39db5",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "code" : "MomDataState",
                    "originalId" : "b3c0060d-13fb-407f-a970-b4e65dc39db5",
                    "label" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "用户表id",
                    "id" : "262ed51d-ab29-4308-aa12-099115c417d0",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "name" : "用户表id",
                        "id" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID",
                        "label" : "momEmployeeID",
                        "code" : "MomEmployeeID",
                        "originalId" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235",
                        "bindingField" : "momEmployeeID",
                        "bindingPath" : "momEmployeeID.momEmployeeID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "name" : "名称",
                        "id" : "2ee3bd4b-0585-4bec-a531-13fb447900da",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_Name",
                        "label" : "momEmployeeID_Name",
                        "code" : "Name",
                        "originalId" : "2ee3bd4b-0585-4bec-a531-13fb447900da",
                        "bindingField" : "momEmployeeID_MomEmployeeID_Name",
                        "bindingPath" : "momEmployeeID.momEmployeeID_Name"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "name" : "编号",
                        "id" : "8cd0a7f0-8c44-4349-9e04-a7abb5d16fda",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_Code",
                        "label" : "momEmployeeID_Code",
                        "code" : "Code",
                        "originalId" : "8cd0a7f0-8c44-4349-9e04-a7abb5d16fda",
                        "bindingField" : "momEmployeeID_MomEmployeeID_Code",
                        "bindingPath" : "momEmployeeID.momEmployeeID_Code"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "name" : "隶属单位",
                        "id" : "bbe807d4-8547-4d2e-9b8e-a529c97896b6",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_OrgIdPath",
                        "label" : "momEmployeeID_OrgIdPath",
                        "code" : "OrgIdPath",
                        "originalId" : "bbe807d4-8547-4d2e-9b8e-a529c97896b6",
                        "bindingField" : "momEmployeeID_MomEmployeeID_OrgIdPath",
                        "bindingPath" : "momEmployeeID.momEmployeeID_OrgIdPath"
                      } ],
                      "primary" : "momEmployeeID",
                      "entities" : [ ],
                      "name" : "GspUser0d7c",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeID",
                    "label" : "momEmployeeID",
                    "code" : "MomEmployeeID",
                    "originalId" : "262ed51d-ab29-4308-aa12-099115c417d0",
                    "bindingField" : "momEmployeeID",
                    "bindingPath" : "momEmployeeID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "name" : "是否班组长",
                    "id" : "2e8c4b1d-fea3-4a36-99db-b15ec926cc29",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomIsTeamLeader",
                    "originalId" : "2e8c4b1d-fea3-4a36-99db-b15ec926cc29",
                    "label" : "momIsTeamLeader",
                    "code" : "MomIsTeamLeader",
                    "bindingField" : "momIsTeamLeader",
                    "bindingPath" : "momIsTeamLeader"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "name" : "是否作业长",
                    "id" : "794ee07a-43d9-4307-b67c-6d00a2116357",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomIsForman",
                    "originalId" : "794ee07a-43d9-4307-b67c-6d00a2116357",
                    "label" : "momIsForman",
                    "code" : "MomIsForman",
                    "bindingField" : "momIsForman",
                    "bindingPath" : "momIsForman"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "关联用户",
                  "name" : "AboutUsers"
                },
                "id" : "f52c2a72-f443-4a8d-829c-1b886461f058",
                "code" : "AboutUsers",
                "label" : "aboutUserss",
                "name" : "关联用户"
              } ],
              "displayName" : "班组管理",
              "name" : "DGMOMGLHQYBZGL"
            },
            "id" : "7fcd26f2-2498-424f-9b02-d3c9ac988d8f",
            "code" : "DGMOMGLHQYBZGL",
            "label" : "dgmomglhqybzgls",
            "name" : "班组管理"
          } ],
          "name" : "班组管理维护表单_frm",
          "eapiId" : "8ee82fa4-8d17-439e-b595-e910753233c3",
          "eapiCode" : "DGMOMGLSYMBZGLWHForm_frm",
          "eapiName" : "班组管理维护表单_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMBZGLWHForm_state_machine",
          "name" : "班组管理维护表单_frm",
          "uri" : "12e17c67-bf17-4840-aa42-d948cb130c2d",
          "code" : "DGMOMGLSYMBZGLWHForm_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组管理",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMBZGLWHForm_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "加载",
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
            "name" : "加载并新增",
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
            "name" : "加载并查看",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/root-component/id}",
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
            "name" : "加载并编辑",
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
            "name" : "新增数据",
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
            "name" : "编辑数据",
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
            "name" : "保存数据",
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
            "name" : "ChangeItem",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/root-component/id}",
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
            "name" : "ChangeItem2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/root-component/id}",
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
            "id" : "b16695b6-f4da-439e-ba71-0c2fc512c3f3",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c44a816b-213c-4023-9a2a-9d205f41ac0e",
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
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "21910576-50ea-410c-a670-90d14d521856",
            "code" : "momAffFactory",
            "name" : "momAffFactory",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "b6123bdb-b42d-46da-a309-01afabc6bf80",
            "code" : "momWorkCenterId",
            "name" : "momWorkCenterId",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "班组管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "85d0ccf4-1c55-41a1-bd94-b8b1919574e2",
            "fieldName" : "momTeamCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "length" : 20
              }
            }
          }, {
            "type" : "Form",
            "id" : "480aa200-cefe-47ff-98dc-d1cc6e8ccb26",
            "fieldName" : "momTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "length" : 20
              }
            }
          }, {
            "type" : "Form",
            "id" : "b4d8532c-9453-40f1-ae58-24a42832236a",
            "fieldName" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYBZGL.momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "工厂名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "de91afdf-3b7f-4bf5-82e1-7b32dadf7598",
            "fieldName" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYBZGL.momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                  "displayName" : "工作中心帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWorkCenterName",
                "displayType" : "List",
                "mapFields" : "{'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'}",
                "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99"
              },
              "name" : "工作中心名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "99c9b3b9-ca7f-4306-84eb-60a7a084b9b6",
            "fieldName" : "momProductionLine_MomProductionLine_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYBZGL.momProductionLine_MomProductionLine_MomLineName",
                  "displayName" : "产线管理帮助sym",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momLineName",
                "displayType" : "List",
                "mapFields" : "{'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'}",
                "helpId" : "813ea0ad-51b1-4980-8a65-684029888894"
              },
              "name" : "产线名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "fd62e8f9-b306-44fd-ab9d-6531ad2d83af",
            "fieldName" : "workshopCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "a5eb38f5-9b82-457f-b384-b1c4d13941bd",
            "code" : "basicformviewmodelmomAffFactoryBeforeHelp1",
            "name" : "momAffFactoryBeforeHelp1",
            "params" : [ ],
            "handlerName" : "momAffFactoryBeforeHelp",
            "cmpId" : "589c0390-8d84-4d50-a62d-7600fb96f64f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "dfb52745-5aa9-435f-96f1-3a7a0f1268dd",
            "code" : "momAffFactoryClear",
            "name" : "所属工厂清除事件",
            "params" : [ ],
            "handlerName" : "momAffFactoryClear",
            "cmpId" : "589c0390-8d84-4d50-a62d-7600fb96f64f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ff898add-16be-4434-8448-61b266b43b29",
            "code" : "basicformviewmodelmomProductionLineMomProductionLineMomLineNameLookupPicking1",
            "name" : "产线名称帮助前事件1",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{root-component}/momAssociatedWorkCenter/momAssociatedWorkCenter}",
              "defaultValue" : null
            } ],
            "handlerName" : "momProductionLineMomProductionLineMomLineNameLookupPicking",
            "cmpId" : "589c0390-8d84-4d50-a62d-7600fb96f64f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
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
              "class" : "f-page f-page-card  f-page-is-midcard"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-layout",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-layout"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block",
                  "style" : "width:100%;"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'班组管理维护表单'}}</h4>"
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
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "footer-buttons",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-btn-wrapper d-block"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "button-save",
                    "type" : "Button",
                    "text" : "保存",
                    "appearance" : {
                      "class" : "btn btn-primary btn-lg btn-px"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelSaveAndClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button",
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
                    },
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-primary btn-lg btn-px"
                    },
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button",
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
                    },
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "draggable" : false,
                "isLikeCardContainer" : false,
                "inlineStyle" : null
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
          "componentType" : "form-col-2",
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
            "mainTitle" : "填报信息",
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
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momTeamCode_85d0ccf4_aqf2",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "班组编码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamCode",
                  "field" : "85d0ccf4-1c55-41a1-bd94-b8b1919574e2",
                  "fullPath" : "MomTeamCode"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 20,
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
                "path" : "momTeamCode",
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
                "id" : "momTeamName_480aa200_a2jj",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "班组名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamName",
                  "field" : "480aa200-cefe-47ff-98dc-d1cc6e8ccb26",
                  "fullPath" : "MomTeamName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 20,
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
                "path" : "momTeamName",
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
                "id" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工厂名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                  "field" : "b4d8532c-9453-40f1-ae58-24a42832236a",
                  "fullPath" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYBZGL.momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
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
                "mapFields" : "{'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : "basicformviewmodelmomAffFactoryBeforeHelp1",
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
                "path" : "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工作中心名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                  "field" : "de91afdf-3b7f-4bf5-82e1-7b32dadf7598",
                  "fullPath" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYBZGL.momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                  "displayName" : "工作中心帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momWorkCenterName",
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
                "mapFields" : "{'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'}",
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
                "path" : "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "产线名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionLine_MomProductionLine_MomLineName",
                  "field" : "99c9b3b9-ca7f-4306-84eb-60a7a084b9b6",
                  "fullPath" : "MomProductionLine.MomProductionLine_MomLineName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYBZGL.momProductionLine_MomProductionLine_MomLineName",
                  "displayName" : "产线管理帮助sym",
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
                "mapFields" : "{'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'}",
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
                "path" : "momProductionLine.momProductionLine_MomLineName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "813ea0ad-51b1-4980-8a65-684029888894",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "workshopCode_fd62e8f9_1ulq",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "车间编码",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "workshopCode",
                  "field" : "fd62e8f9-b306-44fd-ab9d-6531ad2d83af",
                  "fullPath" : "WorkshopCode"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "A102",
                  "value" : "0"
                }, {
                  "disabled" : false,
                  "name" : "A102_2",
                  "value" : "1"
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
                "showDisabledItem" : true,
                "path" : "workshopCode",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false,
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
            "host" : "b16695b6-f4da-439e-ba71-0c2fc512c3f3",
            "handler" : "Close"
          }, {
            "host" : "c44a816b-213c-4023-9a2a-9d205f41ac0e",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "589c0390-8d84-4d50-a62d-7600fb96f64f",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLSYMBZGLWHForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "f27c1e21-d0d9-40f0-a62a-7e774a8b9dd4",
            "handler" : "momAffFactoryBeforeHelp"
          }, {
            "host" : "9846395a-55f7-4987-9155-8cdd07980aff",
            "handler" : "momAffFactoryBeforeHelp"
          }, {
            "host" : "dfb52745-5aa9-435f-96f1-3a7a0f1268dd",
            "handler" : "momAffFactoryClear"
          }, {
            "host" : "a5eb38f5-9b82-457f-b384-b1c4d13941bd",
            "handler" : "momAffFactoryBeforeHelp"
          }, {
            "host" : "ff898add-16be-4434-8448-61b266b43b29",
            "handler" : "momProductionLineMomProductionLineMomLineNameLookupPicking"
          } ],
          "code" : "DGMOMGLSYMBZGLWHForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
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
            "code" : "SaveClick",
            "name" : "维护点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "20204856-082d-4c1e-afe5-892af299dba2",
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
                "name" : "新增数据",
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
                "name" : "编辑数据",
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
                "id" : "c44a816b-213c-4023-9a2a-9d205f41ac0e",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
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
                "id" : "b16695b6-f4da-439e-ba71-0c2fc512c3f3",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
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
                "name" : "加载",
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
            "id" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "a5eb38f5-9b82-457f-b384-b1c4d13941bd",
                "label" : "basicformviewmodelmomAffFactoryBeforeHelp1",
                "name" : "momAffFactoryBeforeHelp1",
                "handlerName" : "momAffFactoryBeforeHelp",
                "params" : [ ],
                "cmpId" : "589c0390-8d84-4d50-a62d-7600fb96f64f",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "589c0390-8d84-4d50-a62d-7600fb96f64f",
                "label" : "DGMOMGLSYMBZGLWHForm_frm_Controller",
                "name" : "班组管理维护表单_frm_Controller"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}