{
  "Header" : {
    "Code" : "LocationInventory",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
    "CertId" : null,
    "Name" : "货位库存",
    "FileName" : "LocationInventory.frm",
    "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "dff6ed7e-efe5-4e0f-8f4e-6f3cdd049575",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "d2e4ac78-71bc-42dc-960b-91a517df5701",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
      "Code" : "LocationInventory.frm",
      "Name" : "LocationInventory.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "dff6ed7e-efe5-4e0f-8f4e-6f3cdd049575",
    "Contents" : {
      "module" : {
        "id" : "LocationInventory",
        "code" : "LocationInventory",
        "name" : "货位库存",
        "caption" : "货位库存",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-09-13T10:16:05.684Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "79b8b6dd-6224-485e-bf3b-55ac31f667b6",
          "eapiCode" : "LocationInventory",
          "eapiName" : "货位库存",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "sourceType" : "vo",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "ID",
                "label" : "id",
                "id" : "d105c964-a117-4897-9fbd-e977d9ef59f9",
                "originalId" : "d105c964-a117-4897-9fbd-e977d9ef59f9",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键"
              }, {
                "$type" : "ComplexField",
                "path" : "MomCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.CreatedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "id" : "1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.CreatedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "id" : "1fa8d9f1-1961-459e-8e08-c613ea144d1c",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.LastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "id" : "1fa8d9f1-db7d-4441-a911-2d11ca7e8a44",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomCreateEdit.LastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "id" : "1fa8d9f1-495b-4f29-a8fa-30644dd72fe6",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo1fa8",
                  "displayName" : "更新信息"
                },
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "id" : "1fa8d9f1-b168-4ad5-9627-31b426bbc0f1",
                "originalId" : "1fa8d9f1-b168-4ad5-9627-31b426bbc0f1",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomlsAbandon",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "id" : "a2096715-5091-4b1c-b0df-fcd1d3aa6f89",
                "originalId" : "a2096715-5091-4b1c-b0df-fcd1d3aa6f89",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "name" : "是否弃用(0:否，1: 是)"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "MomDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "code" : "MomDataState",
                "label" : "momDataState",
                "id" : "4ad8a3dc-2360-45c2-b6d4-3c8a08123e61",
                "originalId" : "4ad8a3dc-2360-45c2-b6d4-3c8a08123e61",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "path" : "Workshopld",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "code" : "Workshopld",
                "label" : "workshopld",
                "id" : "420cb852-4799-4aac-aab4-e4d7a88e2d53",
                "originalId" : "420cb852-4799-4aac-aab4-e4d7a88e2d53",
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld",
                "name" : "数据所属车间"
              }, {
                "$type" : "ComplexField",
                "path" : "MomWarehouseId",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseId",
                    "label" : "momWarehouseId",
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "originalId" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "name" : "仓库id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseName",
                    "label" : "momWarehouse_MomWarehouseName",
                    "id" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                    "originalId" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseCode",
                    "label" : "momWarehouse_MomWarehouseCode",
                    "id" : "f9b26150-5819-434d-8bc7-991a4b3f2d54",
                    "originalId" : "f9b26150-5819-434d-8bc7-991a4b3f2d54",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseCode",
                    "name" : "仓库编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseHead",
                    "label" : "momWarehouse_MomWarehouseHead",
                    "id" : "7910d2a7-c50f-41c3-b61d-c2753e3816fe",
                    "originalId" : "7910d2a7-c50f-41c3-b61d-c2753e3816fe",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseHead",
                    "name" : "仓库负责人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "code" : "MomAffiliatedFactory",
                    "label" : "momWarehouse_MomAffiliatedFactory",
                    "id" : "f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31",
                    "originalId" : "f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomAffiliatedFactory",
                    "name" : "所属工厂"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWarehouseId",
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXXF990"
                },
                "code" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "id" : "a3e22850-294a-4185-a213-685117ef655c",
                "originalId" : "a3e22850-294a-4185-a213-685117ef655c",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "name" : "仓库id"
              }, {
                "$type" : "ComplexField",
                "path" : "MomGoodsAllocationId",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomGoodsAllocationId.MomGoodsAllocationId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomGoodsAllocationId",
                    "label" : "momGoodsAllocationId",
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "originalId" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "bindingField" : "momGoodsAllocationId",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocationId",
                    "name" : "货位id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "code" : "MomGoodsAllocation",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "id" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                    "originalId" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
                    "name" : "货位"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomNotes",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "code" : "MomNotes",
                    "label" : "momGoodsAllocation_MomNotes",
                    "id" : "cf9d183a-a204-4430-b22d-c356c34bc81c",
                    "originalId" : "cf9d183a-a204-4430-b22d-c356c34bc81c",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomNotes",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomNotes",
                    "name" : "备注"
                  } ],
                  "entities" : [ ],
                  "primary" : "momGoodsAllocationId",
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXX8b5b"
                },
                "code" : "MomGoodsAllocationId",
                "label" : "momGoodsAllocationId",
                "id" : "0aa1a212-7171-4f2d-8776-99a288c7dfac",
                "originalId" : "0aa1a212-7171-4f2d-8776-99a288c7dfac",
                "bindingField" : "momGoodsAllocationId",
                "bindingPath" : "momGoodsAllocationId",
                "name" : "货位id"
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
                "id" : "3f110ef3-2272-492d-916c-c6d0a8a1f6f5",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomAvailableStock",
                "label" : "momAvailableStock",
                "originalId" : "3f110ef3-2272-492d-916c-c6d0a8a1f6f5",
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
                "id" : "eaa1f04b-f9fc-416e-983a-f0fd97ec9f6d",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomOutBoundQuantity",
                "label" : "momOutBoundQuantity",
                "originalId" : "eaa1f04b-f9fc-416e-983a-f0fd97ec9f6d",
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
                "id" : "883c0c27-d386-45f9-962e-812c599387cc",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPhysicallnventory",
                "label" : "momPhysicallnventory",
                "originalId" : "883c0c27-d386-45f9-962e-812c599387cc",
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
                "id" : "f4c4e595-7e6a-45ae-b648-14f89243b046",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomCollectibleQuantity",
                "label" : "momCollectibleQuantity",
                "originalId" : "f4c4e595-7e6a-45ae-b648-14f89243b046",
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
                "path" : "MomPeriodValidity",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "77e3135d-b17f-4582-aff5-4fa08d274a16",
                "label" : "momPeriodValidity",
                "code" : "MomPeriodValidity",
                "originalId" : "77e3135d-b17f-4582-aff5-4fa08d274a16",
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
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "path" : "MomStartBakingTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "95c8f068-7614-4994-a28f-0da1aba7b5aa",
                "label" : "momStartBakingTime",
                "code" : "MomStartBakingTime",
                "originalId" : "95c8f068-7614-4994-a28f-0da1aba7b5aa",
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
                "id" : "12775e6f-835d-4380-b58a-ce9d78e878d2",
                "label" : "momEndBakingTime",
                "code" : "MomEndBakingTime",
                "originalId" : "12775e6f-835d-4380-b58a-ce9d78e878d2",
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
                "id" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                "label" : "momInspectionCode",
                "code" : "MomInspectionCode",
                "originalId" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                "bindingPath" : "momInspectionCode",
                "bindingField" : "momInspectionCode",
                "name" : "检验编码"
              }, {
                "$type" : "ComplexField",
                "name" : "出入库明细id",
                "id" : "20d94de0-8ea9-43a4-ae11-c827ace9b4b5",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "出入库明细id",
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "bindingField" : "momlnOrOutBoundId",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundId",
                    "label" : "momlnOrOutBoundId",
                    "originalId" : "cf0d3123-0b5f-4efd-8014-0d668ca63227"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "物料编码",
                    "id" : "da963a1c-70fc-49b9-a8cd-76b12a3b44ef",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "da963a1c-70fc-49b9-a8cd-76b12a3b44ef"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "物料名称",
                    "id" : "26ee91ee-96e8-47d2-8383-c77ce8bf6fb4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "26ee91ee-96e8-47d2-8383-c77ce8bf6fb4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "牌号",
                    "id" : "d4c9e3c0-8485-4973-b2e6-3a2499c7c1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMark",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "d4c9e3c0-8485-4973-b2e6-3a2499c7c1ab"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "规格",
                    "id" : "64e5a7b7-5d8f-46d3-851f-197fafdb6a89",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "64e5a7b7-5d8f-46d3-851f-197fafdb6a89"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "是否专用",
                    "id" : "052f837c-a003-4393-9801-129e13390c3f",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "originalId" : "052f837c-a003-4393-9801-129e13390c3f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "单位",
                    "id" : "6756e39e-4e7e-4bdd-9d88-484e8cc5f50c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "6756e39e-4e7e-4bdd-9d88-484e8cc5f50c"
                  } ],
                  "entities" : [ ],
                  "primary" : "momlnOrOutBoundId",
                  "name" : "DGMOMGLLJJCKGLSLCRKCf0d",
                  "displayName" : "申领出入库信息"
                },
                "path" : "MomlnOrOutBoundId",
                "code" : "MomlnOrOutBoundId",
                "bindingField" : "momlnOrOutBoundId",
                "bindingPath" : "momlnOrOutBoundId",
                "label" : "momlnOrOutBoundId",
                "originalId" : "20d94de0-8ea9-43a4-ae11-c827ace9b4b5"
              }, {
                "$type" : "ComplexField",
                "name" : "物料信息id",
                "id" : "d2233759-6648-4a46-9e6a-5476303a015c",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "物料信息id",
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId",
                    "code" : "MomMaterialId",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId.momMaterialId",
                    "label" : "momMaterialId",
                    "originalId" : "cc90cf0f-3662-484b-b794-ff9677b15c8e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "物料编码",
                    "id" : "b7df1ffe-eed0-44f9-a215-8f0849592e09",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                    "label" : "momMaterialId_MomMaterialCode",
                    "originalId" : "b7df1ffe-eed0-44f9-a215-8f0849592e09"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "物料名称",
                    "id" : "44290fe5-cb18-49bb-9ce8-b4ae2f501a67",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                    "label" : "momMaterialId_MomMaterialName",
                    "originalId" : "44290fe5-cb18-49bb-9ce8-b4ae2f501a67"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "规格",
                    "id" : "9bdb8074-52bc-4a35-a3ec-7726b61c7ab8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications",
                    "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                    "label" : "momMaterialId_MomSpecifications",
                    "originalId" : "9bdb8074-52bc-4a35-a3ec-7726b61c7ab8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "牌号",
                    "id" : "8b2bfbe2-50c4-4712-9c27-2248b16e112f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMark",
                    "code" : "MomMark",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                    "label" : "momMaterialId_MomMark",
                    "originalId" : "8b2bfbe2-50c4-4712-9c27-2248b16e112f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "有效期",
                    "id" : "07858ca7-6a3a-4ec1-84c9-6f13d4a34dfb",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomPeriodValidity",
                    "label" : "momMaterialId_MomPeriodValidity",
                    "originalId" : "07858ca7-6a3a-4ec1-84c9-6f13d4a34dfb"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "单位",
                    "id" : "397151cf-d5e7-4b45-99ff-c6b8b792153c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUnit",
                    "code" : "MomUnit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                    "label" : "momMaterialId_MomUnit",
                    "originalId" : "397151cf-d5e7-4b45-99ff-c6b8b792153c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "数量",
                    "id" : "0bc48a23-b574-46bc-aad6-29182f953bbe",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomQuantity",
                    "code" : "MomQuantity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomQuantity",
                    "label" : "momMaterialId_MomQuantity",
                    "originalId" : "0bc48a23-b574-46bc-aad6-29182f953bbe"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "超期时间",
                    "id" : "c036b952-c8fe-4e37-a989-b1878f8e4d05",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOverdueTime",
                    "label" : "momMaterialId_MomOverdueTime",
                    "originalId" : "c036b952-c8fe-4e37-a989-b1878f8e4d05"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "工号",
                    "id" : "c4183d6a-fd45-4bc3-b2db-bcef26b79413",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomJobNumber",
                    "code" : "MomJobNumber",
                    "bindingField" : "momMaterialId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momMaterialId.momMaterialId_MomJobNumber",
                    "label" : "momMaterialId_MomJobNumber",
                    "originalId" : "c4183d6a-fd45-4bc3-b2db-bcef26b79413"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "检验编码",
                    "id" : "0fc68015-56e3-4a9d-a8cb-7735679b7698",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInspectionCode",
                    "label" : "momMaterialId_MomInspectionCode",
                    "originalId" : "0fc68015-56e3-4a9d-a8cb-7735679b7698"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "发放时间",
                    "id" : "5498ad7a-7858-4959-abd9-a02036ec71b4",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomDistributionTime",
                    "label" : "momMaterialId_MomDistributionTime",
                    "originalId" : "5498ad7a-7858-4959-abd9-a02036ec71b4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "库存上限",
                    "id" : "3b101904-63f4-45e4-9ff4-722749e3115d",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryUpperLimit",
                    "label" : "momMaterialId_MomInventoryUpperLimit",
                    "originalId" : "3b101904-63f4-45e4-9ff4-722749e3115d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "库存下限",
                    "id" : "12de629f-22f5-43ac-87af-5f1e010211b2",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryLowerLimit",
                    "label" : "momMaterialId_MomInventoryLowerLimit",
                    "originalId" : "12de629f-22f5-43ac-87af-5f1e010211b2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "标准烘焙时间",
                    "id" : "c56b672a-0916-4d84-a13f-e043906fc579",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                    "code" : "MomStandardBakingTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTime",
                    "label" : "momMaterialId_MomStandardBakingTime",
                    "originalId" : "c56b672a-0916-4d84-a13f-e043906fc579"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙时间上限",
                    "id" : "c88de0b8-6f8d-4867-8739-1fa741fe8f0c",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                    "code" : "MomBakingTimeUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeUpperLimit",
                    "label" : "momMaterialId_MomBakingTimeUpperLimit",
                    "originalId" : "c88de0b8-6f8d-4867-8739-1fa741fe8f0c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙时间下限",
                    "id" : "1140e4e9-e76c-4bc3-9a29-dffe04ab1c24",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                    "code" : "MomBakingTimeLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeLowerLimit",
                    "label" : "momMaterialId_MomBakingTimeLowerLimit",
                    "originalId" : "1140e4e9-e76c-4bc3-9a29-dffe04ab1c24"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "标准烘焙温度",
                    "id" : "3bf72b1f-ad80-467c-b88e-3b9a8a783f81",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                    "code" : "MomStandardBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTemp",
                    "label" : "momMaterialId_MomStandardBakingTemp",
                    "originalId" : "3bf72b1f-ad80-467c-b88e-3b9a8a783f81"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙温度上限",
                    "id" : "e59c976e-2a1d-4e55-8577-b619091be054",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                    "code" : "MomUpperLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUpperLimitOfBakingTemp",
                    "label" : "momMaterialId_MomUpperLimitOfBakingTemp",
                    "originalId" : "e59c976e-2a1d-4e55-8577-b619091be054"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙温度下限",
                    "id" : "88403662-50a5-4177-849e-14ba93ea87ff",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                    "code" : "MomLowerLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomLowerLimitOfBakingTemp",
                    "label" : "momMaterialId_MomLowerLimitOfBakingTemp",
                    "originalId" : "88403662-50a5-4177-849e-14ba93ea87ff"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "常规最大烘焙次数",
                    "id" : "84514c93-ce9a-4894-8cec-8bd6b9b16b72",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                    "code" : "MomRegularMaximumBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomRegularMaximumBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomRegularMaximumBakingTimes",
                    "label" : "momMaterialId_MomRegularMaximumBakingTimes",
                    "originalId" : "84514c93-ce9a-4894-8cec-8bd6b9b16b72"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "是否核电",
                    "id" : "23b5ed31-2a78-4afa-9c9d-20d796c1dc50",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsNuclearPower",
                    "code" : "MomIsNuclearPower",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsNuclearPower",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsNuclearPower",
                    "label" : "momMaterialId_MomIsNuclearPower",
                    "originalId" : "23b5ed31-2a78-4afa-9c9d-20d796c1dc50"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "核电最大烘焙次数",
                    "id" : "59aacb0c-1442-494c-9601-f0a6b6a3c915",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "code" : "MomNuclearPowerMaxBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "label" : "momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "originalId" : "59aacb0c-1442-494c-9601-f0a6b6a3c915"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "出库时长限制",
                    "id" : "5b8fd3bc-d1a3-46c3-82a3-86e44dd0d2f5",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                    "code" : "MomOutboundTimeLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOutboundTimeLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOutboundTimeLimit",
                    "label" : "momMaterialId_MomOutboundTimeLimit",
                    "originalId" : "5b8fd3bc-d1a3-46c3-82a3-86e44dd0d2f5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "是否专用",
                    "id" : "39d63741-6892-4399-ac10-bd63bb135cb7",
                    "type" : {
                      "$type" : "EnumType",
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                    "label" : "momMaterialId_MomIsSpecialUse",
                    "originalId" : "39d63741-6892-4399-ac10-bd63bb135cb7"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "备注",
                    "id" : "174b44d5-08aa-4cc3-925d-1393224c2717",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNotes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNotes",
                    "label" : "momMaterialId_MomNotes",
                    "originalId" : "174b44d5-08aa-4cc3-925d-1393224c2717"
                  } ],
                  "entities" : [ ],
                  "primary" : "momMaterialId",
                  "name" : "DGMOMGLLJJCKGLJCSJWHCC90",
                  "displayName" : "基础数据维护"
                },
                "path" : "MomMaterialId",
                "code" : "MomMaterialId",
                "bindingField" : "momMaterialId",
                "bindingPath" : "momMaterialId",
                "label" : "momMaterialId",
                "originalId" : "d2233759-6648-4a46-9e6a-5476303a015c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "烘焙次数",
                "id" : "0939d88d-93cb-4c85-9958-420e3f0bfa6f",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "MomBakingCount",
                "label" : "momBakingCount",
                "code" : "MomBakingCount",
                "originalId" : "0939d88d-93cb-4c85-9958-420e3f0bfa6f",
                "bindingField" : "momBakingCount",
                "bindingPath" : "momBakingCount"
              }, {
                "$type" : "ComplexField",
                "name" : "库区id",
                "id" : "8988a507-7bce-4221-89ba-fb4fda13de03",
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
                    "name" : "库区id",
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "originalId" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库区编码",
                    "id" : "3ec02edf-697b-4f25-9893-17d4ab171a4b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "3ec02edf-697b-4f25-9893-17d4ab171a4b",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库区名称",
                    "id" : "d420421b-cf03-4ba7-9747-d30c4425b1ce",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "d420421b-cf03-4ba7-9747-d30c4425b1ce",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirAreaId_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "库区类型",
                    "id" : "fa623db9-26b1-4633-9bab-86ef40c49d07",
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
                    "originalId" : "fa623db9-26b1-4633-9bab-86ef40c49d07",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "label" : "momReservoirAreaId_MomReservoirAreaType"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "entities" : [ ],
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX927b"
                },
                "path" : "MomReservoirAreaId",
                "originalId" : "8988a507-7bce-4221-89ba-fb4fda13de03",
                "bindingPath" : "momReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "label" : "momReservoirAreaId"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "displayName" : "库存明细",
              "name" : "DGMOMGLLJJCKGLKCMX"
            },
            "code" : "DGMOMGLLJJCKGLKCMX",
            "label" : "dgmomglljjckglkcmxs",
            "id" : "fccda1d2-d19a-4930-a98a-bbaeb37cc51c",
            "name" : "库存明细"
          } ],
          "code" : "LocationInventory",
          "id" : "f05f769a-bd18-4ac9-af8e-de74788ccb06",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LocationInventory",
          "name" : "货位库存"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LocationInventory_state_machine",
          "name" : "货位库存_frm",
          "uri" : "532871a2-6f44-4ada-a815-c9066a1abec7",
          "code" : "LocationInventory_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "库存明细",
          "fields" : [ ],
          "stateMachine" : "LocationInventory_state_machine",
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
            "id" : "b0699108-6dbc-4359-afcd-b3411c75276e",
            "fieldName" : "momWarehouseId_MomWarehouse_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
            "fieldName" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "883c0c27-d386-45f9-962e-812c599387cc",
            "fieldName" : "momPhysicallnventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "77e3135d-b17f-4582-aff5-4fa08d274a16",
            "fieldName" : "momPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
            "fieldName" : "momInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "44290fe5-cb18-49bb-9ce8-b4ae2f501a67",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b7df1ffe-eed0-44f9-a215-8f0849592e09",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9bdb8074-52bc-4a35-a3ec-7726b61c7ab8",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8b2bfbe2-50c4-4712-9c27-2248b16e112f",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "397151cf-d5e7-4b45-99ff-c6b8b792153c",
            "fieldName" : "momMaterialId_MomMaterialId_MomUnit",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0939d88d-93cb-4c85-9958-420e3f0bfa6f",
            "fieldName" : "momBakingCount",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d420421b-cf03-4ba7-9747-d30c4425b1ce",
            "fieldName" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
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
                  "id" : "d105c964-a117-4897-9fbd-e977d9ef59f9",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "d105c964-a117-4897-9fbd-e977d9ef59f9",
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
                  "id" : "1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1fa8d9f1-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "1fa8d9f1-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "1fa8d9f1-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "1fa8d9f1-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1fa8d9f1-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "1fa8d9f1-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "a2096715-5091-4b1c-b0df-fcd1d3aa6f89",
                  "labelCode" : "MomlsAbandon",
                  "code" : "MomlsAbandon",
                  "name" : "是否弃用(0:否，1: 是)",
                  "control" : {
                    "id" : "a2096715-5091-4b1c-b0df-fcd1d3aa6f89",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4ad8a3dc-2360-45c2-b6d4-3c8a08123e61",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "4ad8a3dc-2360-45c2-b6d4-3c8a08123e61",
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
                  "id" : "420cb852-4799-4aac-aab4-e4d7a88e2d53",
                  "labelCode" : "Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "420cb852-4799-4aac-aab4-e4d7a88e2d53",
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
                  "id" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f9b26150-5819-434d-8bc7-991a4b3f2d54",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "f9b26150-5819-434d-8bc7-991a4b3f2d54",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7910d2a7-c50f-41c3-b61d-c2753e3816fe",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "7910d2a7-c50f-41c3-b61d-c2753e3816fe",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31",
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
                  "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                  "labelCode" : "MomGoodsAllocationId.MomGoodsAllocationId",
                  "code" : "MomGoodsAllocationId",
                  "name" : "货位id",
                  "control" : {
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                  "labelCode" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                  "labelCode" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "LocationInventory",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'货位库存'}}</h4>"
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
                "id" : "momWarehouseId_MomWarehouse_MomWarehouseName_b0699108_o3de",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouse_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                  "field" : "b0699108-6dbc-4359-afcd-b3411c75276e",
                  "fullPath" : "MomWarehouseId.MomWarehouse_MomWarehouseName"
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
                "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_d420421b_03q2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "d420421b-cf03-4ba7-9747-d30c4425b1ce",
                  "fullPath" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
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
                "id" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_531cb7d0_vvso",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
                  "fullPath" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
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
                "id" : "momPhysicallnventory_883c0c27_21a6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPhysicallnventory",
                  "field" : "883c0c27-d386-45f9-962e-812c599387cc",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_44290fe5_j7jl",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "44290fe5-cb18-49bb-9ce8-b4ae2f501a67",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_b7df1ffe_dgv3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "b7df1ffe-eed0-44f9-a215-8f0849592e09",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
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
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_9bdb8074_fbgn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "9bdb8074-52bc-4a35-a3ec-7726b61c7ab8",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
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
                "id" : "momMaterialId_MomMaterialId_MomMark_8b2bfbe2_fuvt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "8b2bfbe2-50c4-4712-9c27-2248b16e112f",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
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
                "id" : "momMaterialId_MomMaterialId_MomUnit_397151cf_1mqj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomUnit",
                  "field" : "397151cf-d5e7-4b45-99ff-c6b8b792153c",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomUnit"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomUnit",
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
                "id" : "momPeriodValidity_77e3135d_ctqr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "77e3135d-b17f-4582-aff5-4fa08d274a16",
                  "fullPath" : "MomPeriodValidity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPeriodValidity",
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
                "id" : "momInspectionCode_8eea22e7_3bcd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
                  "fullPath" : "MomInspectionCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInspectionCode",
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
                "id" : "momBakingCount_0939d88d_8acc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "0939d88d-93cb-4c85-9958-420e3f0bfa6f",
                  "fullPath" : "MomBakingCount"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBakingCount",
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
                  "precision" : 0,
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
        "metadataId" : "dff6ed7e-efe5-4e0f-8f4e-6f3cdd049575",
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