{
  "Header" : {
    "Code" : "InventoryQuery",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
    "CertId" : null,
    "Name" : "库存查询",
    "FileName" : "InventoryQuery.frm",
    "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "62aab592-27c6-4761-8798-30a276ca12a8",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "9bb9bed6-4028-4217-b286-cb6aa339cb09",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
      "Code" : "InventoryQuery.frm",
      "Name" : "InventoryQuery.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "62aab592-27c6-4761-8798-30a276ca12a8",
    "Contents" : {
      "module" : {
        "id" : "InventoryQuery",
        "code" : "InventoryQuery",
        "name" : "库存查询",
        "caption" : "库存查询",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-09-13T02:44:22.989Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "dd351431-ffe8-411c-a033-8727b6a9d55c",
          "eapiCode" : "InventoryDetails",
          "eapiName" : "库存明细vo",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "entities" : [ {
            "code" : "DGMOMGLLJJCKGLKCMX",
            "name" : "库存明细",
            "id" : "1a536ef1-4e91-4263-940b-672f1faa28d6",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "name" : "主键",
                "id" : "7b063135-21fd-4463-aada-6e762c479b10",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "7b063135-21fd-4463-aada-6e762c479b10"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "defaultValue" : "",
                "readonly" : false,
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "name" : "版本",
                "id" : "974278b3-47c3-45f4-a567-cbd01a15e75c",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "974278b3-47c3-45f4-a567-cbd01a15e75c"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "name" : "数据新增和更新的人和时间",
                "id" : "c63cd4ed-75d5-41a1-8a7d-5a8b1a0082f8",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoC63C",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy",
                    "name" : "创建人",
                    "id" : "c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn",
                    "name" : "创建时间",
                    "id" : "c63cd4ed-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy",
                    "name" : "最后修改人",
                    "id" : "c63cd4ed-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "c63cd4ed-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "c63cd4ed-75d5-41a1-8a7d-5a8b1a0082f8"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "code" : "MomlsAbandon",
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "af5770d8-1bd6-4434-9259-46b8ce248d57",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "originalId" : "af5770d8-1bd6-4434-9259-46b8ce248d57"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState",
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "724dc64d-b099-4f8a-83c3-c1460a401e5f",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "724dc64d-b099-4f8a-83c3-c1460a401e5f"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld",
                "code" : "Workshopld",
                "name" : "数据所属车间",
                "id" : "402629e7-a95e-4729-bb59-27b9f521a590",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Workshopld",
                "label" : "workshopld",
                "originalId" : "402629e7-a95e-4729-bb59-27b9f521a590"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "name" : "仓库id",
                "id" : "a56e5ce9-6c6c-473c-9c25-89a1287142eb",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "code" : "MomWarehouseId",
                    "name" : "仓库id",
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "label" : "momWarehouseId",
                    "originalId" : "f990b703-8368-4675-a009-c1c9e052174e"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "name" : "仓库名称",
                    "id" : "e07f72d0-cc03-494e-8739-d5c724a222ba",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                    "label" : "momWarehouse_MomWarehouseName",
                    "originalId" : "e07f72d0-cc03-494e-8739-d5c724a222ba"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "name" : "仓库编码",
                    "id" : "6a96a972-9d25-4c4d-8650-5837817bffb9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                    "label" : "momWarehouse_MomWarehouseCode",
                    "originalId" : "6a96a972-9d25-4c4d-8650-5837817bffb9"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "name" : "仓库负责人",
                    "id" : "146933a0-df72-408b-9bed-9901e249cd04",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                    "label" : "momWarehouse_MomWarehouseHead",
                    "originalId" : "146933a0-df72-408b-9bed-9901e249cd04"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momWarehouseId_MomWarehouse_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "name" : "所属工厂",
                    "id" : "0499a807-ebb4-4462-8345-e8f6fdc67de0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                    "label" : "momWarehouse_MomAffiliatedFactory",
                    "originalId" : "0499a807-ebb4-4462-8345-e8f6fdc67de0"
                  } ],
                  "primary" : "momWarehouseId",
                  "name" : "DGMOMGLLJJCKGLCKXXF990",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "originalId" : "a56e5ce9-6c6c-473c-9c25-89a1287142eb"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momReservoirAreaId",
                "bindingPath" : "momReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "name" : "库区id",
                "id" : "e504def8-0aa7-434e-9f3a-b3a0c68a1192",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "name" : "库区id",
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "label" : "momReservoirAreaId",
                    "originalId" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "name" : "库区编码",
                    "id" : "b526ec84-0079-4f61-aea2-4316f2cd738f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaCode",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "originalId" : "b526ec84-0079-4f61-aea2-4316f2cd738f"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "name" : "库区名称",
                    "id" : "568360d1-855f-4ebb-a70a-e8d46cf289c5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "originalId" : "568360d1-855f-4ebb-a70a-e8d46cf289c5"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaType",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "name" : "库区类型",
                    "id" : "1961cecc-1679-4704-9846-6f20c225b18e",
                    "type" : {
                      "$type" : "EnumType",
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
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaType",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "originalId" : "1961cecc-1679-4704-9846-6f20c225b18e"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "name" : "DGMOMGLLJJCKGLKQXX927b",
                  "displayName" : "库区信息"
                },
                "path" : "MomReservoirAreaId",
                "label" : "momReservoirAreaId",
                "originalId" : "e504def8-0aa7-434e-9f3a-b3a0c68a1192"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momMaterialId",
                "bindingPath" : "momMaterialId",
                "code" : "MomMaterialId",
                "name" : "物料信息id",
                "id" : "4050d4ff-26b0-455e-ba8f-3c6a4af9828a",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId.momMaterialId",
                    "code" : "MomMaterialId",
                    "name" : "物料信息id",
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId",
                    "label" : "momMaterialId",
                    "originalId" : "cc90cf0f-3662-484b-b794-ff9677b15c8e"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "name" : "物料编码",
                    "id" : "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                    "label" : "momMaterialId_MomMaterialCode",
                    "originalId" : "42edc6ae-5134-4afe-a4a6-b5466e4e6439"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                    "code" : "MomMaterialName",
                    "name" : "物料名称",
                    "id" : "61c59b86-4912-456c-ac41-61c26e946059",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                    "label" : "momMaterialId_MomMaterialName",
                    "originalId" : "61c59b86-4912-456c-ac41-61c26e946059"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                    "code" : "MomSpecifications",
                    "name" : "规格",
                    "id" : "513b777d-2832-4dd8-a701-c1c4b533665f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                    "label" : "momMaterialId_MomSpecifications",
                    "originalId" : "513b777d-2832-4dd8-a701-c1c4b533665f"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                    "code" : "MomMark",
                    "name" : "牌号",
                    "id" : "ced8307f-ba02-4cee-998f-3adc70665428",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMark",
                    "label" : "momMaterialId_MomMark",
                    "originalId" : "ced8307f-ba02-4cee-998f-3adc70665428"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "name" : "有效期",
                    "id" : "89f85fe7-a067-4a47-bda8-f620f263aa0e",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                    "label" : "momMaterialId_MomPeriodValidity",
                    "originalId" : "89f85fe7-a067-4a47-bda8-f620f263aa0e"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                    "code" : "MomUnit",
                    "name" : "单位",
                    "id" : "0b15c793-b999-43e2-8fb0-8a98112f3b72",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUnit",
                    "label" : "momMaterialId_MomUnit",
                    "originalId" : "0b15c793-b999-43e2-8fb0-8a98112f3b72"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomQuantity",
                    "code" : "MomQuantity",
                    "name" : "数量",
                    "id" : "28e03313-3bea-43b9-9053-bd9fe3770127",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomQuantity",
                    "label" : "momMaterialId_MomQuantity",
                    "originalId" : "28e03313-3bea-43b9-9053-bd9fe3770127"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime",
                    "name" : "超期时间",
                    "id" : "ae0d14dd-62df-4b76-abfc-e6fffcb13246",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                    "label" : "momMaterialId_MomOverdueTime",
                    "originalId" : "ae0d14dd-62df-4b76-abfc-e6fffcb13246"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momMaterialId.momMaterialId_MomJobNumber",
                    "code" : "MomJobNumber",
                    "name" : "工号",
                    "id" : "0758ac98-66d7-4d9a-b440-29fe3478b4cb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomJobNumber",
                    "label" : "momMaterialId_MomJobNumber",
                    "originalId" : "0758ac98-66d7-4d9a-b440-29fe3478b4cb"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "name" : "检验编码",
                    "id" : "accd3035-fbe4-4658-97b0-9fc1609786f2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                    "label" : "momMaterialId_MomInspectionCode",
                    "originalId" : "accd3035-fbe4-4658-97b0-9fc1609786f2"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime",
                    "name" : "发放时间",
                    "id" : "15f1a064-5e80-4cf0-a0d9-420775479b50",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                    "label" : "momMaterialId_MomDistributionTime",
                    "originalId" : "15f1a064-5e80-4cf0-a0d9-420775479b50"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit",
                    "name" : "库存上限",
                    "id" : "870fc968-4a80-46d5-9478-373d4c097d9e",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                    "label" : "momMaterialId_MomInventoryUpperLimit",
                    "originalId" : "870fc968-4a80-46d5-9478-373d4c097d9e"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit",
                    "name" : "库存下限",
                    "id" : "c602c934-aa83-4beb-be5d-7eddf24e4389",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                    "label" : "momMaterialId_MomInventoryLowerLimit",
                    "originalId" : "c602c934-aa83-4beb-be5d-7eddf24e4389"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTime",
                    "code" : "MomStandardBakingTime",
                    "name" : "标准烘焙时间",
                    "id" : "5098bd19-6472-407b-8bd9-92cdf54794a2",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                    "label" : "momMaterialId_MomStandardBakingTime",
                    "originalId" : "5098bd19-6472-407b-8bd9-92cdf54794a2"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeUpperLimit",
                    "code" : "MomBakingTimeUpperLimit",
                    "name" : "烘焙时间上限",
                    "id" : "fcbaf038-59e1-43cb-87e6-766d1b7fd403",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                    "label" : "momMaterialId_MomBakingTimeUpperLimit",
                    "originalId" : "fcbaf038-59e1-43cb-87e6-766d1b7fd403"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeLowerLimit",
                    "code" : "MomBakingTimeLowerLimit",
                    "name" : "烘焙时间下限",
                    "id" : "c0d8dece-c676-4ca9-8930-d1d5bf69d38c",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                    "label" : "momMaterialId_MomBakingTimeLowerLimit",
                    "originalId" : "c0d8dece-c676-4ca9-8930-d1d5bf69d38c"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTemp",
                    "code" : "MomStandardBakingTemp",
                    "name" : "标准烘焙温度",
                    "id" : "51eae341-d8d9-48ba-92d3-603b43c01bad",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                    "label" : "momMaterialId_MomStandardBakingTemp",
                    "originalId" : "51eae341-d8d9-48ba-92d3-603b43c01bad"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUpperLimitOfBakingTemp",
                    "code" : "MomUpperLimitOfBakingTemp",
                    "name" : "烘焙温度上限",
                    "id" : "f1c4cf3d-d307-4633-bc81-3ed311f14c12",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                    "label" : "momMaterialId_MomUpperLimitOfBakingTemp",
                    "originalId" : "f1c4cf3d-d307-4633-bc81-3ed311f14c12"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomLowerLimitOfBakingTemp",
                    "code" : "MomLowerLimitOfBakingTemp",
                    "name" : "烘焙温度下限",
                    "id" : "067d4387-784c-4673-991e-1dd49f763de6",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                    "label" : "momMaterialId_MomLowerLimitOfBakingTemp",
                    "originalId" : "067d4387-784c-4673-991e-1dd49f763de6"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomRegularMaximumBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomRegularMaximumBakingTimes",
                    "code" : "MomRegularMaximumBakingTimes",
                    "name" : "常规最大烘焙次数",
                    "id" : "d4f33f10-446d-427a-9fa7-3162cfb7075d",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                    "label" : "momMaterialId_MomRegularMaximumBakingTimes",
                    "originalId" : "d4f33f10-446d-427a-9fa7-3162cfb7075d"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsNuclearPower",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsNuclearPower",
                    "code" : "MomIsNuclearPower",
                    "name" : "是否核电",
                    "id" : "813a9ccf-2c60-493e-bdc3-d68c46a1b67c",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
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
                    "path" : "MomMaterialId.MomMaterialId_MomIsNuclearPower",
                    "label" : "momMaterialId_MomIsNuclearPower",
                    "originalId" : "813a9ccf-2c60-493e-bdc3-d68c46a1b67c"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "code" : "MomNuclearPowerMaxBakingTimes",
                    "name" : "核电最大烘焙次数",
                    "id" : "58fcaa25-33a3-440b-9eef-be765c879911",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "label" : "momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "originalId" : "58fcaa25-33a3-440b-9eef-be765c879911"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomOutboundTimeLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOutboundTimeLimit",
                    "code" : "MomOutboundTimeLimit",
                    "name" : "出库时长限制",
                    "id" : "bdbc132f-4373-49b0-ba13-ed59a223c847",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                    "label" : "momMaterialId_MomOutboundTimeLimit",
                    "originalId" : "bdbc132f-4373-49b0-ba13-ed59a223c847"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse",
                    "name" : "是否专用",
                    "id" : "8db82204-e931-44fa-a418-a35e652983f6",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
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
                    "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                    "label" : "momMaterialId_MomIsSpecialUse",
                    "originalId" : "8db82204-e931-44fa-a418-a35e652983f6"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "bindingField" : "momMaterialId_MomMaterialId_MomNotes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNotes",
                    "code" : "MomNotes",
                    "name" : "备注",
                    "id" : "c93337f5-d575-4eb9-af85-f631dc7346ab",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNotes",
                    "label" : "momMaterialId_MomNotes",
                    "originalId" : "c93337f5-d575-4eb9-af85-f631dc7346ab"
                  } ],
                  "primary" : "momMaterialId",
                  "name" : "DGMOMGLLJJCKGLJCSJWHCC90",
                  "displayName" : "基础数据维护"
                },
                "path" : "MomMaterialId",
                "label" : "momMaterialId",
                "originalId" : "4050d4ff-26b0-455e-ba8f-3c6a4af9828a"
              }, {
                "$type" : "ComplexField",
                "name" : "货位id",
                "id" : "ab20eab6-309d-4d08-a49b-4e97af56b6c6",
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
                    "name" : "货位id",
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocationId",
                    "label" : "momGoodsAllocationId",
                    "originalId" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "code" : "MomGoodsAllocationId",
                    "bindingField" : "momGoodsAllocationId",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocationId"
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
                    "id" : "aa044b07-dfe1-4606-8a1e-c529a0d95ddc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "aa044b07-dfe1-4606-8a1e-c529a0d95ddc",
                    "code" : "MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation"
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
                    "id" : "630b0ebf-c48b-48ab-a8e0-a088673556b3",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomNotes",
                    "label" : "momGoodsAllocation_MomNotes",
                    "originalId" : "630b0ebf-c48b-48ab-a8e0-a088673556b3",
                    "code" : "MomNotes",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomNotes",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomNotes"
                  } ],
                  "entities" : [ ],
                  "primary" : "momGoodsAllocationId",
                  "name" : "DGMOMGLLJJCKGLHWXX8b5b",
                  "displayName" : "货位信息"
                },
                "path" : "MomGoodsAllocationId",
                "label" : "momGoodsAllocationId",
                "originalId" : "ab20eab6-309d-4d08-a49b-4e97af56b6c6",
                "code" : "MomGoodsAllocationId",
                "bindingField" : "momGoodsAllocationId",
                "bindingPath" : "momGoodsAllocationId"
              }, {
                "$type" : "ComplexField",
                "name" : "出入库明细id",
                "id" : "e5e219f0-1c70-49d5-9c6d-5e91349d6f37",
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
                    "name" : "出入库明细id",
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                    "label" : "momlnOrOutBoundId",
                    "originalId" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "code" : "MomlnOrOutBoundId",
                    "bindingField" : "momlnOrOutBoundId",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundId"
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
                    "id" : "53f13d06-8de0-4b91-9c2c-53049d1bd2c3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "53f13d06-8de0-4b91-9c2c-53049d1bd2c3",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialCode"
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
                    "id" : "8b541035-014c-473d-9f07-67db5ba70b23",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "8b541035-014c-473d-9f07-67db5ba70b23",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialName"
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
                    "id" : "c5e0dd39-ed08-4935-af18-e74ed2e0b79f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "c5e0dd39-ed08-4935-af18-e74ed2e0b79f",
                    "code" : "MomMark(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMark"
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
                    "id" : "05bb9182-c642-4ca5-a424-6f14d67371e9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "05bb9182-c642-4ca5-a424-6f14d67371e9",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomSpecifications"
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
                    "id" : "ee09adb5-ebf5-459c-8b50-ec23fe78f0af",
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
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "originalId" : "ee09adb5-ebf5-459c-8b50-ec23fe78f0af",
                    "code" : "MomIsSpecialUse(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse"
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
                    "id" : "cff93934-439f-427b-ae6b-b46e1a1e4345",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "cff93934-439f-427b-ae6b-b46e1a1e4345",
                    "code" : "MomUnit(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit"
                  } ],
                  "entities" : [ ],
                  "primary" : "momlnOrOutBoundId",
                  "name" : "DGMOMGLLJJCKGLSLCRKCf0d",
                  "displayName" : "申领出入库信息"
                },
                "path" : "MomlnOrOutBoundId",
                "label" : "momlnOrOutBoundId",
                "originalId" : "e5e219f0-1c70-49d5-9c6d-5e91349d6f37",
                "code" : "MomlnOrOutBoundId",
                "bindingField" : "momlnOrOutBoundId",
                "bindingPath" : "momlnOrOutBoundId"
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
                "id" : "527bb0e3-f3a2-4195-ada7-a7c58c2a632b",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomAvailableStock",
                "label" : "momAvailableStock",
                "originalId" : "527bb0e3-f3a2-4195-ada7-a7c58c2a632b",
                "code" : "MomAvailableStock",
                "bindingField" : "momAvailableStock",
                "bindingPath" : "momAvailableStock"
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
                "id" : "bd059468-9a74-4c8c-a895-dbdd44fac125",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomOutBoundQuantity",
                "label" : "momOutBoundQuantity",
                "originalId" : "bd059468-9a74-4c8c-a895-dbdd44fac125",
                "code" : "MomOutBoundQuantity",
                "bindingField" : "momOutBoundQuantity",
                "bindingPath" : "momOutBoundQuantity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "实物库存",
                "id" : "d750876f-b22f-430b-b684-a02b2ee4d088",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPhysicallnventory",
                "label" : "momPhysicallnventory",
                "originalId" : "d750876f-b22f-430b-b684-a02b2ee4d088",
                "code" : "MomPhysicallnventory",
                "bindingField" : "momPhysicallnventory",
                "bindingPath" : "momPhysicallnventory"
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
                "id" : "13236861-f55d-463c-ad6e-41285643422d",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomCollectibleQuantity",
                "label" : "momCollectibleQuantity",
                "originalId" : "13236861-f55d-463c-ad6e-41285643422d",
                "code" : "MomCollectibleQuantity",
                "bindingField" : "momCollectibleQuantity",
                "bindingPath" : "momCollectibleQuantity"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "MomStartBakingTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "aedef0aa-2c06-43b4-9713-dd663666cb0d",
                "label" : "momStartBakingTime",
                "code" : "MomStartBakingTime",
                "originalId" : "aedef0aa-2c06-43b4-9713-dd663666cb0d",
                "bindingPath" : "momStartBakingTime",
                "bindingField" : "momStartBakingTime",
                "name" : "开始烘焙时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "MomEndBakingTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "8181ee9c-247e-4934-adc6-26bb5df561aa",
                "label" : "momEndBakingTime",
                "code" : "MomEndBakingTime",
                "originalId" : "8181ee9c-247e-4934-adc6-26bb5df561aa",
                "bindingPath" : "momEndBakingTime",
                "bindingField" : "momEndBakingTime",
                "name" : "完成烘焙时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MomInspectionCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "id" : "40361899-eaa2-4727-acc1-8c1f42b7d136",
                "label" : "momInspectionCode",
                "code" : "MomInspectionCode",
                "originalId" : "40361899-eaa2-4727-acc1-8c1f42b7d136",
                "bindingPath" : "momInspectionCode",
                "bindingField" : "momInspectionCode",
                "name" : "检验编码"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "MomPeriodValidity",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "aa01fe08-d610-40df-9c14-c85eb429f46b",
                "label" : "momPeriodValidity",
                "code" : "MomPeriodValidity",
                "originalId" : "aa01fe08-d610-40df-9c14-c85eb429f46b",
                "bindingPath" : "momPeriodValidity",
                "bindingField" : "momPeriodValidity",
                "name" : "有效期"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMWAREHOUSENAME",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "05b0498a-d39d-48ef-ab1b-00b8bee09598",
                "label" : "momwarehousename",
                "code" : "MOMWAREHOUSENAME",
                "originalId" : "05b0498a-d39d-48ef-ab1b-00b8bee09598",
                "bindingPath" : "momwarehousename",
                "bindingField" : "momwarehousename",
                "name" : "仓库名称"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMMATERIALNAME",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "f54a4350-1a4b-4fb0-911d-48494d26c1c0",
                "label" : "mommaterialname",
                "code" : "MOMMATERIALNAME",
                "originalId" : "f54a4350-1a4b-4fb0-911d-48494d26c1c0",
                "bindingPath" : "mommaterialname",
                "bindingField" : "mommaterialname",
                "name" : "物料名称"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMMATERIALCODE",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "d81fd75a-4245-4d35-96d1-cab44f323d9b",
                "label" : "mommaterialcode",
                "code" : "MOMMATERIALCODE",
                "originalId" : "d81fd75a-4245-4d35-96d1-cab44f323d9b",
                "bindingPath" : "mommaterialcode",
                "bindingField" : "mommaterialcode",
                "name" : "物料编码"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMSPECIFICATIONS",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "ac2a23a2-3bf3-4fed-84a4-7615adb73312",
                "label" : "momspecifications",
                "code" : "MOMSPECIFICATIONS",
                "originalId" : "ac2a23a2-3bf3-4fed-84a4-7615adb73312",
                "bindingPath" : "momspecifications",
                "bindingField" : "momspecifications",
                "name" : "规格"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMMARK",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "c74a4a0c-ce6e-4553-9d1e-f0e2864d60ea",
                "label" : "mommark",
                "code" : "MOMMARK",
                "originalId" : "c74a4a0c-ce6e-4553-9d1e-f0e2864d60ea",
                "bindingPath" : "mommark",
                "bindingField" : "mommark",
                "name" : "牌号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMISSPECIALUSE",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "25607328-6294-4733-ac6b-c9d1dba6379c",
                "label" : "momisspecialuse",
                "code" : "MOMISSPECIALUSE",
                "originalId" : "25607328-6294-4733-ac6b-c9d1dba6379c",
                "bindingPath" : "momisspecialuse",
                "bindingField" : "momisspecialuse",
                "name" : "是否专用"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "path" : "MOMUNIT",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "2e50a0f0-e020-42c4-aa3f-36c4bc80a96e",
                "label" : "momunit",
                "code" : "MOMUNIT",
                "originalId" : "2e50a0f0-e020-42c4-aa3f-36c4bc80a96e",
                "bindingPath" : "momunit",
                "bindingField" : "momunit",
                "name" : "单位"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLLJJCKGLKCMX",
              "displayName" : "库存明细"
            },
            "label" : "dgmomglljjckglkcmxs"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/InventoryDetails",
          "sourceType" : "vo",
          "code" : "InventoryDetails",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "库存明细vo",
          "id" : "8b0b024e-b992-42ff-8652-57a73513db24"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "InventoryQuery_state_machine",
          "name" : "库存查询_frm",
          "uri" : "4384fd51-f35d-4412-b2bb-0b33985a39fe",
          "code" : "InventoryQuery_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "库存明细",
          "fields" : [ ],
          "stateMachine" : "InventoryQuery_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Load",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : ""
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : ""
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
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
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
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
          "name" : "库存明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "527bb0e3-f3a2-4195-ada7-a7c58c2a632b",
            "fieldName" : "momAvailableStock",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "bd059468-9a74-4c8c-a895-dbdd44fac125",
            "fieldName" : "momOutBoundQuantity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d750876f-b22f-430b-b684-a02b2ee4d088",
            "fieldName" : "momPhysicallnventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "13236861-f55d-463c-ad6e-41285643422d",
            "fieldName" : "momCollectibleQuantity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "05b0498a-d39d-48ef-ab1b-00b8bee09598",
            "fieldName" : "momwarehousename",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "f54a4350-1a4b-4fb0-911d-48494d26c1c0",
            "fieldName" : "mommaterialname",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d81fd75a-4245-4d35-96d1-cab44f323d9b",
            "fieldName" : "mommaterialcode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ac2a23a2-3bf3-4fed-84a4-7615adb73312",
            "fieldName" : "momspecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "c74a4a0c-ce6e-4553-9d1e-f0e2864d60ea",
            "fieldName" : "mommark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "25607328-6294-4733-ac6b-c9d1dba6379c",
            "fieldName" : "momisspecialuse",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2e50a0f0-e020-42c4-aa3f-36c4bc80a96e",
            "fieldName" : "momunit",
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
              "value" : "Filter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "root-component"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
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
                "appearance" : null,
                "fieldConfigs" : [ {
                  "id" : "7b063135-21fd-4463-aada-6e762c479b10",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "7b063135-21fd-4463-aada-6e762c479b10",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "974278b3-47c3-45f4-a567-cbd01a15e75c",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "974278b3-47c3-45f4-a567-cbd01a15e75c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                  "labelCode" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                  "code" : "MomlnOrOutBoundId",
                  "name" : "出入库明细id",
                  "control" : {
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c63cd4ed-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "c63cd4ed-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "c63cd4ed-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "c63cd4ed-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c63cd4ed-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "c63cd4ed-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "af5770d8-1bd6-4434-9259-46b8ce248d57",
                  "labelCode" : "MomlsAbandon",
                  "code" : "MomlsAbandon",
                  "name" : "是否弃用(0:否，1: 是)",
                  "control" : {
                    "id" : "af5770d8-1bd6-4434-9259-46b8ce248d57",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "724dc64d-b099-4f8a-83c3-c1460a401e5f",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "724dc64d-b099-4f8a-83c3-c1460a401e5f",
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
                  "id" : "402629e7-a95e-4729-bb59-27b9f521a590",
                  "labelCode" : "Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "402629e7-a95e-4729-bb59-27b9f521a590",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                  "labelCode" : "MomWarehouseId.MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "仓库id",
                  "control" : {
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e07f72d0-cc03-494e-8739-d5c724a222ba",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "e07f72d0-cc03-494e-8739-d5c724a222ba",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6a96a972-9d25-4c4d-8650-5837817bffb9",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "6a96a972-9d25-4c4d-8650-5837817bffb9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "146933a0-df72-408b-9bed-9901e249cd04",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "146933a0-df72-408b-9bed-9901e249cd04",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0499a807-ebb4-4462-8345-e8f6fdc67de0",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "0499a807-ebb4-4462-8345-e8f6fdc67de0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                  "labelCode" : "MomReservoirAreaId.MomReservoirAreaId",
                  "code" : "MomReservoirAreaId",
                  "name" : "库区id",
                  "control" : {
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b526ec84-0079-4f61-aea2-4316f2cd738f",
                  "labelCode" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "b526ec84-0079-4f61-aea2-4316f2cd738f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "568360d1-855f-4ebb-a70a-e8d46cf289c5",
                  "labelCode" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "568360d1-855f-4ebb-a70a-e8d46cf289c5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1961cecc-1679-4704-9846-6f20c225b18e",
                  "labelCode" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaType",
                  "code" : "MomReservoirAreaType",
                  "name" : "库区类型",
                  "control" : {
                    "id" : "1961cecc-1679-4704-9846-6f20c225b18e",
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
                  "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                  "labelCode" : "MomMaterialId.MomMaterialId",
                  "code" : "MomMaterialId",
                  "name" : "物料信息id",
                  "control" : {
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "61c59b86-4912-456c-ac41-61c26e946059",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "61c59b86-4912-456c-ac41-61c26e946059",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "513b777d-2832-4dd8-a701-c1c4b533665f",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "513b777d-2832-4dd8-a701-c1c4b533665f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ced8307f-ba02-4cee-998f-3adc70665428",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "control" : {
                    "id" : "ced8307f-ba02-4cee-998f-3adc70665428",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "89f85fe7-a067-4a47-bda8-f620f263aa0e",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                  "code" : "MomPeriodValidity",
                  "name" : "有效期",
                  "control" : {
                    "id" : "89f85fe7-a067-4a47-bda8-f620f263aa0e",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "0b15c793-b999-43e2-8fb0-8a98112f3b72",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomUnit",
                  "code" : "MomUnit",
                  "name" : "单位",
                  "control" : {
                    "id" : "0b15c793-b999-43e2-8fb0-8a98112f3b72",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "28e03313-3bea-43b9-9053-bd9fe3770127",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomQuantity",
                  "code" : "MomQuantity",
                  "name" : "数量",
                  "control" : {
                    "id" : "28e03313-3bea-43b9-9053-bd9fe3770127",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "ae0d14dd-62df-4b76-abfc-e6fffcb13246",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                  "code" : "MomOverdueTime",
                  "name" : "超期时间",
                  "control" : {
                    "id" : "ae0d14dd-62df-4b76-abfc-e6fffcb13246",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "0758ac98-66d7-4d9a-b440-29fe3478b4cb",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomJobNumber",
                  "code" : "MomJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "0758ac98-66d7-4d9a-b440-29fe3478b4cb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "accd3035-fbe4-4658-97b0-9fc1609786f2",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "accd3035-fbe4-4658-97b0-9fc1609786f2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "15f1a064-5e80-4cf0-a0d9-420775479b50",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                  "code" : "MomDistributionTime",
                  "name" : "发放时间",
                  "control" : {
                    "id" : "15f1a064-5e80-4cf0-a0d9-420775479b50",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false
                  }
                }, {
                  "id" : "870fc968-4a80-46d5-9478-373d4c097d9e",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                  "code" : "MomInventoryUpperLimit",
                  "name" : "库存上限",
                  "control" : {
                    "id" : "870fc968-4a80-46d5-9478-373d4c097d9e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "c602c934-aa83-4beb-be5d-7eddf24e4389",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                  "code" : "MomInventoryLowerLimit",
                  "name" : "库存下限",
                  "control" : {
                    "id" : "c602c934-aa83-4beb-be5d-7eddf24e4389",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "5098bd19-6472-407b-8bd9-92cdf54794a2",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                  "code" : "MomStandardBakingTime",
                  "name" : "标准烘焙时间",
                  "control" : {
                    "id" : "5098bd19-6472-407b-8bd9-92cdf54794a2",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "fcbaf038-59e1-43cb-87e6-766d1b7fd403",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                  "code" : "MomBakingTimeUpperLimit",
                  "name" : "烘焙时间上限",
                  "control" : {
                    "id" : "fcbaf038-59e1-43cb-87e6-766d1b7fd403",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "c0d8dece-c676-4ca9-8930-d1d5bf69d38c",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                  "code" : "MomBakingTimeLowerLimit",
                  "name" : "烘焙时间下限",
                  "control" : {
                    "id" : "c0d8dece-c676-4ca9-8930-d1d5bf69d38c",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "51eae341-d8d9-48ba-92d3-603b43c01bad",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                  "code" : "MomStandardBakingTemp",
                  "name" : "标准烘焙温度",
                  "control" : {
                    "id" : "51eae341-d8d9-48ba-92d3-603b43c01bad",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "f1c4cf3d-d307-4633-bc81-3ed311f14c12",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                  "code" : "MomUpperLimitOfBakingTemp",
                  "name" : "烘焙温度上限",
                  "control" : {
                    "id" : "f1c4cf3d-d307-4633-bc81-3ed311f14c12",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "067d4387-784c-4673-991e-1dd49f763de6",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                  "code" : "MomLowerLimitOfBakingTemp",
                  "name" : "烘焙温度下限",
                  "control" : {
                    "id" : "067d4387-784c-4673-991e-1dd49f763de6",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "d4f33f10-446d-427a-9fa7-3162cfb7075d",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                  "code" : "MomRegularMaximumBakingTimes",
                  "name" : "常规最大烘焙次数",
                  "control" : {
                    "id" : "d4f33f10-446d-427a-9fa7-3162cfb7075d",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "813a9ccf-2c60-493e-bdc3-d68c46a1b67c",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomIsNuclearPower",
                  "code" : "MomIsNuclearPower",
                  "name" : "是否核电",
                  "control" : {
                    "id" : "813a9ccf-2c60-493e-bdc3-d68c46a1b67c",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "否",
                      "value" : "0"
                    }, {
                      "name" : "是",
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
                  "id" : "58fcaa25-33a3-440b-9eef-be765c879911",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                  "code" : "MomNuclearPowerMaxBakingTimes",
                  "name" : "核电最大烘焙次数",
                  "control" : {
                    "id" : "58fcaa25-33a3-440b-9eef-be765c879911",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "bdbc132f-4373-49b0-ba13-ed59a223c847",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                  "code" : "MomOutboundTimeLimit",
                  "name" : "出库时长限制",
                  "control" : {
                    "id" : "bdbc132f-4373-49b0-ba13-ed59a223c847",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "8db82204-e931-44fa-a418-a35e652983f6",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                  "code" : "MomIsSpecialUse",
                  "name" : "是否专用",
                  "control" : {
                    "id" : "8db82204-e931-44fa-a418-a35e652983f6",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "否",
                      "value" : "0"
                    }, {
                      "name" : "是",
                      "value" : "1"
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
                  "id" : "61c59b86-4912-456c-ac41-61c26e946059",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "61c59b86-4912-456c-ac41-61c26e946059",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ced8307f-ba02-4cee-998f-3adc70665428",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "control" : {
                    "id" : "ced8307f-ba02-4cee-998f-3adc70665428",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "513b777d-2832-4dd8-a701-c1c4b533665f",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "513b777d-2832-4dd8-a701-c1c4b533665f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e07f72d0-cc03-494e-8739-d5c724a222ba",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "e07f72d0-cc03-494e-8739-d5c724a222ba",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "InventoryQuery",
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
                "filterText" : "筛选"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'库存查询'}}</h4>"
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
                    "visible" : false,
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
                    "visible" : false,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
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
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
                    "click" : "Remove1",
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
              "dataSource" : "dgmomglljjckglkcmxs",
              "fields" : [ {
                "id" : "momwarehousename_05b0498a_3ayd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momwarehousename",
                  "field" : "05b0498a-d39d-48ef-ab1b-00b8bee09598",
                  "fullPath" : "MOMWAREHOUSENAME"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momwarehousename",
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
                "id" : "mommaterialname_f54a4350_rvaf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "mommaterialname",
                  "field" : "f54a4350-1a4b-4fb0-911d-48494d26c1c0",
                  "fullPath" : "MOMMATERIALNAME"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "mommaterialname",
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
                "id" : "mommaterialcode_d81fd75a_ibtu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "mommaterialcode",
                  "field" : "d81fd75a-4245-4d35-96d1-cab44f323d9b",
                  "fullPath" : "MOMMATERIALCODE"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "mommaterialcode",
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
                "id" : "momspecifications_ac2a23a2_45zl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momspecifications",
                  "field" : "ac2a23a2-3bf3-4fed-84a4-7615adb73312",
                  "fullPath" : "MOMSPECIFICATIONS"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momspecifications",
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
                "id" : "mommark_c74a4a0c_gcwn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "mommark",
                  "field" : "c74a4a0c-ce6e-4553-9d1e-f0e2864d60ea",
                  "fullPath" : "MOMMARK"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "mommark",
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
                "id" : "momisspecialuse_25607328_uom0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "是否专用",
                "binding" : {
                  "type" : "Form",
                  "path" : "momisspecialuse",
                  "field" : "25607328-6294-4733-ac6b-c9d1dba6379c",
                  "fullPath" : "MOMISSPECIALUSE"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momisspecialuse",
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
                "visible" : false,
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
                "id" : "momunit_2e50a0f0_mlu0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momunit",
                  "field" : "2e50a0f0-e020-42c4-aa3f-36c4bc80a96e",
                  "fullPath" : "MOMUNIT"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momunit",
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
                "id" : "momAvailableStock_527bb0e3_7ule",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "可用库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAvailableStock",
                  "field" : "527bb0e3-f3a2-4195-ada7-a7c58c2a632b",
                  "fullPath" : "MomAvailableStock"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momAvailableStock",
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
                "id" : "momOutBoundQuantity_bd059468_mc3f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "待出库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOutBoundQuantity",
                  "field" : "bd059468-9a74-4c8c-a895-dbdd44fac125",
                  "fullPath" : "MomOutBoundQuantity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momOutBoundQuantity",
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
                "id" : "momPhysicallnventory_d750876f_f0gk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPhysicallnventory",
                  "field" : "d750876f-b22f-430b-b684-a02b2ee4d088",
                  "fullPath" : "MomPhysicallnventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPhysicallnventory",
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
                "id" : "momCollectibleQuantity_13236861_0x5x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "可领用库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCollectibleQuantity",
                  "field" : "13236861-f55d-463c-ad6e-41285643422d",
                  "fullPath" : "MomCollectibleQuantity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCollectibleQuantity",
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
              "group" : [ "momMaterialId.momMaterialId_MomMaterialName", "momReservoirAreaId.momReservoirArea_MomReservoirAreaType" ],
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : true,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : "",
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
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqybb-front",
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
        "expressions" : [ ],
        "metadataId" : "62aab592-27c6-4761-8798-30a276ca12a8",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
                "label" : "Edit1",
                "name" : "在新页签中编辑数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToEdit",
                  "shownName" : "待编辑数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToView",
                  "shownName" : "待查看数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "root-component"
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
        } ]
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}