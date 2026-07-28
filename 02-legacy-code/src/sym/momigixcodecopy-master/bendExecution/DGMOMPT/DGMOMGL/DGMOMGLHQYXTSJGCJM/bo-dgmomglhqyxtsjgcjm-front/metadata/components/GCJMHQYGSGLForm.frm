{
  "Header" : {
    "Code" : "GCJMHQYGSGLForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
    "CertId" : null,
    "Name" : "公司管理",
    "FileName" : "GCJMHQYGSGLForm.frm",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "cd75046e-4bdb-4ffe-8fa1-b3168d339a2e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "6e5931f0-2e5c-4f03-aaa2-44cd5679a03f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
      "Code" : "GCJMHQYGSGLForm.frm",
      "Name" : "GCJMHQYGSGLForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "cd75046e-4bdb-4ffe-8fa1-b3168d339a2e",
    "Contents" : {
      "module" : {
        "id" : "GCJMHQYGSGLForm",
        "code" : "GCJMHQYGSGLForm",
        "name" : "公司管理",
        "caption" : "公司管理",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-07T03:53:37.170Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "name" : "公司管理_frm",
          "id" : "94a07642-8105-4b8c-97a2-b74d1ad422e4",
          "entities" : [ {
            "name" : "公司管理",
            "id" : "9bc56cb5-de6b-4e8a-a7bd-42c6e6c82119",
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
                "id" : "2ab8c6bf-f945-4b27-9883-bcda8731a34f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "originalId" : "2ab8c6bf-f945-4b27-9883-bcda8731a34f",
                "code" : "ID"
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
                "id" : "c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "originalId" : "c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e",
                "code" : "Version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "0c47304d-d3d6-4dbc-b7e1-fd8f35b063c8",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState0c47",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "name" : "状态",
                    "id" : "0c47304d-0101-468f-ae3f-40c76c0f06b0",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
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
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "BillStatus.BillState",
                    "label" : "billState",
                    "bindingPath" : "billStatus.billState",
                    "bindingField" : "billStatus_BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "code" : "BillState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "label" : "billStatus",
                "bindingPath" : "billStatus",
                "bindingField" : "billStatus",
                "originalId" : "0c47304d-d3d6-4dbc-b7e1-fd8f35b063c8",
                "code" : "BillStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "0365eccb-12ad-4d7a-b0e9-7548130b808e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance0365",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "流程实例",
                    "id" : "0365eccb-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "label" : "processInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "code" : "ProcessInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "label" : "processInstance",
                "bindingPath" : "processInstance",
                "bindingField" : "processInstance",
                "originalId" : "0365eccb-12ad-4d7a-b0e9-7548130b808e",
                "code" : "ProcessInstance"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "序号",
                "id" : "df5659c6-73d0-4ec0-ba54-18f6160315a0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSerialNumber",
                "label" : "momSerialNumber",
                "bindingPath" : "momSerialNumber",
                "bindingField" : "momSerialNumber",
                "originalId" : "df5659c6-73d0-4ec0-ba54-18f6160315a0",
                "code" : "MomSerialNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "公司编码",
                "id" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCompanyCode",
                "label" : "momCompanyCode",
                "bindingPath" : "momCompanyCode",
                "bindingField" : "momCompanyCode",
                "originalId" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                "code" : "MomCompanyCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "公司名称",
                "id" : "778f70fd-2949-4f98-852e-53e339d5c396",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCompanyName",
                "label" : "momCompanyName",
                "bindingPath" : "momCompanyName",
                "bindingField" : "momCompanyName",
                "originalId" : "778f70fd-2949-4f98-852e-53e339d5c396",
                "code" : "MomCompanyName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "公司地址",
                "id" : "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCompanyAddress",
                "label" : "momCompanyAddress",
                "bindingPath" : "momCompanyAddress",
                "bindingField" : "momCompanyAddress",
                "originalId" : "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
                "code" : "MomCompanyAddress"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "公司电话",
                "id" : "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCompanyTel",
                "label" : "momCompanyTel",
                "bindingPath" : "momCompanyTel",
                "bindingField" : "momCompanyTel",
                "originalId" : "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
                "code" : "MomCompanyTel"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "公司类型",
                "id" : "09e4e668-92f8-437c-94c3-27e2b23a7c46",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "核心公司",
                    "value" : "0"
                  }, {
                    "name" : "外委公司",
                    "value" : "1"
                  }, {
                    "name" : "外协公司",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 255,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomCompanyType",
                "label" : "momCompanyType",
                "bindingPath" : "momCompanyType",
                "bindingField" : "momCompanyType",
                "originalId" : "09e4e668-92f8-437c-94c3-27e2b23a7c46",
                "code" : "MomCompanyType"
              }, {
                "$type" : "ComplexField",
                "name" : "创建人&更新人&更新数据",
                "id" : "f9f5a9bf-2232-4d6d-9773-d278acb777bc",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoF9F5",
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
                    "id" : "f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreate.CreatedBy",
                    "label" : "createdBy",
                    "bindingPath" : "momCreate.createdBy",
                    "bindingField" : "momCreate_CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy"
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
                    "id" : "f9f5a9bf-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreate.CreatedOn",
                    "label" : "createdOn",
                    "bindingPath" : "momCreate.createdOn",
                    "bindingField" : "momCreate_CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn"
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
                    "id" : "f9f5a9bf-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreate.LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingPath" : "momCreate.lastChangedBy",
                    "bindingField" : "momCreate_LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy"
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
                    "id" : "f9f5a9bf-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreate.LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingPath" : "momCreate.lastChangedOn",
                    "bindingField" : "momCreate_LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreate",
                "label" : "momCreate",
                "bindingPath" : "momCreate",
                "bindingField" : "momCreate",
                "originalId" : "f9f5a9bf-2232-4d6d-9773-d278acb777bc",
                "code" : "MomCreate"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用1",
                "id" : "9c3fb4e9-8894-4109-83b5-671208422f81",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "label" : "momBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1",
                "originalId" : "9c3fb4e9-8894-4109-83b5-671208422f81",
                "code" : "MomBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "readonly" : false,
                "name" : "备用2",
                "id" : "6bfd7c90-3814-40b8-b12a-5a6bfc0380e8",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomBy2",
                "label" : "momBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2",
                "originalId" : "6bfd7c90-3814-40b8-b12a-5a6bfc0380e8",
                "code" : "MomBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备注",
                "id" : "5150d027-0595-434c-8cb9-33f6b06049f2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 2000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Momremarks",
                "label" : "momremarks",
                "bindingPath" : "momremarks",
                "bindingField" : "momremarks",
                "originalId" : "5150d027-0595-434c-8cb9-33f6b06049f2",
                "code" : "Momremarks"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "是否弃用(0否,1是)",
                "id" : "fa8182ea-f4d5-43f3-8cad-d57a18815bd8",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "Flase"
                  }, {
                    "name" : "是",
                    "value" : "True"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomIsAbandom",
                "label" : "momIsAbandom",
                "bindingPath" : "momIsAbandom",
                "bindingField" : "momIsAbandom",
                "originalId" : "fa8182ea-f4d5-43f3-8cad-d57a18815bd8",
                "code" : "MomIsAbandom"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "name" : "数据状态(0有效1无效)",
                "id" : "324a4a83-f030-4bd4-8290-1ecda3bb6327",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "originalId" : "324a4a83-f030-4bd4-8290-1ecda3bb6327",
                "code" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "逻辑删除状态",
                "id" : "eeaccb1c-6936-4716-83dd-75a86a4fec8c",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataStatus",
                "label" : "momDataStatus",
                "code" : "MomDataStatus",
                "originalId" : "eeaccb1c-6936-4716-83dd-75a86a4fec8c",
                "bindingPath" : "momDataStatus",
                "bindingField" : "momDataStatus"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "GCJMHQYGSGL",
              "displayName" : "公司管理"
            },
            "label" : "gcjmhqygsgls",
            "code" : "GCJMHQYGSGL"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GCJMHQYGSGLForm_frm",
          "variables" : [ ],
          "code" : "GCJMHQYGSGLForm_frm",
          "eapiId" : "af53239a-8ac0-4d1e-afad-0a7d599352e4",
          "eapiCode" : "GCJMHQYGSGLForm_frm",
          "eapiName" : "公司管理_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GCJMHQYGSGLForm_state_machine",
          "name" : "公司管理_frm",
          "uri" : "5955189c-eacb-4348-9294-95e911abf907",
          "code" : "GCJMHQYGSGLForm_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "公司管理",
          "fields" : [ ],
          "stateMachine" : "GCJMHQYGSGLForm_state_machine",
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
              "value" : "rootviewmodelLoad1",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}",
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
            "isInvalid" : false
          }, {
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/data-grid-component/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "",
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
            "isInvalid" : false
          }, {
            "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "code" : "cancelSubmitWithDataId1",
            "name" : "取消提交",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/data-grid-component/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "cancelSubmitWithDataId",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a80b33e2-6e37-4994-9bff-0c614c551251",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"公司管理新增\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_9626",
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
            "id" : "a9e8a44a-be44-41f5-b608-a3c1b02260c1",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"公司管理编辑\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_9626",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/data-grid-component/id}\",\"action\":\"LoadAndEdit1\"}",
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
            "id" : "dc564d1e-b43f-4799-a369-e992f7957a65",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"公司管理查看\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_9626",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/data-grid-component/id}\",\"action\":\"LoadAndView1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "863429ce-4f41-46b0-b7c5-4de5aa7400e8",
            "code" : "rootviewmodelconnectPages1",
            "name" : "关联页面1",
            "params" : [ ],
            "handlerName" : "connectPages",
            "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "02aef5a9-35d6-4c72-926f-f46da9331b9e",
            "code" : "rootviewmodeldelete1",
            "name" : "逻辑删除1",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{UISTATE~/data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "momCompanyName",
              "shownName" : "momCompanyName",
              "value" : null,
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "数据刷新命令名称",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "数据刷新命令对应的FrameId",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "delete",
            "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "bbdd97c6-ac08-4515-944e-057d1c3bcebb",
            "code" : "rootviewmodelLoad1",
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
            "id" : "1df00887-5a31-4774-b780-aad43d2633d6",
            "code" : "rootviewmodelmethod11",
            "name" : "方法11",
            "params" : [ {
              "name" : "loadCmdName",
              "shownName" : "数据刷新命令名称",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "数据刷新命令对应的FrameId",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "method1",
            "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "65fbd1c4-2c44-401d-9f8d-752643ca1868",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义修改查看1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "559ff2a4-51bf-406b-9c36-98a66e5a82af",
            "code" : "rootviewmodelmymethod2",
            "name" : "自定义修改查看2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog3",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "6fb9fd10-c686-4a2b-94e7-cbda9d23851e",
            "code" : "rootviewmodelmymethod3",
            "name" : "自定义删除",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodeldelete1",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
            "shortcut" : { },
            "extensions" : [ ],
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
          }, {
            "id" : "3e8e1bfd-c420-4c7a-a91e-48791b794e18",
            "code" : "rowids",
            "name" : "行ids",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "342d6a00-e130-4287-8a39-ee5e9df28d7a",
            "code" : "delIds",
            "name" : "delIds",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "公司管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
            "fieldName" : "momCompanyCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "778f70fd-2949-4f98-852e-53e339d5c396",
            "fieldName" : "momCompanyName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
            "fieldName" : "momCompanyAddress",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
            "fieldName" : "momCompanyTel",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "09e4e668-92f8-437c-94c3-27e2b23a7c46",
            "fieldName" : "momCompanyType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreate_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f9f5a9bf-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreate_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f9f5a9bf-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreate_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f9f5a9bf-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreate_LastChangedOn",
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
                  "id" : "2ab8c6bf-f945-4b27-9883-bcda8731a34f",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "2ab8c6bf-f945-4b27-9883-bcda8731a34f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "0c47304d-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "状态",
                  "control" : {
                    "id" : "0c47304d-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null
                  }
                }, {
                  "id" : "0365eccb-ad8f-4da3-a430-c8a7f2162135",
                  "labelCode" : "ProcessInstance.ProcessInstance",
                  "code" : "ProcessInstance",
                  "name" : "流程实例",
                  "control" : {
                    "id" : "0365eccb-ad8f-4da3-a430-c8a7f2162135",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "df5659c6-73d0-4ec0-ba54-18f6160315a0",
                  "labelCode" : "MomSerialNumber",
                  "code" : "MomSerialNumber",
                  "name" : "序号",
                  "control" : {
                    "id" : "df5659c6-73d0-4ec0-ba54-18f6160315a0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                  "labelCode" : "MomCompanyCode",
                  "code" : "MomCompanyCode",
                  "name" : "公司编码",
                  "control" : {
                    "id" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "778f70fd-2949-4f98-852e-53e339d5c396",
                  "labelCode" : "MomCompanyName",
                  "code" : "MomCompanyName",
                  "name" : "公司名称",
                  "control" : {
                    "id" : "778f70fd-2949-4f98-852e-53e339d5c396",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
                  "labelCode" : "MomCompanyAddress",
                  "code" : "MomCompanyAddress",
                  "name" : "公司地址",
                  "control" : {
                    "id" : "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
                  "labelCode" : "MomCompanyTel",
                  "code" : "MomCompanyTel",
                  "name" : "公司电话",
                  "control" : {
                    "id" : "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "09e4e668-92f8-437c-94c3-27e2b23a7c46",
                  "labelCode" : "MomCompanyType",
                  "code" : "MomCompanyType",
                  "name" : "公司类型",
                  "control" : {
                    "id" : "09e4e668-92f8-437c-94c3-27e2b23a7c46",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "核心公司",
                      "value" : "0"
                    }, {
                      "name" : "外委公司",
                      "value" : "1"
                    }, {
                      "name" : "外协公司",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null
                  }
                }, {
                  "id" : "f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreate.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f9f5a9bf-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreate.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "f9f5a9bf-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "f9f5a9bf-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreate.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "f9f5a9bf-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f9f5a9bf-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreate.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "f9f5a9bf-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "9c3fb4e9-8894-4109-83b5-671208422f81",
                  "labelCode" : "MomBy1",
                  "code" : "MomBy1",
                  "name" : "备用1",
                  "control" : {
                    "id" : "9c3fb4e9-8894-4109-83b5-671208422f81",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                  "labelCode" : "MomCompanyCode",
                  "code" : "MomCompanyCode",
                  "name" : "公司编码",
                  "control" : {
                    "id" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "778f70fd-2949-4f98-852e-53e339d5c396",
                  "labelCode" : "MomCompanyName",
                  "code" : "MomCompanyName",
                  "name" : "公司名称",
                  "control" : {
                    "id" : "778f70fd-2949-4f98-852e-53e339d5c396",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "GCJMHQYGSGLForm",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'公司管理'}}</h4>"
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
                    "text" : "修改",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
                    "click" : "rootviewmodeldelete1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-g8yu",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "关联页面",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "rootviewmodelconnectPages1",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-t00h",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "RemoveRows1",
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
                "id" : "modalcontainer_9626",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "GSGLHqyCardForm-2cnn-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "GSGLHqyCardForm-2cnn-component-GSGLHqyCardForm-root-component"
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
              "dataSource" : "gcjmhqygsgls",
              "fields" : [ {
                "id" : "momCompanyCode_65b2d74e_2kux",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "公司编码",
                "captionTemplate" : null,
                "dataField" : "momCompanyCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompanyCode",
                  "field" : "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
                  "fullPath" : "MomCompanyCode"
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
                "id" : "momCompanyName_778f70fd_a99b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "公司名称",
                "captionTemplate" : null,
                "dataField" : "momCompanyName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompanyName",
                  "field" : "778f70fd-2949-4f98-852e-53e339d5c396",
                  "fullPath" : "MomCompanyName"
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
                "id" : "momCompanyAddress_5eed04c3_4gve",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "公司地址",
                "captionTemplate" : null,
                "dataField" : "momCompanyAddress",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompanyAddress",
                  "field" : "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
                  "fullPath" : "MomCompanyAddress"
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
                "id" : "momCompanyTel_f9178cd0_ukqn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "公司电话",
                "captionTemplate" : null,
                "dataField" : "momCompanyTel",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompanyTel",
                  "field" : "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
                  "fullPath" : "MomCompanyTel"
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
                "id" : "momCompanyType_09e4e668_vt5e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "公司类型",
                "captionTemplate" : null,
                "dataField" : "momCompanyType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCompanyType",
                  "field" : "09e4e668-92f8-437c-94c3-27e2b23a7c46",
                  "fullPath" : "MomCompanyType"
                },
                "enumData" : [ {
                  "name" : "核心公司",
                  "value" : "0"
                }, {
                  "name" : "外委公司",
                  "value" : "1"
                }, {
                  "name" : "外协公司",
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
                "captionTipStyler" : ""
              }, {
                "id" : "momCreate_CreatedBy_f9f5a9bf_zhov",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreate.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreate_CreatedBy",
                  "field" : "f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreate.CreatedBy"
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
                "id" : "momCreate_CreatedOn_f9f5a9bf_rhht",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreate.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreate_CreatedOn",
                  "field" : "f9f5a9bf-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreate.CreatedOn"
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
                  "dateFormat" : "yyyy/MM/dd HH:mm",
                  "type" : "date"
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
                "id" : "momCreate_LastChangedBy_f9f5a9bf_w505",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreate.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreate_LastChangedBy",
                  "field" : "f9f5a9bf-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreate.LastChangedBy"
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
                "id" : "momCreate_LastChangedOn_f9f5a9bf_5bta",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreate.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreate_LastChangedOn",
                  "field" : "f9f5a9bf-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreate.LastChangedOn"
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
                  "dateFormat" : "yyyy/MM/dd HH:mm"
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
              "checkOnSelect" : true,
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
              "multiSort" : true,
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
              "lineNumberWidth" : 100,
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
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "idField" : "id",
              "allowEmpty" : true,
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
          }, {
            "host" : "bbdd97c6-ac08-4515-944e-057d1c3bcebb",
            "handler" : "Load"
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
          "path" : null,
          "name" : "ApproveController.webcmd",
          "refedHandlers" : [ {
            "host" : "0d34f338-b601-4716-8530-493b0752483b",
            "handler" : "submitWithBizDefKey"
          }, {
            "host" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "handler" : "cancelSubmitWithDataId"
          } ],
          "code" : "ApproveController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebApprove"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "bfc82417-a9e8-4366-bb50-1d4e6831f11e",
            "handler" : "openDialog"
          }, {
            "host" : "3a752b3b-9e5a-4aaa-b161-9ea724936450",
            "handler" : "openDialog"
          }, {
            "host" : "edeac9ce-e423-42b7-9a07-a17735159ed4",
            "handler" : "openDialog"
          }, {
            "host" : "bbfcbaaa-b102-414f-8798-f7af02deaee5",
            "handler" : "openDialog"
          }, {
            "host" : "a3e3ee2e-f96b-4d06-9265-888d8d436c90",
            "handler" : "openDialog"
          }, {
            "host" : "4dc01950-acd4-440a-b26c-305213bd65fa",
            "handler" : "openDialog"
          }, {
            "host" : "116b3102-1059-4313-b82c-62713557d0be",
            "handler" : "openDialog"
          }, {
            "host" : "18ebddff-db16-4b4d-9d74-1033daea5704",
            "handler" : "openDialog"
          }, {
            "host" : "0c37d426-f990-485b-81a3-715bad1453e9",
            "handler" : "openDialog"
          }, {
            "host" : "a9e8a44a-be44-41f5-b608-a3c1b02260c1",
            "handler" : "openDialog"
          }, {
            "host" : "dc564d1e-b43f-4799-a369-e992f7957a65",
            "handler" : "openDialog"
          }, {
            "host" : "a80b33e2-6e37-4994-9bff-0c614c551251",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "a524402b-1969-4730-ab37-24e40423519a",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "name" : "GCJMHQYGSGLForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "863429ce-4f41-46b0-b7c5-4de5aa7400e8",
            "handler" : "connectPages"
          }, {
            "host" : "ba3281b9-e308-4513-9b16-628db5319b3a",
            "handler" : "delete"
          }, {
            "host" : "02aef5a9-35d6-4c72-926f-f46da9331b9e",
            "handler" : "delete"
          }, {
            "host" : "1df00887-5a31-4774-b780-aad43d2633d6",
            "handler" : "method1"
          }, {
            "host" : "65fbd1c4-2c44-401d-9f8d-752643ca1868",
            "handler" : "mymethod"
          }, {
            "host" : "b6682ae4-2394-47c7-af93-3b925e4b509b",
            "handler" : "mymethod"
          }, {
            "host" : "559ff2a4-51bf-406b-9c36-98a66e5a82af",
            "handler" : "mymethod"
          }, {
            "host" : "6fb9fd10-c686-4a2b-94e7-cbda9d23851e",
            "handler" : "mymethod"
          } ],
          "code" : "GCJMHQYGSGLForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyxtsjgcjm-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "expressions" : [ ],
        "metadataId" : "cd75046e-4bdb-4ffe-8fa1-b3168d339a2e",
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
                "id" : "a80b33e2-6e37-4994-9bff-0c614c551251",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"公司管理新增\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_9626",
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
                "id" : "65fbd1c4-2c44-401d-9f8d-752643ca1868",
                "label" : "rootviewmodelmymethod1",
                "name" : "自定义修改查看1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a524402b-1969-4730-ab37-24e40423519a",
                "label" : "GCJMHQYGSGLForm_frm_Controller",
                "name" : "公司管理_frm_Controller"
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
                "id" : "559ff2a4-51bf-406b-9c36-98a66e5a82af",
                "label" : "rootviewmodelmymethod2",
                "name" : "自定义修改查看2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog3",
                  "defaultValue" : null
                } ],
                "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a524402b-1969-4730-ab37-24e40423519a",
                "label" : "GCJMHQYGSGLForm_frm_Controller",
                "name" : "公司管理_frm_Controller"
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
                "id" : "02aef5a9-35d6-4c72-926f-f46da9331b9e",
                "label" : "rootviewmodeldelete1",
                "name" : "逻辑删除1",
                "handlerName" : "delete",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "id",
                  "value" : "{UISTATE~/data-grid-component/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "flag",
                  "shownName" : "flag",
                  "value" : "1",
                  "defaultValue" : null
                }, {
                  "name" : "momCompanyName",
                  "shownName" : "momCompanyName",
                  "value" : null,
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdName",
                  "shownName" : "数据刷新命令名称",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "数据刷新命令对应的FrameId",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a524402b-1969-4730-ab37-24e40423519a",
                "label" : "GCJMHQYGSGLForm_frm_Controller",
                "name" : "公司管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-g8yu",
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
                "id" : "863429ce-4f41-46b0-b7c5-4de5aa7400e8",
                "label" : "rootviewmodelconnectPages1",
                "name" : "关联页面1",
                "handlerName" : "connectPages",
                "params" : [ ],
                "cmpId" : "a524402b-1969-4730-ab37-24e40423519a",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a524402b-1969-4730-ab37-24e40423519a",
                "label" : "GCJMHQYGSGLForm_frm_Controller",
                "name" : "公司管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-t00h",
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
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "rootviewmodelLoad1",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{data-grid-component}",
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
          "id" : "GSGLHqyCardForm-2cnn-component",
          "uri" : "46623074-ca94-4d8e-9c7b-58cc274a124c",
          "name" : "公司管理新增",
          "code" : "GSGLHqyCardForm",
          "fileName" : "GSGLHqyCardForm.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "declarations" : {
            "events" : [ {
              "code" : "SaveClick",
              "name" : "保存命令",
              "event" : "click",
              "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_9626",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyxtsjgcjm-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true,
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "tcck",
            "name" : "弹出窗口",
            "command" : "rootviewmodelopenDialog1",
            "path" : "root-viewmodel.rootviewmodelopenDialog1",
            "componentId" : "root-component"
          }, {
            "code" : "jzsj",
            "name" : "加载数据",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          }, {
            "code" : "loadData",
            "name" : "加载数据2",
            "command" : "rootviewmodelLoad1",
            "path" : "root-viewmodel.rootviewmodelLoad1",
            "componentId" : "root-component"
          }, {
            "code" : "tset",
            "name" : "test",
            "command" : "rootviewmodelmethod11",
            "path" : "root-viewmodel.rootviewmodelmethod11",
            "componentId" : "root-component"
          }, {
            "code" : "filter",
            "name" : "过滤",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "GSGLHqyCardForm-2cnn-component",
          "subscribeOn" : "SaveClick",
          "targetComponent" : "GCJMHQYGSGLForm",
          "invoke" : "filter",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ]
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}