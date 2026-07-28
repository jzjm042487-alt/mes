{
  "Header" : {
    "Code" : "BZGLList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
    "CertId" : null,
    "Name" : "班组管理列表",
    "FileName" : "BZGLList.frm",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "b0606013-17d1-48a9-916b-d21980399901",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c50010fd-5adf-48ac-b13e-58de589610d7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
      "Code" : "BZGLList.frm",
      "Name" : "BZGLList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "b0606013-17d1-48a9-916b-d21980399901",
    "Contents" : {
      "module" : {
        "id" : "BZGLList",
        "code" : "BZGLList",
        "name" : "班组管理列表",
        "caption" : "班组管理列表",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-05-27T01:22:43.233Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "3ab0bda1-062b-4038-bd6e-07321d8fc58d",
          "eapiCode" : "BZGLList_frm",
          "eapiName" : "班组管理列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "name" : "班组管理列表_frm",
          "id" : "b5bf8bc1-8438-4ea6-b258-48d9975e74aa",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/BZGLList_frm",
          "code" : "BZGLList_frm",
          "variables" : [ ],
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "班组管理",
            "id" : "340fbf30-5839-4427-a6dc-4b8e6c25c8dd",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "d8305f3b-7d44-4d42-b42d-ce69935c424d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "originalId" : "d8305f3b-7d44-4d42-b42d-ce69935c424d",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "fb4a02e7-ffd4-452a-92ab-d0878a619860",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "fb4a02e7-ffd4-452a-92ab-d0878a619860",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "59c909f3-cfda-4582-aa30-b859a74fe66d",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState59c9",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "状态",
                    "id" : "59c909f3-0101-468f-ae3f-40c76c0f06b0",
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
                    "code" : "BillState",
                    "label" : "billState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "code" : "BillStatus",
                "label" : "billStatus",
                "originalId" : "59c909f3-cfda-4582-aa30-b859a74fe66d",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "dafbde90-17b7-42e3-904f-a8c0907ac45b",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceDafb",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "流程实例",
                    "id" : "dafbde90-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "code" : "ProcessInstance",
                    "label" : "processInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "originalId" : "dafbde90-17b7-42e3-904f-a8c0907ac45b",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "班组编码",
                "id" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTeamCode",
                "code" : "MomTeamCode",
                "label" : "momTeamCode",
                "originalId" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                "bindingField" : "momTeamCode",
                "bindingPath" : "momTeamCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "班组名称",
                "id" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTeamName",
                "code" : "MomTeamName",
                "label" : "momTeamName",
                "originalId" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                "bindingField" : "momTeamName",
                "bindingPath" : "momTeamName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "所属工厂",
                "id" : "c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomAffFactory",
                "code" : "MomAffFactory",
                "label" : "momAffFactory",
                "originalId" : "c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971",
                "bindingField" : "momAffFactory",
                "bindingPath" : "momAffFactory"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "工作中心",
                "id" : "def9d761-d607-4f93-a99e-820da66b2556",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomAffWorkCenter",
                "code" : "MomAffWorkCenter",
                "label" : "momAffWorkCenter",
                "originalId" : "def9d761-d607-4f93-a99e-820da66b2556",
                "bindingField" : "momAffWorkCenter",
                "bindingPath" : "momAffWorkCenter"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段1",
                "id" : "b528a45c-0311-4983-8927-6e6f21e4453d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "code" : "MomBy1",
                "label" : "momBy1",
                "originalId" : "b528a45c-0311-4983-8927-6e6f21e4453d",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段2",
                "id" : "9e8c2602-0afd-4cdd-91ef-d810b91d785f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "code" : "MomBy2",
                "label" : "momBy2",
                "originalId" : "9e8c2602-0afd-4cdd-91ef-d810b91d785f",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段3",
                "id" : "ce9ce18c-6e86-4444-a178-8873870dc86c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "code" : "MomBy3",
                "label" : "momBy3",
                "originalId" : "ce9ce18c-6e86-4444-a178-8873870dc86c",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段4",
                "id" : "4d803147-3d8a-46be-a03f-0e274e48cb41",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "code" : "MomBy4",
                "label" : "momBy4",
                "originalId" : "4d803147-3d8a-46be-a03f-0e274e48cb41",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段5",
                "id" : "a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "code" : "MomBy5",
                "label" : "momBy5",
                "originalId" : "a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段6",
                "id" : "0082e0c5-3f17-4408-8e91-30b2a974c8a6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "code" : "MomBy6",
                "label" : "momBy6",
                "originalId" : "0082e0c5-3f17-4408-8e91-30b2a974c8a6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段7",
                "id" : "efbe497c-92e6-4731-8d51-d59c46876e32",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "code" : "MomBy7",
                "label" : "momBy7",
                "originalId" : "efbe497c-92e6-4731-8d51-d59c46876e32",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段8",
                "id" : "bcef7bdc-b7ae-44ef-a7eb-1f022cdec920",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "code" : "MomBy8",
                "label" : "momBy8",
                "originalId" : "bcef7bdc-b7ae-44ef-a7eb-1f022cdec920",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段9",
                "id" : "855c9d33-0f89-4a4f-9403-6f962caef01b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "code" : "MomBy9",
                "label" : "momBy9",
                "originalId" : "855c9d33-0f89-4a4f-9403-6f962caef01b",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段10",
                "id" : "8229d1bc-45e8-4d8d-bfad-c85eeebb4c43",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "code" : "MomBy10",
                "label" : "momBy10",
                "originalId" : "8229d1bc-45e8-4d8d-bfad-c85eeebb4c43",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "cb87425a-3fa2-428a-ab0c-12ff3b252e34",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoCb87",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "cb87425a-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "cb87425a-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "cb87425a-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "cb87425a-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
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
                    "id" : "cb87425a-a671-4a90-82ba-273972ffa1ab",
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
                    "id" : "cb87425a-bc80-478d-a669-a4728588686c",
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
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "cb87425a-3fa2-428a-ab0c-12ff3b252e34",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "9622c848-46c5-4bd1-9885-ed38b6bb607d",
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
                    "name" : "是",
                    "value" : "True"
                  }, {
                    "name" : "否",
                    "value" : "False"
                  } ]
                },
                "path" : "MomlsAbandon",
                "code" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "originalId" : "9622c848-46c5-4bd1-9885-ed38b6bb607d",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)----",
                "id" : "355e1bae-381e-476f-9408-e7145a96a5fe",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "355e1bae-381e-476f-9408-e7145a96a5fe",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备注",
                "id" : "1aa7f638-460d-4538-9e4a-105d261550a2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5200,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Momremarks",
                "code" : "Momremarks",
                "label" : "momremarks",
                "originalId" : "1aa7f638-460d-4538-9e4a-105d261550a2",
                "bindingField" : "momremarks",
                "bindingPath" : "momremarks"
              }, {
                "$type" : "ComplexField",
                "name" : "关联工厂",
                "id" : "f9bc4fd0-d989-4f81-9562-cd0caad96c34",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "关联工厂",
                    "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssociatedFactory.MomAssociatedFactory",
                    "code" : "MomAssociatedFactory",
                    "label" : "momAssociatedFactory",
                    "originalId" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "bindingField" : "momAssociatedFactory",
                    "bindingPath" : "momAssociatedFactory.momAssociatedFactory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "9f6a5f59-6693-43e0-9ce8-64e1431676c4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssociatedFactory.MomMomAssociatedFactory_ID",
                    "code" : "ID",
                    "label" : "momMomAssociatedFactory_ID",
                    "originalId" : "9f6a5f59-6693-43e0-9ce8-64e1431676c4",
                    "bindingField" : "momAssociatedFactory_MomMomAssociatedFactory_ID",
                    "bindingPath" : "momAssociatedFactory.momMomAssociatedFactory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工厂名称",
                    "id" : "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName",
                    "code" : "MomFactoryName",
                    "label" : "momMomAssociatedFactory_MomFactoryName",
                    "originalId" : "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
                    "bindingField" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                    "bindingPath" : "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momAssociatedFactory",
                  "name" : "GCJMSYMGCGLBd7c",
                  "displayName" : "工厂管理"
                },
                "path" : "MomAssociatedFactory",
                "code" : "MomAssociatedFactory",
                "label" : "momAssociatedFactory",
                "originalId" : "f9bc4fd0-d989-4f81-9562-cd0caad96c34",
                "bindingField" : "momAssociatedFactory",
                "bindingPath" : "momAssociatedFactory"
              }, {
                "$type" : "ComplexField",
                "name" : "关联工作中心",
                "id" : "2328cf80-5368-4763-94fc-7e6ff56dd94f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "关联工作中心",
                    "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter",
                    "code" : "MomAssociatedWorkCenter",
                    "label" : "momAssociatedWorkCenter",
                    "originalId" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "bindingField" : "momAssociatedWorkCenter",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工作中心名称",
                    "id" : "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName",
                    "code" : "MomWorkCenterName",
                    "label" : "momAssociatedWorkCenter_MomWorkCenterName",
                    "originalId" : "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
                    "bindingField" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "2e0465f9-d380-4bf5-8d4f-c838957dfe6b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_ID",
                    "code" : "ID",
                    "label" : "momAssociatedWorkCenter_ID",
                    "originalId" : "2e0465f9-d380-4bf5-8d4f-c838957dfe6b",
                    "bindingField" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_ID",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter_ID"
                  } ],
                  "entities" : [ ],
                  "primary" : "momAssociatedWorkCenter",
                  "name" : "GCJMHQYGZZXGL7ace",
                  "displayName" : "工作中心管理"
                },
                "path" : "MomAssociatedWorkCenter",
                "code" : "MomAssociatedWorkCenter",
                "label" : "momAssociatedWorkCenter",
                "originalId" : "2328cf80-5368-4763-94fc-7e6ff56dd94f",
                "bindingField" : "momAssociatedWorkCenter",
                "bindingPath" : "momAssociatedWorkCenter"
              }, {
                "$type" : "ComplexField",
                "name" : "关联产线",
                "id" : "ead0d909-0306-448f-b755-aa85bac2b424",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "关联产线",
                    "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionLine.MomProductionLine",
                    "code" : "MomProductionLine",
                    "label" : "momProductionLine",
                    "originalId" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "bindingField" : "momProductionLine",
                    "bindingPath" : "momProductionLine.momProductionLine"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "529bc85d-e5bf-4838-8445-3515c59c3088",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionLine.MomProductionLine_ID",
                    "code" : "ID",
                    "label" : "momProductionLine_ID",
                    "originalId" : "529bc85d-e5bf-4838-8445-3515c59c3088",
                    "bindingField" : "momProductionLine_MomProductionLine_ID",
                    "bindingPath" : "momProductionLine.momProductionLine_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "产线编码",
                    "id" : "62d42470-df0f-4700-8fc5-6917e06ce8ec",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomLineCode",
                    "code" : "MomLineCode",
                    "label" : "momProductionLine_MomLineCode",
                    "originalId" : "62d42470-df0f-4700-8fc5-6917e06ce8ec",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineCode",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "产线名称",
                    "id" : "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomLineName",
                    "code" : "MomLineName",
                    "label" : "momProductionLine_MomLineName",
                    "originalId" : "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineName",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "生产类型",
                    "id" : "881dc2ee-ea58-42e9-ae20-42c8d056d331",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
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
                      } ]
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomProductionType",
                    "code" : "MomProductionType",
                    "label" : "momProductionLine_MomProductionType",
                    "originalId" : "881dc2ee-ea58-42e9-ae20-42c8d056d331",
                    "bindingField" : "momProductionLine_MomProductionLine_MomProductionType",
                    "bindingPath" : "momProductionLine.momProductionLine_MomProductionType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工作中心",
                    "id" : "915ebb55-a5c5-4a87-888f-df9bf75997a5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomWorkCenterName",
                    "code" : "MomWorkCenterName",
                    "label" : "momProductionLine_MomWorkCenterName",
                    "originalId" : "915ebb55-a5c5-4a87-888f-df9bf75997a5",
                    "bindingField" : "momProductionLine_MomProductionLine_MomWorkCenterName",
                    "bindingPath" : "momProductionLine.momProductionLine_MomWorkCenterName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momProductionLine",
                  "name" : "DgYjylineManagement7a57",
                  "displayName" : "产线管理"
                },
                "path" : "MomProductionLine",
                "code" : "MomProductionLine",
                "label" : "momProductionLine",
                "originalId" : "ead0d909-0306-448f-b755-aa85bac2b424",
                "bindingField" : "momProductionLine",
                "bindingPath" : "momProductionLine"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段11（光明用）",
                "id" : "138ef48a-efb0-4a43-91f9-15b58b644bef",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy11",
                "code" : "MomBy11",
                "label" : "momBy11",
                "originalId" : "138ef48a-efb0-4a43-91f9-15b58b644bef",
                "bindingField" : "momBy11",
                "bindingPath" : "momBy11"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段12（光明用）",
                "id" : "2c205bf0-b9b7-4040-b7e1-edc469d15b9a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy12",
                "code" : "MomBy12",
                "label" : "momBy12",
                "originalId" : "2c205bf0-b9b7-4040-b7e1-edc469d15b9a",
                "bindingField" : "momBy12",
                "bindingPath" : "momBy12"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段13（光明用）",
                "id" : "ee18849b-9e6b-497c-b64b-d2838afe929b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy13",
                "code" : "MomBy13",
                "label" : "momBy13",
                "originalId" : "ee18849b-9e6b-497c-b64b-d2838afe929b",
                "bindingField" : "momBy13",
                "bindingPath" : "momBy13"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段14（光明用）",
                "id" : "3bf0fe85-bfae-477e-b275-7badb3582e54",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy14",
                "code" : "MomBy14",
                "label" : "momBy14",
                "originalId" : "3bf0fe85-bfae-477e-b275-7badb3582e54",
                "bindingField" : "momBy14",
                "bindingPath" : "momBy14"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段15（光明用）",
                "id" : "2e8071ed-907b-4eab-b9a1-438a5c7b1956",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy15",
                "code" : "MomBy15",
                "label" : "momBy15",
                "originalId" : "2e8071ed-907b-4eab-b9a1-438a5c7b1956",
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
                "id" : "11d37cf6-38d4-4f5d-b49c-72bced121c80",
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
                "originalId" : "11d37cf6-38d4-4f5d-b49c-72bced121c80",
                "label" : "workshopCode",
                "code" : "WorkshopCode",
                "bindingField" : "workshopCode",
                "bindingPath" : "workshopCode"
              } ],
              "entities" : [ {
                "name" : "关联用户",
                "id" : "e870ef94-e0f8-4b4c-b25b-f1789854da54",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "主键",
                    "id" : "3128974f-2c07-4568-b538-adc671abfad1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "code" : "ID",
                    "label" : "id",
                    "originalId" : "3128974f-2c07-4568-b538-adc671abfad1",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "c0e551bd-086b-4b85-ad2d-df9507d30df7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "c0e551bd-086b-4b85-ad2d-df9507d30df7",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "用户编码",
                    "id" : "da3a6293-e4cd-4ab1-8f3e-0cf6fbc8576c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomUserCode",
                    "code" : "MomUserCode",
                    "label" : "momUserCode",
                    "originalId" : "da3a6293-e4cd-4ab1-8f3e-0cf6fbc8576c",
                    "bindingField" : "momUserCode",
                    "bindingPath" : "momUserCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "用户名称",
                    "id" : "cdec267a-27b2-4cb6-b0cd-eff8be90649c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomUserName",
                    "code" : "MomUserName",
                    "label" : "momUserName",
                    "originalId" : "cdec267a-27b2-4cb6-b0cd-eff8be90649c",
                    "bindingField" : "momUserName",
                    "bindingPath" : "momUserName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "岗位名称",
                    "id" : "6a33207a-cb3a-4838-ab45-004c6a882017",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 500,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPostName",
                    "code" : "MomPostName",
                    "label" : "momPostName",
                    "originalId" : "6a33207a-cb3a-4838-ab45-004c6a882017",
                    "bindingField" : "momPostName",
                    "bindingPath" : "momPostName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段1",
                    "id" : "0613d798-495c-454a-bfac-61a7afab5abc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "code" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "0613d798-495c-454a-bfac-61a7afab5abc",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段2",
                    "id" : "b9d7f93f-09d9-46bb-88e7-96ff03196c84",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "code" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "b9d7f93f-09d9-46bb-88e7-96ff03196c84",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段3",
                    "id" : "e1786701-00af-414b-8359-dc88b7241b4c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "code" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "e1786701-00af-414b-8359-dc88b7241b4c",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段4",
                    "id" : "5e7981c6-87c9-4242-be0d-0454e2202c18",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "code" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "5e7981c6-87c9-4242-be0d-0454e2202c18",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段5",
                    "id" : "65eb869e-af54-45d1-99c5-49b8362201ef",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "code" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "65eb869e-af54-45d1-99c5-49b8362201ef",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段6",
                    "id" : "027cad23-4cda-4bb2-8fc2-aa752d402a7f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "code" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "027cad23-4cda-4bb2-8fc2-aa752d402a7f",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段7",
                    "id" : "9c3aebef-b931-44c9-ac7a-7ccf04f3f957",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "code" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "9c3aebef-b931-44c9-ac7a-7ccf04f3f957",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段8",
                    "id" : "8be54c56-f6d0-48c7-9318-4bf013ef43e3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "code" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "8be54c56-f6d0-48c7-9318-4bf013ef43e3",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段9",
                    "id" : "c9346001-eef3-4950-ac45-588397014dd5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "code" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "c9346001-eef3-4950-ac45-588397014dd5",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备用字段10",
                    "id" : "c9477613-a95f-40a6-a6a7-934d5fbf4cca",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "code" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "c9477613-a95f-40a6-a6a7-934d5fbf4cca",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "1c959119-fcb3-4885-9dc6-3f8de258fc7b",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo1c95",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "创建人",
                        "id" : "1c959119-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "name" : "创建时间",
                        "id" : "1c959119-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "最后修改人",
                        "id" : "1c959119-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "name" : "最后修改时间",
                        "id" : "1c959119-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn"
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
                        "id" : "1c959119-a671-4a90-82ba-273972ffa1ab",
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
                        "id" : "1c959119-bc80-478d-a669-a4728588686c",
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
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "1c959119-fcb3-4885-9dc6-3f8de258fc7b",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "是否弃用(0:否，1: 是)",
                    "id" : "152f9453-f9a4-4577-bb96-a8b5e235d728",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlsAbandon",
                    "code" : "MomlsAbandon",
                    "label" : "momlsAbandon",
                    "originalId" : "152f9453-f9a4-4577-bb96-a8b5e235d728",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "a28567aa-769e-492d-9b51-c135c58a1403",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "a28567aa-769e-492d-9b51-c135c58a1403",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "用户表id",
                    "id" : "da27189e-5a43-4658-a9d7-7b4d3f48a075",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "用户表id",
                        "id" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID",
                        "code" : "MomEmployeeID",
                        "label" : "momEmployeeID",
                        "originalId" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235",
                        "bindingField" : "momEmployeeID",
                        "bindingPath" : "momEmployeeID.momEmployeeID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "名称",
                        "id" : "9a999aed-8343-4f4d-9f91-c9e00c7f6e8a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_Name",
                        "code" : "Name",
                        "label" : "momEmployeeID_Name",
                        "originalId" : "9a999aed-8343-4f4d-9f91-c9e00c7f6e8a",
                        "bindingField" : "momEmployeeID_MomEmployeeID_Name",
                        "bindingPath" : "momEmployeeID.momEmployeeID_Name"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "编号",
                        "id" : "ce7ec6b9-f86f-4b48-9617-9854ad0c0754",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_Code",
                        "code" : "Code",
                        "label" : "momEmployeeID_Code",
                        "originalId" : "ce7ec6b9-f86f-4b48-9617-9854ad0c0754",
                        "bindingField" : "momEmployeeID_MomEmployeeID_Code",
                        "bindingPath" : "momEmployeeID.momEmployeeID_Code"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "隶属单位",
                        "id" : "8f80613e-586e-4ee5-b222-70cb5f4b350f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_OrgIdPath",
                        "code" : "OrgIdPath",
                        "label" : "momEmployeeID_OrgIdPath",
                        "originalId" : "8f80613e-586e-4ee5-b222-70cb5f4b350f",
                        "bindingField" : "momEmployeeID_MomEmployeeID_OrgIdPath",
                        "bindingPath" : "momEmployeeID.momEmployeeID_OrgIdPath"
                      } ],
                      "entities" : [ ],
                      "primary" : "momEmployeeID",
                      "name" : "GspUser0d7c",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeID",
                    "code" : "MomEmployeeID",
                    "label" : "momEmployeeID",
                    "originalId" : "da27189e-5a43-4658-a9d7-7b4d3f48a075",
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
                    "id" : "2829b4a7-13e7-4ed8-b5ba-9fba184b10fa",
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
                    "originalId" : "2829b4a7-13e7-4ed8-b5ba-9fba184b10fa",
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
                    "id" : "a1c11fdf-9695-4a12-83ea-5c35c26b7c3d",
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
                    "originalId" : "a1c11fdf-9695-4a12-83ea-5c35c26b7c3d",
                    "label" : "momIsForman",
                    "code" : "MomIsForman",
                    "bindingField" : "momIsForman",
                    "bindingPath" : "momIsForman"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "AboutUsers",
                  "displayName" : "关联用户"
                },
                "code" : "AboutUsers",
                "label" : "aboutUserss"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLHQYBZGL",
              "displayName" : "班组管理"
            },
            "code" : "DGMOMGLHQYBZGL",
            "label" : "dgmomglhqybzgls"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "BZGLList_state_machine",
          "name" : "班组管理列表_frm",
          "uri" : "b90047c2-b76a-4033-b4f7-f5fe43e5617d",
          "code" : "BZGLList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组管理",
          "fields" : [ ],
          "stateMachine" : "BZGLList_state_machine",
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
              "value" : "{DATA~/#{data-grid-component}/id}",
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
            "id" : "d3c2addf-4017-4b90-af6a-a31a7e8d4291",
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
              "value" : "",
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
          }, {
            "id" : "dc4e2b44-f100-4167-a049-3aed2990ef67",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"500\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4239",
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
            "id" : "6c98ff17-6613-4b5f-9cf9-00c006cf34ce",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"500\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4239",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f7856f69-0032-4879-b262-ec5286f402d0",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f3a5546a-4b32-487f-8535-3e9a7c2bc336",
            "code" : "rootviewmodelmymethod2",
            "name" : "自定义调用弹窗2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog3",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6dd281de-ea34-486b-90af-c8f694aa3ef0",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"500\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6481",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"Load1\",\"mainId\":\"{DATA~/#{root-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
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
          "name" : "班组管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
            "fieldName" : "momTeamCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
            "fieldName" : "momTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cb87425a-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cb87425a-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cb87425a-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cb87425a-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
            "fieldName" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
            "fieldName" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
            "fieldName" : "momProductionLine_MomProductionLine_MomLineName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "11d37cf6-38d4-4f5d-b49c-72bced121c80",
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
                  "id" : "d8305f3b-7d44-4d42-b42d-ce69935c424d",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "d8305f3b-7d44-4d42-b42d-ce69935c424d",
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
                  "id" : "fb4a02e7-ffd4-452a-92ab-d0878a619860",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "fb4a02e7-ffd4-452a-92ab-d0878a619860",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "59c909f3-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "状态",
                  "control" : {
                    "id" : "59c909f3-0101-468f-ae3f-40c76c0f06b0",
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
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "dafbde90-ad8f-4da3-a430-c8a7f2162135",
                  "labelCode" : "ProcessInstance.ProcessInstance",
                  "code" : "ProcessInstance",
                  "name" : "流程实例",
                  "control" : {
                    "id" : "dafbde90-ad8f-4da3-a430-c8a7f2162135",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                  "labelCode" : "MomTeamCode",
                  "code" : "MomTeamCode",
                  "name" : "班组编码",
                  "control" : {
                    "id" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                  "labelCode" : "MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971",
                  "labelCode" : "MomAffFactory",
                  "code" : "MomAffFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "def9d761-d607-4f93-a99e-820da66b2556",
                  "labelCode" : "MomAffWorkCenter",
                  "code" : "MomAffWorkCenter",
                  "name" : "工作中心",
                  "control" : {
                    "id" : "def9d761-d607-4f93-a99e-820da66b2556",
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
                  "id" : "b528a45c-0311-4983-8927-6e6f21e4453d",
                  "labelCode" : "MomBy1",
                  "code" : "MomBy1",
                  "name" : "备用字段1",
                  "control" : {
                    "id" : "b528a45c-0311-4983-8927-6e6f21e4453d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9e8c2602-0afd-4cdd-91ef-d810b91d785f",
                  "labelCode" : "MomBy2",
                  "code" : "MomBy2",
                  "name" : "备用字段2",
                  "control" : {
                    "id" : "9e8c2602-0afd-4cdd-91ef-d810b91d785f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ce9ce18c-6e86-4444-a178-8873870dc86c",
                  "labelCode" : "MomBy3",
                  "code" : "MomBy3",
                  "name" : "备用字段3",
                  "control" : {
                    "id" : "ce9ce18c-6e86-4444-a178-8873870dc86c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4d803147-3d8a-46be-a03f-0e274e48cb41",
                  "labelCode" : "MomBy4",
                  "code" : "MomBy4",
                  "name" : "备用字段4",
                  "control" : {
                    "id" : "4d803147-3d8a-46be-a03f-0e274e48cb41",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d",
                  "labelCode" : "MomBy5",
                  "code" : "MomBy5",
                  "name" : "备用字段5",
                  "control" : {
                    "id" : "a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0082e0c5-3f17-4408-8e91-30b2a974c8a6",
                  "labelCode" : "MomBy6",
                  "code" : "MomBy6",
                  "name" : "备用字段6",
                  "control" : {
                    "id" : "0082e0c5-3f17-4408-8e91-30b2a974c8a6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "efbe497c-92e6-4731-8d51-d59c46876e32",
                  "labelCode" : "MomBy7",
                  "code" : "MomBy7",
                  "name" : "备用字段7",
                  "control" : {
                    "id" : "efbe497c-92e6-4731-8d51-d59c46876e32",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bcef7bdc-b7ae-44ef-a7eb-1f022cdec920",
                  "labelCode" : "MomBy8",
                  "code" : "MomBy8",
                  "name" : "备用字段8",
                  "control" : {
                    "id" : "bcef7bdc-b7ae-44ef-a7eb-1f022cdec920",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "855c9d33-0f89-4a4f-9403-6f962caef01b",
                  "labelCode" : "MomBy9",
                  "code" : "MomBy9",
                  "name" : "备用字段9",
                  "control" : {
                    "id" : "855c9d33-0f89-4a4f-9403-6f962caef01b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8229d1bc-45e8-4d8d-bfad-c85eeebb4c43",
                  "labelCode" : "MomBy10",
                  "code" : "MomBy10",
                  "name" : "备用字段10",
                  "control" : {
                    "id" : "8229d1bc-45e8-4d8d-bfad-c85eeebb4c43",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cb87425a-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "cb87425a-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cb87425a-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "cb87425a-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "cb87425a-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "cb87425a-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cb87425a-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "cb87425a-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "9622c848-46c5-4bd1-9885-ed38b6bb607d",
                  "labelCode" : "MomlsAbandon",
                  "code" : "MomlsAbandon",
                  "name" : "是否弃用(0:否，1: 是)",
                  "control" : {
                    "id" : "9622c848-46c5-4bd1-9885-ed38b6bb607d",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "是",
                      "value" : "True"
                    }, {
                      "name" : "否",
                      "value" : "False"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "355e1bae-381e-476f-9408-e7145a96a5fe",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)----",
                  "control" : {
                    "id" : "355e1bae-381e-476f-9408-e7145a96a5fe",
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
                  "id" : "1aa7f638-460d-4538-9e4a-105d261550a2",
                  "labelCode" : "Momremarks",
                  "code" : "Momremarks",
                  "name" : "备注",
                  "control" : {
                    "id" : "1aa7f638-460d-4538-9e4a-105d261550a2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                  "labelCode" : "MomAssociatedFactory.MomAssociatedFactory",
                  "code" : "MomAssociatedFactory",
                  "name" : "关联工厂",
                  "control" : {
                    "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLHQYBZGL.momAssociatedFactory",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'}"
                  }
                }, {
                  "id" : "9f6a5f59-6693-43e0-9ce8-64e1431676c4",
                  "labelCode" : "MomAssociatedFactory.MomMomAssociatedFactory_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "9f6a5f59-6693-43e0-9ce8-64e1431676c4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
                  "labelCode" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLHQYBZGL.momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'}"
                  }
                }, {
                  "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                  "labelCode" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter",
                  "code" : "MomAssociatedWorkCenter",
                  "name" : "关联工作中心",
                  "control" : {
                    "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                    "uri" : "DGMOMGLHQYBZGL.momAssociatedWorkCenter",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWorkCenterName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomWorkCenterName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'}"
                  }
                }, {
                  "id" : "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
                  "labelCode" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName",
                  "code" : "MomWorkCenterName",
                  "name" : "工作中心",
                  "control" : {
                    "id" : "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                    "uri" : "DGMOMGLHQYBZGL.momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                    "idField" : "id",
                    "valueField" : "momWorkCenterName",
                    "textField" : "momWorkCenterName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomWorkCenterName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'}",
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
                  "id" : "2e0465f9-d380-4bf5-8d4f-c838957dfe6b",
                  "labelCode" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "2e0465f9-d380-4bf5-8d4f-c838957dfe6b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                  "labelCode" : "MomProductionLine.MomProductionLine",
                  "code" : "MomProductionLine",
                  "name" : "关联产线",
                  "control" : {
                    "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "813ea0ad-51b1-4980-8a65-684029888894",
                    "uri" : "DGMOMGLHQYBZGL.momProductionLine",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momLineName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'}"
                  }
                }, {
                  "id" : "529bc85d-e5bf-4838-8445-3515c59c3088",
                  "labelCode" : "MomProductionLine.MomProductionLine_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "529bc85d-e5bf-4838-8445-3515c59c3088",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "62d42470-df0f-4700-8fc5-6917e06ce8ec",
                  "labelCode" : "MomProductionLine.MomProductionLine_MomLineCode",
                  "code" : "MomLineCode",
                  "name" : "产线编码",
                  "control" : {
                    "id" : "62d42470-df0f-4700-8fc5-6917e06ce8ec",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
                  "labelCode" : "MomProductionLine.MomProductionLine_MomLineName",
                  "code" : "MomLineName",
                  "name" : "产线名称",
                  "control" : {
                    "id" : "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "813ea0ad-51b1-4980-8a65-684029888894",
                    "uri" : "DGMOMGLHQYBZGL.momProductionLine_MomProductionLine_MomLineName",
                    "idField" : "id",
                    "valueField" : "momLineName",
                    "textField" : "momLineName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'}",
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
                  "id" : "881dc2ee-ea58-42e9-ae20-42c8d056d331",
                  "labelCode" : "MomProductionLine.MomProductionLine_MomProductionType",
                  "code" : "MomProductionType",
                  "name" : "生产类型",
                  "control" : {
                    "id" : "881dc2ee-ea58-42e9-ae20-42c8d056d331",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "连续生产",
                      "value" : "0"
                    }, {
                      "name" : "不连续生产",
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
                  "id" : "915ebb55-a5c5-4a87-888f-df9bf75997a5",
                  "labelCode" : "MomProductionLine.MomProductionLine_MomWorkCenterName",
                  "code" : "MomWorkCenterName",
                  "name" : "工作中心",
                  "control" : {
                    "id" : "915ebb55-a5c5-4a87-888f-df9bf75997a5",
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
                  "id" : "138ef48a-efb0-4a43-91f9-15b58b644bef",
                  "labelCode" : "MomBy11",
                  "code" : "MomBy11",
                  "name" : "备用字段11（光明用）",
                  "control" : {
                    "id" : "138ef48a-efb0-4a43-91f9-15b58b644bef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2c205bf0-b9b7-4040-b7e1-edc469d15b9a",
                  "labelCode" : "MomBy12",
                  "code" : "MomBy12",
                  "name" : "备用字段12（光明用）",
                  "control" : {
                    "id" : "2c205bf0-b9b7-4040-b7e1-edc469d15b9a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ee18849b-9e6b-497c-b64b-d2838afe929b",
                  "labelCode" : "MomBy13",
                  "code" : "MomBy13",
                  "name" : "备用字段13（光明用）",
                  "control" : {
                    "id" : "ee18849b-9e6b-497c-b64b-d2838afe929b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3bf0fe85-bfae-477e-b275-7badb3582e54",
                  "labelCode" : "MomBy14",
                  "code" : "MomBy14",
                  "name" : "备用字段14（光明用）",
                  "control" : {
                    "id" : "3bf0fe85-bfae-477e-b275-7badb3582e54",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2e8071ed-907b-4eab-b9a1-438a5c7b1956",
                  "labelCode" : "MomBy15",
                  "code" : "MomBy15",
                  "name" : "备用字段15（光明用）",
                  "control" : {
                    "id" : "2e8071ed-907b-4eab-b9a1-438a5c7b1956",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                  "labelCode" : "MomTeamCode",
                  "code" : "MomTeamCode",
                  "name" : "班组编码",
                  "control" : {
                    "id" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                  "labelCode" : "MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                  "labelCode" : "MomAssociatedFactory.MomAssociatedFactory",
                  "code" : "MomAssociatedFactory",
                  "name" : "关联工厂",
                  "control" : {
                    "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLHQYBZGL.momAssociatedFactory",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomFactoryName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'}"
                  }
                }, {
                  "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                  "labelCode" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter",
                  "code" : "MomAssociatedWorkCenter",
                  "name" : "关联工作中心",
                  "control" : {
                    "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                    "uri" : "DGMOMGLHQYBZGL.momAssociatedWorkCenter",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWorkCenterName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ {
                      "filterField" : "MomWorkCenterName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    }, {
                      "filterField" : "MomDataState",
                      "filterNode" : null,
                      "value" : "0",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 0,
                      "expresstype" : 0,
                      "compare" : 0,
                      "customConditionValue" : null,
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'}"
                  }
                }, {
                  "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                  "labelCode" : "MomProductionLine.MomProductionLine",
                  "code" : "MomProductionLine",
                  "name" : "关联产线",
                  "control" : {
                    "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "813ea0ad-51b1-4980-8a65-684029888894",
                    "uri" : "DGMOMGLHQYBZGL.momProductionLine",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momLineName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'}"
                  }
                } ],
                "formId" : "BZGLList",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'班组管理列表'}}</h4>",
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
                    "click" : "rootviewmodelopenDialog1",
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
                    "click" : "rootviewmodelmymethod1",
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
                    "click" : "rootviewmodelRemoveRows1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-9p8c",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "关联用户",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelmymethod2",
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
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true,
                "__parentId__" : "page-main"
              }, {
                "id" : "modalcontainer_4239",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLSYMBZGLWHForm-cop7-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DGMOMGLSYMBZGLWHForm-cop7-component-DGMOMGLSYMBZGLWHForm-root-component",
                "__parentId__" : "page-main"
              }, {
                "id" : "modalcontainer_6481",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "userConnectCard-u97q-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "userConnectCard-u97q-component-userConnectCard-root-component",
                "__parentId__" : "page-main"
              }, {
                "id" : "externalcontainer_4890",
                "type" : "ExternalContainer",
                "appearance" : {
                  "class" : "position-relative",
                  "style" : "height:50%"
                },
                "visible" : true,
                "useIsolateJs" : false,
                "externalCmp" : "AboutUsersList-0juc-component",
                "component" : "AboutUsersList-0juc-component-AboutUsersList-root-component",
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
          "appearance" : null,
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
              "dataSource" : "dgmomglhqybzgls",
              "fields" : [ {
                "id" : "momTeamCode_6faf0d8b_1ua1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组编码",
                "captionTemplate" : null,
                "dataField" : "momTeamCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamCode",
                  "field" : "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
                  "fullPath" : "MomTeamCode"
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
                "id" : "momTeamName_64853c70_fthw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组名称",
                "captionTemplate" : null,
                "dataField" : "momTeamName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamName",
                  "field" : "64853c70-665f-42d7-ad42-1177d1f7ad8a",
                  "fullPath" : "MomTeamName"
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
                "id" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_3eed0a77_sn4e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工厂名称",
                "captionTemplate" : null,
                "dataField" : "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                  "field" : "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
                  "fullPath" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName"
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
                "id" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_bdffd86a_5ni6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工作中心名称",
                "captionTemplate" : null,
                "dataField" : "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                  "field" : "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
                  "fullPath" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName"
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
                "id" : "momProductionLine_MomProductionLine_MomLineName_e2081a7a_lvad",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "产线名称",
                "captionTemplate" : null,
                "dataField" : "momProductionLine.momProductionLine_MomLineName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionLine_MomProductionLine_MomLineName",
                  "field" : "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
                  "fullPath" : "MomProductionLine.MomProductionLine_MomLineName"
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
                "id" : "workshopCode_11d37cf6_363f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "车间编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "workshopCode",
                  "field" : "11d37cf6-38d4-4f5d-b49c-72bced121c80",
                  "fullPath" : "WorkshopCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "workshopCode",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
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
                "id" : "momCreateEdit_CreatedBy_cb87425a_xlfb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "cb87425a-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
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
                "id" : "momCreateEdit_CreatedOn_cb87425a_ytd2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "cb87425a-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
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
                "id" : "momCreateEdit_LastChangedBy_cb87425a_h4rs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "cb87425a-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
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
                "id" : "momCreateEdit_LastChangedOn_cb87425a_h6qo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "cb87425a-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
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
            "host" : "d3c2addf-4017-4b90-af6a-a31a7e8d4291",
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
          "id" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "BZGLList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "5a278a0b-7772-4f0f-a57c-88c3e45d4d2f",
            "handler" : "mymethod"
          }, {
            "host" : "f7856f69-0032-4879-b262-ec5286f402d0",
            "handler" : "mymethod"
          }, {
            "host" : "f3a5546a-4b32-487f-8535-3e9a7c2bc336",
            "handler" : "mymethod"
          } ],
          "code" : "BZGLList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "dc4e2b44-f100-4167-a049-3aed2990ef67",
            "handler" : "openDialog"
          }, {
            "host" : "6c98ff17-6613-4b5f-9cf9-00c006cf34ce",
            "handler" : "openDialog"
          }, {
            "host" : "6dd281de-ea34-486b-90af-c8f694aa3ef0",
            "handler" : "openDialog"
          } ]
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
            "code" : "selectChange",
            "name" : "行切换事件",
            "event" : "onSelectionChange",
            "path" : "data-grid-component.data-grid-section.dataGrid",
            "params" : [ {
              "code" : "mainId",
              "name" : "主表Id",
              "value" : "{DATA~/data-grid-component/id}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "load",
            "name" : "load",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "BZGLList",
          "subscribeOn" : "selectChange",
          "targetComponent" : "AboutUsersList-0juc-component",
          "invoke" : "LoadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "mainId",
            "targetCode" : "mainId",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.mainId"
          } ]
        }, {
          "sourceComponent" : "AboutUsersList-0juc-component",
          "subscribeOn" : "cancelclick",
          "targetComponent" : "BZGLList",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "b0606013-17d1-48a9-916b-d21980399901",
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
                "id" : "dc4e2b44-f100-4167-a049-3aed2990ef67",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"500\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_4239",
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
                "id" : "f7856f69-0032-4879-b262-ec5286f402d0",
                "label" : "rootviewmodelmymethod1",
                "name" : "自定义调用弹窗1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
                "label" : "BZGLList_frm_Controller",
                "name" : "班组管理列表_frm_Controller"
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
                "id" : "d3c2addf-4017-4b90-af6a-a31a7e8d4291",
                "label" : "rootviewmodelRemoveRows1",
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
                  "value" : "",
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
            "id" : "toolBarItem-9p8c",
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
                "id" : "f3a5546a-4b32-487f-8535-3e9a7c2bc336",
                "label" : "rootviewmodelmymethod2",
                "name" : "自定义调用弹窗2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog3",
                  "defaultValue" : null
                } ],
                "cmpId" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "17400d2d-7e59-4101-ba82-4b9f0b186d1f",
                "label" : "BZGLList_frm_Controller",
                "name" : "班组管理列表_frm_Controller"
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
        } ],
        "externalComponents" : [ {
          "id" : "DGMOMGLSYMBZGLWHForm-cop7-component",
          "uri" : "20204856-082d-4c1e-afe5-892af299dba2",
          "name" : "班组管理维护表单",
          "code" : "DGMOMGLSYMBZGLWHForm",
          "fileName" : "DGMOMGLSYMBZGLWHForm.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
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
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_4239",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqysymbzgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "AboutUsersList-0juc-component",
          "uri" : "425a3dfd-069e-4ff8-810c-8ec86af54912",
          "name" : "关联用户列表",
          "code" : "AboutUsersList",
          "fileName" : "AboutUsersList.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "cancelclick",
              "name" : "取消关联",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-delete",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ {
              "code" : "LoadData",
              "name" : "加载数据",
              "command" : "Load1",
              "path" : "root-viewmodel.Load1",
              "componentId" : "root-component"
            } ],
            "states" : [ {
              "code" : "mainId",
              "name" : "主表Id",
              "state" : "mainId",
              "path" : "root-viewmodel.mainId"
            } ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_4890",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqysymbzgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        }, {
          "id" : "userConnectCard-u97q-component",
          "uri" : "672e9f69-63a8-4bc4-b9be-7bf7dfbf3f59",
          "name" : "系统用户带组织crad",
          "code" : "userConnectCard",
          "fileName" : "userConnectCard.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "sureclick",
              "name" : "确认关联用户",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-tw7d",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_6481",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqysymbzgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true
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