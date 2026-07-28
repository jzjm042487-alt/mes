{
  "Header" : {
    "Code" : "TKList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
    "CertId" : null,
    "Name" : "题库列表",
    "FileName" : "TKList.frm",
    "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "题库列表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "f18e7f0c-8be8-4177-b6ce-5c8a0d159ade",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "2a0d4ba5-eea4-4f6f-bdcf-2978f806275e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
      "Code" : "TKList.frm",
      "Name" : "TKList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "f18e7f0c-8be8-4177-b6ce-5c8a0d159ade",
    "Contents" : {
      "module" : {
        "id" : "TKList",
        "code" : "TKList",
        "name" : "题库列表",
        "caption" : "题库列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-08-06T09:07:28.309Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "40f21e4d-3427-4ad4-8ca0-0c3349b5f49c",
          "eapiCode" : "TKList_frm",
          "eapiName" : "题库列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "voPath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "entities" : [ {
            "name" : "题库主表",
            "id" : "6b6ed54f-7037-4b74-b7f9-6aea50c14f64",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "name" : "题库明细表",
                "id" : "0545019b-5c48-4b20-8c95-32f84819361c",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "name" : "主键",
                    "id" : "48ea3fd9-5f6c-4af6-809c-d7207a3c6fa9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "originalId" : "48ea3fd9-5f6c-4af6-809c-d7207a3c6fa9",
                    "label" : "id",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "name" : "上级对象主键",
                    "id" : "94a59674-b4b9-4ce9-9258-9a65167db5f4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "originalId" : "94a59674-b4b9-4ce9-9258-9a65167db5f4",
                    "label" : "parentID",
                    "code" : "ParentID"
                  }, {
                    "$type" : "ComplexField",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "116d5ed7-7cef-4472-bcfa-145e4a43f503",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo116d",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "name" : "创建人",
                        "id" : "116d5ed7-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "code" : "CreatedBy"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "name" : "创建时间",
                        "id" : "116d5ed7-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "code" : "CreatedOn"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "name" : "最后修改人",
                        "id" : "116d5ed7-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "code" : "LastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "name" : "最后修改时间",
                        "id" : "116d5ed7-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "code" : "LastChangedOn"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingPath" : "momCreateEdit.createdById",
                        "bindingField" : "momCreateEdit_CreatedById",
                        "name" : "创建人ID",
                        "id" : "116d5ed7-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                        "label" : "createdById",
                        "code" : "CreatedById"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "name" : "最后修改人ID",
                        "id" : "116d5ed7-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                        "label" : "lastChangedById",
                        "code" : "LastChangedById"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "originalId" : "116d5ed7-7cef-4472-bcfa-145e4a43f503",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "e710a42e-a509-48af-8158-b3662014bf21",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "originalId" : "e710a42e-a509-48af-8158-b3662014bf21",
                    "label" : "momDataState",
                    "code" : "MomDataState"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momOption",
                    "bindingField" : "momOption",
                    "name" : "选项",
                    "id" : "5ab7f24a-5d7e-41d2-b0a3-bad7543dbd4d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomOption",
                    "originalId" : "5ab7f24a-5d7e-41d2-b0a3-bad7543dbd4d",
                    "label" : "momOption",
                    "code" : "MomOption"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "correctAnswer",
                    "bindingField" : "correctAnswer",
                    "name" : "正确答案",
                    "id" : "a0c70676-1157-457e-9133-0ceb8e8bbc92",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 500,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "correctAnswer",
                    "originalId" : "a0c70676-1157-457e-9133-0ceb8e8bbc92",
                    "label" : "correctAnswer",
                    "code" : "correctAnswer"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "analysis",
                    "bindingField" : "analysis",
                    "name" : "解析",
                    "id" : "90ac016b-e9ca-48e4-80c8-8d05a92d1df3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 500,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "analysis",
                    "originalId" : "90ac016b-e9ca-48e4-80c8-8d05a92d1df3",
                    "label" : "analysis",
                    "code" : "analysis"
                  } ],
                  "primary" : "id",
                  "name" : "DGMOMGLSYMTKMXB",
                  "displayName" : "题库明细表"
                },
                "label" : "dgmomglsymtkmxbs",
                "code" : "DGMOMGLSYMTKMXB"
              } ],
              "fields" : [ {
                "$type" : "SimpleField",
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键",
                "id" : "f7303045-9e76-4201-8f57-952657e52025",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "f7303045-9e76-4201-8f57-952657e52025",
                "label" : "id",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本",
                "id" : "96e1ce2d-71fd-4654-82cd-9f314e26fd23",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "96e1ce2d-71fd-4654-82cd-9f314e26fd23",
                "label" : "version",
                "code" : "Version"
              }, {
                "$type" : "ComplexField",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "5a076871-da5c-4b19-baf0-92c557b71de5",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo5a07",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人",
                    "id" : "5a076871-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间",
                    "id" : "5a076871-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人",
                    "id" : "5a076871-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "5a076871-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.createdById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "name" : "创建人ID",
                    "id" : "5a076871-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "label" : "createdById",
                    "code" : "CreatedById"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "name" : "最后修改人ID",
                    "id" : "5a076871-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "label" : "lastChangedById",
                    "code" : "LastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "5a076871-da5c-4b19-baf0-92c557b71de5",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "32422dfa-53fb-4c81-abfd-38296546aa65",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "32422dfa-53fb-4c81-abfd-38296546aa65",
                "label" : "momDataState",
                "code" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "topic",
                "bindingField" : "topic",
                "name" : "题目",
                "id" : "8d6f15d7-5df4-4a6e-8774-372b4ea02a88",
                "type" : {
                  "$type" : "StringType",
                  "length" : 1000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "topic",
                "originalId" : "8d6f15d7-5df4-4a6e-8774-372b4ea02a88",
                "label" : "topic",
                "code" : "topic"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "topicType",
                "bindingField" : "topicType",
                "name" : "题目类型",
                "id" : "d3f43423-e9da-49a6-9d8c-c006f43dda92",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "topicType",
                "originalId" : "d3f43423-e9da-49a6-9d8c-c006f43dda92",
                "label" : "topicType",
                "code" : "topicType"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "grade",
                "bindingField" : "grade",
                "name" : "等级",
                "id" : "2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "grade",
                "originalId" : "2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da",
                "label" : "grade",
                "code" : "grade"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "bindingPath" : "knowledgePoints",
                "bindingField" : "knowledgePoints",
                "name" : "知识点",
                "id" : "5ecad578-097c-4f90-b86a-64b977c70ae3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 500,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "knowledgePoints",
                "originalId" : "5ecad578-097c-4f90-b86a-64b977c70ae3",
                "label" : "knowledgePoints",
                "code" : "knowledgePoints"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLSYMTKB",
              "displayName" : "题库主表"
            },
            "label" : "dgmomglsymtkbs",
            "code" : "DGMOMGLSYMTKB"
          } ],
          "name" : "题库列表_frm",
          "id" : "0f2c18a6-b8bd-4dc4-a3e0-4b3ad85afc36",
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/TKList_frm",
          "code" : "TKList_frm",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "题库主表",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1816a582-c1ba-44fc-91b9-38882ffa0439",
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
            "id" : "18aec490-c4e7-44fe-bff1-646e1ddfc14c",
            "code" : "rootRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "cc214810-1dbb-49b3-9077-da0182cbb1c5",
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
              "value" : "modalcontainer_0366",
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
            "id" : "e4493077-116e-4a7b-bb55-f82b1b9dfcf1",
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
              "value" : "modalcontainer_0366",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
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
            "id" : "375b8e4e-115b-4181-95d5-ac28a7ef2734",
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
              "value" : "modalcontainer_0366",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableValidation" : false,
          "enableUnifiedSession" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "题库主表",
          "fields" : [ {
            "type" : "Form",
            "id" : "8d6f15d7-5df4-4a6e-8774-372b4ea02a88",
            "fieldName" : "topic",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d3f43423-e9da-49a6-9d8c-c006f43dda92",
            "fieldName" : "topicType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "disabled" : false,
                  "value" : "0",
                  "name" : "单选"
                }, {
                  "disabled" : false,
                  "value" : "1",
                  "name" : "多选"
                }, {
                  "disabled" : false,
                  "value" : "2",
                  "name" : "判断"
                }, {
                  "disabled" : false,
                  "value" : "3",
                  "name" : "计算题"
                }, {
                  "disabled" : false,
                  "value" : "4",
                  "name" : "解答题"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da",
            "fieldName" : "grade",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5ecad578-097c-4f90-b86a-64b977c70ae3",
            "fieldName" : "knowledgePoints",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "commands" : [ {
            "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "code" : "LoadNavList1",
            "name" : "加载导航列表数据",
            "params" : [ ],
            "handlerName" : "LoadNavList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "code" : "LoadSubList1",
            "name" : "加载子列表数据",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/#{left-data-grid-component}/id}"
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "#{right-data-grid-component}"
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadNavList1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "da7bc5ca-f206-4a7f-b6eb-b0dabc29afa2",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "rootviewmodelFilter1"
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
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
          "name" : "题库明细表",
          "fields" : [ {
            "type" : "Form",
            "id" : "5ab7f24a-5d7e-41d2-b0a3-bad7543dbd4d",
            "fieldName" : "momOption",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a0c70676-1157-457e-9133-0ceb8e8bbc92",
            "fieldName" : "correctAnswer",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "disabled" : false,
                  "value" : "0",
                  "name" : "否"
                }, {
                  "disabled" : false,
                  "value" : "1",
                  "name" : "是"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "90ac016b-e9ca-48e4-80c8-8d05a92d1df3",
            "fieldName" : "analysis",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglsymtkmxbs/id}"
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
          "bindTo" : "/dgmomglsymtkmxbs",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'题库列表'}}</h4>",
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
                    "disable" : false,
                    "text" : "新增",
                    "visible" : true,
                    "click" : "rootOpenDialog1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "click" : "rootOpenDialog2",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "查看",
                    "visible" : true,
                    "click" : "rootOpenDialog3",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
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
                    "click" : "rootRemoveRows1",
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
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
                    "visible" : true,
                    "__parentId__" : "content-list"
                  } ],
                  "visible" : true,
                  "__parentId__" : "content-splitter"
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
                    "visible" : true,
                    "__parentId__" : "content-main"
                  }, {
                    "id" : "modalcontainer_0366",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "TKWH-oq2v-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "TKWH-oq2v-component-TKWH-root-component",
                    "__parentId__" : "content-main"
                  } ],
                  "visible" : true,
                  "resizable" : false,
                  "resizeHandlers" : "",
                  "__parentId__" : "content-splitter"
                } ],
                "visible" : true,
                "orientation" : "horizontal",
                "__parentId__" : "main-container"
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
              "id" : "list-filter-container-zgaf",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-zgaf",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "8d6f15d7-5df4-4a6e-8774-372b4ea02a88",
                  "labelCode" : "topic",
                  "code" : "topic",
                  "name" : "题目",
                  "control" : {
                    "id" : "8d6f15d7-5df4-4a6e-8774-372b4ea02a88",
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
                  "id" : "d3f43423-e9da-49a6-9d8c-c006f43dda92",
                  "labelCode" : "topicType",
                  "code" : "topicType",
                  "name" : "题目类型",
                  "control" : {
                    "id" : "d3f43423-e9da-49a6-9d8c-c006f43dda92",
                    "controltype" : "dropdown",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "value" : "0",
                      "name" : "单选"
                    }, {
                      "value" : "1",
                      "name" : "多选"
                    }, {
                      "value" : "2",
                      "name" : "判断"
                    }, {
                      "value" : "3",
                      "name" : "计算题"
                    }, {
                      "value" : "4",
                      "name" : "解答题"
                    } ]
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da",
                  "labelCode" : "grade",
                  "code" : "grade",
                  "name" : "等级",
                  "control" : {
                    "id" : "2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da",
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
                "defaultEmptyValueSearch" : false,
                "__parentId__" : "list-filter-container-zgaf"
              } ],
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "left-data-grid-section"
            }, {
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglsymtkbs",
              "fields" : [ {
                "id" : "topic_8d6f15d7_4ohj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "题目",
                "captionTemplate" : null,
                "dataField" : "topic",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "topic",
                  "field" : "8d6f15d7-5df4-4a6e-8774-372b4ea02a88",
                  "fullPath" : "topic"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "topicType_d3f43423_u1pp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "题目类型",
                "captionTemplate" : null,
                "dataField" : "topicType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "topicType",
                  "field" : "d3f43423-e9da-49a6-9d8c-c006f43dda92",
                  "fullPath" : "topicType"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "value" : "0",
                  "name" : "单选"
                }, {
                  "disabled" : false,
                  "value" : "1",
                  "name" : "多选"
                }, {
                  "disabled" : false,
                  "value" : "2",
                  "name" : "判断"
                }, {
                  "disabled" : false,
                  "value" : "3",
                  "name" : "计算题"
                }, {
                  "disabled" : false,
                  "value" : "4",
                  "name" : "解答题"
                } ],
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
                "colTemplate" : "<div>\r\n     <span *ngIf=\"ctx.rowData['topicType'] == '0'\">单选</span>\r\n     <span *ngIf=\"ctx.rowData['topicType'] == '1'\">多选</span>\r\n     <span *ngIf=\"ctx.rowData['topicType'] == '2'\">判断</span>\r\n     <span *ngIf=\"ctx.rowData['topicType'] == '3'\">计算题</span>\r\n     <span *ngIf=\"ctx.rowData['topicType'] == '4'\">解答题</span>\r\n     \r\n</div>",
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "grade_2bfcb3e6_6vhy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "等级",
                "captionTemplate" : null,
                "dataField" : "grade",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "grade",
                  "field" : "2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da",
                  "fullPath" : "grade"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "knowledgePoints_5ecad578_l2v2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "知识点",
                "captionTemplate" : null,
                "dataField" : "knowledgePoints",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "knowledgePoints",
                  "field" : "5ecad578-097c-4f90-b86a-64b977c70ae3",
                  "fullPath" : "knowledgePoints"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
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
              "emptyDataHeight" : 240,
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
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "__parentId__" : "left-data-grid-section"
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "left-data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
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
              "dataSource" : "dgmomglsymtkmxbs",
              "fields" : [ {
                "id" : "momOption_5ab7f24a_rjaq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "选项",
                "captionTemplate" : null,
                "dataField" : "momOption",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOption",
                  "field" : "5ab7f24a-5d7e-41d2-b0a3-bad7543dbd4d",
                  "fullPath" : "MomOption"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "correctAnswer_a0c70676_6sba",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "正确答案",
                "captionTemplate" : null,
                "dataField" : "correctAnswer",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "correctAnswer",
                  "field" : "a0c70676-1157-457e-9133-0ceb8e8bbc92",
                  "fullPath" : "correctAnswer"
                },
                "enumData" : [ {
                  "disabled" : false,
                  "value" : "0",
                  "name" : "否"
                }, {
                  "disabled" : false,
                  "value" : "1",
                  "name" : "是"
                } ],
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
                "colTemplate" : "<div>\r\n     <span *ngIf=\"ctx.rowData['correctAnswer'] == '0'\">否</span>\r\n     <span *ngIf=\"ctx.rowData['correctAnswer'] == '1'\">是</span>\r\n\r\n     \r\n</div>",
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
              }, {
                "id" : "analysis_90ac016b_o8d3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "解析",
                "captionTemplate" : null,
                "dataField" : "analysis",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "analysis",
                  "field" : "90ac016b-e9ca-48e4-80c8-8d05a92d1df3",
                  "fullPath" : "analysis"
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
                "visibleControlledByRules" : true,
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "localizationType" : "Date"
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
              "showLineNumber" : false,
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
              "emptyDataHeight" : 240,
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
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "allowEmpty" : true,
              "__parentId__" : "right-data-grid-section"
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "right-data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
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
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/webcmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "da7bc5ca-f206-4a7f-b6eb-b0dabc29afa2",
            "handler" : "Filter"
          }, {
            "host" : "18aec490-c4e7-44fe-bff1-646e1ddfc14c",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "1816a582-c1ba-44fc-91b9-38882ffa0439",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "cc214810-1dbb-49b3-9077-da0182cbb1c5",
            "handler" : "openDialog"
          }, {
            "host" : "e4493077-116e-4a7b-bb55-f82b1b9dfcf1",
            "handler" : "openDialog"
          }, {
            "host" : "375b8e4e-115b-4181-95d5-ac28a7ef2734",
            "handler" : "openDialog"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-tk-front",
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
            "command" : "LoadNavList1",
            "path" : "root-viewmodel.left-data-grid-component-viewmodel.LoadNavList1",
            "componentId" : "left-data-grid-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "TKWH-oq2v-component",
          "subscribeOn" : "saveClick",
          "targetComponent" : "TKList",
          "invoke" : "load",
          "invokeComponentId" : "left-data-grid-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "f18e7f0c-8be8-4177-b6ce-5c8a0d159ade",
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
                "id" : "cc214810-1dbb-49b3-9077-da0182cbb1c5",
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
                  "value" : "modalcontainer_0366",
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
                "id" : "e4493077-116e-4a7b-bb55-f82b1b9dfcf1",
                "label" : "rootOpenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0366",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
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
                "id" : "375b8e4e-115b-4181-95d5-ac28a7ef2734",
                "label" : "rootOpenDialog3",
                "name" : "弹出窗口3",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0366",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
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
                "id" : "18aec490-c4e7-44fe-bff1-646e1ddfc14c",
                "label" : "rootRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "",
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
            "id" : "list-filter-zgaf",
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
                "id" : "da7bc5ca-f206-4a7f-b6eb-b0dabc29afa2",
                "label" : "leftdatagridcomponentviewmodelFilter1",
                "name" : "过滤列表数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "rootviewmodelFilter1"
                }, {
                  "name" : "frameId",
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
                  "value" : "{DATA~/#{left-data-grid-component}/id}"
                }, {
                  "name" : "frameId",
                  "shownName" : "子列表组件标识",
                  "value" : "#{right-data-grid-component}"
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
                  "value" : "LoadNavList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}"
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
                  "value" : "LoadNavList1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{left-data-grid-component}"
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
                "params" : [ ],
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
          "id" : "TKWH-oq2v-component",
          "uri" : "11f3b4bc-29ac-44de-86ae-a2ef50d6c3ab",
          "name" : "题库维护",
          "code" : "TKWH",
          "fileName" : "TKWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveClick",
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
          "containerId" : "modalcontainer_0366",
          "useIsolateJs" : false,
          "projectName" : "bo-tk-front",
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
        "formRulePushMode" : "pushToVO",
        "combineFormMode" : "strict",
        "enableServerSideChangeDetection" : false
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/tk/bo-tk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}