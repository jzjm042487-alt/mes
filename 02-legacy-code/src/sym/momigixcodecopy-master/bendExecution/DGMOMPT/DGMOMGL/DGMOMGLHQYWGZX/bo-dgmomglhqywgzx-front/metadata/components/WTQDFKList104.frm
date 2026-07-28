{
  "Header" : {
    "Code" : "WTQDFKList104",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "104问题清单反馈列表",
    "FileName" : "WTQDFKList104.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : true,
    "NameLanguage" : null,
    "ID" : "10c3cc62-bd15-44f5-ac85-b9f27060eea4",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4c785047-3b97-48f6-925a-5d10d80cb544",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "WTQDFKList104.frm",
      "Name" : "WTQDFKList104.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "10c3cc62-bd15-44f5-ac85-b9f27060eea4",
    "Contents" : {
      "module" : {
        "id" : "WTQDFKList104",
        "code" : "WTQDFKList104",
        "name" : "104问题清单反馈列表",
        "caption" : "104问题清单反馈列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-07-22T07:36:19.513Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "ae8c0086-3f85-4efc-8207-646a0336f5cf",
          "eapiCode" : "WTQDFKList104_frm",
          "eapiName" : "104问题清单反馈列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "104问题清单反馈列表_frm",
          "id" : "3382a978-2379-47c2-9cc0-1650d9f75b63",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "104问题清单反馈表",
            "id" : "64687a72-4e2e-47fa-a836-b588cb834016",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : true,
                "name" : "主键",
                "id" : "56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5",
                "label" : "id",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "版本",
                "id" : "5b6a1d28-9527-432b-b27c-0bc8a875f57a",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "5b6a1d28-9527-432b-b27c-0bc8a875f57a",
                "label" : "version",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "e88eb2cf-e67c-4a18-a580-d15d07db79e8",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateE88E",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "状态",
                    "id" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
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
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "label" : "billState",
                    "code" : "BillState",
                    "bindingPath" : "billStatus.billState",
                    "bindingField" : "billStatus_BillState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "originalId" : "e88eb2cf-e67c-4a18-a580-d15d07db79e8",
                "label" : "billStatus",
                "code" : "BillStatus",
                "bindingPath" : "billStatus",
                "bindingField" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "7b8012c0-d67d-4f1f-a092-96eeb9c895f2",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance7b80",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "流程实例",
                    "id" : "7b8012c0-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "label" : "processInstance",
                    "code" : "ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "bindingField" : "processInstance_ProcessInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "originalId" : "7b8012c0-d67d-4f1f-a092-96eeb9c895f2",
                "label" : "processInstance",
                "code" : "ProcessInstance",
                "bindingPath" : "processInstance",
                "bindingField" : "processInstance"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "ae2a9d7b-4fdd-4dd5-8b51-0b3f1cb1c51a",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoAe2A",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "ae2a9d7b-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "ae2a9d7b-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "ae2a9d7b-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "ae2a9d7b-4fdd-4dd5-8b51-0b3f1cb1c51a",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "7396bedf-e312-49a1-83c0-8c9b11f5f793",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "7396bedf-e312-49a1-83c0-8c9b11f5f793",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "车间id",
                "id" : "d8161039-575d-4acd-8d19-155c795847e0",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "车间id",
                    "id" : "40a68c2e-d92b-47e6-b25e-df224b860bfc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId",
                    "originalId" : "40a68c2e-d92b-47e6-b25e-df224b860bfc",
                    "label" : "momWorkshopId",
                    "code" : "MomWorkshopId",
                    "bindingPath" : "momWorkshopId.momWorkshopId",
                    "bindingField" : "momWorkshopId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "1b8013f1-b0fe-4e7d-9e54-ea3799de411c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_ID",
                    "originalId" : "1b8013f1-b0fe-4e7d-9e54-ea3799de411c",
                    "label" : "momWorkshopId_ID",
                    "code" : "ID",
                    "bindingPath" : "momWorkshopId.momWorkshopId_ID",
                    "bindingField" : "momWorkshopId_MomWorkshopId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工厂编码",
                    "id" : "d80afa68-3631-4382-a949-2715061592a1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_MomFactoryCode",
                    "originalId" : "d80afa68-3631-4382-a949-2715061592a1",
                    "label" : "momWorkshopId_MomFactoryCode",
                    "code" : "MomFactoryCode",
                    "bindingPath" : "momWorkshopId.momWorkshopId_MomFactoryCode",
                    "bindingField" : "momWorkshopId_MomWorkshopId_MomFactoryCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工厂名称",
                    "id" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_MomFactoryName",
                    "originalId" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                    "label" : "momWorkshopId_MomFactoryName",
                    "code" : "MomFactoryName",
                    "bindingPath" : "momWorkshopId.momWorkshopId_MomFactoryName",
                    "bindingField" : "momWorkshopId_MomWorkshopId_MomFactoryName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工厂短名",
                    "id" : "85c31975-fd27-4db2-835a-68dc551b50ad",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_MomFactoryShortName",
                    "originalId" : "85c31975-fd27-4db2-835a-68dc551b50ad",
                    "label" : "momWorkshopId_MomFactoryShortName",
                    "code" : "MomFactoryShortName",
                    "bindingPath" : "momWorkshopId.momWorkshopId_MomFactoryShortName",
                    "bindingField" : "momWorkshopId_MomWorkshopId_MomFactoryShortName"
                  } ],
                  "primary" : "momWorkshopId",
                  "entities" : [ ],
                  "name" : "GCJMSYMGCGL40a6",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkshopId",
                "originalId" : "d8161039-575d-4acd-8d19-155c795847e0",
                "label" : "momWorkshopId",
                "code" : "MomWorkshopId",
                "bindingPath" : "momWorkshopId",
                "bindingField" : "momWorkshopId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "编号",
                "id" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCodeNumber",
                "originalId" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
                "label" : "momCodeNumber",
                "code" : "MomCodeNumber",
                "bindingPath" : "momCodeNumber",
                "bindingField" : "momCodeNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "工号",
                "id" : "39190e99-7bf9-4eeb-897a-945355d654d7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJobNumber",
                "originalId" : "39190e99-7bf9-4eeb-897a-945355d654d7",
                "label" : "momJobNumber",
                "code" : "MomJobNumber",
                "bindingPath" : "momJobNumber",
                "bindingField" : "momJobNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "部件号",
                "id" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber",
                "originalId" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
                "label" : "momPartNumber",
                "code" : "MomPartNumber",
                "bindingPath" : "momPartNumber",
                "bindingField" : "momPartNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "检查工序",
                "id" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InspectionProcess",
                "originalId" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                "label" : "inspectionProcess",
                "code" : "InspectionProcess",
                "bindingPath" : "inspectionProcess",
                "bindingField" : "inspectionProcess"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "问题描述",
                "id" : "1e81b520-c7f8-4447-92fe-95e6c5c7677b",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "ProblemDescription",
                "originalId" : "1e81b520-c7f8-4447-92fe-95e6c5c7677b",
                "label" : "problemDescription",
                "code" : "ProblemDescription",
                "bindingPath" : "problemDescription",
                "bindingField" : "problemDescription"
              }, {
                "$type" : "ComplexField",
                "name" : "整改前图片",
                "id" : "53d12057-6d63-403b-ba2b-ca8417657def",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AttachmentInfo53d1",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件Id",
                    "id" : "53d12057-4fd6-49ff-a18a-f466a068f905",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "PictureBeforeRectification.AttachmentId",
                    "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                    "label" : "attachmentId",
                    "code" : "AttachmentId",
                    "bindingPath" : "pictureBeforeRectification.attachmentId",
                    "bindingField" : "pictureBeforeRectification_AttachmentId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件名称",
                    "id" : "53d12057-1497-4526-86f9-290aab400e0b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 128,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "PictureBeforeRectification.FileName",
                    "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                    "label" : "fileName",
                    "code" : "FileName",
                    "bindingPath" : "pictureBeforeRectification.fileName",
                    "bindingField" : "pictureBeforeRectification_FileName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件大小",
                    "id" : "53d12057-dd56-4cab-a54b-577a65f9eb6e",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 128,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 8
                    },
                    "path" : "PictureBeforeRectification.FileSize",
                    "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                    "label" : "fileSize",
                    "code" : "FileSize",
                    "bindingPath" : "pictureBeforeRectification.fileSize",
                    "bindingField" : "pictureBeforeRectification_FileSize"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件上传时间",
                    "id" : "53d12057-a1f5-4f6c-9c82-ddb10864c652",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "PictureBeforeRectification.FileCreateTime",
                    "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                    "label" : "fileCreateTime",
                    "code" : "FileCreateTime",
                    "bindingPath" : "pictureBeforeRectification.fileCreateTime",
                    "bindingField" : "pictureBeforeRectification_FileCreateTime"
                  } ],
                  "displayName" : "附件信息"
                },
                "path" : "PictureBeforeRectification",
                "originalId" : "53d12057-6d63-403b-ba2b-ca8417657def",
                "label" : "pictureBeforeRectification",
                "code" : "PictureBeforeRectification",
                "bindingPath" : "pictureBeforeRectification",
                "bindingField" : "pictureBeforeRectification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "检查人",
                "id" : "30d8b174-77b8-4082-ac58-33b9ce546454",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomChecker",
                "originalId" : "30d8b174-77b8-4082-ac58-33b9ce546454",
                "label" : "momChecker",
                "code" : "MomChecker",
                "bindingPath" : "momChecker",
                "bindingField" : "momChecker"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "检查时间",
                "id" : "084a6342-682c-4321-85e1-3371a6b22bd2",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomCheckTime",
                "originalId" : "084a6342-682c-4321-85e1-3371a6b22bd2",
                "label" : "momCheckTime",
                "code" : "MomCheckTime",
                "bindingPath" : "momCheckTime",
                "bindingField" : "momCheckTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "确认时间",
                "id" : "f4bfc9dc-6588-4744-90e8-61444a262a14",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomConfirmTime",
                "originalId" : "f4bfc9dc-6588-4744-90e8-61444a262a14",
                "label" : "momConfirmTime",
                "code" : "MomConfirmTime",
                "bindingPath" : "momConfirmTime",
                "bindingField" : "momConfirmTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "确认人",
                "id" : "a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomConfirmUser",
                "originalId" : "a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99",
                "label" : "momConfirmUser",
                "code" : "MomConfirmUser",
                "bindingPath" : "momConfirmUser",
                "bindingField" : "momConfirmUser"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "整改措施",
                "id" : "69b9a914-7c93-4171-88ee-de3b574b73aa",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "RectificationMeasures",
                "originalId" : "69b9a914-7c93-4171-88ee-de3b574b73aa",
                "label" : "rectificationMeasures",
                "code" : "RectificationMeasures",
                "bindingPath" : "rectificationMeasures",
                "bindingField" : "rectificationMeasures"
              }, {
                "$type" : "ComplexField",
                "name" : "整改后图片",
                "id" : "47253ae2-be35-4113-85fb-0d9404832fea",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AttachmentInfo4725",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件Id",
                    "id" : "47253ae2-4fd6-49ff-a18a-f466a068f905",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "PictureAfterRectification.AttachmentId",
                    "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                    "label" : "attachmentId",
                    "code" : "AttachmentId",
                    "bindingPath" : "pictureAfterRectification.attachmentId",
                    "bindingField" : "pictureAfterRectification_AttachmentId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件名称",
                    "id" : "47253ae2-1497-4526-86f9-290aab400e0b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 128,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "PictureAfterRectification.FileName",
                    "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                    "label" : "fileName",
                    "code" : "FileName",
                    "bindingPath" : "pictureAfterRectification.fileName",
                    "bindingField" : "pictureAfterRectification_FileName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件大小",
                    "id" : "47253ae2-dd56-4cab-a54b-577a65f9eb6e",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 128,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 8
                    },
                    "path" : "PictureAfterRectification.FileSize",
                    "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                    "label" : "fileSize",
                    "code" : "FileSize",
                    "bindingPath" : "pictureAfterRectification.fileSize",
                    "bindingField" : "pictureAfterRectification_FileSize"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "附件上传时间",
                    "id" : "47253ae2-a1f5-4f6c-9c82-ddb10864c652",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "PictureAfterRectification.FileCreateTime",
                    "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                    "label" : "fileCreateTime",
                    "code" : "FileCreateTime",
                    "bindingPath" : "pictureAfterRectification.fileCreateTime",
                    "bindingField" : "pictureAfterRectification_FileCreateTime"
                  } ],
                  "displayName" : "附件信息"
                },
                "path" : "PictureAfterRectification",
                "originalId" : "47253ae2-be35-4113-85fb-0d9404832fea",
                "label" : "pictureAfterRectification",
                "code" : "PictureAfterRectification",
                "bindingPath" : "pictureAfterRectification",
                "bindingField" : "pictureAfterRectification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "处理情况",
                "id" : "453fbb3a-d59a-41f9-8ef6-07605fc231de",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "HandlingSituation",
                "originalId" : "453fbb3a-d59a-41f9-8ef6-07605fc231de",
                "label" : "handlingSituation",
                "code" : "HandlingSituation",
                "bindingPath" : "handlingSituation",
                "bindingField" : "handlingSituation"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "处理状态",
                "id" : "43e8a57e-aee1-4327-a6b7-2b44781556cf",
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
                    "name" : "未处理",
                    "value" : "0"
                  }, {
                    "name" : "处理中",
                    "value" : "1"
                  }, {
                    "name" : "已处理",
                    "value" : "2"
                  } ]
                },
                "path" : "ProcessingStatus",
                "originalId" : "43e8a57e-aee1-4327-a6b7-2b44781556cf",
                "label" : "processingStatus",
                "code" : "ProcessingStatus",
                "bindingPath" : "processingStatus",
                "bindingField" : "processingStatus"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "车间短名",
                "id" : "db993bfd-8987-4e58-a132-5d6951a65ed2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "CJShortName",
                "originalId" : "db993bfd-8987-4e58-a132-5d6951a65ed2",
                "label" : "cjShortName",
                "code" : "CJShortName",
                "bindingPath" : "cjShortName",
                "bindingField" : "cjShortName"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "整改前图片",
                "id" : "383af598-4261-4274-a5e7-ac7af9012c68",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : true,
                    "name" : "主键",
                    "id" : "e6b87586-fac2-45c5-9f6c-9a8a45715fe7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "e6b87586-fac2-45c5-9f6c-9a8a45715fe7",
                    "label" : "id",
                    "code" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "e0d30586-026c-4367-9c82-d9ca7459199f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "e0d30586-026c-4367-9c82-d9ca7459199f",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "附件信息",
                    "id" : "5181cd25-1233-4160-b130-ff6a2f232b64",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfo5181",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件Id",
                        "id" : "5181cd25-4fd6-49ff-a18a-f466a068f905",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FileInfo.AttachmentId",
                        "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                        "label" : "attachmentId",
                        "code" : "AttachmentId",
                        "bindingPath" : "fileInfo.attachmentId",
                        "bindingField" : "fileInfo_AttachmentId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件名称",
                        "id" : "5181cd25-1497-4526-86f9-290aab400e0b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 128,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FileInfo.FileName",
                        "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                        "label" : "fileName",
                        "code" : "FileName",
                        "bindingPath" : "fileInfo.fileName",
                        "bindingField" : "fileInfo_FileName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件大小",
                        "id" : "5181cd25-dd56-4cab-a54b-577a65f9eb6e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 128,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 8
                        },
                        "path" : "FileInfo.FileSize",
                        "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                        "label" : "fileSize",
                        "code" : "FileSize",
                        "bindingPath" : "fileInfo.fileSize",
                        "bindingField" : "fileInfo_FileSize"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件上传时间",
                        "id" : "5181cd25-a1f5-4f6c-9c82-ddb10864c652",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "FileInfo.FileCreateTime",
                        "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                        "label" : "fileCreateTime",
                        "code" : "FileCreateTime",
                        "bindingPath" : "fileInfo.fileCreateTime",
                        "bindingField" : "fileInfo_FileCreateTime"
                      } ],
                      "displayName" : "附件信息"
                    },
                    "path" : "FileInfo",
                    "originalId" : "5181cd25-1233-4160-b130-ff6a2f232b64",
                    "label" : "fileInfo",
                    "code" : "FileInfo",
                    "bindingPath" : "fileInfo",
                    "bindingField" : "fileInfo"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "PictureBefore",
                  "displayName" : "整改前图片"
                },
                "label" : "pictureBefores",
                "code" : "PictureBefore"
              }, {
                "name" : "整改后图片",
                "id" : "b64f6137-0097-47ed-9ccb-327b79fed02f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : true,
                    "name" : "主键",
                    "id" : "c64244cc-9f8e-4255-b10c-d251ac24da2e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "c64244cc-9f8e-4255-b10c-d251ac24da2e",
                    "label" : "id",
                    "code" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "f3f70a89-dc2b-4407-90fe-323051afa176",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "f3f70a89-dc2b-4407-90fe-323051afa176",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "附件信息",
                    "id" : "191be70a-6a10-4950-b513-0dd96aeb8eb7",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfo191b",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件Id",
                        "id" : "191be70a-4fd6-49ff-a18a-f466a068f905",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FileInfo.AttachmentId",
                        "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                        "label" : "attachmentId",
                        "code" : "AttachmentId",
                        "bindingPath" : "fileInfo.attachmentId",
                        "bindingField" : "fileInfo_AttachmentId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件名称",
                        "id" : "191be70a-1497-4526-86f9-290aab400e0b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 128,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "FileInfo.FileName",
                        "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                        "label" : "fileName",
                        "code" : "FileName",
                        "bindingPath" : "fileInfo.fileName",
                        "bindingField" : "fileInfo_FileName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件大小",
                        "id" : "191be70a-dd56-4cab-a54b-577a65f9eb6e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 128,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 8
                        },
                        "path" : "FileInfo.FileSize",
                        "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                        "label" : "fileSize",
                        "code" : "FileSize",
                        "bindingPath" : "fileInfo.fileSize",
                        "bindingField" : "fileInfo_FileSize"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "附件上传时间",
                        "id" : "191be70a-a1f5-4f6c-9c82-ddb10864c652",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "FileInfo.FileCreateTime",
                        "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                        "label" : "fileCreateTime",
                        "code" : "FileCreateTime",
                        "bindingPath" : "fileInfo.fileCreateTime",
                        "bindingField" : "fileInfo_FileCreateTime"
                      } ],
                      "displayName" : "附件信息"
                    },
                    "path" : "FileInfo",
                    "originalId" : "191be70a-6a10-4950-b513-0dd96aeb8eb7",
                    "label" : "fileInfo",
                    "code" : "FileInfo",
                    "bindingPath" : "fileInfo",
                    "bindingField" : "fileInfo"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "PictureAfter",
                  "displayName" : "整改后图片"
                },
                "label" : "pictureAfters",
                "code" : "PictureAfter"
              } ],
              "name" : "DGMOMGLSYMWTQDFK104",
              "displayName" : "104问题清单反馈表"
            },
            "label" : "dgmomglsymwtqdfK104s",
            "code" : "DGMOMGLSYMWTQDFK104"
          } ],
          "variables" : [ ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/WTQDFKList104_frm",
          "code" : "WTQDFKList104_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "WTQDFKList104_state_machine",
          "name" : "104问题清单反馈列表_frm",
          "uri" : "fb936f3b-5c17-49de-918f-80c51e1fd498",
          "code" : "WTQDFKList104_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "104问题清单反馈表",
          "fields" : [ ],
          "stateMachine" : "WTQDFKList104_state_machine",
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
              "value" : true,
              "defaultValue" : "true"
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : false,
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
              "value" : "26669d53-7544-4a99-991c-a966889397c1",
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
              "value" : "26669d53-7544-4a99-991c-a966889397c1",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "af9d9c87-c9e1-41b3-9ba7-8f9d37c8f901",
            "code" : "rootviewmodelRemoveRows1",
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
              "value" : "#{root-component}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "删除成功",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "072a1b99-fc4d-4107-999e-73e1d77ed937",
            "code" : "rootOpenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8015",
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
            "id" : "22e52872-a5b8-44e7-a68c-635440f86dc6",
            "code" : "rootOpenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8015",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "695ba1a2-f74d-460e-b5ae-3a43aadacf2d",
            "code" : "rootOpenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8015",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "29472348-0d3f-4c9e-a0f0-a4b5d337b788",
            "code" : "rootviewmodeltoolBarItemClick31",
            "name" : "查看点击事件21",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "0dacce4a-6d53-4d72-af15-534084f277f9",
            "code" : "rootviewmodeltoolBarItemClick21",
            "name" : "编辑点击事件21",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "9571831a-6db5-42f1-b995-e7d5c196f390",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "删除点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "c0d2d5f4-0411-45d6-9f2a-0af9e1b862f6",
            "code" : "rootMyinit1",
            "name" : "自定义初始化查询1",
            "params" : [ ],
            "handlerName" : "myinit",
            "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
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
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "104问题清单反馈表",
          "fields" : [ {
            "type" : "Form",
            "id" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
            "fieldName" : "billStatus_BillState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
            "fieldName" : "momWorkshopId_MomWorkshopId_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "责任部门"
            }
          }, {
            "type" : "Form",
            "id" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
            "fieldName" : "momCodeNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "质量问题编号"
            }
          }, {
            "type" : "Form",
            "id" : "39190e99-7bf9-4eeb-897a-945355d654d7",
            "fieldName" : "momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
            "fieldName" : "momPartNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件图号"
            }
          }, {
            "type" : "Form",
            "id" : "e8c47333-f1e9-467b-b139-1760448af1a7",
            "fieldName" : "inspectionProcess",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1e81b520-c7f8-4447-92fe-95e6c5c7677b",
            "fieldName" : "problemDescription",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "30d8b174-77b8-4082-ac58-33b9ce546454",
            "fieldName" : "momChecker",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "检查员"
            }
          }, {
            "type" : "Form",
            "id" : "084a6342-682c-4321-85e1-3371a6b22bd2",
            "fieldName" : "momCheckTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "69b9a914-7c93-4171-88ee-de3b574b73aa",
            "fieldName" : "rectificationMeasures",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "453fbb3a-d59a-41f9-8ef6-07605fc231de",
            "fieldName" : "handlingSituation",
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
            "id" : "1d888246-c3a1-401e-b495-2ea49796e2b1",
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
          "onInit" : "rootMyinit1",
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
                  "id" : "56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5",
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
                  "id" : "5b6a1d28-9527-432b-b27c-0bc8a875f57a",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "5b6a1d28-9527-432b-b27c-0bc8a875f57a",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "状态",
                  "control" : {
                    "id" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "待提交",
                      "value" : "Billing"
                    }, {
                      "name" : "审批中",
                      "value" : "SubmitApproval"
                    }, {
                      "name" : "已完成",
                      "value" : "Approved"
                    }, {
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
                  "id" : "7b8012c0-ad8f-4da3-a430-c8a7f2162135",
                  "labelCode" : "ProcessInstance.ProcessInstance",
                  "code" : "ProcessInstance",
                  "name" : "流程实例",
                  "control" : {
                    "id" : "7b8012c0-ad8f-4da3-a430-c8a7f2162135",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ae2a9d7b-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "ae2a9d7b-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "ae2a9d7b-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "ae2a9d7b-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ae2a9d7b-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "ae2a9d7b-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "7396bedf-e312-49a1-83c0-8c9b11f5f793",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "7396bedf-e312-49a1-83c0-8c9b11f5f793",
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
                  "id" : "40a68c2e-d92b-47e6-b25e-df224b860bfc",
                  "labelCode" : "MomWorkshopId.MomWorkshopId",
                  "code" : "MomWorkshopId",
                  "name" : "车间id",
                  "control" : {
                    "id" : "40a68c2e-d92b-47e6-b25e-df224b860bfc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1b8013f1-b0fe-4e7d-9e54-ea3799de411c",
                  "labelCode" : "MomWorkshopId.MomWorkshopId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "1b8013f1-b0fe-4e7d-9e54-ea3799de411c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d80afa68-3631-4382-a949-2715061592a1",
                  "labelCode" : "MomWorkshopId.MomWorkshopId_MomFactoryCode",
                  "code" : "MomFactoryCode",
                  "name" : "工厂编码",
                  "control" : {
                    "id" : "d80afa68-3631-4382-a949-2715061592a1",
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
                  "id" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                  "labelCode" : "MomWorkshopId.MomWorkshopId_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "责任部门",
                  "control" : {
                    "id" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                    "uri" : "DGMOMGLSYMWTQDFK104.momWorkshopId_MomWorkshopId_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "displayName" : "工厂帮助",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyGChelp",
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "mapFields" : null,
                    "displayFields" : "",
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
                  "id" : "85c31975-fd27-4db2-835a-68dc551b50ad",
                  "labelCode" : "MomWorkshopId.MomWorkshopId_MomFactoryShortName",
                  "code" : "MomFactoryShortName",
                  "name" : "工厂短名",
                  "control" : {
                    "id" : "85c31975-fd27-4db2-835a-68dc551b50ad",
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
                  "id" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "质量问题编号",
                  "control" : {
                    "id" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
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
                  "id" : "39190e99-7bf9-4eeb-897a-945355d654d7",
                  "labelCode" : "MomJobNumber",
                  "code" : "MomJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "39190e99-7bf9-4eeb-897a-945355d654d7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
                  "labelCode" : "MomPartNumber",
                  "code" : "MomPartNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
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
                  "id" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                  "labelCode" : "InspectionProcess",
                  "code" : "InspectionProcess",
                  "name" : "检查工序",
                  "control" : {
                    "id" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "53d12057-4fd6-49ff-a18a-f466a068f905",
                  "labelCode" : "PictureBeforeRectification.AttachmentId",
                  "code" : "AttachmentId",
                  "name" : "附件Id",
                  "control" : {
                    "id" : "53d12057-4fd6-49ff-a18a-f466a068f905",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "53d12057-1497-4526-86f9-290aab400e0b",
                  "labelCode" : "PictureBeforeRectification.FileName",
                  "code" : "FileName",
                  "name" : "附件名称",
                  "control" : {
                    "id" : "53d12057-1497-4526-86f9-290aab400e0b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "53d12057-dd56-4cab-a54b-577a65f9eb6e",
                  "labelCode" : "PictureBeforeRectification.FileSize",
                  "code" : "FileSize",
                  "name" : "附件大小",
                  "control" : {
                    "id" : "53d12057-dd56-4cab-a54b-577a65f9eb6e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 8,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "53d12057-a1f5-4f6c-9c82-ddb10864c652",
                  "labelCode" : "PictureBeforeRectification.FileCreateTime",
                  "code" : "FileCreateTime",
                  "name" : "附件上传时间",
                  "control" : {
                    "id" : "53d12057-a1f5-4f6c-9c82-ddb10864c652",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "FileCreateTime",
                    "endFieldCode" : "FileCreateTime"
                  }
                }, {
                  "id" : "30d8b174-77b8-4082-ac58-33b9ce546454",
                  "labelCode" : "MomChecker",
                  "code" : "MomChecker",
                  "name" : "检查人",
                  "control" : {
                    "id" : "30d8b174-77b8-4082-ac58-33b9ce546454",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "084a6342-682c-4321-85e1-3371a6b22bd2",
                  "labelCode" : "MomCheckTime",
                  "code" : "MomCheckTime",
                  "name" : "检查时间",
                  "control" : {
                    "id" : "084a6342-682c-4321-85e1-3371a6b22bd2",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomCheckTime",
                    "endFieldCode" : "MomCheckTime"
                  }
                }, {
                  "id" : "f4bfc9dc-6588-4744-90e8-61444a262a14",
                  "labelCode" : "MomConfirmTime",
                  "code" : "MomConfirmTime",
                  "name" : "确认时间",
                  "control" : {
                    "id" : "f4bfc9dc-6588-4744-90e8-61444a262a14",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomConfirmTime",
                    "endFieldCode" : "MomConfirmTime"
                  }
                }, {
                  "id" : "a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99",
                  "labelCode" : "MomConfirmUser",
                  "code" : "MomConfirmUser",
                  "name" : "确认人",
                  "control" : {
                    "id" : "a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "47253ae2-4fd6-49ff-a18a-f466a068f905",
                  "labelCode" : "PictureAfterRectification.AttachmentId",
                  "code" : "AttachmentId",
                  "name" : "附件Id",
                  "control" : {
                    "id" : "47253ae2-4fd6-49ff-a18a-f466a068f905",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "47253ae2-1497-4526-86f9-290aab400e0b",
                  "labelCode" : "PictureAfterRectification.FileName",
                  "code" : "FileName",
                  "name" : "附件名称",
                  "control" : {
                    "id" : "47253ae2-1497-4526-86f9-290aab400e0b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "47253ae2-dd56-4cab-a54b-577a65f9eb6e",
                  "labelCode" : "PictureAfterRectification.FileSize",
                  "code" : "FileSize",
                  "name" : "附件大小",
                  "control" : {
                    "id" : "47253ae2-dd56-4cab-a54b-577a65f9eb6e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 8,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "47253ae2-a1f5-4f6c-9c82-ddb10864c652",
                  "labelCode" : "PictureAfterRectification.FileCreateTime",
                  "code" : "FileCreateTime",
                  "name" : "附件上传时间",
                  "control" : {
                    "id" : "47253ae2-a1f5-4f6c-9c82-ddb10864c652",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "FileCreateTime",
                    "endFieldCode" : "FileCreateTime"
                  }
                }, {
                  "id" : "43e8a57e-aee1-4327-a6b7-2b44781556cf",
                  "labelCode" : "ProcessingStatus",
                  "code" : "ProcessingStatus",
                  "name" : "处理状态",
                  "control" : {
                    "id" : "43e8a57e-aee1-4327-a6b7-2b44781556cf",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未处理",
                      "value" : "0"
                    }, {
                      "name" : "处理中",
                      "value" : "1"
                    }, {
                      "name" : "已处理",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "状态",
                  "control" : {
                    "id" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "待提交",
                      "value" : "Billing"
                    }, {
                      "name" : "审批中",
                      "value" : "SubmitApproval"
                    }, {
                      "name" : "已完成",
                      "value" : "Approved"
                    }, {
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
                  "id" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                  "labelCode" : "MomWorkshopId.MomWorkshopId_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "责任部门",
                  "control" : {
                    "id" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                    "uri" : "DGMOMGLSYMWTQDFK104.momWorkshopId_MomWorkshopId_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "displayName" : "工厂帮助",
                    "type" : "ViewObject",
                    "helpCode" : "DgYjyGChelp",
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "mapFields" : null,
                    "displayFields" : "",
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
                  "id" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "质量问题编号",
                  "control" : {
                    "id" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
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
                  "id" : "39190e99-7bf9-4eeb-897a-945355d654d7",
                  "labelCode" : "MomJobNumber",
                  "code" : "MomJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "39190e99-7bf9-4eeb-897a-945355d654d7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
                  "labelCode" : "MomPartNumber",
                  "code" : "MomPartNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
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
                  "id" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                  "labelCode" : "InspectionProcess",
                  "code" : "InspectionProcess",
                  "name" : "检查工序",
                  "control" : {
                    "id" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "WTQDFKList104",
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
                "hideOrgselector" : false,
                "__parentId__" : "query-scheme-section"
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
              },
              "__parentId__" : "root-layout"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'质量问题单'}}</h4>",
                    "__parentId__" : "header-title-container"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false,
                  "__parentId__" : "header-nav"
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
                    "click" : "rootOpenDialog1",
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
                    "click" : "rootviewmodeltoolBarItemClick21",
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
                    "click" : "rootviewmodeltoolBarItemClick31",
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
                    "click" : "rootviewmodeltoolBarItemClick1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canApprove']",
                    "text" : "提交审批",
                    "visible" : true,
                    "click" : "submitWithBizDefKey1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancelApprove']",
                    "text" : "取消提交审批",
                    "visible" : false,
                    "click" : "cancelSubmitWithDataId1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default",
                  "__parentId__" : "header-nav"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false,
                "__parentId__" : "page-header"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "root-layout"
            }, {
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "modalcontainer_8015",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "WTQDFKWH104-kaj7-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "WTQDFKWH104-kaj7-component-WTQDFKWH104-root-component",
                "__parentId__" : "page-main"
              }, {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true,
                "__parentId__" : "page-main"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "root-layout"
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false,
            "__parentId__" : "root-component"
          } ],
          "appearance" : {
            "class" : "",
            "style" : ""
          },
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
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
              "dataSource" : "dgmomglsymwtqdfK104s",
              "fields" : [ {
                "id" : "momWorkshopId_MomWorkshopId_MomFactoryName_80d5d2ce_n193",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "责任部门",
                "captionTemplate" : null,
                "dataField" : "momWorkshopId.momWorkshopId_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkshopId_MomWorkshopId_MomFactoryName",
                  "field" : "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
                  "fullPath" : "MomWorkshopId.MomWorkshopId_MomFactoryName"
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
                "hAlign" : "center",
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
                "id" : "momCodeNumber_6a981bc7_vi30",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "质量问题编号",
                "captionTemplate" : null,
                "dataField" : "momCodeNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCodeNumber",
                  "field" : "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
                  "fullPath" : "MomCodeNumber"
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
                "hAlign" : "center",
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
                "id" : "momJobNumber_39190e99_3my3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momJobNumber",
                  "field" : "39190e99-7bf9-4eeb-897a-945355d654d7",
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
                "hAlign" : "center",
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
                "id" : "momPartNumber_7036a745_2166",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momPartNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "7036a745-600c-4d09-a592-b97fa1e5d7d7",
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
                "hAlign" : "center",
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
                "id" : "billStatus_BillState_e88eb2cf_ewhc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "状态",
                "captionTemplate" : null,
                "dataField" : "billStatus.billState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "billStatus_BillState",
                  "field" : "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
                  "fullPath" : "BillStatus.BillState"
                },
                "enumData" : [ {
                  "name" : "待提交",
                  "value" : "Billing"
                }, {
                  "name" : "审批中",
                  "value" : "SubmitApproval"
                }, {
                  "name" : "已完成",
                  "value" : "Approved"
                }, {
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
                "hAlign" : "center",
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
                "id" : "inspectionProcess_e8c47333_xs6s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检查工序",
                "captionTemplate" : null,
                "dataField" : "inspectionProcess",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "inspectionProcess",
                  "field" : "e8c47333-f1e9-467b-b139-1760448af1a7",
                  "fullPath" : "InspectionProcess"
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
                "hAlign" : "center",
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
                "id" : "problemDescription_1e81b520_ojro",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "问题描述",
                "captionTemplate" : null,
                "dataField" : "problemDescription",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "problemDescription",
                  "field" : "1e81b520-c7f8-4447-92fe-95e6c5c7677b",
                  "fullPath" : "ProblemDescription"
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
                "hAlign" : "center",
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
                "id" : "momChecker_30d8b174_xzp7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检查员",
                "captionTemplate" : null,
                "dataField" : "momChecker",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momChecker",
                  "field" : "30d8b174-77b8-4082-ac58-33b9ce546454",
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
                "hAlign" : "center",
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
                "id" : "momCheckTime_084a6342_ayay",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检查时间",
                "captionTemplate" : null,
                "dataField" : "momCheckTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCheckTime",
                  "field" : "084a6342-682c-4321-85e1-3371a6b22bd2",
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
                "hAlign" : "center",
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
                "id" : "rectificationMeasures_69b9a914_5h9y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "整改措施",
                "captionTemplate" : null,
                "dataField" : "rectificationMeasures",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "rectificationMeasures",
                  "field" : "69b9a914-7c93-4171-88ee-de3b574b73aa",
                  "fullPath" : "RectificationMeasures"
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
                "hAlign" : "center",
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
                "id" : "handlingSituation_453fbb3a_i183",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "处理情况",
                "captionTemplate" : null,
                "dataField" : "handlingSituation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "handlingSituation",
                  "field" : "453fbb3a-d59a-41f9-8ef6-07605fc231de",
                  "fullPath" : "HandlingSituation"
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
                "hAlign" : "center",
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
              "showFilterBar" : true,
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
              "commandColumnWidth" : 150,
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
              "enableSetMultiHeaders" : false,
              "__parentId__" : "data-grid-section"
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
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
            "host" : "af9d9c87-c9e1-41b3-9ba7-8f9d37c8f901",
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
          }, {
            "host" : "1d888246-c3a1-401e-b495-2ea49796e2b1",
            "handler" : "viewProcess"
          } ],
          "code" : "ApproveController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebApprove"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "072a1b99-fc4d-4107-999e-73e1d77ed937",
            "handler" : "openDialog"
          }, {
            "host" : "22e52872-a5b8-44e7-a68c-635440f86dc6",
            "handler" : "openDialog"
          }, {
            "host" : "695ba1a2-f74d-460e-b5ae-3a43aadacf2d",
            "handler" : "openDialog"
          } ]
        }, {
          "id" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "WTQDFKList104_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "29472348-0d3f-4c9e-a0f0-a4b5d337b788",
            "handler" : "toolBarItemClick3"
          }, {
            "host" : "0dacce4a-6d53-4d72-af15-534084f277f9",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "9571831a-6db5-42f1-b995-e7d5c196f390",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "c0d2d5f4-0411-45d6-9f2a-0af9e1b862f6",
            "handler" : "myinit"
          } ],
          "code" : "WTQDFKList104_frm_Controller",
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
          "commands" : [ {
            "code" : "load",
            "name" : "load",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "WTQDFKWH104-kaj7-component",
          "subscribeOn" : "save",
          "targetComponent" : "WTQDFKList104",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "10c3cc62-bd15-44f5-ac85-b9f27060eea4",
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
                "id" : "072a1b99-fc4d-4107-999e-73e1d77ed937",
                "label" : "rootOpenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_8015",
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
                "id" : "0dacce4a-6d53-4d72-af15-534084f277f9",
                "label" : "rootviewmodeltoolBarItemClick21",
                "name" : "编辑点击事件21",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "label" : "WTQDFKList104_frm_Controller",
                "name" : "104问题清单反馈列表_frm_Controller"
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
                "id" : "29472348-0d3f-4c9e-a0f0-a4b5d337b788",
                "label" : "rootviewmodeltoolBarItemClick31",
                "name" : "查看点击事件21",
                "handlerName" : "toolBarItemClick3",
                "params" : [ ],
                "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "label" : "WTQDFKList104_frm_Controller",
                "name" : "104问题清单反馈列表_frm_Controller"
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
                "id" : "9571831a-6db5-42f1-b995-e7d5c196f390",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "删除点击事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "label" : "WTQDFKList104_frm_Controller",
                "name" : "104问题清单反馈列表_frm_Controller"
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
                  "value" : "26669d53-7544-4a99-991c-a966889397c1",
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
                  "value" : "26669d53-7544-4a99-991c-a966889397c1",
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
                "id" : "c0d2d5f4-0411-45d6-9f2a-0af9e1b862f6",
                "label" : "rootMyinit1",
                "name" : "自定义初始化查询1",
                "handlerName" : "myinit",
                "params" : [ ],
                "cmpId" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "474be9d5-091f-4e4d-a8a6-be40f8e7f226",
                "label" : "WTQDFKList104_frm_Controller",
                "name" : "104问题清单反馈列表_frm_Controller"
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
        } ],
        "externalComponents" : [ {
          "id" : "WTQDFKWH104-kaj7-component",
          "uri" : "1ed2c571-75a8-4fe7-84a2-2967e816032b",
          "name" : "104问题清单反馈维护",
          "code" : "WTQDFKWH104",
          "fileName" : "WTQDFKWH104.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "declarations" : {
            "events" : [ {
              "code" : "save",
              "name" : "save",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_8015",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqywgzx-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true,
        "formrules" : [ ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false,
        "combineFormMode" : "custom",
        "publishFormProcess" : true
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}