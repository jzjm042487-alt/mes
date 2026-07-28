{
  "Header" : {
    "Code" : "DGMOMGLSYMHJGL",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
    "CertId" : null,
    "Name" : "烘机管理",
    "FileName" : "DGMOMGLSYMHJGL.frm",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "f0b51820-1889-4397-965b-49006b3e9f74",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "397c12df-1787-44c9-8d39-718460e791fa",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
      "Code" : "DGMOMGLSYMHJGL.frm",
      "Name" : "DGMOMGLSYMHJGL.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "f0b51820-1889-4397-965b-49006b3e9f74",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMHJGL",
        "code" : "DGMOMGLSYMHJGL",
        "name" : "烘机管理",
        "caption" : "烘机管理",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-03T03:17:07.311Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "25a5ff41-857a-4c2b-a4ca-14d4a0f170c3",
          "eapiCode" : "DGMOMGLSYMHJGL_frm",
          "eapiName" : "烘机管理_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "name" : "烘机管理_frm",
          "id" : "7d2fc233-a893-46e5-b520-90979354230c",
          "variables" : [ ],
          "entities" : [ {
            "name" : "烘机管理",
            "id" : "ddb4a467-ea7d-4012-99a9-ba0ccfa560b9",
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
                "id" : "2099e4b6-4b0b-4989-9d7c-f68553d26d93",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "2099e4b6-4b0b-4989-9d7c-f68553d26d93",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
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
                "id" : "a6c05b97-e9d8-4141-8705-0eb253e0ec00",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "a6c05b97-e9d8-4141-8705-0eb253e0ec00",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "烘机编号",
                "id" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDryingMachineNumber",
                "label" : "momDryingMachineNumber",
                "originalId" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                "code" : "MomDryingMachineNumber",
                "bindingPath" : "momDryingMachineNumber",
                "bindingField" : "momDryingMachineNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "烘机名称",
                "id" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDryingMachineName",
                "label" : "momDryingMachineName",
                "originalId" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                "code" : "MomDryingMachineName",
                "bindingPath" : "momDryingMachineName",
                "bindingField" : "momDryingMachineName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "烘机类型",
                "id" : "38374514-2f86-450d-a7c7-34e9e833199c",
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
                    "name" : "常规",
                    "value" : "0"
                  }, {
                    "name" : "核电",
                    "value" : "1"
                  } ]
                },
                "path" : "MomDryingMachineType",
                "label" : "momDryingMachineType",
                "originalId" : "38374514-2f86-450d-a7c7-34e9e833199c",
                "code" : "MomDryingMachineType",
                "bindingPath" : "momDryingMachineType",
                "bindingField" : "momDryingMachineType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "烘机状态",
                "id" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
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
                    "name" : "空闲中",
                    "value" : "0"
                  }, {
                    "name" : "烘焙中",
                    "value" : "1"
                  }, {
                    "name" : "保温中",
                    "value" : "2"
                  }, {
                    "name" : "维修中",
                    "value" : "3"
                  }, {
                    "name" : "暂停中",
                    "value" : "4"
                  }, {
                    "name" : "装炉中",
                    "value" : "5"
                  } ]
                },
                "path" : "MomDryingMachineStatus",
                "label" : "momDryingMachineStatus",
                "originalId" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
                "code" : "MomDryingMachineStatus",
                "bindingPath" : "momDryingMachineStatus",
                "bindingField" : "momDryingMachineStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "所属仓库",
                "id" : "dd856181-1a80-4f13-95b4-17b48f3bc855",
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
                    "name" : "所属仓库",
                    "id" : "01db009c-0019-414d-94fe-fdddc2c85f99",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "label" : "momWarehouseId",
                    "originalId" : "01db009c-0019-414d-94fe-fdddc2c85f99",
                    "code" : "MomWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId"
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
                    "id" : "de971f59-ae63-4f0d-ac6b-daf713250241",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "originalId" : "de971f59-ae63-4f0d-ac6b-daf713250241",
                    "code" : "ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID"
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
                    "id" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "originalId" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                    "code" : "MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName"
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
                    "id" : "50ac6f6e-ed2d-4bc0-a776-954fcc929fc0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "originalId" : "50ac6f6e-ed2d-4bc0-a776-954fcc929fc0",
                    "code" : "MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "仓库负责人",
                    "id" : "fe5eb17c-202c-4456-9031-436c261706a6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                    "label" : "momWarehouseId_MomWarehouseHead",
                    "originalId" : "fe5eb17c-202c-4456-9031-436c261706a6",
                    "code" : "MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "97a51942-e2b1-4136-8f15-6eace18bc812",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                    "label" : "momWarehouseId_MomAffiliatedFactory",
                    "originalId" : "97a51942-e2b1-4136-8f15-6eace18bc812",
                    "code" : "MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "数据所属车间",
                    "id" : "f7cefb5c-2004-4b38-be54-00804bc5b96a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_Workshopld",
                    "label" : "momWarehouseId_Workshopld",
                    "originalId" : "f7cefb5c-2004-4b38-be54-00804bc5b96a",
                    "code" : "Workshopld",
                    "bindingPath" : "momWarehouseId.momWarehouseId_Workshopld",
                    "bindingField" : "momWarehouseId_MomWarehouseId_Workshopld"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "8890f7c0-65c7-44c0-bfec-7b47d8f52ddf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                    "label" : "momWarehouseId_MomWarehouseHead_ID",
                    "originalId" : "8890f7c0-65c7-44c0-bfec-7b47d8f52ddf",
                    "code" : "ID(MomWarehouseHead)",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "名称",
                    "id" : "e4a209e4-26d8-4ee1-a702-564d3cfa18b8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                    "label" : "momWarehouseId_MomWarehouseHead_Name",
                    "originalId" : "e4a209e4-26d8-4ee1-a702-564d3cfa18b8",
                    "code" : "Name(MomWarehouseHead)",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_Name",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_Name"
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
                    "id" : "7a9e5525-a474-494d-9a86-83c3315f5511",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                    "label" : "momWarehouseId_MomAffiliatedFactory_ID",
                    "originalId" : "7a9e5525-a474-494d-9a86-83c3315f5511",
                    "code" : "ID(MomAffiliatedFactory)",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工厂名称",
                    "id" : "400696db-140e-469e-969f-1a56edd510d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "label" : "momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "originalId" : "400696db-140e-469e-969f-1a56edd510d4",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_MomFactoryName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWarehouseId",
                  "name" : "DGMOMGLLJJCKGLCKXX01db",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "originalId" : "dd856181-1a80-4f13-95b4-17b48f3bc855",
                "code" : "MomWarehouseId",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "所属库区",
                "id" : "2dfce7d5-d243-47f1-a26b-bcbd81a7b997",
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
                    "name" : "所属库区",
                    "id" : "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "label" : "momReservoirAreaId",
                    "originalId" : "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
                    "code" : "MomReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                    "bindingField" : "momReservoirAreaId"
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
                    "id" : "5901287f-7049-483d-8a43-7f3686d6588d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                    "label" : "momReservoirAreaId_ID",
                    "originalId" : "5901287f-7049-483d-8a43-7f3686d6588d",
                    "code" : "ID",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_ID",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_ID"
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
                    "id" : "9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5",
                    "code" : "MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode"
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
                    "id" : "98b23e34-01d4-42a7-8308-157ff7c604f8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "label" : "momReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "98b23e34-01d4-42a7-8308-157ff7c604f8",
                    "code" : "MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName"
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
                    "id" : "3ce0272c-e776-4540-85a7-188d157b84fc",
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
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                    "label" : "momReservoirAreaId_MomReservoirAreaType",
                    "originalId" : "3ce0272c-e776-4540-85a7-188d157b84fc",
                    "code" : "MomReservoirAreaType",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType"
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
                    "id" : "9390bb92-65b8-476e-80d2-e4749d058977",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup",
                    "label" : "momReservoirAreaId_MomAssignmentGroup",
                    "originalId" : "9390bb92-65b8-476e-80d2-e4749d058977",
                    "code" : "MomAssignmentGroup",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomAssignmentGroup",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomAssignmentGroup"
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
                    "id" : "35233afc-cd93-4dac-b0ea-e0240ed1acfb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName",
                    "label" : "momReservoirAreaId_MomWarehouseName",
                    "originalId" : "35233afc-cd93-4dac-b0ea-e0240ed1acfb",
                    "code" : "MomWarehouseName",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomWarehouseName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "数据所属车间",
                    "id" : "72fad5f3-c01d-45ef-baa5-2063afe8679a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_Workshopld",
                    "label" : "momReservoirAreaId_Workshopld",
                    "originalId" : "72fad5f3-c01d-45ef-baa5-2063afe8679a",
                    "code" : "Workshopld",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_Workshopld",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_Workshopld"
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
                    "id" : "71b5f4b7-2993-45df-b61a-42264ff6c205",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_ID",
                    "label" : "momReservoirAreaId_MomWarehouseName_ID",
                    "originalId" : "71b5f4b7-2993-45df-b61a-42264ff6c205",
                    "code" : "ID(MomWarehouseName)",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomWarehouseName_ID",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomWarehouseName_ID"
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
                    "id" : "6b66009a-5b8c-4aae-a061-7769f6330f22",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_MomWarehouseName",
                    "label" : "momReservoirAreaId_MomWarehouseName_MomWarehouseName",
                    "originalId" : "6b66009a-5b8c-4aae-a061-7769f6330f22",
                    "code" : "MomWarehouseName(MomWarehouseName)",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomWarehouseName_MomWarehouseName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomWarehouseName_MomWarehouseName"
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
                    "id" : "67eeef85-71e3-499a-9c89-7b31e9474542",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_ID",
                    "label" : "momReservoirAreaId_MomAssignmentGroup_ID",
                    "originalId" : "67eeef85-71e3-499a-9c89-7b31e9474542",
                    "code" : "ID(MomAssignmentGroup)",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomAssignmentGroup_ID",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomAssignmentGroup_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "班组名称",
                    "id" : "775db24b-4814-49b6-86e3-19ae48cdfaed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_MomTeamName",
                    "label" : "momReservoirAreaId_MomAssignmentGroup_MomTeamName",
                    "originalId" : "775db24b-4814-49b6-86e3-19ae48cdfaed",
                    "code" : "MomTeamName(MomAssignmentGroup)",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomAssignmentGroup_MomTeamName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomAssignmentGroup_MomTeamName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momReservoirAreaId",
                  "name" : "DGMOMGLLJJCKGLKQXX7ed0",
                  "displayName" : "库区信息"
                },
                "path" : "MomReservoirAreaId",
                "label" : "momReservoirAreaId",
                "originalId" : "2dfce7d5-d243-47f1-a26b-bcbd81a7b997",
                "code" : "MomReservoirAreaId",
                "bindingPath" : "momReservoirAreaId",
                "bindingField" : "momReservoirAreaId"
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
                "id" : "f86073ae-ee55-455f-93d3-423c99401f11",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "originalId" : "f86073ae-ee55-455f-93d3-423c99401f11",
                "code" : "MomNotes",
                "bindingPath" : "momNotes",
                "bindingField" : "momNotes"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "8eea51d7-02ce-4af3-8a1f-60272839bbee",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo8eea",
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
                    "id" : "8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy"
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
                    "id" : "8eea51d7-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn"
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
                    "id" : "8eea51d7-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy"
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
                    "id" : "8eea51d7-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "8eea51d7-02ce-4af3-8a1f-60272839bbee",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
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
                "id" : "30225867-07f6-4e1e-90f1-c1dc3ec8bb5d",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "30225867-07f6-4e1e-90f1-c1dc3ec8bb5d",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMGLSYMHJGL",
              "displayName" : "烘机管理"
            },
            "label" : "dgmomglsymhjgls",
            "code" : "DGMOMGLSYMHJGL"
          } ],
          "sourceType" : "vo",
          "code" : "DGMOMGLSYMHJGL_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMHJGL_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMHJGL_state_machine",
          "name" : "烘机管理_frm",
          "uri" : "0a91ae8f-a16e-4e12-9a7e-89ffc2df4da4",
          "code" : "DGMOMGLSYMHJGL_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "烘机管理",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMHJGL_state_machine",
          "serviceRefs" : [ ],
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
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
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
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "specialFilterValues",
              "shownName" : "要排除的过滤条件值",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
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
              "value" : "",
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
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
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
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : "true"
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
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
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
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
            "id" : "5fe06b8d-2c5e-4e42-bd47-b1ededcfee6a",
            "code" : "toolBarItemClick",
            "name" : "检修点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "10f4092d-f9cf-410d-a043-224afc0cdd12",
            "code" : "toolBarItemClick2",
            "name" : "开始烘焙点击事件2",
            "params" : [ {
              "name" : "status",
              "shownName" : "status",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ee4a67fe-94e3-411e-980b-015c11d3cbdf",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"600\",\"cancelChanges\":true,\"title\":\"\"}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6733"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootLoadAndAdd1afterck1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ab1a3919-4e6e-4eaa-a298-9b76019d183d",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"600\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6733",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\"}",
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
            "id" : "f7f2a9d3-7ae1-48cf-aa91-ac26a1664f7d",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1400\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5099",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"View1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
            "id" : "9d348879-4cbd-498d-8ed1-81617b4cad4e",
            "code" : "rootviewmodelopenDialog4",
            "name" : "弹出窗口4",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_7138",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\"}",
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
            "id" : "982e3225-2fde-444e-81c6-ff5137e6db0f",
            "code" : "rootviewmodelopenDialog5",
            "name" : "弹出窗口5",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_1118",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\"}",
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
            "id" : "1afb7c1c-8694-48c1-9dbb-eb1bb9f72fbb",
            "code" : "rootviewmodeltoolBarItemClick21",
            "name" : "开始烘焙点击事件1",
            "params" : [ {
              "name" : "status",
              "shownName" : "status",
              "value" : "{DATA~/#{root-component}/momDryingMachineStatus}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b0ecd873-5c83-46ef-a76d-1bf4991ffc3b",
            "code" : "rootviewmodelmydel1",
            "name" : "mydel1",
            "params" : [ ],
            "handlerName" : "mydel",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "efd2e6e0-a307-4f2b-913a-31b21f0adb6b",
            "code" : "toolBarItemClick4",
            "name" : "暂停烘焙点击事件4",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick4",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "cf66fbd5-a88f-4edb-a59d-7eb54c89c548",
            "code" : "rootviewmodeltoolBarItemClick51",
            "name" : "继续烘焙点击事件51",
            "params" : [ {
              "name" : "mainIds",
              "shownName" : "mainIds",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick5",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "1174e729-80b2-4874-978a-e4316ec61089",
            "code" : "rootviewmodeltoolBarItemClick31",
            "name" : "完成烘焙点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "325b319f-d987-4447-b56a-cb84cbcf6768",
            "code" : "rootviewmodeltoolBarItemClickstart1",
            "name" : "原开始烘焙点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClickstart",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          }, {
            "id" : "9bf20b10-9cab-46aa-89dc-0ca4b3ca85f3",
            "code" : "applymomwarehouseId",
            "name" : "接收的仓库id",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "dff5469f-306c-4b5f-b13a-519729286110",
            "code" : "applymomReservoirAreaId",
            "name" : "接受的库区id",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "aea5a9c2-da8f-403a-a8de-edd4f52293c2",
            "code" : "ckmxarrlength",
            "name" : "库存明细列表长度",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "9015a28c-47af-4400-b089-3cab4c1bf981",
            "code" : "StopHB",
            "name" : "暂停烘焙",
            "type" : "Boolean",
            "category" : "locale"
          }, {
            "id" : "d1a6811e-2daf-4722-abe2-d583b464cc71",
            "code" : "GoHB",
            "name" : "继续烘焙",
            "type" : "Boolean",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "烘机管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
            "fieldName" : "momDryingMachineNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "38374514-2f86-450d-a7c7-34e9e833199c",
            "fieldName" : "momDryingMachineType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
            "fieldName" : "momDryingMachineStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "5634f98d-75bd-474d-a901-b8421043ebe8",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "98b23e34-01d4-42a7-8308-157ff7c604f8",
            "fieldName" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f86073ae-ee55-455f-93d3-423c99401f11",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8eea51d7-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
            "fieldName" : "momDryingMachineName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Filter1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "c8d06f3b-04da-482b-ac86-fcd872eaeffe",
            "code" : "dataGridOnSelectionChange",
            "name" : "表格行切换事件",
            "params" : [ {
              "name" : "momWarehouseId",
              "shownName" : "momWarehouseId",
              "value" : "{DATA~/#{data-grid-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            } ],
            "handlerName" : "dataGridOnSelectionChange",
            "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
            "shortcut" : { },
            "extensions" : [ ],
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
          "enableValidation" : false,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Filter1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-section",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
              },
              "size" : null,
              "fill" : false,
              "expanded" : true,
              "showHeader" : false,
              "contents" : [ {
                "id" : "query-scheme-1",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "2099e4b6-4b0b-4989-9d7c-f68553d26d93",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "2099e4b6-4b0b-4989-9d7c-f68553d26d93",
                    "controltype" : "text",
                    "require" : false,
                    "className" : "",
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
                  "id" : "a6c05b97-e9d8-4141-8705-0eb253e0ec00",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "a6c05b97-e9d8-4141-8705-0eb253e0ec00",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                  "labelCode" : "MomDryingMachineNumber",
                  "code" : "MomDryingMachineNumber",
                  "name" : "烘机编号",
                  "control" : {
                    "id" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                  "labelCode" : "MomDryingMachineName",
                  "code" : "MomDryingMachineName",
                  "name" : "烘机名称",
                  "control" : {
                    "id" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "38374514-2f86-450d-a7c7-34e9e833199c",
                  "labelCode" : "MomDryingMachineType",
                  "code" : "MomDryingMachineType",
                  "name" : "烘机类型",
                  "control" : {
                    "id" : "38374514-2f86-450d-a7c7-34e9e833199c",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "常规",
                      "value" : "0"
                    }, {
                      "name" : "核电",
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
                  "id" : "01db009c-0019-414d-94fe-fdddc2c85f99",
                  "labelCode" : "MomWarehouseId.MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "所属仓库",
                  "control" : {
                    "id" : "01db009c-0019-414d-94fe-fdddc2c85f99",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "de971f59-ae63-4f0d-ac6b-daf713250241",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "de971f59-ae63-4f0d-ac6b-daf713250241",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "50ac6f6e-ed2d-4bc0-a776-954fcc929fc0",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "50ac6f6e-ed2d-4bc0-a776-954fcc929fc0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fe5eb17c-202c-4456-9031-436c261706a6",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "fe5eb17c-202c-4456-9031-436c261706a6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "97a51942-e2b1-4136-8f15-6eace18bc812",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "97a51942-e2b1-4136-8f15-6eace18bc812",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f7cefb5c-2004-4b38-be54-00804bc5b96a",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "f7cefb5c-2004-4b38-be54-00804bc5b96a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8890f7c0-65c7-44c0-bfec-7b47d8f52ddf",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                  "code" : "ID(MomWarehouseHead)",
                  "name" : "ID",
                  "control" : {
                    "id" : "8890f7c0-65c7-44c0-bfec-7b47d8f52ddf",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e4a209e4-26d8-4ee1-a702-564d3cfa18b8",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                  "code" : "Name(MomWarehouseHead)",
                  "name" : "名称",
                  "control" : {
                    "id" : "e4a209e4-26d8-4ee1-a702-564d3cfa18b8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7a9e5525-a474-494d-9a86-83c3315f5511",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                  "code" : "ID(MomAffiliatedFactory)",
                  "name" : "主键",
                  "control" : {
                    "id" : "7a9e5525-a474-494d-9a86-83c3315f5511",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "400696db-140e-469e-969f-1a56edd510d4",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                  "code" : "MomFactoryName(MomAffiliatedFactory)",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "400696db-140e-469e-969f-1a56edd510d4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId",
                  "code" : "MomReservoirAreaId",
                  "name" : "所属库区",
                  "control" : {
                    "id" : "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5901287f-7049-483d-8a43-7f3686d6588d",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "5901287f-7049-483d-8a43-7f3686d6588d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "98b23e34-01d4-42a7-8308-157ff7c604f8",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "98b23e34-01d4-42a7-8308-157ff7c604f8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3ce0272c-e776-4540-85a7-188d157b84fc",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                  "code" : "MomReservoirAreaType",
                  "name" : "库区类型",
                  "control" : {
                    "id" : "3ce0272c-e776-4540-85a7-188d157b84fc",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "9390bb92-65b8-476e-80d2-e4749d058977",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup",
                  "code" : "MomAssignmentGroup",
                  "name" : "所属作业组",
                  "control" : {
                    "id" : "9390bb92-65b8-476e-80d2-e4749d058977",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35233afc-cd93-4dac-b0ea-e0240ed1acfb",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "35233afc-cd93-4dac-b0ea-e0240ed1acfb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "72fad5f3-c01d-45ef-baa5-2063afe8679a",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "72fad5f3-c01d-45ef-baa5-2063afe8679a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "71b5f4b7-2993-45df-b61a-42264ff6c205",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_ID",
                  "code" : "ID(MomWarehouseName)",
                  "name" : "主键",
                  "control" : {
                    "id" : "71b5f4b7-2993-45df-b61a-42264ff6c205",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6b66009a-5b8c-4aae-a061-7769f6330f22",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_MomWarehouseName",
                  "code" : "MomWarehouseName(MomWarehouseName)",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "6b66009a-5b8c-4aae-a061-7769f6330f22",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "67eeef85-71e3-499a-9c89-7b31e9474542",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_ID",
                  "code" : "ID(MomAssignmentGroup)",
                  "name" : "主键",
                  "control" : {
                    "id" : "67eeef85-71e3-499a-9c89-7b31e9474542",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "775db24b-4814-49b6-86e3-19ae48cdfaed",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_MomTeamName",
                  "code" : "MomTeamName(MomAssignmentGroup)",
                  "name" : "班组名称",
                  "control" : {
                    "id" : "775db24b-4814-49b6-86e3-19ae48cdfaed",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8eea51d7-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "8eea51d7-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "8eea51d7-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "8eea51d7-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8eea51d7-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "8eea51d7-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                }, {
                  "id" : "30225867-07f6-4e1e-90f1-c1dc3ec8bb5d",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "30225867-07f6-4e1e-90f1-c1dc3ec8bb5d",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "2",
                    "enumValues" : [ {
                      "value" : true,
                      "name" : "true"
                    }, {
                      "value" : false,
                      "name" : "false"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
                  "labelCode" : "MomDryingMachineStatus",
                  "code" : "MomDryingMachineStatus",
                  "name" : "烘机状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "空闲中",
                      "value" : "0"
                    }, {
                      "name" : "烘焙中",
                      "value" : "1"
                    }, {
                      "name" : "保温中",
                      "value" : "2"
                    }, {
                      "name" : "维修中",
                      "value" : "3"
                    }, {
                      "name" : "暂停中",
                      "value" : "4"
                    }, {
                      "name" : "装炉中",
                      "value" : "5"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                  "labelCode" : "MomDryingMachineName",
                  "code" : "MomDryingMachineName",
                  "name" : "烘机名称",
                  "control" : {
                    "id" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                  "labelCode" : "MomDryingMachineNumber",
                  "code" : "MomDryingMachineNumber",
                  "name" : "烘机编号",
                  "control" : {
                    "id" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
                  "labelCode" : "MomDryingMachineStatus",
                  "code" : "MomDryingMachineStatus",
                  "name" : "烘机状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "空闲中",
                      "value" : "0"
                    }, {
                      "name" : "烘焙中",
                      "value" : "1"
                    }, {
                      "name" : "保温中",
                      "value" : "2"
                    }, {
                      "name" : "维修中",
                      "value" : "3"
                    }, {
                      "name" : "暂停中",
                      "value" : "4"
                    }, {
                      "name" : "装炉中",
                      "value" : "5"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "DGMOMGLSYMHJGL",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "Filter1",
                "isControlInline" : true,
                "visible" : true,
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
              "visible" : true,
              "mainTitle" : "主标题",
              "subTitle" : "",
              "headerClass" : "",
              "titleClass" : "",
              "extendedHeaderAreaClass" : "",
              "toolbarClass" : "",
              "extendedAreaClass" : "",
              "contentTemplateClass" : "",
              "enableMaximize" : false,
              "enableAccordion" : true,
              "accordionMode" : "default",
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘机管理'}}</h4>"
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
                    "id" : "toolBarItem-ntdo",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "烘焙记录",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog3",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-add",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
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
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : false,
                    "click" : "View1",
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
                    "click" : "rootviewmodelmydel1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-4c10",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['Canweixiu']",
                    "text" : "检修",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-i30z",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['Canstarthb']",
                    "text" : "开始烘焙",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClickstart1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-lvi3",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : ""
                    },
                    "disable" : "!viewModel.stateMachine['zthb']",
                    "text" : "暂停烘焙",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick4",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-yjqq",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['jxhb']",
                    "text" : "继续烘焙",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick51",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-ixam",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['CanOverhb']",
                    "text" : "完成烘焙",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog5",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-7zww",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "换炉",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "",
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
                "isLikeCardContainer" : false,
                "draggable" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "draggable" : false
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
                "id" : "modalcontainer_6733",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLSYMHJGLWH-ubyz-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DGMOMGLSYMHJGLWH-ubyz-component-DGMOMGLSYMHJGLWH-root-component"
              }, {
                "id" : "modalcontainer_5099",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLHQYHBJLK-tfq0-component",
                "url" : null,
                "useIsolateJs" : true,
                "component" : "DGMOMGLHQYHBJLK-tfq0-component-DGMOMGLHQYHBJLK-root-component"
              }, {
                "id" : "externalcontainer_2057",
                "type" : "ExternalContainer",
                "appearance" : {
                  "class" : "position-relative",
                  "style" : "height:55%"
                },
                "visible" : true,
                "useIsolateJs" : false,
                "externalCmp" : "DGMOMGLSYMKCMX-4u5x-component",
                "component" : "DGMOMGLSYMKCMX-4u5x-component-DGMOMGLSYMKCMX-root-component"
              }, {
                "id" : "modalcontainer_1118",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "EndbakinTime-l588-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "EndbakinTime-l588-component-EndbakinTime-root-component"
              }, {
                "id" : "modalcontainer_7138",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "StartbakingTime-1oab-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "StartbakingTime-1oab-component-StartbakingTime-root-component"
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
            "enableAccordion" : true,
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
              "dataSource" : "dgmomglsymhjgls",
              "fields" : [ {
                "id" : "momDryingMachineNumber_fcaaafe9_284q",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机编号",
                "captionTemplate" : null,
                "dataField" : "momDryingMachineNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineNumber",
                  "field" : "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
                  "fullPath" : "MomDryingMachineNumber"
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
                "id" : "momDryingMachineName_3166686e_f84l",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineName",
                  "field" : "3166686e-a6e3-46b7-966e-e6d326a4693f",
                  "fullPath" : "MomDryingMachineName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDryingMachineName",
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
                "id" : "momDryingMachineType_38374514_9kee",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机类型",
                "captionTemplate" : null,
                "dataField" : "momDryingMachineType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineType",
                  "field" : "38374514-2f86-450d-a7c7-34e9e833199c",
                  "fullPath" : "MomDryingMachineType"
                },
                "enumData" : [ {
                  "name" : "常规",
                  "value" : "0"
                }, {
                  "name" : "核电",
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_5634f98d_j1je",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "5634f98d-75bd-474d-a901-b8421043ebe8",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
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
                "id" : "momDryingMachineStatus_a8d669aa_hjqe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机状态",
                "captionTemplate" : null,
                "dataField" : "momDryingMachineStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineStatus",
                  "field" : "a8d669aa-af1e-453c-b893-ca74ca9f87de",
                  "fullPath" : "MomDryingMachineStatus"
                },
                "enumData" : [ {
                  "name" : "空闲中",
                  "value" : "0"
                }, {
                  "name" : "烘焙中",
                  "value" : "1"
                }, {
                  "name" : "保温中",
                  "value" : "2"
                }, {
                  "name" : "维修中",
                  "value" : "3"
                }, {
                  "name" : "暂停中",
                  "value" : "4"
                }, {
                  "name" : "装炉中",
                  "value" : "5"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_98b23e34_h2pj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "98b23e34-01d4-42a7-8308-157ff7c604f8",
                  "fullPath" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName"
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
                "id" : "momNotes_f86073ae_8nwh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "f86073ae-ee55-455f-93d3-423c99401f11",
                  "fullPath" : "MomNotes"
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
                "id" : "momCreateEdit_CreatedBy_8eea51d7_2oto",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8",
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
                "id" : "momCreateEdit_CreatedOn_8eea51d7_ax03",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "8eea51d7-1961-459e-8e08-c613ea144d1c",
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : "dataGridOnSelectionChange",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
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
              "draggable" : false,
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
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "handler" : "Load"
          }, {
            "host" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "handler" : "Search"
          }, {
            "host" : "77556491-41c0-4356-8ccf-25e39817060e",
            "handler" : "Add"
          }, {
            "host" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "handler" : "View"
          }, {
            "host" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "handler" : "Edit"
          }, {
            "host" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "handler" : "RemoveRows"
          }, {
            "host" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "handler" : "ChangePage"
          }, {
            "host" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "handler" : "Remove"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "name" : "DGMOMGLSYMHJGL_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "c8d06f3b-04da-482b-ac86-fcd872eaeffe",
            "handler" : "dataGridOnSelectionChange"
          }, {
            "host" : "5fe06b8d-2c5e-4e42-bd47-b1ededcfee6a",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "10f4092d-f9cf-410d-a043-224afc0cdd12",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "1afb7c1c-8694-48c1-9dbb-eb1bb9f72fbb",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "b0ecd873-5c83-46ef-a76d-1bf4991ffc3b",
            "handler" : "mydel"
          }, {
            "host" : "efd2e6e0-a307-4f2b-913a-31b21f0adb6b",
            "handler" : "toolBarItemClick4"
          }, {
            "host" : "cf66fbd5-a88f-4edb-a59d-7eb54c89c548",
            "handler" : "toolBarItemClick5"
          }, {
            "host" : "1174e729-80b2-4874-978a-e4316ec61089",
            "handler" : "toolBarItemClick3"
          }, {
            "host" : "325b319f-d987-4447-b56a-cb84cbcf6768",
            "handler" : "toolBarItemClickstart"
          } ],
          "code" : "DGMOMGLSYMHJGL_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "ee4a67fe-94e3-411e-980b-015c11d3cbdf",
            "handler" : "openDialog"
          }, {
            "host" : "ab1a3919-4e6e-4eaa-a298-9b76019d183d",
            "handler" : "openDialog"
          }, {
            "host" : "f7f2a9d3-7ae1-48cf-aa91-ac26a1664f7d",
            "handler" : "openDialog"
          }, {
            "host" : "9d348879-4cbd-498d-8ed1-81617b4cad4e",
            "handler" : "openDialog"
          }, {
            "host" : "982e3225-2fde-444e-81c6-ff5137e6db0f",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhjgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "onquery",
            "name" : "查询",
            "event" : "onQuery",
            "path" : "root-component.root-layout.query-scheme-section.query-scheme-1",
            "params" : [ {
              "code" : "applymomwarehouseId",
              "name" : "发送的仓库id",
              "value" : "{DATA~/data-grid-component/momWarehouseId/momWarehouseId}"
            }, {
              "code" : "applymomReservoirAreaId",
              "name" : "发送的库区id",
              "value" : "{DATA~/data-grid-component/momReservoirAreaId/momReservoirAreaId}"
            } ],
            "type" : "controlEvent"
          }, {
            "code" : "selectChange",
            "name" : "表格行切换",
            "event" : "onSelectionChange",
            "path" : "data-grid-component.data-grid-section.dataGrid",
            "params" : [ {
              "code" : "applymomwarehouseId",
              "name" : "发送的仓库id",
              "value" : "{DATA~/data-grid-component/momWarehouseId/momWarehouseId}"
            }, {
              "code" : "applymomReservoirAreaId",
              "name" : "发送的库区id",
              "value" : "{DATA~/data-grid-component/momReservoirAreaId/momReservoirAreaId}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "loadData",
            "name" : "加载",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "momwarehouseId",
            "name" : "仓库id",
            "state" : "applymomwarehouseId",
            "path" : "root-viewmodel.applymomwarehouseId"
          } ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLSYMHJGL",
          "subscribeOn" : "onquery",
          "targetComponent" : "DGMOMGLSYMKCMX-4u5x-component",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "applymomwarehouseId",
            "targetCode" : "momwarehouseId",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.momWarehouseId"
          }, {
            "sourceCode" : "applymomReservoirAreaId",
            "targetCode" : "momReservoirAreaId",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.momReservoirAreaId"
          } ]
        }, {
          "sourceComponent" : "DGMOMGLSYMHJGL",
          "subscribeOn" : "selectChange",
          "targetComponent" : "DGMOMGLSYMKCMX-4u5x-component",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "applymomwarehouseId",
            "targetCode" : "momwarehouseId",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.momWarehouseId"
          }, {
            "sourceCode" : "applymomReservoirAreaId",
            "targetCode" : "momReservoirAreaId",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.momReservoirAreaId"
          } ]
        }, {
          "sourceComponent" : "DGMOMGLSYMHJGLWH-ubyz-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "DGMOMGLSYMHJGL",
          "invoke" : "loadData",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "f0b51820-1889-4397-965b-49006b3e9f74",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-1",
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
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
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
            "id" : "toolBarItem-ntdo",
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
                "id" : "f7f2a9d3-7ae1-48cf-aa91-ac26a1664f7d",
                "label" : "rootviewmodelopenDialog3",
                "name" : "弹出窗口3",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1400\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_5099",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"View1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
                "id" : "ee4a67fe-94e3-411e-980b-015c11d3cbdf",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"600\",\"cancelChanges\":true,\"title\":\"\"}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6733"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"rootLoadAndAdd1afterck1\"}"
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
                "id" : "ab1a3919-4e6e-4eaa-a298-9b76019d183d",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"600\",\"cancelChanges\":true,\"title\":\"\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_6733",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\"}",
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
                "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
                "label" : "View1",
                "name" : "在新页签中查看数据",
                "handlerName" : "View",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
                  "defaultValue" : null
                }, {
                  "name" : "idToView",
                  "shownName" : "待查看数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "enableRefresh",
                  "shownName" : "支持刷新列表数据",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "tabName",
                  "shownName" : "标签页标题",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "destructuring",
                  "shownName" : "是否解构参数",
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
                "id" : "b0ecd873-5c83-46ef-a76d-1bf4991ffc3b",
                "label" : "rootviewmodelmydel1",
                "name" : "mydel1",
                "handlerName" : "mydel",
                "params" : [ ],
                "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "label" : "DGMOMGLSYMHJGL_frm_Controller",
                "name" : "烘机管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-4c10",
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
                "id" : "5fe06b8d-2c5e-4e42-bd47-b1ededcfee6a",
                "label" : "toolBarItemClick",
                "name" : "检修点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "label" : "DGMOMGLSYMHJGL_frm_Controller",
                "name" : "烘机管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-i30z",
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
                "id" : "325b319f-d987-4447-b56a-cb84cbcf6768",
                "label" : "rootviewmodeltoolBarItemClickstart1",
                "name" : "原开始烘焙点击事件1",
                "handlerName" : "toolBarItemClickstart",
                "params" : [ ],
                "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "label" : "DGMOMGLSYMHJGL_frm_Controller",
                "name" : "烘机管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-lvi3",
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
                "id" : "efd2e6e0-a307-4f2b-913a-31b21f0adb6b",
                "label" : "toolBarItemClick4",
                "name" : "暂停烘焙点击事件4",
                "handlerName" : "toolBarItemClick4",
                "params" : [ {
                  "name" : "mainIds",
                  "shownName" : "mainIds",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                } ],
                "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "label" : "DGMOMGLSYMHJGL_frm_Controller",
                "name" : "烘机管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-yjqq",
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
                "id" : "cf66fbd5-a88f-4edb-a59d-7eb54c89c548",
                "label" : "rootviewmodeltoolBarItemClick51",
                "name" : "继续烘焙点击事件51",
                "handlerName" : "toolBarItemClick5",
                "params" : [ {
                  "name" : "mainIds",
                  "shownName" : "mainIds",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                } ],
                "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "label" : "DGMOMGLSYMHJGL_frm_Controller",
                "name" : "烘机管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-ixam",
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
                "id" : "982e3225-2fde-444e-81c6-ff5137e6db0f",
                "label" : "rootviewmodelopenDialog5",
                "name" : "弹出窗口5",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_1118",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"LoadAndEdit1\"}",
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
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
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
                "id" : "c8d06f3b-04da-482b-ac86-fcd872eaeffe",
                "label" : "dataGridOnSelectionChange",
                "name" : "表格行切换事件",
                "handlerName" : "dataGridOnSelectionChange",
                "params" : [ {
                  "name" : "momWarehouseId",
                  "shownName" : "momWarehouseId",
                  "value" : "{DATA~/#{data-grid-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9af11ca0-0a42-4165-94fc-bbad76b57929",
                "label" : "DGMOMGLSYMHJGL_frm_Controller",
                "name" : "烘机管理_frm_Controller"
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
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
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
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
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
            }, {
              "event" : {
                "label" : "scrollYLoad",
                "name" : "滚动加载事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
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
        } ],
        "externalComponents" : [ {
          "id" : "DGMOMGLSYMHJGLWH-ubyz-component",
          "uri" : "80de8a98-3f3a-4329-8431-19dfacf07ce0",
          "name" : "烘机管理维护",
          "code" : "DGMOMGLSYMHJGLWH",
          "fileName" : "DGMOMGLSYMHJGLWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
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
          "containerId" : "modalcontainer_6733",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhjgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "DGMOMGLHQYHBJLK-tfq0-component",
          "uri" : "39dc3af9-1a6e-4757-a696-511a3a6d2239",
          "name" : "烘焙记录卡",
          "code" : "DGMOMGLHQYHBJLK",
          "fileName" : "DGMOMGLHQYHBJLK.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_5099",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglhqyhjgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "StartbakingTime-1oab-component",
          "uri" : "a025063e-2a57-49ca-9e26-ff3715c7b8cf",
          "name" : "开始烘焙时间",
          "code" : "StartbakingTime",
          "fileName" : "StartbakingTime.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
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
          "containerId" : "modalcontainer_7138",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhjgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "EndbakinTime-l588-component",
          "uri" : "611fb1ac-81b2-4491-bd6c-eae5c23bbda8",
          "name" : "结束烘焙时间",
          "code" : "EndbakinTime",
          "fileName" : "EndbakinTime.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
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
          "containerId" : "modalcontainer_1118",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhjgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "DGMOMGLSYMKCMX-4u5x-component",
          "uri" : "8638f1e8-e8ed-47fb-a18d-f4a4faabcd13",
          "name" : "库存明细列表",
          "code" : "DGMOMGLSYMKCMX",
          "fileName" : "DGMOMGLSYMKCMX.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "declarations" : {
            "events" : [ {
              "code" : "search",
              "name" : "点击查询刷新",
              "event" : "onQuery",
              "path" : "root-component.root-layout.query-scheme-section.query-scheme-1",
              "params" : [ {
                "code" : "momWarehouseId",
                "name" : "仓库id",
                "value" : "{UISTATE~/#{root-component}/momWarehouseId}"
              }, {
                "code" : "momReservoirAreaId",
                "name" : "库区id",
                "value" : "{UISTATE~/#{root-component}/momReservoirAreaId}"
              } ],
              "type" : "controlEvent"
            } ],
            "commands" : [ {
              "code" : "load",
              "name" : "加载数据",
              "command" : "Filter1",
              "path" : "root-viewmodel.Filter1",
              "componentId" : "root-component"
            }, {
              "code" : "load1",
              "name" : "load1",
              "command" : "rootviewmodelLoad1",
              "path" : "root-viewmodel.rootviewmodelLoad1",
              "componentId" : "root-component"
            }, {
              "code" : "load2",
              "name" : "1oad2",
              "command" : "rootviewmodelLoad2",
              "path" : "root-viewmodel.rootviewmodelLoad2",
              "componentId" : "root-component"
            } ],
            "states" : [ {
              "code" : "momwarehouseId",
              "name" : "接收的仓库id",
              "state" : "momWarehouseId",
              "path" : "root-viewmodel.momWarehouseId"
            }, {
              "code" : "momReservoirAreaId",
              "name" : "接收的库区id",
              "state" : "momReservoirAreaId",
              "path" : "root-viewmodel.momReservoirAreaId"
            } ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_2057",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhjgl-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}