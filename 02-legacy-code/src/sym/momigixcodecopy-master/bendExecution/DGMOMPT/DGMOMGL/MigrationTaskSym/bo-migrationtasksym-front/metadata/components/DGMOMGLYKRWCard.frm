{
  "Header" : {
    "Code" : "DGMOMGLYKRWCard",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
    "CertId" : null,
    "Name" : "移库任务卡片",
    "FileName" : "DGMOMGLYKRWCard.frm",
    "BizobjectID" : "6d3bc01f-3c68-0824-996b-04057ccea6bd",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f2ae7084-bf8c-4020-8d04-a3b3d236b843",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "06fd985f-aa40-41ef-8477-dbf6f2b3e24e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
      "Code" : "DGMOMGLYKRWCard.frm",
      "Name" : "DGMOMGLYKRWCard.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6d3bc01f-3c68-0824-996b-04057ccea6bd"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "f2ae7084-bf8c-4020-8d04-a3b3d236b843",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLYKRWCard",
        "code" : "DGMOMGLYKRWCard",
        "name" : "移库任务卡片",
        "caption" : "移库任务卡片",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-09-25T11:36:17.413Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "b3fb92a9-177b-455b-9f23-e3f3f62b0890",
          "eapiCode" : "DGMOMGLYKRWCard_frm",
          "eapiName" : "移库任务卡片_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
          "voPath" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front",
          "name" : "移库任务卡片_frm",
          "id" : "e41b589f-a592-4fb4-8af6-5183546b88c9",
          "sourceType" : "vo",
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLYKRWCard_frm",
          "entities" : [ {
            "name" : "移库任务",
            "id" : "b9f39da9-aab4-43ca-885b-087a6f941b03",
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
                "id" : "402276bf-fd3e-415b-be1e-c5ab326e5dea",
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
                "originalId" : "402276bf-fd3e-415b-be1e-c5ab326e5dea"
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
                "id" : "4948e5c8-20f5-4fff-ac08-73291d050bb3",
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
                "originalId" : "4948e5c8-20f5-4fff-ac08-73291d050bb3"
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
                "id" : "475e26f2-4782-4329-9c06-c5dc172c91a7",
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
                "originalId" : "475e26f2-4782-4329-9c06-c5dc172c91a7"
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
                "id" : "0b3a629d-19c7-4195-b09e-e485c1ec26ae",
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
                "originalId" : "0b3a629d-19c7-4195-b09e-e485c1ec26ae"
              }, {
                "$type" : "ComplexField",
                "name" : "作业仓库",
                "id" : "43c21f11-4834-4c11-894f-47a03274a396",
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
                    "id" : "e8f1132d-802c-4004-b695-baf8642072e4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "originalId" : "e8f1132d-802c-4004-b695-baf8642072e4",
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
                    "id" : "8fb5d97a-f61f-4caa-a6e8-4297438183fb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "originalId" : "8fb5d97a-f61f-4caa-a6e8-4297438183fb",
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
                    "id" : "8aafedcb-8597-43f1-9ad9-6202fe7e1448",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "originalId" : "8aafedcb-8597-43f1-9ad9-6202fe7e1448",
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
                "originalId" : "43c21f11-4834-4c11-894f-47a03274a396"
              }, {
                "$type" : "ComplexField",
                "name" : "申请人",
                "id" : "71a56370-5c56-4f63-a9da-2c145c73d926",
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
                    "id" : "b2e561fe-516b-4815-8edd-43970632c754",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld_ID",
                    "label" : "momEmployeeld_ID",
                    "code" : "ID",
                    "originalId" : "b2e561fe-516b-4815-8edd-43970632c754",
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
                    "id" : "ab500f8d-7358-45f1-a586-521c534b2705",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld_Code",
                    "label" : "momEmployeeld_Code",
                    "code" : "Code",
                    "originalId" : "ab500f8d-7358-45f1-a586-521c534b2705",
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
                    "id" : "a4417995-9a58-4882-91e8-7d5883eb71fa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeld.MomEmployeeld_Name",
                    "label" : "momEmployeeld_Name",
                    "code" : "Name",
                    "originalId" : "a4417995-9a58-4882-91e8-7d5883eb71fa",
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
                "originalId" : "71a56370-5c56-4f63-a9da-2c145c73d926"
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
                "id" : "0a691476-9edf-4b26-9e4d-bbe54bae8b32",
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
                "originalId" : "0a691476-9edf-4b26-9e4d-bbe54bae8b32"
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
                "id" : "d35d3927-21ef-464c-9992-5af5f90e53a1",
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
                "originalId" : "d35d3927-21ef-464c-9992-5af5f90e53a1"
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
                "id" : "21f4ff05-6cd4-48fc-adad-79d2b4e533c2",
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
                "originalId" : "21f4ff05-6cd4-48fc-adad-79d2b4e533c2"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "9e2c2089-eed7-4163-89d2-2676ad5bc968",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo9e2c",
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
                    "id" : "9e2c2089-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "9e2c2089-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "9e2c2089-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "9e2c2089-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "9e2c2089-eed7-4163-89d2-2676ad5bc968"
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
                "id" : "8869beb8-6675-484e-8068-f1c92ef3fc75",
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
                "originalId" : "8869beb8-6675-484e-8068-f1c92ef3fc75"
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
                "id" : "2b714274-4bd8-4a7d-8eac-355f5043fc33",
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
                "originalId" : "2b714274-4bd8-4a7d-8eac-355f5043fc33"
              }, {
                "$type" : "ComplexField",
                "name" : "班次id",
                "id" : "b4901c58-78b7-442e-9ff5-7843da71cfc7",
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
                    "id" : "c30f2b6c-3d38-4491-aa14-ebf8c44588a6",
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
                    "originalId" : "c30f2b6c-3d38-4491-aa14-ebf8c44588a6"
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
                    "id" : "8f6408d1-0a44-4583-8733-7082c733e0e9",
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
                    "originalId" : "8f6408d1-0a44-4583-8733-7082c733e0e9"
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
                    "id" : "0ea39116-ef23-4ca2-9d37-d6ee05f4eee9",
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
                    "originalId" : "0ea39116-ef23-4ca2-9d37-d6ee05f4eee9"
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
                "originalId" : "b4901c58-78b7-442e-9ff5-7843da71cfc7"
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
                "id" : "9c4af2c6-a571-4189-a4c9-f47b60ebd0b3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBakingTime",
                "originalId" : "9c4af2c6-a571-4189-a4c9-f47b60ebd0b3",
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
                "id" : "c358a361-cedf-40d7-a160-549803afbfb1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBakingTemperature",
                "originalId" : "c358a361-cedf-40d7-a160-549803afbfb1",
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
                "id" : "3b1a159b-1565-4de7-b3e2-f9de419b299d",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomSumBakingVolume",
                "originalId" : "3b1a159b-1565-4de7-b3e2-f9de419b299d",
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
                "id" : "999e986d-f522-4d97-8434-b3ba7eb57716",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomWaitBakingVolume",
                "originalId" : "999e986d-f522-4d97-8434-b3ba7eb57716",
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
                "id" : "dc1969ca-9ba1-4b87-8254-76aa538d6e86",
                "type" : {
                  "$type" : "StringType",
                  "length" : 500,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBakingDetails",
                "originalId" : "dc1969ca-9ba1-4b87-8254-76aa538d6e86",
                "label" : "momBakingDetails",
                "code" : "MomBakingDetails",
                "bindingField" : "momBakingDetails",
                "bindingPath" : "momBakingDetails"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "移库任务明细",
                "id" : "607b754d-b03b-4373-a2b9-9ebec1f62db9",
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
                    "id" : "9122d397-0352-49ef-aa08-0af5ac817d35",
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
                    "originalId" : "9122d397-0352-49ef-aa08-0af5ac817d35"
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
                    "id" : "c06735a7-57fd-4717-859d-e46f12abeb0a",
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
                    "originalId" : "c06735a7-57fd-4717-859d-e46f12abeb0a"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "库存明细id",
                    "id" : "5249872c-10b6-4382-9dcd-226b42c98404",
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
                        "id" : "ab7245bd-8913-4701-b2b5-4cc87831d608",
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
                        "originalId" : "ab7245bd-8913-4701-b2b5-4cc87831d608"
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
                        "id" : "651d07aa-ff9c-4418-9423-53b97be0c234",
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
                        "originalId" : "651d07aa-ff9c-4418-9423-53b97be0c234"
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
                        "id" : "6ecd1508-38f5-4b54-954a-0d44361f9728",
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
                        "originalId" : "6ecd1508-38f5-4b54-954a-0d44361f9728"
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
                        "id" : "956868cf-5d6c-426f-a650-f8b5648f0c38",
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
                        "originalId" : "956868cf-5d6c-426f-a650-f8b5648f0c38"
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
                        "id" : "46ffdde1-94c3-4aa3-b705-f439ff25d257",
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
                        "originalId" : "46ffdde1-94c3-4aa3-b705-f439ff25d257"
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
                        "id" : "78103dab-acc2-4637-bace-e4857d1034a6",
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
                        "originalId" : "78103dab-acc2-4637-bace-e4857d1034a6"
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
                        "id" : "305a1a02-a6de-4a44-9020-33289a4093da",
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
                        "originalId" : "305a1a02-a6de-4a44-9020-33289a4093da"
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
                        "id" : "9facdbae-9f74-49ee-bcb9-a0622e58e787",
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
                        "originalId" : "9facdbae-9f74-49ee-bcb9-a0622e58e787"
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
                        "id" : "793f7419-694d-4481-9db1-93107394d3b8",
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
                        "originalId" : "793f7419-694d-4481-9db1-93107394d3b8"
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
                        "id" : "cb9c9b5e-e363-4f86-9955-6f7f9146ae84",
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
                        "originalId" : "cb9c9b5e-e363-4f86-9955-6f7f9146ae84"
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
                        "id" : "a5fdd715-7c41-4ebd-b020-2b97ac7fc9db",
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
                        "originalId" : "a5fdd715-7c41-4ebd-b020-2b97ac7fc9db"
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
                        "id" : "892294e4-6c3c-4a1a-8f09-189eaf47d37a",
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
                        "originalId" : "892294e4-6c3c-4a1a-8f09-189eaf47d37a"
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
                        "id" : "c3b439a1-af8a-4843-978f-af920d985a98",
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
                        "originalId" : "c3b439a1-af8a-4843-978f-af920d985a98"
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
                        "id" : "62cc9eda-2e32-418e-a8ae-5d53ed636065",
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
                        "originalId" : "62cc9eda-2e32-418e-a8ae-5d53ed636065"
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
                        "id" : "2f061241-e892-4765-982b-979dc96f0490",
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
                        "originalId" : "2f061241-e892-4765-982b-979dc96f0490"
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
                        "id" : "4e607018-8a70-44ee-85e7-8bd9df4c3744",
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
                        "originalId" : "4e607018-8a70-44ee-85e7-8bd9df4c3744"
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
                        "id" : "5a26b373-d920-48b9-8066-5174b3a347a8",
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
                        "originalId" : "5a26b373-d920-48b9-8066-5174b3a347a8"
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
                        "id" : "324d1d69-3bca-441e-83a8-8ac0cd366bd8",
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
                        "originalId" : "324d1d69-3bca-441e-83a8-8ac0cd366bd8"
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
                        "id" : "4456dd12-eb55-472b-a95a-7c090dad5f31",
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
                        "originalId" : "4456dd12-eb55-472b-a95a-7c090dad5f31"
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
                        "id" : "bd610524-2623-4e4d-8210-b6acc49ef815",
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
                        "originalId" : "bd610524-2623-4e4d-8210-b6acc49ef815"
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
                        "id" : "0f22afa1-47cc-4a4d-b2f9-8c9d04c84d78",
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
                        "originalId" : "0f22afa1-47cc-4a4d-b2f9-8c9d04c84d78"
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
                        "id" : "6f930b29-14f8-4377-8d19-043eb94f81e3",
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
                        "originalId" : "6f930b29-14f8-4377-8d19-043eb94f81e3"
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
                        "id" : "466f2513-2b50-4225-9850-0fde8e525905",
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
                        "originalId" : "466f2513-2b50-4225-9850-0fde8e525905"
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
                        "id" : "f29d262a-2f52-449b-bba3-fa3d77a59e8c",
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
                        "originalId" : "f29d262a-2f52-449b-bba3-fa3d77a59e8c"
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
                        "id" : "2836605d-3365-4553-b6ac-5ea27d04fd27",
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
                        "originalId" : "2836605d-3365-4553-b6ac-5ea27d04fd27"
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
                        "id" : "8168bad9-3a8d-4e40-a395-6f192f9f1897",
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
                        "originalId" : "8168bad9-3a8d-4e40-a395-6f192f9f1897"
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
                        "id" : "5b377431-cf37-455c-ac00-d1fa4c8cf5dc",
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
                        "originalId" : "5b377431-cf37-455c-ac00-d1fa4c8cf5dc"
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
                        "id" : "8d76c0e5-29e8-4259-b6e7-8d19b3e13e67",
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
                        "originalId" : "8d76c0e5-29e8-4259-b6e7-8d19b3e13e67"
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
                        "id" : "68278627-8dd9-4814-b36f-09fb8e83f841",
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
                        "originalId" : "68278627-8dd9-4814-b36f-09fb8e83f841"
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
                        "id" : "9b7e439d-ce12-4836-916e-4f7ad685aab9",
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
                        "originalId" : "9b7e439d-ce12-4836-916e-4f7ad685aab9"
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
                        "id" : "66dc6d80-602f-4243-87d8-8938781d0a67",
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
                        "originalId" : "66dc6d80-602f-4243-87d8-8938781d0a67"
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
                        "id" : "086a7129-3542-49f0-af8d-7b23df5f43d7",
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
                        "originalId" : "086a7129-3542-49f0-af8d-7b23df5f43d7"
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
                        "id" : "c029fbbc-7523-491e-97b5-753ec145d620",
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
                        "originalId" : "c029fbbc-7523-491e-97b5-753ec145d620"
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
                        "id" : "8bddf18a-e445-47c0-9444-bb79b66b3400",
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
                        "originalId" : "8bddf18a-e445-47c0-9444-bb79b66b3400"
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
                        "id" : "ce997585-34e7-4a67-bd39-b77611a0c55c",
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
                        "originalId" : "ce997585-34e7-4a67-bd39-b77611a0c55c"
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
                        "id" : "bd16d2f5-ae4f-4283-b275-d1a8d5080ad5",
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
                        "originalId" : "bd16d2f5-ae4f-4283-b275-d1a8d5080ad5"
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
                        "id" : "72d84147-a898-4408-86b7-fb3e26ffb320",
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
                        "originalId" : "72d84147-a898-4408-86b7-fb3e26ffb320"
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
                        "id" : "a5477792-570b-4c1f-a2a7-28a6241ec657",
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
                        "originalId" : "a5477792-570b-4c1f-a2a7-28a6241ec657"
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
                        "id" : "dda56d16-1208-401d-a6c7-97010be3794d",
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
                        "originalId" : "dda56d16-1208-401d-a6c7-97010be3794d"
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
                        "id" : "61b59bab-958c-48af-953d-f9e0265f5b8e",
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
                        "originalId" : "61b59bab-958c-48af-953d-f9e0265f5b8e"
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
                        "id" : "1524b887-52bf-4846-b4a7-77d87e09a2bd",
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
                        "originalId" : "1524b887-52bf-4846-b4a7-77d87e09a2bd"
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
                        "id" : "4f4cffa1-8357-461f-b072-4166a996b559",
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
                        "originalId" : "4f4cffa1-8357-461f-b072-4166a996b559"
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
                        "id" : "feab0da8-0c38-4f4d-a681-0dd0e8d39eeb",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "Momlnventory.Momlnventory_MomPhysicallnventory",
                        "originalId" : "feab0da8-0c38-4f4d-a681-0dd0e8d39eeb",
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
                    "originalId" : "5249872c-10b6-4382-9dcd-226b42c98404"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移出货位",
                    "id" : "fa483f61-c1f6-4729-a301-ed64ade557d5",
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
                        "id" : "f1e8acbb-7661-4c60-bd2a-708178d4ab53",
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
                        "originalId" : "f1e8acbb-7661-4c60-bd2a-708178d4ab53"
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
                        "id" : "6c02cdc1-ae37-4de0-8642-2721e31ae9af",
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
                        "originalId" : "6c02cdc1-ae37-4de0-8642-2721e31ae9af"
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
                        "id" : "d88231e3-59dd-4118-9962-524699a15705",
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
                        "originalId" : "d88231e3-59dd-4118-9962-524699a15705"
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
                        "id" : "b383a9f0-f4ad-453a-ac2c-ca513a0fb190",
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
                        "originalId" : "b383a9f0-f4ad-453a-ac2c-ca513a0fb190"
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
                    "originalId" : "fa483f61-c1f6-4729-a301-ed64ade557d5"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移入货位",
                    "id" : "ca1d70ff-a3c2-47cc-b867-00e81d276e38",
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
                        "id" : "d105f923-621c-4c2e-84c1-f5c181812e1c",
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
                        "originalId" : "d105f923-621c-4c2e-84c1-f5c181812e1c"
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
                        "id" : "d6559bb8-8b3c-41a8-b635-449233316dae",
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
                        "originalId" : "d6559bb8-8b3c-41a8-b635-449233316dae"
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
                        "id" : "6d93d2a9-3300-4fc4-b54e-fbc54d8ad388",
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
                        "originalId" : "6d93d2a9-3300-4fc4-b54e-fbc54d8ad388"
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
                        "id" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497",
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
                        "originalId" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497"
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
                    "originalId" : "ca1d70ff-a3c2-47cc-b867-00e81d276e38"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移出库区",
                    "id" : "cf3fb8a4-5bae-4130-be22-d263bb495c56",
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
                        "id" : "def32d09-b107-4c10-aed0-11e7deafe9b4",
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
                        "originalId" : "def32d09-b107-4c10-aed0-11e7deafe9b4"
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
                        "id" : "811051f5-7d65-4cc2-a5e9-bcfdc93c2270",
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
                        "originalId" : "811051f5-7d65-4cc2-a5e9-bcfdc93c2270"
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
                        "id" : "cd9c7eb0-2f32-4dcd-92ce-1ca5798dac28",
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
                        "originalId" : "cd9c7eb0-2f32-4dcd-92ce-1ca5798dac28"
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
                        "id" : "7799cabf-ec92-4538-9d96-45b89373e2cb",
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
                        "originalId" : "7799cabf-ec92-4538-9d96-45b89373e2cb"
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
                        "id" : "21c309f1-7f93-4391-96f0-a98cf22cdad6",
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
                        "originalId" : "21c309f1-7f93-4391-96f0-a98cf22cdad6"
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
                        "id" : "c51c79cc-733d-4903-ba36-10e3c2054fd2",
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
                        "originalId" : "c51c79cc-733d-4903-ba36-10e3c2054fd2"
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
                    "originalId" : "cf3fb8a4-5bae-4130-be22-d263bb495c56"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "移入库区",
                    "id" : "ea905275-b750-49bf-90af-a65c99ab0b09",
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
                        "id" : "b8aeca72-8364-403e-a0d6-27133a1019c7",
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
                        "originalId" : "b8aeca72-8364-403e-a0d6-27133a1019c7"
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
                        "id" : "0dd14712-02e0-46b5-81f2-f676332a55dc",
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
                        "originalId" : "0dd14712-02e0-46b5-81f2-f676332a55dc"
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
                        "id" : "674aefd3-3ecf-4651-b618-f9d50862e3c1",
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
                        "originalId" : "674aefd3-3ecf-4651-b618-f9d50862e3c1"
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
                        "id" : "9fff5152-13e8-4f26-8046-a23bb9b252c1",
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
                        "originalId" : "9fff5152-13e8-4f26-8046-a23bb9b252c1"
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
                        "id" : "c4c93d6c-b33c-403f-830e-5db44a9af99c",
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
                        "originalId" : "c4c93d6c-b33c-403f-830e-5db44a9af99c"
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
                        "id" : "51c2213b-8a0a-4ee0-aa12-a72290dfe03d",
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
                        "originalId" : "51c2213b-8a0a-4ee0-aa12-a72290dfe03d"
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
                    "originalId" : "ea905275-b750-49bf-90af-a65c99ab0b09"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "0c8b9d80-ce3b-4bd3-a45b-5c7d3d6d2e18",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo0c8b",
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
                        "id" : "0c8b9d80-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "0c8b9d80-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "0c8b9d80-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "0c8b9d80-495b-4f29-a8fa-30644dd72fe6",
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
                    "originalId" : "0c8b9d80-ce3b-4bd3-a45b-5c7d3d6d2e18"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "基础数据",
                    "id" : "40e4da01-3262-4777-b620-14051fd41617",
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
                        "name" : "基础数据",
                        "id" : "7ebdef1d-c968-499e-bbad-63366496bc17",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData",
                        "bindingField" : "momBasicData",
                        "bindingPath" : "momBasicData.momBasicData",
                        "label" : "momBasicData",
                        "code" : "MomBasicData",
                        "originalId" : "7ebdef1d-c968-499e-bbad-63366496bc17"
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
                        "id" : "803df30c-8b6c-431a-9339-58881b24020f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_ID",
                        "bindingField" : "momBasicData_MomBasicData_ID",
                        "bindingPath" : "momBasicData.momBasicData_ID",
                        "label" : "momBasicData_ID",
                        "code" : "ID",
                        "originalId" : "803df30c-8b6c-431a-9339-58881b24020f"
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
                        "id" : "32196e32-cc7f-4bdd-9fba-007b70ee01c0",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomMaterialCode",
                        "bindingField" : "momBasicData_MomBasicData_MomMaterialCode",
                        "bindingPath" : "momBasicData.momBasicData_MomMaterialCode",
                        "label" : "momBasicData_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "originalId" : "32196e32-cc7f-4bdd-9fba-007b70ee01c0"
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
                        "id" : "f0076405-8cfb-459d-8117-1c95a393277a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomMaterialName",
                        "bindingField" : "momBasicData_MomBasicData_MomMaterialName",
                        "bindingPath" : "momBasicData.momBasicData_MomMaterialName",
                        "label" : "momBasicData_MomMaterialName",
                        "code" : "MomMaterialName",
                        "originalId" : "f0076405-8cfb-459d-8117-1c95a393277a"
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
                        "id" : "2dcb0e0c-ea7a-40d2-bcaf-d9214fa81d6d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomMark",
                        "bindingField" : "momBasicData_MomBasicData_MomMark",
                        "bindingPath" : "momBasicData.momBasicData_MomMark",
                        "label" : "momBasicData_MomMark",
                        "code" : "MomMark",
                        "originalId" : "2dcb0e0c-ea7a-40d2-bcaf-d9214fa81d6d"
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
                        "id" : "d8f71468-ee13-432a-88f0-ad8de87eeaa1",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomSpecifications",
                        "bindingField" : "momBasicData_MomBasicData_MomSpecifications",
                        "bindingPath" : "momBasicData.momBasicData_MomSpecifications",
                        "label" : "momBasicData_MomSpecifications",
                        "code" : "MomSpecifications",
                        "originalId" : "d8f71468-ee13-432a-88f0-ad8de87eeaa1"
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
                        "id" : "8b83e76b-c145-4935-b931-ef05e16530ea",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomStandardBakingTime",
                        "bindingField" : "momBasicData_MomBasicData_MomStandardBakingTime",
                        "bindingPath" : "momBasicData.momBasicData_MomStandardBakingTime",
                        "label" : "momBasicData_MomStandardBakingTime",
                        "code" : "MomStandardBakingTime",
                        "originalId" : "8b83e76b-c145-4935-b931-ef05e16530ea"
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
                        "id" : "e5cb4e2d-2bf4-4bd3-9128-b7f6a257d1b1",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomBakingTimeUpperLimit",
                        "bindingField" : "momBasicData_MomBasicData_MomBakingTimeUpperLimit",
                        "bindingPath" : "momBasicData.momBasicData_MomBakingTimeUpperLimit",
                        "label" : "momBasicData_MomBakingTimeUpperLimit",
                        "code" : "MomBakingTimeUpperLimit",
                        "originalId" : "e5cb4e2d-2bf4-4bd3-9128-b7f6a257d1b1"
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
                        "id" : "a0a5cb59-deb7-49a6-a92b-8b31fa9ae8ec",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomBakingTimeLowerLimit",
                        "bindingField" : "momBasicData_MomBasicData_MomBakingTimeLowerLimit",
                        "bindingPath" : "momBasicData.momBasicData_MomBakingTimeLowerLimit",
                        "label" : "momBasicData_MomBakingTimeLowerLimit",
                        "code" : "MomBakingTimeLowerLimit",
                        "originalId" : "a0a5cb59-deb7-49a6-a92b-8b31fa9ae8ec"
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
                        "id" : "5736c3bf-32c9-482a-9557-9d4474559ba7",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomStandardBakingTemp",
                        "bindingField" : "momBasicData_MomBasicData_MomStandardBakingTemp",
                        "bindingPath" : "momBasicData.momBasicData_MomStandardBakingTemp",
                        "label" : "momBasicData_MomStandardBakingTemp",
                        "code" : "MomStandardBakingTemp",
                        "originalId" : "5736c3bf-32c9-482a-9557-9d4474559ba7"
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
                        "id" : "f5596d9e-bab1-4ac4-a2c7-cd788a374df4",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomUpperLimitOfBakingTemp",
                        "bindingField" : "momBasicData_MomBasicData_MomUpperLimitOfBakingTemp",
                        "bindingPath" : "momBasicData.momBasicData_MomUpperLimitOfBakingTemp",
                        "label" : "momBasicData_MomUpperLimitOfBakingTemp",
                        "code" : "MomUpperLimitOfBakingTemp",
                        "originalId" : "f5596d9e-bab1-4ac4-a2c7-cd788a374df4"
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
                        "id" : "07f8cb6d-e57e-495f-b295-be77be7fef35",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomLowerLimitOfBakingTemp",
                        "bindingField" : "momBasicData_MomBasicData_MomLowerLimitOfBakingTemp",
                        "bindingPath" : "momBasicData.momBasicData_MomLowerLimitOfBakingTemp",
                        "label" : "momBasicData_MomLowerLimitOfBakingTemp",
                        "code" : "MomLowerLimitOfBakingTemp",
                        "originalId" : "07f8cb6d-e57e-495f-b295-be77be7fef35"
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
                        "id" : "2581e280-232b-490c-96e5-168eb83a0dea",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomInspectionCode",
                        "bindingField" : "momBasicData_MomBasicData_MomInspectionCode",
                        "bindingPath" : "momBasicData.momBasicData_MomInspectionCode",
                        "label" : "momBasicData_MomInspectionCode",
                        "code" : "MomInspectionCode",
                        "originalId" : "2581e280-232b-490c-96e5-168eb83a0dea"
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
                        "id" : "1f0b4105-4a14-4565-b953-f081510e4fc9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomBasicData.MomBasicData_MomUnit",
                        "bindingField" : "momBasicData_MomBasicData_MomUnit",
                        "bindingPath" : "momBasicData.momBasicData_MomUnit",
                        "label" : "momBasicData_MomUnit",
                        "code" : "MomUnit",
                        "originalId" : "1f0b4105-4a14-4565-b953-f081510e4fc9"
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
                        "id" : "1ea487e5-679e-4a10-9336-777952c907fc",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomBasicData.MomBasicData_MomQuantity",
                        "bindingField" : "momBasicData_MomBasicData_MomQuantity",
                        "bindingPath" : "momBasicData.momBasicData_MomQuantity",
                        "label" : "momBasicData_MomQuantity",
                        "code" : "MomQuantity",
                        "originalId" : "1ea487e5-679e-4a10-9336-777952c907fc"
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
                        "id" : "9b460b32-6a92-474e-b801-67456f1a7b0c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomBasicData.MomBasicData_MomPeriodValidity",
                        "bindingField" : "momBasicData_MomBasicData_MomPeriodValidity",
                        "bindingPath" : "momBasicData.momBasicData_MomPeriodValidity",
                        "label" : "momBasicData_MomPeriodValidity",
                        "code" : "MomPeriodValidity",
                        "originalId" : "9b460b32-6a92-474e-b801-67456f1a7b0c"
                      } ],
                      "primary" : "momBasicData",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLJCSJWH7ebd",
                      "displayName" : "基础数据维护"
                    },
                    "path" : "MomBasicData",
                    "bindingField" : "momBasicData",
                    "bindingPath" : "momBasicData",
                    "label" : "momBasicData",
                    "code" : "MomBasicData",
                    "originalId" : "40e4da01-3262-4777-b620-14051fd41617"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "originalId" : "f7a8e763-5f68-4782-83e3-2311c21a0da3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInspectionCode",
                    "id" : "f7a8e763-5f68-4782-83e3-2311c21a0da3",
                    "code" : "MomInspectionCode",
                    "label" : "momInspectionCode",
                    "bindingField" : "momInspectionCode",
                    "bindingPath" : "momInspectionCode",
                    "name" : "检验编码"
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
                    "id" : "fbb0e119-a4ff-483d-908a-11a2e249f568",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomTansferTime",
                    "originalId" : "fbb0e119-a4ff-483d-908a-11a2e249f568",
                    "label" : "momTansferTime",
                    "code" : "MomTansferTime",
                    "bindingField" : "momTansferTime",
                    "bindingPath" : "momTansferTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "移库数量",
                    "id" : "f15316a3-d6d1-41d0-8e04-96e4e97ef1bf",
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
                    "originalId" : "f15316a3-d6d1-41d0-8e04-96e4e97ef1bf",
                    "bindingPath" : "momNumber",
                    "bindingField" : "momNumber"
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
                    "id" : "401fe536-83ed-4552-a870-4a003364be93",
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
                    "originalId" : "401fe536-83ed-4552-a870-4a003364be93"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "生产管理id",
                    "id" : "465cc934-94f5-4945-8411-1e783120c7ac",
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
                        "id" : "78afb82d-85f2-43e0-9a40-3b8f4176d952",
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
                        "originalId" : "78afb82d-85f2-43e0-9a40-3b8f4176d952"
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
                        "id" : "d3a5c708-1240-4cc2-ba99-223a781673c5",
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
                        "originalId" : "d3a5c708-1240-4cc2-ba99-223a781673c5"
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
                        "id" : "050d2e6d-8ed2-439b-81a2-3e953c2081d6",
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
                        "originalId" : "050d2e6d-8ed2-439b-81a2-3e953c2081d6"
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
                        "id" : "072cc679-da30-477b-8abc-dba52e090998",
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
                        "originalId" : "072cc679-da30-477b-8abc-dba52e090998"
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
                    "originalId" : "465cc934-94f5-4945-8411-1e783120c7ac"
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
                    "id" : "52295587-0c76-469e-a840-64774a311876",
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
                    "originalId" : "52295587-0c76-469e-a840-64774a311876"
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
                    "id" : "4eace125-1cc7-4222-8c03-bc6ec1643ec3",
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
                    "originalId" : "4eace125-1cc7-4222-8c03-bc6ec1643ec3",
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
                    "id" : "09ef1669-62d4-4322-90cd-02276bfcc836",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomWaitBakingVolume",
                    "originalId" : "09ef1669-62d4-4322-90cd-02276bfcc836",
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
                    "id" : "c0aa1a9c-33cd-41aa-89f0-275932d6977f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBakingRules",
                    "label" : "momBakingRules",
                    "code" : "MomBakingRules",
                    "originalId" : "c0aa1a9c-33cd-41aa-89f0-275932d6977f",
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
          "code" : "DGMOMGLYKRWCard_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLYKRWCard_state_machine",
          "name" : "移库任务卡片_frm",
          "uri" : "01237496-e511-426a-9a58-b6c9dce7973d",
          "code" : "DGMOMGLYKRWCard_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "移库任务",
          "fields" : [ {
            "type" : "Variable",
            "id" : "95ff46e7-18a5-4f55-92c1-2402da9c315d",
            "fieldName" : "goodlocation",
            "groupId" : "",
            "groupName" : ""
          } ],
          "stateMachine" : "DGMOMGLYKRWCard_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "id" : "44fda70b-c6ab-4667-8614-7e924291ff29",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8d3660f1-9a2f-478c-a2b2-a98f12612db5",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存1",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "scfs",
              "shownName" : "scfs",
              "value" : "{DATA~/#{root-component}/momGenerationMethod}",
              "defaultValue" : null
            } ],
            "handlerName" : "mysave",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "1f62358b-aead-4d77-9840-5e0fd0b79168",
            "code" : "tabToolbarItemClick",
            "name" : "批量选择货位点击事件",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c439eab1-8167-4f7f-b1f2-e7718b930ec2",
            "code" : "momEmployeeldMomEmployeeldCodeLookupPicked",
            "name" : "移入货位帮助帮助后事件",
            "params" : [ ],
            "handlerName" : "momEmployeeldMomEmployeeldCodeLookupPicked",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0b9c60ff-eca7-4be9-b598-6d55fbb212f4",
            "code" : "tabToolbarItemClick2",
            "name" : "新增点击事件2",
            "params" : [ {
              "name" : "scfs",
              "shownName" : "scfs",
              "value" : "{DATA~/#{root-component}/momGenerationMethod}",
              "defaultValue" : null
            } ],
            "handlerName" : "tabToolbarItemClick2",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b4498fec-249b-4a00-be7a-2904f0746d54",
            "code" : "rootviewmodelmyloadinit1",
            "name" : "自定义加载1",
            "params" : [ ],
            "handlerName" : "myloadinit",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "95ff46e7-18a5-4f55-92c1-2402da9c315d",
            "code" : "goodlocation",
            "name" : "货位",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "6753d66e-f29c-4643-8a7d-85a65dbb473f",
            "code" : "materialcode",
            "name" : "物料编码",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "b39b1669-1d36-4ef0-b359-6f0de115f274",
            "code" : "ckId",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "db74dbc8-3b70-4516-8fbc-bb2dfe33efe9",
            "code" : "status",
            "name" : "单据状态",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "8e3e375c-ab9d-49b6-928a-12137661d2f5",
            "code" : "materialId",
            "name" : "物料id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "移库任务",
          "fields" : [ {
            "type" : "Form",
            "id" : "475e26f2-4782-4329-9c06-c5dc172c91a7",
            "fieldName" : "momTaskNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2b714274-4bd8-4a7d-8eac-355f5043fc33",
            "fieldName" : "momNote",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0a691476-9edf-4b26-9e4d-bbe54bae8b32",
            "fieldName" : "momTaskTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "format" : "yyyy/MM/dd"
              }
            }
          }, {
            "type" : "Form",
            "id" : "8fb5d97a-f61f-4caa-a6e8-4297438183fb",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRW.momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWarehouseName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWarehouseId.momWarehouseId,momWarehouseId.momWarehouseId_ID','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName','momWarehouseCode':'momWarehouseId.momWarehouseId_MomWarehouseCode'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "a4417995-9a58-4882-91e8-7d5883eb71fa",
            "fieldName" : "momEmployeeld_MomEmployeeld_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRW.momEmployeeld_MomEmployeeld_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momEmployeeld.momEmployeeld,momEmployeeld.momEmployeeld_ID','name':'momEmployeeld.momEmployeeld_Name'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "操作人员",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "21f4ff05-6cd4-48fc-adad-79d2b4e533c2",
            "fieldName" : "momTansferTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8f6408d1-0a44-4583-8733-7082c733e0e9",
            "fieldName" : "momClassesId_MomClassesId_MomClassesName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRW.momClassesId_MomClassesId_MomClassesName",
                  "displayName" : "班次管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momClassesName",
                "displayType" : "List",
                "mapFields" : "{'id':'momClassesId.momClassesId','momClassesName':'momClassesId.momClassesId_MomClassesName'}",
                "helpId" : "3d80c117-d4aa-4258-960e-a0fb94c547dd"
              },
              "name" : "班次",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1e9bb81d-a312-4440-bb74-03c14e9470b6",
            "code" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging",
            "name" : "仓库名称绑定字段值变化前事件",
            "params" : [ {
              "name" : "userid",
              "shownName" : "userid",
              "value" : "{DATA~/#{basic-form-component}/momEmployeeld/momEmployeeld}"
            } ],
            "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "d436fdb2-c468-44d1-9511-f54d90992f95",
            "code" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1",
            "name" : "仓库名称绑定字段值变化前事件1",
            "params" : [ {
              "name" : "userid",
              "shownName" : "userid",
              "value" : "{DATA~/#{basic-form-component}/momEmployeeld/momEmployeeld}"
            } ],
            "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglykrwmx-component-viewmodel",
          "code" : "dgmomglykrwmx-component-viewmodel",
          "name" : "移库任务明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "b383a9f0-f4ad-453a-ac2c-ca513a0fb190",
            "fieldName" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "移出货位",
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497",
            "fieldName" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRWMX.momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
                  "displayName" : "货位信息入库用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn','momGoodsAllocation':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'}",
                "helpId" : "eac8134a-2ab0-493c-a2e9-6d3d2ecc49e1"
              },
              "name" : "移入货位",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "7799cabf-ec92-4538-9d96-45b89373e2cb",
            "fieldName" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "移出库区",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "9fff5152-13e8-4f26-8046-a23bb9b252c1",
            "fieldName" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRWMX.momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
                  "displayName" : "库区帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momReservoirAreaName",
                "displayType" : "List",
                "mapFields" : "{'id':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'}",
                "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132"
              },
              "name" : "移入库区",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "32196e32-cc7f-4bdd-9fba-007b70ee01c0",
            "fieldName" : "momBasicData_MomBasicData_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRWMX.momBasicData_MomBasicData_MomMaterialCode",
                  "displayName" : "库存明细移库用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momMaterialId.momMaterialId",
                "textField" : "momMaterialId.momMaterialId_MomMaterialCode",
                "displayType" : "List",
                "mapFields" : "{'momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomPeriodValidity':'momBasicData.momBasicData_MomPeriodValidity','momMaterialId.momMaterialId_MomInspectionCode':'momInspectionCode','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momMaterialId.momMaterialId_MomQuantity':'momNumber','id':'momlnventory.momlnventory','momMaterialId.momMaterialId':'momBasicData.momBasicData','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut'}",
                "helpId" : "04d0e499-f36d-4a06-8df0-5ef40e732f4f"
              },
              "name" : "物料编码",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "f0076405-8cfb-459d-8117-1c95a393277a",
            "fieldName" : "momBasicData_MomBasicData_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2dcb0e0c-ea7a-40d2-bcaf-d9214fa81d6d",
            "fieldName" : "momBasicData_MomBasicData_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d8f71468-ee13-432a-88f0-ad8de87eeaa1",
            "fieldName" : "momBasicData_MomBasicData_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "6f930b29-14f8-4377-8d19-043eb94f81e3",
            "fieldName" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "1f0b4105-4a14-4565-b953-f081510e4fc9",
            "fieldName" : "momBasicData_MomBasicData_MomUnit",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "f15316a3-d6d1-41d0-8e04-96e4e97ef1bf",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0.01
              },
              "name" : "移库数量",
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "feab0da8-0c38-4f4d-a681-0dd0e8d39eeb",
            "fieldName" : "momlnventory_Momlnventory_MomPhysicallnventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f7a8e763-5f68-4782-83e3-2311c21a0da3",
            "fieldName" : "momInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRWMX.momInspectionCode",
                  "displayName" : "库存明细焊材移库用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momInspectionCode",
                "displayType" : "List",
                "mapFields" : "{'id':'momlnventory.momlnventory','momInspectionCode':'momInspectionCode','momPeriodValidity':'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity','momMaterialId.momMaterialId':'momBasicData.momBasicData','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit':'momBasicData.momBasicData_MomUnit','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode'}",
                "helpId" : "08703df2-9704-4189-928d-53069aef400f"
              },
              "name" : "检验编码",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "d3a5c708-1240-4cc2-ba99-223a781673c5",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRWMX.momProductionOrderId_MomProductionOrderId_momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'}",
                "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df"
              },
              "name" : "工号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "050d2e6d-8ed2-439b-81a2-3e953c2081d6",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglykrwmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "03e8d74d-d9bf-4fd7-861b-aff5169538c2",
            "code" : "dgmomglykrwmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglykrwmx-component"
          }, {
            "id" : "cc9ebc53-f422-4441-89ea-d326c96cc94d",
            "code" : "dgmomglykrwmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f3bceb3b-2e36-4765-99e1-b01073dd302b",
            "code" : "dgmomglykrwmxcomponentviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomglykrwmx-component}/ids}",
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
            "targetComponent" : "dgmomglykrwmx-component"
          }, {
            "id" : "4a89a13e-0c5d-461e-bb23-cbcd837bd105",
            "code" : "dgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1",
            "name" : "检验编码帮助前事件1",
            "params" : [ {
              "name" : "materialcode",
              "shownName" : "materialcode",
              "value" : "{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/momBasicData/momBasicData_MomMaterialCode}",
              "defaultValue" : null
            } ],
            "handlerName" : "momBasicDataMomBasicDataMomInspectionCodeLookupPicking",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglykrwmx-component"
          }, {
            "id" : "54b5a679-8680-42d2-a0cb-684da8818790",
            "code" : "rootviewmodelopenBatchEditDialog1",
            "name" : "批量编辑列表数据1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomglykrwmx-component}",
              "defaultValue" : null
            }, {
              "name" : "transitAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "openBatchEditDialog",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "dgmomglykrwmx-component"
          }, {
            "id" : "df9320d5-492c-430a-a9b2-3e7cb3745cc1",
            "code" : "momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow",
            "name" : "检验编码面板显示前事件",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "status",
              "shownName" : "status",
              "value" : "{DATA~/#{root-component}/momGenerationMethod}",
              "defaultValue" : null
            }, {
              "name" : "materialId",
              "shownName" : "materialId",
              "value" : "{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/momBasicData/momBasicData}",
              "defaultValue" : null
            } ],
            "handlerName" : "momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglykrwmx-component"
          }, {
            "id" : "80f0f169-99ad-4a8d-a96c-1df8535f3f4c",
            "code" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
            "name" : "移入货位面板显示前事件",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglykrwmx-component"
          }, {
            "id" : "0b03cd01-f6b7-4e75-8042-17a1ab16d079",
            "code" : "dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1",
            "name" : "移入货位面板显示前事件1",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
            "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "dgmomglykrwmx-component"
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
          "onInit" : "rootviewmodelmyloadinit1",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘焙任务卡片'}}</h4>"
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
                    "id" : "toolBarItem-2qgx",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "删除",
                    "items" : [ ],
                    "visible" : false,
                    "click" : null,
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelmysave1",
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
                "class" : "f-page-main",
                "style" : "height:100%;width:100%;"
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
                    "title" : "移入货位帮助",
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
                      "path" : "goodlocation",
                      "field" : "95ff46e7-18a5-4f55-92c1-2402da9c315d",
                      "fullPath" : "goodlocation"
                    },
                    "readonly" : false,
                    "require" : false,
                    "disable" : false,
                    "placeHolder" : "",
                    "format" : null,
                    "validation" : null,
                    "value" : null,
                    "dataSource" : {
                      "uri" : "6f17200f-469d-438e-a90c-cfe7af894662",
                      "displayName" : "货位帮助",
                      "idField" : "id",
                      "type" : "ViewObject"
                    },
                    "textField" : "momGoodsAllocation",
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
                    "mapFields" : "{'id':'goodlocation'}",
                    "lookupPicking" : null,
                    "lookupPicked" : "momEmployeeldMomEmployeeldCodeLookupPicked",
                    "linkedLabelEnabled" : false,
                    "linkedLabelClick" : null,
                    "visible" : true,
                    "enableExtendLoadMethod" : true,
                    "editable" : false,
                    "clear" : null,
                    "helpId" : "1c19c50b-0560-4fd1-939b-3ed3025cf424",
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
                    "enableClear" : false,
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
                    "enableToSelect" : false,
                    "tabindex" : 0,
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
                    "labelAutoOverflow" : false,
                    "valueChange" : null,
                    "showCascadeControl" : true,
                    "linkConfig" : {
                      "enable" : false,
                      "config" : [ ]
                    },
                    "updateOn" : "blur"
                  } ],
                  "controlsInline" : false,
                  "visible" : true,
                  "formAutoIntl" : true,
                  "draggable" : false
                }, {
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
                      "selected" : "dgmomglykrwmx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglykrwmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "烘焙任务明细",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglykrwmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglykrwmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglykrwmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglykrwmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "viewModel.stateMachine['pagedisabled']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglykrwmx-component-viewmodel.dgmomglykrwmxAddItem1"
                          }, {
                            "id" : "dgmomglykrwmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglykrwmx-component-viewmodel.dgmomglykrwmxcomponentviewmodelbatchDelete1"
                          }, {
                            "id" : "tabToolbarItem-zfh5",
                            "type" : "TabToolbarItem",
                            "title" : "批量选择货位",
                            "disable" : "viewModel.stateMachine['pagedisabled']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglykrwmx-component-viewmodel.rootviewmodelopenBatchEditDialog1"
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
                      "currentTabPageInDesignerView" : "dgmomglykrwmx-tab-page"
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
                "id" : "momTaskNumber_475e26f2_1xln",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "任务编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskNumber",
                  "field" : "475e26f2-4782-4329-9c06-c5dc172c91a7",
                  "fullPath" : "MomTaskNumber"
                },
                "readonly" : true,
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
                "path" : "momTaskNumber",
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
                "id" : "momTaskTime_0a691476_mgm3",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "任务时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskTime",
                  "field" : "0a691476-9edf-4b26-9e4d-bbe54bae8b32",
                  "fullPath" : "MomTaskTime"
                },
                "readonly" : "viewModel.stateMachine['pagedisabled']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "validation" : null,
                "value" : null,
                "editable" : true,
                "dateRange" : false,
                "showTime" : true,
                "showType" : 1,
                "dateFormat" : "yyyy/MM/dd",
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
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "firstDayOfWeek" : "mo",
                "path" : "momTaskTime",
                "localizationType" : "DateTime",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "8fb5d97a-f61f-4caa-a6e8-4297438183fb",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "readonly" : "viewModel.stateMachine['pagedisabled']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRW.momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momWarehouseName",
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
                "mapFields" : "{'id':'momWarehouseId.momWarehouseId,momWarehouseId.momWarehouseId_ID','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName','momWarehouseCode':'momWarehouseId.momWarehouseId_MomWarehouseCode'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 100,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : true,
                "enableFullTree" : false,
                "enableClear" : true,
                "clear" : null,
                "loadTreeDataType" : "default",
                "expandLevel" : -1,
                "enableCascade" : false,
                "cascadeStatus" : "enable",
                "onShown" : null,
                "onHidden" : null,
                "beforeShow" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1",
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
                "path" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              }, {
                "id" : "momEmployeeld_MomEmployeeld_Name_a4417995_841z",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "操作人员",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeld_MomEmployeeld_Name",
                  "field" : "a4417995-9a58-4882-91e8-7d5883eb71fa",
                  "fullPath" : "MomEmployeeld.MomEmployeeld_Name"
                },
                "readonly" : "viewModel.stateMachine['pagedisabled']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRW.momEmployeeld_MomEmployeeld_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "name",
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
                "mapFields" : "{'id':'momEmployeeld.momEmployeeld,momEmployeeld.momEmployeeld_ID','name':'momEmployeeld.momEmployeeld_Name'}",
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
                "editable" : true,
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
                "path" : "momEmployeeld.momEmployeeld_Name",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              }, {
                "id" : "momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "班次",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momClassesId_MomClassesId_MomClassesName",
                  "field" : "8f6408d1-0a44-4583-8733-7082c733e0e9",
                  "fullPath" : "MomClassesId.MomClassesId_MomClassesName"
                },
                "readonly" : "viewModel.stateMachine['pagedisabled']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLYKRW.momClassesId_MomClassesId_MomClassesName",
                  "displayName" : "班次管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momClassesName",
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
                "mapFields" : "{'id':'momClassesId.momClassesId','momClassesName':'momClassesId.momClassesId_MomClassesName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 255,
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
                "path" : "momClassesId.momClassesId_MomClassesName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "3d80c117-d4aa-4258-960e-a0fb94c547dd"
              }, {
                "id" : "momTansferTime_21f4ff05_defw",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "移库时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTansferTime",
                  "field" : "21f4ff05-6cd4-48fc-adad-79d2b4e533c2",
                  "fullPath" : "MomTansferTime"
                },
                "readonly" : "viewModel.stateMachine['pagedisabled']",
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
                "visible" : false,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "firstDayOfWeek" : "mo",
                "path" : "momTansferTime",
                "localizationType" : "DateTime",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "momNote_2b714274_u9d4",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNote",
                  "field" : "2b714274-4bd8-4a7d-8eac-355f5043fc33",
                  "fullPath" : "MomNote"
                },
                "placeHolder" : "",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "readonly" : "viewModel.stateMachine['pagedisabled']",
                "require" : false,
                "disable" : false,
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 0,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "autoHeight" : false,
                "path" : "momNote",
                "editType" : "default",
                "dialogWidth" : 500,
                "dialogHeight" : 400,
                "maxHeight" : 500,
                "enableWordCount" : false,
                "countType" : "surplus",
                "onlyShowInDialog" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "useComments" : false,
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
          "id" : "dgmomglykrwmx-component",
          "type" : "Component",
          "viewModel" : "dgmomglykrwmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglykrwmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglykrwmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglykrwmxs",
              "fields" : [ {
                "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                  "field" : "d3a5c708-1240-4cc2-ba99-223a781673c5",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : "\r\n(rowData) => { \r\n    console.log(\"rowData\", rowData)\r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}",
                "dataField" : "momProductionOrderId.momProductionOrderId_momJobNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_o5q3",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                    "field" : "d3a5c708-1240-4cc2-ba99-223a781673c5",
                    "fullPath" : "MomProductionOrderId.MomProductionOrderId_momJobNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLYKRWMX.momProductionOrderId_MomProductionOrderId_momJobNumber",
                    "displayName" : "生产管理帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momJobNumber",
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
                  "mapFields" : "{'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 255,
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
                  "path" : "momProductionOrderId.momProductionOrderId_momJobNumber",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df",
                  "readonly" : false
                },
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
                "id" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_ih8z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                  "field" : "050d2e6d-8ed2-439b-81a2-3e953c2081d6",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_0hkg",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件图号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                    "field" : "050d2e6d-8ed2-439b-81a2-3e953c2081d6",
                    "fullPath" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber"
                  },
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
                  "path" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momInspectionCode_f7a8e763_aw7c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "f7a8e763-5f68-4782-83e3-2311c21a0da3",
                  "fullPath" : "MomInspectionCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 400
                },
                "readonly" : "(rowData) => { \r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}",
                "dataField" : "momInspectionCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInspectionCode_f7a8e763_iznj",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionCode",
                    "field" : "f7a8e763-5f68-4782-83e3-2311c21a0da3",
                    "fullPath" : "MomInspectionCode"
                  },
                  "require" : {
                    "type" : "Expression",
                    "expressionId" : "f7a8e763-5f68-4782-83e3-2311c21a0da3_require"
                  },
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLYKRWMX.momInspectionCode",
                    "displayName" : "库存明细焊材移库用",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momInspectionCode",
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
                  "mapFields" : "{'id':'momlnventory.momlnventory','momInspectionCode':'momInspectionCode','momPeriodValidity':'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity','momMaterialId.momMaterialId':'momBasicData.momBasicData','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit':'momBasicData.momBasicData_MomUnit','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode'}",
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
                  "editable" : true,
                  "enableFullTree" : false,
                  "enableClear" : true,
                  "clear" : null,
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : null,
                  "onHidden" : null,
                  "beforeShow" : "momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow",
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
                  "path" : "momInspectionCode",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "08703df2-9704-4189-928d-53069aef400f",
                  "readonly" : false
                },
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
                "id" : "momBasicData_MomBasicData_MomMaterialName_f0076405_ayqf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomMaterialName",
                  "field" : "f0076405-8cfb-459d-8117-1c95a393277a",
                  "fullPath" : "MomBasicData.MomBasicData_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBasicData.momBasicData_MomMaterialName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBasicData_MomBasicData_MomMaterialName_f0076405_non9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBasicData_MomBasicData_MomMaterialName",
                    "field" : "f0076405-8cfb-459d-8117-1c95a393277a",
                    "fullPath" : "MomBasicData.MomBasicData_MomMaterialName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momBasicData.momBasicData_MomMaterialName",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momBasicData_MomBasicData_MomMark_2dcb0e0c_qe57",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomMark",
                  "field" : "2dcb0e0c-ea7a-40d2-bcaf-d9214fa81d6d",
                  "fullPath" : "MomBasicData.MomBasicData_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBasicData.momBasicData_MomMark",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBasicData_MomBasicData_MomMark_2dcb0e0c_44wx",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBasicData_MomBasicData_MomMark",
                    "field" : "2dcb0e0c-ea7a-40d2-bcaf-d9214fa81d6d",
                    "fullPath" : "MomBasicData.MomBasicData_MomMark"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momBasicData.momBasicData_MomMark",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momBasicData_MomBasicData_MomSpecifications_d8f71468_k65h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomSpecifications",
                  "field" : "d8f71468-ee13-432a-88f0-ad8de87eeaa1",
                  "fullPath" : "MomBasicData.MomBasicData_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBasicData.momBasicData_MomSpecifications",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBasicData_MomBasicData_MomSpecifications_d8f71468_6ejz",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBasicData_MomBasicData_MomSpecifications",
                    "field" : "d8f71468-ee13-432a-88f0-ad8de87eeaa1",
                    "fullPath" : "MomBasicData.MomBasicData_MomSpecifications"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momBasicData.momBasicData_MomSpecifications",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_luq5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momlnventory_Momlnventory_MomPhysicallnventory",
                  "field" : "feab0da8-0c38-4f4d-a681-0dd0e8d39eeb",
                  "fullPath" : "Momlnventory.Momlnventory_MomPhysicallnventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momlnventory.momlnventory_MomPhysicallnventory",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_btus",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momlnventory_Momlnventory_MomPhysicallnventory",
                    "field" : "feab0da8-0c38-4f4d-a681-0dd0e8d39eeb",
                    "fullPath" : "Momlnventory.Momlnventory_MomPhysicallnventory"
                  },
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momlnventory.momlnventory_MomPhysicallnventory",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                  "decimal" : "."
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
                "captionTipStyler" : ""
              }, {
                "id" : "momNumber_f15316a3_e0jb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "f15316a3-d6d1-41d0-8e04-96e4e97ef1bf",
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
                "editor" : {
                  "id" : "momNumber_f15316a3_d5xy",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "移库数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "f15316a3-d6d1-41d0-8e04-96e4e97ef1bf",
                    "fullPath" : "MomNumber"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0.01,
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momNumber",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_b36b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
                  "field" : "6f930b29-14f8-4377-8d19-043eb94f81e3",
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
                "editor" : {
                  "id" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_xcxy",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity",
                    "field" : "6f930b29-14f8-4377-8d19-043eb94f81e3",
                    "fullPath" : "Momlnventory.Momlnventory_MomMaterialId_MomPeriodValidity"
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
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "firstDayOfWeek" : "mo",
                  "path" : "momlnventory.momlnventory_MomMaterialId_MomPeriodValidity",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移入货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
                  "field" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497",
                  "fullPath" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : "(rowData) => { \r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}",
                "dataField" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_pn06",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "移入货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
                    "field" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497",
                    "fullPath" : "MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomGoodsAllocation"
                  },
                  "require" : {
                    "type" : "Expression",
                    "expressionId" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497_require"
                  },
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLYKRWMX.momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation",
                    "displayName" : "货位信息入库用",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momGoodsAllocation",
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
                  "mapFields" : "{'id':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn','momGoodsAllocation':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : true,
                  "enableFullTree" : false,
                  "enableClear" : true,
                  "clear" : null,
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : null,
                  "onHidden" : null,
                  "beforeShow" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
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
                  "path" : "momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "eac8134a-2ab0-493c-a2e9-6d3d2ecc49e1",
                  "readonly" : false
                },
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
                "enableBatchEdit" : true
              }, {
                "id" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_dja6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移出货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation",
                  "field" : "b383a9f0-f4ad-453a-ac2c-ca513a0fb190",
                  "fullPath" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_m520",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "移出货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation",
                    "field" : "b383a9f0-f4ad-453a-ac2c-ca513a0fb190",
                    "fullPath" : "MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomGoodsAllocation"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "readonly" : false
                },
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
                "id" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移入库区",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
                  "field" : "9fff5152-13e8-4f26-8046-a23bb9b252c1",
                  "fullPath" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : true,
                "dataField" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_2m9c",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "移入库区",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
                    "field" : "9fff5152-13e8-4f26-8046-a23bb9b252c1",
                    "fullPath" : "MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaName"
                  },
                  "require" : {
                    "type" : "Expression",
                    "expressionId" : "9fff5152-13e8-4f26-8046-a23bb9b252c1_require"
                  },
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLYKRWMX.momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName",
                    "displayName" : "库区帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momReservoirAreaName",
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
                  "mapFields" : "{'id':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : true,
                  "enableFullTree" : false,
                  "enableClear" : true,
                  "clear" : null,
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : null,
                  "onHidden" : null,
                  "beforeShow" : "dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1",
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
                  "path" : "momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132",
                  "readonly" : false
                },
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
                "id" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_91lo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移出库区",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName",
                  "field" : "7799cabf-ec92-4538-9d96-45b89373e2cb",
                  "fullPath" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_jzb9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "移出库区",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName",
                    "field" : "7799cabf-ec92-4538-9d96-45b89373e2cb",
                    "fullPath" : "MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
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
                "id" : "momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomMaterialCode",
                  "field" : "32196e32-cc7f-4bdd-9fba-007b70ee01c0",
                  "fullPath" : "MomBasicData.MomBasicData_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : "(rowData) => { \r\n    if (rowData['momEditState'] == '1') {\r\n        return true;\r\n    } else {\r\n        return false;\r\n    }\r\n}",
                "dataField" : "momBasicData.momBasicData_MomMaterialCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBasicData_MomBasicData_MomMaterialCode_32196e32_khdz",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBasicData_MomBasicData_MomMaterialCode",
                    "field" : "32196e32-cc7f-4bdd-9fba-007b70ee01c0",
                    "fullPath" : "MomBasicData.MomBasicData_MomMaterialCode"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLYKRWMX.momBasicData_MomBasicData_MomMaterialCode",
                    "displayName" : "库存明细移库用",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialId.momMaterialId_MomMaterialCode",
                  "valueField" : "momMaterialId.momMaterialId",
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
                  "mapFields" : "{'momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomPeriodValidity':'momBasicData.momBasicData_MomPeriodValidity','momMaterialId.momMaterialId_MomInspectionCode':'momInspectionCode','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momMaterialId.momMaterialId_MomQuantity':'momNumber','id':'momlnventory.momlnventory','momMaterialId.momMaterialId':'momBasicData.momBasicData','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
                  "enableToSelect" : true,
                  "isRecordSize" : false,
                  "lookupPicking" : null,
                  "lookupPicked" : null,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "enableExtendLoadMethod" : true,
                  "editable" : true,
                  "enableFullTree" : false,
                  "enableClear" : false,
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
                  "path" : "momBasicData.momBasicData_MomMaterialCode",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "04d0e499-f36d-4a06-8df0-5ef40e732f4f",
                  "readonly" : false,
                  "lookupPickingExpression" : null
                },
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
                "id" : "momBasicData_MomBasicData_MomUnit_1f0b4105_eyej",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBasicData_MomBasicData_MomUnit",
                  "field" : "1f0b4105-4a14-4565-b953-f081510e4fc9",
                  "fullPath" : "MomBasicData.MomBasicData_MomUnit"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBasicData.momBasicData_MomUnit",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBasicData_MomBasicData_MomUnit_1f0b4105_nred",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBasicData_MomBasicData_MomUnit",
                    "field" : "1f0b4105-4a14-4565-b953-f081510e4fc9",
                    "fullPath" : "MomBasicData.MomBasicData_MomUnit"
                  },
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
                  "path" : "momBasicData.momBasicData_MomUnit",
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
                  "readonly" : false
                },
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
              "fitColumns" : false,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : true,
              "appendRow" : "dgmomglykrwmxAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : true,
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
              "footerStyler" : "() => {\r\n    return {\r\n        style: {\r\n            color: '#5A8129',\r\n            background: '#CCE7A4'\r\n        }\r\n    };\r\n}\r\n    ",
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
            "host" : "03e8d74d-d9bf-4fd7-861b-aff5169538c2",
            "handler" : "AddItem"
          }, {
            "host" : "cc9ebc53-f422-4441-89ea-d326c96cc94d",
            "handler" : "RemoveItem"
          }, {
            "host" : "f3bceb3b-2e36-4765-99e1-b01073dd302b",
            "handler" : "batchDelete"
          }, {
            "host" : "44fda70b-c6ab-4667-8614-7e924291ff29",
            "handler" : "Close"
          }, {
            "host" : "54b5a679-8680-42d2-a0cb-684da8818790",
            "handler" : "openBatchEditDialog"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
          "path" : "DGMOMPT/DGMOMGL/MigrationTaskSym/bo-migrationtasksym-front/metadata/components",
          "name" : "DGMOMGLYKRWCard_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "4a89a13e-0c5d-461e-bb23-cbcd837bd105",
            "handler" : "momBasicDataMomBasicDataMomInspectionCodeLookupPicking"
          }, {
            "host" : "8d3660f1-9a2f-478c-a2b2-a98f12612db5",
            "handler" : "mysave"
          }, {
            "host" : "1f62358b-aead-4d77-9840-5e0fd0b79168",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "c439eab1-8167-4f7f-b1f2-e7718b930ec2",
            "handler" : "momEmployeeldMomEmployeeldCodeLookupPicked"
          }, {
            "host" : "df9320d5-492c-430a-a9b2-3e7cb3745cc1",
            "handler" : "momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow"
          }, {
            "host" : "0b9c60ff-eca7-4be9-b598-6d55fbb212f4",
            "handler" : "tabToolbarItemClick2"
          }, {
            "host" : "b4498fec-249b-4a00-be7a-2904f0746d54",
            "handler" : "myloadinit"
          }, {
            "host" : "1e9bb81d-a312-4440-bb74-03c14e9470b6",
            "handler" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging"
          }, {
            "host" : "d436fdb2-c468-44d1-9511-f54d90992f95",
            "handler" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging"
          }, {
            "host" : "80f0f169-99ad-4a8d-a96c-1df8535f3f4c",
            "handler" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow"
          }, {
            "host" : "0b03cd01-f6b7-4e75-8042-17a1ab16d079",
            "handler" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow"
          } ],
          "code" : "DGMOMGLYKRWCard_frm_Controller",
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
          "fieldId" : "1704c091-f7a6-4760-bc4f-b87c8c08894e",
          "expression" : [ ]
        }, {
          "fieldId" : "32196e32-cc7f-4bdd-9fba-007b70ee01c0",
          "expression" : [ ]
        }, {
          "fieldId" : "f7a8e763-5f68-4782-83e3-2311c21a0da3",
          "expression" : [ {
            "id" : "f7a8e763-5f68-4782-83e3-2311c21a0da3_require",
            "type" : "require",
            "value" : "{\"expr\":\"DGMOMGLYKRW.momGenerationMethod=='0'\",\"sexpr\":\"\"}",
            "message" : ""
          } ]
        }, {
          "fieldId" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497",
          "expression" : [ {
            "id" : "e6ec9102-9bcd-4bbe-be7e-72f4ef2e9497_require",
            "type" : "require",
            "value" : "{\"expr\":\"if(DGMOMGLYKRW.momGenerationMethod=='0'){\\r\\n    return true\\r\\n}else if(DGMOMGLYKRW.momGenerationMethod=='1' && DGMOMGLYKRW.dgmomglykrwmxs[0].momInspectionCode!=null && DGMOMGLYKRW.dgmomglykrwmxs[0].momGoodsAllocationMoveOn.momGoodsAllocationMoveOn !=null){\\r\\nreturn true\\r\\n}else if(DGMOMGLYKRW.momGenerationMethod=='1' && DGMOMGLYKRW.dgmomglykrwmxs[0].momInspectionCode==null && DGMOMGLYKRW.dgmomglykrwmxs[0].momGoodsAllocationMoveOn.momGoodsAllocationMoveOn ==null){\\r\\nreturn false\\r\\n}\",\"sexpr\":\"\"}",
            "message" : ""
          } ]
        }, {
          "fieldId" : "9fff5152-13e8-4f26-8046-a23bb9b252c1",
          "expression" : [ {
            "id" : "9fff5152-13e8-4f26-8046-a23bb9b252c1_require",
            "type" : "require",
            "value" : "{\"expr\":\"if(DGMOMGLYKRW.momGenerationMethod=='0'){\\r\\n    return true\\r\\n}else if(DGMOMGLYKRW.momGenerationMethod=='1' && DGMOMGLYKRW.dgmomglykrwmxs[0].momInspectionCode!=null && DGMOMGLYKRW.dgmomglykrwmxs[0].momReservoirAreaMoveOn.momReservoirAreaMoveOn !=null){\\r\\nreturn true\\r\\n}else if(DGMOMGLYKRW.momGenerationMethod=='1' && DGMOMGLYKRW.dgmomglykrwmxs[0].momInspectionCode==null && DGMOMGLYKRW.dgmomglykrwmxs[0].momReservoirAreaMoveOn.momReservoirAreaMoveOn ==null){\\r\\nreturn false\\r\\n}\",\"sexpr\":\"\"}",
            "message" : ""
          } ]
        } ],
        "metadataId" : "f2ae7084-bf8c-4020-8d04-a3b3d236b843",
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
                "id" : "8d3660f1-9a2f-478c-a2b2-a98f12612db5",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存1",
                "handlerName" : "mysave",
                "params" : [ {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                }, {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "scfs",
                  "shownName" : "scfs",
                  "value" : "{DATA~/#{root-component}/momGenerationMethod}",
                  "defaultValue" : null
                } ],
                "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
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
            "id" : "helpId",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "c439eab1-8167-4f7f-b1f2-e7718b930ec2",
                "label" : "momEmployeeldMomEmployeeldCodeLookupPicked",
                "name" : "移入货位帮助帮助后事件",
                "handlerName" : "momEmployeeldMomEmployeeldCodeLookupPicked",
                "params" : [ ],
                "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglykrwmxAddButton",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "03e8d74d-d9bf-4fd7-861b-aff5169538c2",
                "label" : "dgmomglykrwmxAddItem1",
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
            "id" : "dgmomglykrwmxRemoveButton",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "f3bceb3b-2e36-4765-99e1-b01073dd302b",
                "label" : "dgmomglykrwmxcomponentviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomglykrwmx-component}/ids}",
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
            "id" : "tabToolbarItem-zfh5",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "54b5a679-8680-42d2-a0cb-684da8818790",
                "label" : "rootviewmodelopenBatchEditDialog1",
                "name" : "批量编辑列表数据1",
                "handlerName" : "openBatchEditDialog",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{dgmomglykrwmx-component}",
                  "defaultValue" : null
                }, {
                  "name" : "transitAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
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
                "id" : "b4498fec-249b-4a00-be7a-2904f0746d54",
                "label" : "rootviewmodelmyloadinit1",
                "name" : "自定义加载1",
                "handlerName" : "myloadinit",
                "params" : [ ],
                "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "d436fdb2-c468-44d1-9511-f54d90992f95",
                "label" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1",
                "name" : "仓库名称绑定字段值变化前事件1",
                "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging",
                "params" : [ {
                  "name" : "userid",
                  "shownName" : "userid",
                  "value" : "{DATA~/#{basic-form-component}/momEmployeeld/momEmployeeld}"
                } ],
                "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momInspectionCode_f7a8e763_iznj",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "df9320d5-492c-430a-a9b2-3e7cb3745cc1",
                "label" : "momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow",
                "name" : "检验编码面板显示前事件",
                "handlerName" : "momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow",
                "params" : [ {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                }, {
                  "name" : "status",
                  "shownName" : "status",
                  "value" : "{DATA~/#{root-component}/momGenerationMethod}",
                  "defaultValue" : null
                }, {
                  "name" : "materialId",
                  "shownName" : "materialId",
                  "value" : "{DATA~/#{dgmomglykrwmx-component}/dgmomglykrwmxs/momBasicData/momBasicData}",
                  "defaultValue" : null
                } ],
                "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_pn06",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "80f0f169-99ad-4a8d-a96c-1df8535f3f4c",
                "label" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
                "name" : "移入货位面板显示前事件",
                "handlerName" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
                "params" : [ {
                  "id" : "0b2b50d8-07da-40e3-b173-d5443132f537",
                  "name" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "shownName" : "ckid",
                  "description" : "",
                  "editorType" : "",
                  "isRetVal" : false,
                  "origin" : {
                    "dict" : null,
                    "required" : null,
                    "defaultValue" : null,
                    "constraint" : null,
                    "kind" : "DefaultParameter",
                    "controlType" : null,
                    "helpInfo" : null,
                    "paramConstraint" : null,
                    "enumCollection" : [ ],
                    "extensionKeys" : null,
                    "Code" : "ckid",
                    "Name" : "ckid",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "0b2b50d8-07da-40e3-b173-d5443132f537",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                } ],
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_2m9c",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "0b03cd01-f6b7-4e75-8042-17a1ab16d079",
                "label" : "dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1",
                "name" : "移入货位面板显示前事件1",
                "handlerName" : "momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow",
                "params" : [ {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                } ],
                "cmpId" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d66de49-2d74-4533-b06f-92660b9d11ce",
                "label" : "DGMOMGLYKRWCard_frm_Controller",
                "name" : "移库任务卡片_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomglykrwmx",
            "viewModelId" : "dgmomglykrwmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglykrwmx-component",
                "viewModelId" : "dgmomglykrwmx-component-viewmodel"
              },
              "command" : {
                "id" : "03e8d74d-d9bf-4fd7-861b-aff5169538c2",
                "label" : "dgmomglykrwmxAddItem1",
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
        "enableServerSideChangeDetection" : true,
        "paramTypeTransform" : true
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