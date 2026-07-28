{
  "Header" : {
    "Code" : "PCSJWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "排产数据维护",
    "FileName" : "PCSJWH.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "265715ae-d1fa-4256-acae-5a5738f57db2",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "2aabf9fe-480d-403b-8723-edc9f51b5d25",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "PCSJWH.frm",
      "Name" : "PCSJWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "265715ae-d1fa-4256-acae-5a5738f57db2",
    "Contents" : {
      "module" : {
        "id" : "PCSJWH",
        "code" : "PCSJWH",
        "name" : "排产数据维护",
        "caption" : "排产数据维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-03-26T03:48:14.513Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "d2f15bd8-024c-40d8-87b7-018f651c7c6b",
          "eapiCode" : "PCSJWH_frm",
          "eapiName" : "排产数据维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "排产数据维护_frm",
          "id" : "5558c443-fd04-4507-bd3c-f339189eb49f",
          "variables" : [ ],
          "entities" : [ {
            "name" : "排产基础数据维护",
            "id" : "5dc0209b-e1ab-4cd6-adc5-2220333552ae",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "eecf39b8-e4e3-4325-a9ef-2cb199897294",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "originalId" : "eecf39b8-e4e3-4325-a9ef-2cb199897294",
                "label" : "id",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "39352270-5943-4817-a2ae-b3f5ed9ea217",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "originalId" : "39352270-5943-4817-a2ae-b3f5ed9ea217",
                "label" : "version",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "13b5b823-c48a-4601-988b-30d3e19dd2f3",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState13b5",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "状态",
                    "id" : "13b5b823-0101-468f-ae3f-40c76c0f06b0",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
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
                "originalId" : "13b5b823-c48a-4601-988b-30d3e19dd2f3",
                "label" : "billStatus",
                "code" : "BillStatus",
                "bindingPath" : "billStatus",
                "bindingField" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "e27bdd19-fdda-4cae-bc64-f3a3df6a00d9",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceE27b",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "流程实例",
                    "id" : "e27bdd19-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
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
                "originalId" : "e27bdd19-fdda-4cae-bc64-f3a3df6a00d9",
                "label" : "processInstance",
                "code" : "ProcessInstance",
                "bindingPath" : "processInstance",
                "bindingField" : "processInstance"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "89bd59fc-ce8d-44fc-9498-f6d9bfce5ba6",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "originalId" : "89bd59fc-ce8d-44fc-9498-f6d9bfce5ba6",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "e91bbca3-e988-41a2-99b7-d001de01fbc6",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoE91b",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "e91bbca3-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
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
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "e91bbca3-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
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
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "e91bbca3-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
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
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "e91bbca3-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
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
                "originalId" : "e91bbca3-e988-41a2-99b7-d001de01fbc6",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "ComplexField",
                "name" : "部件类型",
                "id" : "c72a1697-b1ec-4cd7-b74e-80e180724281",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "部件类型",
                    "id" : "55cfc87e-891c-493e-b66f-6b636b014ef5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType",
                    "originalId" : "55cfc87e-891c-493e-b66f-6b636b014ef5",
                    "label" : "momPartType",
                    "code" : "MomPartType",
                    "bindingPath" : "momPartType.momPartType",
                    "bindingField" : "momPartType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "d37ac1c3-640a-4147-b02c-01cdaf28cb3c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType_ID",
                    "originalId" : "d37ac1c3-640a-4147-b02c-01cdaf28cb3c",
                    "label" : "momPartType_ID",
                    "code" : "ID",
                    "bindingPath" : "momPartType.momPartType_ID",
                    "bindingField" : "momPartType_MomPartType_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "部件类型",
                    "id" : "4b43e657-24f1-428e-b182-b7d80dddd6fc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType_MomPartType",
                    "originalId" : "4b43e657-24f1-428e-b182-b7d80dddd6fc",
                    "label" : "momPartType_MomPartType",
                    "code" : "MomPartType",
                    "bindingPath" : "momPartType.momPartType_MomPartType",
                    "bindingField" : "momPartType_MomPartType_MomPartType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "549752bd-504c-4981-974e-10db8adfe16d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType_MomWorkshop",
                    "originalId" : "549752bd-504c-4981-974e-10db8adfe16d",
                    "label" : "momPartType_MomWorkshop",
                    "code" : "MomWorkshop",
                    "bindingPath" : "momPartType.momPartType_MomWorkshop",
                    "bindingField" : "momPartType_MomPartType_MomWorkshop"
                  } ],
                  "primary" : "momPartType",
                  "entities" : [ ],
                  "displayName" : "部件类型",
                  "name" : "DgFgmPartType55cf"
                },
                "path" : "MomPartType",
                "originalId" : "c72a1697-b1ec-4cd7-b74e-80e180724281",
                "label" : "momPartType",
                "code" : "MomPartType",
                "bindingPath" : "momPartType",
                "bindingField" : "momPartType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "工序名称",
                "id" : "5eadaf40-d323-4355-b1ff-2cfbbcfa18bc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomProcessName",
                "originalId" : "5eadaf40-d323-4355-b1ff-2cfbbcfa18bc",
                "label" : "momProcessName",
                "code" : "MomProcessName",
                "bindingPath" : "momProcessName",
                "bindingField" : "momProcessName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "生产时间",
                "id" : "9ce4cbdd-b012-4808-962c-c2c154de2b31",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomProductTime",
                "originalId" : "9ce4cbdd-b012-4808-962c-c2c154de2b31",
                "label" : "momProductTime",
                "code" : "MomProductTime",
                "bindingPath" : "momProductTime",
                "bindingField" : "momProductTime"
              }, {
                "$type" : "ComplexField",
                "name" : "开始工序",
                "id" : "1fff265e-0a7e-473e-97e2-3c3e37d68b84",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "开始工序",
                    "id" : "edf1482c-3c6e-4a9c-9d24-db4980c1086f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess",
                    "originalId" : "edf1482c-3c6e-4a9c-9d24-db4980c1086f",
                    "label" : "momStartProcess",
                    "code" : "MomStartProcess",
                    "bindingPath" : "momStartProcess.momStartProcess",
                    "bindingField" : "momStartProcess"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "1f201676-37b6-4906-9675-dc67421d247f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess_ID",
                    "originalId" : "1f201676-37b6-4906-9675-dc67421d247f",
                    "label" : "momStartProcess_ID",
                    "code" : "ID",
                    "bindingPath" : "momStartProcess.momStartProcess_ID",
                    "bindingField" : "momStartProcess_MomStartProcess_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "工序类型",
                    "id" : "61d40351-b433-49df-b07f-d84ff9fda976",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 255,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "备料标准工序",
                        "value" : "0"
                      }, {
                        "name" : "工艺标准工序",
                        "value" : "1"
                      }, {
                        "name" : "返修标准工序",
                        "value" : "2"
                      } ]
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessType",
                    "originalId" : "61d40351-b433-49df-b07f-d84ff9fda976",
                    "label" : "momStartProcess_MomProcessType",
                    "code" : "MomProcessType",
                    "bindingPath" : "momStartProcess.momStartProcess_MomProcessType",
                    "bindingField" : "momStartProcess_MomStartProcess_MomProcessType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序编码",
                    "id" : "550e72ea-564f-453e-b28b-8407741b541e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessCode",
                    "originalId" : "550e72ea-564f-453e-b28b-8407741b541e",
                    "label" : "momStartProcess_MomProcessCode",
                    "code" : "MomProcessCode",
                    "bindingPath" : "momStartProcess.momStartProcess_MomProcessCode",
                    "bindingField" : "momStartProcess_MomStartProcess_MomProcessCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序名称",
                    "id" : "964482b4-518d-411e-a78b-c7a613fa4f92",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessName",
                    "originalId" : "964482b4-518d-411e-a78b-c7a613fa4f92",
                    "label" : "momStartProcess_MomProcessName",
                    "code" : "MomProcessName",
                    "bindingPath" : "momStartProcess.momStartProcess_MomProcessName",
                    "bindingField" : "momStartProcess_MomStartProcess_MomProcessName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "require" : false,
                    "name" : "工序内容",
                    "id" : "85fd20d0-9ce3-4a5a-8efa-5dea4e6b3fd4",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessContent",
                    "originalId" : "85fd20d0-9ce3-4a5a-8efa-5dea4e6b3fd4",
                    "label" : "momStartProcess_MomProcessContent",
                    "code" : "MomProcessContent",
                    "bindingPath" : "momStartProcess.momStartProcess_MomProcessContent",
                    "bindingField" : "momStartProcess_MomStartProcess_MomProcessContent"
                  } ],
                  "primary" : "momStartProcess",
                  "entities" : [ ],
                  "displayName" : "标准工序维护",
                  "name" : "DgYjyStandardProcessEdf1"
                },
                "path" : "MomStartProcess",
                "originalId" : "1fff265e-0a7e-473e-97e2-3c3e37d68b84",
                "label" : "momStartProcess",
                "code" : "MomStartProcess",
                "bindingPath" : "momStartProcess",
                "bindingField" : "momStartProcess"
              }, {
                "$type" : "ComplexField",
                "name" : "结束工序",
                "id" : "2cb94000-116c-4a20-a07f-f21deccea017",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "结束工序",
                    "id" : "43cafd1f-a324-473d-9d7f-5c9298dfad54",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess",
                    "originalId" : "43cafd1f-a324-473d-9d7f-5c9298dfad54",
                    "label" : "momEndProcess",
                    "code" : "MomEndProcess",
                    "bindingPath" : "momEndProcess.momEndProcess",
                    "bindingField" : "momEndProcess"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "7a46ec4e-3b4d-48a7-aca4-4022b0ab5da5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_ID",
                    "originalId" : "7a46ec4e-3b4d-48a7-aca4-4022b0ab5da5",
                    "label" : "momEndProcess_ID",
                    "code" : "ID",
                    "bindingPath" : "momEndProcess.momEndProcess_ID",
                    "bindingField" : "momEndProcess_MomEndProcess_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "工序类型",
                    "id" : "6feaad37-db22-43bc-afd0-df8c141d8377",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 255,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "备料标准工序",
                        "value" : "0"
                      }, {
                        "name" : "工艺标准工序",
                        "value" : "1"
                      }, {
                        "name" : "返修标准工序",
                        "value" : "2"
                      } ]
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessType",
                    "originalId" : "6feaad37-db22-43bc-afd0-df8c141d8377",
                    "label" : "momEndProcess_MomProcessType",
                    "code" : "MomProcessType",
                    "bindingPath" : "momEndProcess.momEndProcess_MomProcessType",
                    "bindingField" : "momEndProcess_MomEndProcess_MomProcessType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序编码",
                    "id" : "392dd942-345b-4ea2-becb-9c9919348f43",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessCode",
                    "originalId" : "392dd942-345b-4ea2-becb-9c9919348f43",
                    "label" : "momEndProcess_MomProcessCode",
                    "code" : "MomProcessCode",
                    "bindingPath" : "momEndProcess.momEndProcess_MomProcessCode",
                    "bindingField" : "momEndProcess_MomEndProcess_MomProcessCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序名称",
                    "id" : "b4c6b216-26ac-4d87-a792-3abb52b7d26e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessName",
                    "originalId" : "b4c6b216-26ac-4d87-a792-3abb52b7d26e",
                    "label" : "momEndProcess_MomProcessName",
                    "code" : "MomProcessName",
                    "bindingPath" : "momEndProcess.momEndProcess_MomProcessName",
                    "bindingField" : "momEndProcess_MomEndProcess_MomProcessName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "require" : false,
                    "name" : "工序内容",
                    "id" : "48a97378-479d-4867-9827-81206d28daf7",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessContent",
                    "originalId" : "48a97378-479d-4867-9827-81206d28daf7",
                    "label" : "momEndProcess_MomProcessContent",
                    "code" : "MomProcessContent",
                    "bindingPath" : "momEndProcess.momEndProcess_MomProcessContent",
                    "bindingField" : "momEndProcess_MomEndProcess_MomProcessContent"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "4fa93a82-2dbc-4d32-a326-6771d39f5e95",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomAffiliatedFactory",
                    "originalId" : "4fa93a82-2dbc-4d32-a326-6771d39f5e95",
                    "label" : "momEndProcess_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "bindingPath" : "momEndProcess.momEndProcess_MomAffiliatedFactory",
                    "bindingField" : "momEndProcess_MomEndProcess_MomAffiliatedFactory"
                  } ],
                  "primary" : "momEndProcess",
                  "entities" : [ ],
                  "displayName" : "标准工序维护",
                  "name" : "DgYjyStandardProcess43ca"
                },
                "path" : "MomEndProcess",
                "originalId" : "2cb94000-116c-4a20-a07f-f21deccea017",
                "label" : "momEndProcess",
                "code" : "MomEndProcess",
                "bindingPath" : "momEndProcess",
                "bindingField" : "momEndProcess"
              }, {
                "$type" : "ComplexField",
                "name" : "车间ID",
                "id" : "4865985d-e7c5-4fc3-9997-d5c1f14bab17",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "车间ID",
                    "id" : "bea67080-b77b-4d4a-a429-bbc07700c58e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId",
                    "originalId" : "bea67080-b77b-4d4a-a429-bbc07700c58e",
                    "label" : "momWorkShopId",
                    "code" : "MomWorkShopId",
                    "bindingPath" : "momWorkShopId.momWorkShopId",
                    "bindingField" : "momWorkShopId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "5d0aee26-b1ac-4656-b1ad-cb9a831ca891",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_ID",
                    "originalId" : "5d0aee26-b1ac-4656-b1ad-cb9a831ca891",
                    "label" : "momWorkShopId_ID",
                    "code" : "ID",
                    "bindingPath" : "momWorkShopId.momWorkShopId_ID",
                    "bindingField" : "momWorkShopId_MomWorkShopId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工厂名称",
                    "id" : "a6911a83-dde5-443d-8547-e0e7166d6595",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryName",
                    "originalId" : "a6911a83-dde5-443d-8547-e0e7166d6595",
                    "label" : "momWorkShopId_MomFactoryName",
                    "code" : "MomFactoryName",
                    "bindingPath" : "momWorkShopId.momWorkShopId_MomFactoryName",
                    "bindingField" : "momWorkShopId_MomWorkShopId_MomFactoryName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工厂短名",
                    "id" : "7b5697a7-3024-4bb8-a3dc-ea1f2f26af5a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryShortName",
                    "originalId" : "7b5697a7-3024-4bb8-a3dc-ea1f2f26af5a",
                    "label" : "momWorkShopId_MomFactoryShortName",
                    "code" : "MomFactoryShortName",
                    "bindingPath" : "momWorkShopId.momWorkShopId_MomFactoryShortName",
                    "bindingField" : "momWorkShopId_MomWorkShopId_MomFactoryShortName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工厂类型",
                    "id" : "3e4f2306-0295-4920-92f3-fee90cd9e5d4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryType",
                    "originalId" : "3e4f2306-0295-4920-92f3-fee90cd9e5d4",
                    "label" : "momWorkShopId_MomFactoryType",
                    "code" : "MomFactoryType",
                    "bindingPath" : "momWorkShopId.momWorkShopId_MomFactoryType",
                    "bindingField" : "momWorkShopId_MomWorkShopId_MomFactoryType"
                  } ],
                  "primary" : "momWorkShopId",
                  "entities" : [ ],
                  "displayName" : "工厂管理",
                  "name" : "GCJMSYMGCGLBea6"
                },
                "path" : "MomWorkShopId",
                "originalId" : "4865985d-e7c5-4fc3-9997-d5c1f14bab17",
                "label" : "momWorkShopId",
                "code" : "MomWorkShopId",
                "bindingPath" : "momWorkShopId",
                "bindingField" : "momWorkShopId"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "排产基础数据维护明细",
                "id" : "448f31af-4b23-41b5-a5a0-29855666cf75",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "主键",
                    "id" : "8280aae5-6e14-4f82-ae13-81686a0c0c82",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "originalId" : "8280aae5-6e14-4f82-ae13-81686a0c0c82",
                    "label" : "id",
                    "code" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "ec03ead9-bdd6-4277-a95a-03afa5dff785",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "originalId" : "ec03ead9-bdd6-4277-a95a-03afa5dff785",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "108f5fd0-6af4-4bbe-84f8-c4894a58c737",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "originalId" : "108f5fd0-6af4-4bbe-84f8-c4894a58c737",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "614f3e88-82a3-49b3-abfe-2759d1b27c78",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo614f",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "创建人",
                        "id" : "614f3e88-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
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
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "name" : "创建时间",
                        "id" : "614f3e88-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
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
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "最后修改人",
                        "id" : "614f3e88-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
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
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "name" : "最后修改时间",
                        "id" : "614f3e88-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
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
                    "originalId" : "614f3e88-82a3-49b3-abfe-2759d1b27c78",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "材质",
                    "id" : "4e78ffff-f49e-4b11-ab51-f3c023c7cdd4",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "材质",
                        "id" : "f64be69f-5833-4330-af60-10337a52ffab",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 2000,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial",
                        "originalId" : "f64be69f-5833-4330-af60-10337a52ffab",
                        "label" : "momMaterial",
                        "code" : "MomMaterial",
                        "bindingPath" : "momMaterial.momMaterial",
                        "bindingField" : "momMaterial"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "主键",
                        "id" : "3f526332-1dba-4e56-85f1-cdafe5fedd80",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_ID",
                        "originalId" : "3f526332-1dba-4e56-85f1-cdafe5fedd80",
                        "label" : "momMaterial_ID",
                        "code" : "ID",
                        "bindingPath" : "momMaterial.momMaterial_ID",
                        "bindingField" : "momMaterial_MomMaterial_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "材料分类",
                        "id" : "116cc30e-ebd1-4d59-bee7-8d14faffcd78",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_MomMaterialPage",
                        "originalId" : "116cc30e-ebd1-4d59-bee7-8d14faffcd78",
                        "label" : "momMaterial_MomMaterialPage",
                        "code" : "MomMaterialPage",
                        "bindingPath" : "momMaterial.momMaterial_MomMaterialPage",
                        "bindingField" : "momMaterial_MomMaterial_MomMaterialPage"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "require" : false,
                        "name" : "材料类型",
                        "id" : "f1268c22-274c-4586-a550-1263d201f88e",
                        "type" : {
                          "$type" : "EnumType",
                          "displayName" : "枚举",
                          "name" : "Enum",
                          "valueType" : {
                            "$type" : "StringType",
                            "displayName" : "字符串",
                            "length" : 255,
                            "name" : "String"
                          },
                          "enumValues" : [ {
                            "name" : "合金钢",
                            "value" : "0"
                          }, {
                            "name" : "非合金钢",
                            "value" : "1"
                          } ]
                        },
                        "path" : "MomMaterial.MomMaterial_MomMaterialType",
                        "originalId" : "f1268c22-274c-4586-a550-1263d201f88e",
                        "label" : "momMaterial_MomMaterialType",
                        "code" : "MomMaterialType",
                        "bindingPath" : "momMaterial.momMaterial_MomMaterialType",
                        "bindingField" : "momMaterial_MomMaterial_MomMaterialType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "材质",
                        "id" : "36dac535-fcb1-4350-82c4-5d07f84ad08d",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_MomMaterialQuality",
                        "originalId" : "36dac535-fcb1-4350-82c4-5d07f84ad08d",
                        "label" : "momMaterial_MomMaterialQuality",
                        "code" : "MomMaterialQuality",
                        "bindingPath" : "momMaterial.momMaterial_MomMaterialQuality",
                        "bindingField" : "momMaterial_MomMaterial_MomMaterialQuality"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "所属车间",
                        "id" : "f3491c67-2acf-4b81-8f26-49695b56d5bf",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_MomWorkshop",
                        "originalId" : "f3491c67-2acf-4b81-8f26-49695b56d5bf",
                        "label" : "momMaterial_MomWorkshop",
                        "code" : "MomWorkshop",
                        "bindingPath" : "momMaterial.momMaterial_MomWorkshop",
                        "bindingField" : "momMaterial_MomMaterial_MomWorkshop"
                      } ],
                      "primary" : "momMaterial",
                      "entities" : [ ],
                      "displayName" : "材质管理",
                      "name" : "DGMOMGLHQYCZGLF64b"
                    },
                    "path" : "MomMaterial",
                    "originalId" : "4e78ffff-f49e-4b11-ab51-f3c023c7cdd4",
                    "label" : "momMaterial",
                    "code" : "MomMaterial",
                    "bindingPath" : "momMaterial",
                    "bindingField" : "momMaterial"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "外径上限",
                    "id" : "cdea0551-4433-4203-8adf-a1f42a3bd609",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDiameterUpper",
                    "originalId" : "cdea0551-4433-4203-8adf-a1f42a3bd609",
                    "label" : "momDiameterUpper",
                    "code" : "MomDiameterUpper",
                    "bindingPath" : "momDiameterUpper",
                    "bindingField" : "momDiameterUpper"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "外径下限",
                    "id" : "80f9f3ed-df22-425a-894c-362aed991709",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDiameterLower",
                    "originalId" : "80f9f3ed-df22-425a-894c-362aed991709",
                    "label" : "momDiameterLower",
                    "code" : "MomDiameterLower",
                    "bindingPath" : "momDiameterLower",
                    "bindingField" : "momDiameterLower"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "壁厚上限",
                    "id" : "56c9a55e-2d34-4010-87bc-209acc5a2036",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomWallThicknessUpper",
                    "originalId" : "56c9a55e-2d34-4010-87bc-209acc5a2036",
                    "label" : "momWallThicknessUpper",
                    "code" : "MomWallThicknessUpper",
                    "bindingPath" : "momWallThicknessUpper",
                    "bindingField" : "momWallThicknessUpper"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "壁厚下限",
                    "id" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomWallThicknessLower",
                    "originalId" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e",
                    "label" : "momWallThicknessLower",
                    "code" : "MomWallThicknessLower",
                    "bindingPath" : "momWallThicknessLower",
                    "bindingField" : "momWallThicknessLower"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "修正系数",
                    "id" : "cb3cd05f-d981-4a23-956d-16e5127b2c86",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomCorrectionFactor",
                    "originalId" : "cb3cd05f-d981-4a23-956d-16e5127b2c86",
                    "label" : "momCorrectionFactor",
                    "code" : "MomCorrectionFactor",
                    "bindingPath" : "momCorrectionFactor",
                    "bindingField" : "momCorrectionFactor"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "材质明文",
                    "id" : "8b871d12-c9d6-491a-bd1a-6b8e1f2d2126",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "MomMaterialMW",
                    "originalId" : "8b871d12-c9d6-491a-bd1a-6b8e1f2d2126",
                    "label" : "momMaterialMW",
                    "code" : "MomMaterialMW",
                    "bindingPath" : "momMaterialMW",
                    "bindingField" : "momMaterialMW"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "排产基础数据维护明细",
                  "name" : "DGMOMGLSYMPCJCSJWHMX"
                },
                "label" : "dgmomglsympcjcsjwhmxs",
                "code" : "DGMOMGLSYMPCJCSJWHMX"
              } ],
              "displayName" : "排产基础数据维护",
              "name" : "DGMOMGLSYMPCJCSJWH"
            },
            "label" : "dgmomglsympcjcsjwhs",
            "code" : "DGMOMGLSYMPCJCSJWH"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "PCSJWH_frm",
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/PCSJWH_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "PCSJWH_state_machine",
          "name" : "排产数据维护_frm",
          "uri" : "35d7e72f-f3e0-4144-88e7-475f173991fe",
          "code" : "PCSJWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "排产基础数据维护",
          "fields" : [ ],
          "stateMachine" : "PCSJWH_state_machine",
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
              "value" : "{DATA~/#{basic-form-component}/id}",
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
            "id" : "9e22e9fa-3d4b-4698-826f-503478ebc1ec",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "排产基础数据维护",
          "fields" : [ {
            "type" : "Form",
            "id" : "4b43e657-24f1-428e-b182-b7d80dddd6fc",
            "fieldName" : "momPartType_MomPartType_MomPartType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momPartType_MomPartType_MomPartType",
                  "displayName" : "部件类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momPartType",
                "displayType" : "List",
                "mapFields" : "{'id':'momPartType.momPartType','momPartType':'momPartType.momPartType_MomPartType'}",
                "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3"
              },
              "name" : "部件类型",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "5eadaf40-d323-4355-b1ff-2cfbbcfa18bc",
            "fieldName" : "momProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9ce4cbdd-b012-4808-962c-c2c154de2b31",
            "fieldName" : "momProductTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "生产时间",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "964482b4-518d-411e-a78b-c7a613fa4f92",
            "fieldName" : "momStartProcess_MomStartProcess_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momStartProcess_MomStartProcess_MomProcessName",
                  "displayName" : "标准工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momProcessName",
                "displayType" : "List",
                "mapFields" : "{'id':'momStartProcess.momStartProcess','momProcessName':'momStartProcess.momStartProcess_MomProcessName'}",
                "helpId" : "7df7cd69-3e3c-4471-ab64-d90aca768141"
              },
              "name" : "开始工序",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "b4c6b216-26ac-4d87-a792-3abb52b7d26e",
            "fieldName" : "momEndProcess_MomEndProcess_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momEndProcess_MomEndProcess_MomProcessName",
                  "displayName" : "标准工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momProcessName",
                "displayType" : "List",
                "mapFields" : "{'id':'momEndProcess.momEndProcess','momProcessName':'momEndProcess.momEndProcess_MomProcessName'}",
                "helpId" : "7df7cd69-3e3c-4471-ab64-d90aca768141"
              },
              "name" : "结束工序",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "a6911a83-dde5-443d-8547-e0e7166d6595",
            "fieldName" : "momWorkShopId_MomWorkShopId_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momWorkShopId_MomWorkShopId_MomFactoryName",
                  "displayName" : "所属工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWorkShopId.momWorkShopId','momFactoryName':'momWorkShopId.momWorkShopId_MomFactoryName'}",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287"
              },
              "name" : "所属工厂",
              "require" : true,
              "readonly" : false
            },
            "valueChanged" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged"
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1373e231-a731-4246-bf90-125cc8bdea56",
            "code" : "momPartTypeMomPartTypeMomPartTypeLookupPicking",
            "name" : "部件类型帮助前事件",
            "params" : [ {
              "name" : "gcId",
              "shownName" : "gcId",
              "value" : "{DATA~/#{root-component}/momWorkShopId/momWorkShopId}"
            } ],
            "handlerName" : "momPartTypeMomPartTypeMomPartTypeLookupPicking",
            "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "2da13b21-2a64-4983-b0ef-a8caef82d0b5",
            "code" : "momStartProcessMomStartProcessMomProcessNameLookupPicking",
            "name" : "开始工序帮助前事件",
            "params" : [ {
              "name" : "gcId",
              "shownName" : "gcId",
              "value" : "{DATA~/#{root-component}/momWorkShopId/momWorkShopId}"
            } ],
            "handlerName" : "momStartProcessMomStartProcessMomProcessNameLookupPicking",
            "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "657bfdb1-e8ff-4ed8-915b-3f7130651e84",
            "code" : "momEndProcessMomEndProcessMomProcessNameLookupPicking",
            "name" : "结束工序帮助前事件",
            "params" : [ {
              "name" : "gcId",
              "shownName" : "gcId",
              "value" : "{DATA~/#{root-component}/momWorkShopId/momWorkShopId}"
            } ],
            "handlerName" : "momEndProcessMomEndProcessMomProcessNameLookupPicking",
            "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "47161c30-de2d-40e5-8052-df8743fccf21",
            "code" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged",
            "name" : "所属工厂绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged",
            "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "201c7338-770f-438c-8e68-daa13a49a10e",
            "code" : "momPartTypeMomPartTypeMomPartTypeFieldValueChanged",
            "name" : "部件类型绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momPartTypeMomPartTypeMomPartTypeFieldValueChanged",
            "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglsympcjcsjwhmx-component-viewmodel",
          "code" : "dgmomglsympcjcsjwhmx-component-viewmodel",
          "name" : "排产基础数据维护明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "36dac535-fcb1-4350-82c4-5d07f84ad08d",
            "fieldName" : "momMaterial_MomMaterial_MomMaterialQuality",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWHMX.momMaterial_MomMaterial_MomMaterialQuality",
                  "displayName" : "材质管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momMaterialQuality",
                "displayType" : "List",
                "mapFields" : "{'id':'momMaterial.momMaterial','momMaterialQuality':'momMaterialMW,momMaterial.momMaterial_MomMaterialQuality'}",
                "helpId" : "19552d86-845d-41b7-8805-8e15a1d55f1e"
              },
              "name" : "材质",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "cdea0551-4433-4203-8adf-a1f42a3bd609",
            "fieldName" : "momDiameterUpper",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "80f9f3ed-df22-425a-894c-362aed991709",
            "fieldName" : "momDiameterLower",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "56c9a55e-2d34-4010-87bc-209acc5a2036",
            "fieldName" : "momWallThicknessUpper",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e",
            "fieldName" : "momWallThicknessLower",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "cb3cd05f-d981-4a23-956d-16e5127b2c86",
            "fieldName" : "momCorrectionFactor",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglsympcjcsjwhmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "b983a820-ea02-4aea-ace5-43778537eeca",
            "code" : "dgmomglsympcjcsjwhmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "68a3b968-ac26-4cfe-8979-d70442797c76",
            "code" : "dgmomglsympcjcsjwhmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglsympcjcsjwhmx-component}/dgmomglsympcjcsjwhmxs/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4bb36b81-50e9-4c56-9582-231eb9d315a7",
            "code" : "momMaterialMomMaterialMomMaterialQualityLookupPicking",
            "name" : "材质帮助前事件",
            "params" : [ ],
            "handlerName" : "momMaterialMomMaterialMomMaterialQualityLookupPicking",
            "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b8b44496-7b2f-4eef-8248-a969ec5d139f",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomglsympcjcsjwhmx-component}/ids}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglsympcjcsjwhmx-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'排产数据维护'}}</h4><div class=\"f-title-pagination\"><span class=\"f-icon f-icon-arrow-w\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem1()\"></span><span class=\"f-icon f-icon-arrow-e\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem2()\"></span></div>"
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
                    "modalConfig" : null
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
                      "selected" : "dgmomglsympcjcsjwhmx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglsympcjcsjwhmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "修正系数",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglsympcjcsjwhmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglsympcjcsjwhmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglsympcjcsjwhmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglsympcjcsjwhmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglsympcjcsjwhmx-component-viewmodel.dgmomglsympcjcsjwhmxAddItem1"
                          }, {
                            "id" : "dgmomglsympcjcsjwhmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglsympcjcsjwhmx-component-viewmodel.rootviewmodelbatchDelete1"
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
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "dgmomglsympcjcsjwhmx-tab-page"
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
                "id" : "momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "所属工厂",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkShopId_MomWorkShopId_MomFactoryName",
                  "field" : "a6911a83-dde5-443d-8547-e0e7166d6595",
                  "fullPath" : "MomWorkShopId.MomWorkShopId_MomFactoryName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momWorkShopId_MomWorkShopId_MomFactoryName",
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
                "mapFields" : "{'id':'momWorkShopId.momWorkShopId','momFactoryName':'momWorkShopId.momWorkShopId_MomFactoryName'}",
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
                "path" : "momWorkShopId.momWorkShopId_MomFactoryName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                "fieldValueChanged" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged"
              }, {
                "id" : "momPartType_MomPartType_MomPartType_4b43e657_80zp",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "部件类型",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartType_MomPartType_MomPartType",
                  "field" : "4b43e657-24f1-428e-b182-b7d80dddd6fc",
                  "fullPath" : "MomPartType.MomPartType_MomPartType"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momPartType_MomPartType_MomPartType",
                  "displayName" : "部件类型帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momPartType",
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
                "mapFields" : "{'id':'momPartType.momPartType','momPartType':'momPartType.momPartType_MomPartType'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momPartTypeMomPartTypeMomPartTypeLookupPicking",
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
                "path" : "momPartType.momPartType_MomPartType",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momProcessName_5eadaf40_yftr",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "工序名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessName",
                  "field" : "5eadaf40-d323-4355-b1ff-2cfbbcfa18bc",
                  "fullPath" : "MomProcessName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "path" : "momProcessName",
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
                "id" : "momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "开始工序",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momStartProcess_MomStartProcess_MomProcessName",
                  "field" : "964482b4-518d-411e-a78b-c7a613fa4f92",
                  "fullPath" : "MomStartProcess.MomStartProcess_MomProcessName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momStartProcess_MomStartProcess_MomProcessName",
                  "displayName" : "标准工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momProcessName",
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
                "mapFields" : "{'id':'momStartProcess.momStartProcess','momProcessName':'momStartProcess.momStartProcess_MomProcessName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 255,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momStartProcessMomStartProcessMomProcessNameLookupPicking",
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
                "path" : "momStartProcess.momStartProcess_MomProcessName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "7df7cd69-3e3c-4471-ab64-d90aca768141",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "结束工序",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEndProcess_MomEndProcess_MomProcessName",
                  "field" : "b4c6b216-26ac-4d87-a792-3abb52b7d26e",
                  "fullPath" : "MomEndProcess.MomEndProcess_MomProcessName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPCJCSJWH.momEndProcess_MomEndProcess_MomProcessName",
                  "displayName" : "标准工序帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momProcessName",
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
                "mapFields" : "{'id':'momEndProcess.momEndProcess','momProcessName':'momEndProcess.momEndProcess_MomProcessName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 255,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momEndProcessMomEndProcessMomProcessNameLookupPicking",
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
                "path" : "momEndProcess.momEndProcess_MomProcessName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "7df7cd69-3e3c-4471-ab64-d90aca768141",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momProductTime_9ce4cbdd_lwu5",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "生产时间",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductTime",
                  "field" : "9ce4cbdd-b012-4808-962c-c2c154de2b31",
                  "fullPath" : "MomProductTime"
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
                "path" : "momProductTime",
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
                "isRTControl" : false,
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
          "id" : "dgmomglsympcjcsjwhmx-component",
          "type" : "Component",
          "viewModel" : "dgmomglsympcjcsjwhmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglsympcjcsjwhmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglsympcjcsjwhmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglsympcjcsjwhmxs",
              "fields" : [ {
                "id" : "momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "captionTemplate" : null,
                "dataField" : "momMaterial.momMaterial_MomMaterialQuality",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterial_MomMaterial_MomMaterialQuality",
                  "field" : "36dac535-fcb1-4350-82c4-5d07f84ad08d",
                  "fullPath" : "MomMaterial.MomMaterial_MomMaterialQuality"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 250
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "材质",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterial_MomMaterial_MomMaterialQuality",
                    "field" : "36dac535-fcb1-4350-82c4-5d07f84ad08d",
                    "fullPath" : "MomMaterial.MomMaterial_MomMaterialQuality"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLSYMPCJCSJWHMX.momMaterial_MomMaterial_MomMaterialQuality",
                    "displayName" : "材质管理帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialQuality",
                  "valueField" : "id",
                  "displayType" : "List",
                  "multiSelect" : true,
                  "pageList" : "10,20,30,50",
                  "pageSize" : 20,
                  "pageIndex" : null,
                  "pagination" : null,
                  "dialogTitle" : "",
                  "showMaxButton" : null,
                  "showCloseButton" : null,
                  "resizable" : null,
                  "buttonAlign" : null,
                  "mapFields" : "{'id':'momMaterial.momMaterial','momMaterialQuality':'momMaterialMW,momMaterial.momMaterial_MomMaterialQuality'}",
                  "lookupStyle" : "popup",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 255,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : "momMaterialMomMaterialMomMaterialQualityLookupPicking",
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
                  "path" : "momMaterial.momMaterial_MomMaterialQuality",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "19552d86-845d-41b7-8805-8e15a1d55f1e",
                  "readonly" : false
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
                "id" : "momDiameterUpper_cdea0551_gebr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径上限",
                "captionTemplate" : null,
                "dataField" : "momDiameterUpper",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameterUpper",
                  "field" : "cdea0551-4433-4203-8adf-a1f42a3bd609",
                  "fullPath" : "MomDiameterUpper"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDiameterUpper_cdea0551_a04s",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "外径上限",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDiameterUpper",
                    "field" : "cdea0551-4433-4203-8adf-a1f42a3bd609"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momDiameterUpper",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                  "precision" : 2,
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
                "id" : "momDiameterLower_80f9f3ed_rq3s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径下限",
                "captionTemplate" : null,
                "dataField" : "momDiameterLower",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameterLower",
                  "field" : "80f9f3ed-df22-425a-894c-362aed991709",
                  "fullPath" : "MomDiameterLower"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDiameterLower_80f9f3ed_3aaf",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "外径下限",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDiameterLower",
                    "field" : "80f9f3ed-df22-425a-894c-362aed991709"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momDiameterLower",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                  "precision" : 2,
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
                "id" : "momWallThicknessUpper_56c9a55e_2hrc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚上限",
                "captionTemplate" : null,
                "dataField" : "momWallThicknessUpper",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWallThicknessUpper",
                  "field" : "56c9a55e-2d34-4010-87bc-209acc5a2036",
                  "fullPath" : "MomWallThicknessUpper"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWallThicknessUpper_56c9a55e_gszl",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "壁厚上限",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWallThicknessUpper",
                    "field" : "56c9a55e-2d34-4010-87bc-209acc5a2036"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momWallThicknessUpper",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                  "precision" : 2,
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
                "id" : "momWallThicknessLower_ea4f5298_boyd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚下限",
                "captionTemplate" : null,
                "dataField" : "momWallThicknessLower",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWallThicknessLower",
                  "field" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e",
                  "fullPath" : "MomWallThicknessLower"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWallThicknessLower_ea4f5298_w3p9",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "壁厚下限",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWallThicknessLower",
                    "field" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momWallThicknessLower",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                  "precision" : 2,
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
                "id" : "momCorrectionFactor_cb3cd05f_v1oa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "修正系数",
                "captionTemplate" : null,
                "dataField" : "momCorrectionFactor",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCorrectionFactor",
                  "field" : "cb3cd05f-d981-4a23-956d-16e5127b2c86",
                  "fullPath" : "MomCorrectionFactor"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCorrectionFactor_cb3cd05f_vhe3",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "修正系数",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCorrectionFactor",
                    "field" : "cb3cd05f-d981-4a23-956d-16e5127b2c86"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momCorrectionFactor",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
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
                  "precision" : 2,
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
              "appendRow" : "dgmomglsympcjcsjwhmxAddItem1",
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
            "host" : "b983a820-ea02-4aea-ace5-43778537eeca",
            "handler" : "AddItem"
          }, {
            "host" : "68a3b968-ac26-4cfe-8979-d70442797c76",
            "handler" : "RemoveItem"
          }, {
            "host" : "9e22e9fa-3d4b-4698-826f-503478ebc1ec",
            "handler" : "SaveAndClose"
          }, {
            "host" : "b8b44496-7b2f-4eef-8248-a969ec5d139f",
            "handler" : "batchDelete"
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
          "id" : "035aadae-54f0-4490-a82f-90291879e796",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "PCSJWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "1373e231-a731-4246-bf90-125cc8bdea56",
            "handler" : "momPartTypeMomPartTypeMomPartTypeLookupPicking"
          }, {
            "host" : "2da13b21-2a64-4983-b0ef-a8caef82d0b5",
            "handler" : "momStartProcessMomStartProcessMomProcessNameLookupPicking"
          }, {
            "host" : "657bfdb1-e8ff-4ed8-915b-3f7130651e84",
            "handler" : "momEndProcessMomEndProcessMomProcessNameLookupPicking"
          }, {
            "host" : "4bb36b81-50e9-4c56-9582-231eb9d315a7",
            "handler" : "momMaterialMomMaterialMomMaterialQualityLookupPicking"
          }, {
            "host" : "47161c30-de2d-40e5-8052-df8743fccf21",
            "handler" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged"
          }, {
            "host" : "201c7338-770f-438c-8e68-daa13a49a10e",
            "handler" : "momPartTypeMomPartTypeMomPartTypeFieldValueChanged"
          } ],
          "code" : "PCSJWH_frm_Controller",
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
        "expressions" : [ {
          "fieldId" : "cdea0551-4433-4203-8adf-a1f42a3bd609",
          "expression" : [ {
            "id" : "cdea0551-4433-4203-8adf-a1f42a3bd609_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momDiameterUpper<DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momDiameterLower\",\"sexpr\":\"\"}",
            "message" : "外径上限不能小于外径下限！"
          } ]
        }, {
          "fieldId" : "80f9f3ed-df22-425a-894c-362aed991709",
          "expression" : [ {
            "id" : "80f9f3ed-df22-425a-894c-362aed991709_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momDiameterLower>DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momDiameterUpper\",\"sexpr\":\"\"}",
            "message" : "外径下限不能大于外径上限！"
          } ]
        }, {
          "fieldId" : "56c9a55e-2d34-4010-87bc-209acc5a2036",
          "expression" : [ {
            "id" : "56c9a55e-2d34-4010-87bc-209acc5a2036_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momWallThicknessUpper<DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momWallThicknessLower\",\"sexpr\":\"\"}",
            "message" : "壁厚上限不能小于壁厚下限！"
          } ]
        }, {
          "fieldId" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e",
          "expression" : [ {
            "id" : "ea4f5298-b9c2-40fc-b1ef-03eaff72ee2e_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momWallThicknessLower>DGMOMGLSYMPCJCSJWH.dgmomglsympcjcsjwhmxs[0].momWallThicknessUpper\",\"sexpr\":\"\"}",
            "message" : "壁厚下限不能大于壁厚上限！"
          } ]
        } ],
        "metadataId" : "265715ae-d1fa-4256-acae-5a5738f57db2",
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
                "id" : "9e22e9fa-3d4b-4698-826f-503478ebc1ec",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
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
                  "value" : "",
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
                  "value" : "",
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
            "id" : "dgmomglsympcjcsjwhmxAddButton",
            "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympcjcsjwhmx-component",
                "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel"
              },
              "command" : {
                "id" : "b983a820-ea02-4aea-ace5-43778537eeca",
                "label" : "dgmomglsympcjcsjwhmxAddItem1",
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
            "id" : "dgmomglsympcjcsjwhmxRemoveButton",
            "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympcjcsjwhmx-component",
                "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel"
              },
              "command" : {
                "id" : "b8b44496-7b2f-4eef-8248-a969ec5d139f",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomglsympcjcsjwhmx-component}/ids}"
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
            "id" : "momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "47161c30-de2d-40e5-8052-df8743fccf21",
                "label" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged",
                "name" : "所属工厂绑定字段值变化后事件",
                "handlerName" : "momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged",
                "params" : [ ],
                "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "035aadae-54f0-4490-a82f-90291879e796",
                "label" : "PCSJWH_frm_Controller",
                "name" : "排产数据维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momPartType_MomPartType_MomPartType_4b43e657_80zp",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "1373e231-a731-4246-bf90-125cc8bdea56",
                "label" : "momPartTypeMomPartTypeMomPartTypeLookupPicking",
                "name" : "部件类型帮助前事件",
                "handlerName" : "momPartTypeMomPartTypeMomPartTypeLookupPicking",
                "params" : [ {
                  "name" : "gcId",
                  "shownName" : "gcId",
                  "value" : "{DATA~/#{root-component}/momWorkShopId/momWorkShopId}"
                } ],
                "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "035aadae-54f0-4490-a82f-90291879e796",
                "label" : "PCSJWH_frm_Controller",
                "name" : "排产数据维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "2da13b21-2a64-4983-b0ef-a8caef82d0b5",
                "label" : "momStartProcessMomStartProcessMomProcessNameLookupPicking",
                "name" : "开始工序帮助前事件",
                "handlerName" : "momStartProcessMomStartProcessMomProcessNameLookupPicking",
                "params" : [ {
                  "name" : "gcId",
                  "shownName" : "gcId",
                  "value" : "{DATA~/#{root-component}/momWorkShopId/momWorkShopId}"
                } ],
                "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "035aadae-54f0-4490-a82f-90291879e796",
                "label" : "PCSJWH_frm_Controller",
                "name" : "排产数据维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "657bfdb1-e8ff-4ed8-915b-3f7130651e84",
                "label" : "momEndProcessMomEndProcessMomProcessNameLookupPicking",
                "name" : "结束工序帮助前事件",
                "handlerName" : "momEndProcessMomEndProcessMomProcessNameLookupPicking",
                "params" : [ {
                  "name" : "gcId",
                  "shownName" : "gcId",
                  "value" : "{DATA~/#{root-component}/momWorkShopId/momWorkShopId}"
                } ],
                "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "035aadae-54f0-4490-a82f-90291879e796",
                "label" : "PCSJWH_frm_Controller",
                "name" : "排产数据维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf",
            "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympcjcsjwhmx-component",
                "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel"
              },
              "command" : {
                "id" : "4bb36b81-50e9-4c56-9582-231eb9d315a7",
                "label" : "momMaterialMomMaterialMomMaterialQualityLookupPicking",
                "name" : "材质帮助前事件",
                "handlerName" : "momMaterialMomMaterialMomMaterialQualityLookupPicking",
                "params" : [ ],
                "cmpId" : "035aadae-54f0-4490-a82f-90291879e796",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "035aadae-54f0-4490-a82f-90291879e796",
                "label" : "PCSJWH_frm_Controller",
                "name" : "排产数据维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomglsympcjcsjwhmx",
            "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympcjcsjwhmx-component",
                "viewModelId" : "dgmomglsympcjcsjwhmx-component-viewmodel"
              },
              "command" : {
                "id" : "b983a820-ea02-4aea-ace5-43778537eeca",
                "label" : "dgmomglsympcjcsjwhmxAddItem1",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}