{
  "Header" : {
    "Code" : "DGMOMGLHQYBZXZGLList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
    "CertId" : null,
    "Name" : "班组小组管理列表",
    "FileName" : "DGMOMGLHQYBZXZGLList.frm",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "bbe14739-10b3-43bb-9b5d-b4b09581db0e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b313b22b-a92e-42b4-95a0-39bc5e0e8d0c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
      "Code" : "DGMOMGLHQYBZXZGLList.frm",
      "Name" : "DGMOMGLHQYBZXZGLList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "bbe14739-10b3-43bb-9b5d-b4b09581db0e",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYBZXZGLList",
        "code" : "DGMOMGLHQYBZXZGLList",
        "name" : "班组小组管理列表",
        "caption" : "班组小组管理列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-04-16T07:13:34.446Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "ace3f45f-e98c-4e97-8d24-f437af87c415",
          "eapiCode" : "DGMOMGLHQYBZXZGLList_frm",
          "eapiName" : "班组小组管理列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "code" : "DGMOMGLHQYBZXZGLList_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYBZXZGLList_frm",
          "entities" : [ {
            "code" : "DGMOMGLHQYXZBZGL",
            "name" : "班组小组管理",
            "id" : "17b152e7-1f2b-4740-884d-912ea7541c42",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ {
                "code" : "DGMOMGLHQYXZBZGLRY",
                "name" : "班组小组管理人员",
                "id" : "453a224a-b30c-4ed6-b245-8f1fc5b89623",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "ID",
                    "name" : "主键",
                    "id" : "55ee7835-b574-4dde-96f3-c08bfd3e741d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "label" : "id",
                    "originalId" : "55ee7835-b574-4dde-96f3-c08bfd3e741d"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "ParentID",
                    "name" : "上级对象主键",
                    "id" : "e36698f4-0e70-43bd-9a52-74e7b316a2c0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "label" : "parentID",
                    "originalId" : "e36698f4-0e70-43bd-9a52-74e7b316a2c0"
                  }, {
                    "$type" : "ComplexField",
                    "code" : "MomEmployeeId",
                    "name" : "小组人员Id",
                    "id" : "9ecf9be8-5340-4491-b408-68720ea6ef9d",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momEmployeeId",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "MomEmployeeId",
                        "name" : "小组人员Id",
                        "id" : "e8d866c3-a837-4577-8c8b-f90c4ac74aff",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId",
                        "label" : "momEmployeeId",
                        "originalId" : "e8d866c3-a837-4577-8c8b-f90c4ac74aff"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "ID",
                        "name" : "ID",
                        "id" : "2f792b58-e2ed-4370-84e6-9808327c55b9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                        "label" : "momEmployeeId_ID",
                        "originalId" : "2f792b58-e2ed-4370-84e6-9808327c55b9"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "Name",
                        "name" : "名称",
                        "id" : "c51cd87f-62e9-44c0-b8e0-28b3b61a0457",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                        "label" : "momEmployeeId_Name",
                        "originalId" : "c51cd87f-62e9-44c0-b8e0-28b3b61a0457"
                      } ],
                      "name" : "GspUserE8d8",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId",
                    "label" : "momEmployeeId",
                    "originalId" : "9ecf9be8-5340-4491-b408-68720ea6ef9d"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "MomPosition",
                    "name" : "用户岗位",
                    "id" : "03d36c33-6ed5-42c6-99ea-a064e19efdb1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomPosition",
                    "bindingField" : "momPosition",
                    "bindingPath" : "momPosition",
                    "label" : "momPosition",
                    "originalId" : "03d36c33-6ed5-42c6-99ea-a064e19efdb1"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "MomDataState",
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "ac726e1d-f8b2-4476-8293-7d9df6f7971a",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "label" : "momDataState",
                    "originalId" : "ac726e1d-f8b2-4476-8293-7d9df6f7971a"
                  }, {
                    "$type" : "ComplexField",
                    "code" : "MomCreateEdit",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "4362fdf9-46c4-4ef8-9fa6-559fed70a789",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo4362",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "CreatedBy",
                        "name" : "创建人",
                        "id" : "4362fdf9-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "label" : "createdBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "CreatedOn",
                        "name" : "创建时间",
                        "id" : "4362fdf9-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "label" : "createdOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "LastChangedBy",
                        "name" : "最后修改人",
                        "id" : "4362fdf9-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "label" : "lastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "code" : "LastChangedOn",
                        "name" : "最后修改时间",
                        "id" : "4362fdf9-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "label" : "lastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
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
                        "id" : "4362fdf9-a671-4a90-82ba-273972ffa1ab",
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
                        "id" : "4362fdf9-bc80-478d-a669-a4728588686c",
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
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "4362fdf9-46c4-4ef8-9fa6-559fed70a789"
                  } ],
                  "name" : "DGMOMGLHQYXZBZGLRY",
                  "displayName" : "班组小组管理人员"
                },
                "label" : "dgmomglhqyxzbzglrys"
              } ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "ID",
                "name" : "主键",
                "id" : "9c2cf49d-69e1-40b0-9ed0-957c54621303",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "label" : "id",
                "originalId" : "9c2cf49d-69e1-40b0-9ed0-957c54621303"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "Version",
                "name" : "版本",
                "id" : "89dbbbe4-b5b1-465e-ab95-b9e9bc99b3e9",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "label" : "version",
                "originalId" : "89dbbbe4-b5b1-465e-ab95-b9e9bc99b3e9"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "MomGroupName",
                "name" : "小组名称",
                "id" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomGroupName",
                "bindingField" : "momGroupName",
                "bindingPath" : "momGroupName",
                "label" : "momGroupName",
                "originalId" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2"
              }, {
                "$type" : "ComplexField",
                "code" : "MomTeamGroupId",
                "name" : "班组管理Id",
                "id" : "f184e7a1-4b2f-493e-99f9-7e3fe8d6ccde",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "momTeamGroupId",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "MomTeamGroupId",
                    "name" : "班组管理Id",
                    "id" : "a6dc6d33-4d87-474b-8c1e-3975f8a9b662",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamGroupId.MomTeamGroupId",
                    "bindingField" : "momTeamGroupId",
                    "bindingPath" : "momTeamGroupId.momTeamGroupId",
                    "label" : "momTeamGroupId",
                    "originalId" : "a6dc6d33-4d87-474b-8c1e-3975f8a9b662"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "ID",
                    "name" : "主键",
                    "id" : "a49cbe23-5a65-4987-9b58-dcbfc3734842",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamGroupId.MomTeamGroupId_ID",
                    "bindingField" : "momTeamGroupId_MomTeamGroupId_ID",
                    "bindingPath" : "momTeamGroupId.momTeamGroupId_ID",
                    "label" : "momTeamGroupId_ID",
                    "originalId" : "a49cbe23-5a65-4987-9b58-dcbfc3734842"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "MomTeamName",
                    "name" : "班组名称",
                    "id" : "783f721d-2603-484c-a367-af5a59dbfac1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamGroupId.MomTeamGroupId_MomTeamName",
                    "bindingField" : "momTeamGroupId_MomTeamGroupId_MomTeamName",
                    "bindingPath" : "momTeamGroupId.momTeamGroupId_MomTeamName",
                    "label" : "momTeamGroupId_MomTeamName",
                    "originalId" : "783f721d-2603-484c-a367-af5a59dbfac1"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "MomTeamCode",
                    "name" : "班组编码",
                    "id" : "dc301ad6-1590-43cc-a7dc-d13ceaa666c7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamGroupId.MomTeamGroupId_MomTeamCode",
                    "bindingField" : "momTeamGroupId_MomTeamGroupId_MomTeamCode",
                    "bindingPath" : "momTeamGroupId.momTeamGroupId_MomTeamCode",
                    "label" : "momTeamGroupId_MomTeamCode",
                    "originalId" : "dc301ad6-1590-43cc-a7dc-d13ceaa666c7"
                  } ],
                  "name" : "DGMOMGLHQYBZGLA6dc",
                  "displayName" : "班组管理"
                },
                "path" : "MomTeamGroupId",
                "bindingField" : "momTeamGroupId",
                "bindingPath" : "momTeamGroupId",
                "label" : "momTeamGroupId",
                "originalId" : "f184e7a1-4b2f-493e-99f9-7e3fe8d6ccde"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "code" : "MomDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "b9be3da5-9500-4539-b3f6-b0470e530710",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "label" : "momDataState",
                "originalId" : "b9be3da5-9500-4539-b3f6-b0470e530710"
              }, {
                "$type" : "ComplexField",
                "code" : "MomCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "bd7d990d-9817-46bc-b481-16245080c8d1",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoBd7d",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "CreatedBy",
                    "name" : "创建人",
                    "id" : "bd7d990d-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "CreatedOn",
                    "name" : "创建时间",
                    "id" : "bd7d990d-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "LastChangedBy",
                    "name" : "最后修改人",
                    "id" : "bd7d990d-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "code" : "LastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "bd7d990d-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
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
                    "id" : "bd7d990d-a671-4a90-82ba-273972ffa1ab",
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
                    "id" : "bd7d990d-bc80-478d-a669-a4728588686c",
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
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "bd7d990d-9817-46bc-b481-16245080c8d1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "班组能否编辑",
                "id" : "96d9b4e9-e187-4891-ad96-d7a63e718a26",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "editflag",
                "label" : "editflag",
                "code" : "editflag",
                "bindingField" : "editflag",
                "bindingPath" : "editflag",
                "originalId" : "96d9b4e9-e187-4891-ad96-d7a63e718a26"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "是否为默认小组",
                "id" : "53efe74c-d0f1-4c2d-b9fe-0a1fb078742e",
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
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "path" : "MomIsDefaultTeam",
                "label" : "momIsDefaultTeam",
                "originalId" : "53efe74c-d0f1-4c2d-b9fe-0a1fb078742e",
                "code" : "MomIsDefaultTeam",
                "bindingField" : "momIsDefaultTeam",
                "bindingPath" : "momIsDefaultTeam"
              } ],
              "name" : "DGMOMGLHQYXZBZGL",
              "displayName" : "班组小组管理"
            },
            "label" : "dgmomglhqyxzbzgls"
          } ],
          "name" : "班组小组管理列表_frm",
          "id" : "f6e1c6a3-eca2-4a8b-95c9-2da6d17d7294",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceType" : "vo"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYBZXZGLList_state_machine",
          "name" : "班组小组管理列表_frm",
          "uri" : "b5015e82-7312-4052-ab00-48e375dbb847",
          "code" : "DGMOMGLHQYBZXZGLList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组小组管理",
          "fields" : [ {
            "type" : "Variable",
            "id" : "38a9402d-edcf-4bcf-9b02-56330c364f30",
            "fieldName" : "userinfo",
            "groupId" : "",
            "groupName" : ""
          } ],
          "stateMachine" : "DGMOMGLHQYBZXZGLList_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "取消后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8a38f088-4690-4d9f-9c84-8e015ad1ccb7",
            "code" : "userInfoLookupPicked",
            "name" : "userHelp帮助后事件",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "userInfoLookupPicked",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ecd5d9a0-a03d-4b00-9c48-52d6211676f9",
            "code" : "rootviewmodelbatchAppendByPathBasedOnHelpSelections1",
            "name" : "批量新增从表/从从表1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}",
              "defaultValue" : null
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "batchAppendByPathBasedOnHelpSelections",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ae716b4a-f290-4c7e-b4ee-c01ba663e6fb",
            "code" : "rootviewmodelopenHiddenHelp1",
            "name" : "参照帮助批量新增数据1",
            "params" : [ {
              "name" : "helpId",
              "shownName" : "帮助元数据标识",
              "value" : "helpId",
              "defaultValue" : null
            } ],
            "handlerName" : "openHiddenHelp",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "afe18044-fd04-43db-bcdf-437e5d06d0fe",
            "code" : "userinfoLookupPicking2",
            "name" : "helpId帮助前事件2",
            "params" : [ ],
            "handlerName" : "userinfoLookupPicking2",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "398278f1-2dd1-4d63-881b-cc5c1a1ce614",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
            "id" : "e2641fa0-4e5d-441a-a706-61980e62a0cb",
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
            "id" : "29af63ad-0e45-4368-84c2-2c517bbd51ac",
            "code" : "toolBarItemClick",
            "name" : "关联用户点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e3d3c4ac-b289-4005-a909-b403a4dfee87",
            "code" : "toolBarItemClick2",
            "name" : "新增点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ce85a738-7974-44c3-af68-fddcf3c22fb2",
            "code" : "toolBarItemClick3",
            "name" : "默认小组点击事件3",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "teamId",
              "shownName" : "teamId",
              "value" : "{DATA~/#{data-grid-component}/momTeamGroupId/momTeamGroupId}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "7e07db78-b02e-483f-a9e7-8bd85588218a",
            "code" : "toolBarItemClick4",
            "name" : "取消默认点击事件4",
            "params" : [ ],
            "handlerName" : "toolBarItemClick4",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "07d8118b-0cde-4da3-87d5-8d4fad5fe3de",
            "code" : "rootviewmodelSave1",
            "name" : "保存变更1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "{\"showMessage\":false}",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "aacdbe3f-a196-41d8-89a2-2b6e9930e0fc",
            "code" : "rootviewmodelmysave1",
            "name" : "保存1",
            "params" : [ ],
            "handlerName" : "mysave",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "38a9402d-edcf-4bcf-9b02-56330c364f30",
            "code" : "userinfo",
            "name" : "userinfo",
            "type" : "Object",
            "category" : "locale"
          }, {
            "id" : "db172b83-ada2-4050-9d04-2aaf45282e4e",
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
          "name" : "班组小组管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
            "fieldName" : "momGroupName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "783f721d-2603-484c-a367-af5a59dbfac1",
            "fieldName" : "momTeamGroupId_MomTeamGroupId_MomTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYXZBZGL.momTeamGroupId_MomTeamGroupId_MomTeamName",
                  "displayName" : "班组帮助hqy",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momTeamName",
                "displayType" : "List",
                "mapFields" : "{'id':'momTeamGroupId.momTeamGroupId','momTeamName':'momTeamGroupId.momTeamGroupId_MomTeamName','momTeamCode':'momTeamGroupId.momTeamGroupId_MomTeamCode'}",
                "helpId" : "012e4902-252b-4b36-b273-b2958b514906"
              },
              "name" : "班组名称",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bd7d990d-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bd7d990d-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bd7d990d-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "bd7d990d-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "53efe74c-d0f1-4c2d-b9fe-0a1fb078742e",
            "fieldName" : "momIsDefaultTeam",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "change",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Load1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "a427baae-d0bb-4c8f-bc58-4e8a54e022fd",
            "code" : "dataGridBeforeSelect",
            "name" : "表格选中前事件",
            "params" : [ {
              "name" : "is",
              "shownName" : "is",
              "value" : "{DATA~/#{data-grid-component}/momGroupName}"
            } ],
            "handlerName" : "dataGridBeforeSelect",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "isInvalid" : true,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "126ee972-4771-4f6a-b422-d01b77819acd",
            "code" : "dataGridRowClick",
            "name" : "表格行点击事件",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/id}"
            } ],
            "handlerName" : "dataGridRowClick",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "811b0552-d801-4eb0-b669-08d8def24578",
            "code" : "momIsDefaultTeamValueChanged",
            "name" : "是否为默认小组值变化事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{data-grid-component}/momIsDefaultTeam}"
            } ],
            "handlerName" : "momIsDefaultTeamValueChanged",
            "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : true,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-ri03",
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
                "id" : "query-scheme-ri03",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "783f721d-2603-484c-a367-af5a59dbfac1",
                  "labelCode" : "MomTeamGroupId.MomTeamGroupId_MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "783f721d-2603-484c-a367-af5a59dbfac1",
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
                  "id" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
                  "labelCode" : "MomGroupName",
                  "code" : "MomGroupName",
                  "name" : "小组名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "783f721d-2603-484c-a367-af5a59dbfac1",
                  "labelCode" : "MomTeamGroupId.MomTeamGroupId_MomTeamName",
                  "code" : "MomTeamName",
                  "name" : "班组名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "783f721d-2603-484c-a367-af5a59dbfac1",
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
                  "id" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
                  "labelCode" : "MomGroupName",
                  "code" : "MomGroupName",
                  "name" : "小组名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "DGMOMGLHQYBZXZGLList",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootviewmodelFilter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选",
                "openAdvancedMode" : false,
                "queryAfterValueChange" : false,
                "hideOrgselector" : false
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'班组小组管理列表'}}</h4>"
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
                    "click" : "toolBarItemClick2",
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
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "rootviewmodelmysave1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "取消",
                    "visible" : true,
                    "click" : "Cancel1",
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
                    "id" : "toolBarItem-xlok",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "关联用户",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-wcpt",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "默认小组",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick3",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-rryu",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "取消默认",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick4",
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
              }, {
                "id" : "HiddenContainer-form",
                "type" : "HiddenContainer",
                "appearance" : {
                  "class" : "d-flex flex-wrap  flex-fill"
                },
                "border" : null,
                "font" : null,
                "margin" : null,
                "padding" : null,
                "size" : null,
                "contents" : [ {
                  "id" : "helpId",
                  "type" : "LookupEdit",
                  "title" : "helpId",
                  "appearance" : {
                    "class" : "col-12"
                  },
                  "border" : null,
                  "font" : null,
                  "margin" : null,
                  "padding" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Variable",
                    "path" : "userinfo",
                    "field" : "38a9402d-edcf-4bcf-9b02-56330c364f30",
                    "fullPath" : "userinfo"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "dataSource" : {
                    "uri" : "root-viewmodel.userinfo",
                    "displayName" : "系统用户帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "name",
                  "valueField" : "id",
                  "displayType" : "List",
                  "multiSelect" : true,
                  "pageSize" : 20,
                  "pageIndex" : null,
                  "pagination" : null,
                  "dialogTitle" : "",
                  "showMaxButton" : null,
                  "showCloseButton" : null,
                  "resizable" : null,
                  "buttonAlign" : null,
                  "mapFields" : "{'id':'userinfo'}",
                  "lookupPicking" : "userinfoLookupPicking2",
                  "lookupPicked" : "userInfoLookupPicked",
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : true,
                  "clear" : null,
                  "helpId" : "dd07020a-d432-4ecb-9303-ab8f8eef33f4",
                  "expandLevel" : -1,
                  "isRecordSize" : false,
                  "lookupStyle" : "popup",
                  "enableFullTree" : false,
                  "loadTreeDataType" : "default",
                  "isTextArea" : null,
                  "holdPlace" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "titleSourceType" : "static",
                  "enableClear" : true,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "useExtendInfo" : false,
                  "textAlign" : "left",
                  "selectFirstInNav" : false,
                  "loadDataWhenOpen" : true,
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "onlySelectLeaf" : "default",
                  "pageList" : "10,20,30,50",
                  "viewType" : "text",
                  "autoHeight" : false,
                  "showHeader" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "enableToSelect" : true,
                  "tabindex" : -1,
                  "extInfoFields" : null,
                  "extInfoFormatter" : null,
                  "customFormatter" : null,
                  "customNavFormatter" : null,
                  "maxHeight" : 500,
                  "autoWidth" : true,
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
                  "labelAutoOverflow" : false,
                  "lookupPickingExpression" : null,
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ","
                } ],
                "controlsInline" : false,
                "visible" : true,
                "formAutoIntl" : true,
                "draggable" : false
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
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
              }, {
                "id" : "externalcontainer_6549",
                "type" : "ExternalContainer",
                "appearance" : {
                  "class" : "position-relative",
                  "style" : "height:45%;width:100%"
                },
                "visible" : true,
                "useIsolateJs" : true,
                "externalCmp" : "DGMOMGLHQYBZXZGLRYList-cp9b-component",
                "component" : "DGMOMGLHQYBZXZGLRYList-cp9b-component-DGMOMGLHQYBZXZGLRYList-root-component"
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
            "enableAccordion" : "true",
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
              "dataSource" : "dgmomglhqyxzbzgls",
              "fields" : [ {
                "id" : "momGroupName_47b969f7_g3ns",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "小组名称",
                "captionTemplate" : null,
                "dataField" : "momGroupName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGroupName",
                  "field" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
                  "fullPath" : "MomGroupName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momGroupName_47b969f7_brw3",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "小组名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGroupName",
                    "field" : "47b969f7-0d19-47e1-b3d6-60787c10b2a2"
                  },
                  "require" : true,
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
                  "path" : "momGroupName",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "readonlyControlledByRules" : true
              }, {
                "id" : "momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班组名称",
                "captionTemplate" : null,
                "dataField" : "momTeamGroupId.momTeamGroupId_MomTeamName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamGroupId_MomTeamGroupId_MomTeamName",
                  "field" : "783f721d-2603-484c-a367-af5a59dbfac1",
                  "fullPath" : "MomTeamGroupId.MomTeamGroupId_MomTeamName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "班组名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momTeamGroupId_MomTeamGroupId_MomTeamName",
                    "field" : "783f721d-2603-484c-a367-af5a59dbfac1",
                    "fullPath" : "MomTeamGroupId.MomTeamGroupId_MomTeamName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLHQYXZBZGL.momTeamGroupId_MomTeamGroupId_MomTeamName",
                    "displayName" : "班组帮助hqy",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momTeamName",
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
                  "mapFields" : "{'id':'momTeamGroupId.momTeamGroupId','momTeamName':'momTeamGroupId.momTeamGroupId_MomTeamName','momTeamCode':'momTeamGroupId.momTeamGroupId_MomTeamCode'}",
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
                  "path" : "momTeamGroupId.momTeamGroupId_MomTeamName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "012e4902-252b-4b36-b273-b2958b514906",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedBy_bd7d990d_x1zz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "bd7d990d-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_CreatedBy_bd7d990d_nqk5",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "创建人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_CreatedBy",
                    "field" : "bd7d990d-cbd0-415b-b9b5-2dd85c02e3d8"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 256,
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
                  "path" : "momCreateEdit.createdBy",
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
                  "updateOn" : "blur",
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
                "readonly" : true,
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
                "id" : "momIsDefaultTeam_53efe74c_3vvd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否为默认小组",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIsDefaultTeam",
                  "field" : "53efe74c-d0f1-4c2d-b9fe-0a1fb078742e",
                  "fullPath" : "MomIsDefaultTeam"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momIsDefaultTeam",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momIsDefaultTeam_53efe74c_fy9f",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "是否为默认小组",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momIsDefaultTeam",
                    "field" : "53efe74c-d0f1-4c2d-b9fe-0a1fb078742e",
                    "fullPath" : "MomIsDefaultTeam"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : "momIsDefaultTeamValueChanged",
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momIsDefaultTeam",
                  "updateOn" : "change",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "showDisabledItem" : true,
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "否",
                  "value" : "0"
                }, {
                  "name" : "是",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedOn_bd7d990d_4etj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "bd7d990d-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_CreatedOn_bd7d990d_d7bs",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "创建时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_CreatedOn",
                    "field" : "bd7d990d-1961-459e-8e08-c613ea144d1c"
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
                  "path" : "momCreateEdit.createdOn",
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
                  "updateOn" : "blur",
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : false
              }, {
                "id" : "momCreateEdit_LastChangedBy_bd7d990d_c7vk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "bd7d990d-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedBy_bd7d990d_bc58",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "最后修改人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedBy",
                    "field" : "bd7d990d-db7d-4441-a911-2d11ca7e8a44"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 256,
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
                  "path" : "momCreateEdit.lastChangedBy",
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
                  "updateOn" : "blur",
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
                "readonly" : true,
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
                "id" : "momCreateEdit_LastChangedOn_bd7d990d_mlok",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "bd7d990d-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedOn_bd7d990d_bbdn",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "最后修改时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedOn",
                    "field" : "bd7d990d-495b-4f29-a8fa-30644dd72fe6"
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
                  "path" : "momCreateEdit.lastChangedOn",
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
                  "updateOn" : "blur",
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : false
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
              "onSelectionChange" : "dataGridRowClick",
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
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
              "editable" : "viewModel.stateMachine['editable']",
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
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
              "pageSize" : 20,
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
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "handler" : "Load"
          }, {
            "host" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "handler" : "Add"
          }, {
            "host" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "handler" : "Edit"
          }, {
            "host" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "handler" : "Save"
          }, {
            "host" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "handler" : "Cancel"
          }, {
            "host" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "handler" : "Remove"
          }, {
            "host" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "handler" : "ChangePage"
          }, {
            "host" : "07d8118b-0cde-4da3-87d5-8d4fad5fe3de",
            "handler" : "Save"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLHQYBZXZGLList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "8a38f088-4690-4d9f-9c84-8e015ad1ccb7",
            "handler" : "userInfoLookupPicked"
          }, {
            "host" : "afe18044-fd04-43db-bcdf-437e5d06d0fe",
            "handler" : "userinfoLookupPicking2"
          }, {
            "host" : "29af63ad-0e45-4368-84c2-2c517bbd51ac",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "a427baae-d0bb-4c8f-bc58-4e8a54e022fd",
            "handler" : "dataGridBeforeSelect"
          }, {
            "host" : "126ee972-4771-4f6a-b422-d01b77819acd",
            "handler" : "dataGridRowClick"
          }, {
            "host" : "811b0552-d801-4eb0-b669-08d8def24578",
            "handler" : "momIsDefaultTeamValueChanged"
          }, {
            "host" : "e3d3c4ac-b289-4005-a909-b403a4dfee87",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "ce85a738-7974-44c3-af68-fddcf3c22fb2",
            "handler" : "toolBarItemClick3"
          }, {
            "host" : "7e07db78-b02e-483f-a9e7-8bd85588218a",
            "handler" : "toolBarItemClick4"
          }, {
            "host" : "aacdbe3f-a196-41d8-89a2-2b6e9930e0fc",
            "handler" : "mysave"
          } ],
          "code" : "DGMOMGLHQYBZXZGLList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        }, {
          "id" : "43f68561-eae4-4495-b318-d629615523f8",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "BatchEditCommands.webcmd",
          "code" : "BatchEditCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "ecd5d9a0-a03d-4b00-9c48-52d6211676f9",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "ae716b4a-f290-4c7e-b4ee-c01ba663e6fb",
            "handler" : "openHiddenHelp"
          } ]
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "398278f1-2dd1-4d63-881b-cc5c1a1ce614",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "e2641fa0-4e5d-441a-a706-61980e62a0cb",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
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
            "code" : "onChange",
            "name" : "行切换事件",
            "event" : "onSelectionChange",
            "path" : "data-grid-component.data-grid-section.dataGrid",
            "params" : [ {
              "code" : "mainId",
              "name" : "主表Id",
              "value" : "{DATA~/root-component/id}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "changepage",
            "name" : "行切换",
            "command" : "ChangePage1",
            "path" : "root-viewmodel.data-grid-component-viewmodel.ChangePage1",
            "componentId" : "data-grid-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLHQYBZXZGLList",
          "subscribeOn" : "onChange",
          "targetComponent" : "DGMOMGLHQYBZXZGLRYList-cp9b-component",
          "invoke" : "loadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "mainId",
            "targetCode" : "mainId",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.mainId"
          } ]
        }, {
          "sourceComponent" : "DGMOMGLHQYBZXZGLRYList-cp9b-component",
          "subscribeOn" : "del",
          "targetComponent" : "DGMOMGLHQYBZXZGLList",
          "invoke" : "changepage",
          "invokeComponentId" : "data-grid-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "783f721d-2603-484c-a367-af5a59dbfac1",
          "expression" : [ ]
        } ],
        "metadataId" : "bbe14739-10b3-43bb-9b5d-b4b09581db0e",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-ri03",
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
                "id" : "398278f1-2dd1-4d63-881b-cc5c1a1ce614",
                "label" : "rootviewmodelFilter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
                "id" : "e3d3c4ac-b289-4005-a909-b403a4dfee87",
                "label" : "toolBarItemClick2",
                "name" : "新增点击事件2",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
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
                "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "aacdbe3f-a196-41d8-89a2-2b6e9930e0fc",
                "label" : "rootviewmodelmysave1",
                "name" : "保存1",
                "handlerName" : "mysave",
                "params" : [ ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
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
                "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdName",
                  "shownName" : "取消后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "目标组件",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "e2641fa0-4e5d-441a-a706-61980e62a0cb",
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
            "id" : "toolBarItem-xlok",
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
                "id" : "29af63ad-0e45-4368-84c2-2c517bbd51ac",
                "label" : "toolBarItemClick",
                "name" : "关联用户点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-wcpt",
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
                "id" : "ce85a738-7974-44c3-af68-fddcf3c22fb2",
                "label" : "toolBarItemClick3",
                "name" : "默认小组点击事件3",
                "handlerName" : "toolBarItemClick3",
                "params" : [ {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "teamId",
                  "shownName" : "teamId",
                  "value" : "{DATA~/#{data-grid-component}/momTeamGroupId/momTeamGroupId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-rryu",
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
                "id" : "7e07db78-b02e-483f-a9e7-8bd85588218a",
                "label" : "toolBarItemClick4",
                "name" : "取消默认点击事件4",
                "handlerName" : "toolBarItemClick4",
                "params" : [ ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "helpId",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "afe18044-fd04-43db-bcdf-437e5d06d0fe",
                "label" : "userinfoLookupPicking2",
                "name" : "helpId帮助前事件2",
                "handlerName" : "userinfoLookupPicking2",
                "params" : [ ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "8a38f088-4690-4d9f-9c84-8e015ad1ccb7",
                "label" : "userInfoLookupPicked",
                "name" : "userHelp帮助后事件",
                "handlerName" : "userInfoLookupPicked",
                "params" : [ {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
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
                "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
                "label" : "Load1",
                "name" : "加载列表数据",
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
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momIsDefaultTeam_53efe74c_fy9f",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "valueChanged",
                "name" : "值变化事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "811b0552-d801-4eb0-b669-08d8def24578",
                "label" : "momIsDefaultTeamValueChanged",
                "name" : "是否为默认小组值变化事件",
                "handlerName" : "momIsDefaultTeamValueChanged",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{data-grid-component}/momIsDefaultTeam}"
                } ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onSelectionChange",
                "name" : "行切换事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "126ee972-4771-4f6a-b422-d01b77819acd",
                "label" : "dataGridRowClick",
                "name" : "表格行点击事件",
                "handlerName" : "dataGridRowClick",
                "params" : [ {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/id}"
                } ],
                "cmpId" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "983b6d96-17bc-4450-9f5a-4920d550c63d",
                "label" : "DGMOMGLHQYBZXZGLList_frm_Controller",
                "name" : "班组小组管理列表_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "DGMOMGLHQYBZXZGLRYList-cp9b-component",
          "uri" : "d3b13625-c88e-4772-a89c-c0f0772384be",
          "name" : "班组小组管理人员",
          "code" : "DGMOMGLHQYBZXZGLRYList",
          "fileName" : "DGMOMGLHQYBZXZGLRYList.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "del",
              "name" : "del",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-delete",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ {
              "code" : "loadData",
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
          "containerId" : "externalcontainer_6549",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglhqysymbzgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        } ],
        "isComposedFrm" : true
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true,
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