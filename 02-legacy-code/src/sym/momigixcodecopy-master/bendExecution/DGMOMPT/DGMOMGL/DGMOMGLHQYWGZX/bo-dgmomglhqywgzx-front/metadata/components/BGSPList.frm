{
  "Header" : {
    "Code" : "BGSPList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "104报告审批",
    "FileName" : "BGSPList.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "104报告审批",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "13b2f328-3d64-43cc-a06b-93d4053c9f3e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "d1e7aae8-f5e4-40d3-9ae5-40a06905efec",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "BGSPList.frm",
      "Name" : "BGSPList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "BGSPList",
        "code" : "BGSPList",
        "name" : "104报告审批",
        "caption" : "104报告审批",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-08-05T01:37:27.934Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "43e68451-4fe1-4d8d-adf4-3a1250ce2247",
          "eapiCode" : "BGSPList_frm",
          "eapiName" : "104报告审批_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "sourceType" : "vo",
          "code" : "BGSPList_frm",
          "variables" : [ {
            "$type" : "SimpleField",
            "editor" : {
              "$type" : "TextBox"
            },
            "multiLanguage" : false,
            "readonly" : false,
            "require" : false,
            "defaultValue" : "",
            "id" : "4fe37643-42a1-4d29-9626-77a92a72527e",
            "path" : "bffSysFormConfigId",
            "type" : {
              "$type" : "StringType",
              "displayName" : "字符串",
              "length" : 36,
              "name" : "String"
            },
            "label" : "bffSysFormConfigId",
            "originalId" : "4fe37643-42a1-4d29-9626-77a92a72527e",
            "code" : "bffSysFormConfigId",
            "bindingField" : "bffSysFormConfigId",
            "bindingPath" : "bffSysFormConfigId",
            "name" : "表单流程配置"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "code" : "DGMOMGLSYMBDSP",
            "label" : "dgmomglsymbdsps",
            "name" : "表单审批",
            "id" : "4ab6a9d7-f6b9-41f8-bfe4-8d81fc22eeb4",
            "type" : {
              "$type" : "EntityType",
              "primary" : "id",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : true,
                "multiLanguage" : false,
                "originalId" : "5e1642a5-9799-4308-b095-74630bfb50f5",
                "code" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键",
                "id" : "5e1642a5-9799-4308-b095-74630bfb50f5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "802efc9f-a284-454a-b65d-23e02a19111c",
                "code" : "Version",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本",
                "id" : "802efc9f-a284-454a-b65d-23e02a19111c",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version"
              }, {
                "$type" : "ComplexField",
                "originalId" : "493ecd1a-fb2d-46e3-b610-acc140f53533",
                "code" : "BillStatus",
                "label" : "billStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "name" : "状态",
                "id" : "493ecd1a-fb2d-46e3-b610-acc140f53533",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState493e",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "code" : "BillState",
                    "label" : "billState",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "name" : "状态",
                    "id" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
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
                        "name" : "制单",
                        "value" : "Billing"
                      }, {
                        "disabled" : false,
                        "name" : "提交审批",
                        "value" : "SubmitApproval"
                      }, {
                        "disabled" : false,
                        "name" : "审批通过",
                        "value" : "Approved"
                      }, {
                        "disabled" : false,
                        "name" : "审批不通过",
                        "value" : "ApprovalNotPassed"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "BillStatus.BillState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus"
              }, {
                "$type" : "ComplexField",
                "originalId" : "54d636ba-0bf3-4c82-9898-b0a82595b45a",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "name" : "流程实例",
                "id" : "54d636ba-0bf3-4c82-9898-b0a82595b45a",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance54d6",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "code" : "ProcessInstance",
                    "label" : "processInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "name" : "流程实例",
                    "id" : "54d636ba-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance"
              }, {
                "$type" : "ComplexField",
                "originalId" : "401b1adb-b8c8-4bb4-b7ac-ea0a56c9e418",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "401b1adb-b8c8-4bb4-b7ac-ea0a56c9e418",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AttachmentInfo401b",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                    "code" : "AttachmentId",
                    "label" : "attachmentId",
                    "bindingField" : "momCreateEdit_AttachmentId",
                    "bindingPath" : "momCreateEdit.attachmentId",
                    "name" : "附件Id",
                    "id" : "401b1adb-4fd6-49ff-a18a-f466a068f905",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.AttachmentId"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                    "code" : "FileName",
                    "label" : "fileName",
                    "bindingField" : "momCreateEdit_FileName",
                    "bindingPath" : "momCreateEdit.fileName",
                    "name" : "附件名称",
                    "id" : "401b1adb-1497-4526-86f9-290aab400e0b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 512,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.FileName"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                    "code" : "FileSize",
                    "label" : "fileSize",
                    "bindingField" : "momCreateEdit_FileSize",
                    "bindingPath" : "momCreateEdit.fileSize",
                    "name" : "附件大小",
                    "id" : "401b1adb-dd56-4cab-a54b-577a65f9eb6e",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 128,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 8
                    },
                    "path" : "MomCreateEdit.FileSize"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                    "code" : "FileCreateTime",
                    "label" : "fileCreateTime",
                    "bindingField" : "momCreateEdit_FileCreateTime",
                    "bindingPath" : "momCreateEdit.fileCreateTime",
                    "name" : "附件上传时间",
                    "id" : "401b1adb-a1f5-4f6c-9c82-ddb10864c652",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.FileCreateTime"
                  } ],
                  "displayName" : "附件信息"
                },
                "path" : "MomCreateEdit"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "192e06b0-da7f-43e9-b21a-e619a652c194",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "192e06b0-da7f-43e9-b21a-e619a652c194",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                "code" : "MomJobNumber",
                "label" : "momJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "name" : "工号",
                "id" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJobNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                "code" : "MomPartNumber",
                "label" : "momPartNumber",
                "bindingField" : "momPartNumber",
                "bindingPath" : "momPartNumber",
                "name" : "部件号",
                "id" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                "code" : "MomComponentNum",
                "label" : "momComponentNum",
                "bindingField" : "momComponentNum",
                "bindingPath" : "momComponentNum",
                "name" : "零件图号",
                "id" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomComponentNum"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "35deaaef-05a5-4d65-9797-b63e6209ecd3",
                "code" : "MomProcessNumber",
                "label" : "momProcessNumber",
                "bindingField" : "momProcessNumber",
                "bindingPath" : "momProcessNumber",
                "name" : "工序序号",
                "id" : "35deaaef-05a5-4d65-9797-b63e6209ecd3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomProcessNumber"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "95d2af71-4242-4ee7-9192-224d060b1c3f",
                "code" : "MomChecker",
                "label" : "momChecker",
                "bindingField" : "momChecker",
                "bindingPath" : "momChecker",
                "name" : "检查人员",
                "id" : "95d2af71-4242-4ee7-9192-224d060b1c3f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomChecker"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
                "code" : "MomCheckTime",
                "label" : "momCheckTime",
                "bindingField" : "momCheckTime",
                "bindingPath" : "momCheckTime",
                "name" : "检查时间",
                "id" : "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomCheckTime"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                "code" : "MomFormName",
                "label" : "momFormName",
                "bindingField" : "momFormName",
                "bindingPath" : "momFormName",
                "name" : "表单名称",
                "id" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFormName"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
                "code" : "MomConfirmBy",
                "label" : "momConfirmBy",
                "bindingField" : "momConfirmBy",
                "bindingPath" : "momConfirmBy",
                "name" : "确认人",
                "id" : "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomConfirmBy"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
                "code" : "MomConfirmTime",
                "label" : "momConfirmTime",
                "bindingField" : "momConfirmTime",
                "bindingPath" : "momConfirmTime",
                "name" : "确认时间",
                "id" : "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomConfirmTime"
              } ],
              "name" : "DGMOMGLSYMBDSP",
              "displayName" : "表单审批"
            }
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/BGSPList_frm",
          "name" : "104报告审批_frm",
          "id" : "84fae9ee-e9f1-47dd-9438-3ca134544656"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "BGSPList_state_machine",
          "name" : "104报告审批",
          "uri" : "bb72986a-6421-4236-ba12-88f23ca78d7a",
          "code" : "BGSPList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "表单审批",
          "fields" : [ ],
          "stateMachine" : "BGSPList_state_machine",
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
              "defaultValue" : "false"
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
              "defaultValue" : "false"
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
              "defaultValue" : "false"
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
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "c7e2cdb2-62a7-4f06-93a9-6213ec127bda",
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
            "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "code" : "cancelSubmitWithDataId1",
            "name" : "取消提交",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "c7e2cdb2-62a7-4f06-93a9-6213ec127bda",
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
            "id" : "23f00f16-29a4-4f64-a7ba-e0c629fdcaf2",
            "code" : "rootRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "Load1",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          }, {
            "id" : "4fe37643-42a1-4d29-9626-77a92a72527e",
            "code" : "bffSysFormConfigId",
            "name" : "表单流程配置",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableValidation" : false,
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "表单审批",
          "fields" : [ {
            "type" : "Form",
            "id" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
            "fieldName" : "billStatus_BillState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "审批状态"
            }
          }, {
            "type" : "Form",
            "id" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
            "fieldName" : "momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
            "fieldName" : "momPartNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
            "fieldName" : "momComponentNum",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "35deaaef-05a5-4d65-9797-b63e6209ecd3",
            "fieldName" : "momProcessNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "95d2af71-4242-4ee7-9192-224d060b1c3f",
            "fieldName" : "momChecker",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
            "fieldName" : "momCheckTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "43437af2-c81d-43a6-85af-cb3835a949cc",
            "fieldName" : "momFormName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
            "fieldName" : "momConfirmBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
            "fieldName" : "momConfirmTime",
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
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "991ee300-1de8-4f8a-b6b3-555c4256de94",
            "code" : "datagridToolBarItemClick1",
            "name" : "报告查看事件1",
            "params" : [ {
              "name" : "fornname",
              "shownName" : "fornname",
              "value" : "{DATA~/#{data-grid-component}/momFormName}",
              "defaultValue" : null
            }, {
              "name" : "gh",
              "shownName" : "gh",
              "value" : "{DATA~/#{data-grid-component}/momJobNumber}",
              "defaultValue" : null
            }, {
              "name" : "bjh",
              "shownName" : "bjh",
              "value" : "{DATA~/#{data-grid-component}/momPartNumber}",
              "defaultValue" : null
            }, {
              "name" : "ljth",
              "shownName" : "ljth",
              "value" : "{DATA~/#{data-grid-component}/momComponentNum}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "5d2d02a5-7c19-498c-bbec-111360dcbb41",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false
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
                  "id" : "5e1642a5-9799-4308-b095-74630bfb50f5",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "5e1642a5-9799-4308-b095-74630bfb50f5",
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
                  "id" : "802efc9f-a284-454a-b65d-23e02a19111c",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "802efc9f-a284-454a-b65d-23e02a19111c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "审批状态",
                  "control" : {
                    "id" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "制单",
                      "value" : "Billing"
                    }, {
                      "disabled" : false,
                      "name" : "提交审批",
                      "value" : "SubmitApproval"
                    }, {
                      "disabled" : false,
                      "name" : "审批通过",
                      "value" : "Approved"
                    }, {
                      "disabled" : false,
                      "name" : "审批不通过",
                      "value" : "ApprovalNotPassed"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "54d636ba-ad8f-4da3-a430-c8a7f2162135",
                  "labelCode" : "ProcessInstance.ProcessInstance",
                  "code" : "ProcessInstance",
                  "name" : "流程实例",
                  "control" : {
                    "id" : "54d636ba-ad8f-4da3-a430-c8a7f2162135",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "401b1adb-4fd6-49ff-a18a-f466a068f905",
                  "labelCode" : "MomCreateEdit.AttachmentId",
                  "code" : "AttachmentId",
                  "name" : "附件Id",
                  "control" : {
                    "id" : "401b1adb-4fd6-49ff-a18a-f466a068f905",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "401b1adb-1497-4526-86f9-290aab400e0b",
                  "labelCode" : "MomCreateEdit.FileName",
                  "code" : "FileName",
                  "name" : "附件名称",
                  "control" : {
                    "id" : "401b1adb-1497-4526-86f9-290aab400e0b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "401b1adb-dd56-4cab-a54b-577a65f9eb6e",
                  "labelCode" : "MomCreateEdit.FileSize",
                  "code" : "FileSize",
                  "name" : "附件大小",
                  "control" : {
                    "id" : "401b1adb-dd56-4cab-a54b-577a65f9eb6e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 8,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "401b1adb-a1f5-4f6c-9c82-ddb10864c652",
                  "labelCode" : "MomCreateEdit.FileCreateTime",
                  "code" : "FileCreateTime",
                  "name" : "附件上传时间",
                  "control" : {
                    "id" : "401b1adb-a1f5-4f6c-9c82-ddb10864c652",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "FileCreateTime",
                    "endFieldCode" : "FileCreateTime"
                  }
                }, {
                  "id" : "192e06b0-da7f-43e9-b21a-e619a652c194",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "192e06b0-da7f-43e9-b21a-e619a652c194",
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
                  "id" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                  "labelCode" : "MomJobNumber",
                  "code" : "MomJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                  "labelCode" : "MomPartNumber",
                  "code" : "MomPartNumber",
                  "name" : "部件号",
                  "control" : {
                    "id" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                  "labelCode" : "MomComponentNum",
                  "code" : "MomComponentNum",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35deaaef-05a5-4d65-9797-b63e6209ecd3",
                  "labelCode" : "MomProcessNumber",
                  "code" : "MomProcessNumber",
                  "name" : "工序序号",
                  "control" : {
                    "id" : "35deaaef-05a5-4d65-9797-b63e6209ecd3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "95d2af71-4242-4ee7-9192-224d060b1c3f",
                  "labelCode" : "MomChecker",
                  "code" : "MomChecker",
                  "name" : "检查人员",
                  "control" : {
                    "id" : "95d2af71-4242-4ee7-9192-224d060b1c3f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
                  "labelCode" : "MomCheckTime",
                  "code" : "MomCheckTime",
                  "name" : "检查时间",
                  "control" : {
                    "id" : "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomCheckTime",
                    "endFieldCode" : "MomCheckTime"
                  }
                }, {
                  "id" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                  "labelCode" : "MomFormName",
                  "code" : "MomFormName",
                  "name" : "表单名称",
                  "control" : {
                    "id" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
                  "labelCode" : "MomConfirmBy",
                  "code" : "MomConfirmBy",
                  "name" : "确认人",
                  "control" : {
                    "id" : "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
                  "labelCode" : "MomConfirmTime",
                  "code" : "MomConfirmTime",
                  "name" : "确认时间",
                  "control" : {
                    "id" : "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomConfirmTime",
                    "endFieldCode" : "MomConfirmTime"
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                  "labelCode" : "MomJobNumber",
                  "code" : "MomJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                  "labelCode" : "MomPartNumber",
                  "code" : "MomPartNumber",
                  "name" : "部件号",
                  "control" : {
                    "id" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                  "labelCode" : "MomComponentNum",
                  "code" : "MomComponentNum",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                  "labelCode" : "MomFormName",
                  "code" : "MomFormName",
                  "name" : "表单名称",
                  "control" : {
                    "id" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "审批状态",
                  "control" : {
                    "id" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "disabled" : false,
                      "name" : "制单",
                      "value" : "Billing"
                    }, {
                      "disabled" : false,
                      "name" : "提交审批",
                      "value" : "SubmitApproval"
                    }, {
                      "disabled" : false,
                      "name" : "审批通过",
                      "value" : "Approved"
                    }, {
                      "disabled" : false,
                      "name" : "审批不通过",
                      "value" : "ApprovalNotPassed"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "BGSPList",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'104报告审批'}}</h4>"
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
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootRemoveRows1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canApprove']",
                    "text" : "提交审批",
                    "visible" : true,
                    "click" : "submitWithBizDefKey1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancelApprove']",
                    "text" : "取消提交审批",
                    "visible" : true,
                    "click" : "cancelSubmitWithDataId1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
              "dataSource" : "dgmomglsymbdsps",
              "fields" : [ {
                "id" : "momJobNumber_ae54ca2e_jctl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJobNumber",
                  "field" : "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
                  "fullPath" : "MomJobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momPartNumber_bd818e52_q3xu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件号",
                "captionTemplate" : null,
                "dataField" : "momPartNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "bd818e52-6a32-41fa-b795-512efc8a61f0",
                  "fullPath" : "MomPartNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momComponentNum_284f8835_vsdy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momComponentNum",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momComponentNum",
                  "field" : "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
                  "fullPath" : "MomComponentNum"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momProcessNumber_35deaaef_gbvu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序序号",
                "captionTemplate" : null,
                "dataField" : "momProcessNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessNumber",
                  "field" : "35deaaef-05a5-4d65-9797-b63e6209ecd3",
                  "fullPath" : "MomProcessNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momChecker_95d2af71_y01r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检查人员",
                "captionTemplate" : null,
                "dataField" : "momChecker",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momChecker",
                  "field" : "95d2af71-4242-4ee7-9192-224d060b1c3f",
                  "fullPath" : "MomChecker"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momCheckTime_a76bf455_9uyi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检查时间",
                "captionTemplate" : null,
                "dataField" : "momCheckTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCheckTime",
                  "field" : "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
                  "fullPath" : "MomCheckTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momFormName_43437af2_35bi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "表单名称",
                "captionTemplate" : null,
                "dataField" : "momFormName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFormName",
                  "field" : "43437af2-c81d-43a6-85af-cb3835a949cc",
                  "fullPath" : "MomFormName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "billStatus_BillState_493ecd1a_ogyl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审批状态",
                "captionTemplate" : null,
                "dataField" : "billStatus.billState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "billStatus_BillState",
                  "field" : "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
                  "fullPath" : "BillStatus.BillState"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "name" : "制单",
                  "value" : "Billing"
                }, {
                  "disabled" : false,
                  "name" : "提交审批",
                  "value" : "SubmitApproval"
                }, {
                  "disabled" : false,
                  "name" : "审批通过",
                  "value" : "Approved"
                }, {
                  "disabled" : false,
                  "name" : "审批不通过",
                  "value" : "ApprovalNotPassed"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
              }, {
                "id" : "momConfirmBy_4cf88a00_6s62",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "确认人",
                "captionTemplate" : null,
                "dataField" : "momConfirmBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momConfirmBy",
                  "field" : "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
                  "fullPath" : "MomConfirmBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "momConfirmTime_6df6a297_pdqf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "确认时间",
                "captionTemplate" : null,
                "dataField" : "momConfirmTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momConfirmTime",
                  "field" : "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
                  "fullPath" : "MomConfirmTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 180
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false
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
              "enableCommandColumn" : "custom",
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 180,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "footerHeight" : 29,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "rowClick" : null,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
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
              "enableSetMultiHeaders" : false,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "customCommandColumnTempl" : "<div class=\"f-btn-group\">\r\n\t<div class=\"btn-group-sm btn-group f-btn-group-links\">\r\n\t\t<button (click)=\"this.viewModel.datagridToolBarItemClick1()\" class=\"btn-link btn ng-star-inserted\">报告查看</button>\r\n\t</div>\r\n</div>"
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
            "host" : "23f00f16-29a4-4f64-a7ba-e0c629fdcaf2",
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
          "id" : "5d2d02a5-7c19-498c-bbec-111360dcbb41",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "BGSPList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "991ee300-1de8-4f8a-b6b3-555c4256de94",
            "handler" : "toolBarItemClick"
          } ],
          "code" : "BGSPList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqywgzx-front",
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
        "metadataId" : "13b2f328-3d64-43cc-a06b-93d4053c9f3e",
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
                "id" : "23f00f16-29a4-4f64-a7ba-e0c629fdcaf2",
                "label" : "rootRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "Load1",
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
                "isNewGenerated" : true,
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
            "id" : "button-approve",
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
                "id" : "0d34f338-b601-4716-8530-493b0752483b",
                "label" : "submitWithBizDefKey1",
                "name" : "提交审批",
                "handlerName" : "submitWithBizDefKey",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "c7e2cdb2-62a7-4f06-93a9-6213ec127bda",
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
            "id" : "button-cancel-approve",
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
                "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
                "label" : "cancelSubmitWithDataId1",
                "name" : "取消提交",
                "handlerName" : "cancelSubmitWithDataId",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "c7e2cdb2-62a7-4f06-93a9-6213ec127bda",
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
        "formRulePushMode" : "pushToVO",
        "combineFormMode" : "strict",
        "enableServerSideChangeDetection" : false,
        "publishFormProcess" : true
      }
    },
    "Id" : "13b2f328-3d64-43cc-a06b-93d4053c9f3e",
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}