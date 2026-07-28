{
  "Header" : {
    "Code" : "selectReportUser",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "报工人员选择",
    "FileName" : "selectReportUser.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "637bdc2d-f6b5-4a17-bb37-b17c00c11ad0",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "3803e44c-fad9-4316-b83c-c49be23d5eb8",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "selectReportUser.frm",
      "Name" : "selectReportUser.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "637bdc2d-f6b5-4a17-bb37-b17c00c11ad0",
    "Contents" : {
      "module" : {
        "id" : "selectReportUser",
        "code" : "selectReportUser",
        "name" : "报工人员选择",
        "caption" : "报工人员选择",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-07-13T08:37:08.267Z",
        "updateVersion" : "190123",
        "showTitle" : true,
        "bootstrap" : "multi-select-component",
        "schemas" : [ {
          "eapiId" : "9af08558-6515-4704-a7d4-4c8c3c0a0751",
          "eapiCode" : "gzglandUserVO",
          "eapiName" : "班组管理关联人员VO",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "班组管理关联人员VO",
          "id" : "bbdba9cf-9051-4e6e-a121-1cff40d7c347",
          "sourceType" : "vo",
          "code" : "gzglandUserVO",
          "entities" : [ {
            "name" : "关联用户",
            "id" : "54a5b544-dc24-4916-a030-71ce0cd3020f",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "d136ca0b-12a1-4a61-ab44-b7da5422eb1e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "originalId" : "d136ca0b-12a1-4a61-ab44-b7da5422eb1e"
              }, {
                "$type" : "SimpleField",
                "require" : true,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "上级对象主键",
                "id" : "9cbba233-a316-4394-bff5-11ee11bfc349",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ParentID",
                "code" : "ParentID",
                "label" : "parentID",
                "bindingField" : "parentID",
                "bindingPath" : "parentID",
                "originalId" : "9cbba233-a316-4394-bff5-11ee11bfc349"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "用户编码",
                "id" : "4e489f5a-23c5-41b1-9793-a18396c9dada",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomUserCode",
                "code" : "MomUserCode",
                "label" : "momUserCode",
                "bindingField" : "momUserCode",
                "bindingPath" : "momUserCode",
                "originalId" : "4e489f5a-23c5-41b1-9793-a18396c9dada"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "用户名称",
                "id" : "4520a65c-ffb3-4890-ba23-d00711770dac",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomUserName",
                "code" : "MomUserName",
                "label" : "momUserName",
                "bindingField" : "momUserName",
                "bindingPath" : "momUserName",
                "originalId" : "4520a65c-ffb3-4890-ba23-d00711770dac"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "岗位名称",
                "id" : "84b163c8-6d56-40d6-b5f9-8d92539dd526",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPostName",
                "code" : "MomPostName",
                "label" : "momPostName",
                "bindingField" : "momPostName",
                "bindingPath" : "momPostName",
                "originalId" : "84b163c8-6d56-40d6-b5f9-8d92539dd526"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段1",
                "id" : "fa6f1473-9453-4b50-b618-8b41d4e87667",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "code" : "MomBy1",
                "label" : "momBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "originalId" : "fa6f1473-9453-4b50-b618-8b41d4e87667"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段2",
                "id" : "0c71084f-aad3-43b8-b4d1-4f0dd805d0a1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "code" : "MomBy2",
                "label" : "momBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "originalId" : "0c71084f-aad3-43b8-b4d1-4f0dd805d0a1"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段3",
                "id" : "57f0c6f5-0fe8-4725-96e0-b2175de0d9e1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "code" : "MomBy3",
                "label" : "momBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "originalId" : "57f0c6f5-0fe8-4725-96e0-b2175de0d9e1"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段4",
                "id" : "f6b9077b-2159-4967-a1e8-e6e1f73675ad",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "code" : "MomBy4",
                "label" : "momBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "originalId" : "f6b9077b-2159-4967-a1e8-e6e1f73675ad"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段5",
                "id" : "5d959738-b41b-4140-b9df-6ed1def1fb06",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "code" : "MomBy5",
                "label" : "momBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "originalId" : "5d959738-b41b-4140-b9df-6ed1def1fb06"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段6",
                "id" : "0b0518e5-52d9-4b55-a499-dca74404f56d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "code" : "MomBy6",
                "label" : "momBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "originalId" : "0b0518e5-52d9-4b55-a499-dca74404f56d"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段7",
                "id" : "2257a8f4-ecb9-4418-a437-83d200e0b42b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "code" : "MomBy7",
                "label" : "momBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "originalId" : "2257a8f4-ecb9-4418-a437-83d200e0b42b"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段8",
                "id" : "43109dfd-3f93-49fd-a220-1803c52f2ce3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "code" : "MomBy8",
                "label" : "momBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "originalId" : "43109dfd-3f93-49fd-a220-1803c52f2ce3"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段9",
                "id" : "bb6f1314-4878-4d48-8a2f-5f8778b061cd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "code" : "MomBy9",
                "label" : "momBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "originalId" : "bb6f1314-4878-4d48-8a2f-5f8778b061cd"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段10",
                "id" : "5b2cc459-bc41-4aaa-adc2-2665766e4663",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "code" : "MomBy10",
                "label" : "momBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "originalId" : "5b2cc459-bc41-4aaa-adc2-2665766e4663"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "2e7632ae-f727-4929-bfbc-4a3157fc0502",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo2e76",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "2e7632ae-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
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
                    "name" : "创建时间",
                    "id" : "2e7632ae-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "2e7632ae-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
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
                    "name" : "最后修改时间",
                    "id" : "2e7632ae-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "originalId" : "2e7632ae-f727-4929-bfbc-4a3157fc0502"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "79b5ce31-a5cc-4ffb-be35-a1880ffdeb7f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "code" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "originalId" : "79b5ce31-a5cc-4ffb-be35-a1880ffdeb7f"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "73744848-468b-43ac-84fc-f89db96ae51b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "originalId" : "73744848-468b-43ac-84fc-f89db96ae51b"
              }, {
                "$type" : "ComplexField",
                "name" : "用户表id",
                "id" : "67aaa92c-a5e8-4715-91f1-4d81597675c0",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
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
                    "bindingField" : "momEmployeeID",
                    "bindingPath" : "momEmployeeID.momEmployeeID",
                    "originalId" : "0d7c4944-b29b-44d9-83ea-ec06baaf8235"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "名称",
                    "id" : "2d8e7138-c2db-4825-b4b8-bbfa2465c407",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeID.MomEmployeeID_Name",
                    "code" : "Name",
                    "label" : "momEmployeeID_Name",
                    "bindingField" : "momEmployeeID_MomEmployeeID_Name",
                    "bindingPath" : "momEmployeeID.momEmployeeID_Name",
                    "originalId" : "2d8e7138-c2db-4825-b4b8-bbfa2465c407"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "编号",
                    "id" : "0e970b60-fef2-42bb-b0a7-e45f6f4b999c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeID.MomEmployeeID_Code",
                    "code" : "Code",
                    "label" : "momEmployeeID_Code",
                    "bindingField" : "momEmployeeID_MomEmployeeID_Code",
                    "bindingPath" : "momEmployeeID.momEmployeeID_Code",
                    "originalId" : "0e970b60-fef2-42bb-b0a7-e45f6f4b999c"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "隶属单位",
                    "id" : "61b48076-2255-4cb4-9bc8-1ba96e1e9f1b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeID.MomEmployeeID_OrgIdPath",
                    "code" : "OrgIdPath",
                    "label" : "momEmployeeID_OrgIdPath",
                    "bindingField" : "momEmployeeID_MomEmployeeID_OrgIdPath",
                    "bindingPath" : "momEmployeeID.momEmployeeID_OrgIdPath",
                    "originalId" : "61b48076-2255-4cb4-9bc8-1ba96e1e9f1b"
                  } ],
                  "entities" : [ ],
                  "primary" : "momEmployeeID",
                  "name" : "GspUser0d7c",
                  "displayName" : "用户"
                },
                "path" : "MomEmployeeID",
                "code" : "MomEmployeeID",
                "label" : "momEmployeeID",
                "bindingField" : "momEmployeeID",
                "bindingPath" : "momEmployeeID",
                "originalId" : "67aaa92c-a5e8-4715-91f1-4d81597675c0"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "AboutUsers",
              "displayName" : "关联用户"
            },
            "code" : "AboutUsers",
            "label" : "aboutUserss"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/gzglandUserVO",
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
          "name" : "关联用户",
          "fields" : [ ],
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
            "id" : "46671db6-1c46-488e-8c72-963d695c606c",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "states" : [ {
            "id" : "2e5a0860-c2a0-4213-8a22-804260013ef4",
            "code" : "userwindow",
            "name" : "userwindow",
            "type" : "Array",
            "category" : "locale"
          }, {
            "id" : "1cfc9e9d-f178-43f1-8179-ef8412e58cbb",
            "code" : "userids",
            "name" : "userids",
            "type" : "String",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "parent" : null,
          "enableUnifiedSession" : false
        }, {
          "id" : "multi-select-component-viewmodel",
          "code" : "multi-select-component-viewmodel",
          "name" : "关联用户",
          "fields" : [ {
            "type" : "Form",
            "id" : "f03b2fa5-4793-4e00-8872-df15d4a0c0e3",
            "fieldName" : "momTeamName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              }
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "6c35c738-da68-474b-b45b-ecd8f07ad986",
            "code" : "toolBarItemClick",
            "name" : "取消点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "2db2123c-86ec-40f7-936f-c87658fc3d4a",
            "code" : "multiselectcomponentviewmodeltoolBarItemClick1",
            "name" : "获取穿梭框选中数据1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "e2447361-adb0-49ac-a21c-f66dbda427f3",
            "code" : "multiselectcomponentviewmodeltoolBarItemClick2",
            "name" : "获取穿梭框选中数据2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "9e2293a8-45dd-41b4-81c3-51eb274f92e9",
            "code" : "toolBarItemClick2",
            "name" : "保存点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b53f0aa1-6e00-4db2-9711-e8dd5fb62b52",
            "code" : "multiselectcomponentviewmodeltoolBarItemClick21",
            "name" : "保存点击事件21",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "5745c4fc-40a9-486b-a381-22f3b64299ec",
            "code" : "multiselectcomponentviewmodeltoolBarItemClick3",
            "name" : "获取穿梭框选中数据3",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "d27ac5cc-82ca-41a3-ab22-dd4ae464b742",
            "code" : "multiselectcomponentviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : false,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : false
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
              "class" : "farris-main-area flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "flex-fill d-flex flex-column bg-white",
                "style" : "width:100%;"
              },
              "size" : null,
              "contents" : [ {
                "id" : "multi-select-component-ref",
                "type" : "ComponentRef",
                "component" : "multi-select-component",
                "visible" : true
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false,
              "inlineStyle" : null
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false
          } ],
          "afterViewInit" : "",
          "appearance" : null,
          "visible" : true
        }, {
          "id" : "multi-select-component",
          "type" : "Component",
          "componentType" : "multiSelect",
          "viewModel" : "multi-select-component-viewmodel",
          "appearance" : {
            "class" : "flex-fill d-flex flex-row"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "multi-select-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "d-flex flex-column w-100 m-3"
            },
            "size" : null,
            "contents" : [ {
              "id" : "multiSelect",
              "type" : "MultiSelect",
              "appearance" : {
                "class" : "flex-fill w-100 "
              },
              "size" : null,
              "visible" : true,
              "binding" : {
                "type" : "Form",
                "path" : "momTeamName",
                "field" : "f03b2fa5-4793-4e00-8872-df15d4a0c0e3",
                "fullPath" : "MomTeamName"
              },
              "dataSource" : "viewModel.bindingData",
              "idField" : "id",
              "valueField" : "momEmployeeID.momEmployeeID_Code",
              "textField" : "momUserName",
              "displayType" : "List",
              "showCascadeControl" : false,
              "enableTargetSort" : true,
              "path" : "momEmployeeID.momEmployeeID_Name",
              "fjmType" : "fjmField"
            }, {
              "id" : "multi-select-toolbar-out",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "d-flex"
              },
              "size" : null,
              "contents" : [ {
                "id" : "multi-select-toolbar",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "d-flex col-11 justify-content-end mt-3"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-12"
                  },
                  "size" : null,
                  "items" : [ {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "保存",
                    "visible" : true,
                    "click" : "multiselectcomponentviewmodeltoolBarItemClick3",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "取消",
                    "visible" : true,
                    "click" : "multiselectcomponentviewmodelClose1",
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
          "afterViewInit" : "",
          "visible" : true
        } ],
        "webcmds" : [ {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "handler" : "Load"
          }, {
            "host" : "46671db6-1c46-488e-8c72-963d695c606c",
            "handler" : "Close"
          }, {
            "host" : "d27ac5cc-82ca-41a3-ab22-dd4ae464b742",
            "handler" : "Close"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "selectReportUser_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "6c35c738-da68-474b-b45b-ecd8f07ad986",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "2db2123c-86ec-40f7-936f-c87658fc3d4a",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "e2447361-adb0-49ac-a21c-f66dbda427f3",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "9e2293a8-45dd-41b4-81c3-51eb274f92e9",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "b53f0aa1-6e00-4db2-9711-e8dd5fb62b52",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "5745c4fc-40a9-486b-a381-22f3b64299ec",
            "handler" : "toolBarItemClick"
          } ],
          "code" : "selectReportUser_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysczxbzbg-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "templateId" : "multi-select-component",
        "declarations" : {
          "events" : [ {
            "code" : "selectUser",
            "name" : "报工人确认",
            "event" : "click",
            "path" : "multi-select-component.multi-select-layout.multi-select-toolbar-out.multi-select-toolbar.page-header-toolbar.button-save",
            "params" : [ {
              "code" : "selectdatas",
              "name" : "selectdatas",
              "value" : "{UISTATE~/#{root-component}/userwindow}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ {
            "code" : "userwindow",
            "name" : "userwindow",
            "state" : "userwindow",
            "path" : "root-viewmodel.userwindow"
          }, {
            "code" : "userids",
            "name" : "userids",
            "state" : "userids",
            "path" : "root-viewmodel.userids"
          } ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "637bdc2d-f6b5-4a17-bb37-b17c00c11ad0",
        "actions" : [ {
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
                "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
                "label" : "Load1",
                "name" : "加载数据",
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
            "id" : "button-save",
            "viewModelId" : "multi-select-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "multi-select-component",
                "viewModelId" : "multi-select-component-viewmodel"
              },
              "command" : {
                "id" : "5745c4fc-40a9-486b-a381-22f3b64299ec",
                "label" : "multiselectcomponentviewmodeltoolBarItemClick3",
                "name" : "获取穿梭框选中数据3",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "84517cc4-b175-49c0-9309-5b921ae6ada3",
                "label" : "selectReportUser_frm_Controller",
                "name" : "报工人员选择_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel",
            "viewModelId" : "multi-select-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "multi-select-component",
                "viewModelId" : "multi-select-component-viewmodel"
              },
              "command" : {
                "id" : "d27ac5cc-82ca-41a3-ab22-dd4ae464b742",
                "label" : "multiselectcomponentviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
                "params" : [ ],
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}