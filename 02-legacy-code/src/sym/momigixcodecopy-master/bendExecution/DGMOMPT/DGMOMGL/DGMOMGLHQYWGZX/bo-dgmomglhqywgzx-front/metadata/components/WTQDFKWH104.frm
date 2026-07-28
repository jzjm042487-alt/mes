{
  "Header" : {
    "Code" : "WTQDFKWH104",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "104问题清单反馈维护",
    "FileName" : "WTQDFKWH104.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : true,
    "NameLanguage" : null,
    "ID" : "1ed2c571-75a8-4fe7-84a2-2967e816032b",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "43326fa2-d203-419b-b09b-f2d21e27af8c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "WTQDFKWH104.frm",
      "Name" : "WTQDFKWH104.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "1ed2c571-75a8-4fe7-84a2-2967e816032b",
    "Contents" : {
      "module" : {
        "id" : "WTQDFKWH104",
        "code" : "WTQDFKWH104",
        "name" : "104问题清单反馈维护",
        "caption" : "104问题清单反馈维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-07-22T06:16:14.708Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "27d6623c-edfa-49b6-85ea-e0dcaf2b4d1e",
          "eapiCode" : "WTQDFKWH104_frm",
          "eapiName" : "104问题清单反馈维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "104问题清单反馈维护_frm",
          "id" : "2ea1c722-e635-438c-a3ea-f8a954af4a5d",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "104问题清单反馈表",
            "id" : "73681b0e-99b8-44f5-9c6b-399cc5f9361c",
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
                "id" : "bd860e09-e457-42a7-8b73-28fafd81ed2d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "bd860e09-e457-42a7-8b73-28fafd81ed2d",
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
                "id" : "4cf46c8a-0267-4a03-96f0-15a8a1215e8d",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "4cf46c8a-0267-4a03-96f0-15a8a1215e8d",
                "label" : "version",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "f962e79f-3d71-45c6-8e3f-3d6247167920",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateF962",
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
                    "id" : "f962e79f-0101-468f-ae3f-40c76c0f06b0",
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
                "originalId" : "f962e79f-3d71-45c6-8e3f-3d6247167920",
                "label" : "billStatus",
                "code" : "BillStatus",
                "bindingPath" : "billStatus",
                "bindingField" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "f9dcfa0f-8091-44dc-98f9-1cb08e984868",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceF9dc",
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
                    "id" : "f9dcfa0f-ad8f-4da3-a430-c8a7f2162135",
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
                "originalId" : "f9dcfa0f-8091-44dc-98f9-1cb08e984868",
                "label" : "processInstance",
                "code" : "ProcessInstance",
                "bindingPath" : "processInstance",
                "bindingField" : "processInstance"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "72d154df-8b50-45dc-a6c6-8cfd3f234cc1",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo72d1",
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
                    "id" : "72d154df-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "72d154df-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "72d154df-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "72d154df-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "72d154df-8b50-45dc-a6c6-8cfd3f234cc1",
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
                "id" : "0f4e9a10-13c4-4802-acaf-ff38bda6ff97",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "0f4e9a10-13c4-4802-acaf-ff38bda6ff97",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "车间id",
                "id" : "afed1821-ae18-4253-aa10-2e771e2d1884",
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
                    "id" : "7607762b-2dcb-4bf7-878c-a6d030eb8da8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_ID",
                    "originalId" : "7607762b-2dcb-4bf7-878c-a6d030eb8da8",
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
                    "id" : "23353306-b010-4fad-89c3-c756a4b6fca7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_MomFactoryCode",
                    "originalId" : "23353306-b010-4fad-89c3-c756a4b6fca7",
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
                    "id" : "2bad8f76-6507-4d9a-a40a-4a12ceea8860",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_MomFactoryName",
                    "originalId" : "2bad8f76-6507-4d9a-a40a-4a12ceea8860",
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
                    "id" : "da20204e-4083-4aa8-b56f-b0b977eb80aa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshopId.MomWorkshopId_MomFactoryShortName",
                    "originalId" : "da20204e-4083-4aa8-b56f-b0b977eb80aa",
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
                "originalId" : "afed1821-ae18-4253-aa10-2e771e2d1884",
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
                "id" : "a7eed045-4e36-45c3-83ec-9f9f2af2ba82",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCodeNumber",
                "originalId" : "a7eed045-4e36-45c3-83ec-9f9f2af2ba82",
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
                "id" : "1ab4c28b-a1e8-4c8c-92e0-4c467ad997bc",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJobNumber",
                "originalId" : "1ab4c28b-a1e8-4c8c-92e0-4c467ad997bc",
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
                "id" : "26ee2864-3acf-407d-b5d8-5b2e95b691b3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber",
                "originalId" : "26ee2864-3acf-407d-b5d8-5b2e95b691b3",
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
                "id" : "817b23a3-2134-46cb-9db7-b9ab5245d2d0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InspectionProcess",
                "originalId" : "817b23a3-2134-46cb-9db7-b9ab5245d2d0",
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
                "id" : "18cc4040-f048-4cec-ac7a-3e096d16caf6",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "ProblemDescription",
                "originalId" : "18cc4040-f048-4cec-ac7a-3e096d16caf6",
                "label" : "problemDescription",
                "code" : "ProblemDescription",
                "bindingPath" : "problemDescription",
                "bindingField" : "problemDescription"
              }, {
                "$type" : "ComplexField",
                "name" : "整改前图片",
                "id" : "3ca13a8f-d20e-45e1-95a9-d3ad0bef91a6",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AttachmentInfo3ca1",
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
                    "id" : "3ca13a8f-4fd6-49ff-a18a-f466a068f905",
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
                    "id" : "3ca13a8f-1497-4526-86f9-290aab400e0b",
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
                    "id" : "3ca13a8f-dd56-4cab-a54b-577a65f9eb6e",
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
                    "id" : "3ca13a8f-a1f5-4f6c-9c82-ddb10864c652",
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
                "originalId" : "3ca13a8f-d20e-45e1-95a9-d3ad0bef91a6",
                "label" : "pictureBeforeRectification",
                "code" : "PictureBeforeRectification",
                "bindingPath" : "pictureBeforeRectification",
                "bindingField" : "pictureBeforeRectification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserName\\\")\",\"sexpr\":\"\"}",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "检查人",
                "id" : "d27b6b4f-f5e6-48c6-a80c-9a1d52807efd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomChecker",
                "originalId" : "d27b6b4f-f5e6-48c6-a80c-9a1d52807efd",
                "label" : "momChecker",
                "code" : "MomChecker",
                "bindingPath" : "momChecker",
                "bindingField" : "momChecker"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "检查时间",
                "id" : "04ba981a-1aa4-40de-8cf7-fdb520d10ee8",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomCheckTime",
                "originalId" : "04ba981a-1aa4-40de-8cf7-fdb520d10ee8",
                "label" : "momCheckTime",
                "code" : "MomCheckTime",
                "bindingPath" : "momCheckTime",
                "bindingField" : "momCheckTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "确认时间",
                "id" : "bff6c988-58d9-4116-8bbb-2f353cfc133f",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomConfirmTime",
                "originalId" : "bff6c988-58d9-4116-8bbb-2f353cfc133f",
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
                "id" : "2f30e85a-cd8e-4da6-b92c-13f7d7fd68ed",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomConfirmUser",
                "originalId" : "2f30e85a-cd8e-4da6-b92c-13f7d7fd68ed",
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
                "id" : "d98dafd2-d7b4-4861-9a4d-e7b2d6c90c60",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "RectificationMeasures",
                "originalId" : "d98dafd2-d7b4-4861-9a4d-e7b2d6c90c60",
                "label" : "rectificationMeasures",
                "code" : "RectificationMeasures",
                "bindingPath" : "rectificationMeasures",
                "bindingField" : "rectificationMeasures"
              }, {
                "$type" : "ComplexField",
                "name" : "整改后图片",
                "id" : "2fe0a338-18cf-4c8d-9ea1-fb2858b6a13e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AttachmentInfo2fe0",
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
                    "id" : "2fe0a338-4fd6-49ff-a18a-f466a068f905",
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
                    "id" : "2fe0a338-1497-4526-86f9-290aab400e0b",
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
                    "id" : "2fe0a338-dd56-4cab-a54b-577a65f9eb6e",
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
                    "id" : "2fe0a338-a1f5-4f6c-9c82-ddb10864c652",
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
                "originalId" : "2fe0a338-18cf-4c8d-9ea1-fb2858b6a13e",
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
                "id" : "d1cd4124-4a0f-4976-91a5-768bf4006423",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "HandlingSituation",
                "originalId" : "d1cd4124-4a0f-4976-91a5-768bf4006423",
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
                "id" : "c8f8ea68-1d3c-4ec0-bac6-d8c2d52e680d",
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
                "originalId" : "c8f8ea68-1d3c-4ec0-bac6-d8c2d52e680d",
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
                "id" : "640dac22-5d7b-4728-a163-24c316394faa",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "CJShortName",
                "originalId" : "640dac22-5d7b-4728-a163-24c316394faa",
                "label" : "cjShortName",
                "code" : "CJShortName",
                "bindingPath" : "cjShortName",
                "bindingField" : "cjShortName"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "整改前图片",
                "id" : "c23067d1-edae-4d6c-bf26-5ff12daa9ade",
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
                    "id" : "825cbeb4-059f-4c82-ae59-68ab4850c75c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "825cbeb4-059f-4c82-ae59-68ab4850c75c",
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
                    "id" : "e7dd3eb1-74ec-4039-a298-3b024de5f6bb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "e7dd3eb1-74ec-4039-a298-3b024de5f6bb",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "附件信息",
                    "id" : "81c1913f-588f-4e19-92bf-fd723673173d",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfo81c1",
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
                        "id" : "81c1913f-4fd6-49ff-a18a-f466a068f905",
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
                        "id" : "81c1913f-1497-4526-86f9-290aab400e0b",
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
                        "id" : "81c1913f-dd56-4cab-a54b-577a65f9eb6e",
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
                        "id" : "81c1913f-a1f5-4f6c-9c82-ddb10864c652",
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
                    "originalId" : "81c1913f-588f-4e19-92bf-fd723673173d",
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
                "id" : "31d5bc90-de2e-41fa-bc45-1438060bcdc9",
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
                    "id" : "7e2121a9-ad09-4116-8cb3-d82905f0578d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "7e2121a9-ad09-4116-8cb3-d82905f0578d",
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
                    "id" : "80cff18d-8be2-45bc-b9cd-2e67b8fffa00",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "80cff18d-8be2-45bc-b9cd-2e67b8fffa00",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "附件信息",
                    "id" : "1e823603-ba15-4e85-afd2-4187d14166a7",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AttachmentInfo1e82",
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
                        "id" : "1e823603-4fd6-49ff-a18a-f466a068f905",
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
                        "id" : "1e823603-1497-4526-86f9-290aab400e0b",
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
                        "id" : "1e823603-dd56-4cab-a54b-577a65f9eb6e",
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
                        "id" : "1e823603-a1f5-4f6c-9c82-ddb10864c652",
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
                    "originalId" : "1e823603-ba15-4e85-afd2-4187d14166a7",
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
          "variables" : [ {
            "$type" : "SimpleField",
            "multiLanguage" : false,
            "defaultValue" : "",
            "editor" : {
              "$type" : "TextBox"
            },
            "readonly" : false,
            "require" : false,
            "name" : "表单流程配置",
            "id" : "9e90b241-a88c-477f-aba5-7e44d52c73dc",
            "type" : {
              "$type" : "StringType",
              "length" : 36,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "bffSysFormConfigId",
            "originalId" : "9e90b241-a88c-477f-aba5-7e44d52c73dc",
            "code" : "bffSysFormConfigId",
            "label" : "bffSysFormConfigId",
            "bindingField" : "bffSysFormConfigId",
            "bindingPath" : "bffSysFormConfigId"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/WTQDFKWH104_frm",
          "code" : "WTQDFKWH104_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "WTQDFKWH104_state_machine",
          "name" : "104问题清单反馈维护_frm",
          "uri" : "18ae28ce-e78b-451c-aebe-2b8c1627cc6d",
          "code" : "WTQDFKWH104_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "104问题清单反馈表",
          "fields" : [ ],
          "stateMachine" : "WTQDFKWH104_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "code" : "WHSave1",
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
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{basic-form-component}/id}",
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
            "isInvalid" : false
          }, {
            "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "code" : "cancelSubmitWithDataId1",
            "name" : "取消提交",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{basic-form-component}/id}",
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
            "isInvalid" : false
          }, {
            "id" : "17c78b31-3093-478d-a99f-39ad026b4482",
            "code" : "rootviewmodelUploadAndBatchAddRows1",
            "name" : "上传并批量新增行1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "pictureBefores/fileInfo",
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
            "id" : "c6074cd0-e377-4de1-b835-93bcde9381e8",
            "code" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
            "name" : "预览指定字段对应的附件1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件UDT字段路径",
              "value" : "pictureAfters/fileInfo",
              "defaultValue" : null
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            }, {
              "name" : "ids",
              "shownName" : "要预览的数据的id数组",
              "value" : "",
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
            "id" : "db7e4973-d35b-43a0-ac65-356e5efa7db4",
            "code" : "rootviewmodelPreviewByAttachmentInfoFieldPath2",
            "name" : "预览指定字段对应的附件2",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件UDT字段路径",
              "value" : "pictureAfters/fileInfo",
              "defaultValue" : null
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            }, {
              "name" : "ids",
              "shownName" : "要预览的数据的id数组",
              "value" : "",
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
            "id" : "adacbc90-359f-451a-b241-27aa028a1d63",
            "code" : "rootviewmodelUploadAndBatchAddRows2",
            "name" : "上传并批量新增行2",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "pictureAfters/fileInfo",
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
            "id" : "1d8f6915-cb1c-419a-af09-cfc2ca891a8b",
            "code" : "rootviewmodelUploadAndBatchAddRows3",
            "name" : "上传并批量新增行3",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "pictureAfters/fileInfo",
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
            "id" : "da0e61ee-752f-4dee-a0e5-83c9a8858188",
            "code" : "rootviewmodelPreviewByAttachmentInfoFieldPath3",
            "name" : "预览指定字段对应的附件3",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件UDT字段路径",
              "value" : "pictureBefores/fileInfo",
              "defaultValue" : null
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root",
              "defaultValue" : null
            }, {
              "name" : "ids",
              "shownName" : "要预览的数据的id数组",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "PreviewByAttachmentInfoFieldPath",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "fc8339c1-fe28-4c9b-89fe-ceea236cb758",
            "code" : "componentOnInit",
            "name" : "组件初始化事件",
            "params" : [ ],
            "handlerName" : "componentOnInit",
            "cmpId" : "c97d0667-c1ea-42a7-980b-b23376e72190",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6b05fe3f-e473-415d-8500-e01927aab4f9",
            "code" : "toolBarItemClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "rectificationMeasures",
              "shownName" : "rectificationMeasures",
              "value" : "{DATA~/#{root-component}/rectificationMeasures}",
              "defaultValue" : null
            }, {
              "name" : "handlingSituation",
              "shownName" : "handlingSituation",
              "value" : "{DATA~/#{root-component}/handlingSituation}",
              "defaultValue" : null
            }, {
              "name" : "pictureafter",
              "shownName" : "pictureafter",
              "value" : "#{pictureafter-mf83-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "c97d0667-c1ea-42a7-980b-b23376e72190",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "cb737f69-fa89-485a-8060-106a8047a8ef",
            "code" : "rootSaveAndClose1",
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
            "isNewGenerated" : false
          } ],
          "states" : [ {
            "id" : "92813a72-c8b4-4095-b911-ebc38f20cdeb",
            "code" : "show",
            "name" : "是否可见",
            "type" : "Boolean",
            "category" : "locale"
          }, {
            "id" : "9e90b241-a88c-477f-aba5-7e44d52c73dc",
            "code" : "bffSysFormConfigId",
            "name" : "表单流程配置",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "104问题清单反馈表",
          "fields" : [ {
            "type" : "Form",
            "id" : "2bad8f76-6507-4d9a-a40a-4a12ceea8860",
            "fieldName" : "momWorkshopId_MomWorkshopId_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK104.momWorkshopId_MomWorkshopId_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWorkshopId.momWorkshopId','momFactoryName':'momWorkshopId.momWorkshopId_MomFactoryName','momFactoryShortName':'cjShortName'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "责任部门",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "a7eed045-4e36-45c3-83ec-9f9f2af2ba82",
            "fieldName" : "momCodeNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "质量问题编号"
            }
          }, {
            "type" : "Form",
            "id" : "1ab4c28b-a1e8-4c8c-92e0-4c467ad997bc",
            "fieldName" : "momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK104.momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'momJobNumber':'momJobNumber','momPartsDrawingNumber':'momPartNumber'}",
                "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df"
              },
              "name" : "工号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "26ee2864-3acf-407d-b5d8-5b2e95b691b3",
            "fieldName" : "momPartNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "部件图号"
            }
          }, {
            "type" : "Form",
            "id" : "817b23a3-2134-46cb-9db7-b9ab5245d2d0",
            "fieldName" : "inspectionProcess",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "18cc4040-f048-4cec-ac7a-3e096d16caf6",
            "fieldName" : "problemDescription",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "d27b6b4f-f5e6-48c6-a80c-9a1d52807efd",
            "fieldName" : "momChecker",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK104.momChecker",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "name",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'name':'momChecker'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "检查员",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "04ba981a-1aa4-40de-8cf7-fdb520d10ee8",
            "fieldName" : "momCheckTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d98dafd2-d7b4-4861-9a4d-e7b2d6c90c60",
            "fieldName" : "rectificationMeasures",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "d1cd4124-4a0f-4976-91a5-768bf4006423",
            "fieldName" : "handlingSituation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "picturebefore-component-viewmodel",
          "code" : "picturebefore-component-viewmodel",
          "name" : "整改前图片",
          "fields" : [ {
            "type" : "Form",
            "id" : "81c1913f-1497-4526-86f9-290aab400e0b",
            "fieldName" : "fileInfo_FileName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "81c1913f-dd56-4cab-a54b-577a65f9eb6e",
            "fieldName" : "fileInfo_FileSize",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "81c1913f-a1f5-4f6c-9c82-ddb10864c652",
            "fieldName" : "fileInfo_FileCreateTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "states" : [ ],
          "bindTo" : "/pictureBefores",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "1b4ce34f-dfb9-4675-af0f-4012476794ed",
            "code" : "picturebeforeAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "38766411-ff22-4419-a89b-73fc9efba664",
            "code" : "rootviewmodelRemoveItem1",
            "name" : "删除一条子表数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{picturebefore-component}/pictureBefores/id}",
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
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "picturebefore-component"
          }, {
            "id" : "5ed2aa96-0e32-49f2-a767-84226ecd4cc2",
            "code" : "rootBatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{picturebefore-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "picturebefore-component"
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        }, {
          "id" : "pictureafter-mf83-component-viewmodel",
          "code" : "pictureafter-mf83-component-viewmodel",
          "name" : "整改后图片",
          "bindTo" : "/pictureAfters",
          "parent" : "root-viewmodel",
          "fields" : [ {
            "type" : "Form",
            "id" : "1e823603-1497-4526-86f9-290aab400e0b",
            "fieldName" : "fileInfo_FileName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "1e823603-dd56-4cab-a54b-577a65f9eb6e",
            "fieldName" : "fileInfo_FileSize",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "1e823603-a1f5-4f6c-9c82-ddb10864c652",
            "fieldName" : "fileInfo_FileCreateTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "747cdbd1-79ae-412a-8855-c6bdf02d9220",
            "code" : "picturebeforeRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{pictureafter-mf83-component}/pictureAfters/id}",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "pictureafter-mf83-component"
          }, {
            "id" : "7784c7fc-ef07-4671-a98d-a1fc7a680782",
            "code" : "pictureaftermf83componentviewmodelAddItem1",
            "name" : "增加一条子表数据1",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "pictureafter-mf83-component"
          }, {
            "id" : "5f1c7371-1e0f-4b87-90b6-066b0aa2936c",
            "code" : "rootBatchDelete2",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{pictureafter-mf83-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "pictureafter-mf83-component"
          } ],
          "states" : [ ],
          "enableValidation" : true,
          "pagination" : {
            "enable" : false
          },
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "componentOnInit",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">质量问题单维护</h4>"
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
                    "visible" : "!viewModel.stateMachine['inWF']",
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
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canApprove']",
                    "text" : "提交审批",
                    "visible" : false,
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
                      "selected" : "picturebefore-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "picturebefore-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "整改前图片",
                        "appearance" : {
                          "class" : "",
                          "style" : ""
                        },
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "picturebefore-component-ref",
                          "type" : "ComponentRef",
                          "component" : "picturebefore-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "picturebefore-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "picturebeforeAddButton1",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.picturebefore-component-viewmodel.picturebeforeAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-3247",
                            "type" : "TabToolbarItem",
                            "title" : "上传",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelUploadAndBatchAddRows1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-6wg1",
                            "type" : "TabToolbarItem",
                            "title" : "预览",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelPreviewByAttachmentInfoFieldPath3",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "picturebeforeRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.picturebefore-component-viewmodel.rootBatchDelete1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          } ]
                        },
                        "visible" : true
                      }, {
                        "id" : "tabpage_3729",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "整改后图片",
                        "appearance" : {
                          "class" : "",
                          "style" : ""
                        },
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "pictureafter-mf83-component-ref",
                          "type" : "ComponentRef",
                          "component" : "pictureafter-mf83-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "picturebefore-tab-toolbar2",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "picturebeforeAddButton2",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.picturebefore-component-viewmodel.picturebeforeAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-hpho2",
                            "type" : "TabToolbarItem",
                            "title" : "上传",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelUploadAndBatchAddRows3",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false,
                            "functionGroupControlledByRules" : null
                          }, {
                            "id" : "tabToolbarItem-3kqb",
                            "type" : "TabToolbarItem",
                            "title" : "预览",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "picturebeforeRemoveButto2",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.pictureafter-mf83-component-viewmodel.rootBatchDelete2",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          } ]
                        },
                        "enableExtend" : false,
                        "extendTemplate" : "",
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "titleLength" : 7,
                      "visible" : true,
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "picturebefore-tab-page"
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
          "appearance" : {
            "class" : "",
            "style" : ""
          },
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
                "id" : "momCodeNumber_a7eed045_5ee7",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "质量问题编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCodeNumber",
                  "field" : "a7eed045-4e36-45c3-83ec-9f9f2af2ba82",
                  "fullPath" : "MomCodeNumber"
                },
                "readonly" : "!viewModel.stateMachine['myedit']",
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
                "path" : "momCodeNumber",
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
                "id" : "momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "责任部门",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkshopId_MomWorkshopId_MomFactoryName",
                  "field" : "2bad8f76-6507-4d9a-a40a-4a12ceea8860",
                  "fullPath" : "MomWorkshopId.MomWorkshopId_MomFactoryName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK104.momWorkshopId_MomWorkshopId_MomFactoryName",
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
                "mapFields" : "{'id':'momWorkshopId.momWorkshopId','momFactoryName':'momWorkshopId.momWorkshopId_MomFactoryName','momFactoryShortName':'cjShortName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : true,
                "maxSearchLength" : 36,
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
                "path" : "momWorkshopId.momWorkshopId_MomFactoryName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momJobNumber_1ab4c28b_a46p",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momJobNumber",
                  "field" : "1ab4c28b-a1e8-4c8c-92e0-4c467ad997bc",
                  "fullPath" : "MomJobNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK104.momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momJobNumber",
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
                "mapFields" : "{'momJobNumber':'momJobNumber','momPartsDrawingNumber':'momPartNumber'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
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
                "path" : "momJobNumber",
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
                "id" : "momPartNumber_26ee2864_ju0j",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "部件图号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "26ee2864-3acf-407d-b5d8-5b2e95b691b3",
                  "fullPath" : "MomPartNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momPartNumber",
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
                "id" : "inspectionProcess_817b23a3_81t8",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "检查工序",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "inspectionProcess",
                  "field" : "817b23a3-2134-46cb-9db7-b9ab5245d2d0",
                  "fullPath" : "InspectionProcess"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 100,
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
                "path" : "inspectionProcess",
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
                "id" : "momChecker_d27b6b4f_3owl",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "检查员",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momChecker",
                  "field" : "d27b6b4f-f5e6-48c6-a80c-9a1d52807efd",
                  "fullPath" : "MomChecker"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMWTQDFK104.momChecker",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "name",
                "valueField" : "name",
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
                "mapFields" : "{'name':'momChecker'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : true,
                "maxSearchLength" : 36,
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
                "path" : "momChecker",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momCheckTime_04ba981a_f1zd",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "检查时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCheckTime",
                  "field" : "04ba981a-1aa4-40de-8cf7-fdb520d10ee8",
                  "fullPath" : "MomCheckTime"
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
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "path" : "momCheckTime",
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
                "updateOn" : "blur",
                "defaultValue" : "{\"expr\":\"DefaultFunction.GetDateTimeNow()\",\"sexpr\":\"\"}",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "problemDescription_18cc4040_w0gj",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "问题描述",
                "binding" : {
                  "type" : "Form",
                  "path" : "problemDescription",
                  "field" : "18cc4040-f048-4cec-ac7a-3e096d16caf6",
                  "fullPath" : "ProblemDescription"
                },
                "placeHolder" : "",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "readonly" : false,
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
                "path" : "problemDescription",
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
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "rectificationMeasures_d98dafd2_7bbu",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "整改措施",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "rectificationMeasures",
                  "field" : "d98dafd2-d7b4-4861-9a4d-e7b2d6c90c60",
                  "fullPath" : "RectificationMeasures"
                },
                "readonly" : false,
                "require" : false,
                "disable" : false,
                "placeHolder" : "该内容只能通过审批流程维护!",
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
                "path" : "rectificationMeasures",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
                "enableTitleTips" : false,
                "titleTipsTemplate" : "<div>\r\n    新增时:整改措施/处理情况/整改后图片禁止操作!\r\n    PS: 该内容只能通过审批流程维护\r\n</div>"
              }, {
                "id" : "handlingSituation_d1cd4124_vkw3",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "处理情况",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "handlingSituation",
                  "field" : "d1cd4124-4a0f-4976-91a5-768bf4006423",
                  "fullPath" : "HandlingSituation"
                },
                "readonly" : false,
                "require" : false,
                "disable" : false,
                "placeHolder" : "该内容只能通过审批流程维护!",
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
                "path" : "handlingSituation",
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
                "uniqueColClassInMD" : null,
                "uniqueColClassInLG" : null,
                "uniqueColClassInEL" : null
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
          "id" : "picturebefore-component",
          "type" : "Component",
          "viewModel" : "picturebefore-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "picturebefore-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_picturebefore",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "pictureBefores",
              "fields" : [ {
                "id" : "fileInfo_FileName_81c1913f_b3t5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件名称",
                "captionTemplate" : null,
                "dataField" : "fileInfo.fileName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileName",
                  "field" : "81c1913f-1497-4526-86f9-290aab400e0b",
                  "fullPath" : "FileInfo.FileName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileName_81c1913f_w37a",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "附件名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileName",
                    "field" : "81c1913f-1497-4526-86f9-290aab400e0b"
                  },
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
                  "path" : "fileInfo.fileName",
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
                  "requireControlledByRules" : false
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
                "readonlyControlledByRules" : false
              }, {
                "id" : "fileInfo_FileSize_81c1913f_ki6h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件大小",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileSize",
                  "field" : "81c1913f-dd56-4cab-a54b-577a65f9eb6e",
                  "fullPath" : "FileInfo.FileSize"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "fileInfo.fileSize",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileSize_81c1913f_5ccg",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "附件大小",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileSize",
                    "field" : "81c1913f-dd56-4cab-a54b-577a65f9eb6e",
                    "fullPath" : "FileInfo.FileSize"
                  },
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "fileInfo.fileSize",
                  "requireControlledByRules" : false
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
                  "type" : "number",
                  "precision" : 8,
                  "thousand" : ",",
                  "decimal" : "."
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
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : false
              }, {
                "id" : "fileInfo_FileCreateTime_81c1913f_wk13",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件上传时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileCreateTime",
                  "field" : "81c1913f-a1f5-4f6c-9c82-ddb10864c652",
                  "fullPath" : "FileInfo.FileCreateTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "fileInfo.fileCreateTime",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileCreateTime_81c1913f_qn3g",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "附件上传时间",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileCreateTime",
                    "field" : "81c1913f-a1f5-4f6c-9c82-ddb10864c652",
                    "fullPath" : "FileInfo.FileCreateTime"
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
                  "firstDayOfWeek" : "mo",
                  "path" : "fileInfo.fileCreateTime",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
                  "requireControlledByRules" : false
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
                "visible" : true,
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
                "readonlyControlledByRules" : false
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
              "autoFitColumns" : true,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : false,
              "appendRow" : "picturebeforeAddItem1",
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
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
          "afterViewInit" : null
        }, {
          "id" : "pictureafter-mf83-component",
          "type" : "Component",
          "viewModel" : "pictureafter-mf83-component-viewmodel",
          "componentType" : "dataGrid",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "visible" : true,
          "onInit" : null,
          "afterViewInit" : null,
          "contents" : [ {
            "id" : "pictureafter-mf83-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "visible" : true,
            "contents" : [ {
              "id" : "pictureafter-mf83-dataGrid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "disable" : false,
              "dataSource" : "pictureAfters",
              "fields" : [ {
                "id" : "fileInfo_FileName_1e823603_lent",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileName",
                  "field" : "1e823603-1497-4526-86f9-290aab400e0b",
                  "fullPath" : "FileInfo.FileName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "fileInfo.fileName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileName_1e823603_sg6m",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "附件名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileName",
                    "field" : "1e823603-1497-4526-86f9-290aab400e0b",
                    "fullPath" : "FileInfo.FileName"
                  },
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
                  "path" : "fileInfo.fileName",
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
                  "requireControlledByRules" : false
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : false
              }, {
                "id" : "fileInfo_FileSize_1e823603_wztd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件大小",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileSize",
                  "field" : "1e823603-dd56-4cab-a54b-577a65f9eb6e",
                  "fullPath" : "FileInfo.FileSize"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "fileInfo.fileSize",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileSize_1e823603_50nv",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "附件大小",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileSize",
                    "field" : "1e823603-dd56-4cab-a54b-577a65f9eb6e",
                    "fullPath" : "FileInfo.FileSize"
                  },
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "fileInfo.fileSize",
                  "requireControlledByRules" : false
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
                  "type" : "number",
                  "precision" : 8,
                  "thousand" : ",",
                  "decimal" : "."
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
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : false
              }, {
                "id" : "fileInfo_FileCreateTime_1e823603_59bh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "附件上传时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "fileInfo_FileCreateTime",
                  "field" : "1e823603-a1f5-4f6c-9c82-ddb10864c652",
                  "fullPath" : "FileInfo.FileCreateTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "fileInfo.fileCreateTime",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "fileInfo_FileCreateTime_1e823603_s60x",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "附件上传时间",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "fileInfo_FileCreateTime",
                    "field" : "1e823603-a1f5-4f6c-9c82-ddb10864c652",
                    "fullPath" : "FileInfo.FileCreateTime"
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
                  "firstDayOfWeek" : "mo",
                  "path" : "fileInfo.fileCreateTime",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
                  "requireControlledByRules" : false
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
                "visible" : true,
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
                "readonlyControlledByRules" : false
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
              "identifyField" : null,
              "multiSelect" : true,
              "showCheckbox" : true,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "showAllCheckbox" : true,
              "fieldEditable" : true,
              "editable" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "fitColumns" : true,
              "onSelectionChange" : null,
              "styler" : "",
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "multiSort" : false,
              "autoFitColumns" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "filterType" : "none",
              "enableFilterRow" : false,
              "enableSmartFilter" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : true,
              "lineNumberTitle" : "",
              "appendRow" : "pictureaftermf83componentviewmodelAddItem1",
              "pageChange" : null,
              "dblClickRow" : null,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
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
              "checkOnSelect" : false,
              "selectOnCheck" : false,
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
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ]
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
            "host" : "1b4ce34f-dfb9-4675-af0f-4012476794ed",
            "handler" : "AddItem"
          }, {
            "host" : "747cdbd1-79ae-412a-8855-c6bdf02d9220",
            "handler" : "RemoveItem"
          }, {
            "host" : "a9c831c7-ca06-4af4-8e64-c3c8258adb75",
            "handler" : "AddItem"
          }, {
            "host" : "e7799cda-537e-4c62-a0cc-cb9c033b4386",
            "handler" : "RemoveItem"
          }, {
            "host" : "38766411-ff22-4419-a89b-73fc9efba664",
            "handler" : "RemoveItem"
          }, {
            "host" : "7784c7fc-ef07-4671-a98d-a1fc7a680782",
            "handler" : "AddItem"
          }, {
            "host" : "5ed2aa96-0e32-49f2-a767-84226ecd4cc2",
            "handler" : "batchDelete"
          }, {
            "host" : "5f1c7371-1e0f-4b87-90b6-066b0aa2936c",
            "handler" : "batchDelete"
          }, {
            "host" : "cb737f69-fa89-485a-8060-106a8047a8ef",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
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
          "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "AttachmentController.webcmd",
          "refedHandlers" : [ {
            "host" : "17c78b31-3093-478d-a99f-39ad026b4482",
            "handler" : "UploadAndBatchAddRows"
          }, {
            "host" : "c6074cd0-e377-4de1-b835-93bcde9381e8",
            "handler" : "PreviewByAttachmentInfoFieldPath"
          }, {
            "host" : "db7e4973-d35b-43a0-ac65-356e5efa7db4",
            "handler" : "PreviewByAttachmentInfoFieldPath"
          }, {
            "host" : "adacbc90-359f-451a-b241-27aa028a1d63",
            "handler" : "UploadAndBatchAddRows"
          }, {
            "host" : "1d8f6915-cb1c-419a-af09-cfc2ca891a8b",
            "handler" : "UploadAndBatchAddRows"
          }, {
            "host" : "da0e61ee-752f-4dee-a0e5-83c9a8858188",
            "handler" : "PreviewByAttachmentInfoFieldPath"
          } ],
          "code" : "AttachmentController",
          "nameSpace" : "Inspur.GS.Gsp.Web.AttachmentCmp"
        }, {
          "id" : "31c1022c-ab40-4e8d-bc31-85d539f1d36c",
          "path" : "Gsp/Web/AttachmentCmp/bo-attachmentcmp/metadata/webcmd",
          "name" : "FileController.webcmd",
          "refedHandlers" : [ {
            "host" : "pictureafters13dAddFileRows-id",
            "handler" : "addFileRows"
          }, {
            "host" : "pictureafters13dRemoveFileRows-id",
            "handler" : "removeFileRows"
          } ],
          "code" : "FileController",
          "nameSpace" : "Inspur.GS.Gsp.Web.AttachmentCmp"
        }, {
          "id" : "c97d0667-c1ea-42a7-980b-b23376e72190",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "WTQDFKWH104_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "fc8339c1-fe28-4c9b-89fe-ceea236cb758",
            "handler" : "componentOnInit"
          }, {
            "host" : "6b05fe3f-e473-415d-8500-e01927aab4f9",
            "handler" : "toolBarItemClick"
          } ],
          "code" : "WTQDFKWH104_frm_Controller",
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
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "d98dafd2-d7b4-4861-9a4d-e7b2d6c90c60",
          "expression" : [ ]
        }, {
          "fieldId" : "tabpage_3729",
          "expression" : [ ],
          "sourceType" : "Container"
        } ],
        "metadataId" : "1ed2c571-75a8-4fe7-84a2-2967e816032b",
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
                "id" : "6b05fe3f-e473-415d-8500-e01927aab4f9",
                "label" : "toolBarItemClick",
                "name" : "保存点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "rectificationMeasures",
                  "shownName" : "rectificationMeasures",
                  "value" : "{DATA~/#{root-component}/rectificationMeasures}",
                  "defaultValue" : null
                }, {
                  "name" : "handlingSituation",
                  "shownName" : "handlingSituation",
                  "value" : "{DATA~/#{root-component}/handlingSituation}",
                  "defaultValue" : null
                }, {
                  "name" : "pictureafter",
                  "shownName" : "pictureafter",
                  "value" : "#{pictureafter-mf83-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "c97d0667-c1ea-42a7-980b-b23376e72190",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c97d0667-c1ea-42a7-980b-b23376e72190",
                "label" : "WTQDFKWH104_frm_Controller",
                "name" : "104问题清单反馈维护_frm_Controller"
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
                  "value" : "{DATA~/#{basic-form-component}/id}",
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
                  "value" : "{DATA~/#{basic-form-component}/id}",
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
            "id" : "picturebeforeAddButton1",
            "viewModelId" : "picturebefore-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "picturebefore-component",
                "viewModelId" : "picturebefore-component-viewmodel"
              },
              "command" : {
                "id" : "1b4ce34f-dfb9-4675-af0f-4012476794ed",
                "label" : "picturebeforeAddItem1",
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
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-3247",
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
                "id" : "17c78b31-3093-478d-a99f-39ad026b4482",
                "label" : "rootviewmodelUploadAndBatchAddRows1",
                "name" : "上传并批量新增行1",
                "handlerName" : "UploadAndBatchAddRows",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件信息字段路径",
                  "value" : "pictureBefores/fileInfo",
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
            "id" : "tabToolbarItem-6wg1",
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
                "id" : "da0e61ee-752f-4dee-a0e5-83c9a8858188",
                "label" : "rootviewmodelPreviewByAttachmentInfoFieldPath3",
                "name" : "预览指定字段对应的附件3",
                "handlerName" : "PreviewByAttachmentInfoFieldPath",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件UDT字段路径",
                  "value" : "pictureBefores/fileInfo",
                  "defaultValue" : null
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root",
                  "defaultValue" : null
                }, {
                  "name" : "ids",
                  "shownName" : "要预览的数据的id数组",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : true,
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
            "id" : "picturebeforeRemoveButton",
            "viewModelId" : "picturebefore-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "picturebefore-component",
                "viewModelId" : "picturebefore-component-viewmodel"
              },
              "command" : {
                "id" : "5ed2aa96-0e32-49f2-a767-84226ecd4cc2",
                "label" : "rootBatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{picturebefore-component}/ids}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
            "id" : "picturebeforeAddButton2",
            "viewModelId" : "picturebefore-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "picturebefore-component",
                "viewModelId" : "picturebefore-component-viewmodel"
              },
              "command" : {
                "id" : "1b4ce34f-dfb9-4675-af0f-4012476794ed",
                "label" : "picturebeforeAddItem1",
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
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-hpho2",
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
                "id" : "1d8f6915-cb1c-419a-af09-cfc2ca891a8b",
                "label" : "rootviewmodelUploadAndBatchAddRows3",
                "name" : "上传并批量新增行3",
                "handlerName" : "UploadAndBatchAddRows",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件信息字段路径",
                  "value" : "pictureAfters/fileInfo",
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
            "id" : "tabToolbarItem-3kqb",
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
                "id" : "c6074cd0-e377-4de1-b835-93bcde9381e8",
                "label" : "rootviewmodelPreviewByAttachmentInfoFieldPath1",
                "name" : "预览指定字段对应的附件1",
                "handlerName" : "PreviewByAttachmentInfoFieldPath",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件UDT字段路径",
                  "value" : "pictureAfters/fileInfo",
                  "defaultValue" : null
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root",
                  "defaultValue" : null
                }, {
                  "name" : "ids",
                  "shownName" : "要预览的数据的id数组",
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
            "id" : "picturebeforeRemoveButto2",
            "viewModelId" : "pictureafter-mf83-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "pictureafter-mf83-component",
                "viewModelId" : "pictureafter-mf83-component-viewmodel"
              },
              "command" : {
                "id" : "5f1c7371-1e0f-4b87-90b6-066b0aa2936c",
                "label" : "rootBatchDelete2",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{pictureafter-mf83-component}/ids}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
                "id" : "fc8339c1-fe28-4c9b-89fe-ceea236cb758",
                "label" : "componentOnInit",
                "name" : "组件初始化事件",
                "handlerName" : "componentOnInit",
                "params" : [ ],
                "cmpId" : "c97d0667-c1ea-42a7-980b-b23376e72190",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c97d0667-c1ea-42a7-980b-b23376e72190",
                "label" : "WTQDFKWH104_frm_Controller",
                "name" : "104问题清单反馈维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_picturebefore",
            "viewModelId" : "picturebefore-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "picturebefore-component",
                "viewModelId" : "picturebefore-component-viewmodel"
              },
              "command" : {
                "id" : "1b4ce34f-dfb9-4675-af0f-4012476794ed",
                "label" : "picturebeforeAddItem1",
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
        }, {
          "sourceComponent" : {
            "id" : "pictureafter-mf83-dataGrid",
            "viewModelId" : "pictureafter-mf83-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "pictureafter-mf83-component",
                "viewModelId" : "pictureafter-mf83-component-viewmodel"
              },
              "command" : {
                "id" : "7784c7fc-ef07-4671-a98d-a1fc7a680782",
                "label" : "pictureaftermf83componentviewmodelAddItem1",
                "name" : "增加一条子表数据1",
                "handlerName" : "AddItem",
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
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true,
        "publishFormProcess" : true,
        "paramTypeTransform" : true,
        "combineFormMode" : "custom",
        "formRulePushMode" : "pushToVO"
      }
    },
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