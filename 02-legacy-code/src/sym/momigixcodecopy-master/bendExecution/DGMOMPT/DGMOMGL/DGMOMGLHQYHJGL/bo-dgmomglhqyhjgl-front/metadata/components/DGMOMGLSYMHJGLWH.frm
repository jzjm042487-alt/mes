{
  "Header" : {
    "Code" : "DGMOMGLSYMHJGLWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
    "CertId" : null,
    "Name" : "烘机管理维护",
    "FileName" : "DGMOMGLSYMHJGLWH.frm",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "80de8a98-3f3a-4329-8431-19dfacf07ce0",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c9ea9e56-0264-4119-940d-45f7a3e54412",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
      "Code" : "DGMOMGLSYMHJGLWH.frm",
      "Name" : "DGMOMGLSYMHJGLWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "80de8a98-3f3a-4329-8431-19dfacf07ce0",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMHJGLWH",
        "code" : "DGMOMGLSYMHJGLWH",
        "name" : "烘机管理维护",
        "caption" : "烘机管理维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-03T03:32:03.680Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "e0f177da-58f2-4223-a743-f98e9c3e5ecf",
          "eapiCode" : "DGMOMGLSYMHJGLWH_frm",
          "eapiName" : "烘机管理维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "name" : "烘机管理维护_frm",
          "id" : "d1d3ccd7-ee91-4898-a77e-4bb6b5f25b32",
          "variables" : [ ],
          "entities" : [ {
            "name" : "烘机管理",
            "id" : "04cf039b-ae1f-4bac-ac50-f96c088a8cca",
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
                "id" : "f4b9b502-da95-4134-a891-c2c1d8befab5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "f4b9b502-da95-4134-a891-c2c1d8befab5",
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
                "id" : "42b0967d-73f6-4b7f-932f-93cf4ecc29b3",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "42b0967d-73f6-4b7f-932f-93cf4ecc29b3",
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
                "id" : "e2a9d320-c208-4b52-8f00-4d2823c85063",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDryingMachineNumber",
                "label" : "momDryingMachineNumber",
                "originalId" : "e2a9d320-c208-4b52-8f00-4d2823c85063",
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
                "id" : "ecd0a76e-6031-403e-98ac-46013d067e34",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDryingMachineName",
                "label" : "momDryingMachineName",
                "originalId" : "ecd0a76e-6031-403e-98ac-46013d067e34",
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
                "id" : "f3bf5aed-7ee7-4104-a05a-71ea436ff1f7",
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
                "originalId" : "f3bf5aed-7ee7-4104-a05a-71ea436ff1f7",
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
                "name" : "烘机状态（0：空闲中 1：烘焙中 2：保温中 3：维修中）",
                "id" : "dac6219e-29ce-49bf-864d-277506682bc0",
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
                "originalId" : "dac6219e-29ce-49bf-864d-277506682bc0",
                "code" : "MomDryingMachineStatus",
                "bindingPath" : "momDryingMachineStatus",
                "bindingField" : "momDryingMachineStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "所属仓库",
                "id" : "669e29f5-42d5-4dd3-94f2-e980f7e0ebc2",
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
                    "id" : "99efea1f-348c-4603-aa7b-4c23269af213",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "originalId" : "99efea1f-348c-4603-aa7b-4c23269af213",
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
                    "id" : "70ef0532-ac11-4e0f-b69b-d074f6c8e991",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "originalId" : "70ef0532-ac11-4e0f-b69b-d074f6c8e991",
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
                    "id" : "e68a33f2-a32f-4a25-b0ba-0e50c6dfe8f3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "originalId" : "e68a33f2-a32f-4a25-b0ba-0e50c6dfe8f3",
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
                    "id" : "da4d054c-94d1-4672-a271-3948349e74fe",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                    "label" : "momWarehouseId_MomWarehouseHead",
                    "originalId" : "da4d054c-94d1-4672-a271-3948349e74fe",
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
                    "id" : "08515b80-74b6-47df-bacd-ecdd0974be55",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                    "label" : "momWarehouseId_MomAffiliatedFactory",
                    "originalId" : "08515b80-74b6-47df-bacd-ecdd0974be55",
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
                    "id" : "03f2cd8e-184e-4bb1-8560-a2c8bfaf2594",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_Workshopld",
                    "label" : "momWarehouseId_Workshopld",
                    "originalId" : "03f2cd8e-184e-4bb1-8560-a2c8bfaf2594",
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
                    "id" : "a925c003-be64-4fcd-9423-b7fb62bdf199",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                    "label" : "momWarehouseId_MomWarehouseHead_ID",
                    "originalId" : "a925c003-be64-4fcd-9423-b7fb62bdf199",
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
                    "id" : "3fb67e5e-99ea-4620-9080-198ee7e87d38",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                    "label" : "momWarehouseId_MomWarehouseHead_Name",
                    "originalId" : "3fb67e5e-99ea-4620-9080-198ee7e87d38",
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
                    "id" : "0d0c56a9-19a4-4866-b944-7f5e0d8ec18b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                    "label" : "momWarehouseId_MomAffiliatedFactory_ID",
                    "originalId" : "0d0c56a9-19a4-4866-b944-7f5e0d8ec18b",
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
                    "id" : "d5e84d39-ee0a-4fb6-aa8c-8d1fbe4b6b55",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "label" : "momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "originalId" : "d5e84d39-ee0a-4fb6-aa8c-8d1fbe4b6b55",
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
                "originalId" : "669e29f5-42d5-4dd3-94f2-e980f7e0ebc2",
                "code" : "MomWarehouseId",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "所属库区",
                "id" : "09196425-a471-45da-bd78-c030b620fd38",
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
                    "id" : "b7d9da00-c23a-44ff-be7c-702e1711e393",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                    "label" : "momReservoirAreaId_ID",
                    "originalId" : "b7d9da00-c23a-44ff-be7c-702e1711e393",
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
                    "id" : "636966e0-e807-491e-8f4f-00c419e6cfa4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "636966e0-e807-491e-8f4f-00c419e6cfa4",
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
                    "id" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "label" : "momReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a",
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
                    "id" : "709f0513-8637-4646-9bb0-fc0a30633f0c",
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
                    "originalId" : "709f0513-8637-4646-9bb0-fc0a30633f0c",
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
                    "id" : "4dd3948d-b64b-4d47-9068-a27865ee9b43",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup",
                    "label" : "momReservoirAreaId_MomAssignmentGroup",
                    "originalId" : "4dd3948d-b64b-4d47-9068-a27865ee9b43",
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
                    "id" : "00498226-1479-4da4-9b27-b1cb3eec4e8f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName",
                    "label" : "momReservoirAreaId_MomWarehouseName",
                    "originalId" : "00498226-1479-4da4-9b27-b1cb3eec4e8f",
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
                    "id" : "436321df-0c56-4390-821a-a2b474c36613",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_Workshopld",
                    "label" : "momReservoirAreaId_Workshopld",
                    "originalId" : "436321df-0c56-4390-821a-a2b474c36613",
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
                    "id" : "f3ff1eef-1e6a-4dbd-9a8c-e3a4aa12bfda",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_ID",
                    "label" : "momReservoirAreaId_MomWarehouseName_ID",
                    "originalId" : "f3ff1eef-1e6a-4dbd-9a8c-e3a4aa12bfda",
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
                    "id" : "d3c6e4f0-bc57-45cc-99db-de0a950bd2c4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_MomWarehouseName",
                    "label" : "momReservoirAreaId_MomWarehouseName_MomWarehouseName",
                    "originalId" : "d3c6e4f0-bc57-45cc-99db-de0a950bd2c4",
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
                    "id" : "8dcba2e0-4e55-47db-a9bd-9f5ce7425d7b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_ID",
                    "label" : "momReservoirAreaId_MomAssignmentGroup_ID",
                    "originalId" : "8dcba2e0-4e55-47db-a9bd-9f5ce7425d7b",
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
                    "id" : "41c4d411-4b56-4a09-a093-334e02eb47b2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_MomTeamName",
                    "label" : "momReservoirAreaId_MomAssignmentGroup_MomTeamName",
                    "originalId" : "41c4d411-4b56-4a09-a093-334e02eb47b2",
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
                "originalId" : "09196425-a471-45da-bd78-c030b620fd38",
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
                "id" : "3ba919ce-b985-44ab-9e1d-ef4869378ef4",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "originalId" : "3ba919ce-b985-44ab-9e1d-ef4869378ef4",
                "code" : "MomNotes",
                "bindingPath" : "momNotes",
                "bindingField" : "momNotes"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "bd192f22-38e8-431b-aea7-db294eb9f1f9",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoBd19",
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
                    "id" : "bd192f22-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "bd192f22-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "bd192f22-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "bd192f22-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "bd192f22-38e8-431b-aea7-db294eb9f1f9",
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
                "id" : "53e44afa-6d0c-414c-9642-900b4cb94d87",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "53e44afa-6d0c-414c-9642-900b4cb94d87",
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
          "code" : "DGMOMGLSYMHJGLWH_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMHJGLWH_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMHJGLWH_state_machine",
          "name" : "烘机管理维护_frm",
          "uri" : "da6e8de0-4223-41bf-97e4-26f7c7fc7462",
          "code" : "DGMOMGLSYMHJGLWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "烘机管理",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMHJGLWH_state_machine",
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
            "id" : "cd8a93c6-ce3c-4623-b17c-a7bd2bf34902",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "8bc2edc4-ca41-4450-8538-5017cd818c06",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "保存点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2620a785-834d-4295-84d4-df741a27cdc5",
            "code" : "rootLoadAndAdd1afterck1",
            "name" : "LoadAndAdd1之后默认仓库1",
            "params" : [ ],
            "handlerName" : "loadAndAdd1afterck",
            "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          } ],
          "states" : [ {
            "id" : "c2879fe1-befd-4395-ab85-ebe90e88901b",
            "code" : "momWarehouseId",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "烘机管理",
          "fields" : [ {
            "type" : "Form",
            "id" : "e2a9d320-c208-4b52-8f00-4d2823c85063",
            "fieldName" : "momDryingMachineNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "ecd0a76e-6031-403e-98ac-46013d067e34",
            "fieldName" : "momDryingMachineName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "f3bf5aed-7ee7-4104-a05a-71ea436ff1f7",
            "fieldName" : "momDryingMachineType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "enumValues" : [ {
                  "name" : "常规",
                  "value" : "0"
                }, {
                  "name" : "核电",
                  "value" : "1"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "70ef0532-ac11-4e0f-b69b-d074f6c8e991",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMHJGL.momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWarehouseName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a",
            "fieldName" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMHJGL.momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "displayName" : "库区帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momReservoirAreaName",
                "displayType" : "List",
                "mapFields" : "{'id':'momReservoirAreaId.momReservoirAreaId','momReservoirAreaName':'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName'}",
                "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132"
              },
              "name" : "库区名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "3ba919ce-b985-44ab-9e1d-ef4869378ef4",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "d43c84d4-0b5b-4cf7-9513-0908263f8a47",
            "code" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
            "name" : "库区名称帮助前事件",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            } ],
            "handlerName" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
            "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "29e88a5d-9fcf-43c1-bf06-4e8fe4c4cff5",
            "code" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging",
            "name" : "仓库名称绑定字段值变化前事件",
            "params" : [ {
              "name" : "value",
              "shownName" : "value",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging",
            "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
            "isInvalid" : true,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘机管理维护'}}</h4>"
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
                    "click" : "rootviewmodeltoolBarItemClick1",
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
            "enableAccordion" : false,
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
                "id" : "momDryingMachineNumber_e2a9d320_qfvq",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "烘机编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineNumber",
                  "field" : "e2a9d320-c208-4b52-8f00-4d2823c85063",
                  "fullPath" : "MomDryingMachineNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momDryingMachineNumber",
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
                "id" : "momDryingMachineName_ecd0a76e_82r8",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "烘机名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineName",
                  "field" : "ecd0a76e-6031-403e-98ac-46013d067e34",
                  "fullPath" : "MomDryingMachineName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momDryingMachineName",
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
                "id" : "momDryingMachineType_f3bf5aed_65zo",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "烘机类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDryingMachineType",
                  "field" : "f3bf5aed-7ee7-4104-a05a-71ea436ff1f7",
                  "fullPath" : "MomDryingMachineType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "常规",
                  "value" : "0"
                }, {
                  "name" : "核电",
                  "value" : "1"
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
                "path" : "momDryingMachineType",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change"
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7",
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
                  "field" : "70ef0532-ac11-4e0f-b69b-d074f6c8e991",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMHJGL.momWarehouseId_MomWarehouseId_MomWarehouseName",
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
                "mapFields" : "{'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'}",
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
                "path" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "库区名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a",
                  "fullPath" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName"
                },
                "readonly" : {
                  "type" : "Expression",
                  "expressionId" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a_readonly"
                },
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMHJGL.momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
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
                "mapFields" : "{'id':'momReservoirAreaId.momReservoirAreaId','momReservoirAreaName':'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 99,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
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
                "beforeShow" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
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
                "path" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momNotes_3ba919ce_g90y",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "3ba919ce-b985-44ab-9e1d-ef4869378ef4",
                  "fullPath" : "MomNotes"
                },
                "placeHolder" : "",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momNotes",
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
            "host" : "cd8a93c6-ce3c-4623-b17c-a7bd2bf34902",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "name" : "DGMOMGLSYMHJGLWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "d43c84d4-0b5b-4cf7-9513-0908263f8a47",
            "handler" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking"
          }, {
            "host" : "29e88a5d-9fcf-43c1-bf06-4e8fe4c4cff5",
            "handler" : "momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging"
          }, {
            "host" : "8bc2edc4-ca41-4450-8538-5017cd818c06",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "2620a785-834d-4295-84d4-df741a27cdc5",
            "handler" : "loadAndAdd1afterck"
          } ],
          "code" : "DGMOMGLSYMHJGLWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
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
          "fieldId" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a",
          "expression" : [ {
            "id" : "617e77b3-6f04-4dde-b456-4ac1f472bc5a_readonly",
            "type" : "readonly",
            "value" : "{\"expr\":\"DGMOMGLSYMHJGL.momWarehouseId.momWarehouseId=='' || DGMOMGLSYMHJGL.momWarehouseId.momWarehouseId==null\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "80de8a98-3f3a-4329-8431-19dfacf07ce0",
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
                "id" : "8bc2edc4-ca41-4450-8538-5017cd818c06",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "保存点击事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
                "label" : "DGMOMGLSYMHJGLWH_frm_Controller",
                "name" : "烘机管理维护_frm_Controller"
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
            "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0",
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
                "id" : "d43c84d4-0b5b-4cf7-9513-0908263f8a47",
                "label" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
                "name" : "库区名称帮助前事件",
                "handlerName" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "id",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
                "label" : "DGMOMGLSYMHJGLWH_frm_Controller",
                "name" : "烘机管理维护_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "d43c84d4-0b5b-4cf7-9513-0908263f8a47",
                "label" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
                "name" : "库区名称帮助前事件",
                "handlerName" : "momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "id",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "66cd6398-949f-4c99-80ec-99c7f7b32376",
                "label" : "DGMOMGLSYMHJGLWH_frm_Controller",
                "name" : "烘机管理维护_frm_Controller"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}