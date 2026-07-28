{
  "Header" : {
    "Code" : "DGMOMGLHQYSYMBZGLForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
    "CertId" : null,
    "Name" : "班组管理表单",
    "FileName" : "DGMOMGLHQYSYMBZGLForm.frm",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "4c28313f-4b46-4310-801f-94887066e621",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "cfe6e6cd-c4ba-429c-94e3-c377db31422f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
      "Code" : "DGMOMGLHQYSYMBZGLForm.frm",
      "Name" : "DGMOMGLHQYSYMBZGLForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "4c28313f-4b46-4310-801f-94887066e621",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYSYMBZGLForm",
        "code" : "DGMOMGLHQYSYMBZGLForm",
        "name" : "班组管理表单",
        "caption" : "班组管理表单",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-12T09:10:09.901Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "id" : "c6b1286a-818b-41f4-a796-18a97609b5b0",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYSYMBZGLForm_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "DGMOMGLHQYSYMBZGLForm_frm",
          "entities" : [ {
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
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "f8f0a2fb-44ba-4bbe-a522-f7938c0e2994",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "originalId" : "f8f0a2fb-44ba-4bbe-a522-f7938c0e2994",
                "label" : "id",
                "name" : "主键"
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
                "path" : "Version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "886ec904-7f22-45ae-a8c8-d7d30ce7e15e",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "originalId" : "886ec904-7f22-45ae-a8c8-d7d30ce7e15e",
                "label" : "version",
                "name" : "版本"
              }, {
                "$type" : "ComplexField",
                "path" : "BillStatus",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "path" : "BillStatus.BillState",
                    "type" : {
                      "$type" : "EnumType",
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
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "id" : "8fe3fe87-0101-468f-ae3f-40c76c0f06b0",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState",
                    "code" : "BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "label" : "billState",
                    "name" : "状态"
                  } ],
                  "name" : "BillState8fe3",
                  "displayName" : "状态"
                },
                "id" : "8fe3fe87-70b7-4ab9-808a-37bed7f4e85e",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus",
                "code" : "BillStatus",
                "originalId" : "8fe3fe87-70b7-4ab9-808a-37bed7f4e85e",
                "label" : "billStatus",
                "name" : "状态"
              }, {
                "$type" : "ComplexField",
                "path" : "ProcessInstance",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "ProcessInstance.ProcessInstance",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "d8c00f98-ad8f-4da3-a430-c8a7f2162135",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance",
                    "code" : "ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "label" : "processInstance",
                    "name" : "流程实例"
                  } ],
                  "name" : "ProcessInstanceD8c0",
                  "displayName" : "流程实例"
                },
                "id" : "d8c00f98-51ab-405b-96d8-c95bb17201b8",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance",
                "code" : "ProcessInstance",
                "originalId" : "d8c00f98-51ab-405b-96d8-c95bb17201b8",
                "label" : "processInstance",
                "name" : "流程实例"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomTeamCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "18bc1ce2-e376-40d8-bbef-56d0156cfb67",
                "bindingField" : "momTeamCode",
                "bindingPath" : "momTeamCode",
                "code" : "MomTeamCode",
                "originalId" : "18bc1ce2-e376-40d8-bbef-56d0156cfb67",
                "label" : "momTeamCode",
                "name" : "班组编码"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomTeamName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "53dabe49-a6f9-4798-ae4c-639b8ca3082f",
                "bindingField" : "momTeamName",
                "bindingPath" : "momTeamName",
                "code" : "MomTeamName",
                "originalId" : "53dabe49-a6f9-4798-ae4c-639b8ca3082f",
                "label" : "momTeamName",
                "name" : "班组名称"
              }, {
                "$type" : "SimpleField",
                "path" : "MomAffFactory",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "id" : "2ffc1fe5-8959-4482-965d-b4f884d61be0",
                "bindingField" : "momAffFactory",
                "bindingPath" : "momAffFactory",
                "code" : "MomAffFactory",
                "originalId" : "2ffc1fe5-8959-4482-965d-b4f884d61be0",
                "label" : "momAffFactory",
                "name" : "所属工厂",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                }
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomAffWorkCenter",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "e88d7e9d-6a29-4ae7-a3e0-b121bf8a23f4",
                "bindingField" : "momAffWorkCenter",
                "bindingPath" : "momAffWorkCenter",
                "code" : "MomAffWorkCenter",
                "originalId" : "e88d7e9d-6a29-4ae7-a3e0-b121bf8a23f4",
                "label" : "momAffWorkCenter",
                "name" : "工作中心"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "b2364752-5b44-4be0-bed3-831ed2fdd36a",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "code" : "MomBy1",
                "originalId" : "b2364752-5b44-4be0-bed3-831ed2fdd36a",
                "label" : "momBy1",
                "name" : "备用字段1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "ad7cb233-ba93-42f1-8290-623c32d9dcbb",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "code" : "MomBy2",
                "originalId" : "ad7cb233-ba93-42f1-8290-623c32d9dcbb",
                "label" : "momBy2",
                "name" : "备用字段2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy3",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "816ba5bf-ebf5-4781-ab94-b257b469a873",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "code" : "MomBy3",
                "originalId" : "816ba5bf-ebf5-4781-ab94-b257b469a873",
                "label" : "momBy3",
                "name" : "备用字段3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "d7fb594a-8896-4946-ac41-a0c4d3d93b06",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "code" : "MomBy4",
                "originalId" : "d7fb594a-8896-4946-ac41-a0c4d3d93b06",
                "label" : "momBy4",
                "name" : "备用字段4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy5",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "3225e398-0d89-4780-a037-debef5efef21",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "code" : "MomBy5",
                "originalId" : "3225e398-0d89-4780-a037-debef5efef21",
                "label" : "momBy5",
                "name" : "备用字段5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "19fc305c-42ff-44ac-b7ac-71e7cb937e37",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "code" : "MomBy6",
                "originalId" : "19fc305c-42ff-44ac-b7ac-71e7cb937e37",
                "label" : "momBy6",
                "name" : "备用字段6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "6ee3dd85-da88-4933-938d-a82f4e592941",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "code" : "MomBy7",
                "originalId" : "6ee3dd85-da88-4933-938d-a82f4e592941",
                "label" : "momBy7",
                "name" : "备用字段7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "b88b072e-a704-4d91-a7e9-b44bddf65fae",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "code" : "MomBy8",
                "originalId" : "b88b072e-a704-4d91-a7e9-b44bddf65fae",
                "label" : "momBy8",
                "name" : "备用字段8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "72ae0da9-441f-4637-92db-b69f9067f760",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "code" : "MomBy9",
                "originalId" : "72ae0da9-441f-4637-92db-b69f9067f760",
                "label" : "momBy9",
                "name" : "备用字段9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "MomBy10",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "20f5bead-cfd8-4a8f-8847-859269d7b902",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "code" : "MomBy10",
                "originalId" : "20f5bead-cfd8-4a8f-8847-859269d7b902",
                "label" : "momBy10",
                "name" : "备用字段10"
              }, {
                "$type" : "ComplexField",
                "path" : "MomCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomCreateEdit.CreatedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "7f756355-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "name" : "创建人"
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
                    "path" : "MomCreateEdit.CreatedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "7f756355-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomCreateEdit.LastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "7f756355-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "name" : "最后修改人"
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
                    "path" : "MomCreateEdit.LastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "7f756355-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "name" : "最后修改时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "name" : "创建人ID",
                    "id" : "7f756355-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "label" : "createdById",
                    "code" : "CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "name" : "最后修改人ID",
                    "id" : "7f756355-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "label" : "lastChangedById",
                    "code" : "LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                  } ],
                  "name" : "AdministrativeInfo7f75",
                  "displayName" : "更新信息"
                },
                "id" : "7f756355-98ca-4eb3-95fc-510100dd435b",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "7f756355-98ca-4eb3-95fc-510100dd435b",
                "label" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "path" : "MomlsAbandon",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "是",
                    "value" : "True"
                  }, {
                    "name" : "否",
                    "value" : "False"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "id" : "0a73df58-ff33-47d5-9137-2b49567fe675",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "code" : "MomlsAbandon",
                "originalId" : "0a73df58-ff33-47d5-9137-2b49567fe675",
                "label" : "momlsAbandon",
                "name" : "是否弃用(0:否，1: 是)"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "path" : "MomDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "id" : "e9f88fbd-b51a-4c48-9810-cee03ad35def",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "e9f88fbd-b51a-4c48-9810-cee03ad35def",
                "label" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "path" : "Momremarks",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 5200,
                  "name" : "String"
                },
                "id" : "1f21ab4a-e44f-484d-bd48-1bf8b35cc0c7",
                "bindingField" : "momremarks",
                "bindingPath" : "momremarks",
                "code" : "Momremarks",
                "originalId" : "1f21ab4a-e44f-484d-bd48-1bf8b35cc0c7",
                "label" : "momremarks",
                "name" : "备注"
              }, {
                "$type" : "ComplexField",
                "id" : "b7d9c4a8-5fbc-40ea-961d-f3361fc82822",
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
                    "id" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomAssociatedFactory",
                    "label" : "momAssociatedFactory",
                    "originalId" : "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
                    "bindingField" : "momAssociatedFactory",
                    "bindingPath" : "momAssociatedFactory.momAssociatedFactory",
                    "name" : "关联工厂",
                    "path" : "MomAssociatedFactory.MomAssociatedFactory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "dc00f0c6-8e0b-4d46-b3f8-d5d08f33f398",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momMomAssociatedFactory_ID",
                    "originalId" : "dc00f0c6-8e0b-4d46-b3f8-d5d08f33f398",
                    "bindingField" : "momAssociatedFactory_MomMomAssociatedFactory_ID",
                    "bindingPath" : "momAssociatedFactory.momMomAssociatedFactory_ID",
                    "name" : "主键",
                    "path" : "MomAssociatedFactory.MomMomAssociatedFactory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "49b3c960-4894-4aba-acd1-fbc74f6ec003",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomFactoryName",
                    "label" : "momMomAssociatedFactory_MomFactoryName",
                    "originalId" : "49b3c960-4894-4aba-acd1-fbc74f6ec003",
                    "bindingField" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                    "bindingPath" : "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName",
                    "name" : "工厂名称",
                    "path" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momAssociatedFactory",
                  "displayName" : "工厂管理",
                  "name" : "GCJMSYMGCGLBd7c"
                },
                "code" : "MomAssociatedFactory",
                "label" : "momAssociatedFactory",
                "originalId" : "b7d9c4a8-5fbc-40ea-961d-f3361fc82822",
                "bindingField" : "momAssociatedFactory",
                "bindingPath" : "momAssociatedFactory",
                "name" : "关联工厂",
                "path" : "MomAssociatedFactory"
              }, {
                "$type" : "ComplexField",
                "id" : "d9b9aa16-9f87-4e28-bf08-0b23123848d4",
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
                    "id" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomAssociatedWorkCenter",
                    "label" : "momAssociatedWorkCenter",
                    "originalId" : "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
                    "bindingField" : "momAssociatedWorkCenter",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter",
                    "name" : "关联工作中心",
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "b6c4227c-db2d-4028-a2bb-be84f0e0f155",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "MomWorkCenterName",
                    "label" : "momAssociatedWorkCenter_MomWorkCenterName",
                    "originalId" : "b6c4227c-db2d-4028-a2bb-be84f0e0f155",
                    "bindingField" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName",
                    "name" : "工作中心名称",
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "id" : "50e65686-909b-4846-bfce-b6777d4548f2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "label" : "momAssociatedWorkCenter_ID",
                    "originalId" : "50e65686-909b-4846-bfce-b6777d4548f2",
                    "bindingField" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_ID",
                    "bindingPath" : "momAssociatedWorkCenter.momAssociatedWorkCenter_ID",
                    "name" : "主键",
                    "path" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_ID"
                  } ],
                  "entities" : [ ],
                  "primary" : "momAssociatedWorkCenter",
                  "displayName" : "工作中心管理",
                  "name" : "GCJMHQYGZZXGL7ace"
                },
                "code" : "MomAssociatedWorkCenter",
                "label" : "momAssociatedWorkCenter",
                "originalId" : "d9b9aa16-9f87-4e28-bf08-0b23123848d4",
                "bindingField" : "momAssociatedWorkCenter",
                "bindingPath" : "momAssociatedWorkCenter",
                "name" : "关联工作中心",
                "path" : "MomAssociatedWorkCenter"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momProductionLine",
                "bindingPath" : "momProductionLine",
                "code" : "MomProductionLine",
                "label" : "momProductionLine",
                "name" : "关联产线",
                "id" : "33231e3d-0510-4e7e-b292-557f3dde3b41",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momProductionLine",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine",
                    "code" : "MomProductionLine",
                    "label" : "momProductionLine",
                    "id" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "originalId" : "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
                    "bindingPath" : "momProductionLine.momProductionLine",
                    "bindingField" : "momProductionLine",
                    "name" : "关联产线",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_ID",
                    "code" : "ID",
                    "label" : "momProductionLine_ID",
                    "id" : "3953dd74-dc3f-41e1-b0dc-5f654881fe90",
                    "originalId" : "3953dd74-dc3f-41e1-b0dc-5f654881fe90",
                    "bindingPath" : "momProductionLine.momProductionLine_ID",
                    "bindingField" : "momProductionLine_MomProductionLine_ID",
                    "name" : "主键",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomLineCode",
                    "code" : "MomLineCode",
                    "label" : "momProductionLine_MomLineCode",
                    "id" : "459dad15-eda4-49cc-a1fa-3e0e2dc7e026",
                    "originalId" : "459dad15-eda4-49cc-a1fa-3e0e2dc7e026",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineCode",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineCode",
                    "name" : "产线编码",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomLineName",
                    "code" : "MomLineName",
                    "label" : "momProductionLine_MomLineName",
                    "id" : "6cd81abf-b717-48c2-9dfe-deca2dcd2255",
                    "originalId" : "6cd81abf-b717-48c2-9dfe-deca2dcd2255",
                    "bindingPath" : "momProductionLine.momProductionLine_MomLineName",
                    "bindingField" : "momProductionLine_MomProductionLine_MomLineName",
                    "name" : "产线名称",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomProductionType",
                    "code" : "MomProductionType",
                    "label" : "momProductionLine_MomProductionType",
                    "id" : "edbbc97b-9c96-4b48-bbfa-3d4119bf9cfc",
                    "originalId" : "edbbc97b-9c96-4b48-bbfa-3d4119bf9cfc",
                    "bindingPath" : "momProductionLine.momProductionLine_MomProductionType",
                    "bindingField" : "momProductionLine_MomProductionLine_MomProductionType",
                    "name" : "生产类型",
                    "type" : {
                      "$type" : "EnumType",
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
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomProductionLine.MomProductionLine_MomWorkCenterName",
                    "code" : "MomWorkCenterName",
                    "label" : "momProductionLine_MomWorkCenterName",
                    "id" : "4b804f4a-d078-4beb-9b9b-d9030b5b0b96",
                    "originalId" : "4b804f4a-d078-4beb-9b9b-d9030b5b0b96",
                    "bindingPath" : "momProductionLine.momProductionLine_MomWorkCenterName",
                    "bindingField" : "momProductionLine_MomProductionLine_MomWorkCenterName",
                    "name" : "工作中心",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  } ],
                  "name" : "DgYjylineManagement7a57",
                  "displayName" : "产线管理"
                },
                "path" : "MomProductionLine",
                "originalId" : "33231e3d-0510-4e7e-b292-557f3dde3b41"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy11",
                "bindingPath" : "momBy11",
                "name" : "备用字段11（光明用）",
                "id" : "1108f3e3-9571-46e4-a473-46604fc21cd0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy11",
                "label" : "momBy11",
                "code" : "MomBy11",
                "originalId" : "1108f3e3-9571-46e4-a473-46604fc21cd0"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy12",
                "bindingPath" : "momBy12",
                "name" : "备用字段12（光明用）",
                "id" : "7cf2d95c-c381-4421-bc1f-b220ce53ec43",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy12",
                "label" : "momBy12",
                "code" : "MomBy12",
                "originalId" : "7cf2d95c-c381-4421-bc1f-b220ce53ec43"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy13",
                "bindingPath" : "momBy13",
                "name" : "备用字段13（光明用）",
                "id" : "bc6c6863-f0df-46e7-b7e6-6e0d54601460",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy13",
                "label" : "momBy13",
                "code" : "MomBy13",
                "originalId" : "bc6c6863-f0df-46e7-b7e6-6e0d54601460"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy14",
                "bindingPath" : "momBy14",
                "name" : "备用字段14（光明用）",
                "id" : "09523496-a2c4-4cc1-8c46-0ce9db47c730",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy14",
                "label" : "momBy14",
                "code" : "MomBy14",
                "originalId" : "09523496-a2c4-4cc1-8c46-0ce9db47c730"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingField" : "momBy15",
                "bindingPath" : "momBy15",
                "name" : "备用字段15（光明用）",
                "id" : "e2a18389-8566-49fd-a5fc-de1e74a4816f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy15",
                "label" : "momBy15",
                "code" : "MomBy15",
                "originalId" : "e2a18389-8566-49fd-a5fc-de1e74a4816f"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "bindingField" : "workshopCode",
                "bindingPath" : "workshopCode",
                "name" : "车间编码",
                "id" : "f10c34af-7b0d-4502-85e4-5c094d2c24e4",
                "type" : {
                  "$type" : "EnumType",
                  "enumValues" : [ {
                    "disabled" : false,
                    "name" : "A102",
                    "value" : "0"
                  }, {
                    "disabled" : false,
                    "name" : "A102_2",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "WorkshopCode",
                "label" : "workshopCode",
                "code" : "WorkshopCode",
                "originalId" : "f10c34af-7b0d-4502-85e4-5c094d2c24e4"
              } ],
              "primary" : "id",
              "entities" : [ {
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
                    "path" : "ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "2867b198-792e-4968-a75c-2450040dca59",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "code" : "ID",
                    "originalId" : "2867b198-792e-4968-a75c-2450040dca59",
                    "label" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : true,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "ParentID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "53b3b596-8d52-4afa-a18a-ae821f6d0179",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "code" : "ParentID",
                    "originalId" : "53b3b596-8d52-4afa-a18a-ae821f6d0179",
                    "label" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomUserCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "be121260-55e5-4499-9717-20ea7fcc83c1",
                    "bindingField" : "momUserCode",
                    "bindingPath" : "momUserCode",
                    "code" : "MomUserCode",
                    "originalId" : "be121260-55e5-4499-9717-20ea7fcc83c1",
                    "label" : "momUserCode",
                    "name" : "用户编码"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomUserName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "a6ee59fe-ba1a-404b-a065-5645a62c0311",
                    "bindingField" : "momUserName",
                    "bindingPath" : "momUserName",
                    "code" : "MomUserName",
                    "originalId" : "a6ee59fe-ba1a-404b-a065-5645a62c0311",
                    "label" : "momUserName",
                    "name" : "用户名称"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomPostName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 500,
                      "name" : "String"
                    },
                    "id" : "8164136d-55d8-4b8e-8971-9a35120046e3",
                    "bindingField" : "momPostName",
                    "bindingPath" : "momPostName",
                    "code" : "MomPostName",
                    "originalId" : "8164136d-55d8-4b8e-8971-9a35120046e3",
                    "label" : "momPostName",
                    "name" : "岗位名称"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "aecf8d97-1939-404a-88e8-a8221304b06a",
                    "bindingField" : "momBy1",
                    "bindingPath" : "momBy1",
                    "code" : "MomBy1",
                    "originalId" : "aecf8d97-1939-404a-88e8-a8221304b06a",
                    "label" : "momBy1",
                    "name" : "备用字段1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "89a9733b-7317-415b-9ffb-0da6347f39d3",
                    "bindingField" : "momBy2",
                    "bindingPath" : "momBy2",
                    "code" : "MomBy2",
                    "originalId" : "89a9733b-7317-415b-9ffb-0da6347f39d3",
                    "label" : "momBy2",
                    "name" : "备用字段2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "81e30d16-85d7-4e78-bcb5-57708d0511b1",
                    "bindingField" : "momBy3",
                    "bindingPath" : "momBy3",
                    "code" : "MomBy3",
                    "originalId" : "81e30d16-85d7-4e78-bcb5-57708d0511b1",
                    "label" : "momBy3",
                    "name" : "备用字段3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "40c2011f-730c-4fd3-ba2c-43bfebaf235d",
                    "bindingField" : "momBy4",
                    "bindingPath" : "momBy4",
                    "code" : "MomBy4",
                    "originalId" : "40c2011f-730c-4fd3-ba2c-43bfebaf235d",
                    "label" : "momBy4",
                    "name" : "备用字段4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "f234293a-f6cd-4696-8c2a-d3077b66cb98",
                    "bindingField" : "momBy5",
                    "bindingPath" : "momBy5",
                    "code" : "MomBy5",
                    "originalId" : "f234293a-f6cd-4696-8c2a-d3077b66cb98",
                    "label" : "momBy5",
                    "name" : "备用字段5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "29024311-31c3-45c0-b52a-6aef14ec4f45",
                    "bindingField" : "momBy6",
                    "bindingPath" : "momBy6",
                    "code" : "MomBy6",
                    "originalId" : "29024311-31c3-45c0-b52a-6aef14ec4f45",
                    "label" : "momBy6",
                    "name" : "备用字段6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "abdef99f-ebca-4a13-b793-b01ba2b8e6e4",
                    "bindingField" : "momBy7",
                    "bindingPath" : "momBy7",
                    "code" : "MomBy7",
                    "originalId" : "abdef99f-ebca-4a13-b793-b01ba2b8e6e4",
                    "label" : "momBy7",
                    "name" : "备用字段7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "30f72cbf-c89c-4b0a-9005-832628eb6469",
                    "bindingField" : "momBy8",
                    "bindingPath" : "momBy8",
                    "code" : "MomBy8",
                    "originalId" : "30f72cbf-c89c-4b0a-9005-832628eb6469",
                    "label" : "momBy8",
                    "name" : "备用字段8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "7a5e797a-7887-416c-9ed6-1638b004b853",
                    "bindingField" : "momBy9",
                    "bindingPath" : "momBy9",
                    "code" : "MomBy9",
                    "originalId" : "7a5e797a-7887-416c-9ed6-1638b004b853",
                    "label" : "momBy9",
                    "name" : "备用字段9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomBy10",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "49f1fa85-f5ca-446e-b18b-95355b35696c",
                    "bindingField" : "momBy10",
                    "bindingPath" : "momBy10",
                    "code" : "MomBy10",
                    "originalId" : "49f1fa85-f5ca-446e-b18b-95355b35696c",
                    "label" : "momBy10",
                    "name" : "备用字段10"
                  }, {
                    "$type" : "ComplexField",
                    "path" : "MomCreateEdit",
                    "type" : {
                      "$type" : "ObjectType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "path" : "MomCreateEdit.CreatedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "id" : "b31e4350-cbd0-415b-b9b5-2dd85c02e3d8",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "code" : "CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "name" : "创建人"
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
                        "path" : "MomCreateEdit.CreatedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "id" : "b31e4350-1961-459e-8e08-c613ea144d1c",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "code" : "CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "path" : "MomCreateEdit.LastChangedBy",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "id" : "b31e4350-db7d-4441-a911-2d11ca7e8a44",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "code" : "LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "name" : "最后修改人"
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
                        "path" : "MomCreateEdit.LastChangedOn",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "id" : "b31e4350-495b-4f29-a8fa-30644dd72fe6",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "code" : "LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "name" : "最后修改时间"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById",
                        "name" : "创建人ID",
                        "id" : "b31e4350-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "label" : "createdById",
                        "code" : "CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "name" : "最后修改人ID",
                        "id" : "b31e4350-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "label" : "lastChangedById",
                        "code" : "LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                      } ],
                      "name" : "AdministrativeInfoB31e",
                      "displayName" : "更新信息"
                    },
                    "id" : "b31e4350-81d6-442d-8431-38fb75061a12",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "originalId" : "b31e4350-81d6-442d-8431-38fb75061a12",
                    "label" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "path" : "MomlsAbandon",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "392f6be5-bf9a-4028-96ca-c4680a7868d5",
                    "bindingField" : "momlsAbandon",
                    "bindingPath" : "momlsAbandon",
                    "code" : "MomlsAbandon",
                    "originalId" : "392f6be5-bf9a-4028-96ca-c4680a7868d5",
                    "label" : "momlsAbandon",
                    "name" : "是否弃用(0:否，1: 是)"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "path" : "MomDataState",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "id" : "e1241a73-4927-4a8b-adfe-29bd2b056e2d",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "code" : "MomDataState",
                    "originalId" : "e1241a73-4927-4a8b-adfe-29bd2b056e2d",
                    "label" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)"
                  }, {
                    "$type" : "ComplexField",
                    "code" : "MomEmployeeID",
                    "label" : "momEmployeeID",
                    "bindingField" : "momEmployeeID",
                    "bindingPath" : "momEmployeeID",
                    "originalId" : "d510d515-42c6-4513-9b4f-e5b9d6e639c1",
                    "name" : "用户表id",
                    "id" : "d510d515-42c6-4513-9b4f-e5b9d6e639c1",
                    "type" : {
                      "$type" : "EntityType",
                      "primary" : "momEmployeeID",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "MomEmployeeID",
                        "label" : "momEmployeeID",
                        "bindingField" : "momEmployeeID",
                        "bindingPath" : "momEmployeeID.momEmployeeID",
                        "originalId" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235",
                        "name" : "用户表id",
                        "id" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "Name",
                        "label" : "momEmployeeID_Name",
                        "bindingField" : "momEmployeeID_MomEmployeeID_Name",
                        "bindingPath" : "momEmployeeID.momEmployeeID_Name",
                        "originalId" : "195bb48a-140d-4195-880f-14db5e1b217e",
                        "name" : "名称",
                        "id" : "195bb48a-140d-4195-880f-14db5e1b217e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_Name"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "Code",
                        "label" : "momEmployeeID_Code",
                        "bindingField" : "momEmployeeID_MomEmployeeID_Code",
                        "bindingPath" : "momEmployeeID.momEmployeeID_Code",
                        "originalId" : "9504f2f6-7339-4d07-b6eb-d2642d1434aa",
                        "name" : "编号",
                        "id" : "9504f2f6-7339-4d07-b6eb-d2642d1434aa",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_Code"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "code" : "OrgIdPath",
                        "label" : "momEmployeeID_OrgIdPath",
                        "bindingField" : "momEmployeeID_MomEmployeeID_OrgIdPath",
                        "bindingPath" : "momEmployeeID.momEmployeeID_OrgIdPath",
                        "originalId" : "94715992-a014-4b79-97b3-198480748b42",
                        "name" : "隶属单位",
                        "id" : "94715992-a014-4b79-97b3-198480748b42",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeID.MomEmployeeID_OrgIdPath"
                      } ],
                      "name" : "GspUser0d7c",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momIsTeamLeader",
                    "bindingPath" : "momIsTeamLeader",
                    "name" : "是否班组长",
                    "id" : "6289cc26-ed1c-4c76-827c-a11ec3ac5981",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomIsTeamLeader",
                    "label" : "momIsTeamLeader",
                    "code" : "MomIsTeamLeader",
                    "originalId" : "6289cc26-ed1c-4c76-827c-a11ec3ac5981"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "bindingField" : "momIsForman",
                    "bindingPath" : "momIsForman",
                    "name" : "是否作业长",
                    "id" : "118ea940-6e01-45fd-93bd-eff68accd832",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomIsForman",
                    "label" : "momIsForman",
                    "code" : "MomIsForman",
                    "originalId" : "118ea940-6e01-45fd-93bd-eff68accd832"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "关联用户",
                  "name" : "AboutUsers"
                },
                "id" : "49821c8d-40b6-418d-b31d-c4c82e1c01d5",
                "code" : "AboutUsers",
                "label" : "aboutUserss",
                "name" : "关联用户"
              } ],
              "displayName" : "班组管理",
              "name" : "DGMOMGLHQYBZGL"
            },
            "id" : "2aedb369-ed19-4c18-965c-a6c5c9835e00",
            "code" : "DGMOMGLHQYBZGL",
            "label" : "dgmomglhqybzgls",
            "name" : "班组管理"
          } ],
          "name" : "班组管理表单_frm",
          "eapiId" : "d3df68e0-6b22-466b-b09f-d630bfab3eb3",
          "eapiCode" : "DGMOMGLHQYSYMBZGLForm_frm",
          "eapiName" : "班组管理表单_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组管理",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "3794825d-1695-4e18-a3be-146735c25b5d",
            "code" : "rootviewmodelLoadNavList1",
            "name" : "加载导航列表数据1",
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
            "id" : "a408cc0f-4379-45a5-bb33-fef2103d3913",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"班组管理维护\",\"cancelChanges\":true,\"width\":\"1000\",\"height\":\"400\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1443",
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
            "id" : "201eccd6-307e-4e97-93a7-6fdcbc1184ba",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"关联用户\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5343",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : null,
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "58a5536c-e0db-465d-9dc1-cf65a5fd6cbe",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"班组管理维护\",\"cancelChanges\":true,\"width\":\"1000\",\"height\":\"400\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1443",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/left-data-grid-component/id}\",\"action\":\"LoadAndEdit1\"}",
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
            "id" : "68550869-c16a-4056-8b23-c513b7f98dc1",
            "code" : "rootviewmodelLoad1",
            "name" : "执行加载页面后初始方法1",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b2e76f09-8da1-409d-bf5b-fc168d13a310",
            "code" : "rootviewmodeladdActEmployee1",
            "name" : "addActEmployee1",
            "params" : [ {
              "name" : "successMsg",
              "shownName" : "提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "addActEmployee",
            "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a9ed4299-c92b-4d58-9956-d9dea9035e8b",
            "code" : "rootviewmodelopenDialog",
            "name" : "弹出窗口",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"关联用户\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5343",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootviewmodelinitData1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0fd10d49-06e8-4bad-b31d-cf6d2898342f",
            "code" : "rootviewmodelopenDialog4",
            "name" : "弹出窗口4",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"title\":\"关联用户\",\"cancelChanges\":true,\"width\":\"1000\",\"height\":\"600\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5343",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootviewmodeladdActEmployee1\",\"id\":\"{DATA~/left-data-grid-component/id}\",\"actEmployees\":\"#{right-data-grid-component}\",\"actEmployees2\":\"{DATA~/right-data-grid-component/aboutUserss/momEmployeeID/momEmployeeID}\",\"ids\":\"{UISTATE~/root-component/employeeIds}\",\"actEmployeesName\":\"{DATA~/right-data-grid-component/aboutUserss/momEmployeeID/momEmployeeID_Name}\",\"aa\":\"#{root-component}\",\"bb\":\"#{left-data-grid-component}\",\"cc\":\"#{right-data-grid-component}\"}",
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
            "id" : "38b406dc-f8c9-4e06-bb8f-9d4f5b29642b",
            "code" : "rootviewmodelisDelete1",
            "name" : "isDelete\n逻辑删除1",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{UISTATE~/left-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "logo",
              "shownName" : "logo",
              "value" : "0",
              "defaultValue" : null
            }, {
              "name" : "sonIds",
              "shownName" : "sonIds",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "数据刷新命令名称",
              "value" : "rootviewmodelrefresh1",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "数据刷新命令对应的FrameId",
              "value" : "root-component",
              "defaultValue" : null
            } ],
            "handlerName" : "isDelete",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2ee2402f-be59-41fe-a3cb-0bde461e409d",
            "code" : "rootviewmodelRemove1",
            "name" : "删除当前数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/right-data-grid-component/aboutUserss/id}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : null,
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "666",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "3eefa07b-e1eb-47e9-9cef-afb61f175c8a",
            "code" : "rootviewmodelrefresh1",
            "name" : "刷新数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "刷新数据回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "refresh",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0f0608a3-25ac-4166-a598-0bd977ed86fc",
            "code" : "rootviewmodelisDelete2",
            "name" : "isDelete\n逻辑删除2",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{UISTATE~/left-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "logo",
              "shownName" : "logo",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "sonIds",
              "shownName" : "sonIds",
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
            "handlerName" : "isDelete",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2e39912e-3774-42d1-bf91-a3b9f1e20993",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog3",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "dataGrid",
              "shownName" : "dataGrid",
              "value" : "left-data-grid",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "72efc86b-b0eb-4779-8aa8-b33680369487",
            "code" : "rootviewmodelmymethod2",
            "name" : "自定义调用弹窗2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog4",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "dataGrid",
              "shownName" : "dataGrid",
              "value" : "left-data-grid",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "38c08537-13a5-4fa8-b2b8-4f95cc1872f4",
            "code" : "rootviewmodelisDeletenew1",
            "name" : "isDeletenew\n逻辑删除1",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{UISTATE~/left-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "logo",
              "shownName" : "logo",
              "value" : "0",
              "defaultValue" : null
            }, {
              "name" : "sonIds",
              "shownName" : "sonIds",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "dataGrid",
              "shownName" : "dataGrid",
              "value" : "left-data-grid",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "数据刷新命令名称",
              "value" : "rootviewmodelrefresh1",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "数据刷新命令对应的FrameId",
              "value" : "root-component",
              "defaultValue" : null
            } ],
            "handlerName" : "isDeletenew",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6abcf421-c987-4293-ab9f-1688b1481c63",
            "code" : "rootviewmodelisDeletenew2",
            "name" : "isDeletenew\n逻辑删除2",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{UISTATE~/left-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "flag",
              "shownName" : "flag",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "logo",
              "shownName" : "logo",
              "value" : "1",
              "defaultValue" : null
            }, {
              "name" : "sonIds",
              "shownName" : "sonIds",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "dataGrid",
              "shownName" : "dataGrid",
              "value" : "right-data-grid",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "数据刷新命令名称",
              "value" : "leftdatagridcomponentviewmodelFilter1",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "数据刷新命令对应的FrameId",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "isDeletenew",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "0157eb74-7452-409c-b154-385703f23090",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/left-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "rootviewmodelLoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}",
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
            "id" : "83cb57eb-6de8-4de7-97e3-c73c1013be57",
            "code" : "rootviewmodelRemove2",
            "name" : "删除子表数据2",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/aboutUserss/id}",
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
            "id" : "09eea986-131c-4d07-b97b-abeef3e7599a",
            "code" : "rootviewmodelRemove3",
            "name" : "删除子表数据3",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{right-data-grid-component}/aboutUserss/ids}",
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
            "id" : "f084b0c0-ae6f-4b84-97fb-7d4760ba50a7",
            "code" : "rootviewmodelRemoveRows2",
            "name" : "删除多行数据2",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "LoadSubList1",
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
            "id" : "23c085b1-4723-4dd0-a93c-5c9eaf6cd7c6",
            "code" : "rootviewmodelRemoveRows3",
            "name" : "删除多行数据3",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{right-data-grid-component}/aboutUserss/ids}",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "282b3fd7-1879-4e4f-96ed-67ccde0d2b0b",
            "code" : "rootviewmodelisDeletenew21",
            "name" : "isDeletenew2\n逻辑删除1",
            "params" : [ {
              "name" : "sonIds",
              "shownName" : "sonIds",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "dataGrid",
              "shownName" : "dataGrid",
              "value" : "right-data-grid",
              "defaultValue" : null
            }, {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "isDeletenew2",
            "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "954ab650-15a9-4f67-bfcc-3943c4ad8547",
            "code" : "rootviewmodelLoad2",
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
          } ],
          "states" : [ {
            "id" : "6671a9a2-4d9a-49c2-b108-333ef5a5b891",
            "code" : "employeeIds",
            "name" : "关联用户ids",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "班组管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "18bc1ce2-e376-40d8-bbef-56d0156cfb67",
            "fieldName" : "momTeamCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "53dabe49-a6f9-4798-ae4c-639b8ca3082f",
            "fieldName" : "momTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7f756355-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7f756355-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7f756355-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7f756355-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "49b3c960-4894-4aba-acd1-fbc74f6ec003",
            "fieldName" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属工厂"
            }
          }, {
            "type" : "Form",
            "id" : "b6c4227c-db2d-4028-a2bb-be84f0e0f155",
            "fieldName" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "所属工作中心"
            }
          }, {
            "type" : "Form",
            "id" : "6cd81abf-b717-48c2-9dfe-deca2dcd2255",
            "fieldName" : "momProductionLine_MomProductionLine_MomLineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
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
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5262555b-a5a7-435f-988b-095035c2d74b",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rootviewmodelLoadNavList1",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "62e7e5fb-5ed6-468d-a78b-73706338d5ab",
            "code" : "rightdatagridcomponentviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{right-data-grid-component}/aboutUserss/ids}",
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
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "ebadb242-fff6-459e-961f-6500fc3ef354",
            "code" : "leftdatagridcomponentviewmodelLoad1",
            "name" : "加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"MomDataState\",\"value\":\"0\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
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
          "name" : "关联用户",
          "fields" : [ {
            "type" : "Form",
            "id" : "195bb48a-140d-4195-880f-14db5e1b217e",
            "fieldName" : "momEmployeeID_MomEmployeeID_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9504f2f6-7339-4d07-b6eb-d2642d1434aa",
            "fieldName" : "momEmployeeID_MomEmployeeID_Code",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8164136d-55d8-4b8e-8971-9a35120046e3",
            "fieldName" : "momPostName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/right-data-grid-component/aboutUserss/id}",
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
            "id" : "ab9468cd-fa95-4e6e-b8b7-33b88d347dad",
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
            "id" : "f09cde0d-566d-4477-aad3-ad5224b956e0",
            "code" : "rootviewmodelRemoveItem1",
            "name" : "删除一条子表数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/right-data-grid-component/aboutUserss/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "删除成功",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "77ade1d5-4012-4e87-b4b9-10337618bccd",
            "code" : "rootviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/right-data-grid-component/ids}",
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
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "14859c4c-d9e4-40e9-a797-354153b2d3ba",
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
            "targetComponent" : "right-data-grid-component"
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/aboutUserss",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'班组管理'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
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
                    "disable" : false,
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-utx6",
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
                  }, {
                    "id" : "toolBarItem-4mrv",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除关联用户",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "root-viewmodel.right-data-grid-component-viewmodel.rootviewmodelbatchDelete1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-8w87",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "按钮",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelisDeletenew21",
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
                "draggable" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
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
                    "id" : "modalcontainer_1443",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "DGMOMGLSYMBZGLWHForm-tnsg-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "DGMOMGLSYMBZGLWHForm-tnsg-component-DGMOMGLSYMBZGLWHForm-root-component"
                  }, {
                    "id" : "header_6115",
                    "type" : "Header",
                    "visible" : true,
                    "appearance" : null,
                    "size" : null,
                    "mainTitle" : "关联用户",
                    "subTitle" : "",
                    "showIcon" : true,
                    "iconName" : "f-icon-page-title-record",
                    "iconCls" : "f-text-orna-bill",
                    "pgShow" : false,
                    "pgPreDisabled" : false,
                    "pgNextDisabled" : true,
                    "pgPreClick" : "ChangeItem1",
                    "pgNextClick" : "ChangeItem2",
                    "showViewChange" : false,
                    "viewType" : "dropdown",
                    "toolbarCls" : "col-6",
                    "toolbarDatas" : "",
                    "toolbarBtnSize" : "lg",
                    "toolbarPopDirection" : "default",
                    "viewDatas" : [ ],
                    "viewDefaultType" : "",
                    "titleTemplate" : null,
                    "contentTemplate" : "",
                    "contentTemplateCls" : "",
                    "downTemplate" : "",
                    "downTemplateCls" : ""
                  }, {
                    "id" : "right-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "right-data-grid-component",
                    "visible" : true
                  }, {
                    "id" : "modalcontainer_5343",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "DGMOMGLSYMBZGLGLYHForm-swr5-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "DGMOMGLSYMBZGLGLYHForm-swr5-component-DGMOMGLSYMBZGLGLYHForm-root-component"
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
              "id" : "list-filter-container-rycj",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-rycj",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "18bc1ce2-e376-40d8-bbef-56d0156cfb67",
                  "labelCode" : "MomTeamCode",
                  "code" : "MomTeamCode",
                  "name" : "班组编码",
                  "control" : {
                    "id" : "18bc1ce2-e376-40d8-bbef-56d0156cfb67",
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
                  "id" : "53dabe49-a6f9-4798-ae4c-639b8ca3082f",
                  "labelCode" : "MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "53dabe49-a6f9-4798-ae4c-639b8ca3082f",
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
                  "id" : "e88d7e9d-6a29-4ae7-a3e0-b121bf8a23f4",
                  "labelCode" : "MomAffWorkCenter",
                  "code" : "MomAffWorkCenter",
                  "name" : "工作中心",
                  "control" : {
                    "id" : "e88d7e9d-6a29-4ae7-a3e0-b121bf8a23f4",
                    "controltype" : "text",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true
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
                "searchChange" : null,
                "clearSelectedText" : "清空筛选",
                "clear" : null,
                "defaultEmptyValueSearch" : true
              } ],
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglhqybzgls",
              "fields" : [ {
                "id" : "momTeamCode_18bc1ce2_lqh5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组编码",
                "captionTemplate" : null,
                "dataField" : "momTeamCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamCode",
                  "field" : "18bc1ce2-e376-40d8-bbef-56d0156cfb67",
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
                "id" : "momTeamName_53dabe49_36s3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组名称",
                "captionTemplate" : null,
                "dataField" : "momTeamName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamName",
                  "field" : "53dabe49-a6f9-4798-ae4c-639b8ca3082f",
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
                "id" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_49b3c960_bsss",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属工厂",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                  "field" : "49b3c960-4894-4aba-acd1-fbc74f6ec003",
                  "fullPath" : "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momAssociatedFactory.momMomAssociatedFactory_MomFactoryName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_b6c4227c_ixzn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属工作中心",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                  "field" : "b6c4227c-db2d-4028-a2bb-be84f0e0f155",
                  "fullPath" : "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProductionLine_MomProductionLine_MomLineName_6cd81abf_8i7n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "产线名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionLine_MomProductionLine_MomLineName",
                  "field" : "6cd81abf-b717-48c2-9dfe-deca2dcd2255",
                  "fullPath" : "MomProductionLine.MomProductionLine_MomLineName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionLine.momProductionLine_MomLineName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedBy_7f756355_ygj5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "7f756355-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "id" : "momCreateEdit_CreatedOn_7f756355_a2u1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "7f756355-1961-459e-8e08-c613ea144d1c",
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
                "id" : "momCreateEdit_LastChangedBy_7f756355_hgzo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "7f756355-db7d-4441-a911-2d11ca7e8a44",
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
                "id" : "momCreateEdit_LastChangedOn_7f756355_fyt8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "7f756355-495b-4f29-a8fa-30644dd72fe6",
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
              "draggable" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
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
              "dataSource" : "aboutUserss",
              "fields" : [ {
                "id" : "momEmployeeID_MomEmployeeID_Name_195bb48a_w7ew",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "用户名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeID_MomEmployeeID_Name",
                  "field" : "195bb48a-140d-4195-880f-14db5e1b217e",
                  "fullPath" : "MomEmployeeID.MomEmployeeID_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEmployeeID.momEmployeeID_Name",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momEmployeeID_MomEmployeeID_Code_9504f2f6_1x7l",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "用户编号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeID_MomEmployeeID_Code",
                  "field" : "9504f2f6-7339-4d07-b6eb-d2642d1434aa",
                  "fullPath" : "MomEmployeeID.MomEmployeeID_Code"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEmployeeID.momEmployeeID_Code",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momPostName_8164136d_8klv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "岗位名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPostName",
                  "field" : "8164136d-55d8-4b8e-8971-9a35120046e3",
                  "fullPath" : "MomPostName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPostName",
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
              "fitColumns" : true,
              "autoFitColumns" : false,
              "onSelectionChange" : "",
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
              "allowEmpty" : true,
              "draggable" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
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
            "host" : "3794825d-1695-4e18-a3be-146735c25b5d",
            "handler" : "LoadNavList"
          }, {
            "host" : "83cb57eb-6de8-4de7-97e3-c73c1013be57",
            "handler" : "Remove"
          }, {
            "host" : "09eea986-131c-4d07-b97b-abeef3e7599a",
            "handler" : "Remove"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/webcmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "5262555b-a5a7-435f-988b-095035c2d74b",
            "handler" : "Filter"
          }, {
            "host" : "ab9468cd-fa95-4e6e-b8b7-33b88d347dad",
            "handler" : "Load"
          }, {
            "host" : "2ee2402f-be59-41fe-a3cb-0bde461e409d",
            "handler" : "Remove"
          }, {
            "host" : "3eefa07b-e1eb-47e9-9cef-afb61f175c8a",
            "handler" : "refresh"
          }, {
            "host" : "0157eb74-7452-409c-b154-385703f23090",
            "handler" : "RemoveRows"
          }, {
            "host" : "f084b0c0-ae6f-4b84-97fb-7d4760ba50a7",
            "handler" : "RemoveRows"
          }, {
            "host" : "23c085b1-4723-4dd0-a93c-5c9eaf6cd7c6",
            "handler" : "RemoveRows"
          }, {
            "host" : "14859c4c-d9e4-40e9-a797-354153b2d3ba",
            "handler" : "RemoveRows"
          }, {
            "host" : "954ab650-15a9-4f67-bfcc-3943c4ad8547",
            "handler" : "Load"
          }, {
            "host" : "ebadb242-fff6-459e-961f-6500fc3ef354",
            "handler" : "Load"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "a408cc0f-4379-45a5-bb33-fef2103d3913",
            "handler" : "openDialog"
          }, {
            "host" : "201eccd6-307e-4e97-93a7-6fdcbc1184ba",
            "handler" : "openDialog"
          }, {
            "host" : "58a5536c-e0db-465d-9dc1-cf65a5fd6cbe",
            "handler" : "openDialog"
          }, {
            "host" : "a9ed4299-c92b-4d58-9956-d9dea9035e8b",
            "handler" : "openDialog"
          }, {
            "host" : "0fd10d49-06e8-4bad-b31d-cf6d2898342f",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "CardController.webcmd",
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "68550869-c16a-4056-8b23-c513b7f98dc1",
            "handler" : "Load"
          }, {
            "host" : "f09cde0d-566d-4477-aad3-ad5224b956e0",
            "handler" : "RemoveItem"
          }, {
            "host" : "62e7e5fb-5ed6-468d-a78b-73706338d5ab",
            "handler" : "batchDelete"
          }, {
            "host" : "77ade1d5-4012-4e87-b4b9-10337618bccd",
            "handler" : "batchDelete"
          } ]
        }, {
          "id" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLSYMBZGLGLYHForm_frm_Controller.webcmd",
          "code" : "DGMOMGLSYMBZGLGLYHForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "refedHandlers" : [ {
            "host" : "1b9ecec5-8f77-45ad-a03d-63530ac2512e",
            "handler" : "addActEmployee"
          }, {
            "host" : "b2e76f09-8da1-409d-bf5b-fc168d13a310",
            "handler" : "addActEmployee"
          } ]
        }, {
          "id" : "488035e8-3b38-48e7-a699-454d05d74ce7",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLHQYSYMBZGLForm_frm_addActEmployee.webcmd",
          "refedHandlers" : [ ],
          "code" : "DGMOMGLHQYSYMBZGLForm_frm_addActEmployee",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        }, {
          "id" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLHQYSYMBZGLForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "924353aa-4422-450f-b994-a2c56eed80fe",
            "handler" : "isDelete"
          }, {
            "host" : "38b406dc-f8c9-4e06-bb8f-9d4f5b29642b",
            "handler" : "isDelete"
          }, {
            "host" : "0f0608a3-25ac-4166-a598-0bd977ed86fc",
            "handler" : "isDelete"
          }, {
            "host" : "21f8ca92-0a5f-4af8-9bef-982ac97b15a7",
            "handler" : "isDelete"
          }, {
            "host" : "2e39912e-3774-42d1-bf91-a3b9f1e20993",
            "handler" : "mymethod"
          }, {
            "host" : "72efc86b-b0eb-4779-8aa8-b33680369487",
            "handler" : "mymethod"
          }, {
            "host" : "38c08537-13a5-4fa8-b2b8-4f95cc1872f4",
            "handler" : "isDeletenew"
          }, {
            "host" : "6abcf421-c987-4293-ab9f-1688b1481c63",
            "handler" : "isDeletenew"
          }, {
            "host" : "282b3fd7-1879-4e4f-96ed-67ccde0d2b0b",
            "handler" : "isDeletenew2"
          }, {
            "host" : "3dcdcc01-65a0-4fdf-8668-f274f7266ae7",
            "handler" : "isDeletenew2"
          } ],
          "code" : "DGMOMGLHQYSYMBZGLForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysymbzgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : {
            "root-viewmodel" : [ {
              "id" : "toolBarItem-8ph6",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "删除子表数据",
              "items" : [ ],
              "visible" : true,
              "click" : "rootviewmodelRemoveRows2",
              "usageMode" : "button",
              "modalConfig" : null
            } ]
          },
          "configs" : {
            "page" : {
              "header_6115" : [ "toolBarItem-8ph6" ]
            }
          }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "LoadData",
            "name" : "加载数据",
            "command" : "rootviewmodelLoadNavList1",
            "path" : "root-viewmodel.rootviewmodelLoadNavList1",
            "componentId" : "root-component"
          }, {
            "code" : "LoadData2",
            "name" : "关联用户加载数据",
            "command" : "rightdatagridcomponentviewmodelLoad1",
            "path" : "root-viewmodel.right-data-grid-component-viewmodel.rightdatagridcomponentviewmodelLoad1",
            "componentId" : "right-data-grid-component"
          }, {
            "code" : "AddActEmployee",
            "name" : "添加关联用户",
            "command" : "rootviewmodeladdActEmployee1",
            "path" : "root-viewmodel.rootviewmodeladdActEmployee1",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "tarEmployeeIds",
            "name" : "tarEmployeeIds",
            "state" : "employeeIds",
            "path" : "root-viewmodel.employeeIds"
          } ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLSYMBZGLWHForm-tnsg-component",
          "subscribeOn" : "SaveClick",
          "targetComponent" : "DGMOMGLHQYSYMBZGLForm",
          "invoke" : "LoadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        }, {
          "sourceComponent" : "DGMOMGLSYMBZGLGLYHForm-swr5-component",
          "subscribeOn" : "SaveClickEvent",
          "targetComponent" : "DGMOMGLHQYSYMBZGLForm",
          "invoke" : "LoadData2",
          "invokeComponentId" : "right-data-grid-component",
          "paramMappings" : [ {
            "sourceCode" : "employeeIds",
            "targetCode" : "tarEmployeeIds",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.employeeIds"
          } ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "4c28313f-4b46-4310-801f-94887066e621",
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
                "id" : "a408cc0f-4379-45a5-bb33-fef2103d3913",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"title\":\"班组管理维护\",\"cancelChanges\":true,\"width\":\"1000\",\"height\":\"400\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_1443",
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
                "id" : "2e39912e-3774-42d1-bf91-a3b9f1e20993",
                "label" : "rootviewmodelmymethod1",
                "name" : "自定义调用弹窗1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog3",
                  "defaultValue" : null
                }, {
                  "name" : "component",
                  "shownName" : "component",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                }, {
                  "name" : "dataGrid",
                  "shownName" : "dataGrid",
                  "value" : "left-data-grid",
                  "defaultValue" : null
                } ],
                "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
                "label" : "DGMOMGLHQYSYMBZGLForm_frm_Controller",
                "name" : "班组管理表单_frm_Controller"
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
                "id" : "0157eb74-7452-409c-b154-385703f23090",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/left-data-grid-component/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "rootviewmodelLoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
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
            "id" : "toolBarItem-utx6",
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
                "id" : "72efc86b-b0eb-4779-8aa8-b33680369487",
                "label" : "rootviewmodelmymethod2",
                "name" : "自定义调用弹窗2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog4",
                  "defaultValue" : null
                }, {
                  "name" : "component",
                  "shownName" : "component",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                }, {
                  "name" : "dataGrid",
                  "shownName" : "dataGrid",
                  "value" : "left-data-grid",
                  "defaultValue" : null
                } ],
                "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
                "label" : "DGMOMGLHQYSYMBZGLForm_frm_Controller",
                "name" : "班组管理表单_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-4mrv",
            "viewModelId" : "right-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "right-data-grid-component",
                "viewModelId" : "right-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "77ade1d5-4012-4e87-b4b9-10337618bccd",
                "label" : "rootviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/right-data-grid-component/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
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
            "id" : "toolBarItem-8w87",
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
                "id" : "282b3fd7-1879-4e4f-96ed-67ccde0d2b0b",
                "label" : "rootviewmodelisDeletenew21",
                "name" : "isDeletenew2\n逻辑删除1",
                "handlerName" : "isDeletenew2",
                "params" : [ {
                  "name" : "sonIds",
                  "shownName" : "sonIds",
                  "value" : "{UISTATE~/right-data-grid-component/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "component",
                  "shownName" : "component",
                  "value" : "right-data-grid-component",
                  "defaultValue" : null
                }, {
                  "name" : "dataGrid",
                  "shownName" : "dataGrid",
                  "value" : "right-data-grid",
                  "defaultValue" : null
                }, {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "1412c46a-eeb1-4cad-a263-21a7e0a7763f",
                "label" : "DGMOMGLHQYSYMBZGLForm_frm_Controller",
                "name" : "班组管理表单_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "list-filter-rycj",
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
                "id" : "5262555b-a5a7-435f-988b-095035c2d74b",
                "label" : "leftdatagridcomponentviewmodelFilter1",
                "name" : "过滤列表数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "rootviewmodelLoadNavList1",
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
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-8ph6",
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
                "id" : "f084b0c0-ae6f-4b84-97fb-7d4760ba50a7",
                "label" : "rootviewmodelRemoveRows2",
                "name" : "删除多行数据2",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/right-data-grid-component/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "LoadSubList1",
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
          "id" : "DGMOMGLSYMBZGLWHForm-tnsg-component",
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
          "containerId" : "modalcontainer_1443",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqysymbzgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "DGMOMGLSYMBZGLGLYHForm-swr5-component",
          "uri" : "3c68f84c-d654-4617-aeda-e6e7d1a6cfef",
          "name" : "班组管理关联用户表单",
          "code" : "DGMOMGLSYMBZGLGLYHForm",
          "fileName" : "DGMOMGLSYMBZGLGLYHForm.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "SaveClickEvent",
              "name" : "关联人员点击保存",
              "event" : "click",
              "path" : "multi-select-component.multi-select-layout.multi-select-toolbar-out.multi-select-toolbar.page-header-toolbar.button-save",
              "params" : [ {
                "code" : "employeeIds",
                "name" : "employeeIds",
                "value" : "{UISTATE~/#{multi-select-component}/ids}"
              } ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_5343",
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