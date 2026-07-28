{
  "Header" : {
    "Code" : "DGMOMGLHQySBCN",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
    "CertId" : null,
    "Name" : "设备产能表",
    "FileName" : "DGMOMGLHQySBCN.frm",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "173007e3-f426-4be7-a975-402fecbce267",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "5a404fef-5c3a-4914-ba2b-661a027b3a1b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
      "Code" : "DGMOMGLHQySBCN.frm",
      "Name" : "DGMOMGLHQySBCN.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "173007e3-f426-4be7-a975-402fecbce267",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQySBCN",
        "code" : "DGMOMGLHQySBCN",
        "name" : "设备产能表",
        "caption" : "设备产能表",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-15T07:02:04.945Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "name" : "设备产能表_frm",
          "id" : "fcc06634-7d5e-4827-b815-23f16c05c959",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "entities" : [ {
            "name" : "设备台账",
            "id" : "0b20b682-1b74-4605-a9bc-35611a8a5cf1",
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
                "name" : "主键",
                "id" : "1d978826-2e2d-4f69-bb38-c30d6f874c60",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "label" : "id",
                "originalId" : "1d978826-2e2d-4f69-bb38-c30d6f874c60"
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
                "name" : "版本",
                "id" : "eae2039d-f3fe-4446-a4e8-f134c751c2c3",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "eae2039d-f3fe-4446-a4e8-f134c751c2c3"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "f5756e7b-6d80-4736-814d-f3735b5b68c5",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateF575",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "name" : "状态",
                    "id" : "f5756e7b-0101-468f-ae3f-40c76c0f06b0",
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
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "code" : "BillState",
                    "label" : "billState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "code" : "BillStatus",
                "label" : "billStatus",
                "originalId" : "f5756e7b-6d80-4736-814d-f3735b5b68c5"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "fe4cc1a5-8194-4891-a6ea-27bba5eefff8",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceFe4c",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "流程实例",
                    "id" : "fe4cc1a5-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "code" : "ProcessInstance",
                    "label" : "processInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "originalId" : "fe4cc1a5-8194-4891-a6ea-27bba5eefff8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "设备编号",
                "id" : "3c151454-8f36-4d58-8975-672ff0b3bee6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentNumber",
                "bindingField" : "momEquipmentNumber",
                "bindingPath" : "momEquipmentNumber",
                "code" : "MomEquipmentNumber",
                "label" : "momEquipmentNumber",
                "originalId" : "3c151454-8f36-4d58-8975-672ff0b3bee6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "设备名称",
                "id" : "4161c993-04c8-4cb3-8ffe-2df95df87b6f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentName",
                "bindingField" : "momEquipmentName",
                "bindingPath" : "momEquipmentName",
                "code" : "MomEquipmentName",
                "label" : "momEquipmentName",
                "originalId" : "4161c993-04c8-4cb3-8ffe-2df95df87b6f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "规格型号",
                "id" : "58357a19-1eba-41c9-acbc-467ad293171d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSpecificationModel",
                "bindingField" : "momSpecificationModel",
                "bindingPath" : "momSpecificationModel",
                "code" : "MomSpecificationModel",
                "label" : "momSpecificationModel",
                "originalId" : "58357a19-1eba-41c9-acbc-467ad293171d"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "类型编号",
                "id" : "0611786e-bc24-4715-bde2-000064960f36",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTypeNumber",
                "bindingField" : "momTypeNumber",
                "bindingPath" : "momTypeNumber",
                "code" : "MomTypeNumber",
                "label" : "momTypeNumber",
                "originalId" : "0611786e-bc24-4715-bde2-000064960f36"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "类型名称",
                "id" : "3759d9ae-2995-413c-a937-2c138abf0bcf",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTypeName",
                "bindingField" : "momTypeName",
                "bindingPath" : "momTypeName",
                "code" : "MomTypeName",
                "label" : "momTypeName",
                "originalId" : "3759d9ae-2995-413c-a937-2c138abf0bcf"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "设备主次",
                "id" : "7a9238c9-05f2-42a1-adea-99877b541534",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomEquipmentPrimarySecondary",
                "bindingField" : "momEquipmentPrimarySecondary",
                "bindingPath" : "momEquipmentPrimarySecondary",
                "code" : "MomEquipmentPrimarySecondary",
                "label" : "momEquipmentPrimarySecondary",
                "originalId" : "7a9238c9-05f2-42a1-adea-99877b541534"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "功能位置",
                "id" : "973b16de-a999-464f-9670-fbf30ec6887f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomFunctionLocation",
                "bindingField" : "momFunctionLocation",
                "bindingPath" : "momFunctionLocation",
                "code" : "MomFunctionLocation",
                "label" : "momFunctionLocation",
                "originalId" : "973b16de-a999-464f-9670-fbf30ec6887f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "安装地点",
                "id" : "cba91122-054a-4c81-9fec-a6e09b20eeb0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInstallationLocation",
                "bindingField" : "momInstallationLocation",
                "bindingPath" : "momInstallationLocation",
                "code" : "MomInstallationLocation",
                "label" : "momInstallationLocation",
                "originalId" : "cba91122-054a-4c81-9fec-a6e09b20eeb0"
              }, {
                "$type" : "ComplexField",
                "name" : "所属车间",
                "id" : "ac424cae-f503-4ede-bae7-7d5c361f00f8",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "所属车间",
                    "id" : "72788e6b-158e-4674-a388-0b1c091af8cc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop",
                    "bindingField" : "momWorkshop",
                    "bindingPath" : "momWorkshop.momWorkshop",
                    "originalId" : "72788e6b-158e-4674-a388-0b1c091af8cc",
                    "code" : "MomWorkshop",
                    "label" : "momWorkshop"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "421b12b1-15d2-452a-b51e-b9f8efb43326",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_ID",
                    "bindingField" : "momWorkshop_MomWorkshop_ID",
                    "bindingPath" : "momWorkshop.momWorkshop_ID",
                    "originalId" : "421b12b1-15d2-452a-b51e-b9f8efb43326",
                    "code" : "ID",
                    "label" : "momWorkshop_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工厂名称",
                    "id" : "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkshop.MomWorkshop_MomFactoryName",
                    "bindingField" : "momWorkshop_MomWorkshop_MomFactoryName",
                    "bindingPath" : "momWorkshop.momWorkshop_MomFactoryName",
                    "originalId" : "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
                    "code" : "MomFactoryName",
                    "label" : "momWorkshop_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWorkshop",
                  "name" : "GCJMSYMGCGL7278",
                  "displayName" : "工厂管理"
                },
                "path" : "MomWorkshop",
                "bindingField" : "momWorkshop",
                "bindingPath" : "momWorkshop",
                "code" : "MomWorkshop",
                "label" : "momWorkshop",
                "originalId" : "ac424cae-f503-4ede-bae7-7d5c361f00f8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "分管部门",
                "id" : "65fb3671-64b8-442a-ba52-597a3f9b6fc3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDepartmentCharge",
                "bindingField" : "momDepartmentCharge",
                "bindingPath" : "momDepartmentCharge",
                "code" : "MomDepartmentCharge",
                "label" : "momDepartmentCharge",
                "originalId" : "65fb3671-64b8-442a-ba52-597a3f9b6fc3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "供货商",
                "id" : "e6725ebf-c80b-498b-be83-e54d4941906a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSupplier",
                "bindingField" : "momSupplier",
                "bindingPath" : "momSupplier",
                "code" : "MomSupplier",
                "label" : "momSupplier",
                "originalId" : "e6725ebf-c80b-498b-be83-e54d4941906a"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "生产日期",
                "id" : "c02b06d4-036a-4804-a1b1-8f23dc02c225",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDateManufacture",
                "bindingField" : "momDateManufacture",
                "bindingPath" : "momDateManufacture",
                "code" : "MomDateManufacture",
                "label" : "momDateManufacture",
                "originalId" : "c02b06d4-036a-4804-a1b1-8f23dc02c225"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "设备状态",
                "id" : "fe28255a-fe9a-4efe-a4b8-ae129cfebfca",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDeviceStatus",
                "bindingField" : "momDeviceStatus",
                "bindingPath" : "momDeviceStatus",
                "code" : "MomDeviceStatus",
                "label" : "momDeviceStatus",
                "originalId" : "fe28255a-fe9a-4efe-a4b8-ae129cfebfca"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段1",
                "id" : "35b8f7bd-87a6-4b08-8273-2f8b06d674c7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "code" : "MomBy1",
                "label" : "momBy1",
                "originalId" : "35b8f7bd-87a6-4b08-8273-2f8b06d674c7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段2",
                "id" : "4d8a1ea3-2764-454d-a454-1cf5e9c46bf3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "code" : "MomBy2",
                "label" : "momBy2",
                "originalId" : "4d8a1ea3-2764-454d-a454-1cf5e9c46bf3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段3",
                "id" : "12c87d90-76aa-4cfe-bb73-3d90a471df87",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "code" : "MomBy3",
                "label" : "momBy3",
                "originalId" : "12c87d90-76aa-4cfe-bb73-3d90a471df87"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段4",
                "id" : "ebe54388-2920-46d2-aaca-18e4431c2d59",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "code" : "MomBy4",
                "label" : "momBy4",
                "originalId" : "ebe54388-2920-46d2-aaca-18e4431c2d59"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段5",
                "id" : "d822cb38-858f-4a6a-a403-0c692365ebe0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "code" : "MomBy5",
                "label" : "momBy5",
                "originalId" : "d822cb38-858f-4a6a-a403-0c692365ebe0"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段6",
                "id" : "73c957c8-cc5c-44ff-bb3e-326b907a50b9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "code" : "MomBy6",
                "label" : "momBy6",
                "originalId" : "73c957c8-cc5c-44ff-bb3e-326b907a50b9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段7",
                "id" : "879e00c8-786d-4fc3-9e9f-267e6746729f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "code" : "MomBy7",
                "label" : "momBy7",
                "originalId" : "879e00c8-786d-4fc3-9e9f-267e6746729f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段8",
                "id" : "e6aee38e-a787-4db5-bbe1-71d0ac6a0c18",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "code" : "MomBy8",
                "label" : "momBy8",
                "originalId" : "e6aee38e-a787-4db5-bbe1-71d0ac6a0c18"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段9",
                "id" : "f33f94ea-d34a-4676-9d53-96de3219a2b2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "code" : "MomBy9",
                "label" : "momBy9",
                "originalId" : "f33f94ea-d34a-4676-9d53-96de3219a2b2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "备用字段10",
                "id" : "62da9094-230d-4cb3-b2fd-cda2a3a71e17",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "code" : "MomBy10",
                "label" : "momBy10",
                "originalId" : "62da9094-230d-4cb3-b2fd-cda2a3a71e17"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "892b6c09-4ae0-40d6-bff2-3885fe52740c",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo892b",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "创建人",
                    "id" : "892b6c09-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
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
                    "name" : "创建时间",
                    "id" : "892b6c09-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "最后修改人",
                    "id" : "892b6c09-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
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
                    "name" : "最后修改时间",
                    "id" : "892b6c09-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "892b6c09-4ae0-40d6-bff2-3885fe52740c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "dcf7c4be-f274-48f5-8bd8-cd91c796baa9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "code" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "originalId" : "dcf7c4be-f274-48f5-8bd8-cd91c796baa9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "6aed87f6-637e-410a-845f-09aedf708744",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "6aed87f6-637e-410a-845f-09aedf708744"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "readonly" : false,
                "name" : "备注",
                "id" : "10ebe92d-74b0-4555-8208-96ae14f45ba4",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomRemarks",
                "bindingField" : "momRemarks",
                "bindingPath" : "momRemarks",
                "code" : "MomRemarks",
                "label" : "momRemarks",
                "originalId" : "10ebe92d-74b0-4555-8208-96ae14f45ba4"
              }, {
                "$type" : "ComplexField",
                "name" : "所属车间组织",
                "id" : "1428f167-2035-4d67-93dd-7f1648bf4041",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "所属车间组织",
                    "id" : "3041b0d6-c4c4-41c6-b6cb-292c9f31177c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy",
                    "bindingField" : "momOrgMy",
                    "bindingPath" : "momOrgMy.momOrgMy",
                    "code" : "MomOrgMy",
                    "label" : "momOrgMy",
                    "originalId" : "3041b0d6-c4c4-41c6-b6cb-292c9f31177c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "ID",
                    "id" : "a332b11a-ff7b-4246-9e80-e09177263d72",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy_ID",
                    "bindingField" : "momOrgMy_MomOrgMy_ID",
                    "bindingPath" : "momOrgMy.momOrgMy_ID",
                    "code" : "ID",
                    "label" : "momOrgMy_ID",
                    "originalId" : "a332b11a-ff7b-4246-9e80-e09177263d72"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "编号",
                    "id" : "b2c003d1-68df-4bac-baa3-cc4dec36ef4c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy_code",
                    "bindingField" : "momOrgMy_MomOrgMy_code",
                    "bindingPath" : "momOrgMy.momOrgMy_code",
                    "code" : "code",
                    "label" : "momOrgMy_code",
                    "originalId" : "b2c003d1-68df-4bac-baa3-cc4dec36ef4c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "名称",
                    "id" : "25900e21-e726-4f00-a19a-00e65eb41c82",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOrgMy.MomOrgMy_name",
                    "bindingField" : "momOrgMy_MomOrgMy_name",
                    "bindingPath" : "momOrgMy.momOrgMy_name",
                    "code" : "name",
                    "label" : "momOrgMy_name",
                    "originalId" : "25900e21-e726-4f00-a19a-00e65eb41c82"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "父节点树信息",
                    "id" : "010b3b47-c169-4553-9142-a0ede9c95ea2",
                    "type" : {
                      "$type" : "HierarchyType",
                      "name" : "ParentHierarchyInfo010b",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "父节点字段",
                        "id" : "010b3b47-b2b6-4ff2-bcc4-5c4d5534d02c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.ParentElement",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_ParentElement",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.parentElement",
                        "code" : "ParentElement",
                        "label" : "parentElement",
                        "originalId" : "37a3529a-b2b6-4ff2-bcc4-5c4d5534d02c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "顺序号",
                        "id" : "010b3b47-f606-4999-ae4a-1357b2970daa",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.Sequence",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_Sequence",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.sequence",
                        "code" : "Sequence",
                        "label" : "sequence",
                        "originalId" : "b5a7caf0-f606-4999-ae4a-1357b2970daa"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "级数",
                        "id" : "010b3b47-09d1-42ed-9cd0-b823d9098a5d",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.Layer",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_Layer",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.layer",
                        "code" : "Layer",
                        "label" : "layer",
                        "originalId" : "592e17a0-09d1-42ed-9cd0-b823d9098a5d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "CheckBox"
                        },
                        "readonly" : false,
                        "name" : "是否明细",
                        "id" : "010b3b47-c6cd-46a5-b05f-9f25f02edf7f",
                        "type" : {
                          "$type" : "BooleanType",
                          "name" : "Boolean",
                          "displayName" : "布尔"
                        },
                        "path" : "MomOrgMy.MomOrgMy_treeinfo.IsDetail",
                        "bindingField" : "momOrgMy_MomOrgMy_treeinfo_IsDetail",
                        "bindingPath" : "momOrgMy.momOrgMy_treeinfo.isDetail",
                        "code" : "IsDetail",
                        "label" : "isDetail",
                        "originalId" : "79aff7ce-c6cd-46a5-b05f-9f25f02edf7f"
                      } ],
                      "displayName" : "父节点分级信息"
                    },
                    "path" : "MomOrgMy.MomOrgMy_treeinfo",
                    "bindingField" : "momOrgMy_MomOrgMy_treeinfo",
                    "bindingPath" : "momOrgMy.momOrgMy_treeinfo",
                    "code" : "treeinfo",
                    "label" : "momOrgMy_treeinfo",
                    "originalId" : "010b3b47-c169-4553-9142-a0ede9c95ea2"
                  } ],
                  "entities" : [ ],
                  "primary" : "momOrgMy",
                  "name" : "SysOrg3041",
                  "displayName" : "系统组织"
                },
                "path" : "MomOrgMy",
                "bindingField" : "momOrgMy",
                "bindingPath" : "momOrgMy",
                "code" : "MomOrgMy",
                "label" : "momOrgMy",
                "originalId" : "1428f167-2035-4d67-93dd-7f1648bf4041"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "逻辑删除",
                "id" : "1dbf7b15-45c1-4261-9b91-4bc3881885dc",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomBy11",
                "label" : "momBy11",
                "originalId" : "1dbf7b15-45c1-4261-9b91-4bc3881885dc",
                "code" : "MomBy11",
                "bindingField" : "momBy11",
                "bindingPath" : "momBy11"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "readonly" : false,
                "id" : "0d8223a4-7b40-4457-961f-3e8f9a0ac03e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomUpdateUser",
                "label" : "momUpdateUser",
                "originalId" : "0d8223a4-7b40-4457-961f-3e8f9a0ac03e",
                "bindingField" : "momUpdateUser",
                "bindingPath" : "momUpdateUser",
                "name" : "设备更新人",
                "path" : "MomUpdateUser"
              }, {
                "$type" : "ComplexField",
                "id" : "50f32396-8e4d-49a4-8c82-7265c99b5303",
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
                    "id" : "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "Momproductionine",
                    "label" : "momproductionine",
                    "originalId" : "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5",
                    "bindingField" : "momproductionine",
                    "bindingPath" : "momproductionine.momproductionine",
                    "name" : "关联产线管理",
                    "path" : "Momproductionine.Momproductionine"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "03c278e5-3453-4d7e-b099-787a95f174aa",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momproductionine_ID",
                    "originalId" : "03c278e5-3453-4d7e-b099-787a95f174aa",
                    "bindingField" : "momproductionine_Momproductionine_ID",
                    "bindingPath" : "momproductionine.momproductionine_ID",
                    "name" : "主键",
                    "path" : "Momproductionine.Momproductionine_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "dc80140e-b7ac-4fe2-87f8-9a3917acbcd3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomLineName",
                    "label" : "momproductionine_MomLineName",
                    "originalId" : "dc80140e-b7ac-4fe2-87f8-9a3917acbcd3",
                    "bindingField" : "momproductionine_Momproductionine_MomLineName",
                    "bindingPath" : "momproductionine.momproductionine_MomLineName",
                    "name" : "产线名称",
                    "path" : "Momproductionine.Momproductionine_MomLineName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momproductionine",
                  "displayName" : "产线管理",
                  "name" : "DgYjylineManagement8a4a"
                },
                "code" : "Momproductionine",
                "label" : "momproductionine",
                "originalId" : "50f32396-8e4d-49a4-8c82-7265c99b5303",
                "bindingField" : "momproductionine",
                "bindingPath" : "momproductionine",
                "name" : "关联产线管理",
                "path" : "Momproductionine"
              } ],
              "entities" : [ {
                "name" : "设备产能详情",
                "id" : "be7a60b4-4dc8-4af9-b246-c28b8228f261",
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
                    "name" : "主键",
                    "id" : "45562d2f-82e6-4162-a2e8-5b12c1656453",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "code" : "ID",
                    "label" : "id",
                    "originalId" : "45562d2f-82e6-4162-a2e8-5b12c1656453"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "上级对象主键",
                    "id" : "2bdf7481-d3ff-41c8-9400-ecdab2daa4fe",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "2bdf7481-d3ff-41c8-9400-ecdab2daa4fe"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "设备编号",
                    "id" : "bec39d23-994f-4d07-af4c-ae4a4fe7a905",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MominfoCode",
                    "bindingField" : "mominfoCode",
                    "bindingPath" : "mominfoCode",
                    "code" : "MominfoCode",
                    "label" : "mominfoCode",
                    "originalId" : "bec39d23-994f-4d07-af4c-ae4a4fe7a905"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "设备名字",
                    "id" : "90af0628-a6bc-411b-99a6-f913523549d1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInfoName",
                    "bindingField" : "momInfoName",
                    "bindingPath" : "momInfoName",
                    "code" : "MomInfoName",
                    "label" : "momInfoName",
                    "originalId" : "90af0628-a6bc-411b-99a6-f913523549d1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "材质1",
                    "id" : "bc254657-cdf8-4595-a4b1-dc7a93b5b750",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInfoMaterial1",
                    "bindingField" : "momInfoMaterial1",
                    "bindingPath" : "momInfoMaterial1",
                    "code" : "MomInfoMaterial1",
                    "label" : "momInfoMaterial1",
                    "originalId" : "bc254657-cdf8-4595-a4b1-dc7a93b5b750"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "材质2",
                    "id" : "2597057e-fa31-41ca-b4c1-ce752e69c7a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInfoMaterial12",
                    "bindingField" : "momInfoMaterial12",
                    "bindingPath" : "momInfoMaterial12",
                    "code" : "MomInfoMaterial12",
                    "label" : "momInfoMaterial12",
                    "originalId" : "2597057e-fa31-41ca-b4c1-ce752e69c7a9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "壁厚1",
                    "id" : "e2a59e12-d58d-4f0a-861c-04cfe758be92",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness1",
                    "bindingField" : "momWalkThickness1",
                    "bindingPath" : "momWalkThickness1",
                    "code" : "MomWalkThickness1",
                    "label" : "momWalkThickness1",
                    "originalId" : "e2a59e12-d58d-4f0a-861c-04cfe758be92"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "壁厚2",
                    "id" : "b9208aba-5471-447b-b2ef-e113bf5919f8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness2",
                    "bindingField" : "momWalkThickness2",
                    "bindingPath" : "momWalkThickness2",
                    "code" : "MomWalkThickness2",
                    "label" : "momWalkThickness2",
                    "originalId" : "b9208aba-5471-447b-b2ef-e113bf5919f8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "直径1",
                    "id" : "5243bc53-798b-410b-ad64-ad93dcac0d9b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter1",
                    "bindingField" : "momDiameter1",
                    "bindingPath" : "momDiameter1",
                    "code" : "MomDiameter1",
                    "label" : "momDiameter1",
                    "originalId" : "5243bc53-798b-410b-ad64-ad93dcac0d9b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "直径2",
                    "id" : "99dc93f9-8f90-44b8-b490-b60744e85111",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter2",
                    "bindingField" : "momDiameter2",
                    "bindingPath" : "momDiameter2",
                    "code" : "MomDiameter2",
                    "label" : "momDiameter2",
                    "originalId" : "99dc93f9-8f90-44b8-b490-b60744e85111"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "弯曲半径",
                    "id" : "cf3d7dbb-6262-4438-9b90-886d052ec5b6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBendingRa",
                    "bindingField" : "momBendingRa",
                    "bindingPath" : "momBendingRa",
                    "code" : "MomBendingRa",
                    "label" : "momBendingRa",
                    "originalId" : "cf3d7dbb-6262-4438-9b90-886d052ec5b6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "弯曲角度",
                    "id" : "9511c290-a806-4292-894a-279a8a013726",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBendingAn",
                    "bindingField" : "momBendingAn",
                    "bindingPath" : "momBendingAn",
                    "code" : "MomBendingAn",
                    "label" : "momBendingAn",
                    "originalId" : "9511c290-a806-4292-894a-279a8a013726"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "统计维度",
                    "id" : "a18a1c66-205d-4212-adc5-7bcdcf0e8a45",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomStatisticalDi",
                    "bindingField" : "momStatisticalDi",
                    "bindingPath" : "momStatisticalDi",
                    "code" : "MomStatisticalDi",
                    "label" : "momStatisticalDi",
                    "originalId" : "a18a1c66-205d-4212-adc5-7bcdcf0e8a45"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "生产节拍",
                    "id" : "63e8f9b8-2b60-4ce1-a3d1-1643970bc324",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTactTime",
                    "bindingField" : "momTactTime",
                    "bindingPath" : "momTactTime",
                    "code" : "MomTactTime",
                    "label" : "momTactTime",
                    "originalId" : "63e8f9b8-2b60-4ce1-a3d1-1643970bc324"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备注",
                    "id" : "a265d871-3ddc-47da-8a14-257de14b3211",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomRemarks",
                    "bindingField" : "momRemarks",
                    "bindingPath" : "momRemarks",
                    "code" : "MomRemarks",
                    "label" : "momRemarks",
                    "originalId" : "a265d871-3ddc-47da-8a14-257de14b3211"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段1",
                    "id" : "886368a6-c605-4c45-9d6a-ceb330d8efd0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy1",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "code" : "MomBy1",
                    "label" : "momBy1",
                    "originalId" : "886368a6-c605-4c45-9d6a-ceb330d8efd0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段2",
                    "id" : "e4032b6a-267e-4faf-b052-da2c1d76fd13",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy2",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "code" : "MomBy2",
                    "label" : "momBy2",
                    "originalId" : "e4032b6a-267e-4faf-b052-da2c1d76fd13"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段3",
                    "id" : "150b6960-250e-4183-a363-4c40d2fecae9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy3",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "code" : "MomBy3",
                    "label" : "momBy3",
                    "originalId" : "150b6960-250e-4183-a363-4c40d2fecae9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段4",
                    "id" : "d8de292e-826a-46f0-8e8c-da7ae2a2def6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy4",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "code" : "MomBy4",
                    "label" : "momBy4",
                    "originalId" : "d8de292e-826a-46f0-8e8c-da7ae2a2def6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段5",
                    "id" : "1c2aa49e-cd09-4c51-8df0-b4113d17b6e6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy5",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "code" : "MomBy5",
                    "label" : "momBy5",
                    "originalId" : "1c2aa49e-cd09-4c51-8df0-b4113d17b6e6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段6",
                    "id" : "7070e9a9-9490-4942-b02b-1f159d4eefb2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy6",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "code" : "MomBy6",
                    "label" : "momBy6",
                    "originalId" : "7070e9a9-9490-4942-b02b-1f159d4eefb2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段7",
                    "id" : "65aeaf34-ba45-40e8-a745-67b22dc186c8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy7",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "code" : "MomBy7",
                    "label" : "momBy7",
                    "originalId" : "65aeaf34-ba45-40e8-a745-67b22dc186c8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段8",
                    "id" : "1de40392-fdf7-4cb0-96f4-26ab7e43660c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy8",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "code" : "MomBy8",
                    "label" : "momBy8",
                    "originalId" : "1de40392-fdf7-4cb0-96f4-26ab7e43660c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段9",
                    "id" : "628304fd-d17f-4f67-b657-ea54277ba7d1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy9",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "code" : "MomBy9",
                    "label" : "momBy9",
                    "originalId" : "628304fd-d17f-4f67-b657-ea54277ba7d1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "备用字段10",
                    "id" : "f16837a8-11a2-43e7-b624-18afcf83e03d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy10",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "code" : "MomBy10",
                    "label" : "momBy10",
                    "originalId" : "f16837a8-11a2-43e7-b624-18afcf83e03d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据新增和更新的人和时间",
                    "id" : "6f574cf0-0ce4-4d15-b5b7-40493ce09b1a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "6f574cf0-0ce4-4d15-b5b7-40493ce09b1a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "是否弃用(0:否，1: 是)",
                    "id" : "89bc3220-0a34-4cc4-a3c2-a20adbe23ac7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlsAbandon",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "code" : "MomlsAbandon",
                    "label" : "momlsAbandon",
                    "originalId" : "89bc3220-0a34-4cc4-a3c2-a20adbe23ac7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "b85c01e3-b19b-45bb-bdc5-07632f2254a7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "b85c01e3-b19b-45bb-bdc5-07632f2254a7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "工序",
                    "id" : "a6d29325-26c4-4766-9811-bc110b18d919",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWorkOrder",
                    "bindingField" : "momWorkOrder",
                    "bindingPath" : "momWorkOrder",
                    "code" : "MomWorkOrder",
                    "label" : "momWorkOrder",
                    "originalId" : "a6d29325-26c4-4766-9811-bc110b18d919"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "壁厚上下限1上限",
                    "id" : "92cb0ee9-fe8a-4b34-9d33-c947fc6d4c4b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness1UP",
                    "bindingPath" : "momWalkThickness1UP",
                    "bindingField" : "momWalkThickness1UP",
                    "originalId" : "92cb0ee9-fe8a-4b34-9d33-c947fc6d4c4b",
                    "label" : "momWalkThickness1UP",
                    "code" : "MomWalkThickness1UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "壁厚上下限2上限",
                    "id" : "2091d0aa-d478-4382-9563-bd1b372b7020",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWalkThickness2UP",
                    "bindingPath" : "momWalkThickness2UP",
                    "bindingField" : "momWalkThickness2UP",
                    "originalId" : "2091d0aa-d478-4382-9563-bd1b372b7020",
                    "label" : "momWalkThickness2UP",
                    "code" : "MomWalkThickness2UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "直径上下限1上限",
                    "id" : "206642fc-d720-4ac9-a635-715661acd9e4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter1UP",
                    "bindingPath" : "momDiameter1UP",
                    "bindingField" : "momDiameter1UP",
                    "originalId" : "206642fc-d720-4ac9-a635-715661acd9e4",
                    "label" : "momDiameter1UP",
                    "code" : "MomDiameter1UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "直径上下限2上限",
                    "id" : "9e037ad6-0bd9-4c26-96db-8d95818b3839",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomDiameter2UP",
                    "bindingPath" : "momDiameter2UP",
                    "bindingField" : "momDiameter2UP",
                    "originalId" : "9e037ad6-0bd9-4c26-96db-8d95818b3839",
                    "label" : "momDiameter2UP",
                    "code" : "MomDiameter2UP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "节拍上下限上限",
                    "id" : "ff8c60b2-fcb9-44a7-ba99-62659ac14dda",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTactTimeUP",
                    "bindingPath" : "momTactTimeUP",
                    "bindingField" : "momTactTimeUP",
                    "originalId" : "ff8c60b2-fcb9-44a7-ba99-62659ac14dda",
                    "label" : "momTactTimeUP",
                    "code" : "MomTactTimeUP"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "长度上限1",
                    "id" : "fa1eab8b-14c9-4389-aa1a-74314ae850d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaximumlen1",
                    "label" : "momMaximumlen1",
                    "originalId" : "fa1eab8b-14c9-4389-aa1a-74314ae850d8",
                    "code" : "MomMaximumlen1",
                    "bindingPath" : "momMaximumlen1",
                    "bindingField" : "momMaximumlen1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "长度上限2",
                    "id" : "2ff00b13-c2cd-46fb-84ee-6c81c56cbff3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaximumlen2",
                    "label" : "momMaximumlen2",
                    "originalId" : "2ff00b13-c2cd-46fb-84ee-6c81c56cbff3",
                    "code" : "MomMaximumlen2",
                    "bindingPath" : "momMaximumlen2",
                    "bindingField" : "momMaximumlen2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "长度下限1",
                    "id" : "313f1f52-608e-4a4a-b87f-36c2f27038de",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMinimumlen1",
                    "label" : "momMinimumlen1",
                    "originalId" : "313f1f52-608e-4a4a-b87f-36c2f27038de",
                    "code" : "MomMinimumlen1",
                    "bindingPath" : "momMinimumlen1",
                    "bindingField" : "momMinimumlen1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "长度下限2",
                    "id" : "19b3f25c-9d03-4530-9d2e-efd89e77abb3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMinimumlen2",
                    "label" : "momMinimumlen2",
                    "originalId" : "19b3f25c-9d03-4530-9d2e-efd89e77abb3",
                    "code" : "MomMinimumlen2",
                    "bindingPath" : "momMinimumlen2",
                    "bindingField" : "momMinimumlen2"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "sbcnxq",
                  "displayName" : "设备产能详情"
                },
                "code" : "sbcnxq",
                "label" : "sbcnxqs"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLSYMXTSJSBTZ",
              "displayName" : "设备台账"
            },
            "code" : "DGMOMGLSYMXTSJSBTZ",
            "label" : "dgmomglsymxtsjsbtzs"
          } ],
          "code" : "DGMOMGLHQySBCN_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQySBCN_frm",
          "eapiId" : "49366a71-f997-421b-8e98-7c0555b13d0b",
          "eapiCode" : "DGMOMGLHQySBCN_frm",
          "eapiName" : "设备产能表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "设备台账",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ec179e-7905-4a6d-97c0-ba50daa006e4",
            "code" : "rootviewmodelLoad1",
            "name" : "加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : null,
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d0f1e619-37d9-47f0-8659-98965bda5365",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备产能表\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8029"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"sysOrgID\":\"{UISTATE~/root-component/tarSysOrgID}\",\"sysOrgName\":\"{UISTATE~/root-component/tarSysOrgName}\",\"action\":\"rootviewmodelinitData2\",\"ParentIDMy\":\"{DATA~/#{left-data-grid-component}/id}\",\"mainTableCode\":\"{DATA~/#{left-data-grid-component}/momEquipmentNumber}\",\"mainTableName\":\"{DATA~/#{left-data-grid-component}/momEquipmentName}\",\"momBy1\":\"1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "11b7f68e-3bde-4b81-a1a9-1e94d9dde9d2",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "rootviewmodelrefresh1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "706c3150-52c3-4997-9bff-cd43d8da271a",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备维护\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8029",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/right-data-grid-component/sbcnxqs/id}\",\"action\":\"LoadAndEdit1\",\"momBy1\":\"2\"}",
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
            "id" : "2f6d802b-c978-4322-956e-8450e00592b3",
            "code" : "rootviewmodelmethod11",
            "name" : "验证是否多选1",
            "params" : [ {
              "name" : "methods",
              "shownName" : "methods",
              "value" : "rootviewmodelopenDialog1",
              "defaultValue" : null
            } ],
            "handlerName" : "method1",
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "693049e4-3a9d-4f72-8a7b-419d59abda0a",
            "code" : "rightdatagridcomponentviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{right-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{right-data-grid-component}",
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
            "id" : "0f9133ef-f3ef-48b6-88c5-67e7bf57ff5c",
            "code" : "rightdatagridcomponentviewmodelRemove1",
            "name" : "删除子表数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/sbcnxqs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/sbcnxqs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4a689b7e-7c10-48f5-8805-a4474cc36faf",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备产能表\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8029",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootviewmodelinitData2\",\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"ParentIDMy\":\"{DATA~/#{left-data-grid-component}/id}\",\"mainTableCode\":\"{DATA~/#{left-data-grid-component}/momEquipmentNumber}\",\"mainTableName\":\"{DATA~/#{left-data-grid-component}/momEquipmentName}\"}",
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
            "id" : "4a36eca0-a81f-4bdd-85a2-da5105aa11cc",
            "code" : "rootviewmodeldelete1",
            "name" : "逻辑删除1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{left-data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "sonid",
              "shownName" : "sonid",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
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
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "174ae366-71c4-458b-89a5-645b23b16bc2",
            "code" : "rootviewmodelmethod12",
            "name" : "验证是否多选2",
            "params" : [ {
              "name" : "methods",
              "shownName" : "methods",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "method1",
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "92e5566c-08d1-43b5-9444-53882a0a76bf",
            "code" : "rootviewmodelmethod13",
            "name" : "验证是否多选3",
            "params" : [ {
              "name" : "methods",
              "shownName" : "methods",
              "value" : "rootviewmodeldelete1",
              "defaultValue" : null
            } ],
            "handlerName" : "method1",
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "214cd983-67e7-4ec4-9d1e-aef1af98230a",
            "code" : "rootviewmodelopenDialog4",
            "name" : "弹出窗口4",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备产能表\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8029",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"sysOrgID\":\"{UISTATE~/root-component/tarSysOrgID}\",\"sysOrgName\":\"{UISTATE~/root-component/tarSysOrgName}\",\"action\":\"rootviewmodelinitData2\",\"ParentIDMy\":\"{DATA~/#{left-data-grid-component}/id}\",\"mainTableCode\":\"{DATA~/#{left-data-grid-component}/momEquipmentNumber}\",\"mainTableName\":\"{DATA~/#{left-data-grid-component}/momEquipmentName}\",\"momBy1\":\"1\"}",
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
            "id" : "4b8a0c0d-5c82-4c30-b4e3-677335501ee7",
            "code" : "rootviewmodelmethod14",
            "name" : "验证是否多选4",
            "params" : [ {
              "name" : "methods",
              "shownName" : "methods",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "method1",
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "238a0fbd-a615-481a-9d7c-5cdaa6a4d561",
            "code" : "tarSysOrgID",
            "name" : "tarSysOrgID",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "50d471d7-a5a3-44d7-b1aa-7c07cdf0d051",
            "code" : "tarSysOrgName",
            "name" : "tarSysOrgName",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : true
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "设备台账",
          "fields" : [ {
            "type" : "Form",
            "id" : "3c151454-8f36-4d58-8975-672ff0b3bee6",
            "fieldName" : "momEquipmentNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4161c993-04c8-4cb3-8ffe-2df95df87b6f",
            "fieldName" : "momEquipmentName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "58357a19-1eba-41c9-acbc-467ad293171d",
            "fieldName" : "momSpecificationModel",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0611786e-bc24-4715-bde2-000064960f36",
            "fieldName" : "momTypeNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3759d9ae-2995-413c-a937-2c138abf0bcf",
            "fieldName" : "momTypeName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7a9238c9-05f2-42a1-adea-99877b541534",
            "fieldName" : "momEquipmentPrimarySecondary",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "973b16de-a999-464f-9670-fbf30ec6887f",
            "fieldName" : "momFunctionLocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cba91122-054a-4c81-9fec-a6e09b20eeb0",
            "fieldName" : "momInstallationLocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "65fb3671-64b8-442a-ba52-597a3f9b6fc3",
            "fieldName" : "momDepartmentCharge",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e6725ebf-c80b-498b-be83-e54d4941906a",
            "fieldName" : "momSupplier",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
            "fieldName" : "momWorkshop_MomWorkshop_MomFactoryName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属车间"
            }
          }, {
            "type" : "Form",
            "id" : "dc80140e-b7ac-4fe2-87f8-9a3917acbcd3",
            "fieldName" : "momproductionine_Momproductionine_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属产线"
            }
          } ],
          "commands" : [ {
            "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "code" : "LoadNavList1",
            "name" : "加载导航列表数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : null,
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadNavList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "code" : "LoadSubList1",
            "name" : "加载子列表数据",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/left-data-grid-component/id}",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "72924fba-67a0-4799-9cdc-e8f2339bc85b",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a37b400-0d08-4267-bd05-ba11a7b79299",
            "code" : "leftdatagridcomponentviewmodelLoad1",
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
            "id" : "0ef49f00-93ad-4377-b25c-0e847a5371b2",
            "code" : "leftdatagridcomponentviewmodelLoad2",
            "name" : "加载数据2",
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
            "id" : "06017dd4-7c4f-4367-9bc2-15c200f80c00",
            "code" : "leftdatagridcomponentviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"设备台账\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8029"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"sysOrgID\":\"{UISTATE~/root-component/tarSysOrgID}\",\"sysOrgName\":\"{UISTATE~/root-component/tarSysOrgName}\",\"action\":\"rootviewmodelinitData2\",\"ParentIDMy\":\"{DATA~/#{left-data-grid-component}/id}\",\"mainTableCode\":\"{DATA~/#{left-data-grid-component}/momEquipmentNumber}\",\"mainTableName\":\"{DATA~/#{left-data-grid-component}/momEquipmentName}\",\"momBy1\":\"1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "3d85dd5d-60f2-4dec-8846-f0f0dd5b2f02",
            "code" : "leftdatagridcomponentviewmodelmethod11",
            "name" : "验证是否多选1",
            "params" : [ {
              "name" : "methods",
              "shownName" : "methods",
              "value" : "rootviewmodelopenDialog2"
            } ],
            "handlerName" : "method1",
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "f185126f-90dd-476d-a4e4-8e8f7e230de9",
            "code" : "leftdatagridcomponentviewmodeldelete1",
            "name" : "逻辑删除1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "sonid",
              "shownName" : "sonid",
              "value" : "",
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
            "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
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
        }, {
          "id" : "right-data-grid-component-viewmodel",
          "code" : "right-data-grid-component-viewmodel",
          "name" : "设备产能详情",
          "fields" : [ {
            "type" : "Form",
            "id" : "bec39d23-994f-4d07-af4c-ae4a4fe7a905",
            "fieldName" : "mominfoCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "90af0628-a6bc-411b-99a6-f913523549d1",
            "fieldName" : "momInfoName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bc254657-cdf8-4595-a4b1-dc7a93b5b750",
            "fieldName" : "momInfoMaterial1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2597057e-fa31-41ca-b4c1-ce752e69c7a9",
            "fieldName" : "momInfoMaterial12",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e2a59e12-d58d-4f0a-861c-04cfe758be92",
            "fieldName" : "momWalkThickness1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b9208aba-5471-447b-b2ef-e113bf5919f8",
            "fieldName" : "momWalkThickness2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5243bc53-798b-410b-ad64-ad93dcac0d9b",
            "fieldName" : "momDiameter1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "99dc93f9-8f90-44b8-b490-b60744e85111",
            "fieldName" : "momDiameter2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cf3d7dbb-6262-4438-9b90-886d052ec5b6",
            "fieldName" : "momBendingRa",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9511c290-a806-4292-894a-279a8a013726",
            "fieldName" : "momBendingAn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a18a1c66-205d-4212-adc5-7bcdcf0e8a45",
            "fieldName" : "momStatisticalDi",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "63e8f9b8-2b60-4ce1-a3d1-1643970bc324",
            "fieldName" : "momTactTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a6d29325-26c4-4766-9811-bc110b18d919",
            "fieldName" : "momWorkOrder",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "92cb0ee9-fe8a-4b34-9d33-c947fc6d4c4b",
            "fieldName" : "momWalkThickness1UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2091d0aa-d478-4382-9563-bd1b372b7020",
            "fieldName" : "momWalkThickness2UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "206642fc-d720-4ac9-a635-715661acd9e4",
            "fieldName" : "momDiameter1UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9e037ad6-0bd9-4c26-96db-8d95818b3839",
            "fieldName" : "momDiameter2UP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ff8c60b2-fcb9-44a7-ba99-62659ac14dda",
            "fieldName" : "momTactTimeUP",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "fa1eab8b-14c9-4389-aa1a-74314ae850d8",
            "fieldName" : "momMaximumlen1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2ff00b13-c2cd-46fb-84ee-6c81c56cbff3",
            "fieldName" : "momMaximumlen2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "313f1f52-608e-4a4a-b87f-36c2f27038de",
            "fieldName" : "momMinimumlen1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "19b3f25c-9d03-4530-9d2e-efd89e77abb3",
            "fieldName" : "momMinimumlen2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "code" : "RouteToAdd1",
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
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "code" : "RouteToEdit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/left-data-grid-component/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c383dcc6-1270-473a-9b71-78d695788231",
            "code" : "RouteToView1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/left-data-grid-component/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2567531e-2473-42ac-bf60-3cf146239276",
            "code" : "rightdatagridcomponentviewmodelLoad1",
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
            "id" : "e1efba19-fdc3-4366-ab09-be3135e171b4",
            "code" : "rightdatagridcomponentviewmodelRouteToEdit1",
            "name" : "在新页签中编辑数据1",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "7a4ed740-bbe0-4993-8a96-2018d38c6c94",
            "code" : "rightdatagridcomponentviewmodelChangePage1",
            "name" : "切换页码1",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadSubList1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "22bdd825-608d-4e3f-9b3a-35219a099e75",
            "code" : "rightdatagridcomponentviewmodelChangePage2",
            "name" : "切换页码2",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadSubList1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "d13cbb6a-e6b9-4804-9a45-277bc91a2cb5",
            "code" : "rightdatagridcomponentviewmodelLoad2",
            "name" : "加载数据2",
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
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "9e93ba7f-5fc5-4036-b761-b1ea70b6e77b",
            "code" : "rightdatagridcomponentviewmodelRemove2",
            "name" : "删除子表数据2",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/sbcnxqs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "7e0755a5-7d80-4fb1-b9de-3cdbb9465403",
            "code" : "rightdatagridcomponentviewmodelRemoveRows2",
            "name" : "删除多行数据2",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{right-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{right-data-grid-component}",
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
            "targetComponent" : "right-data-grid-component"
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/sbcnxqs",
          "parent" : "root-viewmodel",
          "enableValidation" : false,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "rootviewmodelLoad1",
          "contents" : [ {
            "id" : "root-layout-wrapper",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-navigate f-page-is-listnav"
            },
            "size" : null,
            "contents" : [ {
              "id" : "root-layout-content-wrapper",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-content-wrapper",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-content"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "page-content-main-wrapper",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-page-content-main"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "root-layout",
                    "type" : "ContentContainer",
                    "appearance" : {
                      "class" : "f-page f-page-navigate f-page-is-grid-grid"
                    },
                    "size" : null,
                    "contents" : [ {
                      "id" : "main-container",
                      "type" : "ContentContainer",
                      "appearance" : {
                        "class" : "f-page-main flex-row"
                      },
                      "size" : null,
                      "contents" : [ {
                        "id" : "content-splitter",
                        "type" : "Splitter",
                        "appearance" : {
                          "class" : "f-page-content  f-utils-flex-column"
                        },
                        "size" : null,
                        "contents" : [ {
                          "id" : "content-list",
                          "type" : "SplitterPane",
                          "appearance" : {
                            "class" : "f-col-h6 f-page-content-nav"
                          },
                          "size" : null,
                          "resizable" : true,
                          "resizeHandlers" : "s",
                          "contents" : [ {
                            "id" : "left-data-grid-component-ref",
                            "type" : "ComponentRef",
                            "component" : "left-data-grid-component",
                            "visible" : true
                          } ],
                          "visible" : true
                        }, {
                          "id" : "content-main",
                          "type" : "SplitterPane",
                          "appearance" : {
                            "class" : "f-page-content-main"
                          },
                          "size" : null,
                          "contents" : [ {
                            "id" : "modalcontainer_8029",
                            "type" : "ModalContainer",
                            "appearance" : null,
                            "visible" : true,
                            "contentType" : "form",
                            "externalCmp" : "DGMOMGLHQYSBCNXQCard-5tju-component",
                            "url" : null,
                            "useIsolateJs" : false,
                            "component" : "DGMOMGLHQYSBCNXQCard-5tju-component-DGMOMGLHQYSBCNXQCard-root-component"
                          }, {
                            "id" : "page-header",
                            "type" : "ContentContainer",
                            "appearance" : {
                              "class" : "f-page-header"
                            },
                            "size" : null,
                            "contents" : [ {
                              "id" : "header-nav1139",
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
                                  "id" : "page-header-title2",
                                  "type" : "HtmlTemplate",
                                  "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'设备加工能力'}}</h4>"
                                } ],
                                "visible" : true,
                                "isScrollspyContainer" : false,
                                "isLikeCardContainer" : false,
                                "draggable" : false
                              }, {
                                "id" : "page-header-toolbar",
                                "type" : "ToolBar",
                                "appearance" : {
                                  "class" : "col-7 f-toolbar"
                                },
                                "size" : null,
                                "items" : [ {
                                  "id" : "toolBarItem-5dpy",
                                  "type" : "ToolBarItem",
                                  "appearance" : {
                                    "class" : "btn-primary"
                                  },
                                  "disable" : false,
                                  "text" : "新增",
                                  "items" : [ ],
                                  "visible" : true,
                                  "click" : "rootviewmodelopenDialog1",
                                  "usageMode" : "button",
                                  "modalConfig" : null
                                }, {
                                  "id" : "toolBarItem-1zbx",
                                  "type" : "ToolBarItem",
                                  "appearance" : null,
                                  "disable" : false,
                                  "text" : "修改",
                                  "items" : [ ],
                                  "visible" : true,
                                  "click" : "rootviewmodelmethod12",
                                  "usageMode" : "button",
                                  "modalConfig" : null
                                }, {
                                  "id" : "toolBarItem-1v8d",
                                  "type" : "ToolBarItem",
                                  "appearance" : null,
                                  "disable" : false,
                                  "text" : "删除",
                                  "items" : [ ],
                                  "visible" : true,
                                  "click" : "rootviewmodeldelete1",
                                  "usageMode" : "button",
                                  "modalConfig" : null
                                } ],
                                "visible" : true,
                                "buttonSize" : "default",
                                "popDirection" : "default"
                              } ],
                              "visible" : true,
                              "isScrollspyContainer" : false,
                              "isLikeCardContainer" : false,
                              "draggable" : false
                            } ],
                            "visible" : true,
                            "isScrollspyContainer" : false,
                            "isLikeCardContainer" : false,
                            "draggable" : false
                          }, {
                            "id" : "right-data-grid-component-ref",
                            "type" : "ComponentRef",
                            "component" : "right-data-grid-component",
                            "visible" : true
                          } ],
                          "visible" : true,
                          "resizable" : false,
                          "resizeHandlers" : ""
                        } ],
                        "visible" : true,
                        "orientation" : "horizontal"
                      } ],
                      "visible" : true,
                      "isScrollspyContainer" : false,
                      "isLikeCardContainer" : false,
                      "draggable" : false
                    } ],
                    "visible" : true,
                    "isScrollspyContainer" : false,
                    "isLikeCardContainer" : false,
                    "draggable" : false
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
          "afterViewInit" : null,
          "name" : "根组件"
        }, {
          "id" : "left-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "left-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "leftdatagridcomponentviewmodelLoad2",
          "contents" : [ {
            "id" : "left-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-nav"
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
              "id" : "list-filter-container-gks2",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-gks2",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "3c151454-8f36-4d58-8975-672ff0b3bee6",
                  "labelCode" : "MomEquipmentNumber",
                  "code" : "MomEquipmentNumber",
                  "name" : "设备编号",
                  "control" : {
                    "id" : "3c151454-8f36-4d58-8975-672ff0b3bee6",
                    "controltype" : "text",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : "",
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "7a9238c9-05f2-42a1-adea-99877b541534",
                  "labelCode" : "MomEquipmentPrimarySecondary",
                  "code" : "MomEquipmentPrimarySecondary",
                  "name" : "设备主次",
                  "control" : {
                    "id" : "7a9238c9-05f2-42a1-adea-99877b541534",
                    "controltype" : "text",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
                  "labelCode" : "MomWorkshop.MomWorkshop_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "所属车间",
                  "control" : {
                    "id" : "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLSYMXTSJSBTZ.momWorkshop_MomWorkshop_MomFactoryName",
                    "idField" : "id",
                    "valueField" : "momFactoryName",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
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
                      "rbracket" : "",
                      "lbracket" : "",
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
                      "rbracket" : "",
                      "lbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : "",
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  },
                  "placeHolder" : ""
                } ],
                "liveSearch" : false,
                "alLeft" : true,
                "autoWidth" : false,
                "filterClass" : "",
                "autoLabel" : true,
                "query" : "leftdatagridcomponentviewmodelFilter1",
                "binding" : null,
                "disable" : false,
                "showReminder" : false,
                "showExtendInSidebar" : true,
                "visible" : true,
                "searchChange" : null
              } ],
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "draggable" : false
            }, {
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglsymxtsjsbtzs",
              "fields" : [ {
                "id" : "momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属车间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkshop_MomWorkshop_MomFactoryName",
                  "field" : "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
                  "fullPath" : "MomWorkshop.MomWorkshop_MomFactoryName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWorkshop.momWorkshop_MomFactoryName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momproductionine_Momproductionine_MomLineName_dc80140e_xz72",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属产线",
                "binding" : {
                  "type" : "Form",
                  "path" : "momproductionine_Momproductionine_MomLineName",
                  "field" : "dc80140e-b7ac-4fe2-87f8-9a3917acbcd3",
                  "fullPath" : "Momproductionine.Momproductionine_MomLineName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momproductionine.momproductionine_MomLineName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momEquipmentNumber_3c151454_2lfl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备编号",
                "captionTemplate" : null,
                "dataField" : "momEquipmentNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentNumber",
                  "field" : "3c151454-8f36-4d58-8975-672ff0b3bee6",
                  "fullPath" : "MomEquipmentNumber"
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
                "id" : "momEquipmentName_4161c993_sxr9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备名称",
                "captionTemplate" : null,
                "dataField" : "momEquipmentName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentName",
                  "field" : "4161c993-04c8-4cb3-8ffe-2df95df87b6f",
                  "fullPath" : "MomEquipmentName"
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
                "id" : "momSpecificationModel_58357a19_q5zw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格型号",
                "captionTemplate" : null,
                "dataField" : "momSpecificationModel",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecificationModel",
                  "field" : "58357a19-1eba-41c9-acbc-467ad293171d",
                  "fullPath" : "MomSpecificationModel"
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
                "id" : "momTypeNumber_0611786e_x8ap",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "类型编号",
                "captionTemplate" : null,
                "dataField" : "momTypeNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTypeNumber",
                  "field" : "0611786e-bc24-4715-bde2-000064960f36",
                  "fullPath" : "MomTypeNumber"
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
                "id" : "momTypeName_3759d9ae_tswt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "类型名称",
                "captionTemplate" : null,
                "dataField" : "momTypeName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTypeName",
                  "field" : "3759d9ae-2995-413c-a937-2c138abf0bcf",
                  "fullPath" : "MomTypeName"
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
                "id" : "momEquipmentPrimarySecondary_7a9238c9_mf6m",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备主次",
                "captionTemplate" : null,
                "dataField" : "momEquipmentPrimarySecondary",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEquipmentPrimarySecondary",
                  "field" : "7a9238c9-05f2-42a1-adea-99877b541534",
                  "fullPath" : "MomEquipmentPrimarySecondary"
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
                "id" : "momFunctionLocation_973b16de_0cvj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "功能位置",
                "captionTemplate" : null,
                "dataField" : "momFunctionLocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momFunctionLocation",
                  "field" : "973b16de-a999-464f-9670-fbf30ec6887f",
                  "fullPath" : "MomFunctionLocation"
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
                "id" : "momInstallationLocation_cba91122_zrbn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "安装地点",
                "captionTemplate" : null,
                "dataField" : "momInstallationLocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInstallationLocation",
                  "field" : "cba91122-054a-4c81-9fec-a6e09b20eeb0",
                  "fullPath" : "MomInstallationLocation"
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
                "id" : "momDepartmentCharge_65fb3671_1k1e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "分管部门",
                "captionTemplate" : null,
                "dataField" : "momDepartmentCharge",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDepartmentCharge",
                  "field" : "65fb3671-64b8-442a-ba52-597a3f9b6fc3",
                  "fullPath" : "MomDepartmentCharge"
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
                "id" : "momSupplier_e6725ebf_izs4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "供货商",
                "captionTemplate" : null,
                "dataField" : "momSupplier",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSupplier",
                  "field" : "e6725ebf-c80b-498b-be83-e54d4941906a",
                  "fullPath" : "MomSupplier"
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
              "groupTotalText" : "",
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "onSelectionChange" : "LoadSubList1",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : null,
              "multiSort" : false,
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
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
              "draggable" : false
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
        }, {
          "id" : "right-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "right-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : null,
          "contents" : [ {
            "id" : "right-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-main"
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
            "enableAccordion" : "true",
            "accordionMode" : "default",
            "showHeader" : false,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "right-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "sbcnxqs",
              "fields" : [ {
                "id" : "mominfoCode_bec39d23_sl80",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备编号",
                "captionTemplate" : null,
                "dataField" : "mominfoCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "mominfoCode",
                  "field" : "bec39d23-994f-4d07-af4c-ae4a4fe7a905",
                  "fullPath" : "MominfoCode"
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
                "id" : "momInfoName_90af0628_nq70",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "设备名字",
                "captionTemplate" : null,
                "dataField" : "momInfoName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInfoName",
                  "field" : "90af0628-a6bc-411b-99a6-f913523549d1",
                  "fullPath" : "MomInfoName"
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
                "id" : "momInfoMaterial1_bc254657_ejcn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质1",
                "captionTemplate" : null,
                "dataField" : "momInfoMaterial1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInfoMaterial1",
                  "field" : "bc254657-cdf8-4595-a4b1-dc7a93b5b750",
                  "fullPath" : "MomInfoMaterial1"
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
                "id" : "momInfoMaterial12_2597057e_himm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质2",
                "captionTemplate" : null,
                "dataField" : "momInfoMaterial12",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInfoMaterial12",
                  "field" : "2597057e-fa31-41ca-b4c1-ce752e69c7a9",
                  "fullPath" : "MomInfoMaterial12"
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
                "id" : "momWalkThickness1UP_92cb0ee9_qkz8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚上限1",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness1UP",
                  "field" : "92cb0ee9-fe8a-4b34-9d33-c947fc6d4c4b",
                  "fullPath" : "MomWalkThickness1UP"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWalkThickness1UP",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momWalkThickness1_e2a59e12_jdm4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚上限2",
                "captionTemplate" : null,
                "dataField" : "momWalkThickness1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness1",
                  "field" : "e2a59e12-d58d-4f0a-861c-04cfe758be92",
                  "fullPath" : "MomWalkThickness1"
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
                "id" : "momWalkThickness2UP_2091d0aa_qfan",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚下限1",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness2UP",
                  "field" : "2091d0aa-d478-4382-9563-bd1b372b7020",
                  "fullPath" : "MomWalkThickness2UP"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWalkThickness2UP",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momWalkThickness2_b9208aba_3yhu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚下限2",
                "captionTemplate" : null,
                "dataField" : "momWalkThickness2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWalkThickness2",
                  "field" : "b9208aba-5471-447b-b2ef-e113bf5919f8",
                  "fullPath" : "MomWalkThickness2"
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
                "id" : "momDiameter1UP_206642fc_eocv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "直径上限1",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter1UP",
                  "field" : "206642fc-d720-4ac9-a635-715661acd9e4",
                  "fullPath" : "MomDiameter1UP"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDiameter1UP",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momDiameter1_5243bc53_y8n4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "直径上限2",
                "captionTemplate" : null,
                "dataField" : "momDiameter1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter1",
                  "field" : "5243bc53-798b-410b-ad64-ad93dcac0d9b",
                  "fullPath" : "MomDiameter1"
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
                "id" : "momDiameter2UP_9e037ad6_qq49",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "直径下限1",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter2UP",
                  "field" : "9e037ad6-0bd9-4c26-96db-8d95818b3839",
                  "fullPath" : "MomDiameter2UP"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDiameter2UP",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momDiameter2_99dc93f9_oti3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "直径下限2",
                "captionTemplate" : null,
                "dataField" : "momDiameter2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameter2",
                  "field" : "99dc93f9-8f90-44b8-b490-b60744e85111",
                  "fullPath" : "MomDiameter2"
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
                "id" : "momBendingRa_cf3d7dbb_qkez",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "弯曲半径",
                "captionTemplate" : null,
                "dataField" : "momBendingRa",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBendingRa",
                  "field" : "cf3d7dbb-6262-4438-9b90-886d052ec5b6",
                  "fullPath" : "MomBendingRa"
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
                "id" : "momBendingAn_9511c290_jijv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "弯曲角度",
                "captionTemplate" : null,
                "dataField" : "momBendingAn",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBendingAn",
                  "field" : "9511c290-a806-4292-894a-279a8a013726",
                  "fullPath" : "MomBendingAn"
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
                "id" : "momStatisticalDi_a18a1c66_fhhl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "统计维度",
                "captionTemplate" : null,
                "dataField" : "momStatisticalDi",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momStatisticalDi",
                  "field" : "a18a1c66-205d-4212-adc5-7bcdcf0e8a45",
                  "fullPath" : "MomStatisticalDi"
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
                "id" : "momTactTimeUP_ff8c60b2_irm8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生产节拍上下限上限",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTactTimeUP",
                  "field" : "ff8c60b2-fcb9-44a7-ba99-62659ac14dda",
                  "fullPath" : "MomTactTimeUP"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTactTimeUP",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momTactTime_63e8f9b8_p7vj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生产节拍上下限下限",
                "captionTemplate" : null,
                "dataField" : "momTactTime",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTactTime",
                  "field" : "63e8f9b8-2b60-4ce1-a3d1-1643970bc324",
                  "fullPath" : "MomTactTime"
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
                "id" : "momWorkOrder_a6d29325_dkph",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序",
                "captionTemplate" : null,
                "dataField" : "momWorkOrder",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkOrder",
                  "field" : "a6d29325-26c4-4766-9811-bc110b18d919",
                  "fullPath" : "MomWorkOrder"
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
                "id" : "momMaximumlen1_fa1eab8b_ukj0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度上限1",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaximumlen1",
                  "field" : "fa1eab8b-14c9-4389-aa1a-74314ae850d8",
                  "fullPath" : "MomMaximumlen1"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaximumlen1",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momMaximumlen2_2ff00b13_aj8g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度上限2",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaximumlen2",
                  "field" : "2ff00b13-c2cd-46fb-84ee-6c81c56cbff3",
                  "fullPath" : "MomMaximumlen2"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaximumlen2",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momMinimumlen1_313f1f52_73z8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度下限1",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMinimumlen1",
                  "field" : "313f1f52-608e-4a4a-b87f-36c2f27038de",
                  "fullPath" : "MomMinimumlen1"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMinimumlen1",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
              }, {
                "id" : "momMinimumlen2_19b3f25c_e92p",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度下限2",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMinimumlen2",
                  "field" : "19b3f25c-9d03-4530-9d2e-efd89e77abb3",
                  "fullPath" : "MomMinimumlen2"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMinimumlen2",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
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
                "localizationType" : "Date"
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
              "onSelectionChange" : null,
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "styler" : null,
              "multiSort" : false,
              "showBorder" : true,
              "striped" : true,
              "showLineNumber" : true,
              "pageChange" : null,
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
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : true,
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
              "pageSizeChanged" : null,
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "allways",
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "groupTotalText" : "",
              "draggable" : false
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
          "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListListController.webcmd",
          "refedHandlers" : [ {
            "host" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "handler" : "LoadNavList"
          }, {
            "host" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "handler" : "LoadSubList"
          }, {
            "host" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "handler" : "Remove"
          }, {
            "host" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "handler" : "RouteToAdd"
          }, {
            "host" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "handler" : "RouteToEdit"
          }, {
            "host" : "c383dcc6-1270-473a-9b71-78d695788231",
            "handler" : "RouteToView"
          }, {
            "host" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "handler" : "ChangePage"
          }, {
            "host" : "019b04f7-3200-4643-944e-57f5e91f6516",
            "handler" : "LoadNavList"
          }, {
            "host" : "58fd8035-303e-4e04-90bc-9541046d1f31",
            "handler" : "LoadNavList"
          }, {
            "host" : "596e0311-ad0f-4017-b9fa-841d6d6d1371",
            "handler" : "LoadNavList"
          }, {
            "host" : "e1efba19-fdc3-4366-ab09-be3135e171b4",
            "handler" : "RouteToEdit"
          }, {
            "host" : "7a4ed740-bbe0-4993-8a96-2018d38c6c94",
            "handler" : "ChangePage"
          }, {
            "host" : "22bdd825-608d-4e3f-9b3a-35219a099e75",
            "handler" : "ChangePage"
          }, {
            "host" : "0f9133ef-f3ef-48b6-88c5-67e7bf57ff5c",
            "handler" : "Remove"
          }, {
            "host" : "9e93ba7f-5fc5-4036-b761-b1ea70b6e77b",
            "handler" : "Remove"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/webcmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "72924fba-67a0-4799-9cdc-e8f2339bc85b",
            "handler" : "Filter"
          }, {
            "host" : "93ec179e-7905-4a6d-97c0-ba50daa006e4",
            "handler" : "Load"
          }, {
            "host" : "2567531e-2473-42ac-bf60-3cf146239276",
            "handler" : "Load"
          }, {
            "host" : "55c000e1-5003-4c69-8688-c2cd0b84ad01",
            "handler" : "Load"
          }, {
            "host" : "4a37b400-0d08-4267-bd05-ba11a7b79299",
            "handler" : "Load"
          }, {
            "host" : "aa429fd5-381b-4418-b62f-c550d5821f97",
            "handler" : "Load"
          }, {
            "host" : "0ef49f00-93ad-4377-b25c-0e847a5371b2",
            "handler" : "Load"
          }, {
            "host" : "11b7f68e-3bde-4b81-a1a9-1e94d9dde9d2",
            "handler" : "refresh"
          }, {
            "host" : "d13cbb6a-e6b9-4804-9a45-277bc91a2cb5",
            "handler" : "Load"
          }, {
            "host" : "693049e4-3a9d-4f72-8a7b-419d59abda0a",
            "handler" : "RemoveRows"
          }, {
            "host" : "7e0755a5-7d80-4fb1-b9de-3cdbb9465403",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "d0f1e619-37d9-47f0-8659-98965bda5365",
            "handler" : "openDialog"
          }, {
            "host" : "706c3150-52c3-4997-9bff-cd43d8da271a",
            "handler" : "openDialog"
          }, {
            "host" : "4a689b7e-7c10-48f5-8805-a4474cc36faf",
            "handler" : "openDialog"
          }, {
            "host" : "0a01de3d-6d04-4680-abf8-0c9cb61dc3e3",
            "handler" : "openDialog"
          }, {
            "host" : "214cd983-67e7-4ec4-9d1e-aef1af98230a",
            "handler" : "openDialog"
          }, {
            "host" : "06017dd4-7c4f-4367-9bc2-15c200f80c00",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "name" : "DGMOMGLHQySBCN_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "c33c2fda-660c-4e2f-9e11-74a6f629bcc2",
            "handler" : "method1"
          }, {
            "host" : "2f6d802b-c978-4322-956e-8450e00592b3",
            "handler" : "method1"
          }, {
            "host" : "4a36eca0-a81f-4bdd-85a2-da5105aa11cc",
            "handler" : "delete"
          }, {
            "host" : "174ae366-71c4-458b-89a5-645b23b16bc2",
            "handler" : "method1"
          }, {
            "host" : "92e5566c-08d1-43b5-9444-53882a0a76bf",
            "handler" : "method1"
          }, {
            "host" : "4b8a0c0d-5c82-4c30-b4e3-677335501ee7",
            "handler" : "method1"
          }, {
            "host" : "3d85dd5d-60f2-4dec-8846-f0f0dd5b2f02",
            "handler" : "method1"
          }, {
            "host" : "f185126f-90dd-476d-a4e4-8e8f7e230de9",
            "handler" : "delete"
          } ],
          "code" : "DGMOMGLHQySBCN_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglsymxtsjsbgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : {
            "root-viewmodel" : [ {
              "id" : "toolBarItem-0rl6",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "新增",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-wlqk",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-t6kp",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-alkf",
              "type" : "ToolBarItem",
              "appearance" : {
                "class" : "btn-primary"
              },
              "disable" : false,
              "text" : "新增",
              "items" : [ ],
              "visible" : true,
              "click" : "rootviewmodelmethod11",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-fvm8",
              "type" : "ToolBarItem",
              "appearance" : {
                "class" : "btn-primary"
              },
              "disable" : false,
              "text" : "修改",
              "items" : [ ],
              "visible" : true,
              "click" : "rootviewmodelmethod12",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-3e6j",
              "type" : "ToolBarItem",
              "appearance" : {
                "class" : "btn-primary"
              },
              "disable" : false,
              "text" : "删除",
              "items" : [ ],
              "visible" : true,
              "click" : "rootviewmodelmethod13",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-tcwt",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-sk8l",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-3iny",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-53q9",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "测试按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-i7ll",
              "type" : "ToolBarItem",
              "appearance" : {
                "class" : "btn-primary"
              },
              "disable" : false,
              "text" : "新增",
              "items" : [ ],
              "visible" : true,
              "click" : "rootviewmodelopenDialog4",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-nrif",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "修改",
              "items" : [ ],
              "visible" : true,
              "click" : "rootviewmodelmethod14",
              "usageMode" : "button",
              "modalConfig" : null
            } ]
          },
          "configs" : {
            "page" : {
              "header_3165" : [ "toolBarItem-0rl6", "toolBarItem-wlqk", "toolBarItem-t6kp" ],
              "header_2362" : [ "toolBarItem-alkf", "toolBarItem-fvm8", "toolBarItem-3e6j" ],
              "header_3826" : [ "toolBarItem-tcwt", "toolBarItem-sk8l", "toolBarItem-3iny" ],
              "header_3801" : [ "toolBarItem-53q9" ],
              "header_5692" : [ ]
            }
          }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "LoadData",
            "name" : "加载数据",
            "command" : "rootviewmodelLoad1",
            "path" : "root-viewmodel.rootviewmodelLoad1",
            "componentId" : "root-component"
          }, {
            "code" : "LoadChildData",
            "name" : "加载单条主表数据对应的子表数据",
            "command" : "LoadSubList1",
            "path" : "root-viewmodel.left-data-grid-component-viewmodel.LoadSubList1",
            "componentId" : "left-data-grid-component"
          } ],
          "states" : [ {
            "code" : "tarSysOrgID",
            "name" : "tarSysOrgID",
            "state" : "tarSysOrgID",
            "path" : "root-viewmodel.tarSysOrgID"
          }, {
            "code" : "tarSysOrgName",
            "name" : "tarSysOrgName",
            "state" : "tarSysOrgName",
            "path" : "root-viewmodel.tarSysOrgName"
          } ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLHQYSBCNXQCard-5tju-component",
          "subscribeOn" : "SaveClick",
          "targetComponent" : "DGMOMGLHQySBCN",
          "invoke" : "LoadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "173007e3-f426-4be7-a975-402fecbce267",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "toolBarItem-5dpy",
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
                "id" : "d0f1e619-37d9-47f0-8659-98965bda5365",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"设备产能表\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_8029"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"sysOrgID\":\"{UISTATE~/root-component/tarSysOrgID}\",\"sysOrgName\":\"{UISTATE~/root-component/tarSysOrgName}\",\"action\":\"rootviewmodelinitData2\",\"ParentIDMy\":\"{DATA~/#{left-data-grid-component}/id}\",\"mainTableCode\":\"{DATA~/#{left-data-grid-component}/momEquipmentNumber}\",\"mainTableName\":\"{DATA~/#{left-data-grid-component}/momEquipmentName}\",\"momBy1\":\"1\"}"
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
            "id" : "toolBarItem-1zbx",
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
                "id" : "174ae366-71c4-458b-89a5-645b23b16bc2",
                "label" : "rootviewmodelmethod12",
                "name" : "验证是否多选2",
                "handlerName" : "method1",
                "params" : [ {
                  "name" : "methods",
                  "shownName" : "methods",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "label" : "DGMOMGLHQySBCN_frm_Controller",
                "name" : "设备产能表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-1v8d",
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
                "id" : "4a36eca0-a81f-4bdd-85a2-da5105aa11cc",
                "label" : "rootviewmodeldelete1",
                "name" : "逻辑删除1",
                "handlerName" : "delete",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{left-data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "sonid",
                  "shownName" : "sonid",
                  "value" : "{UISTATE~/right-data-grid-component/ids}",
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
                "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "label" : "DGMOMGLHQySBCN_frm_Controller",
                "name" : "设备产能表_frm_Controller"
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
                "id" : "93ec179e-7905-4a6d-97c0-ba50daa006e4",
                "label" : "rootviewmodelLoad1",
                "name" : "加载数据1",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : null,
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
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
            "id" : "list-filter-gks2",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "query",
                "name" : "查询事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "72924fba-67a0-4799-9cdc-e8f2339bc85b",
                "label" : "leftdatagridcomponentviewmodelFilter1",
                "name" : "过滤列表数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "left-data-grid-component",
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
            "id" : "left-data-grid",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onSelectionChange",
                "name" : "行切换事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
                "label" : "LoadSubList1",
                "name" : "加载子列表数据",
                "handlerName" : "LoadSubList",
                "params" : [ {
                  "name" : "fid",
                  "shownName" : "待加载列表数据的父对象标识",
                  "value" : "{DATA~/left-data-grid-component/id}",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "子列表组件标识",
                  "value" : "right-data-grid-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "left-data-grid-component",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "0ef49f00-93ad-4377-b25c-0e847a5371b2",
                "label" : "leftdatagridcomponentviewmodelLoad2",
                "name" : "加载数据2",
                "handlerName" : "Load",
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
            "id" : "toolBarItem-alkf",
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
                "id" : "2f6d802b-c978-4322-956e-8450e00592b3",
                "label" : "rootviewmodelmethod11",
                "name" : "验证是否多选1",
                "handlerName" : "method1",
                "params" : [ {
                  "name" : "methods",
                  "shownName" : "methods",
                  "value" : "rootviewmodelopenDialog1",
                  "defaultValue" : null
                } ],
                "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "label" : "DGMOMGLHQySBCN_frm_Controller",
                "name" : "设备产能表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-fvm8",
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
                "id" : "174ae366-71c4-458b-89a5-645b23b16bc2",
                "label" : "rootviewmodelmethod12",
                "name" : "验证是否多选2",
                "handlerName" : "method1",
                "params" : [ {
                  "name" : "methods",
                  "shownName" : "methods",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "label" : "DGMOMGLHQySBCN_frm_Controller",
                "name" : "设备产能表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-3e6j",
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
                "id" : "92e5566c-08d1-43b5-9444-53882a0a76bf",
                "label" : "rootviewmodelmethod13",
                "name" : "验证是否多选3",
                "handlerName" : "method1",
                "params" : [ {
                  "name" : "methods",
                  "shownName" : "methods",
                  "value" : "rootviewmodeldelete1",
                  "defaultValue" : null
                } ],
                "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "label" : "DGMOMGLHQySBCN_frm_Controller",
                "name" : "设备产能表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-i7ll",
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
                "id" : "214cd983-67e7-4ec4-9d1e-aef1af98230a",
                "label" : "rootviewmodelopenDialog4",
                "name" : "弹出窗口4",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"设备产能表\",\"width\":\"1000\",\"height\":\"800\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_8029",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"sysOrgID\":\"{UISTATE~/root-component/tarSysOrgID}\",\"sysOrgName\":\"{UISTATE~/root-component/tarSysOrgName}\",\"action\":\"rootviewmodelinitData2\",\"ParentIDMy\":\"{DATA~/#{left-data-grid-component}/id}\",\"mainTableCode\":\"{DATA~/#{left-data-grid-component}/momEquipmentNumber}\",\"mainTableName\":\"{DATA~/#{left-data-grid-component}/momEquipmentName}\",\"momBy1\":\"1\"}",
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
            "id" : "toolBarItem-nrif",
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
                "id" : "4b8a0c0d-5c82-4c30-b4e3-677335501ee7",
                "label" : "rootviewmodelmethod14",
                "name" : "验证是否多选4",
                "handlerName" : "method1",
                "params" : [ {
                  "name" : "methods",
                  "shownName" : "methods",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "ff29cb5d-9d0a-4dfa-982a-06df022712d7",
                "label" : "DGMOMGLHQySBCN_frm_Controller",
                "name" : "设备产能表_frm_Controller"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "DGMOMGLHQYSBCNXQCard-5tju-component",
          "uri" : "eb471df1-95e2-4cba-b914-b65a01d9afd9",
          "name" : "设备产能详情维护",
          "code" : "DGMOMGLHQYSBCNXQCard",
          "fileName" : "DGMOMGLHQYSBCNXQCard.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "SaveClick",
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
          "containerId" : "modalcontainer_8029",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglsymxtsjsbgl-front",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}