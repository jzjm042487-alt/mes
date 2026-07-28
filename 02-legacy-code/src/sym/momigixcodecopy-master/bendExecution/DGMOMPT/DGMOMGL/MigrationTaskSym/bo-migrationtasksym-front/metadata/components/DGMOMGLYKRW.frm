{
  "Header" : {
    "Code" : "DGMOMGLYKRW",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
    "CertId" : null,
    "Name" : "移库任务",
    "FileName" : "DGMOMGLYKRW.frm",
    "BizobjectID" : "6d3bc01f-3c68-0824-996b-04057ccea6bd",
    "Language" : null,
    "Extendable" : false,
    "ID" : "5e793cde-2065-47b9-9419-e30ed0955fbe",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c686b818-ae95-4484-b418-43f8f03888b7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
      "Code" : "DGMOMGLYKRW.frm",
      "Name" : "DGMOMGLYKRW.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6d3bc01f-3c68-0824-996b-04057ccea6bd"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "5e793cde-2065-47b9-9419-e30ed0955fbe",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLYKRW",
        "code" : "DGMOMGLYKRW",
        "name" : "移库任务",
        "caption" : "移库任务",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-09-25T08:23:34.681Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "c31358fc-6075-43fb-ab35-0208a81aa0c3",
          "eapiCode" : "DGMOMGLYKRW_frm",
          "eapiName" : "移库任务_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
          "voPath" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
          "name" : "移库任务_frm",
          "id" : "b2a4ee10-5449-47ca-90f0-d19d90738f58",
          "sourceType" : "vo",
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLYKRW_frm",
          "entities" : [ {
            "name" : "移库任务",
            "id" : "35cb120f-c460-4f5b-a6eb-85ce8aaa0dd3",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : true,
                "name" : "主键",
                "id" : "7e8a4fe4-f10d-45a7-99a4-ab6b8f9130de",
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
                "code" : "ID",
                "originalId" : "7e8a4fe4-f10d-45a7-99a4-ab6b8f9130de"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "版本",
                "id" : "aaf0133b-466f-47db-aba1-c3633bbe3423",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "label" : "version",
                "code" : "Version",
                "originalId" : "aaf0133b-466f-47db-aba1-c3633bbe3423"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "任务编号",
                "id" : "76a25e9e-0523-4f07-933f-beba8b1c3429",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTaskNumber",
                "bindingField" : "momTaskNumber",
                "bindingPath" : "momTaskNumber",
                "label" : "momTaskNumber",
                "code" : "MomTaskNumber",
                "originalId" : "76a25e9e-0523-4f07-933f-beba8b1c3429"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "生成方式 (0: 手动生成 1：自动生成）",
                "id" : "83eefe74-da99-4ab3-837b-76f6f104e006",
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
                    "name" : "手动生成",
                    "value" : "0"
                  }, {
                    "name" : "自动生成",
                    "value" : "1"
                  } ]
                },
                "path" : "MomGenerationMethod",
                "bindingField" : "momGenerationMethod",
                "bindingPath" : "momGenerationMethod",
                "label" : "momGenerationMethod",
                "code" : "MomGenerationMethod",
                "originalId" : "83eefe74-da99-4ab3-837b-76f6f104e006"
              }, {
                "$type" : "ComplexField",
                "name" : "作业仓库",
                "id" : "e475c6df-c1e2-4674-a39e-8bb66c8c9c1f",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "作业仓库",
                    "id" : "eb95cd12-d48b-4ceb-a3a8-294e5a5cc9fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "originalId" : "eb95cd12-d48b-4ceb-a3a8-294e5a5cc9fc",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "40bf1515-755a-4c2d-8f9a-35403b4791f5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "originalId" : "40bf1515-755a-4c2d-8f9a-35403b4791f5",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库名称",
                    "id" : "d6dc4e65-b016-40cc-b956-775e401101d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "originalId" : "d6dc4e65-b016-40cc-b956-775e401101d4",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库编码",
                    "id" : "147bd23a-d861-4874-80a2-4df834624b7a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "originalId" : "147bd23a-d861-4874-80a2-4df834624b7a",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode"
                  } ],
                  "primary" : "momWarehouseId",
                  "name" : "DGMOMGLLJJCKGLCKXXEb95",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "originalId" : "e475c6df-c1e2-4674-a39e-8bb66c8c9c1f"
              }, {
                "$type" : "ComplexField",
                "name" : "申请人",
                "id" : "ce1e39ba-32ee-49f7-992a-c130627907cc",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "申请人",
                    "id" : "f195f4a0-03c9-4233-838f-2ceb05ce5059",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld",
                    "label" : "momEmployeeld",
                    "code" : "MomEmployeeld",
                    "originalId" : "f195f4a0-03c9-4233-838f-2ceb05ce5059",
                    "bindingPath" : "momEmployeeld.momEmployeeld",
                    "bindingField" : "momEmployeeld"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "ID",
                    "id" : "5dbc7582-f035-4f50-a585-6b232495c1ad",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld_ID",
                    "label" : "momEmployeeld_ID",
                    "code" : "ID",
                    "originalId" : "5dbc7582-f035-4f50-a585-6b232495c1ad",
                    "bindingPath" : "momEmployeeld.momEmployeeld_ID",
                    "bindingField" : "momEmployeeld_MomEmployeeld_ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "编号",
                    "id" : "c5a93600-4827-402b-9577-baaaf57031b0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld_Code",
                    "label" : "momEmployeeld_Code",
                    "code" : "Code",
                    "originalId" : "c5a93600-4827-402b-9577-baaaf57031b0",
                    "bindingPath" : "momEmployeeld.momEmployeeld_Code",
                    "bindingField" : "momEmployeeld_MomEmployeeld_Code"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "名称",
                    "id" : "8dbdb7d3-c67e-4026-99bc-dde94a526c90",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld_Name",
                    "label" : "momEmployeeld_Name",
                    "code" : "Name",
                    "originalId" : "8dbdb7d3-c67e-4026-99bc-dde94a526c90",
                    "bindingPath" : "momEmployeeld.momEmployeeld_Name",
                    "bindingField" : "momEmployeeld_MomEmployeeld_Name"
                  } ],
                  "primary" : "momEmployeeld",
                  "name" : "GspUserF195",
                  "displayName" : "用户"
                },
                "path" : "MomEmployeeld",
                "bindingField" : "momEmployeeld",
                "bindingPath" : "momEmployeeld",
                "label" : "momEmployeeld",
                "code" : "MomEmployeeld",
                "originalId" : "ce1e39ba-32ee-49f7-992a-c130627907cc"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "任务时间",
                "id" : "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomTaskTime",
                "bindingField" : "momTaskTime",
                "bindingPath" : "momTaskTime",
                "label" : "momTaskTime",
                "code" : "MomTaskTime",
                "originalId" : "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "执行状态 (0: 未开始 1：执行中 2：已完成）",
                "id" : "20a35133-52da-4f69-b170-5448a26cab9e",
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
                    "name" : "未开始",
                    "value" : "0"
                  }, {
                    "name" : "执行中",
                    "value" : "1"
                  }, {
                    "name" : "已完成",
                    "value" : "2"
                  } ]
                },
                "path" : "MomExecutionStatus",
                "bindingField" : "momExecutionStatus",
                "bindingPath" : "momExecutionStatus",
                "label" : "momExecutionStatus",
                "code" : "MomExecutionStatus",
                "originalId" : "20a35133-52da-4f69-b170-5448a26cab9e"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "移库时间",
                "id" : "0ea5af0d-a6ae-4d7d-9bb4-d3d122d5d64c",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomTansferTime",
                "bindingField" : "momTansferTime",
                "bindingPath" : "momTansferTime",
                "label" : "momTansferTime",
                "code" : "MomTansferTime",
                "originalId" : "0ea5af0d-a6ae-4d7d-9bb4-d3d122d5d64c"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "b839ce45-8400-4c0c-8bc1-7593c590c9b3",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoB839",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "b839ce45-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "b839ce45-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "b839ce45-db7d-4441-a911-2d11ca7e8a44",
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
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "b839ce45-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "b839ce45-8400-4c0c-8bc1-7593c590c9b3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "4bc6a60e-7010-4442-8776-a594a179b4e6",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "4bc6a60e-7010-4442-8776-a594a179b4e6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备注",
                "id" : "b4c3e996-5641-4558-8067-fb939c00a93b",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNote",
                "bindingField" : "momNote",
                "bindingPath" : "momNote",
                "label" : "momNote",
                "code" : "MomNote",
                "originalId" : "b4c3e996-5641-4558-8067-fb939c00a93b"
              }, {
                "$type" : "ComplexField",
                "name" : "班次id",
                "id" : "a493f5f9-26a7-49b8-9101-e8ca722f6e2b",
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
                    "name" : "班次id",
                    "id" : "11d0d9df-9924-4828-8cbe-a86a7df76baa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId",
                    "bindingPath" : "momClassesId.momClassesId",
                    "bindingField" : "momClassesId",
                    "code" : "MomClassesId",
                    "label" : "momClassesId",
                    "originalId" : "11d0d9df-9924-4828-8cbe-a86a7df76baa"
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
                    "id" : "63c9802f-1e40-4e76-9a5b-965703ad3354",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_ID",
                    "bindingPath" : "momClassesId.momClassesId_ID",
                    "bindingField" : "momClassesId_MomClassesId_ID",
                    "code" : "ID",
                    "label" : "momClassesId_ID",
                    "originalId" : "63c9802f-1e40-4e76-9a5b-965703ad3354"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "班次名称",
                    "id" : "b5fbac44-21dd-4df3-85c9-3aeec28fcf57",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_MomClassesName",
                    "bindingPath" : "momClassesId.momClassesId_MomClassesName",
                    "bindingField" : "momClassesId_MomClassesId_MomClassesName",
                    "code" : "MomClassesName",
                    "label" : "momClassesId_MomClassesName",
                    "originalId" : "b5fbac44-21dd-4df3-85c9-3aeec28fcf57"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "班次编码",
                    "id" : "dc1c49cc-7276-4f1c-8c92-b413bfe5d821",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_MomClassesCode",
                    "bindingPath" : "momClassesId.momClassesId_MomClassesCode",
                    "bindingField" : "momClassesId_MomClassesId_MomClassesCode",
                    "code" : "MomClassesCode",
                    "label" : "momClassesId_MomClassesCode",
                    "originalId" : "dc1c49cc-7276-4f1c-8c92-b413bfe5d821"
                  } ],
                  "primary" : "momClassesId",
                  "entities" : [ ],
                  "name" : "DgYjyClassesManage11d0",
                  "displayName" : "班次管理"
                },
                "path" : "MomClassesId",
                "bindingPath" : "momClassesId",
                "bindingField" : "momClassesId",
                "code" : "MomClassesId",
                "label" : "momClassesId",
                "originalId" : "a493f5f9-26a7-49b8-9101-e8ca722f6e2b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "烘焙时间",
                "id" : "875db7b3-d577-4248-8d7b-02eb1d2b4048",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBakingTime",
                "originalId" : "875db7b3-d577-4248-8d7b-02eb1d2b4048",
                "label" : "momBakingTime",
                "code" : "MomBakingTime",
                "bindingField" : "momBakingTime",
                "bindingPath" : "momBakingTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "烘焙温度",
                "id" : "18d59980-1de7-4d13-975f-61684a426a7a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBakingTemperature",
                "originalId" : "18d59980-1de7-4d13-975f-61684a426a7a",
                "label" : "momBakingTemperature",
                "code" : "MomBakingTemperature",
                "bindingField" : "momBakingTemperature",
                "bindingPath" : "momBakingTemperature"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "总烘焙量",
                "id" : "9eb78745-efd4-4efb-8cca-697a59fef0d1",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomSumBakingVolume",
                "originalId" : "9eb78745-efd4-4efb-8cca-697a59fef0d1",
                "label" : "momSumBakingVolume",
                "code" : "MomSumBakingVolume",
                "bindingField" : "momSumBakingVolume",
                "bindingPath" : "momSumBakingVolume"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "待烘焙量",
                "id" : "4b8f54f3-3e40-497e-8f4e-38d3d3629221",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomWaitBakingVolume",
                "originalId" : "4b8f54f3-3e40-497e-8f4e-38d3d3629221",
                "label" : "momWaitBakingVolume",
                "code" : "MomWaitBakingVolume",
                "bindingField" : "momWaitBakingVolume",
                "bindingPath" : "momWaitBakingVolume"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "烘焙明细",
                "id" : "b56fcd4f-f578-42d4-9fdd-ded9a2db5ac9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 500,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBakingDetails",
                "originalId" : "b56fcd4f-f578-42d4-9fdd-ded9a2db5ac9",
                "label" : "momBakingDetails",
                "code" : "MomBakingDetails",
                "bindingField" : "momBakingDetails",
                "bindingPath" : "momBakingDetails"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "移库任务明细",
                "id" : "7078de74-a859-46d0-abc0-7edf835b271c",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : true,
                    "name" : "主键",
                    "id" : "f3e9b19b-64b1-43cf-88bb-faa96876f19a",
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
                    "code" : "ID",
                    "originalId" : "f3e9b19b-64b1-43cf-88bb-faa96876f19a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "7ae21f7e-6e13-45a3-94fd-c8618e1a9ded",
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
                    "code" : "ParentID",
                    "originalId" : "7ae21f7e-6e13-45a3-94fd-c8618e1a9ded"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "库存明细id",
                    "id" : "44d5558f-6428-41f2-8bea-596926ece4a8",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库存明细id",
                        "id" : "2ba8aeb8-cdd1-46b0-bba1-ac632dc4f514",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory",
                        "bindingField" : "momlnventory",
                        "bindingPath" : "momlnventory.momlnventory",
                        "label" : "momlnventory",
                        "code" : "Momlnventory",
                        "originalId" : "2ba8aeb8-cdd1-46b0-bba1-ac632dc4f514"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "7e6b7d03-9edc-408d-97d0-cfaaff4955a9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_ID",
                        "bindingField" : "momlnventory_Momlnventory_ID",
                        "bindingPath" : "momlnventory.momlnventory_ID",
                        "label" : "momlnventory_ID",
                        "code" : "ID",
                        "originalId" : "7e6b7d03-9edc-408d-97d0-cfaaff4955a9"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "出入库明细id",
                        "id" : "6bada2e5-9e00-4ebc-81d5-8966dc9949fd",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundId",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundId",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundId",
                        "label" : "momlnventory_MomlnOrOutBoundId",
                        "code" : "MomlnOrOutBoundId",
                        "originalId" : "6bada2e5-9e00-4ebc-81d5-8966dc9949fd"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "可用库存",
                        "id" : "bcf712cc-36b3-41bc-a1cc-e6a66f36f6b6",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "Momlnventory.Momlnventory_MomAvailableStock",
                        "bindingField" : "momlnventory_Momlnventory_MomAvailableStock",
                        "bindingPath" : "momlnventory.momlnventory_MomAvailableStock",
                        "label" : "momlnventory_MomAvailableStock",
                        "code" : "MomAvailableStock",
                        "originalId" : "bcf712cc-36b3-41bc-a1cc-e6a66f36f6b6"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "待出库数量",
                        "id" : "aab23f18-22f6-4df0-a527-ff527d9d9663",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "Momlnventory.Momlnventory_MomOutBoundQuantity",
                        "bindingField" : "momlnventory_Momlnventory_MomOutBoundQuantity",
                        "bindingPath" : "momlnventory.momlnventory_MomOutBoundQuantity",
                        "label" : "momlnventory_MomOutBoundQuantity",
                        "code" : "MomOutBoundQuantity",
                        "originalId" : "aab23f18-22f6-4df0-a527-ff527d9d9663"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "可领用库存",
                        "id" : "02142f57-7950-4440-a26b-7b512958a624",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "Momlnventory.Momlnventory_MomCollectibleQuantity",
                        "bindingField" : "momlnventory_Momlnventory_MomCollectibleQuantity",
                        "bindingPath" : "momlnventory.momlnventory_MomCollectibleQuantity",
                        "label" : "momlnventory_MomCollectibleQuantity",
                        "code" : "MomCollectibleQuantity",
                        "originalId" : "02142f57-7950-4440-a26b-7b512958a624"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库id",
                        "id" : "3efb6781-f0f9-430e-b131-c215c8858411",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomWarehouseId",
                        "bindingField" : "momlnventory_Momlnventory_MomWarehouseId",
                        "bindingPath" : "momlnventory.momlnventory_MomWarehouseId",
                        "label" : "momlnventory_MomWarehouseId",
                        "code" : "MomWarehouseId",
                        "originalId" : "3efb6781-f0f9-430e-b131-c215c8858411"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区id",
                        "id" : "4384be8c-5dbe-4bad-9683-7c6f13d9128d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomReservoirAreaId",
                        "bindingField" : "momlnventory_Momlnventory_MomReservoirAreaId",
                        "bindingPath" : "momlnventory.momlnventory_MomReservoirAreaId",
                        "label" : "momlnventory_MomReservoirAreaId",
                        "code" : "MomReservoirAreaId",
                        "originalId" : "4384be8c-5dbe-4bad-9683-7c6f13d9128d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "物料信息id",
                        "id" : "08aa4a34-1356-4b93-867e-a1772eae49f7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId",
                        "label" : "momlnventory_MomMaterialId",
                        "code" : "MomMaterialId",
                        "originalId" : "08aa4a34-1356-4b93-867e-a1772eae49f7"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "货位id",
                        "id" : "e74e230e-cbe2-48c9-8d65-24073db40cb6",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomGoodsAllocationId",
                        "bindingField" : "momlnventory_Momlnventory_MomGoodsAllocationId",
                        "bindingPath" : "momlnventory.momlnventory_MomGoodsAllocationId",
                        "label" : "momlnventory_MomGoodsAllocationId",
                        "code" : "MomGoodsAllocationId",
                        "originalId" : "e74e230e-cbe2-48c9-8d65-24073db40cb6"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "物料编码",
                        "id" : "78b7fdec-5b86-432d-a7b5-d6a3a109d548",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "label" : "momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "78b7fdec-5b86-432d-a7b5-d6a3a109d548"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "物料名称",
                        "id" : "d9d1c91e-5750-453a-bafe-e7eb16cc5a0a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "label" : "momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "d9d1c91e-5750-453a-bafe-e7eb16cc5a0a"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "牌号",
                        "id" : "70d50c44-5099-4d7b-890d-423daa07f4ec",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "label" : "momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "70d50c44-5099-4d7b-890d-423daa07f4ec"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "规格",
                        "id" : "3c4ffdbb-032a-4cc8-a2fc-769929f2ef45",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "label" : "momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "3c4ffdbb-032a-4cc8-a2fc-769929f2ef45"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "是否专用",
                        "id" : "e54546ea-6595-4ec4-8487-6cc742b9618a",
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
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                        "label" : "momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                        "code" : "MomIsSpecialUse(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "e54546ea-6595-4ec4-8487-6cc742b9618a"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "单位",
                        "id" : "3a9b38f0-c09a-4e06-814c-31283892e7a4",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "bindingField" : "momlnventory_Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "bindingPath" : "momlnventory.momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "label" : "momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "3a9b38f0-c09a-4e06-814c-31283892e7a4"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "ceb02e90-2faf-4098-91ad-69726639ce85",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomWarehouse_MomWarehouseName",
                        "bindingField" : "momlnventory_Momlnventory_MomWarehouse_MomWarehouseName",
                        "bindingPath" : "momlnventory.momlnventory_MomWarehouse_MomWarehouseName",
                        "label" : "momlnventory_MomWarehouse_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseId)",
                        "originalId" : "ceb02e90-2faf-4098-91ad-69726639ce85"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库编码",
                        "id" : "08b21870-0eb0-4833-811b-417375e263ea",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomWarehouse_MomWarehouseCode",
                        "bindingField" : "momlnventory_Momlnventory_MomWarehouse_MomWarehouseCode",
                        "bindingPath" : "momlnventory.momlnventory_MomWarehouse_MomWarehouseCode",
                        "label" : "momlnventory_MomWarehouse_MomWarehouseCode",
                        "code" : "MomWarehouseCode(MomWarehouseId)",
                        "originalId" : "08b21870-0eb0-4833-811b-417375e263ea"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "物料编码",
                        "id" : "c76a9015-588e-42cf-ac05-cf4dd301141e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomMaterialCode",
                        "label" : "momlnventory_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "originalId" : "c76a9015-588e-42cf-ac05-cf4dd301141e"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "物料名称",
                        "id" : "66670279-389a-4065-a662-45e2ef74b60c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomMaterialName",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomMaterialName",
                        "label" : "momlnventory_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "originalId" : "66670279-389a-4065-a662-45e2ef74b60c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "规格",
                        "id" : "72755aa8-9bb9-4775-a7fd-b563990949b8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomSpecifications",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomSpecifications",
                        "label" : "momlnventory_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "originalId" : "72755aa8-9bb9-4775-a7fd-b563990949b8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "牌号",
                        "id" : "d6f2c82d-ceb6-4327-b7e2-4425667b0a7b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomMark",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomMark",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomMark",
                        "label" : "momlnventory_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)",
                        "originalId" : "d6f2c82d-ceb6-4327-b7e2-4425667b0a7b"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "有效期",
                        "id" : "d477e109-ecf8-4cc0-bb05-f479d9c725df",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomPeriodValidity",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomPeriodValidity",
                        "label" : "momlnventory_MomMaterialId_MomPeriodValidity",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "originalId" : "d477e109-ecf8-4cc0-bb05-f479d9c725df"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "单位",
                        "id" : "644ea2c9-c6af-4250-a175-2bebc83fe544",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomUnit",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomUnit",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomUnit",
                        "label" : "momlnventory_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)",
                        "originalId" : "644ea2c9-c6af-4250-a175-2bebc83fe544"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "数量",
                        "id" : "5080ca8c-f041-49ed-a05c-c83bcdaa2d39",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomQuantity",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomQuantity",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomQuantity",
                        "label" : "momlnventory_MomMaterialId_MomQuantity",
                        "code" : "MomQuantity(MomMaterialId)",
                        "originalId" : "5080ca8c-f041-49ed-a05c-c83bcdaa2d39"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "超期时间",
                        "id" : "b6898988-2ac1-4881-acd7-4d25e0c18ceb",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomOverdueTime",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomOverdueTime",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomOverdueTime",
                        "label" : "momlnventory_MomMaterialId_MomOverdueTime",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "originalId" : "b6898988-2ac1-4881-acd7-4d25e0c18ceb"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "工号",
                        "id" : "c488f69c-2b3a-4188-b862-bae3356754fa",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomJobNumber",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomJobNumber",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomJobNumber",
                        "label" : "momlnventory_MomMaterialId_MomJobNumber",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "originalId" : "c488f69c-2b3a-4188-b862-bae3356754fa"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "检验编码",
                        "id" : "c0b5fdf8-8265-4c72-8c29-2da4902b713c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomInspectionCode",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomInspectionCode",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomInspectionCode",
                        "label" : "momlnventory_MomMaterialId_MomInspectionCode",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "originalId" : "c0b5fdf8-8265-4c72-8c29-2da4902b713c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "发放时间",
                        "id" : "67929b05-a7dc-489a-a0ae-14f357f51a15",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomDistributionTime",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomDistributionTime",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomDistributionTime",
                        "label" : "momlnventory_MomMaterialId_MomDistributionTime",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "originalId" : "67929b05-a7dc-489a-a0ae-14f357f51a15"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库存上限",
                        "id" : "ea375dc7-bebf-451d-bf69-8e7902fae131",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomInventoryUpperLimit",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomInventoryUpperLimit",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomInventoryUpperLimit",
                        "label" : "momlnventory_MomMaterialId_MomInventoryUpperLimit",
                        "code" : "MomInventoryUpperLimit(MomMaterialId)",
                        "originalId" : "ea375dc7-bebf-451d-bf69-8e7902fae131"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库存下限",
                        "id" : "01ea7036-cffa-43b1-a88f-affce0b8d74c",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomInventoryLowerLimit",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomInventoryLowerLimit",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomInventoryLowerLimit",
                        "label" : "momlnventory_MomMaterialId_MomInventoryLowerLimit",
                        "code" : "MomInventoryLowerLimit(MomMaterialId)",
                        "originalId" : "01ea7036-cffa-43b1-a88f-affce0b8d74c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "标准烘焙时间",
                        "id" : "0b8d4951-2269-41e4-b4b1-bc14e6b051f6",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomStandardBakingTime",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomStandardBakingTime",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomStandardBakingTime",
                        "label" : "momlnventory_MomMaterialId_MomStandardBakingTime",
                        "code" : "MomStandardBakingTime(MomMaterialId)",
                        "originalId" : "0b8d4951-2269-41e4-b4b1-bc14e6b051f6"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "烘焙时间上限",
                        "id" : "a79c2682-8693-4b03-8538-7f831ddbb102",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "label" : "momlnventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "code" : "MomBakingTimeUpperLimit(MomMaterialId)",
                        "originalId" : "a79c2682-8693-4b03-8538-7f831ddbb102"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "烘焙时间下限",
                        "id" : "bacfc3fb-bea8-4ffb-a79e-dbbbe08d5579",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "label" : "momlnventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "code" : "MomBakingTimeLowerLimit(MomMaterialId)",
                        "originalId" : "bacfc3fb-bea8-4ffb-a79e-dbbbe08d5579"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "标准烘焙温度",
                        "id" : "e5c4fb6d-fb0d-4ba0-8201-7ee8ef89c507",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomStandardBakingTemp",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomStandardBakingTemp",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomStandardBakingTemp",
                        "label" : "momlnventory_MomMaterialId_MomStandardBakingTemp",
                        "code" : "MomStandardBakingTemp(MomMaterialId)",
                        "originalId" : "e5c4fb6d-fb0d-4ba0-8201-7ee8ef89c507"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "烘焙温度上限",
                        "id" : "716f578a-5572-4148-94f3-70424ad8b6e9",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "label" : "momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "code" : "MomUpperLimitOfBakingTemp(MomMaterialId)",
                        "originalId" : "716f578a-5572-4148-94f3-70424ad8b6e9"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "烘焙温度下限",
                        "id" : "a4623b1e-ef0e-4a87-b334-a36f56a830b3",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "label" : "momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "code" : "MomLowerLimitOfBakingTemp(MomMaterialId)",
                        "originalId" : "a4623b1e-ef0e-4a87-b334-a36f56a830b3"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "常规最大烘焙次数",
                        "id" : "fb54c693-9c9d-4b45-8c4b-4bdb79a2ff6d",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "label" : "momlnventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "code" : "MomRegularMaximumBakingTimes(MomMaterialId)",
                        "originalId" : "fb54c693-9c9d-4b45-8c4b-4bdb79a2ff6d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "是否核电",
                        "id" : "4f177e24-7364-4193-a022-18ddadc30284",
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
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomIsNuclearPower",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomIsNuclearPower",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomIsNuclearPower",
                        "label" : "momlnventory_MomMaterialId_MomIsNuclearPower",
                        "code" : "MomIsNuclearPower(MomMaterialId)",
                        "originalId" : "4f177e24-7364-4193-a022-18ddadc30284"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "核电最大烘焙次数",
                        "id" : "043005af-792f-4321-b83c-df9ab3d4cde8",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "label" : "momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "code" : "MomNuclearPowerMaxBakingTimes(MomMaterialId)",
                        "originalId" : "043005af-792f-4321-b83c-df9ab3d4cde8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "出库时长限制",
                        "id" : "f55370e7-a2da-4f81-9b99-a82738df11d1",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomOutboundTimeLimit",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomOutboundTimeLimit",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomOutboundTimeLimit",
                        "label" : "momlnventory_MomMaterialId_MomOutboundTimeLimit",
                        "code" : "MomOutboundTimeLimit(MomMaterialId)",
                        "originalId" : "f55370e7-a2da-4f81-9b99-a82738df11d1"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "是否专用",
                        "id" : "8b642236-ab93-4c74-aef4-d34d84f8beb4",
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
                        "path" : "Momlnventory.Momlnventory_MomMaterialId_MomIsSpecialUse",
                        "bindingField" : "momlnventory_Momlnventory_MomMaterialId_MomIsSpecialUse",
                        "bindingPath" : "momlnventory.momlnventory_MomMaterialId_MomIsSpecialUse",
                        "label" : "momlnventory_MomMaterialId_MomIsSpecialUse",
                        "code" : "MomIsSpecialUse(MomMaterialId)",
                        "originalId" : "8b642236-ab93-4c74-aef4-d34d84f8beb4"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "货位",
                        "id" : "f33670a0-cb2c-4042-aa54-88ec925e8fe9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "Momlnventory.Momlnventory_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momlnventory_Momlnventory_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momlnventory.momlnventory_MomGoodsAllocation_MomGoodsAllocation",
                        "label" : "momlnventory_MomGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                        "originalId" : "f33670a0-cb2c-4042-aa54-88ec925e8fe9"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "require" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "multiLanguage" : false,
                        "name" : "实物库存",
                        "id" : "0be0894e-246d-4d8a-a8e6-efae52c83aad",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "Momlnventory.Momlnventory_MomPhysicallnventory",
                        "originalId" : "0be0894e-246d-4d8a-a8e6-efae52c83aad",
                        "label" : "momlnventory_MomPhysicallnventory",
                        "bindingField" : "momlnventory_Momlnventory_MomPhysicallnventory",
                        "bindingPath" : "momlnventory.momlnventory_MomPhysicallnventory",
                        "code" : "MomPhysicallnventory"
                      } ],
                      "primary" : "momlnventory",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLKCMX2ba8",
                      "displayName" : "库存明细"
                    },
                    "path" : "Momlnventory",
                    "bindingField" : "momlnventory",
                    "bindingPath" : "momlnventory",
                    "label" : "momlnventory",
                    "code" : "Momlnventory",
                    "originalId" : "44d5558f-6428-41f2-8bea-596926ece4a8"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移出货位",
                    "id" : "39f08eb6-6c49-41d2-8ce4-1cda12e3e4ae",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "移出货位",
                        "id" : "8dfe77fa-d36f-4e67-8549-c180bb81b6b7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut",
                        "bindingField" : "momGoodsAllocationMoveOut",
                        "bindingPath" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut",
                        "label" : "momGoodsAllocationMoveOut",
                        "code" : "MomGoodsAllocationMoveOut",
                        "originalId" : "8dfe77fa-d36f-4e67-8549-c180bb81b6b7"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "aaa12ab7-0efc-476e-aa82-e170591b5d30",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_ID",
                        "bindingField" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_ID",
                        "bindingPath" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_ID",
                        "label" : "momGoodsAllocationMoveOut_ID",
                        "code" : "ID",
                        "originalId" : "aaa12ab7-0efc-476e-aa82-e170591b5d30"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "1cf25e4b-b115-40f6-b05a-6088e730285e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomWarehouseName",
                        "bindingField" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomWarehouseName",
                        "bindingPath" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomWarehouseName",
                        "label" : "momGoodsAllocationMoveOut_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "1cf25e4b-b115-40f6-b05a-6088e730285e"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区信息",
                        "id" : "bd587b85-d735-4ef0-b22b-6bface0382bd",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomReservoirAreaMessage",
                        "bindingField" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomReservoirAreaMessage",
                        "bindingPath" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomReservoirAreaMessage",
                        "label" : "momGoodsAllocationMoveOut_MomReservoirAreaMessage",
                        "code" : "MomReservoirAreaMessage",
                        "originalId" : "bd587b85-d735-4ef0-b22b-6bface0382bd"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "货位",
                        "id" : "544f3c4d-425b-454d-82b5-67dbde082ecb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation",
                        "label" : "momGoodsAllocationMoveOut_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "544f3c4d-425b-454d-82b5-67dbde082ecb"
                      } ],
                      "primary" : "momGoodsAllocationMoveOut",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLHWXX8dfe",
                      "displayName" : "货位信息"
                    },
                    "path" : "MomGoodsAllocationMoveOut",
                    "bindingField" : "momGoodsAllocationMoveOut",
                    "bindingPath" : "momGoodsAllocationMoveOut",
                    "label" : "momGoodsAllocationMoveOut",
                    "code" : "MomGoodsAllocationMoveOut",
                    "originalId" : "39f08eb6-6c49-41d2-8ce4-1cda12e3e4ae"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移入货位",
                    "id" : "cbb116d6-1f4c-40cc-a058-8edb0ca21d3c",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "移入货位",
                        "id" : "60382f43-749f-41d5-bbd3-27453cba0fa3",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn",
                        "bindingField" : "momGoodsAllocationMoveOn",
                        "bindingPath" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn",
                        "label" : "momGoodsAllocationMoveOn",
                        "code" : "MomGoodsAllocationMoveOn",
                        "originalId" : "60382f43-749f-41d5-bbd3-27453cba0fa3"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "06783b11-3c36-4ab7-9102-60042b09bd49",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_ID",
                        "bindingField" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_ID",
                        "bindingPath" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_ID",
                        "label" : "momGoodsAllocationMoveOn_ID",
                        "code" : "ID",
                        "originalId" : "06783b11-3c36-4ab7-9102-60042b09bd49"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "8f0b1b47-4fde-4e22-8360-39ba61e26839",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomWarehouseName",
                        "bindingField" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomWarehouseName",
                        "bindingPath" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomWarehouseName",
                        "label" : "momGoodsAllocationMoveOn_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "8f0b1b47-4fde-4e22-8360-39ba61e26839"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区信息",
                        "id" : "73196df4-c0df-4284-a093-25bd205d95e7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomReservoirAreaMessage",
                        "bindingField" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomReservoirAreaMessage",
                        "bindingPath" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomReservoirAreaMessage",
                        "label" : "momGoodsAllocationMoveOn_MomReservoirAreaMessage",
                        "code" : "MomReservoirAreaMessage",
                        "originalId" : "73196df4-c0df-4284-a093-25bd205d95e7"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "货位",
                        "id" : "65f97a4b-3e2a-4ea7-bb53-4bb11c372f28",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation",
                        "label" : "momGoodsAllocationMoveOn_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "65f97a4b-3e2a-4ea7-bb53-4bb11c372f28"
                      } ],
                      "primary" : "momGoodsAllocationMoveOn",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLHWXX6038",
                      "displayName" : "货位信息"
                    },
                    "path" : "MomGoodsAllocationMoveOn",
                    "bindingField" : "momGoodsAllocationMoveOn",
                    "bindingPath" : "momGoodsAllocationMoveOn",
                    "label" : "momGoodsAllocationMoveOn",
                    "code" : "MomGoodsAllocationMoveOn",
                    "originalId" : "cbb116d6-1f4c-40cc-a058-8edb0ca21d3c"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移出库区",
                    "id" : "a0820381-c19f-432f-a278-a73451163487",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "移出库区",
                        "id" : "8e76796f-8d23-403e-aa8b-4e43bf0a9011",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut",
                        "bindingField" : "momReservoirAreaMoveOut",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut",
                        "label" : "momReservoirAreaMoveOut",
                        "code" : "MomReservoirAreaMoveOut",
                        "originalId" : "8e76796f-8d23-403e-aa8b-4e43bf0a9011"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "6d056cc3-1ef6-4eb5-bf10-d5ecb9127426",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_ID",
                        "bindingField" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_ID",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_ID",
                        "label" : "momReservoirAreaMoveOut_ID",
                        "code" : "ID",
                        "originalId" : "6d056cc3-1ef6-4eb5-bf10-d5ecb9127426"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "0b2e243b-46a5-475c-986a-d1122f3e80ea",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomWarehouseName",
                        "bindingField" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomWarehouseName",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomWarehouseName",
                        "label" : "momReservoirAreaMoveOut_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "0b2e243b-46a5-475c-986a-d1122f3e80ea"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区编码",
                        "id" : "ec146c9c-f374-40fa-85a9-cb37f33dea21",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaCode",
                        "bindingField" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaCode",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaCode",
                        "label" : "momReservoirAreaMoveOut_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "originalId" : "ec146c9c-f374-40fa-85a9-cb37f33dea21"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区名称",
                        "id" : "e096c261-c1ac-4c93-bf9c-4c6191fb67b1",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaName",
                        "bindingField" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName",
                        "label" : "momReservoirAreaMoveOut_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "originalId" : "e096c261-c1ac-4c93-bf9c-4c6191fb67b1"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区类型",
                        "id" : "4205eb93-89bb-42ab-b451-dba6b0c5884d",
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
                            "name" : "普通存储",
                            "value" : "0"
                          }, {
                            "name" : "烘焙存储",
                            "value" : "1"
                          }, {
                            "name" : "在制品存储",
                            "value" : "2"
                          }, {
                            "name" : "超期检修存储",
                            "value" : "3"
                          }, {
                            "name" : "报废存储",
                            "value" : "4"
                          } ]
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaType",
                        "bindingField" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaType",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaType",
                        "label" : "momReservoirAreaMoveOut_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "originalId" : "4205eb93-89bb-42ab-b451-dba6b0c5884d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "所属作业组",
                        "id" : "e302e152-5157-443b-9cd9-6c151ffcf4bb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomAssignmentGroup",
                        "bindingField" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomAssignmentGroup",
                        "bindingPath" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomAssignmentGroup",
                        "label" : "momReservoirAreaMoveOut_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "originalId" : "e302e152-5157-443b-9cd9-6c151ffcf4bb"
                      } ],
                      "primary" : "momReservoirAreaMoveOut",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLKQXX8e76",
                      "displayName" : "库区信息"
                    },
                    "path" : "MomReservoirAreaMoveOut",
                    "bindingField" : "momReservoirAreaMoveOut",
                    "bindingPath" : "momReservoirAreaMoveOut",
                    "label" : "momReservoirAreaMoveOut",
                    "code" : "MomReservoirAreaMoveOut",
                    "originalId" : "a0820381-c19f-432f-a278-a73451163487"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移入库区",
                    "id" : "045955ee-4ce6-4ee7-a2b6-f058f7acef06",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "移入库区",
                        "id" : "7915b223-767b-4cf6-813e-ec4f21c98bdc",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn",
                        "bindingField" : "momReservoirAreaMoveOn",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn",
                        "label" : "momReservoirAreaMoveOn",
                        "code" : "MomReservoirAreaMoveOn",
                        "originalId" : "7915b223-767b-4cf6-813e-ec4f21c98bdc"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "78b5b80d-e334-4948-a743-f87a7f2ddebf",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_ID",
                        "bindingField" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_ID",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_ID",
                        "label" : "momReservoirAreaMoveOn_ID",
                        "code" : "ID",
                        "originalId" : "78b5b80d-e334-4948-a743-f87a7f2ddebf"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "8392f452-1a54-4bda-b6b5-b0eb2297914d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomWarehouseName",
                        "bindingField" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomWarehouseName",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomWarehouseName",
                        "label" : "momReservoirAreaMoveOn_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "8392f452-1a54-4bda-b6b5-b0eb2297914d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区编码",
                        "id" : "ae03f3a0-def4-4f14-996a-b428046bb6d6",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaCode",
                        "bindingField" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaCode",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaCode",
                        "label" : "momReservoirAreaMoveOn_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "originalId" : "ae03f3a0-def4-4f14-996a-b428046bb6d6"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区名称",
                        "id" : "333a9803-99b9-448c-b83c-944a273da528",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaName",
                        "bindingField" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName",
                        "label" : "momReservoirAreaMoveOn_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "originalId" : "333a9803-99b9-448c-b83c-944a273da528"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "库区类型",
                        "id" : "1a5e88ff-ccba-47e3-bee0-255ba3b78453",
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
                            "name" : "普通存储",
                            "value" : "0"
                          }, {
                            "name" : "烘焙存储",
                            "value" : "1"
                          }, {
                            "name" : "在制品存储",
                            "value" : "2"
                          }, {
                            "name" : "超期检修存储",
                            "value" : "3"
                          }, {
                            "name" : "报废存储",
                            "value" : "4"
                          } ]
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaType",
                        "bindingField" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaType",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaType",
                        "label" : "momReservoirAreaMoveOn_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "originalId" : "1a5e88ff-ccba-47e3-bee0-255ba3b78453"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "所属作业组",
                        "id" : "a5b3af79-b1f8-4f82-8d1b-b6f75cce8019",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomAssignmentGroup",
                        "bindingField" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomAssignmentGroup",
                        "bindingPath" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomAssignmentGroup",
                        "label" : "momReservoirAreaMoveOn_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "originalId" : "a5b3af79-b1f8-4f82-8d1b-b6f75cce8019"
                      } ],
                      "primary" : "momReservoirAreaMoveOn",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLKQXX7915",
                      "displayName" : "库区信息"
                    },
                    "path" : "MomReservoirAreaMoveOn",
                    "bindingField" : "momReservoirAreaMoveOn",
                    "bindingPath" : "momReservoirAreaMoveOn",
                    "label" : "momReservoirAreaMoveOn",
                    "code" : "MomReservoirAreaMoveOn",
                    "originalId" : "045955ee-4ce6-4ee7-a2b6-f058f7acef06"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "0bbc8976-0f6e-41e5-bab1-8da5c5cbd741",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo0bbc",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "创建人",
                        "id" : "0bbc8976-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "code" : "CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "创建时间",
                        "id" : "0bbc8976-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "label" : "createdOn",
                        "code" : "CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "最后修改人",
                        "id" : "0bbc8976-db7d-4441-a911-2d11ca7e8a44",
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
                        "code" : "LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "最后修改时间",
                        "id" : "0bbc8976-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "label" : "lastChangedOn",
                        "code" : "LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "originalId" : "0bbc8976-0f6e-41e5-bab1-8da5c5cbd741"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "基础数据",
                    "id" : "4c298b0c-deb1-4871-acd3-74af131c1d7c",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "基础数据",
                        "id" : "7ebdef1d-c968-499e-bbad-63366496bc17",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData",
                        "label" : "momBasicData",
                        "code" : "MomBasicData",
                        "originalId" : "7ebdef1d-c968-499e-bbad-63366496bc17",
                        "bindingPath" : "momBasicData.momBasicData",
                        "bindingField" : "momBasicData"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "主键",
                        "id" : "11051a1d-ebfb-46e0-8084-b991bed18e4a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_ID",
                        "label" : "momBasicData_ID",
                        "code" : "ID",
                        "originalId" : "11051a1d-ebfb-46e0-8084-b991bed18e4a",
                        "bindingPath" : "momBasicData.momBasicData_ID",
                        "bindingField" : "momBasicData_MomBasicData_ID"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料编码",
                        "id" : "c6cbe88a-2841-4445-8c87-27e6d4e77446",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomMaterialCode",
                        "label" : "momBasicData_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "originalId" : "c6cbe88a-2841-4445-8c87-27e6d4e77446",
                        "bindingPath" : "momBasicData.momBasicData_MomMaterialCode",
                        "bindingField" : "momBasicData_MomBasicData_MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料名称",
                        "id" : "fffd9db0-5d46-4198-83c0-de792633d5de",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomMaterialName",
                        "label" : "momBasicData_MomMaterialName",
                        "code" : "MomMaterialName",
                        "originalId" : "fffd9db0-5d46-4198-83c0-de792633d5de",
                        "bindingPath" : "momBasicData.momBasicData_MomMaterialName",
                        "bindingField" : "momBasicData_MomBasicData_MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "牌号",
                        "id" : "45fc3fcb-c14f-478c-ae30-76613a468c9f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomMark",
                        "label" : "momBasicData_MomMark",
                        "code" : "MomMark",
                        "originalId" : "45fc3fcb-c14f-478c-ae30-76613a468c9f",
                        "bindingPath" : "momBasicData.momBasicData_MomMark",
                        "bindingField" : "momBasicData_MomBasicData_MomMark"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "规格",
                        "id" : "ffabdf3e-cf58-40e1-aaca-d4b555dfa459",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomSpecifications",
                        "label" : "momBasicData_MomSpecifications",
                        "code" : "MomSpecifications",
                        "originalId" : "ffabdf3e-cf58-40e1-aaca-d4b555dfa459",
                        "bindingPath" : "momBasicData.momBasicData_MomSpecifications",
                        "bindingField" : "momBasicData_MomBasicData_MomSpecifications"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "标准烘焙时间",
                        "id" : "cd923c50-a1f5-4b0a-a4d5-78679f1d2652",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomStandardBakingTime",
                        "label" : "momBasicData_MomStandardBakingTime",
                        "code" : "MomStandardBakingTime",
                        "originalId" : "cd923c50-a1f5-4b0a-a4d5-78679f1d2652",
                        "bindingPath" : "momBasicData.momBasicData_MomStandardBakingTime",
                        "bindingField" : "momBasicData_MomBasicData_MomStandardBakingTime"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙时间上限",
                        "id" : "8aa5c66c-a2ae-48d4-a214-76da386315e3",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomBakingTimeUpperLimit",
                        "label" : "momBasicData_MomBakingTimeUpperLimit",
                        "code" : "MomBakingTimeUpperLimit",
                        "originalId" : "8aa5c66c-a2ae-48d4-a214-76da386315e3",
                        "bindingPath" : "momBasicData.momBasicData_MomBakingTimeUpperLimit",
                        "bindingField" : "momBasicData_MomBasicData_MomBakingTimeUpperLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙时间下限",
                        "id" : "b2953280-a181-43f2-97f5-a0df0da8ac95",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomBakingTimeLowerLimit",
                        "label" : "momBasicData_MomBakingTimeLowerLimit",
                        "code" : "MomBakingTimeLowerLimit",
                        "originalId" : "b2953280-a181-43f2-97f5-a0df0da8ac95",
                        "bindingPath" : "momBasicData.momBasicData_MomBakingTimeLowerLimit",
                        "bindingField" : "momBasicData_MomBasicData_MomBakingTimeLowerLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "标准烘焙温度",
                        "id" : "5de12e10-de21-4dab-97b7-5e2f4299ef81",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomStandardBakingTemp",
                        "label" : "momBasicData_MomStandardBakingTemp",
                        "code" : "MomStandardBakingTemp",
                        "originalId" : "5de12e10-de21-4dab-97b7-5e2f4299ef81",
                        "bindingPath" : "momBasicData.momBasicData_MomStandardBakingTemp",
                        "bindingField" : "momBasicData_MomBasicData_MomStandardBakingTemp"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙温度上限",
                        "id" : "2a5a00d0-ded6-465b-a867-ae8825b21e0b",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomUpperLimitOfBakingTemp",
                        "label" : "momBasicData_MomUpperLimitOfBakingTemp",
                        "code" : "MomUpperLimitOfBakingTemp",
                        "originalId" : "2a5a00d0-ded6-465b-a867-ae8825b21e0b",
                        "bindingPath" : "momBasicData.momBasicData_MomUpperLimitOfBakingTemp",
                        "bindingField" : "momBasicData_MomBasicData_MomUpperLimitOfBakingTemp"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙温度下限",
                        "id" : "83153cea-8556-4e65-9671-00c50282b49b",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomLowerLimitOfBakingTemp",
                        "label" : "momBasicData_MomLowerLimitOfBakingTemp",
                        "code" : "MomLowerLimitOfBakingTemp",
                        "originalId" : "83153cea-8556-4e65-9671-00c50282b49b",
                        "bindingPath" : "momBasicData.momBasicData_MomLowerLimitOfBakingTemp",
                        "bindingField" : "momBasicData_MomBasicData_MomLowerLimitOfBakingTemp"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "检验编码",
                        "id" : "e8b694ba-569b-447c-aa3c-c7f50e458692",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomInspectionCode",
                        "label" : "momBasicData_MomInspectionCode",
                        "code" : "MomInspectionCode",
                        "originalId" : "e8b694ba-569b-447c-aa3c-c7f50e458692",
                        "bindingPath" : "momBasicData.momBasicData_MomInspectionCode",
                        "bindingField" : "momBasicData_MomBasicData_MomInspectionCode"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "单位",
                        "id" : "35e295b3-70db-449b-a5d8-9bbe386067de",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomUnit",
                        "label" : "momBasicData_MomUnit",
                        "code" : "MomUnit",
                        "originalId" : "35e295b3-70db-449b-a5d8-9bbe386067de",
                        "bindingPath" : "momBasicData.momBasicData_MomUnit",
                        "bindingField" : "momBasicData_MomBasicData_MomUnit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "数量",
                        "id" : "23e0b82a-197f-4991-862a-3430d911f948",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomQuantity",
                        "label" : "momBasicData_MomQuantity",
                        "code" : "MomQuantity",
                        "originalId" : "23e0b82a-197f-4991-862a-3430d911f948",
                        "bindingPath" : "momBasicData.momBasicData_MomQuantity",
                        "bindingField" : "momBasicData_MomBasicData_MomQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "有效期",
                        "id" : "c8028529-927d-43aa-a0b4-52b9a472f394",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomBasicData.MomBasicData_MomPeriodValidity",
                        "label" : "momBasicData_MomPeriodValidity",
                        "code" : "MomPeriodValidity",
                        "originalId" : "c8028529-927d-43aa-a0b4-52b9a472f394",
                        "bindingPath" : "momBasicData.momBasicData_MomPeriodValidity",
                        "bindingField" : "momBasicData_MomBasicData_MomPeriodValidity"
                      } ],
                      "entities" : [ ],
                      "primary" : "momBasicData",
                      "name" : "DGMOMGLLJJCKGLJCSJWH7ebd",
                      "displayName" : "基础数据维护"
                    },
                    "path" : "MomBasicData",
                    "label" : "momBasicData",
                    "code" : "MomBasicData",
                    "originalId" : "4c298b0c-deb1-4871-acd3-74af131c1d7c",
                    "bindingPath" : "momBasicData",
                    "bindingField" : "momBasicData"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "检验编码",
                    "id" : "11cbf900-ba5b-4e9c-b77b-d2cd20f4c042",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "label" : "momInspectionCode",
                    "originalId" : "11cbf900-ba5b-4e9c-b77b-d2cd20f4c042",
                    "bindingPath" : "momInspectionCode",
                    "bindingField" : "momInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "移库数量",
                    "id" : "c3ed014d-5a76-4d65-86ce-0f6457572b7b",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomNumber",
                    "code" : "MomNumber",
                    "label" : "momNumber",
                    "originalId" : "c3ed014d-5a76-4d65-86ce-0f6457572b7b",
                    "bindingPath" : "momNumber",
                    "bindingField" : "momNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "移库时间",
                    "id" : "f551748f-ce4b-4a89-a5b9-d90e767e4254",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomTansferTime",
                    "originalId" : "f551748f-ce4b-4a89-a5b9-d90e767e4254",
                    "label" : "momTansferTime",
                    "code" : "MomTansferTime",
                    "bindingField" : "momTansferTime",
                    "bindingPath" : "momTansferTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘焙计划明细id（自动移库任务撤回用）",
                    "id" : "14f41b2a-ed8d-497b-a5cb-3c492fe7c96d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 4000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomhbjhmxId",
                    "bindingPath" : "momhbjhmxId",
                    "bindingField" : "momhbjhmxId",
                    "code" : "MomhbjhmxId",
                    "label" : "momhbjhmxId",
                    "originalId" : "14f41b2a-ed8d-497b-a5cb-3c492fe7c96d"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "生产管理id",
                    "id" : "ca169f69-83d4-473f-b86e-3cb742aa2d02",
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
                        "name" : "生产管理id",
                        "id" : "3c6017f6-7aaf-429b-aa46-3bef56332a66",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId",
                        "bindingField" : "momProductionOrderId",
                        "code" : "MomProductionOrderId",
                        "label" : "momProductionOrderId",
                        "originalId" : "3c6017f6-7aaf-429b-aa46-3bef56332a66"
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
                        "id" : "c4330da5-5625-4a31-a1a6-14a878f4b5f5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_ID",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_ID",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_ID",
                        "code" : "ID",
                        "label" : "momProductionOrderId_ID",
                        "originalId" : "c4330da5-5625-4a31-a1a6-14a878f4b5f5"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "工号",
                        "id" : "aaa97708-5cb0-4396-949e-6a9e0a64ac5b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momJobNumber",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momJobNumber",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                        "code" : "momJobNumber",
                        "label" : "momProductionOrderId_momJobNumber",
                        "originalId" : "aaa97708-5cb0-4396-949e-6a9e0a64ac5b"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "部件图号",
                        "id" : "c8af2044-b61b-4624-9786-8b4de6e68a95",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                        "code" : "momPartsDrawingNumber",
                        "label" : "momProductionOrderId_momPartsDrawingNumber",
                        "originalId" : "c8af2044-b61b-4624-9786-8b4de6e68a95"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "部件名称",
                        "id" : "d32d2799-aeff-46d9-a03d-feedc5b9ad58",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingName",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momPartsDrawingName",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingName",
                        "code" : "momPartsDrawingName",
                        "label" : "momProductionOrderId_momPartsDrawingName",
                        "originalId" : "d32d2799-aeff-46d9-a03d-feedc5b9ad58"
                      } ],
                      "primary" : "momProductionOrderId",
                      "entities" : [ ],
                      "name" : "DGMOMGLCLFSCGL3c60",
                      "displayName" : "生产管理"
                    },
                    "path" : "MomProductionOrderId",
                    "bindingPath" : "momProductionOrderId",
                    "bindingField" : "momProductionOrderId",
                    "code" : "MomProductionOrderId",
                    "label" : "momProductionOrderId",
                    "originalId" : "ca169f69-83d4-473f-b86e-3cb742aa2d02"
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
                    "id" : "d055f8db-bc40-42cf-8401-47a1a493d765",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "d055f8db-bc40-42cf-8401-47a1a493d765"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "编辑状态（控制按钮权限用）",
                    "id" : "ab11f318-e81f-4e64-8d56-63b154fbc297",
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
                        "name" : "未编辑",
                        "value" : "0"
                      }, {
                        "name" : "已编辑",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomEditState",
                    "originalId" : "ab11f318-e81f-4e64-8d56-63b154fbc297",
                    "code" : "MomEditState",
                    "label" : "momEditState",
                    "bindingPath" : "momEditState",
                    "bindingField" : "momEditState"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "待焙烘量",
                    "id" : "c8171a81-fa98-4118-a38c-4980bf82bd96",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomWaitBakingVolume",
                    "originalId" : "c8171a81-fa98-4118-a38c-4980bf82bd96",
                    "label" : "momWaitBakingVolume",
                    "code" : "MomWaitBakingVolume",
                    "bindingField" : "momWaitBakingVolume",
                    "bindingPath" : "momWaitBakingVolume"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "烘焙规则",
                    "id" : "398d5f05-d133-43aa-b4fa-200b4ab3334f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBakingRules",
                    "label" : "momBakingRules",
                    "code" : "MomBakingRules",
                    "originalId" : "398d5f05-d133-43aa-b4fa-200b4ab3334f",
                    "bindingField" : "momBakingRules",
                    "bindingPath" : "momBakingRules"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "name" : "DGMOMGLYKRWMX",
                  "displayName" : "移库任务明细"
                },
                "label" : "dgmomglykrwmxs",
                "code" : "DGMOMGLYKRWMX"
              } ],
              "name" : "DGMOMGLYKRW",
              "displayName" : "移库任务"
            },
            "label" : "dgmomglykrws",
            "code" : "DGMOMGLYKRW"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "DGMOMGLYKRW_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "移库任务",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "435d6cc9-5cb9-440e-a649-7880241f5757",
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
              "value" : "[{\"sortField\":\"MomTaskNumber\",\"sortType\":\"1\"}]",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e2af6fcb-5163-425e-b9f0-c4dc4f57201c",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1500\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1923",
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
            "id" : "6cbc0980-9038-4214-bd24-31c547eb95bd",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1923",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
            "id" : "f6daae85-bb65-43c5-8ab7-21ba2c6c3bda",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1923",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
            "id" : "28f52285-6782-4b5c-9708-81e69931aaba",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "74602094-467f-41f7-a3c7-94610e3cacae",
            "code" : "rightdatagridcomponentviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "LoadNavList1",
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
            "id" : "090c0018-e46d-477c-95fd-76e375252f8c",
            "code" : "rootviewmodelmydel1",
            "name" : "自定义删除1",
            "params" : [ ],
            "handlerName" : "mydel",
            "cmpId" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "be18c87b-7557-4b58-bedf-9ff95e81cb75",
            "code" : "rootviewmodelmydel2",
            "name" : "自定义删除2",
            "params" : [ ],
            "handlerName" : "mydel",
            "cmpId" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "6c849ace-d636-4589-80a9-6a0d751d136f",
            "code" : "mominspectioncode",
            "name" : "mominspectioncode",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "移库任务",
          "fields" : [ {
            "type" : "Form",
            "id" : "76a25e9e-0523-4f07-933f-beba8b1c3429",
            "fieldName" : "momTaskNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "83eefe74-da99-4ab3-837b-76f6f104e006",
            "fieldName" : "momGenerationMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "生成方式"
            }
          }, {
            "type" : "Form",
            "id" : "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc",
            "fieldName" : "momTaskTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "20a35133-52da-4f69-b170-5448a26cab9e",
            "fieldName" : "momExecutionStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "执行状态"
            }
          }, {
            "type" : "Form",
            "id" : "d6dc4e65-b016-40cc-b956-775e401101d4",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8dbdb7d3-c67e-4026-99bc-dde94a526c90",
            "fieldName" : "momEmployeeld_MomEmployeeld_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b5fbac44-21dd-4df3-85c9-3aeec28fcf57",
            "fieldName" : "momClassesId_MomClassesId_MomClassesName",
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
              "value" : "#{left-data-grid-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e34ea30a-97db-46e3-9305-fb6ea698c313",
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
          "name" : "移库任务明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "fffd9db0-5d46-4198-83c0-de792633d5de",
            "fieldName" : "momBasicData_MomBasicData_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "c6cbe88a-2841-4445-8c87-27e6d4e77446",
            "fieldName" : "momBasicData_MomBasicData_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "45fc3fcb-c14f-478c-ae30-76613a468c9f",
            "fieldName" : "momBasicData_MomBasicData_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ffabdf3e-cf58-40e1-aaca-d4b555dfa459",
            "fieldName" : "momBasicData_MomBasicData_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "c3ed014d-5a76-4d65-86ce-0f6457572b7b",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "数量"
            }
          }, {
            "type" : "Form",
            "id" : "f551748f-ce4b-4a89-a5b9-d90e767e4254",
            "fieldName" : "momTansferTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "操作时间"
            }
          }, {
            "type" : "Form",
            "id" : "d477e109-ecf8-4cc0-bb05-f479d9c725df",
            "fieldName" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "aaa97708-5cb0-4396-949e-6a9e0a64ac5b",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "c8af2044-b61b-4624-9786-8b4de6e68a95",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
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
              "value" : "{DATA~/#{right-data-grid-component}/dgmomglykrwmxs/id}",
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
            "isInvalid" : false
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
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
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
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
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
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/dgmomglykrwmxs",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘焙任务'}}</h4>"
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
                    "id" : "toolBarItem-jf3b",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "新增移库任务",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog1",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelmydel2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "查看",
                    "visible" : false,
                    "click" : "rootviewmodelopenDialog3",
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
                    "id" : "modalcontainer_1923",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "DGMOMGLYKRWCard-uvlr-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "DGMOMGLYKRWCard-uvlr-component-DGMOMGLYKRWCard-root-component"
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
              "id" : "list-filter-container-wqig",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-wqig",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "76a25e9e-0523-4f07-933f-beba8b1c3429",
                  "labelCode" : "MomTaskNumber",
                  "code" : "MomTaskNumber",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "76a25e9e-0523-4f07-933f-beba8b1c3429",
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
                  "id" : "83eefe74-da99-4ab3-837b-76f6f104e006",
                  "labelCode" : "MomGenerationMethod",
                  "code" : "MomGenerationMethod",
                  "name" : "生成方式",
                  "control" : {
                    "id" : "83eefe74-da99-4ab3-837b-76f6f104e006",
                    "controltype" : "dropdown",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "手动生成",
                      "value" : "0"
                    }, {
                      "name" : "自动生成",
                      "value" : "1"
                    } ]
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "20a35133-52da-4f69-b170-5448a26cab9e",
                  "labelCode" : "MomExecutionStatus",
                  "code" : "MomExecutionStatus",
                  "name" : "执行状态",
                  "control" : {
                    "id" : "20a35133-52da-4f69-b170-5448a26cab9e",
                    "controltype" : "dropdown",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未开始",
                      "value" : "0"
                    }, {
                      "name" : "执行中",
                      "value" : "1"
                    }, {
                      "name" : "已完成",
                      "value" : "2"
                    } ]
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "b381092a-72d9-4d53-b7a5-1dadd7880c29",
                  "labelCode" : "MomEmployeeld.MomEmployeeld_Name",
                  "code" : "Name",
                  "name" : "申请人",
                  "control" : {
                    "id" : "b381092a-72d9-4d53-b7a5-1dadd7880c29",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                    "uri" : "DGMOMGLYKRW.momEmployeeld_MomEmployeeld_Name",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "name",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc",
                  "labelCode" : "MomTaskTime",
                  "code" : "MomTaskTime",
                  "name" : "任务时间",
                  "control" : {
                    "id" : "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc",
                    "controltype" : "date",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "format" : "yyyy-MM-dd"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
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
              "dataSource" : "dgmomglykrws",
              "fields" : [ {
                "id" : "momTaskNumber_76a25e9e_9zxf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务编号",
                "captionTemplate" : null,
                "dataField" : "momTaskNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskNumber",
                  "field" : "76a25e9e-0523-4f07-933f-beba8b1c3429",
                  "fullPath" : "MomTaskNumber"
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
                "id" : "momGenerationMethod_83eefe74_0vcb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生成方式",
                "captionTemplate" : null,
                "dataField" : "momGenerationMethod",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGenerationMethod",
                  "field" : "83eefe74-da99-4ab3-837b-76f6f104e006",
                  "fullPath" : "MomGenerationMethod"
                },
                "enumData" : [ {
                  "name" : "手动生成",
                  "value" : "0"
                }, {
                  "name" : "自动生成",
                  "value" : "1"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momEmployeeld_MomEmployeeld_Name_8dbdb7d3_vu1n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作人员",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeld_MomEmployeeld_Name",
                  "field" : "8dbdb7d3-c67e-4026-99bc-dde94a526c90",
                  "fullPath" : "MomEmployeeld.MomEmployeeld_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEmployeeld.momEmployeeld_Name",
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
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_d6dc4e65_75nl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "d6dc4e65-b016-40cc-b956-775e401101d4",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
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
                "id" : "momClassesId_MomClassesId_MomClassesName_b5fbac44_7qvm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班次名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momClassesId_MomClassesId_MomClassesName",
                  "field" : "b5fbac44-21dd-4df3-85c9-3aeec28fcf57",
                  "fullPath" : "MomClassesId.MomClassesId_MomClassesName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momClassesId.momClassesId_MomClassesName",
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
                "id" : "momTaskTime_7f58b938_v7or",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务时间",
                "captionTemplate" : null,
                "dataField" : "momTaskTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskTime",
                  "field" : "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc",
                  "fullPath" : "MomTaskTime"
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
                  "dateFormat" : "yyyy-MM-dd"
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
                "id" : "momExecutionStatus_20a35133_p7ej",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "执行状态",
                "captionTemplate" : null,
                "dataField" : "momExecutionStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momExecutionStatus",
                  "field" : "20a35133-52da-4f69-b170-5448a26cab9e",
                  "fullPath" : "MomExecutionStatus"
                },
                "enumData" : [ {
                  "name" : "未开始",
                  "value" : "0"
                }, {
                  "name" : "执行中",
                  "value" : "1"
                }, {
                  "name" : "已完成",
                  "value" : "2"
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
                "captionTipStyler" : ""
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
              "dataSource" : "dgmomglykrwmxs",
              "fields" : [ {
                "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_aaa97708_0b49",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                  "field" : "aaa97708-5cb0-4396-949e-6a9e0a64ac5b",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionOrderId.momProductionOrderId_momJobNumber",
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
                "id" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_c8af2044_4ef2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                  "field" : "c8af2044-b61b-4624-9786-8b4de6e68a95",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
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
                "id" : "momBasicData_MomBasicData_MomMaterialName_fffd9db0_09y9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomMaterialName",
                  "field" : "fffd9db0-5d46-4198-83c0-de792633d5de",
                  "fullPath" : "MomBasicData.MomBasicData_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBasicData.momBasicData_MomMaterialName",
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
                "enableFilter" : true,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBasicData_MomBasicData_MomMaterialCode_c6cbe88a_s47q",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomMaterialCode",
                  "field" : "c6cbe88a-2841-4445-8c87-27e6d4e77446",
                  "fullPath" : "MomBasicData.MomBasicData_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBasicData.momBasicData_MomMaterialCode",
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
                "enableFilter" : true,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBasicData_MomBasicData_MomMark_45fc3fcb_xixh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomMark",
                  "field" : "45fc3fcb-c14f-478c-ae30-76613a468c9f",
                  "fullPath" : "MomBasicData.MomBasicData_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBasicData.momBasicData_MomMark",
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
                "enableFilter" : true,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momBasicData_MomBasicData_MomSpecifications_ffabdf3e_ze6j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomSpecifications",
                  "field" : "ffabdf3e-cf58-40e1-aaca-d4b555dfa459",
                  "fullPath" : "MomBasicData.MomBasicData_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBasicData.momBasicData_MomSpecifications",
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
                "enableFilter" : true,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momNumber_c3ed014d_sjn6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "c3ed014d-5a76-4d65-86ce-0f6457572b7b",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNumber",
                "dataType" : "number",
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : ".",
                  "prefix" : "",
                  "suffix" : ""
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
                "colTemplate" : ""
              }, {
                "id" : "momTansferTime_f551748f_g5rl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTansferTime",
                  "field" : "f551748f-ce4b-4a89-a5b9-d90e767e4254",
                  "fullPath" : "MomTansferTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTansferTime",
                "dataType" : "datetime",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
              }, {
                "id" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_d477e109_sg3u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
                  "field" : "d477e109-ecf8-4cc0-bb05-f479d9c725df",
                  "fullPath" : "Momlnventory.Momlnventory_MomMaterialId_MomPeriodValidity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momlnventory.momlnventory_MomMaterialId_MomPeriodValidity",
                "dataType" : "datetime",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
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
              "enableFilterRow" : true,
              "remoteFilter" : false,
              "showFilterBar" : true,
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
              "filterType" : "enableFilterRow",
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
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/webcmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "e34ea30a-97db-46e3-9305-fb6ea698c313",
            "handler" : "Filter"
          }, {
            "host" : "74602094-467f-41f7-a3c7-94610e3cacae",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "435d6cc9-5cb9-440e-a649-7880241f5757",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "e2af6fcb-5163-425e-b9f0-c4dc4f57201c",
            "handler" : "openDialog"
          }, {
            "host" : "6cbc0980-9038-4214-bd24-31c547eb95bd",
            "handler" : "openDialog"
          }, {
            "host" : "f6daae85-bb65-43c5-8ab7-21ba2c6c3bda",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
          "path" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
          "name" : "DGMOMGLYKRW_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "d758bf3a-1103-474c-aac3-f829dac3a35e",
            "handler" : "mymethod"
          }, {
            "host" : "a375ede9-ba97-45b7-8995-30bc3dd87997",
            "handler" : "mymethod"
          }, {
            "host" : "28f52285-6782-4b5c-9708-81e69931aaba",
            "handler" : "mymethod"
          }, {
            "host" : "090c0018-e46d-477c-95fd-76e375252f8c",
            "handler" : "mydel"
          }, {
            "host" : "be18c87b-7557-4b58-bedf-9ff95e81cb75",
            "handler" : "mydel"
          } ],
          "code" : "DGMOMGLYKRW_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-migrationtasksym-front",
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
          "sourceComponent" : "DGMOMGLYKRWCard-uvlr-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "DGMOMGLYKRW",
          "invoke" : "load",
          "invokeComponentId" : "left-data-grid-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "5e793cde-2065-47b9-9419-e30ed0955fbe",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "toolBarItem-jf3b",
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
                "id" : "e2af6fcb-5163-425e-b9f0-c4dc4f57201c",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1500\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_1923",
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
                "id" : "be18c87b-7557-4b58-bedf-9ff95e81cb75",
                "label" : "rootviewmodelmydel2",
                "name" : "自定义删除2",
                "handlerName" : "mydel",
                "params" : [ ],
                "cmpId" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
                "label" : "DGMOMGLYKRW_frm_Controller",
                "name" : "移库任务_frm_Controller"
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
                "id" : "28f52285-6782-4b5c-9708-81e69931aaba",
                "label" : "rootviewmodelmymethod1",
                "name" : "自定义调用弹窗1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d86c58e8-ebcd-479a-ad53-325cb39102df",
                "label" : "DGMOMGLYKRW_frm_Controller",
                "name" : "移库任务_frm_Controller"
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
                "id" : "f6daae85-bb65-43c5-8ab7-21ba2c6c3bda",
                "label" : "rootviewmodelopenDialog3",
                "name" : "弹出窗口3",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_1923",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
            "id" : "list-filter-wqig",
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
                "id" : "e34ea30a-97db-46e3-9305-fb6ea698c313",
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
          "id" : "DGMOMGLYKRWCard-uvlr-component",
          "uri" : "f2ae7084-bf8c-4020-8d04-a3b3d236b843",
          "name" : "移库任务卡片",
          "code" : "DGMOMGLYKRWCard",
          "fileName" : "DGMOMGLYKRWCard.frm",
          "filePath" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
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
          "containerId" : "modalcontainer_1923",
          "useIsolateJs" : false,
          "projectName" : "bo-migrationtasksym-front",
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
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}