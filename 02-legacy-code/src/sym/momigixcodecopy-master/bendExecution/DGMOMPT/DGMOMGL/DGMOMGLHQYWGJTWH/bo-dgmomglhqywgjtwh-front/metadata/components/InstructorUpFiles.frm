{
  "Header" : {
    "Code" : "InstructorUpFiles",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
    "CertId" : null,
    "Name" : "指导书上传",
    "FileName" : "InstructorUpFiles.frm",
    "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856",
    "Language" : null,
    "Extendable" : false,
    "ID" : "d1cdf8d1-4ce8-4043-b3e9-d5511a523d5e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "467b1d1b-e209-4442-aa3f-3ee0a7dafadc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
      "Code" : "InstructorUpFiles.frm",
      "Name" : "InstructorUpFiles.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "d1cdf8d1-4ce8-4043-b3e9-d5511a523d5e",
    "Contents" : {
      "module" : {
        "id" : "InstructorUpFiles",
        "code" : "InstructorUpFiles",
        "name" : "指导书上传",
        "caption" : "指导书上传",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-04-16T06:41:15.382Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "6fc7d83a-8b4b-4cad-909e-602ac5be0b38",
          "eapiCode" : "InstructorUpFiles_frm",
          "eapiName" : "指导书上传_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
          "code" : "InstructorUpFiles_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/InstructorUpFiles_frm",
          "entities" : [ {
            "code" : "DGMOMGLHQYZDSSC",
            "name" : "指导书上传",
            "id" : "954b5b4f-ee85-42db-a6b7-5505d04f46d3",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "code" : "datafiles",
                "name" : "附件上传",
                "id" : "78e1addc-fc67-4917-b4a0-149eaa604f17",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "ID",
                    "name" : "主键",
                    "id" : "477c66a9-ba38-4172-bb89-100f3f50eed6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "label" : "id",
                    "originalId" : "477c66a9-ba38-4172-bb89-100f3f50eed6"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "ParentID",
                    "name" : "上级对象主键",
                    "id" : "f4215923-a8f9-479f-a06b-d068cd93ccb5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "label" : "parentID",
                    "originalId" : "f4215923-a8f9-479f-a06b-d068cd93ccb5"
                  }, {
                    "$type" : "ComplexField",
                    "code" : "FilesUP",
                    "name" : "附件上传",
                    "id" : "745d7292-1ef0-4762-9cec-b4898b63b6c1",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfo745d",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "AttachmentId",
                        "name" : "附件Id",
                        "id" : "745d7292-4fd6-49ff-a18a-f466a068f905",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FilesUP.AttachmentId",
                        "bindingField" : "filesUP_AttachmentId",
                        "bindingPath" : "filesUP.attachmentId",
                        "label" : "attachmentId",
                        "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "FileName",
                        "name" : "附件名称",
                        "id" : "745d7292-1497-4526-86f9-290aab400e0b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 128,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FilesUP.FileName",
                        "bindingField" : "filesUP_FileName",
                        "bindingPath" : "filesUP.fileName",
                        "label" : "fileName",
                        "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "FileSize",
                        "name" : "附件大小",
                        "id" : "745d7292-dd56-4cab-a54b-577a65f9eb6e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 128,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 8
                        },
                        "path" : "FilesUP.FileSize",
                        "bindingField" : "filesUP_FileSize",
                        "bindingPath" : "filesUP.fileSize",
                        "label" : "fileSize",
                        "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "FileCreateTime",
                        "name" : "附件上传时间",
                        "id" : "745d7292-a1f5-4f6c-9c82-ddb10864c652",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "FilesUP.FileCreateTime",
                        "bindingField" : "filesUP_FileCreateTime",
                        "bindingPath" : "filesUP.fileCreateTime",
                        "label" : "fileCreateTime",
                        "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652"
                      } ],
                      "displayName" : "附件信息"
                    },
                    "path" : "FilesUP",
                    "bindingField" : "filesUP",
                    "bindingPath" : "filesUP",
                    "label" : "filesUP",
                    "originalId" : "745d7292-1ef0-4762-9cec-b4898b63b6c1"
                  } ],
                  "name" : "datafiles",
                  "displayName" : "附件上传"
                },
                "label" : "datafiless"
              } ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "ID",
                "name" : "主键",
                "id" : "4d9c9d79-5862-468f-9b8d-a1bc9fd25ef3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "label" : "id",
                "originalId" : "4d9c9d79-5862-468f-9b8d-a1bc9fd25ef3"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "Version",
                "name" : "版本",
                "id" : "5a2202f3-1cbb-468e-a973-dcbe6f368059",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "label" : "version",
                "originalId" : "5a2202f3-1cbb-468e-a973-dcbe6f368059"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "InstructorCode",
                "name" : "指导书编号",
                "id" : "bb143066-741d-4afe-9d53-f971b227bf46",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstructorCode",
                "bindingField" : "instructorCode",
                "bindingPath" : "instructorCode",
                "label" : "instructorCode",
                "originalId" : "bb143066-741d-4afe-9d53-f971b227bf46"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "InstructorName",
                "name" : "指导书名称",
                "id" : "b3f545f0-dfbd-4ae7-b111-d192f155cbe2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InstructorName",
                "bindingField" : "instructorName",
                "bindingPath" : "instructorName",
                "label" : "instructorName",
                "originalId" : "b3f545f0-dfbd-4ae7-b111-d192f155cbe2"
              }, {
                "$type" : "ComplexField",
                "code" : "CreateInfo",
                "name" : "创建人时间信息",
                "id" : "a98a0e49-56c0-4723-82db-3a32f159f041",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoA98A",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "CreatedBy",
                    "name" : "创建人",
                    "id" : "a98a0e49-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "CreateInfo.CreatedBy",
                    "bindingField" : "createInfo_CreatedBy",
                    "bindingPath" : "createInfo.createdBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "CreatedOn",
                    "name" : "创建时间",
                    "id" : "a98a0e49-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "CreateInfo.CreatedOn",
                    "bindingField" : "createInfo_CreatedOn",
                    "bindingPath" : "createInfo.createdOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "LastChangedBy",
                    "name" : "最后修改人",
                    "id" : "a98a0e49-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "CreateInfo.LastChangedBy",
                    "bindingField" : "createInfo_LastChangedBy",
                    "bindingPath" : "createInfo.lastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "LastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "a98a0e49-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "CreateInfo.LastChangedOn",
                    "bindingField" : "createInfo_LastChangedOn",
                    "bindingPath" : "createInfo.lastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "CreateInfo",
                "bindingField" : "createInfo",
                "bindingPath" : "createInfo",
                "label" : "createInfo",
                "originalId" : "a98a0e49-56c0-4723-82db-3a32f159f041"
              }, {
                "$type" : "ComplexField",
                "name" : "探伤方式",
                "id" : "d6cb482f-9814-4e59-92d8-59f2b9e4503d",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "探伤方式",
                    "id" : "c2ea06d9-1af4-4929-b0ef-dbbc4a85d973",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "FlawDetection.FlawDetection",
                    "originalId" : "c2ea06d9-1af4-4929-b0ef-dbbc4a85d973",
                    "label" : "flawDetection",
                    "bindingField" : "flawDetection",
                    "bindingPath" : "flawDetection.flawDetection",
                    "code" : "FlawDetection"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "主键",
                    "id" : "3d212ffc-54d2-4007-8a81-dde51afa72a5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "FlawDetection.FlawDetection_ID",
                    "originalId" : "3d212ffc-54d2-4007-8a81-dde51afa72a5",
                    "label" : "flawDetection_ID",
                    "bindingField" : "flawDetection_FlawDetection_ID",
                    "bindingPath" : "flawDetection.flawDetection_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "探伤方式",
                    "id" : "b68034ab-c76e-4059-93ea-1fb2286c09be",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 360,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "FlawDetection.FlawDetection_MomTsMethod",
                    "originalId" : "b68034ab-c76e-4059-93ea-1fb2286c09be",
                    "label" : "flawDetection_MomTsMethod",
                    "bindingField" : "flawDetection_FlawDetection_MomTsMethod",
                    "bindingPath" : "flawDetection.flawDetection_MomTsMethod",
                    "code" : "MomTsMethod"
                  } ],
                  "primary" : "flawDetection",
                  "entities" : [ ],
                  "name" : "DgMomFgmTSmethodC2ea",
                  "displayName" : "探伤方式BE"
                },
                "path" : "FlawDetection",
                "originalId" : "d6cb482f-9814-4e59-92d8-59f2b9e4503d",
                "label" : "flawDetection",
                "bindingField" : "flawDetection",
                "bindingPath" : "flawDetection",
                "code" : "FlawDetection"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "指导书类型",
                "id" : "9536972d-a313-4a45-b5de-f04da9476815",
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
                    "name" : "指导书",
                    "value" : "0"
                  }, {
                    "name" : "示意图",
                    "value" : "1"
                  } ]
                },
                "path" : "InstructorType",
                "originalId" : "9536972d-a313-4a45-b5de-f04da9476815",
                "label" : "instructorType",
                "bindingField" : "instructorType",
                "bindingPath" : "instructorType",
                "code" : "InstructorType"
              } ],
              "name" : "DGMOMGLHQYZDSSC",
              "displayName" : "指导书上传"
            },
            "label" : "dgmomglhqyzdsscs"
          } ],
          "name" : "指导书上传_frm",
          "id" : "23e2d204-8f2b-45d7-9901-86346b505a29",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "InstructorUpFiles_state_machine",
          "name" : "指导书上传_frm",
          "uri" : "462fea7b-534c-4daf-9ea3-477811515a00",
          "code" : "InstructorUpFiles_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "指导书上传",
          "fields" : [ ],
          "stateMachine" : "InstructorUpFiles_state_machine",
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
            "id" : "70ec6403-d11e-42a5-92b3-ce8c84f67947",
            "code" : "dataImport1",
            "name" : "数据导入1",
            "params" : [ {
              "name" : "type",
              "shownName" : "导入类型",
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
            "handlerName" : "DataImport",
            "cmpId" : "3f40288a-d11e-4dbd-89ba-388abf931ca3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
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
            "id" : "58033242-8dcd-4da4-b15c-43d80a30c17d",
            "code" : "rootviewmodelUploadAndBatchAddRows1",
            "name" : "上传并批量新增行1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "datafiless/filesUP",
              "defaultValue" : null
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            }, {
              "name" : "subDirName",
              "shownName" : "子目录名称",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "fileType",
              "shownName" : "附件类型",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "UploadAndBatchAddRows",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "1c59dce5-f8a6-446b-b713-1fd501fa1f30",
            "code" : "rootviewmodeldownload1",
            "name" : "下载附件1",
            "params" : [ {
              "name" : "attachmentId",
              "shownName" : "附件id",
              "value" : "{DATA~/datafiles-component/datafiless/filesUP/attachmentId}",
              "defaultValue" : null
            }, {
              "name" : "rootId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            } ],
            "handlerName" : "download",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b47cfa08-b524-46c0-b2a6-ffab00141ba9",
            "code" : "rootviewmodelBatchDownloadByDataIds1",
            "name" : "批量下载附件（根据数据id数组）1",
            "params" : [ {
              "name" : "dataIds",
              "shownName" : "数据id数组",
              "value" : "{UISTATE~/datafiles-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "datafiless/filesUP",
              "defaultValue" : null
            }, {
              "name" : "rootId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            } ],
            "handlerName" : "BatchDownloadByDataIds",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "8706d61d-1d76-4a92-a2c6-3cb4ce309a47",
            "code" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
            "name" : "预览指定字段对应的附件1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件UDT字段路径",
              "value" : "datafiless/filesUP",
              "defaultValue" : null
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            }, {
              "name" : "ids",
              "shownName" : "要预览的数据的id数组",
              "value" : "{UISTATE~/datafiles-component/ids}",
              "defaultValue" : null
            } ],
            "handlerName" : "PreviewByAttachmentInfoFieldPath",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "507f59fa-8518-4daa-9a8d-11eb20e201b2",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "指导书上传",
          "fields" : [ {
            "type" : "Form",
            "id" : "bb143066-741d-4afe-9d53-f971b227bf46",
            "fieldName" : "instructorCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "b3f545f0-dfbd-4ae7-b111-d192f155cbe2",
            "fieldName" : "instructorName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "a98a0e49-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "createInfo_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a98a0e49-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "createInfo_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a98a0e49-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "createInfo_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a98a0e49-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "createInfo_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b68034ab-c76e-4059-93ea-1fb2286c09be",
            "fieldName" : "flawDetection_FlawDetection_MomTsMethod",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYZDSSC.flawDetection_FlawDetection_MomTsMethod",
                  "displayName" : "探伤方法帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momTsMethod",
                "displayType" : "List",
                "mapFields" : "{'id':'flawDetection.flawDetection','momTsMethod':'flawDetection.flawDetection_MomTsMethod'}",
                "helpId" : "42daf385-52a3-4d8c-a326-ea6aa59052d5"
              },
              "name" : "探伤方式",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "9536972d-a313-4a45-b5de-f04da9476815",
            "fieldName" : "instructorType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "datafiles-component-viewmodel",
          "code" : "datafiles-component-viewmodel",
          "name" : "附件上传",
          "fields" : [ {
            "type" : "Form",
            "id" : "745d7292-4fd6-49ff-a18a-f466a068f905",
            "fieldName" : "filesUP_AttachmentId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "745d7292-1497-4526-86f9-290aab400e0b",
            "fieldName" : "filesUP_FileName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "745d7292-dd56-4cab-a54b-577a65f9eb6e",
            "fieldName" : "filesUP_FileSize",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "745d7292-a1f5-4f6c-9c82-ddb10864c652",
            "fieldName" : "filesUP_FileCreateTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "states" : [ ],
          "bindTo" : "/datafiless",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "64045520-777d-45cd-b7cc-a8adfff0cae3",
            "code" : "datafilesAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "def85438-4833-4bc3-8bdc-6e724a5dcceb",
            "code" : "datafilesRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{datafiles-component}/datafiless/id}",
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
            "id" : "bbf2c91d-3347-4b5a-b3c4-cd11a3008034",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{datafiles-component}/ids}",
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
            "targetComponent" : "datafiles-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'指导书上传'}}</h4>"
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
                    "modalConfig" : null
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
                    "modalConfig" : null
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
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "Cancel1",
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
                      "selected" : "datafiles-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "datafiles-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "附件上传",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "datafiles-component-ref",
                          "type" : "ComponentRef",
                          "component" : "datafiles-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "datafiles-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "datafilesRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.datafiles-component-viewmodel.rootviewmodelbatchDelete1"
                          }, {
                            "id" : "tabToolbarItem-y9ac",
                            "type" : "TabToolbarItem",
                            "title" : "上传",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelUploadAndBatchAddRows1"
                          }, {
                            "id" : "tabToolbarItem-mh8x",
                            "type" : "TabToolbarItem",
                            "title" : "下载",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodeldownload1"
                          }, {
                            "id" : "tabToolbarItem-pm87",
                            "type" : "TabToolbarItem",
                            "title" : "批量下载",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelBatchDownloadByDataIds1"
                          }, {
                            "id" : "tabToolbarItem-cv3q",
                            "type" : "TabToolbarItem",
                            "title" : "预览",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelPreviewByAttachmentInfoFieldPath1"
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
                "id" : "instructorCode_bb143066_2ly8",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "指导书编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "instructorCode",
                  "field" : "bb143066-741d-4afe-9d53-f971b227bf46",
                  "fullPath" : "InstructorCode"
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
                "path" : "instructorCode",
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
                "updateOn" : "blur"
              }, {
                "id" : "instructorName_b3f545f0_g59s",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "指导书名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "instructorName",
                  "field" : "b3f545f0-dfbd-4ae7-b111-d192f155cbe2",
                  "fullPath" : "InstructorName"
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
                "path" : "instructorName",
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
                "updateOn" : "blur"
              }, {
                "id" : "flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "探伤方式",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "flawDetection_FlawDetection_MomTsMethod",
                  "field" : "b68034ab-c76e-4059-93ea-1fb2286c09be",
                  "fullPath" : "FlawDetection.FlawDetection_MomTsMethod"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYZDSSC.flawDetection_FlawDetection_MomTsMethod",
                  "displayName" : "探伤方法帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momTsMethod",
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
                "mapFields" : "{'id':'flawDetection.flawDetection','momTsMethod':'flawDetection.flawDetection_MomTsMethod'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 360,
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
                "path" : "flawDetection.flawDetection_MomTsMethod",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "42daf385-52a3-4d8c-a326-ea6aa59052d5"
              }, {
                "id" : "instructorType_9536972d_3vrf",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "指导书类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "instructorType",
                  "field" : "9536972d-a313-4a45-b5de-f04da9476815",
                  "fullPath" : "InstructorType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "指导书",
                  "value" : "0"
                }, {
                  "name" : "示意图",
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
                "path" : "instructorType",
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "createInfo_CreatedBy_a98a0e49_fucz",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "创建人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "createInfo_CreatedBy",
                  "field" : "a98a0e49-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "CreateInfo.CreatedBy"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 256,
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
                "path" : "createInfo.createdBy",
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
                "updateOn" : "blur"
              }, {
                "id" : "createInfo_CreatedOn_a98a0e49_fz99",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "创建时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "createInfo_CreatedOn",
                  "field" : "a98a0e49-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "CreateInfo.CreatedOn"
                },
                "readonly" : true,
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
                "path" : "createInfo.createdOn",
                "localizationType" : "DateTime",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "firstDayOfWeek" : "mo",
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "createInfo_LastChangedBy_a98a0e49_kk9n",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "最后修改人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "createInfo_LastChangedBy",
                  "field" : "a98a0e49-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "CreateInfo.LastChangedBy"
                },
                "readonly" : true,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 256,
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
                "path" : "createInfo.lastChangedBy",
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
                "updateOn" : "blur"
              }, {
                "id" : "createInfo_LastChangedOn_a98a0e49_d30i",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "最后修改时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "createInfo_LastChangedOn",
                  "field" : "a98a0e49-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "CreateInfo.LastChangedOn"
                },
                "readonly" : true,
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
                "path" : "createInfo.lastChangedOn",
                "localizationType" : "DateTime",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "firstDayOfWeek" : "mo",
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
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
          "id" : "datafiles-component",
          "type" : "Component",
          "viewModel" : "datafiles-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "datafiles-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_datafiles",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "datafiless",
              "fields" : [ {
                "id" : "filesUP_AttachmentId_745d7292_v3h6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件Id",
                "captionTemplate" : null,
                "dataField" : "filesUP.attachmentId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "filesUP_AttachmentId",
                  "field" : "745d7292-4fd6-49ff-a18a-f466a068f905",
                  "fullPath" : "FilesUP.AttachmentId"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "filesUP_AttachmentId_745d7292_q8dm",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "附件Id",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "filesUP_AttachmentId",
                    "field" : "745d7292-4fd6-49ff-a18a-f466a068f905"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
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
                  "path" : "filesUP.attachmentId",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500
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
                "localizationType" : "Date"
              }, {
                "id" : "filesUP_FileName_745d7292_lz45",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件名称",
                "captionTemplate" : null,
                "dataField" : "filesUP.fileName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "filesUP_FileName",
                  "field" : "745d7292-1497-4526-86f9-290aab400e0b",
                  "fullPath" : "FilesUP.FileName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "filesUP_FileName_745d7292_rseb",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "附件名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "filesUP_FileName",
                    "field" : "745d7292-1497-4526-86f9-290aab400e0b"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 128,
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
                  "path" : "filesUP.fileName",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500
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
                "localizationType" : "Date"
              }, {
                "id" : "filesUP_FileSize_745d7292_azj3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件大小",
                "captionTemplate" : null,
                "dataField" : "filesUP.fileSize",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "filesUP_FileSize",
                  "field" : "745d7292-dd56-4cab-a54b-577a65f9eb6e",
                  "fullPath" : "FilesUP.FileSize"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "filesUP_FileSize_745d7292_c369",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "附件大小",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "filesUP_FileSize",
                    "field" : "745d7292-dd56-4cab-a54b-577a65f9eb6e"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 8,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 128,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "filesUP.fileSize",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500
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
                  "type" : "number",
                  "precision" : 8,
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
                "captionTipStyler" : ""
              }, {
                "id" : "filesUP_FileCreateTime_745d7292_7r8c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件上传时间",
                "captionTemplate" : null,
                "dataField" : "filesUP.fileCreateTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "filesUP_FileCreateTime",
                  "field" : "745d7292-a1f5-4f6c-9c82-ddb10864c652",
                  "fullPath" : "FilesUP.FileCreateTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "filesUP_FileCreateTime_745d7292_q6aw",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "附件上传时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "filesUP_FileCreateTime",
                    "field" : "745d7292-a1f5-4f6c-9c82-ddb10864c652"
                  },
                  "readonly" : false,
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
                  "path" : "filesUP.fileCreateTime",
                  "localizationType" : "DateTime",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "firstDayOfWeek" : "mo"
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
              "appendRow" : "datafilesAddItem1",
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
              "allowEmpty" : true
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
            "host" : "64045520-777d-45cd-b7cc-a8adfff0cae3",
            "handler" : "AddItem"
          }, {
            "host" : "def85438-4833-4bc3-8bdc-6e724a5dcceb",
            "handler" : "RemoveItem"
          }, {
            "host" : "bbf2c91d-3347-4b5a-b3c4-cd11a3008034",
            "handler" : "batchDelete"
          }, {
            "host" : "507f59fa-8518-4daa-9a8d-11eb20e201b2",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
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
          "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
          "name" : "AttachmentController.webcmd",
          "refedHandlers" : [ {
            "host" : "58033242-8dcd-4da4-b15c-43d80a30c17d",
            "handler" : "UploadAndBatchAddRows"
          }, {
            "host" : "1c59dce5-f8a6-446b-b713-1fd501fa1f30",
            "handler" : "download"
          }, {
            "host" : "b47cfa08-b524-46c0-b2a6-ffab00141ba9",
            "handler" : "BatchDownloadByDataIds"
          }, {
            "host" : "8706d61d-1d76-4a92-a2c6-3cb4ce309a47",
            "handler" : "PreviewByAttachmentInfoFieldPath"
          } ],
          "code" : "AttachmentController",
          "nameSpace" : "Inspur.GS.Gsp.Web.AttachmentCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqywgjtwh-front",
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
        "metadataId" : "d1cdf8d1-4ce8-4043-b3e9-d5511a523d5e",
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
                "id" : "507f59fa-8518-4daa-9a8d-11eb20e201b2",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel"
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
                "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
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
            "id" : "datafilesRemoveButton",
            "viewModelId" : "datafiles-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "datafiles-component",
                "viewModelId" : "datafiles-component-viewmodel"
              },
              "command" : {
                "id" : "bbf2c91d-3347-4b5a-b3c4-cd11a3008034",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{datafiles-component}/ids}",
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
            "id" : "tabToolbarItem-y9ac",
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
                "id" : "58033242-8dcd-4da4-b15c-43d80a30c17d",
                "label" : "rootviewmodelUploadAndBatchAddRows1",
                "name" : "上传并批量新增行1",
                "handlerName" : "UploadAndBatchAddRows",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件信息字段路径",
                  "value" : "datafiless/filesUP",
                  "defaultValue" : null
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root",
                  "defaultValue" : null
                }, {
                  "name" : "subDirName",
                  "shownName" : "子目录名称",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "fileType",
                  "shownName" : "附件类型",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-mh8x",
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
                "id" : "1c59dce5-f8a6-446b-b713-1fd501fa1f30",
                "label" : "rootviewmodeldownload1",
                "name" : "下载附件1",
                "handlerName" : "download",
                "params" : [ {
                  "name" : "attachmentId",
                  "shownName" : "附件id",
                  "value" : "{DATA~/datafiles-component/datafiless/filesUP/attachmentId}",
                  "defaultValue" : null
                }, {
                  "name" : "rootId",
                  "shownName" : "根目录id",
                  "value" : "default-root",
                  "defaultValue" : null
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-pm87",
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
                "id" : "b47cfa08-b524-46c0-b2a6-ffab00141ba9",
                "label" : "rootviewmodelBatchDownloadByDataIds1",
                "name" : "批量下载附件（根据数据id数组）1",
                "handlerName" : "BatchDownloadByDataIds",
                "params" : [ {
                  "name" : "dataIds",
                  "shownName" : "数据id数组",
                  "value" : "{UISTATE~/datafiles-component/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件信息字段路径",
                  "value" : "datafiless/filesUP",
                  "defaultValue" : null
                }, {
                  "name" : "rootId",
                  "shownName" : "根目录id",
                  "value" : "default-root",
                  "defaultValue" : null
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-cv3q",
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
                "id" : "8706d61d-1d76-4a92-a2c6-3cb4ce309a47",
                "label" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
                "name" : "预览指定字段对应的附件1",
                "handlerName" : "PreviewByAttachmentInfoFieldPath",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件UDT字段路径",
                  "value" : "datafiless/filesUP",
                  "defaultValue" : null
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root",
                  "defaultValue" : null
                }, {
                  "name" : "ids",
                  "shownName" : "要预览的数据的id数组",
                  "value" : "{UISTATE~/datafiles-component/ids}",
                  "defaultValue" : null
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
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
            "id" : "dataGrid_datafiles",
            "viewModelId" : "datafiles-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "datafiles-component",
                "viewModelId" : "datafiles-component-viewmodel"
              },
              "command" : {
                "id" : "64045520-777d-45cd-b7cc-a8adfff0cae3",
                "label" : "datafilesAddItem1",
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
        "enableServerSideChangeDetection" : true
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}