{
  "Header" : {
    "Code" : "GCJMhqyGZZXMa",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
    "CertId" : null,
    "Name" : "工作中心管理",
    "FileName" : "GCJMhqyGZZXMa.frm",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "afbc1a0d-f123-4380-b952-2816c59a05ef",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "5612339b-4855-4334-9da9-ea72bca37d85",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
      "Code" : "GCJMhqyGZZXMa.frm",
      "Name" : "GCJMhqyGZZXMa.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "afbc1a0d-f123-4380-b952-2816c59a05ef",
    "Contents" : {
      "module" : {
        "id" : "GCJMhqyGZZXMa",
        "code" : "GCJMhqyGZZXMa",
        "name" : "工作中心管理",
        "caption" : "工作中心管理",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-07-07T04:02:17.815Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "be5f1a9d-aef9-44a4-9f61-91c89a1af393",
          "eapiCode" : "GCJMhqyGZZXMa_frm",
          "eapiName" : "工作中心管理_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
          "variables" : [ ],
          "code" : "GCJMhqyGZZXMa_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GCJMhqyGZZXMa_frm",
          "entities" : [ {
            "code" : "GCJMHQYGZZXGL",
            "name" : "工作中心管理",
            "id" : "6ba3d0a2-7df5-4237-8e6b-f46fa559baff",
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
                "id" : "1cfe71df-66ad-4b0f-9e67-2c1893cdc521",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "1cfe71df-66ad-4b0f-9e67-2c1893cdc521",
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
                "id" : "cc65589b-1ef3-46f4-8cff-3e8d266de138",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "cc65589b-1ef3-46f4-8cff-3e8d266de138",
                "label" : "version"
              }, {
                "$type" : "ComplexField",
                "code" : "BillStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "name" : "状态",
                "id" : "000b4cbf-6cab-46fd-b8a2-c3dd3ec2f6f0",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState000b",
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
                    "id" : "000b4cbf-0101-468f-ae3f-40c76c0f06b0",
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
                "originalId" : "000b4cbf-6cab-46fd-b8a2-c3dd3ec2f6f0",
                "label" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "code" : "ProcessInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "name" : "流程实例",
                "id" : "ef0a1458-8aee-4544-8246-cf186a040f1f",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceEf0a",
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
                    "id" : "ef0a1458-ad8f-4da3-a430-c8a7f2162135",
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
                "originalId" : "ef0a1458-8aee-4544-8246-cf186a040f1f",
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
                "id" : "7379e736-e213-4093-a90d-e055b59e9981",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWorkCenterCode",
                "originalId" : "7379e736-e213-4093-a90d-e055b59e9981",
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
                "id" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWorkCenterName",
                "originalId" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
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
                "id" : "4089ab86-ce20-4be2-9fcc-c2ca7bb21079",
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
                "originalId" : "4089ab86-ce20-4be2-9fcc-c2ca7bb21079",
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
                "id" : "a0c62bca-0578-4a87-81d2-1ce5404263d5",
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
                "originalId" : "a0c62bca-0578-4a87-81d2-1ce5404263d5",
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
                "id" : "269d66f6-5b34-4147-a31f-d328fe4d54e8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomRegion",
                "originalId" : "269d66f6-5b34-4147-a31f-d328fe4d54e8",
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
                "id" : "6dd1ed3d-994f-4360-a179-01c57bec1615",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataType",
                "originalId" : "6dd1ed3d-994f-4360-a179-01c57bec1615",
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
                "id" : "f4d9d3c8-02bb-4278-b428-f9e552533b76",
                "type" : {
                  "$type" : "StringType",
                  "length" : 5000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Momremarks",
                "originalId" : "f4d9d3c8-02bb-4278-b428-f9e552533b76",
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
                "id" : "d735a298-64d5-4511-96ee-b14e3edf18fb",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "originalId" : "d735a298-64d5-4511-96ee-b14e3edf18fb",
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
                "id" : "9b2553d5-5d5d-4002-a3aa-58e5ff3bcb6c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "originalId" : "9b2553d5-5d5d-4002-a3aa-58e5ff3bcb6c",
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
                "id" : "b2852df3-20c0-4d79-a8df-41531f2ffcf3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "originalId" : "b2852df3-20c0-4d79-a8df-41531f2ffcf3",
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
                "id" : "8ff373fa-08a3-40be-83c6-c5499655d2b7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "originalId" : "8ff373fa-08a3-40be-83c6-c5499655d2b7",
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
                "id" : "2cbb71ad-2a26-482f-83fa-04d7e40eaf7b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "originalId" : "2cbb71ad-2a26-482f-83fa-04d7e40eaf7b",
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
                "id" : "d84982ee-0b08-49af-832c-d1baac9aeee6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "originalId" : "d84982ee-0b08-49af-832c-d1baac9aeee6",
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
                "id" : "57c7b4f1-4417-4474-b571-3dea3be115ca",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "originalId" : "57c7b4f1-4417-4474-b571-3dea3be115ca",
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
                "id" : "c2898082-2d4a-43ee-a027-b42556b7c378",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "originalId" : "c2898082-2d4a-43ee-a027-b42556b7c378",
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
                "id" : "56a77b61-5717-4c35-b790-59b3c80df2ce",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "originalId" : "56a77b61-5717-4c35-b790-59b3c80df2ce",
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
                "id" : "d35b7cfe-4824-42c4-857a-1f811823b1cf",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "originalId" : "d35b7cfe-4824-42c4-857a-1f811823b1cf",
                "label" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "ac078f4f-e8c6-45cc-bdcf-f8e0770a72de",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoAc07",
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
                    "id" : "ac078f4f-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "ac078f4f-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "ac078f4f-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "ac078f4f-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "ac078f4f-e8c6-45cc-bdcf-f8e0770a72de",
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
                "id" : "4b6a7cb0-abdf-4a6b-9688-e94e0a670fb3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "originalId" : "4b6a7cb0-abdf-4a6b-9688-e94e0a670fb3",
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
                "id" : "fdf5fe8f-8841-480e-a769-366bad4d3548",
                "type" : {
                  "$type" : "NumericType",
                  "precision" : 0,
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字"
                },
                "path" : "MomDataState",
                "originalId" : "fdf5fe8f-8841-480e-a769-366bad4d3548",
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
                "id" : "388a3f1e-b8fc-4f66-86f7-e516ea347b7d",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataStatus",
                "originalId" : "388a3f1e-b8fc-4f66-86f7-e516ea347b7d",
                "label" : "momDataStatus"
              }, {
                "$type" : "ComplexField",
                "id" : "07577b0c-44da-492e-8d5c-493e93d1b528",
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
                    "id" : "60a2e042-cba4-4adc-aa5f-97b7df127278",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momMomAssociatedArea_ID",
                    "originalId" : "60a2e042-cba4-4adc-aa5f-97b7df127278",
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
                    "id" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomAreaName",
                    "label" : "momMomAssociatedArea_MomAreaName",
                    "originalId" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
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
                "originalId" : "07577b0c-44da-492e-8d5c-493e93d1b528",
                "bindingField" : "momMomAssociatedArea",
                "bindingPath" : "momMomAssociatedArea",
                "name" : "关联区域",
                "path" : "MomMomAssociatedArea"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momAssociatedPlant",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "c0926954-25e6-43be-bf9e-390b7370ce11",
                    "label" : "momAssociatedPlant",
                    "path" : "MomAssociatedPlant.MomAssociatedPlant",
                    "originalId" : "c0926954-25e6-43be-bf9e-390b7370ce11",
                    "code" : "MomAssociatedPlant",
                    "bindingPath" : "momAssociatedPlant.momAssociatedPlant",
                    "bindingField" : "momAssociatedPlant",
                    "name" : "关联厂区"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "d9952246-60b8-42d3-8325-d22fb6e00ff2",
                    "label" : "momAssociatedPlant_ID",
                    "path" : "MomAssociatedPlant.MomAssociatedPlant_ID",
                    "originalId" : "d9952246-60b8-42d3-8325-d22fb6e00ff2",
                    "code" : "ID",
                    "bindingPath" : "momAssociatedPlant.momAssociatedPlant_ID",
                    "bindingField" : "momAssociatedPlant_MomAssociatedPlant_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "ed2d1058-8223-4ecd-847e-66c4b40ac85a",
                    "label" : "momAssociatedPlant_MomPlantName",
                    "path" : "MomAssociatedPlant.MomAssociatedPlant_MomPlantName",
                    "originalId" : "ed2d1058-8223-4ecd-847e-66c4b40ac85a",
                    "code" : "MomPlantName",
                    "bindingPath" : "momAssociatedPlant.momAssociatedPlant_MomPlantName",
                    "bindingField" : "momAssociatedPlant_MomAssociatedPlant_MomPlantName",
                    "name" : "厂区名称"
                  } ],
                  "displayName" : "厂区管理",
                  "name" : "GCJMSYMCQGLC092"
                },
                "id" : "f1f2d7bf-934b-433c-9755-c949749dd176",
                "label" : "momAssociatedPlant",
                "path" : "MomAssociatedPlant",
                "originalId" : "f1f2d7bf-934b-433c-9755-c949749dd176",
                "code" : "MomAssociatedPlant",
                "bindingPath" : "momAssociatedPlant",
                "bindingField" : "momAssociatedPlant",
                "name" : "关联厂区"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momAssociatedFactory",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "06bd6f06-fb86-4a14-aba8-b7a5c66d3e40",
                    "label" : "momAssociatedFactory",
                    "path" : "MomAssociatedFactory.MomAssociatedFactory",
                    "originalId" : "06bd6f06-fb86-4a14-aba8-b7a5c66d3e40",
                    "code" : "MomAssociatedFactory",
                    "bindingPath" : "momAssociatedFactory.momAssociatedFactory",
                    "bindingField" : "momAssociatedFactory",
                    "name" : "关联工厂"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "39a73832-06f3-4ad0-8c51-f2b43781f106",
                    "label" : "momAssociatedFactory_ID",
                    "path" : "MomAssociatedFactory.MomAssociatedFactory_ID",
                    "originalId" : "39a73832-06f3-4ad0-8c51-f2b43781f106",
                    "code" : "ID",
                    "bindingPath" : "momAssociatedFactory.momAssociatedFactory_ID",
                    "bindingField" : "momAssociatedFactory_MomAssociatedFactory_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "eec7f97e-7050-47f0-82f2-85570723cad7",
                    "label" : "momAssociatedFactory_MomFactoryName",
                    "path" : "MomAssociatedFactory.MomAssociatedFactory_MomFactoryName",
                    "originalId" : "eec7f97e-7050-47f0-82f2-85570723cad7",
                    "code" : "MomFactoryName",
                    "bindingPath" : "momAssociatedFactory.momAssociatedFactory_MomFactoryName",
                    "bindingField" : "momAssociatedFactory_MomAssociatedFactory_MomFactoryName",
                    "name" : "工厂名称"
                  } ],
                  "displayName" : "工厂管理",
                  "name" : "GCJMSYMGCGL06bd"
                },
                "id" : "7e83640b-e05e-40f3-b686-69ce492bb4f6",
                "label" : "momAssociatedFactory",
                "path" : "MomAssociatedFactory",
                "originalId" : "7e83640b-e05e-40f3-b686-69ce492bb4f6",
                "code" : "MomAssociatedFactory",
                "bindingPath" : "momAssociatedFactory",
                "bindingField" : "momAssociatedFactory",
                "name" : "关联工厂"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "associatedArea",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "22fc6533-33a5-402f-bcd9-899a358eef98",
                    "label" : "associatedArea",
                    "path" : "AssociatedArea.AssociatedArea",
                    "originalId" : "22fc6533-33a5-402f-bcd9-899a358eef98",
                    "code" : "AssociatedArea",
                    "bindingPath" : "associatedArea.associatedArea",
                    "bindingField" : "associatedArea",
                    "name" : "关联基地"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "43ca6b32-218b-4206-9c63-3476b01412cf",
                    "label" : "associatedArea_ID",
                    "path" : "AssociatedArea.AssociatedArea_ID",
                    "originalId" : "43ca6b32-218b-4206-9c63-3476b01412cf",
                    "code" : "ID",
                    "bindingPath" : "associatedArea.associatedArea_ID",
                    "bindingField" : "associatedArea_AssociatedArea_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "4660eae0-7a8f-42c2-8fdf-5c8686634a09",
                    "label" : "associatedArea_MomBaseName",
                    "path" : "AssociatedArea.AssociatedArea_MomBaseName",
                    "originalId" : "4660eae0-7a8f-42c2-8fdf-5c8686634a09",
                    "code" : "MomBaseName",
                    "bindingPath" : "associatedArea.associatedArea_MomBaseName",
                    "bindingField" : "associatedArea_AssociatedArea_MomBaseName",
                    "name" : "基地名称"
                  } ],
                  "displayName" : "基地管理",
                  "name" : "GCJMHQYJDGL22fc"
                },
                "id" : "9301df3d-a9c4-44f4-9fcd-bfc419f060f6",
                "label" : "associatedArea",
                "path" : "AssociatedArea",
                "originalId" : "9301df3d-a9c4-44f4-9fcd-bfc419f060f6",
                "code" : "AssociatedArea",
                "bindingPath" : "associatedArea",
                "bindingField" : "associatedArea",
                "name" : "关联基地"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "associatedCompany",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "6bca35f7-2b9c-41b5-a511-86166a64e602",
                    "label" : "associatedCompany",
                    "path" : "AssociatedCompany.AssociatedCompany",
                    "originalId" : "6bca35f7-2b9c-41b5-a511-86166a64e602",
                    "code" : "AssociatedCompany",
                    "bindingPath" : "associatedCompany.associatedCompany",
                    "bindingField" : "associatedCompany",
                    "name" : "关联公司"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "d69d8a78-f90c-44db-a461-b8b1cb527c7d",
                    "label" : "associatedCompany_ID",
                    "path" : "AssociatedCompany.AssociatedCompany_ID",
                    "originalId" : "d69d8a78-f90c-44db-a461-b8b1cb527c7d",
                    "code" : "ID",
                    "bindingPath" : "associatedCompany.associatedCompany_ID",
                    "bindingField" : "associatedCompany_AssociatedCompany_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "c5cb6f9b-feac-4f1b-9a6c-102348c731c6",
                    "label" : "associatedCompany_MomCompanyName",
                    "path" : "AssociatedCompany.AssociatedCompany_MomCompanyName",
                    "originalId" : "c5cb6f9b-feac-4f1b-9a6c-102348c731c6",
                    "code" : "MomCompanyName",
                    "bindingPath" : "associatedCompany.associatedCompany_MomCompanyName",
                    "bindingField" : "associatedCompany_AssociatedCompany_MomCompanyName",
                    "name" : "公司名称"
                  } ],
                  "displayName" : "公司管理",
                  "name" : "GCJMHQYGSGL6bca"
                },
                "id" : "89d2e4ff-7d7b-4546-8dcf-b25c86d08848",
                "label" : "associatedCompany",
                "path" : "AssociatedCompany",
                "originalId" : "89d2e4ff-7d7b-4546-8dcf-b25c86d08848",
                "code" : "AssociatedCompany",
                "bindingPath" : "associatedCompany",
                "bindingField" : "associatedCompany",
                "name" : "关联公司"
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
          "name" : "工作中心管理_frm",
          "id" : "fa58833b-7e91-42c4-b968-620117e19aad"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GCJMhqyGZZXMa_state_machine",
          "name" : "工作中心管理_frm",
          "uri" : "0a4d514b-444a-4a3a-b8bb-a18344383b5d",
          "code" : "GCJMhqyGZZXMa_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工作中心管理",
          "fields" : [ ],
          "stateMachine" : "GCJMhqyGZZXMa_state_machine",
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
              "value" : "{UISTATE~/root-component/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "de4ca87c-c547-4374-a75e-bd3814e26f14",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"工作中心新增\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6512",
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
            "id" : "6654f306-1529-49ec-b05a-6fb2515646e6",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"工作中心编辑\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6512",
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
            "id" : "ee7807ac-60a5-472e-b493-97e43029933e",
            "code" : "rootviewmodeldelete1",
            "name" : "delete逻辑删除1",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{UISTATE~/data-grid-component/ids}"
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1"
            }, {
              "name" : "loadCmdName",
              "shownName" : "数据刷新命令名称",
              "value" : ""
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "数据刷新命令对应的FrameId",
              "value" : ""
            } ],
            "handlerName" : "delete",
            "cmpId" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "36ff1ba5-992e-49c0-af0b-08310ed4be44",
            "code" : "rootviewmodelmyEdit1",
            "name" : "自定义编辑1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "myEdit",
            "cmpId" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "9abfd5f7-7fba-4e9e-ae9e-495e60aee3fd",
            "code" : "rootviewmodelmyEdit2",
            "name" : "自定义删除1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodeldelete1",
              "defaultValue" : null
            } ],
            "handlerName" : "myEdit",
            "cmpId" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "67fdf91c-79a1-4f56-b7c6-997dc53f8459",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "Load1"
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "b6e4c1dc-5f70-43d2-b305-d4463ddbbbdd",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "工作中心管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "7379e736-e213-4093-a90d-e055b59e9981",
            "fieldName" : "momWorkCenterCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
            "fieldName" : "momWorkCenterName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4089ab86-ce20-4be2-9fcc-c2ca7bb21079",
            "fieldName" : "momWorkCenterType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "a0c62bca-0578-4a87-81d2-1ce5404263d5",
            "fieldName" : "momMaterialPreparationCenter",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "ac078f4f-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ac078f4f-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ac078f4f-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "更新人"
            }
          }, {
            "type" : "Form",
            "id" : "ac078f4f-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
            "fieldName" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属区域"
            }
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
              "value" : "root-component"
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
              "class" : "f-page f-page-is-managelist  f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-42e0",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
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
              "enableAccordion" : false,
              "accordionMode" : "default",
              "showHeader" : false,
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "contents" : [ {
                "id" : "query-scheme-42e0",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "7379e736-e213-4093-a90d-e055b59e9981",
                  "labelCode" : "MomWorkCenterCode",
                  "code" : "MomWorkCenterCode",
                  "name" : "工作中心编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7379e736-e213-4093-a90d-e055b59e9981",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
                  "labelCode" : "MomWorkCenterName",
                  "code" : "MomWorkCenterName",
                  "name" : "工作中心名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
                  "labelCode" : "MomMomAssociatedArea.MomMomAssociatedArea_MomAreaName",
                  "code" : "MomAreaName",
                  "name" : "所属区域名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "8f13d1cb-7265-4401-b246-f7038093f328",
                    "uri" : "GCJMHQYGZZXGL.momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                    "idField" : "id",
                    "valueField" : "momAreaName",
                    "textField" : "momAreaName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ {
                      "filterField" : "MomAreaName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "parsed" : false,
                      "rbracket" : "",
                      "lbracket" : ""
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
                      "parsed" : false,
                      "rbracket" : "",
                      "lbracket" : ""
                    } ],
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
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "7379e736-e213-4093-a90d-e055b59e9981",
                  "labelCode" : "MomWorkCenterCode",
                  "code" : "MomWorkCenterCode",
                  "name" : "工作中心编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7379e736-e213-4093-a90d-e055b59e9981",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
                  "labelCode" : "MomWorkCenterName",
                  "code" : "MomWorkCenterName",
                  "name" : "工作中心名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
                  "labelCode" : "MomMomAssociatedArea.MomMomAssociatedArea_MomAreaName",
                  "code" : "MomAreaName",
                  "name" : "所属区域名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "8f13d1cb-7265-4401-b246-f7038093f328",
                    "uri" : "GCJMHQYGZZXGL.momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                    "idField" : "id",
                    "valueField" : "momAreaName",
                    "textField" : "momAreaName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ {
                      "filterField" : "MomAreaName",
                      "filterNode" : null,
                      "value" : "null",
                      "inValues" : null,
                      "excludeEscapeCharacter" : [ ],
                      "enableEscape" : true,
                      "relation" : 1,
                      "expresstype" : 0,
                      "compare" : 13,
                      "customConditionValue" : null,
                      "parsed" : false,
                      "rbracket" : "",
                      "lbracket" : ""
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
                      "parsed" : false,
                      "rbracket" : "",
                      "lbracket" : ""
                    } ],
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
                } ],
                "formId" : "GCJMhqyGZZXMa",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "Filter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工作中心管理'}}</h4>"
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
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelmyEdit1",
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
                    "id" : "toolBarItem-zmo8",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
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
                "id" : "modalcontainer_6512",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "GCJMhqyGZZXWHs-4n4i-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "GCJMhqyGZZXWHs-4n4i-component-GCJMhqyGZZXWHs-root-component"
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
              "dataSource" : "gcjmhqygzzxgls",
              "fields" : [ {
                "id" : "momWorkCenterCode_7379e736_d38o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工作中心编码",
                "captionTemplate" : null,
                "dataField" : "momWorkCenterCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterCode",
                  "field" : "7379e736-e213-4093-a90d-e055b59e9981",
                  "fullPath" : "MomWorkCenterCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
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
                "index" : 0,
                "__checked__" : false,
                "frozen" : "none"
              }, {
                "id" : "momWorkCenterName_96aca762_0bl0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工作中心名称",
                "captionTemplate" : null,
                "dataField" : "momWorkCenterName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterName",
                  "field" : "96aca762-3cc1-4096-bf07-81b52ea384a8",
                  "fullPath" : "MomWorkCenterName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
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
                "index" : 1,
                "__checked__" : false,
                "frozen" : "none"
              }, {
                "id" : "momWorkCenterType_4089ab86_lskf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工作中心类型",
                "captionTemplate" : null,
                "dataField" : "momWorkCenterType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkCenterType",
                  "field" : "4089ab86-ce20-4be2-9fcc-c2ca7bb21079",
                  "fullPath" : "MomWorkCenterType"
                },
                "enumData" : [ {
                  "name" : "机器人工作中心",
                  "value" : "0"
                }, {
                  "name" : "人工工作中心",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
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
                "index" : 2,
                "__checked__" : false,
                "frozen" : "none"
              }, {
                "id" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_7d1e44e0_k2s0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属区域",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName",
                  "field" : "7d1e44e0-ae7c-4405-b622-c6c164850793",
                  "fullPath" : "MomMomAssociatedArea.MomMomAssociatedArea_MomAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMomAssociatedArea.momMomAssociatedArea_MomAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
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
                "index" : 3,
                "__checked__" : true,
                "frozen" : "none"
              }, {
                "id" : "momMaterialPreparationCenter_a0c62bca_j1uh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备料中心",
                "captionTemplate" : null,
                "dataField" : "momMaterialPreparationCenter",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialPreparationCenter",
                  "field" : "a0c62bca-0578-4a87-81d2-1ce5404263d5",
                  "fullPath" : "MomMaterialPreparationCenter"
                },
                "enumData" : [ {
                  "name" : "是",
                  "value" : "0"
                }, {
                  "name" : "否",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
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
                "index" : 4,
                "__checked__" : true,
                "frozen" : "none"
              }, {
                "id" : "momCreateEdit_CreatedBy_ac078f4f_67f5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "ac078f4f-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "index" : 5,
                "__checked__" : false,
                "frozen" : "none"
              }, {
                "id" : "momCreateEdit_CreatedOn_ac078f4f_4vl5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "ac078f4f-1961-459e-8e08-c613ea144d1c",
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
                "index" : 6,
                "__checked__" : false,
                "frozen" : "none"
              }, {
                "id" : "momCreateEdit_LastChangedBy_ac078f4f_kx6c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更新人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "ac078f4f-db7d-4441-a911-2d11ca7e8a44",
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
                "index" : 7,
                "__checked__" : false,
                "frozen" : "none"
              }, {
                "id" : "momCreateEdit_LastChangedOn_ac078f4f_4d9r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "ac078f4f-495b-4f29-a8fa-30644dd72fe6",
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
                "index" : 8,
                "__checked__" : false,
                "frozen" : "none"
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
              "headerGroup" : [ {
                "id" : "groupHeader_1694569683831",
                "halign" : "left",
                "caption" : "工作中心2",
                "groupHeader" : true,
                "parent" : null,
                "level" : 0,
                "rowspan" : 1,
                "colspan" : 2
              }, {
                "fieldRef" : "momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_7d1e44e0_k2s0",
                "parent" : "groupHeader_1694569683831",
                "level" : 1
              }, {
                "fieldRef" : "momMaterialPreparationCenter_a0c62bca_j1uh",
                "parent" : "groupHeader_1694569683831",
                "level" : 1
              }, {
                "id" : "groupHeader_1",
                "caption" : "工作中心",
                "halign" : "left",
                "groupHeader" : true,
                "parent" : null,
                "level" : 0,
                "rowspan" : 1,
                "colspan" : 3
              }, {
                "fieldRef" : "momWorkCenterCode_7379e736_d38o",
                "parent" : "groupHeader_1",
                "level" : 1
              }, {
                "fieldRef" : "momWorkCenterName_96aca762_0bl0",
                "parent" : "groupHeader_1",
                "level" : 1
              }, {
                "fieldRef" : "momWorkCenterType_4089ab86_lskf",
                "parent" : "groupHeader_1",
                "level" : 1
              }, {
                "id" : "__HOU_XUN_LIE_ID__",
                "caption" : "(候选列)",
                "houxunquNode" : true,
                "parent" : null,
                "level" : 0
              }, {
                "fieldRef" : "momCreateEdit_CreatedBy_ac078f4f_67f5",
                "parent" : "__HOU_XUN_LIE_ID__",
                "level" : 1
              }, {
                "fieldRef" : "momCreateEdit_CreatedOn_ac078f4f_4vl5",
                "parent" : "__HOU_XUN_LIE_ID__",
                "level" : 1
              }, {
                "fieldRef" : "momCreateEdit_LastChangedBy_ac078f4f_kx6c",
                "parent" : "__HOU_XUN_LIE_ID__",
                "level" : 1
              }, {
                "fieldRef" : "momCreateEdit_LastChangedOn_ac078f4f_4d9r",
                "parent" : "__HOU_XUN_LIE_ID__",
                "level" : 1
              } ],
              "AutoColumnWidthUseDblclick" : true,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "mergeFields" : [ "momWorkCenterType", "momWorkCenterName" ]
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
            "host" : "67fdf91c-79a1-4f56-b7c6-997dc53f8459",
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
          "id" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "name" : "GCJMhqyGZZXMa_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "ee7807ac-60a5-472e-b493-97e43029933e",
            "handler" : "delete"
          }, {
            "host" : "36ff1ba5-992e-49c0-af0b-08310ed4be44",
            "handler" : "myEdit"
          }, {
            "host" : "9abfd5f7-7fba-4e9e-ae9e-495e60aee3fd",
            "handler" : "myEdit"
          } ],
          "code" : "GCJMhqyGZZXMa_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "de4ca87c-c547-4374-a75e-bd3814e26f14",
            "handler" : "openDialog"
          }, {
            "host" : "6654f306-1529-49ec-b05a-6fb2515646e6",
            "handler" : "openDialog"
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
          "events" : [ ],
          "commands" : [ {
            "code" : "loaddata",
            "name" : "加载数据",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "GCJMhqyGZZXWHs-4n4i-component",
          "subscribeOn" : "saveclilk",
          "targetComponent" : "GCJMhqyGZZXMa",
          "invoke" : "loaddata",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "afbc1a0d-f123-4380-b952-2816c59a05ef",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-42e0",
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
                "id" : "de4ca87c-c547-4374-a75e-bd3814e26f14",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1000\",\"height\":\"400\",\"cancelChanges\":true,\"title\":\"工作中心新增\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6512",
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
                "id" : "36ff1ba5-992e-49c0-af0b-08310ed4be44",
                "label" : "rootviewmodelmyEdit1",
                "name" : "自定义编辑1",
                "handlerName" : "myEdit",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
                "label" : "GCJMhqyGZZXMa_frm_Controller",
                "name" : "工作中心管理_frm_Controller"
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
                "id" : "ee7807ac-60a5-472e-b493-97e43029933e",
                "label" : "rootviewmodeldelete1",
                "name" : "delete逻辑删除1",
                "handlerName" : "delete",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "id",
                  "value" : "{UISTATE~/data-grid-component/ids}"
                }, {
                  "name" : "flag",
                  "shownName" : "flag",
                  "value" : "1"
                }, {
                  "name" : "loadCmdName",
                  "shownName" : "数据刷新命令名称",
                  "value" : ""
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "数据刷新命令对应的FrameId",
                  "value" : ""
                } ],
                "cmpId" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "74a8d7b6-ee72-47f7-ab1b-a46358fdad94",
                "label" : "GCJMhqyGZZXMa_frm_Controller",
                "name" : "工作中心管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-zmo8",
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
                "id" : "67fdf91c-79a1-4f56-b7c6-997dc53f8459",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}"
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
                  "value" : "root-component"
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
                  "value" : "root-component"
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
                  "value" : "root-component"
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
          "id" : "GCJMhqyGZZXWHs-4n4i-component",
          "uri" : "1bcc1d8f-7c25-4372-8b69-6b06037f15a3",
          "name" : "工作中心维护",
          "code" : "GCJMhqyGZZXWHs",
          "fileName" : "GCJMhqyGZZXWHs.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Front",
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
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_6512",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyxtsjgcjm-front",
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