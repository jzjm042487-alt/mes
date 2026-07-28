{
  "Header" : {
    "Code" : "PCJCSJWHList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "排产基础数据维护列表",
    "FileName" : "PCJCSJWHList.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "ef759777-7dcc-439a-9134-b12f1032f254",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "df043d12-1962-49d8-969b-312237f0c9a5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "PCJCSJWHList.frm",
      "Name" : "PCJCSJWHList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "ef759777-7dcc-439a-9134-b12f1032f254",
    "Contents" : {
      "module" : {
        "id" : "PCJCSJWHList",
        "code" : "PCJCSJWHList",
        "name" : "排产基础数据维护列表",
        "caption" : "排产基础数据维护列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-03-26T03:34:36.579Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "947b83c5-f637-45b3-8e67-90001e34f942",
          "eapiCode" : "PCJCSJWHList_frm",
          "eapiName" : "排产基础数据维护列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "排产基础数据维护列表_frm",
          "id" : "a3cef4f7-f9f5-4938-868b-1a37db6cdcb5",
          "variables" : [ ],
          "entities" : [ {
            "name" : "排产基础数据维护",
            "id" : "120c5074-5982-4db6-b6a7-615912b90106",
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
                "id" : "c7cd3e34-658e-413f-9dfe-0cbb46bf8011",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "originalId" : "c7cd3e34-658e-413f-9dfe-0cbb46bf8011",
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
                "id" : "3313b9e4-0123-4833-b41d-c5c8139772d3",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "originalId" : "3313b9e4-0123-4833-b41d-c5c8139772d3",
                "label" : "version",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "f9ea74b8-9d83-4665-8645-fb134535caef",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateF9ea",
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
                    "id" : "f9ea74b8-0101-468f-ae3f-40c76c0f06b0",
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
                "originalId" : "f9ea74b8-9d83-4665-8645-fb134535caef",
                "label" : "billStatus",
                "code" : "BillStatus",
                "bindingPath" : "billStatus",
                "bindingField" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "d06d3e15-9e6d-43b3-8f27-0dc37fabe23f",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceD06D",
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
                    "id" : "d06d3e15-ad8f-4da3-a430-c8a7f2162135",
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
                "originalId" : "d06d3e15-9e6d-43b3-8f27-0dc37fabe23f",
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
                "id" : "b016a031-6a50-459a-8f74-b977c7bdf71f",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "originalId" : "b016a031-6a50-459a-8f74-b977c7bdf71f",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "62f5b757-2109-4902-a509-8174731575c1",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo62f5",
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
                    "id" : "62f5b757-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "62f5b757-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "62f5b757-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "62f5b757-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "62f5b757-2109-4902-a509-8174731575c1",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "ComplexField",
                "name" : "部件类型",
                "id" : "6a744020-6eaf-481e-b262-a7d211ac715a",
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
                    "id" : "c3fed1bd-4015-49ca-824f-f17f9b081fc7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType_ID",
                    "originalId" : "c3fed1bd-4015-49ca-824f-f17f9b081fc7",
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
                    "id" : "60f65778-4598-4a87-96ff-e37fd97b991b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType_MomPartType",
                    "originalId" : "60f65778-4598-4a87-96ff-e37fd97b991b",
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
                    "id" : "9032648a-20b9-48e1-817c-dadde78e80de",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomPartType.MomPartType_MomWorkshop",
                    "originalId" : "9032648a-20b9-48e1-817c-dadde78e80de",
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
                "originalId" : "6a744020-6eaf-481e-b262-a7d211ac715a",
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
                "id" : "0c6445fc-e713-4b19-8106-6f90104092ce",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomProcessName",
                "originalId" : "0c6445fc-e713-4b19-8106-6f90104092ce",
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
                "id" : "fbef5d6d-8744-4b0c-9413-3c4ddec1da6c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomProductTime",
                "originalId" : "fbef5d6d-8744-4b0c-9413-3c4ddec1da6c",
                "label" : "momProductTime",
                "code" : "MomProductTime",
                "bindingPath" : "momProductTime",
                "bindingField" : "momProductTime"
              }, {
                "$type" : "ComplexField",
                "name" : "开始工序",
                "id" : "042e6a80-9235-4918-acb7-3aa30fcc1ace",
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
                    "id" : "8a826db6-3d5f-4f64-9d5f-6346f50f2389",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess_ID",
                    "originalId" : "8a826db6-3d5f-4f64-9d5f-6346f50f2389",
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
                    "id" : "31be11bf-2f89-419f-b21f-57394f88dfe2",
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
                    "originalId" : "31be11bf-2f89-419f-b21f-57394f88dfe2",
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
                    "id" : "3ef8f13a-1104-40f8-9acb-5b62dc8f6b67",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessCode",
                    "originalId" : "3ef8f13a-1104-40f8-9acb-5b62dc8f6b67",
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
                    "id" : "75a08f56-fcd1-4aa0-ade3-b9da37a354ce",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessName",
                    "originalId" : "75a08f56-fcd1-4aa0-ade3-b9da37a354ce",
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
                    "id" : "d400818c-f366-4ed1-81b9-2803df1ddeab",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomStartProcess.MomStartProcess_MomProcessContent",
                    "originalId" : "d400818c-f366-4ed1-81b9-2803df1ddeab",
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
                "originalId" : "042e6a80-9235-4918-acb7-3aa30fcc1ace",
                "label" : "momStartProcess",
                "code" : "MomStartProcess",
                "bindingPath" : "momStartProcess",
                "bindingField" : "momStartProcess"
              }, {
                "$type" : "ComplexField",
                "name" : "结束工序",
                "id" : "3b46d6fc-4bed-4d12-a7bf-86ca1ca72986",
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
                    "id" : "422c3dd0-a918-4345-bae4-305217a12602",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_ID",
                    "originalId" : "422c3dd0-a918-4345-bae4-305217a12602",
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
                    "id" : "e8c4e642-d5ff-48ce-8fa1-11c9c1b67133",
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
                    "originalId" : "e8c4e642-d5ff-48ce-8fa1-11c9c1b67133",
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
                    "id" : "857236d8-9d72-4097-be4f-503a803dbf8f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessCode",
                    "originalId" : "857236d8-9d72-4097-be4f-503a803dbf8f",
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
                    "id" : "70b12c8f-e0a9-4e81-8fd2-65f8049277b5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessName",
                    "originalId" : "70b12c8f-e0a9-4e81-8fd2-65f8049277b5",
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
                    "id" : "8a124421-c5d9-430e-95fb-c1aa71cfab4d",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomProcessContent",
                    "originalId" : "8a124421-c5d9-430e-95fb-c1aa71cfab4d",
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
                    "id" : "d6723da9-4e3a-4eef-b561-e750b48fc6db",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomEndProcess.MomEndProcess_MomAffiliatedFactory",
                    "originalId" : "d6723da9-4e3a-4eef-b561-e750b48fc6db",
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
                "originalId" : "3b46d6fc-4bed-4d12-a7bf-86ca1ca72986",
                "label" : "momEndProcess",
                "code" : "MomEndProcess",
                "bindingPath" : "momEndProcess",
                "bindingField" : "momEndProcess"
              }, {
                "$type" : "ComplexField",
                "name" : "车间ID",
                "id" : "36881cb3-0a08-4ac8-9778-5171145da255",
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
                    "id" : "40eae310-66ba-49a4-b812-551a3dd7a9a6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_ID",
                    "originalId" : "40eae310-66ba-49a4-b812-551a3dd7a9a6",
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
                    "id" : "dff1b308-ab7a-4c52-af6e-d62ada011eee",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryName",
                    "originalId" : "dff1b308-ab7a-4c52-af6e-d62ada011eee",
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
                    "id" : "708d27a2-ebc6-468f-9417-403033d990a3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryShortName",
                    "originalId" : "708d27a2-ebc6-468f-9417-403033d990a3",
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
                    "id" : "6e21071f-36f1-4c84-967a-4cdf97ca02fb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWorkShopId.MomWorkShopId_MomFactoryType",
                    "originalId" : "6e21071f-36f1-4c84-967a-4cdf97ca02fb",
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
                "originalId" : "36881cb3-0a08-4ac8-9778-5171145da255",
                "label" : "momWorkShopId",
                "code" : "MomWorkShopId",
                "bindingPath" : "momWorkShopId",
                "bindingField" : "momWorkShopId"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "排产基础数据维护明细",
                "id" : "e53a65b7-0fba-45e8-bfb2-33b57a4ad242",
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
                    "id" : "1f3e6228-3b49-4a2e-84a5-ad4d39483316",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "originalId" : "1f3e6228-3b49-4a2e-84a5-ad4d39483316",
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
                    "id" : "1f288008-2534-4c18-a9ed-f232f2391107",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "originalId" : "1f288008-2534-4c18-a9ed-f232f2391107",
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
                    "id" : "4db58f51-d6bd-4ea0-85cf-a71c375fb7c6",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "originalId" : "4db58f51-d6bd-4ea0-85cf-a71c375fb7c6",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "757c5ff9-8be5-485a-b8cc-23d68281dbef",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo757c",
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
                        "id" : "757c5ff9-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "757c5ff9-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "757c5ff9-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "757c5ff9-495b-4f29-a8fa-30644dd72fe6",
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
                    "originalId" : "757c5ff9-8be5-485a-b8cc-23d68281dbef",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "材质",
                    "id" : "e33617de-6e1b-49b3-9424-fa885d3ef7cf",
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
                          "length" : 36,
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
                        "id" : "c2b92e89-9a1e-4c67-bd1c-d7e3800aa1c0",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_ID",
                        "originalId" : "c2b92e89-9a1e-4c67-bd1c-d7e3800aa1c0",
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
                        "id" : "86a18558-fb55-4472-b3e7-6bfa0718480f",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_MomMaterialPage",
                        "originalId" : "86a18558-fb55-4472-b3e7-6bfa0718480f",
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
                        "id" : "9742f2ad-68b4-4d30-9f14-df09fb43932f",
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
                        "originalId" : "9742f2ad-68b4-4d30-9f14-df09fb43932f",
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
                        "id" : "b5a09b11-755f-447e-8a41-49d2f044d6d5",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_MomMaterialQuality",
                        "originalId" : "b5a09b11-755f-447e-8a41-49d2f044d6d5",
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
                        "id" : "b55e89c4-593f-4406-8396-8c96d352b297",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomMaterial.MomMaterial_MomWorkshop",
                        "originalId" : "b55e89c4-593f-4406-8396-8c96d352b297",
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
                    "originalId" : "e33617de-6e1b-49b3-9424-fa885d3ef7cf",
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
                    "id" : "5bf7bbcb-83ef-4008-a932-4b27ca7d5c51",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDiameterUpper",
                    "originalId" : "5bf7bbcb-83ef-4008-a932-4b27ca7d5c51",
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
                    "id" : "81a72d18-dc2a-4835-ab2e-87bbd61844b6",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDiameterLower",
                    "originalId" : "81a72d18-dc2a-4835-ab2e-87bbd61844b6",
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
                    "id" : "ac38de09-a8ea-4a0b-8e11-4c58f5bbf2c2",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomWallThicknessUpper",
                    "originalId" : "ac38de09-a8ea-4a0b-8e11-4c58f5bbf2c2",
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
                    "id" : "0adedf3a-8f4b-4a68-8c57-8e1f25d6b2d3",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomWallThicknessLower",
                    "originalId" : "0adedf3a-8f4b-4a68-8c57-8e1f25d6b2d3",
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
                    "id" : "31d502bb-8f2a-4b37-b228-e06c2c750f45",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomCorrectionFactor",
                    "originalId" : "31d502bb-8f2a-4b37-b228-e06c2c750f45",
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
                    "id" : "72fe7621-c4f8-4333-9925-2d256d24106b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "MomMaterialMW",
                    "originalId" : "72fe7621-c4f8-4333-9925-2d256d24106b",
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
          "code" : "PCJCSJWHList_frm",
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/PCJCSJWHList_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "排产基础数据维护",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "8f18e020-a58a-4c83-a58e-6623c9954582",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"排产数据维护\",\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\"}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_3678"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b7d7e6da-be45-4910-bda7-9d4b123006cc",
            "code" : "rootviewmodelRemove1",
            "name" : "删除子表数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{root-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "删除成功",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "84e20d26-bc23-40e0-9ee3-5268b9225dfa",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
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
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5f2add09-b8ef-446c-988b-bf7e74f0720f",
            "code" : "rootviewmodelRemove2",
            "name" : "删除子表数据2",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "删除成功",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "9af6c934-034c-466a-adc0-354510cd760f",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "rootRefresh1"
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : ""
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "删除成功"
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ed30a7ec-9cd3-4861-b4c9-39beabc22c11",
            "code" : "rootRefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "rootRefresh1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          }, {
            "id" : "46957d41-2705-405d-8856-c96f97e80627",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_3678"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "排产基础数据维护",
          "fields" : [ {
            "type" : "Form",
            "id" : "62f5b757-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "62f5b757-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "62f5b757-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "62f5b757-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "60f65778-4598-4a87-96ff-e37fd97b991b",
            "fieldName" : "momPartType_MomPartType_MomPartType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0c6445fc-e713-4b19-8106-6f90104092ce",
            "fieldName" : "momProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "fbef5d6d-8744-4b0c-9413-3c4ddec1da6c",
            "fieldName" : "momProductTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "75a08f56-fcd1-4aa0-ade3-b9da37a354ce",
            "fieldName" : "momStartProcess_MomStartProcess_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "70b12c8f-e0a9-4e81-8fd2-65f8049277b5",
            "fieldName" : "momEndProcess_MomEndProcess_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dff1b308-ab7a-4c52-af6e-d62ada011eee",
            "fieldName" : "momWorkShopId_MomWorkShopId_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "commands" : [ {
            "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "code" : "LoadNavList1",
            "name" : "加载导航列表数据",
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
              "value" : "{DATA~/#{left-data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "#{right-data-grid-component}",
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
              "value" : "#{left-data-grid-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "bf3926e5-bba7-42d3-8b53-1b5704274a6d",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rootviewmodelFilter1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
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
          "name" : "排产基础数据维护明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "757c5ff9-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "757c5ff9-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "757c5ff9-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "757c5ff9-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5bf7bbcb-83ef-4008-a932-4b27ca7d5c51",
            "fieldName" : "momDiameterUpper",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "81a72d18-dc2a-4835-ab2e-87bbd61844b6",
            "fieldName" : "momDiameterLower",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ac38de09-a8ea-4a0b-8e11-4c58f5bbf2c2",
            "fieldName" : "momWallThicknessUpper",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0adedf3a-8f4b-4a68-8c57-8e1f25d6b2d3",
            "fieldName" : "momWallThicknessLower",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "31d502bb-8f2a-4b37-b228-e06c2c750f45",
            "fieldName" : "momCorrectionFactor",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "72fe7621-c4f8-4333-9925-2d256d24106b",
            "fieldName" : "momMaterialMW",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "材质"
            }
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglsympcjcsjwhmxs/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "code" : "RouteToAdd1",
            "name" : "在新页签中新增数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "code" : "RouteToEdit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c383dcc6-1270-473a-9b71-78d695788231",
            "code" : "RouteToView1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}"
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/dgmomglsympcjcsjwhmxs",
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
          "onInit" : "",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-navigate f-page-is-grid-grid"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'排产数据'}}</h4>"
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
                    "disable" : false,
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
                    "disable" : false,
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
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
                "id" : "content-splitter",
                "type" : "Splitter",
                "appearance" : {
                  "class" : "f-page-content f-utils-flex-column"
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
                    "id" : "right-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "right-data-grid-component",
                    "visible" : true
                  }, {
                    "id" : "modalcontainer_3678",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "PCSJWH-kpgf-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "PCSJWH-kpgf-component-PCSJWH-root-component"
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
          "id" : "left-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "left-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "LoadNavList1",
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
              "id" : "list-filter-container-xnsq",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-xnsq",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "0c6445fc-e713-4b19-8106-6f90104092ce",
                  "labelCode" : "MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "0c6445fc-e713-4b19-8106-6f90104092ce",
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
                  "id" : "60f65778-4598-4a87-96ff-e37fd97b991b",
                  "labelCode" : "MomPartType.MomPartType_MomPartType",
                  "code" : "MomPartType",
                  "name" : "部件类型",
                  "control" : {
                    "id" : "60f65778-4598-4a87-96ff-e37fd97b991b",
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
                  "id" : "75a08f56-fcd1-4aa0-ade3-b9da37a354ce",
                  "labelCode" : "MomStartProcess.MomStartProcess_MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "开始工序",
                  "control" : {
                    "id" : "75a08f56-fcd1-4aa0-ade3-b9da37a354ce",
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
                  "id" : "70b12c8f-e0a9-4e81-8fd2-65f8049277b5",
                  "labelCode" : "MomEndProcess.MomEndProcess_MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "结束工序",
                  "control" : {
                    "id" : "70b12c8f-e0a9-4e81-8fd2-65f8049277b5",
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
                  "id" : "dff1b308-ab7a-4c52-af6e-d62ada011eee",
                  "labelCode" : "MomWorkShopId.MomWorkShopId_MomFactoryName",
                  "code" : "MomFactoryName",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "dff1b308-ab7a-4c52-af6e-d62ada011eee",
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
              "isLikeCardContainer" : false
            }, {
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglsympcjcsjwhs",
              "fields" : [ {
                "id" : "momWorkShopId_MomWorkShopId_MomFactoryName_dff1b308_8c3u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工厂名称",
                "captionTemplate" : null,
                "dataField" : "momWorkShopId.momWorkShopId_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkShopId_MomWorkShopId_MomFactoryName",
                  "field" : "dff1b308-ab7a-4c52-af6e-d62ada011eee",
                  "fullPath" : "MomWorkShopId.MomWorkShopId_MomFactoryName"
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
                "id" : "momPartType_MomPartType_MomPartType_60f65778_bskc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件类型",
                "captionTemplate" : null,
                "dataField" : "momPartType.momPartType_MomPartType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartType_MomPartType_MomPartType",
                  "field" : "60f65778-4598-4a87-96ff-e37fd97b991b",
                  "fullPath" : "MomPartType.MomPartType_MomPartType"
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
                "id" : "momStartProcess_MomStartProcess_MomProcessName_75a08f56_lxa6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "momStartProcess.momStartProcess_MomProcessName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momStartProcess_MomStartProcess_MomProcessName",
                  "field" : "75a08f56-fcd1-4aa0-ade3-b9da37a354ce",
                  "fullPath" : "MomStartProcess.MomStartProcess_MomProcessName"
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
                "id" : "momEndProcess_MomEndProcess_MomProcessName_70b12c8f_4z61",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "momEndProcess.momEndProcess_MomProcessName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEndProcess_MomEndProcess_MomProcessName",
                  "field" : "70b12c8f-e0a9-4e81-8fd2-65f8049277b5",
                  "fullPath" : "MomEndProcess.MomEndProcess_MomProcessName"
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
                "id" : "momProcessName_0c6445fc_l5fi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "momProcessName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessName",
                  "field" : "0c6445fc-e713-4b19-8106-6f90104092ce",
                  "fullPath" : "MomProcessName"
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
                "id" : "momProductTime_fbef5d6d_vyxv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生产时间",
                "captionTemplate" : null,
                "dataField" : "momProductTime",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductTime",
                  "field" : "fbef5d6d-8744-4b0c-9413-3c4ddec1da6c",
                  "fullPath" : "MomProductTime"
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
                "id" : "momCreateEdit_CreatedBy_62f5b757_trtp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "62f5b757-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedOn_62f5b757_jlrp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "62f5b757-1961-459e-8e08-c613ea144d1c",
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
                "captionTipStyler" : ""
              }, {
                "id" : "momCreateEdit_LastChangedBy_62f5b757_st38",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "62f5b757-db7d-4441-a911-2d11ca7e8a44",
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
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_LastChangedOn_62f5b757_2j61",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "62f5b757-495b-4f29-a8fa-30644dd72fe6",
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
                "captionTipStyler" : ""
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : false,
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
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20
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
        }, {
          "id" : "right-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "right-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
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
              "dataSource" : "dgmomglsympcjcsjwhmxs",
              "fields" : [ {
                "id" : "momMaterialMW_72fe7621_dbab",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialMW",
                  "field" : "72fe7621-c4f8-4333-9925-2d256d24106b",
                  "fullPath" : "MomMaterialMW"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialMW",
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
                "id" : "momDiameterUpper_5bf7bbcb_q5kd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径上限",
                "captionTemplate" : null,
                "dataField" : "momDiameterUpper",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameterUpper",
                  "field" : "5bf7bbcb-83ef-4008-a932-4b27ca7d5c51",
                  "fullPath" : "MomDiameterUpper"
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
                "id" : "momDiameterLower_81a72d18_ka7c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径下限",
                "captionTemplate" : null,
                "dataField" : "momDiameterLower",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiameterLower",
                  "field" : "81a72d18-dc2a-4835-ab2e-87bbd61844b6",
                  "fullPath" : "MomDiameterLower"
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
                "id" : "momWallThicknessUpper_ac38de09_alh6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚上限",
                "captionTemplate" : null,
                "dataField" : "momWallThicknessUpper",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWallThicknessUpper",
                  "field" : "ac38de09-a8ea-4a0b-8e11-4c58f5bbf2c2",
                  "fullPath" : "MomWallThicknessUpper"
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
                "id" : "momWallThicknessLower_0adedf3a_n82y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚下限",
                "captionTemplate" : null,
                "dataField" : "momWallThicknessLower",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWallThicknessLower",
                  "field" : "0adedf3a-8f4b-4a68-8c57-8e1f25d6b2d3",
                  "fullPath" : "MomWallThicknessLower"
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
                "id" : "momCorrectionFactor_31d502bb_8i6a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "修正系数",
                "captionTemplate" : null,
                "dataField" : "momCorrectionFactor",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCorrectionFactor",
                  "field" : "31d502bb-8f2a-4b37-b228-e06c2c750f45",
                  "fullPath" : "MomCorrectionFactor"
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
                "id" : "momCreateEdit_CreatedBy_757c5ff9_vrv1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "757c5ff9-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedOn_757c5ff9_wup1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "757c5ff9-1961-459e-8e08-c613ea144d1c",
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
                "captionTipStyler" : ""
              }, {
                "id" : "momCreateEdit_LastChangedBy_757c5ff9_jlmx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "757c5ff9-db7d-4441-a911-2d11ca7e8a44",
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
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_LastChangedOn_757c5ff9_rq34",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "757c5ff9-495b-4f29-a8fa-30644dd72fe6",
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
                "captionTipStyler" : ""
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : false,
              "selectable" : null,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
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
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "styler" : null,
              "multiSort" : false,
              "showBorder" : false,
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
              "allowEmpty" : true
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
            "host" : "b7d7e6da-be45-4910-bda7-9d4b123006cc",
            "handler" : "Remove"
          }, {
            "host" : "5f2add09-b8ef-446c-988b-bf7e74f0720f",
            "handler" : "Remove"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "8f18e020-a58a-4c83-a58e-6623c9954582",
            "handler" : "openDialog"
          }, {
            "host" : "46957d41-2705-405d-8856-c96f97e80627",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "738126f8-95b8-41f7-a7f4-333f16315527",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "PCJCSJWHList_frm_Controller.webcmd",
          "refedHandlers" : [ ],
          "code" : "PCJCSJWHList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/webcmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "bf3926e5-bba7-42d3-8b53-1b5704274a6d",
            "handler" : "Filter"
          }, {
            "host" : "9af6c934-034c-466a-adc0-354510cd760f",
            "handler" : "RemoveRows"
          }, {
            "host" : "ed30a7ec-9cd3-4861-b4c9-39beabc22c11",
            "handler" : "refresh"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "84e20d26-bc23-40e0-9ee3-5268b9225dfa",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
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
            "name" : "加载",
            "command" : "rootviewmodelFilter1",
            "path" : "root-viewmodel.rootviewmodelFilter1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "PCSJWH-kpgf-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "PCJCSJWHList",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "ef759777-7dcc-439a-9134-b12f1032f254",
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
                "id" : "8f18e020-a58a-4c83-a58e-6623c9954582",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"排产数据维护\",\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\"}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_3678"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                "id" : "46957d41-2705-405d-8856-c96f97e80627",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_3678"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}"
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
                "id" : "9af6c934-034c-466a-adc0-354510cd760f",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{left-data-grid-component}/ids}"
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "rootRefresh1"
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : ""
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "删除成功"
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
            "id" : "list-filter-xnsq",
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
                "id" : "bf3926e5-bba7-42d3-8b53-1b5704274a6d",
                "label" : "leftdatagridcomponentviewmodelFilter1",
                "name" : "过滤列表数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "rootviewmodelFilter1",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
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
                  "value" : "{DATA~/#{left-data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "子列表组件标识",
                  "value" : "#{right-data-grid-component}",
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
                  "value" : "#{left-data-grid-component}",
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
                  "value" : "#{left-data-grid-component}",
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
                "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
                "label" : "LoadNavList1",
                "name" : "加载导航列表数据",
                "handlerName" : "LoadNavList",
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
        } ],
        "externalComponents" : [ {
          "id" : "PCSJWH-kpgf-component",
          "uri" : "265715ae-d1fa-4256-acae-5a5738f57db2",
          "name" : "排产数据维护",
          "code" : "PCSJWH",
          "fileName" : "PCSJWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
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
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_3678",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqywgzx-front",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}