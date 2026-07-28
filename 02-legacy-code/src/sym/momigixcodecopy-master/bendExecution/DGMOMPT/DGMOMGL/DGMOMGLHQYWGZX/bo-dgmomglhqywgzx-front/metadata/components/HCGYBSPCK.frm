{
  "Header" : {
    "Code" : "HCGYBSPCK",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "焊材工艺表审批查看",
    "FileName" : "HCGYBSPCK.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "焊材工艺表审批查看",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "dba5d988-716b-41f1-a123-561618c21090",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "5204faf9-f09a-46f7-a15f-aa48e24836cd",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "HCGYBSPCK.frm",
      "Name" : "HCGYBSPCK.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "dba5d988-716b-41f1-a123-561618c21090",
    "Contents" : {
      "module" : {
        "id" : "HCGYBSPCK",
        "code" : "HCGYBSPCK",
        "name" : "焊材工艺表审批查看",
        "caption" : "焊材工艺表审批查看",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2026-05-11T02:44:34.601Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "d3dcfe77-aa91-4c73-b00f-54bc980878af",
          "eapiCode" : "HCGYBSPCK_frm",
          "eapiName" : "焊材工艺表审批查看_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "焊材工艺表审批查看_frm",
          "id" : "99f16a07-2c45-4e2a-a5c0-84b9f24209a9",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "焊材工艺表106",
            "id" : "ee603695-0e34-4fa9-b142-f537fd4c09a7",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : true,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "eaf8937f-2a51-422e-9892-7866641a9896",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "eaf8937f-2a51-422e-9892-7866641a9896",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "版本",
                "id" : "76854769-350a-4f3e-9c23-2155f74067db",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "76854769-350a-4f3e-9c23-2155f74067db",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "05396dd4-94da-4c3d-aad2-1502757e1b65",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState0539",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "状态",
                    "id" : "05396dd4-0101-468f-ae3f-40c76c0f06b0",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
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
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "BillStatus.BillState",
                    "label" : "billState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "code" : "BillState",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "label" : "billStatus",
                "originalId" : "05396dd4-94da-4c3d-aad2-1502757e1b65",
                "code" : "BillStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "0a687480-ec53-4337-a66d-1571f68415ad",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance0a68",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "流程实例",
                    "id" : "0a687480-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "label" : "processInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "code" : "ProcessInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "label" : "processInstance",
                "originalId" : "0a687480-ec53-4337-a66d-1571f68415ad",
                "code" : "ProcessInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "488e2470-ef98-4fc2-b505-210351ae91d6",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo488e",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "488e2470-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "创建时间",
                    "id" : "488e2470-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "488e2470-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "最后修改时间",
                    "id" : "488e2470-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人ID",
                    "id" : "488e2470-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "label" : "createdById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "code" : "CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人ID",
                    "id" : "488e2470-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "label" : "lastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "code" : "LastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "488e2470-ef98-4fc2-b505-210351ae91d6",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "8aeeb3b3-6045-4091-a362-0a67b1aba652",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "8aeeb3b3-6045-4091-a362-0a67b1aba652",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "结构件",
                "id" : "863fab28-a613-4be4-861d-d46844bc91bb",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "StructuralComponent",
                "label" : "structuralComponent",
                "originalId" : "863fab28-a613-4be4-861d-d46844bc91bb",
                "code" : "StructuralComponent",
                "bindingField" : "structuralComponent",
                "bindingPath" : "structuralComponent"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "母材材质1",
                "id" : "1d21320d-f4f2-49c5-a5cd-357816ed0f13",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "BaseMaterial1",
                "label" : "baseMaterial1",
                "originalId" : "1d21320d-f4f2-49c5-a5cd-357816ed0f13",
                "code" : "BaseMaterial1",
                "bindingField" : "baseMaterial1",
                "bindingPath" : "baseMaterial1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "母材材质2",
                "id" : "0d58da06-794f-47f6-a201-cb4659be455e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "BaseMaterial2",
                "label" : "baseMaterial2",
                "originalId" : "0d58da06-794f-47f6-a201-cb4659be455e",
                "code" : "BaseMaterial2",
                "bindingField" : "baseMaterial2",
                "bindingPath" : "baseMaterial2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "焊接方法",
                "id" : "8fb9bc5e-2581-4f2d-b9e9-8dcbee4b52cb",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WeldingMethod",
                "label" : "weldingMethod",
                "originalId" : "8fb9bc5e-2581-4f2d-b9e9-8dcbee4b52cb",
                "code" : "WeldingMethod",
                "bindingField" : "weldingMethod",
                "bindingPath" : "weldingMethod"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "焊材牌号",
                "id" : "56b82126-570f-4808-9df8-03fb0703f723",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WeldingMaterialGrade",
                "label" : "weldingMaterialGrade",
                "originalId" : "56b82126-570f-4808-9df8-03fb0703f723",
                "code" : "WeldingMaterialGrade",
                "bindingField" : "weldingMaterialGrade",
                "bindingPath" : "weldingMaterialGrade"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "焊材规格",
                "id" : "6cdf59e6-ac25-47b1-8f74-f012a3e98c6b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Specifications",
                "label" : "specifications",
                "originalId" : "6cdf59e6-ac25-47b1-8f74-f012a3e98c6b",
                "code" : "Specifications",
                "bindingField" : "specifications",
                "bindingPath" : "specifications"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "焊接电流",
                "id" : "44a9ae83-dbd7-49be-804a-cd4e0abb3601",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WeldingCurrent",
                "label" : "weldingCurrent",
                "originalId" : "44a9ae83-dbd7-49be-804a-cd4e0abb3601",
                "code" : "WeldingCurrent",
                "bindingField" : "weldingCurrent",
                "bindingPath" : "weldingCurrent"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "焊接电压",
                "id" : "9c002414-705b-4113-9d2b-b3bea330a326",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WeldingVoltage",
                "label" : "weldingVoltage",
                "originalId" : "9c002414-705b-4113-9d2b-b3bea330a326",
                "code" : "WeldingVoltage",
                "bindingField" : "weldingVoltage",
                "bindingPath" : "weldingVoltage"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "焊接速度",
                "id" : "268a39bc-8621-4121-86ba-24924b0ddeca",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WeldingSpeed",
                "label" : "weldingSpeed",
                "originalId" : "268a39bc-8621-4121-86ba-24924b0ddeca",
                "code" : "WeldingSpeed",
                "bindingField" : "weldingSpeed",
                "bindingPath" : "weldingSpeed"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "预热温度",
                "id" : "bc591cc3-cfde-4677-bf9e-831e7d0904c6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PreheatingTemperature",
                "label" : "preheatingTemperature",
                "originalId" : "bc591cc3-cfde-4677-bf9e-831e7d0904c6",
                "code" : "PreheatingTemperature",
                "bindingField" : "preheatingTemperature",
                "bindingPath" : "preheatingTemperature"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "层间温度",
                "id" : "b6ea88f6-efc7-46a1-8b23-3552030876fc",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "InterpassTemperature",
                "label" : "interpassTemperature",
                "originalId" : "b6ea88f6-efc7-46a1-8b23-3552030876fc",
                "code" : "InterpassTemperature",
                "bindingField" : "interpassTemperature",
                "bindingPath" : "interpassTemperature"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备注",
                "id" : "002e3d12-0e4d-4332-8d98-81d9e1c07c81",
                "type" : {
                  "$type" : "StringType",
                  "length" : 500,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "originalId" : "002e3d12-0e4d-4332-8d98-81d9e1c07c81",
                "code" : "MomNotes",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMGLSYMHCGYB106",
              "displayName" : "焊材工艺表106"
            },
            "label" : "dgmomglsymhcgyB106s",
            "code" : "DGMOMGLSYMHCGYB106"
          } ],
          "variables" : [ {
            "$type" : "SimpleField",
            "defaultValue" : "",
            "multiLanguage" : false,
            "require" : false,
            "readonly" : false,
            "editor" : {
              "$type" : "TextBox"
            },
            "name" : "表单流程配置",
            "id" : "0f888d42-3c4b-43c6-8b7b-3336091cc546",
            "type" : {
              "$type" : "StringType",
              "length" : 36,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "bffSysFormConfigId",
            "label" : "bffSysFormConfigId",
            "originalId" : "0f888d42-3c4b-43c6-8b7b-3336091cc546",
            "code" : "bffSysFormConfigId",
            "bindingField" : "bffSysFormConfigId",
            "bindingPath" : "bffSysFormConfigId"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "HCGYBSPCK_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/HCGYBSPCK_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "HCGYBSPCK_state_machine",
          "name" : "焊材工艺表审批查看",
          "uri" : "de7a9227-d85f-43ba-ac73-cf9683cd9fff",
          "code" : "HCGYBSPCK_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊材工艺表106",
          "fields" : [ ],
          "stateMachine" : "HCGYBSPCK_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "执行加载页面后初始方法",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "{UISTATE~/#{root-component}/action}"
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "code" : "LoadAndAdd1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "LoadAndAdd",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "code" : "LoadAndView1",
            "name" : "查看一条数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "LoadAndView",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "code" : "LoadAndEdit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待编辑数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "LoadAndEdit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "Add",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "Edit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Save",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "code" : "ChangeItem1",
            "name" : "切换上一条或下一条1",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "prev"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "code" : "ChangeItem2",
            "name" : "切换上一条或下一条2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "next"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{basic-form-component}/id}"
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "b3328efb-6c94-4cd1-b11d-1a5865c31a6a"
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : ""
            } ],
            "handlerName" : "submitWithBizDefKey",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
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
              "value" : "{DATA~/#{basic-form-component}/id}"
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "b3328efb-6c94-4cd1-b11d-1a5865c31a6a"
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : ""
            } ],
            "handlerName" : "cancelSubmitWithDataId",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "0f888d42-3c4b-43c6-8b7b-3336091cc546",
            "code" : "bffSysFormConfigId",
            "name" : "表单流程配置",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableValidation" : false,
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "焊材工艺表106",
          "fields" : [ {
            "type" : "Form",
            "id" : "863fab28-a613-4be4-861d-d46844bc91bb",
            "fieldName" : "structuralComponent",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1d21320d-f4f2-49c5-a5cd-357816ed0f13",
            "fieldName" : "baseMaterial1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0d58da06-794f-47f6-a201-cb4659be455e",
            "fieldName" : "baseMaterial2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8fb9bc5e-2581-4f2d-b9e9-8dcbee4b52cb",
            "fieldName" : "weldingMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "56b82126-570f-4808-9df8-03fb0703f723",
            "fieldName" : "weldingMaterialGrade",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6cdf59e6-ac25-47b1-8f74-f012a3e98c6b",
            "fieldName" : "specifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "44a9ae83-dbd7-49be-804a-cd4e0abb3601",
            "fieldName" : "weldingCurrent",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9c002414-705b-4113-9d2b-b3bea330a326",
            "fieldName" : "weldingVoltage",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "268a39bc-8621-4121-86ba-24924b0ddeca",
            "fieldName" : "weldingSpeed",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bc591cc3-cfde-4677-bf9e-831e7d0904c6",
            "fieldName" : "preheatingTemperature",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b6ea88f6-efc7-46a1-8b23-3552030876fc",
            "fieldName" : "interpassTemperature",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "002e3d12-0e4d-4332-8d98-81d9e1c07c81",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'焊材工艺表审批查看'}}</h4><div class=\"f-title-pagination\"><span class=\"f-icon f-icon-arrow-w\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem1()\"></span><span class=\"f-icon f-icon-arrow-e\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem2()\"></span></div>"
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
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "click" : "Save1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "visibleControlledByRules" : false,
                    "disableControlledByRules" : false,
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
                  "visible" : false,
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
                "class" : "f-page-main",
                "style" : "height:100%;"
              },
              "size" : null,
              "contents" : [ {
                "id" : "like-card-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-like-card",
                  "style" : "height:100%;"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false,
                "inlineStyle" : null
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
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "basic-form-component",
          "type" : "Component",
          "viewModel" : "basic-form-viewmodel",
          "componentType" : "form-col-4",
          "appearance" : {
            "class" : "f-struct-wrapper",
            "style" : "height:100%;"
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
                "class" : "f-form-layout farris-form farris-form-controls-inline",
                "style" : "height:100%;"
              },
              "size" : null,
              "contents" : [ {
                "id" : "structuralComponent_863fab28_pqw3",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "结构件",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "structuralComponent",
                  "field" : "863fab28-a613-4be4-861d-d46844bc91bb",
                  "fullPath" : "StructuralComponent"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "structuralComponent",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
                "id" : "baseMaterial1_1d21320d_c4d1",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "母材材质1",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "baseMaterial1",
                  "field" : "1d21320d-f4f2-49c5-a5cd-357816ed0f13",
                  "fullPath" : "BaseMaterial1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "baseMaterial1",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "baseMaterial2_0d58da06_5ai1",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "母材材质2",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "baseMaterial2",
                  "field" : "0d58da06-794f-47f6-a201-cb4659be455e",
                  "fullPath" : "BaseMaterial2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "baseMaterial2",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
                "id" : "weldingMethod_8fb9bc5e_ed9a",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "焊接方法",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "weldingMethod",
                  "field" : "8fb9bc5e-2581-4f2d-b9e9-8dcbee4b52cb",
                  "fullPath" : "WeldingMethod"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "weldingMethod",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
                "id" : "weldingMaterialGrade_56b82126_u794",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "焊材牌号",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "weldingMaterialGrade",
                  "field" : "56b82126-570f-4808-9df8-03fb0703f723",
                  "fullPath" : "WeldingMaterialGrade"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "weldingMaterialGrade",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "specifications_6cdf59e6_edgu",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "焊材规格",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "specifications",
                  "field" : "6cdf59e6-ac25-47b1-8f74-f012a3e98c6b",
                  "fullPath" : "Specifications"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "specifications",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "weldingCurrent_44a9ae83_5uxo",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "焊接电流",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "weldingCurrent",
                  "field" : "44a9ae83-dbd7-49be-804a-cd4e0abb3601",
                  "fullPath" : "WeldingCurrent"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "weldingCurrent",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "weldingVoltage_9c002414_7wzf",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "焊接电压",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "weldingVoltage",
                  "field" : "9c002414-705b-4113-9d2b-b3bea330a326",
                  "fullPath" : "WeldingVoltage"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "weldingVoltage",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "weldingSpeed_268a39bc_h1fr",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "焊接速度",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "weldingSpeed",
                  "field" : "268a39bc-8621-4121-86ba-24924b0ddeca",
                  "fullPath" : "WeldingSpeed"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "weldingSpeed",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "preheatingTemperature_bc591cc3_pu31",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "预热温度",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "preheatingTemperature",
                  "field" : "bc591cc3-cfde-4677-bf9e-831e7d0904c6",
                  "fullPath" : "PreheatingTemperature"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "preheatingTemperature",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
                "id" : "interpassTemperature_b6ea88f6_12o2",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "层间温度",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "interpassTemperature",
                  "field" : "b6ea88f6-efc7-46a1-8b23-3552030876fc",
                  "fullPath" : "InterpassTemperature"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "interpassTemperature",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              }, {
                "id" : "momNotes_002e3d12_5zh6",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "002e3d12-0e4d-4332-8d98-81d9e1c07c81",
                  "fullPath" : "MomNotes"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 500,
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
                "path" : "momNotes",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true,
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
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false,
              "inlineStyle" : null,
              "unifiedLayout" : {
                "uniqueColClassInSM" : 12,
                "uniqueColClassInMD" : 12,
                "uniqueColClassInLG" : 12,
                "uniqueColClassInEL" : 12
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
          "afterViewInit" : null,
          "inlineStyle" : null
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
        "metadataId" : "dba5d988-716b-41f1-a123-561618c21090",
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
                  "value" : "Create"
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
                  "value" : "Edit"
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
                "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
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
                  "value" : "{DATA~/#{basic-form-component}/id}"
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "b3328efb-6c94-4cd1-b11d-1a5865c31a6a"
                }, {
                  "name" : "action",
                  "shownName" : "迁移动作（可选）",
                  "value" : ""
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
                  "value" : "{DATA~/#{basic-form-component}/id}"
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "b3328efb-6c94-4cd1-b11d-1a5865c31a6a"
                }, {
                  "name" : "action",
                  "shownName" : "迁移动作（可选）",
                  "value" : ""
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
                "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
                "label" : "Load1",
                "name" : "执行加载页面后初始方法",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "action",
                  "shownName" : "初始方法",
                  "value" : "{UISTATE~/#{root-component}/action}"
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
        "formRulePushMode" : "pushToVO",
        "combineFormMode" : "strict",
        "enableServerSideChangeDetection" : true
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