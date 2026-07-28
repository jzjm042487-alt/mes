{
  "Header" : {
    "Code" : "JCYQPZList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "检测仪器配置",
    "FileName" : "JCYQPZList.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "703f7ce3-f727-490a-8c87-f4e96417c313",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "3e111199-3a1b-47e8-b842-f6d3c66894c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "JCYQPZList.frm",
      "Name" : "JCYQPZList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "703f7ce3-f727-490a-8c87-f4e96417c313",
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "JCYQPZList",
        "code" : "JCYQPZList",
        "name" : "检测仪器配置",
        "caption" : "检测仪器配置",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-05-29T03:36:44.067Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "9b6f549e-8054-45dd-b69b-06e3d21dc533",
          "eapiCode" : "JCYQPZList_frm",
          "eapiName" : "检测仪器配置_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/JCYQPZList_frm",
          "sourceType" : "vo",
          "entities" : [ {
            "code" : "DGMOMGLHQYJCYQPZ",
            "name" : "检测仪器配置",
            "id" : "1df6d076-2fbc-4e39-b91d-e56cd7b845a9",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "require" : true,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "originalId" : "0d2ee97b-ebe4-40e8-a5f7-23cd72378b32",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键",
                "id" : "0d2ee97b-ebe4-40e8-a5f7-23cd72378b32",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "originalId" : "58e1af9f-2db6-44d3-975f-33561ec8889b",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本",
                "id" : "58e1af9f-2db6-44d3-975f-33561ec8889b",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version"
              }, {
                "$type" : "ComplexField",
                "originalId" : "35b502ad-1304-4302-9737-4be1f9566d68",
                "code" : "workshop",
                "bindingField" : "workshop",
                "bindingPath" : "workshop",
                "name" : "车间",
                "id" : "35b502ad-1304-4302-9737-4be1f9566d68",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "workshop",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
                    "code" : "workshop",
                    "bindingField" : "workshop",
                    "bindingPath" : "workshop.workshop",
                    "name" : "车间",
                    "id" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "workshop.workshop",
                    "label" : "workshop"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "1b5b8b08-fd58-46eb-ae94-f9d4f0158b8e",
                    "code" : "ID",
                    "bindingField" : "workshop_workshop_ID",
                    "bindingPath" : "workshop.workshop_ID",
                    "name" : "主键",
                    "id" : "1b5b8b08-fd58-46eb-ae94-f9d4f0158b8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "workshop.workshop_ID",
                    "label" : "workshop_ID"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "425301dc-cd86-44e4-ae85-db79aa222f54",
                    "code" : "MomFactoryCode",
                    "bindingField" : "workshop_workshop_MomFactoryCode",
                    "bindingPath" : "workshop.workshop_MomFactoryCode",
                    "name" : "工厂编码",
                    "id" : "425301dc-cd86-44e4-ae85-db79aa222f54",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "workshop.workshop_MomFactoryCode",
                    "label" : "workshop_MomFactoryCode"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "0f7d2e32-90f2-449c-ae4a-af323b252203",
                    "code" : "MomFactoryName",
                    "bindingField" : "workshop_workshop_MomFactoryName",
                    "bindingPath" : "workshop.workshop_MomFactoryName",
                    "name" : "工厂名称",
                    "id" : "0f7d2e32-90f2-449c-ae4a-af323b252203",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "workshop.workshop_MomFactoryName",
                    "label" : "workshop_MomFactoryName"
                  } ],
                  "name" : "GCJMSYMGCGL9b85",
                  "displayName" : "工厂管理"
                },
                "path" : "workshop",
                "label" : "workshop"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "originalId" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                "code" : "DetectionType",
                "bindingField" : "detectionType",
                "bindingPath" : "detectionType",
                "name" : "检测类型",
                "id" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "硬度",
                    "value" : "0"
                  }, {
                    "name" : "壁厚",
                    "value" : "1"
                  }, {
                    "name" : "水压",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "DetectionType",
                "label" : "detectionType"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "originalId" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                "code" : "LastDetectionTime",
                "bindingField" : "lastDetectionTime",
                "bindingPath" : "lastDetectionTime",
                "name" : "上次检定时间",
                "id" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "LastDetectionTime",
                "label" : "lastDetectionTime"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "originalId" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                "code" : "ValidityPeriod",
                "bindingField" : "validityPeriod",
                "bindingPath" : "validityPeriod",
                "name" : "有效期",
                "id" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "ValidityPeriod",
                "label" : "validityPeriod"
              }, {
                "$type" : "ComplexField",
                "originalId" : "d0c78e88-5816-48da-aea2-25c31a63a868",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "d0c78e88-5816-48da-aea2-25c31a63a868",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoD0c7",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人",
                    "id" : "d0c78e88-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间",
                    "id" : "d0c78e88-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人",
                    "id" : "d0c78e88-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "d0c78e88-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "originalId" : "7e8591c3-4758-4d76-88e6-2c123a86b391",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "7e8591c3-4758-4d76-88e6-2c123a86b391",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomIsOverdue",
                "bindingField" : "momIsOverdue",
                "bindingPath" : "momIsOverdue",
                "name" : "是否超期",
                "id" : "434942f3-0992-4218-83ad-fe1166dc0b17",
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
                    "name" : "未超期",
                    "value" : "0"
                  }, {
                    "name" : "已超期",
                    "value" : "1"
                  } ]
                },
                "path" : "MomIsOverdue",
                "label" : "momIsOverdue",
                "originalId" : "434942f3-0992-4218-83ad-fe1166dc0b17"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "仪器编码",
                "id" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "TestingInstrumCode",
                "code" : "TestingInstrumCode",
                "label" : "testingInstrumCode",
                "originalId" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
                "bindingField" : "testingInstrumCode",
                "bindingPath" : "testingInstrumCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "仪器名称",
                "id" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "TestingInstrumName",
                "label" : "testingInstrumName",
                "bindingField" : "testingInstrumName",
                "code" : "TestingInstrumName",
                "originalId" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                "bindingPath" : "testingInstrumName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "仪器型号",
                "id" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "TestingInstrumType",
                "label" : "testingInstrumType",
                "bindingField" : "testingInstrumType",
                "code" : "TestingInstrumType",
                "originalId" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                "bindingPath" : "testingInstrumType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "MomSerialNumber",
                "bindingPath" : "momSerialNumber",
                "bindingField" : "momSerialNumber",
                "label" : "momSerialNumber",
                "name" : "顺序号",
                "id" : "b3f659a0-43da-45dd-a1b5-54183fe1284e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSerialNumber",
                "originalId" : "b3f659a0-43da-45dd-a1b5-54183fe1284e"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "是否硬度补偿",
                "id" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834",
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
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ]
                },
                "path" : "MomHardCompe",
                "label" : "momHardCompe",
                "code" : "MomHardCompe",
                "originalId" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834",
                "bindingField" : "momHardCompe",
                "bindingPath" : "momHardCompe"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "表盘直径",
                "id" : "dd22dd8e-c687-476a-9564-1f33322a0a13",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomBPZJ",
                "code" : "MomBPZJ",
                "bindingPath" : "momBPZJ",
                "bindingField" : "momBPZJ",
                "originalId" : "dd22dd8e-c687-476a-9564-1f33322a0a13",
                "label" : "momBPZJ"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "表盘精度",
                "id" : "0226634e-5ad9-42ac-a304-f503ed848e78",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomBPJD",
                "code" : "MomBPJD",
                "bindingPath" : "momBPJD",
                "bindingField" : "momBPJD",
                "originalId" : "0226634e-5ad9-42ac-a304-f503ed848e78",
                "label" : "momBPJD"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "仪表量程",
                "id" : "0d212f62-7679-49ad-ab38-d767240310fe",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomYBLC",
                "code" : "MomYBLC",
                "bindingPath" : "momYBLC",
                "bindingField" : "momYBLC",
                "originalId" : "0d212f62-7679-49ad-ab38-d767240310fe",
                "label" : "momYBLC"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "硬度计类型",
                "id" : "d4cbade1-f74f-4dcd-8647-d680c879e358",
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
                    "name" : "里式",
                    "value" : "0"
                  }, {
                    "name" : "布式",
                    "value" : "1"
                  } ]
                },
                "path" : "MomYDJLX",
                "label" : "momYDJLX",
                "code" : "MomYDJLX",
                "originalId" : "d4cbade1-f74f-4dcd-8647-d680c879e358",
                "bindingField" : "momYDJLX",
                "bindingPath" : "momYDJLX"
              } ],
              "name" : "DGMOMGLHQYJCYQPZ",
              "displayName" : "检测仪器配置"
            },
            "label" : "dgmomglhqyjcyqpzs"
          } ],
          "variables" : [ ],
          "code" : "JCYQPZList_frm",
          "name" : "检测仪器配置_frm",
          "id" : "672b5bd4-8861-4092-8aa3-cbd3c638c1ef",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "JCYQPZList_state_machine",
          "name" : "检测仪器配置_frm",
          "uri" : "80f9664c-c420-428f-88cc-2b9a85769867",
          "code" : "JCYQPZList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "检测仪器配置",
          "fields" : [ ],
          "stateMachine" : "JCYQPZList_state_machine",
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
            "isInvalid" : false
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
            "id" : "e1fe8a36-6377-4172-9cb8-333bad99554d",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : ""
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "5aa4a988-2d0f-48be-8ea6-ec8f2789125c",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "9223e9cc-187f-41d2-bcff-a57c71eb9b5e",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "检测仪器配置",
          "fields" : [ {
            "type" : "Form",
            "id" : "0f7d2e32-90f2-449c-ae4a-af323b252203",
            "fieldName" : "workshop_workshop_MomFactoryName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYJCYQPZ.workshop_workshop_MomFactoryName",
                  "displayName" : "工厂帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momFactoryName",
                "displayType" : "List",
                "mapFields" : "{'id':'workshop.workshop','momFactoryCode':'workshop.workshop_MomFactoryCode','momFactoryName':'workshop.workshop_MomFactoryName'}",
                "helpId" : "c7ab86fb-5953-4c35-8784-81648d7ed9a9"
              },
              "name" : "车间名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
            "fieldName" : "detectionType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "enumValues" : [ {
                  "name" : "硬度",
                  "value" : "0"
                }, {
                  "name" : "壁厚",
                  "value" : "1"
                }, {
                  "value" : "2",
                  "name" : "水压"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
            "fieldName" : "lastDetectionTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
            "fieldName" : "validityPeriod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "d0c78e88-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d0c78e88-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d0c78e88-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d0c78e88-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
            "fieldName" : "testingInstrumCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
            "fieldName" : "testingInstrumName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "bb181d07-5472-4690-af60-ca20e142f7ca",
            "fieldName" : "testingInstrumType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b3f659a0-43da-45dd-a1b5-54183fe1284e",
            "fieldName" : "momSerialNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834",
            "fieldName" : "momHardCompe",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "editor" : {
                "$type" : "EnumField"
              },
              "name" : "是否硬度补偿",
              "require" : false,
              "readonly" : false,
              "type" : {
                "enumValues" : [ {
                  "name" : "否",
                  "value" : "0"
                }, {
                  "name" : "是",
                  "value" : "1"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "dd22dd8e-c687-476a-9564-1f33322a0a13",
            "fieldName" : "momBPZJ",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0226634e-5ad9-42ac-a304-f503ed848e78",
            "fieldName" : "momBPJD",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0d212f62-7679-49ad-ab38-d767240310fe",
            "fieldName" : "momYBLC",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d4cbade1-f74f-4dcd-8647-d680c879e358",
            "fieldName" : "momYDJLX",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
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
              "value" : "Load1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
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
              "id" : "query-scheme-container-vlyv",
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
                "id" : "query-scheme-vlyv",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                  "labelCode" : "DetectionType",
                  "code" : "DetectionType",
                  "name" : "检测类型",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "硬度",
                      "value" : "0"
                    }, {
                      "name" : "壁厚",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                  "labelCode" : "LastDetectionTime",
                  "code" : "LastDetectionTime",
                  "name" : "上次检定时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastDetectionTime",
                    "endFieldCode" : "LastDetectionTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                  "labelCode" : "ValidityPeriod",
                  "code" : "ValidityPeriod",
                  "name" : "有效期",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "ValidityPeriod",
                    "endFieldCode" : "ValidityPeriod"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
                  "labelCode" : "workshop.workshop",
                  "code" : "workshop",
                  "name" : "车间名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLHQYJCYQPZ.workshop",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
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
                      "lbracket" : "",
                      "rbracket" : "",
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
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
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
                  "id" : "434942f3-0992-4218-83ad-fe1166dc0b17",
                  "labelCode" : "MomIsOverdue",
                  "code" : "MomIsOverdue",
                  "name" : "是否超期",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "434942f3-0992-4218-83ad-fe1166dc0b17",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未超期",
                      "value" : "0"
                    }, {
                      "name" : "已超期",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
                  "labelCode" : "TestingInstrumCode",
                  "code" : "TestingInstrumCode",
                  "name" : "仪器编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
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
                  "id" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                  "labelCode" : "TestingInstrumName",
                  "code" : "TestingInstrumName",
                  "name" : "仪器名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                  "labelCode" : "TestingInstrumType",
                  "code" : "TestingInstrumType",
                  "name" : "仪器型号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
                  "labelCode" : "workshop.workshop",
                  "code" : "workshop",
                  "name" : "车间名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "helpId" : "096444df-aefb-4611-adb6-e1e01138d287",
                    "uri" : "DGMOMGLHQYJCYQPZ.workshop",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momFactoryName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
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
                      "lbracket" : "",
                      "rbracket" : "",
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
                      "lbracket" : "",
                      "rbracket" : "",
                      "parsed" : false
                    } ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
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
                  "id" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                  "labelCode" : "DetectionType",
                  "code" : "DetectionType",
                  "name" : "检测类型",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "硬度",
                      "value" : "0"
                    }, {
                      "name" : "壁厚",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                  "labelCode" : "LastDetectionTime",
                  "code" : "LastDetectionTime",
                  "name" : "上次检定时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastDetectionTime",
                    "endFieldCode" : "LastDetectionTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                  "labelCode" : "ValidityPeriod",
                  "code" : "ValidityPeriod",
                  "name" : "有效期",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "ValidityPeriod",
                    "endFieldCode" : "ValidityPeriod"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "434942f3-0992-4218-83ad-fe1166dc0b17",
                  "labelCode" : "MomIsOverdue",
                  "code" : "MomIsOverdue",
                  "name" : "是否超期",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "434942f3-0992-4218-83ad-fe1166dc0b17",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未超期",
                      "value" : "0"
                    }, {
                      "name" : "已超期",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
                  "labelCode" : "TestingInstrumCode",
                  "code" : "TestingInstrumCode",
                  "name" : "仪器编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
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
                  "id" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                  "labelCode" : "TestingInstrumName",
                  "code" : "TestingInstrumName",
                  "name" : "仪器名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                  "labelCode" : "TestingInstrumType",
                  "code" : "TestingInstrumType",
                  "name" : "仪器型号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "JCYQPZList",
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
                "filterText" : "筛选"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'检测仪器配置'}}</h4>"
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
                    "click" : "Add1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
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
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "Save1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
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
                    "modalConfig" : null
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
              "dataSource" : "dgmomglhqyjcyqpzs",
              "fields" : [ {
                "id" : "workshop_workshop_MomFactoryName_0f7d2e32_iyno",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "车间名称",
                "captionTemplate" : null,
                "dataField" : "workshop.workshop_MomFactoryName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "workshop_workshop_MomFactoryName",
                  "field" : "0f7d2e32-90f2-449c-ae4a-af323b252203",
                  "fullPath" : "workshop.workshop_MomFactoryName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "workshop_workshop_MomFactoryName_0f7d2e32_jpmy",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "车间名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "workshop_workshop_MomFactoryName",
                    "field" : "0f7d2e32-90f2-449c-ae4a-af323b252203",
                    "fullPath" : "workshop.workshop_MomFactoryName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLHQYJCYQPZ.workshop_workshop_MomFactoryName",
                    "displayName" : "工厂帮助",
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
                  "mapFields" : "{'id':'workshop.workshop','momFactoryCode':'workshop.workshop_MomFactoryCode','momFactoryName':'workshop.workshop_MomFactoryName'}",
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
                  "path" : "workshop.workshop_MomFactoryName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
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
                "id" : "testingInstrumName_fe4e0908_o5u3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仪器名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "testingInstrumName",
                  "field" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                  "fullPath" : "TestingInstrumName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "testingInstrumName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "testingInstrumName_fe4e0908_8amy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仪器名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "testingInstrumName",
                    "field" : "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
                    "fullPath" : "TestingInstrumName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "testingInstrumName",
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
              }, {
                "id" : "testingInstrumType_bb181d07_g5ni",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仪器型号",
                "binding" : {
                  "type" : "Form",
                  "path" : "testingInstrumType",
                  "field" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                  "fullPath" : "TestingInstrumType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "testingInstrumType",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "testingInstrumType_bb181d07_61lt",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仪器型号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "testingInstrumType",
                    "field" : "bb181d07-5472-4690-af60-ca20e142f7ca",
                    "fullPath" : "TestingInstrumType"
                  },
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
                  "path" : "testingInstrumType",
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
              }, {
                "id" : "testingInstrumCode_7544312a_1fuk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仪器编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "testingInstrumCode",
                  "field" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
                  "fullPath" : "TestingInstrumCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : false,
                "dataField" : "testingInstrumCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "testingInstrumCode_7544312a_01vg",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仪器编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "testingInstrumCode",
                    "field" : "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
                    "fullPath" : "TestingInstrumCode"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 360,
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
                  "path" : "testingInstrumCode",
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
                "id" : "detectionType_6dc6a4ef_hdqf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检测类型",
                "captionTemplate" : null,
                "dataField" : "detectionType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "detectionType",
                  "field" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
                  "fullPath" : "DetectionType"
                },
                "enumData" : [ {
                  "name" : "硬度",
                  "value" : "0"
                }, {
                  "name" : "壁厚",
                  "value" : "1"
                }, {
                  "value" : "2",
                  "name" : "水压"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "detectionType_6dc6a4ef_fh7q",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "检测类型",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "detectionType",
                    "field" : "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a"
                  },
                  "placeHolder" : "",
                  "readonly" : false,
                  "require" : true,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "硬度",
                    "value" : "0"
                  }, {
                    "name" : "壁厚",
                    "value" : "1"
                  }, {
                    "value" : "2",
                    "name" : "水压"
                  } ],
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "idField" : "value",
                  "textField" : "name",
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "path" : "detectionType",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "change"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momHardCompe_9aa298dd_ceu6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否硬度补偿",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHardCompe",
                  "field" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834",
                  "fullPath" : "MomHardCompe"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momHardCompe",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momHardCompe_9aa298dd_m3n4",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "是否硬度补偿",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momHardCompe",
                    "field" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834",
                    "fullPath" : "MomHardCompe"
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
                  "valueChanged" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "viewType" : "text",
                  "noSearch" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momHardCompe",
                  "isRTControl" : false,
                  "updateOn" : "change",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "readonly" : false,
                  "maxSearchLength" : null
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
                "visible" : {
                  "type" : "Expression",
                  "expressionId" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834_visible"
                },
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momSerialNumber_b3f659a0_f76k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "顺序号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSerialNumber",
                  "field" : "b3f659a0-43da-45dd-a1b5-54183fe1284e",
                  "fullPath" : "MomSerialNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momSerialNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momSerialNumber_b3f659a0_32jt",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "顺序号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSerialNumber",
                    "field" : "b3f659a0-43da-45dd-a1b5-54183fe1284e",
                    "fullPath" : "MomSerialNumber"
                  },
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
                  "path" : "momSerialNumber",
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
              }, {
                "id" : "lastDetectionTime_36f981f7_szrr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "上次检定时间",
                "captionTemplate" : null,
                "dataField" : "lastDetectionTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "lastDetectionTime",
                  "field" : "36f981f7-4243-4ef0-8c99-a42adc9b3837",
                  "fullPath" : "LastDetectionTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "lastDetectionTime_36f981f7_njbi",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "上次检定时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "lastDetectionTime",
                    "field" : "36f981f7-4243-4ef0-8c99-a42adc9b3837"
                  },
                  "readonly" : false,
                  "require" : true,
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
                  "path" : "lastDetectionTime",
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
                "id" : "validityPeriod_101e822f_8p6b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "validityPeriod",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "validityPeriod",
                  "field" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
                  "fullPath" : "ValidityPeriod"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "validityPeriod_101e822f_7ihr",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "validityPeriod",
                    "field" : "101e822f-f22d-430a-b2fd-7b13b1c5f8ae"
                  },
                  "readonly" : false,
                  "require" : true,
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
                  "path" : "validityPeriod",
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
                "id" : "momCreateEdit_CreatedBy_d0c78e88_962s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "d0c78e88-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_CreatedBy_d0c78e88_1335",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "创建人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_CreatedBy",
                    "field" : "d0c78e88-cbd0-415b-b9b5-2dd85c02e3d8"
                  },
                  "readonly" : false,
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
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_CreatedOn_d0c78e88_849f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "d0c78e88-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_CreatedOn_d0c78e88_ym44",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "创建时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_CreatedOn",
                    "field" : "d0c78e88-1961-459e-8e08-c613ea144d1c"
                  },
                  "readonly" : false,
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
                "captionTipStyler" : ""
              }, {
                "id" : "momCreateEdit_LastChangedBy_d0c78e88_5mwa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "d0c78e88-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedBy_d0c78e88_u2oo",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "最后修改人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedBy",
                    "field" : "d0c78e88-db7d-4441-a911-2d11ca7e8a44"
                  },
                  "readonly" : false,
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
                "localizationType" : "Date"
              }, {
                "id" : "momCreateEdit_LastChangedOn_d0c78e88_htgr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "d0c78e88-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedOn_d0c78e88_2qep",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "最后修改时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedOn",
                    "field" : "d0c78e88-495b-4f29-a8fa-30644dd72fe6"
                  },
                  "readonly" : false,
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
                "captionTipStyler" : ""
              }, {
                "id" : "momBPZJ_dd22dd8e_d0cv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "表盘直径",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBPZJ",
                  "field" : "dd22dd8e-c687-476a-9564-1f33322a0a13",
                  "fullPath" : "MomBPZJ"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBPZJ",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBPZJ_dd22dd8e_hqgb",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "表盘直径",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBPZJ",
                    "field" : "dd22dd8e-c687-476a-9564-1f33322a0a13",
                    "fullPath" : "MomBPZJ"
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
                  "path" : "momBPZJ",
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
                "id" : "momBPJD_0226634e_hqyk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "表盘精度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBPJD",
                  "field" : "0226634e-5ad9-42ac-a304-f503ed848e78",
                  "fullPath" : "MomBPJD"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBPJD",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBPJD_0226634e_b48x",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "表盘精度",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBPJD",
                    "field" : "0226634e-5ad9-42ac-a304-f503ed848e78",
                    "fullPath" : "MomBPJD"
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
                  "path" : "momBPJD",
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
                "id" : "momYBLC_0d212f62_fgix",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仪表量程",
                "binding" : {
                  "type" : "Form",
                  "path" : "momYBLC",
                  "field" : "0d212f62-7679-49ad-ab38-d767240310fe",
                  "fullPath" : "MomYBLC"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momYBLC",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momYBLC_0d212f62_ywnv",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仪表量程",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momYBLC",
                    "field" : "0d212f62-7679-49ad-ab38-d767240310fe",
                    "fullPath" : "MomYBLC"
                  },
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
                  "path" : "momYBLC",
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
              }, {
                "id" : "momYDJLX_d4cbade1_kpcl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "硬度计类型",
                "binding" : {
                  "type" : "Form",
                  "path" : "momYDJLX",
                  "field" : "d4cbade1-f74f-4dcd-8647-d680c879e358",
                  "fullPath" : "MomYDJLX"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momYDJLX",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momYDJLX_d4cbade1_8jj0",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "硬度计类型",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momYDJLX",
                    "field" : "d4cbade1-f74f-4dcd-8647-d680c879e358",
                    "fullPath" : "MomYDJLX"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "里式",
                    "value" : "0"
                  }, {
                    "name" : "布式",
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
                  "valueChanged" : null,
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
                  "path" : "momYDJLX",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "里式",
                  "value" : "0"
                }, {
                  "name" : "布式",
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
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "onSelectionChange" : "",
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
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "e1fe8a36-6377-4172-9cb8-333bad99554d",
            "handler" : "RemoveRows"
          } ]
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "5aa4a988-2d0f-48be-8ea6-ec8f2789125c",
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
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834",
          "expression" : [ {
            "id" : "9aa298dd-a70a-4a97-8cf2-3fb32b5c1834_visible",
            "type" : "visible",
            "value" : "{\"expr\":\"DGMOMGLHQYJCYQPZ.detectionType==0\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "703f7ce3-f727-490a-8c87-f4e96417c313",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-vlyv",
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
                "id" : "5aa4a988-2d0f-48be-8ea6-ec8f2789125c",
                "label" : "rootviewmodelFilter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
                "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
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
                "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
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
                "id" : "e1fe8a36-6377-4172-9cb8-333bad99554d",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}"
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : ""
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{data-grid-component}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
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
                  "value" : "Load1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
                  "value" : "Load1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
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
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}