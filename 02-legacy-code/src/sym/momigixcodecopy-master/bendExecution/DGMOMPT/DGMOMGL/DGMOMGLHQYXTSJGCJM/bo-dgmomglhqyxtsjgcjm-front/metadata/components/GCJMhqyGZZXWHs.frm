{
  "Header" : {
    "Code" : "GCJMhqyGZZXWHs",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
    "CertId" : null,
    "Name" : "工作中心维护",
    "FileName" : "GCJMhqyGZZXWHs.frm",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "1bcc1d8f-7c25-4372-8b69-6b06037f15a3",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "14a7d3c8-f979-4097-b7dd-bc1f80c50b2b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
      "Code" : "GCJMhqyGZZXWHs.frm",
      "Name" : "GCJMhqyGZZXWHs.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "1bcc1d8f-7c25-4372-8b69-6b06037f15a3",
    "Contents" : {
      "module" : {
        "id" : "GCJMhqyGZZXWHs",
        "code" : "GCJMhqyGZZXWHs",
        "name" : "工作中心维护",
        "caption" : "工作中心维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-07-07T04:04:43.246Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "f29d604c-3694-4085-8450-a2b5b06b346a",
          "eapiCode" : "GCJMhqyGZZXWHs_frm",
          "eapiName" : "工作中心维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "variables" : [ ],
          "code" : "GCJMhqyGZZXWHs_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GCJMhqyGZZXWHs_frm",
          "entities" : [ {
            "code" : "GCJMHQYGZZXGL",
            "name" : "工作中心管理",
            "id" : "16d55b4d-80c0-4ceb-86cf-28908406b7e7",
            "type" : {
              "$type" : "EntityType",
              "primary" : "id",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : true,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键",
                "id" : "9e9a2c75-ec2c-4ce3-88eb-1b1e9de5fdb9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "9e9a2c75-ec2c-4ce3-88eb-1b1e9de5fdb9",
                "label" : "id"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本",
                "id" : "d84b4797-6167-4ada-b02a-78eb2caac7d6",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "d84b4797-6167-4ada-b02a-78eb2caac7d6",
                "label" : "version"
              }, {
                "$type" : "ComplexField",
                "code" : "BillStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "name" : "状态",
                "id" : "158e64ff-c91f-4c83-a396-2aa9103c95a7",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState158e",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "code" : "BillState",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "name" : "状态",
                    "id" : "158e64ff-0101-468f-ae3f-40c76c0f06b0",
                    "type" : {
                      "$type" : "EnumType",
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
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "BillStatus.BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "label" : "billState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "originalId" : "158e64ff-c91f-4c83-a396-2aa9103c95a7",
                "label" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "code" : "ProcessInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "name" : "流程实例",
                "id" : "7abde2ab-fa02-4f2a-8d28-809e71d8a1ba",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance7abd",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ProcessInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "name" : "流程实例",
                    "id" : "7abde2ab-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "label" : "processInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "originalId" : "7abde2ab-fa02-4f2a-8d28-809e71d8a1ba",
                "label" : "processInstance"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomWorkCenterCode",
                "bindingField" : "momWorkCenterCode",
                "bindingPath" : "momWorkCenterCode",
                "name" : "工作中心编码",
                "id" : "f19a80cd-ae32-4c04-b81b-9a3d95297d29",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWorkCenterCode",
                "originalId" : "f19a80cd-ae32-4c04-b81b-9a3d95297d29",
                "label" : "momWorkCenterCode"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomWorkCenterName",
                "bindingField" : "momWorkCenterName",
                "bindingPath" : "momWorkCenterName",
                "name" : "工作中心名称",
                "id" : "7c3132bd-c5c3-422d-97f2-af3212972c91",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWorkCenterName",
                "originalId" : "7c3132bd-c5c3-422d-97f2-af3212972c91",
                "label" : "momWorkCenterName"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomWorkCenterType",
                "bindingField" : "momWorkCenterType",
                "bindingPath" : "momWorkCenterType",
                "name" : "工作中心类型",
                "id" : "acf15b79-09e8-4090-9ae2-4ee251502a05",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "机器人工作中心",
                    "value" : "0"
                  }, {
                    "name" : "人工工作中心",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "path" : "MomWorkCenterType",
                "originalId" : "acf15b79-09e8-4090-9ae2-4ee251502a05",
                "label" : "momWorkCenterType"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomMaterialPreparationCenter",
                "bindingField" : "momMaterialPreparationCenter",
                "bindingPath" : "momMaterialPreparationCenter",
                "name" : "备料中心",
                "id" : "dcf8fad6-a75e-4ef4-acbb-224545f33542",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 255,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "是",
                    "value" : "0"
                  }, {
                    "name" : "否",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                },
                "path" : "MomMaterialPreparationCenter",
                "originalId" : "dcf8fad6-a75e-4ef4-acbb-224545f33542",
                "label" : "momMaterialPreparationCenter"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomRegion",
                "bindingField" : "momRegion",
                "bindingPath" : "momRegion",
                "name" : "所属区域",
                "id" : "f4b0cf31-eca2-43fa-be77-20424f9aaf82",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomRegion",
                "originalId" : "f4b0cf31-eca2-43fa-be77-20424f9aaf82",
                "label" : "momRegion"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomDataType",
                "bindingField" : "momDataType",
                "bindingPath" : "momDataType",
                "name" : "数据类型(备用)",
                "id" : "25c8c90a-dd00-4a7b-9b63-65ba2ce8a2bf",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataType",
                "originalId" : "25c8c90a-dd00-4a7b-9b63-65ba2ce8a2bf",
                "label" : "momDataType"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "Momremarks",
                "bindingField" : "momremarks",
                "bindingPath" : "momremarks",
                "name" : "备注",
                "id" : "9ef6532a-9dd9-4cd4-a812-fd88b72bbbf3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Momremarks",
                "originalId" : "9ef6532a-9dd9-4cd4-a812-fd88b72bbbf3",
                "label" : "momremarks"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "name" : "备用字段1",
                "id" : "071c8623-c460-478a-868f-f7f98e4d3971",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "originalId" : "071c8623-c460-478a-868f-f7f98e4d3971",
                "label" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "name" : "备用字段2",
                "id" : "65f09cda-11bd-48e5-93c6-dd2bb0bc9637",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "originalId" : "65f09cda-11bd-48e5-93c6-dd2bb0bc9637",
                "label" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "name" : "备用字段3",
                "id" : "ef058631-b5a1-448e-880e-cdbb4dfefaf8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "originalId" : "ef058631-b5a1-448e-880e-cdbb4dfefaf8",
                "label" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "name" : "备用字段4",
                "id" : "701a31fd-8fcf-47ac-a625-1c229c5a7bae",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "originalId" : "701a31fd-8fcf-47ac-a625-1c229c5a7bae",
                "label" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "name" : "备用字段5",
                "id" : "3a335ec3-96f4-42c4-b2c8-49b00935b15f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "originalId" : "3a335ec3-96f4-42c4-b2c8-49b00935b15f",
                "label" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "name" : "备用字段6",
                "id" : "e6f3fa61-2cc7-4c3f-94ee-a5f2fb1ab00b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "originalId" : "e6f3fa61-2cc7-4c3f-94ee-a5f2fb1ab00b",
                "label" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "name" : "备用字段7",
                "id" : "74c80bc5-47a5-4c2a-b74f-3e1f3c94618b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "originalId" : "74c80bc5-47a5-4c2a-b74f-3e1f3c94618b",
                "label" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "name" : "备用字段8",
                "id" : "2011b104-487f-4ba0-bdc9-83efe7702466",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "originalId" : "2011b104-487f-4ba0-bdc9-83efe7702466",
                "label" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "name" : "备用字段9",
                "id" : "910cf847-97eb-4f55-99fa-4894c68f00f2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "originalId" : "910cf847-97eb-4f55-99fa-4894c68f00f2",
                "label" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "name" : "备用字段10",
                "id" : "e266fd31-56d1-4dd5-985e-393e17b59682",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "originalId" : "e266fd31-56d1-4dd5-985e-393e17b59682",
                "label" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "a7de03a7-e2a3-4128-8dcb-b186d3e96aa0",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoA7de",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人",
                    "id" : "a7de03a7-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间",
                    "id" : "a7de03a7-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "a7de03a7-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "a7de03a7-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "a7de03a7-e2a3-4128-8dcb-b186d3e96aa0",
                "label" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "95172764-b06e-44f0-b8ca-5a8e0ea27e96",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "originalId" : "95172764-b06e-44f0-b8ca-5a8e0ea27e96",
                "label" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "6288891b-a578-4a9e-b7d2-34582743e0ea",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 0,
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomDataState",
                "originalId" : "6288891b-a578-4a9e-b7d2-34582743e0ea",
                "label" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "code" : "MomDataStatus",
                "bindingField" : "momDataStatus",
                "bindingPath" : "momDataStatus",
                "name" : "数据状态布尔类型",
                "id" : "73efc5c5-fcbe-4c27-a303-5a9d337575c3",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataStatus",
                "originalId" : "73efc5c5-fcbe-4c27-a303-5a9d337575c3",
                "label" : "momDataStatus"
              }, {
                "$type" : "ComplexField",
                "id" : "6c8ac3cc-3ccb-4c62-9445-367202e9c694",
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
                    "id" : "37785a43-dc6c-4205-8f6c-5f784790ac89",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomMomAssociatedArea",
                    "label" : "momMomAssociatedArea",
                    "originalId" : "37785a43-dc6c-4205-8f6c-5f784790ac89",
                    "bindingField" : "momMomAssociatedArea",
                    "bindingPath" : "momMomAssociatedArea.momMomAssociatedArea",
                    "name" : "关联区域",
                    "path" : "MomMomAssociatedArea.MomMomAssociatedArea"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "5048952e-294e-4c63-b70c-6106cd24f09d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momMomAssociatedArea_ID",
                    "originalId" : "5048952e-294e-4c63-b70c-6106cd24f09d",
                    "bindingField" : "momMomAssociatedArea_MomMomAssociatedArea_ID",
                    "bindingPath" : "momMomAssociatedArea.momMomAssociatedArea_ID",
                    "name" : "主键",
                    "path" : "MomMomAssociatedArea.MomMomAssociatedArea_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "99ca0e82-790a-4cf9-8b88-a6ce99f66235",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomAreaName",
                    "label" : "momMomAssociatedArea_MomAreaName",
                    "originalId" : "99ca0e82-790a-4cf9-8b88-a6ce99f66235",
                    "bindingField" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                    "bindingPath" : "momMomAssociatedArea.momMomAssociatedArea_MomAreaName",
                    "name" : "区域名称",
                    "path" : "MomMomAssociatedArea.MomMomAssociatedArea_MomAreaName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momMomAssociatedArea",
                  "displayName" : "区域管理",
                  "name" : "GCJMSYMQYGL3778"
                },
                "code" : "MomMomAssociatedArea",
                "label" : "momMomAssociatedArea",
                "originalId" : "6c8ac3cc-3ccb-4c62-9445-367202e9c694",
                "bindingField" : "momMomAssociatedArea",
                "bindingPath" : "momMomAssociatedArea",
                "name" : "关联区域",
                "path" : "MomMomAssociatedArea"
              } ],
              "name" : "GCJMHQYGZZXGL",
              "displayName" : "工作中心管理"
            },
            "label" : "gcjmhqygzzxgls"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "name" : "工作中心维护_frm",
          "id" : "9ab3140d-971c-4489-bc50-2d19d08f9f17"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GCJMhqyGZZXWHs_state_machine",
          "name" : "工作中心维护_frm",
          "uri" : "e9fb67d7-8650-4384-a31d-65d340897270",
          "code" : "GCJMhqyGZZXWHs_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工作中心管理",
          "fields" : [ ],
          "stateMachine" : "GCJMhqyGZZXWHs_state_machine",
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
            "id" : "4ff09d3d-3fd0-4f8f-b0ba-c0c3aa8e6053",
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
            "id" : "551180c1-99e9-41e7-b263-f85e53b43195",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "9a9fb07e-3a82-41c1-94e6-693a382982e1",
            "code" : "buttonClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/id}"
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "bd31af11-930a-417f-8f1e-528ff196834c",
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
          "name" : "工作中心管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "f19a80cd-ae32-4c04-b81b-9a3d95297d29",
            "fieldName" : "momWorkCenterCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "7c3132bd-c5c3-422d-97f2-af3212972c91",
            "fieldName" : "momWorkCenterName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "acf15b79-09e8-4090-9ae2-4ee251502a05",
            "fieldName" : "momWorkCenterType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "dcf8fad6-a75e-4ef4-acbb-224545f33542",
            "fieldName" : "momMaterialPreparationCenter",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "editor" : {
                "$type" : "RadioGroup"
              },
              "name" : "备料中心",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "99ca0e82-790a-4cf9-8b88-a6ce99f66235",
            "fieldName" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "GCJMHQYGZZXGL.momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                  "displayName" : "所属区域帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momAreaName",
                "displayType" : "List",
                "mapFields" : "{'id':'momMomAssociatedArea.momMomAssociatedArea','momAreaName':'momMomAssociatedArea.momMomAssociatedArea_MomAreaName'}",
                "helpId" : "8f13d1cb-7265-4401-b246-f7038093f328"
              },
              "name" : "所属区域",
              "require" : true,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工作中心维护'}}</h4>"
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
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "buttonClick",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  }, {
                    "id" : "button-cancel",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false,
                "inlineStyle" : null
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
                "id" : "momWorkCenterCode_f19a80cd_qamy",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工作中心编码",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterCode",
                  "field" : "f19a80cd-ae32-4c04-b81b-9a3d95297d29",
                  "fullPath" : "MomWorkCenterCode"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momWorkCenterCode",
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
                "id" : "momWorkCenterName_7c3132bd_fh6z",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工作中心名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterName",
                  "field" : "7c3132bd-c5c3-422d-97f2-af3212972c91",
                  "fullPath" : "MomWorkCenterName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momWorkCenterName",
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
                "id" : "momWorkCenterType_acf15b79_fybo",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "工作中心类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterType",
                  "field" : "acf15b79-09e8-4090-9ae2-4ee251502a05",
                  "fullPath" : "MomWorkCenterType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "机器人工作中心",
                  "value" : "0"
                }, {
                  "name" : "人工工作中心",
                  "value" : "1"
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
                "path" : "momWorkCenterType",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change"
              }, {
                "id" : "momMaterialPreparationCenter_dcf8fad6_kne7",
                "type" : "RadioGroup",
                "titleSourceType" : "static",
                "title" : "备料中心",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialPreparationCenter",
                  "field" : "dcf8fad6-a75e-4ef4-acbb-224545f33542",
                  "fullPath" : "MomMaterialPreparationCenter"
                },
                "placeHolder" : "",
                "enumData" : [ {
                  "name" : "是",
                  "value" : "0"
                }, {
                  "name" : "否",
                  "value" : "1"
                } ],
                "isHorizontal" : true,
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "dataSourceType" : "static",
                "textField" : "name",
                "valueField" : "value",
                "path" : "momMaterialPreparationCenter",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "change"
              }, {
                "id" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "所属区域",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                  "field" : "99ca0e82-790a-4cf9-8b88-a6ce99f66235",
                  "fullPath" : "MomMomAssociatedArea.MomMomAssociatedArea_MomAreaName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "GCJMHQYGZZXGL.momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                  "displayName" : "所属区域帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momAreaName",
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
                "mapFields" : "{'id':'momMomAssociatedArea.momMomAssociatedArea','momAreaName':'momMomAssociatedArea.momMomAssociatedArea_MomAreaName'}",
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
                "path" : "momMomAssociatedArea.momMomAssociatedArea_MomAreaName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "8f13d1cb-7265-4401-b246-f7038093f328"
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
            "host" : "4ff09d3d-3fd0-4f8f-b0ba-c0c3aa8e6053",
            "handler" : "SaveAndClose"
          }, {
            "host" : "551180c1-99e9-41e7-b263-f85e53b43195",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "bd31af11-930a-417f-8f1e-528ff196834c",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "name" : "GCJMhqyGZZXWHs_frm_Controller.webcmd",
          "code" : "GCJMhqyGZZXWHs_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "refedHandlers" : [ {
            "host" : "9a9fb07e-3a82-41c1-94e6-693a382982e1",
            "handler" : "buttonClick"
          }, {
            "host" : "9a9fb07e-3a82-41c1-94e6-693a382982e1",
            "handler" : "buttonClick"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyxtsjgcjm-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "saveclilk",
            "name" : "点击保存",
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
        "metadataId" : "1bcc1d8f-7c25-4372-8b69-6b06037f15a3",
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
                "id" : "9a9fb07e-3a82-41c1-94e6-693a382982e1",
                "label" : "buttonClick",
                "name" : "保存点击事件",
                "handlerName" : "buttonClick",
                "params" : [ {
                  "id" : "ec184677-31da-4249-9546-3ad3336b2e27",
                  "name" : "mainId",
                  "value" : "{DATA~/#{root-component}/id}",
                  "shownName" : "mainId",
                  "description" : "",
                  "editorType" : "",
                  "isRetVal" : false,
                  "origin" : {
                    "dict" : null,
                    "required" : null,
                    "defaultValue" : null,
                    "constraint" : null,
                    "kind" : "DefaultParameter",
                    "controlType" : null,
                    "helpInfo" : null,
                    "paramConstraint" : null,
                    "enumCollection" : [ ],
                    "extensionKeys" : null,
                    "Code" : "mainId",
                    "Name" : "mainId",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "ec184677-31da-4249-9546-3ad3336b2e27",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                } ],
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "bd31af11-930a-417f-8f1e-528ff196834c",
                "label" : "GCJMhqyGZZXWHs_frm_Controller",
                "name" : "工作中心维护_frm_Controller"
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
                "id" : "551180c1-99e9-41e7-b263-f85e53b43195",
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
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}